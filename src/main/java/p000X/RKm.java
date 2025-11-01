package p000X;

import java.util.concurrent.locks.ReadWriteLock;

/* loaded from: classes10.dex */
public final class RKm implements Runnable {
    public static final String __redex_internal_original_name = "EmojiCompatInitializer$LoadEmojiCompatRunnable";

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC11170Te.A02("EmojiCompat.EmojiCompatInitializer.run", 1671979878);
            if (C53770Qaj.A09 != null) {
                C53770Qaj c53770QajA00 = C53770Qaj.A00();
                C06D.A06(AbstractC93754aD.A1R(c53770QajA00.A00), "Set metadataLoadStrategy to LOAD_STRATEGY_MANUAL to execute manual loading");
                if (c53770QajA00.A01() != 1) {
                    ReadWriteLock readWriteLock = c53770QajA00.A06;
                    readWriteLock.writeLock().lock();
                    try {
                        if (c53770QajA00.A07 == 0) {
                            AbstractC50865Og0.A1X(readWriteLock);
                        } else {
                            c53770QajA00.A07 = 0;
                            AbstractC50865Og0.A1X(readWriteLock);
                            c53770QajA00.A01.A00();
                        }
                    } catch (Throwable th) {
                        AbstractC50865Og0.A1X(readWriteLock);
                        throw th;
                    }
                }
            }
            AbstractC11170Te.A00(1694125311);
        } catch (Throwable th2) {
            AbstractC11170Te.A00(-1024527489);
            throw th2;
        }
    }
}
