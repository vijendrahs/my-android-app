package com.securevault.presentation.viewmodel;

import com.securevault.data.repository.CredentialRepository;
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
public final class CredentialViewModel_Factory implements Factory<CredentialViewModel> {
  private final Provider<CredentialRepository> repositoryProvider;

  public CredentialViewModel_Factory(Provider<CredentialRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public CredentialViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static CredentialViewModel_Factory create(
      Provider<CredentialRepository> repositoryProvider) {
    return new CredentialViewModel_Factory(repositoryProvider);
  }

  public static CredentialViewModel newInstance(CredentialRepository repository) {
    return new CredentialViewModel(repository);
  }
}
