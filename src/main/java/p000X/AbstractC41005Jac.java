package p000X;

import com.mapbox.mapboxsdk.style.layers.Property;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jac, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41005Jac {
    public static final C38293IFd A00(C118825ig c118825ig, HTZ htz, long j) {
        if (htz.A05 != 16621) {
            throw AnonymousClass001.A0L("Expected Canvas group command.");
        }
        String strA0F = htz.A0F();
        float fA00 = AbstractC36440HSv.A00(j);
        float fA002 = JBT.A00(strA0F, fA00, fA00);
        String strA0G = htz.A0G();
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        long jA00 = JF1.A00(fA002, JBT.A00(strA0G, fIntBitsToFloat, fIntBitsToFloat));
        HTZ htzB0l = htz.B0l(38);
        IFx iFxA00 = htzB0l != null ? JBS.A00(htzB0l, j) : IFx.A07;
        HTZ htzA08 = htz.A08();
        IFp iFpA00 = htzA08 != null ? JBP.A00(htzA08, jA00) : null;
        boolean z = htz.getBoolean(41, false);
        List listA0J = htz.A0J();
        C24750yX.A0C(listA0J);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
        Iterator it = listA0J.iterator();
        while (it.hasNext()) {
            arrayListA1R.add(A01(c118825ig, AbstractC22358AkJ.A0s(it), jA00));
        }
        C24750yX.A0G(iFxA00, 1);
        C38293IFd c38293IFd = new C38293IFd();
        c38293IFd.A02 = iFxA00;
        c38293IFd.A00 = jA00;
        c38293IFd.A01 = iFpA00;
        c38293IFd.A04 = z;
        c38293IFd.A03 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c38293IFd;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC30089E8a A01(C118825ig c118825ig, HTZ htz, long j) {
        InterfaceC30089E8a interfaceC30089E8aA00;
        int i;
        String strA0F;
        int i2;
        List listAwH;
        float[] fArrA17;
        boolean zEquals;
        boolean zEquals2;
        int i3 = htz.A05;
        if (i3 == 16613) {
            HTZ htzB0l = htz.B0l(41);
            if (htzB0l == null) {
                throw AnonymousClass001.A0L("Canvas fill command must specify the shape which should be drawn");
            }
            HTZ htzB0l2 = htz.B0l(38);
            if (htzB0l2 == null) {
                throw AnonymousClass001.A0L("Canvas fill command must specify the shading which should be used for drawing");
            }
            InterfaceC44123KrT interfaceC44123KrTA00 = JBR.A00(htzB0l, j);
            InterfaceC44122KrS interfaceC44122KrSA01 = AbstractC41006Jad.A01(c118825ig, htzB0l2, j);
            C40843JUv c40843JUv = TRV.A00;
            HTZ htzB0l3 = htz.B0l(35);
            int iA00 = c40843JUv.A00(htzB0l3 != null ? htzB0l3.getString(35) : null);
            HTZ htzB0l4 = htz.B0l(40);
            interfaceC30089E8aA00 = new IFe(htzB0l4 != null ? JBQ.A00(c118825ig, htzB0l4, j) : null, interfaceC44122KrSA01, interfaceC44123KrTA00, iA00);
        } else if (i3 == 16618) {
            HTZ htzB0l5 = htz.B0l(45);
            if (htzB0l5 == null) {
                throw AnonymousClass001.A0L("Canvas stroke command must specify the shape which should be drawn");
            }
            HTZ htzB0l6 = htz.B0l(43);
            if (htzB0l6 == null) {
                throw AnonymousClass001.A0L("Canvas stroke command must specify the shading which should be used for drawing");
            }
            InterfaceC44123KrT interfaceC44123KrTA002 = JBR.A00(htzB0l5, j);
            InterfaceC44122KrS interfaceC44122KrSA012 = AbstractC41006Jad.A01(c118825ig, htzB0l6, j);
            C40843JUv c40843JUv2 = TRV.A00;
            HTZ htzB0l7 = htz.B0l(35);
            int iA002 = c40843JUv2.A00(htzB0l7 != null ? htzB0l7.getString(35) : null);
            HTZ htzB0l8 = htz.B0l(44);
            C22901AtZ c22901AtZA00 = htzB0l8 != null ? JBQ.A00(c118825ig, htzB0l8, j) : null;
            float fA00 = JBT.A00(htz.A0I(), 0.0f, 0.0f);
            String strA0H = htz.A0H();
            if (strA0H == null) {
                i = 0;
                strA0F = htz.A0F();
                if (strA0F == null) {
                    i2 = 0;
                    float fAp7 = htz.Ap7(42, 4.0f);
                    listAwH = htz.AwH(36);
                    C24750yX.A0C(listAwH);
                    if (listAwH.isEmpty()) {
                        fArrA17 = null;
                    } else {
                        ArrayList arrayListA1R = AnonymousClass177.A1R(listAwH);
                        Iterator it = listAwH.iterator();
                        while (it.hasNext()) {
                            arrayListA1R.add(Float.valueOf(AbstractC22737Aql.A02(AnonymousClass001.A0h(it))));
                        }
                        fArrA17 = AbstractC12100Xa.A17(arrayListA1R);
                    }
                    interfaceC30089E8aA00 = new C38294IFf(c22901AtZA00, interfaceC44122KrSA012, interfaceC44123KrTA002, fArrA17, fA00, fAp7, JBT.A00(htz.getString(53), htz.Ap7(46, 0.0f), 0.0f), iA002, i, i2);
                } else {
                    String strA04 = C24750yX.A04(strA0F);
                    int iHashCode = strA04.hashCode();
                    if (iHashCode != 93630586) {
                        if (iHashCode != 103906565 && iHashCode == 108704142) {
                            zEquals = strA04.equals("round");
                            i2 = 1;
                        }
                        i2 = 0;
                        float fAp72 = htz.Ap7(42, 4.0f);
                        listAwH = htz.AwH(36);
                        C24750yX.A0C(listAwH);
                        if (listAwH.isEmpty()) {
                        }
                        interfaceC30089E8aA00 = new C38294IFf(c22901AtZA00, interfaceC44122KrSA012, interfaceC44123KrTA002, fArrA17, fA00, fAp72, JBT.A00(htz.getString(53), htz.Ap7(46, 0.0f), 0.0f), iA002, i, i2);
                    } else {
                        zEquals = strA04.equals(Property.LINE_JOIN_BEVEL);
                        i2 = 2;
                    }
                    if (!zEquals) {
                    }
                    float fAp722 = htz.Ap7(42, 4.0f);
                    listAwH = htz.AwH(36);
                    C24750yX.A0C(listAwH);
                    if (listAwH.isEmpty()) {
                    }
                    interfaceC30089E8aA00 = new C38294IFf(c22901AtZA00, interfaceC44122KrSA012, interfaceC44123KrTA002, fArrA17, fA00, fAp722, JBT.A00(htz.getString(53), htz.Ap7(46, 0.0f), 0.0f), iA002, i, i2);
                }
            } else {
                String strA042 = C24750yX.A04(strA0H);
                int iHashCode2 = strA042.hashCode();
                if (iHashCode2 != -894674659) {
                    if (iHashCode2 != 3035667 && iHashCode2 == 108704142) {
                        zEquals2 = strA042.equals("round");
                        i = 1;
                    }
                    i = 0;
                    strA0F = htz.A0F();
                    if (strA0F == null) {
                    }
                } else {
                    zEquals2 = strA042.equals(Property.LINE_CAP_SQUARE);
                    i = 2;
                }
                if (!zEquals2) {
                }
                strA0F = htz.A0F();
                if (strA0F == null) {
                }
            }
        } else if (i3 == 16623) {
            String strA0I = htz.A0I();
            float fA002 = AbstractC36440HSv.A00(j);
            float fA003 = JBT.A00(strA0I, fA002, fA002);
            String strA0H2 = htz.A0H();
            float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
            long jA00 = JF1.A00(fA003, JBT.A00(strA0H2, fIntBitsToFloat, fIntBitsToFloat));
            HTZ htzB0l9 = htz.B0l(40);
            IFx iFxA00 = htzB0l9 != null ? JBS.A00(htzB0l9, j) : IFx.A07;
            HTZ htzB0l10 = htz.B0l(36);
            IFp iFpA00 = htzB0l10 != null ? JBP.A00(htzB0l10, jA00) : null;
            float fAp73 = htz.Ap7(141, 1.0f);
            C40843JUv c40843JUv3 = TRV.A00;
            HTZ htzB0l11 = htz.B0l(35);
            int iA003 = c40843JUv3.A00(htzB0l11 != null ? htzB0l11.getString(35) : null);
            List listA0J = htz.A0J();
            C24750yX.A0C(listA0J);
            ArrayList arrayListA1R2 = AnonymousClass177.A1R(listA0J);
            Iterator it2 = listA0J.iterator();
            while (it2.hasNext()) {
                arrayListA1R2.add(A01(c118825ig, AbstractC22358AkJ.A0s(it2), jA00));
            }
            interfaceC30089E8aA00 = new BW9(iFpA00, iFxA00, arrayListA1R2, fAp73, iA003, jA00);
        } else {
            if (i3 != 16621) {
                throw AnonymousClass001.A0L("Unknown canvas command.");
            }
            interfaceC30089E8aA00 = A00(c118825ig, htz, j);
        }
        return interfaceC30089E8aA00;
    }
}
