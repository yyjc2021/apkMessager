package p000X;

import com.facebook.primitive.canvas.model.CanvasInverseTransform;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JBS {
    public static final IFx A00(HTZ htz, long j) {
        InterfaceC44326Kul interfaceC44326KulA00;
        float fAp7;
        float fAp72;
        float fA00;
        float fA002;
        long jA00;
        int i;
        if (htz.A05 != 16606) {
            throw AnonymousClass001.A0L("Expected non-inverse transform model.");
        }
        float fAp73 = htz.Ap7(35, 1.0f);
        float fAp74 = htz.Ap7(36, 0.0f);
        float fAp75 = htz.Ap7(38, 0.0f);
        float fAp76 = htz.Ap7(40, 1.0f);
        String strA0I = htz.A0I();
        float fA003 = AbstractC36440HSv.A00(j);
        float fA004 = JBT.A00(strA0I, 0.0f, fA003);
        String string = htz.getString(42);
        float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
        float fA005 = JBT.A00(string, 0.0f, fIntBitsToFloat);
        List listA0J = htz.A0J();
        C24750yX.A0C(listA0J);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
        Iterator it = listA0J.iterator();
        while (it.hasNext()) {
            HTZ htzA0s = AbstractC22358AkJ.A0s(it);
            int i2 = htzA0s.A05;
            if (i2 == 16834) {
                interfaceC44326KulA00 = CanvasInverseTransform.A00;
            } else {
                if (i2 == 16590) {
                    fAp7 = htzA0s.Ap7(38, 1.0f);
                    fAp72 = htzA0s.Ap7(40, 1.0f);
                    jA00 = AbstractC41820JoD.A02(htzA0s.A0G(), fIntBitsToFloat, JBT.A00(htzA0s.A0E(), 0.0f, fA003));
                    i = 0;
                } else {
                    if (i2 == 16607) {
                        float fAp77 = htzA0s.Ap7(35, 0.0f);
                        long jA02 = AbstractC41820JoD.A02(htzA0s.A0H(), fIntBitsToFloat, JBT.A00(htzA0s.A0G(), 0.0f, fA003));
                        IFu iFu = new IFu();
                        iFu.A00 = fAp77;
                        iFu.A01 = jA02;
                        interfaceC44326KulA00 = iFu;
                    } else if (i2 == 16599) {
                        float fA006 = JBT.A00(htzA0s.A0E(), 0.0f, fA003);
                        float fA007 = JBT.A00(htzA0s.A0G(), 0.0f, fIntBitsToFloat);
                        IFv iFv = new IFv();
                        iFv.A00 = fA006;
                        iFv.A01 = fA007;
                        interfaceC44326KulA00 = iFv;
                    } else {
                        if (i2 == 16589) {
                            fAp7 = JBT.A00(htzA0s.A0H(), 0.0f, fA003);
                            fAp72 = JBT.A00(htzA0s.A0F(), 0.0f, fIntBitsToFloat);
                            fA00 = JBT.A00(htzA0s.A0E(), 0.0f, fA003);
                            fA002 = JBT.A00(htzA0s.A0G(), 0.0f, fIntBitsToFloat);
                        } else if (i2 == 16830) {
                            fAp7 = htzA0s.Ap7(38, 0.0f);
                            fAp72 = htzA0s.Ap7(40, 0.0f);
                            fA00 = JBT.A00(htzA0s.A0E(), 0.0f, fA003);
                            fA002 = JBT.A00(htzA0s.A0G(), 0.0f, fIntBitsToFloat);
                        } else {
                            if (i2 != 16606) {
                                throw AnonymousClass001.A0L("Unknown canvas child transform.");
                            }
                            interfaceC44326KulA00 = A00(htzA0s, j);
                        }
                        jA00 = AbstractC41820JoD.A00(fA00, fA002);
                        i = 1;
                    }
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                interfaceC44326KulA00 = new IFw(fAp7, fAp72, i, jA00);
            }
            arrayListA1R.add(interfaceC44326KulA00);
        }
        IFx iFx = new IFx();
        iFx.A00 = fAp73;
        iFx.A01 = fAp74;
        iFx.A02 = fAp75;
        iFx.A03 = fAp76;
        iFx.A04 = fA004;
        iFx.A05 = fA005;
        iFx.A06 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return iFx;
    }
}
