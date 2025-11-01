package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.JEs, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40449JEs {
    public static boolean A00(C118825ig c118825ig, String str, String str2, Map map) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        boolean zA08 = AbstractC36435HSq.A0x(c118825ig).A08(new JWE(AbstractC42032JuC.A01(c118825ig).A00, arrayListA0t), c118825ig, str, AbstractC10760Rg.A0Z("NTFormUtil.map.", str2));
        if (zA08) {
            Iterator it = arrayListA0t.iterator();
            while (it.hasNext()) {
                Object[] objArr = ((J2G) it.next()).A00;
                map.put(AbstractC36435HSq.A1I(objArr), objArr[1]);
            }
        }
        return zA08;
    }
}
