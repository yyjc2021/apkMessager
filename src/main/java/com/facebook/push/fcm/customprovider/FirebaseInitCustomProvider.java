package com.facebook.push.fcm.customprovider;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.os.ConditionVariable;
import java.util.Map;
import p000X.AbstractC24920yr;
import p000X.AbstractC32261Yu;
import p000X.C02M;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C32251Yt;

/* loaded from: classes.dex */
public final class FirebaseInitCustomProvider extends C0Z3 {

    /* loaded from: classes2.dex */
    public final class Impl extends C0LV {
        public Impl(C0Z3 c0z3) {
            super(c0z3);
        }

        @Override // p000X.C0LV
        public void A0B() {
            ConditionVariable conditionVariable;
            C02M.A05("FirebaseApp.customInitStart", -699326665);
            try {
                AbstractC32261Yu.A02(new C32251Yt(this.A00.getContext()));
                Map map = AbstractC24920yr.A01;
                synchronized (map) {
                    conditionVariable = (ConditionVariable) map.get("firebase_init");
                }
                if (conditionVariable != null) {
                    conditionVariable.open();
                }
                C02M.A00(1985359469);
            } catch (Throwable th) {
                C02M.A00(-297724128);
                throw th;
            }
        }

        @Override // p000X.C0LV
        public int A0C(Uri uri, ContentValues contentValues, String str, String[] strArr) {
            return 0;
        }

        @Override // p000X.C0LV
        public int A0D(Uri uri, String str, String[] strArr) {
            return 0;
        }

        @Override // p000X.C0LV
        public Cursor A0I(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
            return null;
        }

        @Override // p000X.C0LV
        public Uri A0J(Uri uri, ContentValues contentValues) {
            return null;
        }

        @Override // p000X.C0LV
        public String A0M(Uri uri) {
            return null;
        }
    }

    @Override // p000X.C0Z3
    public boolean A0D() {
        Map map = AbstractC24920yr.A01;
        synchronized (map) {
            if (!map.containsKey("firebase_init")) {
                map.put("firebase_init", new ConditionVariable());
            }
        }
        return true;
    }
}
