package p000X;

import com.facebook.messaging.model.messages.Message;

/* renamed from: X.5Vh */
/* loaded from: classes4.dex */
public final class C113755Vh {
    public final C273418w A01 = C273318u.A00(101071);
    public final C273418w A00 = C273518x.A00(68618);

    /* JADX WARN: Removed duplicated region for block: B:24:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Message message) {
        boolean z;
        boolean z2;
        C24750yX.A0G(message, 0);
        String str = (String) message.A1B.get("action");
        if (str != null) {
            z = C24750yX.A0W("copy", 1, str);
        }
        Integer num = message.A1Q;
        if (num != null) {
            z2 = num.intValue() == 3;
        }
        return z || z2 || message.A2B;
    }

    public final boolean A01(Message message) {
        return A00(message) && message.A04() == C2A9.A0N && message.A1w == null;
    }

    public final boolean A02(InterfaceC164647mX interfaceC164647mX) {
        Integer num;
        C130736Db c130736Db = (C130736Db) interfaceC164647mX.B09(C1299069p.A00);
        int iIntValue = (c130736Db == null || (num = c130736Db.A01) == null) ? 0 : num.intValue();
        C0M4 c0m4 = this.A01.A00;
        c0m4.get();
        return iIntValue >= C1Vd.A00(AbstractC189258vq.A00, C1CO.A08(), 5) && C18N.A1X(C1CO.A09(c0m4), 36312956351879361L);
    }

    public final boolean A03(String str, String str2) {
        return (str == null || str.length() == 0 || str2 == null || str2.length() == 0 || !C24750yX.A0W("https://m.me/j/", 1, str2) || !C18N.A1X(C273418w.A08(this.A00), 36318990784805691L)) ? false : true;
    }
}
