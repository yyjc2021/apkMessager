package p000X;

import android.content.Context;
import android.content.res.Resources;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.DfZ, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28712DfZ implements Runnable {
    public static final String __redex_internal_original_name = "RequestToJoinDialogUtils$fetchMemberRequestCount$1$onResult$1";
    public final /* synthetic */ CxN A00;
    public final /* synthetic */ boolean A01;

    public RunnableC28712DfZ(CxN cxN, boolean z) {
        this.A00 = cxN;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        CxN cxN = this.A00;
        LiveData liveDataA00 = ((C30392ELa) AbstractC29061Hl.A04(cxN.A01, cxN.A03, 100309)).A00(cxN.A00);
        boolean z = this.A01;
        Community community = (Community) liveDataA00.getValue();
        int i = community != null ? community.A0B : 0;
        DAX daxA0b = AbstractC22358AkJ.A0b(cxN.A07);
        FbUserSession fbUserSession = cxN.A03;
        String strValueOf = String.valueOf(cxN.A00);
        String str3 = cxN.A09;
        C22724AqU c22724AqUA01 = DAX.A01(daxA0b, fbUserSession);
        if (z) {
            str = "approve_all_button";
            str2 = "approve_all_initiated";
        } else {
            str = "decline_all_button";
            str2 = "decline_all_initiated";
        }
        c22724AqUA01.A03(new CommunityMessagingLoggerModel(null, null, strValueOf, str3, null, null, str, "manage_members_requests_menu", str2, "member_requests", null, null));
        C273418w.A0G(cxN.A04);
        Context context = cxN.A01;
        MigColorScheme migColorScheme = cxN.A08;
        C24750yX.A0I(context, migColorScheme);
        C23061AwO c23061AwO = new C23061AwO(context, migColorScheme);
        Resources resources = context.getResources();
        int i2 = R.plurals._name_removed__res_0x7f120031;
        if (z) {
            i2 = R.plurals._name_removed__res_0x7f120011;
        }
        c23061AwO.A0P(AbstractC22360AkL.A0r(resources, i, i2));
        AbstractC22354AkF.A11(context, c23061AwO, z ? 2132025092 : 2132025093);
        c23061AwO.A0D(new DBU(2, cxN, z), z ? 2132018701 : 2132021469);
        c23061AwO.A0B(DialogInterfaceOnClickListenerC27886DCa.A00, 2132020705);
        AbstractC22355AkG.A17(c23061AwO);
    }
}
