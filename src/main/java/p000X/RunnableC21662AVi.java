package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.media.viewer.theme.MediaViewerTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.AVi, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21662AVi implements Runnable {
    public static final String __redex_internal_original_name = "MsysMediaMessageClickHandler$openMedia$1$onChanged$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ MediaViewerTheme A02;
    public final /* synthetic */ ThreadSummary A03;
    public final /* synthetic */ C167777t8 A04;
    public final /* synthetic */ C21094A8b A05;
    public final /* synthetic */ InterfaceC21908AcS A06;
    public final /* synthetic */ ArrayList A07;
    public final /* synthetic */ List A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;
    public final /* synthetic */ boolean A0B;
    public final /* synthetic */ boolean A0C;

    public RunnableC21662AVi(C0X0 c0x0, C273418w c273418w, MediaViewerTheme mediaViewerTheme, ThreadSummary threadSummary, C167777t8 c167777t8, C21094A8b c21094A8b, InterfaceC21908AcS interfaceC21908AcS, ArrayList arrayList, List list, boolean z, boolean z2, boolean z3, boolean z4) {
        this.A04 = c167777t8;
        this.A06 = interfaceC21908AcS;
        this.A02 = mediaViewerTheme;
        this.A08 = list;
        this.A03 = threadSummary;
        this.A07 = arrayList;
        this.A0B = z;
        this.A0C = z2;
        this.A09 = z3;
        this.A0A = z4;
        this.A01 = c273418w;
        this.A00 = c0x0;
        this.A05 = c21094A8b;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0048  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C167777t8 c167777t8 = this.A04;
        C0X0 c0x0BjJ = c167777t8.A0D.BjJ();
        if (c0x0BjJ == null || c0x0BjJ.A0a("media_grid_view_fragment_e2ee") == null) {
            C27406CuT c27406CuT = MediaGridViewFragment.A0M;
            Context context = c167777t8.A02;
            FbUserSession fbUserSession = c167777t8.A03;
            InterfaceC164647mX interfaceC164647mX = ((C131016Ek) this.A06).A00;
            MediaViewerTheme mediaViewerTheme = this.A02;
            List list = this.A08;
            ThreadKey threadKey = c167777t8.A09;
            ThreadSummary threadSummary = this.A03;
            Long l = threadSummary != null ? threadSummary.A1Y : null;
            ArrayList arrayList = this.A07;
            boolean z2 = this.A0B;
            if (this.A0C || !this.A09) {
                z = true;
            } else {
                z = false;
                if (!C18N.A1X(AbstractC165617oR.A0Q(c167777t8.A05), 72339421203531047L)) {
                }
            }
            C273418w.A0E(this.A01).execute(new RunnableC21608ATg(this.A00, c27406CuT.A00(context, fbUserSession, mediaViewerTheme, threadKey, interfaceC164647mX, l, arrayList, list, z2, z, this.A0A), this.A05));
        }
    }
}
