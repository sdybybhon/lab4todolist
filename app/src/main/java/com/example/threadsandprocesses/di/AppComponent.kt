package com.example.threadsandprocesses.di

import android.app.Application
import androidx.lifecycle.ViewModel
import com.example.threadsandprocesses.di.viewModel.ViewModelModule
import com.example.threadsandprocesses.presenter.MainFragment
import com.example.threadsandprocesses.presenter.create.CreateTaskFragment
import dagger.BindsInstance
import dagger.Component
import dagger.Module
import javax.inject.Singleton

@Component(
    modules = [AppModule::class]
)
@Singleton
abstract class AppComponent {
    abstract fun inject(fragment: MainFragment)
    abstract fun inject(fragment: CreateTaskFragment)

    @Component.Builder
    interface Builder{
        @BindsInstance
        fun application(app: Application): Builder
        fun build(): AppComponent
    }
}

@Module(
    includes = [
        AppBindsModule::class,
        ViewModelModule::class,
    ]
)
class AppModule