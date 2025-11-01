package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import redex.C$StoreFenceHelper;

/* renamed from: X.8aZ */
/* loaded from: classes5.dex */
public final class C178648aZ implements InterfaceC22171Agz {
    public C9YH A00;

    public static final C9YH A00(C181488gO c181488gO) {
        C183648ka c183648ka = (C183648ka) c181488gO.A04.A00(C183648ka.class);
        AbstractC198739aD abstractC198739aD = c183648ka != null ? c183648ka.A00 : null;
        if (abstractC198739aD instanceof C197479Rv) {
            return (C9YH) ((C197479Rv) abstractC198739aD).A00.get(c181488gO.A03.A1f);
        }
        return null;
    }

    @Override // p000X.InterfaceC22171Agz
    public C1GB ALE(C0X0 c0x0, FbUserSession fbUserSession, C41681s6 c41681s6, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C181488gO c181488gO) {
        Integer num;
        ThreadKey threadKey;
        C24750yX.A0G(c41681s6, 0);
        AbstractC93764aE.A0j(1, fbUserSession, c181488gO, interfaceC187048r6);
        C272118f.A01(68275);
        Message message = c181488gO.A03;
        C24750yX.A0B(message);
        InterfaceC36394HQt interfaceC36394HQtA00 = C8Z8.A00(message);
        C9YH c9yhA00 = A00(c181488gO);
        C9YH c9yhA002 = A00(c181488gO);
        boolean zA1W = C18O.A1W(c9yhA002, C9YH.A02);
        if (c9yhA002 != this.A00) {
            if (c9yhA002 == C9YH.A06) {
                num = C0RG.A0Y;
            } else if (c9yhA002 == C9YH.A05) {
                num = C0RG.A0u;
            } else if (c9yhA002 == C9YH.A04) {
                num = C0RG.A1G;
            } else if (zA1W) {
                num = C0RG.A1O;
            }
            this.A00 = A00(c181488gO);
            C271918d c271918dA00 = C271918d.A00(69321);
            ThreadSummary threadSummary = c181488gO.A05;
            if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                c271918dA00.get();
                A2F.A00(fbUserSession, threadKey, num);
            }
        }
        boolean z = c181488gO.A0a;
        boolean zBS0 = interfaceC36394HQtA00.BS0(message);
        C22534AnD c22534AnD = new C22534AnD(18, c41681s6, fbUserSession, c9yhA00, this, c181488gO);
        C195869Lh c195869Lh = new C195869Lh();
        c195869Lh.A00 = interfaceC187048r6;
        c195869Lh.A04 = z;
        c195869Lh.A01 = c9yhA00;
        c195869Lh.A03 = zBS0;
        c195869Lh.A05 = true;
        c195869Lh.A02 = c22534AnD;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c195869Lh;
    }

    @Override // p000X.InterfaceC22171Agz
    public void BgH(FbUserSession fbUserSession, C181488gO c181488gO) {
    }

    @Override // p000X.InterfaceC22171Agz
    public boolean D8m(FbUserSession fbUserSession, C181488gO c181488gO) {
        C24750yX.A0G(c181488gO, 1);
        return c181488gO.A04.A02("translation_message_nux_eligibility");
    }
}
