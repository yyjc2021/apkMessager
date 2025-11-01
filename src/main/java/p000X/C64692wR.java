package p000X;

import com.facebook.messaging.badging.logging.ThreadReadStats;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;

/* renamed from: X.2wR */
/* loaded from: classes2.dex */
public final class C64692wR implements MailboxCallback {

    /* renamed from: $t */
    public final int f280$t;
    public final Object A00;
    public final String A01;

    public C64692wR(String str, Object obj, int i) {
        this.f280$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x00ab A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00a5  */
    @Override // com.facebook.msys.mca.MailboxCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int integer;
        int i;
        C58322jN c58322jN;
        switch (this.f280$t) {
            case 0:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C117685g6 c117685g6 = (C117685g6) this.A00;
                C273418w.A0H(c117685g6.A06);
                String str = this.A01;
                if (C24750yX.areEqual(str, "com.facebook.common.appstate.AppStateManager.USER_ENTERED_APP")) {
                    ((AbstractC63092tJ) C273418w.A0D(c117685g6.A0B)).A0I("app_badge_calculation_end");
                }
                ECS ecs = (ECS) mailboxNullable.value;
                int integer2 = ecs != null ? ecs.mResultSet.getInteger(0, 5) : 0;
                ECS ecs2 = (ECS) mailboxNullable.value;
                if (ecs2 != null) {
                    integer = ecs2.mResultSet.getInteger(0, 4);
                    i = 0;
                    if (integer >= 0) {
                    }
                    ECS ecs3 = (ECS) mailboxNullable.value;
                    int integer3 = ecs3 == null ? ecs3.mResultSet.getInteger(0, 0) : 0;
                    ECS ecs4 = (ECS) mailboxNullable.value;
                    int integer4 = ecs4 == null ? ecs4.mResultSet.getInteger(0, 1) : 0;
                    if (str != null) {
                        AbstractC18130li.A0G(str, str);
                    }
                    c58322jN = (C58322jN) AbstractC29061Hl.A06(c117685g6.A02, 67979);
                    synchronized (c58322jN) {
                        c58322jN.A00 = i;
                    }
                    C117685g6.A01(c117685g6, C18N.A0l(i), str, null);
                    if (str != null) {
                        AbstractC18130li.A0G(str, str);
                    }
                    ((C1OF) C273418w.A0D(c117685g6.A0A)).A0D(new ThreadReadStats(), str, i, i, integer3, integer4, 0, integer2);
                    return;
                }
                integer = 0;
                i = integer;
                ECS ecs32 = (ECS) mailboxNullable.value;
                if (ecs32 == null) {
                }
                ECS ecs42 = (ECS) mailboxNullable.value;
                if (ecs42 == null) {
                }
                if (str != null) {
                }
                c58322jN = (C58322jN) AbstractC29061Hl.A06(c117685g6.A02, 67979);
                synchronized (c58322jN) {
                }
            case 1:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C167537sg c167537sg = (C167537sg) this.A00;
                String str2 = this.A01;
                if (str2 != null) {
                    C105094wT c105094wT = (C105094wT) C273418w.A0D(c167537sg.A04);
                    if (zA1U) {
                        c105094wT.A04(319, str2);
                        return;
                    } else {
                        c105094wT.A03(319, str2);
                        return;
                    }
                }
                return;
            default:
                InterfaceC36410HRk interfaceC36410HRk = (InterfaceC36410HRk) this.A00;
                if (interfaceC36410HRk != null) {
                    AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_END", this.A01.hashCode());
                    return;
                }
                return;
        }
    }
}
