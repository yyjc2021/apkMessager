package p000X;

import android.content.ContentProvider;
import android.content.ContentProviderResult;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.concurrent.Semaphore;

/* renamed from: X.0Z3, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C0Z3 extends ContentProvider {
    public static String A04;
    public static volatile C0LK A05;
    public static volatile boolean A06;
    public C0LV A00;
    public volatile ProviderInfo A03;
    public boolean A02 = false;
    public Semaphore A01 = null;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r1v0 X.0Z3) */
    public static synchronized C0LV A00(C0Z3 c0z3) {
        C0LV c0lvA07;
        synchronized (c0z3) {
            if (c0z3.A02 && A04 == null) {
                A04 = AnonymousClass001.A0Y(c0z3);
            } else {
                c0z3.A02 = true;
            }
            c0lvA07 = c0z3.A00;
            if (c0lvA07 == null) {
                AbstractC24920yr.A00();
                c0lvA07 = c0z3.A07();
                c0z3.A00 = c0lvA07;
            }
        }
        return c0lvA07;
    }

    private Semaphore A01() {
        Semaphore semaphore;
        Semaphore semaphore2 = this.A01;
        if (semaphore2 != null) {
            return semaphore2;
        }
        synchronized (this) {
            semaphore = this.A01;
            if (semaphore == null) {
                A00(this);
                semaphore = new Semaphore(Integer.MAX_VALUE);
                this.A01 = semaphore;
            }
        }
        return semaphore;
    }

    public boolean A0D() {
        return false;
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(Context context, ProviderInfo providerInfo) {
        this.A03 = providerInfo;
        super.attachInfo(context, providerInfo);
        A0B(context, providerInfo);
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        if (A06) {
            super.onConfigurationChanged(configuration);
        } else {
            A00(this).A0Q(configuration);
        }
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks
    public final void onLowMemory() {
        C0LV c0lvA00;
        if (this.A00 == null || (c0lvA00 = A00(this)) == null) {
            return;
        }
        c0lvA00.A0N();
    }

    @Override // android.content.ContentProvider, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        C0LV c0lvA00;
        if (this.A00 == null || (c0lvA00 = A00(this)) == null) {
            return;
        }
        c0lvA00.A0P(i);
    }

    public final int A02(Uri uri, ContentValues[] contentValuesArr) {
        return super.bulkInsert(uri, contentValuesArr);
    }

    public final AssetFileDescriptor A03(Uri uri, String str) {
        return super.openAssetFile(uri, str);
    }

    public final AssetFileDescriptor A04(Uri uri, String str, Bundle bundle) {
        return super.openTypedAssetFile(uri, str, bundle);
    }

    public final Bundle A05(String str, String str2, Bundle bundle) {
        return super.call(str, str2, bundle);
    }

    public final ParcelFileDescriptor A06(Uri uri, String str) {
        return super.openFile(uri, str);
    }

    public C0LV A07() throws Throwable {
        try {
            return (C0LV) Class.forName(AbstractC10760Rg.A0Z(AnonymousClass001.A0Y(this), "$Impl")).getDeclaredConstructor(C0Z3.class).newInstance(this);
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException e) {
            throw new IllegalArgumentException(e);
        } catch (InvocationTargetException e2) {
            e = e2;
            Throwable cause = e.getCause();
            if (cause != null) {
                e = cause;
            }
            if (e instanceof RuntimeException) {
                throw e;
            }
            throw AnonymousClass001.A0U(e);
        }
    }

    public final boolean A0E() {
        return super.isTemporary();
    }

    public final ContentProviderResult[] A0F(ArrayList arrayList) {
        return super.applyBatch(arrayList);
    }

    public final String[] A0G(Uri uri, String str) {
        return super.getStreamTypes(uri, str);
    }

    @Override // android.content.ContentProvider
    public final ContentProviderResult[] applyBatch(ArrayList arrayList) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0S(arrayList);
    }

    @Override // android.content.ContentProvider
    public final int bulkInsert(Uri uri, ContentValues[] contentValuesArr) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0E(uri, contentValuesArr);
    }

    @Override // android.content.ContentProvider
    public final Bundle call(String str, String str2, Bundle bundle) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0K(str, str2, bundle);
    }

    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0D(uri, str, strArr);
    }

    @Override // android.content.ContentProvider
    public final String[] getStreamTypes(Uri uri, String str) {
        return A00(this).A0T(uri, str);
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        return A00(this).A0M(uri);
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0J(uri, contentValues);
    }

    @Override // android.content.ContentProvider
    public final boolean isTemporary() {
        return A00(this).A0R();
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        if (!A0D()) {
            return true;
        }
        new Thread(new Runnable() { // from class: X.0zj
            public static final String __redex_internal_original_name = "DeferredInitContentProvider$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C0Z3.A00(this.A00).A0B();
            }
        }).start();
        return true;
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openAssetFile(Uri uri, String str) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0F(uri, str);
    }

    @Override // android.content.ContentProvider
    public final ParcelFileDescriptor openFile(Uri uri, String str) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0L(uri, str);
    }

    @Override // android.content.ContentProvider
    public final AssetFileDescriptor openTypedAssetFile(Uri uri, String str, Bundle bundle) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0G(uri, str, bundle);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2, CancellationSignal cancellationSignal) {
        if (!A01().tryAcquire()) {
            A00(this);
            throw AnonymousClass001.A0P("Concurrency limiting requires a non-null implementation of emptyResultCursor()");
        }
        try {
            getContext();
            try {
                getCallingPackage();
            } catch (SecurityException unused) {
            }
            Cursor cursorA0H = A00(this).A0H(uri, strArr, str, strArr2, str2);
            if (A05 != null) {
                getContext().getApplicationInfo();
                A05.BjO(getContext(), this.A03, cursorA0H, uri);
            }
            return cursorA0H;
        } finally {
            A01().release();
        }
    }

    @Override // android.content.ContentProvider
    public final void shutdown() {
        A00(this).A0O();
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0C(uri, contentValues, str, strArr);
    }

    public final void A08() {
        super.onLowMemory();
    }

    public final void A09() {
        super.shutdown();
    }

    public final void A0A(int i) {
        super.onTrimMemory(i);
    }

    public void A0B(Context context, ProviderInfo providerInfo) {
    }

    public final void A0C(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.content.ContentProvider
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        getContext();
        try {
            getCallingPackage();
        } catch (SecurityException unused) {
        }
        return A00(this).A0I(uri, strArr, str, strArr2, str2);
    }
}
