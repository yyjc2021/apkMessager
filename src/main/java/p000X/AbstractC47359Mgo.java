package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.quicksilver.model.QuicksilverIntentExtras;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mgo, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47359Mgo {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0014 A[PHI: r2
      0x0014: PHI (r2v3 X.MSw) = (r2v1 X.MSw), (r2v4 X.MSw) binds: [B:10:0x003d, B:5:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46852MSw A00(QuicksilverIntentExtras quicksilverIntentExtras, N36 n36, boolean z) {
        String str;
        C46852MSw c46852MSw;
        if (!z) {
            N00 n00 = new N00();
            n00.A01 = quicksilverIntentExtras.A08;
            n00.A00(quicksilverIntentExtras.A01);
            N36 n362 = new N36(n00);
            str = quicksilverIntentExtras.A0M;
            String str2 = quicksilverIntentExtras.A0K;
            c46852MSw = new C46852MSw();
            c46852MSw.A00 = n362;
            c46852MSw.A01 = str2;
            if (str == null) {
                str = XplatRemoteAsset.UNKNOWN;
            }
            c46852MSw.A02 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c46852MSw;
        }
        str = "game_switch";
        c46852MSw = new C46852MSw();
        c46852MSw.A00 = n36;
        c46852MSw.A01 = null;
        if (str.length() == 0) {
        }
        c46852MSw.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c46852MSw;
    }
}
