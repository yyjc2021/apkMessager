package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Spannable;
import android.text.method.MovementMethod;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.google.android.material.textfield.TextInputLayout;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.Bxg, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25504Bxg extends AbstractC63432tz {

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A00;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
    public int A01;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_OFFSET)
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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A08;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.DIMEN_TEXT)
    public int A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0B;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Typeface A0C;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.DRAWABLE)
    public Drawable A0D;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MovementMethod A0E;
    public C89744Gn A0F;
    public C89744Gn A0G;
    public C89744Gn A0H;
    public C89744Gn A0I;
    public C52052Sj A0J;
    public C52052Sj A0K;
    public C52052Sj A0L;
    public C52052Sj A0M;
    public C52052Sj A0N;
    public C52052Sj A0O;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0P;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0Q;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.COLOR)
    public Integer A0R;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0S;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0T;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0Y;
    public static final ColorStateList A0Z = C169047vH.A0p;
    public static final ColorStateList A0a = C169047vH.A0o;
    public static final CharSequence A0e = "";
    public static final CharSequence A0f = "";
    public static final Drawable A0c = C169047vH.A0t;
    public static final Typeface A0b = C169047vH.A0r;
    public static final MovementMethod A0d = C169047vH.A0u;

    public C25504Bxg() {
        super("MaterialTextInput");
        this.A00 = -1;
        this.A0V = false;
        this.A01 = Integer.MIN_VALUE;
        this.A02 = Integer.MIN_VALUE;
        this.A0W = true;
        this.A03 = 8388627;
        this.A0P = "";
        this.A0A = A0a;
        this.A04 = 0;
        this.A05 = 0;
        this.A0Q = "";
        this.A0D = A0c;
        this.A0T = Collections.emptyList();
        this.A06 = 1;
        this.A07 = Integer.MAX_VALUE;
        this.A08 = 1;
        this.A0E = A0d;
        this.A0X = false;
        this.A0B = A0Z;
        this.A09 = -1;
        this.A0U = Collections.emptyList();
        this.A0S = "";
        this.A0C = A0b;
    }

    public static C2QM A05(Object obj, Object obj2) {
        return new C2QM(obj, obj2);
    }

    public static Integer A06(Object obj) {
        return obj == null ? null : 0;
    }

    public static boolean A07(C2QM c2qm) {
        return C0FU.A00(c2qm.A01, c2qm.A00);
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C25563Byd();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        switch (c52052Sj.A02) {
            case -1341139369:
                C169047vH.A0E(((C25563Byd) AbstractC165617oR.A0K(c52052Sj.A00)).A01);
                return null;
            case -695805431:
                C41681s6 c41681s6 = c52052Sj.A00;
                KeyEvent keyEvent = ((C205449os) obj).A00;
                AtomicReference atomicReference = ((C25563Byd) AbstractC165617oR.A0K(c41681s6)).A01;
                C24750yX.A0G(atomicReference, 1);
                View view = (View) atomicReference.get();
                if (view != null) {
                    view.dispatchKeyEvent(keyEvent);
                    return null;
                }
                return null;
            case -609894101:
                C41681s6 c41681s62 = c52052Sj.A00;
                AtomicReference atomicReference2 = ((C25563Byd) AbstractC165617oR.A0K(c41681s62)).A01;
                AtomicReference atomicReference3 = ((C25563Byd) AbstractC165617oR.A0K(c41681s62)).A02;
                C18P.A1I(atomicReference2, atomicReference3);
                EditText editText = (EditText) atomicReference2.get();
                return editText == null ? atomicReference3.get() : editText.getText();
            case 263127608:
                AnonymousClass816 anonymousClass816 = (AnonymousClass816) obj;
                C41681s6 c41681s63 = c52052Sj.A00;
                int i = anonymousClass816.A01;
                int i2 = anonymousClass816.A00;
                AtomicReference atomicReference4 = ((C25563Byd) AbstractC165617oR.A0K(c41681s63)).A01;
                C24750yX.A0G(atomicReference4, 1);
                EditText editText2 = (EditText) atomicReference4.get();
                if (editText2 != null) {
                    if (i2 < i) {
                        i2 = i;
                    }
                    editText2.setSelection(i, i2);
                    return null;
                }
                return null;
            case 1809120537:
                C169047vH.A0F(((C25563Byd) AbstractC165617oR.A0K(c52052Sj.A00)).A01);
                return null;
            case 1913336991:
                C41681s6 c41681s64 = c52052Sj.A00;
                CharSequence charSequence = ((AnonymousClass815) obj).A00;
                AtomicReference atomicReference5 = ((C25563Byd) AbstractC165617oR.A0K(c41681s64)).A01;
                AtomicReference atomicReference6 = ((C25563Byd) AbstractC165617oR.A0K(c41681s64)).A02;
                C18O.A1K(atomicReference5, 0, atomicReference6);
                AbstractC42311tU.A00();
                EditText editText3 = (EditText) atomicReference5.get();
                if (editText3 != null) {
                    editText3.setText(charSequence);
                    Editable text = editText3.getText();
                    editText3.setSelection(text != null ? text.length() : 0);
                    return null;
                }
                atomicReference6.set(charSequence);
                if (c41681s64.A02 != null) {
                    c41681s64.A0T(AbstractC22352AkD.A0U(new Object[0], 0), "updateState:MaterialTextInput.remeasureForUpdatedText");
                    return null;
                }
                return null;
            default:
                return null;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0p(C41681s6 c41681s6) {
        C187058r7 c187058r7 = new C187058r7();
        C169047vH.A0A(c41681s6, c187058r7);
        Object obj = c187058r7.A00;
        if (obj != null) {
            this.A0R = (Integer) obj;
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        AbstractC22358AkJ.A1G(c41681s6, this.A0M, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0J, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0L, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0O, this, c44501xT);
        AbstractC22358AkJ.A1G(c41681s6, this.A0K, this, c44501xT);
        C52052Sj c52052Sj = this.A0N;
        if (c52052Sj != null) {
            AbstractC22355AkG.A1I(c41681s6, c52052Sj, this, c44501xT);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0r(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, C44301x5 c44301x5, C49852Hm c49852Hm, int i, int i2) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        C25563Byd c25563Byd = (C25563Byd) AbstractC165617oR.A0K(c41681s6);
        CharSequence charSequence = this.A0P;
        Drawable drawableA05 = this.A0D;
        ColorStateList colorStateList = this.A0B;
        ColorStateList colorStateList2 = this.A0A;
        Integer num = this.A0R;
        int i3 = this.A09;
        Typeface typeface = this.A0C;
        int i4 = this.A03;
        boolean z = this.A0W;
        int i5 = this.A06;
        int i6 = this.A04;
        List list = this.A0T;
        boolean z2 = this.A0X;
        int i7 = this.A08;
        int i8 = this.A07;
        int i9 = this.A00;
        int paddingTop = this.A02;
        int bottom = this.A01;
        int i10 = this.A05;
        String[] strArr = this.A0Y;
        boolean z3 = this.A0V;
        String str = this.A0S;
        CharSequence string = (CharSequence) c25563Byd.A02.get();
        Context context = c41681s6.A0C;
        C169177vU c169177vU = new C169177vU(context);
        if (string instanceof Spannable) {
            string = string.toString();
        }
        Drawable drawable = C169047vH.A0s;
        if (drawableA05 == drawable) {
            drawableA05 = c169177vU.getBackground();
        }
        if (drawableA05 == drawable) {
            drawableA05 = C169047vH.A05(drawableA05, c41681s6);
        }
        C169047vH.A08(colorStateList, colorStateList2, typeface, drawableA05, null, c169177vU.getMovementMethod(), c169177vU, null, string, num, null, list, strArr, -7829368, i3, 1, i4, i5, 0, i6, i7, i8, i9, i10, z, true, z2, true);
        c169177vU.A00 = z3;
        c169177vU.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        CHP chp = new CHP(context, null);
        chp.A00 = null;
        chp.A0Z(charSequence);
        chp.A0b(false);
        chp.A0R(0);
        chp.A0U(colorStateList2);
        if (0 != chp.A01) {
            chp.A01 = 0;
            if (chp.A0V != null) {
                TextInputLayout.A0G(chp);
            }
        }
        chp.A05 = 0;
        chp.A0Q();
        c169177vU.setTooltipText(str);
        if (paddingTop != Integer.MIN_VALUE || bottom != Integer.MIN_VALUE) {
            int paddingStart = c169177vU.getPaddingStart();
            if (paddingTop == Integer.MIN_VALUE) {
                paddingTop = c169177vU.getPaddingTop();
            }
            int paddingEnd = c169177vU.getPaddingEnd();
            if (bottom == Integer.MIN_VALUE) {
                bottom = c169177vU.getBottom();
            }
            c169177vU.setPadding(paddingStart, paddingTop, paddingEnd, bottom);
        }
        chp.addView(c169177vU);
        chp.measure(AbstractC53732aN.A00(i), AbstractC53732aN.A00(i2));
        C24750yX.A0G(c44301x5, 0);
        c44301x5.A00 = chp.getMeasuredHeight();
        c44301x5.A01 = View.MeasureSpec.getMode(i) != 0 ? (int) Math.min(View.MeasureSpec.getSize(i), chp.getMeasuredWidth()) : 0;
    }

    @Override // p000X.AbstractC63432tz
    public void A0s(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C89744Gn c89744Gn;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        List list = this.A0U;
        C7yJ c7yJ = (C7yJ) ((TextInputLayout) obj).A0V;
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null) {
            c89744Gn = null;
            c89744Gn2 = null;
            c89744Gn3 = null;
            c89744Gn4 = null;
        } else {
            C25504Bxg c25504Bxg = (C25504Bxg) c1gb;
            c89744Gn = c25504Bxg.A0I;
            c89744Gn2 = c25504Bxg.A0H;
            c89744Gn3 = c25504Bxg.A0F;
            c89744Gn4 = c25504Bxg.A0G;
        }
        C169047vH.A09(null, null, c41681s6, c89744Gn, c89744Gn2, null, c89744Gn3, c89744Gn4, null, c7yJ, list);
    }

    @Override // p000X.AbstractC63432tz
    public void A0t(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        C25563Byd c25563Byd = (C25563Byd) AbstractC165617oR.A0K(c41681s6);
        TextInputLayout textInputLayout = (TextInputLayout) obj;
        CharSequence charSequence = this.A0P;
        Drawable drawable = this.A0D;
        ColorStateList colorStateList = this.A0B;
        ColorStateList colorStateList2 = this.A0A;
        Integer num = this.A0R;
        int i = this.A09;
        Typeface typeface = this.A0C;
        int i2 = this.A03;
        boolean z = this.A0W;
        int i3 = this.A06;
        int i4 = this.A04;
        List list = this.A0T;
        boolean z2 = this.A0X;
        int i5 = this.A08;
        int i6 = this.A07;
        int i7 = this.A00;
        MovementMethod movementMethod = this.A0E;
        int paddingTop = this.A02;
        int bottom = this.A01;
        int i8 = this.A05;
        String[] strArr = this.A0Y;
        boolean z3 = this.A0V;
        String str = this.A0S;
        AtomicReference atomicReference = c25563Byd.A02;
        AtomicReference atomicReference2 = c25563Byd.A01;
        C7yJ c7yJ = (C7yJ) textInputLayout.A0V;
        atomicReference2.set(c7yJ);
        C169047vH.A08(colorStateList, colorStateList2, typeface, C169047vH.A05(drawable, c41681s6), null, movementMethod, c7yJ, null, (CharSequence) atomicReference.get(), num, null, list, strArr, -7829368, i, 1, i2, i3, 0, i4, i5, i6, i7, i8, z, true, z2, false);
        textInputLayout.A0Z(charSequence);
        textInputLayout.A0b(false);
        textInputLayout.A0R(0);
        textInputLayout.A0U(colorStateList2);
        if (0 != textInputLayout.A01) {
            textInputLayout.A01 = 0;
            if (textInputLayout.A0V != null) {
                TextInputLayout.A0G(textInputLayout);
            }
        }
        textInputLayout.A05 = 0;
        textInputLayout.A0Q();
        c7yJ.setTooltipText(str);
        if (paddingTop != Integer.MIN_VALUE || bottom != Integer.MIN_VALUE) {
            int paddingStart = c7yJ.getPaddingStart();
            if (paddingTop == Integer.MIN_VALUE) {
                paddingTop = c7yJ.getPaddingTop();
            }
            int paddingEnd = c7yJ.getPaddingEnd();
            if (bottom == Integer.MIN_VALUE) {
                bottom = c7yJ.getBottom();
            }
            c7yJ.setPadding(paddingStart, paddingTop, paddingEnd, bottom);
        }
        c7yJ.A0A = atomicReference;
        c7yJ.A0B = z3;
    }

    @Override // p000X.AbstractC63432tz
    public void A0u(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C169047vH.A0D((C7yJ) ((TextInputLayout) obj).A0V);
    }

    @Override // p000X.AbstractC63432tz
    public void A0v(C41681s6 c41681s6, InterfaceC49842Hl interfaceC49842Hl, Object obj) {
        C169047vH.A0B(c41681s6, (C7yJ) ((TextInputLayout) obj).A0V, null, ((C25563Byd) AbstractC165617oR.A0K(c41681s6)).A01);
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        C25563Byd c25563Byd = (C25563Byd) abstractC64162vT;
        CharSequence charSequence = this.A0Q;
        AtomicReference atomicReference = new AtomicReference();
        AtomicReference atomicReference2 = new AtomicReference(charSequence);
        c25563Byd.A01 = atomicReference;
        c25563Byd.A02 = atomicReference2;
        c25563Byd.A00 = 0;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0z(C1GB c1gb, boolean z) {
        if (this != c1gb) {
            if (c1gb != null && getClass() == c1gb.getClass()) {
                C25504Bxg c25504Bxg = (C25504Bxg) c1gb;
                if (Arrays.equals(this.A0Y, c25504Bxg.A0Y) && this.A00 == c25504Bxg.A00 && this.A0V == c25504Bxg.A0V && this.A01 == c25504Bxg.A01 && this.A02 == c25504Bxg.A02 && this.A0W == c25504Bxg.A0W && this.A03 == c25504Bxg.A03) {
                    Integer num = this.A0R;
                    Integer num2 = c25504Bxg.A0R;
                    if (num != null) {
                        if (num.equals(num2)) {
                        }
                    } else if (num2 != null) {
                        return false;
                    }
                    CharSequence charSequence = this.A0P;
                    CharSequence charSequence2 = c25504Bxg.A0P;
                    if (charSequence != null) {
                        if (!charSequence.equals(charSequence2)) {
                            return false;
                        }
                    } else if (charSequence2 != null) {
                        return false;
                    }
                    ColorStateList colorStateList = this.A0A;
                    ColorStateList colorStateList2 = c25504Bxg.A0A;
                    if (colorStateList != null) {
                        if (!colorStateList.equals(colorStateList2)) {
                            return false;
                        }
                    } else if (colorStateList2 != null) {
                        return false;
                    }
                    if (this.A04 == c25504Bxg.A04 && this.A05 == c25504Bxg.A05) {
                        CharSequence charSequence3 = this.A0Q;
                        CharSequence charSequence4 = c25504Bxg.A0Q;
                        if (charSequence3 != null) {
                            if (!charSequence3.equals(charSequence4)) {
                                return false;
                            }
                        } else if (charSequence4 != null) {
                            return false;
                        }
                        Drawable drawable = this.A0D;
                        Drawable drawable2 = c25504Bxg.A0D;
                        if (drawable != null) {
                            if (!drawable.equals(drawable2)) {
                                return false;
                            }
                        } else if (drawable2 != null) {
                            return false;
                        }
                        List list = this.A0T;
                        List list2 = c25504Bxg.A0T;
                        if (list != null) {
                            if (!list.equals(list2)) {
                                return false;
                            }
                        } else if (list2 != null) {
                            return false;
                        }
                        if (this.A06 == c25504Bxg.A06 && this.A07 == c25504Bxg.A07 && this.A08 == c25504Bxg.A08) {
                            MovementMethod movementMethod = this.A0E;
                            MovementMethod movementMethod2 = c25504Bxg.A0E;
                            if (movementMethod != null) {
                                if (!movementMethod.equals(movementMethod2)) {
                                    return false;
                                }
                            } else if (movementMethod2 != null) {
                                return false;
                            }
                            if (this.A0X == c25504Bxg.A0X && Float.compare(0.0f, 0.0f) == 0) {
                                ColorStateList colorStateList3 = this.A0B;
                                ColorStateList colorStateList4 = c25504Bxg.A0B;
                                if (colorStateList3 != null) {
                                    if (!colorStateList3.equals(colorStateList4)) {
                                        return false;
                                    }
                                } else if (colorStateList4 != null) {
                                    return false;
                                }
                                if (this.A09 == c25504Bxg.A09) {
                                    List list3 = this.A0U;
                                    List list4 = c25504Bxg.A0U;
                                    if (list3 != null) {
                                        if (!list3.equals(list4)) {
                                            return false;
                                        }
                                    } else if (list4 != null) {
                                        return false;
                                    }
                                    String str = this.A0S;
                                    String str2 = c25504Bxg.A0S;
                                    if (str != null) {
                                        if (!str.equals(str2)) {
                                            return false;
                                        }
                                    } else if (str2 != null) {
                                        return false;
                                    }
                                    Typeface typeface = this.A0C;
                                    Typeface typeface2 = c25504Bxg.A0C;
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
        CHP chp = new CHP(context, null);
        chp.A00 = null;
        C7yJ c7yJ = new C7yJ(context);
        c7yJ.A00 = -1;
        c7yJ.setOnEditorActionListener(c7yJ);
        chp.addView(c7yJ, -1, -1);
        return chp;
    }

    @Override // p000X.C1GB
    public boolean shouldUpdate(C1GB c1gb, AbstractC64162vT abstractC64162vT, C1GB c1gb2, AbstractC64162vT abstractC64162vT2) {
        C25504Bxg c25504Bxg = (C25504Bxg) c1gb;
        C25504Bxg c25504Bxg2 = (C25504Bxg) c1gb2;
        C2QM c2qmA05 = A05(c25504Bxg == null ? null : c25504Bxg.A0Q, c25504Bxg2 == null ? null : c25504Bxg2.A0Q);
        C2QM c2qmA052 = A05(c25504Bxg == null ? null : c25504Bxg.A0P, c25504Bxg2 == null ? null : c25504Bxg2.A0P);
        C2QM c2qmA053 = A05(c25504Bxg == null ? null : c25504Bxg.A0D, c25504Bxg2 == null ? null : c25504Bxg2.A0D);
        C2QM c2qmA054 = A05(c25504Bxg == null ? null : AbstractC22355AkG.A0o(), c25504Bxg2 == null ? null : AbstractC22355AkG.A0o());
        C2QM c2qmA055 = A05(c25504Bxg == null ? null : AbstractC22355AkG.A0o(), c25504Bxg2 == null ? null : AbstractC22355AkG.A0o());
        C2QM c2qmA056 = A05(c25504Bxg == null ? null : AbstractC22355AkG.A0o(), c25504Bxg2 == null ? null : AbstractC22355AkG.A0o());
        C2QM c2qmA057 = A05(c25504Bxg == null ? null : -7829368, c25504Bxg2 == null ? null : -7829368);
        C2QM c2qmA058 = A05(c25504Bxg == null ? null : c25504Bxg.A0B, c25504Bxg2 == null ? null : c25504Bxg2.A0B);
        C2QM c2qmA059 = A05(c25504Bxg == null ? null : c25504Bxg.A0A, c25504Bxg2 == null ? null : c25504Bxg2.A0A);
        C2QM c2qmA0510 = A05(c25504Bxg == null ? null : c25504Bxg.A0R, c25504Bxg2 == null ? null : c25504Bxg2.A0R);
        C2QM c2qmA0511 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A09), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A09));
        C2QM c2qmA0512 = A05(c25504Bxg == null ? null : c25504Bxg.A0C, c25504Bxg2 == null ? null : c25504Bxg2.A0C);
        C2QM c2qmA0513 = A05(A06(c25504Bxg), A06(c25504Bxg2));
        C2QM c2qmA0514 = A05(c25504Bxg == null ? null : 1, c25504Bxg2 == null ? null : 1);
        C2QM c2qmA0515 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A03), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A03));
        C2QM c2qmA0516 = A05(c25504Bxg == null ? null : Boolean.valueOf(c25504Bxg.A0W), c25504Bxg2 == null ? null : Boolean.valueOf(c25504Bxg2.A0W));
        C2QM c2qmA0517 = A05(c25504Bxg == null ? null : AnonymousClass001.A0K(), c25504Bxg2 == null ? null : AnonymousClass001.A0K());
        C2QM c2qmA0518 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A06), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A06));
        C2QM c2qmA0519 = A05(A06(c25504Bxg), A06(c25504Bxg2));
        C2QM c2qmA0520 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A04), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A04));
        C2QM c2qm = new C2QM(null, null);
        C2QM c2qmA0521 = A05(c25504Bxg != null ? c25504Bxg.A0T : null, c25504Bxg2 == null ? null : c25504Bxg2.A0T);
        C2QM c2qm2 = new C2QM(null, null);
        C2QM c2qmA0522 = A05(c25504Bxg != null ? Boolean.valueOf(c25504Bxg.A0X) : null, c25504Bxg2 == null ? null : Boolean.valueOf(c25504Bxg2.A0X));
        C2QM c2qmA0523 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A08), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A08));
        C2QM c2qmA0524 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A07), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A07));
        C2QM c2qmA0525 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A00), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A00));
        C2QM c2qmA0526 = A05(c25504Bxg == null ? null : c25504Bxg.A0E, c25504Bxg2 == null ? null : c25504Bxg2.A0E);
        C2QM c2qm3 = new C2QM(null, null);
        C2QM c2qmA0527 = A05(c25504Bxg != null ? C18N.A0g() : null, c25504Bxg2 == null ? null : C18N.A0g());
        C2QM c2qmA0528 = A05(A06(c25504Bxg), A06(c25504Bxg2));
        C2QM c2qmA0529 = A05(A06(c25504Bxg), A06(c25504Bxg2));
        C2QM c2qmA0530 = A05(A06(c25504Bxg), A06(c25504Bxg2));
        C2QM c2qmA0531 = A05(c25504Bxg == null ? null : Integer.MIN_VALUE, c25504Bxg2 == null ? null : Integer.MIN_VALUE);
        C2QM c2qmA0532 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A02), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A02));
        C2QM c2qmA0533 = A05(c25504Bxg == null ? null : Integer.MIN_VALUE, c25504Bxg2 == null ? null : Integer.MIN_VALUE);
        C2QM c2qmA0534 = A05(c25504Bxg == null ? null : Integer.valueOf(c25504Bxg.A01), c25504Bxg2 == null ? null : Integer.valueOf(c25504Bxg2.A01));
        return (!C169047vH.A0G(c2qmA05, c2qmA052, c2qmA053, c2qmA054, c2qmA055, c2qmA056, c2qmA057, c2qmA058, c2qmA059, c2qmA0510, c2qmA0511, c2qmA0512, c2qmA0513, c2qmA0514, c2qmA0515, c2qmA0516, c2qmA0517, c2qmA0518, c2qmA0519, c2qmA0520, c2qm, c2qmA0521, c2qm2, c2qmA0522, c2qmA0523, c2qmA0524, c2qmA0525, c2qmA0526, c2qm3, new C2QM(null, null), new C2QM(null, null), A05(c25504Bxg == null ? null : ((C25563Byd) abstractC64162vT).A00, c25504Bxg2 == null ? null : ((C25563Byd) abstractC64162vT2).A00), A05(c25504Bxg == null ? null : ((C25563Byd) abstractC64162vT).A01, c25504Bxg2 == null ? null : ((C25563Byd) abstractC64162vT2).A01), A05(c25504Bxg == null ? null : ((C25563Byd) abstractC64162vT).A02, c25504Bxg2 == null ? null : ((C25563Byd) abstractC64162vT2).A02)) && A07(c2qmA0527) && A07(c2qmA0528) && A07(c2qmA0529) && A07(c2qmA0530) && A07(c2qmA0531) && A07(c2qmA0532) && A07(c2qmA0533) && A07(c2qmA0534) && A07(A05(c25504Bxg != null ? c25504Bxg.A0S : null, c25504Bxg2 == null ? null : c25504Bxg2.A0S))) ? false : true;
    }
}
