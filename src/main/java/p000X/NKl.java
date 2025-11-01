package p000X;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NKl {
    public static NKl A02;
    public Context A00 = null;
    public ContentObserver A01 = null;

    public NKl() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static NKl A00(Context context) {
        NKl nKl;
        synchronized (NKl.class) {
            nKl = A02;
            if (nKl == null) {
                if (C8M4.A00(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0) {
                    nKl = new NKl();
                    nKl.A00 = context;
                    LHP lhp = new LHP(null);
                    nKl.A01 = lhp;
                    context.getContentResolver().registerContentObserver(AbstractC47620MlP.A00, true, lhp);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    nKl = new NKl();
                }
                A02 = nKl;
            }
        }
        return nKl;
    }

    public static final /* synthetic */ String A01(NKl nKl, String str) throws MM5 {
        String string;
        ContentResolver contentResolver = nKl.A00.getContentResolver();
        C49898O2z c49898O2z = (C49898O2z) AbstractC47530Mjt.A00;
        if (contentResolver == null) {
            throw AnonymousClass001.A0P("ContentResolver needed with GservicesDelegateSupplier.init()");
        }
        synchronized (c49898O2z) {
            if (c49898O2z.A01 == null) {
                c49898O2z.A06.set(false);
                c49898O2z.A01 = new HashMap(16, 1.0f);
                c49898O2z.A00 = AnonymousClass001.A0S();
                contentResolver.registerContentObserver(AbstractC47620MlP.A00, true, new LHQ(c49898O2z));
            } else if (c49898O2z.A06.getAndSet(false)) {
                c49898O2z.A01.clear();
                c49898O2z.A02.clear();
                c49898O2z.A03.clear();
                c49898O2z.A04.clear();
                c49898O2z.A05.clear();
                c49898O2z.A00 = AnonymousClass001.A0S();
            }
            Object obj = c49898O2z.A00;
            if (c49898O2z.A01.containsKey(str)) {
                String strA17 = AbstractC93734aB.A17(str, c49898O2z.A01);
                return strA17 != null ? strA17 : null;
            }
            try {
                Uri uri = AbstractC47620MlP.A00;
                ContentProviderClient contentProviderClientA00 = C09J.A00(contentResolver, uri, 732460773);
                try {
                    if (contentProviderClientA00 == null) {
                        throw new MM5("Unable to acquire ContentProviderClient");
                    }
                    try {
                        Cursor cursorQuery = contentProviderClientA00.query(uri, null, null, new String[]{str}, null);
                        try {
                            if (cursorQuery == null) {
                                throw new MM5("ContentProvider query returned null cursor");
                            }
                            if (cursorQuery.moveToFirst()) {
                                string = cursorQuery.getString(1);
                                cursorQuery.close();
                                contentProviderClientA00.release();
                            } else {
                                cursorQuery.close();
                                contentProviderClientA00.release();
                                string = null;
                            }
                            if (string != null && string.equals(null)) {
                                string = null;
                            }
                            synchronized (c49898O2z) {
                                if (obj == c49898O2z.A00) {
                                    c49898O2z.A01.put(str, string);
                                }
                            }
                            if (string != null) {
                                return string;
                            }
                            return null;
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
                        throw new MM5("ContentProvider query failed", e);
                    }
                } catch (Throwable th3) {
                    contentProviderClientA00.release();
                    throw th3;
                }
            } catch (MM5 unused) {
                return null;
            }
        }
    }
}
