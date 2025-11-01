package p000X;

/* loaded from: classes10.dex */
public final class PN2 extends PNC implements InterfaceC55748Rns {
    public static final PN2 zzb;
    public int zzd;
    public boolean zze;
    public boolean zzf;

    static {
        PN2 pn2 = new PN2();
        zzb = pn2;
        PNC.A0F(pn2, PN2.class);
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u1007\u0000\u0002\u1007\u0001", new Object[]{"zzd", L7z.__redex_internal_original_name, "zzf"});
        }
        if (i2 == 3) {
            return new PN2();
        }
        AbstractC52344PlC abstractC52344PlC = null;
        if (i2 == 4) {
            return new C51909PMq(abstractC52344PlC);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
