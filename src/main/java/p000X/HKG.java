package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class HKG extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2092$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;
    public final String A06;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HKG(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, String str2, int i) {
        super(1);
        this.f2092$t = i;
        this.A00 = obj;
        this.A05 = str;
        this.A06 = str2;
        this.A01 = obj2;
        this.A04 = obj3;
        this.A02 = obj4;
        this.A03 = obj5;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NumberFormatException {
        if (this.f2092$t != 0) {
            List list = (List) obj;
            if (list == null || list.isEmpty()) {
                ((C34421GQn) this.A02).A06(this.A05, "fb4a_account_info", "no_active_account");
            } else {
                String str = ((C58F) list.get(0)).A01.A01.A02;
                GHW ghw = (GHW) this.A04;
                FLL fll = (FLL) this.A01;
                String str2 = this.A06;
                long j = Long.parseLong(str2);
                long j2 = Long.parseLong(str);
                C24750yX.A0G(fll, 0);
                GHW.A00(fll, ghw, Long.valueOf(j), Long.valueOf(j2), "msgr_eligibility_check_fb_active_user");
                boolean zAreEqual = C24750yX.areEqual(str, str2);
                ((C45651zZ) this.A00).A0B(zAreEqual);
                ((C34421GQn) this.A02).A06(this.A05, "fb4a_account_info", zAreEqual ? "same_account" : "different_account");
                if (!zAreEqual) {
                    GHW.A00(fll, ghw, Long.valueOf(Long.parseLong(str2)), Long.valueOf(Long.parseLong(str)), "msgr_eligibility_check_fb_msgr_different_account");
                    return C1E6.A09(str);
                }
            }
            return new C1FJ("");
        }
        User user = (User) obj;
        C24750yX.A0G(user, 0);
        Context context = (Context) this.A00;
        String str3 = this.A05;
        String str4 = this.A06;
        C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
        Cxj cxj = (Cxj) AbstractC272018e.A05(83049);
        String str5 = user.A17;
        c22724AqUA0a.A03(new CommunityMessagingLoggerModel(null, null, str3, str4, null, str5, AbstractC22351AkC.A00(495), "activity_log", AbstractC22351AkC.A00(184), "messenger", null, null));
        if (str5 == null) {
            throw AnonymousClass001.A0O();
        }
        cxj.A01(str5);
        C8VI c8vi = (C8VI) AbstractC165617oR.A0o(this.A03);
        FbUserSession fbUserSession = (FbUserSession) this.A01;
        ThreadKey threadKey = (ThreadKey) this.A04;
        C0X0 c0x0 = (C0X0) this.A02;
        ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(threadKey, RegularImmutableMap.A03, "", "", false);
        EnumC28011By enumC28011By = EnumC28011By.A0F;
        C27797D4s c27797D4s = new C27797D4s();
        c27797D4s.A02(new CommunityExtraData(null, null, false, null, null, null, str4, null, Long.parseLong(str3)));
        c8vi.A02(context, c0x0, fbUserSession, enumC28011By, threadKey, user, c27797D4s.A01(), contextualProfileLoggingData);
        return C0Es.A00;
    }
}
