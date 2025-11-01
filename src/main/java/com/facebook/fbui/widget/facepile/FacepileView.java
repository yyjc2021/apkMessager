package com.facebook.fbui.widget.facepile;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.resources.p103ui.FbView;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165647oU;
import p000X.AbstractC22351AkC;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36440HSv;
import p000X.AbstractC40559JJa;
import p000X.AbstractC43441vY;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.AnonymousClass540;
import p000X.C0DX;
import p000X.C1075053c;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C40909JXm;
import p000X.C41888Jr9;
import p000X.C4GG;
import p000X.C50122Iq;
import p000X.C53532a3;
import p000X.C53G;
import p000X.C53V;
import p000X.C5LL;
import p000X.C64U;
import p000X.C64W;
import p000X.C7n7;
import p000X.ECF;
import p000X.HTF;
import p000X.InterfaceC84623wX;
import p000X.JRM;
import p000X.JZA;

@Deprecated(message = "Please use FDSFacepile instead")
/* loaded from: classes8.dex */
public final class FacepileView extends FbView implements CallerContextable {
    public static final CallerContext A0Q = CallerContext.A08(FacepileView.class, XplatRemoteAsset.UNKNOWN);
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public RectF A09;
    public Layout A0A;
    public C53G A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public Paint A0I;
    public Drawable A0J;
    public boolean A0K;
    public final C53532a3 A0L;
    public final C41888Jr9 A0M;
    public final C50122Iq A0N;
    public final C40909JXm A0O;
    public volatile ImmutableList A0P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacepileView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        C24750yX.A0G(context, 1);
        this.A0M = (C41888Jr9) C272118f.A01(115422);
        this.A0L = (C53532a3) C272118f.A01(65555);
        this.A0O = new C40909JXm();
        this.A0B = AbstractC165607oQ.A0E();
        C50122Iq c50122Iq = new C50122Iq();
        this.A0N = c50122Iq;
        this.A04 = 8388659;
        Resources resources = context.getResources();
        this.A0P = ImmutableList.m410of();
        TypedArray typedArrayA0I = AbstractC36436HSr.A0I(context, attributeSet, AbstractC43441vY.A0s, i, 0);
        int i2 = typedArrayA0I.getInt(0, 8388659);
        if (this.A04 != i2) {
            this.A04 = i2;
            requestLayout();
            invalidate();
        }
        this.A07 = typedArrayA0I.getDimensionPixelSize(4, 0);
        int integer = typedArrayA0I.getInteger(3, 0);
        if (this.A01 != integer) {
            this.A01 = integer;
            requestLayout();
            invalidate();
        }
        int dimensionPixelSize = typedArrayA0I.getDimensionPixelSize(7, 0);
        if (this.A05 != dimensionPixelSize) {
            this.A05 = dimensionPixelSize;
            requestLayout();
            invalidate();
        }
        this.A0C = typedArrayA0I.getBoolean(2, false);
        this.A03 = typedArrayA0I.getDimensionPixelSize(5, 0);
        boolean z = typedArrayA0I.getBoolean(13, false);
        this.A0E = z;
        if (z) {
            this.A08 = typedArrayA0I.getDimensionPixelSize(16, 0);
            this.A0H = typedArrayA0I.getColor(14, 0);
            int dimensionPixelSize2 = typedArrayA0I.getDimensionPixelSize(15, 0);
            this.A0G = dimensionPixelSize2;
            C53G c53g = this.A0B;
            c53g.A01(InterfaceC84623wX.A09);
            ((HTF) c53g).A05 = C53V.A05;
            ((HTF) c53g).A04 = new JZA(this.A08, dimensionPixelSize2, this.A0H, false);
            this.A0B = c53g;
        }
        int dimensionPixelSize3 = typedArrayA0I.getDimensionPixelSize(1, 0);
        if (this.A00 != dimensionPixelSize3) {
            this.A00 = dimensionPixelSize3;
            requestLayout();
            invalidate();
        }
        this.A0K = typedArrayA0I.getBoolean(17, false);
        this.A0J = typedArrayA0I.getDrawable(10);
        if (this.A0K) {
            c50122Iq.A09(typedArrayA0I.getColor(12, -1));
            c50122Iq.A0E(Layout.Alignment.ALIGN_CENTER);
            int resourceId = typedArrayA0I.getResourceId(11, 0);
            int dimensionPixelSize4 = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190017);
            if (resourceId != 0) {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId, AbstractC40559JJa.A01);
                C24750yX.A0C(typedArrayObtainStyledAttributes);
                dimensionPixelSize4 = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190017));
                typedArrayObtainStyledAttributes.recycle();
            }
            c50122Iq.A0A(dimensionPixelSize4);
            int color = typedArrayA0I.getColor(9, -6842473);
            Paint paintA0V = AbstractC36435HSq.A0V(1);
            paintA0V.setColor(color);
            this.A0I = paintA0V;
            this.A0D = typedArrayA0I.getBoolean(8, false);
        }
        this.A09 = AbstractC36435HSq.A0a();
        Drawable drawable = typedArrayA0I.getDrawable(6);
        if (drawable != null) {
            C53G c53g2 = this.A0B;
            c53g2.A07(drawable);
            c53g2.A05(drawable);
            this.A0B = c53g2;
        }
        typedArrayA0I.recycle();
    }

    private final int A00() {
        this.A0F = AbstractC36435HSq.A08(this.A0F, this.A0P.size());
        int measuredWidth = getMeasuredWidth();
        int i = this.A00;
        int i2 = i;
        if (i <= 0) {
            i2 = 0;
        }
        int i3 = this.A05 + i2;
        int i4 = this.A02 + i3;
        return ((i4 == 0 ? 0 : (AbstractC36440HSv.A07(this, measuredWidth + i3) - i) / i4) > this.A0F || !A05()) ? this.A0F : this.A0F - 1;
    }

    private final int A01() {
        int paddingStart = getPaddingStart();
        int paddingEnd = getPaddingEnd();
        int measuredWidth = getMeasuredWidth();
        int iA02 = (A02() - paddingStart) - paddingEnd;
        boolean zA01 = this.A0L.A01();
        int absoluteGravity = this.A04;
        if (zA01) {
            absoluteGravity = Gravity.getAbsoluteGravity(absoluteGravity, 1);
        }
        int i = absoluteGravity & 7;
        return i != 1 ? i != 5 ? paddingStart : (measuredWidth - iA02) - paddingStart : paddingStart + AbstractC36437HSs.A06(measuredWidth, iA02, paddingStart, paddingEnd);
    }

    private final int A02() {
        int i;
        int iA00 = A00() + (A05() ? 1 : 0);
        int i2 = (A05() && this.A0D) ? (int) (this.A02 * 0.5f) : 0;
        int i3 = this.A02 * iA00;
        if (iA00 == 0) {
            i = 0;
        } else {
            int i4 = iA00 - 1;
            int i5 = this.A00;
            if (i5 <= 0) {
                i5 = 0;
            }
            i = i4 * (this.A05 + i5);
        }
        return i3 + i + getPaddingStart() + getPaddingEnd() + ((!this.A0K || this.A0F >= this.A0P.size()) ? this.A00 : 0) + i2;
    }

    private final void A03(Canvas canvas) {
        Paint paint;
        RectF rectF;
        Layout layout = this.A0A;
        if (layout == null || (paint = this.A0I) == null) {
            return;
        }
        if (this.A0D) {
            rectF = this.A09;
            float f = this.A02 / 2;
            canvas.drawRoundRect(rectF, f, f, paint);
        } else {
            boolean z = this.A0E;
            rectF = this.A09;
            if (z) {
                canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, paint);
            } else {
                canvas.drawRect(rectF, paint);
            }
        }
        Drawable drawable = this.A0J;
        if (drawable != null) {
            AbstractC36440HSv.A0q(rectF, drawable);
            drawable.draw(canvas);
        } else {
            canvas.translate(rectF.left, this.A06);
            layout.draw(canvas);
            canvas.translate(-rectF.left, -this.A06);
        }
    }

    public static final void A04(C50122Iq c50122Iq, int i, int i2) {
        int i3 = 1;
        int iMax = 1;
        do {
            int i4 = (i3 + i2) / 2;
            c50122Iq.A0A(i4);
            Layout layoutA00 = c50122Iq.A00();
            if (layoutA00 == null) {
                break;
            }
            if (layoutA00.getHeight() <= i) {
                iMax = (int) Math.max(iMax, i4);
                i3 = i4 + 1;
            } else {
                i2 = i4;
            }
        } while (i3 < i2);
        c50122Iq.A0A(iMax);
    }

    private final boolean A05() {
        return this.A0K && ((int) Math.max((double) this.A0P.size(), (double) this.A01)) > this.A0F;
    }

    public final void A06(List list) {
        ArrayList arrayListA0t;
        if (list != null) {
            arrayListA0t = AnonymousClass001.A0t();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                Uri uriA0F = AbstractC93734aB.A0F(AnonymousClass001.A0h(it));
                JRM jrm = new JRM();
                jrm.A02 = uriA0F;
                jrm.A00 = 255;
                arrayListA0t.add(jrm);
            }
        } else {
            arrayListA0t = null;
        }
        A08(arrayListA0t);
    }

    public final void A07(List list) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            C24750yX.A0G(uri, 1);
            JRM jrm = new JRM();
            jrm.A02 = uri;
            jrm.A00 = 255;
            arrayListA0t.add(jrm);
        }
        A08(arrayListA0t);
    }

    public final void A08(List list) {
        if (list == null) {
            this.A0P = ImmutableList.m410of();
            C40909JXm c40909JXm = this.A0O;
            if (c40909JXm.A00) {
                ArrayList arrayList = c40909JXm.A01;
                int size = arrayList.size();
                for (int i = 0; i < size; i++) {
                    Object obj = arrayList.get(i);
                    C24750yX.A0C(obj);
                    C64W.A01((C64U) obj);
                }
            }
            c40909JXm.A01.clear();
        } else {
            int size2 = list.size();
            C40909JXm c40909JXm2 = this.A0O;
            ArrayList arrayList2 = c40909JXm2.A01;
            if (size2 != arrayList2.size()) {
                Iterator it = list.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    if (((JRM) it.next()).A02 != null) {
                        i2++;
                    }
                }
                while (arrayList2.size() > i2) {
                    int iA06 = ECF.A06(arrayList2);
                    Object obj2 = arrayList2.get(iA06);
                    C24750yX.A0C(obj2);
                    C64U c64u = (C64U) obj2;
                    if (c40909JXm2.A00) {
                        C64W.A01(c64u);
                    }
                    arrayList2.remove(iA06);
                }
                while (arrayList2.size() < i2) {
                    Object objAK9 = C1075053c.A01().AK9(null);
                    C24750yX.A0K(objAK9, AbstractC22351AkC.A00(4));
                    C53G c53g = this.A0B;
                    AnonymousClass540 anonymousClass540 = C5LL.A02;
                    C64U c64u2 = new C64U(AbstractC165607oQ.A08(this), (C7n7) objAK9, null, c53g, anonymousClass540, A0Q);
                    arrayList2.add(c64u2);
                    if (c40909JXm2.A00) {
                        C64W.A00(c64u2);
                    }
                }
            }
            this.A0P = ImmutableList.copyOf((Collection) list);
        }
        requestLayout();
        invalidate();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        int iA06 = C0DX.A06(-1392315964);
        super.onAttachedToWindow();
        this.A0O.A00();
        C0DX.A0C(1633243153, iA06);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        int iA06 = C0DX.A06(-987253696);
        super.onDetachedFromWindow();
        this.A0O.A01();
        C0DX.A0C(850532962, iA06);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onDraw(Canvas canvas) {
        boolean z;
        Drawable drawable;
        C24750yX.A0G(canvas, 0);
        super.onDraw(canvas);
        ImmutableList immutableList = this.A0P;
        if (immutableList != null) {
            int iA00 = A00();
            int iA002 = (A00() + (A05() ? 1 : 0)) - 1;
            int size = immutableList.size();
            if (this.A0C) {
                z = (A00() + (A05() ? 1 : 0)) % 2 != 0;
            }
            int i = 0;
            if (!z) {
                A05();
                while (i < iA00 && i < size) {
                    Drawable drawable2 = ((JRM) AbstractC93744aC.A0g(immutableList, i)).A01;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    i++;
                }
                if (A05()) {
                    A03(canvas);
                    return;
                }
                return;
            }
            while (i <= iA00 / 2 && i < size) {
                Drawable drawable3 = ((JRM) AbstractC93744aC.A0g(immutableList, i)).A01;
                if (drawable3 != null) {
                    drawable3.draw(canvas);
                }
                if (iA002 - i == iA00 && A05()) {
                    A03(canvas);
                } else if (i < iA002 / 2 && (drawable = ((JRM) immutableList.get(iA002 - i)).A01) != null) {
                    drawable.draw(canvas);
                }
                i++;
            }
        }
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        this.A0O.A00();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onMeasure(int i, int i2) {
        int iA08;
        boolean z;
        RectF rectF;
        float f;
        float f2;
        float f3;
        int i3;
        super.onMeasure(i, i2);
        ImmutableList immutableList = this.A0P;
        this.A02 = (this.A07 == 0 && View.MeasureSpec.getMode(i2) == 1073741824) ? AbstractC36438HSt.A0I(this, View.MeasureSpec.getSize(i2)) : this.A07;
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        if (mode == Integer.MIN_VALUE || mode == 1073741824) {
            double size2 = immutableList.size();
            int i4 = this.A00;
            int i5 = i4;
            if (i4 <= 0) {
                i5 = 0;
            }
            int i6 = this.A05 + i5;
            int i7 = this.A02 + i6;
            iA08 = AbstractC36435HSq.A08(size2, i7 == 0 ? 0 : (AbstractC36440HSv.A07(this, i6 + size) - i4) / i7);
        } else {
            iA08 = immutableList.size();
        }
        this.A0F = iA08;
        if (mode != 1073741824) {
            size = A02();
        }
        C4GG c4ggA0e = C18N.A0e(immutableList);
        int i8 = 0;
        while (c4ggA0e.hasNext()) {
            JRM jrm = (JRM) c4ggA0e.next();
            if (jrm != null) {
                Uri uri = jrm.A02;
                if (uri != null && i8 < this.A0F) {
                    Object obj = this.A0O.A01.get(i8);
                    C24750yX.A0C(obj);
                    C64U c64u = (C64U) obj;
                    c64u.A00(AbstractC36436HSr.A0T(uri));
                    C64W.A00(c64u);
                    C7n7 c7n7 = c64u.A05;
                    C24750yX.A0K(c7n7, "null cannot be cast to non-null type android.graphics.drawable.Drawable");
                    jrm.A01 = (Drawable) c7n7;
                    i8++;
                }
                Drawable drawable = jrm.A01;
                if (drawable != null) {
                    drawable.setAlpha(jrm.A00);
                }
                Drawable drawable2 = jrm.A01;
                if (drawable2 != null) {
                    drawable2.setCallback(this);
                }
            }
        }
        int i9 = this.A00;
        setMeasuredDimension(View.resolveSize(size + i9, i), View.resolveSize(this.A02 + getPaddingTop() + getPaddingBottom() + i9, i2));
        if (!immutableList.isEmpty() || A05()) {
            boolean zA01 = this.A0L.A01();
            int paddingTop = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            int iA00 = A00();
            int measuredHeight = getMeasuredHeight();
            int iA002 = A00() + (A05() ? 1 : 0);
            int i10 = this.A04 & 112;
            boolean z2 = this.A0D;
            float f4 = this.A02;
            if (z2) {
                f4 *= 1.5f;
            }
            int i11 = (int) f4;
            int iA01 = A01();
            if (i10 == 16) {
                paddingTop += AbstractC36437HSs.A06(measuredHeight, this.A02, paddingTop, paddingBottom);
            } else if (i10 == 80) {
                paddingTop = (measuredHeight - this.A02) - paddingBottom;
            }
            boolean z3 = this.A0C;
            if (z3) {
                z = (A00() + (A05() ? 1 : 0)) % 2 != 0;
            }
            boolean zA05 = A05();
            if (z) {
                if (zA05 && zA01) {
                    int i12 = i9;
                    if (i9 <= 0) {
                        i12 = 0;
                    }
                    iA01 += (int) (((this.A05 + i12) + i11) - (this.A03 * Math.abs((iA002 / 2) - iA00)));
                }
                int i13 = this.A03;
                iA01 += (iA002 - 2) * i13;
                paddingTop += (i13 * iA002) / 4;
                for (int i14 = 0; i14 < iA00; i14++) {
                    if (zA01) {
                        int i15 = (iA00 - 1) - i14;
                        int i16 = iA002 / 2;
                        int iAbs = (int) (i13 * Math.abs(i16 - i15));
                        Drawable drawable3 = ((JRM) immutableList.get(i15)).A01;
                        if (drawable3 != null) {
                            int i17 = this.A02;
                            drawable3.setBounds(iA01, paddingTop, (i17 + iA01) - iAbs, (i17 + paddingTop) - iAbs);
                        }
                        int i18 = this.A02 - iAbs;
                        int i19 = i9;
                        if (i9 <= 0) {
                            i19 = 0;
                        }
                        iA01 += i18 + this.A05 + i19;
                        paddingTop += (i13 / 2) * (i15 + 1 <= i16 ? 1 : -1);
                    } else {
                        int i20 = iA002 / 2;
                        int iAbs2 = (int) (i13 * Math.abs(i20 - i14));
                        Drawable drawable4 = ((JRM) immutableList.get(i14)).A01;
                        if (drawable4 != null) {
                            int i21 = this.A02;
                            drawable4.setBounds(iA01, paddingTop, (i21 + iA01) - iAbs2, (i21 + paddingTop) - iAbs2);
                        }
                        int i22 = this.A02 - iAbs2;
                        int i23 = i9;
                        if (i9 <= 0) {
                            i23 = 0;
                        }
                        iA01 += i22 + this.A05 + i23;
                        paddingTop -= (i13 / 2) * (i14 + 1 <= i20 ? 1 : -1);
                    }
                }
            } else {
                if (zA05 && zA01) {
                    int i24 = i9;
                    if (i9 <= 0) {
                        i24 = 0;
                    }
                    iA01 += this.A05 + i24 + i11;
                }
                for (int i25 = 0; i25 < iA00; i25++) {
                    int i26 = i25;
                    if (zA01) {
                        i26 = (iA00 - 1) - i25;
                    }
                    Drawable drawable5 = ((JRM) AbstractC93744aC.A0g(immutableList, i26)).A01;
                    if (drawable5 != null) {
                        int i27 = this.A02;
                        drawable5.setBounds(iA01, paddingTop, i27 + iA01, i27 + paddingTop);
                    }
                    int i28 = this.A02;
                    int i29 = i9;
                    if (i9 <= 0) {
                        i29 = 0;
                    }
                    iA01 += i28 + this.A05 + i29;
                }
            }
            if (A05()) {
                int i30 = this.A01;
                int size3 = i30 <= 0 ? immutableList.size() - iA00 : (int) (Math.max(i30, immutableList.size()) - iA00);
                int i31 = this.A0E ? i11 - (this.A08 * 2) : this.A02;
                C50122Iq c50122Iq = this.A0N;
                c50122Iq.A0B(i31, i31 <= 0 ? 0 : 1);
                c50122Iq.A0G(AbstractC93744aC.A0l(getResources(), this.A0M.A02(size3), 2132022487));
                int textSize = (int) c50122Iq.A06.A0F.getTextSize();
                if (!z3 || (A00() + (A05() ? 1 : 0)) % 2 == 0) {
                    if (zA01) {
                        iA01 = A01();
                    }
                    A04(c50122Iq, this.A02, textSize + 1);
                    rectF = this.A09;
                    f = iA01;
                    f2 = paddingTop;
                    f3 = iA01 + i11;
                    i3 = this.A02 + paddingTop;
                } else {
                    if (zA01) {
                        int iA012 = A01();
                        int i32 = this.A03;
                        iA01 = iA012 + ((iA002 - 2) * i32);
                        paddingTop += i32 / 2;
                    }
                    int i33 = this.A02;
                    int i34 = this.A03;
                    A04(c50122Iq, i33 - (i34 * 2), textSize + 1);
                    rectF = this.A09;
                    f = iA01;
                    f2 = paddingTop;
                    int i35 = i34 * (iA002 / 2);
                    f3 = (iA01 + i11) - i35;
                    i3 = (this.A02 + paddingTop) - i35;
                }
                rectF.set(f, f2, f3, i3);
                Layout layoutA00 = c50122Iq.A00();
                if (layoutA00 != null) {
                    this.A06 = ((paddingTop + (this.A02 / 2)) - this.A03) - (layoutA00.getHeight() / 2);
                } else {
                    layoutA00 = null;
                }
                this.A0A = layoutA00;
            }
        }
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        this.A0O.A01();
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        C4GG c4ggA0e = C18N.A0e(this.A0P);
        while (c4ggA0e.hasNext()) {
            JRM jrm = (JRM) c4ggA0e.next();
            if (jrm != null && jrm.A01 == drawable) {
                return true;
            }
        }
        return super.verifyDrawable(drawable);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacepileView(Context context) {
        this(context, null, R.attr._name_removed__res_0x7f0403b8);
        C24750yX.A0G(context, 1);
    }

    public /* synthetic */ FacepileView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, AbstractC165647oU.A0H(attributeSet, i2), (i2 & 4) != 0 ? R.attr._name_removed__res_0x7f0403b8 : i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FacepileView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr._name_removed__res_0x7f0403b8);
        C24750yX.A0G(context, 1);
    }
}
