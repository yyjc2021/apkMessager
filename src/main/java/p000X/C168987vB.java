package p000X;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ActivateText;
import com.facebook.xapp.messaging.composer.text.event.ComposerOnKeyDispatchedEvent;
import com.facebook.xapp.messaging.composer.text.event.LongPressTextInputEvent;
import com.facebook.xapp.messaging.composer.text.event.SelectTextEvent;
import com.facebook.xapp.messaging.composer.text.event.TextFieldHiding;
import com.facebook.xapp.messaging.composer.text.event.TextFieldShowing;
import com.facebook.xapp.messaging.composer.text.event.TextInputTouchedEvent;
import com.facebook.xapp.messaging.composer.text.event.TextTabSelectedEvent;
import dalvik.annotation.optimization.NeverInline;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7vB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C168987vB extends AbstractC63432tz {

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
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A09;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0A;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0B;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0C;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0D;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0E;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public int A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ColorStateList A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InputFilter A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ActionMode.Callback A0K;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A0L;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0M;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0N;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0O;

    @Comparable(type = 10)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C1GB A0P;
    public C89744Gn A0Q;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0R;

    @Comparable(type = 12)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C89744Gn A0S;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52052Sj A0T;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0U;
    public C52052Sj A0V;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52052Sj A0W;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52052Sj A0X;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0Y;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52052Sj A0Z;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0a;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0b;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0c;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C52052Sj A0d;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C52052Sj A0e;
    public C52052Sj A0f;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CharSequence A0g;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.STRING)
    public String A0h;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0i;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE, varArg = "textWatcher")
    public List A0j;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0k;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0l;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0m;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0n;
    public static final ColorStateList A0p = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{-16777216});
    public static final ColorStateList A0o = new ColorStateList(new int[][]{new int[]{R.attr.state_enabled}}, new int[]{-8091765});

    public C168987vB() {
        super("TextFieldComponent");
        this.A00 = 2132344837;
        this.A01 = C01882._name_removed__res_0x7f190004;
        this.A02 = C01882._name_removed__res_0x7f19007e;
        this.A0h = "";
        this.A03 = 1073741830;
        this.A04 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        this.A0l = true;
        this.A0G = A0o;
        this.A0i = "";
        this.A05 = 2132344837;
        this.A07 = -1;
        this.A0A = C01882._name_removed__res_0x7f19002f;
        this.A0H = A0p;
        this.A0B = C01882._name_removed__res_0x7f19001b;
        this.A0C = C01882._name_removed__res_0x7f19001b;
        this.A0D = C01882._name_removed__res_0x7f190004;
        this.A0E = C01882._name_removed__res_0x7f190004;
        this.A0F = C01882._name_removed__res_0x7f19007e;
        this.A0j = Collections.emptyList();
    }

    public static C89744Gn A05(C41681s6 c41681s6) {
        C1GB c1gb = c41681s6.A02;
        if (c1gb == null) {
            return null;
        }
        return ((C168987vB) c1gb).A0Q;
    }

    public static void A06(C89744Gn c89744Gn, ComposerEvent composerEvent) {
        C170877yM c170877yM = new C170877yM();
        c170877yM.A00 = composerEvent;
        c89744Gn.A00(c170877yM);
    }

    @NeverInline
    public static final boolean A07(View view, C41681s6 c41681s6) {
        boolean zA0Q = C24750yX.A0Q(0, c41681s6, view);
        C89744Gn c89744GnA05 = A05(c41681s6);
        if (c89744GnA05 == null) {
            return false;
        }
        LongPressTextInputEvent longPressTextInputEvent = new LongPressTextInputEvent();
        longPressTextInputEvent.A00 = view;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A06(c89744GnA05, longPressTextInputEvent);
        return zA0Q;
    }

    @Override // p000X.AbstractC63432tz
    public C45111yW A0k(C41681s6 c41681s6, C45111yW c45111yW) {
        C45111yW c45111yWA00 = AbstractC45101yV.A00(c45111yW);
        c45111yWA00.A03(C53582a8.class, new C53582a8(195771409088126L));
        return c45111yWA00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0044, code lost:
    
        if (r1 != null) goto L15;
     */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0l(C89744Gn c89744Gn, Object obj) {
        boolean zA07;
        C89744Gn c89744GnA05;
        ComposerEvent selectTextEvent;
        C89744Gn c89744GnA052;
        ComposerEvent composerEvent;
        switch (c89744Gn.A01) {
            case -1932591986:
                C41681s6 c41681s6 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s6, 0);
                c89744GnA052 = A05(c41681s6);
                if (c89744GnA052 != null) {
                    composerEvent = TextFieldHiding.A03;
                    A06(c89744GnA052, composerEvent);
                    break;
                }
                break;
            case -1351902487:
                C41681s6 c41681s62 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s62, 0);
                c89744GnA052 = A05(c41681s62);
                if (c89744GnA052 != null) {
                    A06(c89744GnA052, ActivateText.A04);
                    composerEvent = TextTabSelectedEvent.A03;
                    A06(c89744GnA052, composerEvent);
                    break;
                }
                break;
            case -1106403041:
                C123565ri c123565ri = (C123565ri) obj;
                C41681s6 c41681s63 = c89744Gn.A00.A00;
                View view = c123565ri.A00;
                boolean z = c123565ri.A01;
                C24750yX.A0G(c41681s63, 0);
                C24750yX.A0G(view, 1);
                if (z) {
                    c89744GnA052 = A05(c41681s63);
                    break;
                }
                break;
            case -1048037474:
                C1GB.A04(c89744Gn, obj);
                break;
            case -58611833:
                C127395zN c127395zN = (C127395zN) obj;
                C41681s6 c41681s64 = c89744Gn.A00.A00;
                int i = c127395zN.A01;
                int i2 = c127395zN.A00;
                C24750yX.A0G(c41681s64, 0);
                c89744GnA05 = A05(c41681s64);
                if (c89744GnA05 != null) {
                    selectTextEvent = new SelectTextEvent(i, i2);
                    A06(c89744GnA05, selectTextEvent);
                    break;
                }
                break;
            case 71235917:
                zA07 = A07(((C208549vb) obj).A00, c89744Gn.A00.A00);
                break;
            case 1719579098:
                C112665Pu c112665Pu = (C112665Pu) obj;
                C1GF c1gf = c89744Gn.A00;
                C4AQ c4aq = c1gf.A01;
                C41681s6 c41681s65 = c1gf.A00;
                View view2 = c112665Pu.A01;
                MotionEvent motionEvent = c112665Pu.A00;
                C168987vB c168987vB = (C168987vB) c4aq;
                FbUserSession fbUserSession = c168987vB.A0L;
                C89744Gn c89744Gn2 = c168987vB.A0S;
                C24750yX.A0G(c41681s65, 0);
                C24750yX.A0G(view2, 1);
                C24750yX.A0G(motionEvent, 2);
                C24750yX.A0G(fbUserSession, 3);
                if (motionEvent.getAction() == 0 && c89744Gn2 != null) {
                    c89744Gn2.A00(new Object());
                }
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342163894073836481L)) {
                    int action = motionEvent.getAction() & 255;
                    ViewParent parent = view2.getParent();
                    if (action == 1) {
                        parent.requestDisallowInterceptTouchEvent(false);
                    } else {
                        parent.requestDisallowInterceptTouchEvent(true);
                    }
                }
                C89744Gn c89744GnA053 = A05(c41681s65);
                if (c89744GnA053 != null) {
                    A06(c89744GnA053, new TextInputTouchedEvent(motionEvent.getAction()));
                }
                zA07 = false;
                break;
            case 1803022739:
                C41681s6 c41681s66 = c89744Gn.A00.A00;
                C24750yX.A0G(c41681s66, 0);
                c89744GnA05 = A05(c41681s66);
                if (c89744GnA05 != null) {
                    selectTextEvent = TextFieldShowing.A03;
                    A06(c89744GnA05, selectTextEvent);
                    break;
                }
                break;
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public C1GB A0m(C41681s6 c41681s6) throws Resources.NotFoundException {
        float dimension;
        float dimension2;
        AnonymousClass260 anonymousClass260A0I = c41681s6.A05;
        if (anonymousClass260A0I == null) {
            anonymousClass260A0I = c41681s6.A0I();
        }
        C169007vD c169007vD = (C169007vD) anonymousClass260A0I.A00();
        FbUserSession fbUserSession = this.A0L;
        C52052Sj c52052Sj = this.A0Y;
        C52052Sj c52052Sj2 = this.A0e;
        C52052Sj c52052Sj3 = this.A0a;
        C52052Sj c52052Sj4 = this.A0b;
        C52052Sj c52052Sj5 = this.A0c;
        C52052Sj c52052Sj6 = this.A0U;
        boolean z = this.A0k;
        int i = this.A01;
        ActionMode.Callback callback = this.A0K;
        ActionMode.Callback callback2 = this.A0J;
        C89744Gn c89744Gn = this.A0R;
        C52052Sj c52052Sj7 = this.A0T;
        C52052Sj c52052Sj8 = this.A0W;
        C52052Sj c52052Sj9 = this.A0d;
        C52052Sj c52052Sj10 = this.A0Z;
        C52052Sj c52052Sj11 = this.A0X;
        CharSequence charSequence = this.A0g;
        int i2 = this.A04;
        int i3 = this.A03;
        String str = this.A0i;
        boolean z2 = this.A0l;
        C1GB c1gb = this.A0O;
        C1GB c1gb2 = this.A0P;
        C1GB c1gb3 = this.A0M;
        String str2 = this.A0h;
        ColorStateList colorStateList = this.A0H;
        ColorStateList colorStateList2 = this.A0G;
        int i4 = this.A0C;
        int i5 = this.A0B;
        int i6 = this.A0E;
        List list = this.A0j;
        int i7 = this.A0F;
        InputFilter inputFilter = this.A0I;
        boolean z3 = this.A0n;
        int i8 = this.A00;
        boolean z4 = this.A0m;
        int i9 = this.A0D;
        int i10 = this.A06;
        C1GB c1gb4 = this.A0N;
        final String strA0O = c41681s6.A0O();
        final int i11 = this.A07;
        final int i12 = this.A02;
        final int i13 = this.A0A;
        final int i14 = this.A09;
        final int i15 = this.A08;
        Object obj = new Object(strA0O, i11, i12, i13, i14, i15) { // from class: X.7vE
            public final int A00;
            public final int A01;
            public final int A02;
            public final int A03;
            public final int A04;
            public final String A05;

            {
                this.A05 = strA0O;
                this.A01 = i11;
                this.A00 = i12;
                this.A04 = i13;
                this.A03 = i14;
                this.A02 = i15;
            }

            public boolean equals(Object obj2) {
                if (this != obj2) {
                    if (obj2 != null && (obj2 instanceof C169017vE)) {
                        C169017vE c169017vE = (C169017vE) obj2;
                        if (!C24750yX.areEqual(this.A05, c169017vE.A05) || this.A01 != c169017vE.A01 || this.A00 != c169017vE.A00 || this.A04 != c169017vE.A04 || this.A03 != c169017vE.A03 || this.A02 != c169017vE.A02) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return Arrays.hashCode(new Object[]{this.A05, Integer.valueOf(this.A01), null, Integer.valueOf(this.A00), Integer.valueOf(this.A04), Integer.valueOf(this.A03), Integer.valueOf(this.A02), getClass()});
            }
        };
        Drawable drawable = (Drawable) c41681s6.A0N(obj, strA0O, 0);
        Drawable drawable2 = drawable;
        if (drawable == null) {
            int iA03 = this.A07;
            int i16 = this.A02;
            int i17 = this.A0A;
            int i18 = this.A09;
            int i19 = this.A08;
            C41731sB c41731sB = c41681s6.A0E;
            C24750yX.A0C(c41731sB);
            float fA05 = c41731sB.A05(i16);
            float[] fArr = new float[8];
            int i20 = 0;
            do {
                fArr[i20] = fA05;
                i20++;
            } while (i20 < 8);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadii(fArr);
            gradientDrawable.setShape(0);
            if (iA03 == -1) {
                iA03 = C41601rw.A02.A03(c41681s6.A0C, EnumC41571rt.A0K);
            }
            gradientDrawable.setColor(iA03);
            if (i18 <= 0 || i19 <= 0) {
                gradientDrawable.setStroke(c41731sB.A05(i17), C41601rw.A02.A03(c41681s6.A0C, EnumC41571rt.A0E));
            } else {
                int iA05 = c41731sB.A05(i17);
                int iA032 = C41601rw.A02.A03(c41681s6.A0C, EnumC41571rt.A2G);
                AbstractC41691s7 abstractC41691s7 = c41731sB.A03;
                C41721sA c41721sA = ((C41711s9) abstractC41691s7).A00;
                Number number = (Number) c41721sA.A03(Integer.valueOf(i18));
                if (number != null) {
                    dimension = number.floatValue();
                } else {
                    dimension = c41731sB.A02.getDimension(i18);
                    abstractC41691s7.A00(i18, Float.valueOf(dimension));
                }
                Number number2 = (Number) c41721sA.A03(Integer.valueOf(i19));
                if (number2 != null) {
                    dimension2 = number2.floatValue();
                } else {
                    dimension2 = c41731sB.A02.getDimension(i19);
                    abstractC41691s7.A00(i19, Float.valueOf(dimension2));
                }
                gradientDrawable.setStroke(iA05, iA032, dimension, dimension2);
            }
            c41681s6.A0U(obj, gradientDrawable, strA0O, 0);
            drawable2 = gradientDrawable;
        }
        final String strA0O2 = c41681s6.A0O();
        final boolean z5 = this.A0m;
        final int i21 = this.A02;
        Object obj2 = new Object(strA0O2, z5, i21) { // from class: X.7vF
            public final int A00;
            public final String A01;
            public final boolean A02;

            {
                this.A01 = strA0O2;
                this.A02 = z5;
                this.A00 = i21;
            }

            public boolean equals(Object obj3) {
                if (this != obj3) {
                    if (obj3 != null && (obj3 instanceof C169027vF)) {
                        C169027vF c169027vF = (C169027vF) obj3;
                        if (!C24750yX.areEqual(this.A01, c169027vF.A01) || this.A02 != c169027vF.A02 || this.A00 != c169027vF.A00) {
                        }
                    }
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return AbstractC165637oT.A07(this, this.A01, Boolean.valueOf(this.A02), Integer.valueOf(this.A00));
            }
        };
        ViewOutlineProvider c37255Hlw = (ViewOutlineProvider) c41681s6.A0N(obj2, strA0O2, 1);
        if (c37255Hlw == null) {
            c37255Hlw = !this.A0m ? null : new C37255Hlw(c41681s6.A0E.A05(this.A02));
            c41681s6.A0U(obj2, c37255Hlw, strA0O2, 1);
        }
        C57162hE c57162hE = c169007vD.A00;
        C89744Gn c89744GnA06 = null;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c52052Sj, 2);
        C24750yX.A0G(c52052Sj2, 3);
        C24750yX.A0G(c52052Sj3, 4);
        C24750yX.A0G(c52052Sj4, 5);
        C24750yX.A0G(c52052Sj5, 6);
        C24750yX.A0G(c52052Sj6, 7);
        C24750yX.A0G(str, 22);
        C24750yX.A0G(colorStateList, 29);
        C24750yX.A0G(colorStateList2, 30);
        C24750yX.A0G(c57162hE, 47);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A1Q(drawable2);
        c26uA01.A2G(z4);
        c26uA01.A1T(c37255Hlw);
        C28u c28u = C28u.STRETCH;
        c26uA01.A2R(c28u);
        c26uA01.A0Y(0.0f);
        C2GO c2goA00 = C2GL.A00(c41681s6);
        c2goA00.A2P(c1gb3);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.VERTICAL;
        c2goA00.A21(anonymousClass277, i8);
        c26uA01.A2P(c2goA00.A2N());
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0Y(1.0f);
        anonymousClass273A01.A2R(C28u.FLEX_END);
        C2GO c2goA002 = C2GL.A00(c41681s6);
        c2goA002.A2P(c1gb);
        c2goA002.A0Y(0.0f);
        c2goA002.A0Z(1.0f);
        c2goA002.A21(anonymousClass277, i);
        c2goA002.A21(AnonymousClass277.LEFT, i);
        anonymousClass273A01.A2P(c2goA002.A2N());
        anonymousClass273A01.A2P(c1gb4);
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A012.A1o(c28u);
        anonymousClass273A012.A0h(0.0f);
        anonymousClass273A012.A0Y(1.0f);
        anonymousClass273A012.A0Z(1000.0f);
        C169057vI c169057vIA05 = C169037vG.A05(c41681s6, 0);
        c169057vIA05.A0Y(1.0f);
        c169057vIA05.A17(2132033949);
        c169057vIA05.A15(0);
        C169037vG c169037vG = c169057vIA05.A01;
        c169037vG.A0O = c52052Sj7;
        c169037vG.A0Q = c52052Sj8;
        C1GE c1ge = C1GE.A03;
        c169057vIA05.A1a(c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, -1351902487));
        c169057vIA05.A01.A0D = null;
        c169057vIA05.A1b(c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, -1106403041));
        c169057vIA05.A1m(c57162hE);
        c169057vIA05.A2X(str2);
        c169057vIA05.A01.A08 = i10;
        c169057vIA05.A2S(colorStateList2);
        c169057vIA05.A2U(inputFilter);
        c169057vIA05.A2Y(charSequence);
        C169037vG c169037vG2 = c169057vIA05.A01;
        c169037vG2.A04 = i2;
        c169037vG2.A02 = i3;
        c169037vG2.A0d = str;
        c169037vG2.A0i = z2;
        c169037vG2.A0E = z ? null : TextUtils.TruncateAt.END;
        if (z3) {
            c89744GnA06 = c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, 71235917);
        }
        c169057vIA05.A1g(c89744GnA06);
        c169057vIA05.A1f(c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, -1932591986));
        c169057vIA05.A29("ComposerTextInput");
        c169057vIA05.A2A("ComposerTextInput");
        c169057vIA05.A21(AnonymousClass277.START, i4);
        c169057vIA05.A21(AnonymousClass277.END, i5);
        c169057vIA05.A21(anonymousClass277, i6);
        C169037vG c169037vG3 = c169057vIA05.A01;
        c169037vG3.A0H = callback;
        c169037vG3.A0G = callback2;
        c169057vIA05.A2R(z ? 6 : 1);
        c169037vG3.A0J = c89744Gn;
        c169057vIA05.A01.A0N = new C49332Fj(new C186588qH(c41681s6, 14));
        c169057vIA05.A01.A0L = c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, -58611833);
        c169057vIA05.A1i(c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, 1719579098));
        c169057vIA05.A2T(colorStateList);
        c169057vIA05.A01.A09 = c169057vIA05.A02.A05(i7);
        c169057vIA05.A2a(list);
        C169037vG c169037vG4 = c169057vIA05.A01;
        c169037vG4.A0S = c52052Sj;
        c169037vG4.A0Z = c52052Sj2;
        c169037vG4.A0X = c52052Sj5;
        c169037vG4.A0V = c52052Sj3;
        c169037vG4.A0W = c52052Sj4;
        c169037vG4.A0P = c52052Sj6;
        c169037vG4.A0Y = c52052Sj9;
        c169037vG4.A0U = c52052Sj10;
        c169037vG4.A0R = c52052Sj11;
        c169057vIA05.A1l(c41681s6.A06(c1ge, C168987vB.class, "TextFieldComponent", null, 1803022739));
        anonymousClass273A012.A2P(c169057vIA05.A2O());
        anonymousClass273A01.A2P(anonymousClass273A012.A00);
        C2GD c2gd = C2GD.RELATIVE;
        C2GO c2goA003 = C2GL.A00(c41681s6);
        c2goA003.A2P(c1gb2);
        c2goA003.A0Y(0.0f);
        c2goA003.A0Z(0.0f);
        c2goA003.A21(AnonymousClass277.ALL, i);
        c2goA003.A25(c2gd);
        anonymousClass273A01.A2P(c2goA003.A2N());
        c26uA01.A2P(anonymousClass273A01.A00);
        c26uA01.A1z(anonymousClass277, i9);
        return c26uA01.A00;
    }

    @Override // p000X.AbstractC63432tz
    public /* bridge */ /* synthetic */ AbstractC64162vT A0n() {
        return new C169007vD();
    }

    @Override // p000X.AbstractC63432tz
    public Object A0o(C52052Sj c52052Sj, Object obj, Object[] objArr) {
        int i = c52052Sj.A02;
        if (i == -1835636235) {
            C41681s6 c41681s6 = c52052Sj.A00;
            KeyEvent keyEvent = ((C205449os) obj).A00;
            C89744Gn c89744GnA05 = A05(c41681s6);
            if (c89744GnA05 != null && keyEvent != null) {
                ComposerOnKeyDispatchedEvent composerOnKeyDispatchedEvent = new ComposerOnKeyDispatchedEvent();
                composerOnKeyDispatchedEvent.A00 = keyEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A06(c89744GnA05, composerOnKeyDispatchedEvent);
            }
        } else if (i == -18567104) {
            throw AnonymousClass001.A0R("tooltip");
        }
        return null;
    }

    @Override // p000X.AbstractC63432tz
    public void A0q(C41681s6 c41681s6, C44501xT c44501xT) {
        C52052Sj c52052Sj = this.A0f;
        if (c52052Sj != null) {
            c52052Sj.A00 = c41681s6;
            c52052Sj.A01 = this;
            c44501xT.A02(c52052Sj);
        }
        C52052Sj c52052Sj2 = this.A0V;
        if (c52052Sj2 != null) {
            c52052Sj2.A00 = c41681s6;
            c52052Sj2.A01 = this;
            c44501xT.A02(c52052Sj2);
        }
    }

    @Override // p000X.AbstractC63432tz
    public void A0w(C41681s6 c41681s6, AbstractC64162vT abstractC64162vT) {
        ((C169007vD) abstractC64162vT).A00 = new C57162hE();
    }

    @Override // p000X.AbstractC63432tz
    public boolean A0y() {
        return true;
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        Object[] objArr = new Object[51];
        System.arraycopy(new Object[]{this.A0Z, this.A0a, this.A0b, Integer.valueOf(this.A05), this.A0P, this.A0K, this.A0c, this.A0d, this.A0e, Boolean.valueOf(this.A0m), Boolean.valueOf(this.A0n), Integer.valueOf(this.A06), Integer.valueOf(this.A07), Integer.valueOf(this.A08), Integer.valueOf(this.A09), Integer.valueOf(this.A0A), this.A0H, null, Integer.valueOf(this.A0B), Integer.valueOf(this.A0C), Integer.valueOf(this.A0D), Integer.valueOf(this.A0E), Integer.valueOf(this.A0F), this.A0j}, C18O.A1X(new Object[]{this.A0M, Integer.valueOf(this.A00), Integer.valueOf(this.A01), null, this.A0T, this.A0N, Integer.valueOf(this.A02), this.A0U, null, this.A0L, this.A0W, this.A0X, this.A0Y, this.A0h, Integer.valueOf(this.A03), this.A0g, this.A0R, this.A0I, Integer.valueOf(this.A04), this.A0J, Boolean.valueOf(this.A0k), this.A0O, this.A0S, 6, Boolean.valueOf(this.A0l), this.A0G, this.A0i}, objArr) ? 1 : 0, objArr, 27, 24);
        return objArr;
    }

    @Override // p000X.C1GB
    public /* bridge */ /* synthetic */ C1GB makeShallowCopy() {
        C168987vB c168987vB = (C168987vB) super.makeShallowCopy();
        C1GB c1gb = c168987vB.A0M;
        c168987vB.A0M = c1gb != null ? c1gb.makeShallowCopy() : null;
        C1GB c1gb2 = c168987vB.A0N;
        c168987vB.A0N = c1gb2 != null ? c1gb2.makeShallowCopy() : null;
        C1GB c1gb3 = c168987vB.A0O;
        c168987vB.A0O = c1gb3 != null ? c1gb3.makeShallowCopy() : null;
        C1GB c1gb4 = c168987vB.A0P;
        c168987vB.A0P = c1gb4 != null ? c1gb4.makeShallowCopy() : null;
        return c168987vB;
    }
}
