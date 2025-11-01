package p000X;

import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class KSQ implements Runnable {
    public static final String __redex_internal_original_name = "NTComponentUtils$1$1";
    public final /* synthetic */ RunnableC43062KWk A00;

    public KSQ(RunnableC43062KWk runnableC43062KWk) {
        this.A00 = runnableC43062KWk;
    }

    @Override // java.lang.Runnable
    public void run() {
        RunnableC43062KWk runnableC43062KWk = this.A00;
        Iterator it = runnableC43062KWk.A01.iterator();
        while (it.hasNext()) {
            C36597Ha8.A0A(AbstractC36435HSq.A14(it), runnableC43062KWk.A00);
        }
        for (J3W j3w : runnableC43062KWk.A02) {
            C118825ig c118825ig = runnableC43062KWk.A00;
            try {
                L02 l02 = j3w.A01;
                C36597Ha8 c36597Ha8 = AbstractC42032JuC.A01(c118825ig).A00;
                JYS jysA03 = c36597Ha8.A00.A03(c118825ig.A00, l02.BGX());
                C42033JuD.A06(jysA03, "Unsupported Reference Style: %d");
                String strBGC = l02.BGC(jysA03.A01(), "");
                char cCharAt = strBGC.isEmpty() ? '\uffff' : strBGC.charAt(0);
                int iAeo = l02.Aeo();
                int i = j3w.A00;
                KEP kep = new KEP();
                kep.A03 = AbstractC93734aB.A1C(c118825ig);
                kep.A02 = iAeo;
                kep.A00 = i;
                kep.A01 = cCharAt;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                jysA03.A03(j3w, kep, c118825ig);
            } catch (Exception e) {
                AbstractC41934Js0.A00(c118825ig, e);
            }
        }
    }
}
