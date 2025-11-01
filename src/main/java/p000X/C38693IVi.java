package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.text.Layout;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.p116ui.search.SearchEditText;
import com.facebook.widget.text.BetterEditTextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.IVi */
/* loaded from: classes8.dex */
public final class C38693IVi extends AbstractC63432tz {
    public static final int A0Y;
    public static final Typeface A0Z;
    public static final Typeface A0a;
    public static final Layout.Alignment A0b;
    public static final Layout.Alignment[] A0c = Layout.Alignment.values();
    public static final TextUtils.TruncateAt[] A0d = TextUtils.TruncateAt.values();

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0G;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Drawable A0L;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Layout.Alignment A0M;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0N;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0O;
    public C89744Gn A0P;
    public C52052Sj A0Q;
    public C52052Sj A0R;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.BOOL)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    static {
        Typeface typeface = Typeface.DEFAULT;
        A0Z = typeface;
        A0Y = typeface.getStyle();
        A0a = typeface;
        A0b = Layout.Alignment.ALIGN_NORMAL;
    }

    public C38693IVi() {
        super("SearchEditText");
        this.A04 = 8388627;
        this.A06 = -3355444;
        this.A07 = 6;
        this.A08 = 1;
        this.A09 = 0;
        this.A0A = -16777216;
        this.A0B = Integer.MAX_VALUE;
        this.A0C = Integer.MIN_VALUE;
        this.A0X = true;
        this.A0D = -1;
        this.A0E = -7829368;
        this.A03 = 1.0f;
        this.A0M = A0b;
        this.A0F = -16777216;
        this.A0G = 13;
        this.A0H = A0Y;
        this.A0J = A0a;
    }

    public static C38390IJn A05(C41681s6 c41681s6) {
        C38693IVi c38693IVi = new C38693IVi();
        C38390IJn c38390IJn = new C38390IJn(c38693IVi, c41681s6, 0, 0);
        c38390IJn.A01 = c38693IVi;
        c38390IJn.A00 = c41681s6;
        return c38390IJn;
    }

    public static void A06(ColorStateList colorStateList, Typeface typeface, Drawable drawable, Drawable drawable2, Layout.Alignment alignment, TextUtils.TruncateAt truncateAt, C41681s6 c41681s6, C89744Gn c89744Gn, SearchEditText searchEditText, CharSequence charSequence, CharSequence charSequence2, float f, float f2, float f3, float f4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, boolean z, boolean z2, boolean z3, boolean z4) {
        searchEditText.setText(charSequence);
        searchEditText.setHint(charSequence2);
        searchEditText.setEllipsize(truncateAt);
        searchEditText.setMinLines(i);
        searchEditText.setMaxLines(i2);
        searchEditText.setShadowLayer(f, f2, f3, i3);
        searchEditText.setSingleLine(z);
        searchEditText.setLinkTextColor(i6);
        searchEditText.setHighlightColor(i7);
        searchEditText.setTextSize(i8);
        searchEditText.setLineSpacing(0.0f, f4);
        searchEditText.setTypeface(typeface, i9);
        searchEditText.setInputType(i11);
        searchEditText.setGravity(i10);
        searchEditText.setImeOptions(i12);
        searchEditText.setSingleLine();
        searchEditText.A04 = z4;
        if (i14 >= 0 && i14 <= charSequence.length()) {
            searchEditText.setSelection(i14);
        }
        searchEditText.setOnEditorActionListener(new C42275K1g(c89744Gn, searchEditText, i12));
        ArrayList arrayListA0v = AnonymousClass001.A0v(Arrays.asList(searchEditText.getFilters()));
        arrayListA0v.add(new InputFilter.LengthFilter(Integer.MAX_VALUE));
        searchEditText.setFilters((InputFilter[]) arrayListA0v.toArray(new InputFilter[arrayListA0v.size()]));
        if (drawable != null) {
            if (drawable.getConstantState() != null) {
                drawable = drawable.getConstantState().newDrawable().mutate();
            }
            drawable.setBounds(i13, 0, drawable.getIntrinsicWidth() + i13, drawable.getIntrinsicHeight());
        }
        Context context = c41681s6.A0C;
        if (AbstractC49292Ff.A00(context.getApplicationContext())) {
            searchEditText.setCompoundDrawables(null, null, drawable, null);
        } else {
            searchEditText.setCompoundDrawables(drawable, null, null, null);
        }
        searchEditText.setCompoundDrawablePadding(drawable != null ? i13 + 15 : 0);
        if (drawable2 != null) {
            if (drawable2.getConstantState() != null) {
                drawable2 = drawable2.getConstantState().newDrawable().mutate();
            }
            ((BetterEditTextView) searchEditText).A00 = drawable2;
        }
        if (z2) {
            searchEditText.requestFocus();
        }
        if (z3) {
            SearchEditText.A01(searchEditText, false);
        }
        Resources resources = context.getResources();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 12.0f, resources.getDisplayMetrics());
        searchEditText.setPadding(iApplyDimension, (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics()), iApplyDimension, iApplyDimension);
        if (colorStateList != null) {
            searchEditText.setTextColor(colorStateList);
        } else {
            searchEditText.setTextColor(i4);
        }
        searchEditText.setHintTextColor(i5);
        int i15 = AbstractC40540JIh.A00[alignment.ordinal()];
        int i16 = 3;
        if (i15 == 1) {
            searchEditText.setTextAlignment(2);
        } else if (i15 == 2) {
            searchEditText.setTextAlignment(i16);
        } else if (i15 == 3) {
            i16 = 4;
            searchEditText.setTextAlignment(i16);
        }
        searchEditText.setBackgroundColor(-1);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new IWM();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -1508228149) {
            C41681s6 c41681s6 = c52052Sj.A00;
            AtomicReference atomicReference = ((IWM) AbstractC165617oR.A0K(c41681s6)).A01;
            AbstractC42311tU.A00();
            C1GB c1gb = c41681s6.A02;
            C89744Gn c89744Gn = c1gb == null ? null : ((C38693IVi) c1gb).A0P;
            if (c89744Gn != null) {
                C26741Cio c26741Cio = new C26741Cio();
                c26741Cio.A00 = "";
                c89744Gn.A00(c26741Cio);
            }
            TextView textView = (TextView) atomicReference.get();
            if (textView != null) {
                textView.setText("");
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(""), "updateState:SearchEditText.updateStoredTextValue");
                    return null;
                }
            }
        } else if (i == 270236861) {
            C27095Com c27095Com = (C27095Com) obj;
            C41681s6 c41681s62 = c52052Sj.A00;
            String string = c27095Com.A00;
            boolean z = c27095Com.A01;
            SearchEditText searchEditText = (SearchEditText) ((IWM) AbstractC165617oR.A0K(c41681s62)).A01.get();
            if (searchEditText != null) {
                searchEditText.setText(string);
                if (string instanceof Spannable) {
                    string = string.toString();
                }
                if (c41681s62.A02 != null) {
                    c41681s62.A0S(AbstractC22360AkL.A0S(string), "updateState:SearchEditText.updateStoredTextValue");
                }
                if (!z) {
                    searchEditText.requestFocus();
                    searchEditText.A07();
                    return null;
                }
                SearchEditText.A01(searchEditText, false);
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
        ColorStateList colorStateListA00 = null;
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
        TypedArray typedArrayA03 = c41681s6.A03(0, AbstractC179338bs.A02);
        int indexCount = typedArrayA03.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayA03.getIndex(i);
            if (index == 9) {
                string = typedArrayA03.getString(index);
            } else if (index == 2) {
                colorStateListA00 = AbstractC125445vO.A00(c41681s6.A0C, typedArrayA03, index);
            } else if (index == 0) {
                numValueOf = Integer.valueOf(typedArrayA03.getDimensionPixelSize(index, 0));
            } else if (index == 5) {
                int integer = typedArrayA03.getInteger(index, 0);
                if (integer > 0) {
                    truncateAt = A0d[integer - 1];
                }
            } else if (index == 25) {
                alignment = A0c[typedArrayA03.getInteger(index, 0)];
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
                numA0Z5 = AbstractC36440HSv.A0Z(typedArrayA03, index, 1);
            }
        }
        typedArrayA03.recycle();
        if (truncateAt != null) {
            this.A0N = truncateAt;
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
            this.A0U = boolValueOf.booleanValue();
        }
        if (string != null) {
            this.A0T = string;
        }
        if (colorStateListA00 != null) {
            this.A0I = colorStateListA00;
        }
        if (numA0b != null) {
            this.A0A = numA0b.intValue();
        }
        if (numA0b2 != null) {
            this.A05 = numA0b2.intValue();
        }
        if (numValueOf != null) {
            this.A0G = numValueOf.intValue();
        }
        if (alignment != null) {
            this.A0M = alignment;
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
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0R, this, c44501xT);
        C52052Sj c52052Sj = this.A0Q;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) {
        IWM iwm = (IWM) AbstractC165617oR.A0K(c41681s6);
        CharSequence charSequence = this.A0T;
        CharSequence charSequence2 = this.A0S;
        TextUtils.TruncateAt truncateAt = this.A0N;
        int i3 = this.A0C;
        int i4 = this.A0B;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i5 = this.A0E;
        boolean z = this.A0U;
        int i6 = this.A0F;
        ColorStateList colorStateList = this.A0I;
        int i7 = this.A06;
        int i8 = this.A0A;
        int i9 = this.A05;
        int i10 = this.A0G;
        float f4 = this.A03;
        int i11 = this.A0H;
        Typeface typeface = this.A0J;
        Layout.Alignment alignment = this.A0M;
        int i12 = this.A04;
        Drawable drawable = this.A0L;
        Drawable drawable2 = this.A0K;
        int i13 = this.A08;
        boolean z2 = this.A0V;
        boolean z3 = this.A0W;
        int i14 = this.A07;
        C89744Gn c89744Gn = this.A0O;
        int i15 = this.A09;
        int i16 = this.A0D;
        boolean z4 = this.A0X;
        CharSequence charSequence3 = iwm.A00;
        SearchEditText searchEditText = new SearchEditText(c41681s6.A0C);
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = charSequence3;
        }
        A06(colorStateList, typeface, drawable, drawable2, alignment, truncateAt, c41681s6, c89744Gn, searchEditText, charSequence, charSequence2, f, f2, f3, f4, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, z, z2, z3, z4);
        AbstractC36439HSu.A1D(searchEditText, c44301x5, i, i2);
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        BetterEditTextView betterEditTextView = (BetterEditTextView) obj;
        int i = this.A0F;
        Drawable drawable = this.A0K;
        betterEditTextView.setTextColor(i);
        if (drawable != null) {
            betterEditTextView.A00 = drawable;
        }
        if (!AbstractC49292Ff.A00(c41681s6.A0C.getApplicationContext())) {
            betterEditTextView.A05(null);
        }
        C42686KHe c42686KHe = new C42686KHe(c41681s6);
        if (betterEditTextView.A04 == null) {
            C42144JyP c42144JyP = new C42144JyP(betterEditTextView);
            betterEditTextView.A04 = c42144JyP;
            betterEditTextView.addTextChangedListener(c42144JyP);
            betterEditTextView.A09 = false;
        }
        betterEditTextView.A05 = c42686KHe;
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        IWM iwm = (IWM) AbstractC165617oR.A0K(c41681s6);
        SearchEditText searchEditText = (SearchEditText) obj;
        CharSequence charSequence = this.A0T;
        CharSequence charSequence2 = this.A0S;
        TextUtils.TruncateAt truncateAt = this.A0N;
        int i = this.A0C;
        int i2 = this.A0B;
        float f = this.A02;
        float f2 = this.A00;
        float f3 = this.A01;
        int i3 = this.A0E;
        boolean z = this.A0U;
        int i4 = this.A0F;
        ColorStateList colorStateList = this.A0I;
        int i5 = this.A06;
        int i6 = this.A0A;
        int i7 = this.A05;
        int i8 = this.A0G;
        float f4 = this.A03;
        int i9 = this.A0H;
        Typeface typeface = this.A0J;
        Layout.Alignment alignment = this.A0M;
        int i10 = this.A04;
        Drawable drawable = this.A0L;
        Drawable drawable2 = this.A0K;
        int i11 = this.A08;
        boolean z2 = this.A0V;
        boolean z3 = this.A0W;
        int i12 = this.A07;
        C89744Gn c89744Gn = this.A0O;
        int i13 = this.A09;
        int i14 = this.A0D;
        boolean z4 = this.A0X;
        AtomicReference atomicReference = iwm.A01;
        CharSequence charSequence3 = iwm.A00;
        atomicReference.set(searchEditText);
        if (charSequence == null || charSequence.length() == 0) {
            charSequence = charSequence3;
        }
        A06(colorStateList, typeface, drawable, drawable2, alignment, truncateAt, c41681s6, c89744Gn, searchEditText, charSequence, charSequence2, f, f2, f3, f4, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, z, z2, z3, z4);
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        BetterEditTextView betterEditTextView = (BetterEditTextView) obj;
        C42144JyP c42144JyP = betterEditTextView.A04;
        if (c42144JyP != null) {
            betterEditTextView.removeTextChangedListener(c42144JyP);
            betterEditTextView.A04 = null;
        }
        betterEditTextView.A05 = null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        ((IWM) AbstractC165617oR.A0K(c41681s6)).A01.set(null);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        IWM iwm = (IWM) abstractC64162vT;
        AtomicReference atomicReference = new AtomicReference();
        iwm.A00 = "";
        iwm.A01 = atomicReference;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C38693IVi c38693IVi = (C38693IVi) c1gb;
                Drawable drawable = this.A0K;
                Drawable drawable2 = c38693IVi.A0K;
                if (drawable != null) {
                    if (drawable.equals(drawable2)) {
                    }
                } else if (drawable2 != null) {
                    return false;
                }
                C89744Gn c89744Gn = this.A0O;
                C89744Gn c89744Gn2 = c38693IVi.A0O;
                if (c89744Gn != null) {
                    if (!c89744Gn.isEquivalentTo(c89744Gn2)) {
                        return false;
                    }
                } else if (c89744Gn2 != null) {
                    return false;
                }
                TextUtils.TruncateAt truncateAt = this.A0N;
                TextUtils.TruncateAt truncateAt2 = c38693IVi.A0N;
                if (truncateAt != null) {
                    if (!truncateAt.equals(truncateAt2)) {
                        return false;
                    }
                } else if (truncateAt2 != null) {
                    return false;
                }
                if (Float.compare(0.0f, 0.0f) == 0 && this.A04 == c38693IVi.A04 && this.A05 == c38693IVi.A05) {
                    CharSequence charSequence = this.A0S;
                    CharSequence charSequence2 = c38693IVi.A0S;
                    if (charSequence != null) {
                        if (!charSequence.equals(charSequence2)) {
                            return false;
                        }
                    } else if (charSequence2 != null) {
                        return false;
                    }
                    if (this.A06 == c38693IVi.A06 && this.A07 == c38693IVi.A07 && this.A08 == c38693IVi.A08 && this.A0U == c38693IVi.A0U) {
                        Drawable drawable3 = this.A0L;
                        Drawable drawable4 = c38693IVi.A0L;
                        if (drawable3 != null) {
                            if (!drawable3.equals(drawable4)) {
                                return false;
                            }
                        } else if (drawable4 != null) {
                            return false;
                        }
                        if (this.A09 == c38693IVi.A09 && this.A0A == c38693IVi.A0A && this.A0B == c38693IVi.A0B && this.A0C == c38693IVi.A0C && this.A0V == c38693IVi.A0V && this.A0W == c38693IVi.A0W && this.A0X == c38693IVi.A0X && this.A0D == c38693IVi.A0D && this.A0E == c38693IVi.A0E && Float.compare(this.A00, c38693IVi.A00) == 0 && Float.compare(this.A01, c38693IVi.A01) == 0 && Float.compare(this.A02, c38693IVi.A02) == 0 && Float.compare(this.A03, c38693IVi.A03) == 0) {
                            CharSequence charSequence3 = this.A0T;
                            CharSequence charSequence4 = c38693IVi.A0T;
                            if (charSequence3 != null) {
                                if (!charSequence3.equals(charSequence4)) {
                                    return false;
                                }
                            } else if (charSequence4 != null) {
                                return false;
                            }
                            Layout.Alignment alignment = this.A0M;
                            Layout.Alignment alignment2 = c38693IVi.A0M;
                            if (alignment != null) {
                                if (!alignment.equals(alignment2)) {
                                    return false;
                                }
                            } else if (alignment2 != null) {
                                return false;
                            }
                            if (this.A0F == c38693IVi.A0F) {
                                ColorStateList colorStateList = this.A0I;
                                ColorStateList colorStateList2 = c38693IVi.A0I;
                                if (colorStateList != null) {
                                    if (!colorStateList.equals(colorStateList2)) {
                                        return false;
                                    }
                                } else if (colorStateList2 != null) {
                                    return false;
                                }
                                if (this.A0G == c38693IVi.A0G && this.A0H == c38693IVi.A0H) {
                                    Typeface typeface = this.A0J;
                                    Typeface typeface2 = c38693IVi.A0J;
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
    public boolean implementsShouldUpdate() {
        return true;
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
        return new SearchEditText(context);
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C38693IVi c38693IVi = (C38693IVi) c1gb;
        C38693IVi c38693IVi2 = (C38693IVi) c1gb2;
        Object obj = c38693IVi == null ? null : c38693IVi.A0S;
        CharSequence charSequence = c38693IVi2 == null ? null : c38693IVi2.A0S;
        CharSequence charSequence2 = c38693IVi == null ? null : c38693IVi.A0T;
        CharSequence charSequence3 = c38693IVi2 != null ? c38693IVi2.A0T : null;
        return ((charSequence == obj || (charSequence != null && charSequence.equals(obj))) && (charSequence3 == charSequence2 || (charSequence3 != null && charSequence3.equals(charSequence2)))) ? false : true;
    }
}
