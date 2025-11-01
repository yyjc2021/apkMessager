package p000X;

import android.provider.Settings;
import com.facebook.messaging.rtc.incall.impl.mediasync.seekbarview.MediaSyncSeekBarView;
import com.facebook.video.player.RichVideoPlayer;

/* renamed from: X.IhQ */
/* loaded from: classes8.dex */
public final class C39150IhQ extends AbstractC36482HUz {
    public C273418w A00;

    @Override // p000X.AbstractC36482HUz
    public void A0N() {
        C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(this.A00);
        for (J0M j0m : c40785JSf.A03) {
            if (j0m instanceof C38812IaR) {
                MediaSyncSeekBarView mediaSyncSeekBarView = ((C38812IaR) j0m).A00;
                AbstractC131876Iq.A00(null, mediaSyncSeekBarView.A00, mediaSyncSeekBarView.A0B);
                mediaSyncSeekBarView.A00 = null;
                C37807Hxp c37807Hxp = mediaSyncSeekBarView.A08;
                AbstractC131876Iq.A00(null, c37807Hxp.A0D, c37807Hxp.A0H);
                c37807Hxp.A0D = null;
                c37807Hxp.A05();
                mediaSyncSeekBarView.A01 = null;
                mediaSyncSeekBarView.A02 = null;
            }
        }
        c40785JSf.A00 = null;
        c40785JSf.A01 = null;
        c40785JSf.A02 = false;
    }

    @Override // p000X.AbstractC36482HUz
    public void A0d(C6J9 c6j9, boolean z) {
        C37807Hxp c37807Hxp;
        C6IC c6icA07;
        C24750yX.A0G(c6j9, 0);
        C40785JSf c40785JSf = (C40785JSf) C273418w.A0D(this.A00);
        L6R l6r = ((AbstractC36482HUz) this).A07;
        AnonymousClass899 anonymousClass899 = ((AbstractC36482HUz) this).A09;
        L6Q l6q = ((AbstractC36482HUz) this).A08;
        c40785JSf.A00 = c6j9;
        c40785JSf.A01 = l6r;
        for (J0M j0m : c40785JSf.A03) {
            if (j0m instanceof C38812IaR) {
                MediaSyncSeekBarView mediaSyncSeekBarView = ((C38812IaR) j0m).A00;
                mediaSyncSeekBarView.A01 = l6r;
                mediaSyncSeekBarView.A04 = c6j9.A03();
                mediaSyncSeekBarView.A02 = l6q;
                mediaSyncSeekBarView.A03 = anonymousClass899;
                ((C38817IaW) C273418w.A0D(mediaSyncSeekBarView.A07)).A0b(c6j9);
                MediaSyncSeekBarView.A01(mediaSyncSeekBarView);
                AnonymousClass899 anonymousClass8992 = mediaSyncSeekBarView.A03;
                if (anonymousClass8992 != null && mediaSyncSeekBarView.A04 != null) {
                    c37807Hxp = mediaSyncSeekBarView.A08;
                    c37807Hxp.A06(mediaSyncSeekBarView.A01, anonymousClass8992);
                    AnonymousClass899 anonymousClass8993 = mediaSyncSeekBarView.A03;
                    if (anonymousClass8993 != null) {
                        String str = mediaSyncSeekBarView.A04;
                        if (str == null) {
                            str = "";
                        }
                        c6icA07 = anonymousClass8993.A07(C41723JmT.A0E, str);
                        if (c6icA07 == null) {
                        }
                    }
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                L6R l6r2 = mediaSyncSeekBarView.A01;
                if (l6r2 != null) {
                    c37807Hxp = mediaSyncSeekBarView.A08;
                    c37807Hxp.A06(l6r2, null);
                    L6R l6r3 = mediaSyncSeekBarView.A01;
                    if (l6r3 == null || (c6icA07 = ((RichVideoPlayer) l6r3).A0B) == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                }
                C37807Hxp c37807Hxp2 = mediaSyncSeekBarView.A08;
                c37807Hxp2.A00.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c37807Hxp2.A01);
                c37807Hxp2.A05.Cm1();
                C6IC c6ic = c37807Hxp.A0D;
                if (c6icA07 != c6ic) {
                    AbstractC131876Iq.A00(c6icA07, c6ic, c37807Hxp.A0H);
                    c37807Hxp.A0D = c6icA07;
                }
                C37807Hxp c37807Hxp22 = mediaSyncSeekBarView.A08;
                c37807Hxp22.A00.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, c37807Hxp22.A01);
                c37807Hxp22.A05.Cm1();
            }
        }
    }
}
