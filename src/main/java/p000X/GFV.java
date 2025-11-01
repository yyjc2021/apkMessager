package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GFV {
    public static G5K A00(Context context, FbUserSession fbUserSession, C58397TCz c58397TCz, ImmutableList immutableList, String str, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        G5K g5k = new G5K();
        g5k.A01 = fbUserSession;
        g5k.A00 = context;
        g5k.A02 = c58397TCz;
        g5k.A05 = immutableList;
        g5k.A07 = z;
        g5k.A06 = str;
        g5k.A03 = (C184108lM) AbstractC272018e.A05(115226);
        g5k.A04 = (HT1) ECG.A0p();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return g5k;
    }
}
