package p000X;

/* loaded from: classes10.dex */
public final class PN7 extends PNC implements InterfaceC55748Rns {
    public static final PN7 zzb;
    public int zzd;
    public int zze = 0;
    public Object zzf;
    public int zzg;

    static {
        PN7 pn7 = new PN7();
        zzb = pn7;
        PNC.A0F(pn7, PN7.class);
    }

    public static C51914PMv A00() {
        return (C51914PMv) zzb.A0K();
    }

    public static /* synthetic */ void A02(PN7 pn7, int i) {
        pn7.zzg = i - 1;
        pn7.zzd |= 1;
    }

    public static /* synthetic */ void A03(PN7 pn7, PN6 pn6) {
        pn6.getClass();
        pn7.zzf = pn6;
        pn7.zze = 2;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0003\u0001\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u180c\u0000\u0002<\u0000\u0003<\u0000", new Object[]{"zzf", L7z.__redex_internal_original_name, "zzd", C4Xl.__redex_internal_original_name, RDh.A00, PN6.class, PN1.class});
        }
        if (i2 == 3) {
            return new PN7();
        }
        if (i2 == 4) {
            return new C51914PMv(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
