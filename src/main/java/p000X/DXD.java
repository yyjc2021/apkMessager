package p000X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.suggested.event.ActivateSuggested;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DXD implements InterfaceC164487mG {
    public Context A00;
    public FrameLayout A01;
    public Fragment A02;
    public FbUserSession A03;
    public C273418w A04;
    public C273418w A05;
    public C41681s6 A06;
    public LithoView A07;
    public Note A08;
    public NotePromptResponse A09;
    public BRQ A0A;
    public C27186CqH A0B;
    public EB0 A0C;
    public Capabilities A0D;
    public C146366sS A0E;
    public C146356sR A0F;
    public C147186tn A0G;

    @Override // p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        C147186tn c147186tn = this.A0G;
        ImmutableList.m410of();
        AnonymousClass704 anonymousClass704 = new AnonymousClass704(ImmutableList.m410of(), 0, false);
        C1510871g c1510871g = new C1510871g();
        c1510871g.A05 = AbstractC22363AkO.A1a(c1510871g, "");
        AnonymousClass705 anonymousClass705 = new AnonymousClass705(c1510871g);
        FbUserSession fbUserSession = this.A03;
        Context context = this.A00;
        BRQ brq = this.A0A;
        AbstractC22357AkI.A1T(context, brq, 2);
        C70B c70b = new C70B(brq.A09 ? C18N.A0F(context).getDimensionPixelSize(C01882._name_removed__res_0x7f190042) : AnonymousClass707.A00(context), false, false, false);
        C24750yX.A0G(fbUserSession, 0);
        DX5 dx5 = new DX5();
        dx5.A01 = fbUserSession;
        dx5.A00 = context;
        dx5.A02 = brq;
        dx5.A03 = AnonymousClass016.A00(C0RG.A0C, new C22464Am4(dx5, 23));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableList.m410of();
        interfaceC1518978u.Cw5(c147186tn, anonymousClass704, anonymousClass705, c70b, dx5, new AnonymousClass704(AbstractC22358AkJ.A0r(ImmutableList.builder(), new AnonymousClass700(new ActivateSuggested(), AbstractC165617oR.A0D(this.A05).A04(EnumC34131dQ.A73), 2132023242, -1)), 0, false), new C1509770r(new C157847aj()), new C70H(new C70G()));
    }

    @Override // p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        C147296u0 c147296u0;
        C148726wV c148726wVA0q;
        C24750yX.A0G(c146856tG, 0);
        BlueServiceOperationFactory blueServiceOperationFactoryA0J = AbstractC22359AkK.A0J();
        EnumC147146tj enumC147146tj = EnumC147146tj.A07;
        FbUserSession fbUserSession = this.A03;
        AJu aJu = new AJu(fbUserSession, blueServiceOperationFactoryA0J, enumC147146tj);
        C146356sR c146356sR = this.A0F;
        BRQ brq = this.A0A;
        C24750yX.A0H(c146356sR, 1, brq);
        C24750yX.A0G(fbUserSession, 0);
        ThreadKey threadKey = brq.A03;
        if (threadKey != null) {
            C147236tu c147236tuA00 = DXS.A00();
            c147236tuA00.A02(fbUserSession);
            c147236tuA00.A04(c146356sR);
            c147236tuA00.A03(threadKey);
            c147236tuA00.A01();
            c147296u0 = new C147296u0(c147236tuA00);
        } else {
            c147296u0 = null;
        }
        C147326u3 c147326u3 = new C147326u3(new C147306u1());
        Context context = this.A00;
        EB0 eb0 = this.A0C;
        C27186CqH c27186CqH = this.A0B;
        Note note = this.A08;
        NotePromptResponse notePromptResponse = this.A09;
        C24750yX.A0G(context, 1);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context, 82801);
        C271918d c271918dA00 = C271918d.A00(68991);
        C271918d c271918dA002 = C271918d.A00(69436);
        C271918d c271918dA003 = C271918d.A00(68993);
        if (threadKey != null) {
            C148306vn c148306vn = new C148306vn();
            c148306vn.A02((C148316vo) c271918dA0J.get());
            c148306vn.A00(fbUserSession);
            NavigationTrigger navigationTrigger = brq.A04;
            DWr dWr = new DWr(context, note, notePromptResponse, brq, c27186CqH, eb0, "stickies_consumption", false);
            c271918dA00.get();
            C149926yW c149926yW = new C149926yW(fbUserSession, context);
            c271918dA002.get();
            C149996yd c149996yd = new C149996yd(fbUserSession, context);
            c271918dA003.get();
            c148306vn.A01(DWu.A00(context, threadKey, navigationTrigger, dWr, ImmutableList.m413of((Object) c149926yW, (Object) c149996yd, (Object) new C149976yb(fbUserSession, context))));
            c148726wVA0q = AbstractC22362AkN.A0q(threadKey, c148306vn, new InterfaceC163907lG[0]);
        } else {
            c148726wVA0q = null;
        }
        AbstractC272018e.A05(68667);
        C148136vU c148136vU = new C148136vU(false, false, false);
        C148106vL c148106vL = new C148106vL();
        ImmutableList immutableListM411of = ImmutableList.m411of((Object) ActivateSuggested.class);
        if (immutableListM411of == null) {
            Preconditions.checkNotNull(immutableListM411of);
            throw C0RU.createAndThrow();
        }
        c148106vL.A01 = immutableListM411of;
        c148106vL.A00 = c148136vU;
        C148146vV c148146vV = new C148146vV(c148106vL);
        C149246xP c149246xP = new C149246xP();
        c149246xP.A04 = this.A0E;
        c149246xP.A01 = fbUserSession;
        c149246xP.A06 = aJu;
        c146856tG.A00(c147296u0, c147326u3, c148726wVA0q, c148146vV, new C149276xS(c149246xP));
    }

    @Override // p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return this.A0D;
    }

    @Override // p000X.InterfaceC164487mG
    public InterfaceC163917lH B9i() {
        C71Y c71y;
        BRQ brq = this.A0A;
        ThreadKey threadKey = brq.A03;
        FbUserSession fbUserSession = this.A03;
        LithoView lithoView = this.A07;
        C146356sR c146356sR = this.A0F;
        EB0 eb0 = this.A0C;
        C27186CqH c27186CqH = this.A0B;
        Note note = this.A08;
        C18Q.A0W(fbUserSession, lithoView, c146356sR);
        DXK dxk = new DXK();
        dxk.A00 = fbUserSession;
        dxk.A01 = lithoView;
        dxk.A06 = c146356sR;
        dxk.A05 = eb0;
        dxk.A03 = brq;
        dxk.A04 = c27186CqH;
        dxk.A02 = note;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (threadKey != null) {
            BlueServiceOperationFactory blueServiceOperationFactoryA0J = AbstractC22359AkK.A0J();
            HTL htlA0H = AbstractC22355AkG.A0H(152);
            Context context = this.A00;
            FbUserSession fbUserSession2 = this.A03;
            C1726884q c1726884qA1Y = htlA0H.A1Y(context, fbUserSession2, null, null, "MESSENGER_INTERFACE", null, null, AbstractC22360AkL.A02(context), false, true);
            C125375vG c125375vG = (C125375vG) C273318u.A05(context, 98415);
            ExecutorService executorService = (ExecutorService) C272118f.A01(16433);
            C146416sX c146416sX = new C146416sX();
            InterfaceC22548AnS interfaceC22548AnS = this.A0G.A03;
            C24750yX.A0C(interfaceC22548AnS);
            C41681s6 c41681s6 = this.A06;
            FrameLayout frameLayout = this.A01;
            Fragment fragment = this.A02;
            C146366sS c146366sS = this.A0E;
            AbstractC165617oR.A19(this.A04, fbUserSession2, 0);
            int i = C18N.A1X(C1CO.A03(), 72342801341228183L) ? 2132032704 : 2132032703;
            C71L c71l = new C71L(context, fbUserSession2, null, null, null, null, null, 1, 74L, false, true, false);
            EnumC147146tj enumC147146tj = EnumC147146tj.A07;
            c71y = new C71Y(frameLayout, fragment, c41681s6, null, interfaceC22548AnS, new C146196s9(), c146416sX, c146366sS, null, null, C24750yX.A07(new C71X(InterfaceC22548AnS.A00(new C1282762f(), interfaceC22548AnS, C0RG.A0c), InterfaceC22548AnS.A00(new C1282762f(), interfaceC22548AnS, C0RG.A0e), null, fragment, null, fbUserSession2, null, null, null, null, null, null, null, null, c146366sS, new DYY(), null, this.A0F, c71l, c1726884qA1Y, null, null, new C71V(null, null, new C147576uT(fbUserSession2, blueServiceOperationFactoryA0J, enumC147146tj), new C147626uY(fbUserSession2, c125375vG), new AJu(fbUserSession2, blueServiceOperationFactoryA0J, enumC147146tj), executorService), null, new C71W(context, threadKey), null, Integer.valueOf(i), null, C17700kr.A00, R.attr._name_removed__res_0x7f040bc9, true, false, false, false, false, false, false, false, false)), false);
        } else {
            c71y = null;
        }
        return AbstractC1510371b.A00(dxk, c71y);
    }
}
