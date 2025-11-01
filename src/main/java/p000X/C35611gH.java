package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;

/* renamed from: X.1gH */
/* loaded from: classes2.dex */
public final class C35611gH {
    public final /* synthetic */ C35541gA A00;

    public C35611gH(C35541gA c35541gA) {
        this.A00 = c35541gA;
    }

    public final void A00(String str, String str2) {
        C24750yX.A0G(str2, 1);
        C35541gA c35541gA = this.A00;
        C02M.A05(AbstractC10760Rg.A0y("InboxLoaderCoordinator.onItemsChanged (finderKey=", str, ", reason=", str2, ')'), -390918602);
        try {
            C35651gL c35651gL = c35541gA.A01;
            if (c35651gL == null) {
                C24750yX.A0O("itemSupplierPluginLifecycle");
                throw C0RU.createAndThrow();
            }
            if (!c35651gL.A02) {
                C18960nH.A0F(C35541gA.__redex_internal_original_name, AbstractC10760Rg.A0Z("requestUpdateList was called while not subscribed. Reason: ", str2));
            } else if (c35541gA.A0K) {
                C35541gA.A00(c35541gA, str, str2);
            } else {
                c35541gA.A0E.A00.get();
                C18960nH.A0F(C35541gA.__redex_internal_original_name, "schedule requestUpdateList via CPC");
                C64Y c64y = new Runnable() { // from class: X.64Y
                    public static final String __redex_internal_original_name = "InboxLoaderCoordinator$requestUpdateList$requestUpdateListRunnable$1";
                    public final /* synthetic */ String A01;
                    public final /* synthetic */ String A02;

                    public C64Y(String str3, String str22) {
                        str = str3;
                        str = str22;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C35541gA.A00(c35541gA, str, str);
                    }
                };
                C1IT c1it = (C1IT) C272118f.A01(67028);
                C1I7 c1i7 = (C1I7) C273318u.A05(c35541gA.A06, 67032);
                c1i7.A01 = c64y;
                c1i7.A03("InboxUpdateList");
                c1i7.A02(ServerW3CShippingAddressConstants.DEFAULT);
                c1it.A03(c1i7.A01(), "KeepExisting");
            }
            C02M.A00(-480702876);
        } catch (Throwable th) {
            C02M.A00(-414261891);
            throw th;
        }
    }
}
