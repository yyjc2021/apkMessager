package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.File;
import java.util.Map;

/* loaded from: classes8.dex */
public final class KZQ implements Runnable {
    public static final String __redex_internal_original_name = "PhotoMessageView$setPhotoMessageItem$1";
    public final /* synthetic */ CallerContext A00;
    public final /* synthetic */ C39242IkF A01;
    public final /* synthetic */ MediaMessageItem A02;
    public final /* synthetic */ Map A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;

    public KZQ(CallerContext callerContext, C39242IkF c39242IkF, MediaMessageItem mediaMessageItem, Map map, boolean z, boolean z2) {
        this.A01 = c39242IkF;
        this.A00 = callerContext;
        this.A02 = mediaMessageItem;
        this.A05 = z;
        this.A03 = map;
        this.A04 = z2;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0013  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        C2CD c2cdA04;
        String strA02;
        File fileA07;
        C2CD c2cdA042;
        File fileA03;
        C39242IkF c39242IkF = this.A01;
        CallerContext callerContext = this.A00;
        MediaMessageItem mediaMessageItem = this.A02;
        if (mediaMessageItem.BY4()) {
            z = this.A05;
        }
        Map map = this.A03;
        CallerContext callerContext2 = C39242IkF.A0L;
        String strAyR = mediaMessageItem.AyR();
        if (strAyR == null) {
            ThreadKey threadKey = c39242IkF.A0D;
            if (threadKey == null) {
                return;
            }
            if (!threadKey.A1H() && !threadKey.A16()) {
                return;
            } else {
                strAyR = "";
            }
        }
        c39242IkF.A02.A0J = c39242IkF.A0G;
        C273418w.A0G(c39242IkF.A05);
        FbUserSession fbUserSession = c39242IkF.A01;
        Context contextA0B = AbstractC93734aB.A0B(c39242IkF);
        C24750yX.A0G(fbUserSession, 0);
        MediaResource mediaResourceBMD = mediaMessageItem.BMD();
        if (mediaResourceBMD == null || mediaResourceBMD.A0R == C5VO.A03 || (fileA03 = ((L9O) C272118f.A01(131281)).A03((uriFromFile = mediaResourceBMD.A0G))) == null || !fileA03.exists()) {
            c2cdA04 = null;
            MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
            if (mediaResourceAyd != null && (strA02 = mediaResourceAyd.A02()) != null && strA02.length() != 0 && (fileA07 = ((C8k5) C28231Dh.A01(contextA0B, 66660)).A07(C0RG.A00, strA02)) != null) {
                Uri uriFromFile = Uri.fromFile(fileA07);
                C2F8 c2f8A01 = C2F8.A01(uriFromFile);
                C24750yX.A0F(c2f8A01);
                C209809yb.A00(c2f8A01);
                c2cdA04 = c2f8A01.A04();
            }
        } else {
            C2F8 c2f8A012 = C2F8.A01(uriFromFile);
            C24750yX.A0F(c2f8A012);
            C209809yb.A00(c2f8A012);
            c2cdA04 = c2f8A012.A04();
        }
        C105094wT c105094wT = (C105094wT) AbstractC272018e.A05(66038);
        C40680JNx c40680JNx = new C40680JNx();
        c40680JNx.A00 = c105094wT;
        C6Q0 c6q0 = new C6Q0(c39242IkF, c40680JNx);
        C273418w.A0G(c39242IkF.A05);
        Uri uriAsZ = mediaMessageItem.AsZ();
        C24750yX.A0G(uriAsZ, 2);
        if (C66I.A01(uriAsZ)) {
            uriAsZ = uriAsZ.buildUpon().appendQueryParameter("rl", String.valueOf(z ? 2 : 1)).build();
            C24750yX.A0C(uriAsZ);
        }
        C2F8 c2f8A013 = C2F8.A01(uriAsZ);
        c2f8A013.A0J = true;
        C209809yb.A00(c2f8A013);
        c2f8A013.A09 = c6q0;
        C2CD c2cdA043 = c2f8A013.A04();
        C2CD c2cd = c2cdA04;
        if (c2cdA04 == null) {
            c2cd = c2cdA043;
        }
        Uri uriBJV = mediaMessageItem.BJV();
        if (uriBJV != null) {
            C273418w.A0G(c39242IkF.A05);
            C2F8 c2f8A014 = C2F8.A01(uriBJV);
            C209809yb.A00(c2f8A014);
            c2cdA042 = c2f8A014.A04();
        } else {
            c2cdA042 = null;
        }
        C183388k3 c183388k3 = (C183388k3) C273418w.A0D(c39242IkF.A04);
        C2CD[] c2cdArr = c2cdA04 != null ? new C2CD[]{c2cdA04, c2cdA043} : null;
        ListenableFuture listenableFutureA03 = c183388k3.A03(fbUserSession, callerContext, c2cdA042, strAyR);
        ListenableFuture listenableFutureA01 = C183388k3.A01(fbUserSession, callerContext, c183388k3, strAyR, c2cdArr);
        ListenableFuture listenableFutureA032 = (c2cdArr == null || c2cdArr.length == 0) ? c183388k3.A03(fbUserSession, callerContext, c2cd, strAyR) : C1FJ.A01;
        C273418w.A0J(c39242IkF.A08, new H8P(0, mediaMessageItem, c39242IkF, callerContext, this.A04), C1E6.A05(listenableFutureA03, listenableFutureA032, listenableFutureA01).A01(new CallableC36776Hd6(0, listenableFutureA01, c183388k3, map, listenableFutureA032, listenableFutureA03), C1E5.A01));
    }
}
