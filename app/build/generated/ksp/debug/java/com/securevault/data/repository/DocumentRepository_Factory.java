package com.securevault.data.repository;

import com.securevault.data.local.DocumentDao;
import com.securevault.util.CryptoManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class DocumentRepository_Factory implements Factory<DocumentRepository> {
  private final Provider<DocumentDao> documentDaoProvider;

  private final Provider<CryptoManager> cryptoManagerProvider;

  public DocumentRepository_Factory(Provider<DocumentDao> documentDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    this.documentDaoProvider = documentDaoProvider;
    this.cryptoManagerProvider = cryptoManagerProvider;
  }

  @Override
  public DocumentRepository get() {
    return newInstance(documentDaoProvider.get(), cryptoManagerProvider.get());
  }

  public static DocumentRepository_Factory create(Provider<DocumentDao> documentDaoProvider,
      Provider<CryptoManager> cryptoManagerProvider) {
    return new DocumentRepository_Factory(documentDaoProvider, cryptoManagerProvider);
  }

  public static DocumentRepository newInstance(DocumentDao documentDao,
      CryptoManager cryptoManager) {
    return new DocumentRepository(documentDao, cryptoManager);
  }
}
