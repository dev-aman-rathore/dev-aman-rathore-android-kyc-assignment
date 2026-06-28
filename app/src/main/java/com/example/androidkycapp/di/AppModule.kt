package com.example.androidkycapp.di

import androidx.room.Room
import com.example.androidkycapp.Constant
import com.example.androidkycapp.data.UserRepo
import com.example.androidkycapp.data.local.UserDatabase
import com.example.androidkycapp.data.network.api.AccountApiService
import com.example.androidkycapp.data.network.api.IfscApiService
import com.example.androidkycapp.ui.viewmodel.AccountViewmodel
import com.example.androidkycapp.ui.viewmodel.AccountDetailsViewModel
import com.example.androidkycapp.ui.viewmodel.CameraViewModel
import org.koin.core.module.dsl.viewModel
import org.koin.core.qualifier.named
import org.koin.dsl.module
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object AppModule {
    val networkModule = module {
        single(named("DummyRetrofit")) {
            Retrofit.Builder()
                .baseUrl(Constant.DUMMY_USER_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        single(named("IfscRetrofit")) {
            Retrofit.Builder()
                .baseUrl(Constant.IFSC_BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        single {
            get<Retrofit>(named("DummyRetrofit"))
                .create(AccountApiService::class.java)
        }

        single {
            get<Retrofit>(named("IfscRetrofit"))
            .create(IfscApiService::class.java)
        }
    }

    val localDbModule = module {
        single {
            Room.databaseBuilder(
                get(),
                UserDatabase::class.java,
                "user_db"
            ).build()
        }

        single { get<UserDatabase>().dao() }
    }

    val repositoryModule = module {
        single { UserRepo(get(), get(), get()) }
    }

    val viewModelModule = module {
        viewModel { AccountViewmodel(get()) }
        viewModel { AccountDetailsViewModel(get()) }
        viewModel { CameraViewModel(get()) }
    }

    val appModule = listOf(
        networkModule,
        localDbModule,
        repositoryModule,
        viewModelModule
    )
}
