package p000X;

/* loaded from: classes8.dex */
public final class KUK implements Runnable {
    public static final String __redex_internal_original_name = "PaginationLoggingController$2";
    public final /* synthetic */ NN3 A00;
    public final /* synthetic */ C40910JXn A01;

    public KUK(NN3 nn3, C40910JXn c40910JXn) {
        this.A01 = c40910JXn;
        this.A00 = nn3;
    }

    @Override // java.lang.Runnable
    public void run() {
        NN3 nn3 = this.A00;
        C89744Gn c89744Gn = nn3.A01;
        String str = nn3.A05;
        JLA jla = new JLA();
        jla.A00 = str;
        c89744Gn.A00(jla);
    }
}
