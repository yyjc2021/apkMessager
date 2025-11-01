package p000X;

import com.facebook.payments.currency.CurrencyAmount;
import com.facebook.payments.p2p.logging.P2pPaymentsLoggingExtraData;
import com.facebook.user.model.User;
import com.google.common.base.Predicates;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JVp */
/* loaded from: classes8.dex */
public final class C40863JVp {
    public final C6UO A00 = AbstractC36440HSv.A0Q();

    public N2Z A00(C40972Ja1 c40972Ja1) {
        String str = null;
        String str2 = null;
        MLA mla = MLA.A04;
        String str3 = c40972Ja1.A0K;
        C45908LmE c45908LmE = c40972Ja1.A08;
        String strA0m = c45908LmE == null ? null : c45908LmE.A0m();
        String str4 = c40972Ja1.A0J;
        CurrencyAmount currencyAmount = c40972Ja1.A04;
        ImmutableList immutableListCopyOf = ImmutableList.copyOf(AbstractC53412Zr.A00(Predicates.ObjectPredicate.NOT_NULL, AbstractC53412Zr.A01(new KJ7(this, 9), c40972Ja1.A0E)));
        P2pPaymentsLoggingExtraData p2pPaymentsLoggingExtraData = c40972Ja1.A05;
        Long l = c40972Ja1.A0G;
        Long l2 = l != null ? l : null;
        User user = c40972Ja1.A0B;
        if (user == null) {
            user = c40972Ja1.A0A;
            str = user != null ? c40972Ja1.A0H : null;
            return new N2Z(currencyAmount, mla, p2pPaymentsLoggingExtraData, immutableListCopyOf, l2, str4, str3, str, str, str2, strA0m, null, null);
        }
        str = c40972Ja1.A0H;
        str2 = user.A17;
        return new N2Z(currencyAmount, mla, p2pPaymentsLoggingExtraData, immutableListCopyOf, l2, str4, str3, str, str, str2, strA0m, null, null);
    }
}
