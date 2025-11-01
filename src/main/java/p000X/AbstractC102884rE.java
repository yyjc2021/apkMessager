package p000X;

import android.app.Application;
import android.content.Context;

/* renamed from: X.4rE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC102884rE {
    static {
        C24750yX.A0C(C101804pE.A00("ProcessUtils"));
    }

    public static final boolean A00(Context context, C101944pS c101944pS) {
        C24750yX.A0G(context, 0);
        C24750yX.A0G(c101944pS, 1);
        String processName = Application.getProcessName();
        C24750yX.A0C(processName);
        String str = c101944pS.A06;
        if (str == null || str.length() == 0) {
            str = context.getApplicationInfo().processName;
        }
        return processName.equals(str);
    }
}
