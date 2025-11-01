package p000X;

/* loaded from: classes8.dex */
public final class KRZ implements Runnable {
    public static final String __redex_internal_original_name = "MultimediaVideoEditingController$2";
    public final /* synthetic */ C41801Jno A00;

    public KRZ(C41801Jno c41801Jno) {
        this.A00 = c41801Jno;
    }

    @Override // java.lang.Runnable
    public void run() {
        JUO juo = this.A00.A09;
        if (juo == null) {
            return;
        }
        J5N j5nA1T = juo.A06.A1T(juo.A04, Op0.A03, null);
        int i = 0;
        while (true) {
            long j = i;
            try {
                long j2 = juo.A03;
                if (j >= j2 / 2 || Thread.currentThread().isInterrupted()) {
                    try {
                        j5nA1T.A03.A03();
                        return;
                    } catch (Exception e) {
                        C18960nH.A0H("VideoEditGalleryFrameExtractor", "Exception when releasing video trim frame retriever ", e);
                        return;
                    }
                }
                JUO.A00(juo, j5nA1T, i);
                int i2 = juo.A01;
                long j3 = i2;
                JUO.A00(juo, j5nA1T, ((int) ((j2 / j3) * j3)) - (i2 + i));
                i += i2;
            } catch (Throwable th) {
                try {
                    j5nA1T.A03.A03();
                    throw th;
                } catch (Exception e2) {
                    C18960nH.A0H("VideoEditGalleryFrameExtractor", "Exception when releasing video trim frame retriever ", e2);
                    throw th;
                }
            }
        }
    }
}
