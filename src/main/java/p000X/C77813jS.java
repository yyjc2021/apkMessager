package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.3jS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C77813jS extends AbstractC88894Cm {
    public C41681s6 A00;
    public C77803jR A01;
    public final BitSet A02;
    public final String[] A03;

    public C77813jS(C41681s6 c41681s6, C77803jR c77803jR) {
        super(c77803jR, c41681s6, 0, 0);
        this.A03 = new String[]{"colorScheme", "fbUserSession", "inboxUnitFolderContentListener", "inboxUnitFolderSnippetUtil", "item", "migIconName", "multiSelectController", "shouldDisableBolding", "threadListSurfaceType", "threadTagLogger", "title"};
        BitSet bitSet = new BitSet(11);
        this.A02 = bitSet;
        this.A01 = c77803jR;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    public C77803jR A2O() {
        AbstractC88894Cm.A05(this.A02, this.A03, 11);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }

    public void A2Q(EnumC34131dQ enumC34131dQ) {
        this.A01.A01 = enumC34131dQ;
        this.A02.set(5);
    }

    public void A2R(C77743jK c77743jK) {
        this.A01.A02 = c77743jK;
        this.A02.set(4);
    }

    public void A2S(C77823jT c77823jT) {
        this.A01.A03 = c77823jT;
        this.A02.set(3);
    }

    public void A2T(C4ZQ c4zq) {
        this.A01.A04 = c4zq;
        this.A02.set(2);
    }

    public void A2U(C37311jI c37311jI) {
        this.A01.A05 = c37311jI;
        this.A02.set(6);
    }

    public void A2V(EnumC35341fo enumC35341fo) {
        this.A01.A06 = enumC35341fo;
        this.A02.set(8);
    }

    public void A2W(C54022as c54022as) {
        this.A01.A07 = c54022as;
        this.A02.set(9);
    }

    public void A2X(MigColorScheme migColorScheme) {
        this.A01.A08 = migColorScheme;
        this.A02.set(0);
    }

    public void A2Y(String str) {
        this.A01.A09 = str;
        this.A02.set(10);
    }

    public void A2Z(boolean z) {
        this.A01.A0A = z;
        this.A02.set(7);
    }
}
