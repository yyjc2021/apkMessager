package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3d extends C62082rd {
    public static final String __redex_internal_original_name = "PlacedOrdersListFragment";
    public InterfaceC875145m A00;
    public FbUserSession A01;

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        FbUserSession fbUserSession;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -723662908);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Context context = getContext();
        if (context == null) {
            C0DX.A08(-693504521, iA05);
            return null;
        }
        MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
        CuY cuY = (CuY) AbstractC272018e.A05(82280);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        Bundle bundle2 = this.mArguments;
        Parcelable[] parcelableArray = bundle2 != null ? bundle2.getParcelableArray("orders_list") : null;
        if (parcelableArray != null) {
            for (Parcelable parcelable : parcelableArray) {
                C24750yX.A0K(parcelable, "null cannot be cast to non-null type com.facebook.messaging.nativepagereply.orders.threadsettings.model.BusinessInboxPlacedOrder");
                BusinessInboxPlacedOrder businessInboxPlacedOrder = (BusinessInboxPlacedOrder) parcelable;
                FbUserSession fbUserSession2 = this.A01;
                if (fbUserSession2 == null) {
                    break;
                }
                AnonymousClass001.A0k().append(businessInboxPlacedOrder.A03);
                builderA0x.add((Object) cuY.A00(context, fbUserSession2, businessInboxPlacedOrder, migColorSchemeA0Y, null, null, AnonymousClass001.A0b(B3d.class, r1).hashCode()));
            }
            new C41681s6(context);
            fbUserSession = this.A01;
            if (fbUserSession != null) {
                ImmutableList immutableListA01 = C1C4.A01(builderA0x);
                C28260DSg c28260DSgA00 = C28260DSg.A00(this, 8);
                C24750yX.A0G(migColorSchemeA0Y, 2);
                C24392Bf3 c24392Bf3 = new C24392Bf3();
                c24392Bf3.A00 = fbUserSession;
                c24392Bf3.A01 = migColorSchemeA0Y;
                c24392Bf3.A03 = immutableListA01;
                c24392Bf3.A02 = c28260DSgA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                LithoView lithoViewA01 = LithoView.A01(context, c24392Bf3);
                C0DX.A08(-1593001690, iA05);
                return lithoViewA01;
            }
        } else {
            new C41681s6(context);
            fbUserSession = this.A01;
            if (fbUserSession != null) {
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Bundle bundle2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        if (getContext() == null || (bundle2 = this.mArguments) == null) {
            return;
        }
        long j = bundle2.getLong("page_id");
        Bundle bundle3 = this.mArguments;
        if (bundle3 != null) {
            long j2 = bundle3.getLong("consumer_id");
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C26957CmL) AbstractC272018e.A05(82278)).A00), "biim_mark_as_x_all_orders_impression");
            if (c62112rgA0A.isSampled()) {
                c62112rgA0A.A6X("page_id", Long.valueOf(j));
                c62112rgA0A.A6X("consumer_id", Long.valueOf(j2));
                c62112rgA0A.Beo();
            }
        }
    }
}
