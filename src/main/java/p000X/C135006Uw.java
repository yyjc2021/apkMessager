package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;

/* renamed from: X.6Uw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135006Uw implements InterfaceC22117Afz {
    public InterfaceC187048r6 A00;
    public final C273418w A01 = C273518x.A00(68283);
    public final C273418w A02 = C273318u.A00(68575);
    public final C273418w A03 = C273518x.A00(68126);
    public final InterfaceC163717ku A04;
    public final InterfaceC164577mQ A05;
    public final InterfaceC162597iz A06;

    public C135006Uw(InterfaceC163717ku interfaceC163717ku, InterfaceC164577mQ interfaceC164577mQ, InterfaceC162597iz interfaceC162597iz) {
        this.A04 = interfaceC163717ku;
        this.A05 = interfaceC164577mQ;
        this.A06 = interfaceC162597iz;
    }

    @Override // p000X.InterfaceC22117Afz
    public void CJp(ImageAttachmentData imageAttachmentData, C181488gO c181488gO) {
        boolean zA0V = C24750yX.A0V(c181488gO, imageAttachmentData);
        C2A9 c2a9A00 = c181488gO.A00();
        C24750yX.A0C(c2a9A00);
        C0X0 childFragmentManager = this.A04.getChildFragmentManager();
        if (C0A8.A01(childFragmentManager)) {
            InterfaceC164577mQ interfaceC164577mQ = this.A05;
            if (interfaceC164577mQ.BZB()) {
                return;
            }
            AbstractC156157Ub abstractC156157Ub = AbstractC156157Ub.$redex_init_class;
            int iOrdinal = c2a9A00.ordinal();
            if (iOrdinal == 28 || iOrdinal == 29) {
                return;
            }
            ThreadSummary threadSummary = c181488gO.A05;
            if (threadSummary != null && C2TH.A07(threadSummary)) {
                C8YU c8yu = c181488gO.A04;
                if (!c8yu.A02(AbstractC165597oP.A00(27))) {
                    ThreadKey threadKey = threadSummary.A0i;
                    C24750yX.A0C(threadKey);
                    C273418w.A0G(this.A03);
                    C118315hS.A08(zA0V ? 1 : 0, 142, threadKey.A04);
                    C273418w.A0G(this.A02);
                    C157627aL.A00(childFragmentManager, threadKey, c8yu.A01("thread_entrypoint", ""));
                    return;
                }
            }
            Message message = c181488gO.A03;
            ((C134986Uu) C273418w.A0D(this.A01)).A01("Click on image");
            if (message.A0A != null && !C2A7.A0E(message)) {
                this.A06.CAT(null, null, c181488gO);
                return;
            }
            ((C138236df) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 67155)).A02(EnumC125845w6.A03, null, message);
            InterfaceC187048r6 interfaceC187048r6 = this.A00;
            if (interfaceC187048r6 != null) {
                interfaceC164577mQ.D5T(interfaceC187048r6);
            }
            interfaceC164577mQ.Cfi(imageAttachmentData, message);
        }
    }

    @Override // p000X.InterfaceC22117Afz
    public void D5N(InterfaceC187048r6 interfaceC187048r6) {
        this.A00 = interfaceC187048r6;
    }
}
