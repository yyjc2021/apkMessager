package p000X;

/* renamed from: X.7V9, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C7V9 {
    public static final C6Jh A00(C6JP c6jp) {
        C6Jh c6Jh = new C6Jh();
        long j = c6jp.A04;
        c6Jh.A06("total_frame_count", Long.valueOf(c6jp.A08 + j));
        c6Jh.A06("dropped_frame_count", Long.valueOf(j));
        c6Jh.A06("large_dropped_frame_count", C18N.A0l(c6jp.A05));
        c6Jh.A06("very_large_dropped_frame_count", C18N.A0l(c6jp.A0A));
        return c6Jh;
    }
}
