package com.facebook.phoneid;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import java.util.ArrayList;
import p000X.AnonymousClass001;
import p000X.C0FX;
import p000X.C0LV;
import p000X.C0Z3;
import p000X.C1Fy;
import p000X.C1G0;
import p000X.C1G8;
import p000X.C65592y4;

/* loaded from: classes.dex */
public abstract class DeferredInitAbstractPhoneIdProviderDelegate extends C0LV {
    public abstract C1Fy A0U();

    public abstract C1G8 A0V();

    public abstract C65592y4 A0W();

    public abstract void A0X();

    public abstract boolean A0Y();

    public abstract boolean A0Z();

    private MatrixCursor A01() {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        ArrayList arrayListA0t2 = AnonymousClass001.A0t();
        C0Z3 c0z3 = this.A00;
        c0z3.getContext();
        C1G8 c1g8A0V = A0V();
        if (c1g8A0V != null) {
            c0z3.getContext();
            if (A0Y()) {
                String str = c1g8A0V.A01;
                String str2 = c1g8A0V.A02;
                arrayListA0t.add("COL_PHONE_ID");
                arrayListA0t.add("COL_TIMESTAMP");
                arrayListA0t.add("COL_ORIGIN");
                arrayListA0t2.add(str);
                arrayListA0t2.add(Long.toString(c1g8A0V.A00));
                arrayListA0t2.add(str2);
            }
        }
        c0z3.getContext();
        C65592y4 c65592y4A0W = A0W();
        if (c65592y4A0W != null) {
            c0z3.getContext();
            if (A0Z()) {
                arrayListA0t.add("COL_SFDID");
                arrayListA0t.add("COL_SFDID_CREATION_TS");
                arrayListA0t.add("COL_SFDID_GP");
                arrayListA0t.add("COL_SFDID_GA");
                arrayListA0t2.add(c65592y4A0W.A03);
                arrayListA0t2.add(Long.toString(c65592y4A0W.A00));
                arrayListA0t2.add(c65592y4A0W.A02);
                arrayListA0t2.add(c65592y4A0W.A01);
            }
        }
        if (arrayListA0t.isEmpty()) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(AnonymousClass001.A1b(arrayListA0t));
        matrixCursor.addRow(arrayListA0t2.toArray(new String[arrayListA0t2.size()]));
        return matrixCursor;
    }

    @Override // p000X.C0LV
    public int A0C(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0LV
    public int A0D(Uri uri, String str, String[] strArr) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0LV
    public Cursor A0I(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        A0X();
        try {
            A02(this.A00.getContext());
            return A01();
        } catch (Exception e) {
            if (A0U() == null) {
                return null;
            }
            A0U().A00("AbstractPhoneIdProvider", e.getMessage(), e);
            return null;
        }
    }

    @Override // p000X.C0LV
    public Uri A0J(Uri uri, ContentValues contentValues) {
        throw AnonymousClass001.A0p();
    }

    @Override // p000X.C0LV
    public String A0M(Uri uri) {
        throw AnonymousClass001.A0p();
    }

    public DeferredInitAbstractPhoneIdProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
    }

    public static void A02(Context context) throws C0FX {
        C1G0.A00(context);
    }
}
