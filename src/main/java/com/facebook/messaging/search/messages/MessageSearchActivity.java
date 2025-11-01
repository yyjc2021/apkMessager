package com.facebook.messaging.search.messages;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebook.messaging.analytics.ttrc.surface.search.event.messagesearch.SearchInConversationQuerySearchEnd;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.lists.model.SearchViewerThreadModel;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.quicklog.reliability.CancelReason;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import p000X.AbstractC08940Hq;
import p000X.AbstractC18130li;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC29061Hl;
import p000X.AbstractC76793hO;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0RG;
import p000X.C0X0;
import p000X.C18960nH;
import p000X.C1ON;
import p000X.C21y;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C27487Cvw;
import p000X.C2MQ;
import p000X.C30455EOd;
import p000X.C34559GbW;
import p000X.C36611i3;
import p000X.ECF;
import p000X.EWB;
import p000X.EnumC28011By;
import p000X.G5q;
import p000X.HM8;

/* loaded from: classes7.dex */
public final class MessageSearchActivity extends FbFragmentActivity implements HM8 {
    public String A00;
    public ThreadSummary A01;
    public EWB A02;
    public Long A03;
    public String A04;
    public String A05;
    public ArrayList A06;
    public final C273418w A07 = C273518x.A00(68631);

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A2d(Fragment fragment) {
        C24750yX.A0G(fragment, 0);
        super.A2d(fragment);
        if (fragment instanceof EWB) {
            EWB ewb = (EWB) fragment;
            this.A02 = ewb;
            if (ewb != null) {
                ewb.A04 = this;
                String str = this.A00;
                String str2 = this.A04;
                ThreadSummary threadSummary = this.A01;
                String str3 = this.A05;
                Long l = this.A03;
                ArrayList arrayList = this.A06;
                C0X0 c0x0 = ewb.mFragmentManager;
                if (c0x0 == null) {
                    throw AnonymousClass001.A0O();
                }
                Fragment fragmentA0a = c0x0.A0a(C30455EOd.__redex_internal_original_name);
                if (fragmentA0a == null) {
                    throw AnonymousClass001.A0O();
                }
                G5q g5q = ((C30455EOd) fragmentA0a).A00;
                ewb.A05 = g5q;
                if ((g5q != null ? g5q.A03 : null) == C0RG.A00) {
                    if (g5q != null) {
                        g5q.A07 = str;
                        g5q.A05 = str2;
                        g5q.A01 = threadSummary;
                        g5q.A06 = str3;
                        g5q.A04 = l;
                        g5q.A02 = arrayList != null ? ImmutableList.copyOf((Collection) arrayList) : null;
                    }
                    G5q g5q2 = ewb.A05;
                    boolean z = false;
                    if (g5q2 != null) {
                        if (str3 != null) {
                            boolean z2 = AbstractC18130li.A0Q(str3);
                            g5q2.A09 = !z2;
                        }
                    }
                    G5q g5q3 = ewb.A05;
                    if (g5q3 != null) {
                        if (!g5q3.A09 && threadSummary != null) {
                            z = true;
                        }
                        g5q3.A0A = z;
                    }
                }
            }
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A31(Bundle bundle) {
        ThreadSummary threadSummaryA0q;
        super.A31(bundle);
        FbUserSession fbUserSessionA0B = AbstractC22361AkM.A0B(this);
        this.A00 = getIntent().getStringExtra("search_query");
        this.A04 = getIntent().getStringExtra(AbstractC93724aA.A00(77));
        getIntent().getStringExtra("message_search_entry_type");
        getIntent().getStringExtra("session_id");
        this.A01 = ((C36611i3) AbstractC29061Hl.A06(fbUserSessionA0B, 16671)).A05((ThreadKey) getIntent().getParcelableExtra("thread_key"));
        this.A05 = getIntent().getStringExtra("message_id");
        this.A03 = Long.valueOf(getIntent().getLongExtra("message_sort_order", -1L));
        if (this.A01 == null) {
            SearchViewerThreadModel searchViewerThreadModel = (SearchViewerThreadModel) getIntent().getParcelableExtra("search_viewer_thread_model");
            if (searchViewerThreadModel == null) {
                threadSummaryA0q = null;
            } else {
                C2MQ c2mq = new C2MQ();
                c2mq.A02(searchViewerThreadModel.A01);
                c2mq.A0c = EnumC28011By.A0M;
                c2mq.A0D(searchViewerThreadModel.A02);
                c2mq.A1s = searchViewerThreadModel.A03;
                c2mq.A0S = searchViewerThreadModel.A00;
                threadSummaryA0q = ECF.A0q(c2mq);
            }
            this.A01 = threadSummaryA0q;
        }
        this.A06 = getIntent().getParcelableArrayListExtra(AbstractC76793hO.A00(626));
        C21y c21y = (C21y) AbstractC29061Hl.A06(fbUserSessionA0B, 82163);
        C21y.A04(c21y);
        ((LiveData) c21y.A0D.getValue()).observe(this, new C34559GbW(fbUserSessionA0B, this, 14));
        String str = this.A00;
        if (str == null || AbstractC18130li.A0Q(str)) {
            C18960nH.A0G("MessageSearchActivity", "MessageSearchActivity requires MessagingExtras.EXTRA_SEARCH_QUERY");
            finish();
            return;
        }
        String str2 = this.A00;
        if (str2 != null) {
            getIntent().putExtra("search_query", str2);
            this.A00 = str2;
            getIntent().putExtra(AbstractC76793hO.A00(606), false);
            setContentView(C01932._name_removed__res_0x7f1e0414);
            C0X0 c0x0BH4 = BH4();
            if (!(c0x0BH4.A0a("message_search_fragment") instanceof EWB)) {
                C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
                c0a7A0F.A0S(new EWB(), "message_search_fragment", R.id._name_removed__res_0x7f0b0e2b);
                c0a7A0F.A06();
            }
        }
        C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(this.A07);
        A2g();
        c27487Cvw.A00();
        AbstractC22357AkI.A17(this, fbUserSessionA0B);
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public void A32(Bundle bundle) {
        super.A32(bundle);
        C0X0 c0x0BH4 = BH4();
        C24750yX.A0G(c0x0BH4, 0);
        if (c0x0BH4.A0a(C30455EOd.__redex_internal_original_name) == null) {
            C0A7 c0a7A0F = ECF.A0F(c0x0BH4);
            c0a7A0F.A0R(new C30455EOd(), C30455EOd.__redex_internal_original_name);
            c0a7A0F.A08();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity
    public boolean A3B() {
        return true;
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AbstractC08940Hq.A00(this);
        EWB ewb = this.A02;
        if (ewb == null || !ewb.A0H.A03()) {
            super.onBackPressed();
        }
    }

    @Override // com.facebook.base.activity.FbFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        int iA00 = C0DX.A00(171777844);
        super.onStop();
        C27487Cvw c27487Cvw = (C27487Cvw) C273418w.A0D(this.A07);
        A2g();
        AbstractC93744aC.A0O(c27487Cvw.A01).flowEndCancel(c27487Cvw.A00, CancelReason.USER_CANCELLED);
        C1ON.A00().Cjl(new SearchInConversationQuerySearchEnd(C0RG.A01, 0));
        C0DX.A07(1465599165, iA00);
    }
}
