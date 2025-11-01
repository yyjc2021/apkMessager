package p000X;

import com.facebook.msys.mca.Mailbox;
import com.facebook.msys.mca.MailboxCallback;

/* renamed from: X.TgP */
/* loaded from: classes11.dex */
public final class C58992TgP implements MailboxCallback {

    /* renamed from: $t */
    public final int f3372$t;
    public final Object A00;
    public final boolean A01;

    public C58992TgP(int i, Object obj, boolean z) {
        this.f3372$t = i;
        this.A00 = obj;
        this.A01 = z;
    }

    @Override // com.facebook.msys.mca.MailboxCallback
    public /* bridge */ /* synthetic */ void onCompletion(Object obj) {
        int i;
        switch (this.f3372$t) {
            case 0:
                C57169Shr c57169Shr = (C57169Shr) obj;
                C24750yX.A0G(c57169Shr, 0);
                C56569SIa c56569SIa = (C56569SIa) this.A00;
                boolean z = this.A01;
                C02M.A05("MessageListDataSource.LoadMessageList#resultCallback", 689590921);
                try {
                    C112385Of c112385Of = c57169Shr.A00;
                    Number number = c57169Shr.A01;
                    int iIntValue = number != null ? number.intValue() : 0;
                    Number number2 = c57169Shr.A02;
                    int iIntValue2 = number2 != null ? number2.intValue() : 0;
                    Number number3 = c57169Shr.A03;
                    long jLongValue = number3 != null ? number3.longValue() : 0L;
                    Number number4 = c57169Shr.A04;
                    C112415Ol c112415Ol = new C112415Ol(c112385Of, iIntValue2, iIntValue, number4 != null ? number4.longValue() : 0L, jLongValue);
                    InterfaceC165077nI interfaceC165077nI = c112415Ol.A04;
                    if (interfaceC165077nI != null) {
                        interfaceC165077nI.getCount();
                    }
                    if (z || !c112415Ol.equals(c56569SIa.A07.A00)) {
                        c56569SIa.A07 = new TL5(c112415Ol, number4 != null ? AbstractC93744aC.A0Y(number4) : null, number3 != null ? AbstractC93744aC.A0Y(number3) : null);
                        c56569SIa.A09(c112415Ol);
                        i = 1035907086;
                    } else {
                        i = 321701203;
                    }
                    C02M.A00(i);
                    return;
                } catch (Throwable th) {
                    C02M.A00(-421072741);
                    throw th;
                }
            case 1:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e != null) {
                    C58453TGs c58453TGs = (C58453TGs) this.A00;
                    boolean z2 = this.A01;
                    if (C18N.A04(ecsA0e) == 0) {
                        C58453TGs.A00(c58453TGs, C0RG.A00);
                        return;
                    } else {
                        c58453TGs.A03(ecsA0e.mResultSet.getInteger(0, 1) == 1, z2);
                        return;
                    }
                }
                return;
            default:
                Mailbox mailbox = (Mailbox) obj;
                C78333kU c78333kU = C78333kU.A00;
                boolean z3 = this.A01;
                c78333kU.A03("BackgroundTrafficMiddleware", AbstractC10760Rg.A1D("handleMsysTraffic for rtc shouldPause ", z3));
                if (z3) {
                    mailbox.pauseSendSyncRequests();
                } else {
                    mailbox.resumeSendSyncRequests();
                }
                ((C80113nm) this.A00).A00.invoke(new C23961BSy(z3, 11));
                return;
        }
    }
}
