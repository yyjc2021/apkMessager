package p000X;

import android.content.Context;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.Ii5, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39181Ii5 extends C39187IiC {
    public Context A00;
    public RichVideoPlayer A01;
    public C39183Ii8 A02;
    public C40700JOs A03;
    public boolean A04;

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-1180620573);
        super.onDetachedFromWindow();
        this.A01.A07 = null;
        C39183Ii8 c39183Ii8 = this.A02;
        if (c39183Ii8 != null) {
            c39183Ii8.A07.setOnClickListener(null);
        }
        AbstractC93754aD.A14(this.A00);
        boolean z = this.A04;
        C39183Ii8 c39183Ii82 = this.A02;
        if (z) {
            if (c39183Ii82 != null) {
                c39183Ii82.A0B.A00 = true;
                c39183Ii82.A07.setVisibility(4);
                c39183Ii82.A09.A07(0.0d);
            }
        } else if (c39183Ii82 != null) {
            c39183Ii82.A05.mutate().setAlpha(0);
            c39183Ii82.A07.setVisibility(4);
            C39183Ii8.A00(c39183Ii82);
        }
        this.A01.A0J();
        C0DX.A0C(-896029804, iA06);
    }
}
