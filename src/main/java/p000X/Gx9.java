package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.util.NotificationScope;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import com.facebook.threadtheme.mca.MailboxThreadThemeJNI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes7.dex */
public final class Gx9 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1970$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public Gx9(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1970$t = i;
        this.A04 = obj5;
        this.A01 = obj2;
        this.A03 = obj4;
        this.A00 = obj;
        this.A02 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016c  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        List listA9E;
        switch (this.f1970$t) {
            case 0:
                C32270F8v c32270F8v = (C32270F8v) ((MailboxNullable) obj).value;
                if (c32270F8v != null) {
                    C142886mD c142886mD = (C142886mD) this.A04;
                    FbUserSession fbUserSession = (FbUserSession) this.A01;
                    ThreadKey threadKey = (ThreadKey) this.A03;
                    Context context = (Context) this.A00;
                    C62082rd c62082rd = (C62082rd) this.A02;
                    String string = c32270F8v.mResultSet.getString(0, 1);
                    if (string != null) {
                        if (AbstractC47202MeB.A00(C0RG.A0u).equals(string)) {
                            D4W d4w = new D4W(fbUserSession, context);
                            String strA0t = AbstractC22357AkI.A0t(c32270F8v, 0);
                            C24750yX.A0C(strA0t);
                            d4w.A00(c62082rd, strA0t, AbstractC93744aC.A0n(threadKey));
                            ((C34417GQj) AbstractC165617oR.A0m(c142886mD.A00, fbUserSession, 99643)).A04(FOB.SCAM_DETECTION_ON_SHEET, threadKey);
                        } else {
                            C273418w.A07(c142886mD.A06).A06(new HF2(fbUserSession, c62082rd, threadKey, c142886mD, c32270F8v));
                        }
                    }
                    if (AbstractC93744aC.A1V(C0RG.A00, string) || AbstractC93744aC.A1V(C0RG.A01, string)) {
                        C273418w.A0G(c142886mD.A02);
                        if (!C118595iC.A00(fbUserSession)) {
                            if (AbstractC93744aC.A1V(C0RG.A0C, string) || AbstractC93744aC.A1V(C0RG.A0Y, string)) {
                                if (!C18N.A1V(C1DO.A0A, C273418w.A09(c142886mD.A02), 36324642956269344L)) {
                                    if (AbstractC93744aC.A1V(C0RG.A0N, string)) {
                                        if (C18N.A1V(C1DO.A0A, C273418w.A09(c142886mD.A02), 36324642956465955L)) {
                                            C34313GHr c34313GHr = (C34313GHr) C273418w.A0D(c142886mD.A04);
                                            String strA0n = AbstractC22357AkI.A0n(c32270F8v, 0);
                                            boolean zA1B = threadKey.A1B();
                                            String strA0t2 = AbstractC22357AkI.A0t(c32270F8v, 0);
                                            String str = ((FbUserSessionImpl) fbUserSession).A00;
                                            if (C18O.A0A(AbstractC187008qz.A01(), "safety_notices_logs").isSampled()) {
                                                C34313GHr.A00(EnumC32518FNu.PROACTIVE_WARNING_BANNER_PRIMARY_ACTION, threadKey, c34313GHr, strA0n, AbstractC76793hO.A00(64), strA0t2, str, zA1B);
                                            }
                                        }
                                    }
                                    C273418w.A0G(c142886mD.A05);
                                    if (C18N.A1X(C1CO.A0A(fbUserSession), 36315060885398957L)) {
                                        C33973FzB c33973FzB = (C33973FzB) C273418w.A0D(c142886mD.A03);
                                        C31750Ers c31750ErsA00 = C31750Ers.A03.A00(c32270F8v);
                                        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c33973FzB.A00), C18M.A00(1493)), 72);
                                        if (C0JZ.A00(c56332fOA0I)) {
                                            ECJ.A0v(c56332fOA0I, c31750ErsA00);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C142886mD.A00((FbUserSession) this.A01, (ThreadKey) this.A03, (C142886mD) this.A04, null);
                break;
            case 1:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A01, false, 0, 1, "MCAMailboxMessengerSafeBrowsing", "UpdateAllowDenyList", new C187168rJ(this, 9));
                break;
            case 2:
                Mailbox mailbox = (Mailbox) obj;
                String strA1G = ECF.A1G(C113045Rr.A00, 3);
                NotificationScope notificationScopeA00 = mailbox.getSessionedNotificationCenterCallbackManager().A00(new C187408rj(this, 7), strA1G);
                ECF.A1U(notificationScopeA00, this.A02, strA1G);
                MailboxThreadThemeJNI.dispatchVOOOOOZ(6, mailbox, this.A03, this.A04, this.A01, notificationScopeA00, true);
                break;
            default:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                HOX hox = (HOX) this.A01;
                C146636st c146636st = (C146636st) this.A04;
                int iA00 = ((C201289gp) AbstractC165617oR.A0o(this.A03)).A00();
                Set set = (Set) this.A00;
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs == null || C18N.A04(ecs) <= 0) {
                    listA9E = C17700kr.A00;
                } else {
                    C0M4 c0m4 = c146636st.A01.A00;
                    InterfaceC77103i2 interfaceC77103i2 = (InterfaceC77103i2) c0m4.get();
                    C066307b c066307bA14 = AbstractC22359AkK.A14(ecs);
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = c066307bA14.iterator();
                    while (it.hasNext()) {
                        int iA002 = ((AbstractC09700Me) it).A00();
                        BasicEmoji basicEmojiA03 = C2IP.A03((C2IP) ((InterfaceC77103i2) c0m4.get()), AbstractC22357AkI.A0o(ecs, iA002));
                        if (basicEmojiA03 != null && !AbstractC210149zP.A01(basicEmojiA03, set)) {
                            arrayListA0t.add(basicEmojiA03);
                        }
                    }
                    listA9E = interfaceC77103i2.A9E(arrayListA0t, iA00);
                }
                hox.C5B(listA9E);
                break;
        }
    }
}
