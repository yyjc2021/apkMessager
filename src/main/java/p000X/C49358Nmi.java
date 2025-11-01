package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.Nmi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49358Nmi implements E9G {
    public final /* synthetic */ M0H A00;

    public C49358Nmi(M0H m0h) {
        this.A00 = m0h;
    }

    @Override // p000X.E9G
    public void CKG() {
        M0H m0h = this.A00;
        C48215Mw4 c48215Mw4 = m0h.A0G.A09;
        ImmutableList immutableList = c48215Mw4 == null ? null : c48215Mw4.A0N;
        OYB oyb = ((NMD) m0h).A01;
        if (oyb != null) {
            oyb.onPermissionsGranted();
            NMD.A01(m0h).A0G(immutableList);
        }
        NMD.A01(m0h).A08();
        m0h.A04();
        m0h.A02.BSW(false);
        synchronized (m0h) {
            m0h.A04 = true;
            m0h.A07();
        }
    }

    @Override // p000X.E9G
    public void CcL(String str, String str2) {
        OYB oyb = ((NMD) this.A00).A01;
        if (oyb != null) {
            oyb.CcL(str, str2);
        }
    }
}
