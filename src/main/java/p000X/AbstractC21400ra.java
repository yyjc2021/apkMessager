package p000X;

/* renamed from: X.0ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC21400ra {
    public static final void A00(Object obj, InterfaceC09800Mt interfaceC09800Mt) {
        C24750yX.A0G(interfaceC09800Mt, 0);
        if (!interfaceC09800Mt.BYW(obj)) {
            throw new ClassCastException(AbstractC10760Rg.A0Z("Value cannot be cast to ", AbstractC069208n.A00(((C08O) interfaceC09800Mt).A00)));
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
    }
}
