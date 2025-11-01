package p000X;

/* loaded from: classes10.dex */
public final class PN5 extends PNC implements InterfaceC55748Rns {
    public static final PN5 zzb;
    public int zzd;
    public int zze;

    static {
        PN5 pn5 = new PN5();
        zzb = pn5;
        PNC.A0F(pn5, PN5.class);
    }

    public static PN5 A00() {
        return zzb;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u180c\u0000", new Object[]{"zzd", L7z.__redex_internal_original_name, C54603RDl.A00});
        }
        if (i2 == 3) {
            return new PN5();
        }
        if (i2 == 4) {
            return new C51911PMs(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
