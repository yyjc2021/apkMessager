package p000X;

import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.viewer.MontageViewerActivity;

/* loaded from: classes7.dex */
public final class F1X extends AbstractC30342EIz {
    public boolean A00 = false;
    public final /* synthetic */ Intent A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ MontageViewerActivity A03;

    public F1X(Intent intent, FbUserSession fbUserSession, MontageViewerActivity montageViewerActivity) {
        this.A03 = montageViewerActivity;
        this.A01 = intent;
        this.A02 = fbUserSession;
    }
}
