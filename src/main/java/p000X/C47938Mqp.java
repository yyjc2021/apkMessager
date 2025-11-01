package p000X;

import kotlin.jvm.functions.Function0;

/* renamed from: X.Mqp */
/* loaded from: classes9.dex */
public final class C47938Mqp {
    public C273418w A00;
    public String A01;

    /* JADX WARN: Removed duplicated region for block: B:29:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C46107LqW A00(C47938Mqp c47938Mqp, EnumC60882pR enumC60882pR, Function0 function0) {
        boolean z;
        C60962pa c60962paA0U;
        C2pS c2pS = new C2pS((C60842pM) C273418w.A0D(c47938Mqp.A00), enumC60882pR);
        String str = c47938Mqp.A01;
        C60942pY c60942pYA0N = AbstractC44811L6q.A0N(c2pS, str);
        AnonymousClass517.A00(c60942pYA0N);
        if (!c60942pYA0N.A09() || (c60962paA0U = AbstractC44810L6p.A0U(c60942pYA0N)) == null) {
            z = false;
        } else {
            z = true;
            if (c60962paA0U.A04) {
                if (function0 != null) {
                    return (C46107LqW) function0.invoke();
                }
            }
        }
        return AbstractC44810L6p.A0P(C0Es.A00, z ? "" : AnonymousClass001.A0Z(enumC60882pR, " voltron module not loaded", AnonymousClass001.A0n(str)), z);
    }
}
