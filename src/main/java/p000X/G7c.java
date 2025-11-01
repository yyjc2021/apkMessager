package p000X;

/* loaded from: classes7.dex */
public final class G7c {
    public final C273418w A00 = AbstractC93734aB.A0X();

    /* JADX WARN: Removed duplicated region for block: B:58:0x007a A[PHI: r0
      0x007a: PHI (r0v14 int) = (r0v13 int), (r0v15 int) binds: [B:46:0x002e, B:49:0x0033] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A00(Integer num, Integer num2, Long l, String str, long j) {
        int i;
        C24750yX.A0G(num, 3);
        C24750yX.A0G(num2, 4);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "business_notification_message_controller_action");
        int iIntValue = num.intValue();
        if (iIntValue != 4) {
            i = 2;
            if (iIntValue != 2) {
                i = 3;
                if (iIntValue != 3) {
                    i = Integer.MIN_VALUE;
                }
            }
        } else {
            i = 4;
        }
        int iIntValue2 = num2.intValue();
        int i2 = 1;
        if (iIntValue2 != 1) {
            i2 = 2;
            if (iIntValue2 != 0) {
                int i3 = 3;
                if (iIntValue2 != 3) {
                    i3 = 4;
                    if (iIntValue2 != 2) {
                        i2 = iIntValue2 != 4 ? Integer.MIN_VALUE : i3;
                    }
                }
            } else {
                i2 = 0;
            }
        }
        if (!c62112rgA0A.isSampled() || i2 == Integer.MIN_VALUE || i == Integer.MIN_VALUE) {
            return;
        }
        EQ8 eq8 = new EQ8();
        eq8.A06("id", Long.valueOf(j));
        c62112rgA0A.A7h(eq8, "page");
        EQ9 eq9 = new EQ9();
        eq9.A07("id", str);
        c62112rgA0A.A7h(eq9, "thread");
        C62112rg.A07(c62112rgA0A, "entry_point", i);
        C62112rg.A07(c62112rgA0A, "action_type", i2);
        c62112rgA0A.A6X(AbstractC93724aA.A00(1657), l);
        c62112rgA0A.Beo();
    }
}
