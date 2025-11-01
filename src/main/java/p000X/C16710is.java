package p000X;

import com.facebook.mobileboost.framework.p075os.jni.lite.MobileBoostNativeLite;

/* renamed from: X.0is, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C16710is extends AbstractC16610ii {
    public C24460xo A00;
    public String A01;

    @Override // p000X.AbstractC16610ii
    public boolean A00() {
        try {
            String str = this.A01;
            int i = this.A00.A00;
            MobileBoostNativeLite.mlockPages(str, i & 255, (i >> 14) & 65535, (i >> 30) & 3, false);
            return true;
        } catch (Exception e) {
            AbstractC16560id.A02("MobileBoostOptimizationResult", "Failed to unlock memory", e);
            return false;
        }
    }
}
