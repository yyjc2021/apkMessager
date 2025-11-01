package p000X;

/* loaded from: classes11.dex */
public final class S87 extends AbstractC58729Tbg {
    public static S87 A01;
    public TNS A00;
    public static final Integer A03 = C0RG.A01;
    public static final Integer A02 = C0RG.A00;

    private final int A00(Integer num, int i) {
        TNS tns = this.A00;
        if (tns != null) {
            int iA04 = tns.A04(i);
            TNS tns2 = this.A00;
            if (tns2 != null) {
                Integer numA07 = tns2.A07(iA04);
                TNS tns3 = this.A00;
                if (num != numA07) {
                    if (tns3 != null) {
                        return tns3.A04(i);
                    }
                } else if (tns3 != null) {
                    return tns3.A03.A01(i) - 1;
                }
            }
        }
        C24750yX.A0O("layoutResult");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    @Override // p000X.U9G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] AVC(int i) {
        int iA03;
        TNS tns;
        if (AbstractC58729Tbg.A01(this) > 0 && i < AbstractC58729Tbg.A01(this)) {
            if (i < 0) {
                TNS tns2 = this.A00;
                if (tns2 != null) {
                    iA03 = tns2.A03(0);
                    tns = this.A00;
                    if (tns != null) {
                        if (iA03 < tns.A03.A02) {
                            return A03(A00(A03, iA03), A00(A02, iA03) + 1);
                        }
                    }
                }
                C24750yX.A0O("layoutResult");
                throw C0RU.createAndThrow();
            }
            TNS tns3 = this.A00;
            if (tns3 != null) {
                int iA032 = tns3.A03(i);
                iA03 = iA032 + 1;
                if (A00(A03, iA032) == i) {
                    iA03 = iA032;
                }
                tns = this.A00;
                if (tns != null) {
                }
            }
            C24750yX.A0O("layoutResult");
            throw C0RU.createAndThrow();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @Override // p000X.U9G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int[] CiC(int i) {
        int iA03;
        if (AbstractC58729Tbg.A01(this) > 0 && i > 0) {
            if (i > AbstractC58729Tbg.A01(this)) {
                TNS tns = this.A00;
                if (tns != null) {
                    iA03 = tns.A03(AbstractC58729Tbg.A01(this));
                    if (iA03 >= 0) {
                        return A03(A00(A03, iA03), A00(A02, iA03) + 1);
                    }
                }
                C24750yX.A0O("layoutResult");
                throw C0RU.createAndThrow();
            }
            TNS tns2 = this.A00;
            if (tns2 != null) {
                int iA032 = tns2.A03(i);
                iA03 = iA032 - 1;
                if (A00(A02, iA032) + 1 == i) {
                    iA03 = iA032;
                }
                if (iA03 >= 0) {
                }
            }
            C24750yX.A0O("layoutResult");
            throw C0RU.createAndThrow();
        }
        return null;
    }
}
