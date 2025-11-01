package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.2GB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2GB extends AbstractC88894Cm {
    public C41681s6 A00;
    public C2G9 A01;
    public final BitSet A02;
    public final String[] A03;

    public C2GB(C41681s6 c41681s6, C2G9 c2g9) {
        super(c2g9, c41681s6, 0, 0);
        this.A03 = new String[]{"fbUserSession", "id", "normalColor", "pressedColor"};
        BitSet bitSet = new BitSet(4);
        this.A02 = bitSet;
        this.A01 = c2g9;
        this.A00 = c41681s6;
        bitSet.clear();
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2J(boolean z) {
        this.A01.A09 = z;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ void A2L(CharSequence charSequence) {
        this.A01.A06 = charSequence;
    }

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O, reason: merged with bridge method [inline-methods] */
    public C2G9 A2N() {
        AbstractC88894Cm.A05(this.A02, this.A03, 4);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            A0D();
        }
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A01 = i;
        this.A02.set(2);
    }

    public void A2Q(int i) {
        this.A01.A02 = i;
        this.A02.set(3);
    }

    public void A2R(FbUserSession fbUserSession) {
        this.A01.A05 = fbUserSession;
        this.A02.set(0);
    }

    public void A2S(Integer num) {
        this.A01.A08 = num;
        this.A02.set(1);
    }
}
