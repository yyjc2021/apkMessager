package p000X;

import android.content.res.Resources;
import android.view.View;
import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.history.DeletionFlowFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerViewModel$reactToQuicksnap$1;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.google.common.collect.ImmutableSet;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class E55 extends C0RQ implements C08R {

    /* renamed from: $t */
    public final int f1594$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E55(int i, Object obj, Object obj2) {
        super(5);
        this.f1594$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.C08R
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) throws Resources.NotFoundException {
        String str;
        switch (this.f1594$t) {
            case 0:
                int iA01 = AnonymousClass001.A01(obj);
                int iA012 = AnonymousClass001.A01(obj2);
                int iA013 = AnonymousClass001.A01(obj3);
                int iA014 = AnonymousClass001.A01(obj4);
                int iA015 = AnonymousClass001.A01(obj5);
                JXF jxf = (JXF) this.A00;
                jxf.A01 = iA01;
                jxf.A02 = iA012;
                C08R c08r = ((C38595IRm) this.A01).A0D;
                if (c08r == null) {
                    return null;
                }
                c08r.invoke(Integer.valueOf(iA01), Integer.valueOf(iA012), Integer.valueOf(iA013), Integer.valueOf(iA014), Integer.valueOf(iA015));
                break;
            case 1:
                int iA016 = AnonymousClass001.A01(obj);
                int iA017 = AnonymousClass001.A01(obj2);
                AbstractC22352AkD.A1P(obj3);
                AbstractC22352AkD.A1P(obj4);
                AbstractC22352AkD.A1P(obj5);
                List listA0m = AbstractC12100Xa.A0m(((BRW) this.A01).A00);
                List list = (List) this.A00;
                int iMax = Math.max(iA016 - list.size(), 0);
                int iMin = Math.min(iA017 - list.size(), AnonymousClass001.A05(listA0m));
                if (iMax < listA0m.size() && iMin >= 0) {
                    AbstractC12100Xa.A0v(listA0m, new C066307b(iMax, iMin));
                    break;
                }
                break;
            case 2:
                boolean zA1U = AnonymousClass001.A1U(obj);
                boolean zA1U2 = AnonymousClass001.A1U(obj2);
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                C2JG c2jg = (C2JG) this.A01;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    try {
                        ((C120855mo) this.A00).A01(0, 0);
                    } catch (Exception e) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("Exception on scrolling to top: ");
                        sbA0k.append(e);
                        sbA0k.append(", isDataChange:");
                        sbA0k.append(zA1U);
                        sbA0k.append(", isMounted:");
                        sbA0k.append(zA1U2);
                        C18960nH.A0G("HighlightsTabComponent", sbA0k.toString());
                    }
                }
                c2jg.A02();
                break;
            case 3:
                boolean zA1U3 = AnonymousClass001.A1U(obj);
                int iA018 = AnonymousClass001.A01(obj2);
                int iA019 = AnonymousClass001.A01(obj3);
                int iA0110 = AnonymousClass001.A01(obj4);
                int iA0111 = AnonymousClass001.A01(obj5);
                DeletionFlowFragment deletionFlowFragment = (DeletionFlowFragment) this.A01;
                if (!zA1U3) {
                    AbstractC93744aC.A0O(deletionFlowFragment.A0B).flowMarkPoint(deletionFlowFragment.A01, "bulk_deletion_failed");
                    break;
                } else {
                    if (deletionFlowFragment.A02 != null) {
                        long j = deletionFlowFragment.A01;
                        int i = deletionFlowFragment.A00;
                        UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(deletionFlowFragment.A0B);
                        C24750yX.A0G(userFlowLoggerA0O, 3);
                        userFlowLoggerA0O.flowAnnotate(j, AbstractC10760Rg.A0V("e2ee_one_to_one_success_count_", i), iA019);
                        userFlowLoggerA0O.flowAnnotate(j, AbstractC10760Rg.A0V("e2ee_group_success_count_", i), iA018);
                        userFlowLoggerA0O.flowAnnotate(j, AbstractC10760Rg.A0V("open_one_to_one_success_count_", i), iA0111);
                        userFlowLoggerA0O.flowAnnotate(j, AbstractC10760Rg.A0V("open_group_success_count_", i), iA0110);
                        int size = ((AbstractCollection) this.A00).size();
                        C93834aM c93834aMA0X = AbstractC22361AkM.A0X(deletionFlowFragment);
                        View viewRequireView = deletionFlowFragment.requireView();
                        MigColorScheme migColorScheme = deletionFlowFragment.A07;
                        if (migColorScheme != null) {
                            String quantityString = AbstractC93744aC.A05(deletionFlowFragment).getQuantityString(R.plurals._name_removed__res_0x7f120105, size);
                            C24750yX.A0C(quantityString);
                            c93834aMA0X.A03(viewRequireView, migColorScheme, quantityString);
                            C34491e2 c34491e2 = deletionFlowFragment.A06;
                            if (c34491e2 != null) {
                                C37311jI c37311jI = c34491e2.A0S;
                                c37311jI.A02.clear();
                                C37311jI.A01(c37311jI);
                            }
                            deletionFlowFragment.A00++;
                            break;
                        } else {
                            str = "colorScheme";
                        }
                    } else {
                        str = "fbUserSession";
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
            case 4:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                C25133Br0 c25133Br0 = (C25133Br0) this.A01;
                long j2 = C25133Br0.A0D;
                AbstractC22356AkH.A1U(c25133Br0.A05.A06, false);
                ((C2JG) this.A00).A05(C22690Apq.A01(c25133Br0, 13));
                break;
            case 5:
                String str2 = (String) obj;
                String str3 = (String) obj2;
                String str4 = (String) obj3;
                float fA00 = C18N.A00(obj4);
                float fA002 = C18N.A00(obj5);
                AbstractC93764aE.A13(str2, str3, str4);
                MsgrQuicksnapViewerFragment msgrQuicksnapViewerFragment = (MsgrQuicksnapViewerFragment) this.A01;
                ((QP3) AbstractC272018e.A05(82756)).A00(msgrQuicksnapViewerFragment.requireContext());
                C27161Cps c27161Cps = msgrQuicksnapViewerFragment.A05;
                if (c27161Cps != null) {
                    C27161Cps.A00(c27161Cps, C24750yX.A07(str4), fA00, fA002);
                }
                C23083Awo c23083Awo = (C23083Awo) msgrQuicksnapViewerFragment.A0P.getValue();
                AbstractC42681u7.A02(null, null, new MsgrQuicksnapViewerViewModel$reactToQuicksnap$1(c23083Awo, str2, str3, str4, null), ViewModelKt.getViewModelScope(c23083Awo), 3);
                ((C27844D9j) C273418w.A0D(msgrQuicksnapViewerFragment.A0K)).A03(MsgrQuicksnapViewerFragment.A08((C23934BRl) this.A00));
                break;
            case 6:
                boolean zA1U4 = AnonymousClass001.A1U(obj);
                AbstractC22352AkD.A1P(obj2);
                AbstractC22352AkD.A1P(obj3);
                AbstractC22352AkD.A1P(obj4);
                AbstractC22352AkD.A1P(obj5);
                AbstractC35411fv.A03(((C463622e) this.A01).A02, false);
                FNi fNi = zA1U4 ? FNi.SUCCESS : FNi.FAILURE;
                Iterator<E> it = ((ImmutableSet) this.A00).iterator();
                while (it.hasNext()) {
                    GS7.A00.A03(fNi, EnumC680638i.DELETE, AbstractC165617oR.A0j((ThreadKey) it.next()));
                }
                break;
            case 7:
                AbstractC22361AkM.A1P(obj3, obj4, obj5);
                if (AbstractC165627oS.A1Y((C2JG) this.A00)) {
                    ((C40907JXk) this.A01).A01((short) 2);
                    break;
                }
                break;
            default:
                AbstractC22352AkD.A1P(obj);
                AbstractC22352AkD.A1P(obj2);
                AbstractC22352AkD.A1P(obj3);
                int iA0112 = AnonymousClass001.A01(obj4);
                AbstractC22352AkD.A1P(obj5);
                INV inv = (INV) this.A01;
                if (iA0112 >= 0) {
                    AbstractC22353AkE.A1V(inv.A06, iA0112);
                    break;
                }
                break;
        }
        return C0Es.A00;
    }
}
