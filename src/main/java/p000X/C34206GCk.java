package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;

/* renamed from: X.GCk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34206GCk {
    public long A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public final void A00(Context context, FbUserSession fbUserSession, C5TV c5tv, int i) {
        if (c5tv.A05 || c5tv.A04) {
            return;
        }
        C3JG c3jg = (C3JG) AbstractC272018e.A05(98603);
        if (this.A01 || this.A02) {
            return;
        }
        c3jg.A00(context, Integer.valueOf(i), String.valueOf(c5tv.A0G.A02), ((FbUserSessionImpl) fbUserSession).A00);
        c5tv.A05 = true;
    }

    public final void A01(Context context, FbUserSession fbUserSession, C5TV c5tv, boolean z) {
        if (z) {
            if (ECI.A0G().now() - this.A00 >= 2000) {
                A00(context, fbUserSession, c5tv, 1);
            }
            this.A03 = false;
            this.A00 = 0L;
        }
    }
}
