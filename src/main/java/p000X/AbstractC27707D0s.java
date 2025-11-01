package p000X;

import android.net.Uri;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$drawable.C01892;
import kotlin.jvm.functions.Function0;

/* renamed from: X.D0s, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27707D0s {
    public static final C25479BxH A00(C41681s6 c41681s6, MigColorScheme migColorScheme, String str, Function0 function0, Function0 function02, int i, boolean z) {
        C18O.A1M(str, 0, migColorScheme);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A07 = new C78303kQ(i, i, 2048.0f, 0.6666667f);
        float f = z ? 0.5f : 1.0f;
        CallerContext callerContextA0B = CallerContext.A0B("MsgrQuicksnapBaseCardComponentProvider");
        C23989BWo c23989BWoA05 = C25479BxH.A05(c41681s6);
        Uri uriA04 = null;
        try {
            uriA04 = C0C4.A04(str);
        } catch (SecurityException | UnsupportedOperationException unused) {
        }
        InterfaceC162197iL interfaceC162197iLA01 = C5LL.A01(uriA04, null);
        C25479BxH c25479BxH = c23989BWoA05.A00;
        c25479BxH.A07 = interfaceC162197iLA01;
        c23989BWoA05.A02.set(0);
        c25479BxH.A02 = ((AbstractC88894Cm) c23989BWoA05).A02.A00.getDrawable(C01892.retry_icon);
        c23989BWoA05.A00.A03 = InterfaceC84623wX.A02;
        c23989BWoA05.A1Q(new C23014AvT(migColorScheme.B7V()));
        C42427K7d c42427K7d = new C42427K7d(function0, function02, 0);
        C25479BxH c25479BxH2 = c23989BWoA05.A00;
        c25479BxH2.A04 = c42427K7d;
        AbstractC165617oR.A1A(c23989BWoA05);
        c25479BxH2.A08 = callerContextA0B;
        c23989BWoA05.A0U(f);
        c23989BWoA05.A00.A06 = AbstractC22352AkD.A0G(c53gA0E);
        c23989BWoA05.A0R();
        AbstractC88894Cm.A01(c23989BWoA05.A02, c23989BWoA05.A03);
        c23989BWoA05.A0D();
        C25479BxH c25479BxH3 = c23989BWoA05.A00;
        C24750yX.A0C(c25479BxH3);
        return c25479BxH3;
    }

    public static final C26T A01(C41681s6 c41681s6, float f) {
        C23015AvU c23015AvU = new C23015AvU(f);
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0q(99.0f);
        c26uA00.A0b(99.0f);
        c26uA00.A0G();
        c26uA00.A1R(c23015AvU);
        return c26uA00.A00;
    }
}
