package p000X;

/* renamed from: X.2O9 */
/* loaded from: classes2.dex */
public abstract class C2O9 {
    public static final C4D0 A00(C479229a c479229a, InterfaceC09530Lf interfaceC09530Lf) {
        C24750yX.A0G(interfaceC09530Lf, 1);
        if (interfaceC09530Lf.get(InterfaceC880948m.A00) != null) {
            throw AnonymousClass001.A0L("CoroutineContext passed to useComponentCoroutineScope can't contain a Job.");
        }
        C20F c20f = c479229a.A06.A0D;
        if (c20f == null) {
            throw AnonymousClass001.A0O();
        }
        C2JG c2jgA00 = C2JB.A00(c479229a, new C61862rG(7, interfaceC09530Lf, C2OA.A00(c20f).getCoroutineContext()));
        C2JI.A00(c479229a, new C2r6(c2jgA00, 23), new Object[]{C0Es.A00});
        return (C4D0) c2jgA00.A00();
    }
}
