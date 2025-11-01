package p000X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import java.io.IOException;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Ot0 extends C52294Pk8 {
    public final boolean isRecoverable;
    public final C132726Lz mediaPeriodId;
    public final C132756Mc rendererFormat;
    public final int rendererFormatSupport;
    public final int rendererIndex;
    public final String rendererName;
    public final int type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ot0(C132756Mc c132756Mc, C132726Lz c132726Lz, String str, String str2, Throwable th, int i, int i2, int i3, int i4, long j, boolean z) {
        super(str, th);
        Bundle bundle = Bundle.EMPTY;
        this.errorCode = i;
        this.extras = bundle;
        this.timestampMs = j;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC116205dI.A05(!z || i2 == 1);
        AbstractC116205dI.A05(th != null || i2 == 3);
        this.type = i2;
        this.rendererName = str2;
        this.rendererIndex = i3;
        this.rendererFormat = c132756Mc;
        this.rendererFormatSupport = i4;
        this.mediaPeriodId = c132726Lz;
        this.isRecoverable = z;
    }

    @Deprecated
    public static Ot0 A00(C132756Mc c132756Mc, String str, Throwable th, int i, int i2, int i3, boolean z) {
        int i4 = i2;
        if (c132756Mc == null) {
            i4 = 4;
        }
        StringBuilder sbA0n = AnonymousClass001.A0n(str);
        sbA0n.append(" error, index=");
        sbA0n.append(i);
        sbA0n.append(", format=");
        sbA0n.append(c132756Mc);
        sbA0n.append(", format_supported=");
        String strA0e = AnonymousClass001.A0e(Util.A0J(i4), sbA0n);
        if (!TextUtils.isEmpty(null)) {
            strA0e = AbstractC10760Rg.A0k(strA0e, ": ", null);
        }
        return new Ot0(c132756Mc, null, strA0e, str, th, i3, 1, i, i4, SystemClock.elapsedRealtime(), z);
    }

    public static Ot0 A01(IOException iOException, int i) {
        return new Ot0(null, null, TextUtils.isEmpty(null) ? "Source error" : AbstractC10760Rg.A0k("Source error", ": ", null), null, iOException, i, 0, -1, 4, SystemClock.elapsedRealtime(), false);
    }

    public static Ot0 A02(RuntimeException runtimeException, int i) {
        return new Ot0(null, null, TextUtils.isEmpty(null) ? "Unexpected runtime error" : AbstractC10760Rg.A0k("Unexpected runtime error", ": ", null), null, runtimeException, i, 2, -1, 4, SystemClock.elapsedRealtime(), false);
    }

    public Ot0 A03(C132726Lz c132726Lz) {
        String message = getMessage();
        Throwable cause = getCause();
        int i = this.errorCode;
        int i2 = this.type;
        return new Ot0(this.rendererFormat, c132726Lz, message, this.rendererName, cause, i, i2, this.rendererIndex, this.rendererFormatSupport, this.timestampMs, this.isRecoverable);
    }
}
