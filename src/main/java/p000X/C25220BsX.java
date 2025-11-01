package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.BsX */
/* loaded from: classes6.dex */
public final class C25220BsX extends C1H4 {
    public long A00;
    public C0X0 A01;
    public EnumC131656Hr A02;
    public FbUserSession A03;
    public C21D A04;
    public C26151CUg A05;
    public MigColorScheme A06;
    public String A07;
    public Function0 A08;

    public static final C26T A05(InterfaceC881248q interfaceC881248q) {
        return C2H5.A0Q(interfaceC881248q.AgU(), AbstractC22363AkO.A0P(C61682qx.A00(null, C0RG.A00, 0, AbstractC22357AkI.A06()), C0RG.A01, 0.0f));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final C2GM A06(InterfaceC881248q interfaceC881248q, C2JG c2jg, C2JG c2jg2, int i) {
        C1GB c1gbA0Q;
        boolean z;
        boolean zA1X;
        Bs9 bs9;
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        C2GO c2goA00 = C2GL.A00(c41681s6AgU);
        List list = (List) ((C03R) c2jg2.A00()).second;
        Number number = (Number) AbstractC12100Xa.A0a(list, i);
        if (number != null) {
            C65012wz c65012wz = (C65012wz) AbstractC12100Xa.A0a((List) c2jg.A00(), number.intValue());
            if (c65012wz != null) {
                C22614AoY c22614AoY = c65012wz.A00;
                if (c22614AoY.A01 != C1CQ.CAN_REQUEST || c22614AoY.A02 == C1CQ.OUTGOING_REQUEST || c22614AoY.A08.isEmpty()) {
                    z = false;
                    Number number2 = (Number) AbstractC12100Xa.A0a(list, i);
                    int iIntValue = number2 == null ? number2.intValue() : -1;
                    C273418w c273418wA00 = C273518x.A00(101115);
                    String str = c22614AoY.A06;
                    zA1X = C18N.A1X(AbstractC93744aC.A0L(((C33823FwK) C273418w.A0D(c273418wA00)).A00), 36324840525158337L);
                    FbUserSession fbUserSession = this.A03;
                    if (zA1X) {
                        bs9 = new Bs9(fbUserSession, c65012wz, null, this.A06, C29854DzZ.A00, C29850DzV.A00, new C22608AoS(16, interfaceC881248q, this, c273418wA00), new E42(iIntValue, 3, this), new C30003E4s(i, 1, this, interfaceC881248q, c2jg, list), i, z, false, true);
                    } else {
                        MigColorScheme migColorScheme = this.A06;
                        C30003E4s c30003E4s = new C30003E4s(i, 0, this, interfaceC881248q, c2jg, list);
                        C29851DzW c29851DzW = C29851DzW.A00;
                        C29852DzX c29852DzX = C29852DzX.A00;
                        E42 e42 = new E42(iIntValue, 2, this);
                        C29853DzY c29853DzY = C29853DzY.A00;
                        C18O.A1M(fbUserSession, 1, migColorScheme);
                        AbstractC165637oT.A1O(c29851DzW, c29852DzX);
                        C24750yX.A0G(c29853DzY, 11);
                        C25124Bqr c25124Bqr = new C25124Bqr();
                        c25124Bqr.A01 = fbUserSession;
                        c25124Bqr.A02 = c65012wz;
                        c25124Bqr.A00 = i;
                        c25124Bqr.A04 = migColorScheme;
                        c25124Bqr.A0B = z;
                        c25124Bqr.A09 = c30003E4s;
                        c25124Bqr.A06 = c29851DzW;
                        c25124Bqr.A05 = c29852DzX;
                        c25124Bqr.A08 = e42;
                        c25124Bqr.A07 = c29853DzY;
                        c25124Bqr.A0A = true;
                        c25124Bqr.A03 = c22614AoY;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bs9 = c25124Bqr;
                    }
                    AbstractC138016dJ.A01(bs9, str);
                    c1gbA0Q = bs9;
                } else {
                    z = true;
                    if (!C18N.A1X(C37601jo.A00((C37601jo) C272118f.A01(66943)), 36322985100267147L)) {
                    }
                    Number number22 = (Number) AbstractC12100Xa.A0a(list, i);
                    if (number22 == null) {
                    }
                    C273418w c273418wA002 = C273518x.A00(101115);
                    String str2 = c22614AoY.A06;
                    zA1X = C18N.A1X(AbstractC93744aC.A0L(((C33823FwK) C273418w.A0D(c273418wA002)).A00), 36324840525158337L);
                    FbUserSession fbUserSession2 = this.A03;
                    if (zA1X) {
                    }
                    AbstractC138016dJ.A01(bs9, str2);
                    c1gbA0Q = bs9;
                }
            } else {
                C29Y c29y = C29X.A02;
                c1gbA0Q = C2H5.A0Q(c41681s6AgU, C61682qx.A00(null, C0RG.A00, 0, AbstractC480029j.A05(interfaceC881248q, 2132344944)));
            }
        }
        c2goA00.A2P(c1gbA0Q);
        C29Y c29y2 = C29X.A02;
        AbstractC49322Fi.A00(c2goA00, AbstractC22363AkO.A0P(null, C0RG.A01, 1.0f));
        return c2goA00.A2N();
    }

    public static void A07(C2H4 c2h4, C2JG c2jg, C2JG c2jg2, C25220BsX c25220BsX, int i) {
        c2h4.A00(A05(c2h4));
        c2h4.A00(c25220BsX.A06(c2h4, c2jg, c2jg2, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        AnonymousClass271 anonymousClass271A0K;
        C24750yX.A0G(c479229a, 0);
        C2JG c2jgA00 = C2JB.A00(c479229a, new C29102DnB(this, 4));
        C2JG c2jgA002 = C2JB.A00(c479229a, new C29102DnB(c2jgA00, 3));
        C26151CUg c26151CUg = this.A05;
        C2JI.A00(c479229a, C22496Ama.A00(c2jgA00, this, c2jgA002, 27), new Object[]{c26151CUg});
        c2jgA002.A00();
        AbstractC22352AkD.A1P(((C03R) c2jgA002.A00()).first);
        ((List) c2jgA00.A00()).size();
        AbstractC22353AkE.A0I(c26151CUg.A02).postValue(AbstractC22357AkI.A04((C03R) c2jgA002.A00()) < AbstractC22352AkD.A02(c2jgA00.A00()));
        int iA04 = AbstractC22357AkI.A04((C03R) c2jgA002.A00());
        int iA02 = AbstractC22352AkD.A02(c2jgA00.A00());
        C21D c21d = this.A04;
        C58462jc c58462jc = c21d.A00;
        if (c58462jc != null && AbstractC22353AkE.A1Y(c58462jc)) {
            float f = iA02;
            if (iA04 >= f - (0.4f * f)) {
                C33823FwK c33823FwK = (C33823FwK) C272118f.A01(101115);
                DNM dnm = new DNM(c2jgA00, this);
                Context contextA00 = AbstractC480329m.A00(c479229a);
                int iA08 = C18N.A08(AbstractC93744aC.A0L(c33823FwK.A00), 36606315501526953L);
                C1I7 c1i7 = (C1I7) AbstractC272018e.A05(67032);
                RunnableC28853Dhq runnableC28853Dhq = new RunnableC28853Dhq(contextA00, dnm, c21d, iA08);
                C1IT c1it = (C1IT) C273418w.A0D(c21d.A0A);
                c1i7.A01 = runnableC28853Dhq;
                c1i7.A03(C18M.A00(298));
                c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1it.A03(c1i7.A01(), "None");
            }
        }
        C29Y c29y = C29X.A02;
        C29X c29xA0Y = AbstractC165627oS.A0Y(null, C0RG.A0Y, new C29970E3l(45, c2jgA00, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        Number number = (Number) AbstractC12100Xa.A0K((Iterable) ((C03R) c2jgA002.A00()).second);
        if ((number != null ? number.intValue() : Integer.MAX_VALUE) >= AbstractC22352AkD.A02(c2jgA00.A00())) {
            FbUserSession fbUserSession = this.A03;
            MigColorScheme migColorScheme = this.A06;
            C24750yX.A0H(fbUserSession, 1, migColorScheme);
            C24106BaR c24106BaR = new C24106BaR();
            c24106BaR.A00 = fbUserSession;
            c24106BaR.A01 = migColorScheme;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            anonymousClass271A0K = c24106BaR;
        } else {
            C41681s6 c41681s62 = c2h4A0V.A00;
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
            A07(c2h4A0V2, c2jgA00, c2jgA002, this, 0);
            A07(c2h4A0V2, c2jgA00, c2jgA002, this, 1);
            AbstractC22359AkK.A1H(A05(c2h4A0V2), c41681s62, c2h4A0V2, c2h4A0V);
            AbstractC22353AkE.A1K(c41681s62, c2h4A0V, AbstractC165637oT.A0J(null, 16.0d, 0));
            C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
            A07(c2h4A0V3, c2jgA00, c2jgA002, this, 2);
            A07(c2h4A0V3, c2jgA00, c2jgA002, this, 3);
            anonymousClass271A0K = AbstractC22355AkG.A0K(A05(c2h4A0V3), c41681s62, c2h4A0V3);
        }
        return AbstractC165607oQ.A0Y(anonymousClass271A0K, c41681s6, c2h4A0V, c29xA0Y);
    }
}
