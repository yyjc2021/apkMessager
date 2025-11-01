package p000X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import androidx.core.view.inputmethod.InputContentInfoCompat;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.filesharing.plugins.entrypoint.FileShareComposerEntrypointImplementation;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.DownloadVideoParams;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.media.download.params.response.DownloadedMedia;
import com.facebook.rtc.activities.CallPermissionsActivity;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AGb */
/* loaded from: classes5.dex */
public abstract class AbstractC21295AGb implements InterfaceC44533KyF {
    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsCheckCanceled() {
        if (this instanceof C9Ue) {
            ((C9Ue) this).A00();
            return;
        }
        if (!(this instanceof C9Uh)) {
            if (this instanceof C8CU) {
                C8CU c8cu = (C8CU) this;
                c8cu.A02.set(C8FE.A02);
                C273418w.A0G(c8cu.A01.A1E);
                return;
            }
            return;
        }
        C9Uh c9Uh = (C9Uh) this;
        if (c9Uh.f700$t == 0) {
            C8oM.A04((C8BY) c9Uh.A01).ATA("accept_call_without_video_permission_canceled");
            return;
        }
        Function1 function1 = (Function1) c9Uh.A00;
        Boolean boolA0g = C18N.A0g();
        function1.invoke(boolA0g);
        ((InterfaceC09350Kg) c9Uh.A01).resumeWith(boolA0g);
    }

    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsGranted() {
        FbUserSession fbUserSessionA06;
        if (this instanceof C8CU) {
            C8CU c8cu = (C8CU) this;
            C8BY.A0P(c8cu.A01, c8cu.A02, c8cu.A03, c8cu.A04, c8cu.A05);
            return;
        }
        if (this instanceof C9Uh) {
            C9Uh c9Uh = (C9Uh) this;
            if (c9Uh.f700$t == 0) {
                ((C8BY) c9Uh.A01).A0b();
                return;
            }
            Function1 function1 = (Function1) c9Uh.A00;
            Boolean boolA0K = AnonymousClass001.A0K();
            function1.invoke(boolA0K);
            ((InterfaceC09350Kg) c9Uh.A01).resumeWith(boolA0K);
            return;
        }
        if (this instanceof C197709Ug) {
            FileShareComposerEntrypointImplementation.A00(((C197709Ug) this).A00);
            return;
        }
        if (this instanceof C197739Ul) {
            C197739Ul c197739Ul = (C197739Ul) this;
            SettableFuture settableFuture = c197739Ul.A05;
            C137366cA c137366cA = c197739Ul.A04;
            FbUserSession fbUserSession = c197739Ul.A01;
            VideoAttachmentData videoAttachmentData = c197739Ul.A03;
            Integer num = C0RG.A00;
            DownloadVideoParams downloadVideoParams = new DownloadVideoParams();
            downloadVideoParams.A00 = videoAttachmentData;
            downloadVideoParams.A01 = num;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            CallerContext callerContext = c197739Ul.A02;
            RequestPermissionsConfig requestPermissionsConfig = C137366cA.A05;
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("video_download_params", downloadVideoParams);
            C187318rZ.A00(settableFuture, C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, (BlueServiceOperationFactory) C273418w.A0D(c137366cA.A01), "video_download", -1950478717), true), C21786AaN.A00);
            if (c197739Ul.A06) {
                c137366cA.A0C(c197739Ul.A00, settableFuture, null);
                return;
            }
            return;
        }
        if (this instanceof C9Um) {
            C9Um c9Um = (C9Um) this;
            final FbUserSession fbUserSession2 = c9Um.A02;
            final C137366cA c137366cA2 = c9Um.A04;
            RequestPermissionsConfig requestPermissionsConfig2 = C137366cA.A05;
            C1ER c1erA00 = C1EO.A00(c9Um.A01, fbUserSession2, c9Um.A03, (BlueServiceOperationFactory) C273418w.A0D(c137366cA2.A01), c9Um.A08, 763777061);
            C24750yX.A0C(c1erA00);
            final Integer num2 = c9Um.A06;
            final boolean z = c9Um.A09;
            final Integer num3 = c9Um.A07;
            final Context context = c9Um.A00;
            c1erA00.A03 = new C3CM() { // from class: X.9Cq
                @Override // p000X.C3CM
                public void A00(OperationResult operationResult) {
                    Integer num4;
                    C24750yX.A0G(operationResult, 0);
                    Integer num5 = num2;
                    Integer num6 = C0RG.A01;
                    if (num5 == num6 || z || (num4 = num3) == null) {
                        return;
                    }
                    C137366cA c137366cA3 = c137366cA2;
                    Context context2 = context;
                    RequestPermissionsConfig requestPermissionsConfig3 = C137366cA.A05;
                    Iterator itA0z = C18N.A0z(operationResult.A0D());
                    int i = 0;
                    while (itA0z.hasNext()) {
                        Integer num7 = ((DownloadedMedia) itA0z.next()).A01;
                        if (num7 == C0RG.A00 || num7 == num6) {
                            i++;
                        }
                    }
                    String strA0s = AbstractC165617oR.A0s(context2, Integer.valueOf(i), num4, 2132026174);
                    C24750yX.A0C(strA0s);
                    Toast toast = c137366cA3.A00;
                    if (toast != null) {
                        toast.cancel();
                    }
                    Toast toastMakeText = Toast.makeText(context2, strA0s, 0);
                    c137366cA3.A00 = toastMakeText;
                    if (toastMakeText != null) {
                        toastMakeText.show();
                    }
                }
            };
            SettableFuture settableFuture2 = c9Um.A05;
            C187318rZ.A00(settableFuture2, C1ER.A00(c1erA00, true), C21785AaM.A00);
            if (num2 == C0RG.A01 || z) {
                return;
            }
            C273418w.A0J(c137366cA2.A04, new C191138zB(context, 4), settableFuture2);
            return;
        }
        if (this instanceof C197719Uj) {
            C197719Uj c197719Uj = (C197719Uj) this;
            C137366cA c137366cA3 = c197719Uj.A03;
            FbUserSession fbUserSessionA062 = c197719Uj.A01;
            SettableFuture settableFuture3 = c197719Uj.A05;
            C24750yX.A0F(settableFuture3);
            CallerContext callerContext2 = c197719Uj.A02;
            Context context2 = c197719Uj.A00;
            SaveMediaParams saveMediaParams = c197719Uj.A04;
            RequestPermissionsConfig requestPermissionsConfig3 = C137366cA.A05;
            Bundle bundleA0G2 = C18N.A0G();
            bundleA0G2.putParcelable("savePhotoParams", saveMediaParams);
            ViewerContext viewerContext = (ViewerContext) bundleA0G2.getParcelable(C18M.A00(106));
            if (viewerContext != null) {
                fbUserSessionA062 = AbstractC165627oS.A0L().A06(viewerContext);
            }
            C187318rZ.A00(settableFuture3, C1ER.A00(C1EO.A00(bundleA0G2, fbUserSessionA062, callerContext2, (BlueServiceOperationFactory) C273418w.A0D(c137366cA3.A01), C18M.A00(112), -1283066177), true), C21788AaP.A00);
            if (C0RG.A01 == saveMediaParams.A02 || saveMediaParams.A05) {
                return;
            }
            boolean z2 = saveMediaParams.A06;
            String str = saveMediaParams.A04;
            if (z2) {
                c137366cA3.A0C(context2, settableFuture3, str);
                return;
            } else {
                C273418w.A0J(c137366cA3.A04, new AOI(str, context2, 2), settableFuture3);
                return;
            }
        }
        if (this instanceof C197729Uk) {
            C197729Uk c197729Uk = (C197729Uk) this;
            Bundle bundleA0G3 = C18N.A0G();
            DownloadPhotosParams downloadPhotosParams = c197729Uk.A05;
            bundleA0G3.putParcelable("downloadPhotosParams", downloadPhotosParams);
            ViewerContext viewerContext2 = c197729Uk.A02;
            if (viewerContext2 != null) {
                bundleA0G3.putParcelable(C18M.A00(106), viewerContext2);
                fbUserSessionA06 = AbstractC165627oS.A0L().A06(viewerContext2);
            } else {
                fbUserSessionA06 = c197729Uk.A01;
            }
            SettableFuture settableFuture4 = c197729Uk.A06;
            C137366cA c137366cA4 = c197729Uk.A04;
            RequestPermissionsConfig requestPermissionsConfig4 = C137366cA.A05;
            C187318rZ.A00(settableFuture4, C1ER.A00(C1EO.A00(bundleA0G3, fbUserSessionA06, c197729Uk.A03, (BlueServiceOperationFactory) C273418w.A0D(c137366cA4.A01), C18M.A00(230), -1603893907), true), C21784AaL.A00);
            if (downloadPhotosParams.A01 == C0RG.A01 || downloadPhotosParams.A02) {
                return;
            }
            C273418w.A0J(c137366cA4.A04, new AOI(null, c197729Uk.A00, 2), settableFuture4);
            return;
        }
        if (this instanceof C9Ui) {
            C9Ui c9Ui = (C9Ui) this;
            C0TW c0tw = C0TW.$redex_init_class;
            int i = c9Ui.A00;
            if ((i & 1) != 0) {
                try {
                    c9Ui.A01.requestPermission();
                } catch (Exception e) {
                    C18960nH.A0K(C137356c9.__redex_internal_original_name, "Error with requestPermission, commit content uri %s", e, c9Ui.A01.getContentUri());
                    c9Ui.A05.setException(e);
                    return;
                }
            }
            C137356c9 c137356c9 = c9Ui.A03;
            C137366cA c137366cA5 = c137356c9.A02;
            FbUserSession fbUserSession3 = c9Ui.A02;
            CallerContext callerContextA08 = CallerContext.A08(C137356c9.class, AbstractC93724aA.A00(950));
            Context context3 = c137356c9.A00;
            InterfaceC165107nL interfaceC165107nL = c9Ui.A04;
            InputContentInfoCompat inputContentInfoCompat = c9Ui.A01;
            Uri contentUri = inputContentInfoCompat.getContentUri();
            C24750yX.A0C(contentUri);
            SettableFuture settableFutureA06 = c137366cA5.A06(context3, contentUri, fbUserSession3, callerContextA08, interfaceC165107nL);
            SettableFuture settableFuture5 = c9Ui.A05;
            C24750yX.A0F(settableFuture5);
            C5VN c5vn = c137356c9.A03;
            AnonymousClass469 anonymousClass469 = (AnonymousClass469) C273418w.A0D(c137356c9.A01);
            C24750yX.A0G(settableFuture5, 4);
            AbstractC93754aD.A1M(c5vn, anonymousClass469);
            AOF aof = new AOF();
            aof.A02 = fbUserSession3;
            aof.A00 = i;
            aof.A01 = inputContentInfoCompat;
            aof.A05 = settableFuture5;
            aof.A03 = c5vn;
            aof.A04 = anonymousClass469;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C1E6.A0D(aof, settableFutureA06);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.InterfaceC44533KyF
    public void onPermissionsNotGranted(String[] strArr, String[] strArr2) {
        if (this instanceof C9Ue) {
            ((C9Ue) this).A00();
            return;
        }
        if (this instanceof C9Uh) {
            C9Uh c9Uh = (C9Uh) this;
            if (c9Uh.f700$t != 0) {
                Function1 function1 = (Function1) c9Uh.A00;
                Boolean boolA0g = C18N.A0g();
                function1.invoke(boolA0g);
                ((InterfaceC09350Kg) c9Uh.A01).resumeWith(boolA0g);
                return;
            }
            int iA0U = C24750yX.A0U(strArr, strArr2);
            C8BP c8bp = CallPermissionsActivity.A09;
            C8BY c8by = (C8BY) c9Uh.A01;
            if (c9Uh.A00 == null || C8BP.A00(c8bp, strArr2, strArr, iA0U)) {
                C8oM.A04(c8by).ATA("accept_call_without_video_permission_not_granted");
                return;
            } else {
                C78343kV.A03.A05("CallPermissionsActivity", "onPermissionsDenied.  Starting call, with optional permissions denied", new Object[iA0U]);
                c8by.A0b();
                return;
            }
        }
        if (this instanceof C8CU) {
            C8CU c8cu = (C8CU) this;
            boolean zA0Q = C24750yX.A0Q(0, strArr, strArr2);
            C8BP c8bp2 = CallPermissionsActivity.A09;
            C8BY c8by2 = c8cu.A01;
            Activity activity = c8cu.A00;
            SettableFuture settableFuture = c8cu.A02;
            String str = c8cu.A04;
            boolean z = c8cu.A05;
            if (activity != null && !C8BP.A00(c8bp2, strArr2, strArr, zA0Q)) {
                C78343kV.A03.A05("CallPermissionsActivity", "onPermissionsDenied.  Starting call, with optional permissions denied", new Object[0]);
            } else if ((strArr.length != zA0Q || !C24750yX.areEqual(strArr[0], "android.permission.CAMERA")) && (strArr2.length != zA0Q || !C24750yX.areEqual(strArr2[0], "android.permission.CAMERA"))) {
                settableFuture.set(C8FE.A02);
                C273418w.A0G(c8by2.A1E);
                return;
            }
            C8BY.A0P(c8by2, settableFuture, C0RG.A01, str, z);
        }
    }
}
