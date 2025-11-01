package p000X;

import android.animation.StateListAnimator;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ViewOutlineProvider;
import com.facebook.common.dextricks.Constants;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.2qy */
/* loaded from: classes2.dex */
public final class C61692qy implements InterfaceC75743dY {

    /* renamed from: $t */
    public final int f100$t;
    public final Object A00;
    public final Object A01;

    public C61692qy(Integer num, Object obj, int i) {
        this.f100$t = i;
        C24750yX.A0G(num, 1);
        this.A00 = num;
        this.A01 = obj;
    }

    @NeverInline
    public static C49332Fj A00(Object obj, String str) {
        C24750yX.A0K(obj, str);
        C07260Aa.A04(obj, 1);
        return new C49332Fj((Function1) obj);
    }

    public static C29X A01(C29X c29x, Integer num, Object obj, int i) {
        return new C29X(c29x, new C61692qy(num, obj, i));
    }

    public static String A02(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "ACCESSIBILITY_ROLE";
            case 2:
                return "ACCESSIBILITY_ROLE_DESCRIPTION";
            case 3:
                return "CONTENT_DESCRIPTION";
            case 4:
                return "FOCUS_ORDER";
            case 5:
                return "IMPORTANT_FOR_ACCESSIBILITY";
            case 6:
                return "ON_INITIALIZE_ACCESSIBILITY_EVENT";
            case 7:
                return "ON_INITIALIZE_ACCESSIBILITY_NODE_INFO";
            case 8:
                return "ON_POPULATE_ACCESSIBILITY_EVENT";
            case 9:
                return "ON_POPULATE_ACCESSIBILITY_NODE";
            case 10:
                return "ON_REQUEST_SEND_ACCESSIBILITY_EVENT";
            case 11:
                return "PERFORM_ACCESSIBILITY_ACTION";
            case 12:
                return "SEND_ACCESSIBILITY_EVENT";
            case 13:
                return "SEND_ACCESSIBILITY_EVENT_UNCHECKED";
            case 14:
                return "ON_PERFORM_ACTION_FOR_VIRTUAL_VIEW";
            case 15:
                return "ON_VIRTUAL_VIEW_KEYBOARD_FOCUS_CHANGED";
            case 16:
                return "SCREEN_READER_FOCUSABLE";
            case 17:
                return "MIN_DURATION_BETWEEN_CONTENT_CHANGES";
            case 18:
                return "LABELED_BY";
            case 19:
                return "PANE_TITLE";
            case 20:
                return "LIVE_REGION";
            case 21:
                return "REQUEST_INITIAL_ACCESSIBILITY_FOCUS";
            case 22:
                return "STATE_DESCRIPTION";
            case 23:
                return "CONTAINER_TITLE";
            default:
                return "ACCESSIBILITY_HEADING";
        }
    }

    public static String A03(Integer num) {
        switch (num.intValue()) {
            case 1:
                return "CLICKABLE";
            case 2:
                return "CLIP_CHILDREN";
            case 3:
                return "CLIP_TO_OUTLINE";
            case 4:
                return "DUPLICATE_CHILDREN_STATES";
            case 5:
                return "DUPLICATE_PARENT_STATE";
            case 6:
                return "FOCUSABLE";
            case 7:
                return "FOREGROUND";
            case 8:
                return "ON_CLICK";
            case 9:
                return "ON_FOCUS_CHANGED";
            case 10:
                return "ON_INTERCEPT_TOUCH";
            case 11:
                return "ON_LONG_CLICK";
            case 12:
                return "ON_TOUCH";
            case 13:
                return "OUTLINE_PROVIDER";
            case 14:
                return "SELECTED";
            case 15:
                return "STATE_LIST_ANIMATOR";
            case 16:
                return "TEST_KEY";
            case 17:
                return "TRANSITION_NAME";
            case 18:
                return "WRAP_IN_VIEW";
            case 19:
                return "VIEW_ID";
            case 20:
                return "VIEW_TAG";
            case 21:
                return "VIEW_TAGS";
            case 22:
                return "ENABLED";
            case 23:
                return "KEYBOARD_NAVIGATION_CLUSTER";
            case 24:
                return "ADD_TOUCH_EXCLUSION_ZONE";
            case 25:
                return "TOOLTIP_TEXT";
            case 26:
                return "LAYER_TYPE";
            case 27:
                return "RENDER_EFFECT";
            default:
                return "BACKGROUND";
        }
    }

    @Override // p000X.InterfaceC75743dY
    public void A92(AnonymousClass205 anonymousClass205, C41681s6 c41681s6) {
        switch (this.f100$t) {
            case 0:
                C24750yX.A0G(anonymousClass205, 1);
                switch (((Number) this.A00).intValue()) {
                    case 0:
                        Object obj = this.A01;
                        C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A09 = ((Boolean) obj).booleanValue() ? 1 : 2;
                        break;
                    case 1:
                        Object obj2 = this.A01;
                        C24750yX.A0K(obj2, "null cannot be cast to non-null type kotlin.String");
                        C42051so c42051soA02 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA02.A0H |= 4194304;
                        c42051soA02.A0m = (String) obj2;
                        break;
                    case 2:
                        Object obj3 = this.A01;
                        C24750yX.A0K(obj3, "null cannot be cast to non-null type kotlin.CharSequence");
                        C42051so c42051soA022 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA022.A0H |= 16777216;
                        c42051soA022.A0e = (CharSequence) obj3;
                        break;
                    case 3:
                        Object obj4 = this.A01;
                        C24750yX.A0K(obj4, "null cannot be cast to non-null type kotlin.CharSequence");
                        C42051so c42051soA023 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA023.A0H |= 1;
                        c42051soA023.A0g = (CharSequence) obj4;
                        break;
                    case 4:
                        Object obj5 = this.A01;
                        C24750yX.A0K(obj5, "null cannot be cast to non-null type com.facebook.litho.FocusOrderModel");
                        CTA cta = (CTA) obj5;
                        C24750yX.A0G(cta, 0);
                        C42051so c42051soA024 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA024.A0H |= 34359738368L;
                        c42051soA024.A0a = cta;
                        C42051so c42051soA025 = AnonymousClass205.A02(anonymousClass205);
                        String str = cta.A02;
                        C24750yX.A0G(str, 1);
                        SparseArray sparseArray = c42051soA025.A0I;
                        if (sparseArray == null) {
                            sparseArray = new SparseArray();
                            c42051soA025.A0I = sparseArray;
                        }
                        c42051soA025.A0H |= 4;
                        if (sparseArray != null) {
                            sparseArray.put(R.id._name_removed__res_0x7f0b0524, str);
                            break;
                        }
                        break;
                    case 5:
                        Object obj6 = this.A01;
                        C24750yX.A0K(obj6, "null cannot be cast to non-null type kotlin.Int");
                        int iIntValue = ((Number) obj6).intValue();
                        C2G8 c2g8A01 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A01.A04 |= 1;
                        c2g8A01.A02 = iIntValue;
                        break;
                    case 6:
                        C49332Fj c49332FjA00 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.OnInitializeAccessibilityEventEvent, kotlin.Unit>");
                        C42051so c42051soA026 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA026.A0H |= 128;
                        c42051soA026.A0P = c49332FjA00;
                        break;
                    case 7:
                        Object obj7 = this.A01;
                        C24750yX.A0K(obj7, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.OnInitializeAccessibilityNodeInfoEvent, kotlin.Unit>");
                        C07260Aa.A04(obj7, 1);
                        C49332Fj c49332Fj = new C49332Fj((Function1) obj7);
                        C42051so c42051soA027 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA027.A0H |= 256;
                        c42051soA027.A0Q = c49332Fj;
                        break;
                    case 8:
                        C49332Fj c49332FjA002 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.OnPopulateAccessibilityEventEvent, kotlin.Unit>");
                        C42051so c42051soA028 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA028.A0H |= 512;
                        c42051soA028.A0S = c49332FjA002;
                        break;
                    case 9:
                        C49332Fj c49332FjA003 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.OnPopulateAccessibilityNodeEvent, kotlin.Unit>");
                        C42051so c42051soA029 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA029.A0H |= 536870912;
                        c42051soA029.A0T = c49332FjA003;
                        break;
                    case 10:
                        C49332Fj c49332FjA004 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.OnRequestSendAccessibilityEventEvent, kotlin.Unit>");
                        C42051so c42051soA0210 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0210.A0H |= OdexSchemeArtXdex.STATE_MIXED_ATTEMPTED;
                        c42051soA0210.A0U = c49332FjA004;
                        break;
                    case 11:
                        C49332Fj c49332FjA005 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.PerformAccessibilityActionEvent, kotlin.Unit>");
                        C42051so c42051soA0211 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0211.A0H |= OdexSchemeArtXdex.STATE_DEX2OAT_CLASSPATH_SET;
                        c42051soA0211.A0W = c49332FjA005;
                        break;
                    case 12:
                        C49332Fj c49332FjA006 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.SendAccessibilityEventEvent, kotlin.Unit>");
                        C42051so c42051soA0212 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0212.A0H |= OdexSchemeArtXdex.STATE_PGO_NEEDED;
                        c42051soA0212.A0X = c49332FjA006;
                        break;
                    case 13:
                        C49332Fj c49332FjA007 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.SendAccessibilityEventUncheckedEvent, kotlin.Unit>");
                        C42051so c42051soA0213 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0213.A0H |= OdexSchemeArtXdex.STATE_PGO_ATTEMPTED;
                        c42051soA0213.A0Y = c49332FjA007;
                        break;
                    case 14:
                        C49332Fj c49332FjA008 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.PerformActionForVirtualViewEvent, kotlin.Unit>");
                        C42051so c42051soA0214 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0214.A0H |= 4294967296L;
                        c42051soA0214.A0R = c49332FjA008;
                        break;
                    case 15:
                        C49332Fj c49332FjA009 = A00(this.A01, "null cannot be cast to non-null type kotlin.Function1<com.facebook.litho.VirtualViewKeyboardFocusChangedEvent, kotlin.Unit>");
                        C42051so c42051soA0215 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0215.A0H |= 2147483648L;
                        c42051soA0215.A0V = c49332FjA009;
                        break;
                    case 16:
                        Object obj8 = this.A01;
                        C24750yX.A0K(obj8, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0F = ((Boolean) obj8).booleanValue() ? 1 : 2;
                        break;
                    case 17:
                        Object obj9 = this.A01;
                        C24750yX.A0K(obj9, AbstractC44809L6o.A00(0));
                        C42051so c42051soA0216 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0216.A0H |= 68719476736L;
                        c42051soA0216.A0j = (Long) obj9;
                        break;
                    case 18:
                        Object obj10 = this.A01;
                        C42051so c42051soA0217 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0217.A0H |= 137438953472L;
                        c42051soA0217.A0k = obj10;
                        break;
                    case 19:
                        Object obj11 = this.A01;
                        C24750yX.A0K(obj11, "null cannot be cast to non-null type kotlin.CharSequence");
                        C42051so c42051soA0218 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0218.A0H |= 274877906944L;
                        c42051soA0218.A0d = (CharSequence) obj11;
                        break;
                    case 20:
                        Object obj12 = this.A01;
                        C24750yX.A0K(obj12, "null cannot be cast to non-null type kotlin.Int");
                        C42051so c42051soA0219 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0219.A0H |= 549755813888L;
                        c42051soA0219.A0i = (Integer) obj12;
                        break;
                    case 21:
                        Object obj13 = this.A01;
                        C24750yX.A0K(obj13, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0D = AnonymousClass001.A1U(obj13) ? 1 : 2;
                        break;
                    case 22:
                        CharSequence charSequence = (CharSequence) this.A01;
                        C42051so c42051soA0220 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0220.A0H |= 2199023255552L;
                        c42051soA0220.A0h = charSequence;
                        break;
                    case 23:
                        CharSequence charSequence2 = (CharSequence) this.A01;
                        C42051so c42051soA0221 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0221.A0H |= 4398046511104L;
                        c42051soA0221.A0f = charSequence2;
                        break;
                }
            case 1:
                C24750yX.A0G(anonymousClass205, 1);
                switch (((Number) this.A00).intValue()) {
                    case 0:
                        Object obj14 = this.A01;
                        if (obj14 != null) {
                            anonymousClass205.A0W((C28u) obj14);
                            break;
                        }
                        break;
                    case 1:
                        C1287664v c1287664v = (C1287664v) this.A01;
                        C2G8 c2g8A012 = AnonymousClass205.A01(anonymousClass205);
                        if (c1287664v != null) {
                            c2g8A012.A04 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                            c2g8A012.A08 = c1287664v;
                            break;
                        }
                        break;
                    case 2:
                        Object obj15 = this.A01;
                        C24750yX.A0K(obj15, "null cannot be cast to non-null type com.facebook.yoga.YogaDirection");
                        anonymousClass205.A0K(AbstractC49732Gz.A00((C2H0) obj15));
                        break;
                    case 3:
                        Object obj16 = this.A01;
                        if (obj16 != null) {
                            anonymousClass205.A0X((AnonymousClass277) obj16);
                            break;
                        }
                        break;
                    case 4:
                        Object obj17 = this.A01;
                        if (obj17 != null) {
                            anonymousClass205.A0f((C2GD) obj17);
                            break;
                        }
                        break;
                    case 5:
                        Object obj18 = this.A01;
                        if (obj18 != null) {
                            boolean zA1U = AnonymousClass001.A1U(obj18);
                            C27M c27mA00 = AnonymousClass205.A00(anonymousClass205);
                            c27mA00.A0I |= 268435456;
                            c27mA00.A0X = zA1U;
                            break;
                        }
                        break;
                    case 6:
                        Object obj19 = this.A01;
                        if (obj19 != null) {
                            anonymousClass205.A0g(AnonymousClass001.A1U(obj19));
                            break;
                        }
                        break;
                }
            default:
                C24750yX.A0G(anonymousClass205, 1);
                C49332Fj c49332Fj2 = null;
                switch (((Number) this.A00).intValue()) {
                    case 0:
                        anonymousClass205.A0Q((Drawable) this.A01);
                        break;
                    case 1:
                        Object obj20 = this.A01;
                        C24750yX.A0K(obj20, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0A = ((Boolean) obj20).booleanValue() ? 1 : 2;
                        break;
                    case 2:
                        Object obj21 = this.A01;
                        C24750yX.A0K(obj21, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue = ((Boolean) obj21).booleanValue();
                        C42051so c42051soA0222 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0222.A0H |= 8388608;
                        c42051soA0222.A0p = zBooleanValue;
                        break;
                    case 3:
                        Object obj22 = this.A01;
                        C24750yX.A0K(obj22, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue2 = ((Boolean) obj22).booleanValue();
                        C42051so c42051soA0223 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0223.A0H |= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_FINISHED;
                        c42051soA0223.A0q = zBooleanValue2;
                        break;
                    case 4:
                        Object obj23 = this.A01;
                        C24750yX.A0K(obj23, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zA1U2 = AnonymousClass001.A1U(obj23);
                        C2G8 c2g8A013 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A013.A04 |= Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED;
                        c2g8A013.A0M = zA1U2;
                        break;
                    case 5:
                        Object obj24 = this.A01;
                        C24750yX.A0K(obj24, "null cannot be cast to non-null type kotlin.Boolean");
                        boolean zBooleanValue3 = ((Boolean) obj24).booleanValue();
                        C2G8 c2g8A014 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A014.A04 |= 2;
                        c2g8A014.A0N = zBooleanValue3;
                        break;
                    case 6:
                        Object obj25 = this.A01;
                        C24750yX.A0K(obj25, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0C = ((Boolean) obj25).booleanValue() ? 1 : 2;
                        break;
                    case 7:
                        Drawable drawable = (Drawable) this.A01;
                        C2G8 c2g8A015 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A015.A04 |= 4;
                        c2g8A015.A07 = drawable;
                        break;
                    case 8:
                        Object obj26 = this.A01;
                        if (obj26 != null) {
                            C07260Aa.A04(obj26, 1);
                            c49332Fj2 = new C49332Fj((Function1) obj26);
                        }
                        anonymousClass205.A0U(c49332Fj2);
                        break;
                    case 9:
                        Object obj27 = this.A01;
                        if (obj27 != null) {
                            C07260Aa.A04(obj27, 1);
                            c49332Fj2 = new C49332Fj((Function1) obj27);
                        }
                        C42051so c42051soA0224 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0224.A0H |= 131072;
                        c42051soA0224.A0M = c49332Fj2;
                        break;
                    case 10:
                        Object obj28 = this.A01;
                        if (obj28 != null) {
                            C07260Aa.A04(obj28, 1);
                            c49332Fj2 = new C49332Fj((Function1) obj28);
                        }
                        C42051so c42051soA0225 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0225.A0H |= 262144;
                        c42051soA0225.A0N = c49332Fj2;
                        break;
                    case 11:
                        Object obj29 = this.A01;
                        if (obj29 != null) {
                            C07260Aa.A04(obj29, 1);
                            c49332Fj2 = new C49332Fj((Function1) obj29);
                        }
                        C42051so c42051soA0226 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0226.A0H |= 16;
                        c42051soA0226.A0O = c49332Fj2;
                        break;
                    case 12:
                        Object obj30 = this.A01;
                        if (obj30 != null) {
                            C07260Aa.A04(obj30, 1);
                            c49332Fj2 = new C49332Fj((Function1) obj30);
                        }
                        C42051so c42051soA0227 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0227.A0H |= 32;
                        c42051soA0227.A0Z = c49332Fj2;
                        break;
                    case 13:
                        anonymousClass205.A0S((ViewOutlineProvider) this.A01);
                        break;
                    case 14:
                        Object obj31 = this.A01;
                        C24750yX.A0K(obj31, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0G = ((Boolean) obj31).booleanValue() ? 1 : 2;
                        break;
                    case 15:
                        StateListAnimator stateListAnimator = (StateListAnimator) this.A01;
                        C2G8 c2g8A016 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A016.A04 |= Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
                        c2g8A016.A05 = stateListAnimator;
                        break;
                    case 16:
                        String str2 = (String) this.A01;
                        anonymousClass205.A02 |= 2;
                        anonymousClass205.A09 = str2;
                        break;
                    case 17:
                        AnonymousClass205.A02(anonymousClass205).A0o = (String) this.A01;
                        break;
                    case 18:
                        anonymousClass205.A0A = true;
                        break;
                    case 19:
                        Object obj32 = this.A01;
                        C24750yX.A0K(obj32, "null cannot be cast to non-null type kotlin.Int");
                        int iA01 = AnonymousClass001.A01(obj32);
                        C42051so c42051soA0228 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0228.A0H |= 1073741824;
                        c42051soA0228.A08 = iA01;
                        break;
                    case 20:
                        Object obj33 = this.A01;
                        C42051so c42051soA0229 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0229.A0H |= 2;
                        c42051soA0229.A0l = obj33;
                        break;
                    case 21:
                        Object obj34 = this.A01;
                        C24750yX.A0K(obj34, "null cannot be cast to non-null type android.util.SparseArray<kotlin.Any>");
                        anonymousClass205.A0R((SparseArray) obj34);
                        break;
                    case 22:
                        Object obj35 = this.A01;
                        C24750yX.A0K(obj35, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0B = ((Boolean) obj35).booleanValue() ? 1 : 2;
                        break;
                    case 23:
                        Object obj36 = this.A01;
                        C24750yX.A0K(obj36, "null cannot be cast to non-null type kotlin.Boolean");
                        AnonymousClass205.A02(anonymousClass205).A0E = AnonymousClass001.A1U(obj36) ? 1 : 2;
                        break;
                    case 24:
                        Object obj37 = this.A01;
                        C24750yX.A0K(obj37, "null cannot be cast to non-null type kotlin.Function1<android.graphics.Rect, android.graphics.Rect>");
                        C07260Aa.A04(obj37, 1);
                        C24750yX.A0G(obj37, 0);
                        C2G8 c2g8A017 = AnonymousClass205.A01(anonymousClass205);
                        List listA0t = c2g8A017.A0J;
                        if (listA0t == null) {
                            listA0t = AnonymousClass001.A0t();
                            c2g8A017.A0J = listA0t;
                        }
                        listA0t.add(obj37);
                        break;
                    case 25:
                        String str3 = (String) this.A01;
                        C42051so c42051soA0230 = AnonymousClass205.A02(anonymousClass205);
                        c42051soA0230.A0H |= 8589934592L;
                        c42051soA0230.A0n = str3;
                        break;
                    case 26:
                        Object obj38 = this.A01;
                        C24750yX.A0K(obj38, "null cannot be cast to non-null type kotlin.Pair<kotlin.Int, android.graphics.Paint?>");
                        C03R c03r = (C03R) obj38;
                        int iIntValue2 = ((Number) c03r.first).intValue();
                        Paint paint = (Paint) c03r.second;
                        C2G8 c2g8A018 = AnonymousClass205.A01(anonymousClass205);
                        c2g8A018.A03 = iIntValue2;
                        c2g8A018.A06 = paint;
                        break;
                    case 27:
                        anonymousClass205.A0V((C3CO) this.A01);
                        break;
                }
        }
    }

    public boolean equals(Object obj) {
        int i;
        switch (this.f100$t) {
            case 0:
                if (this == obj) {
                    return true;
                }
                i = 0;
                break;
            case 1:
            default:
                return super.equals(obj);
            case 2:
                if (this == obj) {
                    return true;
                }
                i = 2;
                break;
        }
        if (!(obj instanceof C61692qy)) {
            return false;
        }
        C61692qy c61692qy = (C61692qy) obj;
        return c61692qy.f100$t == i && this.A00 == c61692qy.A00 && C24750yX.areEqual(this.A01, c61692qy.A01);
    }

    public int hashCode() {
        Integer num;
        String strA03;
        switch (this.f100$t) {
            case 0:
                num = (Integer) this.A00;
                strA03 = A02(num);
                break;
            case 1:
            default:
                return super.hashCode();
            case 2:
                num = (Integer) this.A00;
                strA03 = A03(num);
                break;
        }
        return (C18Q.A03(num, strA03) * 31) + AnonymousClass001.A00(this.A01);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0040 A[PHI: r1
      0x0040: PHI (r1v1 java.lang.StringBuilder) = (r1v0 java.lang.StringBuilder), (r1v3 java.lang.StringBuilder) binds: [B:25:0x002b, B:22:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String toString() {
        StringBuilder sbA0k;
        String strA03;
        switch (this.f100$t) {
            case 0:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("AccessibilityStyleItem(field=");
                Integer num = (Integer) this.A00;
                strA03 = num != null ? A02(num) : StrictModeDI.empty;
                sbA0k.append(strA03);
                sbA0k.append(", value=");
                return AnonymousClass001.A0a(this.A01, sbA0k);
            case 1:
            default:
                return super.toString();
            case 2:
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append("ObjectStyleItem(field=");
                Integer num2 = (Integer) this.A00;
                if (num2 != null) {
                    strA03 = A03(num2);
                }
                sbA0k.append(strA03);
                sbA0k.append(", value=");
                return AnonymousClass001.A0a(this.A01, sbA0k);
        }
    }
}
