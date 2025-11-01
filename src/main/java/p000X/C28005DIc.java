package p000X;

/* renamed from: X.DIc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28005DIc implements E79 {
    public final /* synthetic */ C27614Cyd A00;
    public final /* synthetic */ C2JG A01;
    public final /* synthetic */ C2JG A02;

    public C28005DIc(C27614Cyd c27614Cyd, C2JG c2jg, C2JG c2jg2) {
        this.A00 = c27614Cyd;
        this.A02 = c2jg;
        this.A01 = c2jg2;
    }

    @Override // p000X.E79
    public void DJL(String str, String str2, String str3) {
        C27614Cyd c27614Cyd = this.A00;
        c27614Cyd.A05 = str;
        c27614Cyd.A04 = str2;
        c27614Cyd.A03 = str3;
        this.A02.A03(str);
        this.A01.A03(str2);
    }
}
