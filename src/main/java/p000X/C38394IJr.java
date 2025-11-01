package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.BitSet;

/* renamed from: X.IJr */
/* loaded from: classes8.dex */
public final class C38394IJr extends AbstractC88894Cm {
    public IVH A00;
    public C41681s6 A01;
    public BitSet A02;
    public String[] A03;

    public static IVH A06(C38394IJr c38394IJr) {
        AbstractC88894Cm.A03(c38394IJr.A02, c38394IJr.A03);
        c38394IJr.A0D();
        return c38394IJr.A00;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(int i) {
        this.A00.A02 = i;
        this.A02.set(2);
    }

    public void A2P(FbUserSession fbUserSession) {
        this.A00.A04 = fbUserSession;
        this.A02.set(0);
    }

    public void A2Q(CharSequence charSequence) {
        this.A00.A06 = charSequence;
        this.A02.set(1);
    }
}
