package p000X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.smartcapture.logging.SmartCaptureQpl;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6T5 */
/* loaded from: classes4.dex */
public final class C6T5 {
    public InterfaceC164267lr A00;
    public String A01;
    public C1288265b A02;
    public final FbUserSession A03;
    public final C0M4 A04;
    public final C6T7 A05;
    public final C114775aW A06;
    public final FbSharedPreferences A07;
    public final Map A08;
    public final Map A09;
    public final Context A0A;
    public final C0Js A0B;
    public final C0M4 A0C;
    public final InterfaceC162357ib A0D;
    public final C51X A0E;
    public final C113465Tw A0F;

    public C6T5(FbUserSession fbUserSession, Context context) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A0A = context;
        this.A03 = fbUserSession;
        this.A09 = new HashMap();
        this.A08 = new LinkedHashMap();
        C187688sL c187688sL = new C187688sL(this, 2);
        this.A0D = c187688sL;
        C114775aW c114775aW = (C114775aW) C272118f.A01(68226);
        C0Js c0Js = (C0Js) C272118f.A01(65750);
        C51X c51x = (C51X) C272118f.A01(68224);
        C113465Tw c113465Tw = (C113465Tw) AbstractC272018e.A05(49282);
        FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
        this.A0C = AbstractC29061Hl.A02(fbUserSession, 67751);
        this.A04 = AbstractC29061Hl.A02(fbUserSession, 67623);
        this.A06 = c114775aW;
        this.A0B = c0Js;
        this.A0E = c51x;
        this.A0F = c113465Tw;
        this.A07 = fbSharedPreferences;
        this.A05 = new C6T7(c187688sL, C6T6.A00);
    }

    public static final void A00(View view, C6T5 c6t5) {
        float f;
        float f2;
        String str;
        if (c6t5.A01 != null) {
            if (view != null) {
                view.setPressed(false);
            }
            Object obj = c6t5.A09.get(c6t5.A01);
            if (obj == null) {
                throw AnonymousClass001.A0O();
            }
            C208169uS c208169uS = (C208169uS) obj;
            float f3 = (float) (c208169uS.A07 ? c208169uS.A04 : c208169uS.A05).A09.A00;
            Integer num = f3 <= 0.37f ? C0RG.A01 : f3 <= 0.65f ? C0RG.A0C : C0RG.A0N;
            String strA01 = C7BV.A01(num);
            C24750yX.A0G(num, 1);
            C113475Ty c113475Ty = c208169uS.A04;
            float f4 = (float) c113475Ty.A09.A00;
            C113475Ty c113475Ty2 = c208169uS.A05;
            c113475Ty2.A06(f4);
            int iIntValue = num.intValue();
            switch (iIntValue) {
                case 1:
                    f = 3.0f;
                    break;
                case 2:
                    f = 5.0f;
                    break;
                default:
                    f = 7.0f;
                    break;
            }
            c113475Ty2.A08(f);
            c113475Ty2.A07(C7BV.A00(num));
            C113475Ty c113475Ty3 = c208169uS.A03;
            switch (iIntValue) {
                case 1:
                    f2 = -1.0f;
                    break;
                case 2:
                    f2 = -2.0f;
                    break;
                default:
                    f2 = -3.0f;
                    break;
            }
            c113475Ty3.A08(f2);
            c208169uS.A07 = false;
            c113475Ty.A02();
            if (iIntValue != 1) {
                C114775aW c114775aW = c6t5.A06;
                if (iIntValue != 2) {
                    C114775aW.A01(c114775aW, AbstractC165597oP.A00(188), 0.25f);
                    str = "large";
                } else {
                    C114775aW.A01(c114775aW, AbstractC165597oP.A00(189), 0.25f);
                    str = SmartCaptureQpl.ANNOTATION_KEY_MEDIUM;
                }
                C18N.A1I(c6t5.A07.edit(), C1DM.A23, true);
            } else {
                C114775aW.A01(c6t5.A06, "hot_like_small", 0.25f);
                str = "small";
            }
            C1288265b c1288265b = c6t5.A02;
            if (c1288265b != null) {
                c1288265b.A06();
            }
            Object obj2 = c6t5.A08.get(c6t5.A01);
            C24750yX.A0F(obj2);
            String str2 = ((C8ZL) obj2).A00.A03;
            String str3 = c6t5.A01;
            InterfaceC164267lr interfaceC164267lr = c6t5.A00;
            if (interfaceC164267lr != null) {
                if (str3 == null) {
                    throw AnonymousClass001.A0P(AbstractC165597oP.A00(61));
                }
                C7RM c7rm = new C7RM();
                c7rm.A00 = str;
                c7rm.A01 = str2;
                c7rm.A02 = strA01;
                c7rm.A03 = str3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC164267lr.C8Z(c7rm);
            }
            c6t5.A01 = null;
        }
    }

    public static void A01(View view, C6T5 c6t5, boolean z) {
        view.setPressed(z);
        A02(c6t5, ((C200999gC) c6t5.A04.get()).A00(c6t5.A05.A00));
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C6T5 c6t5, C209429xY c209429xY) {
        String strValueOf = String.valueOf(c6t5.A0E.A02());
        C8ZL c8zl = new C8ZL();
        c8zl.A00 = c209429xY;
        c8zl.A01 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c6t5.A08.put(strValueOf, c8zl);
        c6t5.A01 = strValueOf;
        C114775aW c114775aW = c6t5.A06;
        final FbUserSession fbUserSession = c6t5.A03;
        c6t5.A02 = C114775aW.A01(c114775aW, AbstractC165597oP.A00(187), 0.09f);
        C113465Tw c113465Tw = c6t5.A0F;
        C0Js c0Js = c6t5.A0B;
        C18O.A1M(c113465Tw, 3, c0Js);
        final C208169uS c208169uS = new C208169uS();
        c208169uS.A06 = strValueOf;
        c208169uS.A00 = c0Js;
        final int i = 0;
        HU3 hu3 = new HU3(fbUserSession, c208169uS, i) { // from class: X.9Us

            /* renamed from: $t */
            public final int f701$t;
            public final Object A00;
            public final Object A01;

            {
                this.f701$t = i;
                this.A01 = c208169uS;
                this.A00 = fbUserSession;
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty) {
                C208169uS c208169uS2;
                C206169qD c206169qD;
                if (this.f701$t == 0 && (c206169qD = (c208169uS2 = (C208169uS) this.A01).A01) != null && c208169uS2.A05.A0C() && c208169uS2.A03.A0C()) {
                    String str = c208169uS2.A06;
                    C24750yX.A0G(str, 0);
                    C6T5.A04(c206169qD.A00, str);
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                int i2 = this.f701$t;
                C208169uS c208169uS2 = (C208169uS) this.A01;
                if (i2 == 0 || c208169uS2.A04.A09.A00 <= 0.800000011920929d) {
                    C1923394t c1923394t = c208169uS2.A02;
                    if (c1923394t != null) {
                        c1923394t.A00(c208169uS2);
                        return;
                    }
                    return;
                }
                C206169qD c206169qD = c208169uS2.A01;
                if (c206169qD != null) {
                    String str = c208169uS2.A06;
                    C24750yX.A0G(str, 0);
                    C6T5 c6t52 = c206169qD.A00;
                    if (c6t52.A01 != null) {
                        C114775aW.A01(c6t52.A06, "hot_like_timeout", 0.25f);
                    }
                    C6T5.A03(c6t52, str);
                }
            }
        };
        final int i2 = 1;
        HU3 hu32 = new HU3(fbUserSession, c208169uS, i2) { // from class: X.9Us

            /* renamed from: $t */
            public final int f701$t;
            public final Object A00;
            public final Object A01;

            {
                this.f701$t = i2;
                this.A01 = c208169uS;
                this.A00 = fbUserSession;
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVW(C113475Ty c113475Ty) {
                C208169uS c208169uS2;
                C206169qD c206169qD;
                if (this.f701$t == 0 && (c206169qD = (c208169uS2 = (C208169uS) this.A01).A01) != null && c208169uS2.A05.A0C() && c208169uS2.A03.A0C()) {
                    String str = c208169uS2.A06;
                    C24750yX.A0G(str, 0);
                    C6T5.A04(c206169qD.A00, str);
                }
            }

            @Override // p000X.HU3, p000X.InterfaceC164477mF
            public void CVa(C113475Ty c113475Ty) {
                int i22 = this.f701$t;
                C208169uS c208169uS2 = (C208169uS) this.A01;
                if (i22 == 0 || c208169uS2.A04.A09.A00 <= 0.800000011920929d) {
                    C1923394t c1923394t = c208169uS2.A02;
                    if (c1923394t != null) {
                        c1923394t.A00(c208169uS2);
                        return;
                    }
                    return;
                }
                C206169qD c206169qD = c208169uS2.A01;
                if (c206169qD != null) {
                    String str = c208169uS2.A06;
                    C24750yX.A0G(str, 0);
                    C6T5 c6t52 = c206169qD.A00;
                    if (c6t52.A01 != null) {
                        C114775aW.A01(c6t52.A06, "hot_like_timeout", 0.25f);
                    }
                    C6T5.A03(c6t52, str);
                }
            }
        };
        C113475Ty c113475Ty = new C113475Ty(c113465Tw);
        c113475Ty.A09(C208169uS.A0C);
        c113475Ty.A0A(hu3);
        c208169uS.A05 = c113475Ty;
        C113475Ty c113475Ty2 = new C113475Ty(c113465Tw);
        c113475Ty2.A09(C208169uS.A0A);
        c113475Ty2.A0A(hu3);
        c208169uS.A03 = c113475Ty2;
        C113475Ty c113475Ty3 = new C113475Ty(c113465Tw);
        c113475Ty3.A09(C208169uS.A0B);
        c113475Ty3.A0A(hu32);
        c208169uS.A04 = c113475Ty3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        String str = c209429xY.A02;
        if (str == null || str.length() == 0) {
            c208169uS.A09 = c209429xY.A01 != null;
        } else {
            C146096ru c146096ru = (C146096ru) c6t5.A0C.get();
            String str2 = c209429xY.A03;
            ConcurrentHashMap concurrentHashMap = c146096ru.A08;
            if (str2 == null) {
                str2 = "\u1f44d";
            }
            if (concurrentHashMap.containsKey(str2)) {
                c208169uS.A08 = true;
            }
        }
        c208169uS.A01 = new C206169qD(c6t5);
        c6t5.A09.put(strValueOf, c208169uS);
        InterfaceC164267lr interfaceC164267lr = c6t5.A00;
        if (interfaceC164267lr != null) {
            interfaceC164267lr.C8a();
        }
        c208169uS.A07 = true;
        C113475Ty c113475Ty4 = c208169uS.A04;
        if (c113475Ty4.A0C()) {
            c113475Ty4.A06(0.23999999463558197d);
            c113475Ty4.A07(0.8700000047683716d);
        }
    }

    @NeverInline
    public static final void A03(C6T5 c6t5, String str) {
        A04(c6t5, str);
        c6t5.A01 = null;
        C1288265b c1288265b = c6t5.A02;
        if (c1288265b != null) {
            c1288265b.A06();
        }
        InterfaceC164267lr interfaceC164267lr = c6t5.A00;
        if (interfaceC164267lr != null) {
            interfaceC164267lr.C8Y();
        }
    }

    public static final void A04(C6T5 c6t5, String str) {
        c6t5.A08.remove(str);
        C208169uS c208169uS = (C208169uS) c6t5.A09.remove(str);
        if (c208169uS != null) {
            c208169uS.A04.A02();
            c208169uS.A03.A02();
            c208169uS.A05.A02();
            c208169uS.A01 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A05(View view, MotionEvent motionEvent) {
        boolean z;
        String str;
        boolean zA0Q = C24750yX.A0Q(0, view, motionEvent);
        float scaledTouchSlop = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        float x = motionEvent.getX();
        float y = motionEvent.getY();
        float f = -scaledTouchSlop;
        if (x < f || y < f || x >= (view.getRight() - view.getLeft()) + scaledTouchSlop) {
            z = false;
        } else {
            float bottom = (view.getBottom() - view.getTop()) + scaledTouchSlop;
            z = true;
            if (y >= bottom) {
            }
        }
        if (motionEvent.getAction() == 0) {
            A01(view, this, zA0Q);
            return;
        }
        if (motionEvent.getAction() == zA0Q) {
            if (z) {
                A00(view, this);
                return;
            } else {
                view.setPressed(false);
                return;
            }
        }
        if (motionEvent.getAction() == 2) {
            if (z || this.A01 == null) {
                return;
            }
            view.setPressed(false);
            C114775aW.A01(this.A06, "hot_like_cancel", 0.15f);
            str = this.A01;
            if (str == null) {
                return;
            }
        } else {
            if (motionEvent.getAction() != 3) {
                return;
            }
            view.setPressed(false);
            str = this.A01;
            if (str == null) {
                return;
            } else {
                C114775aW.A01(this.A06, "hot_like_cancel", 0.15f);
            }
        }
        A03(this, str);
    }
}
