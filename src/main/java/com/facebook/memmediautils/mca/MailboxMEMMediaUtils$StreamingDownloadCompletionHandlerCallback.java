package com.facebook.memmediautils.mca;

import android.net.Uri;
import com.facebook.msys.mcf.MsysError;
import p000X.AnonymousClass001;
import p000X.C143006mP;
import p000X.C18960nH;
import p000X.C18P;
import p000X.P1m;
import p000X.RTN;
import p000X.RTO;

/* loaded from: classes10.dex */
public abstract class MailboxMEMMediaUtils$StreamingDownloadCompletionHandlerCallback {
    private void callbackJNI(String str, Uri uri, MsysError msysError, int i) {
        P1m p1m = (P1m) this;
        if ((msysError != null && msysError.getCode() != 28) || str == null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("streaming download media error: ");
            sbA0k.append(msysError);
            C18960nH.A0E("[MP] ArmadilloMediaDownloader", C18P.A0n(", downloadIdentifier: ", str, sbA0k));
            p1m.A05.execute(new RTO(p1m.A03, msysError, i));
            return;
        }
        if (msysError != null) {
            msysError.getCode();
        }
        p1m.A05.execute(new RTN(uri, p1m.A03, str));
        C143006mP.A02(p1m.A00, p1m.A02, p1m.A01, p1m.A04);
    }
}
