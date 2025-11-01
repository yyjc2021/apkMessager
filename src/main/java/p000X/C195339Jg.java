package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.9Jg */
/* loaded from: classes5.dex */
public final class C195339Jg extends AbstractC88894Cm {
    public C41681s6 A00;
    public C9Q5 A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public C9Q5 A2N() {
        AbstractC88894Cm.A04(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(int i) {
        this.A01.A00 = i;
        this.A02.set(2);
    }

    public void A2Q(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(3);
    }

    public void A2R(C5NW c5nw) {
        this.A01.A03 = c5nw;
        this.A02.set(4);
    }

    public void A2S(C142566lf c142566lf) {
        this.A01.A04 = c142566lf;
        this.A02.set(0);
    }

    public void A2T(C147186tn c147186tn) {
        this.A01.A05 = c147186tn;
        this.A02.set(1);
    }
}
