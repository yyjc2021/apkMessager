package p000X;

import android.graphics.Bitmap;

/* renamed from: X.9xU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209389xU {
    public final /* synthetic */ InterfaceC22296AjJ A00;
    public final /* synthetic */ C8D2 A01;
    public final /* synthetic */ C9CC A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C209389xU(InterfaceC22296AjJ interfaceC22296AjJ, C8D2 c8d2, C9CC c9cc, boolean z, boolean z2) {
        this.A01 = c8d2;
        this.A00 = interfaceC22296AjJ;
        this.A02 = c9cc;
        this.A04 = z;
        this.A03 = z2;
    }

    public void A00(Bitmap bitmap) {
        if (this.A04) {
            this.A01.A0e.C3d(this.A03 ? 16 : 7);
        }
        C8D2 c8d2 = this.A01;
        c8d2.A0R.post(new ARG(bitmap, this));
        c8d2.A0r = false;
    }

    public void A01(Throwable th) {
        if (this.A04) {
            this.A01.A0e.C3c(this.A03 ? 16 : 7);
        }
        C8D2 c8d2 = this.A01;
        c8d2.A0b.A04(this.A02);
        c8d2.A0R.post(new ARH(this, th));
        c8d2.A0r = false;
    }
}
