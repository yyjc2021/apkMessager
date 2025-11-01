package com.facebook.messaging.sharekey.contentprovider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.messaging.lockbox.LockBoxStorageManager;
import com.facebook.secure.content.delegate.FbPermissionContentProviderDelegate;
import java.util.List;
import java.util.Set;
import p000X.AnonymousClass001;
import p000X.C0LV;
import p000X.C0RU;
import p000X.C0Z3;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C3E9;
import p000X.C68463Af;
import p000X.C68473Ag;
import p000X.C69743Hd;
import p000X.EnumC33821cp;
import redex.C$StoreFenceHelper;

/* loaded from: classes.dex */
public final class SecureMessagingKeyContentProvider extends C0Z3 {

    /* loaded from: classes2.dex */
    public final class Impl extends FbPermissionContentProviderDelegate {
        public C68473Ag A00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            throw AnonymousClass001.A0q("doUpdate action");
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            throw AnonymousClass001.A0q("doDelete action");
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            String strLockBoxGetLocalSecret;
            C24750yX.A0G(uri, 0);
            C68473Ag c68473Ag = this.A00;
            if (c68473Ag == null) {
                C24750yX.A0O("secureKeyShareManager");
                throw C0RU.createAndThrow();
            }
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 2) {
                return null;
            }
            String strA0w = C18N.A0w(pathSegments, 0);
            String strA0w2 = C18N.A0w(pathSegments, 1);
            C69743Hd c69743Hd = c68473Ag.A00;
            C24750yX.A0F(strA0w);
            C24750yX.A0F(strA0w2);
            C24750yX.A0G(strA0w, 0);
            C24750yX.A0G(strA0w2, 1);
            EnumC33821cp enumC33821cpA00 = C3E9.A00(strA0w);
            if (enumC33821cpA00 == null || !c69743Hd.A01.A00.contains(enumC33821cpA00) || (strLockBoxGetLocalSecret = LockBoxStorageManager.lockBoxGetLocalSecret(strA0w2, strA0w)) == null) {
                return null;
            }
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"sharedKey"});
            matrixCursor.addRow(new String[]{strLockBoxGetLocalSecret});
            return matrixCursor;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0q("doInsert action");
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0q("doGetType action");
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            Context context = ((C0LV) this).A00.getContext();
            if (context != null) {
                Set set = C69743Hd.A02;
                C68463Af c68463Af = new C68463Af();
                c68463Af.A00 = set;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LockBoxStorageManager lockBoxStorageManager = LockBoxStorageManager.INSTANCE;
                LockBoxStorageManager.initialize(context);
                C24750yX.A0G(lockBoxStorageManager, 2);
                C69743Hd c69743Hd = new C69743Hd();
                c69743Hd.A01 = c68463Af;
                c69743Hd.A00 = lockBoxStorageManager;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C68473Ag c68473Ag = new C68473Ag();
                c68473Ag.A00 = c69743Hd;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A00 = c68473Ag;
            }
        }
    }
}
