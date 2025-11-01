package p000X;

import android.os.Bundle;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.contacts.server.FetchMultipleContactsByFbidParams;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.8LX */
/* loaded from: classes5.dex */
public final class C8LX implements CallerContextable {
    public static final String __redex_internal_original_name = "ContactFetchUtil";
    public final C273418w A00 = C273318u.A00(65947);

    public static final C1EZ A00(CallerContext callerContext, C8LX c8lx, EnumC28211Dd enumC28211Dd, ImmutableSet immutableSet, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("fetchMultipleContactsParams", new FetchMultipleContactsByFbidParams(enumC28211Dd, immutableSet));
        C1ER c1erA01 = C1EO.A01(bundle, ((C19p) C272118f.A01(66011)).A02(), callerContext, (BlueServiceOperationFactory) c8lx.A00.A00.get(), "fetch_contacts", 0, -1628939705);
        C24750yX.A0C(c1erA01);
        C1EZ c1ezA04 = z ? c1erA01.A04() : C1ER.A00(c1erA01, true);
        if (c1ezA04 == null) {
            C24750yX.A0F(c1ezA04);
        }
        return c1ezA04;
    }
}
