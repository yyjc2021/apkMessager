package p000X;

/* loaded from: classes8.dex */
public final class KZT implements Runnable {
    public static final String __redex_internal_original_name = "NTSetMinifiedAttributeAction$1";
    public final /* synthetic */ C38854IbM A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ Integer A02;
    public final /* synthetic */ Object A03;
    public final /* synthetic */ String A04;
    public final /* synthetic */ String A05;

    public KZT(C38854IbM c38854IbM, C118825ig c118825ig, Integer num, Object obj, String str, String str2) {
        this.A00 = c38854IbM;
        this.A01 = c118825ig;
        this.A02 = num;
        this.A03 = obj;
        this.A05 = str;
        this.A04 = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        C118825ig c118825ig = this.A01;
        AbstractC36435HSq.A0x(c118825ig).A05(c118825ig, this.A03, this.A05, this.A04, this.A02.intValue());
    }
}
