package p000X;

import com.facebook.rsys.cowatch.gen.CowatchPlayerModel;
import redex.C$StoreFenceHelper;

/* renamed from: X.KWh, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43059KWh implements Runnable {
    public static final String __redex_internal_original_name = "MediaSyncPlaybackRsysPresenter$updateVideoPlayerState$1";
    public final /* synthetic */ C38818IaX A00;
    public final /* synthetic */ CowatchPlayerModel A01;
    public final /* synthetic */ boolean A02;

    public RunnableC43059KWh(C38818IaX c38818IaX, CowatchPlayerModel cowatchPlayerModel, boolean z) {
        this.A00 = c38818IaX;
        this.A02 = z;
        this.A01 = cowatchPlayerModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        C6IC c6ic;
        C39122Igu c39122Igu;
        C38818IaX c38818IaX = this.A00;
        if (AbstractC36440HSv.A1Y(c38818IaX)) {
            boolean z = this.A02;
            C41723JmT c41723JmTA0V = AbstractC36439HSu.A0V(c38818IaX);
            if (z) {
                if (c41723JmTA0V == null) {
                    return;
                }
                long j = this.A01.mediaPositionMs;
                C6IC c6icA01 = c41723JmTA0V.A01();
                if (c6icA01 == null) {
                    return;
                }
                C39123Igv c39123Igv = new C39123Igv();
                c39123Igv.A00 = j;
                c39122Igu = c39123Igv;
                c6ic = c6icA01;
            } else {
                if (c41723JmTA0V == null) {
                    return;
                }
                long j2 = this.A01.mediaPositionMs;
                C6IC c6icA012 = c41723JmTA0V.A01();
                if (c6icA012 == null) {
                    return;
                }
                C39122Igu c39122Igu2 = new C39122Igu();
                c39122Igu2.A00 = j2;
                c39122Igu = c39122Igu2;
                c6ic = c6icA012;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c6ic.A0A(c39122Igu);
        }
    }
}
