package com.facebook.location.providers;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.TimeUnit;
import p000X.AbstractC10760Rg;
import p000X.AnonymousClass001;
import p000X.AnonymousClass451;
import p000X.C0RG;
import p000X.C112915Rb;
import p000X.C18P;
import p000X.C272118f;
import p000X.C28231Dh;
import p000X.C49Y;
import p000X.C4EB;
import p000X.C4GU;
import p000X.C99214kJ;
import p000X.Ny5;
import p000X.ODP;

/* loaded from: classes4.dex */
public final class FbLocationStatusMonitor {
    public C4EB A00;
    public C112915Rb A01;
    public ListenableFuture A02;
    public final C49Y A03;
    public final C49Y A04;
    public final C99214kJ A05;
    public final C4GU A06;
    public final FbSharedPreferences A07;
    public final AnonymousClass451 A08;
    public static final String A0A = AbstractC10760Rg.A0Z(FbLocationStatusMonitor.class.getCanonicalName(), ".ACTION_STATUS_STATE_CHANGED");
    public static final String A09 = AbstractC10760Rg.A0Z(FbLocationStatusMonitor.class.getCanonicalName(), ".ACTION_STATUS_CHANGED");

    public FbLocationStatusMonitor() {
        C99214kJ c99214kJ = (C99214kJ) C272118f.A01(131236);
        C49Y c49y = (C49Y) C28231Dh.A01(FbInjector.A00(), 65620);
        C49Y c49y2 = (C49Y) C28231Dh.A01(FbInjector.A00(), 65619);
        FbSharedPreferences fbSharedPreferencesA0W = C18P.A0W();
        AnonymousClass451 anonymousClass451 = (AnonymousClass451) C272118f.A01(16399);
        this.A06 = new Ny5(this, 0);
        this.A05 = c99214kJ;
        this.A03 = c49y;
        this.A04 = c49y2;
        this.A07 = fbSharedPreferencesA0W;
        this.A08 = anonymousClass451;
    }

    public static void A00(FbUserSession fbUserSession, FbLocationStatusMonitor fbLocationStatusMonitor) {
        C112915Rb c112915Rb = fbLocationStatusMonitor.A01;
        fbLocationStatusMonitor.A01 = fbLocationStatusMonitor.A05.A02(C0RG.A0C, false);
        if (fbLocationStatusMonitor.A02 == null) {
            fbLocationStatusMonitor.A02 = fbLocationStatusMonitor.A08.schedule(new ODP(fbUserSession, c112915Rb, fbLocationStatusMonitor), TimeUnit.MILLISECONDS, 500L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r2
      0x001e: PHI (r2v3 boolean) = (r2v1 boolean), (r2v4 boolean) binds: [B:7:0x001c, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(C112915Rb c112915Rb, FbLocationStatusMonitor fbLocationStatusMonitor) {
        boolean z;
        C112915Rb c112915RbA02 = fbLocationStatusMonitor.A05.A02(C0RG.A0C, false);
        fbLocationStatusMonitor.A01 = c112915RbA02;
        if (c112915Rb != null) {
            z = false;
            if (c112915RbA02.A01 != c112915Rb.A01) {
                z = true;
                fbLocationStatusMonitor.A04.Cus(A0A);
                if (c112915Rb != null) {
                    if (fbLocationStatusMonitor.A01.equals(c112915Rb)) {
                        return;
                    }
                }
            }
        }
        Intent intentA08 = AnonymousClass001.A08(A09);
        intentA08.putExtra("state_changed", z);
        fbLocationStatusMonitor.A04.Cur(intentA08);
    }
}
