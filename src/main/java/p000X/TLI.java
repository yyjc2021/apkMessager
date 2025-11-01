package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zero.sdk.fb4a.ZeroSDKServiceProvider;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TLI {
    public C0M4 A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public InterfaceC76673fl A07;

    public static final TLI A00(C45U c45u) {
        TLI tli = new TLI();
        tli.A05 = C271818c.A00(114698);
        tli.A06 = new C271918d((InterfaceC76673fl) null, 16826);
        tli.A03 = new C271918d((InterfaceC76673fl) null, 131175);
        tli.A04 = C271818c.A00(16582);
        tli.A02 = C271818c.A00(49161);
        tli.A01 = AbstractC93744aC.A0F();
        tli.A00 = AbstractC93744aC.A0G();
        tli.A07 = c45u.BBz();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tli;
    }

    public static boolean A01(TLI tli) {
        Object objA08;
        long j;
        InterfaceC78003jp interfaceC78003jp = ((ZeroSDKServiceProvider) tli.A04.get()).A00;
        if (interfaceC78003jp == null || AbstractC36438HSt.A0v(tli.A06).contains(AnonymousClass000.A00(139)) || C18N.A0Q(tli.A01).Ac7((C28051Cd) ((C28991He) AbstractC272018e.A09(tli.A07, 69206)).A01.getValue(), false)) {
            return false;
        }
        C97454hG c97454hG = (C97454hG) tli.A02.get();
        if (AbstractC93754aD.A1W(c97454hG.A00)) {
            objA08 = C1CO.A08();
            j = 36315713719314407L;
        } else {
            objA08 = (InterfaceC88924Cq) c97454hG.A01.get();
            j = 18301319504799725L;
        }
        ((MobileConfigUnsafeContext) objA08).Ac4(j);
        return AnonymousClass001.A1U(AbstractC58315T9c.A08.get(interfaceC78003jp.getState()));
    }
}
