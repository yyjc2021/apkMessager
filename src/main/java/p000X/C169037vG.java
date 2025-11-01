package p000X;

import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.method.ArrowKeyMovementMethod;
import android.text.method.MovementMethod;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.inputmethod.InputMethodManager;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: X.7vG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C169037vG extends AbstractC63432tz {
    public static final ColorStateList A0l;
    public static final ColorStateList A0m;
    public static final Typeface A0n;
    public static final Drawable A0o;
    public static final MovementMethod A0p;
    public static final CharSequence A0q;
    public static final CharSequence A0r;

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
    public TextUtils.TruncateAt A0E;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MovementMethod A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0H;
    public C89744Gn A0I;
    public C89744Gn A0J;
    public C89744Gn A0K;
    public C89744Gn A0L;
    public C89744Gn A0M;
    public C89744Gn A0N;
    public C52052Sj A0O;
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

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0b;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public CharSequence A0c;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0d;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "inputFilter")
    public List A0e;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0f;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0g;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0h;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0i;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0j;

    @Comparable(type = 2)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String[] A0k;

    static {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(-16777216);
        C24750yX.A0C(colorStateListValueOf);
        A0m = colorStateListValueOf;
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(-3355444);
        C24750yX.A0C(colorStateListValueOf2);
        A0l = colorStateListValueOf2;
        A0q = "";
        A0r = "";
        A0o = C169047vH.A0s;
        Typeface typeface = Typeface.DEFAULT;
        C24750yX.A0D(typeface);
        A0n = typeface;
        MovementMethod arrowKeyMovementMethod = ArrowKeyMovementMethod.getInstance();
        C24750yX.A0C(arrowKeyMovementMethod);
        A0p = arrowKeyMovementMethod;
    }

    public C169037vG() {
        super("TextInput");
        this.A00 = -1;
        this.A0g = false;
        this.A0h = true;
        this.A01 = 8388627;
        this.A0b = "";
        this.A0A = A0l;
        this.A02 = 0;
        this.A03 = 0;
        this.A0c = "";
        this.A0D = A0o;
        this.A0e = Collections.emptyList();
        this.A04 = 1;
        this.A05 = Integer.MAX_VALUE;
        this.A06 = 1;
        this.A0F = A0p;
        this.A0i = false;
        this.A07 = 0;
        this.A0j = false;
        this.A08 = 1;
        this.A0B = A0m;
        this.A09 = -1;
        this.A0f = Collections.emptyList();
        this.A0C = A0n;
    }

    public static C169057vI A05(C41681s6 c41681s6, int i) {
        C169037vG c169037vG = new C169037vG();
        C169057vI c169057vI = new C169057vI(c169037vG, c41681s6, 0, i);
        c169057vI.A01 = c169037vG;
        c169057vI.A00 = c41681s6;
        return c169057vI;
    }

    @NeverInline
    public static C169067vJ A06(C41681s6 c41681s6) {
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        return (C169067vJ) anonymousClass260A0I.A00();
    }

    public static C169087vL A07(C41681s6 c41681s6) {
        final String strA0O = c41681s6.A0O();
        Object obj = new Object(strA0O) { // from class: X.7vK
            public final String A00;

            {
                this.A00 = strA0O;
            }

            public boolean equals(Object obj2) {
                return this == obj2 || (obj2 != null && (obj2 instanceof C169077vK) && C24750yX.areEqual(this.A00, ((C169077vK) obj2).A00));
            }

            public int hashCode() {
                return AbstractC93744aC.A03(this.A00, getClass());
            }
        };
        C169087vL c169087vL = (C169087vL) c41681s6.A0N(obj, strA0O, 0);
        if (c169087vL == null) {
            c169087vL = AnonymousClass050.usePrimitiveTextInput ? new C169087vL() : null;
            c41681s6.A0U(obj, c169087vL, strA0O, 0);
        }
        return c169087vL;
    }

    @NeverInline
    public static CharSequence A08(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -430503342, c57162hE);
        if (eventTrigger == null) {
            return null;
        }
        return (CharSequence) eventTrigger.A00(new C167457sX(), C18N.A1Z());
    }

    public static void A09(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -50354224, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new C170887yN());
        }
    }

    @NeverInline
    public static void A0A(C41681s6 c41681s6, C57162hE c57162hE) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1008096338, c57162hE);
        if (eventTrigger != null) {
            AbstractC165617oR.A1N(eventTrigger, new Ca5());
        }
    }

    public static void A0B(C41681s6 c41681s6, C57162hE c57162hE, int i, int i2) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -537896591, c57162hE);
        if (eventTrigger != null) {
            AnonymousClass816 anonymousClass816 = new AnonymousClass816();
            anonymousClass816.A01 = i;
            anonymousClass816.A00 = i2;
            AbstractC165617oR.A1N(eventTrigger, anonymousClass816);
        }
    }

    @NeverInline
    public static void A0D(C41681s6 c41681s6, C57162hE c57162hE, CharSequence charSequence) {
        C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 2092727750, c57162hE);
        if (eventTrigger != null) {
            AnonymousClass815 anonymousClass815 = new AnonymousClass815();
            anonymousClass815.A00 = charSequence;
            AbstractC165617oR.A1N(eventTrigger, anonymousClass815);
        }
    }

    @Deprecated
    public static void A0E(C52052Sj c52052Sj, CharSequence charSequence) {
        AnonymousClass815 anonymousClass815 = new AnonymousClass815();
        anonymousClass815.A00 = charSequence;
        c52052Sj.A00(anonymousClass815, new Object[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0119 A[PHI: r14
      0x0119: PHI (r14v2 X.HTW) = (r14v1 X.HTW), (r14v10 X.HTW) binds: [B:36:0x0117, B:22:0x00c4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011c A[PHI: r3 r14
      0x011c: PHI (r3v4 X.HTW) = (r3v3 X.HTW), (r3v9 X.HTW) binds: [B:38:0x011a, B:25:0x00d0] A[DONT_GENERATE, DONT_INLINE]
      0x011c: PHI (r14v3 X.HTW) = (r14v2 X.HTW), (r14v9 X.HTW) binds: [B:38:0x011a, B:25:0x00d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x011f A[PHI: r2 r3 r14
      0x011f: PHI (r2v12 X.Akz) = (r2v11 X.Akz), (r2v15 X.Akz) binds: [B:40:0x011d, B:28:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r3v5 X.HTW) = (r3v4 X.HTW), (r3v8 X.HTW) binds: [B:40:0x011d, B:28:0x00dd] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r14v4 X.HTW) = (r14v3 X.HTW), (r14v8 X.HTW) binds: [B:40:0x011d, B:28:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        HTW htw;
        HTW htw2;
        C22399Akz c22399Akz;
        C89744Gn c89744Gn;
        C89744Gn c89744Gn2;
        C89744Gn c89744Gn3;
        C89744Gn c89744Gn4;
        C169067vJ c169067vJA06 = A06(c41681s6);
        CharSequence charSequence = this.A0c;
        CharSequence charSequence2 = this.A0b;
        Drawable drawable = this.A0D;
        ColorStateList colorStateList = this.A0B;
        ColorStateList colorStateList2 = this.A0A;
        HT6 ht6 = null;
        int i = this.A09;
        Typeface typeface = this.A0C;
        int i2 = this.A08;
        int i3 = this.A01;
        boolean z = this.A0h;
        int i4 = this.A04;
        int i5 = this.A07;
        int i6 = this.A02;
        String str = this.A0d;
        List list = this.A0e;
        boolean z2 = this.A0i;
        TextUtils.TruncateAt truncateAt = this.A0E;
        int i7 = this.A06;
        int i8 = this.A05;
        int i9 = this.A00;
        int i10 = this.A03;
        String[] strArr = this.A0k;
        boolean z3 = this.A0g;
        MovementMethod movementMethod = this.A0F;
        List list2 = this.A0f;
        ActionMode.Callback callback = this.A0H;
        ActionMode.Callback callback2 = this.A0G;
        boolean z4 = this.A0j;
        C57162hE c57162hE = c169067vJA06.A00;
        C169087vL c169087vLA07 = A07(c41681s6);
        C24750yX.A0G(c41681s6, 0);
        C24750yX.A0G(colorStateList, 8);
        C24750yX.A0G(colorStateList2, 9);
        C24750yX.A0G(movementMethod, 34);
        C24750yX.A0G(c57162hE, 39);
        if (AnonymousClass050.usePrimitiveTextInput) {
            if (charSequence == null) {
                charSequence = "";
            }
            CharSequence charSequence3 = charSequence2 != null ? charSequence2 : "";
            if (typeface == null) {
                typeface = Typeface.DEFAULT;
            }
            C24750yX.A0F(typeface);
            C1GB c1gb = c41681s6.A02;
            C89744Gn c89744Gn5 = c1gb == null ? null : ((C169037vG) c1gb).A0M;
            HTW htw3 = null;
            HTW htw4 = c89744Gn5 != null ? new HTW(c89744Gn5, 37) : null;
            if (c1gb == null || (c89744Gn4 = ((C169037vG) c1gb).A0N) == null) {
                htw = null;
                if (c1gb == null) {
                    htw2 = null;
                    if (c1gb == null) {
                        c22399Akz = null;
                        if (c1gb != null) {
                            c89744Gn2 = ((C169037vG) c1gb).A0I;
                            if (c89744Gn2 != null) {
                                ht6 = new HT6(c89744Gn2, 6);
                            }
                            c89744Gn = ((C169037vG) c1gb).A0J;
                            if (c89744Gn != null) {
                            }
                        } else if (c1gb != null) {
                            c89744Gn = ((C169037vG) c1gb).A0J;
                            if (c89744Gn != null) {
                                htw3 = new HTW(c89744Gn, 42);
                            }
                        }
                    } else {
                        c89744Gn3 = ((C169037vG) c1gb).A0K;
                        if (c89744Gn3 == null) {
                            c22399Akz = new C22399Akz(c89744Gn3, 4);
                        }
                        c89744Gn2 = ((C169037vG) c1gb).A0I;
                        if (c89744Gn2 != null) {
                        }
                        c89744Gn = ((C169037vG) c1gb).A0J;
                        if (c89744Gn != null) {
                        }
                    }
                }
                return new C38596IRn(colorStateList, colorStateList2, typeface, drawable, truncateAt, movementMethod, callback, callback2, c169087vLA07, charSequence, charSequence3, str, list, list2, c22399Akz, htw4, htw, htw2, htw3, ht6, strArr, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, z, z2, z3, z4);
            }
            htw = new HTW(c89744Gn4, 38);
            C89744Gn c89744Gn6 = ((C169037vG) c1gb).A0L;
            if (c89744Gn6 != null) {
                htw2 = new HTW(c89744Gn6, 39);
            }
            c89744Gn3 = ((C169037vG) c1gb).A0K;
            if (c89744Gn3 == null) {
            }
            c89744Gn2 = ((C169037vG) c1gb).A0I;
            if (c89744Gn2 != null) {
            }
            c89744Gn = ((C169037vG) c1gb).A0J;
            if (c89744Gn != null) {
            }
            return new C38596IRn(colorStateList, colorStateList2, typeface, drawable, truncateAt, movementMethod, callback, callback2, c169087vLA07, charSequence, charSequence3, str, list, list2, c22399Akz, htw4, htw, htw2, htw3, ht6, strArr, i, i2, i3, i4, i5, i6, i7, i8, i9, i10, z, z2, z3, z4);
        }
        C169047vH c169047vH = new C169047vH();
        C169097vM c169097vM = new C169097vM(c169047vH, c41681s6, 0, 0);
        c169097vM.A01 = c169047vH;
        c169097vM.A00 = c41681s6;
        c169047vH.A0d = charSequence;
        c169047vH.A0c = charSequence2;
        c169047vH.A0E = drawable;
        c169047vH.A08 = -7829368;
        c169047vH.A0C = colorStateList;
        c169047vH.A0B = colorStateList2;
        c169047vH.A0e = null;
        c169047vH.A0A = i;
        c169047vH.A0D = typeface;
        c169047vH.A09 = i2;
        c169047vH.A01 = i3;
        c169047vH.A0k = z;
        c169047vH.A0i = true;
        c169047vH.A04 = i4;
        c169047vH.A07 = i5;
        c169047vH.A02 = i6;
        c169047vH.A0f = str;
        if (list != null) {
            if (c169047vH.A0g.isEmpty()) {
                c169047vH.A0g = list;
            } else {
                c169047vH.A0g.addAll(list);
            }
        }
        C169047vH c169047vH2 = c169097vM.A01;
        c169047vH2.A0l = z2;
        c169047vH2.A0F = truncateAt;
        c169047vH2.A06 = i7;
        c169047vH2.A05 = i8;
        c169047vH2.A00 = i9;
        c169047vH2.A03 = i10;
        c169047vH2.A0n = strArr;
        c169047vH2.A0j = z3;
        c169047vH2.A0G = movementMethod;
        if (list2 != null) {
            if (c169047vH2.A0h.isEmpty()) {
                c169047vH2.A0h = list2;
            } else {
                c169047vH2.A0h.addAll(list2);
            }
        }
        C169047vH c169047vH3 = c169097vM.A01;
        c169047vH3.A0I = callback;
        c169047vH3.A0H = callback2;
        c169047vH3.A0m = z4;
        c169097vM.A1m(c57162hE);
        C1GB c1gb2 = c41681s6.A02;
        c169047vH3.A0M = c1gb2 == null ? null : ((C169037vG) c1gb2).A0L;
        c169047vH3.A0L = c1gb2 == null ? null : ((C169037vG) c1gb2).A0K;
        c169047vH3.A0J = c1gb2 == null ? null : ((C169037vG) c1gb2).A0I;
        c169047vH3.A0K = c1gb2 == null ? null : ((C169037vG) c1gb2).A0J;
        c169047vH3.A0O = c1gb2 == null ? null : ((C169037vG) c1gb2).A0N;
        c169047vH3.A0N = c1gb2 == null ? null : ((C169037vG) c1gb2).A0M;
        C169097vM.A06(c169097vM);
        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
            c169097vM.A0D();
        }
        C169047vH c169047vH4 = c169097vM.A01;
        if (c169047vH4 != null) {
            return c169047vH4;
        }
        C24750yX.A0F(c169047vH4);
        return c169047vH4;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C169067vJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x03d6  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        Number number;
        int iIntValue;
        Editable text;
        Editable text2;
        Editable text3;
        C37291Hmd c37291Hmd;
        CharSequence charSequence;
        Editable text4;
        C37291Hmd c37291Hmd2;
        C37291Hmd c37291Hmd3;
        C37291Hmd c37291Hmd4;
        InputMethodManager inputMethodManager;
        int i;
        C37291Hmd c37291Hmd5;
        C52052Sj c52052Sj2;
        Object c80c;
        C52052Sj c52052Sj3;
        Object ca5;
        C37291Hmd c37291Hmd6;
        InputMethodManager inputMethodManager2;
        switch (c52052Sj.A02) {
            case -1517117175:
                C207619tE c207619tE = (C207619tE) obj;
                C41681s6 c41681s6 = c52052Sj.A00;
                Object obj2 = c207619tE.A03;
                int i2 = c207619tE.A02;
                int i3 = c207619tE.A00;
                int i4 = c207619tE.A01;
                C57162hE c57162hE = A06(c41681s6).A00;
                C169087vL c169087vLA07 = A07(c41681s6);
                C18O.A1N(c41681s6, 0, c57162hE);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, 1686391884, c57162hE);
                    if (eventTrigger != null) {
                        C207619tE c207619tE2 = new C207619tE();
                        c207619tE2.A03 = obj2;
                        c207619tE2.A02 = i2;
                        c207619tE2.A00 = i3;
                        c207619tE2.A01 = i4;
                        ca5 = c207619tE2;
                        c52052Sj3 = eventTrigger;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA07 != null) {
                    AbstractC42311tU.A00();
                    C37291Hmd c37291Hmd7 = c169087vLA07.A01;
                    if (c37291Hmd7 != null && (text2 = c37291Hmd7.getText()) != null) {
                        text2.setSpan(obj2, i2, i3, i4);
                        break;
                    }
                }
                break;
            case -1410879082:
                C41681s6 c41681s62 = c52052Sj.A00;
                C57162hE c57162hE2 = A06(c41681s62).A00;
                C169087vL c169087vLA072 = A07(c41681s62);
                C24750yX.A0I(c41681s62, c57162hE2);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger2 = C1GB.getEventTrigger(c41681s62, -627206093, c57162hE2);
                    if (eventTrigger2 != null) {
                        break;
                    }
                } else if (c169087vLA072 != null && (r0 = c169087vLA072.A01) != null) {
                    break;
                }
                break;
            case -719101639:
                C41681s6 c41681s63 = c52052Sj.A00;
                Object obj3 = ((C205459ot) obj).A00;
                C57162hE c57162hE3 = A06(c41681s63).A00;
                C169087vL c169087vLA073 = A07(c41681s63);
                AbstractC93754aD.A1K(c41681s63, c57162hE3);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger3 = C1GB.getEventTrigger(c41681s63, 64571350, c57162hE3);
                    if (eventTrigger3 == null) {
                        number = null;
                    } else {
                        C205459ot c205459ot = new C205459ot();
                        c205459ot.A00 = obj3;
                        number = (Number) eventTrigger3.A00(c205459ot, C18N.A1Z());
                    }
                    C24750yX.A0F(number);
                    iIntValue = number.intValue();
                } else if (c169087vLA073 != null) {
                    AbstractC42311tU.A00();
                    C37291Hmd c37291Hmd8 = c169087vLA073.A01;
                    iIntValue = (c37291Hmd8 == null || (text = c37291Hmd8.getText()) == null) ? -1 : text.getSpanStart(obj3);
                }
                break;
            case -628117885:
                C41681s6 c41681s64 = c52052Sj.A00;
                C57162hE c57162hE4 = A06(c41681s64).A00;
                C169087vL c169087vLA074 = A07(c41681s64);
                C24750yX.A0I(c41681s64, c57162hE4);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger4 = C1GB.getEventTrigger(c41681s64, 936941664, c57162hE4);
                    if (eventTrigger4 != null) {
                        AbstractC165617oR.A1N(eventTrigger4, new C1720781j());
                        break;
                    }
                } else if (c169087vLA074 != null && (c37291Hmd3 = c169087vLA074.A01) != null) {
                    c37291Hmd3.setCursorVisible(false);
                    break;
                }
                break;
            case -545605875:
                C41681s6 c41681s65 = c52052Sj.A00;
                Object obj4 = ((C205469ou) obj).A00;
                C57162hE c57162hE5 = A06(c41681s65).A00;
                C169087vL c169087vLA075 = A07(c41681s65);
                AbstractC93754aD.A1K(c41681s65, c57162hE5);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger5 = C1GB.getEventTrigger(c41681s65, 1019453674, c57162hE5);
                    if (eventTrigger5 != null) {
                        C205469ou c205469ou = new C205469ou();
                        c205469ou.A00 = obj4;
                        ca5 = c205469ou;
                        c52052Sj3 = eventTrigger5;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA075 != null) {
                    AbstractC42311tU.A00();
                    C37291Hmd c37291Hmd9 = c169087vLA075.A01;
                    if (c37291Hmd9 != null && (text3 = c37291Hmd9.getText()) != null) {
                        text3.removeSpan(obj4);
                        break;
                    }
                }
                break;
            case -537896591:
                AnonymousClass816 anonymousClass816 = (AnonymousClass816) obj;
                C41681s6 c41681s66 = c52052Sj.A00;
                int i5 = anonymousClass816.A01;
                int i6 = anonymousClass816.A00;
                C57162hE c57162hE6 = A06(c41681s66).A00;
                C169087vL c169087vLA076 = A07(c41681s66);
                C24750yX.A0G(c41681s66, 0);
                C24750yX.A0G(c57162hE6, 3);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger6 = C1GB.getEventTrigger(c41681s66, 245776398, c57162hE6);
                    if (eventTrigger6 != null) {
                        AnonymousClass816 anonymousClass8162 = new AnonymousClass816();
                        anonymousClass8162.A01 = i5;
                        anonymousClass8162.A00 = i6;
                        ca5 = anonymousClass8162;
                        c52052Sj3 = eventTrigger6;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA076 != null && (c37291Hmd = c169087vLA076.A01) != null) {
                    if (i6 < i5) {
                        i6 = i5;
                    }
                    c37291Hmd.setSelection(i5, i6);
                    break;
                }
                break;
            case -430503342:
                C41681s6 c41681s67 = c52052Sj.A00;
                C57162hE c57162hE7 = A06(c41681s67).A00;
                C169087vL c169087vLA077 = A07(c41681s67);
                C24750yX.A0G(c41681s67, 0);
                C24750yX.A0G(c57162hE7, 1);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger7 = C1GB.getEventTrigger(c41681s67, -1521961579, c57162hE7);
                    if (eventTrigger7 != null) {
                        break;
                    }
                } else if (c169087vLA077 != null) {
                    C37291Hmd c37291Hmd10 = c169087vLA077.A01;
                    if (c37291Hmd10 != null) {
                        break;
                    } else {
                        AtomicReference atomicReference = c169087vLA077.A02;
                        if (atomicReference != null) {
                            break;
                        }
                    }
                }
                break;
            case -122250828:
                C207609tD c207609tD = (C207609tD) obj;
                C41681s6 c41681s68 = c52052Sj.A00;
                CharSequence charSequenceAppend = c207609tD.A02;
                int length = c207609tD.A01;
                int i7 = c207609tD.A00;
                boolean z = c207609tD.A03;
                C57162hE c57162hE8 = A06(c41681s68).A00;
                C169087vL c169087vLA078 = A07(c41681s68);
                C18O.A1N(c41681s68, 0, c57162hE8);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger8 = C1GB.getEventTrigger(c41681s68, 1149954935, c57162hE8);
                    if (eventTrigger8 != null) {
                        C207609tD c207609tD2 = new C207609tD();
                        c207609tD2.A02 = charSequenceAppend;
                        c207609tD2.A01 = length;
                        c207609tD2.A00 = i7;
                        c207609tD2.A03 = z;
                        ca5 = c207609tD2;
                        c52052Sj3 = eventTrigger8;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA078 != null) {
                    C37291Hmd c37291Hmd11 = c169087vLA078.A01;
                    if (c37291Hmd11 != null && (text4 = c37291Hmd11.getText()) != null) {
                        text4.replace(length, i7, charSequenceAppend);
                        if (!z) {
                            if (charSequenceAppend != null) {
                                length += charSequenceAppend.length();
                            }
                            c37291Hmd11.setSelection(length);
                            break;
                        }
                    } else {
                        AtomicReference atomicReference2 = c169087vLA078.A02;
                        CharSequence charSequence2 = atomicReference2 != null ? (CharSequence) atomicReference2.get() : null;
                        AtomicReference atomicReference3 = c169087vLA078.A02;
                        if (atomicReference3 != null) {
                            if (charSequence2 != null) {
                                charSequenceAppend = new SpannableStringBuilder().append(charSequence2.subSequence(0, length)).append(charSequenceAppend).append(charSequence2.subSequence(i7, charSequence2.length()));
                            }
                            atomicReference3.set(charSequenceAppend);
                        }
                        AtomicReference atomicReference4 = c169087vLA078.A02;
                        if (atomicReference4 != null && (charSequence = (CharSequence) atomicReference4.get()) != null) {
                            AtomicReference atomicReference5 = c169087vLA078.A04;
                            if (atomicReference5 != null) {
                                atomicReference5.set(charSequence.toString());
                            }
                            AtomicReference atomicReference6 = c169087vLA078.A03;
                            if (atomicReference6 != null) {
                                atomicReference6.set(SpannedString.valueOf(charSequence));
                            }
                        }
                        C2JG c2jg = c169087vLA078.A00;
                        if (c2jg != null) {
                            c2jg.A06(C21769Aa6.A00);
                            break;
                        }
                    }
                }
                break;
            case -50354224:
                C41681s6 c41681s69 = c52052Sj.A00;
                C57162hE c57162hE9 = A06(c41681s69).A00;
                C169087vL c169087vLA079 = A07(c41681s69);
                C24750yX.A0G(c41681s69, 0);
                C24750yX.A0G(c57162hE9, 1);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger9 = C1GB.getEventTrigger(c41681s69, 1514705325, c57162hE9);
                    if (eventTrigger9 != null) {
                        eventTrigger9.A00(new C170887yN(), new Object[0]);
                        break;
                    }
                } else if (c169087vLA079 != null && (c37291Hmd4 = c169087vLA079.A01) != null) {
                    c37291Hmd4.clearFocus();
                    Object systemService = c37291Hmd4.getContext().getSystemService("input_method");
                    if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
                        inputMethodManager.hideSoftInputFromWindow(c37291Hmd4.getWindowToken(), 0);
                        c37291Hmd4.A0F = false;
                        break;
                    }
                }
                break;
            case 663828400:
                C41681s6 c41681s610 = c52052Sj.A00;
                KeyEvent keyEvent = ((C205449os) obj).A00;
                C57162hE c57162hE10 = A06(c41681s610).A00;
                C169087vL c169087vLA0710 = A07(c41681s610);
                AbstractC93754aD.A1K(c41681s610, c57162hE10);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger10 = C1GB.getEventTrigger(c41681s610, 1936034163, c57162hE10);
                    if (eventTrigger10 != null) {
                        C205449os c205449os = new C205449os();
                        c205449os.A00 = keyEvent;
                        ca5 = c205449os;
                        c52052Sj3 = eventTrigger10;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA0710 != null && (c37291Hmd2 = c169087vLA0710.A01) != null) {
                    c37291Hmd2.dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            case 777001128:
                C41681s6 c41681s611 = c52052Sj.A00;
                C57162hE c57162hE11 = A06(c41681s611).A00;
                C169087vL c169087vLA0711 = A07(c41681s611);
                i = 0;
                boolean zA0Q = C24750yX.A0Q(0, c41681s611, c57162hE11);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger11 = C1GB.getEventTrigger(c41681s611, -1952906619, c57162hE11);
                    if (eventTrigger11 != null) {
                        c80c = new C80C();
                        c52052Sj2 = eventTrigger11;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA0711 != null && (c37291Hmd5 = c169087vLA0711.A01) != null) {
                    c37291Hmd5.setCursorVisible(zA0Q);
                    break;
                }
                break;
            case 1008096338:
                C41681s6 c41681s612 = c52052Sj.A00;
                C57162hE c57162hE12 = A06(c41681s612).A00;
                C169087vL c169087vLA0712 = A07(c41681s612);
                C24750yX.A0I(c41681s612, c57162hE12);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger12 = C1GB.getEventTrigger(c41681s612, 1791769327, c57162hE12);
                    if (eventTrigger12 != null) {
                        ca5 = new Ca5();
                        c52052Sj3 = eventTrigger12;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA0712 != null && (c37291Hmd6 = c169087vLA0712.A01) != null && c37291Hmd6.requestFocus()) {
                    Object systemService2 = c37291Hmd6.getContext().getSystemService("input_method");
                    if ((systemService2 instanceof InputMethodManager) && (inputMethodManager2 = (InputMethodManager) systemService2) != null) {
                        if (c37291Hmd6.hasWindowFocus()) {
                            C37291Hmd.A00(inputMethodManager2, c37291Hmd6);
                        } else {
                            c37291Hmd6.A02 = new A8I(inputMethodManager2, c37291Hmd6, 0);
                            c37291Hmd6.getViewTreeObserver().addOnWindowFocusChangeListener(c37291Hmd6.A02);
                        }
                    }
                    try {
                        c37291Hmd6.performAccessibilityAction(64, null);
                        break;
                    } catch (NullPointerException unused) {
                        break;
                    }
                }
                break;
            case 2092727750:
                C41681s6 c41681s613 = c52052Sj.A00;
                CharSequence charSequence3 = ((AnonymousClass815) obj).A00;
                C57162hE c57162hE13 = A06(c41681s613).A00;
                C169087vL c169087vLA0713 = A07(c41681s613);
                C24750yX.A0G(c41681s613, 0);
                C24750yX.A0G(c57162hE13, 2);
                if (!AnonymousClass050.usePrimitiveTextInput) {
                    C52052Sj eventTrigger13 = C1GB.getEventTrigger(c41681s613, 1001269513, c57162hE13);
                    if (eventTrigger13 != null) {
                        AnonymousClass815 anonymousClass815 = new AnonymousClass815();
                        anonymousClass815.A00 = charSequence3;
                        ca5 = anonymousClass815;
                        c52052Sj3 = eventTrigger13;
                        i = 0;
                        c80c = ca5;
                        c52052Sj2 = c52052Sj3;
                        c52052Sj2.A00(c80c, new Object[i]);
                        break;
                    }
                } else if (c169087vLA0713 != null) {
                    AtomicReference atomicReference7 = c169087vLA0713.A02;
                    AtomicReference atomicReference8 = c169087vLA0713.A04;
                    AtomicReference atomicReference9 = c169087vLA0713.A03;
                    AbstractC42311tU.A00();
                    C37291Hmd c37291Hmd12 = c169087vLA0713.A01;
                    if (c37291Hmd12 != null) {
                        c37291Hmd12.setText(charSequence3);
                        Editable text5 = c37291Hmd12.getText();
                        c37291Hmd12.setSelection(text5 != null ? text5.length() : 0);
                        break;
                    } else {
                        if (atomicReference7 != null) {
                            atomicReference7.set(charSequence3);
                        }
                        if (atomicReference8 != null) {
                            atomicReference8.set(charSequence3 != null ? charSequence3.toString() : null);
                        }
                        if (atomicReference9 != null) {
                            atomicReference9.set(charSequence3 != null ? SpannedString.valueOf(charSequence3) : null);
                        }
                        C2JG c2jg2 = c169087vLA0713.A00;
                        if (c2jg2 != null) {
                            c2jg2.A06(C21769Aa6.A00);
                            break;
                        }
                    }
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A0W;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A0O;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
        C52052Sj c52052Sj3 = this.A0a;
        if (c52052Sj3 != null) {
            c52052Sj3.A00 = c41681s6;
            c52052Sj3.A01 = this;
            c44501xT.A02(c52052Sj3);
        }
        C52052Sj c52052Sj4 = this.A0T;
        if (c52052Sj4 != null) {
            c52052Sj4.A00 = c41681s6;
            c52052Sj4.A01 = this;
            c44501xT.A02(c52052Sj4);
        }
        C52052Sj c52052Sj5 = this.A0S;
        if (c52052Sj5 != null) {
            c52052Sj5.A00 = c41681s6;
            c52052Sj5.A01 = this;
            c44501xT.A02(c52052Sj5);
        }
        C52052Sj c52052Sj6 = this.A0Q;
        if (c52052Sj6 != null) {
            c52052Sj6.A00 = c41681s6;
            c52052Sj6.A01 = this;
            c44501xT.A02(c52052Sj6);
        }
        C52052Sj c52052Sj7 = this.A0Z;
        if (c52052Sj7 != null) {
            c52052Sj7.A00 = c41681s6;
            c52052Sj7.A01 = this;
            c44501xT.A02(c52052Sj7);
        }
        C52052Sj c52052Sj8 = this.A0V;
        if (c52052Sj8 != null) {
            c52052Sj8.A00 = c41681s6;
            c52052Sj8.A01 = this;
            c44501xT.A02(c52052Sj8);
        }
        C52052Sj c52052Sj9 = this.A0P;
        if (c52052Sj9 != null) {
            c52052Sj9.A00 = c41681s6;
            c52052Sj9.A01 = this;
            c44501xT.A02(c52052Sj9);
        }
        C52052Sj c52052Sj10 = this.A0X;
        if (c52052Sj10 != null) {
            c52052Sj10.A00 = c41681s6;
            c52052Sj10.A01 = this;
            c44501xT.A02(c52052Sj10);
        }
        C52052Sj c52052Sj11 = this.A0Y;
        if (c52052Sj11 != null) {
            c52052Sj11.A00 = c41681s6;
            c52052Sj11.A01 = this;
            c44501xT.A02(c52052Sj11);
        }
        C52052Sj c52052Sj12 = this.A0U;
        if (c52052Sj12 != null) {
            c52052Sj12.A00 = c41681s6;
            c52052Sj12.A01 = this;
            c44501xT.A02(c52052Sj12);
        }
        C52052Sj c52052Sj13 = this.A0R;
        if (c52052Sj13 != null) {
            c52052Sj13.A00 = c41681s6;
            c52052Sj13.A01 = this;
            c44501xT.A02(c52052Sj13);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C169067vJ) abstractC64162vT).A00 = new C57162hE();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[38];
        boolean zA1X = C18O.A1X(new Object[]{this.A0k, Integer.valueOf(this.A00), true, Boolean.valueOf(this.A0g), Boolean.valueOf(this.A0h), this.A0E, null, null, Integer.valueOf(this.A01), null, this.A0b, this.A0A, Integer.valueOf(this.A02), Integer.valueOf(this.A03), this.A0c, this.A0D, this.A0e, Integer.valueOf(this.A04), this.A0G, null, Integer.valueOf(this.A05), Integer.valueOf(this.A06), this.A0F, Boolean.valueOf(this.A0i), this.A0d, Integer.valueOf(this.A07), this.A0H}, objArr);
        Float fValueOf = Float.valueOf(0.0f);
        System.arraycopy(new Object[]{-7829368, fValueOf, fValueOf, fValueOf, Boolean.valueOf(this.A0j), Integer.valueOf(this.A08), this.A0B, Integer.valueOf(this.A09), Integer.valueOf(zA1X ? 1 : 0), this.A0f, this.A0C}, zA1X ? 1 : 0, objArr, 27, 11);
        return objArr;
    }
}
