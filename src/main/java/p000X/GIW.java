package p000X;

/* loaded from: classes7.dex */
public final class GIW {
    public final C273418w A01 = ECG.A0G();
    public final C273418w A00 = AbstractC165607oQ.A0P();
    public final C0SJ A02 = new C0SJ(0);

    public static final long A00(GIW giw) {
        C0SJ c0sj = giw.A02;
        if (!c0sj.containsKey("video_tab")) {
            c0sj.put("video_tab", Long.valueOf(C273418w.A01(giw.A00)));
        }
        Object obj = c0sj.get("video_tab");
        if (obj != null) {
            return AnonymousClass001.A07(obj);
        }
        throw AnonymousClass001.A0O();
    }
}
