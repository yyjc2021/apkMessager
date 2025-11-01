package com.facebook.messaging.msys.thread.marketplace.metaai.datasource;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Iterator;
import java.util.List;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22355AkG;
import p000X.AbstractC41827JoK;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass177;
import p000X.BH9;
import p000X.BHA;
import p000X.BHB;
import p000X.BHC;
import p000X.BOX;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C17700kr;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C22388Ako;
import p000X.C24750yX;
import p000X.C25860CHg;
import p000X.C29006Dkw;
import p000X.C39433Iox;
import p000X.C4JT;
import p000X.C5L7;
import p000X.C74F;
import p000X.C84783ws;
import p000X.C84793wt;
import p000X.C877146l;
import p000X.CSf;
import p000X.EnumC25991CMl;
import p000X.EnumC39970Ixr;
import p000X.InterfaceC09350Kg;
import p000X.JGU;

/* loaded from: classes6.dex */
public final class MarketplaceMetaAIDataSourceUtil {
    public static final MarketplaceMetaAIDataSourceUtil A00 = new MarketplaceMetaAIDataSourceUtil();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(Context context, C4JT c4jt, ThreadKey threadKey, InterfaceC09350Kg interfaceC09350Kg, boolean z, boolean z2) {
        C29006Dkw c29006DkwA00;
        boolean z3;
        List listA1R;
        BHC bhcA0w;
        BHB bhb;
        BHC bhcA0w2;
        BHC bhcA0w3;
        BHC bhcA0w4;
        BHC bhcA0w5;
        BHC bhcA0w6;
        BHC bhcA0w7;
        BHA bha;
        BHC bhcA0w8;
        BHA bha2;
        BHC bhcA0w9;
        if (C29006Dkw.A02(39, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i = c29006DkwA00.A00;
            if ((i & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 39);
            }
        }
        Object objA01 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i2 = c29006DkwA00.A00;
        try {
            if (i2 == 0) {
                C0AX.A01(objA01);
                if (context == null || threadKey == null) {
                    return new C39433Iox(AnonymousClass001.A0L("Cannot fetch data if context or threadKey is null."));
                }
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A06("thread_id", C18O.A0g(threadKey));
                AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "is_safe_meetup", z);
                AbstractC22355AkG.A1A(graphQlQueryParamSetA0U, "is_smart_replies", z2);
                C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(BOX.class, null, "MarketplaceMetaAIListingQuery", null, "fbandroid", null, -785353382, 0, 2074772087L, 2074772087L, false, true));
                AbstractC93734aB.A1N(c84793wtA0F, 936058187713352L);
                c29006DkwA00.A00 = 1;
                objA01 = AbstractC41827JoK.A01(c4jt, c84793wtA0F, c29006DkwA00);
                if (objA01 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
            }
            JGU jgu = (JGU) objA01;
            if (jgu instanceof C39433Iox) {
                return new C39433Iox(AnonymousClass001.A0L("Cannot fetch data if context or threadKey is null."));
            }
            if (!(jgu instanceof C25860CHg)) {
                throw C18N.A16();
            }
            BOX box = (BOX) JGU.A01(jgu);
            if (box == null || (bhcA0w9 = box.A0w()) == null) {
                z3 = false;
            } else {
                z3 = true;
                if (bhcA0w9.getBooleanValue(1158123511)) {
                }
            }
            Integer numA0k = null;
            String strA0l = (box == null || (bhcA0w8 = box.A0w()) == null || (bha2 = (BHA) bhcA0w8.A0L(1446715341, BHA.class, 1088740242)) == null) ? null : bha2.A0l();
            if (strA0l == null) {
                strA0l = "";
            }
            String strA0m = (box == null || (bhcA0w7 = box.A0w()) == null || (bha = (BHA) bhcA0w7.A0L(1446715341, BHA.class, 1088740242)) == null) ? null : bha.A0m();
            if (strA0m == null) {
                strA0m = "";
            }
            String strA0m2 = (box == null || (bhcA0w6 = box.A0w()) == null) ? null : bhcA0w6.A0m();
            if (strA0m2 == null) {
                strA0m2 = "";
            }
            Boolean boolA0n = (box == null || (bhcA0w5 = box.A0w()) == null) ? null : AbstractC22355AkG.A0n(bhcA0w5, 2082228937);
            Boolean boolA0n2 = (box == null || (bhcA0w4 = box.A0w()) == null) ? null : AbstractC22355AkG.A0n(bhcA0w4, 817722242);
            Boolean boolA0n3 = (box == null || (bhcA0w3 = box.A0w()) == null) ? null : AbstractC22355AkG.A0n(bhcA0w3, -753448353);
            boolean zA1W = C18O.A1W(EnumC25991CMl.AI_ASSISTANT, box != null ? (EnumC25991CMl) box.A0h(EnumC25991CMl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 785275041) : null);
            boolean zA1W2 = C18O.A1W(EnumC25991CMl.SMART_REPLY, box != null ? (EnumC25991CMl) box.A0h(EnumC25991CMl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 785275041) : null);
            boolean z4 = EnumC25991CMl.SAFE_MEETUPS == (box != null ? (EnumC25991CMl) box.A0h(EnumC25991CMl.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 785275041) : null);
            Boolean boolA0n4 = box != null ? AbstractC22355AkG.A0n(box, 1857815788) : null;
            if (box != null && (bhcA0w2 = box.A0w()) != null) {
                BH9 bh9 = C18N.A0g().equals(bhcA0w2.getBooleanVariable("is_smart_replies")) ? null : (BH9) bhcA0w2.A0X(BH9.class, "XFBMarketplaceListingWithGenAIMessagingPills", 1124985556, -1237767632);
                if (bh9 != null) {
                    numA0k = AbstractC22352AkD.A0k(bh9.getIntValue(-31707944));
                }
            }
            if (box == null || (bhcA0w = box.A0w()) == null || (bhb = (BHB) bhcA0w.A0L(1014244451, BHB.class, -1232758082)) == null) {
                listA1R = C17700kr.A00;
            } else {
                ImmutableList immutableListA0e = bhb.A0e(EnumC39970Ixr.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1447227282);
                C24750yX.A0C(immutableListA0e);
                listA1R = AnonymousClass177.A1R(immutableListA0e);
                Iterator it = immutableListA0e.iterator();
                while (it.hasNext()) {
                    listA1R.add(C24750yX.A03((EnumC39970Ixr) it.next()));
                }
            }
            return new C25860CHg(new C74F(Boolean.valueOf(z3), boolA0n3, boolA0n, boolA0n2, Boolean.valueOf(z4), Boolean.valueOf(zA1W), Boolean.valueOf(zA1W2), boolA0n4, numA0k, null, null, strA0l, strA0m, strA0m2, null, listA1R, 0));
        } catch (Throwable th) {
            return new C39433Iox(th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A01(FbUserSession fbUserSession, Long l, InterfaceC09350Kg interfaceC09350Kg, int i) {
        C29006Dkw c29006DkwA00;
        if (C29006Dkw.A02(40, interfaceC09350Kg)) {
            c29006DkwA00 = (C29006Dkw) interfaceC09350Kg;
            int i2 = c29006DkwA00.A00;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c29006DkwA00.A00 = i2 - Integer.MIN_VALUE;
            } else {
                c29006DkwA00 = C29006Dkw.A00(this, interfaceC09350Kg, 40);
            }
        }
        Object objA00 = c29006DkwA00.A01;
        C0AY c0ay = C0AY.A02;
        int i3 = c29006DkwA00.A00;
        try {
            if (i3 == 0) {
                C0AX.A01(objA00);
                C24750yX.A0G(fbUserSession, 0);
                C877146l c877146l = (C877146l) C1C7.A05(fbUserSession, 65701);
                SettableFuture settableFutureA0f = C18N.A0f();
                if (l == null) {
                    settableFutureA0f.setException(new IllegalArgumentException());
                } else {
                    c877146l.A0X(C22388Ako.A00(settableFutureA0f, 106), i, l.longValue());
                }
                c29006DkwA00.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0f, c29006DkwA00);
                if (objA00 == c0ay) {
                    return c0ay;
                }
            } else {
                if (i3 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
            }
            return new C25860CHg((CSf) objA00);
        } catch (Exception e) {
            return new C39433Iox(e);
        }
    }
}
