package p000X;

import kotlin.jvm.functions.Function1;

/* loaded from: classes9.dex */
public final class OQD extends C0RQ implements Function1 {
    public static final OQD A00 = new OQD();

    public OQD() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws MMG {
        String str = (String) obj;
        C24750yX.A0G(str, 0);
        try {
            if (C48460N6a.A00().containsAlias(str)) {
                return new M7W(str, C50389OPz.A00, 12, false);
            }
        } catch (NullPointerException unused) {
        }
        throw new MMG("NotFoundError", "Error reading from keystore", false);
    }
}
