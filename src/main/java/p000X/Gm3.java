package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.meetingplan.deeplink.RemoveMeetingPlanActivity;

/* loaded from: classes7.dex */
public final class Gm3 implements HP9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ RemoveMeetingPlanActivity A02;

    public Gm3(Context context, FbUserSession fbUserSession, RemoveMeetingPlanActivity removeMeetingPlanActivity) {
        this.A02 = removeMeetingPlanActivity;
        this.A01 = fbUserSession;
        this.A00 = context;
    }

    @Override // p000X.HP9
    public void C4R() {
        RemoveMeetingPlanActivity removeMeetingPlanActivity = this.A02;
        C93784aG c93784aGA0U = ECH.A0U();
        Context context = this.A00;
        C23061AwO c23061AwOA04 = c93784aGA0U.A04(context);
        AbstractC22354AkF.A12(context, c23061AwOA04, 2132025459);
        AbstractC22354AkF.A11(context, c23061AwOA04, 2132025458);
        c23061AwOA04.A0G(removeMeetingPlanActivity.A01, context.getString(2132025457));
        c23061AwOA04.A0K(false);
        AbstractC22355AkG.A17(c23061AwOA04);
    }

    @Override // p000X.HP9
    public void onSuccess() {
        this.A02.onBackPressed();
    }
}
