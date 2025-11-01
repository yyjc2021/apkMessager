package com.facebook.messaging.push.dedup.provider;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteQueryBuilder;
import android.net.Uri;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import p000X.AbstractC058503g;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0LV;
import p000X.C0RU;
import p000X.C0Z3;
import p000X.C105684xq;
import p000X.C18960nH;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class ClientMessagePushDedupInfoProvider extends C0Z3 {

    /* loaded from: classes4.dex */
    public final class Impl extends SameKeyContentProviderDelegate {
        public SQLiteDatabase A00;
        public final UriMatcher A01;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
            UriMatcher uriMatcher = new UriMatcher(-1);
            uriMatcher.addURI("com.facebook.katana.ClientMessagePushDedupInfoProvider", "/mutestatus", 1);
            uriMatcher.addURI("com.facebook.wakizashi.ClientMessagePushDedupInfoProvider", "/mutestatus", 1);
            uriMatcher.addURI("com.facebook.orca.ClientMessagePushDedupInfoProvider", "/mutestatus", 1);
            this.A01 = uriMatcher;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            Context context;
            ContentResolver contentResolver;
            int iUpdate = 0;
            C24750yX.A0G(uri, 0);
            if (contentValues == null) {
                C18960nH.A0E("ClientMessagePushDedupInfoProvider", "doUpdate called with null ContentValues");
            } else {
                SQLiteDatabase sQLiteDatabase = this.A00;
                if (sQLiteDatabase == null) {
                    C24750yX.A0O("writableDb");
                    throw C0RU.createAndThrow();
                }
                iUpdate = sQLiteDatabase.update("mutestatus", contentValues, str, strArr);
                if (iUpdate > 0 && (context = ((C0LV) this).A00.getContext()) != null && (contentResolver = context.getContentResolver()) != null) {
                    contentResolver.notifyChange(uri, null);
                    return iUpdate;
                }
            }
            return iUpdate;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            SQLiteDatabase sQLiteDatabase = this.A00;
            if (sQLiteDatabase != null) {
                return sQLiteDatabase.delete("mutestatus", str, strArr);
            }
            C24750yX.A0O("writableDb");
            throw C0RU.createAndThrow();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            C24750yX.A0G(uri, 0);
            SQLiteQueryBuilder sQLiteQueryBuilder = new SQLiteQueryBuilder();
            sQLiteQueryBuilder.setTables("mutestatus");
            if (this.A01.match(uri) != 1) {
                throw AnonymousClass002.A05(uri, AnonymousClass000.A00(54), AnonymousClass001.A0k());
            }
            SQLiteDatabase sQLiteDatabase = this.A00;
            if (sQLiteDatabase == null) {
                C24750yX.A0O("writableDb");
                throw C0RU.createAndThrow();
            }
            Cursor cursorQuery = sQLiteQueryBuilder.query(sQLiteDatabase, strArr, str, strArr2, null, null, str2);
            Context context = ((C0LV) this).A00.getContext();
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            cursorQuery.setNotificationUri(context.getContentResolver(), uri);
            return cursorQuery;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            C24750yX.A0G(uri, 0);
            SQLiteDatabase sQLiteDatabase = this.A00;
            if (sQLiteDatabase == null) {
                C24750yX.A0O("writableDb");
                throw C0RU.createAndThrow();
            }
            AbstractC058503g.A00(1408150873);
            long jInsertWithOnConflict = sQLiteDatabase.insertWithOnConflict("mutestatus", null, contentValues, 5);
            AbstractC058503g.A00(1896831263);
            if (jInsertWithOnConflict <= 0) {
                throw new SQLiteException(AnonymousClass001.A0Z(uri, "Failed to add a record into ", AnonymousClass001.A0k()));
            }
            Uri uriWithAppendedPath = Uri.withAppendedPath(uri, String.valueOf(jInsertWithOnConflict));
            C24750yX.A0C(uriWithAppendedPath);
            return uriWithAppendedPath;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            C24750yX.A0G(uri, 0);
            throw AnonymousClass002.A05(uri, AnonymousClass000.A00(54), AnonymousClass001.A0k());
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            Context context = ((C0LV) this).A00.getContext();
            if (context != null) {
                this.A00 = new C105684xq(context, "client_message_push_dedup_db", null, 3).getWritableDatabase();
            } else {
                C18960nH.A0E("ClientMessagePushDedupInfoProvider", "Context is null, sync db failed to initialize");
            }
        }
    }
}
