package com.securevault.data.local;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.room.CoroutinesRoom;
import androidx.room.EntityDeletionOrUpdateAdapter;
import androidx.room.EntityInsertionAdapter;
import androidx.room.RoomDatabase;
import androidx.room.RoomSQLiteQuery;
import androidx.room.SharedSQLiteStatement;
import androidx.room.util.CursorUtil;
import androidx.room.util.DBUtil;
import androidx.sqlite.db.SupportSQLiteStatement;
import java.lang.Class;
import java.lang.Exception;
import java.lang.Integer;
import java.lang.Long;
import java.lang.Object;
import java.lang.Override;
import java.lang.String;
import java.lang.SuppressWarnings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import javax.annotation.processing.Generated;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

@Generated("androidx.room.RoomProcessor")
@SuppressWarnings({"unchecked", "deprecation"})
public final class DocumentDao_Impl implements DocumentDao {
  private final RoomDatabase __db;

  private final EntityInsertionAdapter<DocumentEntity> __insertionAdapterOfDocumentEntity;

  private final EntityDeletionOrUpdateAdapter<DocumentEntity> __deletionAdapterOfDocumentEntity;

  private final EntityDeletionOrUpdateAdapter<DocumentEntity> __updateAdapterOfDocumentEntity;

  private final SharedSQLiteStatement __preparedStmtOfDeleteDocumentById;

  public DocumentDao_Impl(@NonNull final RoomDatabase __db) {
    this.__db = __db;
    this.__insertionAdapterOfDocumentEntity = new EntityInsertionAdapter<DocumentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "INSERT OR REPLACE INTO `documents` (`id`,`title`,`documentType`,`documentNumber`,`issuedBy`,`issueYear`,`issueMonth`,`issueDay`,`expiryYear`,`expiryMonth`,`expiryDay`,`notes`,`isFavorite`,`createdAt`,`updatedAt`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DocumentEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDocumentType());
        if (entity.getDocumentNumber() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDocumentNumber());
        }
        if (entity.getIssuedBy() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getIssuedBy());
        }
        if (entity.getIssueYear() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getIssueYear());
        }
        if (entity.getIssueMonth() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getIssueMonth());
        }
        if (entity.getIssueDay() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getIssueDay());
        }
        if (entity.getExpiryYear() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getExpiryYear());
        }
        if (entity.getExpiryMonth() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getExpiryMonth());
        }
        if (entity.getExpiryDay() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getExpiryDay());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getNotes());
        }
        final int _tmp = entity.isFavorite() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getUpdatedAt());
      }
    };
    this.__deletionAdapterOfDocumentEntity = new EntityDeletionOrUpdateAdapter<DocumentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "DELETE FROM `documents` WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DocumentEntity entity) {
        statement.bindLong(1, entity.getId());
      }
    };
    this.__updateAdapterOfDocumentEntity = new EntityDeletionOrUpdateAdapter<DocumentEntity>(__db) {
      @Override
      @NonNull
      protected String createQuery() {
        return "UPDATE OR ABORT `documents` SET `id` = ?,`title` = ?,`documentType` = ?,`documentNumber` = ?,`issuedBy` = ?,`issueYear` = ?,`issueMonth` = ?,`issueDay` = ?,`expiryYear` = ?,`expiryMonth` = ?,`expiryDay` = ?,`notes` = ?,`isFavorite` = ?,`createdAt` = ?,`updatedAt` = ? WHERE `id` = ?";
      }

      @Override
      protected void bind(@NonNull final SupportSQLiteStatement statement,
          @NonNull final DocumentEntity entity) {
        statement.bindLong(1, entity.getId());
        statement.bindString(2, entity.getTitle());
        statement.bindString(3, entity.getDocumentType());
        if (entity.getDocumentNumber() == null) {
          statement.bindNull(4);
        } else {
          statement.bindString(4, entity.getDocumentNumber());
        }
        if (entity.getIssuedBy() == null) {
          statement.bindNull(5);
        } else {
          statement.bindString(5, entity.getIssuedBy());
        }
        if (entity.getIssueYear() == null) {
          statement.bindNull(6);
        } else {
          statement.bindLong(6, entity.getIssueYear());
        }
        if (entity.getIssueMonth() == null) {
          statement.bindNull(7);
        } else {
          statement.bindLong(7, entity.getIssueMonth());
        }
        if (entity.getIssueDay() == null) {
          statement.bindNull(8);
        } else {
          statement.bindLong(8, entity.getIssueDay());
        }
        if (entity.getExpiryYear() == null) {
          statement.bindNull(9);
        } else {
          statement.bindLong(9, entity.getExpiryYear());
        }
        if (entity.getExpiryMonth() == null) {
          statement.bindNull(10);
        } else {
          statement.bindLong(10, entity.getExpiryMonth());
        }
        if (entity.getExpiryDay() == null) {
          statement.bindNull(11);
        } else {
          statement.bindLong(11, entity.getExpiryDay());
        }
        if (entity.getNotes() == null) {
          statement.bindNull(12);
        } else {
          statement.bindString(12, entity.getNotes());
        }
        final int _tmp = entity.isFavorite() ? 1 : 0;
        statement.bindLong(13, _tmp);
        statement.bindLong(14, entity.getCreatedAt());
        statement.bindLong(15, entity.getUpdatedAt());
        statement.bindLong(16, entity.getId());
      }
    };
    this.__preparedStmtOfDeleteDocumentById = new SharedSQLiteStatement(__db) {
      @Override
      @NonNull
      public String createQuery() {
        final String _query = "DELETE FROM documents WHERE id = ?";
        return _query;
      }
    };
  }

  @Override
  public Object insertDocument(final DocumentEntity document,
      final Continuation<? super Long> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Long>() {
      @Override
      @NonNull
      public Long call() throws Exception {
        __db.beginTransaction();
        try {
          final Long _result = __insertionAdapterOfDocumentEntity.insertAndReturnId(document);
          __db.setTransactionSuccessful();
          return _result;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteDocument(final DocumentEntity document,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __deletionAdapterOfDocumentEntity.handle(document);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object updateDocument(final DocumentEntity document,
      final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        __db.beginTransaction();
        try {
          __updateAdapterOfDocumentEntity.handle(document);
          __db.setTransactionSuccessful();
          return Unit.INSTANCE;
        } finally {
          __db.endTransaction();
        }
      }
    }, $completion);
  }

  @Override
  public Object deleteDocumentById(final long id, final Continuation<? super Unit> $completion) {
    return CoroutinesRoom.execute(__db, true, new Callable<Unit>() {
      @Override
      @NonNull
      public Unit call() throws Exception {
        final SupportSQLiteStatement _stmt = __preparedStmtOfDeleteDocumentById.acquire();
        int _argIndex = 1;
        _stmt.bindLong(_argIndex, id);
        try {
          __db.beginTransaction();
          try {
            _stmt.executeUpdateDelete();
            __db.setTransactionSuccessful();
            return Unit.INSTANCE;
          } finally {
            __db.endTransaction();
          }
        } finally {
          __preparedStmtOfDeleteDocumentById.release(_stmt);
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DocumentEntity>> getAllDocuments() {
    final String _sql = "SELECT * FROM documents ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"documents"}, new Callable<List<DocumentEntity>>() {
      @Override
      @NonNull
      public List<DocumentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDocumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "documentType");
          final int _cursorIndexOfDocumentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNumber");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final int _cursorIndexOfIssueYear = CursorUtil.getColumnIndexOrThrow(_cursor, "issueYear");
          final int _cursorIndexOfIssueMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "issueMonth");
          final int _cursorIndexOfIssueDay = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDay");
          final int _cursorIndexOfExpiryYear = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryYear");
          final int _cursorIndexOfExpiryMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryMonth");
          final int _cursorIndexOfExpiryDay = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDay");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<DocumentEntity> _result = new ArrayList<DocumentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DocumentEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDocumentType;
            _tmpDocumentType = _cursor.getString(_cursorIndexOfDocumentType);
            final String _tmpDocumentNumber;
            if (_cursor.isNull(_cursorIndexOfDocumentNumber)) {
              _tmpDocumentNumber = null;
            } else {
              _tmpDocumentNumber = _cursor.getString(_cursorIndexOfDocumentNumber);
            }
            final String _tmpIssuedBy;
            if (_cursor.isNull(_cursorIndexOfIssuedBy)) {
              _tmpIssuedBy = null;
            } else {
              _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            }
            final Integer _tmpIssueYear;
            if (_cursor.isNull(_cursorIndexOfIssueYear)) {
              _tmpIssueYear = null;
            } else {
              _tmpIssueYear = _cursor.getInt(_cursorIndexOfIssueYear);
            }
            final Integer _tmpIssueMonth;
            if (_cursor.isNull(_cursorIndexOfIssueMonth)) {
              _tmpIssueMonth = null;
            } else {
              _tmpIssueMonth = _cursor.getInt(_cursorIndexOfIssueMonth);
            }
            final Integer _tmpIssueDay;
            if (_cursor.isNull(_cursorIndexOfIssueDay)) {
              _tmpIssueDay = null;
            } else {
              _tmpIssueDay = _cursor.getInt(_cursorIndexOfIssueDay);
            }
            final Integer _tmpExpiryYear;
            if (_cursor.isNull(_cursorIndexOfExpiryYear)) {
              _tmpExpiryYear = null;
            } else {
              _tmpExpiryYear = _cursor.getInt(_cursorIndexOfExpiryYear);
            }
            final Integer _tmpExpiryMonth;
            if (_cursor.isNull(_cursorIndexOfExpiryMonth)) {
              _tmpExpiryMonth = null;
            } else {
              _tmpExpiryMonth = _cursor.getInt(_cursorIndexOfExpiryMonth);
            }
            final Integer _tmpExpiryDay;
            if (_cursor.isNull(_cursorIndexOfExpiryDay)) {
              _tmpExpiryDay = null;
            } else {
              _tmpExpiryDay = _cursor.getInt(_cursorIndexOfExpiryDay);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new DocumentEntity(_tmpId,_tmpTitle,_tmpDocumentType,_tmpDocumentNumber,_tmpIssuedBy,_tmpIssueYear,_tmpIssueMonth,_tmpIssueDay,_tmpExpiryYear,_tmpExpiryMonth,_tmpExpiryDay,_tmpNotes,_tmpIsFavorite,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Object getDocumentById(final long id,
      final Continuation<? super DocumentEntity> $completion) {
    final String _sql = "SELECT * FROM documents WHERE id = ?";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindLong(_argIndex, id);
    final CancellationSignal _cancellationSignal = DBUtil.createCancellationSignal();
    return CoroutinesRoom.execute(__db, false, _cancellationSignal, new Callable<DocumentEntity>() {
      @Override
      @Nullable
      public DocumentEntity call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDocumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "documentType");
          final int _cursorIndexOfDocumentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNumber");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final int _cursorIndexOfIssueYear = CursorUtil.getColumnIndexOrThrow(_cursor, "issueYear");
          final int _cursorIndexOfIssueMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "issueMonth");
          final int _cursorIndexOfIssueDay = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDay");
          final int _cursorIndexOfExpiryYear = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryYear");
          final int _cursorIndexOfExpiryMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryMonth");
          final int _cursorIndexOfExpiryDay = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDay");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final DocumentEntity _result;
          if (_cursor.moveToFirst()) {
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDocumentType;
            _tmpDocumentType = _cursor.getString(_cursorIndexOfDocumentType);
            final String _tmpDocumentNumber;
            if (_cursor.isNull(_cursorIndexOfDocumentNumber)) {
              _tmpDocumentNumber = null;
            } else {
              _tmpDocumentNumber = _cursor.getString(_cursorIndexOfDocumentNumber);
            }
            final String _tmpIssuedBy;
            if (_cursor.isNull(_cursorIndexOfIssuedBy)) {
              _tmpIssuedBy = null;
            } else {
              _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            }
            final Integer _tmpIssueYear;
            if (_cursor.isNull(_cursorIndexOfIssueYear)) {
              _tmpIssueYear = null;
            } else {
              _tmpIssueYear = _cursor.getInt(_cursorIndexOfIssueYear);
            }
            final Integer _tmpIssueMonth;
            if (_cursor.isNull(_cursorIndexOfIssueMonth)) {
              _tmpIssueMonth = null;
            } else {
              _tmpIssueMonth = _cursor.getInt(_cursorIndexOfIssueMonth);
            }
            final Integer _tmpIssueDay;
            if (_cursor.isNull(_cursorIndexOfIssueDay)) {
              _tmpIssueDay = null;
            } else {
              _tmpIssueDay = _cursor.getInt(_cursorIndexOfIssueDay);
            }
            final Integer _tmpExpiryYear;
            if (_cursor.isNull(_cursorIndexOfExpiryYear)) {
              _tmpExpiryYear = null;
            } else {
              _tmpExpiryYear = _cursor.getInt(_cursorIndexOfExpiryYear);
            }
            final Integer _tmpExpiryMonth;
            if (_cursor.isNull(_cursorIndexOfExpiryMonth)) {
              _tmpExpiryMonth = null;
            } else {
              _tmpExpiryMonth = _cursor.getInt(_cursorIndexOfExpiryMonth);
            }
            final Integer _tmpExpiryDay;
            if (_cursor.isNull(_cursorIndexOfExpiryDay)) {
              _tmpExpiryDay = null;
            } else {
              _tmpExpiryDay = _cursor.getInt(_cursorIndexOfExpiryDay);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _result = new DocumentEntity(_tmpId,_tmpTitle,_tmpDocumentType,_tmpDocumentNumber,_tmpIssuedBy,_tmpIssueYear,_tmpIssueMonth,_tmpIssueDay,_tmpExpiryYear,_tmpExpiryMonth,_tmpExpiryDay,_tmpNotes,_tmpIsFavorite,_tmpCreatedAt,_tmpUpdatedAt);
          } else {
            _result = null;
          }
          return _result;
        } finally {
          _cursor.close();
          _statement.release();
        }
      }
    }, $completion);
  }

  @Override
  public Flow<List<DocumentEntity>> getDocumentsByType(final String type) {
    final String _sql = "SELECT * FROM documents WHERE documentType = ? ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 1);
    int _argIndex = 1;
    _statement.bindString(_argIndex, type);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"documents"}, new Callable<List<DocumentEntity>>() {
      @Override
      @NonNull
      public List<DocumentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDocumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "documentType");
          final int _cursorIndexOfDocumentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNumber");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final int _cursorIndexOfIssueYear = CursorUtil.getColumnIndexOrThrow(_cursor, "issueYear");
          final int _cursorIndexOfIssueMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "issueMonth");
          final int _cursorIndexOfIssueDay = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDay");
          final int _cursorIndexOfExpiryYear = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryYear");
          final int _cursorIndexOfExpiryMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryMonth");
          final int _cursorIndexOfExpiryDay = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDay");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<DocumentEntity> _result = new ArrayList<DocumentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DocumentEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDocumentType;
            _tmpDocumentType = _cursor.getString(_cursorIndexOfDocumentType);
            final String _tmpDocumentNumber;
            if (_cursor.isNull(_cursorIndexOfDocumentNumber)) {
              _tmpDocumentNumber = null;
            } else {
              _tmpDocumentNumber = _cursor.getString(_cursorIndexOfDocumentNumber);
            }
            final String _tmpIssuedBy;
            if (_cursor.isNull(_cursorIndexOfIssuedBy)) {
              _tmpIssuedBy = null;
            } else {
              _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            }
            final Integer _tmpIssueYear;
            if (_cursor.isNull(_cursorIndexOfIssueYear)) {
              _tmpIssueYear = null;
            } else {
              _tmpIssueYear = _cursor.getInt(_cursorIndexOfIssueYear);
            }
            final Integer _tmpIssueMonth;
            if (_cursor.isNull(_cursorIndexOfIssueMonth)) {
              _tmpIssueMonth = null;
            } else {
              _tmpIssueMonth = _cursor.getInt(_cursorIndexOfIssueMonth);
            }
            final Integer _tmpIssueDay;
            if (_cursor.isNull(_cursorIndexOfIssueDay)) {
              _tmpIssueDay = null;
            } else {
              _tmpIssueDay = _cursor.getInt(_cursorIndexOfIssueDay);
            }
            final Integer _tmpExpiryYear;
            if (_cursor.isNull(_cursorIndexOfExpiryYear)) {
              _tmpExpiryYear = null;
            } else {
              _tmpExpiryYear = _cursor.getInt(_cursorIndexOfExpiryYear);
            }
            final Integer _tmpExpiryMonth;
            if (_cursor.isNull(_cursorIndexOfExpiryMonth)) {
              _tmpExpiryMonth = null;
            } else {
              _tmpExpiryMonth = _cursor.getInt(_cursorIndexOfExpiryMonth);
            }
            final Integer _tmpExpiryDay;
            if (_cursor.isNull(_cursorIndexOfExpiryDay)) {
              _tmpExpiryDay = null;
            } else {
              _tmpExpiryDay = _cursor.getInt(_cursorIndexOfExpiryDay);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new DocumentEntity(_tmpId,_tmpTitle,_tmpDocumentType,_tmpDocumentNumber,_tmpIssuedBy,_tmpIssueYear,_tmpIssueMonth,_tmpIssueDay,_tmpExpiryYear,_tmpExpiryMonth,_tmpExpiryDay,_tmpNotes,_tmpIsFavorite,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<DocumentEntity>> getFavoriteDocuments() {
    final String _sql = "SELECT * FROM documents WHERE isFavorite = 1 ORDER BY updatedAt DESC";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 0);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"documents"}, new Callable<List<DocumentEntity>>() {
      @Override
      @NonNull
      public List<DocumentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDocumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "documentType");
          final int _cursorIndexOfDocumentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNumber");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final int _cursorIndexOfIssueYear = CursorUtil.getColumnIndexOrThrow(_cursor, "issueYear");
          final int _cursorIndexOfIssueMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "issueMonth");
          final int _cursorIndexOfIssueDay = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDay");
          final int _cursorIndexOfExpiryYear = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryYear");
          final int _cursorIndexOfExpiryMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryMonth");
          final int _cursorIndexOfExpiryDay = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDay");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<DocumentEntity> _result = new ArrayList<DocumentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DocumentEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDocumentType;
            _tmpDocumentType = _cursor.getString(_cursorIndexOfDocumentType);
            final String _tmpDocumentNumber;
            if (_cursor.isNull(_cursorIndexOfDocumentNumber)) {
              _tmpDocumentNumber = null;
            } else {
              _tmpDocumentNumber = _cursor.getString(_cursorIndexOfDocumentNumber);
            }
            final String _tmpIssuedBy;
            if (_cursor.isNull(_cursorIndexOfIssuedBy)) {
              _tmpIssuedBy = null;
            } else {
              _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            }
            final Integer _tmpIssueYear;
            if (_cursor.isNull(_cursorIndexOfIssueYear)) {
              _tmpIssueYear = null;
            } else {
              _tmpIssueYear = _cursor.getInt(_cursorIndexOfIssueYear);
            }
            final Integer _tmpIssueMonth;
            if (_cursor.isNull(_cursorIndexOfIssueMonth)) {
              _tmpIssueMonth = null;
            } else {
              _tmpIssueMonth = _cursor.getInt(_cursorIndexOfIssueMonth);
            }
            final Integer _tmpIssueDay;
            if (_cursor.isNull(_cursorIndexOfIssueDay)) {
              _tmpIssueDay = null;
            } else {
              _tmpIssueDay = _cursor.getInt(_cursorIndexOfIssueDay);
            }
            final Integer _tmpExpiryYear;
            if (_cursor.isNull(_cursorIndexOfExpiryYear)) {
              _tmpExpiryYear = null;
            } else {
              _tmpExpiryYear = _cursor.getInt(_cursorIndexOfExpiryYear);
            }
            final Integer _tmpExpiryMonth;
            if (_cursor.isNull(_cursorIndexOfExpiryMonth)) {
              _tmpExpiryMonth = null;
            } else {
              _tmpExpiryMonth = _cursor.getInt(_cursorIndexOfExpiryMonth);
            }
            final Integer _tmpExpiryDay;
            if (_cursor.isNull(_cursorIndexOfExpiryDay)) {
              _tmpExpiryDay = null;
            } else {
              _tmpExpiryDay = _cursor.getInt(_cursorIndexOfExpiryDay);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new DocumentEntity(_tmpId,_tmpTitle,_tmpDocumentType,_tmpDocumentNumber,_tmpIssuedBy,_tmpIssueYear,_tmpIssueMonth,_tmpIssueDay,_tmpExpiryYear,_tmpExpiryMonth,_tmpExpiryDay,_tmpNotes,_tmpIsFavorite,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @Override
  public Flow<List<DocumentEntity>> searchDocuments(final String query) {
    final String _sql = "SELECT * FROM documents WHERE title LIKE '%' || ? || '%' OR issuedBy LIKE '%' || ? || '%'";
    final RoomSQLiteQuery _statement = RoomSQLiteQuery.acquire(_sql, 2);
    int _argIndex = 1;
    _statement.bindString(_argIndex, query);
    _argIndex = 2;
    _statement.bindString(_argIndex, query);
    return CoroutinesRoom.createFlow(__db, false, new String[] {"documents"}, new Callable<List<DocumentEntity>>() {
      @Override
      @NonNull
      public List<DocumentEntity> call() throws Exception {
        final Cursor _cursor = DBUtil.query(__db, _statement, false, null);
        try {
          final int _cursorIndexOfId = CursorUtil.getColumnIndexOrThrow(_cursor, "id");
          final int _cursorIndexOfTitle = CursorUtil.getColumnIndexOrThrow(_cursor, "title");
          final int _cursorIndexOfDocumentType = CursorUtil.getColumnIndexOrThrow(_cursor, "documentType");
          final int _cursorIndexOfDocumentNumber = CursorUtil.getColumnIndexOrThrow(_cursor, "documentNumber");
          final int _cursorIndexOfIssuedBy = CursorUtil.getColumnIndexOrThrow(_cursor, "issuedBy");
          final int _cursorIndexOfIssueYear = CursorUtil.getColumnIndexOrThrow(_cursor, "issueYear");
          final int _cursorIndexOfIssueMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "issueMonth");
          final int _cursorIndexOfIssueDay = CursorUtil.getColumnIndexOrThrow(_cursor, "issueDay");
          final int _cursorIndexOfExpiryYear = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryYear");
          final int _cursorIndexOfExpiryMonth = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryMonth");
          final int _cursorIndexOfExpiryDay = CursorUtil.getColumnIndexOrThrow(_cursor, "expiryDay");
          final int _cursorIndexOfNotes = CursorUtil.getColumnIndexOrThrow(_cursor, "notes");
          final int _cursorIndexOfIsFavorite = CursorUtil.getColumnIndexOrThrow(_cursor, "isFavorite");
          final int _cursorIndexOfCreatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "createdAt");
          final int _cursorIndexOfUpdatedAt = CursorUtil.getColumnIndexOrThrow(_cursor, "updatedAt");
          final List<DocumentEntity> _result = new ArrayList<DocumentEntity>(_cursor.getCount());
          while (_cursor.moveToNext()) {
            final DocumentEntity _item;
            final long _tmpId;
            _tmpId = _cursor.getLong(_cursorIndexOfId);
            final String _tmpTitle;
            _tmpTitle = _cursor.getString(_cursorIndexOfTitle);
            final String _tmpDocumentType;
            _tmpDocumentType = _cursor.getString(_cursorIndexOfDocumentType);
            final String _tmpDocumentNumber;
            if (_cursor.isNull(_cursorIndexOfDocumentNumber)) {
              _tmpDocumentNumber = null;
            } else {
              _tmpDocumentNumber = _cursor.getString(_cursorIndexOfDocumentNumber);
            }
            final String _tmpIssuedBy;
            if (_cursor.isNull(_cursorIndexOfIssuedBy)) {
              _tmpIssuedBy = null;
            } else {
              _tmpIssuedBy = _cursor.getString(_cursorIndexOfIssuedBy);
            }
            final Integer _tmpIssueYear;
            if (_cursor.isNull(_cursorIndexOfIssueYear)) {
              _tmpIssueYear = null;
            } else {
              _tmpIssueYear = _cursor.getInt(_cursorIndexOfIssueYear);
            }
            final Integer _tmpIssueMonth;
            if (_cursor.isNull(_cursorIndexOfIssueMonth)) {
              _tmpIssueMonth = null;
            } else {
              _tmpIssueMonth = _cursor.getInt(_cursorIndexOfIssueMonth);
            }
            final Integer _tmpIssueDay;
            if (_cursor.isNull(_cursorIndexOfIssueDay)) {
              _tmpIssueDay = null;
            } else {
              _tmpIssueDay = _cursor.getInt(_cursorIndexOfIssueDay);
            }
            final Integer _tmpExpiryYear;
            if (_cursor.isNull(_cursorIndexOfExpiryYear)) {
              _tmpExpiryYear = null;
            } else {
              _tmpExpiryYear = _cursor.getInt(_cursorIndexOfExpiryYear);
            }
            final Integer _tmpExpiryMonth;
            if (_cursor.isNull(_cursorIndexOfExpiryMonth)) {
              _tmpExpiryMonth = null;
            } else {
              _tmpExpiryMonth = _cursor.getInt(_cursorIndexOfExpiryMonth);
            }
            final Integer _tmpExpiryDay;
            if (_cursor.isNull(_cursorIndexOfExpiryDay)) {
              _tmpExpiryDay = null;
            } else {
              _tmpExpiryDay = _cursor.getInt(_cursorIndexOfExpiryDay);
            }
            final String _tmpNotes;
            if (_cursor.isNull(_cursorIndexOfNotes)) {
              _tmpNotes = null;
            } else {
              _tmpNotes = _cursor.getString(_cursorIndexOfNotes);
            }
            final boolean _tmpIsFavorite;
            final int _tmp;
            _tmp = _cursor.getInt(_cursorIndexOfIsFavorite);
            _tmpIsFavorite = _tmp != 0;
            final long _tmpCreatedAt;
            _tmpCreatedAt = _cursor.getLong(_cursorIndexOfCreatedAt);
            final long _tmpUpdatedAt;
            _tmpUpdatedAt = _cursor.getLong(_cursorIndexOfUpdatedAt);
            _item = new DocumentEntity(_tmpId,_tmpTitle,_tmpDocumentType,_tmpDocumentNumber,_tmpIssuedBy,_tmpIssueYear,_tmpIssueMonth,_tmpIssueDay,_tmpExpiryYear,_tmpExpiryMonth,_tmpExpiryDay,_tmpNotes,_tmpIsFavorite,_tmpCreatedAt,_tmpUpdatedAt);
            _result.add(_item);
          }
          return _result;
        } finally {
          _cursor.close();
        }
      }

      @Override
      protected void finalize() {
        _statement.release();
      }
    });
  }

  @NonNull
  public static List<Class<?>> getRequiredConverters() {
    return Collections.emptyList();
  }
}
