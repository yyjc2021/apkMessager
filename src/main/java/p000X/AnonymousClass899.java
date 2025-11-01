package p000X;

import com.facebook.video.common.playerorigin.PlayerOrigin;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.899 */
/* loaded from: classes5.dex */
public final class AnonymousClass899 {
    public final C131276Fw A00;
    public final AtomicBoolean A01;
    public final C167227rv A02;

    public AnonymousClass899(C167227rv c167227rv, C131276Fw c131276Fw) {
        C24750yX.A0G(c131276Fw, 2);
        this.A00 = c131276Fw;
        this.A02 = c167227rv;
        this.A01 = new AtomicBoolean(false);
    }

    public final int A00(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        if (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.Ahp();
    }

    public final int A01(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        if (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.A0y();
    }

    public final int A02(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        if (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.Ahp();
    }

    public final int A03(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        if (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return 0;
        }
        return c167327sIA05.BND();
    }

    public final C6I3 A04() {
        C167227rv c167227rv;
        C6I3 c6i3;
        return (!this.A01.get() || (c167227rv = this.A02) == null || (c6i3 = c167227rv.A0G) == null) ? C6I3.A0J : c6i3;
    }

    public final C167327sI A05(PlayerOrigin playerOrigin, String str) {
        C167227rv c167227rv = this.A02;
        if (c167227rv != null) {
            return c167227rv.A04();
        }
        if (str == null) {
            return null;
        }
        C131276Fw c131276Fw = this.A00;
        if (playerOrigin != null) {
            return c131276Fw.A06(playerOrigin, str);
        }
        throw AnonymousClass001.A0O();
    }

    public final C6IX A06(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) ? C6IX.A04 : c167327sIA05.B6L();
    }

    public final C6IC A07(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        C24750yX.A0G(str, 0);
        if (!this.A01.get() || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return null;
        }
        return c167327sIA05.A14();
    }

    public final List A08(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null) ? AnonymousClass001.A0t() : (List) AbstractC165617oR.A0p(c167327sIA05.A1w);
    }

    public final boolean A09(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null || !AnonymousClass001.A1U(AbstractC165617oR.A0p(c167327sIA05.A1t))) ? false : true;
    }

    public final boolean A0A(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        if (!this.A01.get() || (c167327sIA05 = A05(playerOrigin, str)) == null) {
            return false;
        }
        return c167327sIA05.BZT();
    }

    public final boolean A0B(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null || !c167327sIA05.isPlaying()) ? false : true;
    }

    public final boolean A0C(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null || !c167327sIA05.A1U.get() || c167327sIA05.isPlaying()) ? false : true;
    }

    public final boolean A0D(PlayerOrigin playerOrigin, String str) {
        C167327sI c167327sIA05;
        return (!this.A01.get() || str == null || playerOrigin == null || (c167327sIA05 = A05(playerOrigin, str)) == null || !c167327sIA05.A1R()) ? false : true;
    }
}
