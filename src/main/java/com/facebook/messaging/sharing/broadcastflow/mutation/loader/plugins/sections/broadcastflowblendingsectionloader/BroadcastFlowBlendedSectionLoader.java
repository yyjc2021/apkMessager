package com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.sharing.broadcastflow.model.LoadMoreState;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import p000X.AbstractC12100Xa;
import p000X.AbstractC165617oR;
import p000X.C02M;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1C4;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C31351Sk;
import p000X.C32143Ezj;
import p000X.C32984Fgh;
import p000X.C33931FyK;
import p000X.C34267GFq;
import p000X.G6B;
import p000X.G6C;
import p000X.GC2;
import p000X.GIZ;
import p000X.InterfaceC36404HRe;

/* loaded from: classes7.dex */
public final class BroadcastFlowBlendedSectionLoader {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;
    public C31351Sk A03;
    public C33931FyK A04;
    public C32143Ezj A05;
    public InterfaceC36404HRe A06;
    public C32984Fgh A07;
    public GC2 A08;
    public ImmutableList.Builder A09;
    public String A0A;
    public Set A0B;
    public boolean A0C;
    public Set A0D;

    public final void A00() {
        int i;
        try {
            try {
                try {
                    C02M.A05("BroadcastFlowBlendedSectionLoader.addSectionModel", 1942577049);
                    C33931FyK c33931FyK = this.A04;
                    FbUserSession fbUserSession = this.A01;
                    C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "start_suggested_section_load");
                    C32143Ezj c32143Ezj = this.A05;
                    c32143Ezj.A0M("suggested_section");
                    Set set = this.A0B;
                    this.A0D = AbstractC12100Xa.A0w(set);
                    GIZ gizA00 = this.A07.A00(this.A00, this.A06.B0k(), this.A0A, set, this.A0C ? MapboxConstants.ANIMATION_DURATION : 100, false, false);
                    ImmutableList.Builder builder = this.A09;
                    builder.add((Object) gizA00);
                    this.A08.A00(builder.build());
                    C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "loaded_suggested_section");
                    c32143Ezj.A0J("suggested_section");
                    AbstractC165617oR.A19(this.A02, fbUserSession, 0);
                    if (C34267GFq.A00(fbUserSession) && C18N.A1X(C1CO.A08(), 36323144013139924L) && gizA00.A01.isEmpty()) {
                        A01();
                        i = -1151077106;
                    } else {
                        i = 1648117725;
                    }
                } catch (ExecutionException e) {
                    C18960nH.A0J("BroadcastFlowBlendedSectionLoader", "BroadcastFlowBlendedSectionLoader failure", e);
                    this.A08.A01(e);
                    i = -1331541069;
                }
            } catch (InterruptedException e2) {
                C18960nH.A0J("BroadcastFlowBlendedSectionLoader", "BroadcastFlowBlendedSectionLoader failure", e2);
                this.A08.A01(e2);
                i = 1180798601;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(1837347958);
            throw th;
        }
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00bd: IGET (r0 I:X.GC2) = 
      (r4 I:com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader)
     A[Catch: all -> 0x00d7] com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader.A08 X.GC2, block:B:19:0x00ba */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00c7: IGET (r0 I:X.GC2) = 
      (r4 I:com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader)
     A[Catch: all -> 0x00d7] com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader.A08 X.GC2, block:B:21:0x00c4 */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.broadcastflowblendingsectionloader.BroadcastFlowBlendedSectionLoader] */
    public final void A01() {
        ?? r4;
        int i;
        ?? r42;
        C32143Ezj c32143Ezj;
        C33931FyK c33931FyK;
        C32984Fgh c32984Fgh;
        Context context;
        G6C g6cB0k;
        String str;
        Set set;
        try {
            try {
                try {
                    C02M.A05("BroadcastFlowBlendedSectionLoader.startLoadMore", -967655031);
                    c32143Ezj = this.A05;
                    c32143Ezj.A0Q("suggested_section", 2, 1L);
                    c33931FyK = this.A04;
                    C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "load_more_suggested_start");
                    c32143Ezj.A0M("suggested_section");
                    InterfaceC36404HRe interfaceC36404HRe = this.A06;
                    G6B g6bB0n = interfaceC36404HRe.B0n();
                    g6bB0n.A0D = LoadMoreState.LOADING;
                    InterfaceC36404HRe.A00(g6bB0n, interfaceC36404HRe);
                    c32984Fgh = this.A07;
                    context = this.A00;
                    g6cB0k = interfaceC36404HRe.B0k();
                    str = this.A0A;
                    set = this.A0D;
                } catch (ExecutionException e) {
                    C18960nH.A0J("BroadcastFlowBlendedSectionLoader", "BroadcastFlowBlendedSectionLoader failure", e);
                    r4.A08.A01(e);
                    i = 188933341;
                }
            } catch (InterruptedException e2) {
                C18960nH.A0J("BroadcastFlowBlendedSectionLoader", "BroadcastFlowBlendedSectionLoader failure", e2);
                r42.A08.A01(e2);
                i = -1959946935;
            }
            if (set == null) {
                C24750yX.A0O("addedThreadIdsForLoadMore");
                throw C0RU.createAndThrow();
            }
            GIZ gizA00 = c32984Fgh.A00(context, g6cB0k, str, set, this.A0C ? MapboxConstants.ANIMATION_DURATION : 100, false, true);
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator<E> it = C1C4.A01(this.A09).iterator();
            while (it.hasNext()) {
                GIZ giz = (GIZ) it.next();
                if (C24750yX.areEqual(giz.A02, "suggested_top")) {
                    builder.add((Object) gizA00);
                } else {
                    builder.add((Object) giz);
                }
            }
            GC2 gc2 = this.A08;
            ImmutableList immutableListBuild = builder.build();
            C24750yX.A0G(immutableListBuild, 0);
            InterfaceC36404HRe interfaceC36404HRe2 = gc2.A00.A07;
            G6B g6bB0n2 = interfaceC36404HRe2.B0n();
            g6bB0n2.A0P = immutableListBuild;
            g6bB0n2.A0D = LoadMoreState.LOADED;
            InterfaceC36404HRe.A00(g6bB0n2, interfaceC36404HRe2);
            C273418w.A0C(c33931FyK.A00).markerPoint(276892616, "load_more_suggested_end");
            c32143Ezj.A0J("suggested_section");
            i = -1414656925;
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1286666814);
            throw th;
        }
    }
}
