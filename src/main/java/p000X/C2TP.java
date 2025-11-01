package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.collect.ImmutableSet;
import com.msys.mci.networkMCFBridgejniDispatcher;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.2TP */
/* loaded from: classes2.dex */
public final class C2TP {
    public static final Set A03 = ImmutableSet.A03(C1E9.A0e, C1E9.A0f);
    public final Context A00;
    public final C0M4 A01;
    public final C4GU A02;

    public C2TP() {
        C271818c c271818c = new C271818c(65663);
        this.A01 = c271818c;
        this.A00 = FbInjector.A00();
        C63732ub c63732ub = new C63732ub(this, 3);
        this.A02 = c63732ub;
        ((FbSharedPreferences) c271818c.get()).CmY(c63732ub, A03);
    }

    public static void A00(C2TP c2tp) {
        String strMCICreateCopyOfSandboxDomainNative = networkMCFBridgejniDispatcher.MCICreateCopyOfSandboxDomainNative();
        C0M4 c0m4 = c2tp.A01;
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd = C1E9.A0e;
        String lowerCase = "";
        C24750yX.A0G(c28051Cd, 1);
        String strA3Y = ((C19F) fbSharedPreferences).A3Y(c28051Cd, "");
        if (!"facebook.com".equals(strA3Y)) {
            lowerCase = strA3Y.toLowerCase(Locale.US);
            int length = lowerCase != null ? lowerCase.length() : 0;
            int length2 = "www.".length();
            int length3 = ".facebook.com".length();
            int length4 = ".messenger.com".length();
            if (length > length2 && lowerCase.startsWith("www.")) {
                lowerCase = lowerCase.substring(length2);
                length -= length2;
            }
            if (length > length3 && lowerCase.endsWith(".facebook.com")) {
                lowerCase = lowerCase.substring(0, lowerCase.indexOf(".facebook.com"));
            }
            if (length > length4 && lowerCase.endsWith(".messenger.com")) {
                lowerCase = lowerCase.substring(0, lowerCase.indexOf(".messenger.com"));
            }
        }
        FbSharedPreferences fbSharedPreferences2 = (FbSharedPreferences) c0m4.get();
        C28051Cd c28051Cd2 = C1E9.A0f;
        C24750yX.A0G(c28051Cd2, 1);
        String strA3Y2 = ((C19F) fbSharedPreferences2).A3Y(c28051Cd2, "default");
        if (strA3Y2.equals("default") ? TextUtils.isEmpty(lowerCase) : !strA3Y2.equals("sandbox")) {
            lowerCase = null;
        } else if (lowerCase.equals(strMCICreateCopyOfSandboxDomainNative)) {
            return;
        }
        synchronized (C2TS.class) {
            networkMCFBridgejniDispatcher.MCISetSandboxDomainNative(lowerCase);
        }
    }
}
