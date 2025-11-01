package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$drawable.C01903;

/* loaded from: classes8.dex */
public final class IPQ extends C1H4 {
    public FbUserSession A00;
    public C2JG A01;
    public C23105AxC A02;
    public C34415GQg A03;
    public boolean A04;

    private final C0MK A05(InterfaceC30055E6s interfaceC30055E6s) {
        int iValueOf;
        int i;
        int iValueOf2;
        int i2;
        int i3;
        int i4;
        if (interfaceC30055E6s instanceof C25806CDs) {
            iValueOf = 2132018602;
            iValueOf2 = 2132024223;
            i2 = 2132029576;
        } else if (interfaceC30055E6s instanceof EC6) {
            int iOrdinal = ((EC6) interfaceC30055E6s).Amm().ordinal();
            if (iOrdinal != 4) {
                if (iOrdinal == 2) {
                    i4 = 2132022348;
                } else if (iOrdinal != 5) {
                    i4 = 2132022341;
                } else {
                    iValueOf = 2132022347;
                    i3 = 2132022346;
                }
                iValueOf = Integer.valueOf(i4);
                i3 = 2132022340;
            } else {
                iValueOf = 2132022351;
                i3 = 2132022350;
            }
            iValueOf2 = Integer.valueOf(i3);
            i2 = 2132031826;
        } else {
            if (interfaceC30055E6s instanceof EC4) {
                iValueOf = 2132018602;
                i = 2132030922;
                if (this.A01 == null) {
                    iValueOf2 = 2132030922;
                    i2 = 2132024219;
                }
            } else {
                iValueOf = 2132018602;
                i = 2132024224;
                if (interfaceC30055E6s instanceof C25812CDy) {
                    i = 2132021817;
                }
            }
            iValueOf2 = Integer.valueOf(i);
            i2 = 2132019734;
        }
        return new C0MK(iValueOf, iValueOf2, Integer.valueOf(i2));
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C25812CDy c25812CDy;
        Float fValueOf;
        C24750yX.A0G(c479229a, 0);
        C2JI.A00(c479229a, new C50888OgQ(this, 27), AbstractC22352AkD.A1a());
        InterfaceC30055E6s interfaceC30055E6s = (InterfaceC30055E6s) AbstractC41083Jbs.A00(this.A02.A07, c479229a);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C50888OgQ(interfaceC30055E6s, 28));
        C41681s6 c41681s6 = c479229a.A06;
        C29Y c29y = C29X.A02;
        EnumC41571rt enumC41571rt = EnumC41571rt.A29;
        int iA00 = JCW.A00(enumC41571rt, c41681s6);
        Integer num = C0RG.A00;
        C25471Bx9 c25471Bx9A2N = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(AbstractC165637oT.A0R(AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(num, new C480229l(iA00), 2)), C0RG.A0N, 2, true), new KA0(new HU7(6), -16777216, -16777216, AbstractC22358AkJ.A08()));
        boolean z = interfaceC30055E6s instanceof EC4;
        C27295CsA c27295CsA = z ? new C27295CsA(C41681s6.A00(c41681s6), (EC4) interfaceC30055E6s) : null;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        JWT jwt = new JWT(AbstractC480029j.A08(c2h4A0V, AnonymousClass001.A01(A05(interfaceC30055E6s).first)), null, num);
        C2JG c2jg = this.A01;
        JW1 jw1 = new JW1((c2jg == null && z && c27295CsA != null) ? AbstractC22356AkH.A0t(c2h4A0V, c27295CsA.A01, c27295CsA.A00, 2132020701) : AbstractC480029j.A08(c2h4A0V, AnonymousClass001.A01(A05(interfaceC30055E6s).second)), null);
        Integer num2 = C0RG.A01;
        c2h4A0V.A00(new C38565IQg(CallerContext.A08, enumC41571rt, null, EnumC39869IwE.A03, new K7E(AbstractC480029j.A07(c2h4A0V, C01903.barcelona_assets_threads_icon), CallerContext.A0B("ThreadsMiniDownloaderComponent"), EnumC40083Izx.A09, EnumC39734Iu3.A03, AbstractC10760Rg.A0V("res:/", C01903.barcelona_assets_threads_icon), AbstractC480029j.A08(c2h4A0V, 2132018602)), new K7B(null, EnumC39762IuV.A03, (c2jg == null && z) ? EnumC39829Iva.A02 : EnumC39829Iva.A06, num, AbstractC480029j.A08(c2h4A0V, AnonymousClass001.A01(A05(interfaceC30055E6s).third)), new C22394Aku(7, c41681s6, this, interfaceC30055E6s)), jw1, jwt, null, null, num2, num, num, num, null, null, true));
        if ((interfaceC30055E6s instanceof C25812CDy) && (c25812CDy = (C25812CDy) interfaceC30055E6s) != null && (fValueOf = Float.valueOf(c25812CDy.A00())) != null) {
            c2jgA00.A03(fValueOf);
        }
        if (interfaceC30055E6s instanceof C25806CDs) {
            c2jgA00.A03(Float.valueOf(1.0f));
        }
        if (this.A01 != null || !z) {
            BZ8 bz8A05 = C25471Bx9.A05(c41681s6);
            bz8A05.A00.A01 = 8;
            Context context = c41681s6.A0C;
            EnumC41571rt enumC41571rt2 = EnumC41571rt.A1b;
            C41611rx c41611rx = C41601rw.A02;
            bz8A05.A00.A06 = new int[]{c41611rx.A03(context, enumC41571rt2)};
            bz8A05.A00.A02 = c41611rx.A03(context, EnumC41571rt.A1d);
            bz8A05.A2Q(AbstractC22358AkJ.A02(c2jgA00));
            bz8A05.A0r(10.0f);
            bz8A05.A0q(93.0f);
            bz8A05.A00.A05 = true;
            bz8A05.A28("android.widget.ProgressBar");
            c25471Bx9A2N = bz8A05.A2N();
        }
        return AbstractC36439HSu.A0R(c25471Bx9A2N, c41681s6, c2h4A0V, c29xA0d);
    }
}
