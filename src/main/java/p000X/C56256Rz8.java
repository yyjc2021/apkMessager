package p000X;

/* renamed from: X.Rz8, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56256Rz8 implements InterfaceC163267kA {

    /* renamed from: $t */
    public final int f3274$t;

    public C56256Rz8(int i) {
        this.f3274$t = i;
    }

    public static C1069350m A00(U8X u8x, int i) {
        return AbstractC1069150k.A00(u8x, new C56256Rz8(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x006b  */
    @Override // p000X.InterfaceC163267kA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object DFZ(Object obj) {
        long j;
        boolean z;
        switch (this.f3274$t) {
            case 0:
                z = ((C58414TDz) obj).A0B;
                return Boolean.valueOf(z);
            case 1:
                z = ((C58414TDz) obj).A0C;
                return Boolean.valueOf(z);
            case 2:
                return Integer.valueOf(((C58414TDz) obj).A01);
            case 3:
                return Integer.valueOf(((C58414TDz) obj).A00);
            case 4:
                z = ((C58414TDz) obj).A06;
                return Boolean.valueOf(z);
            case 5:
                z = ((C58414TDz) obj).A09;
                return Boolean.valueOf(z);
            case 6:
                z = ((C58414TDz) obj).A0D;
                return Boolean.valueOf(z);
            case 7:
                z = ((C58414TDz) obj).A0F;
                return Boolean.valueOf(z);
            case 8:
                z = ((C58414TDz) obj).A0E;
                return Boolean.valueOf(z);
            case 9:
                return ((C58414TDz) obj).A03;
            case 10:
                return ((C58414TDz) obj).A04;
            case 11:
                return ((C58414TDz) obj).A02;
            case 12:
                return ((C58414TDz) obj).A05;
            case 13:
                z = ((C58414TDz) obj).A07;
                return Boolean.valueOf(z);
            case 14:
                C59345Tmh c59345Tmh = (C59345Tmh) obj;
                j = c59345Tmh != null ? c59345Tmh.A02 : 0L;
                return Long.valueOf(j);
            case 15:
                C59345Tmh c59345Tmh2 = (C59345Tmh) obj;
                if (c59345Tmh2 != null) {
                    j = c59345Tmh2.A01;
                }
                return Long.valueOf(j);
            default:
                return null;
        }
    }
}
