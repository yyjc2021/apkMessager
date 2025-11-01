package p000X;

/* loaded from: classes8.dex */
public final class KWK implements Runnable {
    public static final String __redex_internal_original_name = "PaginationLoggingController$1";
    public final /* synthetic */ long A00;
    public final /* synthetic */ NN3 A01;
    public final /* synthetic */ C40910JXn A02;

    public KWK(NN3 nn3, C40910JXn c40910JXn, long j) {
        this.A02 = c40910JXn;
        this.A01 = nn3;
        this.A00 = j;
    }

    @Override // java.lang.Runnable
    public void run() {
        NN3 nn3 = this.A01;
        C89744Gn c89744Gn = nn3.A01;
        String str = nn3.A05;
        Integer num = nn3.A03;
        long j = this.A00;
        int i = nn3.A00;
        String str2 = nn3.A04;
        Exception exc = nn3.A02;
        C40807JTi c40807JTi = new C40807JTi();
        c40807JTi.A05 = str;
        c40807JTi.A03 = num;
        c40807JTi.A01 = j;
        c40807JTi.A00 = i;
        c40807JTi.A04 = str2;
        c40807JTi.A02 = exc;
        c89744Gn.A00(c40807JTi);
    }
}
