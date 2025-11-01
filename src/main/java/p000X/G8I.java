package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.omnipicker.OmnipickerActivity;
import com.google.common.base.Preconditions;
import java.util.List;

/* loaded from: classes7.dex */
public final class G8I {
    public final /* synthetic */ OmnipickerActivity A00;

    public G8I(OmnipickerActivity omnipickerActivity) {
        this.A00 = omnipickerActivity;
    }

    public void A00(Context context, C0X0 c0x0, List list, boolean z) {
        ThreadKey threadKey;
        OmnipickerActivity omnipickerActivity = this.A00;
        if (omnipickerActivity.A07 == null || (threadKey = omnipickerActivity.A05) == null) {
            C18960nH.A0F("M3MainActivityDelegate", "RTC button clicked from outside of a thread view");
            return;
        }
        String strA00 = AbstractC165597oP.A00(z ? 490 : 489);
        if (!ThreadKey.A0q(threadKey)) {
            C34209GCn c34209GCn = (C34209GCn) ECG.A0t(omnipickerActivity.A04);
            FbUserSession fbUserSession = omnipickerActivity.A00;
            Preconditions.checkNotNull(fbUserSession);
            c34209GCn.A00(context, c0x0, fbUserSession, threadKey, omnipickerActivity.A0A, strA00, list, z);
            return;
        }
        C9UY c9uy = new C9UY(threadKey, null, C18O.A0e(), strA00, null, C92K.A00(strA00), null, threadKey.A02, z, true, false, false);
        AnonymousClass463 anonymousClass463 = (AnonymousClass463) ECG.A0t(omnipickerActivity.A03);
        FbUserSession fbUserSession2 = omnipickerActivity.A00;
        Preconditions.checkNotNull(fbUserSession2);
        anonymousClass463.A0F(context, fbUserSession2, c9uy);
    }
}
