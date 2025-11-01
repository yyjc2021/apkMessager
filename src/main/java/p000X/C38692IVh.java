package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

@Deprecated
/* renamed from: X.IVh */
/* loaded from: classes8.dex */
public final class C38692IVh extends AbstractC63432tz {
    public static final int A0c;
    public static final ColorStateList A0d;
    public static final ColorStateList A0e;
    public static final Typeface A0f;
    public static final Typeface A0g;
    public static final Layout.Alignment A0h;
    public static final Integer A0i;
    public static final int[] A0j;
    public static final int[] A0k;
    public static final Layout.Alignment[] A0l = (Layout.Alignment[]) AbstractC40561JJc.A00.toArray(new Layout.Alignment[0]);
    public static final TextUtils.TruncateAt[] A0m = (TextUtils.TruncateAt[]) AbstractC40561JJc.A01.toArray(new TextUtils.TruncateAt[0]);
    public static final int[][] A0n;
    public static final int[][] A0o;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A00;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A01;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public float A02;

    @Comparable(type = 0)
    @Prop(optional = true, resType = EnumC680238d.FLOAT)
    public float A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.INT)
    public int A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A0F;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextView.OnEditorActionListener A0N;
    public C89744Gn A0O;
    public C89744Gn A0P;
    public C52052Sj A0Q;
    public C52052Sj A0R;
    public C52052Sj A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0T;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0U;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Integer A0W;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0X;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    static {
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0f = typeface;
        int[][] iArr = {AbstractC36435HSq.A1a(0)};
        A0o = iArr;
        int[] iArr2 = {-16777216};
        A0k = iArr2;
        int[][] iArr3 = {AbstractC36435HSq.A1a(0)};
        A0n = iArr3;
        int[] iArr4 = {-3355444};
        A0j = iArr4;
        A0e = new ColorStateList(iArr, iArr2);
        A0d = new ColorStateList(iArr3, iArr4);
        A0c = typeface.getStyle();
        A0g = typeface;
        A0h = Layout.Alignment.ALIGN_NORMAL;
        A0i = C0RG.A00;
    }

    public C38692IVh() {
        super("EditText");
        this.A0Z = true;
        this.A04 = 8388627;
        this.A06 = 0;
        this.A0I = A0d;
        this.A07 = 0;
        this.A0X = Collections.emptyList();
        this.A08 = 131073;
        this.A09 = 0;
        this.A0A = Integer.MAX_VALUE;
        this.A0B = Integer.MAX_VALUE;
        this.A0C = Integer.MIN_VALUE;
        this.A0b = false;
        this.A0D = -1;
        this.A0E = -7829368;
        this.A03 = 1.0f;
        this.A0W = A0i;
        this.A0L = A0h;
        this.A0F = 0;
        this.A0J = A0e;
        this.A0G = -1;
        this.A0H = A0c;
        this.A0Y = Collections.emptyList();
        this.A0K = A0g;
    }

    public static C38391IJo A05(C41681s6 c41681s6, int i) {
        C38692IVh c38692IVh = new C38692IVh();
        C38391IJo c38391IJo = new C38391IJo(c38692IVh, c41681s6, 0, i);
        c38391IJo.A01 = c38692IVh;
        c38391IJo.A00 = c41681s6;
        return c38391IJo;
    }

    public static final void A06(ColorStateList colorStateList, ColorStateList colorStateList2, Typeface typeface, Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, EditText editText, TextView.OnEditorActionListener onEditorActionListener, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, List list, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2, boolean z3) {
        InputFilter[] inputFilterArr;
        float f5 = i9;
        int i15 = 0;
        if (i9 == -1) {
            f5 = 14.0f;
            i15 = 2;
        }
        editText.setTextSize(i15, f5);
        int i16 = z ? i13 & (-131073) : i13 | 131072;
        if (i16 != editText.getInputType()) {
            editText.setSingleLine(z);
            editText.setInputType(i16);
        }
        InputFilter.LengthFilter lengthFilter = new InputFilter.LengthFilter(i3);
        if (list == null) {
            inputFilterArr = new InputFilter[]{lengthFilter};
        } else {
            ArrayList arrayListA0v = AnonymousClass001.A0v(list);
            arrayListA0v.add(lengthFilter);
            inputFilterArr = (InputFilter[]) arrayListA0v.toArray(new InputFilter[0]);
        }
        editText.setFilters(inputFilterArr);
        if (!(charSequence instanceof String) || !C24750yX.areEqual(charSequence, AbstractC22356AkH.A0p(editText))) {
            editText.setText(charSequence);
        } else if (charSequence2 != null) {
            editText.setText(charSequence2);
        }
        CharSequence hint = editText.getHint();
        if (hint != charSequence3 && (hint == null || !hint.equals(charSequence3))) {
            editText.setHint(charSequence3);
        }
        editText.setEllipsize(truncateAt);
        editText.setMinLines(i);
        editText.setMaxLines(i2);
        editText.setShadowLayer(f, f2, f3, i4);
        editText.setLinkTextColor(i7);
        editText.setHighlightColor(i8);
        editText.setLineSpacing(0.0f, f4);
        editText.setTypeface(typeface, i10);
        editText.setGravity(i11);
        editText.setImeOptions(i14);
        editText.setOnEditorActionListener(onEditorActionListener);
        editText.setFocusable(z2);
        editText.setFocusableInTouchMode(z2);
        editText.setClickable(z2);
        editText.setLongClickable(z2);
        editText.setCursorVisible(z2);
        Editable text = editText.getText();
        int length = text != null ? text.length() : -1;
        if (i12 > -1 && i12 <= length) {
            editText.setSelection(i12);
        }
        if (i5 != 0 || colorStateList == null) {
            editText.setTextColor(i5);
        } else {
            editText.setTextColor(colorStateList);
        }
        if (i6 != 0 || colorStateList2 == null) {
            editText.setHintTextColor(i6);
        } else {
            editText.setHintTextColor(colorStateList2);
        }
        if (z3) {
            editText.requestFocus();
        }
        int i17 = AbstractC40541JIi.A00[alignment.ordinal()];
        int i18 = 2;
        if (i17 != 1) {
            i18 = 3;
            if (i17 != 2) {
                if (i17 == 3) {
                    editText.setTextAlignment(4);
                    return;
                }
                return;
            }
        }
        editText.setTextAlignment(i18);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C38720IWj();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -1050780906) {
            C41681s6 c41681s6 = c52052Sj.A00;
            AtomicReference atomicReference = ((C38720IWj) AbstractC165617oR.A0K(c41681s6)).A02;
            boolean zA1W = AbstractC93744aC.A1W(atomicReference);
            View view = (View) atomicReference.get();
            if (view != null) {
                view.clearFocus();
                AbstractC22361AkM.A07(c41681s6.A0C).hideSoftInputFromWindow(view.getWindowToken(), zA1W ? 1 : 0);
                return null;
            }
        } else if (i == 638451776) {
            C41681s6 c41681s62 = c52052Sj.A00;
            CharSequence charSequence = ((AnonymousClass815) obj).A00;
            AtomicReference atomicReference2 = ((C38720IWj) AbstractC165617oR.A0K(c41681s62)).A02;
            C24750yX.A0G(atomicReference2, 1);
            AbstractC42311tU.A00();
            if (c41681s62.A02 != null) {
                AbstractC22364AkP.A10(c41681s62, charSequence);
            }
            TextView textView = (TextView) atomicReference2.get();
            if (textView != null) {
                textView.setText(charSequence);
                return null;
            }
        } else if (i == 1670729240) {
            C41681s6 c41681s63 = c52052Sj.A00;
            AtomicReference atomicReference3 = ((C38720IWj) AbstractC165617oR.A0K(c41681s63)).A02;
            boolean zA1W2 = AbstractC93744aC.A1W(atomicReference3);
            View view2 = (View) atomicReference3.get();
            if (view2 != null && view2.requestFocus()) {
                AbstractC22361AkM.A07(c41681s63.A0C).showSoftInput(view2, zA1W2 ? 1 : 0);
            }
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        TextUtils.TruncateAt truncateAt = null;
        Float fA0Y = null;
        Integer numA0Z = null;
        Integer numA0Z2 = null;
        Boolean boolValueOf = null;
        String string = null;
        ColorStateList colorStateList = null;
        Integer numA0b = null;
        Integer numA0b2 = null;
        Integer numValueOf = null;
        Layout.Alignment alignment = null;
        Integer numA0Z3 = null;
        Float fA0Y2 = null;
        Float fA0Y3 = null;
        Float fA0Y4 = null;
        Integer numA0b3 = null;
        Integer numA0Z4 = null;
        Integer numA0Z5 = null;
        Integer numA0Z6 = null;
        C24750yX.A0G(c41681s6, 0);
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC179338bs.A02);
        C24750yX.A0C(typedArrayA03);
        int indexCount = typedArrayA03.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 9) {
                string = typedArrayA03.getString(index);
            } else if (index == 2) {
                colorStateList = typedArrayA03.getColorStateList(index);
            } else if (index == 0) {
                numValueOf = Integer.valueOf(typedArrayA03.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArrayA03.getInteger(index, 0);
                if (integer > 0) {
                    truncateAt = A0m[integer - 1];
                }
            } else if (index == 25) {
                switch (typedArrayA03.getInt(index, -1)) {
                    case 2:
                    case 5:
                        alignment = Layout.Alignment.ALIGN_NORMAL;
                        break;
                    case 3:
                    case 6:
                        alignment = Layout.Alignment.ALIGN_OPPOSITE;
                        break;
                    case 4:
                        alignment = Layout.Alignment.ALIGN_CENTER;
                        break;
                    default:
                        alignment = A0h;
                        break;
                }
            } else if (index == 11) {
                numA0Z = AbstractC36440HSv.A0Z(typedArrayA03, index, -1);
            } else if (index == 10) {
                numA0Z2 = AbstractC36440HSv.A0Z(typedArrayA03, index, -1);
            } else if (index == 14) {
                boolValueOf = Boolean.valueOf(typedArrayA03.getBoolean(index, false));
            } else if (index == 4) {
                numA0b = AbstractC36440HSv.A0b(typedArrayA03, index, 0);
            } else if (index == 3) {
                numA0b2 = AbstractC36440HSv.A0b(typedArrayA03, index, 0);
            } else if (index == 1) {
                numA0Z3 = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            } else if (index == 21) {
                fA0Y = AbstractC36440HSv.A0Y(typedArrayA03, index);
            } else if (index == 17) {
                fA0Y3 = AbstractC36440HSv.A0Y(typedArrayA03, index);
            } else if (index == 18) {
                fA0Y4 = AbstractC36440HSv.A0Y(typedArrayA03, index);
            } else if (index == 19) {
                fA0Y2 = AbstractC36440HSv.A0Y(typedArrayA03, index);
            } else if (index == 16) {
                numA0b3 = AbstractC36440HSv.A0b(typedArrayA03, index, 0);
            } else if (index == 6) {
                numA0Z4 = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            } else if (index == 22) {
                numA0Z5 = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            } else if (index == 23) {
                numA0Z6 = AbstractC36440HSv.A0Z(typedArrayA03, index, 0);
            }
        }
        typedArrayA03.recycle();
        if (truncateAt != null) {
            this.A0M = truncateAt;
        }
        if (fA0Y != null) {
            this.A03 = fA0Y.floatValue();
        }
        if (numA0Z != null) {
            this.A0C = numA0Z.intValue();
        }
        if (numA0Z2 != null) {
            this.A0B = numA0Z2.intValue();
        }
        if (boolValueOf != null) {
            this.A0a = boolValueOf.booleanValue();
        }
        if (string != null) {
            this.A0V = string;
        }
        if (colorStateList != null) {
            this.A0J = colorStateList;
        }
        if (numA0b != null) {
            this.A09 = numA0b.intValue();
        }
        if (numA0b2 != null) {
            this.A05 = numA0b2.intValue();
        }
        if (numValueOf != null) {
            this.A0G = numValueOf.intValue();
        }
        if (alignment != null) {
            this.A0L = alignment;
        }
        if (numA0Z3 != null) {
            this.A0H = numA0Z3.intValue();
        }
        if (fA0Y2 != null) {
            this.A02 = fA0Y2.floatValue();
        }
        if (fA0Y3 != null) {
            this.A00 = fA0Y3.floatValue();
        }
        if (fA0Y4 != null) {
            this.A01 = fA0Y4.floatValue();
        }
        if (numA0b3 != null) {
            this.A0E = numA0b3.intValue();
        }
        if (numA0Z4 != null) {
            this.A04 = numA0Z4.intValue();
        }
        if (numA0Z5 != null) {
            this.A08 = numA0Z5.intValue();
        }
        if (numA0Z6 != null) {
            this.A07 = numA0Z6.intValue();
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0R, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0Q, this, c44501xT);
        C52052Sj c52052Sj = this.A0S;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        C38720IWj c38720IWj = (C38720IWj) AbstractC165617oR.A0K(c41681s6);
        CharSequence charSequence = this.A0V;
        CharSequence charSequence2 = this.A0U;
        CharSequence charSequence3 = this.A0T;
        TextUtils.TruncateAt truncateAt = this.A0M;
        int i3 = this.A0C;
        int i4 = this.A0B;
        int i5 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i6 = this.A0E;
        boolean z = this.A0a;
        int i7 = this.A0F;
        ColorStateList colorStateList = this.A0J;
        int i8 = this.A06;
        ColorStateList colorStateList2 = this.A0I;
        int i9 = this.A09;
        int i10 = this.A05;
        int i11 = this.A0G;
        float f4 = this.A03;
        int i12 = this.A0H;
        Typeface typeface = this.A0K;
        Layout.Alignment alignment = this.A0L;
        int i13 = this.A04;
        boolean z2 = this.A0Z;
        int i14 = this.A0D;
        int i15 = this.A08;
        int i16 = this.A07;
        TextView.OnEditorActionListener onEditorActionListener = this.A0N;
        boolean z3 = this.A0b;
        List list = this.A0X;
        CharSequence charSequence4 = c38720IWj.A00;
        AbstractC22360AkL.A1N(c49852Hm, c44301x5);
        C24750yX.A0G(typeface, 28);
        C24750yX.A0G(alignment, 29);
        C37287HmZ c37287HmZ = new C37287HmZ(c41681s6.A0C);
        if (charSequence4 == null) {
            charSequence4 = charSequence;
        }
        A06(colorStateList, colorStateList2, typeface, alignment, truncateAt, c37287HmZ, onEditorActionListener, charSequence4, charSequence2, charSequence3, list, f, f2, f3, f4, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, z, z2, z3);
        Drawable drawable = c49852Hm.A00;
        if (drawable != null) {
            Rect rectA0Y = AbstractC36435HSq.A0Y();
            drawable.getPadding(rectA0Y);
            if (rectA0Y.left != 0 || rectA0Y.top != 0 || rectA0Y.right != 0 || rectA0Y.bottom != 0) {
                c37287HmZ.setPadding(0, 0, 0, 0);
                c37287HmZ.setBackground(null);
            }
        }
        AbstractC36439HSu.A1D(c37287HmZ, c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37288Hma c37288Hma = (C37288Hma) obj;
        Integer num = this.A0W;
        List list = this.A0Y;
        C24750yX.A0G(c37288Hma, 1);
        c37288Hma.A00 = c41681s6;
        C1GB c1gb = c41681s6.A02;
        c37288Hma.A02 = c1gb == null ? null : ((C38692IVh) c1gb).A0P;
        c37288Hma.A01 = c1gb == null ? null : ((C38692IVh) c1gb).A0O;
        c37288Hma.A04 = num;
        C42145JyQ c42145JyQ = c37288Hma.A03;
        c42145JyQ.A00 = list;
        c37288Hma.addTextChangedListener(c42145JyQ);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C38720IWj c38720IWj = (C38720IWj) AbstractC165617oR.A0K(c41681s6);
        EditText editText = (EditText) obj;
        CharSequence charSequence = this.A0V;
        CharSequence charSequence2 = this.A0U;
        CharSequence charSequence3 = this.A0T;
        TextUtils.TruncateAt truncateAt = this.A0M;
        int i = this.A0C;
        int i2 = this.A0B;
        int i3 = this.A0A;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i4 = this.A0E;
        boolean z = this.A0a;
        int i5 = this.A0F;
        ColorStateList colorStateList = this.A0J;
        int i6 = this.A06;
        ColorStateList colorStateList2 = this.A0I;
        int i7 = this.A09;
        int i8 = this.A05;
        int i9 = this.A0G;
        float f4 = this.A03;
        int i10 = this.A0H;
        Typeface typeface = this.A0K;
        Layout.Alignment alignment = this.A0L;
        int i11 = this.A04;
        boolean z2 = this.A0Z;
        int i12 = this.A0D;
        int i13 = this.A08;
        int i14 = this.A07;
        TextView.OnEditorActionListener onEditorActionListener = this.A0N;
        boolean z3 = this.A0b;
        List list = this.A0X;
        AtomicReference atomicReference = c38720IWj.A02;
        AtomicBoolean atomicBoolean = c38720IWj.A01;
        CharSequence charSequence4 = c38720IWj.A00;
        C24750yX.A0G(editText, 1);
        C24750yX.A0G(typeface, 25);
        C24750yX.A0G(alignment, 26);
        C24750yX.A0G(atomicReference, 38);
        C24750yX.A0G(atomicBoolean, 39);
        atomicReference.set(editText);
        if (charSequence4 == null) {
            charSequence4 = charSequence;
        }
        if (atomicBoolean.getAndSet(true)) {
            charSequence2 = null;
        }
        A06(colorStateList, colorStateList2, typeface, alignment, truncateAt, editText, onEditorActionListener, charSequence4, charSequence2, charSequence3, list, f, f2, f3, f4, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, z, z2, z3);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C37288Hma c37288Hma = (C37288Hma) obj;
        C24750yX.A0G(c37288Hma, 1);
        C42145JyQ c42145JyQ = c37288Hma.A03;
        c42145JyQ.A00 = null;
        c37288Hma.removeTextChangedListener(c42145JyQ);
        c37288Hma.A04 = A0i;
        c37288Hma.A00 = null;
        c37288Hma.A02 = null;
        c37288Hma.A01 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        AtomicReference atomicReference = ((C38720IWj) AbstractC165617oR.A0K(c41681s6)).A02;
        C24750yX.A0G(atomicReference, 2);
        atomicReference.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C38720IWj c38720IWj = (C38720IWj) abstractC64162vT;
        AtomicReference atomicReference = new AtomicReference();
        AtomicBoolean atomicBoolean = new AtomicBoolean();
        c38720IWj.A02 = atomicReference;
        c38720IWj.A01 = atomicBoolean;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38692IVh c38692IVh = (C38692IVh) c1gb;
                if (this.A0Z == c38692IVh.A0Z) {
                    TextView.OnEditorActionListener onEditorActionListener = this.A0N;
                    TextView.OnEditorActionListener onEditorActionListener2 = c38692IVh.A0N;
                    if (onEditorActionListener != null) {
                        if (onEditorActionListener.equals(onEditorActionListener2)) {
                        }
                    } else if (onEditorActionListener2 != null) {
                        return false;
                    }
                    TextUtils.TruncateAt truncateAt = this.A0M;
                    TextUtils.TruncateAt truncateAt2 = c38692IVh.A0M;
                    if (truncateAt != null) {
                        if (!truncateAt.equals(truncateAt2)) {
                            return false;
                        }
                    } else if (truncateAt2 != null) {
                        return false;
                    }
                    if (Float.compare(0.0f, 0.0f) == 0 && this.A04 == c38692IVh.A04 && this.A05 == c38692IVh.A05) {
                        CharSequence charSequence = this.A0T;
                        CharSequence charSequence2 = c38692IVh.A0T;
                        if (charSequence != null) {
                            if (!charSequence.equals(charSequence2)) {
                                return false;
                            }
                        } else if (charSequence2 != null) {
                            return false;
                        }
                        if (this.A06 == c38692IVh.A06) {
                            ColorStateList colorStateList = this.A0I;
                            ColorStateList colorStateList2 = c38692IVh.A0I;
                            if (colorStateList != null) {
                                if (!colorStateList.equals(colorStateList2)) {
                                    return false;
                                }
                            } else if (colorStateList2 != null) {
                                return false;
                            }
                            if (this.A07 == c38692IVh.A07) {
                                CharSequence charSequence3 = this.A0U;
                                CharSequence charSequence4 = c38692IVh.A0U;
                                if (charSequence3 != null) {
                                    if (!charSequence3.equals(charSequence4)) {
                                        return false;
                                    }
                                } else if (charSequence4 != null) {
                                    return false;
                                }
                                List list = this.A0X;
                                List list2 = c38692IVh.A0X;
                                if (list != null) {
                                    if (!list.equals(list2)) {
                                        return false;
                                    }
                                } else if (list2 != null) {
                                    return false;
                                }
                                if (this.A08 == c38692IVh.A08 && this.A0a == c38692IVh.A0a && this.A09 == c38692IVh.A09 && this.A0A == c38692IVh.A0A && this.A0B == c38692IVh.A0B && this.A0C == c38692IVh.A0C && this.A0b == c38692IVh.A0b && this.A0D == c38692IVh.A0D && this.A0E == c38692IVh.A0E && Float.compare(this.A00, c38692IVh.A00) == 0 && Float.compare(this.A01, c38692IVh.A01) == 0 && Float.compare(this.A02, c38692IVh.A02) == 0 && Float.compare(this.A03, c38692IVh.A03) == 0) {
                                    Integer num = this.A0W;
                                    Integer num2 = c38692IVh.A0W;
                                    if (num != null) {
                                        if (!num.equals(num2)) {
                                            return false;
                                        }
                                    } else if (num2 != null) {
                                        return false;
                                    }
                                    CharSequence charSequence5 = this.A0V;
                                    CharSequence charSequence6 = c38692IVh.A0V;
                                    if (charSequence5 != null) {
                                        if (!charSequence5.equals(charSequence6)) {
                                            return false;
                                        }
                                    } else if (charSequence6 != null) {
                                        return false;
                                    }
                                    Layout.Alignment alignment = this.A0L;
                                    Layout.Alignment alignment2 = c38692IVh.A0L;
                                    if (alignment != null) {
                                        if (!alignment.equals(alignment2)) {
                                            return false;
                                        }
                                    } else if (alignment2 != null) {
                                        return false;
                                    }
                                    if (this.A0F == c38692IVh.A0F) {
                                        ColorStateList colorStateList3 = this.A0J;
                                        ColorStateList colorStateList4 = c38692IVh.A0J;
                                        if (colorStateList3 != null) {
                                            if (!colorStateList3.equals(colorStateList4)) {
                                                return false;
                                            }
                                        } else if (colorStateList4 != null) {
                                            return false;
                                        }
                                        if (this.A0G == c38692IVh.A0G && this.A0H == c38692IVh.A0H) {
                                            List list3 = this.A0Y;
                                            List list4 = c38692IVh.A0Y;
                                            if (list3 != null) {
                                                if (!list3.equals(list4)) {
                                                    return false;
                                                }
                                            } else if (list4 != null) {
                                                return false;
                                            }
                                            Typeface typeface = this.A0K;
                                            Typeface typeface2 = c38692IVh.A0K;
                                            if (typeface != null) {
                                                if (!typeface.equals(typeface2)) {
                                                    return false;
                                                }
                                            } else if (typeface2 != null) {
                                                return false;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C1GB
    public boolean canMeasure() {
        return true;
    }

    @Override // p000X.C1GB
    public EnumC472725y getMountType() {
        return EnumC472725y.VIEW;
    }

    @Override // p000X.C1GB
    public boolean isPureRender() {
        return true;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        return super.makeShallowCopy();
    }

    @Override // p000X.C1GB
    public Object onCreateMountContent(Context context) {
        C37288Hma c37288Hma = new C37288Hma(context);
        c37288Hma.A03 = new C42145JyQ(c37288Hma);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37288Hma;
    }
}
