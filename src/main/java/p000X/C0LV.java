package p000X;

import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import java.io.File;
import java.util.ArrayList;

/* renamed from: X.0LV */
/* loaded from: classes.dex */
public abstract class C0LV {
    public final C0Z3 A00;

    public abstract int A0C(Uri uri, ContentValues contentValues, String str, String[] strArr);

    public abstract int A0D(Uri uri, String str, String[] strArr);

    public abstract Cursor A0I(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    public abstract Uri A0J(Uri uri, ContentValues contentValues);

    public abstract String A0M(Uri uri);

    public void A0B() {
    }

    public int A0E(Uri uri, ContentValues[] contentValuesArr) {
        return this.A00.A02(uri, contentValuesArr);
    }

    public AssetFileDescriptor A0F(Uri uri, String str) {
        return this.A00.A03(uri, str);
    }

    public AssetFileDescriptor A0G(Uri uri, String str, Bundle bundle) {
        return this.A00.A04(uri, str, bundle);
    }

    public Bundle A0K(String str, String str2, Bundle bundle) {
        return this.A00.A05(str, str2, bundle);
    }

    public ParcelFileDescriptor A0L(Uri uri, String str) {
        return this.A00.A06(uri, str);
    }

    public void A0N() {
        this.A00.A08();
    }

    public void A0O() {
        this.A00.A09();
    }

    public void A0P(int i) {
        this.A00.A0A(i);
    }

    public void A0Q(Configuration configuration) {
        this.A00.A0C(configuration);
    }

    public boolean A0R() {
        return this.A00.A0E();
    }

    public ContentProviderResult[] A0S(ArrayList arrayList) {
        return this.A00.A0F(arrayList);
    }

    public String[] A0T(Uri uri, String str) {
        return this.A00.A0G(uri, str);
    }

    public C0LV(C0Z3 c0z3) {
        AbstractC24920yr.A00();
        this.A00 = c0z3;
    }

    public static File A00(ContentProvider contentProvider, Uri uri, AbstractC12480a8 abstractC12480a8) {
        return C12190Xj.A01(contentProvider.getContext()).A07(uri, Boolean.valueOf(abstractC12480a8.A01));
    }

    public Cursor A0H(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return A0I(uri, strArr, str, strArr2, str2);
    }
}
