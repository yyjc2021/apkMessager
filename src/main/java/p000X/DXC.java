package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXC implements InterfaceC164487mG {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C41681s6 A03;
    public C89744Gn A04;
    public LithoView A05;
    public ThreadKey A06;
    public Capabilities A07;
    public InterfaceC163917lH A08;
    public C146356sR A09;
    public C147186tn A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        C147186tn c147186tn = this.A0A;
        C1510871g c1510871g = new C1510871g();
        c1510871g.A05 = AbstractC22363AkO.A1a(c1510871g, "");
        interfaceC1518978u.Cw5(c147186tn, new AnonymousClass705(c1510871g));
    }

    @Override // p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        C147236tu c147236tuA00 = DXS.A00();
        c147236tuA00.A02(this.A01);
        c147236tuA00.A04(this.A09);
        c147236tuA00.A03(this.A06);
        c147236tuA00.A01();
        C147296u0 c147296u0 = new C147296u0(c147236tuA00);
        AbstractC272018e.A05(68991);
        Context context = this.A00;
        NavigationTrigger navigationTriggerA03 = NavigationTrigger.A03("msgr_quicksnap_reply_composer");
        ThreadKey threadKey = this.A06;
        String str = this.A0C;
        String str2 = this.A0D;
        String str3 = this.A0B;
        String str4 = this.A0E;
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(3, str, str2, str3, str4);
        C28371DWq c28371DWq = new C28371DWq();
        c28371DWq.A00 = context;
        c28371DWq.A03 = "msgr_quicksnap_reply_composer";
        c28371DWq.A04 = str;
        c28371DWq.A05 = str2;
        c28371DWq.A02 = str3;
        c28371DWq.A06 = str4;
        c28371DWq.A01 = C273518x.A00(16426);
        C27791Ba.A00(context, 69572);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        FbUserSession fbUserSession = this.A01;
        DWu dWuA00 = DWu.A00(context, threadKey, navigationTriggerA03, c28371DWq, ImmutableList.m411of((Object) new C149926yW(fbUserSession, context)));
        C148306vn c148306vn = new C148306vn();
        c148306vn.A02((C148316vo) C273418w.A0D(this.A02));
        c148306vn.A00(fbUserSession);
        c148306vn.A01(dWuA00);
        c146856tG.A00(c147296u0, AbstractC22362AkN.A0q(threadKey, c148306vn, new InterfaceC163907lG[0]));
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A07;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        return this.A08;
    }
}
