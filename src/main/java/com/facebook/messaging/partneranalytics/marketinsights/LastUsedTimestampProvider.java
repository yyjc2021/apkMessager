package com.facebook.messaging.partneranalytics.marketinsights;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.facebook.partneranalytics.marketinsights.FBLastUsedTimeJob;
import com.facebook.secure.content.delegate.FamilyContentProviderDelegate;
import p000X.AnonymousClass001;
import p000X.C0Z3;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C273418w;

/* loaded from: classes.dex */
public final class LastUsedTimestampProvider extends C0Z3 {

    /* loaded from: classes4.dex */
    public final class Impl extends FamilyContentProviderDelegate {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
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
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            MatrixCursor matrixCursor = new MatrixCursor(new String[]{"app_name", "last_used_timestamp"});
            matrixCursor.addRow(new String[]{"M4A", String.valueOf(C18O.A06(C273418w.A0B(new FBLastUsedTimeJob().A01), FBLastUsedTimeJob.A02))});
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
    }
}
