package p000X;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.Ii8 */
/* loaded from: classes8.dex */
public final class C39183Ii8 extends C39187IiC implements C8AS {
    public float A00;
    public float A01;
    public int A02;
    public int A03;
    public int A04;
    public ColorDrawable A05;
    public View.OnClickListener A06;
    public ImageView A07;
    public C273418w A08;
    public C113475Ty A09;
    public RichVideoPlayer A0A;
    public C39048IfK A0B;
    public C40700JOs A0C;

    public static final void A00(C39183Ii8 c39183Ii8) {
        ImageView imageView = c39183Ii8.A07;
        imageView.setOnClickListener(null);
        imageView.setVisibility(4);
        c39183Ii8.A00 = -1.0f;
        c39183Ii8.A01 = -1.0f;
        C40700JOs c40700JOs = c39183Ii8.A0C;
        if (c40700JOs != null) {
            C39181Ii5 c39181Ii5 = c40700JOs.A00;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            RichVideoPlayer richVideoPlayer = c39181Ii5.A01;
            c39181Ii5.A0U(richVideoPlayer, layoutParams);
            C39183Ii8 c39183Ii82 = c39181Ii5.A02;
            if (c39183Ii82 == null) {
                throw AnonymousClass001.A0O();
            }
            ViewParent parent = c39183Ii82.getParent();
            richVideoPlayer.setX(0.0f);
            richVideoPlayer.setY(0.0f);
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(c39181Ii5.A02);
            }
            c39181Ii5.A02 = null;
        }
    }

    @Override // p000X.C8AS
    public void onBackPressed() {
        View.OnClickListener onClickListener = this.A06;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }
}
