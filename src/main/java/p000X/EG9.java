package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.logging.BroadcastFlowMnetItem;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mci.PrivacyContext;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class EG9 implements MailboxCallback {

    /* renamed from: $t */
    public final int f1648$t;
    public final int A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public EG9(int i, int i2, Object obj, Object obj2, Object obj3) {
        this.f1648$t = i2;
        this.A03 = obj2;
        this.A00 = i;
        this.A01 = obj;
        this.A02 = obj3;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) throws NumberFormatException {
        Number number;
        Object next;
        C03R c03r;
        switch (this.f1648$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable != null && (number = (Number) mailboxNullable.value) != null) {
                    C34359GJu.A00((FbUserSession) this.A01, (C34359GJu) this.A03, (BroadcastFlowMnetItem) this.A02, this.A00, number.longValue());
                    break;
                }
                break;
            case 1:
                AbstractC1070851f.A06(this.A00);
                MailboxFutureImpl mailboxFutureImpl = (MailboxFutureImpl) this.A02;
                PrivacyContext privacyContext = (PrivacyContext) this.A03;
                C30184ECb c30184ECbA00 = C30184ECb.A00(this, 5);
                L7B l7b = C1070651d.A00;
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, mailboxFutureImpl, false, 0, 1, null, privacyContext, "MCAMailboxSearch", "CleanUpEmptyOptimisticThread", c30184ECbA00);
                break;
            case 2:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxSharing", "ContentDiscoveryLifeEvents", C30184ECb.A00(this, 25));
                break;
            case 3:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A02, ECF.A0x(null), 0, 0, null, (PrivacyContext) this.A03, "MCAMailboxSharing", "FbFriendUpdates", C30184ECb.A00(this, 28));
                break;
            case 4:
                MailboxFeature.safeDispatchToDbConnectionAndResolve((Mailbox) obj, (MailboxFutureImpl) this.A03, AbstractC165617oR.A0R(), 0, 1, "MCAMailboxUserSafetySettings", "UserSafetySettingsUpsertSetting", C30184ECb.A00(this, 71));
                break;
            default:
                if (!AnonymousClass001.A1U(obj)) {
                    C7rN c7rN = (C7rN) this.A03;
                    List list = (List) this.A01;
                    C186298pl c186298pl = (C186298pl) this.A02;
                    int i = this.A00;
                    Iterator it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((AbstractC32954Ffw) next).A00() instanceof FGM) {
                            }
                        } else {
                            next = null;
                        }
                    }
                    AbstractC32954Ffw abstractC32954Ffw = (AbstractC32954Ffw) next;
                    AbstractC32584FQi abstractC32584FQiA00 = abstractC32954Ffw != null ? abstractC32954Ffw.A00() : null;
                    if (abstractC32584FQiA00 instanceof FGM) {
                        FGM fgm = (FGM) abstractC32584FQiA00;
                        c03r = C18N.A17(fgm.A01, fgm.A02);
                    } else {
                        c03r = new C03R("local", "local");
                    }
                    ((C7s6) C273418w.A0D(c7rN.A02)).A03(c186298pl, "Failed to update safety interventions for thread", (String) c03r.first, (String) c03r.second, i);
                    break;
                }
                break;
        }
    }

    public EG9(MailboxFutureImpl mailboxFutureImpl, PrivacyContext privacyContext, F7n f7n, int i, int i2) {
        this.f1648$t = i2;
        this.A01 = f7n;
        this.A02 = mailboxFutureImpl;
        this.A03 = privacyContext;
        this.A00 = i;
    }
}
