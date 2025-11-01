package p000X;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.bloks.messenger.bottomsheet.MSGBloksBottomSheetFragment;
import com.facebook.mig.deprecated.bottomsheet.LegacyMigBottomSheetDialogFragment;
import com.facebook.primitive.textinput.TextInputView;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kpk */
/* loaded from: classes8.dex */
public final class C44048Kpk extends C0RQ implements Function3 {

    /* renamed from: $t */
    public final int f2619$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C44048Kpk(int i, Object obj, Object obj2) {
        super(3);
        this.f2619$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:320:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x0403  */
    @Override // kotlin.jvm.functions.Function3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC875145m interfaceC875145mA02;
        String str;
        C0X0 c0x0BH4;
        LD7 ld7;
        Function0 c191228zL;
        int iIntValue;
        switch (this.f2619$t) {
            case 0:
                AbstractC22352AkD.A1P(obj2);
                C24750yX.A0G(obj, 0);
                boolean z = false;
                if (obj instanceof TextInputView) {
                    C36443HSz c36443HSz = new C36443HSz();
                    HTZ htz = (HTZ) this.A01;
                    c36443HSz.A04(htz, 0);
                    C118825ig c118825ig = (C118825ig) this.A00;
                    c36443HSz.A03(c118825ig);
                    C44871L9k c44871L9kA00 = C36443HSz.A00(c36443HSz);
                    C24750yX.A0G(htz, 0);
                    AbstractC36766Hcw.A01(htz, c118825ig, c44871L9kA00, htz.AnO(46));
                    z = true;
                }
                return Boolean.valueOf(z);
            case 1:
                C118825ig c118825ig2 = (C118825ig) obj2;
                if (c118825ig2 != null) {
                    C03G c03g = (C03G) this.A01;
                    C0BN c0bn = (C0BN) this.A00;
                    InterfaceC44480KxM interfaceC44480KxM = c118825ig2.A02;
                    C24750yX.A0K(interfaceC44480KxM, AbstractC44809L6o.A00(25));
                    LD7 ld72 = (LD7) interfaceC44480KxM;
                    if (ld72 != null && (interfaceC875145mA02 = ld72.A02()) != null) {
                        Object obj4 = c03g.element;
                        boolean z2 = c0bn.element;
                        if (obj4 == null) {
                            InterfaceC875145m interfaceC875145mA022 = ld72.A02();
                            if (interfaceC875145mA022 != null) {
                                C0X0 c0x0 = ld72.A02;
                                if (c0x0.A0T() <= 0 || (str = ((C0A7) c0x0.A0d(c0x0.A0T() - 1)).A0A) == null) {
                                    ld72.A02.A0v();
                                } else {
                                    interfaceC875145mA022.Coi(str, z2);
                                }
                            }
                        } else if (z2) {
                            interfaceC875145mA02.Coi((String) obj4, true);
                        } else {
                            Fragment fragmentA0a = ld72.A02.A0a((String) obj4);
                            if (fragmentA0a != null) {
                                interfaceC875145mA02.DA5(fragmentA0a, (String) c03g.element);
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 2:
                C118825ig c118825ig3 = (C118825ig) obj2;
                if (c118825ig3 != null) {
                    InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                    C36624HaZ c36624HaZ = (C36624HaZ) this.A00;
                    AbstractC36523HXa abstractC36523HXa = (AbstractC36523HXa) c118825ig3.A02;
                    boolean z3 = abstractC36523HXa instanceof LD7;
                    if (z3) {
                        c0x0BH4 = ((LD7) abstractC36523HXa).A02;
                    } else {
                        FragmentActivity fragmentActivity = (FragmentActivity) AnonymousClass039.A00(abstractC36523HXa.A00, FbFragmentActivity.class);
                        if (fragmentActivity != null) {
                            c0x0BH4 = fragmentActivity.BH4();
                        }
                    }
                    Fragment fragmentA0a2 = c0x0BH4.A0a("MSG_BLOKS_BOTTOM_SHEET");
                    if ((fragmentA0a2 != null || (z3 && (ld7 = (LD7) abstractC36523HXa) != null && (fragmentA0a2 = ld7.A01.mParentFragment) != null)) && (fragmentA0a2 instanceof AbstractC48312Ay) && ((fragmentA0a2 instanceof MSGBloksBottomSheetFragment) || (fragmentA0a2 instanceof LegacyMigBottomSheetDialogFragment))) {
                        C09Z c09z = (C09Z) fragmentA0a2;
                        Dialog dialog = c09z.mDialog;
                        if (interfaceC44543KyP != null) {
                            if (dialog != null) {
                                AbstractC272018e.A05(115547);
                                C44871L9k c44871L9k = C44871L9k.A01;
                                C24750yX.A0D(c44871L9k);
                                C18P.A1I(c44871L9k, c36624HaZ);
                                AbstractC36680HbT.A00(c36624HaZ, c44871L9k, interfaceC44543KyP);
                                dialog.dismiss();
                            }
                            c09z.A0z();
                        } else if (dialog != null) {
                            dialog.dismiss();
                        } else {
                            c09z.A0z();
                        }
                    }
                }
                return C0Es.A00;
            case 3:
                C27429Cuw c27429Cuw = (C27429Cuw) obj;
                C37228Hks c37228Hks = (C37228Hks) obj2;
                float fA00 = C18N.A00(obj3);
                boolean zA0V = C24750yX.A0V(c27429Cuw, c37228Hks);
                float fA01 = AbstractC066207a.A01(fA00, 0.0f, 1.0f);
                C479229a c479229a = (C479229a) this.A00;
                IRX irx = (IRX) this.A01;
                IXI ixi = c37228Hks.A00;
                ixi.A00 = AbstractC066207a.A01(fA01, 0.0f, 1.0f);
                ixi.A02 = zA0V;
                ixi.invalidateSelf();
                Context contextA00 = AbstractC480329m.A00(c479229a);
                EnumC39938IxL enumC39938IxL = irx.A00;
                EnumC41571rt enumC41571rt = enumC39938IxL.trackColor;
                C41611rx c41611rx = C41601rw.A02;
                if (enumC41571rt == null) {
                    throw AnonymousClass001.A0O();
                }
                int iA03 = c41611rx.A03(contextA00, enumC41571rt);
                Context contextA002 = AbstractC480329m.A00(c479229a);
                EnumC41571rt enumC41571rt2 = enumC39938IxL.barColor;
                if (enumC41571rt2 == null) {
                    throw AnonymousClass001.A0O();
                }
                int iA032 = c41611rx.A03(contextA002, enumC41571rt2);
                IXI ixi2 = c37228Hks.A00;
                ixi2.setColor(iA03);
                ixi2.A01.setColor(iA032);
                c37228Hks.A00.setCornerRadius(AbstractC22360AkL.A05(c479229a, AbstractC40396JCn.A00(irx.A02) / 2.0f));
                c37228Hks.setContentDescription(AbstractC49542Gf.A02(irx.A03, AbstractC480329m.A01(c479229a).A0D(2132022714, AnonymousClass001.A1Z((int) (fA01 * 100.0f)))));
                c37228Hks.invalidate();
                return c27429Cuw.A00(new C50366OOc(c37228Hks, 26));
            case 4:
                C2HB c2hb = (C2HB) obj3;
                C18P.A1I(obj2, c2hb);
                JAW jaw = (JAW) this.A01;
                C2G5 c2g5 = c2hb.A0A;
                C2IE c2ie = new C2IE(c2g5.A08, c2hb.A07, AbstractC466123i.A00(c2g5.A02));
                Runnable runnableDI0 = null;
                try {
                    C20H c20h = c2hb.A0C;
                    runnableDI0 = c20h.A06.DI0(c2ie, c2hb.A09.A0D);
                    synchronized (jaw) {
                        C20H c20h2 = jaw.A05;
                        if (c20h2 != null) {
                            c20h2.A0B(c2g5.A07);
                            c20h2.A0A(c20h);
                        }
                        jaw.A04 = c2g5;
                        jaw.A03 = c2hb;
                        C2y1.A01(c2hb);
                    }
                    runnableDI0.run();
                    ((C65182xJ) ((Function1) this.A00).invoke(obj2)).A0z(c2hb, c20h);
                    c191228zL = C43439KfU.A00;
                    return new C2K7(c191228zL);
                } catch (Throwable th) {
                    if (runnableDI0 != null) {
                        runnableDI0.run();
                    }
                    throw th;
                }
            case 5:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj2;
                if ((AnonymousClass001.A01(obj3) & 17) == 16 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    Boolean boolA0K = AnonymousClass001.A0K();
                    Object obj5 = this.A00;
                    boolean zAEi = interfaceC10960Sg.AEi(obj5);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    BTL btl = null;
                    if (zAEi || objA0G == C10950Sf.A00) {
                        objA0G = new C22494AmY(obj5, null, 15);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    TUE.A02(interfaceC10960Sg, boolA0K, (Function2) objA0G);
                    String strA00 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132030341);
                    if (((List) this.A01).isEmpty()) {
                        interfaceC10960Sg.DCf(871502331);
                    } else {
                        interfaceC10960Sg.DCf(-387534806);
                        String strA002 = AbstractC57726Su4.A00(interfaceC10960Sg, 2132032743);
                        boolean zAEi2 = interfaceC10960Sg.AEi(obj5);
                        Object objA0G2 = C11000Sk.A0G(c11000Sk);
                        if (zAEi2 || objA0G2 == C10950Sf.A00) {
                            objA0G2 = AbstractC36435HSq.A1M(obj5, 0);
                            C11000Sk.A0n(c11000Sk, objA0G2);
                        }
                        btl = new BTL(strA002, (Function0) ((C0K0) objA0G2));
                    }
                    interfaceC10960Sg.ARQ();
                    AbstractC58552TNo.A01(interfaceC10960Sg, null, btl, strA00, 0, 2);
                }
                return C0Es.A00;
            case 6:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                GmN gmN = (GmN) this.A01;
                C476327u c476327u = (C476327u) this.A00;
                FbUserSession fbUserSession = c476327u.A00;
                ((GK6) C273418w.A0D(gmN.A03)).A00(fbUserSession, new EWn(11, gmN, c476327u, fbUserSession), C18N.A0d(collection));
                return C0Es.A00;
            case 7:
                C0WC c0wc = ((C23129Axg) this.A01).A0D;
                EAW eaw = (EAW) this.A00;
                C24750yX.A0G(eaw, 1);
                C25698C4v c25698C4v = new C25698C4v();
                c25698C4v.A00 = eaw;
                c25698C4v.A01 = (Integer) obj2;
                c25698C4v.A03 = (String) obj3;
                c25698C4v.A02 = (String) obj;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c0wc.D60(c25698C4v);
                return C0Es.A00;
            case 8:
                String str2 = (String) obj2;
                String str3 = (String) obj3;
                if (AnonymousClass001.A1U(obj)) {
                    C40811JTm c40811JTm = (C40811JTm) this.A01;
                    c40811JTm.A03 = true;
                    c40811JTm.A02 = str2;
                    c40811JTm.A01 = str3;
                    C1E6.A0D(new EDM(new C190528y9(c40811JTm, 32), 68), AbstractC93744aC.A0T(((J3S) this.A00).A01, C18O.A0F(AbstractC93734aB.A0U(), new C84783ws(C38033I5a.class, null, "HeraMessengerCodecAvatarGetAvatarVideoQuery", null, "fbandroid", null, 642448167, 0, 4259607558L, 4259607558L, false, true))));
                }
                return C0Es.A00;
            case 9:
                C37320HnQ c37320HnQ = (C37320HnQ) obj2;
                Rect rect = (Rect) obj3;
                int iA04 = AbstractC93754aD.A04(c37320HnQ, rect, 1);
                Object drawable = c37320HnQ.getDrawable();
                C24750yX.A0K(drawable, AbstractC22351AkC.A00(4));
                C7n7 c7n7 = (C7n7) drawable;
                c7n7.AsU().C8u(c7n7);
                InterfaceC162197iL interfaceC162197iL = (InterfaceC162197iL) this.A01;
                C53F c53f = (C53F) this.A00;
                C24750yX.A0G(interfaceC162197iL, 0);
                c37320HnQ.A04 = interfaceC162197iL;
                c37320HnQ.A03 = c53f;
                c37320HnQ.A00 = rect;
                if (c37320HnQ.A06 || c37320HnQ.isAttachedToWindow()) {
                    C37320HnQ.A00(c37320HnQ);
                }
                c191228zL = new C191228zL(c7n7, iA04);
                return new C2K7(c191228zL);
            case 10:
                Number number = (Number) obj3;
                if (number != null && ((iIntValue = number.intValue()) == 3 || iIntValue == 4)) {
                    ((Dialog) this.A00).dismiss();
                    AbstractC22356AkH.A1S(((C03G) this.A01).element);
                }
                return C0Es.A00;
            case 11:
                if (AbstractC22359AkK.A1Y(obj3)) {
                }
                return C0Es.A00;
            case 12:
                if (!AbstractC22359AkK.A1Y(obj3)) {
                }
                return C0Es.A00;
            case 13:
                Context context = (Context) obj;
                C0X0 c0x02 = (C0X0) obj3;
                AbstractC93764aE.A13(context, obj2, c0x02);
                C28479DbV c28479DbV = (C28479DbV) this.A01;
                A21 a21 = (A21) C273418w.A0D(c28479DbV.A00);
                Long lValueOf = Long.valueOf(c28479DbV.A02.A04);
                if (AbstractC165597oP.A00(594).length() != 0) {
                    C273418w.A0E(a21.A00).execute(new AR2(lValueOf));
                }
                ((C27405CuS) AbstractC165617oR.A0o(this.A00)).A00(context, c0x02);
                return C0Es.A00;
            case 14:
                ((IRQ) this.A01).A0E.invoke(this.A00, obj, Integer.valueOf(AnonymousClass001.A01(obj2)), Integer.valueOf(AbstractC22360AkL.A06(obj3, obj)));
                return C0Es.A00;
            default:
                C24750yX.A0G(obj, 0);
                InterfaceC44594KzE interfaceC44594KzE = (InterfaceC44594KzE) ((Function3) this.A01).invoke(obj, obj2, obj3);
                Function1 function1AkA = interfaceC44594KzE.AkA();
                interfaceC44594KzE.CyV(C43981KoY.A00);
                Function1[] function1Arr = (Function1[]) this.A00;
                ArrayList arrayListA0u = AnonymousClass001.A0u(function1Arr.length);
                for (Function1 function1 : function1Arr) {
                    arrayListA0u.add(function1.invoke(interfaceC44594KzE));
                }
                interfaceC44594KzE.CyV((Function1) new HV9(arrayListA0u, 16).invoke(function1AkA));
                return interfaceC44594KzE;
        }
    }
}
