package p000X;

import androidx.media.AudioAttributesCompat;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AVg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21660AVg implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$onMediaStatusUpdate$1";
    public final /* synthetic */ InterfaceC22266Aim A00;
    public final /* synthetic */ C8BY A01;
    public final /* synthetic */ int[] A02;
    public final /* synthetic */ long[] A03;
    public final /* synthetic */ String[] A04;
    public final /* synthetic */ String[] A05;
    public final /* synthetic */ boolean[] A06;
    public final /* synthetic */ boolean[] A07;
    public final /* synthetic */ boolean[] A08;

    public RunnableC21660AVg(InterfaceC22266Aim interfaceC22266Aim, C8BY c8by, int[] iArr, long[] jArr, String[] strArr, String[] strArr2, boolean[] zArr, boolean[] zArr2, boolean[] zArr3) {
        this.A01 = c8by;
        this.A00 = interfaceC22266Aim;
        this.A03 = jArr;
        this.A05 = strArr;
        this.A04 = strArr2;
        this.A02 = iArr;
        this.A08 = zArr;
        this.A07 = zArr2;
        this.A06 = zArr3;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        C69683Gx c69683GxCES;
        C78343kV.A03.A05("MessengerWebrtcUiHandler", "onMediaStatusUpdate", new Object[0]);
        C8BY c8by = this.A01;
        String strAwk = ((C8LA) this.A00).A00.Awk();
        long[] jArr = this.A03;
        String[] strArr = this.A05;
        String[] strArr2 = this.A04;
        int[] iArr = this.A02;
        boolean[] zArr = this.A08;
        boolean[] zArr2 = this.A07;
        boolean[] zArr3 = this.A06;
        C40531pn c40531pn = c8by.A1W;
        if (c40531pn.A0W && (c69683GxCES = c8by.A1X.CES(iArr, jArr, strArr, strArr2, zArr, zArr2, zArr3)) != null) {
            boolean z = c69683GxCES.A00;
            if (c40531pn.AkI() != null) {
                C8MC c8mcAkI = c40531pn.AkI();
                if (c8mcAkI == null) {
                    throw AnonymousClass001.A0O();
                }
                c8by.A00 = AnonymousClass001.A07(c8mcAkI.A03.A02().mo10or((Object) (-1L)));
            }
            if (!z) {
                boolean z2 = c8by.A0G;
                c8by.A0G = z2;
                if (c40531pn.A0U != z) {
                    c40531pn.A0U = z;
                    C40531pn.A00(AG4.A00, c40531pn);
                }
                c40531pn.A0E((c40531pn.A0W && c40531pn.A0U) || c40531pn.BYq() || c40531pn.A0V);
                c8by.A0Y().D0P(c40531pn.A0V);
                if (!z) {
                    ScheduledFuture scheduledFuture = c8by.A0D;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    c8by.A0D = null;
                    if (C8BY.A00(c8by).A0D(((C8o0) C273418w.A0D(c8by.A1L)).A0C)) {
                        C8BY.A00(c8by).A07();
                    }
                }
                if (!C8JG.A03(AbstractC79973nY.A02(strAwk)) && z && c8by.A0D == null && c40531pn.BZS()) {
                    c8by.A0D = ((AnonymousClass451) C273418w.A0D(c8by.A1N)).schedule(new RunnableC21539AQp(c8by), TimeUnit.MILLISECONDS, 25000L);
                    C176398Lm c176398LmA00 = C8BY.A00(c8by);
                    C185568o1 c185568o1 = ((C8o0) C273418w.A0D(c8by.A1L)).A0C;
                    AudioAttributesCompat audioAttributesCompat = C176398Lm.A0J;
                    c176398LmA00.A09(c185568o1, true);
                }
            }
        }
        C8oM.A03(c40531pn, c8by).Bip("WebrtcUiHandler_onMediaStatusUpdate", null);
    }
}
