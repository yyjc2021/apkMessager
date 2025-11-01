package p000X;

/* loaded from: classes10.dex */
public final class PN8 extends PNC implements InterfaceC55748Rns {
    public static final PN8 zzb;
    public int zzd;
    public String zze = "";
    public String zzf = "";
    public int zzg;

    static {
        PN8 pn8 = new PN8();
        zzb = pn8;
        PNC.A0F(pn8, PN8.class);
    }

    public static C51916PMx A00() {
        return (C51916PMx) zzb.A0K();
    }

    public static /* synthetic */ void A02(PN8 pn8) {
        pn8.zzd |= 2;
        pn8.zzf = "com.facebook.orca";
    }

    public static /* synthetic */ void A03(PN8 pn8, int i) {
        pn8.zzd |= 4;
        pn8.zzg = i;
    }

    public static /* synthetic */ void A04(PN8 pn8, String str) {
        str.getClass();
        pn8.zzd |= 1;
        pn8.zze = str;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u1008\u0000\u0002\u1008\u0001\u0003\u1004\u0002", new Object[]{"zzd", L7z.__redex_internal_original_name, "zzf", C4Xl.__redex_internal_original_name});
        }
        if (i2 == 3) {
            return new PN8();
        }
        if (i2 == 4) {
            return new C51916PMx(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
