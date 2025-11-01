package p000X;

/* loaded from: classes10.dex */
public final class PNA extends PNC implements InterfaceC55748Rns {
    public static final PNA zzb;
    public int zzd;
    public int zze;
    public int zzg;
    public String zzf = "";
    public String zzh = "";

    static {
        PNA pna = new PNA();
        zzb = pna;
        PNC.A0F(pna, PNA.class);
    }

    public static C51917PMy A00() {
        return (C51917PMy) zzb.A0K();
    }

    public static /* synthetic */ void A02(PNA pna, int i) {
        pna.zzd |= 1;
        pna.zze = i;
    }

    public static /* synthetic */ void A03(PNA pna, int i) {
        pna.zzg = i - 1;
        pna.zzd |= 4;
    }

    public static /* synthetic */ void A04(PNA pna, String str) {
        str.getClass();
        pna.zzd |= 2;
        pna.zzf = str;
    }

    public static /* synthetic */ void A05(PNA pna, String str) {
        pna.zzd |= 8;
        pna.zzh = str;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0004\u0000\u0001\u0001\u0005\u0004\u0000\u0000\u0000\u0001\u1004\u0000\u0002\u1008\u0001\u0004\u180c\u0002\u0005\u1008\u0003", new Object[]{"zzd", L7z.__redex_internal_original_name, "zzf", C4Xl.__redex_internal_original_name, C54604RDm.A00, "zzh"});
        }
        if (i2 == 3) {
            return new PNA();
        }
        if (i2 == 4) {
            return new C51917PMy(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
