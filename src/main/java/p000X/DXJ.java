package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXJ implements InterfaceC163917lH {
    public C41681s6 A00;
    public LithoView A01;
    public InterfaceC78153k7 A02;
    public C21357AIn A03;
    public C146356sR A04;

    @Override // p000X.InterfaceC163917lH
    public void render(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        LifecycleOwner lifecycleOwnerAw5;
        C24750yX.A0I(c137236bs, interfaceC1518978u);
        C24750yX.A0G(capabilities, 2);
        FbUserSession fbUserSessionA0M = AbstractC93754aD.A0M(c137236bs.A00);
        LithoView lithoView = this.A01;
        C41681s6 c41681s6 = this.A00;
        C147186tn c147186tn = (C147186tn) interfaceC1518978u.AW9(C147186tn.class);
        AnonymousClass705 anonymousClass705 = (AnonymousClass705) interfaceC1518978u.AW9(AnonymousClass705.class);
        C70F c70f = (C70F) interfaceC1518978u.AW9(C70F.class);
        C70K c70k = (C70K) interfaceC1518978u.AW9(C70K.class);
        C70D c70d = (C70D) interfaceC1518978u.AW9(C70D.class);
        C70E c70e = (C70E) interfaceC1518978u.AW9(C70E.class);
        C70H c70h = (C70H) interfaceC1518978u.AW9(C70H.class);
        DX9 dx9 = (DX9) interfaceC1518978u.AW9(DX9.class);
        C70B c70b = (C70B) interfaceC1518978u.AW9(C70B.class);
        C146356sR c146356sR = this.A04;
        C21357AIn c21357AIn = this.A03;
        C24750yX.A0G(fbUserSessionA0M, 1);
        AbstractC22363AkO.A0u(2, c41681s6, c147186tn, anonymousClass705, c70f);
        AbstractC22362AkN.A1U(c70k, c70d, c70e);
        AbstractC93764aE.A15(c70h, dx9, c70b);
        AbstractC22360AkL.A1R(c146356sR, c21357AIn);
        C24850BmR c24850BmR = new C24850BmR();
        c24850BmR.A00 = fbUserSessionA0M;
        c24850BmR.A01 = c41681s6;
        c24850BmR.A05 = c137236bs;
        c24850BmR.A0E = c147186tn;
        c24850BmR.A0C = anonymousClass705;
        c24850BmR.A07 = c70f;
        c24850BmR.A03 = c70k;
        c24850BmR.A06 = c70d;
        c24850BmR.A08 = c70e;
        c24850BmR.A0A = c70h;
        c24850BmR.A0B = dx9;
        c24850BmR.A09 = c70b;
        c24850BmR.A0D = c146356sR;
        c24850BmR.A04 = c21357AIn;
        c24850BmR.A02 = capabilities;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24850BmR);
        InterfaceC78153k7 interfaceC78153k7 = this.A02;
        lithoView.A15(interfaceC78153k7);
        if (!(interfaceC78153k7 instanceof InterfaceC127355zJ) || (lifecycleOwnerAw5 = ((InterfaceC127355zJ) interfaceC78153k7).Aw5()) == null) {
            return;
        }
        lithoView.A0z(lifecycleOwnerAw5);
    }

    @Override // p000X.InterfaceC163917lH
    public /* synthetic */ void renderSync(C137236bs c137236bs, InterfaceC1518978u interfaceC1518978u, Capabilities capabilities) {
        C80I.A00(capabilities, interfaceC1518978u, c137236bs, this);
    }
}
