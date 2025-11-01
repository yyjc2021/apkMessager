package p000X;

import android.os.Build;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.91B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C91B {
    public boolean A02;
    public final int A03;
    public static final List A07 = Arrays.asList("SM-N770F", "SM-A515F");
    public static final C91B A05 = new C91B(2);
    public static final C91B A06 = new C91B(3);
    public final Object A04 = new Object();
    public int A01 = 0;
    public int A00 = 0;

    public C91B(int i) {
        this.A02 = false;
        this.A03 = i;
        if (A07.contains(Build.MODEL) && i == 2) {
            this.A02 = true;
        }
    }

    public static void A00(final C91B c91b) {
        if (A07.contains(Build.MODEL)) {
            return;
        }
        Object obj = c91b.A04;
        synchronized (obj) {
            if (c91b.A00 == 0) {
                Thread thread = new Thread(new Runnable() { // from class: X.91C
                    public static final String __redex_internal_original_name = "GlCapabilitiesCache$1";

                    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
                        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:125:0x0187
                        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
                        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
                        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
                        */
                    /* JADX WARN: Not initialized variable reg: 10, insn: 0x017b: IGET (r1 I:X.91B) = (r10 I:X.91C) X.91C.A00 X.91B, block:B:120:0x0178 */
                    /* JADX WARN: Type inference failed for: r10v0, types: [X.91C] */
                    @Override // java.lang.Runnable
                    public void run() {
                        /*
                            Method dump skipped, instructions count: 394
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: p000X.C91C.run():void");
                    }
                });
                thread.setDaemon(true);
                thread.start();
                c91b.A00 = 1;
            }
            long jCurrentTimeMillis = 500;
            while (c91b.A00 != 2 && jCurrentTimeMillis > 0) {
                try {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    obj.wait(jCurrentTimeMillis);
                    jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
