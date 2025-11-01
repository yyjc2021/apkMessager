package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.9Ji */
/* loaded from: classes5.dex */
public final class C195359Ji extends AbstractC88894Cm {
    public C41681s6 A00;
    public C197009Pt A01;
    public BitSet A02;
    public String[] A03;

    public static C197009Pt A06(C195359Ji c195359Ji) {
        AbstractC88894Cm.A04(c195359Ji.A02, c195359Ji.A03);
        c195359Ji.A0D();
        return c195359Ji.A01;
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A04 = fbUserSession;
        this.A02.set(1);
    }

    public void A2P(C29V c29v) {
        this.A01.A05 = c29v;
        this.A02.set(3);
    }

    public void A2Q(C29T c29t) {
        this.A01.A06 = c29t;
        this.A02.set(4);
    }

    public void A2R(MigColorScheme migColorScheme) {
        this.A01.A07 = migColorScheme;
        this.A02.set(0);
    }

    public void A2S(CharSequence charSequence) {
        this.A01.A08 = charSequence;
        this.A02.set(2);
    }
}
