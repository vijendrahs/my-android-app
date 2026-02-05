package com.securevault.di;

import com.securevault.data.local.DocumentDao;
import com.securevault.data.local.VaultDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class AppModule_ProvideDocumentDaoFactory implements Factory<DocumentDao> {
  private final Provider<VaultDatabase> databaseProvider;

  public AppModule_ProvideDocumentDaoFactory(Provider<VaultDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public DocumentDao get() {
    return provideDocumentDao(databaseProvider.get());
  }

  public static AppModule_ProvideDocumentDaoFactory create(
      Provider<VaultDatabase> databaseProvider) {
    return new AppModule_ProvideDocumentDaoFactory(databaseProvider);
  }

  public static DocumentDao provideDocumentDao(VaultDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideDocumentDao(database));
  }
}
