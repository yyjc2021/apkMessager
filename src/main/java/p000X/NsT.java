package p000X;

import android.content.Context;
import com.facebook.bloks.messenger.launcher.MSGBloksBottomSheetBehavior;
import com.facebook.messaging.communitymessaging.plugins.participation.participationcomposer.ParticipationComposerImplementation;
import com.facebook.msys.mca.MailboxCallback;
import java.util.concurrent.Executor;

/* loaded from: classes9.dex */
public final class NsT implements MailboxCallback {

    /* renamed from: $t */
    public final int f2927$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public NsT(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f2927$t = i;
        this.A04 = obj;
        this.A02 = obj5;
        this.A06 = obj4;
        this.A05 = obj6;
        this.A03 = obj7;
        this.A01 = obj2;
        this.A00 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int integer;
        Executor executorA0E;
        Runnable runnableC50081OBt;
        Object obj2;
        if (this.f2927$t == 0) {
            ((C34820Gfu) this.A04).DDQ();
            if (((C5RU) obj).A00 == 0 && ((C52712Wn) AbstractC165617oR.A0o(this.A01)).A00(70, AnonymousClass001.A07(this.A02))) {
                C44827L7j c44827L7j = (C44827L7j) AbstractC165617oR.A0o(this.A00);
                ParticipationComposerImplementation participationComposerImplementation = (ParticipationComposerImplementation) this.A06;
                Context context = participationComposerImplementation.A00;
                C0X0 c0x0 = participationComposerImplementation.A01;
                N3I n3i = new N3I("com.bloks.www.bloks.messenger.groups.questionnaire");
                n3i.A02("thread_id", this.A05.toString());
                n3i.A02("group_id", String.valueOf(this.A03));
                c44827L7j.A0A(context, c0x0, new MSGBloksBottomSheetBehavior(true, true, true), null, n3i.A00(), 50, 100);
                return;
            }
            return;
        }
        ECS ecsA0e = AbstractC22352AkD.A0e(obj);
        if (ecsA0e == null || C18N.A04(ecsA0e) == 0 || (integer = ecsA0e.mResultSet.getInteger(0, 1)) == 1) {
            return;
        }
        LBO lbo = (LBO) this.A05;
        C4GJ c4gj = (C4GJ) this.A04;
        if (integer != 2) {
            AbstractC48532N8z.A00(c4gj, lbo);
            String strA0q = AbstractC22357AkI.A0q(ecsA0e, 0);
            if (strA0q == null) {
                obj2 = this.A02;
                executorA0E = C273418w.A0E(AbstractC48532N8z.A00);
                runnableC50081OBt = new RunnableC50082OBu((C36624HaZ) this.A00, (InterfaceC44543KyP) obj2);
            } else {
                if (AbstractC061004r.A0I(strA0q, new String[]{"1834126", "1834025", "1834115"})) {
                    obj2 = this.A01;
                } else if (AbstractC061004r.A0I(strA0q, new String[]{"1834105"})) {
                    obj2 = this.A03;
                }
                executorA0E = C273418w.A0E(AbstractC48532N8z.A00);
                runnableC50081OBt = new RunnableC50082OBu((C36624HaZ) this.A00, (InterfaceC44543KyP) obj2);
            }
        } else {
            AbstractC48532N8z.A00(c4gj, lbo);
            executorA0E = C273418w.A0E(AbstractC48532N8z.A00);
            runnableC50081OBt = new RunnableC50081OBt((C36624HaZ) this.A00, (InterfaceC44543KyP) this.A06);
        }
        executorA0E.execute(runnableC50081OBt);
    }
}
