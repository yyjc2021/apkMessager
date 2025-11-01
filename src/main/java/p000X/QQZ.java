package p000X;

import java.time.ZoneId;
import java.time.ZoneOffset;
import kotlinx.datetime.TimeZone$Companion;
import kotlinx.serialization.Serializable;
import redex.C$StoreFenceHelper;

@Serializable(with = C55079RZs.class)
/* loaded from: classes10.dex */
public class QQZ {
    public static final Rh2 A01;
    public static final TimeZone$Companion Companion = new TimeZone$Companion();
    public ZoneId A00;

    static {
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        C24750yX.A0D(zoneOffset);
        C53737Qa3 c53737Qa3 = new C53737Qa3(zoneOffset);
        ZoneOffset zoneOffset2 = c53737Qa3.A00;
        Rh2 rh2 = new Rh2();
        ((QQZ) rh2).A00 = zoneOffset2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rh2.A00 = c53737Qa3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        A01 = rh2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof QQZ) && C24750yX.areEqual(this.A00, ((QQZ) obj).A00);
        }
        return true;
    }

    public int hashCode() {
        return this.A00.hashCode();
    }

    public String toString() {
        return C24750yX.A03(this.A00);
    }
}
