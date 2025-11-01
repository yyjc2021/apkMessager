package p000X;

import com.google.common.base.Objects;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* loaded from: classes8.dex */
public final class JAE {
    public int A00;
    public int A01;
    public KLF A02;
    public List A03;

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof JAE)) {
            return false;
        }
        JAE jae = (JAE) obj;
        return jae.A01 == this.A01 && jae.A00 == this.A00 && jae.A02 == this.A02 && Objects.equal(jae.A03, this.A03);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03});
    }

    public String toString() {
        return C18N.A0x(Locale.ENGLISH, AbstractC76793hO.A00(662), Arrays.copyOf(new Object[]{Integer.valueOf(this.A01), Integer.valueOf(this.A00), this.A02, this.A03}, 4));
    }
}
