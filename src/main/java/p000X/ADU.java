package p000X;

import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class ADU implements InterfaceC21880Abz {
    public ImmutableList A00;
    public String A01;
    public boolean A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof ADU) {
                ADU adu = (ADU) obj;
                if (!C24750yX.areEqual(this.A00, adu.A00) || this.A02 != adu.A02 || !C24750yX.areEqual(this.A01, adu.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A01, C2N6.A02(C2N6.A03(this.A00), this.A02));
    }
}
