package p000X;

/* renamed from: X.HbT */
/* loaded from: classes8.dex */
public abstract class AbstractC36680HbT {
    public static Object A00(C36624HaZ c36624HaZ, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP) {
        return A01(c36624HaZ, c44871L9k, interfaceC44543KyP, C0RG.A01);
    }

    public static Object A01(C36624HaZ c36624HaZ, C44871L9k c44871L9k, InterfaceC44543KyP interfaceC44543KyP, Integer num) {
        HYP hypA04;
        HYP hypA042;
        HYP hypA043;
        HYP hypA044;
        C36624HaZ c36624HaZA00 = C36624HaZ.A00(interfaceC44543KyP.BEt(), c36624HaZ, null);
        AbstractC40851qU.A01("LispyEvaluation");
        HYM.A05.incrementAndGet();
        C118825ig c118825ig = c36624HaZA00.A03;
        if (c118825ig != null && (hypA044 = HYL.A04(c118825ig)) != null) {
            hypA044.ABS(null);
        }
        try {
            try {
                C24750yX.A0G(c44871L9k, 1);
                C09U c09uA00 = C09T.A00(new String[]{"systrace"});
                while (c09uA00.hasNext()) {
                    String str = (String) c09uA00.next();
                    if (!str.equals("systrace")) {
                        throw C18O.A0T("No implementation bound to key: %s", new Object[]{str});
                    }
                    AbstractC40851qU.A01.ABL("Bloks Script Execution").flush();
                }
                Object objA00 = AbstractC36681HbU.A00(c36624HaZA00, c44871L9k, interfaceC44543KyP);
                C09U c09uA002 = C09T.A00(new String[]{"systrace"});
                while (c09uA002.hasNext()) {
                    String str2 = (String) c09uA002.next();
                    if (!str2.equals("systrace")) {
                        throw C18O.A0T("No implementation bound to key: %s", new Object[]{str2});
                    }
                    AbstractC40851qU.A00();
                }
                AbstractC40851qU.A00();
                if (c118825ig != null && (hypA043 = HYL.A04(c118825ig)) != null) {
                    hypA043.ARZ();
                }
                return objA00;
            } catch (C43276Kc6 e) {
                C09U c09uA003 = C09T.A00(new String[]{"systrace"});
                while (c09uA003.hasNext()) {
                    String str3 = (String) c09uA003.next();
                    if (!str3.equals("systrace")) {
                        throw C18O.A0T("No implementation bound to key: %s", new Object[]{str3});
                    }
                    AbstractC40851qU.A00();
                }
                if (num != C0RG.A01) {
                    throw e;
                }
                AbstractC36971HgL.A00(c36624HaZ.A03, ((C39383Io4) e.mException).category, "Exception while evaluating Lispy Script", e);
                AbstractC40851qU.A00();
                if (c118825ig == null || (hypA04 = HYL.A04(c118825ig)) == null) {
                    return null;
                }
                hypA04.ARZ();
                return null;
            }
        } catch (Throwable th) {
            AbstractC40851qU.A00();
            if (c118825ig != null && (hypA042 = HYL.A04(c118825ig)) != null) {
                hypA042.ARZ();
            }
            throw th;
        }
    }
}
