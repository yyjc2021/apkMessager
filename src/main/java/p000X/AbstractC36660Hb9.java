package p000X;

/* renamed from: X.Hb9 */
/* loaded from: classes8.dex */
public abstract class AbstractC36660Hb9 {
    public static int A00(C118825ig c118825ig, HTZ htz, int i) {
        try {
            return c118825ig.A05 ? AbstractC22737Aql.A08(htz.getString(35), i) : AbstractC22737Aql.A08(htz.getString(36), i);
        } catch (C39712Ith unused) {
            AbstractC36971HgL.A02("ThemedColorUtils", "Error parsing themed color");
            return i;
        }
    }
}
