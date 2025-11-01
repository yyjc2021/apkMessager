package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.plugins.faq.mesettings.BusinessInboxFAQSetting;

/* renamed from: X.Gui, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35581Gui implements UBW {
    public final /* synthetic */ GE2 A00;
    public final /* synthetic */ BusinessInboxFAQSetting A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;

    public C35581Gui(GE2 ge2, BusinessInboxFAQSetting businessInboxFAQSetting, String str, boolean z, boolean z2) {
        this.A00 = ge2;
        this.A03 = z;
        this.A04 = z2;
        this.A01 = businessInboxFAQSetting;
        this.A02 = str;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        GE2 ge2 = this.A00;
        boolean z = this.A03;
        boolean z2 = this.A04;
        FbUserSession fbUserSession = ge2.A00;
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), C18M.A00(1647));
        if (c62112rgA0A.isSampled()) {
            C62112rg.A06(c62112rgA0A, "business_inbox_faq");
            C30530ERj c30530ERj = new C30530ERj();
            c30530ERj.A03("is_faq_turned_on", Boolean.valueOf(z));
            ECH.A1F(c30530ERj, z2);
            C62112rg.A03(c30530ERj, c62112rgA0A, fbUserSession);
        }
        BusinessInboxFAQSetting businessInboxFAQSetting = this.A01;
        String str = this.A02;
        C273418w.A0G(businessInboxFAQSetting.A02);
        C24750yX.A0G(businessInboxFAQSetting.A01, 0);
        if (C18P.A1O()) {
            if (!C18N.A1V(C1DO.A07, C1CO.A08(), 36318711606425668L) || str == null) {
                return;
            }
            C28051Cd c28051CdA00 = C23A.A00((String) C273418w.A0D(businessInboxFAQSetting.A04), str);
            C24750yX.A0C(c28051CdA00);
            AbstractC22359AkK.A1Q(C273418w.A0A(businessInboxFAQSetting.A03), c28051CdA00);
            businessInboxFAQSetting.A05.DJE();
        }
    }
}
