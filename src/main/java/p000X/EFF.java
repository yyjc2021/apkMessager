package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.List;

/* loaded from: classes7.dex */
public final class EFF {
    public FbUserSession A01;
    public C5TY A02;
    public ImmutableList A03;
    public List A04;
    public boolean A05;
    public boolean A06;
    public int A00 = 0;
    public final C0M4 A08 = C271918d.A00(16396);
    public final C0M4 A07 = C271818c.A00(66086);
    public final Runnable A0A = new H9W(this);
    public final Runnable A09 = new H9X(this);

    public static void A00(EFF eff) {
        FbUserSession fbUserSession = eff.A01;
        if (fbUserSession != null) {
            long j = (eff.A06 || eff.A05) ? 2000L : 90000L;
            ((C100454mZ) C1C7.A04(fbUserSession, 98459)).A00("UnifiedLoggingDwellEndTrigger", "Posting timeout runnable delayed by %dms", C18N.A1a(j));
            AbstractC93734aB.A0I(eff.A08).postDelayed(eff.A0A, j);
        }
    }

    public void A01() {
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession != null) {
            ((C100454mZ) C1C7.A04(fbUserSession, 98459)).A00("UnifiedLoggingDwellEndTrigger", "Canceling timeout runnable", C18N.A1Z());
        }
        AbstractC93734aB.A0I(this.A08).removeCallbacks(this.A0A);
        this.A06 = false;
        this.A03 = null;
        this.A05 = false;
    }

    public void A02() {
        AbstractC93734aB.A0I(this.A08).removeCallbacks(this.A09);
    }

    public void A03(C51b c51b, ImmutableList immutableList, List list) {
        this.A06 = true;
        this.A03 = immutableList;
        this.A04 = list;
        if (c51b == C51b.A0J) {
            A00(this);
        }
        C0M4 c0m4 = this.A08;
        Handler handlerA0I = AbstractC93734aB.A0I(c0m4);
        Runnable runnable = this.A09;
        handlerA0I.removeCallbacks(runnable);
        AbstractC93734aB.A0I(c0m4).postDelayed(runnable, this.A00 * 1000);
    }
}
