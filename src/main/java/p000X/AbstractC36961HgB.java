package p000X;

import android.util.JsonReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;
import java.util.Map;

/* renamed from: X.HgB, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36961HgB {
    public static final JT1 A00(C36959Hg9 c36959Hg9, L00 l00) {
        JsonReader jsonReader;
        JP0 jp0;
        C40830JUh c40830JUh;
        C24750yX.A0G(l00, 1);
        if (c36959Hg9 != null && c36959Hg9.A0L(1054172843, C36960HgA.class, -1148311045) != null) {
            HT4 ht4A0J = C18N.A0J(c36959Hg9, C36960HgA.class, 1054172843, -1148311045);
            if (ht4A0J == null) {
                C24750yX.A0F(ht4A0J);
            }
            String strA0t = AbstractC165647oU.A0K(ht4A0J, C36962HgC.class, 1119164885, -876660581).A0t(669348193);
            if (strA0t != null) {
                C24750yX.A0G(C0RG.A00, 1);
                int iNextInt = AbstractC36531HXi.A00.nextInt();
                l00.ASO(3, iNextInt);
                AbstractC40851qU.A01("GraphQLBloksParse.parseBloksBundleActionWithData");
                l00.currentMonotonicTimestamp();
                try {
                    try {
                        jsonReader = new JsonReader(new StringReader(strA0t));
                        try {
                            C36524HXb c36524HXb = new C36524HXb(jsonReader);
                            c36524HXb.BlV();
                            C36532HXk c36532HXkA00 = C36532HXk.A00(c36524HXb);
                            C24750yX.A0C(c36532HXkA00);
                            jp0 = c36532HXkA00.A00;
                        } finally {
                        }
                    } catch (IOException e) {
                        AbstractC36971HgL.A03("BloksBundleParser", e);
                        if (0 != 0) {
                            l00.ASM(3, iNextInt);
                        }
                    }
                    if (jp0 == null || (c40830JUh = jp0.A00) == null) {
                        jsonReader.close();
                        l00.ASL(3, iNextInt);
                        AbstractC40851qU.A00();
                        return null;
                    }
                    l00.currentMonotonicTimestamp();
                    C40086J0a c40086J0a = new C40086J0a();
                    jsonReader.close();
                    l00.ASM(3, iNextInt);
                    AbstractC40851qU.A00();
                    InterfaceC44543KyP interfaceC44543KyP = c40830JUh.A04;
                    List list = c40830JUh.A06;
                    List list2 = c40830JUh.A08;
                    Map mapA03 = HYD.A03(c40830JUh.A07);
                    HYE hye = c40830JUh.A02;
                    List list3 = c40830JUh.A09;
                    Map map = c40830JUh.A0H;
                    List list4 = c40830JUh.A0G;
                    C40749JQt c40749JQt = c40830JUh.A01;
                    return new JT1(c40086J0a, hye, interfaceC44543KyP, c40749JQt != null ? c40749JQt.A00 : null, list, list2, list3, list4, mapA03, map);
                } catch (Throwable th) {
                    if (0 != 0) {
                        l00.ASM(3, iNextInt);
                    } else {
                        l00.ASL(3, iNextInt);
                    }
                    AbstractC40851qU.A00();
                    throw th;
                }
            }
        }
        return null;
    }
}
