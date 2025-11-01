package p000X;

import android.graphics.Bitmap;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.KZs */
/* loaded from: classes8.dex */
public final class RunnableC43148KZs implements Runnable {
    public static final String __redex_internal_original_name = "ScrubberPreviewThumbnailController$updateCurrentShowingBitmapRefInBackgroundThread$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ int A02;
    public final /* synthetic */ FbUserSession A03;
    public final /* synthetic */ C2D2 A04;
    public final /* synthetic */ C42015Jtq A05;
    public final /* synthetic */ boolean A06;

    public RunnableC43148KZs(FbUserSession fbUserSession, C2D2 c2d2, C42015Jtq c42015Jtq, int i, int i2, int i3, boolean z) {
        this.A05 = c42015Jtq;
        this.A04 = c2d2;
        this.A00 = i;
        this.A03 = fbUserSession;
        this.A02 = i2;
        this.A01 = i3;
        this.A06 = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C2D2 c2d2A08;
        C2D2 c2d2A02;
        C42015Jtq c42015Jtq = this.A05;
        if (c42015Jtq.A0I) {
            return;
        }
        C2D2 c2d2 = this.A04;
        if (c2d2 != null) {
            c2d2A08 = c2d2.A08();
            if (c2d2A08 != null && c2d2A08.A0A() && !AbstractC22353AkE.A0D(c2d2A08).isRecycled()) {
                Object objA09 = c2d2A08.A09();
                int i = this.A00;
                Bitmap bitmap = (Bitmap) objA09;
                C24750yX.A0F(bitmap);
                c2d2A02 = C42015Jtq.A02(bitmap, c42015Jtq, i);
            }
            C2D2.A04(c2d2A08);
            if (c2d2A02 == null) {
                C273418w.A0E(c42015Jtq.A09).execute(new KZV(this.A03, c2d2A02, c42015Jtq, this.A02, this.A01, this.A06));
                return;
            }
            return;
        }
        c2d2A08 = null;
        c2d2A02 = c42015Jtq.A07;
        C2D2.A04(c2d2A08);
        if (c2d2A02 == null) {
        }
    }
}
