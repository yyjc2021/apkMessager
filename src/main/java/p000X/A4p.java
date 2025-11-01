package p000X;

import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.CompositeThreadThemeInfo;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class A4p {
    public final C273418w A01 = C273518x.A00(100097);
    public final C273418w A00 = C273518x.A00(131142);
    public final C273418w A03 = C273318u.A00(67388);
    public final C273418w A02 = C273318u.A00(67372);
    public final C273418w A04 = C273318u.A00(67373);

    public static final int A00(A4p a4p, MigColorScheme migColorScheme) {
        if (C273418w.A0K(a4p.A00)) {
            return migColorScheme.AjM();
        }
        return -16089857;
    }

    public static final int[] A01(A4p a4p, ThreadSummary threadSummary, MigColorScheme migColorScheme) {
        int iA00;
        int[] iArr;
        if (threadSummary == null) {
            iArr = new int[1];
            iA00 = A00(a4p, migColorScheme);
        } else {
            C273418w.A0G(a4p.A04);
            CompositeThreadThemeInfo compositeThreadThemeInfoAfc = threadSummary.Afc();
            C24750yX.A0C(compositeThreadThemeInfoAfc);
            ThreadThemeInfo threadThemeInfoA00 = C113965Wh.A00(migColorScheme, compositeThreadThemeInfoAfc);
            C56762gV c56762gV = InterfaceC56752gU.A00;
            if (C24750yX.areEqual(C56762gV.A00, threadThemeInfoA00)) {
                C273418w.A0G(((C866741p) C273418w.A0D(a4p.A03)).A00);
            }
            ImmutableList immutableListA06 = ((C84583wT) C273418w.A0D(a4p.A02)).A06(migColorScheme, threadThemeInfoA00);
            if (!immutableListA06.isEmpty()) {
                int[] iArrA04 = C1TD.A04(immutableListA06);
                C24750yX.A0C(iArrA04);
                return iArrA04;
            }
            iA00 = threadThemeInfoA00.A08;
            if (iA00 == 0) {
                return new int[]{A00(a4p, migColorScheme)};
            }
            iArr = new int[1];
        }
        iArr[0] = iA00;
        return iArr;
    }

    public final int[] A02(MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        ImmutableList immutableListA06 = ((C84583wT) C273418w.A0D(this.A02)).A06(migColorScheme, threadThemeInfo);
        if (immutableListA06.isEmpty()) {
            return new int[]{threadThemeInfo.A08};
        }
        int[] iArrA04 = threadThemeInfo.A0o ? C1TD.A04(immutableListA06.reverse()) : C1TD.A04(immutableListA06);
        C24750yX.A0C(iArrA04);
        return iArrA04;
    }
}
