package p000X;

import java.util.Arrays;
import java.util.List;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.RYk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55047RYk implements C0RO, Function2 {

    /* renamed from: $t */
    public final int f3236$t;

    public C55047RYk(int i) {
        this.f3236$t = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Object[] objArr;
        switch (this.f3236$t) {
            case 0:
                C53595QQn c53595QQn = (C53595QQn) obj2;
                float f = c53595QQn.A00;
                QQT qqt = new QQT();
                qqt.A00 = f;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i = c53595QQn.A02;
                C52844PuN c52844PuN = new C52844PuN();
                c52844PuN.A00 = i;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                int i2 = c53595QQn.A01;
                C52843PuM c52843PuM = new C52843PuM();
                c52843PuM.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objArr = new Object[]{qqt, c52844PuN, c52843PuM};
                break;
            case 1:
                C53587QQa c53587QQa = (C53587QQa) obj2;
                Boolean boolValueOf = Boolean.valueOf(c53587QQa.A01);
                int i3 = c53587QQa.A00;
                C52842PuL c52842PuL = new C52842PuL();
                c52842PuL.A00 = i3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                objArr = new Object[]{boolValueOf, c52842PuL};
                break;
            case 2:
                boolean zA1U = AnonymousClass001.A1U(obj2);
                StringBuilder sbA18 = AbstractC50864Ofz.A18(obj, 0);
                sbA18.append("Writing setLink to physical stream: buffer=");
                sbA18.append(obj);
                C24750yX.A0G(AbstractC50864Ofz.A17(", flushing=", sbA18, zA1U), 1);
                Arrays.copyOf(new Object[0], 0);
                return C0Es.A00;
            case 3:
                InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) obj;
                List list = (List) obj2;
                InterfaceC55774RpA interfaceC55774RpA = QDX.A00;
                C24750yX.A0I(interfaceC09800Mt, list);
                List listA00 = AbstractC53813Qbn.A00(list, C5I7.A00);
                C24750yX.A0F(listA00);
                return AbstractC53813Qbn.A01(listA00, new C55043RYg(list, 23), interfaceC09800Mt);
            case 4:
                InterfaceC09800Mt interfaceC09800Mt2 = (InterfaceC09800Mt) obj;
                List list2 = (List) obj2;
                InterfaceC55774RpA interfaceC55774RpA2 = QDX.A00;
                C24750yX.A0I(interfaceC09800Mt2, list2);
                List listA002 = AbstractC53813Qbn.A00(list2, C5I7.A00);
                C24750yX.A0F(listA002);
                C47R c47rA01 = AbstractC53813Qbn.A01(listA002, new C55043RYg(list2, 24), interfaceC09800Mt2);
                if (c47rA01 != null) {
                    return AbstractC53297QAy.A00(c47rA01);
                }
                return null;
            default:
                return null;
        }
        return AbstractC16250gj.A1D(objArr);
    }
}
