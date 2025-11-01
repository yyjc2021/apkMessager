package p000X;

/* renamed from: X.Hgb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36987Hgb {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object] */
    public static final Object A00(C36624HaZ c36624HaZ, InterfaceC44543KyP interfaceC44543KyP, String str) {
        C118825ig c118825igA01 = 0;
        if (interfaceC44543KyP == null) {
            return null;
        }
        try {
            c118825igA01 = AbstractC36680HbT.A01(c36624HaZ, C44871L9k.A01, interfaceC44543KyP, C0RG.A00);
            return c118825igA01;
        } catch (C43276Kc6 e) {
            AbstractC36971HgL.A00(c118825igA01, "BloksComponentQueryManager", AbstractC10760Rg.A0k("Exception when evaluating ", str, " for async component query."), e);
            return c118825igA01;
        }
    }
}
