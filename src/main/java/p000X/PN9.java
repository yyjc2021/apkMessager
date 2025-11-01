package p000X;

/* loaded from: classes10.dex */
public final class PN9 extends PNC implements InterfaceC55748Rns {
    public static final PN9 zzb;
    public int zzd;
    public int zze = 0;
    public Object zzf;
    public int zzg;
    public PNA zzh;

    static {
        PN9 pn9 = new PN9();
        zzb = pn9;
        PNC.A0F(pn9, PN9.class);
    }

    public static C51915PMw A00() {
        return (C51915PMw) zzb.A0K();
    }

    public static PN9 A02(NN0 nn0, byte[] bArr) {
        return (PN9) PNC.A08(nn0, zzb, bArr);
    }

    public static /* synthetic */ void A03(PN9 pn9, int i) {
        pn9.zzg = i - 1;
        pn9.zzd |= 1;
    }

    public static /* synthetic */ void A04(PN9 pn9, PNA pna) {
        pna.getClass();
        pn9.zzh = pna;
        pn9.zzd |= 2;
    }

    public static /* synthetic */ void A05(PN9 pn9, PN6 pn6) {
        pn6.getClass();
        pn9.zzf = pn6;
        pn9.zze = 4;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0003\u0001\u0001\u0001\u0004\u0003\u0000\u0000\u0000\u0001\u180c\u0000\u0002\u1009\u0001\u0004<\u0000", new Object[]{"zzf", L7z.__redex_internal_original_name, "zzd", C4Xl.__redex_internal_original_name, RDh.A00, "zzh", PN6.class});
        }
        if (i2 == 3) {
            return new PN9();
        }
        if (i2 == 4) {
            return new C51915PMw(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
