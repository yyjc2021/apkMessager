package p000X;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.Space;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayContainerConstraintView;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.9Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C197599Tm extends FbFrameLayout implements CallerContextable, InterfaceC22310AjX {
    public static final String __redex_internal_original_name = "RtcMediaGridView";
    public Bitmap A00;
    public View A01;
    public View A02;
    public View A03;
    public View A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C197379Rk A08;
    public C43961wV A09;
    public C43961wV A0A;
    public boolean A0B;
    public boolean A0C;
    public static final C209989yt A0F = new C209989yt();
    public static final int A0E = AbstractC81593qX.A02(160.0f);
    public static final int A0D = AbstractC81593qX.A02(80.0f);

    private final int A00(C21229ADk c21229ADk) throws Resources.NotFoundException {
        if (!c21229ADk.A0C) {
            return 0;
        }
        Resources resources = getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(2132345011);
        if (!c21229ADk.A0H) {
            dimensionPixelSize -= resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
        }
        return dimensionPixelSize + resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19004c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x003e, code lost:
    
        if (r8 == null) goto L6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0040 A[PHI: r9
      0x0040: PHI (r9v7 java.lang.String) = 
      (r9v1 java.lang.String)
      (r9v2 java.lang.String)
      (r9v2 java.lang.String)
      (r9v2 java.lang.String)
      (r9v1 java.lang.String)
     binds: [B:26:0x00c8, B:59:0x016d, B:64:0x019c, B:79:0x01d9, B:5:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01b5  */
    @Override // p000X.InterfaceC21975AdY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        C43961wV c43961wVA00;
        C43961wV c43961wV;
        View view;
        String str;
        Space space;
        C21229ADk c21229ADk = (C21229ADk) interfaceC21880Abz;
        C24750yX.A0G(c21229ADk, 0);
        C273418w.A0G(this.A06);
        int width = getWidth();
        int height = getHeight();
        C273418w.A0G(this.A07);
        int i = c21229ADk.A01;
        boolean z = c21229ADk.A0H;
        boolean z2 = c21229ADk.A0G;
        boolean z3 = c21229ADk.A09;
        Rect rectA01 = c21229ADk.A01();
        C24750yX.A0C(rectA01);
        InterfaceC22257Aid interfaceC22257AidA01 = TNq.A01(AbstractC93734aB.A0B(this), rectA01, c21229ADk.A03, this.A05, i, width, height, z, z2, z3);
        String str2 = "cowatchPlayerContainerStub";
        if (!c21229ADk.A0A) {
            if (c21229ADk.A09) {
                c43961wVA00 = this.A09;
                if (c43961wVA00 == null) {
                    c43961wVA00 = C43961wV.A00((ViewStub) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b05c1));
                    this.A09 = c43961wVA00;
                }
                if (c43961wVA00 != null) {
                }
            } else {
                c43961wVA00 = null;
            }
            C43961wV c43961wV2 = this.A09;
            c43961wV = this.A0A;
            if (c43961wV == null) {
                C43961wV[] c43961wVArr = {c43961wV2, c43961wV};
                int i2 = 0;
                do {
                    C43961wV c43961wV3 = c43961wVArr[i2];
                    if (c43961wV3 != null && c43961wV3 != c43961wVA00) {
                        c43961wV3.A03();
                    }
                    i2++;
                } while (i2 < 2);
                C273418w.A0G(this.A06);
                if (interfaceC22257AidA01.B4n() < -2 || interfaceC22257AidA01.B4j() < -2) {
                    view = this.A02;
                    str2 = "mediaSyncE2EEMessage";
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        C24750yX.A0K(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        boolean z4 = c21229ADk.A0J;
                        Resources resources = getResources();
                        int i3 = C01882._name_removed__res_0x7f190026;
                        if (z4) {
                            i3 = C01882._name_removed__res_0x7f190029;
                        }
                        marginLayoutParams.bottomMargin = interfaceC22257AidA01.B4h(resources.getDimensionPixelSize(i3), c21229ADk.A00, A00(c21229ADk), c21229ADk.A0F);
                        View view2 = this.A02;
                        if (view2 != null) {
                            view2.setLayoutParams(marginLayoutParams);
                            int i4 = c21229ADk.A0H ? A0E : A0D;
                            View view3 = this.A04;
                            if (view3 == null) {
                                str = "solidBackgroundOverlay";
                                C24750yX.A0O(str);
                            } else {
                                view3.getLayoutParams().height = i4;
                                View view4 = this.A02;
                                if (view4 != null) {
                                    view4.setVisibility(c21229ADk.A0L ? 0 : 8);
                                    this.A0C = false;
                                    this.A00 = null;
                                    requestLayout();
                                    return;
                                }
                            }
                        }
                    }
                    C24750yX.A0O(str2);
                } else {
                    View view5 = this.A03;
                    if (view5 != null) {
                        FrameLayout.LayoutParams layoutParamsA0J = AbstractC165627oS.A0J(view5);
                        boolean z5 = c21229ADk.A0J;
                        Resources resources2 = getResources();
                        int i5 = C01882._name_removed__res_0x7f190026;
                        if (z5) {
                            i5 = C01882._name_removed__res_0x7f190029;
                        }
                        int dimensionPixelSize = resources2.getDimensionPixelSize(i5);
                        int iA00 = A00(c21229ADk);
                        int dimensionPixelSize2 = 0;
                        if (c21229ADk.A0M) {
                            ((ViewGroup.LayoutParams) layoutParamsA0J).height = -1;
                            ((ViewGroup.LayoutParams) layoutParamsA0J).width = -1;
                            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin = 0;
                            ((ViewGroup.MarginLayoutParams) layoutParamsA0J).bottomMargin = 0;
                        } else if (c21229ADk.A0L) {
                            View view6 = this.A02;
                            str = "mediaSyncE2EEMessage";
                            if (view6 != null) {
                                if (view6.getHeight() > 0) {
                                    View view7 = this.A02;
                                    if (view7 != null) {
                                        dimensionPixelSize2 = resources2.getDimensionPixelSize(C01882._name_removed__res_0x7f19000e) + view7.getHeight();
                                    }
                                } else if (c21229ADk.A0K) {
                                    C273418w.A0G(this.A06);
                                }
                                ((ViewGroup.LayoutParams) layoutParamsA0J).height = interfaceC22257AidA01.B4j();
                                ((ViewGroup.LayoutParams) layoutParamsA0J).width = interfaceC22257AidA01.B4n();
                                layoutParamsA0J.gravity = interfaceC22257AidA01.B4i();
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).leftMargin = interfaceC22257AidA01.B4k();
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).rightMargin = interfaceC22257AidA01.B4l();
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).topMargin = interfaceC22257AidA01.B4m();
                                ((ViewGroup.MarginLayoutParams) layoutParamsA0J).bottomMargin = interfaceC22257AidA01.B4h(dimensionPixelSize, c21229ADk.A00, iA00, c21229ADk.A0F) + dimensionPixelSize2;
                            }
                            C24750yX.A0O(str);
                        }
                        View view8 = this.A03;
                        if (view8 != null) {
                            view8.setLayoutParams(layoutParamsA0J);
                            view = this.A02;
                            str2 = "mediaSyncE2EEMessage";
                            if (view != null) {
                            }
                            C24750yX.A0O(str2);
                        }
                    }
                    C24750yX.A0O("participantsView");
                }
            } else {
                C24750yX.A0O(str2);
            }
            throw C0RU.createAndThrow();
        }
        c43961wVA00 = this.A0A;
        if (!c43961wVA00.A06()) {
            c43961wVA00.A04();
        }
        ViewGroup viewGroup = (ViewGroup) AbstractC93744aC.A09(c43961wVA00);
        FrameLayout.LayoutParams layoutParamsA0J2 = AbstractC165627oS.A0J(viewGroup);
        layoutParamsA0J2.gravity = interfaceC22257AidA01.B6B();
        ((ViewGroup.LayoutParams) layoutParamsA0J2).height = interfaceC22257AidA01.B6C();
        ((ViewGroup.LayoutParams) layoutParamsA0J2).width = interfaceC22257AidA01.B6G();
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).topMargin = interfaceC22257AidA01.B6F();
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).bottomMargin = interfaceC22257AidA01.B6A();
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).leftMargin = interfaceC22257AidA01.B6D();
        ((ViewGroup.MarginLayoutParams) layoutParamsA0J2).rightMargin = interfaceC22257AidA01.B6E();
        viewGroup.setLayoutParams(layoutParamsA0J2);
        if ((viewGroup instanceof InterfaceC21878Abx) && (space = ((CoplayContainerConstraintView) ((InterfaceC21878Abx) viewGroup)).A00) != null) {
            ViewGroup.LayoutParams layoutParams2 = space.getLayoutParams();
            if (layoutParams2 == null) {
                throw AnonymousClass001.A0R("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            layoutParams2.width = interfaceC22257AidA01.B4n() + (interfaceC22257AidA01.B4l() * 2);
            space.setLayoutParams(layoutParams2);
        }
        C43961wV c43961wV22 = this.A09;
        c43961wV = this.A0A;
        if (c43961wV == null) {
        }
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (!this.A0C || this.A0B) {
            super.dispatchDraw(canvas);
            return;
        }
        Bitmap bitmap = this.A00;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, (Rect) null, new Rect(0, 0, canvas.getWidth(), canvas.getHeight()), (Paint) null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-640000329);
        super.onAttachedToWindow();
        C197379Rk c197379Rk = this.A08;
        if (c197379Rk != null) {
            c197379Rk.A0Z(this);
            C197379Rk c197379Rk2 = this.A08;
            if (c197379Rk2 != null) {
                c197379Rk2.A0d(getWidth(), getHeight());
                C0DX.A0C(-874044187, iA06);
                return;
            }
        }
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        C24750yX.A0G(configuration, 0);
        super.onConfigurationChanged(configuration);
        C197379Rk c197379Rk = this.A08;
        if (c197379Rk == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        C197379Rk.A00(c197379Rk, AbstractC165637oT.A0k(c197379Rk.A0F));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(1687765691);
        C197379Rk c197379Rk = this.A08;
        if (c197379Rk != null) {
            c197379Rk.A0d(0, 0);
            C197379Rk c197379Rk2 = this.A08;
            if (c197379Rk2 != null) {
                c197379Rk2.A0X();
                super.onDetachedFromWindow();
                C0DX.A0C(1957310302, iA06);
                return;
            }
        }
        C24750yX.A0O("presenter");
        throw C0RU.createAndThrow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        if (this.A0C) {
            return;
        }
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        Bitmap bitmap;
        int iA06 = C0DX.A06(103831737);
        super.onSizeChanged(i, i2, i3, i4);
        this.A0C = true;
        Bitmap bitmap2 = null;
        if (i3 > 0 && i4 > 0 && isLaidOut()) {
            this.A0B = true;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            C24750yX.A0C(bitmapCreateBitmap);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            canvas.translate(-getScrollX(), -getScrollY());
            draw(canvas);
            this.A0B = false;
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            C209989yt.A00(this, A0F, arrayListA0t);
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                TextureView textureView = (TextureView) it.next();
                if (textureView.getVisibility() == 0 && (bitmap = textureView.getBitmap()) != null) {
                    Rect rect = new Rect(textureView.getLeft(), textureView.getTop(), textureView.getRight(), textureView.getBottom());
                    int[] iArr = new int[2];
                    int[] iArr2 = new int[2];
                    getLocationOnScreen(iArr2);
                    textureView.getLocationOnScreen(iArr);
                    int i5 = iArr[0] - iArr2[0];
                    int i6 = iArr[1] - iArr2[1];
                    canvas.drawBitmap(bitmap, (Rect) null, new Rect(rect.left + i5, rect.top + i6, rect.right + i5, rect.bottom + i6), (Paint) null);
                }
            }
            bitmap2 = bitmapCreateBitmap;
        }
        this.A00 = bitmap2;
        C197379Rk c197379Rk = this.A08;
        if (c197379Rk == null) {
            AbstractC165607oQ.A1C();
            throw C0RU.createAndThrow();
        }
        c197379Rk.A0d(i, i2);
        post(new AQB(this));
        C0DX.A0C(1746752114, iA06);
    }
}
