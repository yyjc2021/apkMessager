package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JBR {
    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC44123KrT A00(HTZ htz, long j) {
        long jA02;
        long jA022;
        IFr iFr;
        InterfaceC44123KrT interfaceC44123KrTA00;
        int i = 0;
        int i2 = htz.A05;
        if (i2 == 16598) {
            interfaceC44123KrTA00 = new IFs(AbstractC41820JoD.A01(htz, j), JBT.A00(htz.A0H(), 0.0f, 0.0f));
        } else {
            if (i2 == 16588) {
                long jA01 = AbstractC41820JoD.A01(htz, j);
                float fA00 = JBT.A00(htz.A0I(), 0.0f, 0.0f);
                float fAp7 = htz.Ap7(42, 0.0f);
                float fAp72 = htz.Ap7(40, 0.0f);
                boolean z = htz.getBoolean(38, true);
                IFr iFr2 = new IFr();
                iFr2.A03 = jA01;
                iFr2.A01 = fA00;
                iFr2.A02 = fAp7;
                iFr2.A00 = fAp72;
                iFr2.A04 = z;
                iFr = iFr2;
            } else {
                if (i2 == 16597) {
                    String strA0H = htz.A0H();
                    float fA002 = AbstractC36440HSv.A00(j);
                    float fA003 = JBT.A00(strA0H, 0.0f, fA002);
                    String strA0F = htz.A0F();
                    float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                    jA02 = AbstractC41820JoD.A02(strA0F, fIntBitsToFloat, fA003);
                    jA022 = JF1.A00(JBT.A00(htz.A0G(), 0.0f, fA002), JBT.A00(htz.A0E(), 0.0f, fIntBitsToFloat));
                } else if (i2 == 16604) {
                    String strA0H2 = htz.A0H();
                    float fA004 = AbstractC36440HSv.A00(j);
                    float fA005 = JBT.A00(strA0H2, 0.0f, fA004);
                    String strA0F2 = htz.A0F();
                    float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                    jA02 = AbstractC41820JoD.A02(strA0F2, fIntBitsToFloat2, fA005);
                    jA022 = AbstractC41820JoD.A02(htz.A0G(), fIntBitsToFloat2, JBT.A00(htz.A0E(), 0.0f, fA004));
                    i = 1;
                } else if (i2 == 16601) {
                    String strA0F3 = htz.A0F();
                    float fA006 = AbstractC36440HSv.A00(j);
                    float fA007 = JBT.A00(strA0F3, 0.0f, fA006);
                    String strA0I = htz.A0I();
                    float fIntBitsToFloat3 = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                    long jA023 = AbstractC41820JoD.A02(strA0I, fIntBitsToFloat3, fA007);
                    long jA00 = JF1.A00(JBT.A00(htz.A0H(), 0.0f, fA006), JBT.A00(htz.A0G(), 0.0f, fIntBitsToFloat3));
                    float fA008 = JBT.A00(htz.A0E(), 0.0f, 0.0f);
                    IFq iFq = new IFq();
                    iFq.A02 = jA023;
                    iFq.A01 = jA00;
                    iFq.A00 = fA008;
                    iFr = iFq;
                } else {
                    if (i2 != 16593) {
                        throw AnonymousClass001.A0L("Unknown canvas shape.");
                    }
                    interfaceC44123KrTA00 = JBP.A00(htz, j);
                }
                interfaceC44123KrTA00 = new IFt(jA02, jA022, i);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC44123KrTA00 = iFr;
        }
        return interfaceC44123KrTA00;
    }
}
