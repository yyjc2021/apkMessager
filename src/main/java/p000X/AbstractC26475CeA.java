package p000X;

import android.os.Bundle;
import com.facebook.quicklog.reliability.UserFlowLoggerImpl;

/* renamed from: X.CeA, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26475CeA {
    public static final C25711C6i A00(String str, String str2) {
        C24750yX.A0G(str, 0);
        C25711C6i c25711C6i = new C25711C6i();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("session_id", str);
        bundleA0G.putString(UserFlowLoggerImpl.SOURCE_ANNOTATION, str2);
        c25711C6i.setArguments(bundleA0G);
        return c25711C6i;
    }
}
