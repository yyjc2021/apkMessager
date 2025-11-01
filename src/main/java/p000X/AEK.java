package p000X;

import android.content.Context;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.filters.bottomsheet.BusinessInboxFiltersBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* loaded from: classes5.dex */
public final class AEK implements UBW {

    /* renamed from: $t */
    public final int f781$t;
    public final Object A00;
    public final Object A01;

    public AEK(Object obj, Object obj2, int i) {
        this.f781$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.UBW
    public final void onClick(View view) {
        switch (this.f781$t) {
            case 0:
                C207659tM c207659tM = ((C24511Bgy) this.A01).A02;
                EnumC28201Db enumC28201Db = ((CY8) this.A00).A00;
                C24750yX.A0C(enumC28201Db);
                C273418w c273418w = c207659tM.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C0M4 c0m4 = c273418w.A00;
                boolean zEquals = enumC28201Db.equals(((C35331fn) c0m4.get()).A00);
                C3MG c3mg = (C3MG) C273418w.A0D(c207659tM.A01);
                BusinessInboxFiltersBottomSheetDialogFragment businessInboxFiltersBottomSheetDialogFragment = c207659tM.A02;
                FbUserSession fbUserSession = businessInboxFiltersBottomSheetDialogFragment.fbUserSession;
                String str = c207659tM.A03;
                if (zEquals) {
                    EnumC28201Db enumC28201Db2 = EnumC28201Db.A02;
                    c3mg.A02(fbUserSession, enumC28201Db2, str);
                    ((C35331fn) c0m4.get()).A00(enumC28201Db2);
                } else {
                    c3mg.A02(fbUserSession, enumC28201Db, str);
                    ((C35331fn) c0m4.get()).A00(enumC28201Db);
                }
                businessInboxFiltersBottomSheetDialogFragment.A0z();
                return;
            case 1:
                C205989pt c205989pt = ((C30465EOp) this.A01).A04;
                if (c205989pt != null) {
                    AD2 ad2 = (AD2) ((InterfaceC21876Abv) this.A00);
                    String str2 = ad2.A07;
                    C24750yX.A0C(str2);
                    Integer numA00 = ad2.A00();
                    C24750yX.A0C(numA00);
                    C9A4 c9a4 = c205989pt.A00;
                    AbstractC197339Rg abstractC197339Rg = c9a4.A06;
                    Context context = c9a4.getContext();
                    C176308Kz c176308Kz = (C176308Kz) abstractC197339Rg;
                    C24750yX.A0G(context, 0);
                    int iIntValue = numA00.intValue();
                    if (iIntValue != 1 && iIntValue != 2) {
                        if (iIntValue != 0) {
                            throw C18N.A16();
                        }
                        return;
                    }
                    FbUserSession fbUserSession2 = c176308Kz.A01;
                    C8JM c8jm = (C8JM) AbstractC29061Hl.A04(context, fbUserSession2, 68187);
                    C56332fO c56332fOA00 = C8JM.A00(c8jm, "detailed_join_request_screen_presented");
                    String strA02 = C8JM.A02(c8jm);
                    if (c56332fOA00 != null) {
                        c56332fOA00.A0C("links_link_url", strA02);
                        c56332fOA00.A0D("targeted_user_ids", ImmutableList.m411of((Object) str2));
                        c56332fOA00.Beo();
                    }
                    C78343kV.A03.A05("VideoChatLinksAnalyticsLogger", "Event: %s., Link: %s, FbUserSession: %s", "detailed_join_request_screen_presented", strA02, str2);
                    ((C32931FfM) C273418w.A0D(c176308Kz.A08)).A00(context, fbUserSession2, str2, numA00 == C0RG.A0C);
                    return;
                }
                return;
            case 2:
                ((AbstractC197339Rg) this.A01).A0e((MigColorScheme) this.A00);
                return;
            case 3:
                ((AbstractC197339Rg) this.A01).A0d((MigColorScheme) this.A00);
                return;
            default:
                AbstractC272018e.A05(69540);
                C210059z8.A00((Context) this.A00, C9ZN.UPSELL);
                return;
        }
    }
}
