package p000X;

import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.stickers.keyboardopenparams.StickerLSKeyboardOpenParams;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* loaded from: classes9.dex */
public final class O0B implements InterfaceC22025AeN {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ LifecycleOwner A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ ThreadKey A03;
    public final /* synthetic */ InterfaceC141096ir A04;
    public final /* synthetic */ MPT A05;
    public final /* synthetic */ Capabilities A06;

    public O0B(C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, ThreadKey threadKey, InterfaceC141096ir interfaceC141096ir, MPT mpt, Capabilities capabilities) {
        this.A05 = mpt;
        this.A02 = fbUserSession;
        this.A04 = interfaceC141096ir;
        this.A00 = c0x0;
        this.A06 = capabilities;
        this.A03 = threadKey;
        this.A01 = lifecycleOwner;
    }

    @Override // p000X.InterfaceC22025AeN
    public void C7Z() {
        MPT mpt = this.A05;
        FbUserSession fbUserSession = this.A02;
        InterfaceC141096ir interfaceC141096ir = this.A04;
        C0X0 c0x0 = this.A00;
        Capabilities capabilities = this.A06;
        ThreadKey threadKey = this.A03;
        LifecycleOwner lifecycleOwner = this.A01;
        C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
        InterfaceC76673fl interfaceC76673fl = mpt.A00.A00.A00;
        C273418w c273418wA03 = C273318u.A03(interfaceC76673fl, 131906);
        C273418w c273418wA00 = C273518x.A00(16587);
        C271918d c271918dA0W = ECF.A0W(interfaceC76673fl, 69471);
        if (c146606sq.A06(threadKey, capabilities)) {
            c271918dA0W.get();
            C41112JcL.A00(c0x0, lifecycleOwner, threadKey, new O0C(0, fbUserSession, c273418wA03, c273418wA00, interfaceC141096ir), AbstractC165597oP.A00(339), null);
            return;
        }
        C27797D4s c27797D4s = new C27797D4s();
        Integer num = C0RG.A0C;
        C2N6.A07(num, "openTab");
        c27797D4s.A02(new StickerLSKeyboardOpenParams(num));
        interfaceC141096ir.BjS(c27797D4s.A01(), AbstractC76793hO.A00(43));
    }
}
