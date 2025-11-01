package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.sharedalbum.model.SharedAlbumMediaViewerArgs;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.widget.FbImageView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public final class KCP implements InterfaceC44575Kyv {
    public int A00;
    public int A01;
    public Context A02;
    public View A03;
    public C0X0 A04;
    public FbUserSession A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public SharedAlbumMediaViewerArgs A0B;
    public InterfaceC44613KzX A0C;
    public ThreadKey A0D;
    public D5Q A0E;
    public FbImageView A0F;
    public Function0 A0G;

    @Override // p000X.InterfaceC44575Kyv
    public void BjI() {
        D5Q d5q = this.A0E;
        if (d5q != null) {
            d5q.A01();
        }
        this.A0E = null;
    }

    @Override // p000X.InterfaceC44575Kyv
    public void CEG(Boolean bool, int i, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.A00 = i;
        this.A03.setVisibility(0);
    }

    @Override // p000X.InterfaceC44575Kyv
    public void CyM(InterfaceC44613KzX interfaceC44613KzX) {
        this.A0C = interfaceC44613KzX;
    }

    @Override // p000X.InterfaceC44575Kyv
    public void DID(int i) {
        this.A0F.setColorFilter(i);
    }

    @Override // p000X.InterfaceC44575Kyv
    public void DJU(ThreadSummary threadSummary) {
    }
}
