package com.facebook.platform.common.provider;

import android.content.ContentValues;
import android.content.UriMatcher;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.privacy.e2ee.genericimpl.store.DevicePkeKeypairStoreImplKt;
import com.facebook.secure.content.delegate.ThirdPartyContentProviderDelegate;
import java.util.Iterator;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass000;
import p000X.AnonymousClass001;
import p000X.AnonymousClass002;
import p000X.C0Z3;
import p000X.C18P;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.MjZ;

/* loaded from: classes.dex */
public final class PlatformProviderBase extends C0Z3 {

    /* loaded from: classes9.dex */
    public final class Impl extends ThirdPartyContentProviderDelegate {
        public static final UriMatcher A01 = new UriMatcher(-1);
        public final C273418w A00;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
            this.A00 = C273518x.A00(147504);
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
        public synchronized Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            MatrixCursor matrixCursor;
            C24750yX.A0G(uri, 0);
            if (A01.match(uri) != 1) {
                throw AnonymousClass002.A05(uri, AnonymousClass000.A00(54), AnonymousClass001.A0k());
            }
            matrixCursor = new MatrixCursor(new String[]{DevicePkeKeypairStoreImplKt.VERSION_JSON_KEY});
            C273418w.A0G(this.A00);
            Iterator it = MjZ.A00.iterator();
            while (it.hasNext()) {
                matrixCursor.addRow(new Integer[]{Integer.valueOf(C18P.A08(it))});
            }
            return matrixCursor;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            A01.addURI(AbstractC10760Rg.A0Z((String) C272118f.A01(131198), ".provider.PlatformProvider"), "versions", 1);
        }
    }
}
