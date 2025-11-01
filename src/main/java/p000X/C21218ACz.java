package p000X;

import android.os.Handler;
import com.facebook.proxygen.LigerSamplePolicy;

/* renamed from: X.ACz */
/* loaded from: classes5.dex */
public final class C21218ACz implements C4BO {
    public final /* synthetic */ C8JN A00;
    public final /* synthetic */ C8JM A01;

    public C21218ACz(C8JN c8jn, C8JM c8jm) {
        this.A01 = c8jm;
        this.A00 = c8jn;
    }

    @Override // p000X.C4BO
    public String BKa() {
        return "VideoChatLinksAnalyticsLogger";
    }

    @Override // p000X.C4BO
    public void CFc(AbstractC186988qx abstractC186988qx) {
        C24750yX.A0G(abstractC186988qx, 0);
        if (AbstractC186988qx.A02(abstractC186988qx).callState != 0) {
            C8JM c8jm = this.A01;
            if (((C40531pn) c8jm.A09).A0Q) {
                C208049uC c208049uC = (C208049uC) c8jm.A03.get();
                String strA02 = this.A00.A02();
                C24750yX.A0G(strA02, 0);
                AbstractC12450a4.A00(c208049uC.A05);
                C19510oB.A06(AbstractC19630oQ.A9o, strA02);
                Handler handler = c208049uC.A01;
                Runnable runnable = c208049uC.A06;
                handler.removeCallbacks(runnable);
                handler.postDelayed(runnable, LigerSamplePolicy.CERT_DATA_SAMPLE_WEIGHT);
            }
        }
    }
}
