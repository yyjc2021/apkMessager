package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.2oZ */
/* loaded from: classes2.dex */
public final class C60372oZ extends AbstractC677835r {
    public final C1P1 A00;
    public final InterfaceC17960lN A01;
    public final boolean A02;

    public C60372oZ(InterfaceC17960lN interfaceC17960lN) {
        C24750yX.A0G(interfaceC17960lN, 2);
        this.A02 = true;
        this.A01 = interfaceC17960lN;
        this.A00 = new C1P1(30);
    }

    public static final StringBuilder A00(int i, String str) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(i);
        sbA0k.append(" ");
        sbA0k.append(str);
        sbA0k.append(" ");
        return sbA0k;
    }

    public static final void A01(C60372oZ c60372oZ, StringBuilder sb) {
        try {
            String strA03 = C24750yX.A03(sb);
            if (c60372oZ.A02) {
                C18960nH.A0E("GooglePlayDownloaderFlightRecorder", strA03);
            }
            c60372oZ.A00.A04(StringFormatUtil.formatStrLocaleSafe("%d: %s", Long.valueOf(c60372oZ.A01.now()), strA03));
        } catch (IllegalFormatException unused) {
            c60372oZ.A00.A04("caught exception when enqueueing");
        }
    }

    public static final void A02(StringBuilder sb, Set set) {
        sb.append("modules: [");
        Iterator it = set.iterator();
        String str = "";
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            sb.append(str);
            sb.append(strA0h);
            str = InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1;
        }
        sb.append("]");
    }
}
