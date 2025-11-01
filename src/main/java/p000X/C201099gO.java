package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.call.gen.CallParticipant;
import com.facebook.rsys.callinfo.gen.UserProfile;

/* renamed from: X.9gO */
/* loaded from: classes5.dex */
public final class C201099gO {
    public Context A00;
    public C0SJ A01;
    public C273418w A02;

    public final InterfaceC21973AdW A00(Context context, String str, int i) {
        CallParticipant callParticipantA02;
        UserProfile userProfile;
        C24750yX.A0G(str, 0);
        C0SJ c0sj = this.A01;
        InterfaceC21973AdW c190448xy = (InterfaceC21973AdW) c0sj.get(str);
        if (c190448xy == null || i != ((C176128Kb) ((C190448xy) c190448xy).A0P.getValue()).A0f.A04) {
            C273418w.A0G(this.A02);
            c190448xy = new C190448xy(context, C18N.A0a(str), i, false);
            c0sj.put(str, c190448xy);
        }
        CallModel callModelA01 = AbstractC186988qx.A01(AbstractC165627oS.A0t(AbstractC175878It.A00(context, "ParticipantThumbnailProvider")));
        ((View) c190448xy).setContentDescription((callModelA01 == null || (callParticipantA02 = C8R2.A02(callModelA01, str)) == null || (userProfile = callParticipantA02.userProfile) == null) ? null : userProfile.name);
        return c190448xy;
    }
}
