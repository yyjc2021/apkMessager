package p000X;

import android.graphics.Bitmap;
import android.net.Uri;

/* renamed from: X.KBs */
/* loaded from: classes8.dex */
public final class C42546KBs implements InterfaceC56122RwN {
    public final /* synthetic */ C40882JWl A00;
    public final /* synthetic */ JXK A01;

    public C42546KBs(C40882JWl c40882JWl, JXK jxk) {
        this.A01 = jxk;
        this.A00 = c40882JWl;
    }

    @Override // p000X.InterfaceC56122RwN
    public void Bp2(Uri uri, int i, int i2, int i3) {
        JXK jxk = this.A01;
        C42041JuR c42041JuR = jxk.A02;
        C2D2 c2d2A0O = c42041JuR.A10() ? c42041JuR.A0O(i, i2, i3) : null;
        try {
            C40882JWl c40882JWl = this.A00;
            InterfaceC44621Kzf interfaceC44621Kzf = jxk.A08;
            c40882JWl.A00(uri, c2d2A0O, null, interfaceC44621Kzf.AyL(), interfaceC44621Kzf.Ayf(), -1, -2);
        } finally {
            C2D2.A04(c2d2A0O);
        }
    }

    @Override // p000X.InterfaceC55679Rmg
    public void BtY(Throwable th) {
        C40828JUf c40828JUf = this.A00.A01;
        C273418w.A0E(c40828JUf.A0A).execute(new KS2(c40828JUf));
    }

    @Override // p000X.InterfaceC56122RwN
    public void Btd(Bitmap bitmap) {
        C2D2 c2d2A00 = HXY.A00(bitmap);
        C24750yX.A0C(c2d2A00);
        try {
            JXK jxk = this.A01;
            C42041JuR c42041JuR = jxk.A02;
            C2D2 c2d2A0R = c42041JuR.A10() ? c42041JuR.A0R(c2d2A00, false) : c2d2A00.A07();
            try {
                JXK.A00(c2d2A0R.A07(), this.A00, jxk, true);
                c2d2A0R.close();
            } catch (Throwable th) {
                C2D2.A04(c2d2A0R);
                throw th;
            }
        } finally {
            c2d2A00.close();
        }
    }
}
