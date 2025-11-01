package p000X;

import java.time.ZoneOffset;
import kotlinx.datetime.UtcOffset$Companion;
import kotlinx.serialization.Serializable;

@Serializable(with = C55080RZt.class)
/* renamed from: X.Qa3 */
/* loaded from: classes10.dex */
public final class C53737Qa3 {
    public static final C53737Qa3 A01;
    public static final UtcOffset$Companion Companion = new UtcOffset$Companion();
    public final ZoneOffset A00;

    static {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        C24750yX.A0D(zoneOffset);
        A01 = new C53737Qa3(zoneOffset);
    }

    public C53737Qa3(ZoneOffset zoneOffset) {
        C24750yX.A0G(zoneOffset, 1);
        this.A00 = zoneOffset;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C53737Qa3) && C24750yX.areEqual(this.A00, ((C53737Qa3) obj).A00);
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }
}
