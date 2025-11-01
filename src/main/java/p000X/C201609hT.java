package p000X;

import com.google.common.collect.ImmutableList;
import java.util.Arrays;

/* renamed from: X.9hT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C201609hT {
    public int A00;
    public C6ER A01;
    public ImmutableList A02;
    public String A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C201609hT)) {
                C201609hT c201609hT = (C201609hT) obj;
                if (C24750yX.areEqual(this.A03, c201609hT.A03)) {
                    ImmutableList immutableList = this.A02;
                    ImmutableList immutableList2 = c201609hT.A02;
                    if (immutableList != null) {
                        if (immutableList.equals(immutableList2)) {
                        }
                    } else if (immutableList2 != null) {
                        return false;
                    }
                    if (this.A05 == c201609hT.A05 && this.A04 == c201609hT.A04) {
                        C6ER c6er = this.A01;
                        C6ER c6er2 = c201609hT.A01;
                        if (c6er != null) {
                            if (!c6er.equals(c6er2)) {
                                return false;
                            }
                        } else if (c6er2 != null) {
                            return false;
                        }
                        if (this.A06 != c201609hT.A06 || this.A00 != c201609hT.A00) {
                            return false;
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.A03, this.A02, Boolean.valueOf(this.A05), Boolean.valueOf(this.A04), this.A01, Boolean.valueOf(this.A06), Integer.valueOf(this.A00), getClass()});
    }
}
