package p000X;

import com.facebook.p104rp.platform.p105ui.participant.video.surfaceview.SurfaceViewVideoViewController;
import com.facebook.proxygen.LigerSamplePolicy;
import com.facebook.user.model.UserKey;
import java.util.concurrent.TimeUnit;

/* renamed from: X.AQk, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21534AQk implements Runnable {
    public static final String __redex_internal_original_name = "VideoPollHelper$scheduleNextVideoPoll$1";
    public final /* synthetic */ C207939tu A00;

    public RunnableC21534AQk(C207939tu c207939tu) {
        this.A00 = c207939tu;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SurfaceViewVideoViewController surfaceViewVideoViewController;
        C207939tu c207939tu = this.A00;
        C208759vx c208759vx = c207939tu.A00;
        C8KZ c8kz = c208759vx.A00;
        if (!C8r3.A0S(c8kz)) {
            throw C18N.A0k();
        }
        if (c8kz.A0J == null || !AbstractC165617oR.A0N(c8kz.A03).A0A || (surfaceViewVideoViewController = ((C1929798o) ((InterfaceC22312AjZ) C8r3.A0N(c8kz))).A00) == null) {
            c208759vx.A00();
        } else {
            long j = surfaceViewVideoViewController.A0B;
            if (j > 0) {
                boolean z = C207939tu.A05.now() - j > LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT;
                if (j != 0 && !z) {
                    C8KZ c8kz2 = c208759vx.A00;
                    if (c8kz2.A0J != null) {
                        C273418w.A0G(c8kz2.A0B);
                        UserKey userKey = c8kz2.A0J;
                        if (userKey == null) {
                            throw AnonymousClass001.A0O();
                        }
                        C24750yX.A0C(userKey.f3830id);
                    }
                    if (!C8r3.A0T(c8kz2) || ((C186878ql) C8r3.A0O(c8kz2)).A08) {
                        C208159uR c208159uRA00 = C8KZ.A00(c8kz2);
                        c208159uRA00.A08 = false;
                        C186878ql.A00(c208159uRA00, c8kz2);
                    }
                }
            }
        }
        if (AbstractC165617oR.A0V(c208759vx.A00.A05).BV1()) {
            long j2 = c207939tu.A01.A01;
            Runnable runnableC21534AQk = c207939tu.A02;
            if (runnableC21534AQk == null) {
                runnableC21534AQk = new RunnableC21534AQk(c207939tu);
                c207939tu.A02 = runnableC21534AQk;
            }
            c207939tu.A04 = c207939tu.A03.schedule(runnableC21534AQk, j2, TimeUnit.MILLISECONDS);
        }
    }
}
