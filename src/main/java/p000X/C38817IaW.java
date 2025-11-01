package p000X;

import android.widget.SeekBar;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import com.facebook.video.player.RichVideoPlayer;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;

/* renamed from: X.IaW */
/* loaded from: classes8.dex */
public final class C38817IaW extends C8r3 {
    public int A00;
    public SeekBar.OnSeekBarChangeListener A01;
    public C1Ae A02;
    public C273418w A03;
    public boolean A04;

    public static final int A00(C38817IaW c38817IaW) {
        int iAhp;
        L6R l6rA05 = A05(c38817IaW);
        L6Q l6qB5z = l6rA05 != null ? l6rA05.B5z() : null;
        AnonymousClass899 anonymousClass899A06 = A06(c38817IaW);
        if (anonymousClass899A06 != null) {
            iAhp = anonymousClass899A06.A02(C41723JmT.A0E, c38817IaW.A07());
        } else {
            if (l6qB5z == null) {
                return -1;
            }
            iAhp = l6qB5z.Ahp();
        }
        int i = c38817IaW.A00;
        return (i == -1 || iAhp == 0) ? iAhp : iAhp - i;
    }

    public static final int A01(C38817IaW c38817IaW) {
        if (!AbstractC36440HSv.A1Y(c38817IaW)) {
            throw AnonymousClass001.A0P("View must be attached to get seekbar max");
        }
        L6D l6d = (L6D) c38817IaW.A0V().get();
        if (l6d != null) {
            return ((MediaSyncSeekBarView) l6d).A05.getMax();
        }
        return Integer.MAX_VALUE;
    }

    public static final int A02(C38817IaW c38817IaW) {
        int iBND;
        C6J9 c6j9BB3;
        AnonymousClass899 anonymousClass899A06 = A06(c38817IaW);
        L6R l6rA05 = A05(c38817IaW);
        L6Q l6qB5z = l6rA05 != null ? l6rA05.B5z() : null;
        if (anonymousClass899A06 != null) {
            iBND = anonymousClass899A06.A03(C41723JmT.A0E, c38817IaW.A07());
        } else {
            if (l6qB5z == null) {
                iBND = -1;
                L6R l6rA052 = A05(c38817IaW);
                return (l6rA052 == null || (c6j9BB3 = l6rA052.BB3()) == null) ? iBND : c6j9BB3.A03.A0O;
            }
            iBND = l6qB5z.BND();
        }
        if (iBND >= 0) {
            return iBND;
        }
        L6R l6rA0522 = A05(c38817IaW);
        if (l6rA0522 == null) {
            return iBND;
        }
    }

    public static final JU0 A03(C38817IaW c38817IaW) {
        if (!c38817IaW.A0U().isPresent()) {
            return new JU0();
        }
        C42600KDu c42600KDu = (C42600KDu) c38817IaW.A0U().get();
        JU0 ju0 = new JU0();
        ju0.A04 = AnonymousClass001.A0x();
        C2N6.A06(c42600KDu);
        ju0.A05 = c42600KDu.A05;
        ju0.A06 = c42600KDu.A06;
        ju0.A01 = c42600KDu.A01;
        ju0.A02 = c42600KDu.A02;
        ju0.A00 = c42600KDu.A00;
        ju0.A03 = c42600KDu.A03;
        ju0.A04 = new HashSet(c42600KDu.A04);
        ju0.A01 = null;
        return ju0;
    }

    public static final C6IC A04(C38817IaW c38817IaW) {
        L6R l6rA05 = A05(c38817IaW);
        AnonymousClass899 anonymousClass899A06 = A06(c38817IaW);
        String strA07 = c38817IaW.A07();
        if (anonymousClass899A06 != null && strA07 != null) {
            return anonymousClass899A06.A07(C41723JmT.A0E, strA07);
        }
        if (l6rA05 != null) {
            return ((RichVideoPlayer) l6rA05).A0B;
        }
        return null;
    }

    @Deprecated(message = "")
    public static final L6R A05(C38817IaW c38817IaW) {
        L6D l6d;
        if (!AbstractC36440HSv.A1Y(c38817IaW) || (l6d = (L6D) c38817IaW.A0V().get()) == null) {
            return null;
        }
        return ((MediaSyncSeekBarView) l6d).A01;
    }

    public static final AnonymousClass899 A06(C38817IaW c38817IaW) {
        L6D l6d;
        if (!AbstractC36440HSv.A1Y(c38817IaW) || (l6d = (L6D) c38817IaW.A0V().get()) == null) {
            return null;
        }
        return ((MediaSyncSeekBarView) l6d).A03;
    }

    private final String A07() {
        L6D l6d;
        if (!AbstractC36440HSv.A1Y(this) || (l6d = (L6D) A0V().get()) == null) {
            return null;
        }
        return ((MediaSyncSeekBarView) l6d).A04;
    }

    public static final void A08(C38817IaW c38817IaW) {
        JU0 ju0A03 = A03(c38817IaW);
        ju0A03.A05 = c38817IaW.A04;
        int iMin = 0;
        if (AbstractC36440HSv.A1Y(c38817IaW)) {
            int iA00 = A00(c38817IaW);
            int iA02 = A02(c38817IaW);
            if (iA02 != 0 && iA00 >= 0) {
                int iA01 = A01(c38817IaW);
                iMin = Math.min(Math.max(0, (int) ((iA00 * iA01) / iA02)), iA01);
            }
        }
        ju0A03.A01 = Integer.valueOf(iMin);
        int iA002 = A00(c38817IaW);
        String strA00 = iA002 < 0 ? "" : AbstractC203959mG.A00(TimeUnit.MILLISECONDS.toSeconds(iA002) * 1000);
        ju0A03.A03 = strA00;
        C2N6.A07(strA00, "timeElapsedText");
        ju0A03.A00 = A00(c38817IaW);
        ju0A03.A06 = A09(c38817IaW);
        c38817IaW.A0a(new C42600KDu(ju0A03));
    }

    public static final boolean A09(C38817IaW c38817IaW) {
        L6Q l6qB5z;
        AnonymousClass899 anonymousClass899A06 = A06(c38817IaW);
        if (anonymousClass899A06 != null) {
            return anonymousClass899A06.A0B(C41723JmT.A0E, c38817IaW.A07());
        }
        L6R l6rA05 = A05(c38817IaW);
        return (l6rA05 == null || (l6qB5z = l6rA05.B5z()) == null || !l6qB5z.Bbl()) ? false : true;
    }

    public final void A0b(C6J9 c6j9) {
        this.A04 = c6j9.A03.A1a;
        ImmutableMap immutableMap = c6j9.A04;
        if (immutableMap != null && immutableMap.containsKey("TrimStartPosition")) {
            Object obj = immutableMap.get("TrimStartPosition");
            C24750yX.A0K(obj, "null cannot be cast to non-null type kotlin.Int");
            this.A00 = AnonymousClass001.A01(obj);
        }
        A08(this);
    }
}
