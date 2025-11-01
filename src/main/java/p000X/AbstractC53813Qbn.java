package p000X;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qbn */
/* loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC53813Qbn {
    public static final List A00(List list, C5I8 c5i8) {
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(A02((InterfaceC24730yV) it.next(), c5i8));
        }
        return arrayListA1R;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C47R A01(List list, Function0 function0, InterfaceC09800Mt interfaceC09800Mt) {
        C55068RZh c55068RZh;
        C24750yX.A0G(list, 1);
        if (AbstractC93744aC.A1U(Collection.class, interfaceC09800Mt) || AbstractC93744aC.A1U(List.class, interfaceC09800Mt) || AbstractC93744aC.A1U(List.class, interfaceC09800Mt) || AbstractC93744aC.A1U(ArrayList.class, interfaceC09800Mt)) {
            return new C2WP((C47R) list.get(0));
        }
        if (AbstractC93744aC.A1U(HashSet.class, interfaceC09800Mt)) {
            C47R c47r = (C47R) list.get(0);
            C24750yX.A0G(c47r, 1);
            C55422Rhc c55422Rhc = new C55422Rhc(c47r);
            SerialDescriptor descriptor = c47r.getDescriptor();
            C24750yX.A0G(descriptor, 1);
            c55422Rhc.A00 = new C55427Rhh(descriptor);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return c55422Rhc;
        }
        if (AbstractC93744aC.A1U(Set.class, interfaceC09800Mt) || AbstractC93744aC.A1U(Set.class, interfaceC09800Mt) || AbstractC93744aC.A1U(LinkedHashSet.class, interfaceC09800Mt)) {
            return new C55423Rhd((C47R) list.get(0));
        }
        if (AbstractC93744aC.A1U(HashMap.class, interfaceC09800Mt)) {
            return new C55431Rhl((C47R) list.get(0), (C47R) list.get(1));
        }
        if (AbstractC93744aC.A1U(Map.class, interfaceC09800Mt) || AbstractC93744aC.A1U(Map.class, interfaceC09800Mt) || AbstractC93744aC.A1U(LinkedHashMap.class, interfaceC09800Mt)) {
            return new C111075It((C47R) list.get(0), (C47R) list.get(1));
        }
        if (AbstractC93744aC.A1U(Map.Entry.class, interfaceC09800Mt)) {
            C47R c47r2 = (C47R) list.get(0);
            C47R c47r3 = (C47R) list.get(1);
            C24750yX.A0G(c47r2, 0);
            C24750yX.A0G(c47r3, 1);
            C55424Rhe c55424Rhe = new C55424Rhe();
            ((AbstractC55067RZg) c55424Rhe).A00 = c47r2;
            c55424Rhe.A01 = c47r3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55424Rhe.A00 = AbstractC51136Okk.A01("kotlin.collections.Map.Entry", new C55044RYh(c47r3, c47r2, 11), C5IO.A00);
            c55068RZh = c55424Rhe;
        } else if (AbstractC93744aC.A1U(C03R.class, interfaceC09800Mt)) {
            C47R c47r4 = (C47R) list.get(0);
            C47R c47r5 = (C47R) list.get(1);
            C24750yX.A0G(c47r4, 0);
            C24750yX.A0G(c47r5, 1);
            C55425Rhf c55425Rhf = new C55425Rhf();
            ((AbstractC55067RZg) c55425Rhf).A00 = c47r4;
            c55425Rhf.A01 = c47r5;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55425Rhf.A00 = AbstractC51136Okk.A00("X.03R", new C55044RYh(c47r5, c47r4, 12));
            c55068RZh = c55425Rhf;
        } else {
            if (!AbstractC93744aC.A1U(C0MK.class, interfaceC09800Mt)) {
                if (!AbstractC069308o.A00(interfaceC09800Mt).isArray()) {
                    C47R[] c47rArr = (C47R[]) list.toArray(new C47R[0]);
                    return QTp.A01(interfaceC09800Mt, (C47R[]) Arrays.copyOf(c47rArr, c47rArr.length));
                }
                Object objInvoke = function0.invoke();
                C24750yX.A0K(objInvoke, AbstractC93724aA.A00(1449));
                InterfaceC09800Mt interfaceC09800Mt2 = (InterfaceC09800Mt) objInvoke;
                C47R c47r6 = (C47R) list.get(0);
                C24750yX.A0G(interfaceC09800Mt2, 0);
                C24750yX.A0G(c47r6, 1);
                return new C55420Rha(interfaceC09800Mt2, c47r6);
            }
            C47R c47r7 = (C47R) list.get(0);
            C47R c47r8 = (C47R) list.get(1);
            C47R c47r9 = (C47R) list.get(2);
            C24750yX.A0G(c47r7, 0);
            C24750yX.A0G(c47r8, 1);
            C24750yX.A0G(c47r9, 2);
            C55068RZh c55068RZh2 = new C55068RZh();
            c55068RZh2.A00 = c47r7;
            c55068RZh2.A01 = c47r8;
            c55068RZh2.A02 = c47r9;
            c55068RZh2.A03 = AbstractC51136Okk.A00("X.0MK", new C55046RYj(c55068RZh2, 29));
            c55068RZh = c55068RZh2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c55068RZh;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x00ae A[PHI: r1
      0x00ae: PHI (r1v12 X.47R) = (r1v11 X.47R), (r1v15 X.47R) binds: [B:94:0x0098, B:97:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C47R A02(InterfaceC24730yV interfaceC24730yV, C5I8 c5i8) {
        C47R c47rAWV;
        C47R c47rA01;
        InterfaceC09180Jh interfaceC09180JhAek;
        int iA1W = AbstractC93744aC.A1W(interfaceC24730yV);
        InterfaceC09180Jh interfaceC09180JhAek2 = interfaceC24730yV.Aek();
        if (!(interfaceC09180JhAek2 instanceof InterfaceC09800Mt)) {
            throw AnonymousClass002.A05(interfaceC09180JhAek2, "Only KClass supported as classifier, got ", AnonymousClass001.A0k());
        }
        InterfaceC09800Mt interfaceC09800Mt = (InterfaceC09800Mt) interfaceC09180JhAek2;
        boolean zBZ5 = interfaceC24730yV.BZ5();
        List<C21190rF> listAZe = interfaceC24730yV.AZe();
        ArrayList arrayListA1R = AnonymousClass177.A1R(listAZe);
        for (C21190rF c21190rF : listAZe) {
            C24750yX.A0G(c21190rF, iA1W);
            InterfaceC24730yV interfaceC24730yV2 = c21190rF.A01;
            if (interfaceC24730yV2 == null) {
                throw AnonymousClass002.A05(interfaceC24730yV2, "Star projections in type arguments are not allowed, but had ", AnonymousClass001.A0k());
            }
            arrayListA1R.add(interfaceC24730yV2);
        }
        if (arrayListA1R.isEmpty()) {
            C24750yX.A0G(interfaceC09800Mt, iA1W);
            if (AbstractC069308o.A00(interfaceC09800Mt).isInterface()) {
                c5i8.A00.get(interfaceC09800Mt);
            }
            if (zBZ5) {
                c47rAWV = QDX.A03.AWV(interfaceC09800Mt);
            } else {
                c47rAWV = QDX.A02.AWV(interfaceC09800Mt);
                if (c47rAWV != null) {
                }
                if (arrayListA1R.isEmpty()) {
                    List listA00 = A00(arrayListA1R, c5i8);
                    if (listA00 != null) {
                        c47rA01 = A01(listA00, new C55043RYg(arrayListA1R, 25), interfaceC09800Mt);
                    }
                    interfaceC09180JhAek = interfaceC24730yV.Aek();
                    if (!(interfaceC09180JhAek instanceof InterfaceC09800Mt)) {
                        throw AnonymousClass002.A05(interfaceC09180JhAek, "Only KClass supported as classifier, got ", AnonymousClass001.A0k());
                    }
                    InterfaceC09800Mt interfaceC09800Mt2 = (InterfaceC09800Mt) interfaceC09180JhAek;
                    C24750yX.A0G(interfaceC09800Mt2, iA1W);
                    String strA01 = AbstractC069208n.A01(((C08O) interfaceC09800Mt2).A00);
                    if (strA01 == null) {
                        strA01 = "<local class name not available>";
                    }
                    throw new C79363mS(AbstractC10760Rg.A0k("Serializer for class '", strA01, "' is not found.\nPlease ensure that class is marked as '@Serializable' and that the serialization compiler plugin is applied.\n"));
                }
                c47rA01 = QTp.A01(interfaceC09800Mt, new C47R[iA1W]);
                if (c47rA01 == null) {
                    c47rA01 = (C47R) QCW.A00.get(interfaceC09800Mt);
                }
                if (c47rA01 != null) {
                    c5i8.A00.get(interfaceC09800Mt);
                    if (AbstractC069308o.A00(interfaceC09800Mt).isInterface()) {
                        c47rA01 = new PolymorphicSerializer(interfaceC09800Mt);
                        if (zBZ5) {
                            c47rA01 = AbstractC53297QAy.A00(c47rA01);
                        }
                        if (c47rA01 != null) {
                            return c47rA01;
                        }
                    }
                } else {
                    if (zBZ5) {
                    }
                    if (c47rA01 != null) {
                    }
                }
                interfaceC09180JhAek = interfaceC24730yV.Aek();
                if (!(interfaceC09180JhAek instanceof InterfaceC09800Mt)) {
                }
            }
        } else {
            InterfaceC55774RpA interfaceC55774RpA = QDX.A00;
            C24750yX.A0G(interfaceC09800Mt, iA1W);
            if (zBZ5) {
                interfaceC55774RpA = QDX.A01;
            }
            Object objAWh = interfaceC55774RpA.AWh(arrayListA1R, interfaceC09800Mt);
            if (objAWh instanceof C0AK) {
                objAWh = null;
            }
            c47rAWV = (C47R) objAWh;
        }
        if (c47rAWV != null) {
            return c47rAWV;
        }
        if (arrayListA1R.isEmpty()) {
        }
        if (c47rA01 != null) {
        }
        interfaceC09180JhAek = interfaceC24730yV.Aek();
        if (!(interfaceC09180JhAek instanceof InterfaceC09800Mt)) {
        }
    }
}
