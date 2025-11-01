package p000X;

import java.util.Map;

/* renamed from: X.37J, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C37J extends AbstractC69313Fg {
    public Integer A00;
    public Map A01;

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC69313Fg) {
                Integer num = this.A00;
                C37J c37j = (C37J) ((AbstractC69313Fg) obj);
                Integer num2 = c37j.A00;
                if (num != null ? num.equals(num2) : num2 == null) {
                    if (this.A01.equals(c37j.A01)) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((AnonymousClass001.A00(this.A00) ^ 1000003) * 1000003) ^ this.A01.hashCode();
    }

    public final String toString() {
        Integer num = this.A00;
        String strValueOf = String.valueOf(this.A01);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LocalTestingConfig{defaultSplitInstallErrorCode=");
        sbA0k.append(num);
        sbA0k.append(", splitInstallErrorCodeByModule=");
        sbA0k.append(strValueOf);
        return C18O.A0n(sbA0k);
    }
}
