package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.6FR */
/* loaded from: classes4.dex */
public final class C6FR extends C79J {
    public InterfaceC1519178w A00;
    public EnumC130866Dq A01;
    public String A02;
    public String A03;
    public boolean A04;

    @NeverInline
    public C6FR(C130856Dp c130856Dp) {
        super(c130856Dp);
        ((C79J) this).A01 = C17700kr.A00;
        ((C79J) this).A01 = ((C79K) c130856Dp).A01;
        ((C79J) this).A00 = ((C79K) c130856Dp).A00;
        this.A00 = C6FS.A1W;
        this.A02 = c130856Dp.A02;
        this.A01 = c130856Dp.A01;
        this.A00 = c130856Dp.A00;
        this.A03 = c130856Dp.A03;
        this.A04 = c130856Dp.A04;
    }

    @Override // p000X.AbstractC187598s8
    public /* bridge */ /* synthetic */ InterfaceC164647mX A00() {
        return new C130856Dp(this);
    }

    public C6FR() {
        this.A00 = C6FS.A1W;
    }
}
