package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.common.stringformat.StringFormatUtil;
import com.google.common.base.Preconditions;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JYS {
    public static void A00(InterfaceC44455Kwx interfaceC44455Kwx, L02 l02, L02 l022, C118825ig c118825ig) {
        if (l02 != null) {
            int iAeo = l022.Aeo();
            J3W j3w = new J3W();
            j3w.A01 = l02;
            j3w.A00 = iAeo;
            C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
            L02 l023 = j3w.A01;
            c36597Ha8.A00.A03(c118825ig.A00, l023.BGX()).A03(j3w, interfaceC44455Kwx, c118825ig);
        }
    }

    public int A01() {
        if ((this instanceof C38914IcK) || (this instanceof C38913IcJ)) {
            return 36;
        }
        if (this instanceof C38912IcI) {
            return 40;
        }
        if (this instanceof C38911IcH) {
            return 35;
        }
        if (this instanceof C38910IcG) {
            return 40;
        }
        return !(this instanceof C38909IcF) ? 38 : 36;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x009a, code lost:
    
        r2 = r12.B0l(35);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r2 != null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00a2, code lost:
    
        return null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A02(C36599HaA c36599HaA, L02 l02, C118825ig c118825ig) {
        int iHashCode;
        int i;
        C0NH c0nhA0I;
        StringBuilder sbA0k;
        String str;
        int iHashCode2;
        LinkedList linkedListA11;
        L02 l02B0l;
        if (this instanceof C38914IcK) {
            return Boolean.valueOf(c36599HaA.A01(c118825ig, L02.A07(l02)).ASi(AbstractC42032JuC.A01(c118825ig), JOA.A00(l02.AwH(35))));
        }
        if (this instanceof C38913IcJ) {
            InterfaceC44590KzA interfaceC44590KzAA01 = c36599HaA.A01(c118825ig, L02.A07(l02));
            if (interfaceC44590KzAA01 == null) {
                return null;
            }
            return interfaceC44590KzAA01.BMc(AbstractC42032JuC.A01(c118825ig), JOA.A00(l02.AwH(35)));
        }
        if (this instanceof C38912IcI) {
            L02 l02B0l2 = l02.B0l(36);
            if (l02B0l2 == null) {
                C18960nH.A0E("NTRefSwitchReferenceSubscriber", "Template on is null in NTRefSwitchReferenceSubscriber");
                return null;
            }
            C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
            Context context = c118825ig.A00;
            Object objA02 = c36597Ha8.A00.A03(context, l02B0l2.BGX()).A02(c36599HaA, l02B0l2, c118825ig);
            Iterator it = L02.A09(l02).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                L02 l02A14 = AbstractC36435HSq.A14(it);
                if (AbstractC41819JoC.A02(objA02, AbstractC41819JoC.A00(c118825ig, l02A14.getString(36)))) {
                    l02B0l = l02A14.B0l(38);
                    if (l02B0l == null) {
                        break;
                    }
                }
            }
            return AbstractC42032JuC.A01(c118825ig).A00.A00.A03(context, l02B0l.BGX()).A02(c36599HaA, l02B0l, c118825ig);
        }
        if (this instanceof C38911IcH) {
            String strA06 = L02.A06(l02);
            linkedListA11 = null;
            if (!TextUtils.isEmpty(strA06)) {
                try {
                    return C42033JuD.A00(C18N.A18(strA06).get("v"));
                } catch (JSONException e) {
                    AbstractC41934Js0.A00(c118825ig, e);
                    return null;
                }
            }
        } else {
            if (!(this instanceof C38910IcG)) {
                if (this instanceof C38909IcF) {
                    C24750yX.A0I(l02, c118825ig);
                    int i2 = 40;
                    int i3 = -16777216;
                    if (C0BV.A01(JEP.A00(c118825ig).BHB())) {
                        i2 = 35;
                        i3 = -1;
                    }
                    return Integer.toHexString(l02.Af3(c118825ig, i2, i2, i3));
                }
                C38908IcE c38908IcE = (C38908IcE) this;
                String strA04 = L02.A04(l02);
                if (C0BV.A01(JEP.A00(c118825ig).BHB())) {
                    try {
                        iHashCode = strA04.hashCode();
                    } catch (Exception unused) {
                        iHashCode = 0;
                    }
                    i = -1;
                    switch (iHashCode) {
                        case -1923613764:
                            i = -5683201;
                            break;
                        case -789823281:
                            break;
                        case -385178991:
                        case -385178990:
                        case -385178988:
                        case 944353155:
                            i = 872415231;
                            break;
                        case 81009:
                            i = -46782;
                            break;
                        case 2041946:
                            i = -12412161;
                            break;
                        case 68081379:
                            i = -12200360;
                            break;
                        case 944353184:
                            i = 1476395007;
                            break;
                        case 944353219:
                        case 944353277:
                            i = -2130706433;
                            break;
                        default:
                            c0nhA0I = C18N.A0I(c38908IcE.A00);
                            sbA0k = AnonymousClass001.A0k();
                            str = "Unexpected dark semantic color: ";
                            c0nhA0I.DBI("NTMigSemanticColorReferenceSubscriber", C18P.A0n(str, strA04, sbA0k));
                            break;
                    }
                } else {
                    try {
                        iHashCode2 = strA04.hashCode();
                    } catch (Exception unused2) {
                        iHashCode2 = 0;
                    }
                    i = -16777216;
                    switch (iHashCode2) {
                        case -1923613764:
                            i = -6278145;
                            break;
                        case -789823281:
                            break;
                        case -385178991:
                        case -385178990:
                            i = 167772160;
                            break;
                        case -385178988:
                            i = 251658240;
                            break;
                        case 81009:
                            i = -50637;
                            break;
                        case 2041946:
                            i = -16089857;
                            break;
                        case 68081379:
                            i = -13513658;
                            break;
                        case 944353155:
                            i = 520093696;
                            break;
                        case 944353184:
                            i = 855638016;
                            break;
                        case 944353219:
                            i = 1442840576;
                            break;
                        case 944353277:
                            i = Integer.MIN_VALUE;
                            break;
                        default:
                            c0nhA0I = C18N.A0I(c38908IcE.A00);
                            sbA0k = AnonymousClass001.A0k();
                            str = "Unexpected light semantic color: ";
                            c0nhA0I.DBI("NTMigSemanticColorReferenceSubscriber", C18P.A0n(str, strA04, sbA0k));
                            break;
                    }
                }
                return Integer.toHexString(i);
            }
            L02 l02B0l3 = l02.B0l(36);
            JOA joaA00 = JOA.A00(l02.AwH(38));
            InterfaceC44590KzA interfaceC44590KzAA012 = c36599HaA.A01(c118825ig, l02.getString(42));
            C42033JuD.A06(interfaceC44590KzAA012, "Cannot find state %s");
            Preconditions.checkNotNull(interfaceC44590KzAA012);
            Object objBMc = interfaceC44590KzAA012.BMc(AbstractC42032JuC.A01(c118825ig), joaA00);
            if (!(objBMc instanceof List)) {
                AbstractC41934Js0.A02(c118825ig, "Received non List value to for-each on.");
                return AnonymousClass001.A0t();
            }
            linkedListA11 = C18N.A11();
            for (Object obj : (List) objBMc) {
                if (obj instanceof Map) {
                    Object obj2 = ((Map) obj).get("__key");
                    if (obj2 instanceof String) {
                        linkedListA11.add(AbstractC40442JEl.A00(joaA00, interfaceC44590KzAA012, l02B0l3, c118825ig, (String) obj2, L02.A04(l02)));
                    } else {
                        AbstractC41934Js0.A02(c118825ig, "Received a for each item with invalid or no __key.");
                    }
                } else {
                    AbstractC41934Js0.A02(c118825ig, "Received a for each item that is not a Map.");
                }
            }
        }
        return linkedListA11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void A03(J3W j3w, InterfaceC44455Kwx interfaceC44455Kwx, C118825ig c118825ig) {
        Set set;
        C38945Icp c38945Icp;
        InterfaceC44590KzA interfaceC44590KzAA01;
        if (this instanceof C38914IcK) {
            L02 l02 = j3w.A01;
            int iAeo = l02.Aeo();
            String strA07 = L02.A07(l02);
            List listAwH = l02.AwH(35);
            int i = j3w.A00;
            JOA joaA00 = JOA.A00(listAwH);
            C38946Icq c38946Icq = new C38946Icq();
            c38946Icq.A03 = AbstractC93734aB.A1C(c118825ig);
            c38946Icq.A01 = iAeo;
            c38946Icq.A00 = i;
            c38946Icq.A02 = joaA00;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44590KzAA01 = AbstractC42032JuC.A04(c118825ig).A01(c118825ig, strA07);
            c38945Icp = c38946Icq;
        } else if (this instanceof C38913IcJ) {
            L02 l022 = j3w.A01;
            String strA072 = L02.A07(l022);
            List listAwH2 = l022.AwH(35);
            C36598Ha9 c36598Ha9A01 = AbstractC42032JuC.A01(c118825ig);
            JOA joaA002 = JOA.A00(listAwH2);
            C38944Ico c38944Ico = new C38944Ico();
            c38944Ico.A01 = AbstractC93734aB.A1C(c36598Ha9A01);
            c38944Ico.A00 = joaA002;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC44590KzA interfaceC44590KzAA012 = AbstractC42032JuC.A04(c118825ig).A01(c118825ig, strA072);
            interfaceC44590KzAA01 = interfaceC44590KzAA012;
            c38945Icp = c38944Ico;
            if (interfaceC44590KzAA012 == null) {
                AbstractC41934Js0.A01(c118825ig, AnonymousClass001.A0P(StringFormatUtil.formatStrLocaleSafe("No state scope found for state ID %s; was it initialized properly?", strA072)));
                return;
            }
        } else {
            if (this instanceof C38912IcI) {
                L02 l023 = j3w.A01;
                int i2 = j3w.A00;
                KEQ keq = new KEQ();
                keq.A03 = AbstractC93744aC.A0A();
                keq.A02 = AbstractC93734aB.A1C(c118825ig);
                keq.A01 = l023;
                keq.A00 = i2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                A00(keq, l023.B0l(36), l023, c118825ig);
                A00(keq, l023.B0l(35), l023, c118825ig);
                Iterator it = L02.A09(l023).iterator();
                while (it.hasNext()) {
                    A00(keq, AbstractC36435HSq.A14(it).B0l(38), l023, c118825ig);
                }
                set = keq.A03;
                set.add(interfaceC44455Kwx);
            }
            if ((this instanceof C38911IcH) || !(this instanceof C38910IcG)) {
                return;
            }
            L02 l024 = j3w.A01;
            int iAeo2 = l024.Aeo();
            String string = l024.getString(42);
            JOA joaA003 = JOA.A00(l024.AwH(38));
            int i3 = j3w.A00;
            C38945Icp c38945Icp2 = new C38945Icp();
            c38945Icp2.A03 = AbstractC93734aB.A1C(c118825ig);
            c38945Icp2.A01 = iAeo2;
            c38945Icp2.A02 = joaA003;
            c38945Icp2.A00 = i3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            InterfaceC44590KzA interfaceC44590KzAA013 = AbstractC42032JuC.A04(c118825ig).A01(c118825ig, string);
            C42033JuD.A06(interfaceC44590KzAA013, "Cannot find state %s");
            Preconditions.checkNotNull(interfaceC44590KzAA013);
            interfaceC44590KzAA01 = interfaceC44590KzAA013;
            c38945Icp = c38945Icp2;
        }
        interfaceC44590KzAA01.A6S(AbstractC42032JuC.A01(c118825ig), c38945Icp);
        set = ((AbstractC42615KEk) c38945Icp).A00;
        set.add(interfaceC44455Kwx);
    }
}
