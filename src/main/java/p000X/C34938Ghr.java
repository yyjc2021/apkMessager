package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.attachments.OtherAttachmentData;
import com.facebook.orca.threadview.DownloadAttachmentDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import java.util.concurrent.Executor;

/* renamed from: X.Ghr, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34938Ghr implements L0J {
    public static final String __redex_internal_original_name = "DownloadAttachmentDialogFragment$onCreate$1";
    public final /* synthetic */ DownloadAttachmentDialogFragment A00;

    public C34938Ghr(DownloadAttachmentDialogFragment downloadAttachmentDialogFragment) {
        this.A00 = downloadAttachmentDialogFragment;
    }

    @Override // p000X.L0J
    public void Bt5() {
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a A[PHI: r1
      0x008a: PHI (r1v5 android.net.Uri) = (r1v4 android.net.Uri), (r1v10 android.net.Uri) binds: [B:45:0x0087, B:12:0x001b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.L0J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BxF(Object obj) {
        String str;
        Uri uri;
        String str2;
        OtherAttachmentData otherAttachmentData;
        Context context;
        MediaResource mediaResource;
        MediaResource mediaResource2;
        DownloadAttachmentDialogFragment downloadAttachmentDialogFragment = this.A00;
        OtherAttachmentData otherAttachmentData2 = downloadAttachmentDialogFragment.A06;
        if (otherAttachmentData2 == null) {
            throw C18N.A0k();
        }
        String str3 = null;
        if (otherAttachmentData2.A01 != null) {
            Intent intentA0C = AbstractC93734aB.A0C();
            OtherAttachmentData otherAttachmentData3 = downloadAttachmentDialogFragment.A06;
            if (otherAttachmentData3 == null || (mediaResource2 = otherAttachmentData3.A01) == null) {
                uri = null;
                if (otherAttachmentData3 == null) {
                    str2 = null;
                    intentA0C.setDataAndType(uri, str2);
                    otherAttachmentData = downloadAttachmentDialogFragment.A06;
                    if (otherAttachmentData != null && (mediaResource = otherAttachmentData.A01) != null) {
                        str3 = mediaResource.A0y;
                    }
                    if ("text/x-vCard".equalsIgnoreCase(str3)) {
                        intentA0C.addFlags(1);
                    }
                    context = downloadAttachmentDialogFragment.A00;
                    str = "context";
                    if (context != null) {
                        if (GPM.A00(context, intentA0C)) {
                            C06I c06i = downloadAttachmentDialogFragment.A08;
                            if (c06i == null) {
                                str = "secureContextHelper";
                            } else {
                                C10E c10eA02 = c06i.A02();
                                Context context2 = downloadAttachmentDialogFragment.A00;
                                if (context2 != null) {
                                    c10eA02.A0B(context2, intentA0C);
                                    return;
                                }
                            }
                        } else {
                            C125865w9 c125865w9 = downloadAttachmentDialogFragment.A09;
                            if (c125865w9 == null) {
                                str = "errorDialogs";
                            } else {
                                Context context3 = downloadAttachmentDialogFragment.A00;
                                if (context3 != null) {
                                    GD1 gd1 = new GD1(context3.getResources());
                                    Context context4 = downloadAttachmentDialogFragment.A00;
                                    if (context4 != null) {
                                        gd1.A05 = AbstractC22360AkL.A0q(context4);
                                        gd1.A00(2132018757);
                                        GRP.A01(gd1, c125865w9);
                                        return;
                                    }
                                }
                            }
                        }
                    }
                }
            } else {
                uri = mediaResource2.A0D;
            }
            MediaResource mediaResource3 = otherAttachmentData3.A01;
            if (mediaResource3 != null) {
                str2 = mediaResource3.A0y;
            }
            intentA0C.setDataAndType(uri, str2);
            otherAttachmentData = downloadAttachmentDialogFragment.A06;
            if (otherAttachmentData != null) {
                str3 = mediaResource.A0y;
            }
            if ("text/x-vCard".equalsIgnoreCase(str3)) {
            }
            context = downloadAttachmentDialogFragment.A00;
            str = "context";
            if (context != null) {
            }
        } else {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("threadKey", downloadAttachmentDialogFragment.A07);
            bundleA0G.putParcelable("attachment", downloadAttachmentDialogFragment.A06);
            BlueServiceOperationFactory blueServiceOperationFactory = downloadAttachmentDialogFragment.A04;
            if (blueServiceOperationFactory == null) {
                str = "blueServiceOperationFactory";
            } else {
                CallerContext callerContextA0C = AbstractC93744aC.A0C(downloadAttachmentDialogFragment);
                FbUserSession fbUserSession = downloadAttachmentDialogFragment.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContextA0C, blueServiceOperationFactory, AbstractC76793hO.A00(13), 1101714552), true);
                    downloadAttachmentDialogFragment.A03 = c1ezA00;
                    C30632EYr c30632EYr = new C30632EYr(downloadAttachmentDialogFragment, 2);
                    Executor executor = downloadAttachmentDialogFragment.A0B;
                    if (executor != null) {
                        C1E6.A0E(c30632EYr, c1ezA00, executor);
                        return;
                    }
                    str = "uiExecutor";
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
