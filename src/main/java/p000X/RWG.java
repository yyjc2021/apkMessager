package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RWG implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$10";
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C50921Oh3 A02;
    public final /* synthetic */ QXJ A03;
    public final /* synthetic */ C6JQ A04;
    public final /* synthetic */ C6JP A05;
    public final /* synthetic */ Integer A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ String A0B;
    public final /* synthetic */ boolean A0C;

    public RWG(C50921Oh3 c50921Oh3, QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, String str4, String str5, long j, long j2, boolean z) {
        this.A02 = c50921Oh3;
        this.A05 = c6jp;
        this.A07 = str;
        this.A08 = str2;
        this.A04 = c6jq;
        this.A03 = qxj;
        this.A01 = j;
        this.A06 = num;
        this.A00 = j2;
        this.A09 = str3;
        this.A0A = str4;
        this.A0C = z;
        this.A0B = str5;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A02);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A05;
            String str = this.A07;
            String str2 = this.A08;
            C6JQ c6jq = this.A04;
            QXJ qxj = this.A03;
            long j = this.A01;
            Integer num = this.A06;
            long j2 = this.A00;
            interfaceC56032Rue.Cdf(qxj, c6jq, c6jp, num, str, str2, this.A09, this.A0A, this.A0B, j, j2, this.A0C);
        }
    }
}
