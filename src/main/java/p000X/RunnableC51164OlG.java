package p000X;

import java.util.Iterator;

/* renamed from: X.OlG */
/* loaded from: classes10.dex */
public final class RunnableC51164OlG implements Runnable {
    public static final String __redex_internal_original_name = "ListenerDispatcher$12";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C50921Oh3 A01;
    public final /* synthetic */ C6JQ A02;
    public final /* synthetic */ C6JP A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;
    public final /* synthetic */ String A06;
    public final /* synthetic */ String A07;
    public final /* synthetic */ boolean A08;

    public RunnableC51164OlG(C50921Oh3 c50921Oh3, C6JQ c6jq, C6JP c6jp, String str, String str2, String str3, String str4, long j, boolean z) {
        this.A01 = c50921Oh3;
        this.A03 = c6jp;
        this.A02 = c6jq;
        this.A05 = str;
        this.A06 = str2;
        this.A04 = str3;
        this.A00 = j;
        this.A08 = z;
        this.A07 = str4;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator itA00 = C50921Oh3.A00(this.A01);
        while (itA00.hasNext()) {
            InterfaceC56032Rue interfaceC56032Rue = (InterfaceC56032Rue) itA00.next();
            C6JP c6jp = this.A03;
            interfaceC56032Rue.CdM(this.A02, c6jp, this.A05, this.A06, this.A04, this.A07, this.A00, this.A08);
        }
    }
}
