package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import dalvik.annotation.optimization.NeverInline;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DM3 implements InterfaceC75793dd {

    /* renamed from: $t */
    public final int f1246$t;
    public final Object A00;

    @NeverInline
    public DM3(Object obj, int i) {
        this.f1246$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC75793dd
    public final void CQL(User user) throws NumberFormatException {
        String str;
        switch (this.f1246$t) {
            case 0:
                if (user != null) {
                    ContextualProfileLoggingData contextualProfileLoggingData = new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "community_chat_suggestions_approval_screen", "chat_suggester", false);
                    C27797D4s c27797D4s = new C27797D4s();
                    B4G b4g = (B4G) this.A00;
                    C0K4 c0k4 = b4g.A09;
                    ParcelableSecondaryData parcelableSecondaryDataA00 = C27797D4s.A00(new CommunityExtraData(null, null, false, null, null, null, String.valueOf(AbstractC22358AkJ.A0C(c0k4)), null, AbstractC22358AkJ.A0C(b4g.A07)), c27797D4s);
                    C8VI c8vi = (C8VI) AbstractC165617oR.A0l(b4g, 65790);
                    FbUserSession fbUserSession = b4g.A00;
                    if (fbUserSession == null) {
                        str = "fbUserSession";
                        break;
                    } else {
                        Context contextRequireContext = b4g.requireContext();
                        ThreadKey threadKeyA09 = ThreadKey.A09(AbstractC22358AkJ.A0C(c0k4));
                        C0X0 c0x0 = b4g.mFragmentManager;
                        EnumC28011By enumC28011By = b4g.A03;
                        if (enumC28011By != null) {
                            c8vi.A02(contextRequireContext, c0x0, fbUserSession, enumC28011By, threadKeyA09, user, parcelableSecondaryDataA00, contextualProfileLoggingData);
                            return;
                        } else {
                            str = "folderName";
                            break;
                        }
                    }
                } else {
                    return;
                }
            case 1:
                B69 b69 = (B69) this.A00;
                if (b69.A06.isEmpty()) {
                    return;
                }
                B69.A05(b69);
                return;
            case 2:
                if (user == null) {
                    return;
                }
                C23320B3p c23320B3p = (C23320B3p) this.A00;
                LithoView lithoView = c23320B3p.A01;
                if (lithoView == null) {
                    str = "lithoView";
                    break;
                } else {
                    FbUserSession fbUserSession2 = c23320B3p.A00;
                    str = "fbUserSession";
                    if (fbUserSession2 != null) {
                        MigColorScheme migColorScheme = c23320B3p.A04;
                        if (migColorScheme == null) {
                            str = "colorScheme";
                            break;
                        } else {
                            C26404Ccv c26404Ccv = c23320B3p.A02;
                            if (c26404Ccv != null) {
                                Context contextRequireContext2 = c23320B3p.requireContext();
                                C273418w c273418wA00 = C273318u.A00(82355);
                                C195009Hp c195009Hp = new C195009Hp(DFI.A01(contextRequireContext2, fbUserSession2, 29), new ViewOnClickListenerC27926DEz(2, contextRequireContext2, fbUserSession2, c273418wA00, c26404Ccv, user), DFJ.A01(contextRequireContext2, fbUserSession2, c273418wA00, 19), AbstractC22358AkJ.A0y(user));
                                C24230BcR c24230BcR = new C24230BcR();
                                c24230BcR.A00 = fbUserSession2;
                                c24230BcR.A02 = migColorScheme;
                                c24230BcR.A01 = c195009Hp;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                lithoView.A11(c24230BcR);
                                return;
                            }
                            str = "presenter";
                            break;
                        }
                    }
                }
                break;
            case 3:
                B46.A01((B46) this.A00, user);
                return;
            case 4:
                ((C2JG) this.A00).A03(user != null ? user.A0a.firstName : null);
                return;
            default:
                if (user != null) {
                    C35508GtX c35508GtX = (C35508GtX) this.A00;
                    ((C34424GQq) C273318u.A05(c35508GtX.A00, 99573)).A05(c35508GtX.A01, c35508GtX.A02, c35508GtX.A09, FNA.A0d, null, new C35600Gvb(c35508GtX, 3), null, c35508GtX.A0D, null, user, false);
                    return;
                }
                return;
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
