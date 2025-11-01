package p000X;

import java.util.Date;

/* renamed from: X.Dby, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28508Dby implements InterfaceC44363KvR {
    public final /* synthetic */ C41681s6 A00;

    public C28508Dby(C41681s6 c41681s6) {
        this.A00 = c41681s6;
    }

    @Override // p000X.InterfaceC44363KvR
    public /* bridge */ /* synthetic */ void CLK(Object obj) {
        Long l = (Long) obj;
        C41681s6 c41681s6 = this.A00;
        C24750yX.A0F(l);
        long jLongValue = l.longValue();
        if (c41681s6.A02 != null) {
            c41681s6.A0S(AbstractC22360AkL.A0S(l), "updateState:MigDatePickerInput.updateSelectedDateUtc");
        }
        C89744Gn c89744GnA0E = c41681s6.A0E(C25489BxR.class, "MigDatePickerInput", 1551254504);
        Date date = new Date(jLongValue);
        C27031Cnh c27031Cnh = new C27031Cnh();
        c27031Cnh.A00 = date;
        c89744GnA0E.A00(c27031Cnh);
    }
}
