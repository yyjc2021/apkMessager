package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.IJk */
/* loaded from: classes8.dex */
public final class C38387IJk extends AbstractC88894Cm {
    public C41681s6 A00;
    public IVL A01;
    public BitSet A02;
    public String[] A03;

    @Override // p000X.AbstractC88894Cm
    /* renamed from: A2O */
    public IVL A2N() {
        AbstractC88894Cm.A02(this.A02, this.A03);
        A0D();
        return this.A01;
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A01.A01 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(String str) {
        this.A01.A07 = str;
        this.A02.set(3);
    }

    public void A2R(boolean z) {
        this.A01.A08 = z;
        this.A02.set(1);
    }

    public void A2S(boolean z) {
        this.A01.A09 = z;
        this.A02.set(2);
    }
}
