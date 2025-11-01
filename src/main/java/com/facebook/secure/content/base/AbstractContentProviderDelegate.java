package com.facebook.secure.content.base;

import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import p000X.AbstractC10760Rg;
import p000X.AbstractC18130li;
import p000X.AnonymousClass001;
import p000X.C0CT;
import p000X.C0H5;
import p000X.C0LV;
import p000X.C0OW;
import p000X.C0OX;
import p000X.C0Z3;
import p000X.C0n7;
import p000X.C14Y;
import p000X.C24750yX;

/* loaded from: classes.dex */
public abstract class AbstractContentProviderDelegate extends C0LV {
    public final AtomicBoolean A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractContentProviderDelegate(C0Z3 c0z3) {
        super(c0z3);
        C24750yX.A0G(c0z3, 1);
        this.A00 = new AtomicBoolean();
        A04("onCreate");
        A03();
    }

    @Override // p000X.C0LV
    public final int A0C(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        C24750yX.A0G(uri, 0);
        A04("update");
        A05("update");
        try {
            A02();
            return A0U(uri, contentValues, str, strArr);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final int A0D(Uri uri, String str, String[] strArr) {
        C24750yX.A0G(uri, 0);
        A04("delete");
        A05("delete");
        try {
            A02();
            return A0V(uri, str, strArr);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final Cursor A0H(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C24750yX.A0G(uri, 0);
        A04("query");
        A05("query");
        try {
            A01();
            return A0X(uri, strArr, str, strArr2, str2);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final Cursor A0I(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        C24750yX.A0G(uri, 0);
        A04("query");
        A05("query");
        try {
            A01();
            return A0X(uri, strArr, str, strArr2, str2);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final Uri A0J(Uri uri, ContentValues contentValues) {
        C24750yX.A0G(uri, 0);
        A04("insert");
        A05("insert");
        try {
            A02();
            return A0Y(uri, contentValues);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final Bundle A0K(String str, String str2, Bundle bundle) {
        C24750yX.A0G(str, 0);
        A04("call");
        A05("call");
        try {
            A02();
            return A0Z(bundle, str);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final String A0M(Uri uri) {
        C24750yX.A0G(uri, 0);
        A04("getType");
        A05("getType");
        try {
            A01();
            return A0a(uri);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final void A0Q(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        A04("onConfigurationChanged");
        try {
            if (this.A00.get()) {
                super.A0Q(configuration);
            }
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final ContentProviderResult[] A0S(ArrayList arrayList) {
        C24750yX.A0G(arrayList, 0);
        A04("applyBatch");
        A05("applyBatch");
        try {
            A02();
            ContentProviderResult[] contentProviderResultArrA0F = super.A00.A0F(arrayList);
            C24750yX.A0C(contentProviderResultArrA0F);
            return contentProviderResultArrA0F;
        } finally {
            A03();
        }
    }

    public abstract int A0U(Uri uri, ContentValues contentValues, String str, String[] strArr);

    public abstract int A0V(Uri uri, String str, String[] strArr);

    public abstract Cursor A0X(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    public abstract Uri A0Y(Uri uri, ContentValues contentValues);

    public abstract String A0a(Uri uri);

    public abstract boolean A0e();

    public static final void A03() {
        C0CT.A00(512L, -623279417);
    }

    private final void A04(String str) {
        if (Systrace.A0F(512L)) {
            C0CT.A01(512L, AbstractC10760Rg.A0b(AnonymousClass001.A0X(this), str, '.'), 1009194527);
        }
    }

    private final void A05(String str) {
        C0OX c0ox = C0OW.A00;
        if (c0ox.A00.isEmpty()) {
            return;
        }
        Context context = super.A00.getContext();
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe("%s/%s", context.getPackageName(), AnonymousClass001.A0Y(this));
        C0H5 c0h5A00 = null;
        try {
            c0h5A00 = C0H5.A00(context, C0n7.A00().A00);
        } catch (SecurityException unused) {
        }
        if (c0h5A00 == null) {
            c0ox.A00(context, strLocaleSafe, str);
            return;
        }
        String strA05 = c0h5A00.A05();
        C24750yX.A0C(strA05);
        c0ox.A01(context, strLocaleSafe, str, c0h5A00.toString(), strA05);
    }

    @Override // p000X.C0LV
    public final void A0N() {
        A04("onLowMemory");
        try {
            if (this.A00.get()) {
                super.A0N();
            }
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final void A0O() {
        A04("shutdown");
        A03();
    }

    @Override // p000X.C0LV
    public final void A0P(int i) {
        A04("onTrimMemory");
        try {
            if (this.A00.get()) {
                super.A0P(i);
            }
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final boolean A0R() {
        A04("isTemporary");
        try {
            A01();
            return super.A00.A0E();
        } finally {
            A03();
        }
    }

    public void A0b() {
    }

    public final void A0c() {
        AtomicBoolean atomicBoolean = this.A00;
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                A0b();
                atomicBoolean.set(true);
            }
        }
    }

    private final void A01() {
        A0c();
        if (Binder.getCallingUid() == Process.myUid() && Binder.getCallingPid() == Process.myPid()) {
            return;
        }
        Set<String> setA00 = C14Y.A00().A00();
        if (!(setA00 instanceof Collection) || !setA00.isEmpty()) {
            for (String str : setA00) {
                String name = getClass().getName();
                C24750yX.A0C(name);
                if (AbstractC18130li.A0V(name, str, false)) {
                    throw AbstractC10760Rg.A07(super.A00, "Content Provider blocked by kill switch for ", name);
                }
            }
        }
        if (A0d()) {
            return;
        }
        throw AbstractC10760Rg.A07(super.A00, "Component access not allowed for ", AnonymousClass001.A0Y(this));
    }

    private final void A02() {
        A0c();
        if (Binder.getCallingUid() == Process.myUid() && Binder.getCallingPid() == Process.myPid()) {
            return;
        }
        Set<String> setA00 = C14Y.A00().A00();
        if (!(setA00 instanceof Collection) || !setA00.isEmpty()) {
            for (String str : setA00) {
                String name = getClass().getName();
                C24750yX.A0C(name);
                if (AbstractC18130li.A0V(name, str, false)) {
                    throw AbstractC10760Rg.A07(super.A00, "Content Provider blocked by kill switch for ", name);
                }
            }
        }
        if (A0e()) {
            return;
        }
        throw AbstractC10760Rg.A07(super.A00, "Component access not allowed for ", AnonymousClass001.A0Y(this));
    }

    @Override // p000X.C0LV
    public final int A0E(Uri uri, ContentValues[] contentValuesArr) {
        C24750yX.A0I(uri, contentValuesArr);
        A04("bulkInsert");
        A05("bulkInsert");
        try {
            A02();
            return super.A00.A02(uri, contentValuesArr);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final AssetFileDescriptor A0F(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("openAssetFile");
        A05("openAssetFile");
        try {
            if (AbstractC18130li.A0V(str, "w", false)) {
                A02();
            } else {
                A01();
            }
            return super.A00.A03(uri, str);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final AssetFileDescriptor A0G(Uri uri, String str, Bundle bundle) {
        C24750yX.A0I(uri, str);
        A04("openTypedAssetFile");
        A05("openTypedAssetFile");
        try {
            A01();
            return A0W(uri, str, bundle);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final ParcelFileDescriptor A0L(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("openFile");
        A05("openFile");
        try {
            if (AbstractC18130li.A0V(str, "w", false)) {
                A02();
            } else {
                A01();
            }
            return super.A00.A06(uri, str);
        } finally {
            A03();
        }
    }

    @Override // p000X.C0LV
    public final String[] A0T(Uri uri, String str) {
        C24750yX.A0I(uri, str);
        A04("getStreamTypes");
        A05("getStreamTypes");
        try {
            A01();
            return null;
        } finally {
            A03();
        }
    }

    public AssetFileDescriptor A0W(Uri uri, String str, Bundle bundle) {
        return super.A0G(uri, str, bundle);
    }

    public boolean A0d() {
        return A0e();
    }

    public Bundle A0Z(Bundle bundle, String str) {
        return null;
    }
}
