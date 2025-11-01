package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXB implements InterfaceC164487mG {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C273418w A03;
    public C41681s6 A04;
    public C89744Gn A05;
    public LithoView A06;
    public ThreadKey A07;
    public BOZ A08;
    public C27461CvV A09;
    public Capabilities A0A;
    public C146356sR A0B;
    public C147186tn A0C;

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        C147186tn c147186tn = this.A0C;
        C1510871g c1510871g = new C1510871g();
        c1510871g.A00("");
        c1510871g.A03 = false;
        c1510871g.A05 = false;
        InterfaceC21900AcK[] interfaceC21900AcKArr = (InterfaceC21900AcK[]) AbstractC12100Xa.A0j(AbstractC16250gj.A1E(c147186tn, new AnonymousClass705(c1510871g), new C70B(AnonymousClass707.A00(this.A00), false, false, false))).toArray(new InterfaceC21900AcK[0]);
        interfaceC1518978u.Cw5((InterfaceC21900AcK[]) Arrays.copyOf(interfaceC21900AcKArr, interfaceC21900AcKArr.length));
    }

    @Override // p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        C147326u3 c147326u3 = new C147326u3(new C147306u1());
        C147236tu c147236tuA00 = DXS.A00();
        c147236tuA00.A02(this.A01);
        c147236tuA00.A04(this.A0B);
        c147236tuA00.A03(this.A07);
        c147236tuA00.A01();
        C147296u0 c147296u0 = new C147296u0(c147236tuA00);
        C148306vn c148306vn = new C148306vn();
        c148306vn.A02((C148316vo) C273418w.A0D(this.A02));
        FbUserSession fbUserSession = this.A01;
        c148306vn.A00(fbUserSession);
        Context context = this.A00;
        BOZ boz = this.A08;
        C27461CvV c27461CvV = this.A09;
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        C18O.A1M(boz, 3, c27461CvV);
        DWt dWt = new DWt();
        dWt.A00 = context;
        dWt.A01 = fbUserSession;
        dWt.A02 = boz;
        dWt.A03 = c27461CvV;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c148306vn.A01(dWt);
        c148306vn.A06 = new C148686wR((InterfaceC163907lG) C273418w.A0D(this.A03));
        c148306vn.A07 = new C148706wT(this.A07);
        InterfaceC164527mK[] interfaceC164527mKArr = (InterfaceC164527mK[]) AbstractC16250gj.A1E(c147326u3, c147296u0, new C148726wV(c148306vn)).toArray(new InterfaceC164527mK[0]);
        c146856tG.A00((InterfaceC164527mK[]) Arrays.copyOf(interfaceC164527mKArr, interfaceC164527mKArr.length));
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A0A;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        LithoView lithoView = this.A06;
        C146356sR c146356sR = this.A0B;
        BOZ boz = this.A08;
        C89744Gn c89744Gn = this.A05;
        AbstractC22363AkO.A1U(lithoView, c146356sR, boz, c89744Gn);
        AJ5 aj5 = new AJ5();
        aj5.A01 = lithoView;
        aj5.A03 = c146356sR;
        aj5.A02 = boz;
        aj5.A00 = c89744Gn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aj5;
    }
}
