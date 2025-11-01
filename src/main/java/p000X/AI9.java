package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.video.engine.api.VideoDataSource;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.video.VideoAttachment;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AI9 implements InterfaceC22127AgD {
    public final /* synthetic */ C7rW A00;

    public AI9(C7rW c7rW) {
        this.A00 = c7rW;
    }

    @Override // p000X.InterfaceC22127AgD
    public void CEn(C41681s6 c41681s6, C6BA c6ba, C209489xe c209489xe, InterfaceC21908AcS interfaceC21908AcS) {
        MediaResource mediaResourceA0p;
        Uri uriA04;
        Uri uri;
        Uri uri2;
        int iA04 = AbstractC93754aD.A04(c41681s6, interfaceC21908AcS, 0);
        C7rW c7rW = this.A00;
        C207409sr c207409sr = (C207409sr) C273418w.A0D(c7rW.A00);
        Context contextA00 = C41681s6.A00(c41681s6);
        ThreadKey threadKey = c7rW.A02;
        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
        C24750yX.A0G(interfaceC164647mX, iA04);
        if (interfaceC164647mX instanceof C113945We) {
            C273418w.A0G(c207409sr.A02);
            C113945We c113945We = (C113945We) interfaceC164647mX;
            C24750yX.A0G(c113945We, 0);
            VideoAttachment videoAttachment = c113945We.A00;
            ImmutableList immutableListA00 = videoAttachment.A00();
            C24750yX.A0C(immutableListA00);
            VideoDataSource videoDataSource = (VideoDataSource) AbstractC12100Xa.A0V(immutableListA00);
            if (videoDataSource == null || (uri = videoDataSource.A07) == null || (uri2 = videoAttachment.A0C) == null) {
                return;
            }
            MediaUploadResult mediaUploadResult = new MediaUploadResult(videoAttachment.A0G);
            C5VO c5vo = threadKey.A15() ? C5VO.A07 : C5VO.A0I;
            C5VS c5vsA00 = C5VS.A00();
            c5vsA00.A0K = threadKey;
            c5vsA00.A0R = c5vo;
            c5vsA00.A0G = uri;
            c5vsA00.A0F = uri2;
            c5vsA00.A0U = mediaUploadResult;
            mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
        } else {
            if (!(interfaceC164647mX instanceof C5WZ)) {
                return;
            }
            C5WZ c5wz = (C5WZ) interfaceC164647mX;
            Photo photoA08 = c5wz.A00;
            if (photoA08 == null && (photoA08 = c5wz.A08()) == null) {
                return;
            }
            C273418w.A0G(c207409sr.A00);
            C24750yX.A0G(photoA08, 0);
            mediaResourceA0p = null;
            if (photoA08.A0K) {
                return;
            }
            try {
                uriA04 = C0C4.A04(photoA08.A0G);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                return;
            }
            Uri uriA042 = C0C4.A04(photoA08.A0H);
            if (uriA042 == null) {
                return;
            }
            MediaUploadResult mediaUploadResult2 = new MediaUploadResult(photoA08.A0D);
            C5VS c5vsA002 = C5VS.A00();
            c5vsA002.A0K = threadKey;
            c5vsA002.A02();
            c5vsA002.A0x = photoA08.A0F;
            c5vsA002.A0G = uriA04;
            c5vsA002.A0F = uriA042;
            c5vsA002.A0U = mediaUploadResult2;
            c5vsA002.A00 = photoA08.A01;
            c5vsA002.A04 = photoA08.A02;
            mediaResourceA0p = AbstractC93734aB.A0p(c5vsA002);
            if (mediaResourceA0p == null) {
                return;
            }
        }
        MontageComposerFragmentParams.Builder builder = new MontageComposerFragmentParams.Builder();
        builder.A0E = C6HV.A0x;
        builder.A0D = C6HY.A02;
        builder.A0G = mediaResourceA0p;
        builder.A0A = C6HZ.A05;
        AbstractC93754aD.A0c(c207409sr.A01).A0B(contextA00, MontageComposerActivity.A1A(contextA00, builder.A00(), NavigationTrigger.A03("messenger_montage_in_thread_broadcast_flow")));
    }

    @Override // p000X.InterfaceC22127AgD
    public /* synthetic */ void CEq(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
    }
}
