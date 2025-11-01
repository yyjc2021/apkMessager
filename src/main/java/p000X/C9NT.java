package p000X;

import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.9NT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9NT extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C206269qQ A02;
    public C4F8 A03;
    public C4AE A04;
    public InterfaceC21914AcY A05;

    public static final String A05(InterfaceC17960lN interfaceC17960lN, InterfaceC881248q interfaceC881248q, C9NT c9nt) {
        int iNow;
        int i;
        int iNow2 = c9nt.A00 - ((int) (interfaceC17960lN.now() / 1000));
        if (iNow2 <= 0) {
            return null;
        }
        long j = iNow2;
        if (j <= 60) {
            iNow = (int) ((c9nt.A00 - ((int) (interfaceC17960lN.now() / 1000))) / 1);
            if (iNow == 0) {
                return null;
            }
            i = 2132021888;
        } else {
            long jNow = c9nt.A00 - ((int) (interfaceC17960lN.now() / 1000));
            if (j <= 3600) {
                iNow = (int) (jNow / 60);
                i = 2132021887;
            } else {
                iNow = (int) (jNow / 3600);
                i = 2132021886;
            }
        }
        return AbstractC480029j.A09(interfaceC881248q, Integer.valueOf(iNow), i);
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C273418w c273418wA0d = AbstractC93734aB.A0d();
        C1075453g c1075453gA00 = C5EN.A00(c479229a, C21741AZc.A00);
        C2JG c2jgA00 = C2JB.A00(c479229a, new HUP(9, c479229a, this));
        C2JG c2jgA002 = C2JB.A00(c479229a, new HU8(20, c273418wA0d, c479229a, this));
        C2JI.A00(c479229a, new C22534AnD(33, c273418wA0d, c2jgA002, c1075453gA00, this, c479229a), new Object[]{C0Es.A00});
        C29Y c29y = C29X.A02;
        AnonymousClass271 anonymousClass271A0c = null;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0t(C0RG.A0Y, C2GD.ABSOLUTE, 1));
        Integer num = C0RG.A00;
        C29X c29xA00 = C61672qw.A00(c29xA0d, num, 100.0f, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        if (c2jgA002.A00() != null) {
            C29X c29xA002 = C61672qw.A00(C61692qy.A01(null, num, c2jgA00.A00(), 2), C0RG.A0N, 100.0f, 0);
            long jA05 = AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014);
            C29X c29xA0M = AbstractC165637oT.A0M(C61682qx.A00(c29xA002, C0RG.A0H, 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014)), AbstractC165607oQ.A0s(C0RG.A09, 0, jA05), 0, AbstractC480029j.A05(c2h4A0V, C01882._name_removed__res_0x7f190014));
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            Drawable drawableCsA = this.A04.CsA(this.A01, this.A03);
            C41681s6 c41681s63 = c2h4A0V2.A00;
            AbstractC165607oQ.A1Q(c2h4A0V2, AbstractC165637oT.A0X(drawableCsA, c41681s63));
            C29X c29xA003 = C61682qx.A00(null, C0RG.A02, 0, AbstractC480029j.A05(c2h4A0V2, C01882._name_removed__res_0x7f190004));
            String str = (String) c2jgA002.A00();
            C206269qQ c206269qQ = this.A02;
            C29T c29t = C29T.A05;
            long jA052 = AbstractC480029j.A05(c2h4A0V2, AbstractC49822Hj.A03(c29t).textSizeResId);
            Typeface typefaceA00 = AbstractC49822Hj.A04(c29t).A00(C41681s6.A00(c206269qQ.A00));
            long jA04 = AbstractC165617oR.A04();
            C2IM c2imA0h = AbstractC165607oQ.A0h(c41681s63, str, 0);
            c2imA0h.A2z(null);
            c2imA0h.A2o(-1);
            AbstractC165637oT.A1D(c2h4A0V2, c2imA0h, 0, jA052);
            AbstractC165647oU.A0r(typefaceA00, c2h4A0V2, c2imA0h, jA04);
            c2imA0h.A30(null);
            AbstractC165647oU.A16(c2imA0h, 1, false);
            AbstractC165647oU.A17(c2imA0h, AbstractC165627oS.A07(c2h4A0V2, c2imA0h, jA04), true, false);
            c2imA0h.A2y(null);
            AbstractC49322Fi.A00(c2imA0h, c29xA003);
            c2imA0h.A2A("early_access_pill_text");
            anonymousClass271A0c = AbstractC165607oQ.A0c(c2imA0h.A2N(), c41681s62, c2h4A0V2, c29xA0M);
        }
        c2h4A0V.A00(anonymousClass271A0c);
        return C2H5.A0e(c41681s6, c2h4A0V, c29xA00);
    }
}
