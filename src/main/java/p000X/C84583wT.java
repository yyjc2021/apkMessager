package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.threadview.theme.custom.model.GradientBackground;
import com.facebook.xapp.messaging.threadview.theme.custom.model.ThreadThemeInfo;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.Map;

/* renamed from: X.3wT */
/* loaded from: classes3.dex */
public final class C84583wT {
    public final C273418w A01 = C273318u.A00(67388);
    public final C273418w A00 = C273518x.A00(67891);

    public static final int A00(MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        int i;
        C24750yX.A0G(migColorScheme, 1);
        return (threadThemeInfo == null || (i = threadThemeInfo.A0O) == 0) ? migColorScheme.BHB() : i;
    }

    public static final C169397vs A01(ThreadThemeInfo threadThemeInfo) {
        int i;
        int i2;
        if (threadThemeInfo == null || (i = threadThemeInfo.A0B) == 0 || (i2 = threadThemeInfo.A0A) == 0) {
            return null;
        }
        return new C169397vs(i, i2);
    }

    public static final C169397vs A02(ThreadThemeInfo threadThemeInfo) {
        int i;
        int i2;
        if (threadThemeInfo == null || (i = threadThemeInfo.A0G) == 0 || (i2 = threadThemeInfo.A0F) == 0) {
            return null;
        }
        return new C169397vs(i, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int A03(MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        int i;
        int i2;
        if (threadThemeInfo != null && (i2 = threadThemeInfo.A05) != 0) {
            return i2;
        }
        ImmutableList immutableListA06 = A06(migColorScheme, threadThemeInfo);
        int size = immutableListA06.size();
        if (size > 0) {
            int i3 = size - 1;
            Number number = (Number) immutableListA06.get(i3);
            if (number == null || number.intValue() != 0) {
                E e = immutableListA06.get(i3);
                C24750yX.A0C(e);
                return ((Number) e).intValue();
            }
        }
        return (threadThemeInfo == null || (i = threadThemeInfo.A08) == 0) ? migColorScheme.AjM() : i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int A04(MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        int i;
        Number number;
        int i2;
        C24750yX.A0G(migColorScheme, 2);
        if (threadThemeInfo != null && (i2 = threadThemeInfo.A0P) != 0) {
            return i2;
        }
        ImmutableList immutableListA06 = A06(migColorScheme, threadThemeInfo);
        if (immutableListA06.isEmpty() || ((number = (Number) immutableListA06.get(0)) != null && number.intValue() == 0)) {
            return (threadThemeInfo == null || (i = threadThemeInfo.A08) == 0) ? migColorScheme.AjM() : i;
        }
        E e = immutableListA06.get(0);
        C24750yX.A0C(e);
        return ((Number) e).intValue();
    }

    public final GradientBackground A05(FbUserSession fbUserSession, ThreadThemeInfo threadThemeInfo) {
        C24750yX.A0G(fbUserSession, 0);
        if (threadThemeInfo != null) {
            C183428kB c183428kB = (C183428kB) this.A00.A00.get();
            C0K4 c0k4 = c183428kB.A02;
            Map map = (Map) c0k4.getValue();
            Long lValueOf = Long.valueOf(threadThemeInfo.A0T);
            GradientBackground gradientBackground = (GradientBackground) map.get(lValueOf);
            if (gradientBackground != null) {
                return gradientBackground;
            }
            String str = threadThemeInfo.A0i;
            if (str != null && !AbstractC18130li.A0Q(str)) {
                try {
                    GradientBackground gradientBackground2 = (GradientBackground) ((C47P) C273418w.A0D(c183428kB.A01)).A0S(str, GradientBackground.class);
                    if (gradientBackground2 != null) {
                        ((Map) c0k4.getValue()).put(lValueOf, gradientBackground2);
                        return gradientBackground2;
                    }
                } catch (IOException e) {
                    C273418w.A06(c183428kB.A00).softReport("GradientBackgroundCache", AbstractC10760Rg.A0Z("Failed to deserialize gradient background: ", str), e);
                }
            }
        }
        return null;
    }

    public final ImmutableList A06(MigColorScheme migColorScheme, ThreadThemeInfo threadThemeInfo) {
        ImmutableList immutableListA00;
        if (threadThemeInfo == null) {
            C56762gV c56762gV = InterfaceC56752gU.A00;
            threadThemeInfo = C56762gV.A00;
        }
        C56762gV c56762gV2 = InterfaceC56752gU.A00;
        boolean zAreEqual = C24750yX.areEqual(threadThemeInfo, C56762gV.A00);
        if (threadThemeInfo.A0S == 1445431836365195L) {
            ((C866741p) this.A01.A00.get()).A00.A00.get();
        }
        if (zAreEqual) {
            ((C866741p) this.A01.A00.get()).A00.A00.get();
            C33291be c33291be = new C33291be();
            EnumC84453wE enumC84453wE = EnumC84453wE.A03;
            c33291be.A01 = enumC84453wE;
            c33291be.A00 = EnumC84453wE.A02;
            EnumC84453wE enumC84453wE2 = (EnumC84453wE) migColorScheme.CsK(c33291be.A00());
            if (enumC84453wE2 == null) {
                enumC84453wE2 = enumC84453wE;
            }
            immutableListA00 = AbstractC84463wF.A00(enumC84453wE2);
        } else {
            immutableListA00 = threadThemeInfo.A0b;
        }
        C24750yX.A0C(immutableListA00);
        return immutableListA00;
    }
}
