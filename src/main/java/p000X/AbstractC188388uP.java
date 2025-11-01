package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.8uP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC188388uP {
    public static final boolean A00(C115585c8 c115585c8, PlayerOrigin playerOrigin, boolean z) {
        String string;
        String strA19;
        C24750yX.A0G(c115585c8, 2);
        if (playerOrigin == null || (string = playerOrigin.toString()) == null || string.length() == 0) {
            return false;
        }
        if (c115585c8.A3W) {
            strA19 = c115585c8.A0I;
        } else {
            strA19 = AbstractC165607oQ.A19(C1DO.A09, c115585c8.A4q, 36874574900101492L);
            c115585c8.A0I = strA19;
            c115585c8.A3W = true;
        }
        return C115585c8.A00(strA19).contains(string) && !z;
    }
}
