package p000X;

import android.R;
import android.content.Context;

/* renamed from: X.Fgs */
/* loaded from: classes7.dex */
public final class C32993Fgs {
    public Context A00;
    public C1SJ A01;
    public C35221fa A02;
    public C1Ae A03;
    public C273418w A04;
    public C273418w A05;
    public C34314GHu A06;
    public EFZ A07;
    public C93784aG A08;

    public final void A00(InterfaceC44278Ktz interfaceC44278Ktz) {
        String strA00 = AbstractC36434HSp.A00(128);
        C93784aG c93784aG = this.A08;
        Context context = this.A00;
        C37893Hzj c37893HzjA05 = c93784aG.A05(context);
        c37893HzjA05.A03(2132035249);
        c37893HzjA05.A0A(context.getString(2132030595));
        c37893HzjA05.A05(GUS.A00(interfaceC44278Ktz, 53), 2132021946);
        c37893HzjA05.A04(new GTO(8), R.string.cancel);
        c37893HzjA05.A01();
        this.A01.A0G("messenger_video_too_big_dialog", C18O.A0x("fromModule", strA00), true);
        C35221fa c35221fa = this.A02;
        c35221fa.A06("fromModule", strA00);
        c35221fa.A09("messenger_video_too_big_dialog", C18M.A00(31));
    }

    public final void A01(InterfaceC44278Ktz interfaceC44278Ktz, String str) {
        boolean zA1Z = AbstractC22357AkI.A1Z(str);
        C37893Hzj c37893HzjA05 = this.A08.A05(this.A00);
        c37893HzjA05.A03(2132023223);
        c37893HzjA05.A02(2132023205);
        c37893HzjA05.A0D(GUS.A00(interfaceC44278Ktz, 52), R.string.ok);
        c37893HzjA05.A01();
        this.A01.A0G("messenger_generic_video_too_big_dialog", C18O.A0x("fromModule", str), zA1Z);
        C35221fa c35221fa = this.A02;
        c35221fa.A06("fromModule", str);
        c35221fa.A09("messenger_generic_video_too_big_dialog", C18M.A00(31));
    }
}
