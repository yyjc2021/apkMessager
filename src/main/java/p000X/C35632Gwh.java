package p000X;

import com.facebook.msys.mca.MailboxCallback;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Gwh */
/* loaded from: classes7.dex */
public final class C35632Gwh implements MailboxCallback {

    /* renamed from: $t */
    public final int f1953$t;
    public final int A00;
    public final Object A01;

    public C35632Gwh(int i, int i2, Object obj) {
        this.f1953$t = i2;
        this.A01 = obj;
        this.A00 = i;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        int i;
        short s;
        String strA16;
        InterfaceC36410HRk interfaceC36410HRk;
        switch (this.f1953$t) {
            case 0:
                if (AnonymousClass001.A1U(obj)) {
                    GBG gbg = (GBG) this.A01;
                    gbg.A00 = this.A00;
                    gbg.A07 = AnonymousClass001.A0K();
                    return;
                }
                return;
            case 1:
                Number number = (Number) obj;
                long jLongValue = number.longValue();
                int i2 = this.A00;
                if (jLongValue > 0) {
                    AbstractC34434GRt.A01(i2, "thread_fbid", number.longValue());
                    quickPerformanceLoggerA0C = C273418w.A0C(AbstractC34434GRt.A00);
                    i = 5507423;
                    s = 2;
                } else {
                    quickPerformanceLoggerA0C = C273418w.A0C(AbstractC34434GRt.A00);
                    i = 5507423;
                    s = 3;
                }
                quickPerformanceLoggerA0C.markerEnd(i, i2, s);
                return;
            case 2:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                C24750yX.A0G(mailboxNullable, 0);
                C30237EEj c30237EEj = (C30237EEj) this.A01;
                C30237EEj.A01(c30237EEj).A01(this.A00);
                ECS ecs = (ECS) mailboxNullable.value;
                if (ecs != null) {
                    int iA04 = C18N.A04(ecs);
                    for (int i3 = 0; i3 < iA04; i3++) {
                        ECS ecs2 = (ECS) mailboxNullable.value;
                        if (ecs2 == null || (strA16 = AbstractC93734aB.A16(ecs2, i3, 0)) == null) {
                            strA16 = "";
                        }
                        ECS ecs3 = (ECS) mailboxNullable.value;
                        C18N.A1N(strA16, c30237EEj.A0R, ecs3 != null ? ecs3.mResultSet.getInteger(i3, 1) : 0);
                    }
                    return;
                }
                return;
            case 3:
                interfaceC36410HRk = ((AJ4) this.A01).A05;
                break;
            default:
                interfaceC36410HRk = ((AJ3) this.A01).A05;
                break;
        }
        if (interfaceC36410HRk != null) {
            AbstractC113835Vp.A00(interfaceC36410HRk, "SEND_MESSAGE_API_END", this.A00);
        }
    }
}
