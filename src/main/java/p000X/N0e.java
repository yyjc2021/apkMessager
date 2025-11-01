package p000X;

import java.util.Date;

/* loaded from: classes9.dex */
public abstract class N0e {
    public int A00;
    public int A01;
    public String A02;
    public Date A03;
    public Date A04;
    public String[] A05;

    public N0e(MIB mib) {
        this.A02 = mib.name;
        this.A01 = mib.groupSize;
        this.A00 = mib.groupCount;
        this.A05 = mib.groupNames;
        this.A04 = mib.startDate;
        this.A03 = mib.endDate;
    }

    public abstract Boolean A00();
}
