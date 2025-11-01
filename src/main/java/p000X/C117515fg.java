package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.stash.core.Stash;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.5fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C117515fg implements C4H3 {
    public final Stash A02;
    public final Map A03;
    public final C0M4 A01 = new C271818c(67578);
    public final C0M4 A00 = new C271818c(65727);

    public C117515fg(FbUserSession fbUserSession) {
        Stash stashA0C;
        ((C29561Jx) C272118f.A01(67657)).A00(this);
        try {
            stashA0C = ((C50722Lj) this.A01.get()).A0C(fbUserSession, 1511590809);
        } catch (Exception e) {
            C18N.A0I(this.A00).softReport("Failed to initialize DiskCache for PhaseTwoUploadCache, compactdisk_v2 implementation", e);
            stashA0C = null;
        }
        this.A02 = stashA0C;
        this.A03 = new HashMap();
    }

    @Override // p000X.C4H3
    public void AG0() {
        this.A03.clear();
        Stash stash = this.A02;
        if (stash != null) {
            stash.removeAll();
        }
    }
}
