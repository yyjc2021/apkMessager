package p000X;

/* loaded from: classes10.dex */
public final class PN6 extends PNC implements InterfaceC55748Rns {
    public static final PN6 zzb;
    public int zzd;
    public int zze;

    static {
        PN6 pn6 = new PN6();
        zzb = pn6;
        PNC.A0F(pn6, PN6.class);
    }

    public static C51913PMu A00() {
        return (C51913PMu) zzb.A0K();
    }

    public static /* synthetic */ void A02(PN6 pn6) {
        pn6.zze = 9;
        pn6.zzd |= 1;
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u180c\u0000", new Object[]{"zzd", L7z.__redex_internal_original_name, C54602RDk.A00});
        }
        if (i2 == 3) {
            return new PN6();
        }
        if (i2 == 4) {
            return new C51913PMu(null);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
