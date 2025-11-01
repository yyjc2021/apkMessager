package p000X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import android.util.Log;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.NKt */
/* loaded from: classes9.dex */
public final class C48692NKt {
    public static final Map A06 = ECF.A0E(0);
    public static final String[] A07 = {"key", "value"};
    public final ContentResolver A00;
    public final ContentObserver A01;
    public final Object A02;
    public final List A03;
    public final Uri A04;
    public volatile Map A05;

    public C48692NKt(ContentResolver contentResolver, Uri uri) {
        LHR lhr = new LHR(this);
        this.A01 = lhr;
        this.A02 = AnonymousClass001.A0S();
        this.A03 = AnonymousClass001.A0t();
        if (contentResolver == null) {
            throw null;
        }
        this.A00 = contentResolver;
        this.A04 = uri;
        contentResolver.registerContentObserver(uri, false, lhr);
    }

    public static final /* synthetic */ Map A00(C48692NKt c48692NKt) {
        Map mapEmptyMap;
        ContentResolver contentResolver = c48692NKt.A00;
        Uri uri = c48692NKt.A04;
        ContentProviderClient contentProviderClientA00 = C09J.A00(contentResolver, uri, -476105173);
        try {
            if (contentProviderClientA00 == null) {
                Log.w("ConfigurationContentLdr", "Unable to acquire ContentProviderClient, using default values");
                return Collections.emptyMap();
            }
            try {
                Cursor cursorQuery = contentProviderClientA00.query(uri, A07, null, null, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("ConfigurationContentLdr", "ContentProvider query returned null cursor, using default values");
                        mapEmptyMap = Collections.emptyMap();
                    } else {
                        int count = cursorQuery.getCount();
                        if (count == 0) {
                            mapEmptyMap = Collections.emptyMap();
                        } else {
                            mapEmptyMap = count <= 256 ? ECF.A0E(count) : new HashMap(count, 1.0f);
                            while (cursorQuery.moveToNext()) {
                                mapEmptyMap.put(cursorQuery.getString(0), cursorQuery.getString(1));
                            }
                            if (cursorQuery.isAfterLast()) {
                                cursorQuery.close();
                            } else {
                                Log.w("ConfigurationContentLdr", "Cursor read incomplete (ContentProvider dead?), using default values");
                                mapEmptyMap = Collections.emptyMap();
                            }
                        }
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Throwable th2) {
                            Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                        }
                    }
                    throw th;
                }
            } catch (RemoteException e) {
                Log.w("ConfigurationContentLdr", "ContentProvider query failed, using default values", e);
                mapEmptyMap = Collections.emptyMap();
            }
            return mapEmptyMap;
        } finally {
            contentProviderClientA00.release();
        }
    }
}
