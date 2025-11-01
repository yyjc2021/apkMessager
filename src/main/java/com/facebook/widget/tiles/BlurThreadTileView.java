package com.facebook.widget.tiles;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.CustomFrameLayout;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.AbstractC165617oR;
import p000X.AbstractC22356AkH;
import p000X.AbstractC272018e;
import p000X.AbstractC36436HSr;
import p000X.AbstractC43441vY;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass469;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C1E6;
import p000X.C272118f;
import p000X.C2D2;
import p000X.C36492HVl;
import p000X.C36750Hcg;
import p000X.C4KU;
import p000X.InterfaceC78183kB;
import p000X.KJX;
import p000X.Kb3;

@Deprecated
/* loaded from: classes8.dex */
public class BlurThreadTileView extends CustomFrameLayout {
    public int A00;
    public int A01;
    public View A02;
    public ImageView A03;
    public C2D2 A04;
    public C4KU A05;
    public C36492HVl A06;
    public AnonymousClass469 A07;
    public boolean A08;
    public boolean A09;
    public int A0A;
    public AnonymousClass469 A0B;
    public final C36750Hcg A0C;

    public BlurThreadTileView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.A09 = true;
        this.A0C = new C36750Hcg(this);
        A00(attributeSet, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00cd A[PHI: r0
      0x00cd: PHI (r0v16 android.view.View) = (r0v40 android.view.View), (r0v41 android.view.View), (r0v42 android.view.View) binds: [B:3:0x0045, B:5:0x0052, B:9:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(AttributeSet attributeSet, int i) {
        Context context = getContext();
        this.A06 = (C36492HVl) AbstractC272018e.A07(context, 114758);
        this.A05 = (C4KU) AbstractC36436HSr.A0p();
        this.A07 = (AnonymousClass469) C272118f.A01(16433);
        this.A0B = (AnonymousClass469) C272118f.A01(16434);
        LayoutInflater.from(context).inflate(C01932._name_removed__res_0x7f1e00aa, this);
        this.A03 = AbstractC36436HSr.A0Q(this, R.id._name_removed__res_0x7f0b0a3a);
        View viewFindViewById = findViewById(R.id._name_removed__res_0x7f0b1706);
        View view = viewFindViewById;
        if (viewFindViewById != null) {
            this.A02 = viewFindViewById;
            this.A03.setScaleType(ImageView.ScaleType.CENTER_CROP);
            C36492HVl c36492HVl = this.A06;
            view = c36492HVl;
            if (c36492HVl != 0) {
                c36492HVl.A07(context, attributeSet, i);
                C36492HVl c36492HVl2 = this.A06;
                if (c36492HVl2 != null) {
                    DisplayMetrics displayMetricsA0D = AbstractC22356AkH.A0D();
                    c36492HVl2.A06(Math.max(displayMetricsA0D.heightPixels, displayMetricsA0D.widthPixels));
                    C36492HVl c36492HVl3 = this.A06;
                    view = c36492HVl3;
                    if (c36492HVl3 != 0) {
                        c36492HVl3.A06.setCallback(this);
                        C36492HVl c36492HVl4 = this.A06;
                        if (c36492HVl4 != null) {
                            c36492HVl4.A07 = this.A0C;
                            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC43441vY.A0C);
                            boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
                            if (this.A08 != z) {
                                this.A08 = z;
                                if (this.A03.getDrawable() != null) {
                                    if (this.A08) {
                                        A01(AbstractC93754aD.A0N(context), this);
                                    } else {
                                        ImageView imageView = this.A03;
                                        C36492HVl c36492HVl5 = this.A06;
                                        Preconditions.checkNotNull(c36492HVl5);
                                        imageView.setImageDrawable(c36492HVl5.A06);
                                    }
                                }
                            }
                            this.A00 = typedArrayObtainStyledAttributes.getInteger(2, 20);
                            this.A01 = typedArrayObtainStyledAttributes.getInteger(1, 4);
                            A0U(typedArrayObtainStyledAttributes.getColor(3, 0));
                            typedArrayObtainStyledAttributes.recycle();
                            return;
                        }
                        Preconditions.checkNotNull(c36492HVl4);
                    } else {
                        Preconditions.checkNotNull(view);
                    }
                } else {
                    Preconditions.checkNotNull(c36492HVl2);
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    public static void A01(FbUserSession fbUserSession, BlurThreadTileView blurThreadTileView) {
        blurThreadTileView.A03.setImageDrawable(null);
        C36492HVl c36492HVl = blurThreadTileView.A06;
        Preconditions.checkNotNull(c36492HVl);
        if (c36492HVl.A06 != null) {
            AnonymousClass469 anonymousClass469 = blurThreadTileView.A07;
            Preconditions.checkNotNull(anonymousClass469);
            ListenableFuture listenableFutureA00 = Kb3.A00(anonymousClass469, blurThreadTileView, fbUserSession, 11);
            if (listenableFutureA00 != null) {
                KJX kjxA01 = KJX.A01(blurThreadTileView, 33);
                AnonymousClass469 anonymousClass4692 = blurThreadTileView.A0B;
                Preconditions.checkNotNull(anonymousClass4692);
                C1E6.A0E(kjxA01, listenableFutureA00, anonymousClass4692);
            }
        }
    }

    public void A0U(int i) {
        if (this.A0A != i) {
            this.A0A = i;
            AbstractC165617oR.A11(this.A02, i);
        }
    }

    public void A0V(InterfaceC78183kB interfaceC78183kB) {
        C36492HVl c36492HVl = this.A06;
        Preconditions.checkNotNull(c36492HVl);
        c36492HVl.A0A = interfaceC78183kB;
        C36492HVl.A02(c36492HVl);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(1309067427);
        super.onAttachedToWindow();
        C36492HVl c36492HVl = this.A06;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        if (c36492HVl.A0D) {
            c36492HVl.A0D = false;
            c36492HVl.A0I.Cm1();
            C36492HVl.A02(c36492HVl);
        }
        C0DX.A0C(1411894273, iA06);
    }

    @Override // com.facebook.widget.CustomFrameLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1995651356);
        this.A03.setImageDrawable(null);
        C2D2.A04(this.A04);
        C36492HVl c36492HVl = this.A06;
        if (c36492HVl == null) {
            Preconditions.checkNotNull(c36492HVl);
            throw C0RU.createAndThrow();
        }
        if (!c36492HVl.A0D) {
            c36492HVl.A0D = true;
            for (int i = 0; i < c36492HVl.A0E.length; i++) {
                C36492HVl.A04(c36492HVl, i);
            }
            c36492HVl.A0I.DGl();
        }
        super.onDetachedFromWindow();
        C0DX.A0C(2106697944, iA06);
    }

    public BlurThreadTileView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.A09 = true;
        this.A0C = new C36750Hcg(this);
        A00(attributeSet, 0);
    }
}
