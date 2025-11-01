package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.BitSet;

/* renamed from: X.BZq */
/* loaded from: classes6.dex */
public final class C24069BZq extends AbstractC88894Cm {
    public C41681s6 A00;
    public C25448Bwm A01;
    public BitSet A02;
    public String[] A03;

    public static C25448Bwm A06(C24069BZq c24069BZq) {
        AbstractC88894Cm.A02(c24069BZq.A02, c24069BZq.A03);
        c24069BZq.A0D();
        return c24069BZq.A01;
    }

    public static void A07(C24069BZq c24069BZq, AbstractC26053CPw abstractC26053CPw, MigColorScheme migColorScheme) {
        c24069BZq.A01.A03 = migColorScheme;
        c24069BZq.A02.set(0);
        c24069BZq.A01.A01 = abstractC26053CPw;
        c24069BZq.A02.set(2);
        c24069BZq.A01.A02 = (C27035Cnl) AbstractC272018e.A05(82103);
        c24069BZq.A02.set(3);
    }

    @Override // p000X.AbstractC88894Cm
    public /* bridge */ /* synthetic */ C1GB A2N() {
        return A06(this);
    }

    public void A2O(FbUserSession fbUserSession) {
        this.A01.A00 = fbUserSession;
        this.A02.set(1);
    }
}
