package kotlinx.datetime;

import java.time.ZoneId;
import java.time.ZoneOffset;
import p000X.C24750yX;
import p000X.C47R;
import p000X.C53737Qa3;
import p000X.C55079RZs;
import p000X.QQZ;
import p000X.Rh2;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class TimeZone$Companion {
    public static final QQZ A00(ZoneId zoneId) {
        C53737Qa3 c53737Qa3;
        Rh2 rh2;
        if (!(zoneId instanceof ZoneOffset)) {
            try {
                if (zoneId.getRules().isFixedOffset()) {
                    FixedOffsetTimeZone$Companion fixedOffsetTimeZone$Companion = Rh2.Companion;
                    ZoneId zoneIdNormalized = zoneId.normalized();
                    C24750yX.A0K(zoneIdNormalized, "null cannot be cast to non-null type java.time.ZoneOffset");
                    c53737Qa3 = new C53737Qa3((ZoneOffset) zoneIdNormalized);
                    rh2 = new Rh2();
                    ((QQZ) rh2).A00 = zoneId;
                }
            } catch (ArrayIndexOutOfBoundsException unused) {
            }
            QQZ qqz = new QQZ();
            qqz.A00 = zoneId;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            return qqz;
        }
        FixedOffsetTimeZone$Companion fixedOffsetTimeZone$Companion2 = Rh2.Companion;
        c53737Qa3 = new C53737Qa3((ZoneOffset) zoneId);
        ZoneOffset zoneOffset = c53737Qa3.A00;
        rh2 = new Rh2();
        ((QQZ) rh2).A00 = zoneOffset;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        rh2.A00 = c53737Qa3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rh2;
    }

    public final C47R serializer() {
        return C55079RZs.A00;
    }
}
