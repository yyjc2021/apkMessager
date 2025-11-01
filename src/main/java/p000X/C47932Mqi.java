package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.ArrayList;
import java.util.concurrent.Executors;

/* renamed from: X.Mqi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C47932Mqi {
    public final ArrayList A01 = AnonymousClass001.A0t();
    public int A00 = 0;

    public C47932Mqi() {
        C1BN.A0B();
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        int iA03 = C18N.A03(mobileConfigUnsafeContext, 36594762040936895L);
        int iMax = Math.max(C18N.A03(mobileConfigUnsafeContext, 36594762046114248L), 1);
        for (int i = 0; i < iMax; i++) {
            this.A01.add(Executors.newFixedThreadPool(1, new ThreadFactoryC50216OHb(this, iA03, i)));
        }
    }
}
