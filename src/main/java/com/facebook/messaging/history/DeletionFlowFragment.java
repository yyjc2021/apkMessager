package com.facebook.messaging.history;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import p000X.AbstractC12040Wu;
import p000X.AbstractC16250gj;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22358AkJ;
import p000X.AbstractC22361AkM;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AbstractC93944aY;
import p000X.AnonymousClass001;
import p000X.C0A7;
import p000X.C0DX;
import p000X.C0M4;
import p000X.C0RU;
import p000X.C114015Wm;
import p000X.C141436jZ;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.C26909ClY;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C28261DSh;
import p000X.C34491e2;
import p000X.C35301fk;
import p000X.C37311jI;
import p000X.C41681s6;
import p000X.C45761zk;
import p000X.C4AH;
import p000X.C4KZ;
import p000X.C62082rd;
import p000X.C70203Jt;
import p000X.C93934aX;
import p000X.DQW;
import p000X.DS3;
import p000X.DSI;
import p000X.DSQ;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC75833dh;
import p000X.S2B;

/* loaded from: classes6.dex */
public final class DeletionFlowFragment extends C62082rd implements C4AH {
    public long A01;
    public FbUserSession A02;
    public C41681s6 A03;
    public LithoView A04;
    public C34491e2 A06;
    public MigColorScheme A07;
    public C35301fk A08;
    public final C4KZ A0G = new DSQ(this, 0);
    public final C273418w A09 = C273318u.A00(82680);
    public int A00 = 1;
    public final C273418w A0A = AbstractC165607oQ.A0M();
    public final C273418w A0B = AbstractC22354AkF.A0B();
    public final InterfaceC75833dh A0C = new DQW(this);
    public final AbstractC12040Wu A0F = new C23073Awe(this, 7);
    public final InterfaceC36401HRb A0E = C28261DSh.A00(this, 155);
    public C26909ClY A05 = new C26909ClY(this);
    public final S2B A0D = DSI.A01(this, 68);

    /* JADX WARN: Removed duplicated region for block: B:41:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(DeletionFlowFragment deletionFlowFragment) {
        C34491e2 c34491e2;
        LithoView lithoView;
        C34491e2 c34491e22 = deletionFlowFragment.A06;
        if (c34491e22 != null) {
            C37311jI c37311jI = c34491e22.A0S;
            if (!c37311jI.A01) {
                c34491e22.A1a();
                return;
            }
            ImmutableSet immutableSetA08 = ImmutableSet.A08(c37311jI.A02);
            C24750yX.A0C(immutableSetA08);
            DS3 ds3 = new DS3(immutableSetA08, deletionFlowFragment, 29);
            int i = AbstractC93944aY.A00;
            C141436jZ c141436jZ = new C141436jZ(AbstractC93744aC.A05(deletionFlowFragment).getString(2132023566));
            C0M4 c0m4 = deletionFlowFragment.A0A.A00;
            c141436jZ.A00 = ((C45761zk) c0m4.get()).A01();
            c141436jZ.A04 = ds3;
            MigColorScheme migColorScheme = deletionFlowFragment.A07;
            String str = "colorScheme";
            if (migColorScheme != null) {
                c141436jZ.A06 = migColorScheme;
                C34491e2 c34491e23 = deletionFlowFragment.A06;
                c141436jZ.A09 = c34491e23 != null ? c34491e23.A1g() : false;
                C114015Wm c114015Wm = new C114015Wm(c141436jZ);
                boolean zIsEmpty = immutableSetA08.isEmpty();
                Context contextRequireContext = deletionFlowFragment.requireContext();
                String string = zIsEmpty ? contextRequireContext.getResources().getString(2132023570) : contextRequireContext.getResources().getString(2132023571, AnonymousClass001.A1Z(immutableSetA08.size()));
                C24750yX.A0F(string);
                LithoView lithoView2 = deletionFlowFragment.A04;
                if (lithoView2 == null) {
                    c34491e2 = deletionFlowFragment.A06;
                    if (c34491e2 != null || c34491e2.A1i() || (lithoView = deletionFlowFragment.A04) == null) {
                        return;
                    }
                    C41681s6 c41681s6 = deletionFlowFragment.A03;
                    if (c41681s6 != null) {
                        C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c41681s6, true);
                        c93934aXA0X.A2X(AbstractC93744aC.A05(deletionFlowFragment).getString(2132023570));
                        c93934aXA0X.A2Y(C17700kr.A00);
                        MigColorScheme migColorScheme2 = deletionFlowFragment.A07;
                        if (migColorScheme2 != null) {
                            AbstractC22357AkI.A1L(migColorScheme2, c93934aXA0X, false);
                            c93934aXA0X.A2V(deletionFlowFragment.A0E);
                            AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
                            return;
                        }
                    } else {
                        str = "componentContext";
                    }
                } else {
                    C41681s6 c41681s62 = deletionFlowFragment.A03;
                    if (c41681s62 != null) {
                        C93934aX c93934aXA0X2 = AbstractC22355AkG.A0X(c41681s62, true);
                        c93934aXA0X2.A2X(string);
                        C141436jZ c141436jZ2 = new C141436jZ(AbstractC93744aC.A05(deletionFlowFragment).getString(2132027019));
                        MigColorScheme migColorScheme3 = deletionFlowFragment.A07;
                        if (migColorScheme3 != null) {
                            c141436jZ2.A06 = migColorScheme3;
                            AbstractC22353AkE.A1E(EnumC34131dQ.A2o, (C45761zk) c0m4.get(), c141436jZ2);
                            c141436jZ2.A04 = deletionFlowFragment.A0D;
                            C34491e2 c34491e24 = deletionFlowFragment.A06;
                            c141436jZ2.A09 = c34491e24 != null ? c34491e24.A1i() : false;
                            c93934aXA0X2.A2Y(AbstractC16250gj.A1H(c114015Wm, new C114015Wm(c141436jZ2)));
                            MigColorScheme migColorScheme4 = deletionFlowFragment.A07;
                            if (migColorScheme4 != null) {
                                AbstractC22357AkI.A1L(migColorScheme4, c93934aXA0X2, false);
                                c93934aXA0X2.A2V(deletionFlowFragment.A0E);
                                AbstractC22355AkG.A1M(lithoView2, c93934aXA0X2);
                                c34491e2 = deletionFlowFragment.A06;
                                if (c34491e2 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A03 = AbstractC22357AkI.A0I(this);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        return false;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        getChildFragmentManager().A1I(this.A0F, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(399038329);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e0195, viewGroup, false);
        if (bundle == null) {
            C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
            HashSet hashSetA0x = AnonymousClass001.A0x();
            c0a7A0L.A0P(C34491e2.A02(new C70203Jt(EnumC28011By.A0L, ThreadKey.A09(0L), null, null, null, AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), false, true)), R.id._name_removed__res_0x7f0b08f6);
            c0a7A0L.A06();
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.A01 = activity.getIntent().getLongExtra("user_flow_id", 0L);
        }
        if (this.A01 == 0) {
            this.A01 = AbstractC93744aC.A0O(this.A0B).generateNewFlowId(586026158);
            C18O.A1I(AbstractC93744aC.A0O(this.A0B), "thread_list_impression", this.A01, false);
        }
        C0DX.A08(1806733080, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(29074031);
        super.onDestroyView();
        C35301fk c35301fk = this.A08;
        if (c35301fk != null) {
            c35301fk.A01(this.A0G);
        }
        this.A04 = null;
        this.A05 = null;
        C0DX.A08(-500399406, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A07 = AbstractC22361AkM.A0V(this);
        this.A04 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b09ea);
        A01(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C35301fk c35301fk = (C35301fk) C1C7.A05(fbUserSessionA0L, 68397);
        this.A08 = c35301fk;
        if (c35301fk != null) {
            c35301fk.A00(this.A0G);
        }
        AbstractC93744aC.A0O(this.A0B).flowMarkPoint(this.A01, "thread_list_impression");
    }
}
