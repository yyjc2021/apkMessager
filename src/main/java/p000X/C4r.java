package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.filesharing.composer.event.ActivateFileSharingEvent;
import com.facebook.messaging.nativepagereply.orders.mtv.event.ActivateOrdersEvent;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ActivateSavedRepliesEvent;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C4r extends AbstractC22421AlL {
    public Context A00;
    public Bundle A01;
    public FrameLayout A02;
    public Fragment A03;
    public C0X0 A04;
    public FbUserSession A05;
    public AbstractC90674Kz A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C41681s6 A0C;
    public LithoView A0D;
    public C146776t8 A0E;
    public InterfaceC22212Ahp A0F;
    public C125525vW A0G;
    public C142436lS A0H;
    public AJc A0I;
    public C6BA A0J;
    public InterfaceC30152EAm A0K;
    public EB6 A0L;
    public C137236bs A0M;
    public EBH A0N;
    public InterfaceC163937lJ A0O;
    public HeterogeneousMap A0P;
    public MailboxThreadSourceKey A0Q;
    public InterfaceC12750aj A0R;
    public C0K4 A0S;
    public C0K4 A0T;

    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        super.A6C(interfaceC1518978u);
        ImmutableList.m410of();
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC22421AlL.A05(ActivateSavedRepliesEvent.A00, builder, A0C().A04(EnumC34131dQ.A52), 2132020558, -1);
        AbstractC22421AlL.A05(ActivateFileSharingEvent.A00, builder, A0C().A04(EnumC34131dQ.A2j), 2132019184, 56);
        AbstractC22421AlL.A05(ActivateOrdersEvent.A00, builder, A0C().A04(EnumC34131dQ.A2k), 2132019167, -1);
        interfaceC1518978u.Cw5(new C72X(C1C4.A01(builder), 0, false), new C72Y(new D3N()), new C72Z());
    }

    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        InterfaceC164527mK interfaceC164527mKA0c;
        C24750yX.A0G(c146856tG, 0);
        C147226ts c147226tsA0L = A0L();
        FbUserSession fbUserSession = this.A05;
        C113775Vj c113775VjA00 = C147226ts.A00(c147226tsA0L);
        boolean zA00 = AbstractC31971Xk.A00(this.A00);
        InterfaceC164527mK interfaceC164527mKA0c2 = AbstractC22363AkO.A0c(new C146876tI(), C29973E3o.A00(this, 17));
        InterfaceC164527mK interfaceC164527mKA0c3 = AbstractC22363AkO.A0c(new C146916tM(), C29973E3o.A00(this, 18));
        InterfaceC164527mK interfaceC164527mKA00 = C146946tP.A00(E0M.A00);
        InterfaceC164527mK interfaceC164527mKA002 = C146986tT.A00(new C22409Al9(7, this, zA00));
        InterfaceC164527mK interfaceC164527mKA0c4 = AbstractC22363AkO.A0c(new C147026tX(), C29973E3o.A00(this, 19));
        InterfaceC164527mK interfaceC164527mKA0c5 = AbstractC22363AkO.A0c(new C26951CmF(), C29973E3o.A00(this, 20));
        InterfaceC164527mK interfaceC164527mKA0c6 = null;
        if (C18N.A1X(A0Q(), 36313287066196961L)) {
            interfaceC164527mKA0c = AbstractC22363AkO.A0c(new C85W(), C29973E3o.A00(this, 21));
        } else {
            interfaceC164527mKA0c = null;
        }
        InterfaceC164527mK interfaceC164527mKA003 = C147046tZ.A00(C29973E3o.A00(this, 22));
        InterfaceC164527mK interfaceC164527mKA0c7 = AbstractC22363AkO.A0c(new C147066tb(), C29973E3o.A00(this, 23));
        if (zA00) {
            AbstractC165617oR.A19(this.A08, fbUserSession, 0);
            if (C18N.A1X(C1CO.A08(), 36322469703076754L)) {
                interfaceC164527mKA0c6 = AbstractC22363AkO.A0c(new C26299Cb8(), E0L.A00);
            }
        }
        c146856tG.A00(interfaceC164527mKA0c2, interfaceC164527mKA0c3, interfaceC164527mKA00, interfaceC164527mKA002, interfaceC164527mKA0c4, interfaceC164527mKA0c5, interfaceC164527mKA0c, interfaceC164527mKA003, interfaceC164527mKA0c7, interfaceC164527mKA0c6);
        super.A7H(c146856tG);
        InterfaceC164527mK interfaceC164527mKA0c8 = AbstractC22363AkO.A0c(new C149636y2(), C22660ApM.A00(c113775VjA00, this, 30));
        InterfaceC164527mK interfaceC164527mKA0c9 = AbstractC22363AkO.A0c(new C149706y9(), C29973E3o.A00(this, 13));
        InterfaceC164527mK interfaceC164527mK = (InterfaceC164527mK) C29973E3o.A00(this, 14).invoke(new C27200CqV());
        InterfaceC164527mK interfaceC164527mK2 = (InterfaceC164527mK) C29973E3o.A00(this, 15).invoke(new C26959CmN());
        InterfaceC164527mK interfaceC164527mKA004 = C149866yP.A00(C22660ApM.A00(c113775VjA00, this, 31));
        InterfaceC164527mK interfaceC164527mK3 = (InterfaceC164527mK) C29973E3o.A00(this, 16).invoke(new C26958CmM());
        ImmutableList.m410of();
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) ActivateSavedRepliesEvent.class, (Object) ActivateFileSharingEvent.class, (Object) ActivateOrdersEvent.class);
        Preconditions.checkNotNull(immutableListM413of);
        DZO dzo = new DZO();
        DZA dza = new DZA();
        dza.A00 = dzo;
        Preconditions.checkNotNull(immutableListM413of);
        dza.A01 = immutableListM413of;
        dza.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c146856tG.A00(interfaceC164527mKA0c8, interfaceC164527mKA0c9, interfaceC164527mK, interfaceC164527mK2, interfaceC164527mKA004, interfaceC164527mK3, dza);
    }
}
