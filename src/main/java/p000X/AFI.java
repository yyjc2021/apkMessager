package p000X;

import android.net.Uri;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.messaging.media.download.params.SaveMediaParams;
import com.facebook.msys.mci.DeviceBackup;
import com.google.common.util.concurrent.SettableFuture;

/* loaded from: classes5.dex */
public final class AFI implements DeviceBackup {
    public static final CallerContext A02 = CallerContext.A0B("ArmadilloMediaDeviceBackup");
    public final C137366cA A00 = (C137366cA) C272118f.A01(66230);
    public final L77 A01 = (L77) C272118f.A01(65777);

    @Override // com.facebook.msys.mci.DeviceBackup
    public boolean backupFile(String str, String str2) {
        String str3;
        Uri uriA04;
        boolean zA0Q = C24750yX.A0Q(0, str, str2);
        if (str.length() == 0) {
            str3 = "File URL cannot be empty.";
        } else {
            try {
                uriA04 = C0C4.A04(str);
            } catch (SecurityException | UnsupportedOperationException unused) {
            }
            if (uriA04 == null) {
                str3 = "File URL is not valid.";
            } else if (str2.length() == 0) {
                str3 = "MIME type cannot be empty.";
            } else {
                if (this.A01.A09(AbstractC105624xc.A00)) {
                    boolean zA0d = AbstractC18140lj.A0d(str2, "video", zA0Q);
                    if (zA0d || AbstractC18140lj.A0d(str2, "image", zA0Q)) {
                        C137366cA c137366cA = this.A00;
                        FbUserSession fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A02();
                        CallerContext callerContext = A02;
                        C24750yX.A0G(fbUserSessionA02, 0);
                        C24750yX.A0G(callerContext, zA0Q ? 1 : 0);
                        Integer num = C0RG.A00;
                        C24750yX.A0G(num, 0);
                        SaveMediaParams saveMediaParams = new SaveMediaParams(uriA04, num, null, null, zA0Q, zA0d);
                        SettableFuture settableFutureA0f = C18N.A0f();
                        Bundle bundleA0G = C18N.A0G();
                        bundleA0G.putParcelable("savePhotoParams", saveMediaParams);
                        ViewerContext viewerContext = (ViewerContext) bundleA0G.getParcelable(C18M.A00(106));
                        if (viewerContext != null) {
                            fbUserSessionA02 = ((C19p) C272118f.A01(66011)).A06(viewerContext);
                        }
                        C187318rZ.A00(settableFutureA0f, C1ER.A00(C1EO.A00(bundleA0G, fbUserSessionA02, callerContext, (BlueServiceOperationFactory) C273418w.A0D(c137366cA.A01), C18M.A00(112), -2016317734), zA0Q), C21787AaO.A00);
                        if (!settableFutureA0f.isCancelled()) {
                            return zA0Q;
                        }
                    }
                    return false;
                }
                str3 = "Could not save file. No storage permission granted.";
            }
        }
        C18960nH.A0G("ArmadilloMediaDeviceBackup", str3);
        return false;
    }
}
