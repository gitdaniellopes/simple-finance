package di

import domain.services.DatabaseService
import domain.services.ExpenseService
import domain.services.UserService
import org.koin.dsl.module

object ServiceModule {

    val module = module {
        single<DatabaseService> { DatabaseService() }
        single<ExpenseService> { ExpenseService(get(), get()) }
        single<UserService> { UserService(get()) }
    }
}