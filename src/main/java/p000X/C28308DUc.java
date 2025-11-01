package p000X;

import android.os.Handler;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.rtc.incall.impl.coplay.views.CoplayPlayerView;
import com.facebook.quicksilver.webviewprocess.QuicksilverMainProcessWebView;
import java.util.Iterator;

/* renamed from: X.DUc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28308DUc implements InterfaceC50552OYe {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ CoplayPlayerView A01;

    public C28308DUc(FbUserSession fbUserSession, CoplayPlayerView coplayPlayerView) {
        this.A01 = coplayPlayerView;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC50552OYe
    public void C7N() {
        CoplayPlayerView coplayPlayerView = this.A01;
        C176248Ks c176248Ks = coplayPlayerView.A03;
        if (c176248Ks != null) {
            c176248Ks.A0R = false;
            c176248Ks.A0U = false;
            C176248Ks.A03(c176248Ks);
        }
        Handler handler = coplayPlayerView.A00;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
        }
        QuicksilverMainProcessWebView quicksilverMainProcessWebView = coplayPlayerView.A05;
        if (quicksilverMainProcessWebView != null) {
            ((M16) quicksilverMainProcessWebView).A05 = true;
        }
    }

    @Override // p000X.InterfaceC50552OYe
    public void CMw(int i) {
        C176248Ks c176248Ks = this.A01.A03;
        if (c176248Ks != null) {
            c176248Ks.A00 = i;
            C176248Ks.A03(c176248Ks);
        }
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTY() {
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTZ() {
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTc() {
        CoplayPlayerView coplayPlayerView = this.A01;
        C176248Ks c176248Ks = coplayPlayerView.A03;
        if (c176248Ks != null) {
            C8QA c8qaA02 = C176248Ks.A02(c176248Ks);
            c8qaA02.A05 = true;
            Iterator it = c8qaA02.A0E.iterator();
            while (it.hasNext()) {
                ((AbstractC201719hh) it.next()).A00();
            }
            ((C8J7) C273418w.A0D(c176248Ks.A05)).A0A(C0RG.A01);
            C176248Ks.A03(c176248Ks);
        }
        coplayPlayerView.A02();
    }

    @Override // p000X.InterfaceC50552OYe
    public void CTd(String str) {
        CoplayPlayerView coplayPlayerView = this.A01;
        coplayPlayerView.A07 = str;
        ((C22539AnJ) C273418w.A0D(coplayPlayerView.A0A)).A02(CO6.A0H, this.A00).A01();
        QuicksilverMainProcessWebView quicksilverMainProcessWebView = coplayPlayerView.A05;
        if (quicksilverMainProcessWebView != null) {
            ((M16) quicksilverMainProcessWebView).A03 = str;
            quicksilverMainProcessWebView.A0B(str, null);
        }
    }
}
