package p000X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.channelcreation.channelcreationmodel.ChannelCreationViewState;
import com.facebook.messaging.communitymessaging.model.MessengerApprovalMode;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.D5h */
/* loaded from: classes6.dex */
public final class C27807D5h {
    public MutableLiveData A00;
    public Observer A01;
    public FbUserSession A02;
    public C1Ae A03;
    public C273418w A04;
    public C273418w A05;

    public static ChannelCreationViewState A00(C23336B4g c23336B4g) {
        return C23336B4g.A01(c23336B4g).A02();
    }

    public static final void A01(ChannelCreationViewState channelCreationViewState, C27807D5h c27807D5h) {
        AbstractC22357AkI.A0G(c27807D5h.A05).A00(c27807D5h.A00, channelCreationViewState);
    }

    public final ChannelCreationViewState A02() {
        Object value = this.A00.getValue();
        if (value != null) {
            return (ChannelCreationViewState) value;
        }
        throw C18N.A0j();
    }

    public final void A03(FbUserSession fbUserSession) {
        Cx1 cx1 = (Cx1) C273418w.A0D(this.A04);
        if (cx1.A00 != null) {
            C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
            InterfaceC76223ei interfaceC76223ei = cx1.A00;
            C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
            AbstractC45281yp.A01(interfaceC76223ei, c4gjA0l);
        }
        ((Cx1) C273418w.A0D(this.A04)).A01.removeObserver(this.A01);
    }

    public final void A04(FbUserSession fbUserSession, ChannelCreationViewState channelCreationViewState) {
        Long l = channelCreationViewState.A05;
        if (l != null) {
            long jLongValue = l.longValue();
            ((Cx1) C273418w.A0D(this.A04)).A00(fbUserSession, jLongValue);
            Cx1 cx1 = (Cx1) C273418w.A0D(this.A04);
            cx1.A00 = new C49633Nrt(1, jLongValue, fbUserSession, cx1);
            C4GJ c4gjA0l = AbstractC22359AkK.A0l(fbUserSession);
            InterfaceC76223ei interfaceC76223ei = cx1.A00;
            C24750yX.A0K(interfaceC76223ei, "null cannot be cast to non-null type com.facebook.msys.mca.Mailbox.StoredProcedureChangedListener");
            AbstractC45281yp.A00(interfaceC76223ei, c4gjA0l);
        }
        A01(channelCreationViewState, this);
        ((Cx1) C273418w.A0D(this.A04)).A01.observeForever(this.A01);
    }

    @NeverInline
    public final void A05(Long l) {
        A01(ChannelCreationViewState.A01(null, A02(), null, null, null, l, null, null, null, null, null, null, null, null, null, 261887, false, false), this);
    }

    public final void A06(boolean z) {
        A01(ChannelCreationViewState.A01(null, A02(), null, z ? MessengerApprovalMode.A03 : MessengerApprovalMode.A04, null, null, null, null, null, null, null, null, null, null, null, 253951, false, false), this);
    }
}
