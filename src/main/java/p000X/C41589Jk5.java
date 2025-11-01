package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.video.common.playerorigin.PlayerOrigin;

/* renamed from: X.Jk5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41589Jk5 {
    public final C273418w A00 = C273318u.A00(16425);
    public final C273418w A01 = C273518x.A00(115024);

    public static final boolean A00(PlayerOrigin playerOrigin) {
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72343355392206719L) && (C24750yX.areEqual(playerOrigin, PlayerOrigin.A0e) || C24750yX.areEqual(playerOrigin, PlayerOrigin.A08))) {
            return mobileConfigUnsafeContext.Ac4(2378186364605966208L);
        }
        return false;
    }
}
