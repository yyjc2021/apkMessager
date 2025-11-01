package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R$dimen.C01882;

/* renamed from: X.8aW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178628aW {
    public final FbUserSession A00;

    public C178628aW(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A00 = fbUserSession;
    }

    public static final int A00(Context context, int i, int i2, long j, boolean z) {
        int iMax = Math.max(C0CS.A00(context, 100.0f), i2);
        if (i <= 0) {
            return iMax;
        }
        if (j == -1) {
            j = 0;
        }
        int iPow = ((int) ((1.0d - Math.pow(10.0d, (Math.max(4000.0f, j) / 1000.0d) / (-55.0d))) * (i - iMax))) + iMax;
        if (z) {
            iPow += (int) context.getResources().getDimension(C01882._name_removed__res_0x7f19004e);
        }
        return Math.min(Math.max(iMax, iPow), i);
    }
}
