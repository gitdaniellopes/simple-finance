package di

import domain.repository.CategoryRepository
import domain.repository.ExpenseRepository
import domain.repository.UserRepository
import infra.repository.CategoryRepositoryImpl
import infra.repository.ExpenseRepositoryImpl
import infra.repository.UserRepositoryImpl
import org.koin.dsl.module


object RepositoryModule {
    val module = module {
        single<ExpenseRepository> { ExpenseRepositoryImpl(get()) }
        single<CategoryRepository> { CategoryRepositoryImpl(get()) }
        single<UserRepository> { UserRepositoryImpl(get()) }
    }
}