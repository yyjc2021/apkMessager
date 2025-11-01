package p000X;

import com.facebook.stash.core.Stash;
import java.util.concurrent.TimeUnit;

/* renamed from: X.NfA, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49021NfA implements C4H3 {
    public Stash A00;
    public boolean A01;
    public final C0M4 A02;
    public final InterfaceC50553OYf A03;
    public final C50722Lj A04;

    public C49021NfA() {
        C50722Lj c50722Lj = (C50722Lj) C272118f.A01(67578);
        C271818c c271818cA0G = AbstractC93744aC.A0G();
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        this.A04 = c50722Lj;
        this.A02 = c271818cA0G;
        C31701Wa c31701Wa = new C31701Wa();
        c31701Wa.A04(2073600000L, TimeUnit.MILLISECONDS);
        this.A03 = c31701Wa.A02();
        this.A00 = null;
        this.A01 = false;
    }

    public static boolean A00(C49021NfA c49021NfA) {
        if (!c49021NfA.A01) {
            if (c49021NfA.A00 == null) {
                try {
                    c49021NfA.A00 = c49021NfA.A04.AMI(2037153035);
                } catch (Exception e) {
                    c49021NfA.A01 = true;
                    C18N.A0I(c49021NfA.A02).softReport("ResumableUploadCache_disk_cache_init_failed cd_v2", e);
                }
                if (c49021NfA.A00 != null) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // p000X.C4H3
    public void AG0() {
        Stash stash;
        if (!A00(this) || (stash = this.A00) == null) {
            return;
        }
        stash.removeAll();
    }
}
