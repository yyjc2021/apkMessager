package com.facebook.messaging.marketplace.meetingplan;

import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.litho.LithoView;
import java.util.BitSet;
import p000X.AbstractC22352AkD;
import p000X.AbstractC33144Fkh;
import p000X.AbstractC88894Cm;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass066;
import p000X.C0M4;
import p000X.C18O;
import p000X.C24750yX;
import p000X.C31816Etr;
import p000X.C32039Exz;
import p000X.C33802Fvx;
import p000X.C34085G3y;
import p000X.C41681s6;
import p000X.ECF;
import p000X.FLM;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public class MeetingPlanActivity extends FbFragmentActivity {
    public FbUserSession A00;
    public C34085G3y A01;
    public final C0M4 A02 = AbstractC22352AkD.A0J(this, 66203);

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        super.A31(bundle);
        this.A00 = C18O.A0C().A03(this);
        String stringExtra = getIntent().getStringExtra("OTHER_PERSON_ID");
        String stringExtra2 = getIntent().getStringExtra("OTHER_PERSON_NAME");
        String stringExtra3 = getIntent().getStringExtra("THREAD_ID");
        AnonymousClass066.A00(stringExtra);
        AnonymousClass066.A00(stringExtra3);
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(this);
        C32039Exz c32039Exz = new C32039Exz();
        C31816Etr c31816Etr = new C31816Etr(c32039Exz, c41681s6A0L, 0, 0);
        c31816Etr.A03 = new String[]{"colorScheme", "fbUserSession", "initialMeetingPlan", "isExistingMeetingPlan", "navigationHandler", "otherPersonId", "otherPersonName", "threadId"};
        BitSet bitSetA1D = AbstractC93734aB.A1D(8);
        c31816Etr.A02 = bitSetA1D;
        c31816Etr.A01 = c32039Exz;
        c31816Etr.A00 = c41681s6A0L;
        bitSetA1D.clear();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c32039Exz.A00 = this.A00;
        bitSetA1D.set(1);
        c32039Exz.A01 = new C33802Fvx(this);
        bitSetA1D.set(4);
        c32039Exz.A02 = this.A01;
        bitSetA1D.set(2);
        boolean z = !(!(!C24750yX.areEqual(r12.A03, "-1")));
        C32039Exz c32039Exz2 = c31816Etr.A01;
        c32039Exz2.A07 = z;
        BitSet bitSet = c31816Etr.A02;
        bitSet.set(3);
        c32039Exz2.A04 = stringExtra;
        bitSet.set(5);
        c32039Exz2.A05 = stringExtra2;
        bitSet.set(6);
        c32039Exz2.A06 = stringExtra3;
        bitSet.set(7);
        c31816Etr.A01.A03 = ECF.A0v(this.A02);
        BitSet bitSet2 = c31816Etr.A02;
        bitSet2.set(0);
        AbstractC88894Cm.A05(bitSet2, c31816Etr.A03, 8);
        c31816Etr.A0D();
        setContentView(LithoView.A03(c31816Etr.A01, c41681s6A0L));
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("CURRENT_MEETING_PLAN_ID");
        String stringExtra2 = getIntent().getStringExtra("CURRENT_MEETING_PLAN_LOCATION");
        String stringExtra3 = getIntent().getStringExtra("CURRENT_MEETING_PLAN_NOTES");
        long longExtra = getIntent().getLongExtra("CURRENT_MEETING_PLAN_TIME_IN_SECONDS", 0L) * 1000;
        String stringExtra4 = getIntent().getStringExtra(AbstractC93724aA.A00(766));
        String str = "-1";
        String str2 = "";
        String str3 = "";
        FLM flmA00 = FLM.A02;
        if (!TextUtils.isEmpty(stringExtra)) {
            C24750yX.A0G(stringExtra, 0);
            str = stringExtra;
        }
        if (!TextUtils.isEmpty(stringExtra2)) {
            C24750yX.A0G(stringExtra2, 0);
            str2 = stringExtra2;
        }
        if (!TextUtils.isEmpty(stringExtra3)) {
            C24750yX.A0G(stringExtra3, 0);
            str3 = stringExtra3;
        }
        if (!TextUtils.isEmpty(stringExtra4)) {
            flmA00 = AbstractC33144Fkh.A00(stringExtra4);
        }
        C34085G3y c34085G3y = new C34085G3y();
        c34085G3y.A03 = str;
        c34085G3y.A00 = longExtra;
        c34085G3y.A04 = str2;
        c34085G3y.A02 = str3;
        c34085G3y.A01 = flmA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c34085G3y;
    }
}
