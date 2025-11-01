package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.model.messages.Message;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes7.dex */
public final class FDR extends C9Ue {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ ImageAttachmentData A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ C35548GuB A04;
    public final /* synthetic */ InterfaceC165107nL A05;

    public FDR(Context context, FbUserSession fbUserSession, ImageAttachmentData imageAttachmentData, Message message, C35548GuB c35548GuB, InterfaceC165107nL interfaceC165107nL) {
        this.A04 = c35548GuB;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = interfaceC165107nL;
        this.A03 = message;
        this.A02 = imageAttachmentData;
    }

    @Override // p000X.C9Ue
    public void A00() {
    }

    @Override // p000X.AbstractC21295AGb, p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        C34820Gfu c34820GfuA02;
        C35548GuB c35548GuB = this.A04;
        FbUserSession fbUserSession = this.A01;
        Context context = this.A00;
        InterfaceC165107nL interfaceC165107nL = this.A05;
        Message message = this.A03;
        ImageAttachmentData imageAttachmentData = this.A02;
        if (imageAttachmentData == null) {
            throw AnonymousClass001.A0O();
        }
        C273418w.A0G(c35548GuB.A03);
        C1BN.A0A();
        if (C18N.A1X(C1CO.A03(), 72340168526270830L)) {
            c34820GfuA02 = ((GDQ) C273318u.A05(context, 82473)).A02(context, 2132026172, true);
            C24750yX.A0F(c34820GfuA02);
            c34820GfuA02.ABM();
        } else {
            c34820GfuA02 = null;
        }
        C273418w.A0G(c35548GuB.A04);
        RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
        String str = imageAttachmentData.A0C;
        PhotoToDownload photoToDownload = str != null ? new PhotoToDownload(null, Boolean.valueOf(C118395hd.A01(message)), str, null) : null;
        C137366cA c137366cA = (C137366cA) C273418w.A0D(c35548GuB.A04);
        CallerContext callerContextA0C = CallerContext.A0C("SaveImageMenuItem", "photo_save_thread_view");
        if (photoToDownload == null) {
            throw AnonymousClass001.A0O();
        }
        SettableFuture settableFutureA09 = c137366cA.A09(context, fbUserSession, C1CL.A02(fbUserSession), callerContextA0C, photoToDownload, interfaceC165107nL);
        if (c34820GfuA02 != null) {
            C273418w.A0J(c35548GuB.A08, EDM.A00(c34820GfuA02, 79), settableFutureA09);
        }
    }
}
