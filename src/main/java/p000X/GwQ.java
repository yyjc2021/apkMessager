package p000X;

import android.content.Context;
import com.facebook.chatheads.view.bubble.BubbleView;
import com.facebook.messaging.business.common.activity.BusinessActivity;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class GwQ implements C4KZ {

    /* renamed from: $t */
    public final int f1947$t;
    public final Object A00;

    public GwQ(Object obj, int i) {
        this.f1947$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C4KZ
    public void CRb() {
        String str;
        switch (this.f1947$t) {
            case 0:
                FJ0 fj0 = (FJ0) this.A00;
                MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(fj0);
                if (C24750yX.areEqual(fj0.A04, migColorSchemeA0V)) {
                    return;
                }
                fj0.A04 = migColorSchemeA0V;
                FJ0.A05(fj0);
                return;
            case 1:
                C667430c c667430c = (C667430c) this.A00;
                EnumC35341fo enumC35341fo = C667430c.A0R;
                MigColorScheme migColorSchemeA0V2 = AbstractC22361AkM.A0V(c667430c);
                MigColorScheme migColorScheme = c667430c.A0D;
                if (migColorScheme == null) {
                    str = "colorScheme";
                } else {
                    if (migColorScheme.equals(migColorSchemeA0V2)) {
                        return;
                    }
                    c667430c.A0D = migColorSchemeA0V2;
                    C18P.A11(c667430c.requireView(), migColorSchemeA0V2);
                    C35521g8 c35521g8 = c667430c.A0B;
                    if (c35521g8 != null) {
                        C667430c.A02(c667430c, c35521g8.A00());
                        return;
                    }
                    str = "inboxViewData";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 2:
                BusinessActivity businessActivity = (BusinessActivity) this.A00;
                MigColorScheme migColorScheme2 = (MigColorScheme) AbstractC272018e.A07(businessActivity, 66203);
                ((C93774aF) AbstractC272018e.A05(49152)).A02(businessActivity.getWindow(), migColorScheme2);
                BusinessActivity.A1A(businessActivity.A00, businessActivity, migColorScheme2);
                return;
            case 3:
                C56319S0n c56319S0n = (C56319S0n) this.A00;
                int i = C56319S0n.A1m;
                BubbleView bubbleView = c56319S0n.A0S;
                if (bubbleView != null) {
                    BubbleView.A07((UB0) bubbleView.A0M.get(bubbleView.A07), bubbleView);
                }
                SAA saa = c56319S0n.A1J;
                if (saa != null) {
                    Context context = saa.getContext();
                    AbstractC93744aC.A17(context);
                    saa.A00.setImageDrawable(((GAV) AbstractC272018e.A07(context, 101183)).A00(EnumC34141dR.A12));
                }
                S1A s1a = c56319S0n.A1K;
                if (s1a != null) {
                    S1A.A00(s1a);
                }
                C56335S1e c56335S1e = c56319S0n.A1I;
                if (c56335S1e != null) {
                    Context context2 = c56335S1e.getContext();
                    AbstractC93744aC.A17(context2);
                    c56335S1e.A00.setImageDrawable(((GAV) AbstractC272018e.A07(context2, 101183)).A00(EnumC34141dR.A27));
                    return;
                }
                return;
            default:
                EWI ewi = (EWI) this.A00;
                ewi.A0G = (MigColorScheme) AbstractC165617oR.A0l(ewi, 66203);
                EWI.A07(ewi);
                return;
        }
    }
}
