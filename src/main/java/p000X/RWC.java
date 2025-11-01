package p000X;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class RWC implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$9";
    public final /* synthetic */ C50921Oh3 A00;
    public final /* synthetic */ QXJ A01;
    public final /* synthetic */ C6JQ A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ Integer A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;

    public RWC(C50921Oh3 c50921Oh3, QXJ qxj, C6JQ c6jq, C6JP c6jp, Integer num, String str, String str2, String str3, boolean z, boolean z2) {
        this.A00 = c50921Oh3;
        this.A03 = c6jp;
        this.A05 = str;
        this.A06 = str2;
        this.A02 = c6jq;
        this.A01 = qxj;
        this.A04 = num;
        this.A09 = z;
        this.A08 = z2;
        this.A07 = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A00);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A03;
            String str = this.A05;
            String str2 = this.A06;
            C6JQ c6jq = this.A02;
            interfaceC56032Rue.CdT(this.A01, c6jq, c6jp, this.A04, str, str2, this.A07, this.A09, this.A08);
        }
    }
}
