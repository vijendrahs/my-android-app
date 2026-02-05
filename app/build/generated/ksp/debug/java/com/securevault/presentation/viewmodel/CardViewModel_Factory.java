package com.securevault.presentation.viewmodel;

import com.securevault.data.repository.VaultRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class CardViewModel_Factory implements Factory<CardViewModel> {
  private final Provider<VaultRepository> repositoryProvider;

  public CardViewModel_Factory(Provider<VaultRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CardViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CardViewModel_Factory create(Provider<VaultRepository> repositoryProvider) {
    return new CardViewModel_Factory(repositoryProvider);
  }

  public static CardViewModel newInstance(VaultRepository repository) {
    return new CardViewModel(repository);
  }
}
