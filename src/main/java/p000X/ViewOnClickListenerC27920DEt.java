package p000X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.google.common.collect.ImmutableList;

/* renamed from: X.DEt, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class ViewOnClickListenerC27920DEt implements View.OnClickListener {
    public final /* synthetic */ long A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ C0M4 A02;
    public final /* synthetic */ ImmutableList A03;
    public final /* synthetic */ C10700Qz A04;

    public ViewOnClickListenerC27920DEt(FbUserSession fbUserSession, C0M4 c0m4, ImmutableList immutableList, C10700Qz c10700Qz, long j) {
        this.A02 = c0m4;
        this.A04 = c10700Qz;
        this.A00 = j;
        this.A01 = fbUserSession;
        this.A03 = immutableList;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Fragment evr;
        String str;
        int iA05 = C0DX.A05(1994521122);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        EA3 ea3 = (EA3) AbstractC165617oR.A0o(this.A02);
        C10700Qz c10700Qz = this.A04;
        long j = c10700Qz.element;
        long j2 = this.A00;
        ea3.BhL(j, j2);
        if (C1CL.A02(this.A01).mIsPageContext) {
            BusinessInboxPlacedOrder[] businessInboxPlacedOrderArr = (BusinessInboxPlacedOrder[]) this.A03.toArray(new BusinessInboxPlacedOrder[0]);
            long j3 = c10700Qz.element;
            C18O.A1K(interfaceC875145mA00, 0, businessInboxPlacedOrderArr);
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelableArray("orders_list", businessInboxPlacedOrderArr);
            bundleA0G.putLong("page_id", j3);
            bundleA0G.putLong("consumer_id", j2);
            evr = new B3d();
            evr.setArguments(bundleA0G);
            str = "placed_orders_list_fragment_tag";
        } else {
            long j4 = c10700Qz.element;
            Bundle bundleA0C = AbstractC22356AkH.A0C(interfaceC875145mA00, 0);
            bundleA0C.putLong("page_id", j4);
            bundleA0C.putLong("consumer_id", j2);
            bundleA0C.putString("order_history_type", "thread");
            evr = new EVR();
            evr.setArguments(bundleA0C);
            str = "order_history_fragment_tag";
        }
        interfaceC875145mA00.DA5(evr, str);
        C0DX.A0B(697829985, iA05);
    }
}
