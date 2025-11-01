package com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.recentssectionloader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Set;
import p000X.AbstractC22360AkL;
import p000X.AbstractC272018e;
import p000X.AbstractC63092tJ;
import p000X.C02M;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C33931FyK;
import p000X.C34679GdX;
import p000X.C35445GsN;
import p000X.ECH;
import p000X.G6C;
import p000X.GC2;
import p000X.GHP;
import p000X.GIZ;
import p000X.HFQ;
import p000X.InterfaceC36313HNo;
import p000X.InterfaceC36404HRe;

/* loaded from: classes7.dex */
public final class BroadcastFlowRecentsSectionLoader {
    public Context A00;
    public FbUserSession A01;
    public InterfaceC36313HNo A02;
    public InterfaceC36404HRe A03;
    public GC2 A04;
    public ImmutableList.Builder A05;
    public Set A06;

    public final void A00() {
        int i;
        int size;
        GIZ giz;
        AbstractC272018e.A05(148010);
        AbstractC272018e.A05(147999);
        C33931FyK c33931FyK = (C33931FyK) C272118f.A01(99316);
        AbstractC63092tJ abstractC63092tJ = (AbstractC63092tJ) C272118f.A01(99348);
        C272118f.A01(68201);
        G6C g6cB0k = this.A03.B0k();
        try {
            try {
                C02M.A05("BroadcastFlowRecentsSectionLoader.addSectionModel", -214358892);
                FbUserSession fbUserSession = this.A01;
                C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "start_recents_section_load");
                abstractC63092tJ.A0M("recent_section");
                Context context = this.A00;
                C272118f.A01(68201);
                C1BN.A09();
                int iA08 = C18N.A08(C1CO.A03(), 72622931993232590L);
                Set set = this.A06;
                String string = C18N.A1X(C1CO.A0A(fbUserSession), 36323002278956747L) ? null : context.getString(2132031470);
                InterfaceC36313HNo interfaceC36313HNo = this.A02;
                boolean z = !g6cB0k.A0u;
                C24750yX.A0G(context, 0);
                AbstractC22360AkL.A1N(fbUserSession, set);
                C24750yX.A0G(interfaceC36313HNo, 8);
                AbstractC272018e.A05(99336);
                C34679GdX c34679GdX = new C34679GdX(fbUserSession, context);
                boolean z2 = g6cB0k.A0r;
                ThreadKey threadKey = g6cB0k.A05;
                SettableFuture settableFutureA0f = C18N.A0f();
                ECH.A18(c34679GdX.A02).execute(new HFQ(threadKey, c34679GdX, settableFutureA0f, "recents", iA08, z, z2));
                ImmutableList immutableList = g6cB0k.A0O;
                C24750yX.A0B(immutableList);
                ImmutableList immutableList2 = (ImmutableList) settableFutureA0f.get();
                ImmutableList.Builder builder = ImmutableList.builder();
                if (immutableList.size() > iA08) {
                    builder.addAll(immutableList.subList(0, iA08));
                    size = iA08;
                } else {
                    builder.addAll(immutableList);
                    size = immutableList.size();
                }
                if (immutableList2 != null && !immutableList2.isEmpty()) {
                    int i2 = iA08 - size;
                    if (immutableList2.size() <= i2) {
                        builder.addAll(immutableList2);
                    } else {
                        builder.addAll(immutableList2.subList(0, i2));
                    }
                }
                ImmutableList immutableListBuild = builder.build();
                if (immutableListBuild.isEmpty()) {
                    giz = new GIZ("recents");
                } else {
                    giz = new GIZ(string != null ? new C35445GsN(string, null, "recents") : null, GHP.A00(immutableListBuild, set, -1), "recents");
                }
                ImmutableList.Builder builder2 = this.A05;
                builder2.add((Object) giz);
                this.A04.A00(builder2.build());
                C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "loaded_recents_section");
                abstractC63092tJ.A0J("recent_section");
                i = 495738732;
            } catch (Exception e) {
                C18960nH.A0J("BroadcastFlowRecentsSectionLoader", "BroadcastFlowSectionsLoader failure", e);
                this.A04.A01(e);
                i = -253035264;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1036287603);
            throw th;
        }
    }
}
