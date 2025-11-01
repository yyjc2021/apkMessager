package com.facebook.messaging.aibot.aiplugins.search.activity;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.aibot.aiplugins.search.dialog.AISearchSourceBottomSheetDialogFragment;
import java.util.ArrayList;
import java.util.List;
import p000X.AnonymousClass001;
import p000X.C18N;
import p000X.C24750yX;
import p000X.C46442M1g;
import p000X.D1F;

/* loaded from: classes6.dex */
public final class AISearchSourceBottomSheetActivity extends FbFragmentActivity {
    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        List parcelableArrayListExtra;
        String stringExtra;
        String stringExtra2;
        super.A31(bundle);
        overridePendingTransition(0, 0);
        if (getIntent().getData() != null) {
            parcelableArrayListExtra = D1F.A01(getIntent().getData());
            Uri data = getIntent().getData();
            stringExtra = data != null ? D1F.A00(C24750yX.A03(data)).getQueryParameter("source_query") : null;
            Uri data2 = getIntent().getData();
            stringExtra2 = data2 != null ? D1F.A00(C24750yX.A03(data2)).getQueryParameter("source_query_url") : null;
        } else {
            parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("INTENT_AI_SOURCES");
            stringExtra = getIntent().getStringExtra("INTENT_SEARCH_QUERY");
            stringExtra2 = getIntent().getStringExtra("INTENT_SEARCH_QUERY_URL");
        }
        Uri data3 = getIntent().getData();
        String queryParameter = data3 != null ? D1F.A00(C24750yX.A03(data3)).getQueryParameter("bot_response_id") : null;
        Uri data4 = getIntent().getData();
        String queryParameter2 = data4 != null ? D1F.A00(C24750yX.A03(data4)).getQueryParameter("agent_id") : null;
        if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty() || stringExtra == null) {
            return;
        }
        boolean z = AISearchSourceBottomSheetDialogFragment.A09;
        ArrayList<? extends Parcelable> arrayListA0v = AnonymousClass001.A0v(parcelableArrayListExtra);
        Bundle bundleA0G = C18N.A0G();
        AISearchSourceBottomSheetDialogFragment aISearchSourceBottomSheetDialogFragment = new AISearchSourceBottomSheetDialogFragment();
        bundleA0G.putParcelableArrayList("param_sources_list", arrayListA0v);
        bundleA0G.putString("source_query", stringExtra);
        bundleA0G.putString("source_query_url", stringExtra2);
        bundleA0G.putString("bot_response_id", queryParameter);
        bundleA0G.putString("agent_id", queryParameter2);
        aISearchSourceBottomSheetDialogFragment.setArguments(bundleA0G);
        aISearchSourceBottomSheetDialogFragment.A1K(new C46442M1g(this, 0));
        aISearchSourceBottomSheetDialogFragment.A0x(BH4(), "AISearchSourceBottomSheetDialogFragment");
    }
}
