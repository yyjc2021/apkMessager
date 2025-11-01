package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.marketplace.banner.messagingcommerce.MarkAsShippedShipmentDetailsFragment;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.payments.p2m.logging.McomThreadIds;

/* renamed from: X.6WP */
/* loaded from: classes4.dex */
public final class C6WP extends AbstractC1518678r {
    public C0X0 A00;
    public ThreadSummary A01;
    public String A02;
    public InterfaceC76673fl A03;
    public final Context A04 = (Context) AbstractC272018e.A09(null, 66026);
    public final C0M4 A07 = new C271918d((InterfaceC76673fl) null, 69316);
    public final C0M4 A06 = new C271818c(115349);
    public final C0M4 A08 = new C271818c(16421);
    public final C0M4 A05 = new C271918d((InterfaceC76673fl) null, 68401);

    public C6WP(C45U c45u) {
        this.A03 = c45u.BBz();
    }

    @Override // p000X.InterfaceC164787ml
    public int BK5() {
        C1BN.A0G(AbstractC272018e.A09(this.A03, 65552));
        return C18N.A1X(C1CO.A08(), 36311100928494317L) ? 2132025212 : 2132025189;
    }

    @Override // p000X.InterfaceC164787ml
    public String BLV() {
        return "MARK_AS_SHIPPED";
    }

    @Override // p000X.InterfaceC164787ml
    public void Cgy(FbUserSession fbUserSession, Context context) throws NumberFormatException {
        String str;
        int i;
        HT4 ht4A0J;
        C58462jc c58462jc = super.A00;
        C58462jc c58462jc2 = super.A01;
        if (c58462jc == null || c58462jc2 == null) {
            return;
        }
        String strA0m = c58462jc2.A0m();
        ThreadSummary threadSummary = this.A01;
        String strA05 = AbstractC42030JuA.A05(threadSummary);
        String strA0m2 = c58462jc.A0m();
        String strA02 = AbstractC42030JuA.A02(c58462jc2);
        String strA04 = AbstractC42030JuA.A04(threadSummary);
        String strA03 = AbstractC42030JuA.A03(c58462jc2);
        C58462jc c58462jcA0y = c58462jc2.A0y();
        String strA0m3 = (c58462jcA0y == null || (ht4A0J = C18N.A0J(c58462jcA0y, C58462jc.class, -1416854638, 739436124)) == null) ? null : ht4A0J.A0m();
        if (strA04 == null || strA02 == null || strA05 == null || strA0m == null || strA0m2 == null || strA03 == null || this.A00 == null || (str = this.A02) == null) {
            return;
        }
        try {
            i = Integer.parseInt(strA02);
        } catch (NumberFormatException unused) {
            i = -1;
        }
        McomThreadIds mcomThreadIds = new McomThreadIds(strA0m3, strA03, strA0m, i, strA05, strA0m2, str);
        ((C135256Vv) this.A07.get()).A03(C0RG.A07, mcomThreadIds.A05);
        ((NLB) this.A06.get()).A02(fbUserSession, ML0.CLICK, ML2.MARK_AS_SHIPPED, mcomThreadIds, null, "mas_click_mark_as_shipped_button");
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (!mobileConfigUnsafeContext.Ac4(36312505378870531L)) {
            C23061AwO c23061AwOA04 = ((C93784aG) this.A05.get()).A04(context);
            c23061AwOA04.A0M(2132025191);
            c23061AwOA04.A0J(C18O.A0f(context, strA04, 2132025190));
            c23061AwOA04.A0D(new DialogInterfaceOnClickListenerC21084A6i(1, context, fbUserSession, this, mcomThreadIds), 2132021597);
            c23061AwOA04.A06(new A6Z(fbUserSession, this, mcomThreadIds));
            c23061AwOA04.A07(new DialogInterfaceOnClickListenerC21083A6f(0, this, fbUserSession, mcomThreadIds));
            c23061AwOA04.A0L().show();
            return;
        }
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelableArrayList("BUNDLE_KEY_CARRIERS", AnonymousClass001.A0v(AbstractC42030JuA.A01(c58462jc2)));
        bundleA0G.putString("BUNDLE_KEY_MESSAGE_THREAD_ID", strA05);
        bundleA0G.putString("BUNDLE_KEY_ATTACHED_INVOICE_ID", strA0m3);
        bundleA0G.putString("BUNDLE_KEY_SESSION_ID", this.A02);
        bundleA0G.putString("BUNDLE_KEY_BUYER_FIRST_NAME", strA04);
        bundleA0G.putString("BUNDLE_KEY_LISTING_INVENTORY_TYPE", strA03);
        bundleA0G.putInt("BUNDLE_KEY_BUYER_ID", i);
        bundleA0G.putBoolean("BUNDLE_KEY_SHOULD_UPDATE_THREAD_LABEL", mobileConfigUnsafeContext.Ac4(36311100929542899L));
        MarkAsShippedShipmentDetailsFragment markAsShippedShipmentDetailsFragment = new MarkAsShippedShipmentDetailsFragment();
        markAsShippedShipmentDetailsFragment.setArguments(bundleA0G);
        markAsShippedShipmentDetailsFragment.A0x(this.A00, "MarkAsShippedShipmentDetailsFragment");
    }
}
