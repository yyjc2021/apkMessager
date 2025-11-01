package p000X;

import android.graphics.Shader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jad, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41006Jad {
    public static final BTS A00(C118825ig c118825ig, HTZ htz) {
        float[] fArrA17;
        if (htz.A05 != 16594) {
            throw AnonymousClass001.A0L("Expected canvas gradient model.");
        }
        List listAeZ = htz.AeZ(36);
        C24750yX.A0C(listAeZ);
        ArrayList arrayListA1R = AnonymousClass177.A1R(listAeZ);
        Iterator it = listAeZ.iterator();
        while (it.hasNext()) {
            AnonymousClass001.A1J(arrayListA1R, AbstractC36660Hb9.A00(c118825ig, (HTZ) it.next(), 0));
        }
        int[] iArrA18 = AbstractC12100Xa.A18(arrayListA1R);
        List listAwH = htz.AwH(35);
        C24750yX.A0C(listAwH);
        if (listAwH.isEmpty()) {
            fArrA17 = null;
        } else {
            List listAwH2 = htz.AwH(35);
            C24750yX.A0C(listAwH2);
            fArrA17 = AbstractC12100Xa.A17(listAwH2);
        }
        return new BTS(37, 42, fArrA17, iArrA18);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC44122KrS A01(C118825ig c118825ig, HTZ htz, long j) {
        C38292IFc c38292IFc;
        InterfaceC44122KrS iFo;
        int i = htz.A05;
        if (i == 16591) {
            HTZ htzA08 = htz.A08();
            if (htzA08 == null) {
                throw AnonymousClass001.A0L("Color shading must specify the themed color");
            }
            iFo = new IFo(AbstractC36660Hb9.A00(c118825ig, htzA08, 0));
        } else {
            if (i == 16616) {
                HTZ htzB0l = htz.B0l(38);
                if (htzB0l == null) {
                    throw AnonymousClass001.A0L("Radial gradient shading must specify the gradient");
                }
                BTS btsA00 = A00(c118825ig, htzB0l);
                String strA0F = htz.A0F();
                float fA00 = AbstractC36440HSv.A00(j);
                float fA002 = JBT.A00(strA0F, 0.0f, fA00);
                String strA0I = htz.A0I();
                float fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(j));
                long jA02 = AbstractC41820JoD.A02(strA0I, fIntBitsToFloat, fA002);
                long jA022 = AbstractC41820JoD.A02(htz.A0G(), fIntBitsToFloat, JBT.A00(htz.A0E(), 0.0f, fA00));
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                C38291IFb c38291IFb = new C38291IFb();
                c38291IFb.A03 = btsA00;
                c38291IFb.A01 = jA02;
                c38291IFb.A00 = jA022;
                c38291IFb.A02 = tileMode;
                c38292IFc = c38291IFb;
            } else {
                if (i != 16615) {
                    throw AnonymousClass001.A0L("Unknown canvas shading.");
                }
                HTZ htzB0l2 = htz.B0l(38);
                if (htzB0l2 == null) {
                    throw AnonymousClass001.A0L("Radial gradient shading must specify the gradient");
                }
                BTS btsA002 = A00(c118825ig, htzB0l2);
                long jA01 = AbstractC41820JoD.A01(htz, j);
                float fA003 = AbstractC36540HXt.A00(htz, 0.0f, 40);
                Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
                C38292IFc c38292IFc2 = new C38292IFc();
                c38292IFc2.A03 = btsA002;
                c38292IFc2.A01 = jA01;
                c38292IFc2.A00 = fA003;
                c38292IFc2.A02 = tileMode2;
                c38292IFc = c38292IFc2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            IFn iFn = new IFn();
            iFn.A00 = c38292IFc;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            iFo = iFn;
        }
        return iFo;
    }
}
