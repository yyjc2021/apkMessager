package com.facebook.abtest.p003qe.p004db;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.facebook.secure.content.delegate.SameKeyContentProviderDelegate;
import p000X.AbstractC34183GBg;
import p000X.AnonymousClass001;
import p000X.C02M;
import p000X.C0M4;
import p000X.C0Z3;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C34042G1m;
import p000X.GCQ;

/* loaded from: classes.dex */
public class QuickExperimentContentProvider extends C0Z3 {

    /* loaded from: classes7.dex */
    public class Impl extends SameKeyContentProviderDelegate {
        public GCQ A00;
        public final C0M4 A01;
        public final C0M4 A02;

        public Impl(C0Z3 c0z3) {
            super(c0z3);
            this.A02 = C271818c.A00(99407);
            this.A01 = C271918d.A00(99413);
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
            C02M.A05("QuickExperimentContentProvider.doQuery", -168647925);
            try {
                Cursor cursorA03 = this.A00.A00(uri).A03(uri, strArr, str, strArr2, str2);
                C02M.A02(-952477652);
                return cursorA03;
            } catch (Throwable th) {
                C02M.A02(-1285395435);
                throw th;
            }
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
            GCQ gcq = new GCQ();
            this.A00 = gcq;
            gcq.A01((AbstractC34183GBg) this.A01.get(), ((C34042G1m) this.A02.get()).A02, "metainfo");
        }
    }
}
