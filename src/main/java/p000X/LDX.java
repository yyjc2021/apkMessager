package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Interpolator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.facebook.dsp.core.ColorData;
import com.meta.foa.cds.CdsBottomSheetTopSpan;
import com.meta.foa.cds.CdsOpenScreenConfig$BottomSheetMargins;
import com.meta.foa.cds.CdsOpenScreenDismissCallback;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public final class LDX {
    public int A00;
    public AbstractC37057Hhq A01;
    public LDV A02;
    public LDY A03;
    public C48180MvQ A04;
    public C36859HeU A05;
    public C36858HeT A06;
    public LEK A07;
    public NH1 A08;
    public C47871Mpg A09;
    public MsgCdsBottomSheetFragment A0A;
    public InterfaceC44388Kvr A0B;
    public C36809Hdd A0C;
    public Integer A0D;
    public Integer A0E;
    public Integer A0F;
    public Integer A0G;
    public Runnable A0H;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public final Deque A0O = new ArrayDeque();
    public final List A0P = AnonymousClass001.A0t();
    public boolean A0I = !AbstractC47550MkG.A00;

    public LDX(NH1 nh1) {
        this.A08 = nh1;
    }

    public static final void A00(Context context, LDX ldx, C44945LDp c44945LDp, InterfaceC50568OZd interfaceC50568OZd, C44935LDd c44935LDd) {
        int i;
        if (ldx.A02 == null) {
            throw AnonymousClass001.A0P(C50325OMj.A00.toString());
        }
        A04(ldx, interfaceC50568OZd);
        Deque deque = ldx.A0O;
        deque.isEmpty();
        MZS mzs = c44945LDp.A03;
        NH1 nh1A02 = mzs != null ? ldx.A08.A02(mzs) : ldx.A08;
        C44968LEt c44968LEt = c44945LDp.A00;
        C44937LDf c44937LDf = new C44937LDf(interfaceC50568OZd, nh1A02, c44968LEt != null ? c44968LEt.A00 : null);
        deque.push(c44937LDf);
        View viewAgT = interfaceC50568OZd.AgT(context);
        c44937LDf.A00 = viewAgT;
        EnumC36980HgU enumC36980HgU = c44935LDd.A00;
        LDV ldv = ldx.A02;
        if (ldv == null) {
            throw AnonymousClass001.A0P("Cannot show Screen content without initializing the CDS bottom sheet. Please call onCreateDialog() and onCreateView().");
        }
        C40339JAi c40339JAiA00 = C36822Hdq.A00(interfaceC50568OZd.Abw());
        if (c40339JAiA00 != null) {
            c40339JAiA00.A02(new C56252Rz4(ldv, 42));
            C44939LDj c44939LDjA00 = ldv.A00();
            EnumC36980HgU enumC36980HgU2 = EnumC36980HgU.A04;
            C24750yX.A0G(viewAgT, 0);
            i = 1;
            C44939LDj.A01(viewAgT, enumC36980HgU2, c44939LDjA00, true, false);
        } else {
            C44939LDj c44939LDjA002 = ldv.A02;
            if (c44939LDjA002 == null) {
                c44939LDjA002 = ldv.A00();
            }
            Interpolator interpolator = C44939LDj.A08;
            i = 1;
            C24750yX.A0G(viewAgT, 0);
            if (enumC36980HgU == null) {
                enumC36980HgU = EnumC36980HgU.A02;
            }
            C44939LDj.A01(viewAgT, enumC36980HgU, c44939LDjA002, true, true);
        }
        A02(interfaceC50568OZd.ArK(), ldx);
        interfaceC50568OZd.Ce8(ldx.A0C);
        interfaceC50568OZd.C33();
        LDZ ldz = new LDZ(context, ldx, c44945LDp);
        if (viewAgT.isLaidOut()) {
            ldz.run();
        } else {
            ViewTreeObserver viewTreeObserver = viewAgT.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(new ViewTreeObserverOnGlobalLayoutListenerC22584Ao3(0, viewTreeObserver, ldz, viewAgT));
        }
        if (deque.size() == i && ldx.A0J) {
            ldx.A0J = false;
            c44937LDf.A03.C33();
        }
    }

    public static final void A01(Context context, LDX ldx, C44934LDc c44934LDc) {
        WindowManager.LayoutParams attributes;
        if (ldx.A0G == null) {
            Window windowA06 = ldx.A06(context);
            ldx.A0G = (windowA06 == null || (attributes = windowA06.getAttributes()) == null) ? null : Integer.valueOf(attributes.softInputMode);
        }
        NH1 nh1 = ldx.A08;
        Integer num = c44934LDc.A00;
        OYW oyw = nh1.A0G;
        EnumC39955Ixc enumC39955Ixc = nh1.A0H;
        LFq lFq = nh1.A0F;
        MJA mja = nh1.A0B;
        MJ6 mj6 = nh1.A0E;
        EnumC36980HgU enumC36980HgU = nh1.A00;
        EnumC36980HgU enumC36980HgU2 = nh1.A01;
        boolean z = nh1.A0T;
        boolean z2 = nh1.A0M;
        ColorData colorData = nh1.A05;
        ColorData colorData2 = nh1.A04;
        CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = nh1.A0C;
        LEA lea = nh1.A0D;
        Float f = nh1.A0I;
        CdsOpenScreenDismissCallback cdsOpenScreenDismissCallback = nh1.A02;
        boolean z3 = nh1.A0Q;
        boolean z4 = nh1.A0O;
        String str = nh1.A0L;
        CdsBottomSheetTopSpan cdsBottomSheetTopSpan = nh1.A0A;
        boolean z5 = nh1.A0V;
        boolean z6 = nh1.A0S;
        boolean z7 = nh1.A0N;
        boolean z8 = nh1.A0R;
        ldx.A08 = new NH1(enumC36980HgU, enumC36980HgU2, colorData, colorData2, nh1.A07, nh1.A06, nh1.A08, nh1.A09, cdsBottomSheetTopSpan, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, cdsOpenScreenDismissCallback, oyw, enumC39955Ixc, f, nh1.A0J, num, str, nh1.A03, z, z2, z3, z4, z5, z6, z7, z8, nh1.A0P, nh1.A0U);
        C36809Hdd c36809Hdd = ldx.A0C;
        if (c36809Hdd != null) {
            c36809Hdd.A03(num);
            Window windowA062 = ldx.A06(context);
            if (windowA062 != null) {
                AbstractC44932LDa.A00(windowA062, num);
            }
        }
    }

    public static final void A02(View view, LDX ldx) {
        LDV ldv = ldx.A02;
        if (ldv != null) {
            ViewGroup viewGroup = ldv.A01;
            if (viewGroup == null) {
                C24750yX.A0O("headerContainer");
                throw C0RU.createAndThrow();
            }
            viewGroup.removeAllViews();
            viewGroup.addView(view);
        }
    }

    public static final void A03(LDX ldx) {
        C47871Mpg c47871Mpg = ldx.A09;
        if ((ldx.A08.A0G instanceof LE0) && c47871Mpg != null) {
            MsgCdsBottomSheetFragment.A08(c47871Mpg.A00, false);
            return;
        }
        LEK lek = ldx.A07;
        if (lek != null) {
            lek.dismiss();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A04(LDX ldx, InterfaceC50568OZd interfaceC50568OZd) {
        String str;
        C03R c03rA00;
        LifecycleRegistry lifecycleRegistry;
        C48180MvQ c48180MvQ = ldx.A04;
        if (c48180MvQ != null) {
            EnumC46564MFr enumC46564MFrB5v = interfaceC50568OZd.B5v();
            C24750yX.A0G(enumC46564MFrB5v, 0);
            EnumC46564MFr enumC46564MFr = c48180MvQ.A05;
            if (enumC46564MFr == null) {
                str = "currentType";
            } else {
                if (enumC46564MFr == enumC46564MFrB5v) {
                    return;
                }
                c48180MvQ.A05 = enumC46564MFrB5v;
                Lifecycle.State currentState = c48180MvQ.A00.getLifecycle().getCurrentState();
                Lifecycle.State state = Lifecycle.State.RESUMED;
                str = "lifecycle";
                if (currentState.isAtLeast(state)) {
                    LifecycleRegistry lifecycleRegistry2 = c48180MvQ.A01;
                    if (lifecycleRegistry2 != null) {
                        lifecycleRegistry2.setCurrentState(Lifecycle.State.STARTED);
                        c03rA00 = (C03R) c48180MvQ.A06.get(enumC46564MFrB5v);
                        if (c03rA00 == null) {
                        }
                        InterfaceC50492OVf interfaceC50492OVf = (InterfaceC50492OVf) c03rA00.first;
                        lifecycleRegistry = ((C48881Ncc) c03rA00.second).A00;
                        c48180MvQ.A01 = lifecycleRegistry;
                        c48180MvQ.A04 = interfaceC50492OVf;
                        if (lifecycleRegistry != null) {
                        }
                    }
                } else {
                    c03rA00 = (C03R) c48180MvQ.A06.get(enumC46564MFrB5v);
                    if (c03rA00 == null) {
                        c03rA00 = C48180MvQ.A00(null, c48180MvQ, enumC46564MFrB5v);
                    }
                    InterfaceC50492OVf interfaceC50492OVf2 = (InterfaceC50492OVf) c03rA00.first;
                    lifecycleRegistry = ((C48881Ncc) c03rA00.second).A00;
                    c48180MvQ.A01 = lifecycleRegistry;
                    c48180MvQ.A04 = interfaceC50492OVf2;
                    if (lifecycleRegistry != null) {
                        lifecycleRegistry.setCurrentState(state);
                        return;
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    public static final void A05(LDX ldx, C36809Hdd c36809Hdd) {
        if (c36809Hdd != null) {
            c36809Hdd.A06(false);
            NH1 nh1 = ldx.A08;
            boolean z = nh1.A0G instanceof LE0;
            boolean z2 = nh1.A0P;
            if (z) {
                boolean z3 = z2 ? false : true;
                c36809Hdd.A04(z3);
                c36809Hdd.A05(z3);
            } else {
                c36809Hdd.A04(z2 ? false : true);
                c36809Hdd.A05(true);
            }
            ldx.A0C = c36809Hdd;
        }
    }

    public final Window A06(Context context) {
        Context context2;
        Window window;
        Activity activity;
        C44937LDf c44937LDf = (C44937LDf) this.A0O.peek();
        if (c44937LDf != null) {
            context2 = c44937LDf.A03.getContext();
            window = null;
        } else {
            context2 = null;
            window = null;
        }
        LEK lek = this.A07;
        if (lek != null) {
            return lek.getWindow();
        }
        if (context2 instanceof Activity) {
            activity = (Activity) context2;
        } else {
            if (!(context instanceof Activity)) {
                return window;
            }
            activity = (Activity) context;
        }
        return activity.getWindow();
    }

    public final void A07() {
        Integer num = this.A0E;
        if (num != null) {
            AbstractC42008Jth.A04(num);
        }
        Integer num2 = this.A0D;
        if (num2 != null) {
            AbstractC42008Jth.A04(num2);
        }
        this.A0E = null;
        this.A0D = null;
    }

    public final void A08(Context context) {
        LDV ldv;
        InterfaceC50496OVj interfaceC50496OVj;
        LDV ldv2 = this.A02;
        if ((ldv2 == null || ldv2.getVisibility() != 0) && (ldv = this.A02) != null) {
            ldv.setVisibility(0);
        }
        Deque deque = this.A0O;
        C44937LDf c44937LDf = (C44937LDf) deque.peek();
        if (c44937LDf == null || (interfaceC50496OVj = c44937LDf.A02) == null || !interfaceC50496OVj.Bqo()) {
            if (deque.size() > 1) {
                A0D(context, null);
            } else {
                A03(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:271:0x0182  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A09(Context context, C44945LDp c44945LDp) {
        boolean z;
        boolean z2;
        String str;
        MZS mzs = c44945LDp.A03;
        if (mzs != null) {
            OYW oyw = this.A08.A0G;
            boolean z3 = oyw instanceof LE0;
            OYW oyw2 = mzs.A01;
            boolean z4 = oyw2 instanceof LE0;
            if (z3 ^ z4) {
                str = "Invalid operation - it is not possible to update the bottom sheet from full screen to one of the sheet variants";
            } else if (!z3 && !z4) {
                LEK lek = this.A07;
                if (lek == null) {
                    str = "Bottom sheet should not be null when we try to update it";
                } else {
                    LDY ldy = this.A03;
                    if (!C24750yX.areEqual(oyw, oyw2) && ldy != null) {
                        NH1 nh1 = this.A08;
                        C24750yX.A0G(nh1, 1);
                        OYW oyw3 = nh1.A0G;
                        if (!C24750yX.areEqual(oyw3, mzs.A01)) {
                            C24750yX.A0K(oyw3, "null cannot be cast to non-null type com.meta.foa.cds.DialogLayoutConfig");
                            InterfaceC50854OfQ interfaceC50854OfQ = (InterfaceC50854OfQ) oyw3;
                            OYW oyw4 = mzs.A01;
                            C24750yX.A0K(oyw4, "null cannot be cast to non-null type com.meta.foa.cds.DialogLayoutConfig");
                            InterfaceC50854OfQ interfaceC50854OfQ2 = (InterfaceC50854OfQ) oyw4;
                            boolean z5 = true;
                            if (interfaceC50854OfQ.BP5() == interfaceC50854OfQ2.BP5()) {
                                boolean z6 = interfaceC50854OfQ.Aq3() == interfaceC50854OfQ2.Aq3();
                                float fArP = interfaceC50854OfQ.ArP();
                                float fArP2 = interfaceC50854OfQ2.ArP();
                                Float fBFA = interfaceC50854OfQ.BFA();
                                float fFloatValue = fBFA != null ? fBFA.floatValue() : 1.0f;
                                Float fBFA2 = interfaceC50854OfQ2.BFA();
                                float fFloatValue2 = fBFA2 != null ? fBFA2.floatValue() : 1.0f;
                                if (!z6 || fArP != fArP2 || fFloatValue != fFloatValue2) {
                                    N4F.A01(lek, interfaceC50854OfQ2, nh1);
                                    if (mzs.A02 == null && mzs.A00 == null) {
                                        z5 = false;
                                    } else {
                                        C48299Myr c48299Myr = new C48299Myr(lek, mzs);
                                        lek.A06 = c48299Myr;
                                        LEH leh = lek.A0A;
                                        Integer num = c48299Myr.A01.A02;
                                        leh.A00 = num != null ? num.intValue() : -1;
                                        leh.A07.A0A(c48299Myr.A00());
                                    }
                                    lek.A0A.A0A.add(new C48950Ndu(ldy, lek, z5));
                                    boolean zAq3 = mzs.A01.Aq3();
                                    NH1 nh12 = ldy.A09;
                                    boolean zA1U = AbstractC93754aD.A1U(zAq3 ? 1 : 0, nh12.A0G.Aq3() ? 1 : 0);
                                    NH1 nh1A02 = nh12.A02(mzs);
                                    ldy.A09 = nh1A02;
                                    if (zA1U) {
                                        boolean zAq32 = nh1A02.A0G.Aq3();
                                        Context context2 = ldy.getContext();
                                        if (zAq32) {
                                            C24750yX.A0C(context2);
                                            LDY.A04(context2, ldy);
                                        } else {
                                            C24750yX.A0C(context2);
                                            LDY.A03(context2, ldy);
                                        }
                                        ViewGroup.LayoutParams layoutParams = ldy.A0E.getLayoutParams();
                                        C24750yX.A0K(layoutParams, AbstractC93724aA.A00(0));
                                        ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(0, ldy.A01, 0, 0);
                                        LDY.A05(ldy);
                                    }
                                    LDV ldv = ldy.A0E;
                                    boolean zBP5 = ldy.A09.A0G.BP5();
                                    ldv.A03 = zBP5;
                                    ldv.A00().A01 = zBP5;
                                    boolean zA03 = ldy.A09.A03();
                                    ldy.A0A = !zA03;
                                    LJ1 lj1 = ldy.A08;
                                    if (zA03) {
                                        if (lj1 != null) {
                                            ldy.removeView(lj1);
                                            ldy.A08 = null;
                                        }
                                    } else if (lj1 == null) {
                                        LDY.A02(AbstractC93734aB.A0B(ldy), ldy);
                                    }
                                }
                            }
                        }
                        N4F.A00(lek, oyw2.Aq3() ? new CdsOpenScreenConfig$BottomSheetMargins(0, 0, 0, 0) : this.A08.A0C, this.A08);
                        this.A08 = this.A08.A02(mzs);
                        boolean zAq33 = mzs.A01.Aq3();
                        LEK lek2 = this.A07;
                        if (zAq33) {
                            if (lek2 != null) {
                                Float f = lek2.A0C;
                                if (f == null || f.floatValue() != 0.0f) {
                                    lek2.A0C = Float.valueOf(0.0f);
                                    LEK.A02(lek2, lek2.A00);
                                }
                                z2 = false;
                                lek2.A0A.A0C = z2;
                            }
                        } else if (lek2 != null) {
                            if (lek2.A0C != null) {
                                lek2.A0C = null;
                                LEK.A02(lek2, lek2.A00);
                            }
                            z2 = true;
                            lek2.A0A.A0C = z2;
                        }
                    }
                }
            }
            AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str);
        }
        C48399N2r c48399N2r = c44945LDp.A01;
        if (c48399N2r != null) {
            this.A08 = this.A08.A01(c48399N2r);
            LDY ldy2 = this.A03;
            if (ldy2 != null) {
                ldy2.A09 = ldy2.A09.A01(c48399N2r);
                LDY.A05(ldy2);
            }
            MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = this.A0A;
            if (msgCdsBottomSheetFragment == null) {
                AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", "Overlaying bottom sheet drag listener should not be null when we try to override the background color");
            } else {
                ColorData colorData = c48399N2r.A00;
                if (colorData != null) {
                    msgCdsBottomSheetFragment.A1R(colorData);
                }
            }
        }
        C44934LDc c44934LDc = c44945LDp.A04;
        if (c44934LDc != null) {
            A01(context, this, c44934LDc);
        }
        MZC mzc = c44945LDp.A02;
        if (mzc != null) {
            NH1 nh13 = this.A08;
            Boolean bool = mzc.A00;
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                OYW oyw5 = nh13.A0G;
                EnumC39955Ixc enumC39955Ixc = nh13.A0H;
                LFq lFq = nh13.A0F;
                MJA mja = nh13.A0B;
                MJ6 mj6 = nh13.A0E;
                EnumC36980HgU enumC36980HgU = nh13.A00;
                EnumC36980HgU enumC36980HgU2 = nh13.A01;
                boolean z7 = nh13.A0T;
                boolean z8 = nh13.A0M;
                ColorData colorData2 = nh13.A05;
                ColorData colorData3 = nh13.A04;
                CdsOpenScreenConfig$BottomSheetMargins cdsOpenScreenConfig$BottomSheetMargins = nh13.A0C;
                LEA lea = nh13.A0D;
                Float f2 = nh13.A0I;
                nh13 = new NH1(enumC36980HgU, enumC36980HgU2, colorData2, colorData3, nh13.A07, nh13.A06, nh13.A08, nh13.A09, nh13.A0A, mja, cdsOpenScreenConfig$BottomSheetMargins, lea, mj6, lFq, nh13.A02, oyw5, enumC39955Ixc, f2, nh13.A0J, nh13.A0K, nh13.A0L, nh13.A03, z7, z8, nh13.A0Q, nh13.A0O, nh13.A0V, nh13.A0S, nh13.A0N, nh13.A0R, zBooleanValue, nh13.A0U);
            }
            this.A08 = nh13;
            Boolean bool2 = mzc.A00;
            C36809Hdd c36809Hdd = this.A0C;
            if (c36809Hdd != null && bool2 != null) {
                if (nh13.A0G instanceof LE0) {
                    z = !bool2.booleanValue();
                    c36809Hdd.A05(z);
                } else {
                    c36809Hdd.A05(true);
                    z = !bool2.booleanValue();
                }
                c36809Hdd.A04(z);
            }
        }
        C44937LDf c44937LDf = (C44937LDf) this.A0O.peek();
        if (c44937LDf != null) {
            NH1 nh14 = this.A08;
            C24750yX.A0G(nh14, 0);
            c44937LDf.A01 = nh14;
        }
    }

    public final void A0A(Context context, InterfaceC50568OZd interfaceC50568OZd, C44933LDb c44933LDb) {
        String str;
        C24750yX.A0G(context, 0);
        C44937LDf c44937LDf = (C44937LDf) this.A0O.peek();
        if (c44937LDf == null) {
            str = "Cannot push to an empty bottom sheet. Please call open() to show new Screen content in the bottom sheet.";
        } else {
            if (!this.A0K) {
                InterfaceC50568OZd interfaceC50568OZd2 = c44937LDf.A03;
                interfaceC50568OZd2.stop();
                interfaceC50568OZd2.C3x(false);
                A00(context, this, c44933LDb.A00, interfaceC50568OZd, c44933LDb.A01);
                return;
            }
            str = "Attempting to push to a dismissing sheet. The content will not be displayed properly";
        }
        AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str);
    }

    public final void A0B(String str) {
        String str2;
        C24750yX.A0G(str, 0);
        Deque deque = this.A0O;
        C44937LDf c44937LDf = (C44937LDf) deque.peekFirst();
        if (c44937LDf == null || C44937LDf.A00(c44937LDf, str)) {
            str2 = "Attempting to remove the current or only screen in the CDS bottom sheet, so the screen was not removed. Please use pop or dismiss instead.";
        } else {
            Iterator it = deque.iterator();
            C24750yX.A0C(it);
            while (it.hasNext()) {
                C44937LDf c44937LDf2 = (C44937LDf) it.next();
                InterfaceC50568OZd interfaceC50568OZd = c44937LDf2.A03;
                if (str.equals(interfaceC50568OZd.Abw())) {
                    if (c44937LDf2.A00 != null) {
                        interfaceC50568OZd.ANz();
                        c44937LDf2.A00 = null;
                    }
                    interfaceC50568OZd.destroy();
                    it.remove();
                    return;
                }
            }
            str2 = "No screen found with target ID, so the screen was not removed.";
        }
        AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str2);
    }

    public final boolean A0C() {
        Deque deque = this.A0O;
        if (!(deque instanceof Collection) || !deque.isEmpty()) {
            Iterator it = deque.iterator();
            while (it.hasNext()) {
                if (!((C44937LDf) it.next()).A03.A8F()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final boolean A0D(Context context, EnumC36980HgU enumC36980HgU) {
        String str;
        EnumC36980HgU enumC36980HgU2 = enumC36980HgU;
        C24750yX.A0G(context, 0);
        Deque deque = this.A0O;
        if (deque.isEmpty() || this.A02 == null) {
            str = "Cannot pop from an empty bottom sheet.";
        } else {
            if (deque.size() != 1) {
                C44937LDf c44937LDf = (C44937LDf) deque.pop();
                if (this.A02 == null) {
                    throw AnonymousClass001.A0P(C50324OMi.A00.toString());
                }
                InterfaceC50568OZd interfaceC50568OZd = c44937LDf.A03;
                interfaceC50568OZd.stop();
                interfaceC50568OZd.C3x(true);
                this.A0P.add(c44937LDf);
                C44937LDf c44937LDf2 = (C44937LDf) deque.peek();
                LDV ldv = this.A02;
                if (c44937LDf2 == null) {
                    throw AnonymousClass001.A0P(C50326OMk.A00.toString());
                }
                if (ldv == null) {
                    throw AnonymousClass001.A0P(C50327OMl.A00.toString());
                }
                InterfaceC50568OZd interfaceC50568OZd2 = c44937LDf2.A03;
                String strAbw = interfaceC50568OZd2.Abw();
                C24750yX.A0G(strAbw, 0);
                C40339JAi c40339JAi = (C40339JAi) C36822Hdq.A02.get(strAbw);
                C40339JAi c40339JAi2 = c40339JAi != null ? c40339JAi : null;
                if (c40339JAi2 == null) {
                    NH1 nh1 = c44937LDf2.A01;
                    A09(context, C44943LDn.A00(null, null, nh1.A07, nh1.A0G, null, Boolean.valueOf(nh1.A0P), null, nh1.A0K));
                }
                C36858HeT c36858HeT = this.A06;
                if (c36858HeT != null) {
                    c36858HeT.A02.post(new RunnableC44948LDs(c36858HeT));
                }
                C36859HeU c36859HeU = this.A05;
                if (c36859HeU != null) {
                    c36859HeU.A02.post(new KQY(c36859HeU));
                }
                A04(this, interfaceC50568OZd2);
                View viewAgT = c44937LDf2.A00;
                if (viewAgT == null) {
                    viewAgT = interfaceC50568OZd2.AgT(context);
                }
                c44937LDf2.A00 = viewAgT;
                if (c40339JAi2 != null) {
                    c40339JAi2.A02(new C56252Rz4(ldv, 43));
                    C44939LDj c44939LDjA00 = ldv.A00();
                    EnumC36980HgU enumC36980HgU3 = EnumC36980HgU.A04;
                    C24750yX.A0G(viewAgT, 0);
                    C44939LDj.A01(viewAgT, enumC36980HgU3, c44939LDjA00, false, false);
                } else {
                    C44939LDj c44939LDjA002 = ldv.A00();
                    Interpolator interpolator = C44939LDj.A08;
                    C24750yX.A0G(viewAgT, 0);
                    if (enumC36980HgU == null) {
                        enumC36980HgU2 = EnumC36980HgU.A02;
                    }
                    C44939LDj.A01(viewAgT, enumC36980HgU2, c44939LDjA002, false, true);
                }
                A02(interfaceC50568OZd2.ArK(), this);
                interfaceC50568OZd2.Ce8(this.A0C);
                interfaceC50568OZd2.C33();
                return true;
            }
            str = "Attempting to pop to the root screen in the CDS bottom sheet or full screen, so no pop action was performed. This is a no-op.";
        }
        AbstractC36971HgL.A02("CDSBloksBottomSheetDelegate", str);
        return false;
    }
}
