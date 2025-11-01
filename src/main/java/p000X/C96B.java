package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import com.facebook.resources.p103ui.FbProgressBar;
import com.facebook.widget.CustomFrameLayout;

/* renamed from: X.96B, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C96B extends CustomFrameLayout {
    public Uri A00;
    public C4EB A01;
    public FbProgressBar A02;
    public boolean A03;
    public final C273418w A04;

    public C96B(Context context) {
        super(context);
        Context contextA0B = AbstractC93734aB.A0B(this);
        this.A04 = C27791Ba.A00(contextA0B, 16473);
        C21300AGg c21300AGg = new C21300AGg(this, 4);
        Handler handler = (Handler) C272118f.A01(65617);
        C1Dq c1Dq = new C1Dq((C4DX) C273418w.A0D(this.A04));
        c1Dq.A05(c21300AGg, "com.facebook.orca.media.progress.MEDIA_LOAD_COMPLETE");
        c1Dq.A05(c21300AGg, "com.facebook.orca.media.progress.MEDIA_LOAD_COMPLETE_SECOND");
        c1Dq.A04(handler);
        this.A01 = c1Dq.A02();
        FbProgressBar fbProgressBar = new FbProgressBar(contextA0B);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        fbProgressBar.setLayoutParams(layoutParams);
        fbProgressBar.setVisibility(0);
        this.A02 = fbProgressBar;
        addView(fbProgressBar);
    }

    public static final void A00(C96B c96b) {
        if (!AbstractC165637oT.A1V()) {
            AnonymousClass001.A09().post(new AQY(c96b));
            return;
        }
        FbProgressBar fbProgressBar = c96b.A02;
        if (fbProgressBar == null) {
            C24750yX.A0O("progressCircleView");
            throw C0RU.createAndThrow();
        }
        fbProgressBar.setVisibility(8);
        C4EB c4eb = c96b.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1569662709);
        super.onAttachedToWindow();
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.Cm1();
        }
        C0DX.A0C(-325318497, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1489616038);
        super.onDetachedFromWindow();
        C4EB c4eb = this.A01;
        if (c4eb != null) {
            c4eb.DGl();
        }
        C0DX.A0C(2079398663, iA06);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        C24750yX.A0G(view, 0);
        super.onVisibilityChanged(view, i);
        if (this.A03) {
            A00(this);
        }
    }
}
