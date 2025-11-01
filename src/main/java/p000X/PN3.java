package p000X;

/* loaded from: classes10.dex */
public final class PN3 extends PNC implements InterfaceC55748Rns {
    public static final PN3 zzb;
    public int zzd;
    public int zzf;
    public InterfaceC56207RyB zze = PNC.A0C();
    public String zzg = "";

    static {
        PN3 pn3 = new PN3();
        zzb = pn3;
        PNC.A0F(pn3, PN3.class);
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001\u001a\u0002\u1004\u0000\u0003\u1008\u0001", new Object[]{"zzd", L7z.__redex_internal_original_name, "zzf", C4Xl.__redex_internal_original_name});
        }
        if (i2 == 3) {
            return new PN3();
        }
        if (i2 == 4) {
            return new C51910PMr(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
