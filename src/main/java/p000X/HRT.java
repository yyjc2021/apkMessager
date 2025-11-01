package p000X;

/* loaded from: classes7.dex */
public interface HRT {
    static void A00(HRT hrt, String str) {
        hrt.onError(new Error(str));
    }

    void onError(Throwable th);
}
