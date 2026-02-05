package com.securevault.presentation.viewmodel;

import com.securevault.data.repository.DocumentRepository;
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
public final class DocumentViewModel_Factory implements Factory<DocumentViewModel> {
  private final Provider<DocumentRepository> repositoryProvider;

  public DocumentViewModel_Factory(Provider<DocumentRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public DocumentViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static DocumentViewModel_Factory create(Provider<DocumentRepository> repositoryProvider) {
    return new DocumentViewModel_Factory(repositoryProvider);
  }

  public static DocumentViewModel newInstance(DocumentRepository repository) {
    return new DocumentViewModel(repository);
  }
}
