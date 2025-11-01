package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.attachments.VideoAttachmentData;
import com.facebook.messaging.media.download.params.DownloadPhotosParams;
import com.facebook.messaging.media.download.params.PhotoToDownload;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.messaging.media.download.params.SaveMultipleMediaParams;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.runtimepermissions.RequestPermissionsConfig;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cA */
/* loaded from: classes4.dex */
public final class C137366cA implements CallerContextable {
    public static final RequestPermissionsConfig A05;
    public static final String __redex_internal_original_name = "MediaDownloadManager";
    public Toast A00;
    public final C273418w A01 = C273318u.A00(65947);
    public final C273418w A02 = C273518x.A00(16414);
    public final C273418w A04 = C273518x.A00(16421);
    public final C273418w A03 = C273518x.A00(16397);

    static {
        C6F3 c6f3 = new C6F3();
        c6f3.A00 = 1;
        c6f3.A05 = true;
        A05 = new RequestPermissionsConfig(c6f3);
    }

    public static final PhotoToDownload A00(MediaMessageItem mediaMessageItem) {
        MediaResource mediaResourceAyd = mediaMessageItem.Ayd();
        return new PhotoToDownload(mediaResourceAyd.A0K, Boolean.valueOf(mediaMessageItem.BV8()), mediaResourceAyd.A02(), mediaResourceAyd.A0p);
    }

    public static final SettableFuture A01(Context context, FbUserSession fbUserSession, CallerContext callerContext, C137366cA c137366cA, SaveMediaParams saveMediaParams, InterfaceC165107nL interfaceC165107nL) {
        SettableFuture settableFutureA0f = C18N.A0f();
        interfaceC165107nL.AHe(A05, new C197719Uj(context, fbUserSession, callerContext, c137366cA, saveMediaParams, settableFutureA0f), AbstractC105624xc.A00);
        return settableFutureA0f;
    }

    public static final void A02(Uri uri, FbUserSession fbUserSession, CallerContext callerContext) {
        String scheme;
        C24750yX.A0G(fbUserSession, 0);
        if (uri == null || uri.getPath() == null || (scheme = uri.getScheme()) == null || !scheme.equalsIgnoreCase("file") || !C18N.A1X(C1CO.A08(), 36311139584445210L)) {
            return;
        }
        C18960nH.A0N(__redex_internal_original_name, "FileLocationScope MUST be non-null if uri scheme is file: . Caller: %s", callerContext.toString());
        throw AnonymousClass002.A05(callerContext, "FileLocationScope MUST be non-null if uri scheme is file: . Caller: ", AnonymousClass001.A0k());
    }

    public final C2AC A03(Context context, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL, ListenableFuture listenableFuture, String str, boolean z) {
        AbstractC93764aE.A0k(2, callerContext, context, interfaceC165107nL);
        return C2AA.A00(new C35924H7o(new HKF(context, fbUserSession, callerContext, this, interfaceC165107nL, str, z), 0), listenableFuture, C273418w.A0E(this.A02));
    }

    public final C2AH A04(Uri uri, FbUserSession fbUserSession, CallerContext callerContext, String str) {
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0H(uri, 1, callerContext);
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("videoUri", uri);
        bundleA0G.putString("destinationFilename", str);
        return C2AA.A01(new C187318rZ((Function1) C160607fm.A00, 10), C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, callerContext, (BlueServiceOperationFactory) C273418w.A0D(this.A01), C18M.A00(470), 396594232), true));
    }

    @Deprecated(message = "If an external party has access to full or last part of the Uri, this API can be\n        used to copy or download sensitive files from inside App directory. Therefore use\n        [savePhotoToGallery] and provide a FileLocationScope to restrict download directory")
    public final SettableFuture A05(Context context, Uri uri, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL) {
        C24750yX.A0G(fbUserSession, 0);
        C18Q.A0J(1, callerContext, context, interfaceC165107nL, uri);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        return A01(context, fbUserSession, callerContext, this, new SaveMediaParams(uri, num, null, null, false, false), interfaceC165107nL);
    }

    @NeverInline
    public final SettableFuture A06(Context context, Uri uri, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL) {
        C24750yX.A0G(context, 2);
        Integer num = C0RG.A01;
        C24750yX.A0G(num, 0);
        return A01(context, fbUserSession, callerContext, this, new SaveMediaParams(uri, num, null, null, false, false), interfaceC165107nL);
    }

    @NeverInline
    public final SettableFuture A07(Context context, Uri uri, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL) {
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        A02(uri, fbUserSessionA08, callerContext);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        return A01(context, fbUserSessionA08, callerContext, this, new SaveMediaParams(uri, num, null, null, false, false), interfaceC165107nL);
    }

    public final SettableFuture A08(Context context, Uri uri, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL) {
        C24750yX.A0G(context, 1);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        A02(uri, fbUserSessionA08, callerContext);
        Integer num = C0RG.A00;
        C24750yX.A0G(num, 0);
        return A01(context, fbUserSessionA08, callerContext, this, new SaveMediaParams(uri, num, null, null, true, false), interfaceC165107nL);
    }

    public final SettableFuture A09(Context context, FbUserSession fbUserSession, ViewerContext viewerContext, CallerContext callerContext, PhotoToDownload photoToDownload, InterfaceC165107nL interfaceC165107nL) {
        C18O.A1M(fbUserSession, 0, interfaceC165107nL);
        DownloadPhotosParams downloadPhotosParams = new DownloadPhotosParams(ImmutableList.m411of((Object) photoToDownload), C0RG.A00, false, false);
        SettableFuture settableFutureA0f = C18N.A0f();
        interfaceC165107nL.AHe(A05, new C197729Uk(context, fbUserSession, viewerContext, callerContext, this, downloadPhotosParams, settableFutureA0f), AbstractC105624xc.A00);
        return settableFutureA0f;
    }

    public final SettableFuture A0A(Context context, FbUserSession fbUserSession, CallerContext callerContext, InterfaceC165107nL interfaceC165107nL, List list, boolean z) {
        C18Q.A0J(0, fbUserSession, context, interfaceC165107nL, list);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Uri uri = (Uri) it.next();
            A02(uri, fbUserSession, callerContext);
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            arrayListA0t.add(new SaveMediaParams(uri, num, null, null, z, false));
        }
        Integer num2 = C0RG.A00;
        C24750yX.A0G(num2, 1);
        Bundle bundleA0G = C18N.A0G();
        SaveMultipleMediaParams saveMultipleMediaParams = new SaveMultipleMediaParams();
        saveMultipleMediaParams.A01 = arrayListA0t;
        saveMultipleMediaParams.A00 = num2;
        saveMultipleMediaParams.A02 = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("saveMultipleMediaParams", saveMultipleMediaParams);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        Integer numValueOf = Integer.valueOf(arrayListA0t.size());
        String strA00 = C18M.A00(112);
        SettableFuture settableFutureA0f = C18N.A0f();
        interfaceC165107nL.AHe(A05, new C9Um(context, bundleA0G, fbUserSessionA08, callerContext, this, settableFutureA0f, num2, numValueOf, strA00, z), AbstractC105624xc.A00);
        return settableFutureA0f;
    }

    public final SettableFuture A0B(Context context, CallerContext callerContext, VideoAttachmentData videoAttachmentData, InterfaceC165107nL interfaceC165107nL, boolean z) {
        C24750yX.A0J(context, interfaceC165107nL);
        SettableFuture settableFutureA0f = C18N.A0f();
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        interfaceC165107nL.AHe(A05, new C197739Ul(context, fbUserSessionA08, callerContext, videoAttachmentData, this, settableFutureA0f, z), AbstractC105624xc.A00);
        return settableFutureA0f;
    }

    public final void A0C(Context context, ListenableFuture listenableFuture, String str) {
        C24750yX.A0G(context, 0);
        C273418w.A0J(this.A04, new AOH(str, context, 2), listenableFuture);
    }
}
