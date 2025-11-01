package p000X;

import java.util.Iterator;

/* renamed from: X.Ok4 */
/* loaded from: classes10.dex */
public final class RunnableC51099Ok4 implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$5";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C6JQ A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ String A08;
    public final /* synthetic */ String A09;
    public final /* synthetic */ String A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;

    public RunnableC51099Ok4(C50921Oh3 c50921Oh3, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, boolean z, boolean z2) {
        this.A01 = c50921Oh3;
        this.A03 = c6jp;
        this.A04 = str;
        this.A05 = str2;
        this.A02 = c6jq;
        this.A0C = z;
        this.A0B = z2;
        this.A0A = str3;
        this.A06 = str4;
        this.A00 = j;
        this.A07 = str5;
        this.A08 = str6;
        this.A09 = str7;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A03;
            String str = this.A04;
            String str2 = this.A05;
            C6JQ c6jq = this.A02;
            boolean z = this.A0C;
            boolean z2 = this.A0B;
            interfaceC56032Rue.Cdw(c6jq, c6jp, str, str2, this.A0A, this.A06, this.A07, this.A08, this.A09, this.A00, z, z2);
        }
    }
}
