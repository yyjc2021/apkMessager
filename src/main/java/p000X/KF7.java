package p000X;

import android.view.LayoutInflater;
import android.view.View;
import com.facebook.orca.R$layout.C01932;
import com.facebook.payments.p2p.datamodel.GeneralP2pPaymentCustomConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentConfig;
import com.facebook.payments.p2p.datamodel.P2pPaymentData;
import com.facebook.payments.p2p.interfaces.P2pPaymentCustomConfig;
import com.facebook.payments.p2p.messenger.core.p091ui.MessengerPayTitleView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes8.dex */
public final class KF7 implements InterfaceC44318Kud {
    public final KF8 A00 = (KF8) AbstractC272018e.A05(114938);

    @Override // p000X.InterfaceC44318Kud
    public void BTy(JB6 jb6, P2pPaymentConfig p2pPaymentConfig, P2pPaymentData p2pPaymentData) {
        View viewA0C;
        InterfaceC44595KzF interfaceC44595KzF;
        ImmutableList immutableList;
        jb6.A05(18, 26);
        boolean z = jb6 instanceof C37355Hod;
        if (z) {
            C37355Hod c37355Hod = (C37355Hod) jb6;
            viewA0C = ECF.A0C(LayoutInflater.from(c37355Hod.A02()), ((K27) c37355Hod.A0B).A09, C01932._name_removed__res_0x7f1e0431);
            interfaceC44595KzF = c37355Hod.A0B;
        } else {
            C37354Hoc c37354Hoc = (C37354Hoc) jb6;
            InterfaceC44595KzF interfaceC44595KzF2 = c37354Hoc.A02;
            viewA0C = ECF.A0C(ECH.A06(((K27) interfaceC44595KzF2).A09), ((K27) interfaceC44595KzF2).A09, C01932._name_removed__res_0x7f1e0431);
            C37244Hle c37244Hle = new C37244Hle(-2, -2);
            c37244Hle.A00 = 8388627;
            if (viewA0C != null) {
                viewA0C.setLayoutParams(c37244Hle);
            }
            interfaceC44595KzF = c37354Hoc.A02;
        }
        interfaceC44595KzF.Cy6(viewA0C);
        View view = ((K27) (z ? ((C37355Hod) jb6).A0B : ((C37354Hoc) jb6).A02)).A06;
        C06D.A02(view);
        MessengerPayTitleView messengerPayTitleView = (MessengerPayTitleView) view;
        ImmutableList immutableListA00 = this.A00.A00(p2pPaymentConfig, p2pPaymentData);
        P2pPaymentCustomConfig p2pPaymentCustomConfig = p2pPaymentConfig.A09;
        if ((p2pPaymentCustomConfig instanceof GeneralP2pPaymentCustomConfig) && (immutableList = ((GeneralP2pPaymentCustomConfig) p2pPaymentCustomConfig).A06) != null) {
            ImmutableList.Builder builder = ImmutableList.builder();
            C4GG it = immutableListA00.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (immutableList.contains(next)) {
                    builder.add(next);
                }
            }
            immutableListA00 = builder.build();
        }
        boolean zContains = immutableListA00.contains("SEND");
        boolean zContains2 = immutableListA00.contains("REQUEST");
        int i = zContains ? 2132029985 : 2132029983;
        if (!zContains2) {
            i = 2132029984;
        }
        messengerPayTitleView.A00.setText(i);
    }
}
