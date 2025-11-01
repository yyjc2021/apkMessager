package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.stickers.store.StickerStoreActivity;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXG implements InterfaceC164487mG {
    public Context A00;
    public Drawable A01;
    public FrameLayout A02;
    public Fragment A03;
    public FbUserSession A04;
    public C273418w A05;
    public C273418w A06;
    public C41681s6 A07;
    public LithoView A08;
    public InterfaceC78153k7 A09;
    public C866641o A0A;
    public ThreadKey A0B;
    public MontageComposerFragmentParams A0C;
    public InterfaceC30079E7q A0D;
    public InterfaceC30114E9a A0E;
    public EnumC143056mU A0F;
    public InterfaceC165107nL A0G;
    public C51p A0H;
    public Capabilities A0I;
    public C137926d9 A0J;
    public C21357AIn A0K;
    public C148316vo A0L;
    public InterfaceC30104E8q A0M;
    public InterfaceC163917lH A0N;
    public C22423AlN A0O;
    public C149666y5 A0P;
    public C146356sR A0Q;
    public C147186tn A0R;
    public String A0S;

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        C147186tn c147186tn = this.A0R;
        C1510871g c1510871g = new C1510871g();
        String str = this.A0S;
        c1510871g.A00(str);
        c1510871g.A04 = this.A0C.A0U;
        c1510871g.A03 = AbstractC22353AkE.A1Z(str);
        c1510871g.A05 = str.length() > 0;
        AnonymousClass705 anonymousClass705 = new AnonymousClass705(c1510871g);
        C70B c70b = new C70B(AnonymousClass707.A00(this.A00), false, false, false);
        C167787tA c167787tA = new C167787tA();
        Drawable drawable = this.A01;
        c167787tA.A00 = drawable;
        if (drawable != null) {
            interfaceC1518978u.Cw5(c147186tn, anonymousClass705, c70b, new C70C(c167787tA), new C70F(ImmutableList.m410of(), ImmutableList.m410of(), AnonymousClass001.A0x(), false), new C70K(ImmutableList.m410of(), AnonymousClass001.A0x()), new C70D(ImmutableList.m410of(), ImmutableList.m410of(), 0, false, false, false, false), new C70E(new C7YR()), new C70H(new C70G()), new DX9("", false));
        } else {
            C2N6.A07(drawable, "icon");
            throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x03ce A[PHI: r0
      0x03ce: PHI (r0v33 android.graphics.drawable.Drawable) = 
      (r0v85 android.graphics.drawable.Drawable)
      (r0v86 android.graphics.drawable.Drawable)
      (r0v87 android.graphics.drawable.Drawable)
      (r0v88 android.graphics.drawable.Drawable)
     binds: [B:3:0x01cd, B:17:0x025b, B:21:0x0267, B:27:0x037b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v49, types: [X.7mu, X.AIn] */
    /* JADX WARN: Type inference failed for: r0v50, types: [X.6d9] */
    /* JADX WARN: Type inference failed for: r0v81, types: [X.6wp] */
    @Override // p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7H(C146856tG c146856tG) {
        String strA00;
        C24750yX.A0G(c146856tG, 0);
        Context context = this.A00;
        BlueServiceOperationFactory blueServiceOperationFactory = (BlueServiceOperationFactory) C273318u.A05(context, 65947);
        ExecutorService executorService = (ExecutorService) C272118f.A01(16397);
        C147796up c147796up = (C147796up) C273318u.A05(context, 82948);
        C125375vG c125375vG = (C125375vG) C273318u.A05(context, 98415);
        FbUserSession fbUserSession = this.A04;
        C147596uV c147596uV = (C147596uV) AbstractC29061Hl.A04(context, fbUserSession, 115598);
        C147136ti c147136ti = new C147136ti();
        EnumC147146tj enumC147146tj = EnumC147146tj.A06;
        AJu aJu = new AJu(fbUserSession, blueServiceOperationFactory, enumC147146tj);
        DZV dzv = new DZV();
        C46M c46m = (C46M) C272118f.A01(65608);
        C147236tu c147236tuA00 = DXS.A00();
        c147236tuA00.A02(fbUserSession);
        C146356sR c146356sR = this.A0Q;
        c147236tuA00.A04(c146356sR);
        ThreadKey threadKey = this.A0B;
        c147236tuA00.A03(threadKey);
        C147296u0 c147296u0 = new C147296u0(c147236tuA00);
        InterfaceC30114E9a interfaceC30114E9a = this.A0E;
        Preconditions.checkNotNull(interfaceC30114E9a);
        Preconditions.checkNotNull(c146356sR);
        C28386DYx c28386DYx = new C28386DYx();
        C146906tL c146906tL = new C146906tL();
        c146906tL.A00 = 0;
        c28386DYx.A01 = c146906tL;
        Preconditions.checkNotNull(interfaceC30114E9a);
        c28386DYx.A00 = interfaceC30114E9a;
        Preconditions.checkNotNull(c146356sR);
        c28386DYx.A02 = c146356sR;
        c28386DYx.A03 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C148306vn c148306vn = new C148306vn();
        c148306vn.A02(this.A0L);
        c148306vn.A00(fbUserSession);
        boolean zBcN = c46m.BcN(ThreadKey.A0R(threadKey));
        AbstractC272018e.A05(147881);
        Context context2 = this.A00;
        InterfaceC30079E7q interfaceC30079E7q = this.A0D;
        int iA04 = AbstractC93754aD.A04(context2, interfaceC30079E7q, 1);
        C28369DWo c28369DWo = new C28369DWo();
        c28369DWo.A00 = context2;
        c28369DWo.A02 = interfaceC30079E7q;
        c28369DWo.A01 = C273518x.A00(16426);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC272018e.A05(68991);
        FbUserSession fbUserSession2 = this.A04;
        C149926yW c149926yW = new C149926yW(fbUserSession2, context2);
        AbstractC272018e.A05(148131);
        C24750yX.A0G(fbUserSession2, iA04);
        AJ2 aj2 = new AJ2();
        aj2.A00 = fbUserSession2;
        aj2.A01 = C273318u.A00(69088);
        aj2.A03 = C27791Ba.A00(context2, 69572);
        aj2.A02 = C273518x.A00(68224);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC272018e.A05(68993);
        C149976yb c149976yb = new C149976yb(fbUserSession2, context2);
        AbstractC272018e.A05(69437);
        C149946yY c149946yY = new C149946yY(fbUserSession2, context2);
        AbstractC272018e.A05(68968);
        C150066yk c150066yk = new C150066yk(fbUserSession2, context2);
        AbstractC272018e.A05(69436);
        C149996yd c149996yd = new C149996yd(fbUserSession2, context2);
        AbstractC272018e.A05(68990);
        C150036yh c150036yh = new C150036yh(fbUserSession2, context2);
        AbstractC272018e.A05(68994);
        c148306vn.A01(DWu.A01(context2, NavigationTrigger.A03(AbstractC33182FlJ.A00(this.A0F, zBcN).loggingName), c149926yW, c28369DWo, new C148706wT(this.A0B), aj2, c150066yk, c149996yd, c149946yY, c150036yh, c149976yb, new C150086ym(fbUserSession2, context2)));
        c148306vn.A06 = new C148686wR(new InterfaceC163907lG[0]);
        c148306vn.A07 = this.A0M;
        C148726wV c148726wV = new C148726wV(c148306vn);
        DZ5 dz5 = new DZ5();
        C146906tL c146906tL2 = new C146906tL();
        c146906tL2.A00 = false;
        dz5.A00 = c146906tL2;
        dz5.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C147346u5 c147346u5 = new C147346u5();
        Drawable drawable = this.A01;
        Drawable drawable2 = drawable;
        if (drawable != null) {
            c147346u5.A01 = drawable;
            if (fbUserSession != null) {
                c147346u5.A02 = fbUserSession;
                String string = C5QV.A0E.toString();
                Preconditions.checkNotNull(string);
                c147346u5.A05 = string;
                C147416uC c147416uC = new C147416uC(c147346u5);
                C148886wl c148886wl = new C148886wl();
                C147886uz c147886uz = AbstractC147876uy.A00;
                C147526uN c147526uN = new C147526uN();
                boolean zBcN2 = c46m.BcN(ThreadKey.A0R(threadKey));
                Context context3 = this.A00;
                EnumC143056mU enumC143056mU = this.A0F;
                Intent intentA1A = MontageComposerActivity.A1A(context3, this.A0C, NavigationTrigger.A03(AbstractC33182FlJ.A00(enumC143056mU, zBcN2).loggingName));
                if (AbstractC31971Xk.A00(context3)) {
                    switch (enumC143056mU.ordinal()) {
                        case 4:
                        case 5:
                        case 8:
                            strA00 = AnonymousClass000.A00(220);
                            break;
                        case 6:
                        case 7:
                            strA00 = AnonymousClass000.A00(7);
                            break;
                        default:
                            strA00 = AnonymousClass000.A00(221);
                            break;
                    }
                    FiV.A00(context3, intentA1A, this.A0B, strA00, "montage_camera_reply");
                }
                Bundle extras = intentA1A.getExtras();
                if (extras == null) {
                    throw AnonymousClass001.A0O();
                }
                c147526uN.A01(extras);
                Fragment fragment = this.A03;
                c147526uN.A02(fragment);
                c147526uN.A00 = 7376;
                c147526uN.A03 = MontageComposerActivity.class;
                C147536uP c147536uPA00 = c147526uN.A00();
                String string2 = C5QV.A0v.toString();
                if (string2 != null) {
                    C147996vA c147996vA = new C147996vA(null, c147886uz, c147536uPA00, string2, 15);
                    C148196vc c148196vc = new C148196vc();
                    ?? r0 = this.A0K;
                    drawable2 = r0;
                    if (r0 != 0) {
                        c148196vc.A06 = r0;
                        c148196vc.A01 = fbUserSession;
                        if (threadKey != null) {
                            c148196vc.A02 = threadKey;
                            ?? r02 = this.A0J;
                            drawable2 = r02;
                            if (r02 != 0) {
                                c148196vc.A05 = r02;
                                String string3 = C5QV.A0A.toString();
                                Preconditions.checkNotNull(string3);
                                c148196vc.A09 = string3;
                                C148266vj c148266vj = new C148266vj(c148196vc);
                                C148006vB c148006vB = new C148006vB();
                                InterfaceC165107nL interfaceC165107nL = this.A0G;
                                if (interfaceC165107nL != null) {
                                    c148006vB.A00 = interfaceC165107nL;
                                    C148096vK c148096vK = new C148096vK(c148006vB);
                                    C147786uo c147786uo = new C147786uo();
                                    c147786uo.A00 = fbUserSession;
                                    if (c147796up != null) {
                                        c147786uo.A01 = c147796up;
                                        c147786uo.A03 = new C147806uq(fbUserSession, blueServiceOperationFactory, executorService, C18N.A1X(C1CO.A08(), 36323255681831023L));
                                        C147826us c147826us = new C147826us(c147786uo);
                                        C147446uF c147446uF = new C147446uF();
                                        c147446uF.A06 = c147136ti;
                                        c147446uF.A01 = fbUserSession;
                                        String string4 = C5QV.A0B.toString();
                                        Preconditions.checkNotNull(string4);
                                        c147446uF.A08 = string4;
                                        C147466uH c147466uH = new C147466uH(c147446uF);
                                        C147476uI c147476uI = new C147476uI();
                                        C147526uN c147526uN2 = new C147526uN();
                                        Bundle bundleA0G = C18N.A0G();
                                        bundleA0G.putSerializable("stickerContext", enumC147146tj);
                                        c147526uN2.A01(bundleA0G);
                                        c147526uN2.A02(fragment);
                                        c147526uN2.A03 = StickerStoreActivity.class;
                                        c147476uI.A00(c147526uN2.A00());
                                        c147476uI.A0H = dzv;
                                        c147476uI.A01(fbUserSession);
                                        c147476uI.A0I = aJu;
                                        c147476uI.A0C = new C147576uT(fbUserSession, blueServiceOperationFactory, enumC147146tj);
                                        c147476uI.A0D = new C147616uX(c147596uV);
                                        c147476uI.A0E = new C147626uY(fbUserSession, c125375vG);
                                        InterfaceC146526si interfaceC146526si = InterfaceC146526si.A01;
                                        C24750yX.A0K(interfaceC146526si, "null cannot be cast to non-null type com.facebook.xapp.messaging.composer.supplier.ImmutableSupplier<kotlin.collections.MutableList<kotlin.String>>");
                                        c147476uI.A02(interfaceC146526si);
                                        C147756ul c147756ul = new C147756ul(c147476uI);
                                        DZG dzg = new DZG();
                                        dzg.A00 = new C146906tL();
                                        dzg.A02 = c147136ti;
                                        dzg.A01 = aJu;
                                        dzg.A03 = null;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        C149636y2 c149636y2 = new C149636y2();
                                        c149636y2.A0B = new C28921Diw(this, 3);
                                        c149636y2.A03(this.A0P);
                                        c149636y2.A02(DYQ.A00);
                                        c149636y2.A01(fbUserSession);
                                        c149636y2.A04 = this.A0O;
                                        String string5 = C5QV.A1M.toString();
                                        Preconditions.checkNotNull(string5);
                                        c149636y2.A0A = string5;
                                        C149696y8 c149696y8 = new C149696y8(c149636y2);
                                        C148916wo c148916wo = new C148916wo();
                                        ?? r03 = (C148926wp) C273418w.A0D(this.A05);
                                        drawable2 = r03;
                                        if (r03 != 0) {
                                            c148916wo.A00 = r03;
                                            c148916wo.A01 = interfaceC165107nL;
                                            c146856tG.A00(c147296u0, c28386DYx, c148726wV, dz5, c147416uC, c148886wl, c147996vA, c148266vj, c148096vK, c147826us, c147466uH, c147756ul, dzg, c149696y8, new C148936wq(c148916wo));
                                            return;
                                        }
                                        Preconditions.checkNotNull(drawable2);
                                    } else {
                                        Preconditions.checkNotNull(c147796up);
                                    }
                                } else {
                                    Preconditions.checkNotNull(interfaceC165107nL);
                                }
                            } else {
                                Preconditions.checkNotNull(drawable2);
                            }
                        } else {
                            Preconditions.checkNotNull(threadKey);
                        }
                    }
                } else {
                    Preconditions.checkNotNull(string2);
                }
            } else {
                Preconditions.checkNotNull(fbUserSession);
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A0I;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        return this.A0N;
    }
}
