package p000X;

import android.content.Context;
import com.facebook.user.model.User;

/* renamed from: X.Jqb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41856Jqb {
    public Context A00;
    public C0NH A01;
    public C1D3 A02;
    public InterfaceC17960lN A03;
    public String A04;

    public static String A00(C41856Jqb c41856Jqb, C40972Ja1 c40972Ja1) {
        if (c40972Ja1.A0B == null) {
            c41856Jqb.A01.DBR("IndividualPaymentBubbleTextHelper", "Unexpected null amount in getAmountText");
            return "";
        }
        return c40972Ja1.A04.A03(C0RG.A0C, c41856Jqb.A02.A04());
    }

    public static String A01(C41856Jqb c41856Jqb, C40972Ja1 c40972Ja1) {
        User user = c40972Ja1.A0B;
        if (user == null) {
            c41856Jqb.A01.DBR("IndividualPaymentBubbleTextHelper", "Unexpected null sender in getProviderInfoText");
            return "";
        }
        String strA00 = A00(c41856Jqb, c40972Ja1);
        String str = c40972Ja1.A0L;
        return c41856Jqb.A00.getString(2132030158, user.A0a.toString(), strA00, str);
    }

    public static boolean A02(C41856Jqb c41856Jqb, C40972Ja1 c40972Ja1) {
        if (c40972Ja1.A01 != EnumC56804SWm.PENDING_RECIPIENT_NUX) {
            return false;
        }
        User user = c40972Ja1.A0B;
        if (user != null) {
            return !user.A17.equals(c41856Jqb.A04);
        }
        c41856Jqb.A01.DBR("IndividualPaymentBubbleTextHelper", "Unexpected null sender in isViewerSender");
        return true;
    }
}
