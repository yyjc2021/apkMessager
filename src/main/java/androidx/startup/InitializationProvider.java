package androidx.startup;

import android.content.ComponentName;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageItemInfo;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.net.Uri;
import p000X.AbstractC12320Yq;
import p000X.AbstractC12330Yr;
import p000X.AnonymousClass001;
import p000X.C0Yl;
import p000X.C12310Yp;

/* loaded from: classes.dex */
public class InitializationProvider extends ContentProvider {
    @Override // android.content.ContentProvider
    public final int delete(Uri uri, String str, String[] strArr) {
        throw AnonymousClass001.A0P("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final String getType(Uri uri) {
        throw AnonymousClass001.A0P("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Uri insert(Uri uri, ContentValues contentValues) {
        throw AnonymousClass001.A0P("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        throw AnonymousClass001.A0P("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        throw AnonymousClass001.A0P("Not allowed.");
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
        Context context = getContext();
        if (context == null) {
            throw new C12310Yp("Context cannot be null");
        }
        if (context.getApplicationContext() == null) {
            return true;
        }
        C0Yl c0YlA00 = C0Yl.A00(context);
        Class<?> cls = getClass();
        try {
            try {
                AbstractC12320Yq.A01("Startup");
                Context context2 = c0YlA00.A00;
                c0YlA00.discoverAndInitialize(((PackageItemInfo) context2.getPackageManager().getProviderInfo(new ComponentName(context2, cls), 128)).metaData);
                return true;
            } catch (PackageManager.NameNotFoundException e) {
                throw new C12310Yp(e);
            }
        } finally {
            AbstractC12330Yr.A00();
        }
    }
}
