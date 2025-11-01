package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

/* renamed from: X.AVh, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21661AVh implements Runnable {
    public static final String __redex_internal_original_name = "GalleryPluginSpecKt$handleSendRemoteMediaEvent$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C273418w A02;
    public final /* synthetic */ C113775Vj A03;
    public final /* synthetic */ MediaResource A04;
    public final /* synthetic */ C137236bs A05;
    public final /* synthetic */ C8AO A06;
    public final /* synthetic */ C8AN A07;
    public final /* synthetic */ String A08;

    @NeverInline
    public RunnableC21661AVh(FbUserSession fbUserSession, C273418w c273418w, C113775Vj c113775Vj, MediaResource mediaResource, C137236bs c137236bs, C8AO c8ao, C8AN c8an, String str, int i) {
        this.A05 = c137236bs;
        this.A04 = mediaResource;
        this.A06 = c8ao;
        this.A01 = fbUserSession;
        this.A07 = c8an;
        this.A08 = str;
        this.A03 = c113775Vj;
        this.A00 = i;
        this.A02 = c273418w;
    }

    @Override // java.lang.Runnable
    public final void run() throws ExecutionException, InterruptedException, TimeoutException {
        C273418w.A0G(this.A02);
        C137236bs c137236bs = this.A05;
        C148406vx c148406vx = new C148406vx(c137236bs.A00);
        MediaResource mediaResource = this.A04;
        Uri uri = c148406vx.A01(mediaResource).A0G;
        C8AO c8ao = this.A06;
        C5VS c5vs = new C5VS();
        c5vs.A03(uri);
        c5vs.A07(mediaResource.A0R);
        c5vs.A0x = mediaResource.A0y;
        c5vs.A0f = mediaResource.A0g;
        c5vs.A0u = mediaResource.A0v;
        c5vs.A0t = mediaResource.A0u;
        c5vs.A0i = mediaResource.A0j;
        ArrayList arrayListA00 = c8ao.A00(C24750yX.A07(AbstractC93734aB.A0p(c5vs)), false);
        A1J a1j = (A1J) C272118f.A01(69379);
        FbUserSession fbUserSession = this.A01;
        C8AN c8an = this.A07;
        String str = this.A08;
        C113775Vj c113775Vj = this.A03;
        int i = this.A00;
        a1j.A01(fbUserSession, c113775Vj, c137236bs, c8an, C80L.A05, str, arrayListA00, C05A.A0E(), C21827Ab2.A00, i);
    }
}
