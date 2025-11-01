package p000X;

import com.facebook.common.dextricks.DalvikConstants;

/* renamed from: X.2by, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C54572by implements InterfaceC75343ct {
    public static final InterfaceC75343ct A03;
    public int A00;
    public boolean A01;
    public boolean A02;

    static {
        C54572by c54572by = new C54572by();
        c54572by.A00 = Integer.MAX_VALUE;
        c54572by.A02 = true;
        c54572by.A01 = true;
        A03 = c54572by;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C54572by) {
                C54572by c54572by = (C54572by) obj;
                if (this.A00 != c54572by.A00 || this.A02 != c54572by.A02 || this.A01 != c54572by.A01) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (this.A00 ^ (this.A02 ? 4194304 : 0)) ^ (this.A01 ? DalvikConstants.FB4A_LINEAR_ALLOC_BUFFER_SIZE : 0);
    }
}
