package p000X;

import android.content.res.Resources;
import com.facebook.messaging.business.plugins.usercontrols.p2busercontrols.P2bUserControlsImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.user.model.User;
import kotlin.jvm.functions.Function1;

/* renamed from: X.ABs, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21188ABs implements C4Bx {

    /* renamed from: $t */
    public final int f761$t;
    public final Object A00;

    public C21188ABs(Object obj, int i) {
        this.f761$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4Bx
    public void CY1(User user) throws Resources.NotFoundException {
        String strA0l;
        switch (this.f761$t) {
            case 0:
                C24750yX.A0G(user, 0);
                AbstractC272018e.A05(100607);
                P2bUserControlsImplementation p2bUserControlsImplementation = (P2bUserControlsImplementation) this.A00;
                C34447GSv c34447GSv = new C34447GSv(p2bUserControlsImplementation.A02, p2bUserControlsImplementation.A00);
                String str = user.A17;
                C24750yX.A0C(str);
                c34447GSv.A0I(str, 46, p2bUserControlsImplementation.A04.A0w());
                AbstractC57641SsI.A00(p2bUserControlsImplementation.A01, null, user);
                break;
            case 1:
                C24750yX.A0G(user, 0);
                ((Function1) this.A00).invoke(user);
                break;
            case 2:
                C30607EVz c30607EVz = (C30607EVz) this.A00;
                NavigationTrigger navigationTrigger = C30607EVz.A1A;
                c30607EVz.A0R = user;
                break;
            case 3:
                C24750yX.A0G(user, 0);
                ((AbstractC62992t9) this.A00).set(user);
                break;
            default:
                C24750yX.A0G(user, 0);
                C171167ys c171167ys = (C171167ys) this.A00;
                AnonymousClass289 anonymousClass289 = C171167ys.A0G;
                C0M4 c0m4 = c171167ys.A08.A00;
                String strA0k = AbstractC93744aC.A0k((Resources) c0m4.get(), 2132032719);
                ThreadKey threadKey = c171167ys.A0B;
                boolean zA1W = threadKey.A1W();
                Resources resources = (Resources) c0m4.get();
                if (zA1W) {
                    strA0l = resources.getString(2132032714);
                } else {
                    String str2 = user.A0a.firstName;
                    if (str2 == null) {
                        str2 = "";
                    }
                    strA0l = AbstractC93744aC.A0l(resources, str2, 2132032718);
                }
                C24750yX.A0F(strA0l);
                C74D c74d = new C74D();
                c74d.A01 = 10020;
                c74d.A02(strA0k);
                c74d.A0B = strA0l;
                c74d.A0Y = true;
                InterfaceC22035AeX interfaceC22035AeX = c171167ys.A0C;
                c74d.A07 = interfaceC22035AeX;
                InterfaceC162937jd interfaceC162937jd = c171167ys.A0D;
                c74d.A08 = interfaceC162937jd;
                C0M4 c0m42 = c171167ys.A06.A00;
                C45761zk c45761zk = (C45761zk) c0m42.get();
                EnumC34131dQ enumC34131dQ = EnumC34131dQ.A63;
                c74d.A05 = c45761zk.A04(enumC34131dQ);
                c74d.A0E = Long.valueOf(threadKey.A0x());
                c74d.A02 = 2;
                c74d.A03(((Resources) c0m4.get()).getString(2132032716));
                c74d.A04(C6FS.A1n.actionName);
                c74d.A0F = Long.valueOf(threadKey.A0x());
                c74d.A03 = 2;
                c74d.A05(((Resources) c0m4.get()).getString(2132032717));
                c74d.A06(C6FS.A1m.actionName);
                c74d.A05 = ((C45761zk) c0m42.get()).A04(enumC34131dQ);
                c74d.A0Y = true;
                c74d.A07 = interfaceC22035AeX;
                c74d.A08 = interfaceC162937jd;
                c171167ys.A09(new C143726nf(AbstractC165627oS.A0o(c171167ys.A03), new C142566lf(c74d)));
                break;
        }
    }

    @Override // p000X.C4Bx
    public void onFailure(Throwable th) {
        switch (this.f761$t) {
            case 1:
                C24750yX.A0G(th, 0);
                C18960nH.A0E("PostCutoverThreadViewBannerCtaHandlerImplementation", AbstractC10760Rg.A1C("failed to fetch other user, unable to navigate to archived open thread ", th));
                break;
            case 3:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("StoryBoostingRanker", "OpFetchUserByKey onFailure", th);
                break;
            case 4:
                C24750yX.A0G(th, 0);
                C18960nH.A0G("SecretConversationOpenThreadBannerDataSource", AbstractC10760Rg.A0a("addClientBannerIfRequired: false, failed to fetch other user. error:[", th.getMessage(), ']'));
                break;
        }
    }
}
