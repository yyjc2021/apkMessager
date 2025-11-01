package p000X;

import com.facebook.common.callercontext.CallerContext;
import com.google.common.base.MoreObjects;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.28M */
/* loaded from: classes2.dex */
public final class C28M {
    public static final AtomicLong A08 = new AtomicLong(10001);
    public final int A00;
    public final long A01 = A08.getAndIncrement();
    public final CallerContext A02;
    public final EnumC28201Db A03;
    public final EnumC37101iw A04;
    public final boolean A05;
    public final boolean A06;
    public final boolean A07;

    public C28M(CallerContext callerContext, EnumC28201Db enumC28201Db, EnumC37101iw enumC37101iw, int i, boolean z, boolean z2, boolean z3) {
        this.A07 = z;
        this.A06 = z2;
        this.A04 = enumC37101iw;
        this.A03 = enumC28201Db;
        this.A05 = z3;
        this.A02 = callerContext;
        this.A00 = i;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && C24750yX.A0T(this, obj)) {
                C28M c28m = (C28M) obj;
                if (this.A07 != c28m.A07 || this.A06 != c28m.A06 || this.A05 != c28m.A05 || this.A04 != c28m.A04 || this.A03 != c28m.A03 || !C24750yX.areEqual(this.A02, c28m.A02) || this.A00 != c28m.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.A07), Boolean.valueOf(this.A06), this.A04, this.A03, Boolean.valueOf(this.A05), this.A02, Integer.valueOf(this.A00)});
    }

    public String toString() {
        MoreObjects.ToStringHelper stringHelper = MoreObjects.toStringHelper(this);
        stringHelper.add("needToHitServer", this.A07);
        stringHelper.add("loadWasFromUserAction", this.A06);
        stringHelper.add("loadType", this.A04.toString());
        stringHelper.add("inboxFilter", this.A03);
        stringHelper.add("isForceUpdate", this.A05);
        stringHelper.add("callerContext", this.A02);
        stringHelper.add("fetchCount", this.A00);
        stringHelper.add("taskId", this.A01);
        String string = stringHelper.toString();
        C24750yX.A0C(string);
        return string;
    }
}
