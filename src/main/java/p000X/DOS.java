package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.msys.thread.fragment.MsysThreadViewActivity;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import java.lang.ref.WeakReference;

/* loaded from: classes6.dex */
public final class DOS implements InterfaceC44281Ku2 {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ DYa A01;
    public final /* synthetic */ WeakReference A02;

    public DOS(FbUserSession fbUserSession, DYa dYa, WeakReference weakReference) {
        this.A02 = weakReference;
        this.A01 = dYa;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC44281Ku2
    public final void CfP(MontageComposerFragmentParams montageComposerFragmentParams) {
        Context context = (Context) this.A02.get();
        if (context != null) {
            DYa dYa = this.A01;
            FbUserSession fbUserSession = this.A00;
            ThreadKey threadKey = dYa.A01;
            C24750yX.A0G(fbUserSession, 0);
            GJS gjs = MsysThreadViewActivity.A00;
            Parcelable.Creator creator = HeterogeneousMap.CREATOR;
            Intent intentA01 = gjs.A01(context, fbUserSession, threadKey, C35811gf.A02());
            intentA01.putExtra(AbstractC76793hO.A00(155), true);
            AbstractC10200Or.A09(context, intentA01);
        }
    }
}
