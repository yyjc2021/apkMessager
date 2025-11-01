package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.view.inputmethod.EditorInfoCompat;
import androidx.customview.view.AbsSavedState;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import p000X.AbstractC08530Ft;
import p000X.AbstractC10760Rg;
import p000X.AbstractC165607oQ;
import p000X.AbstractC165617oR;
import p000X.AbstractC165627oS;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22356AkH;
import p000X.AbstractC36435HSq;
import p000X.AbstractC36436HSr;
import p000X.AbstractC36437HSs;
import p000X.AbstractC36438HSt;
import p000X.AbstractC36439HSu;
import p000X.AbstractC41119JcU;
import p000X.AbstractC41555JjX;
import p000X.AbstractC41822JoF;
import p000X.AbstractC43351vP;
import p000X.AbstractC43861wL;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.AnonymousClass525;
import p000X.C0AH;
import p000X.C0ID;
import p000X.C1072451y;
import p000X.C125895wF;
import p000X.C36458HTw;
import p000X.C36896Hf6;
import p000X.C37399Hpr;
import p000X.C39313Imm;
import p000X.C39314Imn;
import p000X.C39316Imp;
import p000X.C39317Imq;
import p000X.C39321Imv;
import p000X.C39322Imw;
import p000X.C39323Imx;
import p000X.C39324Imy;
import p000X.C39325Imz;
import p000X.C39326In0;
import p000X.C41852JqX;
import p000X.C41918Jrj;
import p000X.C41964JsZ;
import p000X.C42020Jtw;
import p000X.C42122Jvp;
import p000X.C42131JyC;
import p000X.C42712KIk;
import p000X.C42717KIp;
import p000X.C42718KIq;
import p000X.C42719KIr;
import p000X.C42720KIs;
import p000X.C42721KIt;
import p000X.C42722KIu;
import p000X.C5Z1;
import p000X.C5Z3;
import p000X.C5Z4;
import p000X.C5Z5;
import p000X.C5Z6;
import p000X.C5Z7;
import p000X.ECI;
import p000X.HV2;
import p000X.HZO;
import p000X.InterfaceC44366KvU;
import p000X.InterfaceC44367KvV;
import p000X.InterfaceC90634Ku;
import p000X.JK0;
import p000X.JSG;
import p000X.K07;
import p000X.RunnableC42982KTi;
import p000X.RunnableC42983KTj;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public class TextInputLayout extends LinearLayout {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public ValueAnimator A0J;
    public ColorStateList A0K;
    public ColorStateList A0L;
    public ColorStateList A0M;
    public ColorStateList A0N;
    public ColorStateList A0O;
    public ColorStateList A0P;
    public ColorStateList A0Q;
    public ColorStateList A0R;
    public ColorStateList A0S;
    public PorterDuff.Mode A0T;
    public PorterDuff.Mode A0U;
    public EditText A0V;
    public TextView A0W;
    public TextView A0X;
    public C125895wF A0Y;
    public C125895wF A0Z;
    public C5Z5 A0a;
    public CharSequence A0b;
    public CharSequence A0c;
    public CharSequence A0d;
    public CharSequence A0e;
    public CharSequence A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public int A0s;
    public int A0t;
    public int A0u;
    public int A0v;
    public int A0w;
    public int A0x;
    public Drawable A0y;
    public Drawable A0z;
    public Drawable A10;
    public boolean A11;
    public boolean A12;
    public final int A13;
    public final Rect A14;
    public final FrameLayout A15;
    public final FrameLayout A16;
    public final LinearLayout A17;
    public final LinearLayout A18;
    public final TextView A19;
    public final TextView A1A;
    public final CheckableImageButton A1B;
    public final CheckableImageButton A1C;
    public final CheckableImageButton A1D;
    public final C42020Jtw A1E;
    public final C41918Jrj A1F;
    public final LinkedHashSet A1G;
    public final LinkedHashSet A1H;
    public final Rect A1I;
    public final RectF A1J;
    public final SparseArray A1K;

    public final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator CREATOR = new C42122Jvp(7);
        public CharSequence A00;
        public CharSequence A01;
        public CharSequence A02;
        public CharSequence A03;
        public boolean A04;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.A00 = (CharSequence) creator.createFromParcel(parcel);
            this.A04 = ECI.A1X(parcel);
            this.A02 = (CharSequence) creator.createFromParcel(parcel);
            this.A01 = (CharSequence) creator.createFromParcel(parcel);
            this.A03 = (CharSequence) creator.createFromParcel(parcel);
        }

        public String toString() {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            AnonymousClass001.A1C(this, "TextInputLayout.SavedState{", sbA0k);
            sbA0k.append(" error=");
            sbA0k.append((Object) this.A00);
            sbA0k.append(" hint=");
            sbA0k.append((Object) this.A02);
            sbA0k.append(" helperText=");
            sbA0k.append((Object) this.A01);
            sbA0k.append(" placeholderText=");
            return AbstractC165637oT.A0v(this.A03, sbA0k);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.A00, parcel, i);
            parcel.writeInt(this.A04 ? 1 : 0);
            TextUtils.writeToParcel(this.A02, parcel, i);
            TextUtils.writeToParcel(this.A01, parcel, i);
            TextUtils.writeToParcel(this.A03, parcel, i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:294:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x06c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        PorterDuff.Mode modeA01;
        ColorStateList colorStateListA01;
        int i2;
        ColorStateList colorStateListA00;
        ColorStateList colorStateListA002;
        ColorStateList colorStateListA003;
        ColorStateList colorStateListA004;
        PorterDuff.Mode modeA012;
        ColorStateList colorStateListA012;
        PorterDuff.Mode modeA013;
        ColorStateList colorStateListA013;
        CharSequence text;
        ColorStateList colorStateListA014;
        int defaultColor;
        int[] iArr;
        super(C5Z1.A00(context, attributeSet, i, C01942._name_removed__res_0x7f1f05cd), attributeSet, i);
        this.A0H = -1;
        this.A0G = -1;
        C41918Jrj c41918Jrj = new C41918Jrj();
        Context context2 = getContext();
        c41918Jrj.A06 = context2;
        c41918Jrj.A0C = this;
        c41918Jrj.A00 = context2.getResources().getDimensionPixelSize(C01882._name_removed__res_0x7f19001f);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1F = c41918Jrj;
        this.A1I = AbstractC36435HSq.A0Y();
        this.A14 = AbstractC36435HSq.A0Y();
        this.A1J = AbstractC36435HSq.A0a();
        this.A1G = AbstractC165607oQ.A1B();
        this.A0D = 0;
        SparseArray sparseArrayA0f = AbstractC36435HSq.A0f();
        this.A1K = sparseArrayA0f;
        this.A1H = AbstractC165607oQ.A1B();
        C42020Jtw c42020Jtw = new C42020Jtw();
        c42020Jtw.A0H = 16;
        c42020Jtw.A0G = 16;
        c42020Jtw.A0D = 15.0f;
        c42020Jtw.A06 = 15.0f;
        c42020Jtw.A0d = true;
        c42020Jtw.A0E = 1.0f;
        c42020Jtw.A0V = this;
        TextPaint textPaint = new TextPaint(129);
        c42020Jtw.A0T = textPaint;
        c42020Jtw.A0U = new TextPaint(textPaint);
        c42020Jtw.A0N = AbstractC36435HSq.A0Y();
        c42020Jtw.A0O = AbstractC36435HSq.A0Y();
        c42020Jtw.A0P = AbstractC36435HSq.A0a();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A1E = c42020Jtw;
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(context2);
        this.A16 = frameLayoutA08;
        frameLayoutA08.setAddStatesFromChildren(true);
        addView(frameLayoutA08);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.A18 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayoutA08.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.A17 = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayoutA08.addView(linearLayout2);
        FrameLayout frameLayoutA082 = AbstractC22352AkD.A08(context2);
        this.A15 = frameLayoutA082;
        frameLayoutA082.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = JK0.A03;
        c42020Jtw.A0J = timeInterpolator;
        C42020Jtw.A07(c42020Jtw);
        c42020Jtw.A0I = timeInterpolator;
        C42020Jtw.A07(c42020Jtw);
        if (c42020Jtw.A0G != 8388659) {
            c42020Jtw.A0G = 8388659;
            C42020Jtw.A07(c42020Jtw);
        }
        int[] iArr2 = C5Z3.A0P;
        C5Z4.A01(context2, attributeSet, i, C01942._name_removed__res_0x7f1f05cd);
        C5Z4.A02(context2, attributeSet, iArr2, new int[]{20, 18, 33, 38, 42}, i, C01942._name_removed__res_0x7f1f05cd);
        C1072451y c1072451yA0b = AbstractC36437HSs.A0b(context2, attributeSet, iArr2, i, C01942._name_removed__res_0x7f1f05cd);
        TypedArray typedArray = c1072451yA0b.A02;
        this.A0n = typedArray.getBoolean(41, true);
        A0Z(typedArray.getText(4));
        this.A0m = typedArray.getBoolean(40, true);
        this.A11 = typedArray.getBoolean(35, true);
        if (typedArray.hasValue(3)) {
            int dimensionPixelSize = typedArray.getDimensionPixelSize(3, -1);
            this.A0H = dimensionPixelSize;
            EditText editText = this.A0V;
            if (editText != null && dimensionPixelSize != -1) {
                editText.setMinWidth(dimensionPixelSize);
            }
        }
        if (typedArray.hasValue(2)) {
            int dimensionPixelSize2 = typedArray.getDimensionPixelSize(2, -1);
            this.A0G = dimensionPixelSize2;
            EditText editText2 = this.A0V;
            if (editText2 != null && dimensionPixelSize2 != -1) {
                editText2.setMaxWidth(dimensionPixelSize2);
            }
        }
        this.A0a = new C5Z5(C5Z5.A02(context2, attributeSet, i, C01942._name_removed__res_0x7f1f05cd));
        this.A13 = context2.getResources().getDimensionPixelOffset(2132344832);
        this.A02 = typedArray.getDimensionPixelOffset(7, 0);
        this.A05 = typedArray.getDimensionPixelSize(14, AbstractC36438HSt.A09(context2));
        this.A06 = typedArray.getDimensionPixelSize(15, AbstractC36436HSr.A09(context2.getResources()));
        this.A07 = this.A05;
        float dimension = typedArray.getDimension(11, -1.0f);
        float dimension2 = typedArray.getDimension(10, -1.0f);
        float dimension3 = typedArray.getDimension(8, -1.0f);
        float dimension4 = typedArray.getDimension(9, -1.0f);
        C5Z7 c5z7 = new C5Z7(this.A0a);
        if (dimension >= 0.0f) {
            c5z7.A02 = new C5Z6(dimension);
        }
        if (dimension2 >= 0.0f) {
            c5z7.A03 = new C5Z6(dimension2);
        }
        if (dimension3 >= 0.0f) {
            c5z7.A01 = new C5Z6(dimension3);
        }
        if (dimension4 >= 0.0f) {
            c5z7.A00 = new C5Z6(dimension4);
        }
        this.A0a = new C5Z5(c5z7);
        ColorStateList colorStateListA015 = A01(context2, c1072451yA0b, 5);
        if (colorStateListA015 != null) {
            int defaultColor2 = colorStateListA015.getDefaultColor();
            this.A0s = defaultColor2;
            this.A00 = defaultColor2;
            if (colorStateListA015.isStateful()) {
                this.A0t = colorStateListA015.getColorForState(new int[]{-16842910}, -1);
                this.A0v = colorStateListA015.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                iArr = new int[]{R.attr.state_hovered, R.attr.state_enabled};
            } else {
                this.A0v = this.A0s;
                colorStateListA015 = AbstractC08530Ft.A02(context2, C01872._name_removed__res_0x7f18031c);
                this.A0t = colorStateListA015.getColorForState(new int[]{-16842910}, -1);
                iArr = new int[]{R.attr.state_hovered};
            }
            this.A0w = colorStateListA015.getColorForState(iArr, -1);
        } else {
            this.A00 = 0;
            this.A0s = 0;
            this.A0t = 0;
            this.A0v = 0;
            this.A0w = 0;
        }
        if (typedArray.hasValue(1)) {
            ColorStateList colorStateListA005 = c1072451yA0b.A00(1);
            this.A0P = colorStateListA005;
            this.A0M = colorStateListA005;
        }
        ColorStateList colorStateListA016 = A01(context2, c1072451yA0b, 12);
        this.A0E = typedArray.getColor(12, 0);
        this.A0B = context2.getColor(C01872._name_removed__res_0x7f18032d);
        this.A0C = context2.getColor(C01872._name_removed__res_0x7f18004f);
        this.A0F = context2.getColor(C01872._name_removed__res_0x7f180058);
        if (colorStateListA016 != null) {
            if (colorStateListA016.isStateful()) {
                this.A0B = colorStateListA016.getDefaultColor();
                this.A0C = colorStateListA016.getColorForState(new int[]{-16842910}, -1);
                this.A0F = colorStateListA016.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
                defaultColor = colorStateListA016.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
            } else {
                defaultColor = this.A0E != colorStateListA016.getDefaultColor() ? colorStateListA016.getDefaultColor() : defaultColor;
                A0Q();
            }
            this.A0E = defaultColor;
            A0Q();
        }
        if (typedArray.hasValue(13) && this.A0S != (colorStateListA014 = A01(context2, c1072451yA0b, 13))) {
            this.A0S = colorStateListA014;
            A0Q();
        }
        if (typedArray.getResourceId(42, -1) != -1) {
            A0S(typedArray.getResourceId(42, 0));
        }
        int resourceId = typedArray.getResourceId(33, 0);
        CharSequence text2 = typedArray.getText(28);
        boolean z = typedArray.getBoolean(29, false);
        CheckableImageButton checkableImageButton = (CheckableImageButton) LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e019c, (ViewGroup) linearLayout2, false);
        this.A1C = checkableImageButton;
        checkableImageButton.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b1696);
        checkableImageButton.setVisibility(8);
        if (AbstractC41822JoF.A02(context2)) {
            AbstractC36435HSq.A0i(checkableImageButton).setMarginStart(0);
        }
        if (typedArray.hasValue(30)) {
            Drawable drawableA01 = c1072451yA0b.A01(30);
            this.A1C.setImageDrawable(drawableA01);
            if (drawableA01 != null) {
                boolean z2 = this.A1F.A0G;
                A0J(this, z2);
            }
        }
        if (typedArray.hasValue(31)) {
            ColorStateList colorStateListA017 = A01(context2, c1072451yA0b, 31);
            this.A0O = colorStateListA017;
            CheckableImageButton checkableImageButton2 = this.A1C;
            Drawable drawable = checkableImageButton2.getDrawable();
            if (drawable != null) {
                drawable = drawable.mutate();
                drawable.setTintList(colorStateListA017);
            }
            if (checkableImageButton2.getDrawable() != drawable) {
                checkableImageButton2.setImageDrawable(drawable);
            }
        }
        if (typedArray.hasValue(32)) {
            PorterDuff.Mode modeA014 = AbstractC41119JcU.A01(null, typedArray.getInt(32, -1));
            CheckableImageButton checkableImageButton3 = this.A1C;
            Drawable drawable2 = checkableImageButton3.getDrawable();
            if (drawable2 != null) {
                drawable2 = drawable2.mutate();
                drawable2.setTintMode(modeA014);
            }
            if (checkableImageButton3.getDrawable() != drawable2) {
                checkableImageButton3.setImageDrawable(drawable2);
            }
        }
        checkableImageButton.setContentDescription(getResources().getText(2132022343));
        checkableImageButton.setImportantForAccessibility(2);
        checkableImageButton.setClickable(false);
        checkableImageButton.A01 = false;
        checkableImageButton.setFocusable(false);
        int resourceId2 = typedArray.getResourceId(38, 0);
        boolean z3 = typedArray.getBoolean(37, false);
        CharSequence text3 = typedArray.getText(36);
        int resourceId3 = typedArray.getResourceId(50, 0);
        CharSequence text4 = typedArray.getText(49);
        int resourceId4 = typedArray.getResourceId(53, 0);
        CharSequence text5 = typedArray.getText(52);
        int resourceId5 = typedArray.getResourceId(63, 0);
        CharSequence text6 = typedArray.getText(62);
        boolean z4 = typedArray.getBoolean(16, false);
        A0R(typedArray.getInt(17, -1));
        this.A0A = typedArray.getResourceId(20, 0);
        this.A09 = typedArray.getResourceId(18, 0);
        CheckableImageButton checkableImageButton4 = (CheckableImageButton) LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e019d, (ViewGroup) linearLayout, false);
        this.A1D = checkableImageButton4;
        checkableImageButton4.setVisibility(8);
        if (AbstractC41822JoF.A02(context2)) {
            AbstractC36435HSq.A0i(checkableImageButton4).setMarginEnd(0);
        }
        A0E(null, this.A1D);
        A06();
        if (typedArray.hasValue(59)) {
            Drawable drawableA012 = c1072451yA0b.A01(59);
            this.A1D.setImageDrawable(drawableA012);
            int visibility = this.A1D.getVisibility();
            if (drawableA012 != null) {
                if (visibility != 0) {
                    this.A1D.setVisibility(0);
                    A08();
                    A0O();
                }
                A0D(this.A0R, this.A1D, this);
            } else {
                if (visibility == 0) {
                    this.A1D.setVisibility(8);
                    A08();
                    A0O();
                }
                A0E(null, this.A1D);
                A06();
                if (this.A1D.getContentDescription() != null) {
                    this.A1D.setContentDescription(null);
                }
            }
            if (typedArray.hasValue(58) && this.A1D.getContentDescription() != (text = typedArray.getText(58))) {
                this.A1D.setContentDescription(text);
            }
            boolean z5 = typedArray.getBoolean(57, true);
            CheckableImageButton checkableImageButton5 = this.A1D;
            if (checkableImageButton5.A00 != z5) {
                checkableImageButton5.A00 = z5;
                checkableImageButton5.sendAccessibilityEvent(0);
            }
        }
        if (typedArray.hasValue(60) && this.A0R != (colorStateListA013 = A01(context2, c1072451yA0b, 60))) {
            this.A0R = colorStateListA013;
            this.A0k = true;
            A04();
        }
        if (typedArray.hasValue(61) && this.A0U != (modeA013 = AbstractC41119JcU.A01(null, typedArray.getInt(61, -1)))) {
            this.A0U = modeA013;
            this.A0l = true;
            A04();
        }
        int i3 = typedArray.getInt(6, 0);
        if (i3 != this.A01) {
            this.A01 = i3;
            if (this.A0V != null) {
                A0G(this);
            }
        }
        CheckableImageButton checkableImageButton6 = (CheckableImageButton) LayoutInflater.from(context2).inflate(C01932._name_removed__res_0x7f1e019c, (ViewGroup) frameLayoutA082, false);
        this.A1B = checkableImageButton6;
        frameLayoutA082.addView(checkableImageButton6);
        checkableImageButton6.setVisibility(8);
        if (AbstractC41822JoF.A02(context2)) {
            AbstractC36435HSq.A0i(checkableImageButton6).setMarginStart(0);
        }
        sparseArrayA0f.append(-1, new C39321Imv(this));
        sparseArrayA0f.append(0, new C39322Imw(this));
        C39323Imx c39323Imx = new C39323Imx(this);
        c39323Imx.A00 = new C39314Imn(c39323Imx);
        c39323Imx.A01 = new C42719KIr(c39323Imx);
        c39323Imx.A02 = new C42722KIu(c39323Imx);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArrayA0f.append(1, c39323Imx);
        C39324Imy c39324Imy = new C39324Imy(this);
        c39324Imy.A02 = new C42131JyC(c39324Imy, 18);
        c39324Imy.A03 = new HV2(c39324Imy, 6);
        c39324Imy.A04 = new C42717KIp(c39324Imy);
        c39324Imy.A05 = new C42720KIs(c39324Imy);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArrayA0f.append(2, c39324Imy);
        C39325Imz c39325Imz = new C39325Imz(this);
        c39325Imz.A04 = new C39313Imm(c39325Imz);
        c39325Imz.A05 = new HV2(c39325Imz, 7);
        c39325Imz.A08 = new C39326In0(c39325Imz, ((JSG) c39325Imz).A02);
        c39325Imz.A09 = new C42718KIq(c39325Imz);
        c39325Imz.A0A = new C42721KIt(c39325Imz);
        c39325Imz.A0B = false;
        c39325Imz.A0C = false;
        c39325Imz.A00 = Long.MAX_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        sparseArrayA0f.append(3, c39325Imz);
        if (typedArray.hasValue(25)) {
            A0C(typedArray.getInt(25, 0));
            if (typedArray.hasValue(24)) {
                A0V(c1072451yA0b.A01(24));
            }
            if (typedArray.hasValue(23)) {
                A0X(typedArray.getText(23));
            }
            A0c(typedArray.getBoolean(22, true));
        } else if (typedArray.hasValue(46)) {
            A0C(typedArray.getBoolean(46, false) ? 1 : 0);
            A0V(c1072451yA0b.A01(45));
            A0X(typedArray.getText(44));
            if (typedArray.hasValue(47) && this.A0N != (colorStateListA01 = A01(context2, c1072451yA0b, 47))) {
                this.A0N = colorStateListA01;
                this.A0i = true;
                A03();
            }
            if (typedArray.hasValue(48) && this.A0T != (modeA01 = AbstractC41119JcU.A01(null, typedArray.getInt(48, -1)))) {
                this.A0T = modeA01;
                this.A0j = true;
                A03();
            }
        }
        if (!typedArray.hasValue(46)) {
            if (typedArray.hasValue(26) && this.A0N != (colorStateListA012 = A01(context2, c1072451yA0b, 26))) {
                this.A0N = colorStateListA012;
                this.A0i = true;
                A03();
            }
            if (typedArray.hasValue(27) && this.A0T != (modeA012 = AbstractC41119JcU.A01(null, typedArray.getInt(27, -1)))) {
                this.A0T = modeA012;
                this.A0j = true;
                A03();
            }
        }
        HZO hzo = new HZO(context2);
        this.A19 = hzo;
        hzo.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b7);
        AbstractC22356AkH.A15(hzo, -2);
        hzo.setAccessibilityLiveRegion(1);
        linearLayout.addView(checkableImageButton4);
        linearLayout.addView(hzo);
        HZO hzo2 = new HZO(context2);
        this.A1A = hzo2;
        hzo2.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b8);
        hzo2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        hzo2.setAccessibilityLiveRegion(1);
        linearLayout2.addView(hzo2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayoutA082);
        A0M(z3);
        A0L(text3);
        C41918Jrj c41918Jrj2 = this.A1F;
        c41918Jrj2.A04 = resourceId2;
        TextView textView = c41918Jrj2.A0B;
        if (textView != null) {
            textView.setTextAppearance(resourceId2);
        }
        A0e(z);
        C41918Jrj c41918Jrj3 = this.A1F;
        c41918Jrj3.A03 = resourceId;
        TextView textView2 = c41918Jrj3.A0A;
        if (textView2 != null) {
            c41918Jrj3.A0C.A0W(textView2, resourceId);
        }
        C41918Jrj c41918Jrj4 = this.A1F;
        c41918Jrj4.A0E = text2;
        TextView textView3 = c41918Jrj4.A0A;
        if (textView3 != null) {
            textView3.setContentDescription(text2);
        }
        A0a(text4);
        this.A0I = resourceId3;
        TextView textView4 = this.A0X;
        if (textView4 != null) {
            textView4.setTextAppearance(resourceId3);
        }
        this.A0e = TextUtils.isEmpty(text5) ? null : text5;
        this.A19.setText(text5);
        TextView textView5 = this.A19;
        if (this.A0e != null) {
            i2 = this.A0o ? 8 : 0;
        }
        textView5.setVisibility(i2);
        A0O();
        this.A19.setTextAppearance(resourceId4);
        this.A0f = TextUtils.isEmpty(text6) ? null : text6;
        this.A1A.setText(text6);
        A0A();
        this.A1A.setTextAppearance(resourceId5);
        if (typedArray.hasValue(34)) {
            ColorStateList colorStateListA006 = c1072451yA0b.A00(34);
            C41918Jrj c41918Jrj5 = this.A1F;
            c41918Jrj5.A07 = colorStateListA006;
            TextView textView6 = c41918Jrj5.A0A;
            if (textView6 != null && colorStateListA006 != null) {
                textView6.setTextColor(colorStateListA006);
            }
        }
        if (typedArray.hasValue(39)) {
            ColorStateList colorStateListA007 = c1072451yA0b.A00(39);
            C41918Jrj c41918Jrj6 = this.A1F;
            c41918Jrj6.A08 = colorStateListA007;
            TextView textView7 = c41918Jrj6.A0B;
            if (textView7 != null && colorStateListA007 != null) {
                textView7.setTextColor(colorStateListA007);
            }
        }
        if (typedArray.hasValue(43) && this.A0P != (colorStateListA004 = c1072451yA0b.A00(43))) {
            if (this.A0M == null) {
                C42020Jtw c42020Jtw2 = this.A1E;
                if (c42020Jtw2.A0L != colorStateListA004) {
                    c42020Jtw2.A0L = colorStateListA004;
                    C42020Jtw.A07(c42020Jtw2);
                }
            }
            this.A0P = colorStateListA004;
            if (this.A0V != null) {
                A0K(this, false, false);
            }
        }
        if (typedArray.hasValue(21) && this.A0L != (colorStateListA003 = c1072451yA0b.A00(21))) {
            this.A0L = colorStateListA003;
            A0H(this);
        }
        if (typedArray.hasValue(19) && this.A0K != (colorStateListA002 = c1072451yA0b.A00(19))) {
            this.A0K = colorStateListA002;
            A0H(this);
        }
        if (typedArray.hasValue(51) && this.A0Q != (colorStateListA00 = c1072451yA0b.A00(51))) {
            this.A0Q = colorStateListA00;
            TextView textView8 = this.A0X;
            if (textView8 != null && colorStateListA00 != null) {
                textView8.setTextColor(colorStateListA00);
            }
        }
        if (typedArray.hasValue(54)) {
            this.A19.setTextColor(c1072451yA0b.A00(54));
        }
        if (typedArray.hasValue(64)) {
            this.A1A.setTextColor(c1072451yA0b.A00(64));
        }
        A0b(z4);
        setEnabled(typedArray.getBoolean(0, true));
        typedArray.recycle();
        setImportantForAccessibility(2);
        setImportantForAutofill(1);
    }

    private int A00() {
        float f;
        if (!this.A0n) {
            return 0;
        }
        int i = this.A01;
        if (i == 0 || i == 1) {
            C42020Jtw c42020Jtw = this.A1E;
            TextPaint textPaint = c42020Jtw.A0U;
            C42020Jtw.A04(textPaint, c42020Jtw);
            f = -textPaint.ascent();
        } else {
            if (i != 2) {
                return 0;
            }
            C42020Jtw c42020Jtw2 = this.A1E;
            TextPaint textPaint2 = c42020Jtw2.A0U;
            C42020Jtw.A04(textPaint2, c42020Jtw2);
            f = (-textPaint2.ascent()) / 2.0f;
        }
        return (int) f;
    }

    public static ColorStateList A01(Context context, C1072451y c1072451y, int i) {
        int resourceId;
        ColorStateList colorStateListA02;
        TypedArray typedArray = c1072451y.A02;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListA02 = AbstractC08530Ft.A02(context, resourceId)) == null) ? c1072451y.A00(i) : colorStateListA02;
    }

    private JSG A02() {
        SparseArray sparseArray = this.A1K;
        JSG jsg = (JSG) sparseArray.get(this.A0D);
        return jsg == null ? (JSG) sparseArray.get(0) : jsg;
    }

    private void A03() {
        CheckableImageButton checkableImageButton = this.A1B;
        boolean z = this.A0i;
        ColorStateList colorStateList = this.A0N;
        boolean z2 = this.A0j;
        PorterDuff.Mode mode = this.A0T;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = drawable.mutate();
            if (z) {
                drawable.setTintList(colorStateList);
            }
            if (z2) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void A04() {
        CheckableImageButton checkableImageButton = this.A1D;
        boolean z = this.A0k;
        ColorStateList colorStateList = this.A0R;
        boolean z2 = this.A0l;
        PorterDuff.Mode mode = this.A0U;
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = drawable.mutate();
            if (z) {
                drawable.setTintList(colorStateList);
            }
            if (z2) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A05() {
        float f;
        float fA00;
        float f2;
        float fA002;
        float f3;
        if (A0N()) {
            RectF rectF = this.A1J;
            C42020Jtw c42020Jtw = this.A1E;
            int width = this.A0V.getWidth();
            int gravity = this.A0V.getGravity();
            CharSequence charSequence = c42020Jtw.A0X;
            boolean zA1R = AbstractC93754aD.A1R(c42020Jtw.A0V.getLayoutDirection());
            if (c42020Jtw.A0d) {
                zA1R = (zA1R ? AbstractC43861wL.A02 : AbstractC43861wL.A01).Bae(charSequence, charSequence.length());
            }
            c42020Jtw.A0c = zA1R;
            if (gravity == 17 || (gravity & 7) == 1) {
                f = width / 2.0f;
                fA00 = C42020Jtw.A00(c42020Jtw) / 2.0f;
            } else {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? zA1R : !zA1R) {
                    f2 = c42020Jtw.A0N.left;
                    rectF.left = f2;
                    Rect rect = c42020Jtw.A0N;
                    rectF.top = rect.top;
                    if (gravity != 17 || (gravity & 7) == 1) {
                        f2 = width / 2.0f;
                        fA002 = C42020Jtw.A00(c42020Jtw) / 2.0f;
                    } else {
                        if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5 ? !c42020Jtw.A0c : c42020Jtw.A0c) {
                            f3 = rect.right;
                            rectF.right = f3;
                            float f4 = rect.top;
                            TextPaint textPaint = c42020Jtw.A0U;
                            C42020Jtw.A04(textPaint, c42020Jtw);
                            rectF.bottom = f4 + (-textPaint.ascent());
                            float f5 = rectF.left;
                            float f6 = this.A13;
                            rectF.left = f5 - f6;
                            rectF.right += f6;
                            int i = this.A07;
                            this.A03 = i;
                            rectF.top = 0.0f;
                            rectF.bottom = i;
                            rectF.offset(-getPaddingLeft(), 0.0f);
                            C39317Imq.A00((C39317Imq) this.A0Y, rectF.left, rectF.top, rectF.right, rectF.bottom);
                        }
                        fA002 = C42020Jtw.A00(c42020Jtw);
                    }
                    f3 = f2 + fA002;
                    rectF.right = f3;
                    float f42 = rect.top;
                    TextPaint textPaint2 = c42020Jtw.A0U;
                    C42020Jtw.A04(textPaint2, c42020Jtw);
                    rectF.bottom = f42 + (-textPaint2.ascent());
                    float f52 = rectF.left;
                    float f62 = this.A13;
                    rectF.left = f52 - f62;
                    rectF.right += f62;
                    int i2 = this.A07;
                    this.A03 = i2;
                    rectF.top = 0.0f;
                    rectF.bottom = i2;
                    rectF.offset(-getPaddingLeft(), 0.0f);
                    C39317Imq.A00((C39317Imq) this.A0Y, rectF.left, rectF.top, rectF.right, rectF.bottom);
                }
                f = c42020Jtw.A0N.right;
                fA00 = C42020Jtw.A00(c42020Jtw);
            }
            f2 = f - fA00;
            rectF.left = f2;
            Rect rect2 = c42020Jtw.A0N;
            rectF.top = rect2.top;
            if (gravity != 17) {
                f2 = width / 2.0f;
                fA002 = C42020Jtw.A00(c42020Jtw) / 2.0f;
                f3 = f2 + fA002;
            }
            rectF.right = f3;
            float f422 = rect2.top;
            TextPaint textPaint22 = c42020Jtw.A0U;
            C42020Jtw.A04(textPaint22, c42020Jtw);
            rectF.bottom = f422 + (-textPaint22.ascent());
            float f522 = rectF.left;
            float f622 = this.A13;
            rectF.left = f522 - f622;
            rectF.right += f622;
            int i22 = this.A07;
            this.A03 = i22;
            rectF.top = 0.0f;
            rectF.bottom = i22;
            rectF.offset(-getPaddingLeft(), 0.0f);
            C39317Imq.A00((C39317Imq) this.A0Y, rectF.left, rectF.top, rectF.right, rectF.bottom);
        }
    }

    private void A06() {
        CheckableImageButton checkableImageButton = this.A1D;
        checkableImageButton.setOnLongClickListener(null);
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = zHasOnClickListeners;
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.A01 = zHasOnClickListeners;
        checkableImageButton.setLongClickable(false);
        checkableImageButton.setImportantForAccessibility(z ? 1 : 2);
    }

    private void A07() {
        if (this.A01 != 1) {
            FrameLayout frameLayout = this.A16;
            ViewGroup.MarginLayoutParams marginLayoutParamsA0i = AbstractC36435HSq.A0i(frameLayout);
            int iA00 = A00();
            if (iA00 != marginLayoutParamsA0i.topMargin) {
                marginLayoutParamsA0i.topMargin = iA00;
                frameLayout.requestLayout();
            }
        }
    }

    private void A08() {
        if (this.A0V != null) {
            this.A19.setPaddingRelative(this.A1D.getVisibility() == 0 ? 0 : this.A0V.getPaddingStart(), this.A0V.getCompoundPaddingTop(), AbstractC36436HSr.A09(AbstractC36437HSs.A0S(this)), this.A0V.getCompoundPaddingBottom());
        }
    }

    private void A09() {
        if (this.A0V != null) {
            this.A1A.setPaddingRelative(AbstractC36436HSr.A09(AbstractC36437HSs.A0S(this)), this.A0V.getPaddingTop(), (A0f() || this.A1C.getVisibility() == 0) ? 0 : this.A0V.getPaddingEnd(), this.A0V.getPaddingBottom());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A0A() {
        boolean z;
        TextView textView = this.A1A;
        int visibility = textView.getVisibility();
        int i = 0;
        if (this.A0f != null) {
            z = true;
            if (this.A0o) {
                z = false;
                i = 8;
            }
        }
        textView.setVisibility(i);
        if (visibility != textView.getVisibility()) {
            JSG jsgA02 = A02();
            if (jsgA02 instanceof C39324Imy) {
                C39324Imy c39324Imy = (C39324Imy) jsgA02;
                if (((JSG) c39324Imy).A02.A0f != null) {
                    C39324Imy.A00(c39324Imy, z);
                }
            }
        }
        A0O();
    }

    private void A0B(float f) {
        C42020Jtw c42020Jtw = this.A1E;
        if (c42020Jtw.A0C != f) {
            if (this.A0J == null) {
                ValueAnimator valueAnimator = new ValueAnimator();
                this.A0J = valueAnimator;
                valueAnimator.setInterpolator(JK0.A02);
                this.A0J.setDuration(167L);
                C36458HTw.A03(this.A0J, this, 63);
            }
            ValueAnimator valueAnimator2 = this.A0J;
            float[] fArrA1Y = AbstractC36435HSq.A1Y();
            AbstractC36436HSr.A1X(fArrA1Y, c42020Jtw.A0C, f);
            valueAnimator2.setFloatValues(fArrA1Y);
            C0ID.A00(this.A0J);
        }
    }

    private void A0C(int i) throws Resources.NotFoundException {
        int i2 = this.A0D;
        this.A0D = i;
        Iterator it = this.A1H.iterator();
        while (it.hasNext()) {
            ((InterfaceC44367KvV) it.next()).C2w(this, i2);
        }
        A0d(AnonymousClass001.A1N(i));
        JSG jsgA02 = A02();
        int i3 = this.A01;
        if ((jsgA02 instanceof C39325Imz) && !AnonymousClass001.A1N(i3)) {
            throw AnonymousClass001.A0P(AbstractC10760Rg.A0C(i3, i, "The current box background mode ", " is not supported by the end icon mode "));
        }
        JSG jsgA022 = A02();
        if (jsgA022 instanceof C39323Imx) {
            C39323Imx c39323Imx = (C39323Imx) jsgA022;
            TextInputLayout textInputLayout = ((JSG) c39323Imx).A02;
            textInputLayout.A0V(AbstractC36437HSs.A0U(((JSG) c39323Imx).A00, C01903.design_password_eye));
            textInputLayout.A0X(textInputLayout.getResources().getText(2132030089));
            A0E(new K07(c39323Imx, 103), textInputLayout.A1B);
            InterfaceC44366KvU interfaceC44366KvU = c39323Imx.A01;
            textInputLayout.A1G.add(interfaceC44366KvU);
            if (textInputLayout.A0V != null) {
                interfaceC44366KvU.C2N(textInputLayout);
            }
            textInputLayout.A1H.add(c39323Imx.A02);
            EditText editText = textInputLayout.A0V;
            if (editText != null && (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224)) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        } else if (jsgA022 instanceof C39322Imw) {
            TextInputLayout textInputLayout2 = jsgA022.A02;
            A0E(null, textInputLayout2.A1B);
            textInputLayout2.A0V(null);
            textInputLayout2.A0X(null);
        } else if (jsgA022 instanceof C39325Imz) {
            C39325Imz c39325Imz = (C39325Imz) jsgA022;
            Context context = ((JSG) c39325Imz).A00;
            float dimensionPixelOffset = context.getResources().getDimensionPixelOffset(2132344832);
            float dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(2132344837);
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(2132344837);
            C125895wF c125895wFA00 = C39325Imz.A00(c39325Imz, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
            C125895wF c125895wFA002 = C39325Imz.A00(c39325Imz, 0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
            c39325Imz.A07 = c125895wFA00;
            StateListDrawable stateListDrawable = new StateListDrawable();
            c39325Imz.A03 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, c125895wFA00);
            c39325Imz.A03.addState(new int[0], c125895wFA002);
            TextInputLayout textInputLayout3 = ((JSG) c39325Imz).A02;
            textInputLayout3.A0V(AbstractC36437HSs.A0U(context, C01903.mtrl_dropdown_arrow));
            textInputLayout3.A0X(textInputLayout3.getResources().getText(2132022441));
            A0E(new K07(c39325Imz, 102), textInputLayout3.A1B);
            InterfaceC44366KvU interfaceC44366KvU2 = c39325Imz.A09;
            textInputLayout3.A1G.add(interfaceC44366KvU2);
            if (textInputLayout3.A0V != null) {
                interfaceC44366KvU2.C2N(textInputLayout3);
            }
            textInputLayout3.A1H.add(c39325Imz.A0A);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            TimeInterpolator timeInterpolator = JK0.A03;
            valueAnimatorOfFloat.setInterpolator(timeInterpolator);
            valueAnimatorOfFloat.setDuration(67L);
            C36458HTw.A03(valueAnimatorOfFloat, c39325Imz, 62);
            c39325Imz.A01 = valueAnimatorOfFloat;
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
            valueAnimatorOfFloat2.setDuration(50L);
            C36458HTw.A03(valueAnimatorOfFloat2, c39325Imz, 62);
            c39325Imz.A02 = valueAnimatorOfFloat2;
            C36896Hf6.A00(valueAnimatorOfFloat2, c39325Imz, 36);
            c39325Imz.A06 = (AccessibilityManager) context.getSystemService("accessibility");
        } else if (jsgA022 instanceof C39321Imv) {
            CheckableImageButton checkableImageButton = jsgA022.A02.A1B;
            A0E(null, checkableImageButton);
            checkableImageButton.setOnLongClickListener(null);
            boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
            boolean z = zHasOnClickListeners;
            checkableImageButton.setFocusable(z);
            checkableImageButton.setClickable(zHasOnClickListeners);
            checkableImageButton.A01 = zHasOnClickListeners;
            checkableImageButton.setLongClickable(false);
            checkableImageButton.setImportantForAccessibility(z ? 1 : 2);
        } else {
            C39324Imy c39324Imy = (C39324Imy) jsgA022;
            TextInputLayout textInputLayout4 = ((JSG) c39324Imy).A02;
            textInputLayout4.A0V(AbstractC36437HSs.A0U(((JSG) c39324Imy).A00, C01903.mtrl_ic_cancel));
            textInputLayout4.A0X(textInputLayout4.getResources().getText(2132020069));
            A0E(new K07(c39324Imy, 101), textInputLayout4.A1B);
            InterfaceC44366KvU interfaceC44366KvU3 = c39324Imy.A04;
            textInputLayout4.A1G.add(interfaceC44366KvU3);
            if (textInputLayout4.A0V != null) {
                interfaceC44366KvU3.C2N(textInputLayout4);
            }
            textInputLayout4.A1H.add(c39324Imy.A05);
            ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.8f, 1.0f);
            valueAnimatorOfFloat3.setInterpolator(JK0.A04);
            valueAnimatorOfFloat3.setDuration(150L);
            C36458HTw.A03(valueAnimatorOfFloat3, c39324Imy, 61);
            ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
            TimeInterpolator timeInterpolator2 = JK0.A03;
            valueAnimatorOfFloat4.setInterpolator(timeInterpolator2);
            valueAnimatorOfFloat4.setDuration(100L);
            C36458HTw.A03(valueAnimatorOfFloat4, c39324Imy, 60);
            AnimatorSet animatorSetA0Q = AbstractC36435HSq.A0Q();
            c39324Imy.A00 = animatorSetA0Q;
            AbstractC36436HSr.A0v(valueAnimatorOfFloat3, valueAnimatorOfFloat4, animatorSetA0Q);
            C36896Hf6.A00(c39324Imy.A00, c39324Imy, 34);
            ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat5.setInterpolator(timeInterpolator2);
            valueAnimatorOfFloat5.setDuration(100L);
            C36458HTw.A03(valueAnimatorOfFloat5, c39324Imy, 60);
            c39324Imy.A01 = valueAnimatorOfFloat5;
            C36896Hf6.A00(valueAnimatorOfFloat5, c39324Imy, 35);
        }
        A03();
    }

    public static void A0D(ColorStateList colorStateList, CheckableImageButton checkableImageButton, TextInputLayout textInputLayout) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int length2 = drawableState2.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, length + length2);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, length2);
        int iA0B = AbstractC36437HSs.A0B(colorStateList, iArrCopyOf);
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(iA0B));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void A0E(View.OnClickListener onClickListener, CheckableImageButton checkableImageButton) {
        checkableImageButton.setOnClickListener(onClickListener);
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = zHasOnClickListeners;
        checkableImageButton.setFocusable(z);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.A01 = zHasOnClickListeners;
        checkableImageButton.setLongClickable(false);
        checkableImageButton.setImportantForAccessibility(z ? 1 : 2);
    }

    public static void A0F(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                A0F((ViewGroup) childAt, z);
            }
        }
    }

    public static void A0G(TextInputLayout textInputLayout) throws Resources.NotFoundException {
        EditText editText;
        int paddingStart;
        Resources resources;
        int dimensionPixelSize;
        int paddingEnd;
        int i;
        Resources resources2;
        int i2;
        int i3 = textInputLayout.A01;
        if (i3 == 0) {
            textInputLayout.A0Y = null;
            textInputLayout.A0Z = null;
        } else if (i3 == 1) {
            textInputLayout.A0Y = new C125895wF(textInputLayout.A0a);
            textInputLayout.A0Z = new C125895wF();
        } else {
            if (i3 != 2) {
                throw AnonymousClass001.A0L(AbstractC10760Rg.A0D(i3, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            textInputLayout.A0Y = (!textInputLayout.A0n || (textInputLayout.A0Y instanceof C39317Imq)) ? new C125895wF(textInputLayout.A0a) : new C39317Imq(textInputLayout.A0a);
            textInputLayout.A0Z = null;
        }
        EditText editText2 = textInputLayout.A0V;
        if (editText2 != null && textInputLayout.A0Y != null && editText2.getBackground() == null && textInputLayout.A01 != 0) {
            textInputLayout.A0V.setBackground(textInputLayout.A0Y);
        }
        textInputLayout.A0Q();
        if (textInputLayout.A01 == 1) {
            Context context = textInputLayout.getContext();
            if (AbstractC165617oR.A0A(context).fontScale >= 2.0f) {
                resources2 = textInputLayout.getResources();
                i2 = 2132344837;
            } else if (AbstractC41822JoF.A02(context)) {
                resources2 = textInputLayout.getResources();
                i2 = 2132344832;
            }
            textInputLayout.A02 = resources2.getDimensionPixelSize(i2);
        }
        if (textInputLayout.A0V != null && textInputLayout.A01 == 1) {
            Context context2 = textInputLayout.getContext();
            if (AbstractC165617oR.A0A(context2).fontScale >= 2.0f) {
                editText = textInputLayout.A0V;
                paddingStart = editText.getPaddingStart();
                resources = textInputLayout.getResources();
                dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f19000b);
                paddingEnd = textInputLayout.A0V.getPaddingEnd();
                i = 2132344837;
            } else if (AbstractC41822JoF.A02(context2)) {
                editText = textInputLayout.A0V;
                paddingStart = editText.getPaddingStart();
                resources = textInputLayout.getResources();
                dimensionPixelSize = resources.getDimensionPixelSize(C01882._name_removed__res_0x7f190082);
                paddingEnd = textInputLayout.A0V.getPaddingEnd();
                i = C01882._name_removed__res_0x7f19001b;
            }
            editText.setPaddingRelative(paddingStart, dimensionPixelSize, paddingEnd, resources.getDimensionPixelSize(i));
        }
        if (textInputLayout.A01 != 0) {
            textInputLayout.A07();
        }
    }

    public static void A0H(TextInputLayout textInputLayout) {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = textInputLayout.A0W;
        if (textView != null) {
            textInputLayout.A0W(textView, textInputLayout.A0h ? textInputLayout.A09 : textInputLayout.A0A);
            if (!textInputLayout.A0h && (colorStateList2 = textInputLayout.A0L) != null) {
                textInputLayout.A0W.setTextColor(colorStateList2);
            }
            if (!textInputLayout.A0h || (colorStateList = textInputLayout.A0K) == null) {
                return;
            }
            textInputLayout.A0W.setTextColor(colorStateList);
        }
    }

    public static void A0I(TextInputLayout textInputLayout, int i) {
        if (i != 0 || textInputLayout.A0o) {
            TextView textView = textInputLayout.A0X;
            if (textView == null || !textInputLayout.A0q) {
                return;
            }
            textView.setText((CharSequence) null);
            textInputLayout.A0X.setVisibility(4);
            return;
        }
        TextView textView2 = textInputLayout.A0X;
        if (textView2 == null || !textInputLayout.A0q) {
            return;
        }
        textView2.setText(textInputLayout.A0d);
        textInputLayout.A0X.setVisibility(0);
        textInputLayout.A0X.bringToFront();
    }

    public static void A0J(TextInputLayout textInputLayout, boolean z) {
        textInputLayout.A1C.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
        textInputLayout.A15.setVisibility(z ? 8 : 0);
        textInputLayout.A09();
        if (textInputLayout.A0D == 0) {
            textInputLayout.A0O();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A0K(TextInputLayout textInputLayout, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        ColorStateList textColors;
        C42020Jtw c42020Jtw;
        int i;
        boolean zIsEnabled = textInputLayout.isEnabled();
        EditText editText = textInputLayout.A0V;
        if (editText != null) {
            z3 = TextUtils.isEmpty(editText.getText()) ? false : true;
        }
        EditText editText2 = textInputLayout.A0V;
        if (editText2 != null) {
            z4 = editText2.hasFocus();
        }
        C41918Jrj c41918Jrj = textInputLayout.A1F;
        boolean zA07 = c41918Jrj.A07();
        ColorStateList colorStateList = textInputLayout.A0M;
        if (colorStateList != null) {
            C42020Jtw c42020Jtw2 = textInputLayout.A1E;
            if (c42020Jtw2.A0L != colorStateList) {
                c42020Jtw2.A0L = colorStateList;
                C42020Jtw.A07(c42020Jtw2);
            }
            ColorStateList colorStateList2 = textInputLayout.A0M;
            if (c42020Jtw2.A0M != colorStateList2) {
                c42020Jtw2.A0M = colorStateList2;
                C42020Jtw.A07(c42020Jtw2);
            }
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = textInputLayout.A0M;
            int colorForState = colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, textInputLayout.A0C) : textInputLayout.A0C;
            c42020Jtw = textInputLayout.A1E;
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(colorForState);
            if (c42020Jtw.A0L != colorStateListValueOf) {
                c42020Jtw.A0L = colorStateListValueOf;
                C42020Jtw.A07(c42020Jtw);
            }
            ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(colorForState);
            if (c42020Jtw.A0M != colorStateListValueOf2) {
                c42020Jtw.A0M = colorStateListValueOf2;
                C42020Jtw.A07(c42020Jtw);
            }
        } else if (zA07) {
            c42020Jtw = textInputLayout.A1E;
            TextView textView = c41918Jrj.A0A;
            textColors = textView == null ? null : textView.getTextColors();
            if (c42020Jtw.A0L != textColors) {
                c42020Jtw.A0L = textColors;
                C42020Jtw.A07(c42020Jtw);
            }
        } else if (textInputLayout.A0h && (textView = textInputLayout.A0W) != null) {
            c42020Jtw = textInputLayout.A1E;
            if (c42020Jtw.A0L != textColors) {
            }
        } else if (z4 && (textColors = textInputLayout.A0P) != null) {
            c42020Jtw = textInputLayout.A1E;
            if (c42020Jtw.A0L != textColors) {
            }
        }
        if (z3 || !textInputLayout.A11 || (textInputLayout.isEnabled() && z4)) {
            if (!z2 && !textInputLayout.A0o) {
                return;
            }
            ValueAnimator valueAnimator = textInputLayout.A0J;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                textInputLayout.A0J.cancel();
            }
            if (z && textInputLayout.A0m) {
                textInputLayout.A0B(1.0f);
            } else {
                C42020Jtw c42020Jtw3 = textInputLayout.A1E;
                if (1.0f != c42020Jtw3.A0C) {
                    c42020Jtw3.A0C = 1.0f;
                    C42020Jtw.A05(c42020Jtw3);
                }
            }
            textInputLayout.A0o = false;
            if (textInputLayout.A0N()) {
                textInputLayout.A05();
            }
            EditText editText3 = textInputLayout.A0V;
            A0I(textInputLayout, editText3 == null ? 0 : AbstractC36437HSs.A0J(editText3));
        } else {
            if (!z2 && textInputLayout.A0o) {
                return;
            }
            ValueAnimator valueAnimator2 = textInputLayout.A0J;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                textInputLayout.A0J.cancel();
            }
            if (z && textInputLayout.A0m) {
                textInputLayout.A0B(0.0f);
            } else {
                C42020Jtw c42020Jtw4 = textInputLayout.A1E;
                if (0.0f != c42020Jtw4.A0C) {
                    c42020Jtw4.A0C = 0.0f;
                    C42020Jtw.A05(c42020Jtw4);
                }
            }
            if (textInputLayout.A0N() && (!((C39317Imq) textInputLayout.A0Y).A02.isEmpty()) && textInputLayout.A0N()) {
                C39317Imq.A00((C39317Imq) textInputLayout.A0Y, 0.0f, 0.0f, 0.0f, 0.0f);
            }
            textInputLayout.A0o = true;
            TextView textView2 = textInputLayout.A0X;
            if (textView2 != null && textInputLayout.A0q) {
                textView2.setText((CharSequence) null);
                textInputLayout.A0X.setVisibility(4);
            }
        }
        TextView textView3 = textInputLayout.A19;
        if (textInputLayout.A0e != null) {
            i = textInputLayout.A0o ? 8 : 0;
        }
        textView3.setVisibility(i);
        textInputLayout.A0O();
        textInputLayout.A0A();
    }

    private void A0L(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        C41918Jrj c41918Jrj = this.A1F;
        if (zIsEmpty) {
            if (c41918Jrj.A0H) {
                A0M(false);
                return;
            }
            return;
        }
        if (!c41918Jrj.A0H) {
            A0M(true);
        }
        Animator animator = c41918Jrj.A05;
        if (animator != null) {
            animator.cancel();
        }
        c41918Jrj.A0F = charSequence;
        c41918Jrj.A0B.setText(charSequence);
        int i = c41918Jrj.A01;
        if (i != 2) {
            c41918Jrj.A02 = 2;
        }
        C41918Jrj.A01(c41918Jrj, i, c41918Jrj.A02, C41918Jrj.A02(c41918Jrj.A0B, c41918Jrj, charSequence));
    }

    private void A0M(boolean z) {
        C41918Jrj c41918Jrj = this.A1F;
        if (c41918Jrj.A0H != z) {
            Animator animator = c41918Jrj.A05;
            if (animator != null) {
                animator.cancel();
            }
            if (z) {
                HZO hzo = new HZO(c41918Jrj.A06);
                c41918Jrj.A0B = hzo;
                hzo.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b5);
                c41918Jrj.A0B.setTextAlignment(5);
                c41918Jrj.A0B.setVisibility(4);
                c41918Jrj.A0B.setAccessibilityLiveRegion(1);
                int i = c41918Jrj.A04;
                c41918Jrj.A04 = i;
                TextView textView = c41918Jrj.A0B;
                if (textView != null) {
                    textView.setTextAppearance(i);
                }
                ColorStateList colorStateList = c41918Jrj.A08;
                c41918Jrj.A08 = colorStateList;
                TextView textView2 = c41918Jrj.A0B;
                if (textView2 != null && colorStateList != null) {
                    textView2.setTextColor(colorStateList);
                }
                c41918Jrj.A05(c41918Jrj.A0B, 1);
            } else {
                Animator animator2 = c41918Jrj.A05;
                if (animator2 != null) {
                    animator2.cancel();
                }
                int i2 = c41918Jrj.A01;
                if (i2 == 2) {
                    c41918Jrj.A02 = 0;
                }
                C41918Jrj.A01(c41918Jrj, i2, c41918Jrj.A02, C41918Jrj.A02(c41918Jrj.A0B, c41918Jrj, null));
                c41918Jrj.A06(c41918Jrj.A0B, 1);
                c41918Jrj.A0B = null;
                TextInputLayout textInputLayout = c41918Jrj.A0C;
                textInputLayout.A0P();
                textInputLayout.A0Q();
            }
            c41918Jrj.A0H = z;
        }
    }

    private boolean A0N() {
        return this.A0n && !TextUtils.isEmpty(this.A0b) && (this.A0Y instanceof C39317Imq);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0O() {
        boolean z;
        boolean z2;
        Drawable drawable;
        EditText editText;
        Drawable drawable2;
        Drawable drawable3;
        if (this.A0V == null) {
            return false;
        }
        if (this.A1D.getDrawable() != null || this.A0e != null) {
            z = this.A18.getMeasuredWidth() > 0;
        }
        boolean z3 = true;
        if (z) {
            int measuredWidth = this.A18.getMeasuredWidth() - this.A0V.getPaddingLeft();
            if (this.A10 == null || this.A0x != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.A10 = colorDrawable;
                this.A0x = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] compoundDrawablesRelative = this.A0V.getCompoundDrawablesRelative();
            Drawable drawable4 = compoundDrawablesRelative[0];
            Drawable drawable5 = this.A10;
            if (drawable4 != drawable5) {
                this.A0V.setCompoundDrawablesRelative(drawable5, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                z2 = true;
            }
            z2 = false;
        } else {
            if (this.A10 != null) {
                Drawable[] compoundDrawablesRelative2 = this.A0V.getCompoundDrawablesRelative();
                this.A0V.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.A10 = null;
                z2 = true;
            }
            z2 = false;
        }
        CheckableImageButton checkableImageButton = this.A1C;
        if ((checkableImageButton.getVisibility() == 0 || ((this.A0D != 0 && A0f()) || this.A0f != null)) && this.A17.getMeasuredWidth() > 0) {
            int measuredWidth2 = this.A1A.getMeasuredWidth() - this.A0V.getPaddingRight();
            if (checkableImageButton.getVisibility() == 0 || (this.A0D != 0 && A0f() && (checkableImageButton = this.A1B) != null)) {
                measuredWidth2 = measuredWidth2 + checkableImageButton.getMeasuredWidth() + AbstractC36435HSq.A0i(checkableImageButton).getMarginStart();
            }
            Drawable[] compoundDrawablesRelative3 = this.A0V.getCompoundDrawablesRelative();
            Drawable drawable6 = this.A0y;
            if (drawable6 != null) {
                if (this.A0u != measuredWidth2) {
                    this.A0u = measuredWidth2;
                    drawable6.setBounds(0, 0, measuredWidth2, 1);
                    editText = this.A0V;
                    drawable2 = compoundDrawablesRelative3[0];
                    drawable3 = compoundDrawablesRelative3[1];
                    drawable = this.A0y;
                }
                editText.setCompoundDrawablesRelative(drawable2, drawable3, drawable, compoundDrawablesRelative3[3]);
                return true;
            }
            ColorDrawable colorDrawable2 = new ColorDrawable();
            this.A0y = colorDrawable2;
            this.A0u = measuredWidth2;
            colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            Drawable drawable7 = compoundDrawablesRelative3[2];
            drawable = this.A0y;
            if (drawable7 != drawable) {
                this.A0z = drawable7;
                editText = this.A0V;
                drawable2 = compoundDrawablesRelative3[0];
                drawable3 = compoundDrawablesRelative3[1];
                editText.setCompoundDrawablesRelative(drawable2, drawable3, drawable, compoundDrawablesRelative3[3]);
                return true;
            }
        } else if (this.A0y != null) {
            Drawable[] compoundDrawablesRelative4 = this.A0V.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative4[2] == this.A0y) {
                this.A0V.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.A0z, compoundDrawablesRelative4[3]);
            } else {
                z3 = z2;
            }
            this.A0y = null;
            return z3;
        }
        return z2;
    }

    private void A0W(TextView textView, int i) {
        try {
            textView.setTextAppearance(i);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        textView.setTextAppearance(C01942._name_removed__res_0x7f1f037a);
        AbstractC36439HSu.A0z(getContext(), textView, C01872._name_removed__res_0x7f1800fa);
    }

    private void A0X(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.A1B;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void A0P() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.A0V;
        if (editText == null || this.A01 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        Drawable drawableMutate = background.mutate();
        C41918Jrj c41918Jrj = this.A1F;
        if (c41918Jrj.A07()) {
            textView = c41918Jrj.A0A;
            if (textView == null) {
                currentTextColor = -1;
            }
            drawableMutate.setColorFilter(AnonymousClass525.A00(PorterDuff.Mode.SRC_IN, currentTextColor));
        }
        if (!this.A0h || (textView = this.A0W) == null) {
            drawableMutate.clearColorFilter();
            this.A0V.refreshDrawableState();
            return;
        }
        currentTextColor = textView.getCurrentTextColor();
        drawableMutate.setColorFilter(AnonymousClass525.A00(PorterDuff.Mode.SRC_IN, currentTextColor));
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x018b A[PHI: r5
      0x018b: PHI (r5v1 android.content.res.ColorStateList) = (r5v0 android.content.res.ColorStateList), (r5v2 android.content.res.ColorStateList) binds: [B:243:0x0189, B:234:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x01ae A[PHI: r0
      0x01ae: PHI (r0v12 android.widget.TextView) = (r0v10 android.widget.TextView), (r0v14 android.widget.TextView) binds: [B:243:0x0189, B:236:0x017a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0Q() {
        int defaultColor;
        ColorStateList colorStateList;
        CheckableImageButton checkableImageButton;
        C125895wF c125895wF;
        int i;
        int i2;
        int i3;
        int i4;
        EditText editText;
        EditText editText2;
        if (this.A0Y == null || this.A01 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.A0V) != null && editText2.hasFocus());
        boolean z3 = isHovered() || ((editText = this.A0V) != null && editText.isHovered());
        if (isEnabled()) {
            C41918Jrj c41918Jrj = this.A1F;
            if (c41918Jrj.A07()) {
                colorStateList = this.A0S;
                if (colorStateList == null) {
                    TextView textView = c41918Jrj.A0A;
                    defaultColor = textView == null ? -1 : textView.getCurrentTextColor();
                } else {
                    defaultColor = colorStateList.getDefaultColor();
                    int colorForState = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
                    int colorForState2 = colorStateList.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
                    if (z2) {
                        this.A04 = colorForState2;
                    } else if (z3) {
                        this.A04 = colorForState;
                    }
                }
            } else if (!this.A0h || (textView = this.A0W) == null) {
                defaultColor = z2 ? this.A0E : z3 ? this.A0F : this.A0B;
            } else {
                colorStateList = this.A0S;
                if (colorStateList != null) {
                }
            }
            checkableImageButton = this.A1C;
            if (checkableImageButton.getDrawable() != null) {
                C41918Jrj c41918Jrj2 = this.A1F;
                if (c41918Jrj2.A0G && c41918Jrj2.A07()) {
                    z = true;
                }
            }
            A0J(this, z);
            A0D(this.A0O, checkableImageButton, this);
            A0D(this.A0R, this.A1D, this);
            CheckableImageButton checkableImageButton2 = this.A1B;
            A0D(this.A0N, checkableImageButton2, this);
            if (A02() instanceof C39325Imz) {
                C41918Jrj c41918Jrj3 = this.A1F;
                if (!c41918Jrj3.A07() || checkableImageButton2.getDrawable() == null) {
                    A03();
                } else {
                    Drawable drawableMutate = checkableImageButton2.getDrawable().mutate();
                    TextView textView2 = c41918Jrj3.A0A;
                    drawableMutate.setTint(textView2 != null ? textView2.getCurrentTextColor() : -1);
                    checkableImageButton2.setImageDrawable(drawableMutate);
                }
            }
            this.A07 = (z2 || !isEnabled()) ? this.A05 : this.A06;
            if (this.A01 == 2 && A0N() && !this.A0o && this.A03 != this.A07) {
                if (A0N()) {
                    C39317Imq.A00((C39317Imq) this.A0Y, 0.0f, 0.0f, 0.0f, 0.0f);
                }
                A05();
            }
            if (this.A01 == 1) {
                if (!isEnabled()) {
                    i4 = this.A0t;
                } else if (z3) {
                    i4 = !z2 ? this.A0w : this.A0v;
                } else if (!z2) {
                    i4 = this.A0s;
                }
                this.A00 = i4;
            }
            c125895wF = this.A0Y;
            if (c125895wF == null) {
                c125895wF.D4a(this.A0a);
                if (this.A01 == 2 && (i2 = this.A07) > -1 && (i3 = this.A04) != 0) {
                    C125895wF c125895wF2 = this.A0Y;
                    c125895wF2.A00.A04 = i2;
                    c125895wF2.invalidateSelf();
                    c125895wF2.A0B(ColorStateList.valueOf(i3));
                }
                int iA05 = this.A00;
                if (this.A01 == 1) {
                    Context context = getContext();
                    TypedValue typedValueA0g = AbstractC36435HSq.A0g();
                    iA05 = AbstractC43351vP.A05(this.A00, context.getTheme().resolveAttribute(com.facebook.orca.R.attr._name_removed__res_0x7f04024f, typedValueA0g, true) ? typedValueA0g.data : 0);
                }
                this.A00 = iA05;
                this.A0Y.A0A(ColorStateList.valueOf(iA05));
                if (this.A0D == 3) {
                    this.A0V.getBackground().invalidateSelf();
                }
                C125895wF c125895wF3 = this.A0Z;
                if (c125895wF3 != null) {
                    if (this.A07 > -1 && (i = this.A04) != 0) {
                        c125895wF3.A0A(ColorStateList.valueOf(i));
                    }
                    invalidate();
                }
                invalidate();
                return;
            }
            return;
        }
        defaultColor = this.A0C;
        this.A04 = defaultColor;
        checkableImageButton = this.A1C;
        if (checkableImageButton.getDrawable() != null) {
        }
        A0J(this, z);
        A0D(this.A0O, checkableImageButton, this);
        A0D(this.A0R, this.A1D, this);
        CheckableImageButton checkableImageButton22 = this.A1B;
        A0D(this.A0N, checkableImageButton22, this);
        if (A02() instanceof C39325Imz) {
        }
        this.A07 = (z2 || !isEnabled()) ? this.A05 : this.A06;
        if (this.A01 == 2) {
            if (A0N()) {
            }
            A05();
        }
        if (this.A01 == 1) {
        }
        c125895wF = this.A0Y;
        if (c125895wF == null) {
        }
    }

    public void A0R(int i) {
        if (this.A08 != i) {
            if (i <= 0) {
                i = -1;
            }
            this.A08 = i;
            if (!this.A0g || this.A0W == null) {
                return;
            }
            EditText editText = this.A0V;
            A0T(editText == null ? 0 : AbstractC36437HSs.A0J(editText));
        }
    }

    public void A0S(int i) {
        C42020Jtw c42020Jtw = this.A1E;
        Context context = c42020Jtw.A0V.getContext();
        C41964JsZ c41964JsZ = new C41964JsZ(context, i);
        ColorStateList colorStateList = c41964JsZ.A0A;
        if (colorStateList != null) {
            c42020Jtw.A0L = colorStateList;
        }
        float f = c41964JsZ.A00;
        if (f != 0.0f) {
            c42020Jtw.A06 = f;
        }
        ColorStateList colorStateList2 = c41964JsZ.A09;
        if (colorStateList2 != null) {
            c42020Jtw.A0K = colorStateList2;
        }
        c42020Jtw.A03 = c41964JsZ.A04;
        c42020Jtw.A04 = c41964JsZ.A05;
        c42020Jtw.A05 = c41964JsZ.A06;
        c42020Jtw.A02 = c41964JsZ.A03;
        C39316Imp c39316Imp = c42020Jtw.A0W;
        if (c39316Imp != null) {
            c39316Imp.A02 = true;
        }
        C42712KIk c42712KIk = new C42712KIk(c42020Jtw);
        C41964JsZ.A01(c41964JsZ);
        Typeface typeface = c41964JsZ.A01;
        C39316Imp c39316Imp2 = new C39316Imp();
        c39316Imp2.A00 = typeface;
        c39316Imp2.A01 = c42712KIk;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c42020Jtw.A0W = c39316Imp2;
        c41964JsZ.A03(context, c39316Imp2);
        C42020Jtw.A07(c42020Jtw);
        this.A0P = c42020Jtw.A0L;
        if (this.A0V != null) {
            A0K(this, false, false);
            A07();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0T(int i) {
        String str;
        String string;
        String str2;
        boolean z = this.A0h;
        int i2 = this.A08;
        if (i2 == -1) {
            this.A0W.setText(String.valueOf(i));
            this.A0W.setContentDescription(null);
            this.A0h = false;
        } else {
            boolean zA1W = AbstractC165627oS.A1W(i, i2);
            this.A0h = zA1W;
            Context context = getContext();
            TextView textView = this.A0W;
            int i3 = zA1W ? 2132019948 : 2132019947;
            Integer numValueOf = Integer.valueOf(i);
            textView.setContentDescription(context.getString(i3, AnonymousClass001.A1a(numValueOf, i2)));
            if (z != this.A0h) {
                A0H(this);
            }
            String str3 = C41852JqX.A07;
            C41852JqX c41852JqX = TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? C41852JqX.A04 : C41852JqX.A03;
            TextView textView2 = this.A0W;
            String string2 = context.getString(2132019949, AnonymousClass001.A1a(numValueOf, this.A08));
            InterfaceC90634Ku interfaceC90634Ku = c41852JqX.A01;
            if (string2 == null) {
                string = null;
            } else {
                int length = string2.length();
                boolean zBae = interfaceC90634Ku.Bae(string2, length);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if ((c41852JqX.A00 & 2) != 0) {
                    boolean zBae2 = (zBae ? AbstractC43861wL.A05 : AbstractC43861wL.A04).Bae(string2, length);
                    if (c41852JqX.A02) {
                        if (!zBae2 || C41852JqX.A00(string2) == -1) {
                            str2 = C41852JqX.A07;
                        }
                        spannableStringBuilder.append((CharSequence) str2);
                    } else {
                        str2 = (zBae2 || C41852JqX.A00(string2) == 1) ? C41852JqX.A06 : "";
                        spannableStringBuilder.append((CharSequence) str2);
                    }
                }
                if (zBae != c41852JqX.A02) {
                    spannableStringBuilder.append(zBae ? '\u202b' : '\u202a');
                    spannableStringBuilder.append((CharSequence) string2);
                    spannableStringBuilder.append('\u202c');
                } else {
                    spannableStringBuilder.append((CharSequence) string2);
                }
                boolean zBae3 = (zBae ? AbstractC43861wL.A05 : AbstractC43861wL.A04).Bae(string2, length);
                if (c41852JqX.A02) {
                    if (!zBae3 || C41852JqX.A01(string2) == -1) {
                        str = C41852JqX.A07;
                    }
                    spannableStringBuilder.append((CharSequence) str);
                    string = spannableStringBuilder.toString();
                } else {
                    str = (zBae3 || C41852JqX.A01(string2) == 1) ? C41852JqX.A06 : "";
                    spannableStringBuilder.append((CharSequence) str);
                    string = spannableStringBuilder.toString();
                }
            }
            textView2.setText(string);
        }
        if (this.A0V == null || z == this.A0h) {
            return;
        }
        A0K(this, false, false);
        A0Q();
        A0P();
    }

    public void A0U(ColorStateList colorStateList) {
        this.A0M = colorStateList;
        this.A0P = colorStateList;
        if (this.A0V != null) {
            A0K(this, false, false);
        }
    }

    public void A0V(Drawable drawable) {
        CheckableImageButton checkableImageButton = this.A1B;
        checkableImageButton.setImageDrawable(drawable);
        A0D(this.A0N, checkableImageButton, this);
    }

    public void A0Y(CharSequence charSequence) {
        C41918Jrj c41918Jrj = this.A1F;
        if (!c41918Jrj.A0G) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                A0e(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            c41918Jrj.A04();
            return;
        }
        Animator animator = c41918Jrj.A05;
        if (animator != null) {
            animator.cancel();
        }
        c41918Jrj.A0D = charSequence;
        c41918Jrj.A0A.setText(charSequence);
        int i = c41918Jrj.A01;
        if (i != 1) {
            c41918Jrj.A02 = 1;
        }
        C41918Jrj.A01(c41918Jrj, i, c41918Jrj.A02, C41918Jrj.A02(c41918Jrj.A0A, c41918Jrj, charSequence));
    }

    public void A0Z(CharSequence charSequence) {
        if (this.A0n) {
            if (!TextUtils.equals(charSequence, this.A0b)) {
                this.A0b = charSequence;
                C42020Jtw c42020Jtw = this.A1E;
                if (charSequence == null || !TextUtils.equals(c42020Jtw.A0X, charSequence)) {
                    c42020Jtw.A0X = charSequence;
                    c42020Jtw.A0Y = null;
                    C42020Jtw.A07(c42020Jtw);
                }
                if (!this.A0o) {
                    A05();
                }
            }
            sendAccessibilityEvent(EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        }
    }

    public void A0a(CharSequence charSequence) {
        if (!this.A0q || !TextUtils.isEmpty(charSequence)) {
            if (!this.A0q) {
                HZO hzo = new HZO(getContext());
                this.A0X = hzo;
                hzo.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b6);
                this.A0X.setAccessibilityLiveRegion(1);
                int i = this.A0I;
                this.A0I = i;
                TextView textView = this.A0X;
                if (textView != null) {
                    textView.setTextAppearance(i);
                }
                TextView textView2 = this.A0X;
                if (textView2 != null) {
                    this.A16.addView(textView2);
                    this.A0X.setVisibility(0);
                }
                this.A0q = true;
            }
            this.A0d = charSequence;
        } else if (this.A0q) {
            AbstractC93754aD.A17(this.A0X);
            this.A0X = null;
            this.A0q = false;
        }
        EditText editText = this.A0V;
        A0I(this, editText == null ? 0 : AbstractC36437HSs.A0J(editText));
    }

    public void A0b(boolean z) {
        if (this.A0g != z) {
            if (z) {
                HZO hzo = new HZO(getContext());
                this.A0W = hzo;
                hzo.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b3);
                this.A0W.setMaxLines(1);
                this.A1F.A05(this.A0W, 2);
                AbstractC36435HSq.A0i(this.A0W).setMarginStart(getResources().getDimensionPixelOffset(C01882._name_removed__res_0x7f19000e));
                A0H(this);
                if (this.A0W != null) {
                    EditText editText = this.A0V;
                    A0T(editText == null ? 0 : AbstractC36437HSs.A0J(editText));
                }
            } else {
                this.A1F.A06(this.A0W, 2);
                this.A0W = null;
            }
            this.A0g = z;
        }
    }

    public void A0c(boolean z) {
        CheckableImageButton checkableImageButton = this.A1B;
        if (checkableImageButton.A00 != z) {
            checkableImageButton.A00 = z;
            checkableImageButton.sendAccessibilityEvent(0);
        }
    }

    public void A0d(boolean z) {
        if (A0f() != z) {
            this.A1B.setVisibility(AbstractC165627oS.A01(z ? 1 : 0));
            A09();
            A0O();
        }
    }

    public void A0e(boolean z) {
        C41918Jrj c41918Jrj = this.A1F;
        if (c41918Jrj.A0G != z) {
            Animator animator = c41918Jrj.A05;
            if (animator != null) {
                animator.cancel();
            }
            if (z) {
                HZO hzo = new HZO(c41918Jrj.A06);
                c41918Jrj.A0A = hzo;
                hzo.setId(com.facebook.orca.R.id._name_removed__res_0x7f0b16b4);
                c41918Jrj.A0A.setTextAlignment(5);
                int i = c41918Jrj.A03;
                c41918Jrj.A03 = i;
                TextView textView = c41918Jrj.A0A;
                if (textView != null) {
                    c41918Jrj.A0C.A0W(textView, i);
                }
                ColorStateList colorStateList = c41918Jrj.A07;
                c41918Jrj.A07 = colorStateList;
                TextView textView2 = c41918Jrj.A0A;
                if (textView2 != null && colorStateList != null) {
                    textView2.setTextColor(colorStateList);
                }
                CharSequence charSequence = c41918Jrj.A0E;
                c41918Jrj.A0E = charSequence;
                TextView textView3 = c41918Jrj.A0A;
                if (textView3 != null) {
                    textView3.setContentDescription(charSequence);
                }
                c41918Jrj.A0A.setVisibility(4);
                c41918Jrj.A0A.setAccessibilityLiveRegion(1);
                c41918Jrj.A05(c41918Jrj.A0A, 0);
            } else {
                c41918Jrj.A04();
                c41918Jrj.A06(c41918Jrj.A0A, 0);
                c41918Jrj.A0A = null;
                TextInputLayout textInputLayout = c41918Jrj.A0C;
                textInputLayout.A0P();
                textInputLayout.A0Q();
            }
            c41918Jrj.A0G = z;
        }
    }

    public boolean A0f() {
        return this.A15.getVisibility() == 0 && this.A1B.getVisibility() == 0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) throws Resources.NotFoundException {
        boolean z;
        boolean z2;
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.A16;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        A07();
        EditText editText = (EditText) view;
        if (this.A0V != null) {
            throw AnonymousClass001.A0L("We already have an EditText, can only have one");
        }
        this.A0V = editText;
        int i2 = this.A0H;
        this.A0H = i2;
        if (editText != null && i2 != -1) {
            editText.setMinWidth(i2);
        }
        int i3 = this.A0G;
        this.A0G = i3;
        EditText editText2 = this.A0V;
        if (editText2 != null && i3 != -1) {
            editText2.setMaxWidth(i3);
        }
        A0G(this);
        C37399Hpr c37399Hpr = new C37399Hpr();
        c37399Hpr.A00 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        EditText editText3 = this.A0V;
        if (editText3 != null) {
            C0AH.A0B(editText3, c37399Hpr);
        }
        C42020Jtw c42020Jtw = this.A1E;
        Typeface typeface = this.A0V.getTypeface();
        C39316Imp c39316Imp = c42020Jtw.A0W;
        if (c39316Imp != null) {
            c39316Imp.A02 = true;
        }
        if (c42020Jtw.A0Q != typeface) {
            c42020Jtw.A0Q = typeface;
            z = true;
        } else {
            z = false;
        }
        if (c42020Jtw.A0R != typeface) {
            c42020Jtw.A0R = typeface;
            z2 = true;
        } else {
            z2 = false;
        }
        if (z || z2) {
            C42020Jtw.A07(c42020Jtw);
        }
        float textSize = this.A0V.getTextSize();
        if (c42020Jtw.A0D != textSize) {
            c42020Jtw.A0D = textSize;
            C42020Jtw.A07(c42020Jtw);
        }
        int gravity = this.A0V.getGravity();
        int i4 = (gravity & (-113)) | 48;
        if (c42020Jtw.A0G != i4) {
            c42020Jtw.A0G = i4;
            C42020Jtw.A07(c42020Jtw);
        }
        if (c42020Jtw.A0H != gravity) {
            c42020Jtw.A0H = gravity;
            C42020Jtw.A07(c42020Jtw);
        }
        C42131JyC.A00(this.A0V, this, 19);
        if (this.A0M == null) {
            this.A0M = this.A0V.getHintTextColors();
        }
        if (this.A0n) {
            if (TextUtils.isEmpty(this.A0b)) {
                CharSequence hint = this.A0V.getHint();
                this.A0c = hint;
                A0Z(hint);
                this.A0V.setHint((CharSequence) null);
            }
            this.A0p = true;
        }
        if (this.A0W != null) {
            A0T(AbstractC36437HSs.A0J(this.A0V));
        }
        A0P();
        this.A1F.A03();
        this.A18.bringToFront();
        this.A17.bringToFront();
        this.A15.bringToFront();
        this.A1C.bringToFront();
        Iterator it = this.A1G.iterator();
        while (it.hasNext()) {
            ((InterfaceC44366KvU) it.next()).C2N(this);
        }
        A08();
        A09();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        A0K(this, false, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.A0V;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.A0c != null) {
            boolean z = this.A0p;
            this.A0p = false;
            CharSequence hint = editText.getHint();
            this.A0V.setHint(this.A0c);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.A0V.setHint(hint);
                this.A0p = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.A16;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.A0V) {
                viewStructureNewChild.setHint(this.A0n ? this.A0b : null);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.A0r = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.A0r = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.A0n) {
            C42020Jtw c42020Jtw = this.A1E;
            int iSave = canvas.save();
            if (c42020Jtw.A0Y != null && c42020Jtw.A0b) {
                c42020Jtw.A0S.getLineLeft(0);
                c42020Jtw.A0T.setTextSize(c42020Jtw.A09);
                float f = c42020Jtw.A07;
                float f2 = c42020Jtw.A08;
                float f3 = c42020Jtw.A0F;
                if (f3 != 1.0f) {
                    canvas.scale(f3, f3, f, f2);
                }
                canvas.translate(f, f2);
                c42020Jtw.A0S.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        C125895wF c125895wF = this.A0Z;
        if (c125895wF != null) {
            Rect bounds = c125895wF.getBounds();
            bounds.top = bounds.bottom - this.A07;
            this.A0Z.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0050  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.A12) {
            return;
        }
        this.A12 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        C42020Jtw c42020Jtw = this.A1E;
        if (c42020Jtw != null) {
            c42020Jtw.A0e = drawableState;
            ColorStateList colorStateList2 = c42020Jtw.A0L;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = c42020Jtw.A0M) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                C42020Jtw.A07(c42020Jtw);
                z = true;
            }
        }
        if (this.A0V != null) {
            A0K(this, isLaidOut() && isEnabled(), false);
        }
        A0P();
        A0Q();
        if (z) {
            invalidate();
        }
        this.A12 = false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.A0V;
        return editText != null ? editText.getBaseline() + getPaddingTop() + A00() : super.getBaseline();
    }

    /* JADX WARN: Removed duplicated region for block: B:141:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01fc  */
    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        CharSequence charSequence;
        int paddingTop;
        int compoundPaddingRight;
        int i5;
        int i6;
        int i7;
        Rect rect;
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.A0V;
        if (editText == null) {
            return;
        }
        Rect rect2 = this.A1I;
        rect2.set(0, 0, editText.getWidth(), editText.getHeight());
        ThreadLocal threadLocal = AbstractC41555JjX.A00;
        Matrix matrixA0T = (Matrix) threadLocal.get();
        if (matrixA0T == null) {
            matrixA0T = AbstractC36435HSq.A0T();
            threadLocal.set(matrixA0T);
        } else {
            matrixA0T.reset();
        }
        AbstractC41555JjX.A00(matrixA0T, editText, this);
        ThreadLocal threadLocal2 = AbstractC41555JjX.A01;
        RectF rectFA0a = (RectF) threadLocal2.get();
        if (rectFA0a == null) {
            rectFA0a = AbstractC36435HSq.A0a();
            threadLocal2.set(rectFA0a);
        }
        rectFA0a.set(rect2);
        matrixA0T.mapRect(rectFA0a);
        rect2.set((int) (rectFA0a.left + 0.5f), (int) (rectFA0a.top + 0.5f), (int) (rectFA0a.right + 0.5f), (int) (rectFA0a.bottom + 0.5f));
        C125895wF c125895wF = this.A0Z;
        if (c125895wF != null) {
            int i8 = rect2.bottom;
            c125895wF.setBounds(rect2.left, i8 - this.A06, rect2.right, i8);
        }
        if (!this.A0n) {
            return;
        }
        C42020Jtw c42020Jtw = this.A1E;
        float textSize = this.A0V.getTextSize();
        if (c42020Jtw.A0D != textSize) {
            c42020Jtw.A0D = textSize;
            C42020Jtw.A07(c42020Jtw);
        }
        int gravity = this.A0V.getGravity();
        int i9 = (gravity & (-113)) | 48;
        if (c42020Jtw.A0G != i9) {
            c42020Jtw.A0G = i9;
            C42020Jtw.A07(c42020Jtw);
        }
        if (c42020Jtw.A0H != gravity) {
            c42020Jtw.A0H = gravity;
            C42020Jtw.A07(c42020Jtw);
        }
        if (this.A0V == null) {
            throw new IllegalStateException();
        }
        Rect rect3 = this.A14;
        boolean zA1P = AnonymousClass001.A1P(getLayoutDirection(), 1);
        rect3.bottom = rect2.bottom;
        int i10 = this.A01;
        if (i10 != 1) {
            int i11 = rect2.left;
            if (i10 == 2) {
                rect3.left = i11 + this.A0V.getPaddingLeft();
                rect3.top = rect2.top - A00();
                compoundPaddingRight = rect2.right - this.A0V.getPaddingRight();
                rect3.right = compoundPaddingRight;
                i5 = rect3.left;
                i6 = rect3.top;
                i7 = rect3.bottom;
                rect = c42020Jtw.A0N;
                if (rect.left == i5 || rect.top != i6 || rect.right != compoundPaddingRight || rect.bottom != i7) {
                    rect.set(i5, i6, compoundPaddingRight, i7);
                    c42020Jtw.A0a = true;
                    C42020Jtw.A06(c42020Jtw);
                }
                if (this.A0V != null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = c42020Jtw.A0U;
                textPaint.setTextSize(c42020Jtw.A0D);
                textPaint.setTypeface(c42020Jtw.A0R);
                textPaint.setLetterSpacing(0.0f);
                float f = -textPaint.ascent();
                rect3.left = rect2.left + this.A0V.getCompoundPaddingLeft();
                rect3.top = (this.A01 != 1 || this.A0V.getMinLines() > 1) ? rect2.top + this.A0V.getCompoundPaddingTop() : (int) (rect2.centerY() - (f / 2.0f));
                rect3.right = rect2.right - this.A0V.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.A01 != 1 || this.A0V.getMinLines() > 1) ? rect2.bottom - this.A0V.getCompoundPaddingBottom() : (int) (rect3.top + f);
                rect3.bottom = compoundPaddingBottom;
                int i12 = rect3.left;
                int i13 = rect3.top;
                int i14 = rect3.right;
                Rect rect4 = c42020Jtw.A0O;
                if (rect4.left != i12 || rect4.top != i13 || rect4.right != i14 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i12, i13, i14, compoundPaddingBottom);
                    c42020Jtw.A0a = true;
                    C42020Jtw.A06(c42020Jtw);
                }
                C42020Jtw.A07(c42020Jtw);
                if (!A0N() || this.A0o) {
                    return;
                }
                A05();
                return;
            }
            int compoundPaddingLeft = i11 + this.A0V.getCompoundPaddingLeft();
            charSequence = this.A0e;
            if (charSequence != null && !zA1P) {
                TextView textView = this.A19;
                compoundPaddingLeft = (compoundPaddingLeft - textView.getMeasuredWidth()) + textView.getPaddingLeft();
            }
            rect3.left = compoundPaddingLeft;
            paddingTop = getPaddingTop();
        } else {
            int compoundPaddingLeft2 = rect2.left + this.A0V.getCompoundPaddingLeft();
            charSequence = this.A0e;
            if (charSequence != null && !zA1P) {
                TextView textView2 = this.A19;
                compoundPaddingLeft2 = (compoundPaddingLeft2 - textView2.getMeasuredWidth()) + textView2.getPaddingLeft();
            }
            rect3.left = compoundPaddingLeft2;
            paddingTop = rect2.top + this.A02;
        }
        rect3.top = paddingTop;
        compoundPaddingRight = rect2.right - this.A0V.getCompoundPaddingRight();
        if (charSequence != null && zA1P) {
            TextView textView3 = this.A19;
            compoundPaddingRight += textView3.getMeasuredWidth() - textView3.getPaddingRight();
        }
        rect3.right = compoundPaddingRight;
        i5 = rect3.left;
        i6 = rect3.top;
        i7 = rect3.bottom;
        rect = c42020Jtw.A0N;
        if (rect.left == i5) {
            rect.set(i5, i6, compoundPaddingRight, i7);
            c42020Jtw.A0a = true;
            C42020Jtw.A06(c42020Jtw);
        }
        if (this.A0V != null) {
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        EditText editText;
        int iMax;
        super.onMeasure(i, i2);
        boolean z = false;
        if (this.A0V != null && this.A0V.getMeasuredHeight() < (iMax = Math.max(this.A17.getMeasuredHeight(), this.A18.getMeasuredHeight()))) {
            this.A0V.setMinimumHeight(iMax);
            z = true;
        }
        boolean zA0O = A0O();
        if (z || zA0O) {
            this.A0V.post(new RunnableC42983KTj(this));
        }
        if (this.A0X != null && (editText = this.A0V) != null) {
            this.A0X.setGravity(editText.getGravity());
            this.A0X.setPadding(this.A0V.getCompoundPaddingLeft(), this.A0V.getCompoundPaddingTop(), this.A0V.getCompoundPaddingRight(), this.A0V.getCompoundPaddingBottom());
        }
        A08();
        A09();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(((AbsSavedState) savedState).A00);
        A0Y(savedState.A00);
        if (savedState.A04) {
            this.A1B.post(new RunnableC42982KTi(this));
        }
        A0Z(savedState.A02);
        A0L(savedState.A01);
        A0a(savedState.A03);
        requestLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0026  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        C41918Jrj c41918Jrj = this.A1F;
        if (c41918Jrj.A07()) {
            savedState.A00 = c41918Jrj.A0G ? c41918Jrj.A0D : null;
        }
        if (this.A0D != 0) {
            z = this.A1B.isChecked();
        }
        savedState.A04 = z;
        savedState.A02 = this.A0n ? this.A0b : null;
        savedState.A01 = c41918Jrj.A0H ? c41918Jrj.A0F : null;
        savedState.A03 = this.A0q ? this.A0d : null;
        return savedState;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        A0F(this, z);
        super.setEnabled(z);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.facebook.orca.R.attr._name_removed__res_0x7f040d57);
    }
}
