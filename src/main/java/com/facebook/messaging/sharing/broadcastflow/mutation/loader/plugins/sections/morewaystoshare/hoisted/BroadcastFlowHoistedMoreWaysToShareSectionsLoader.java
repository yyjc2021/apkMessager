package com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.morewaystoshare.hoisted;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import p000X.C18960nH;
import p000X.C35445GsN;
import p000X.C35455GsZ;
import p000X.C35456Gsa;
import p000X.ECI;
import p000X.EnumC32463FLf;
import p000X.GC2;
import p000X.GIZ;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class BroadcastFlowHoistedMoreWaysToShareSectionsLoader {
    public Context A00;
    public FbUserSession A01;
    public EnumC32463FLf A02;
    public GC2 A03;
    public ImmutableList.Builder A04;
    public ListenableFuture A05;
    public ListenableFuture A06;

    public final void A00() {
        try {
            ImmutableList.Builder builder = ImmutableList.builder();
            if (ECI.A1b(this.A05)) {
                builder.add((Object) new C35456Gsa());
            }
            if (ECI.A1b(this.A06)) {
                C35455GsZ c35455GsZ = new C35455GsZ();
                c35455GsZ.A00 = "more_ways_to_share";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                builder.add((Object) c35455GsZ);
            }
            GIZ giz = new GIZ(new C35445GsN(this.A02 == EnumC32463FLf.A0C ? this.A00.getString(2132027025) : "", null, null), builder.build(), "more_ways_to_share");
            ImmutableList.Builder builder2 = this.A04;
            builder2.add((Object) giz);
            this.A03.A00(builder2.build());
        } catch (Exception e) {
            C18960nH.A0J("BroadcastFlowHoistedMoreWaysToShareSectionsLoader", "BroadcastFlowSectionsLoader failure", e);
            this.A03.A01(e);
        }
    }
}
