package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import java.util.concurrent.Executor;

/* renamed from: X.CuD */
/* loaded from: classes6.dex */
public final class C27390CuD {
    public final void A00(Context context, FbUserSession fbUserSession, MediaResource mediaResource, long j, boolean z) {
        C24750yX.A0G(fbUserSession, 1);
        HRG hrg = (HRG) C1C7.A05(fbUserSession, 132652);
        Executor executorA10 = AbstractC22358AkJ.A10();
        C34820Gfu c34820GfuA01 = ((GDQ) AbstractC272018e.A07(context, 82473)).A01(context, 2132020495);
        if (z) {
            c34820GfuA01.ABM();
        }
        C5VS c5vs = new C5VS();
        c5vs.A03(mediaResource.A0G);
        c5vs.A07(C5VO.A08);
        c5vs.A05(C5VV.A03);
        c5vs.A0Z = new MediaResourceSendSource(C5VY.A0j, C5VZ.A07);
        C1E6.A0E(new C49931O4q(1, j, c34820GfuA01, context, this, fbUserSession), hrg.DCs(AbstractC93734aB.A0p(c5vs), false), executorA10);
    }
}
