package p000X;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.ArrowKeyMovementMethod;
import android.text.method.KeyListener;
import android.text.method.MovementMethod;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import dalvik.annotation.optimization.NeverInline;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7vH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169047vH extends AbstractC63432tz {
    public static final ColorStateList A0o;
    public static final ColorStateList A0p;
    public static final Rect A0q;
    public static final Typeface A0r;
    public static final Drawable A0s;
    public static final Drawable A0t;
    public static final MovementMethod A0u;
    public static final CharSequence A0v;
    public static final CharSequence A0w;
    public static final InputFilter[] A0x;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A02;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A03;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A04;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A05;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A06;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A07;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public TextUtils.TruncateAt A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MovementMethod A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0I;
    public C89744Gn A0J;
    public C89744Gn A0K;
    public C89744Gn A0L;
    public C89744Gn A0M;
    public C89744Gn A0N;
    public C89744Gn A0O;
    public C52052Sj A0P;
    public C52052Sj A0Q;
    public C52052Sj A0R;
    public C52052Sj A0S;
    public C52052Sj A0T;
    public C52052Sj A0U;
    public C52052Sj A0V;
    public C52052Sj A0W;
    public C52052Sj A0X;
    public C52052Sj A0Y;
    public C52052Sj A0Z;
    public C52052Sj A0a;
    public C52052Sj A0b;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0c;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0d;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0e;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0f;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0g;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0h;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0i;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0j;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0k;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0l;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0m;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0n;

    static {
        ColorDrawable colorDrawable = new ColorDrawable(0);
        A0s = colorDrawable;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-16777216);
        C24750yX.A0C(colorStateListValueOf);
        A0p = colorStateListValueOf;
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(-3355444);
        C24750yX.A0C(colorStateListValueOf2);
        A0o = colorStateListValueOf2;
        A0v = "";
        A0w = "";
        A0t = colorDrawable;
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0r = typeface;
        MovementMethod arrowKeyMovementMethod = ArrowKeyMovementMethod.getInstance();
        C24750yX.A0C(arrowKeyMovementMethod);
        A0u = arrowKeyMovementMethod;
        A0q = new Rect();
        A0x = new InputFilter[0];
    }

    public C169047vH() {
        super("TextInputComponent");
        this.A00 = -1;
        this.A0i = true;
        this.A0j = false;
        this.A0k = true;
        this.A01 = 8388627;
        this.A0c = "";
        this.A0B = A0o;
        this.A02 = 0;
        this.A03 = 0;
        this.A0d = "";
        this.A0E = A0t;
        this.A0g = Collections.emptyList();
        this.A04 = 1;
        this.A05 = Integer.MAX_VALUE;
        this.A06 = 1;
        this.A0G = A0u;
        this.A0l = false;
        this.A07 = 0;
        this.A08 = -7829368;
        this.A0m = false;
        this.A09 = 1;
        this.A0C = A0p;
        this.A0A = -1;
        this.A0h = Collections.emptyList();
        this.A0D = A0r;
    }

    public static final Drawable A05(Drawable drawable, C41681s6 c41681s6) {
        if (drawable != A0s) {
            return drawable;
        }
        TypedArray typedArrayObtainStyledAttributes = c41681s6.A0C.obtainStyledAttributes(null, new int[]{R.attr.background}, R.attr.editTextStyle, 0);
        C24750yX.A0C(typedArrayObtainStyledAttributes);
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        return drawable2;
    }

    @NeverInline
    public static C169107vN A06(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        return (C169107vN) anonymousClass260A0I.A00();
    }

    @NeverInline
    public static AtomicReference A07(C41681s6 c41681s6) {
        AtomicReference atomicReference = A06(c41681s6).A01;
        C24750yX.A0G(atomicReference, 1);
        return atomicReference;
    }

    public static final void A08(ColorStateList colorStateList, ColorStateList colorStateList2, Typeface typeface, Drawable drawable, TextUtils.TruncateAt truncateAt, MovementMethod movementMethod, EditText editText, CharSequence charSequence, CharSequence charSequence2, Integer num, String str, List list, String[] strArr, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, boolean z3, boolean z4) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        int i12;
        C24750yX.A0G(editText, 0);
        if (i2 == -1) {
            editText.setTextSize(2, 14.0f);
        } else {
            editText.setTextSize(0, i2);
        }
        if (z3) {
            i12 = i5 | 131073;
            editText.setMinLines(i8);
            editText.setMaxLines(i9);
        } else {
            i12 = i5 & (-131073);
            editText.setLines(1);
        }
        if (!z) {
            i12 = 0;
        }
        if (i6 != 0) {
            editText.setRawInputType(i6);
        } else if (i12 != editText.getInputType()) {
            editText.setInputType(i12);
        }
        editText.setFilters(list != null ? (InputFilter[]) list.toArray(new InputFilter[0]) : A0x);
        editText.setHint(charSequence);
        editText.setBackground(drawable);
        if (drawable == null || !drawable.getPadding(A0q)) {
            editText.setPadding(0, 0, 0, 0);
        }
        editText.setShadowLayer(0.0f, 0.0f, 0.0f, i);
        editText.setTypeface(typeface, 0);
        editText.setGravity(i4);
        editText.setImeOptions(i7);
        if (str != null) {
            editText.setPrivateImeOptions(str);
        }
        editText.setFocusable(z);
        editText.setFocusableInTouchMode(z);
        editText.setLongClickable(z);
        editText.setCursorVisible(z2);
        editText.setTextColor(colorStateList);
        editText.setHintTextColor(colorStateList2);
        if (num != null) {
            editText.setHighlightColor(num.intValue());
        }
        editText.setMovementMethod(movementMethod);
        editText.setError(null, null);
        if (i10 != -1) {
            if (Build.VERSION.SDK_INT >= 29) {
                editText.setTextCursorDrawable(i10);
            } else {
                try {
                    Field declaredField = TextView.class.getDeclaredField("mCursorDrawableRes");
                    declaredField.setAccessible(true);
                    declaredField.set(editText, Integer.valueOf(i10));
                } catch (Exception unused) {
                }
            }
        }
        editText.setEllipsize(truncateAt);
        editText.setTextAlignment(i3);
        if (charSequence2 != null && !C0FU.A00(editText.getText().toString(), charSequence2.toString())) {
            editText.setText(charSequence2);
            if (!z4) {
                editText.setSelection(editText.getText().toString().length());
            }
        }
        editText.setImportantForAutofill(i11);
        editText.setAutofillHints(strArr != null ? (String[]) Arrays.copyOf(strArr, strArr.length) : new String[]{null});
    }

    public static final void A09(ActionMode.Callback callback, ActionMode.Callback callback2, C41681s6 c41681s6, C89744Gn c89744Gn, C89744Gn c89744Gn2, C89744Gn c89744Gn3, C89744Gn c89744Gn4, C89744Gn c89744Gn5, C89744Gn c89744Gn6, C7yJ c7yJ, List list) {
        C24750yX.A0G(c7yJ, 1);
        if (list != null) {
            List listA0j = AbstractC12100Xa.A0j(list);
            if (!listA0j.isEmpty()) {
                TextWatcher textWatcher = (TextWatcher) (listA0j.size() == 1 ? listA0j.get(0) : new C42143JyO(listA0j));
                c7yJ.A01 = textWatcher;
                c7yJ.addTextChangedListener(textWatcher);
            }
        }
        c7yJ.setCustomSelectionActionModeCallback(callback);
        c7yJ.setCustomInsertionActionModeCallback(callback2);
        c7yJ.A03 = c41681s6;
        c7yJ.A08 = c89744Gn;
        c7yJ.A07 = c89744Gn2;
        c7yJ.A06 = c89744Gn3;
        c7yJ.A04 = c89744Gn4;
        c7yJ.A05 = c89744Gn5;
        c7yJ.A09 = c89744Gn6;
    }

    public static final void A0A(C41681s6 c41681s6, C187058r7 c187058r7) {
        C24750yX.A0G(c41681s6, 0);
        TypedArray typedArrayA03 = c41681s6.A03(0, new int[]{R.attr.textColorHighlight});
        C24750yX.A0C(typedArrayA03);
        try {
            c187058r7.A00 = Integer.valueOf(typedArrayA03.getColor(0, 0));
        } finally {
            typedArrayA03.recycle();
        }
    }

    public static final void A0B(C41681s6 c41681s6, C7yJ c7yJ, @Prop(optional = true) KeyListener keyListener, AtomicReference atomicReference) {
        C24750yX.A0G(c7yJ, 1);
        C24750yX.A0G(atomicReference, 3);
        c7yJ.setMovementMethod(null);
        c7yJ.A0A = null;
        if (c7yJ.A02 != null) {
            c7yJ.getViewTreeObserver().removeOnWindowFocusChangeListener(c7yJ.A02);
            c7yJ.A02 = null;
        }
        c7yJ.setPrivateImeOptions(null);
        c7yJ.setFilters(A0x);
        atomicReference.set(null);
    }

    public static final void A0D(C7yJ c7yJ) {
        C24750yX.A0G(c7yJ, 1);
        TextWatcher textWatcher = c7yJ.A01;
        if (textWatcher != null) {
            c7yJ.removeTextChangedListener(textWatcher);
            c7yJ.A01 = null;
        }
        c7yJ.A03 = null;
        c7yJ.A08 = null;
        c7yJ.A07 = null;
        c7yJ.A06 = null;
        c7yJ.A04 = null;
        c7yJ.A05 = null;
        c7yJ.setCustomSelectionActionModeCallback(null);
        c7yJ.setCustomInsertionActionModeCallback(null);
        c7yJ.A09 = null;
    }

    public static final void A0E(AtomicReference atomicReference) {
        InputMethodManager inputMethodManager;
        C24750yX.A0G(atomicReference, 1);
        C7yJ c7yJ = (C7yJ) atomicReference.get();
        if (c7yJ != null) {
            c7yJ.clearFocus();
            Object systemService = c7yJ.getContext().getSystemService("input_method");
            if (!(systemService instanceof InputMethodManager) || (inputMethodManager = (InputMethodManager) systemService) == null) {
                return;
            }
            inputMethodManager.hideSoftInputFromWindow(c7yJ.getWindowToken(), 0);
            c7yJ.A0C = false;
        }
    }

    public static final void A0F(AtomicReference atomicReference) {
        InputMethodManager inputMethodManager;
        C24750yX.A0G(atomicReference, 1);
        C7yJ c7yJ = (C7yJ) atomicReference.get();
        if (c7yJ == null || !c7yJ.requestFocus()) {
            return;
        }
        Object systemService = c7yJ.getContext().getSystemService("input_method");
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            if (c7yJ.hasWindowFocus()) {
                C7yJ.A00(inputMethodManager, c7yJ);
            } else {
                c7yJ.A02 = new A8I(inputMethodManager, c7yJ, 1);
                c7yJ.getViewTreeObserver().addOnWindowFocusChangeListener(c7yJ.A02);
            }
        }
        try {
            c7yJ.performAccessibilityAction(64, null);
        } catch (NullPointerException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A0G(@Prop(optional = true, resType = EnumC680238d.STRING) C2QM c2qm, @Prop(optional = true, resType = EnumC680238d.STRING) C2QM c2qm2, @Prop(optional = true, resType = EnumC680238d.DRAWABLE) C2QM c2qm3, @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET) C2QM c2qm4, @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET) C2QM c2qm5, @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET) C2QM c2qm6, @Prop(optional = true, resType = EnumC680238d.COLOR) C2QM c2qm7, @Prop(optional = true) C2QM c2qm8, @Prop(optional = true) C2QM c2qm9, @Prop(optional = true, resType = EnumC680238d.COLOR) C2QM c2qm10, @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT) C2QM c2qm11, @Prop(optional = true) C2QM c2qm12, @Prop(optional = true) C2QM c2qm13, @Prop(optional = true) C2QM c2qm14, @Prop(optional = true) C2QM c2qm15, @Prop(optional = true) C2QM c2qm16, @Prop(optional = true) C2QM c2qm17, @Prop(optional = true) C2QM c2qm18, @Prop(optional = true) C2QM c2qm19, @Prop(optional = true) C2QM c2qm20, @Prop(optional = true) C2QM c2qm21, @Prop(optional = true, varArg = "inputFilter") C2QM c2qm22, @Prop(optional = true) C2QM c2qm23, @Prop(optional = true) C2QM c2qm24, @Prop(optional = true) C2QM c2qm25, @Prop(optional = true) C2QM c2qm26, @Prop(optional = true) C2QM c2qm27, @Prop(optional = true) C2QM c2qm28, @Prop(optional = true, resType = EnumC680238d.STRING) C2QM c2qm29, @Prop(optional = true) C2QM c2qm30, @Prop(optional = true) C2QM c2qm31, C2QM c2qm32, C2QM c2qm33, C2QM c2qm34) {
        Drawable drawable;
        if (C0FU.A00(c2qm32.A01, c2qm32.A00) && C0FU.A00(c2qm.A01, c2qm.A00) && C0FU.A00(c2qm2.A01, c2qm2.A00) && C0FU.A00(c2qm4.A01, c2qm4.A00) && C0FU.A00(c2qm5.A01, c2qm5.A00) && C0FU.A00(c2qm6.A01, c2qm6.A00) && C0FU.A00(c2qm7.A01, c2qm7.A00) && C0FU.A00(c2qm8.A01, c2qm8.A00) && C0FU.A00(c2qm9.A01, c2qm9.A00) && C0FU.A00(c2qm10.A01, c2qm10.A00) && C0FU.A00(c2qm11.A01, c2qm11.A00) && C0FU.A00(c2qm12.A01, c2qm12.A00) && C0FU.A00(c2qm13.A01, c2qm13.A00) && C0FU.A00(c2qm14.A01, c2qm14.A00) && C0FU.A00(c2qm15.A01, c2qm15.A00) && C0FU.A00(c2qm16.A01, c2qm16.A00) && C0FU.A00(c2qm17.A01, c2qm17.A00) && C0FU.A00(c2qm18.A01, c2qm18.A00) && C0FU.A00(c2qm19.A01, c2qm19.A00) && C0FU.A00(c2qm30.A01, c2qm30.A00) && C0FU.A00(c2qm31.A01, c2qm31.A00) && C0FU.A00(c2qm20.A01, c2qm20.A00) && C0FU.A00(c2qm21.A01, c2qm21.A00)) {
            List list = (List) c2qm22.A01;
            List list2 = (List) c2qm22.A00;
            if (list == null) {
                if (list2 == null) {
                    if (C0FU.A00(c2qm23.A01, c2qm23.A00) && C0FU.A00(c2qm24.A01, c2qm24.A00) && ((!C24750yX.areEqual(c2qm24.A00, true) || (C0FU.A00(c2qm25.A01, c2qm25.A00) && C0FU.A00(c2qm26.A01, c2qm26.A00))) && C0FU.A00(c2qm27.A01, c2qm27.A00) && C0FU.A00(c2qm28.A01, c2qm28.A00) && C0FU.A00(c2qm29.A01, c2qm29.A00) && c2qm33.A01 == c2qm33.A00 && c2qm34.A01 == c2qm34.A00)) {
                        drawable = (Drawable) c2qm3.A01;
                        Drawable drawable2 = (Drawable) c2qm3.A00;
                        if (drawable != null) {
                            if (drawable2 != null) {
                                return true;
                            }
                        } else if (drawable2 != null) {
                            if ((drawable instanceof ColorDrawable) && (drawable2 instanceof ColorDrawable)) {
                                if (((ColorDrawable) drawable).getColor() != ((ColorDrawable) drawable2).getColor()) {
                                    return true;
                                }
                            } else if (!C0FU.A00(drawable.getConstantState(), drawable2.getConstantState())) {
                                return true;
                            }
                        }
                        return false;
                    }
                }
            } else if (list2 != null && list.size() == list2.size()) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    InputFilter inputFilter = (InputFilter) list.get(i);
                    InputFilter inputFilter2 = (InputFilter) list2.get(i);
                    if (!(inputFilter instanceof InputFilter.AllCaps) || !(inputFilter2 instanceof InputFilter.AllCaps)) {
                        if ((inputFilter instanceof InputFilter.LengthFilter) && (inputFilter2 instanceof InputFilter.LengthFilter)) {
                            if (((InputFilter.LengthFilter) inputFilter).getMax() != ((InputFilter.LengthFilter) inputFilter2).getMax()) {
                                return true;
                            }
                        } else if (!C0FU.A00(inputFilter, inputFilter2)) {
                            return true;
                        }
                    }
                }
                if (C0FU.A00(c2qm23.A01, c2qm23.A00)) {
                    drawable = (Drawable) c2qm3.A01;
                    Drawable drawable22 = (Drawable) c2qm3.A00;
                    if (drawable != null) {
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C169107vN();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int spanStart;
        Editable text;
        C41681s6 c41681s6;
        Editable text2;
        Editable text3;
        Editable text4;
        switch (c52052Sj.A02) {
            case -1952906619:
                AtomicReference atomicReference = A06(c52052Sj.A00).A01;
                C24750yX.A0G(atomicReference, 1);
                TextView textView = (TextView) atomicReference.get();
                if (textView != null) {
                    textView.setCursorVisible(true);
                    break;
                }
                break;
            case -1521961579:
                C41681s6 c41681s62 = c52052Sj.A00;
                AtomicReference atomicReference2 = A06(c41681s62).A01;
                AtomicReference atomicReference3 = A06(c41681s62).A02;
                C24750yX.A0G(atomicReference2, 1);
                C24750yX.A0G(atomicReference3, 2);
                EditText editText = (EditText) atomicReference2.get();
                if (editText != null) {
                    break;
                } else {
                    break;
                }
            case -627206093:
                TextView textView2 = (TextView) A07(c52052Sj.A00).get();
                if (textView2 != null) {
                    spanStart = textView2.getLineCount();
                    break;
                }
                break;
            case 64571350:
                C41681s6 c41681s63 = c52052Sj.A00;
                Object obj2 = ((C205459ot) obj).A00;
                AtomicReference atomicReferenceA07 = A07(c41681s63);
                AbstractC42311tU.A00();
                EditText editText2 = (EditText) atomicReferenceA07.get();
                spanStart = (editText2 == null || (text = editText2.getText()) == null) ? -1 : text.getSpanStart(obj2);
                break;
            case 245776398:
                AnonymousClass816 anonymousClass816 = (AnonymousClass816) obj;
                C41681s6 c41681s64 = c52052Sj.A00;
                int i = anonymousClass816.A01;
                int i2 = anonymousClass816.A00;
                AtomicReference atomicReference4 = A06(c41681s64).A01;
                C24750yX.A0G(atomicReference4, 1);
                EditText editText3 = (EditText) atomicReference4.get();
                if (editText3 != null) {
                    if (i2 < i) {
                        i2 = i;
                    }
                    editText3.setSelection(i, i2);
                    break;
                }
                break;
            case 936941664:
                TextView textView3 = (TextView) A07(c52052Sj.A00).get();
                if (textView3 != null) {
                    textView3.setCursorVisible(false);
                    break;
                }
                break;
            case 1001269513:
                c41681s6 = c52052Sj.A00;
                CharSequence charSequence = ((AnonymousClass815) obj).A00;
                AtomicReference atomicReference5 = A06(c41681s6).A01;
                AtomicReference atomicReference6 = A06(c41681s6).A02;
                C24750yX.A0G(c41681s6, 0);
                C24750yX.A0G(atomicReference5, 1);
                C24750yX.A0G(atomicReference6, 2);
                AbstractC42311tU.A00();
                EditText editText4 = (EditText) atomicReference5.get();
                if (editText4 != null) {
                    editText4.setText(charSequence);
                    Editable text5 = editText4.getText();
                    editText4.setSelection(text5 != null ? text5.length() : 0);
                    break;
                } else {
                    atomicReference6.set(charSequence);
                    if (c41681s6.A02 != null) {
                        c41681s6.A0T(new C52122Sr(new Object[0], 0), "updateState:TextInputComponent.remeasureForUpdatedText");
                        break;
                    }
                }
                break;
            case 1019453674:
                C41681s6 c41681s65 = c52052Sj.A00;
                Object obj3 = ((C205469ou) obj).A00;
                AtomicReference atomicReferenceA072 = A07(c41681s65);
                AbstractC42311tU.A00();
                EditText editText5 = (EditText) atomicReferenceA072.get();
                if (editText5 != null && (text2 = editText5.getText()) != null) {
                    text2.removeSpan(obj3);
                    break;
                }
                break;
            case 1149954935:
                C207609tD c207609tD = (C207609tD) obj;
                c41681s6 = c52052Sj.A00;
                CharSequence charSequenceAppend = c207609tD.A02;
                int length = c207609tD.A01;
                int i3 = c207609tD.A00;
                boolean z = c207609tD.A03;
                AtomicReference atomicReference7 = A06(c41681s6).A01;
                AtomicReference atomicReference8 = A06(c41681s6).A02;
                C24750yX.A0G(c41681s6, 0);
                C18P.A1I(atomicReference7, atomicReference8);
                EditText editText6 = (EditText) atomicReference7.get();
                if (editText6 != null && (text3 = editText6.getText()) != null) {
                    text3.replace(length, i3, charSequenceAppend);
                    if (!z) {
                        if (charSequenceAppend != null) {
                            length += charSequenceAppend.length();
                        }
                        editText6.setSelection(length);
                        break;
                    }
                } else {
                    CharSequence charSequence2 = (CharSequence) atomicReference8.get();
                    if (charSequence2 != null) {
                        charSequenceAppend = new SpannableStringBuilder().append(charSequence2.subSequence(0, length)).append(charSequenceAppend).append(charSequence2.subSequence(i3, charSequence2.length()));
                    }
                    atomicReference8.set(charSequenceAppend);
                    if (c41681s6.A02 != null) {
                    }
                }
                break;
            case 1514705325:
                A0E(A06(c52052Sj.A00).A01);
                break;
            case 1686391884:
                C207619tE c207619tE = (C207619tE) obj;
                C41681s6 c41681s66 = c52052Sj.A00;
                Object obj4 = c207619tE.A03;
                int i4 = c207619tE.A02;
                int i5 = c207619tE.A00;
                int i6 = c207619tE.A01;
                AtomicReference atomicReferenceA073 = A07(c41681s66);
                AbstractC42311tU.A00();
                EditText editText7 = (EditText) atomicReferenceA073.get();
                if (editText7 != null && (text4 = editText7.getText()) != null) {
                    text4.setSpan(obj4, i4, i5, i6);
                    break;
                }
                break;
            case 1791769327:
                A0F(A06(c52052Sj.A00).A01);
                break;
            case 1936034163:
                C41681s6 c41681s67 = c52052Sj.A00;
                KeyEvent keyEvent = ((C205449os) obj).A00;
                View view = (View) A07(c41681s67).get();
                if (view != null) {
                    view.dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        C187058r7 c187058r7 = new C187058r7();
        A0A(c41681s6, c187058r7);
        Object obj = c187058r7.A00;
        if (obj != null) {
            this.A0e = (Integer) obj;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A0X;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A0P;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
        C52052Sj c52052Sj3 = this.A0b;
        if (c52052Sj3 != null) {
            c52052Sj3.A00 = c41681s6;
            c52052Sj3.A01 = this;
            c44501xT.A02(c52052Sj3);
        }
        C52052Sj c52052Sj4 = this.A0U;
        if (c52052Sj4 != null) {
            c52052Sj4.A00 = c41681s6;
            c52052Sj4.A01 = this;
            c44501xT.A02(c52052Sj4);
        }
        C52052Sj c52052Sj5 = this.A0T;
        if (c52052Sj5 != null) {
            c52052Sj5.A00 = c41681s6;
            c52052Sj5.A01 = this;
            c44501xT.A02(c52052Sj5);
        }
        C52052Sj c52052Sj6 = this.A0R;
        if (c52052Sj6 != null) {
            c52052Sj6.A00 = c41681s6;
            c52052Sj6.A01 = this;
            c44501xT.A02(c52052Sj6);
        }
        C52052Sj c52052Sj7 = this.A0a;
        if (c52052Sj7 != null) {
            c52052Sj7.A00 = c41681s6;
            c52052Sj7.A01 = this;
            c44501xT.A02(c52052Sj7);
        }
        C52052Sj c52052Sj8 = this.A0W;
        if (c52052Sj8 != null) {
            c52052Sj8.A00 = c41681s6;
            c52052Sj8.A01 = this;
            c44501xT.A02(c52052Sj8);
        }
        C52052Sj c52052Sj9 = this.A0Q;
        if (c52052Sj9 != null) {
            c52052Sj9.A00 = c41681s6;
            c52052Sj9.A01 = this;
            c44501xT.A02(c52052Sj9);
        }
        C52052Sj c52052Sj10 = this.A0Y;
        if (c52052Sj10 != null) {
            c52052Sj10.A00 = c41681s6;
            c52052Sj10.A01 = this;
            c44501xT.A02(c52052Sj10);
        }
        C52052Sj c52052Sj11 = this.A0Z;
        if (c52052Sj11 != null) {
            c52052Sj11.A00 = c41681s6;
            c52052Sj11.A01 = this;
            c44501xT.A02(c52052Sj11);
        }
        C52052Sj c52052Sj12 = this.A0V;
        if (c52052Sj12 != null) {
            c52052Sj12.A00 = c41681s6;
            c52052Sj12.A01 = this;
            c44501xT.A02(c52052Sj12);
        }
        C52052Sj c52052Sj13 = this.A0S;
        if (c52052Sj13 != null) {
            c52052Sj13.A00 = c41681s6;
            c52052Sj13.A01 = this;
            c44501xT.A02(c52052Sj13);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C169107vN c169107vNA06 = A06(c41681s6);
        CharSequence charSequence = this.A0c;
        Drawable drawableA05 = this.A0E;
        int i3 = this.A08;
        ColorStateList colorStateList = this.A0C;
        ColorStateList colorStateList2 = this.A0B;
        Integer num = this.A0e;
        int i4 = this.A0A;
        Typeface typeface = this.A0D;
        int i5 = this.A09;
        int i6 = this.A01;
        boolean z = this.A0k;
        boolean z2 = this.A0i;
        int i7 = this.A04;
        int i8 = this.A07;
        int i9 = this.A02;
        String str = this.A0f;
        List list = this.A0g;
        boolean z3 = this.A0l;
        TextUtils.TruncateAt truncateAt = this.A0F;
        int i10 = this.A06;
        int i11 = this.A05;
        int i12 = this.A00;
        int i13 = this.A03;
        String[] strArr = this.A0n;
        boolean z4 = this.A0j;
        AtomicReference atomicReference = c169107vNA06.A02;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c44301x5, 4);
        C24750yX.A0G(colorStateList, 11);
        C24750yX.A0G(colorStateList2, 12);
        C24750yX.A0G(atomicReference, 37);
        CharSequence string = (CharSequence) atomicReference.get();
        C169177vU c169177vU = new C169177vU(c41681s6.A0C);
        if (string instanceof Spannable) {
            string = string.toString();
        }
        Drawable drawable = A0s;
        if (drawableA05 == drawable) {
            drawableA05 = c169177vU.getBackground();
        }
        if (drawableA05 == drawable) {
            drawableA05 = A05(drawableA05, c41681s6);
        }
        A08(colorStateList, colorStateList2, typeface, drawableA05, truncateAt, c169177vU.getMovementMethod(), c169177vU, charSequence, string, num, str, list, strArr, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, z, z2, z3, true);
        c169177vU.A00 = z4;
        c169177vU.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        c44301x5.A00 = c169177vU.getMeasuredHeight();
        c44301x5.A01 = View.MeasureSpec.getMode(i) != 0 ? (int) Math.min(View.MeasureSpec.getSize(i), c169177vU.getMeasuredWidth()) : 0;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C89744Gn c89744Gn;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        C7yJ c7yJ = (C7yJ) obj;
        List list = this.A0h;
        ActionMode.Callback callback = this.A0I;
        ActionMode.Callback callback2 = this.A0H;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c7yJ, 1);
        C1GB c1gb = c41681s6.A02;
        C89744Gn c89744Gn5 = c1gb == null ? null : ((C169047vH) c1gb).A0N;
        C89744Gn c89744Gn6 = c1gb == null ? null : ((C169047vH) c1gb).A0M;
        if (c1gb == null) {
            c89744Gn = null;
            c89744Gn2 = null;
            c89744Gn3 = null;
            c89744Gn4 = null;
        } else {
            C169047vH c169047vH = (C169047vH) c1gb;
            c89744Gn = c169047vH.A0L;
            c89744Gn2 = c169047vH.A0J;
            c89744Gn3 = c169047vH.A0K;
            c89744Gn4 = c169047vH.A0O;
        }
        A09(callback, callback2, c41681s6, c89744Gn5, c89744Gn6, c89744Gn, c89744Gn2, c89744Gn3, c89744Gn4, c7yJ, list);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        C169107vN c169107vNA06 = A06(c41681s6);
        C7yJ c7yJ = (C7yJ) obj;
        CharSequence charSequence = this.A0c;
        Drawable drawableA05 = this.A0E;
        int i = this.A08;
        ColorStateList colorStateList = this.A0C;
        ColorStateList colorStateList2 = this.A0B;
        Integer num = this.A0e;
        int i2 = this.A0A;
        Typeface typeface = this.A0D;
        int i3 = this.A09;
        int i4 = this.A01;
        boolean z = this.A0k;
        boolean z2 = this.A0i;
        int i5 = this.A04;
        int i6 = this.A07;
        int i7 = this.A02;
        String str = this.A0f;
        List list = this.A0g;
        boolean z3 = this.A0l;
        int i8 = this.A06;
        int i9 = this.A05;
        TextUtils.TruncateAt truncateAt = this.A0F;
        int i10 = this.A00;
        MovementMethod movementMethod = this.A0G;
        int i11 = this.A03;
        String[] strArr = this.A0n;
        boolean z4 = this.A0j;
        AtomicReference atomicReference = c169107vNA06.A02;
        AtomicReference atomicReference2 = c169107vNA06.A01;
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(c7yJ, 1);
        C24750yX.A0G(colorStateList, 8);
        C24750yX.A0G(colorStateList2, 9);
        C24750yX.A0G(movementMethod, 28);
        C24750yX.A0G(atomicReference, 35);
        C24750yX.A0G(atomicReference2, 36);
        atomicReference2.set(c7yJ);
        if (drawableA05 == A0s) {
            drawableA05 = A05(drawableA05, c41681s6);
        }
        A08(colorStateList, colorStateList2, typeface, drawableA05, truncateAt, movementMethod, c7yJ, charSequence, (CharSequence) atomicReference.get(), num, str, list, strArr, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, z, z2, z3, false);
        c7yJ.A0B = z4;
        c7yJ.A0A = atomicReference;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        A0D((C7yJ) obj);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        A0B(c41681s6, (C7yJ) obj, null, A06(c41681s6).A01);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C169107vN c169107vN = (C169107vN) abstractC64162vT;
        CharSequence charSequence = this.A0d;
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference(charSequence);
        c169107vN.A01 = atomicReference;
        c169107vN.A02 = atomicReference2;
        c169107vN.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0x() {
        return this.A0m;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C169047vH c169047vH = (C169047vH) c1gb;
                if (Arrays.equals(this.A0n, c169047vH.A0n) && this.A00 == c169047vH.A00 && this.A0i == c169047vH.A0i && this.A0j == c169047vH.A0j && this.A0k == c169047vH.A0k) {
                    TextUtils.TruncateAt truncateAt = this.A0F;
                    TextUtils.TruncateAt truncateAt2 = c169047vH.A0F;
                    if (truncateAt != null) {
                        if (truncateAt.equals(truncateAt2)) {
                        }
                    } else if (truncateAt2 != null) {
                        return false;
                    }
                    if (this.A01 == c169047vH.A01) {
                        Integer num = this.A0e;
                        Integer num2 = c169047vH.A0e;
                        if (num != null) {
                            if (!num.equals(num2)) {
                                return false;
                            }
                        } else if (num2 != null) {
                            return false;
                        }
                        CharSequence charSequence = this.A0c;
                        CharSequence charSequence2 = c169047vH.A0c;
                        if (charSequence != null) {
                            if (!charSequence.equals(charSequence2)) {
                                return false;
                            }
                        } else if (charSequence2 != null) {
                            return false;
                        }
                        ColorStateList colorStateList = this.A0B;
                        ColorStateList colorStateList2 = c169047vH.A0B;
                        if (colorStateList != null) {
                            if (!colorStateList.equals(colorStateList2)) {
                                return false;
                            }
                        } else if (colorStateList2 != null) {
                            return false;
                        }
                        if (this.A02 == c169047vH.A02 && this.A03 == c169047vH.A03) {
                            CharSequence charSequence3 = this.A0d;
                            CharSequence charSequence4 = c169047vH.A0d;
                            if (charSequence3 != null) {
                                if (!charSequence3.equals(charSequence4)) {
                                    return false;
                                }
                            } else if (charSequence4 != null) {
                                return false;
                            }
                            Drawable drawable = this.A0E;
                            Drawable drawable2 = c169047vH.A0E;
                            if (drawable != null) {
                                if (!drawable.equals(drawable2)) {
                                    return false;
                                }
                            } else if (drawable2 != null) {
                                return false;
                            }
                            List list = this.A0g;
                            List list2 = c169047vH.A0g;
                            if (list != null) {
                                if (!list.equals(list2)) {
                                    return false;
                                }
                            } else if (list2 != null) {
                                return false;
                            }
                            if (this.A04 == c169047vH.A04) {
                                ActionMode.Callback callback = this.A0H;
                                ActionMode.Callback callback2 = c169047vH.A0H;
                                if (callback != null) {
                                    if (!callback.equals(callback2)) {
                                        return false;
                                    }
                                } else if (callback2 != null) {
                                    return false;
                                }
                                if (this.A05 == c169047vH.A05 && this.A06 == c169047vH.A06) {
                                    MovementMethod movementMethod = this.A0G;
                                    MovementMethod movementMethod2 = c169047vH.A0G;
                                    if (movementMethod != null) {
                                        if (!movementMethod.equals(movementMethod2)) {
                                            return false;
                                        }
                                    } else if (movementMethod2 != null) {
                                        return false;
                                    }
                                    if (this.A0l == c169047vH.A0l) {
                                        String str = this.A0f;
                                        String str2 = c169047vH.A0f;
                                        if (str != null) {
                                            if (!str.equals(str2)) {
                                                return false;
                                            }
                                        } else if (str2 != null) {
                                            return false;
                                        }
                                        if (this.A07 == c169047vH.A07) {
                                            ActionMode.Callback callback3 = this.A0I;
                                            ActionMode.Callback callback4 = c169047vH.A0I;
                                            if (callback3 != null) {
                                                if (!callback3.equals(callback4)) {
                                                    return false;
                                                }
                                            } else if (callback4 != null) {
                                                return false;
                                            }
                                            if (this.A08 == c169047vH.A08 && Float.compare(0.0f, 0.0f) == 0 && this.A0m == c169047vH.A0m && this.A09 == c169047vH.A09) {
                                                ColorStateList colorStateList3 = this.A0C;
                                                ColorStateList colorStateList4 = c169047vH.A0C;
                                                if (colorStateList3 != null) {
                                                    if (!colorStateList3.equals(colorStateList4)) {
                                                        return false;
                                                    }
                                                } else if (colorStateList4 != null) {
                                                    return false;
                                                }
                                                if (this.A0A == c169047vH.A0A) {
                                                    List list3 = this.A0h;
                                                    List list4 = c169047vH.A0h;
                                                    if (list3 != null) {
                                                        if (!list3.equals(list4)) {
                                                            return false;
                                                        }
                                                    } else if (list4 != null) {
                                                        return false;
                                                    }
                                                    Typeface typeface = this.A0D;
                                                    Typeface typeface2 = c169047vH.A0D;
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
        C7yJ c7yJ = new C7yJ(context);
        c7yJ.A00 = -1;
        c7yJ.setOnEditorActionListener(c7yJ);
        c7yJ.setEditableFactory(new C170857yK());
        return c7yJ;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C169047vH c169047vH = (C169047vH) c1gb;
        C169047vH c169047vH2 = (C169047vH) c1gb2;
        return A0G(new C2QM(c169047vH == null ? null : c169047vH.A0d, c169047vH2 == null ? null : c169047vH2.A0d), new C2QM(c169047vH == null ? null : c169047vH.A0c, c169047vH2 == null ? null : c169047vH2.A0c), new C2QM(c169047vH == null ? null : c169047vH.A0E, c169047vH2 == null ? null : c169047vH2.A0E), new C2QM(c169047vH == null ? null : Float.valueOf(0.0f), c169047vH2 == null ? null : Float.valueOf(0.0f)), new C2QM(c169047vH == null ? null : Float.valueOf(0.0f), c169047vH2 == null ? null : Float.valueOf(0.0f)), new C2QM(c169047vH == null ? null : Float.valueOf(0.0f), c169047vH2 == null ? null : Float.valueOf(0.0f)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A08), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A08)), new C2QM(c169047vH == null ? null : c169047vH.A0C, c169047vH2 == null ? null : c169047vH2.A0C), new C2QM(c169047vH == null ? null : c169047vH.A0B, c169047vH2 == null ? null : c169047vH2.A0B), new C2QM(c169047vH == null ? null : c169047vH.A0e, c169047vH2 == null ? null : c169047vH2.A0e), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A0A), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A0A)), new C2QM(c169047vH == null ? null : c169047vH.A0D, c169047vH2 == null ? null : c169047vH2.A0D), new C2QM(c169047vH == null ? null : 0, c169047vH2 == null ? null : 0), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A09), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A09)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A01), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A01)), new C2QM(c169047vH == null ? null : Boolean.valueOf(c169047vH.A0k), c169047vH2 == null ? null : Boolean.valueOf(c169047vH2.A0k)), new C2QM(c169047vH == null ? null : Boolean.valueOf(c169047vH.A0i), c169047vH2 == null ? null : Boolean.valueOf(c169047vH2.A0i)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A04), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A04)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A07), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A07)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A02), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A02)), new C2QM(c169047vH == null ? null : c169047vH.A0f, c169047vH2 == null ? null : c169047vH2.A0f), new C2QM(c169047vH == null ? null : c169047vH.A0g, c169047vH2 == null ? null : c169047vH2.A0g), new C2QM(c169047vH == null ? null : c169047vH.A0F, c169047vH2 == null ? null : c169047vH2.A0F), new C2QM(c169047vH == null ? null : Boolean.valueOf(c169047vH.A0l), c169047vH2 == null ? null : Boolean.valueOf(c169047vH2.A0l)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A06), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A06)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A05), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A05)), new C2QM(c169047vH == null ? null : Integer.valueOf(c169047vH.A00), c169047vH2 == null ? null : Integer.valueOf(c169047vH2.A00)), new C2QM(c169047vH == null ? null : c169047vH.A0G, c169047vH2 == null ? null : c169047vH2.A0G), new C2QM(null, null), new C2QM(null, null), new C2QM(c169047vH != null ? Boolean.valueOf(c169047vH.A0m) : null, c169047vH2 != null ? Boolean.valueOf(c169047vH2.A0m) : null), new C2QM(c169047vH == null ? null : ((C169107vN) abstractC64162vT).A00, c169047vH2 == null ? null : ((C169107vN) abstractC64162vT2).A00), new C2QM(c169047vH == null ? null : ((C169107vN) abstractC64162vT).A01, c169047vH2 == null ? null : ((C169107vN) abstractC64162vT2).A01), new C2QM(c169047vH == null ? null : ((C169107vN) abstractC64162vT).A02, c169047vH2 == null ? null : ((C169107vN) abstractC64162vT2).A02));
    }
}
