package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.reactions.M4MessageReactionsReactorsFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6Uf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C134836Uf extends C79Z implements InterfaceC21989Adm {
    public final FbUserSession A00;
    public final InterfaceC162517ir A01;
    public final EAJ A02;
    public final InterfaceC163717ku A03;
    public final InterfaceC162607j0 A04;
    public final InterfaceC1519378y A05;

    public C134836Uf(FbUserSession fbUserSession, InterfaceC163697ks interfaceC163697ks, InterfaceC162517ir interfaceC162517ir, EAJ eaj, InterfaceC163717ku interfaceC163717ku, InterfaceC162607j0 interfaceC162607j0, InterfaceC1519378y interfaceC1519378y) {
        this.A04 = interfaceC162607j0;
        this.A03 = interfaceC163717ku;
        this.A02 = eaj;
        this.A01 = interfaceC162517ir;
        this.A05 = interfaceC1519378y;
        this.A00 = fbUserSession;
        interfaceC163697ks.Cm5(this);
    }

    @Override // p000X.InterfaceC21989Adm
    public void CO2(C181488gO c181488gO, Capabilities capabilities) {
        ImmutableList immutableList;
        ThreadSummary threadSummaryA00 = InterfaceC1519378y.A00(this.A05);
        Integer numValueOf = (threadSummaryA00 == null || (immutableList = threadSummaryA00.A1B) == null) ? null : Integer.valueOf(immutableList.size());
        if (C2TH.A0C(threadSummaryA00)) {
            return;
        }
        C138236df c138236df = (C138236df) AbstractC29061Hl.A06(this.A00, 67155);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        c138236df.A02(EnumC125845w6.A0E, null, message);
        C0X0 childFragmentManager = this.A03.getChildFragmentManager();
        if (childFragmentManager.A0a("message_reactions_reactors_dialog_fragment") == null) {
            ThreadSummary threadSummary = c181488gO.A05;
            InterfaceC187048r6 interfaceC187048r6BJM = this.A02.BJM();
            MigColorScheme migColorSchemeB0P = interfaceC187048r6BJM.B0P();
            M4MessageReactionsReactorsFragment m4MessageReactionsReactorsFragment = new M4MessageReactionsReactorsFragment();
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("message_key", message);
            bundleA0G.putParcelable("thread_summary", threadSummary);
            if (numValueOf != null) {
                bundleA0G.putInt("group_size", numValueOf.intValue());
            }
            bundleA0G.putBoolean("hide_all_tab", false);
            bundleA0G.putBoolean("should_not_sort_reaction", false);
            bundleA0G.putBoolean("hide_all_tab", false);
            bundleA0G.putParcelable("color_scheme", migColorSchemeB0P);
            bundleA0G.putParcelable("thread_capability", capabilities);
            m4MessageReactionsReactorsFragment.A0K = interfaceC187048r6BJM.BIk();
            m4MessageReactionsReactorsFragment.setArguments(bundleA0G);
            m4MessageReactionsReactorsFragment.A0x(childFragmentManager, "message_reactions_reactors_dialog_fragment");
        }
    }
}
