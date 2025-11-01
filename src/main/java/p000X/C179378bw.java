package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import java.util.List;

/* renamed from: X.8bw */
/* loaded from: classes5.dex */
public final class C179378bw implements InterfaceC22171Agz {
    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, final FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        AIGeneratedMetadata aIGeneratedMetadata;
        List list;
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(c181488gO, 2);
        C24750yX.A0G(interfaceC187048r6, 3);
        Message message = c181488gO.A03;
        Integer numA00 = C83V.A00((message == null || (aIGeneratedMetadata = message.A0n) == null || (list = aIGeneratedMetadata.A00) == null) ? null : (String) AbstractC12100Xa.A0V(list));
        if (numA00 == null) {
            return new C479929i();
        }
        final MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
        final int iIntValue = numA00.intValue();
        final boolean z = c181488gO.A0a;
        return new C1H4(fbUserSession, migColorSchemeA0m, iIntValue, z) { // from class: X.9N0
            public final int A00;
            public final FbUserSession A01;
            public final MigColorScheme A02;
            public final boolean A03;

            {
                this.A01 = fbUserSession;
                this.A02 = migColorSchemeA0m;
                this.A00 = iIntValue;
                this.A03 = z;
            }

            @Override // p000X.C1H4
            public C1GB render(C479229a c479229a) {
                C29X c29xA0S;
                long jA05;
                Integer num;
                C24750yX.A0G(c479229a, 0);
                C41681s6 c41681s62 = c479229a.A06;
                C2HE c2heA05 = C2H9.A05(c41681s62, 0);
                c2heA05.A2p(this.A02);
                c2heA05.A2v(false);
                c2heA05.A2h(this.A00);
                c2heA05.A2W();
                c2heA05.A2V();
                c2heA05.A0G();
                C2H9 c2h9A2N = c2heA05.A2N();
                C29Y c29y = C29X.A02;
                if (this.A03) {
                    c29xA0S = AbstractC165637oT.A0S(null, C0RG.A00, C28u.FLEX_END);
                    jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190009);
                    num = C0RG.A0B;
                } else {
                    c29xA0S = AbstractC165637oT.A0S(null, C0RG.A00, C28u.FLEX_START);
                    jA05 = AbstractC480029j.A05(c479229a, C01882._name_removed__res_0x7f190043);
                    num = C0RG.A09;
                }
                return AbstractC165647oU.A0O(c2h9A2N, c41681s62, c29xA0S, AbstractC165607oQ.A0s(num, 0, jA05));
            }
        };
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 1);
        return C118395hd.A01(c181488gO.A03);
    }
}
