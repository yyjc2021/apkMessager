package p000X;

import android.content.Context;
import redex.C$StoreFenceHelper;

/* renamed from: X.JHo, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40521JHo {
    public static final void A00(Context context, AnonymousClass473 anonymousClass473, InterfaceC44492KxZ interfaceC44492KxZ, InterfaceC44495Kxc interfaceC44495Kxc, C40971Ja0 c40971Ja0) {
        C24750yX.A0G(anonymousClass473, 1);
        C43984Kob c43984KobA00 = C43984Kob.A00(interfaceC44492KxZ, 7);
        C40524JHr c40524JHr = C39658Ism.A0B;
        C39663Isr c39663Isr = new C39663Isr(anonymousClass473, C0RG.A0N, 48);
        c39663Isr.A00 = anonymousClass473;
        c39663Isr.A01 = c40971Ja0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (c40524JHr) {
            JV4 jv4 = AbstractC39659Isn.A02;
            AnonymousClass473 anonymousClass4732 = c39663Isr.A00;
            C39658Ism c39658Ism = new C39658Ism(context, anonymousClass4732);
            c39658Ism.A07 = c39663Isr;
            c39658Ism.A09 = c43984KobA00;
            c39658Ism.A00 = EnumC39955Ixc.A02;
            C40971Ja0 c40971Ja02 = c39663Isr.A01;
            c39658Ism.A04 = new C41862Jqi(anonymousClass4732, c40971Ja02);
            c39658Ism.A05 = new C42017Jtt(c40971Ja02);
            c39658Ism.A01 = AbstractC33121bL.A05("IMPLEMENTATION").A00;
            c39658Ism.A0A = AbstractC33121bL.A05("IMPLEMENTATION").A03;
            c39658Ism.A08 = AnonymousClass016.A00(C0RG.A0C, C43764Kkm.A00(anonymousClass4732, context, c39658Ism, 48));
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            jv4.A00(interfaceC44495Kxc, c39658Ism);
        }
    }
}
