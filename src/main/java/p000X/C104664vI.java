package p000X;

import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.payments.dcp.xapp.controller.coro.PurchaseHistoryControllerCoro;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: X.4vI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C104664vI extends AbstractC22714AqG {
    public final InAppPurchasesPrefetchCacheCoro A00;
    public final PurchaseHistoryControllerCoro A01;
    public final C104654vH A02;
    public final EAO A03;
    public final C4D0 A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C104664vI(InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro, PurchaseHistoryControllerCoro purchaseHistoryControllerCoro, C104654vH c104654vH, C104634vF c104634vF, EAO eao, C4D0 c4d0) {
        super(c104634vF);
        C24750yX.A0G(c4d0, 1);
        this.A04 = c4d0;
        this.A00 = inAppPurchasesPrefetchCacheCoro;
        this.A01 = purchaseHistoryControllerCoro;
        this.A03 = eao;
        this.A02 = c104654vH;
    }

    public static final Object A00(NGU ngu, EnumC46557MFk enumC46557MFk, C104664vI c104664vI, String str, InterfaceC09350Kg interfaceC09350Kg) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0PP.A01;
        C0PP c0pp = new C0PP(C0AV.A02(interfaceC09350Kg));
        c104664vI.A01.A02(ngu, enumC46557MFk, str, new C29977E3s(c0pp, 22));
        return c0pp.A00();
    }
}
