package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.4rc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C102984rc {
    public C102994rd A00;
    public C0I5 A01 = new C0I5();
    public Object A02;
    public boolean A03;

    @NeverInline
    public void A00(Object obj) {
        this.A03 = true;
        C102994rd c102994rd = this.A00;
        if (c102994rd == null || !c102994rd.A00.A06(obj)) {
            return;
        }
        this.A02 = null;
        this.A00 = null;
        this.A01 = null;
    }

    @NeverInline
    public void A01(Throwable th) {
        this.A03 = true;
        C102994rd c102994rd = this.A00;
        if (c102994rd == null || !c102994rd.A00.A07(th)) {
            return;
        }
        this.A02 = null;
        this.A00 = null;
        this.A01 = null;
    }

    public void finalize() {
        C0I5 c0i5;
        int iA03 = C0DX.A03(-1732257456);
        C102994rd c102994rd = this.A00;
        if (c102994rd != null && !c102994rd.isDone()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("The completer object was garbage collected - this future would otherwise never complete. The tag was: ");
            c102994rd.A00.A07(new C160227f8(AnonymousClass001.A0b(this.A02, sbA0k)));
        }
        if (!this.A03 && (c0i5 = this.A01) != null) {
            c0i5.A06(null);
        }
        C0DX.A09(64917289, iA03);
    }
}
