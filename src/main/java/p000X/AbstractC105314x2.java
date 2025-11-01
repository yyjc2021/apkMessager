package p000X;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;

/* renamed from: X.4x2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC105314x2 {
    public static final C273418w A00 = C273318u.A00(66216);

    /* JADX WARN: Removed duplicated region for block: B:31:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A00(Context context, Uri uri) {
        String title;
        String string;
        Cursor cursorA01;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36324698790844223L)) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("ringtone_titles", 0);
            title = null;
            String string2 = sharedPreferences.getString(uri.toString(), null);
            if (string2 != null) {
                return string2;
            }
            Ringtone ringtone = RingtoneManager.getRingtone(context, uri);
            if (ringtone != null && (title = ringtone.getTitle(context)) != null) {
                sharedPreferences.edit().putString(uri.toString(), title).apply();
            }
        } else {
            title = null;
            if ("settings".equals(uri.getAuthority())) {
                if (RingtoneManager.getActualDefaultRingtoneUri(context, RingtoneManager.getDefaultType(uri)) == null) {
                    return null;
                }
            } else if (!"media".equals(uri.getAuthority())) {
                try {
                    cursorA01 = C09J.A01(context.getContentResolver(), uri, null, null, new String[]{"_display_name"}, null, 143854963);
                } catch (SecurityException unused) {
                    string = null;
                }
                if (cursorA01 != null) {
                    try {
                        string = cursorA01.moveToFirst() ? cursorA01.getString(cursorA01.getColumnIndex("_display_name")) : null;
                        if (cursorA01 != null) {
                            try {
                                cursorA01.close();
                            } catch (SecurityException unused2) {
                            }
                        }
                        if (string != null) {
                            return string;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            try {
                                C0GM.A00(cursorA01, th);
                                throw th2;
                            } catch (SecurityException unused3) {
                                string = null;
                            }
                        }
                    }
                }
            }
            if (mobileConfigUnsafeContext.Ac4(36324698790844223L)) {
                InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(A00)).ACl("Unable to get ringtone title from Settings", 794502223);
                interfaceC09250JqACl.A8c(TraceFieldType.Uri, uri.toString());
                interfaceC09250JqACl.report();
                return null;
            }
            Ringtone ringtone2 = RingtoneManager.getRingtone(context, uri);
            if (ringtone2 != null) {
                return ringtone2.getTitle(context);
            }
        }
        return title;
    }
}
