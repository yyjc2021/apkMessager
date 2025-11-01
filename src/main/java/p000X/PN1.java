package p000X;

/* loaded from: classes10.dex */
public final class PN1 extends PNC implements InterfaceC55748Rns {
    public static final PN1 zzb;
    public int zzd;
    public int zze;

    static {
        PN1 pn1 = new PN1();
        zzb = pn1;
        PNC.A0F(pn1, PN1.class);
    }

    @Override // p000X.PNC
    public final Object A0M(int i) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return PNC.A0D(zzb, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u1004\u0000", new Object[]{"zzd", L7z.__redex_internal_original_name});
        }
        if (i2 == 3) {
            return new PN1();
        }
        AbstractC52349PlH abstractC52349PlH = null;
        if (i2 == 4) {
            return new C51912PMt(abstractC52349PlH);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
