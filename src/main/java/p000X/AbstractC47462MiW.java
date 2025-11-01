package p000X;

import org.pytorch.LiteNativePeer;
import redex.C$StoreFenceHelper;

/* renamed from: X.MiW, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47462MiW {
    public static C46777MPj A00(String str) {
        MF5 mf5 = MF5.A00;
        LiteNativePeer liteNativePeer = new LiteNativePeer();
        liteNativePeer.mHybridData = LiteNativePeer.initHybrid(str, null, mf5.jniCode);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C46777MPj c46777MPj = new C46777MPj();
        c46777MPj.A00 = liteNativePeer;
        return c46777MPj;
    }
}
