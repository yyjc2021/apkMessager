package p000X;

import com.facebook.messaging.aibot.page.customcommand.AiPageCustomCommand;
import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.msys.mca.SlimMailbox;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class EDD implements MailboxCallback {

    /* renamed from: $t */
    public final int f1619$t;
    public final Object A00;
    public final Object A01;

    public EDD(Object obj, Object obj2, int i) {
        this.f1619$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int count;
        Mailbox mailbox;
        MailboxFutureImpl mailboxFutureImpl;
        Object c122285pJ;
        MailboxFeature.DbConnectionResolutionCallback dbConnectionResolutionCallbackA02;
        String str;
        String str2;
        SlimMailbox slimMailbox;
        switch (this.f1619$t) {
            case 0:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                c122285pJ = new C122285pJ();
                dbConnectionResolutionCallbackA02 = ECV.A02(this, 91);
                str = "MCAMailboxFTS";
                str2 = "MessengerFTSGetEBIndexProgress";
                break;
            case 1:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (((C4O0) this.A01).A03.get()) {
                    ECS ecs = (ECS) mailboxNullable.value;
                    if (ecs == null || (count = ecs.mResultSet.getCount()) <= 0) {
                        ((Function1) this.A00).invoke(C17700kr.A00);
                        return;
                    }
                    C066307b c066307b = new C066307b(0, count - 1);
                    ArrayList arrayListA1R = AnonymousClass177.A1R(c066307b);
                    Iterator it = c066307b.iterator();
                    while (it.hasNext()) {
                        int iA00 = ((AbstractC09700Me) it).A00();
                        long jA07 = AbstractC22353AkE.A07(ecs, iA00, 0);
                        long jA0A = AbstractC22358AkJ.A0A(ecs, iA00);
                        String strA0o = AbstractC22357AkI.A0o(ecs, iA00);
                        C24750yX.A0C(strA0o);
                        String strA0p = AbstractC22357AkI.A0p(ecs, iA00);
                        C24750yX.A0C(strA0p);
                        String strA0q = AbstractC22357AkI.A0q(ecs, iA00);
                        C24750yX.A0C(strA0q);
                        boolean z = ecs.mResultSet.getBoolean(iA00, 6);
                        Double nullableDouble = ecs.mResultSet.getNullableDouble(iA00, 5);
                        arrayListA1R.add(new AiPageCustomCommand(strA0o, strA0p, strA0q, nullableDouble != null ? (int) nullableDouble.doubleValue() : 0, jA07, jA0A, z));
                    }
                    AbstractC22352AkD.A1V(this.A00, AbstractC12100Xa.A0s(arrayListA1R, new HZX(2)));
                    return;
                }
                return;
            case 2:
                MailboxNullable mailboxNullable2 = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable2, 0);
                final C101764p7 c101764p7 = (C101764p7) mailboxNullable2.value;
                if (c101764p7 != null) {
                    final AnonymousClass251 anonymousClass251 = (AnonymousClass251) this.A01;
                    final Function1 function1 = (Function1) this.A00;
                    anonymousClass251.A00 = Boolean.valueOf(c101764p7.mResultSet.getBoolean(0, 0));
                    C273418w.A0E(anonymousClass251.A03).execute(new Runnable() { // from class: X.4p8
                        public static final String __redex_internal_original_name = "ProModeMessagingToolsStateManager$fetchMessagingSettingsValueFromDbAndUpdateListeners$fetchRunnable$1$1$onCompletion$1$1";

                        @Override // java.lang.Runnable
                        public final void run() {
                            AnonymousClass251 anonymousClass2512 = anonymousClass251;
                            C101764p7 c101764p72 = c101764p7;
                            boolean z2 = c101764p72.mResultSet.getBoolean(0, 0);
                            Iterator it2 = anonymousClass2512.A05.iterator();
                            while (it2.hasNext()) {
                                C6W c6w = ((C26970CmY) it2.next()).A00;
                                c6w.A02 = Boolean.valueOf(z2);
                                c6w.A1d();
                            }
                            Function1 function12 = function1;
                            if (function12 != null) {
                                function12.invoke(Boolean.valueOf(c101764p72.mResultSet.getBoolean(0, 0)));
                            }
                        }
                    });
                    return;
                }
                return;
            case 3:
            case 4:
            default:
                Mailbox mailbox2 = (Mailbox) obj;
                MailboxCallback mailboxCallback = (MailboxCallback) this.A01;
                synchronized (mailbox2) {
                    slimMailbox = mailbox2.mSlimMailbox;
                }
                mailboxCallback.onCompletion(slimMailbox);
                return;
            case 5:
                mailbox = (Mailbox) obj;
                mailboxFutureImpl = (MailboxFutureImpl) this.A01;
                c122285pJ = new MailboxNullable(null);
                dbConnectionResolutionCallbackA02 = new L7S(this, 45);
                str = "MCAMailboxProfessionalMode";
                str2 = "ProModeBusinessToolsSettingsState";
                break;
        }
        MailboxFeature.safeDispatchToDbConnectionAndResolve(mailbox, mailboxFutureImpl, c122285pJ, 0, 0, str, str2, dbConnectionResolutionCallbackA02);
    }
}
