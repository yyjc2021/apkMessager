package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXH implements InterfaceC164487mG {
    public final Context A00;
    public final View A01;
    public final Fragment A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final ThreadKey A06;
    public final C273418w A05 = C273318u.A00(69006);
    public final Capabilities A07 = Capabilities.A02;
    public final InterfaceC163917lH A08 = DXP.A00;

    @NeverInline
    public DXH(Context context, View view, Fragment fragment, FbUserSession fbUserSession, ThreadKey threadKey) {
        this.A00 = context;
        this.A02 = fragment;
        this.A06 = threadKey;
        this.A03 = fbUserSession;
        this.A01 = view;
        this.A04 = C273318u.A01(context, 82801);
    }

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        interfaceC1518978u.Cvj(new C70H(new C70G()));
    }

    @Override // p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C24750yX.A0G(c146856tG, 0);
        BlueServiceOperationFactory blueServiceOperationFactoryA0J = AbstractC22359AkK.A0J();
        EnumC147146tj enumC147146tj = EnumC147146tj.A07;
        FbUserSession fbUserSession = this.A03;
        AJu aJu = new AJu(fbUserSession, blueServiceOperationFactoryA0J, enumC147146tj);
        DZV dzv = new DZV();
        AbstractC272018e.A05(68991);
        AbstractC272018e.A05(69436);
        AbstractC272018e.A05(68993);
        Context context = this.A00;
        View view = this.A01;
        C28370DWp c28370DWp = new C28370DWp();
        c28370DWp.A00 = context;
        c28370DWp.A02 = fbUserSession;
        c28370DWp.A01 = view;
        c28370DWp.A03 = C273518x.A00(16426);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C148306vn c148306vn = new C148306vn();
        c148306vn.A02((C148316vo) C273418w.A0D(this.A04));
        c148306vn.A00(fbUserSession);
        NavigationTrigger navigationTrigger = AbstractC26704CiC.A00;
        ThreadKey threadKey = this.A06;
        C149926yW c149926yW = new C149926yW(fbUserSession, context);
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        c148306vn.A01(DWu.A00(context, threadKey, navigationTrigger, c28370DWp, ImmutableList.m413of((Object) c149926yW, (Object) new C149996yd(fbUserSession, context), (Object) new C149976yb(fbUserSession, context))));
        C148726wV c148726wVA0q = AbstractC22362AkN.A0q(threadKey, c148306vn, new InterfaceC163907lG[]{(InterfaceC163907lG) C273418w.A0D(this.A05)});
        C149246xP c149246xP = new C149246xP();
        c149246xP.A04 = new C146366sS();
        c149246xP.A01 = fbUserSession;
        c149246xP.A06 = aJu;
        C149276xS c149276xS = new C149276xS(c149246xP);
        C147476uI c147476uI = new C147476uI();
        C147526uN c147526uN = new C147526uN();
        c147526uN.A02(this.A02);
        c147526uN.A03 = StickerStoreActivity.class;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putSerializable("stickerContext", enumC147146tj);
        c147526uN.A01(bundleA0G);
        c147476uI.A00(c147526uN.A00());
        c147476uI.A0H = dzv;
        c147476uI.A01(fbUserSession);
        c147476uI.A0I = aJu;
        c147476uI.A0C = new C147576uT(fbUserSession, blueServiceOperationFactoryA0J, enumC147146tj);
        InterfaceC146526si interfaceC146526si = InterfaceC146526si.A01;
        C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<com.facebook.stickers.model.StickerTagsResult>");
        c147476uI.A0D = interfaceC146526si;
        C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.List<com.facebook.stickers.model.Sticker>>");
        c147476uI.A0E = interfaceC146526si;
        C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.List<kotlin.String>>");
        c147476uI.A02(interfaceC146526si);
        c147476uI.A0A = null;
        c147476uI.A03 = null;
        c147476uI.A0O = zA0Q;
        c147476uI.A0M = zA0Q;
        c147476uI.A06 = new C146366sS();
        c146856tG.A00(c148726wVA0q, c149276xS, new C147756ul(c147476uI));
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
