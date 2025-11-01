package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stickers.model.Sticker;
import java.util.BitSet;

/* loaded from: classes6.dex */
public final class BZS extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25482BxK A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C25482BxK A2N() {
        AbstractC88894Cm.A03(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A00 = i;
        this.A02.set(1);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A06 = fbUserSession;
        this.A02.set(0);
    }

    public void A2R(Sticker sticker) {
        this.A01.A0A = sticker;
        this.A02.set(2);
    }
}
