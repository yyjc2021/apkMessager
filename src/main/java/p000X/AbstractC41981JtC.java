package p000X;

import com.facebook.common.callercontext.CallerContext;
import kotlin.jvm.functions.Function1;

/* renamed from: X.JtC */
/* loaded from: classes8.dex */
public abstract class AbstractC41981JtC {
    public static final C37911I0e A00(C41605JkL c41605JkL, InterfaceC44092Kqx interfaceC44092Kqx, C41681s6 c41681s6) {
        C37911I0e c37911I0eA01;
        EnumC39736Iu5 enumC39736Iu5;
        switch (c41605JkL.A00.ordinal()) {
            case 0:
                c37911I0eA01 = AbstractC41931Jrw.A03(c41681s6);
                break;
            case 1:
                c37911I0eA01 = AbstractC41931Jrw.A02(c41681s6);
                break;
            case 2:
                C24750yX.A0G(c41681s6, 0);
                c37911I0eA01 = new C37911I0e(EnumC39897Iwg.A07, c41681s6);
                break;
            case 3:
                C24750yX.A0G(c41681s6, 0);
                c37911I0eA01 = new C37911I0e(EnumC39897Iwg.A04, c41681s6);
                break;
            case 4:
                c37911I0eA01 = AbstractC41931Jrw.A00(c41681s6);
                break;
            case 5:
                c37911I0eA01 = AbstractC41931Jrw.A01(c41681s6);
                c37911I0eA01.A03 = EnumC39897Iwg.A03;
                c37911I0eA01.A00 = 0;
                break;
            default:
                throw C18N.A16();
        }
        if (interfaceC44092Kqx.equals(K7K.A00)) {
            enumC39736Iu5 = EnumC39736Iu5.A02;
        } else {
            if (!(interfaceC44092Kqx instanceof K7J)) {
                throw C18N.A16();
            }
            enumC39736Iu5 = EnumC39736Iu5.A03;
        }
        c37911I0eA01.A02 = enumC39736Iu5;
        if (interfaceC44092Kqx instanceof K7J) {
            long j = ((K7J) interfaceC44092Kqx).A00;
            C41731sB c41731sB = c41681s6.A0E;
            C24750yX.A0C(c41731sB);
            c37911I0eA01.A0S(c41731sB.A00(C2H6.A00(c41731sB, j)));
        } else if (!(interfaceC44092Kqx instanceof K7K)) {
            throw C18N.A16();
        }
        c37911I0eA01.A05 = c41605JkL.A02;
        c37911I0eA01.A0T(c41605JkL.A01.intValue() != 0 ? C0RG.A01 : C0RG.A00);
        return c37911I0eA01;
    }

    public static final JXI A01(C41590Jk6 c41590Jk6, C41681s6 c41681s6) {
        JXE jxe;
        InterfaceC44093Kqy interfaceC44093Kqy = c41590Jk6.A01;
        if (C24750yX.areEqual(interfaceC44093Kqy, K7M.A00)) {
            jxe = new JXE(C0RG.A00);
        } else {
            if (!(interfaceC44093Kqy instanceof K7L)) {
                throw C18N.A16();
            }
            jxe = new JXE(C0RG.A0C);
            long j = ((K7L) interfaceC44093Kqy).A00;
            C41731sB c41731sB = c41681s6.A0E;
            C24750yX.A0C(c41731sB);
            jxe.A02 = c41731sB.A00(C2H6.A00(c41731sB, j));
        }
        int iOrdinal = c41590Jk6.A00.ordinal();
        jxe.A06 = iOrdinal != 0 ? iOrdinal != 1 ? EnumC39875IwK.A02 : EnumC39875IwK.A03 : EnumC39875IwK.A04;
        return jxe.A00();
    }

    public static final C1GB A02(C41605JkL c41605JkL, JWS jws, InterfaceC44092Kqx interfaceC44092Kqx, C41590Jk6 c41590Jk6, C1GB c1gb, InterfaceC881248q interfaceC881248q, String str, Function1 function1, boolean z) {
        C1GB c1gbA0T;
        boolean zA1X = C18N.A1X(C41868Jqo.A00(), 72340482059146508L);
        C41681s6 c41681s6AgU = interfaceC881248q.AgU();
        if (zA1X) {
            AbstractC37926I0w abstractC37926I0wA0q = AbstractC40391JCi.A00(c41681s6AgU).A0q(c1gb);
            abstractC37926I0wA0q.A06 = jws != null ? jws.A00() : null;
            abstractC37926I0wA0q.A08 = jws != null ? jws.A01 : null;
            abstractC37926I0wA0q.A0s(c41605JkL == null ? null : A00(c41605JkL, interfaceC44092Kqx, c41681s6AgU));
            abstractC37926I0wA0q.A02 = c41590Jk6 == null ? null : A01(c41590Jk6, c41681s6AgU);
            abstractC37926I0wA0q.A0B = z;
            abstractC37926I0wA0q.A07 = function1 != null ? AbstractC165607oQ.A0b(function1) : null;
            abstractC37926I0wA0q.A09 = str;
            c1gbA0T = abstractC37926I0wA0q.A0T(CallerContext.A0B("FDSPressedState"));
            if (c1gbA0T == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        } else {
            C24750yX.A0G(c41681s6AgU, 0);
            AbstractC37926I0w abstractC37926I0wA0q2 = new I1O(c41681s6AgU).A0q(c1gb);
            abstractC37926I0wA0q2.A06 = jws != null ? jws.A00() : null;
            abstractC37926I0wA0q2.A08 = jws != null ? jws.A01 : null;
            abstractC37926I0wA0q2.A0s(c41605JkL == null ? null : A00(c41605JkL, interfaceC44092Kqx, c41681s6AgU));
            abstractC37926I0wA0q2.A02 = c41590Jk6 == null ? null : A01(c41590Jk6, c41681s6AgU);
            abstractC37926I0wA0q2.A0B = z;
            abstractC37926I0wA0q2.A07 = function1 != null ? AbstractC165607oQ.A0b(function1) : null;
            abstractC37926I0wA0q2.A09 = str;
            c1gbA0T = abstractC37926I0wA0q2.A0T(CallerContext.A0B("FDSPressedState"));
            if (c1gbA0T == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
        }
        return c1gbA0T;
    }

    public static final C1GB A03(C41605JkL c41605JkL, JWS jws, InterfaceC44092Kqx interfaceC44092Kqx, C1GB c1gb, InterfaceC881248q interfaceC881248q, String str) {
        return A02(c41605JkL, jws, interfaceC44092Kqx, null, c1gb, interfaceC881248q, str, null, false);
    }

    public static final C1GB A04(JWS jws, InterfaceC44092Kqx interfaceC44092Kqx, C41590Jk6 c41590Jk6, C1GB c1gb, InterfaceC881248q interfaceC881248q) {
        return A02(null, jws, interfaceC44092Kqx, c41590Jk6, c1gb, interfaceC881248q, null, null, false);
    }
}
