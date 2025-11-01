package p000X;

import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EK1 {
    public static final EK1 A02 = new EK1(ImmutableList.m410of(), null);
    public final ImmutableList A00;
    public final String A01;

    public EK1(ImmutableList immutableList, String str) {
        this.A01 = str;
        this.A00 = immutableList;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && getClass() == obj.getClass()) {
                EK1 ek1 = (EK1) obj;
                if (!Objects.equal(this.A01, ek1.A01) || !this.A00.equals(ek1.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93744aC.A03(this.A01, this.A00);
    }
}
