package com.facebook.messaging.threadlist.threaditemmenu.plugins.core.reddeletemenuitem;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import p000X.AbstractC165617oR;
import p000X.AbstractC165637oT;
import p000X.AbstractC22352AkD;
import p000X.AbstractC272018e;
import p000X.AbstractC68783Db;
import p000X.AbstractC93764aE;
import p000X.C0X0;
import p000X.C118315hS;
import p000X.C139736gO;
import p000X.C18N;
import p000X.C18O;
import p000X.C18P;
import p000X.C1C7;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C272118f;
import p000X.C2P5;
import p000X.C2TH;
import p000X.C34420GQm;
import p000X.C4A5;
import p000X.C54182bI;
import p000X.CO7;
import p000X.CZQ;
import p000X.ECF;
import p000X.ECI;
import p000X.ECJ;
import p000X.EnumC1083756x;
import p000X.EnumC28011By;
import p000X.EnumC34131dQ;
import p000X.EnumC35341fo;
import p000X.GBT;
import p000X.GSZ;
import p000X.GnX;

/* loaded from: classes7.dex */
public abstract class RedDeleteMenuItemImplementation {
    public static final C34420GQm A00(Context context, FbUserSession fbUserSession) {
        C24750yX.A0I(context, fbUserSession);
        int i = ECJ.A1K() ? 2132035556 : 2132034109;
        GSZ gsz = new GSZ();
        gsz.A00 = 81;
        gsz.A05(EnumC34131dQ.A7h);
        GSZ.A02(context, gsz, i);
        gsz.A03 = EnumC1083756x.DESTRUCTIVE;
        GSZ.A04(gsz, "titleStyle");
        GSZ.A01(context, gsz, 2132034110);
        return C34420GQm.A00(gsz, "delete");
    }

    public static final void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, CallerContext callerContext, ThreadSummary threadSummary, EnumC35341fo enumC35341fo) {
        AbstractC93764aE.A13(context, threadSummary, c0x0);
        C18O.A1N(enumC35341fo, 4, fbUserSession);
        C1C7.A02(null, fbUserSession, 68377);
        EnumC28011By enumC28011By = threadSummary.A0c;
        if ((enumC28011By != null && enumC28011By == EnumC28011By.A0V) || (C2P5.A0G(threadSummary) && C18N.A1X(C1CO.A03(), 72339859289148639L))) {
            ((CZQ) AbstractC272018e.A07(context, 82766)).A01(context, c0x0, fbUserSession, threadSummary, "pending", C18P.A0i());
            return;
        }
        if (callerContext == null) {
            callerContext = CallerContext.A0B("RedDeleteMenuItemImplementation");
        }
        CallerContext callerContextA03 = CallerContext.A03(callerContext, "RedDeleteMenuItemImplementation");
        AbstractC272018e.A05(148030);
        new GBT(context, c0x0, fbUserSession, callerContextA03).A00(threadSummary, new GnX(fbUserSession, threadSummary, 0), enumC35341fo);
        ((C139736gO) AbstractC272018e.A05(67786)).A0D(fbUserSession, AbstractC22352AkD.A0b(threadSummary), "entrypoint_thread_list");
    }

    public static final void A02(FbUserSession fbUserSession, ThreadSummary threadSummary, boolean z) {
        if (C2TH.A08(threadSummary)) {
            ECI.A0S().A0G(fbUserSession, AbstractC165617oR.A0j(threadSummary.A0i), z);
        } else if (C2TH.A07(threadSummary)) {
            C272118f.A01(68126);
            C118315hS.A0B(CO7.A0M, 16, ECF.A08(threadSummary), z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A03(FbUserSession fbUserSession, ThreadSummary threadSummary, EnumC35341fo enumC35341fo, Capabilities capabilities) {
        boolean z;
        ThreadKey threadKey;
        C24750yX.A0G(threadSummary, 0);
        AbstractC165637oT.A1P(capabilities, enumC35341fo, fbUserSession);
        ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(threadSummary);
        if (!ECJ.A1J()) {
            if (threadSummary.A0c == EnumC28011By.A0E) {
                ThreadKey threadKey2 = threadSummary.A0g;
                C24750yX.A0D(ThreadKey.A09);
                if (C24750yX.areEqual(threadKey2, ThreadKey.A09(-14L))) {
                    if (enumC35341fo != EnumC35341fo.A0A) {
                        if (threadKeyA0b.A1K() && enumC35341fo == EnumC35341fo.A0A) {
                            if (EnumC28011By.A0V.A02() != null && threadKeyA0b.A04 == r0.intValue()) {
                                return false;
                            }
                            if (EnumC28011By.A0O.A02() != null && threadKeyA0b.A04 == r0.intValue()) {
                                return false;
                            }
                            if (EnumC28011By.A0R.A02() != null && threadKeyA0b.A04 == r0.intValue()) {
                                return false;
                            }
                        }
                        if (ECJ.A1U(threadSummary) || ((threadKey = threadSummary.A0g) != null && threadKey.A04 == -18)) {
                            z = false;
                            C4A5 c4a5A03 = C1CO.A03();
                            if (threadKeyA0b.A17()) {
                                if (z) {
                                    HeterogeneousMap heterogeneousMapB06 = threadSummary.B06();
                                    C24750yX.A0C(heterogeneousMapB06);
                                    if (!AbstractC68783Db.A00(heterogeneousMapB06)) {
                                        if (C18N.A1X(c4a5A03, 72341147779209816L)) {
                                            return true;
                                        }
                                    }
                                }
                            } else if (C2TH.A04(threadSummary)) {
                            }
                        } else {
                            if (!capabilities.A00(74)) {
                                if (!((C54182bI) C272118f.A01(67425)).A00(threadKeyA0b) || !threadKeyA0b.A1T()) {
                                }
                                C4A5 c4a5A032 = C1CO.A03();
                                if (threadKeyA0b.A17()) {
                                }
                            }
                            z = true;
                            C4A5 c4a5A0322 = C1CO.A03();
                            if (threadKeyA0b.A17()) {
                            }
                        }
                    }
                } else if (threadKeyA0b.A17()) {
                }
            }
        }
        return false;
    }
}
