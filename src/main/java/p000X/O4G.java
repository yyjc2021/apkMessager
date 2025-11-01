package p000X;

import com.google.common.base.Function;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class O4G implements Function {
    public static final O4G A00 = new O4G();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // com.google.common.base.Function
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        InterfaceC50774Oe4 interfaceC50774Oe4A9i;
        InterfaceC50772Oe2 interfaceC50772Oe2Ao7;
        ?? A0t;
        InterfaceC50772Oe2 interfaceC50772Oe2Ao72;
        InterfaceC50800OeU interfaceC50800OeUAoB;
        EnumC46620MIc enumC46620MIcAoM;
        InterfaceC50773Oe3 interfaceC50773Oe3AoA;
        InterfaceC50775Oe5 interfaceC50775Oe5 = (InterfaceC50775Oe5) obj;
        if (interfaceC50775Oe5 != null) {
            interfaceC50774Oe4A9i = interfaceC50775Oe5.A9i();
            if (interfaceC50774Oe4A9i != null && (interfaceC50773Oe3AoA = interfaceC50774Oe4A9i.AoA()) != null) {
                interfaceC50772Oe2Ao7 = interfaceC50773Oe3AoA.Ao7();
            }
            String strName = "DELETED";
            if (interfaceC50772Oe2Ao7 == null) {
                A0t = AnonymousClass001.A0t();
                InterfaceC50773Oe3 interfaceC50773Oe3AoA2 = interfaceC50774Oe4A9i.AoA();
                if (interfaceC50773Oe3AoA2 != null && (interfaceC50772Oe2Ao72 = interfaceC50773Oe3AoA2.Ao7()) != null && (interfaceC50800OeUAoB = interfaceC50772Oe2Ao72.AoB()) != null) {
                    InterfaceC50771Oe1 interfaceC50771Oe1AoL = interfaceC50800OeUAoB.AoL();
                    if (interfaceC50771Oe1AoL != null && (enumC46620MIcAoM = interfaceC50771Oe1AoL.AoM()) != null) {
                        strName = enumC46620MIcAoM.name();
                    }
                    C4GG c4ggA0e = C18N.A0e(interfaceC50800OeUAoB.AaI());
                    while (c4ggA0e.hasNext()) {
                        A0t.add(AbstractC47404MhZ.A00(((InterfaceC50770Oe0) c4ggA0e.next()).A9h()));
                    }
                }
            } else {
                A0t = C17700kr.A00;
            }
            MT6 mt6 = new MT6();
            mt6.A01 = strName;
            mt6.A02 = A0t;
            mt6.A00 = System.currentTimeMillis();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return mt6;
        }
        interfaceC50774Oe4A9i = null;
        interfaceC50772Oe2Ao7 = null;
        String strName2 = "DELETED";
        if (interfaceC50772Oe2Ao7 == null) {
        }
        MT6 mt62 = new MT6();
        mt62.A01 = strName2;
        mt62.A02 = A0t;
        mt62.A00 = System.currentTimeMillis();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return mt62;
    }
}
