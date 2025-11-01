package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.jsi.module.JsiHeapInfo;

/* renamed from: X.4kP */
/* loaded from: classes4.dex */
public final class C99274kP {
    public final C0M4 A06 = C271818c.A00(100313);
    public final C0M4 A02 = C271818c.A00(100312);
    public final C0M4 A0A = C271818c.A00(16901);
    public final C0M4 A05 = C271818c.A00(32911);
    public final C0M4 A09 = C271818c.A00(49645);
    public final C0M4 A03 = C271818c.A00(132723);
    public final Context A00 = FbInjector.A00();
    public final C0M4 A08 = C271818c.A00(131228);
    public final C0M4 A07 = C271818c.A00(131940);
    public final C0M4 A04 = C271818c.A00(131129);
    public final C0M4 A01 = C271818c.A00(65725);
    public final C0M4 A0B = C271818c.A00(99134);

    public static void A00(C99274kP c99274kP, C2L6 c2l6, String str, String str2) throws InterruptedException {
        JsiHeapInfo jsiHeapInfoA01 = ((C48649NEl) c99274kP.A0B.get()).A01();
        long stat = jsiHeapInfoA01.getStat("allocatedBytes", str2);
        if (stat > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "allocated"), stat);
        }
        long stat2 = jsiHeapInfoA01.getStat("heapSize", str2) + jsiHeapInfoA01.getStat("blockBytes", str2);
        if (stat2 > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "size"), stat2);
        }
        long stat3 = jsiHeapInfoA01.getStat("numCollections", str2);
        if (stat3 > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "collections"), stat3);
        }
        long stat4 = jsiHeapInfoA01.getStat("totalAllocatedBytes", str2);
        if (stat4 > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "total_allocated_bytes"), stat4);
        }
        long stat5 = jsiHeapInfoA01.getStat("mallocSizeEstimate", str2) + jsiHeapInfoA01.getStat("mallocBytes", str2);
        if (stat5 > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "malloc_size"), stat5);
        }
        long stat6 = jsiHeapInfoA01.getStat("va", str2);
        if (stat6 > 0) {
            c2l6.A0o(AbstractC10760Rg.A0Z(str, "va"), stat6);
        }
        String[] strArr = JsiHeapInfo.COMMON_STATS;
        int i = 0;
        do {
            String str3 = strArr[i];
            long stat7 = jsiHeapInfoA01.getStat(str3, str2);
            if (stat7 != 0) {
                c2l6.A0o(AbstractC10760Rg.A0Z(str, str3), stat7);
            }
            i++;
        } while (i < 15);
    }
}
