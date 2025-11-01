package com.facebook.messaging.navigation.plugins.travel.traveldrawerfolder;

import android.content.Context;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.executor.GraphQLResult;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.navigation.home.drawer.model.TravelDrawerFolderKey;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC12100Xa;
import p000X.AbstractC1519679d;
import p000X.AbstractC165607oQ;
import p000X.AbstractC42681u7;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass177;
import p000X.AnonymousClass289;
import p000X.BI0;
import p000X.BRJ;
import p000X.BRK;
import p000X.C0RG;
import p000X.C17700kr;
import p000X.C18M;
import p000X.C18O;
import p000X.C18Q;
import p000X.C22378Ake;
import p000X.C22598AoH;
import p000X.C23690BHz;
import p000X.C23975BVq;
import p000X.C29V;
import p000X.C35811gf;
import p000X.C35821gg;
import p000X.C51;
import p000X.C52;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.CKX;
import p000X.EnumC34131dQ;
import p000X.HT4;
import p000X.InterfaceC09350Kg;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class TravelDrawerFolderImplementation {
    public Integer A00;
    public List A01;
    public final Context A02;
    public final C22598AoH A03;
    public final FbUserSession A04;
    public final CKX A05;

    public TravelDrawerFolderImplementation(Context context, FbUserSession fbUserSession, CKX ckx, C22598AoH c22598AoH) {
        C18Q.A0W(context, c22598AoH, ckx);
        this.A02 = context;
        this.A03 = c22598AoH;
        this.A05 = ckx;
        this.A04 = fbUserSession;
        this.A01 = C17700kr.A00;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final List A00(GraphQLResult graphQLResult, TravelDrawerFolderImplementation travelDrawerFolderImplementation) {
        C52 c52;
        HT4 ht4 = (HT4) ((AbstractC1519679d) graphQLResult).A03;
        if (ht4 == null) {
            return C17700kr.A00;
        }
        ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4, C23690BHz.class, 1032058723, 2037038367);
        ArrayList arrayListA1R = AnonymousClass177.A1R(immutableListA0x);
        Iterator<E> it = immutableListA0x.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0t = ht4A0V.A0t(1205225500);
            String strA0t2 = ht4A0V.A0t(967244176);
            String strA0t3 = ht4A0V.A0t(-1411074055);
            String strA0t4 = ht4A0V.A0t(-877823861);
            BRJ brj = null;
            if (strA0t4 != null) {
                C51 c51 = new C51();
                c51.A00 = strA0t4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c52 = c51;
            } else {
                c52 = new C52(EnumC34131dQ.A3r, C29V.A09);
            }
            if (strA0t2 != null && strA0t3 != null && strA0t != null) {
                TravelDrawerFolderKey travelDrawerFolderKey = new TravelDrawerFolderKey(strA0t3);
                Parcelable.Creator creator = HeterogeneousMap.CREATOR;
                C35821gg c35821ggA00 = C35811gf.A00();
                AnonymousClass289 anonymousClass289 = C23975BVq.A02;
                C23975BVq c23975BVq = new C23975BVq();
                c23975BVq.A00 = strA0t3;
                c23975BVq.A01 = strA0t2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c35821ggA00.A01(anonymousClass289, c23975BVq);
                brj = new BRJ(null, travelDrawerFolderImplementation.A05, c52, travelDrawerFolderKey, c35821ggA00.A00(), null, strA0t, null);
            }
            arrayListA1R.add(brj);
        }
        return AbstractC12100Xa.A0j(arrayListA1R);
    }

    public final BRK A01() {
        if (this.A00 == null) {
            FbUserSession fbUserSession = this.A04;
            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
            graphQlQueryParamSetA0U.A06(C18M.A00(1219), "");
            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BI0.class, null, "ActiveOculusEntitlementsQuery", null, "fbandroid", null, 1665310375, 0, 2229003449L, 2229003449L, false, true));
            AbstractC42681u7.A02(null, null, new C22378Ake(fbUserSession, c84793wtA0F, this, (InterfaceC09350Kg) null, 43), AbstractC93754aD.A10(), 3);
        }
        Integer num = C0RG.A0Y;
        List list = this.A01;
        Integer num2 = this.A00;
        if (num2 == null) {
            num2 = C0RG.A00;
        }
        return new BRK(null, num, num2, "Play", null, null, list, false);
    }
}
