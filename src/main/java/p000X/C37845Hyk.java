package p000X;

import android.graphics.Bitmap;

/* renamed from: X.Hyk, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37845Hyk extends C4JS {
    public final /* synthetic */ Bitmap A00;
    public final /* synthetic */ InterfaceC44471KxD A01;
    public final /* synthetic */ String A02;

    public C37845Hyk(Bitmap bitmap, InterfaceC44471KxD interfaceC44471KxD, String str) {
        this.A01 = interfaceC44471KxD;
        this.A00 = bitmap;
        this.A02 = str;
    }

    @Override // p000X.C4JS
    public void A03(C4AG c4ag) {
        if (AbstractC36438HSt.A1Y(c4ag)) {
            C2D2 c2d2A0p = AbstractC36435HSq.A0p(c4ag);
            if (c2d2A0p != null) {
                this.A01.BR2(this.A00, c2d2A0p, this.A02);
                c4ag.AGF();
            } else {
                C18960nH.A0E("ImageFetcher", " Fail to fetch image, empty result.");
                this.A01.BQH(c4ag.Anr());
            }
        }
    }

    @Override // p000X.C4JS
    public void A04(C4AG c4ag) {
        C24750yX.A0G(c4ag, 0);
        C18960nH.A0H("ImageFetcher", " Fail to fetch image.", c4ag.Anr());
        this.A01.BQH(c4ag.Anr());
    }
}
