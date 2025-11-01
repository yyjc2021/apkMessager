package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.prefs.shared.FbSharedPreferences;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes9.dex */
public final class NL2 {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0094, code lost:
    
        r1 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final HashMap A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) throws PackageManager.NameNotFoundException {
        boolean z;
        if (threadKey != null) {
            A01(fbUserSession, AbstractC76793hO.A00(614), AbstractC93734aB.A15(threadKey));
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        String strA0i = C18P.A0i();
        Charset charset = AnonymousClass062.A05;
        String strA0n = AbstractC44811L6q.A0n(AbstractC93744aC.A1Z(strA0i, charset), 11);
        A01(fbUserSession, AbstractC76793hO.A00(613), strA0n);
        mapA0w.put("pkce_challenge", AbstractC44811L6q.A0n(MessageDigest.getInstance("SHA-256").digest(AbstractC93744aC.A1Z(strA0n, charset)), 11));
        String[] strArr = {"com.noshufou.android.su", "com.thirdparty.superuser", "eu.chainfire.supersu", "com.topjohnwu.magisk", "com.kingroot.kinguser", "com.kingo.root"};
        PackageManager packageManager = context.getPackageManager();
        int i = 0;
        while (true) {
            try {
                packageManager.getPackageInfo(strArr[i], 0);
                break;
            } catch (Exception unused) {
                i++;
                if (i >= 6) {
                    String[] strArr2 = {"/system/bin/su", "/system/xbin/su", "/sbin/su", "/system/app/Superuser.apk", "/system/sd/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/bin/.ext/.su"};
                    int i2 = 0;
                    while (true) {
                        if (AnonymousClass001.A1V(strArr2[i2])) {
                            break;
                        }
                        i2++;
                        if (i2 >= 8) {
                            String str = Build.TAGS;
                            if (str == null || !AbstractC18130li.A0V(str, "test-keys", false)) {
                                try {
                                    if (AbstractC44812L6r.A0y(Runtime.getRuntime().exec(new String[]{"su", "-c", "id"}).getInputStream()).readLine() != null) {
                                    }
                                } catch (Exception unused2) {
                                }
                                z = false;
                            }
                        }
                    }
                }
            }
        }
        mapA0w.put("is_rooted", String.valueOf(z));
        String strA00 = AnonymousClass000.A00(228);
        String string = Settings.Global.getString(context.getContentResolver(), strA00);
        if (string == null) {
            string = Build.MODEL;
            C24750yX.A0D(string);
        }
        mapA0w.put(strA00, string);
        return mapA0w;
    }

    public static final void A01(FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0G(str2, 2);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        C28051Cd c28051CdA00 = ((C29071Hm) C1C7.A05(fbUserSession, 131496)).A00(str);
        C48c c48cEdit = fbSharedPreferencesA0W.edit();
        c48cEdit.CkH(c28051CdA00, str2);
        c48cEdit.commit();
    }

    public final void A02(Context context, FbUserSession fbUserSession, ThreadKey threadKey, String str, List list, float f) {
        String strA0Z;
        AbstractC22360AkL.A1O(context, str);
        C182898j8 c182898j8 = (C182898j8) AbstractC272018e.A05(68409);
        HXU.A00(context);
        C49946O5f c49946O5f = new C49946O5f(new C48198Mvn());
        HashMap mapA0w = AnonymousClass001.A0w();
        HashMap mapA0w2 = AnonymousClass001.A0w();
        HashMap mapA0w3 = AnonymousClass001.A0w();
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        if (!list.isEmpty()) {
            mapA0w.put(C18M.A00(234), list);
        }
        mapA0w.put("entry_point", str);
        bitSetA1D.set(0);
        if (threadKey == null) {
            strA0Z = "";
        } else {
            strA0Z = AnonymousClass001.A0Z(threadKey, AbstractC93724aA.A00(1027), AnonymousClass001.A0k());
        }
        AbstractC44810L6p.A1L(AbstractC76793hO.A00(621), mapA0w, f);
        HashMap mapA00 = A00(context, fbUserSession, threadKey);
        if (!mapA00.isEmpty()) {
            mapA0w.put(ECE.A00(57), mapA00);
        }
        ((MobileConfigUnsafeContext) AbstractC44812L6r.A0e(c182898j8.A00)).AxI(36594126391216116L);
        if (bitSetA1D.nextClearBit(0) < 1) {
            throw AnonymousClass001.A0P("Missing Required Props");
        }
        HashMap mapA01 = C3K5.A01(mapA0w);
        String strA00 = AbstractC76793hO.A00(142);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashMap mapA0w4 = AnonymousClass001.A0w();
        mapA0w4.putAll(mapA0w3);
        L7Y.A01(context, c49946O5f, null, strA00, strA0Z, arrayListA0t, mapA0w4, mapA0w2, mapA01, 719983200);
    }
}
