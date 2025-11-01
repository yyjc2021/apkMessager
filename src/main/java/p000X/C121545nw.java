package p000X;

import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.interstitial.triggers.InterstitialTriggerContext;
import com.facebook.quickpromotion.model.QuickPromotionDefinition;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.regex.Matcher;
import redex.C$StoreFenceHelper;

/* renamed from: X.5nw */
/* loaded from: classes4.dex */
public final class C121545nw implements InterfaceC163827l7 {
    public static final C124745u3 A00(ImmutableSet immutableSet, String str) {
        C159147d9 c159147d9;
        String str2;
        if (str != null && str.length() != 0) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            Matcher matcher = AbstractC157667aQ.A00.matcher(str);
            while (matcher.find()) {
                hashSetA0x.add(matcher.group(1));
            }
            if (!hashSetA0x.isEmpty()) {
                if (immutableSet.isEmpty()) {
                    c159147d9 = new C159147d9();
                    c159147d9.A00 = "failingParameters";
                    c159147d9.A01 = hashSetA0x;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    str2 = "missing_context_to_sub_dynamic_params";
                } else {
                    hashSetA0x.removeAll(immutableSet);
                    if (!hashSetA0x.isEmpty()) {
                        c159147d9 = new C159147d9();
                        c159147d9.A00 = "failingParameters";
                        c159147d9.A01 = hashSetA0x;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        str2 = "leftover_dynamic_params_not_subbed";
                    }
                }
                return AbstractC124735u2.A02(c159147d9, str2);
            }
        }
        return AbstractC124735u2.A00();
    }

    @Override // p000X.InterfaceC163827l7
    public C124745u3 A8t(C121415nj c121415nj, C119195jf c119195jf) {
        ImmutableSet immutableSet;
        C7QK c7qk;
        C124865uH c124865uH;
        InterstitialTriggerContext interstitialTriggerContext;
        boolean zA0Q = C24750yX.A0Q(0, c119195jf, c121415nj);
        ImmutableSet immutableSet2 = c121415nj.A0I;
        C24750yX.A0G(immutableSet2, 0);
        InterstitialTrigger interstitialTrigger = (InterstitialTrigger) AbstractC12100Xa.A0O(immutableSet2);
        if (interstitialTrigger == null || (interstitialTriggerContext = interstitialTrigger.A01) == null) {
            immutableSet = RegularImmutableSet.A05;
            C24750yX.A0C(immutableSet);
            c7qk = new C7QK();
            c7qk.A01 = false;
        } else {
            Set setKeySet = interstitialTriggerContext.A00.keySet();
            C24750yX.A0C(setKeySet);
            immutableSet = (ImmutableSet) setKeySet;
            C24750yX.A0G(immutableSet, 0);
            c7qk = new C7QK();
            c7qk.A01 = zA0Q;
        }
        c7qk.A00 = immutableSet;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (c7qk.A01 && (c124865uH = (C124865uH) c119195jf.A03.getValue()) != null) {
            ImmutableSet immutableSet3 = c7qk.A00;
            QuickPromotionDefinition.Creative creative = c124865uH.A00;
            Iterator it = AbstractC16250gj.A1H(creative.title, creative.content).iterator();
            while (it.hasNext()) {
                C124745u3 c124745u3A00 = A00(immutableSet3, AnonymousClass001.A0h(it));
                if (!c124745u3A00.A07) {
                    return c124745u3A00;
                }
            }
            for (InterfaceC136636aq interfaceC136636aq : AbstractC16250gj.A1H((InterfaceC136636aq) c124865uH.A02.getValue(), (InterfaceC136636aq) c124865uH.A03.getValue())) {
                if (interfaceC136636aq != null) {
                    QuickPromotionDefinition.Action action = ((C124875uI) interfaceC136636aq).A00;
                    Iterator it2 = AbstractC16250gj.A1H(action.title, action.url).iterator();
                    while (it2.hasNext()) {
                        C124745u3 c124745u3A002 = A00(immutableSet3, AnonymousClass001.A0h(it2));
                        if (!c124745u3A002.A07) {
                            return c124745u3A002;
                        }
                    }
                }
            }
        }
        return AbstractC124735u2.A00();
    }

    @Override // p000X.InterfaceC163827l7
    public String DLX() {
        return "client_parameters";
    }
}
