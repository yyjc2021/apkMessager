package p000X;

/* loaded from: classes10.dex */
public final class PNB extends PNC implements InterfaceC55748Rns {
    public static final PNB zzb;
    public int zzd;
    public int zze = 0;
    public Object zzf;
    public PN8 zzg;
    public PN2 zzh;

    static {
        PNB pnb = new PNB();
        zzb = pnb;
        PNC.A0F(pnb, PNB.class);
    }

    public static C51918PMz A00() {
        return (C51918PMz) zzb.A0K();
    }

    public static /* synthetic */ void A02(PN9 pn9, PNB pnb) {
        pnb.zzf = pn9;
        pnb.zze = 2;
    }

    public static /* synthetic */ void A03(PN7 pn7, PNB pnb) {
        pnb.zzf = pn7;
        pnb.zze = 3;
    }

    public static /* synthetic */ void A04(PN8 pn8, PNB pnb) {
        pn8.getClass();
        pnb.zzg = pn8;
        pnb.zzd |= 1;
    }

    public static /* synthetic */ void A05(PNB pnb, PN5 pn5) {
        pnb.zzf = pn5;
        pnb.zze = 4;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0006\u0001\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001\u1009\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000\u0005<\u0000\u0006\u1009\u0001", new Object[]{"zzf", L7z.__redex_internal_original_name, "zzd", C4Xl.__redex_internal_original_name, PN9.class, PN7.class, PN5.class, PN4.class, "zzh"});
        }
        if (i2 == 3) {
            return new PNB();
        }
        AbstractC52346PlE abstractC52346PlE = null;
        if (i2 == 4) {
            return new C51918PMz(abstractC52346PlE);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
