package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes8.dex */
public final class JU1 {
    public C41676Jlb A00;
    public C36599HaA A01;
    public L02 A02;
    public String A03;
    public List A04;
    public List A05;
    public Set A06;

    public static JU1 A00(L02 l02, C118825ig c118825ig, int i) {
        Object objBLy = l02.BLy(i);
        if (objBLy == null) {
            return null;
        }
        if (objBLy instanceof JU1) {
            return (JU1) objBLy;
        }
        List list = (List) objBLy;
        C42620KEp c42620KEp = new C42620KEp(c118825ig);
        ArrayList arrayListA0r = C18O.A0r(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayListA0r.add(AbstractC41936Js2.A00(AbstractC36939Hfp.A00(c118825ig), c42620KEp, AbstractC36435HSq.A14(it), c118825ig));
        }
        return c42620KEp.A00(arrayListA0r);
    }
}
