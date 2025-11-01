package com.facebook.messaging.marketplace.meetingplan.deeplink;

import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.C0M4;
import p000X.C18O;
import p000X.C23061AwO;
import p000X.ECH;
import p000X.GTa;
import p000X.GUS;

/* loaded from: classes7.dex */
public class RemoveMeetingPlanActivity extends FbFragmentActivity {
    public C0M4 A00;
    public final DialogInterface.OnClickListener A01 = GUS.A00(this, 51);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        FbUserSession fbUserSessionA03 = C18O.A0C().A03(this);
        this.A00 = AbstractC22352AkD.A0J(this, 98784);
        String stringExtra = getIntent().getStringExtra("CURRENT_MEETING_PLAN_ID");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        C23061AwO c23061AwOA04 = ECH.A0U().A04(this);
        AbstractC22354AkF.A12(this, c23061AwOA04, 2132025468);
        AbstractC22354AkF.A11(this, c23061AwOA04, 2132025466);
        c23061AwOA04.A0D(new GTa(fbUserSessionA03, this, stringExtra, 3), 2132025467);
        c23061AwOA04.A0B(this.A01, 2132025465);
        c23061AwOA04.A0K(false);
        AbstractC22355AkG.A17(c23061AwOA04);
    }
}
