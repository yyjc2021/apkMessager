package p000X;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.HashSet;

/* renamed from: X.JXt, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40916JXt {
    public final ImmutableList A00;
    public final boolean A01;
    public final boolean A02;

    /* JADX WARN: Removed duplicated region for block: B:6:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C40916JXt(ImmutableList immutableList, boolean z, boolean z2) {
        boolean z3;
        this.A01 = z;
        this.A02 = z2;
        C2N6.A07(immutableList, "items");
        this.A00 = immutableList;
        if (immutableList != null) {
            z3 = immutableList.size() >= 1;
        }
        Preconditions.checkArgument(z3);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            String str = ((C40952JZh) c4ggA0e.next()).A01;
            Preconditions.checkArgument(!hashSetA0x.contains(str), AbstractC10760Rg.A0k("Item Ids must be unique. '", str, "' is used multiple times"), new Object[0]);
            C24750yX.A0C(str);
            hashSetA0x.add(str);
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40916JXt) {
                C40916JXt c40916JXt = (C40916JXt) obj;
                if (this.A01 != c40916JXt.A01 || this.A02 != c40916JXt.A02 || !C24750yX.areEqual(this.A00, c40916JXt.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A00, C2N6.A02((C2N6.A05(this.A01) * 31 * 31) + 1237, this.A02)) * 31) + 1237;
    }
}
