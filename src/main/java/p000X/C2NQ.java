package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.2NQ */
/* loaded from: classes2.dex */
public final class C2NQ {
    public final C2NS A00;
    public final C0M4 A02 = new C271818c(16587);
    public final C0M4 A01 = new C271818c(65725);
    public final C0M4 A03 = new C271818c(100190);
    public final Runnable A04 = new Runnable() { // from class: X.2NR
        public static final String __redex_internal_original_name = "MessagesBroadcasterDebouncer$1";

        public C2NR() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C2NQ c2nq = this.A00;
            ((C1GO) c2nq.A01.get()).A0J();
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A08(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, null, 65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C1OF.A02(new Intent("com.facebook.orca.ACTION_INBOX_BADGE_COUNT_STALE"), (C1OF) c2nq.A02.get());
        }
    };

    public C2NQ() {
        this.A00 = new C2NS((ScheduledExecutorService) C272118f.A01(16429), 1500L, 6000L);
    }
}
