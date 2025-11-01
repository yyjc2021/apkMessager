package p000X;

import java.util.Map;

/* loaded from: classes11.dex */
public final class SRF extends SZe {
    public InterfaceC60115U8q A00;
    public Map A01;

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof SZe) {
                SRF srf = (SRF) ((SZe) obj);
                if (!this.A00.equals(srf.A00) || !this.A01.equals(srf.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((1000003 ^ this.A00.hashCode()) * 1000003) ^ this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SchedulerConfig{clock=");
        sbA0k.append(this.A00);
        sbA0k.append(", values=");
        return AbstractC165637oT.A0v(this.A01, sbA0k);
    }
}
