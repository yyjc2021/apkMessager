package com.facebook.messaging.platform;

import android.content.ContentValues;
import android.content.Context;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.secure.content.delegate.ThirdPartyContentProviderDelegate;
import java.util.Iterator;
import p000X.AbstractC33001b8;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C19p;
import p000X.C1BN;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C51W;
import p000X.InterfaceC90234Iy;

/* loaded from: classes.dex */
public final class MessengerPlatformProvider extends C0Z3 {

    public final class Impl extends ThirdPartyContentProviderDelegate {
        public static final UriMatcher A01 = new UriMatcher(-1);
        public final C273418w A00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
            this.A00 = C273518x.A00(68102);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public synchronized Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            MatrixCursor matrixCursor;
            C24750yX.A0G(uri, 0);
            if (A01.match(uri) != 1) {
                throw AnonymousClass002.A05(uri, "Unknown URI ", AnonymousClass001.A0k());
            }
            matrixCursor = new MatrixCursor(new String[]{DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY});
            Context contextA00 = FbInjector.A00();
            C24750yX.A0C(contextA00);
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) C273318u.A05(contextA00, 65552);
            FbUserSession fbUserSession = C19p.A07;
            Iterator<E> it = A01().A01(C1BN.A06(interfaceC90234Iy)).iterator();
            while (it.hasNext()) {
                matrixCursor.addRow(new Integer[]{(Integer) it.next()});
            }
            return matrixCursor;
        }

        private final C51W A01() {
            return (C51W) this.A00.A0L();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            Context context = ((C0LV) this).A00.getContext();
            C24750yX.A0C(context);
            AbstractC33001b8.A00(context);
            A01.addURI("com.facebook.orca.provider.MessengerPlatformProvider", "versions", 1);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }
    }

    @Override // p000X.C0Z3
    public C0LV A07() {
        return new Impl(this);
    }
}
