package p000X;

import android.graphics.Shader;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JDB {
    public static final IFn A00(Shader.TileMode tileMode, BTS bts, long j, long j2) {
        C38291IFb c38291IFb = new C38291IFb();
        c38291IFb.A03 = bts;
        c38291IFb.A01 = j;
        c38291IFb.A00 = j2;
        c38291IFb.A02 = tileMode;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        IFn iFn = new IFn();
        iFn.A00 = c38291IFb;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iFn;
    }
}
