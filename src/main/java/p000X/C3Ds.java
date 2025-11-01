package p000X;

/* renamed from: X.3Ds, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3Ds {
    public static final EnumC50912Mu A00(int i) {
        for (EnumC50912Mu enumC50912Mu : EnumC50912Mu.A00) {
            if (enumC50912Mu.dbValue == i) {
                return enumC50912Mu;
            }
        }
        throw AbstractC10760Rg.A03("Unknown dbValue of ", i);
    }
}
