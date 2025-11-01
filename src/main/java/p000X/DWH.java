package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.mapbox.mapboxsdk.style.layers.Property;

/* loaded from: classes6.dex */
public final class DWH implements InterfaceC22127AgD {
    public FbUserSession A00;
    public ThreadKey A01;
    public C4H5 A02;

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) throws NumberFormatException {
        C24750yX.A0G(interfaceC21908AcS, 2);
        C4H5 c4h5 = this.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        c4h5.ARf(AbstractC26593CgI.A00(C9ZB.A0g, interfaceC164647mX));
        C27576Cxu c27576Cxu = (C27576Cxu) AbstractC272018e.A05(82348);
        String str = ((AbstractC187088rA) interfaceC164647mX).A08;
        c27576Cxu.A00(this.A00, this.A01, str);
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        int iA0A = AbstractC165627oS.A0A(fbUserSession, interfaceC21908AcS, 0);
        C27621Cym c27621Cym = (C27621Cym) AbstractC272018e.A05(83228);
        EnumC26007CNh enumC26007CNh = EnumC26007CNh.LONG_PRESS_MESSAGE_ACTION;
        ThreadKey threadKey = this.A01;
        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
        String str = ((AbstractC187088rA) c131016Ek.A00).A08;
        String strA0o = AbstractC22363AkO.A0o(c131016Ek);
        AbstractC165627oS.A1R(threadKey, str, iA0A);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c27621Cym.A00), "impression_pin_action");
        if (c62112rgA0A.isSampled()) {
            C23248Azg c23248Azg = new C23248Azg();
            c23248Azg.A01(enumC26007CNh, Property.SYMBOL_Z_ORDER_SOURCE);
            c23248Azg.A01(EnumC26011CNl.IMPRESSION_PIN_ACTION, "event");
            c23248Azg.A06("thread_id", AbstractC165607oQ.A12(threadKey));
            c23248Azg.A07("message_id", str);
            EnumC140696i7 enumC140696i7A00 = C7UN.A00(threadKey);
            if (enumC140696i7A00 != null) {
                c23248Azg.A01(enumC140696i7A00, "thread_type");
            }
            if (strA0o != null) {
                c23248Azg.A07("message_type", strA0o);
            }
            c62112rgA0A.A7h(c23248Azg, "pinned_message");
            c62112rgA0A.Beo();
        }
    }
}
