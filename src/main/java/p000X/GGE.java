package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GGE {
    public static final GLQ A00(EnumC32520FNw enumC32520FNw, FNA fna, EnumC32502FMu enumC32502FMu, long j) {
        C18P.A1J(enumC32502FMu, enumC32520FNw);
        GLQ glq = new GLQ();
        glq.A04 = enumC32502FMu;
        glq.A00 = j;
        glq.A01 = enumC32520FNw;
        glq.A03 = fna;
        glq.A02 = AbstractC93734aB.A0X();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return glq;
    }
}
