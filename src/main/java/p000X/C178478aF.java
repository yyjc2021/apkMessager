package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;

/* renamed from: X.8aF */
/* loaded from: classes5.dex */
public final class C178478aF extends AbstractC88894Cm {
    public C41681s6 A00;
    public C178468aE A01;
    public final BitSet A02;
    public final String[] A03;

    public C178478aF(C41681s6 c41681s6, C178468aE c178468aE) {
        super(c178468aE, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "item", "theme"};
        BitSet bitSet = new BitSet(3);
        this.A02 = bitSet;
        this.A01 = c178468aE;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C178468aE A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 3);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(C1GB c1gb) {
        if (c1gb != null) {
            C178468aE c178468aE = this.A01;
            List arrayList = c178468aE.A07;
            if (arrayList == Collections.EMPTY_LIST) {
                arrayList = new ArrayList();
                c178468aE.A07 = arrayList;
            }
            arrayList.add(c1gb);
        }
    }

    public void A2R(InterfaceC187048r6 interfaceC187048r6) {
        this.A01.A03 = interfaceC187048r6;
        this.A02.set(2);
    }

    public void A2S(C178458aD c178458aD) {
        this.A01.A04 = c178458aD;
        this.A02.set(1);
    }
}
