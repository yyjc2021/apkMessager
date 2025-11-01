package p000X;

import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class GC2 {
    public final /* synthetic */ C35469Gsq A00;

    public GC2(C35469Gsq c35469Gsq) {
        this.A00 = c35469Gsq;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A00(ImmutableList immutableList) {
        String str;
        C24750yX.A0G(immutableList, 0);
        C35469Gsq c35469Gsq = this.A00;
        InterfaceC36404HRe interfaceC36404HRe = c35469Gsq.A07;
        G6B g6bB0n = interfaceC36404HRe.B0n();
        g6bB0n.A0P = immutableList;
        GIZ giz = (GIZ) immutableList.get(ECF.A06(immutableList));
        C273418w.A0G(c35469Gsq.A02);
        if (C34267GFq.A00(c35469Gsq.A01) && (str = giz.A02) != null && str.equals("suggested_top")) {
            g6bB0n.A0D = LoadMoreState.HAS_MORE_TO_LOAD;
        }
        InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
        if (interfaceC36404HRe.B0k().A0G.A0F) {
            c35469Gsq.A0A.DIY(FKH.COMPLETE, "SHARE_ROOM_TO_FACEBOOK_ID");
        }
    }

    public void A01(Throwable th) {
        AbstractC93754aD.A1H(C18P.A0X(), "section_load_error", th, 794502924);
        C35469Gsq c35469Gsq = this.A00;
        C3IP c3ip = (C3IP) c35469Gsq.A0D.get();
        C24750yX.A0G(c35469Gsq.A01, 0);
        C3IP.A00(c3ip, (short) 3);
        c35469Gsq.A06.Cyn("ERROR_FAILED_TO_LOAD_CONTACTS");
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C273418w.A0D(c35469Gsq.A04);
        String message = th.getMessage();
        abstractC63092tJ.A0H(message != null ? message : "ERROR_FAILED_TO_LOAD_CONTACTS");
    }
}
