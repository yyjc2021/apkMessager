package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qi */
/* loaded from: classes5.dex */
public class C186848qi {
    public Object A00;
    public Function0 A01;
    public Function0 A02;
    public InterfaceC21901AcL[] A03;
    public InterfaceC21901AcL[] A04;
    public final C70s A06;
    public final InterfaceC22070Af6 A07;
    public final List A08;
    public final List A09;
    public final EnumC149266xR[] A0A;
    public final C70s A0C;
    public final InterfaceC22071Af7 A0D;
    public final C1508770g A0E;
    public final AnonymousClass706 A0F;
    public final List A0G;
    public final List A0H;
    public final Map A0I;
    public final Function1 A0J;
    public final EnumC149266xR[] A0K;
    public final C273418w A0B = AbstractC93734aB.A0b();
    public final C273418w A05 = C273518x.A00(131089);

    public C186848qi(InterfaceC22070Af6 interfaceC22070Af6, InterfaceC22071Af7 interfaceC22071Af7, Function1 function1) {
        this.A07 = interfaceC22070Af6;
        this.A0D = interfaceC22071Af7;
        this.A0J = function1;
        EnumC149266xR[] enumC149266xRArr = new EnumC149266xR[35];
        EnumC149266xR enumC149266xR = EnumC149266xR.A0p;
        EnumC149266xR enumC149266xR2 = EnumC149266xR.A09;
        EnumC149266xR enumC149266xR3 = EnumC149266xR.A0M;
        EnumC149266xR enumC149266xR4 = EnumC149266xR.A0V;
        EnumC149266xR enumC149266xR5 = EnumC149266xR.A0c;
        EnumC149266xR enumC149266xR6 = EnumC149266xR.A0u;
        EnumC149266xR enumC149266xR7 = EnumC149266xR.A0T;
        EnumC149266xR enumC149266xR8 = EnumC149266xR.A0I;
        EnumC149266xR enumC149266xR9 = EnumC149266xR.A0Z;
        EnumC149266xR enumC149266xR10 = EnumC149266xR.A0d;
        EnumC149266xR enumC149266xR11 = EnumC149266xR.A0J;
        EnumC149266xR enumC149266xR12 = EnumC149266xR.A0e;
        EnumC149266xR enumC149266xR13 = EnumC149266xR.A0G;
        EnumC149266xR enumC149266xR14 = EnumC149266xR.A0R;
        EnumC149266xR enumC149266xR15 = EnumC149266xR.A0m;
        EnumC149266xR enumC149266xR16 = EnumC149266xR.A0y;
        EnumC149266xR enumC149266xR17 = EnumC149266xR.A0f;
        EnumC149266xR enumC149266xR18 = EnumC149266xR.A17;
        EnumC149266xR enumC149266xR19 = EnumC149266xR.A11;
        EnumC149266xR enumC149266xR20 = EnumC149266xR.A0b;
        EnumC149266xR enumC149266xR21 = EnumC149266xR.A0D;
        EnumC149266xR enumC149266xR22 = EnumC149266xR.A0g;
        EnumC149266xR enumC149266xR23 = EnumC149266xR.A0U;
        System.arraycopy(new EnumC149266xR[]{enumC149266xR, enumC149266xR2, enumC149266xR3, enumC149266xR4, enumC149266xR5, enumC149266xR6, enumC149266xR7, enumC149266xR8, enumC149266xR9, enumC149266xR10, enumC149266xR11, enumC149266xR12, enumC149266xR13, enumC149266xR14, enumC149266xR15, enumC149266xR16, enumC149266xR17, enumC149266xR18, enumC149266xR19, enumC149266xR20, enumC149266xR21, enumC149266xR22, enumC149266xR23, EnumC149266xR.A0X, EnumC149266xR.A04, EnumC149266xR.A08, EnumC149266xR.A07}, 0, enumC149266xRArr, 0, 27);
        EnumC149266xR enumC149266xR24 = EnumC149266xR.A0x;
        EnumC149266xR enumC149266xR25 = EnumC149266xR.A0O;
        EnumC149266xR enumC149266xR26 = EnumC149266xR.A0v;
        EnumC149266xR enumC149266xR27 = EnumC149266xR.A12;
        EnumC149266xR enumC149266xR28 = EnumC149266xR.A13;
        EnumC149266xR enumC149266xR29 = EnumC149266xR.A05;
        EnumC149266xR enumC149266xR30 = EnumC149266xR.A0Q;
        EnumC149266xR enumC149266xR31 = EnumC149266xR.A0i;
        System.arraycopy(new EnumC149266xR[]{enumC149266xR24, enumC149266xR25, enumC149266xR26, enumC149266xR27, enumC149266xR28, enumC149266xR29, enumC149266xR30, enumC149266xR31}, 0, enumC149266xRArr, 27, 8);
        this.A0A = enumC149266xRArr;
        this.A0K = new EnumC149266xR[]{enumC149266xR14, EnumC149266xR.A0a, enumC149266xR3, enumC149266xR18, EnumC149266xR.A0H, EnumC149266xR.A0K, EnumC149266xR.A02, enumC149266xR4, enumC149266xR10, enumC149266xR11, enumC149266xR12, enumC149266xR16, enumC149266xR19, enumC149266xR22, enumC149266xR23, enumC149266xR18, enumC149266xR24, enumC149266xR25, enumC149266xR27, enumC149266xR30, enumC149266xR31};
        AnonymousClass706 anonymousClass706 = new AnonymousClass706();
        anonymousClass706.A00 = new C1508570e(AnonymousClass709.A0k, C149366xb.A00, new C149536xs(C70W.A00));
        this.A0F = anonymousClass706;
        C1508770g c1508770g = new C1508770g();
        c1508770g.A00 = AbstractC061004r.A0C(new InterfaceC165467o1[]{C1508970i.A02});
        this.A0E = c1508770g;
        this.A0H = AnonymousClass001.A0t();
        this.A0G = AnonymousClass001.A0t();
        this.A08 = AnonymousClass001.A0t();
        this.A06 = new C70s();
        this.A0C = new C70s();
        this.A03 = new InterfaceC21901AcL[0];
        this.A04 = new InterfaceC21901AcL[0];
        this.A09 = AnonymousClass001.A0t();
        this.A0I = C18N.A10();
    }

    @NeverInline
    public static FbUserSession A00(C186848qi c186848qi) {
        return ((C149256xQ) c186848qi.A07).A0W.Ao4();
    }

    public static final C149336xY A01(InterfaceC21901AcL interfaceC21901AcL, InterfaceC44631Kzp interfaceC44631Kzp, Function0 function0) {
        C24750yX.A0G(function0, 2);
        return new C149336xY(interfaceC21901AcL, interfaceC44631Kzp, AnonymousClass016.A01(function0));
    }

    public static final C1508570e A02(InterfaceC21903AcN interfaceC21903AcN, InterfaceC44631Kzp interfaceC44631Kzp, Function0 function0) {
        return new C1508570e(interfaceC21903AcN, interfaceC44631Kzp, AnonymousClass016.A01(function0));
    }

    public static final C1513072c A03(InterfaceC163087js interfaceC163087js, Function0 function0) {
        return new AbstractC187958sr(interfaceC163087js, AnonymousClass016.A01(function0)) { // from class: X.72c
            public final InterfaceC163087js A00;
            public final C0K4 A01;

            public C1513072c(InterfaceC163087js interfaceC163087js2, C0K4 c0k4) {
                this.A00 = interfaceC163087js2;
                this.A01 = c0k4;
            }

            @Override // p000X.AbstractC187958sr
            public C130956Dz A03(Capabilities capabilities, AbstractC187088rA abstractC187088rA, String str) {
                C0K4 c0k4 = this.A01;
                if (c0k4.isInitialized() || this.A00.BZW(abstractC187088rA)) {
                    return ((AbstractC187958sr) c0k4.getValue()).A03(capabilities, abstractC187088rA, str);
                }
                return null;
            }
        };
    }

    public static void A04(C186848qi c186848qi, int i) {
        c186848qi.A0C(new C187238rR(c186848qi, i));
    }

    public static void A05(C200109dD c200109dD, Object obj) {
        C0X0 c0x0BjJ;
        C140626hx c140626hx = (C140626hx) obj;
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        InterfaceC22349AkA interfaceC22349AkA = c149256xQ.A0W;
        View view = interfaceC22349AkA.Ao0().mView;
        if (view == null || (c0x0BjJ = interfaceC22349AkA.Ar1().BjJ()) == null) {
            return;
        }
        FbUserSession fbUserSessionAo4 = interfaceC22349AkA.Ao4();
        AbstractC204149mZ.A00(c140626hx.AZ5(), view, c0x0BjJ, fbUserSessionAo4, c140626hx.BIw(), c149256xQ.Af6(), c200109dD.A00, c200109dD.A01);
    }

    public final InterfaceC90164Io A06() {
        return (InterfaceC90164Io) this.A0B.A00.get();
    }

    public final C168337u4 A07() {
        this.A0J.invoke(this);
        boolean zA1X = C18N.A1X(A06(), 36321305767331293L);
        InterfaceC22071Af7 interfaceC22071Af7 = this.A0D;
        InterfaceC22070Af6 interfaceC22070Af6 = this.A07;
        Object objAJF = interfaceC22071Af7.AJF(interfaceC22070Af6, this.A08, new C22409Al9(24, this, true));
        C24750yX.A0G(objAJF, 0);
        this.A00 = objAJF;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = this.A09.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(arrayListA0t);
        }
        Iterator it2 = arrayListA0t.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            C148046vF c148046vFAfb = interfaceC22070Af6.Afb();
            C24750yX.A0G(next, 0);
            if (c148046vFAfb.A01.get()) {
                throw AnonymousClass001.A0P("Attempting to add TextSpannableManager after it has been used");
            }
            c148046vFAfb.A00.add(next);
        }
        Iterator it3 = this.A0H.iterator();
        while (it3.hasNext()) {
            ((Function1) it3.next()).invoke(this.A0F);
        }
        Iterator it4 = this.A0G.iterator();
        while (it4.hasNext()) {
            ((Function1) it4.next()).invoke(this.A0E);
        }
        C1508770g c1508770g = this.A0E;
        Map map = c1508770g.A01;
        AnonymousClass709 anonymousClass709 = AnonymousClass709.A0i;
        Iterable iterable = (Iterable) map.get(anonymousClass709);
        if (iterable != null) {
            boolean z = zA1X || this.A04.length == 0;
            c1508770g.A00(anonymousClass709, this.A0C.A00("SurfaceRendererConfig.tombstoneDecoratorOrder()", AbstractC12100Xa.A0m(iterable), z ? this.A0K : this.A04, !z));
        }
        Function0 function0 = this.A01;
        if (function0 != null) {
            List list = (List) function0.invoke();
            C24750yX.A0G(list, 0);
            c1508770g.A00 = list;
        }
        Function0 function02 = this.A02;
        if (function02 != null) {
            AnonymousClass706 anonymousClass706 = this.A0F;
            InterfaceC22152Agc interfaceC22152Agc = (InterfaceC22152Agc) function02.invoke();
            C24750yX.A0G(interfaceC22152Agc, 0);
            anonymousClass706.A00 = interfaceC22152Agc;
        }
        C168337u4 c168337u4 = C168337u4.A03;
        return new C168337u4(new C168377u8(c1508770g), new C168367u7(this.A0F));
    }

    public final Object A08() {
        Object obj = this.A00;
        if (obj != null) {
            return obj;
        }
        C24750yX.A0O("sharedDecorators");
        throw C0RU.createAndThrow();
    }

    public final void A09(Function0 function0) {
        this.A06.A00.add(function0);
    }

    public final void A0A(Function0 function0) {
        this.A0C.A00.add(function0);
    }

    public final void A0B(Function1 function1) {
        this.A0G.add(function1);
    }

    public final void A0C(Function1 function1) {
        this.A0H.add(function1);
    }
}
