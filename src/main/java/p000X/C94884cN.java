package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4cN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C94884cN {
    public String A01;
    public boolean A02;
    public final Object A04 = new Object();
    public long A00 = Long.MAX_VALUE;
    public final C273418w A03 = C273518x.A00(65918);

    @NeverInline
    public C94884cN() {
    }

    public static final void A00(C94884cN c94884cN, String str) {
        synchronized (c94884cN.A04) {
            if (c94884cN.A02) {
                c94884cN.A00 = Long.MAX_VALUE;
                c94884cN.A02 = false;
                String str2 = c94884cN.A01;
                c94884cN.A01 = "";
                C00B.A00(AbstractC10760Rg.A0x("MobileConfig ", str, ": ", str2));
            }
        }
    }
}
