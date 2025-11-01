package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.7uA */
/* loaded from: classes5.dex */
public final class C168397uA extends AbstractC88894Cm {
    public C41681s6 A00;
    public C168387u9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C168397uA(C41681s6 c41681s6, C168387u9 c168387u9) {
        super(c168387u9, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "messageSource", "messages"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c168387u9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C168387u9 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A07 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(C1GB c1gb) {
        this.A01.A08 = c1gb.makeShallowCopy();
    }

    public void A2R(InterfaceC22147AgX interfaceC22147AgX) {
        this.A01.A0Q = interfaceC22147AgX;
        this.A02.set(1);
    }

    public void A2S(InterfaceC22249AiT interfaceC22249AiT) {
        this.A01.A0S = interfaceC22249AiT;
        this.A02.set(2);
    }
}
