package p000X;

/* loaded from: classes11.dex */
public final class TFj {
    public TFU A00;
    public TFU A01;
    public TFU A02;

    public static final boolean A00(TFj tFj) {
        return tFj.A01.A00.isEmpty() && tFj.A00.A00.isEmpty() && tFj.A02.A00.isEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(C58734Tbl c58734Tbl, Integer num) {
        TFU tfu;
        TFU tfu2;
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            tfu = this.A01;
        } else {
            if (iIntValue != 1) {
                C58734Tbl c58734Tbl2 = c58734Tbl.A0D;
                if (iIntValue != 2) {
                    tfu2 = c58734Tbl2 == null ? this.A02 : this.A00;
                    if (c58734Tbl.A0F != null) {
                        tfu2.A00.add(c58734Tbl);
                        return;
                    }
                } else {
                    if (c58734Tbl2 == null) {
                        tfu2 = this.A01;
                    }
                    if (c58734Tbl.A0F != null) {
                    }
                }
                AbstractC58463THh.A01("DepthSortedSet.add called on an unattached node");
                throw C0RU.createAndThrow();
            }
            tfu = this.A02;
        }
        if (c58734Tbl.A0F != null) {
            tfu.A00.add(c58734Tbl);
            if (c58734Tbl.A0F != null) {
            }
        }
        AbstractC58463THh.A01("DepthSortedSet.add called on an unattached node");
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A02(C58734Tbl c58734Tbl) {
        boolean z;
        boolean zA1T = AnonymousClass001.A1T(c58734Tbl.A0D);
        if (!this.A01.A00.contains(c58734Tbl)) {
            z = this.A02.A00.contains(c58734Tbl);
        }
        return !zA1T && z;
    }
}
