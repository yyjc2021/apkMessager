package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.inboxads.plugins.inboxads.itemsupplier.InboxAdsItemSupplierImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.Iterator;
import java.util.Set;

/* renamed from: X.23b */
/* loaded from: classes2.dex */
public final class C465523b {
    public boolean A00;
    public boolean A01;
    public final FbUserSession A02;
    public final C273418w A03;
    public final Set A04;
    public final Set A05;

    public C465523b(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A02 = fbUserSession;
        this.A03 = C273518x.A00(65892);
        this.A04 = new C06G();
        this.A05 = new C06G();
    }

    public static final void A00(C465523b c465523b) {
        C37011il c37011il;
        boolean zA02 = c465523b.A02();
        Iterator it = c465523b.A05.iterator();
        while (it.hasNext()) {
            AnonymousClass280 anonymousClass280 = ((AnonymousClass281) it.next()).A00;
            if (anonymousClass280.A02 != null && !zA02 && (c37011il = anonymousClass280.A03) != null) {
                InboxAdsItemSupplierImplementation.A00(c37011il.A00, c37011il.A01, "visibility changed");
            }
        }
    }

    public final void A01(long j) {
        Set set = this.A04;
        Long lValueOf = Long.valueOf(j);
        if (set.contains(lValueOf)) {
            return;
        }
        set.add(lValueOf);
        if (set.size() > 1) {
            ((C36831iR) C273418w.A0D(this.A03)).A08(C0RG.A1G, "", AbstractC10760Rg.A0V("2+ ads are added and tracked in OnScreenManager. #ads=", set.size()));
        }
        A00(this);
    }

    public final boolean A02() {
        if (this.A00) {
            this.A04.isEmpty();
            if (!r0.isEmpty()) {
                return true;
            }
        }
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36310731572708641L) && this.A01;
    }
}
