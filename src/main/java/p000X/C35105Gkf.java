package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.messaging.communitymessaging.adminactions.logging.AdminActionsLoggingExtras;
import com.facebook.messaging.dialog.MenuDialogItem;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;

/* renamed from: X.Gkf */
/* loaded from: classes7.dex */
public final class C35105Gkf implements InterfaceC21950Ad9 {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ C0X0 A01;
    public final /* synthetic */ FbUserSession A02;
    public final /* synthetic */ Message A03;
    public final /* synthetic */ ThreadKey A04;
    public final /* synthetic */ GKU A05;
    public final /* synthetic */ C33947Fyg A06;
    public final /* synthetic */ C8VI A07;
    public final /* synthetic */ User A08;

    public C35105Gkf(Context context, C0X0 c0x0, FbUserSession fbUserSession, Message message, ThreadKey threadKey, GKU gku, C33947Fyg c33947Fyg, C8VI c8vi, User user) {
        this.A05 = gku;
        this.A06 = c33947Fyg;
        this.A04 = threadKey;
        this.A03 = message;
        this.A08 = user;
        this.A07 = c8vi;
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
    }

    @Override // p000X.InterfaceC21950Ad9
    public boolean CEl(MenuDialogItem menuDialogItem, Object obj) throws NumberFormatException {
        int i = menuDialogItem.A02;
        if (i == 10) {
            C33947Fyg c33947Fyg = this.A06;
            ThreadKey threadKey = this.A04;
            C6TE c6te = c33947Fyg.A00.A04;
            InterfaceC163867lB interfaceC163867lB = C6TE.A0G;
            ((C1289265n) c6te.A07.get()).A06(threadKey, AbstractC76793hO.A00(182));
            return true;
        }
        if (i != 11) {
            throw AnonymousClass001.A0T(StringFormatUtil.formatStrLocaleSafe("Clicked on a mentions menu item %d that did not exist.", AnonymousClass001.A1Z(i)));
        }
        ThreadKey threadKey2 = this.A03.A0V;
        boolean zA0a = ThreadKey.A0a(threadKey2);
        User user = this.A08;
        boolean z = user.A1l;
        String strA00 = AbstractC93724aA.A00(103);
        if (z) {
            C8VI c8vi = this.A07;
            FbUserSession fbUserSession = this.A02;
            Context context = this.A00;
            ThreadKey threadKey3 = this.A04;
            c8vi.A03(context, this.A01, fbUserSession, threadKey3, user, ECG.A0g(threadKey3, RegularImmutableMap.A03, strA00, "button"));
            return true;
        }
        if (zA0a) {
            C8VI c8vi2 = this.A07;
            FbUserSession fbUserSession2 = this.A02;
            Context context2 = this.A00;
            C0X0 c0x0 = this.A01;
            ContextualProfileLoggingData contextualProfileLoggingDataA0g = ECG.A0g(threadKey2, RegularImmutableMap.A03, strA00, "button");
            EnumC28011By enumC28011By = EnumC28011By.A0E;
            C27797D4s c27797D4s = new C27797D4s();
            c27797D4s.A02(new AdminActionsLoggingExtras("thread", null, null, null));
            c8vi2.A02(context2, c0x0, fbUserSession2, enumC28011By, threadKey2, user, c27797D4s.A01(), contextualProfileLoggingDataA0g);
            return true;
        }
        if (!ThreadKey.A0m(threadKey2) && !ThreadKey.A0o(threadKey2) && !ThreadKey.A0b(threadKey2)) {
            threadKey2 = this.A04;
        }
        C8VI c8vi3 = this.A07;
        FbUserSession fbUserSession3 = this.A02;
        c8vi3.A04(this.A00, fbUserSession3, threadKey2, user, ECG.A0g(this.A04, RegularImmutableMap.A03, strA00, "button"));
        return true;
    }
}
