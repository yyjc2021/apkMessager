package p000X;

import android.content.Intent;

/* renamed from: X.11B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C11B implements AnonymousClass116 {
    public Intent A00;
    public C072109v A01;
    public String A02;

    @Override // p000X.AnonymousClass116
    public boolean BcY() {
        C061604x c061604x = new C061604x();
        c061604x.A01 = AbstractC061404v.A02(((C07890Cs) AbstractC07800Ch.A00).A08);
        c061604x.A04(this.A02);
        c061604x.A01();
        return c061604x.A00().A04(this.A01.A00, this.A00, null);
    }

    @Override // p000X.AnonymousClass116
    public void DKJ() throws C11F {
        C11F c11f;
        C061604x c061604x = new C061604x();
        c061604x.A01 = AbstractC061404v.A02(((C07890Cs) AbstractC07800Ch.A00).A08);
        c061604x.A04(this.A02);
        c061604x.A01();
        C061704y c061704yA00 = c061604x.A00();
        C11A c11a = new C11A();
        if (!c061704yA00.A04(this.A01.A00, this.A00, c11a) && (c11f = c11a.A00) != null) {
            throw c11f;
        }
    }

    @Override // p000X.AnonymousClass116
    public boolean BcX() {
        try {
            DKJ();
            return true;
        } catch (C11F e) {
            C18960nH.A0I("FBNS_DEFAULT_DOMAIN", "Error verifying signature", e);
            return false;
        }
    }
}
