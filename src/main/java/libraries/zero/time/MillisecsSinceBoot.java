package libraries.zero.time;

import com.facebook.common.time.RealtimeSinceBootClock;
import kotlinx.serialization.Serializable;
import p000X.AbstractC10760Rg;
import p000X.C18O;
import p000X.C47R;
import redex.C$StoreFenceHelper;

@Serializable(with = MillisecsSinceBootSerializer.class)
/* loaded from: classes9.dex */
public final class MillisecsSinceBoot {
    public static final Companion Companion = new Companion();
    public long A00 = RealtimeSinceBootClock.A00.now();

    public final class Companion {
        public final C47R serializer() {
            return MillisecsSinceBootSerializer.A00;
        }
    }

    public MillisecsSinceBoot() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        return this == obj || ((obj instanceof MillisecsSinceBoot) && this.A00 == ((MillisecsSinceBoot) obj).A00);
    }

    public int hashCode() {
        return C18O.A00(this.A00);
    }

    public String toString() {
        return AbstractC10760Rg.A0S("MillisecsSinceBoot(time=", ')', this.A00);
    }
}
