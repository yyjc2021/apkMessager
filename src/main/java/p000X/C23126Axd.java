package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Axd */
/* loaded from: classes6.dex */
public final class C23126Axd extends ViewModel {
    public MutableLiveData A00;
    public C23J A01;
    public C1Ae A02;
    public C0K4 A03;
    public C0K4 A04;
    public C0K4 A05;
    public C0K4 A06;
    public C0K4 A07;

    public final void A00(Context context, Uri uri, FbUserSession fbUserSession, boolean z) {
        C24750yX.A0G(uri, 2);
        ((C22G) this.A03.getValue()).A00(this.A00, CK5.A03);
        C27100Cor c27100Cor = (C27100Cor) this.A05.getValue();
        C0M4 c0m4 = c27100Cor.A01.A00;
        QuickPerformanceLogger quickPerformanceLoggerA0W = C18N.A0W(c0m4);
        int i = c27100Cor.A00;
        quickPerformanceLoggerA0W.markerStart(744820896, i);
        C18N.A0W(c0m4).markerAnnotate(744820896, i, "start_reason", AbstractC22354AkF.A0t(z ? 1 : 0).intValue() != 0 ? "gallery" : "camera");
        C26756Cj3 c26756Cj3 = (C26756Cj3) this.A06.getValue();
        C27219Cqo c27219Cqo = new C27219Cqo(context, fbUserSession, this);
        C5VZ c5vz = C5VZ.A02;
        C5VS c5vs = new C5VS();
        c5vs.A0G = uri;
        c5vs.A07(C5VO.A08);
        c5vs.A05(C5VV.A03);
        c5vs.A0Z = new MediaResourceSendSource(C5VY.A0j, c5vz);
        C273418w.A0J(c26756Cj3.A00, C28534DcO.A00(c27219Cqo, 6), ((HRG) C1C7.A05(fbUserSession, 132652)).DCs(AbstractC93734aB.A0p(c5vs), false));
    }
}
