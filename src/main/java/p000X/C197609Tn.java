package p000X;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbTextView;
import com.facebook.user.model.UserKey;
import com.facebook.widget.tiles.BlurThreadTileView;
import com.google.common.collect.ImmutableList;

/* renamed from: X.9Tn */
/* loaded from: classes5.dex */
public final class C197609Tn extends FbFrameLayout implements InterfaceC21975AdY {
    public float A00;
    public Path A01;
    public RectF A02;
    public View A03;
    public C273418w A04;
    public C273418w A05;
    public FbTextView A06;
    public FbTextView A07;
    public C0K4 A08;
    public C0K4 A09;
    public C0K4 A0A;
    public C0K4 A0B;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) throws Resources.NotFoundException {
        C0K4 c0k4;
        String str;
        C21224ADf c21224ADf = (C21224ADf) interfaceC21880Abz;
        C24750yX.A0G(c21224ADf, 0);
        if (((C8J0) this.A0A.getValue()).A06()) {
            InterfaceC78183kB interfaceC78183kB = c21224ADf.A02;
            if (interfaceC78183kB != null) {
                FbUserSession fbUserSessionA01 = AbstractC175878It.A01(this, "ScreenSharingParticipantView");
                ImmutableList immutableListBMH = interfaceC78183kB.BMH(getWidth(), getHeight());
                C24750yX.A0F(immutableListBMH);
                if (!immutableListBMH.isEmpty()) {
                    UserKey userKey = (UserKey) interfaceC78183kB.BMX().get(0);
                    C36552HYf c36552HYf = (C36552HYf) C273418w.A0D(this.A05);
                    Uri uri = (Uri) AbstractC93744aC.A0g(immutableListBMH, 0);
                    C24750yX.A0F(userKey);
                    c36552HYf.A00(uri, fbUserSessionA01, userKey, new C90W(36, interfaceC78183kB, this), new C190528y9(this, 23));
                }
            }
            ((View) this.A09.getValue()).setVisibility(0);
            c0k4 = this.A08;
        } else {
            ((BlurThreadTileView) this.A08.getValue()).A0V(c21224ADf.A02);
            BlurThreadTileView blurThreadTileView = (BlurThreadTileView) this.A08.getValue();
            boolean z = c21224ADf.A04;
            if (blurThreadTileView.A09 != z) {
                blurThreadTileView.A09 = z;
                blurThreadTileView.A02.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            }
            ((View) this.A08.getValue()).setVisibility(0);
            c0k4 = this.A09;
        }
        ((View) c0k4.getValue()).setVisibility(8);
        boolean z2 = c21224ADf.A05;
        boolean zA1S = AnonymousClass001.A1S(getForeground());
        if (z2) {
            if (!zA1S) {
                Resources resources = getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(2132344832);
                ViewGroup.LayoutParams layoutParams = getLayoutParams();
                if (layoutParams == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
                requestLayout();
                setForeground(new C36757Hcn(resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19001b), -16777216));
            }
        } else if (zA1S) {
            ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
            if (layoutParams2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            setForeground(null);
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMargins(0, 0, 0, 0);
            requestLayout();
        }
        View view = this.A03;
        if (view != null) {
            view.setVisibility(AbstractC165627oS.A01(c21224ADf.A07 ? 1 : 0));
            FbTextView fbTextView = this.A07;
            if (fbTextView != null) {
                fbTextView.setVisibility(c21224ADf.A08 ? 0 : 8);
                if (getResources().getConfiguration().fontScale > c21224ADf.A00) {
                    FbTextView fbTextView2 = this.A07;
                    if (fbTextView2 != null) {
                        fbTextView2.setTextSize(2, 11.0f);
                    }
                }
                FbTextView fbTextView3 = this.A06;
                str = "descriptionLabelView";
                if (fbTextView3 != null) {
                    fbTextView3.setMaxLines(4);
                    FbTextView fbTextView4 = this.A06;
                    if (fbTextView4 != null) {
                        fbTextView4.setEllipsize(TextUtils.TruncateAt.END);
                        FbTextView fbTextView5 = this.A06;
                        if (fbTextView5 != null) {
                            fbTextView5.setTextSize(0, c21224ADf.A01);
                            FbTextView fbTextView6 = this.A06;
                            if (fbTextView6 != null) {
                                fbTextView6.setText(c21224ADf.A03);
                                FbTextView fbTextView7 = this.A06;
                                if (fbTextView7 != null) {
                                    ViewGroup.LayoutParams layoutParams3 = fbTextView7.getLayoutParams();
                                    C24750yX.A0K(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                    C125605vf c125605vf = (C125605vf) layoutParams3;
                                    if (c21224ADf.A06) {
                                        c125605vf.A0G = -1;
                                        c125605vf.A0u = R.id._name_removed__res_0x7f0b10a4;
                                        c125605vf.A0F = R.id._name_removed__res_0x7f0b10a4;
                                    } else {
                                        c125605vf.A0F = -1;
                                        c125605vf.A0u = -1;
                                        c125605vf.A0G = R.id._name_removed__res_0x7f0b09ac;
                                    }
                                    FbTextView fbTextView8 = this.A06;
                                    if (fbTextView8 != null) {
                                        fbTextView8.setLayoutParams(c125605vf);
                                        requestLayout();
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O("stopScreenSharingButton");
            throw C0RU.createAndThrow();
        }
        str = "profileContainer";
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        C24750yX.A0G(canvas, 0);
        if (((C197369Rj) this.A0B.getValue()).A00 == 3) {
            Path path = this.A01;
            if (path == null) {
                C24750yX.A0O("roundedCornersPath");
                throw C0RU.createAndThrow();
            }
            canvas.clipPath(path);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws Resources.NotFoundException, NumberFormatException {
        int iA06 = C0DX.A06(-1349090571);
        super.onAttachedToWindow();
        C8r3.A0Q(this, this.A0B);
        C0DX.A0C(-769885734, iA06);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-386584758);
        C8r3.A0R(this.A0B);
        super.onDetachedFromWindow();
        C0DX.A0C(1316929564, iA06);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        int iA06 = C0DX.A06(-1974079440);
        super.onSizeChanged(i, i2, i3, i4);
        Path path = this.A01;
        if (path != null) {
            path.reset();
            RectF rectF = this.A02;
            if (rectF != null) {
                rectF.set(0.0f, 0.0f, i, i2);
                Path path2 = this.A01;
                if (path2 != null) {
                    RectF rectF2 = this.A02;
                    if (rectF2 != null) {
                        float f = this.A00;
                        path2.addRoundRect(rectF2, f, f, Path.Direction.CW);
                        Path path3 = this.A01;
                        if (path3 != null) {
                            path3.close();
                            C0DX.A0C(-1700545349, iA06);
                            return;
                        }
                    }
                }
                C24750yX.A0O("roundedCornersPath");
            }
            C24750yX.A0O("bounds");
        } else {
            C24750yX.A0O("roundedCornersPath");
        }
        throw C0RU.createAndThrow();
    }
}
