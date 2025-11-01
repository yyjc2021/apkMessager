package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.messaging.model.messages.Message;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* loaded from: classes5.dex */
public final class AOM implements C4LW {

    /* renamed from: $t */
    public final int f829$t;
    public final Object A00;
    public final Object A01;
    public final String A02;
    public final String A03;

    @NeverInline
    public AOM(Object obj, Object obj2, String str, String str2, int i) {
        this.f829$t = i;
        this.A00 = obj;
        this.A01 = obj2;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f829$t) {
            case 0:
                C8VC.A02((C8VC) this.A01, this.A03);
                return;
            case 1:
                C5QF c5qf = new C5QF();
                Message message = (Message) this.A00;
                c5qf.A0D(message.A1f);
                C6ZJ c6zj = (C6ZJ) this.A01;
                C5QF.A00(c5qf, c6zj.A03.getResources().getString(2132023813));
                c5qf.A0L = message.A0L;
                c5qf.A05(C2A9.A08);
                c5qf.A0V = message.A0V;
                C6ZK c6zk = c6zj.A02;
                if (c6zk == null) {
                    throw AnonymousClass001.A0O();
                }
                c6zk.A00(this.A03);
                AbstractC165647oU.A1A(c5qf, c6zj);
                return;
            default:
                return;
        }
    }

    @Override // p000X.C4LW
    public void onSuccess(Object obj) {
        Uri uri;
        switch (this.f829$t) {
            case 0:
                C183368jz c183368jz = (C183368jz) obj;
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                boolean zA1X = C18N.A1X(C1CO.A08(), 2342165281348274976L);
                C8VC c8vc = (C8VC) this.A01;
                if (zA1X) {
                    String str = this.A02;
                    C8VC.A01(fbUserSession, c183368jz, str);
                    C8VC.A02(c8vc, str);
                    return;
                } else {
                    String str2 = this.A02;
                    C8VC.A02(c8vc, str2);
                    C8VC.A01(fbUserSession, c183368jz, str2);
                    return;
                }
            case 1:
                DownloadedMedia downloadedMedia = (DownloadedMedia) obj;
                if (downloadedMedia == null || (uri = downloadedMedia.A00) == null) {
                    return;
                }
                C5VS c5vs = new C5VS();
                c5vs.A0G = uri;
                c5vs.A02();
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vs);
                HashMap mapA0w = AnonymousClass001.A0w();
                mapA0w.put("ad_id", this.A02);
                C5QF c5qf = new C5QF();
                Message message = (Message) this.A00;
                c5qf.A0D(message.A1f);
                C6ZJ c6zj = (C6ZJ) this.A01;
                C5QF.A00(c5qf, c6zj.A03.getResources().getString(2132023813));
                c5qf.A0K(mapA0w);
                c5qf.A0J(mapA0w);
                c5qf.A0L = message.A0L;
                c5qf.A0H(ImmutableList.m411of((Object) mediaResourceA0p));
                c5qf.A05(C2A9.A08);
                c5qf.A0V = message.A0V;
                C6ZK c6zk = c6zj.A02;
                if (c6zk == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c6zk.A00(this.A03);
                AbstractC165647oU.A1A(c5qf, c6zj);
                return;
            default:
                return;
        }
    }
}
