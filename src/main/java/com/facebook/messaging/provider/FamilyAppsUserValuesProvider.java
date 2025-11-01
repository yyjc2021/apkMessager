package com.facebook.messaging.provider;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.content.FirstPartySecureContentProviderDelegate;
import p000X.AbstractC061404v;
import p000X.AbstractC33001b8;
import p000X.AnonymousClass001;
import p000X.C061704y;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C1082356f;
import p000X.C1CO;
import p000X.C1Ed;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C34007Fzx;
import p000X.C47996Mrm;
import p000X.G93;
import p000X.NNG;

/* loaded from: classes.dex */
public final class FamilyAppsUserValuesProvider extends C0Z3 {

    public final class Impl extends FirstPartySecureContentProviderDelegate {
        public G93 A00;
        public C1Ed A01;
        public C47996Mrm A02;
        public final C061704y A03;
        public final C273418w A04;
        public final C273418w A05;
        public final C273418w A06;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Impl(C0Z3 c0z3) {
            super(c0z3);
            C24750yX.A0G(c0z3, 1);
            this.A06 = C273318u.A00(99739);
            this.A05 = C273318u.A00(99738);
            this.A04 = C273518x.A00(132322);
            this.A03 = AbstractC061404v.A03();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            C24750yX.A0G(uri, 0);
            return A03().A01(uri, str, strArr);
        }

        private final C1082356f A01() {
            return (C1082356f) this.A05.A0L();
        }

        private final C34007Fzx A02() {
            return (C34007Fzx) this.A06.A0L();
        }

        private final NNG A03() {
            return (NNG) this.A04.A0L();
        }

        private final boolean A04() {
            C1Ed c1Ed = this.A01;
            return c1Ed != null && c1Ed.Ac4(18301568613034478L);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0V(Uri uri, String str, String[] strArr) {
            return 0;
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Uri A0Y(Uri uri, ContentValues contentValues) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public Bundle A0Z(Bundle bundle, String str) {
            G93 g93;
            return (!A04() || (g93 = this.A00) == null) ? new Bundle() : g93.A00(bundle, str);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public String A0a(Uri uri) {
            throw AnonymousClass001.A0p();
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public void A0b() {
            C34007Fzx c34007FzxA02 = A02();
            C1082356f c1082356fA01 = A01();
            C24750yX.A0K(c1082356fA01, "null cannot be cast to non-null type libraries.access.src.main.base.logging.logger.AccessLibraryLogger");
            this.A02 = new C47996Mrm(c34007FzxA02, c1082356fA01);
            C34007Fzx c34007FzxA022 = A02();
            C0Z3 c0z3 = ((C0LV) this).A00;
            Context context = c0z3.getContext();
            if (context == null) {
                throw AnonymousClass001.A0O();
            }
            this.A00 = new G93(context, c34007FzxA022);
            this.A01 = C1CO.A06();
            Context context2 = c0z3.getContext();
            C24750yX.A0C(context2);
            AbstractC33001b8.A00(context2);
        }

        @Override // com.facebook.secure.content.base.AbstractContentProviderDelegate
        public int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            return 0;
        }
    }
}
