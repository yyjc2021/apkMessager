package p000X;

import android.content.Context;
import com.facebook.inject.FbInjector;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KF8 implements InterfaceC44318Kud {
    public final Context A00 = FbInjector.A00();
    public final JOM A02 = (JOM) AbstractC272018e.A05(114939);
    public final C0M4 A01 = AbstractC93744aC.A0G();

    public ImmutableList A00(P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C4GG it = p2pPaymentConfig.A02().iterator();
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            if (!strA0h.equals("SEND") || p2pPaymentData.A06.size() == 1) {
                builderA0x.add((Object) strA0h);
            }
        }
        ImmutableList immutableListBuild = builderA0x.build();
        if (immutableListBuild.size() == 0) {
            C18N.A0I(this.A01).DBI("DefaultP2PFlowViewConfiguration", "No buttons will be displayed on P2P send screen");
        }
        return immutableListBuild;
    }

    @Override // p000X.InterfaceC44318Kud
    public void BTy(JB6 jb6, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        jb6.A05(2, 2);
        ImmutableList immutableListA00 = A00(p2pPaymentConfig, p2pPaymentData);
        boolean zContains = immutableListA00.contains("SEND");
        boolean zContains2 = immutableListA00.contains("REQUEST");
        int i = zContains ? 2132029985 : 2132029983;
        if (!zContains2) {
            i = 2132029984;
        }
        jb6.A04(i);
    }
}
