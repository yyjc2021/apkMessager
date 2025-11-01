package p000X;

import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.wellbeing.ondevicenudity.odml.inferencing.MessengerNudityProtectionODMLInferencing;
import java.io.File;

/* renamed from: X.Dcu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28566Dcu implements Runnable {
    public static final String __redex_internal_original_name = "OnDeviceNudityInferencingLocalFileWorker";
    public FbUserSession A00;
    public String A01;
    public String A02;

    @Override // java.lang.Runnable
    public void run() {
        String path;
        try {
            Uri uri = Uri.parse(this.A01);
            if (uri == null || (path = uri.getPath()) == null) {
                return;
            }
            File fileA0G = AnonymousClass001.A0G(path);
            if (fileA0G.exists()) {
                byte[] bArrA03 = C0KJ.A03(fileA0G);
                if (bArrA03.length != 0) {
                    AbstractC102924rJ.A00(C0AR.A00, new C22471AmB(new MessengerNudityProtectionODMLInferencing(this.A00), bArrA03, this, null, 16));
                }
            }
        } catch (Exception e) {
            C18960nH.A0H(RunnableC28567Dcv.__redex_internal_original_name, "Error running on device nudity inference", e);
        }
    }
}
