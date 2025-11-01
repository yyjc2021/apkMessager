package p000X;

/* loaded from: classes10.dex */
public final class PN4 extends PNC implements InterfaceC55748Rns {
    public static final InterfaceC55567Rka zzb = new C54605RDn();
    public static final PN4 zzd;
    public int zze;
    public int zzg;
    public PNA zzj;
    public boolean zzk;
    public boolean zzl;
    public String zzf = "";
    public InterfaceC56187Rxl zzh = PNC.A0B();
    public InterfaceC56207RyB zzi = PNC.A0C();

    static {
        PN4 pn4 = new PN4();
        zzd = pn4;
        PNC.A0F(pn4, PN4.class);
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzd, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001\u1008\u0000\u0002\u180c\u0001\u0003\u082c\u0004\u001b\u0005\u1009\u0002\u0006\u1007\u0003\u0007\u1007\u0004", new Object[]{L7z.__redex_internal_original_name, "zzf", C4Xl.__redex_internal_original_name, C54601RDj.A00, "zzh", C54600RDi.A00, "zzi", PN3.class, O9L.__redex_internal_original_name, "zzk", "zzl"});
        }
        if (i2 == 3) {
            return new PN4();
        }
        if (i2 == 4) {
            return new C51908PMp(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzd;
    }
}
