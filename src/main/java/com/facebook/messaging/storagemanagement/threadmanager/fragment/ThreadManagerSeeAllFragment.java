package com.facebook.messaging.storagemanagement.threadmanager.fragment;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C1C7;
import p000X.C23073Awe;
import p000X.C24750yX;
import p000X.C28260DSg;
import p000X.C34491e2;
import p000X.C35301fk;
import p000X.C41681s6;
import p000X.C4KZ;
import p000X.C62082rd;
import p000X.C70203Jt;
import p000X.C93914aV;
import p000X.C93934aX;
import p000X.C93954aZ;
import p000X.DBA;
import p000X.DQX;
import p000X.DSI;
import p000X.DSQ;
import p000X.EnumC28011By;
import p000X.InterfaceC36401HRb;
import p000X.InterfaceC75833dh;
import p000X.S2B;

/* loaded from: classes6.dex */
public final class ThreadManagerSeeAllFragment extends C62082rd {
    public FbUserSession A00;
    public C41681s6 A01;
    public LithoView A02;
    public C34491e2 A03;
    public MigColorScheme A04;
    public C35301fk A05;
    public final C4KZ A0B = new DSQ(this, 3);
    public final InterfaceC36401HRb A09 = C28260DSg.A00(this, 50);
    public final S2B A08 = DSI.A01(this, 96);
    public final S2B A07 = DSI.A01(this, 95);
    public final InterfaceC75833dh A06 = new DQX(this);
    public final AbstractC12040Wu A0A = new C23073Awe(this, 10);

    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(ThreadManagerSeeAllFragment threadManagerSeeAllFragment) {
        String str;
        C34491e2 c34491e2;
        LithoView lithoView;
        C34491e2 c34491e22 = threadManagerSeeAllFragment.A03;
        if (c34491e22 != null) {
            ImmutableSet immutableSetA08 = ImmutableSet.A08(c34491e22.A0S.A02);
            C24750yX.A0C(immutableSetA08);
            C34491e2 c34491e23 = threadManagerSeeAllFragment.A03;
            if (c34491e23 == null || !c34491e23.A0S.A01) {
                LithoView lithoView2 = threadManagerSeeAllFragment.A02;
                if (lithoView2 == null) {
                    c34491e2 = threadManagerSeeAllFragment.A03;
                    if (c34491e2 == null || c34491e2.A1i() || (lithoView = threadManagerSeeAllFragment.A02) == null) {
                        return;
                    }
                    C41681s6 c41681s6 = threadManagerSeeAllFragment.A01;
                    if (c41681s6 != null) {
                        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
                        c93934aXA05.A2c(true);
                        c93934aXA05.A2X(AbstractC93744aC.A05(threadManagerSeeAllFragment).getString(2132034212));
                        MigColorScheme migColorScheme = threadManagerSeeAllFragment.A04;
                        if (migColorScheme != null) {
                            AbstractC22357AkI.A1L(migColorScheme, c93934aXA05, false);
                            c93934aXA05.A2V(threadManagerSeeAllFragment.A09);
                            AbstractC22355AkG.A1M(lithoView, c93934aXA05);
                            return;
                        }
                        str = "colorScheme";
                    } else {
                        str = "componentContext";
                    }
                } else {
                    C41681s6 c41681s62 = threadManagerSeeAllFragment.A01;
                    if (c41681s62 != null) {
                        C93934aX c93934aXA052 = C93914aV.A05(c41681s62);
                        c93934aXA052.A2c(true);
                        c93934aXA052.A2X(AbstractC93744aC.A05(threadManagerSeeAllFragment).getString(2132034212));
                        int i = AbstractC93944aY.A00;
                        DBA dba = new DBA(null);
                        MigColorScheme migColorScheme2 = threadManagerSeeAllFragment.A04;
                        str = "colorScheme";
                        if (migColorScheme2 != null) {
                            dba.A02 = migColorScheme2;
                            dba.A03 = AbstractC93744aC.A0k(AbstractC93744aC.A05(threadManagerSeeAllFragment), 2132034208);
                            dba.A0A(threadManagerSeeAllFragment.A08);
                            DBA.A04(c93934aXA052, dba);
                            MigColorScheme migColorScheme3 = threadManagerSeeAllFragment.A04;
                            if (migColorScheme3 != null) {
                                AbstractC22357AkI.A1L(migColorScheme3, c93934aXA052, false);
                                c93934aXA052.A2V(threadManagerSeeAllFragment.A09);
                                AbstractC22355AkG.A1M(lithoView2, c93934aXA052);
                                c34491e2 = threadManagerSeeAllFragment.A03;
                                if (c34491e2 == null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    }
                }
            } else {
                int i2 = AbstractC93944aY.A00;
                DBA dba2 = new DBA(null);
                MigColorScheme migColorScheme4 = threadManagerSeeAllFragment.A04;
                str = "colorScheme";
                if (migColorScheme4 != null) {
                    dba2.A02 = migColorScheme4;
                    dba2.A03 = AbstractC93744aC.A0k(AbstractC93744aC.A05(threadManagerSeeAllFragment), 2132034206);
                    dba2.A0A(threadManagerSeeAllFragment.A07);
                    C93954aZ c93954aZA09 = dba2.A09();
                    DBA dba3 = new DBA(null);
                    MigColorScheme migColorScheme5 = threadManagerSeeAllFragment.A04;
                    if (migColorScheme5 != null) {
                        dba3.A02 = migColorScheme5;
                        dba3.A03 = AbstractC93744aC.A0k(AbstractC93744aC.A05(threadManagerSeeAllFragment), 2132034207);
                        DBA.A08(dba3, immutableSetA08, threadManagerSeeAllFragment, 38);
                        C93954aZ c93954aZA092 = dba3.A09();
                        LithoView lithoView3 = threadManagerSeeAllFragment.A02;
                        if (lithoView3 != null) {
                            C41681s6 c41681s63 = threadManagerSeeAllFragment.A01;
                            if (c41681s63 != null) {
                                C93934aX c93934aXA053 = C93914aV.A05(c41681s63);
                                c93934aXA053.A2c(true);
                                c93934aXA053.A2X(AbstractC93744aC.A05(threadManagerSeeAllFragment).getString(2132034212));
                                c93934aXA053.A2Y(AbstractC16250gj.A1H(c93954aZA09, c93954aZA092));
                                MigColorScheme migColorScheme6 = threadManagerSeeAllFragment.A04;
                                if (migColorScheme6 != null) {
                                    AbstractC22357AkI.A1L(migColorScheme6, c93934aXA053, false);
                                    c93934aXA053.A2V(threadManagerSeeAllFragment.A09);
                                    AbstractC22355AkG.A1M(lithoView3, c93934aXA053);
                                    c34491e2 = threadManagerSeeAllFragment.A03;
                                    if (c34491e2 == null) {
                                    }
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
        this.A01 = AbstractC22357AkI.A0I(this);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        getChildFragmentManager().A1I(this.A0A, false);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-584411589);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e07a5, viewGroup, false);
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        HashSet hashSetA0x = AnonymousClass001.A0x();
        c0a7A0L.A0P(C34491e2.A02(new C70203Jt(EnumC28011By.A0e, ThreadKey.A09(0L), null, null, null, AbstractC93764aE.A0e("folderName", hashSetA0x, hashSetA0x), false, true)), R.id._name_removed__res_0x7f0b16d4);
        c0a7A0L.A06();
        C0DX.A08(369490766, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(892074159);
        super.onDestroyView();
        this.A02 = null;
        C35301fk c35301fk = this.A05;
        if (c35301fk != null) {
            c35301fk.A01(this.A0B);
        }
        C0DX.A08(-1726314318, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC22361AkM.A0V(this);
        this.A02 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b16d5);
        A01(this);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A00 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C35301fk c35301fk = (C35301fk) C1C7.A05(fbUserSessionA0L, 68397);
        this.A05 = c35301fk;
        if (c35301fk != null) {
            c35301fk.A00(this.A0B);
        }
    }
}
