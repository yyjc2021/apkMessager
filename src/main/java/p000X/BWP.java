package p000X;

/* loaded from: classes6.dex */
public final class BWP extends C0JW implements InterfaceC118405he {

    /* renamed from: $t */
    public final int f1126$t = 1;
    public final long A00;
    public final Object A01;

    public BWP(long j, Long l) {
        this.A00 = j;
        this.A01 = l;
    }

    public boolean equals(Object obj) {
        if (this.f1126$t != 0) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BWP)) {
                return false;
            }
            BWP bwp = (BWP) obj;
            return bwp.f1126$t == 1 && this.A00 == bwp.A00 && C24750yX.areEqual(this.A01, bwp.A01);
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BWP)) {
            return false;
        }
        BWP bwp2 = (BWP) obj;
        return bwp2.f1126$t == 0 && this.A00 == bwp2.A00 && this.A01 == bwp2.A01;
    }

    public int hashCode() {
        String str;
        int iA04;
        int i = this.f1126$t;
        int iA03 = AbstractC22358AkJ.A03(this.A00);
        Object obj = this.A01;
        if (i != 0) {
            iA04 = AnonymousClass001.A00(obj);
        } else {
            int iA01 = AnonymousClass001.A01(obj);
            switch (iA01) {
                case 1:
                    str = "SUCCESS";
                    break;
                case 2:
                    str = "NO_BACKUP";
                    break;
                default:
                    str = "NONE";
                    break;
            }
            iA04 = AbstractC22353AkE.A04(str, iA01);
        }
        return iA03 + iA04;
    }

    public BWP(Integer num, long j) {
        this.A00 = j;
        this.A01 = num;
    }
}
