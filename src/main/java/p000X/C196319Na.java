package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.attachment.VideoData;
import com.facebook.orca.R$dimen.C01882;
import java.util.BitSet;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Na, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C196319Na extends C1H4 {
    public static final CallerContext A07 = CallerContext.A0B("M4ReplyVideoAttachmentComponentSpec");
    public float A00;
    public FbUserSession A01;
    public C29X A02;
    public InterfaceC187048r6 A03;
    public VideoData A04;
    public C181488gO A05;
    public boolean A06;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C29X c29x = this.A02;
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A01;
        C181488gO c181488gO = this.A05;
        VideoData videoData = this.A04;
        InterfaceC187048r6 interfaceC187048r6 = this.A03;
        float f = this.A00;
        boolean z = this.A06;
        C8W9 c8w9 = (C8W9) C273318u.A05(AbstractC480329m.A00(c2h4A0V), 67071);
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c181488gO, 1);
        C53V c53vA01 = AbstractC1282962h.A01(c8w9.A00(c181488gO, true), false);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C53E c53eA06 = C53C.A06(c41681s62);
        c53eA06.A2P(videoData.A0C);
        c53eA06.A2T(A07);
        C53G c53gA0E = AbstractC165607oQ.A0E();
        ((HTF) c53gA0E).A05 = c53vA01;
        ((HTF) c53gA0E).A0A = z ? AbstractC204549nI.A00 : null;
        AbstractC165617oR.A18(c53eA06, c53gA0E);
        c53eA06.A1D(videoData.A08);
        c53eA06.A1C(videoData.A05);
        c53eA06.A0U(f);
        C1GB c1gbA0E = AbstractC165617oR.A0E(c53eA06);
        if (c53vA01 == null) {
            C65w c65wA05 = C1289865v.A05(c41681s62);
            c65wA05.A2Q(fbUserSession);
            c65wA05.A2R(c1gbA0E);
            C1289965x c1289965x = new C1289965x();
            c1289965x.A00(AbstractC165607oQ.A09(c41681s62).getDimensionPixelOffset(C01882._name_removed__res_0x7f19000a));
            C1290065y c1290065y = new C1290065y(c1289965x);
            C1289865v c1289865v = c65wA05.A01;
            c1289865v.A05 = c1290065y;
            c1289865v.A06 = null;
            c65wA05.A2P(interfaceC187048r6.BJE());
            c1gbA0E = c65wA05.A2N();
        }
        c2h4A0V.A00(c1gbA0E);
        C9PC c9pc = new C9PC();
        C195159Io c195159Io = new C195159Io(c9pc, c41681s62, 0, 0);
        c195159Io.A03 = new String[]{"fbUserSession"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(1);
        c195159Io.A02 = bitSetA1D;
        c195159Io.A01 = c9pc;
        c195159Io.A00 = c41681s62;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c9pc.A00 = fbUserSession;
        bitSetA1D.set(0);
        c195159Io.A0R();
        c195159Io.A0p(60.0f);
        c195159Io.A0a(60.0f);
        AbstractC88894Cm.A05(c195159Io.A02, c195159Io.A03, 1);
        c195159Io.A0D();
        c2h4A0V.A00(c195159Io.A01);
        return C2H5.A0Z(c41681s6, c2h4A0V, c29x);
    }
}
