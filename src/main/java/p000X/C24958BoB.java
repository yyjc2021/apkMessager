package p000X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import redex.C$StoreFenceHelper;

/* renamed from: X.BoB, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24958BoB extends C1H4 {
    public final long A00;
    public final Drawable A01;
    public final Uri A02;
    public final C29X A03;

    public C24958BoB(Drawable drawable, Uri uri, C29X c29x, long j) {
        this.A02 = uri;
        this.A01 = drawable;
        this.A00 = j;
        this.A03 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        Uri uri = this.A02;
        if (uri == null) {
            Drawable drawable = this.A01;
            C29X c29x = this.A03;
            C41681s6 c41681s6 = c479229a.A06;
            return drawable != null ? AbstractC22354AkF.A0e(c29x, AbstractC165637oT.A0X(drawable, c41681s6)) : C2H5.A0Q(c41681s6, c29x);
        }
        Drawable drawable2 = this.A01;
        long j = this.A00;
        C29X c29x2 = this.A03;
        C25253Bt8 c25253Bt8 = new C25253Bt8();
        c25253Bt8.A02 = uri;
        c25253Bt8.A01 = drawable2;
        c25253Bt8.A00 = j;
        c25253Bt8.A03 = c29x2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c25253Bt8;
    }
}
