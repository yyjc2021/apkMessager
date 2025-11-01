package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;

/* renamed from: X.5xu */
/* loaded from: classes4.dex */
public final class C126735xu {
    public final C273418w A00;
    public final C273418w A01;
    public final C1Ae A02;

    public C126735xu(C1Ae c1Ae) {
        this.A02 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A00 = C273318u.A03(interfaceC76673fl, 67372);
        this.A01 = C273318u.A03(interfaceC76673fl, 67373);
    }

    public static final int A00(Context context, ThreadThemeInfo threadThemeInfo) {
        int i;
        return (threadThemeInfo == null || (i = threadThemeInfo.A08) == 0) ? C0DE.A01(context, R.attr._name_removed__res_0x7f04023a, context.getColor(C01872._name_removed__res_0x7f1802a5)) : i;
    }

    public final int A01(Context context, FbUserSession fbUserSession, ThreadSummary threadSummary) {
        C24750yX.A0I(fbUserSession, context);
        if (threadSummary == null) {
            return C0DE.A01(context, R.attr._name_removed__res_0x7f04023a, context.getColor(C01872._name_removed__res_0x7f1802a5));
        }
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        C273418w.A0G(this.A01);
        CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
        C24750yX.A0C(compositeThreadThemeInfoAfc);
        return A00(context, C113965Wh.A00(migColorSchemeA0Y, compositeThreadThemeInfoAfc));
    }

    public final int A02(ThreadSummary threadSummary) {
        if (threadSummary == null) {
            return 0;
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC93744aC.A0f(this.A02, 66203);
        C273418w.A0G(this.A01);
        CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
        C24750yX.A0C(compositeThreadThemeInfoAfc);
        ThreadThemeInfo threadThemeInfoA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoAfc);
        if (threadThemeInfoA00 != null) {
            return threadThemeInfoA00.A08;
        }
        return 0;
    }
}
