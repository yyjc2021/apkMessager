package p000X;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.SIn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56576SIn extends C48K {
    public static final AtomicBoolean A00 = AbstractC93744aC.A10();

    @Override // p000X.C48K
    public int A02() {
        return 3;
    }

    @Override // p000X.C48K
    public void A05() {
        TKd.A00(5);
    }

    @Override // p000X.C48K
    public boolean A06() {
        UAC uac = TKd.A00;
        if (uac == C58885TeP.A00) {
            return true;
        }
        boolean z = AbstractC17240jy.A00;
        if ((z ? TKd.A02[5] : TKd.A03[5]) == null || TKd.A01.getAndSet(true)) {
            return true;
        }
        U6R u6r = z ? TKd.A02[5] : TKd.A03[5];
        if (u6r == null) {
            return true;
        }
        u6r.toString();
        uac.badTimeToDoGc(u6r);
        return true;
    }
}
