package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.util.concurrent.ListenableFuture;

/* renamed from: X.8zU */
/* loaded from: classes5.dex */
public abstract class AbstractC191318zU {
    public final Context A00;
    public final C273418w A03;
    public final C273418w A04;
    public final InterfaceC12750aj A05;
    public final C273418w A02 = C273518x.A00(98454);
    public final C273418w A01 = C18N.A0L();

    public AbstractC191318zU(Context context, InterfaceC12750aj interfaceC12750aj) {
        this.A00 = context;
        this.A05 = interfaceC12750aj;
        this.A04 = C273318u.A01(context, 65552);
        this.A03 = C27791Ba.A00(context, 49494);
    }

    public static final void A00(FbUserSession fbUserSession, AbstractC191318zU abstractC191318zU) {
        C40531pn c40531pn = (C40531pn) AbstractC29061Hl.A06(fbUserSession, 65715);
        InterfaceC12750aj interfaceC12750aj = abstractC191318zU.A05;
        ((InterfaceC186898qn) interfaceC12750aj.get()).C9E(false);
        boolean z = c40531pn.A0V;
        InterfaceC186898qn interfaceC186898qn = (InterfaceC186898qn) interfaceC12750aj.get();
        if (z) {
            interfaceC186898qn.DGC();
        } else {
            interfaceC186898qn.D75();
        }
    }

    public static final void A01(AbstractC191318zU abstractC191318zU) {
        if (C273418w.A0K(abstractC191318zU.A02) && C273418w.A0B(abstractC191318zU.A01).Ac7(AbstractC103204s7.A00, false)) {
            C78343kV.A03.A05("CallAudioControllerBase", "Auto-mute enabled", new Object[0]);
            ((C133746Pz) C273418w.A0D(abstractC191318zU.A03)).A01(new C152387Av("[FB-only] Auto-mute is enabled. Long press the mute icon to disable it"));
            abstractC191318zU.A02(true);
        }
    }

    public ListenableFuture A02(boolean z) {
        C40531pn c40531pn = (C40531pn) AbstractC29061Hl.A06(AbstractC93754aD.A0M(this.A00), 65715);
        if (!c40531pn.B7d().A00) {
            C78343kV.A03.A05("CallAudioControllerBase", "Setting Android Microphone mute to %s", AbstractC93744aC.A1a(z));
            ((InterfaceC186898qn) this.A05.get()).setMicrophoneMute(z);
        }
        if (c40531pn.A0R != z) {
            c40531pn.A0R = z;
            C40531pn.A00(AG5.A00, c40531pn);
        }
        boolean z2 = c40531pn.A0R;
        C8LM c8lm = c40531pn.A07;
        C78353kW c78353kW = C78343kV.A03;
        if (c8lm != null) {
            c78353kW.A05("CallAudioControllerBase", "Setting mute to %s", AbstractC93744aC.A1a(z2));
            return C8LM.A00(c8lm, new C191308zT(0, c8lm, !z2));
        }
        c78353kW.A06("CallAudioControllerBase", "ConferenceCall == null -- cannot toggle microphone mute.", new Object[0]);
        return AbstractC76803hP.A0E(true);
    }
}
