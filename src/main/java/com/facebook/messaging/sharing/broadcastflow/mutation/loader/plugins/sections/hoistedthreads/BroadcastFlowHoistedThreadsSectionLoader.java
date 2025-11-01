package com.facebook.messaging.sharing.broadcastflow.mutation.loader.plugins.sections.hoistedthreads;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import p000X.AbstractC12100Xa;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22353AkE;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.C02M;
import p000X.C0RU;
import p000X.C18960nH;
import p000X.C18N;
import p000X.C1BN;
import p000X.C1CO;
import p000X.C24750yX;
import p000X.C271918d;
import p000X.C272118f;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C34269GFs;
import p000X.C34661GdF;
import p000X.C34679GdX;
import p000X.C35445GsN;
import p000X.C4GG;
import p000X.ECF;
import p000X.EnumC32463FLf;
import p000X.GC2;
import p000X.GHP;
import p000X.GIZ;
import p000X.GsO;
import p000X.GsP;
import p000X.HFQ;
import p000X.HPQ;
import p000X.InterfaceC36313HNo;
import p000X.InterfaceC36404HRe;
import p000X.RunnableC36094HEk;

/* loaded from: classes7.dex */
public final class BroadcastFlowHoistedThreadsSectionLoader {
    public Context A00;
    public FbUserSession A01;
    public EnumC32463FLf A02;
    public InterfaceC36313HNo A03;
    public InterfaceC36404HRe A04;
    public GC2 A05;
    public ImmutableList.Builder A06;
    public String A07;
    public Set A08;

    public static final HPQ A00(ImmutableList immutableList, String str) {
        C4GG c4ggA0e = C18N.A0e(immutableList);
        while (c4ggA0e.hasNext()) {
            HPQ hpq = (HPQ) c4ggA0e.next();
            if (hpq instanceof GsO) {
                ThreadKey threadKeyA0b = AbstractC22352AkD.A0b(((GsO) hpq).A02);
                if (C24750yX.areEqual(String.valueOf(AbstractC93734aB.A15(threadKeyA0b).hashCode()), str) || C24750yX.areEqual(String.valueOf(AbstractC22353AkE.A0x(threadKeyA0b).hashCode()), str)) {
                    return hpq;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00bc A[PHI: r11
      0x00bc: PHI (r11v2 X.HPQ) = (r11v1 X.HPQ), (r11v4 X.HPQ) binds: [B:7:0x00a0, B:9:0x00ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01() {
        String str;
        SettableFuture settableFutureA00;
        int i;
        Context context;
        int i2;
        Object[] objArr;
        String str2;
        SettableFuture settableFutureA0f;
        C02M.A05("BroadcastFlowHoistedThreadsSectionLoader.addSectionModel", 1884302437);
        Context context2 = this.A00;
        C24750yX.A0G(context2, 1);
        C271918d c271918dA0J = AbstractC22352AkD.A0J(context2, 99338);
        EnumC32463FLf enumC32463FLf = this.A02;
        EnumC32463FLf enumC32463FLf2 = EnumC32463FLf.A0C;
        if (enumC32463FLf == enumC32463FLf2) {
            InterfaceC36404HRe interfaceC36404HRe = this.A04;
            if (interfaceC36404HRe.B0k().A0Y != null) {
                String strValueOf = String.valueOf(interfaceC36404HRe.B0k().A0Y);
                Context context3 = this.A00;
                C34661GdF c34661GdF = (C34661GdF) C273318u.A05(context3, 99338);
                AbstractC272018e.A05(147999);
                AbstractC272018e.A05(99336);
                Context context4 = this.A00;
                FbUserSession fbUserSession = this.A01;
                C34679GdX c34679GdX = new C34679GdX(fbUserSession, context4);
                C272118f.A01(68201);
                C1BN.A09();
                int iA08 = C18N.A08(C1CO.A03(), 72622931993232590L);
                InterfaceC36404HRe interfaceC36404HRe2 = this.A04;
                boolean z = !interfaceC36404HRe2.B0k().A0u;
                boolean z2 = interfaceC36404HRe2.B0k().A0r;
                ThreadKey threadKey = interfaceC36404HRe2.B0k().A05;
                str = "hoisted_threads";
                SettableFuture settableFutureA0f2 = C18N.A0f();
                C273418w.A0E(c34679GdX.A02).execute(new HFQ(threadKey, c34679GdX, settableFutureA0f2, "hoisted_threads", iA08, z, z2));
                ImmutableList immutableList = (ImmutableList) settableFutureA0f2.get();
                C24750yX.A0F(immutableList);
                HPQ hpqA00 = A00(immutableList, strValueOf);
                if (hpqA00 == null) {
                    AbstractC272018e.A05(99337);
                    hpqA00 = A00(C34269GFs.A00(context4, fbUserSession, this.A07).A01(interfaceC36404HRe2.B0k(), false), strValueOf);
                    if (hpqA00 != null) {
                        if (hpqA00 instanceof GsO) {
                            settableFutureA0f = C18N.A0f();
                            settableFutureA0f.set(ImmutableList.m411of((Object) ((GsO) hpqA00).A02.A0i));
                        } else {
                            settableFutureA0f = this.A03.Arm();
                        }
                        if (((ThreadKey) AbstractC12100Xa.A0U((List) ECF.A1D(settableFutureA0f))).A1L()) {
                            FbUserSession fbUserSession2 = this.A01;
                            C24750yX.A0G(context3, 0);
                            C24750yX.A0G(fbUserSession2, 1);
                            settableFutureA00 = c34661GdF.A03;
                            if (settableFutureA00 == null) {
                                c34661GdF.A03 = C18N.A0f();
                                C273418w.A0E(c34661GdF.A01).execute(new RunnableC36094HEk(context3, fbUserSession2, c34661GdF, settableFutureA0f));
                                settableFutureA00 = c34661GdF.A03;
                                if (settableFutureA00 == null) {
                                    C24750yX.A0O("resultFuture");
                                    throw C0RU.createAndThrow();
                                }
                            }
                        } else {
                            settableFutureA00 = c34661GdF.A00(this.A01, settableFutureA0f);
                        }
                    }
                }
            } else {
                str = "hoisted_threads";
                settableFutureA00 = ((C34661GdF) c271918dA0J.get()).A00(this.A01, this.A03.Arm());
            }
        }
        try {
            try {
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) settableFutureA00.get());
                if (!immutableListCopyOf.isEmpty()) {
                    ImmutableList immutableListA00 = GHP.A00(immutableListCopyOf, this.A08, -1);
                    C24750yX.A0C(immutableListA00);
                    String string = "";
                    if (this.A02 == enumC32463FLf2 && !immutableListA00.isEmpty()) {
                        if (AbstractC12100Xa.A0U(immutableListA00) instanceof GsP) {
                            Object objA0U = AbstractC12100Xa.A0U(immutableListA00);
                            C24750yX.A0K(objA0U, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowUserModel");
                            User user = ((GsP) objA0U).A06;
                            context = this.A00;
                            i2 = 2132023573;
                            objArr = new Object[1];
                            str2 = user.A0a.firstName;
                        } else if (AbstractC12100Xa.A0U(immutableListA00) instanceof GsO) {
                            Object objA0U2 = AbstractC12100Xa.A0U(immutableListA00);
                            C24750yX.A0K(objA0U2, "null cannot be cast to non-null type com.facebook.messaging.sharing.broadcastflow.model.BroadcastFlowThreadModel");
                            ThreadSummary threadSummary = ((GsO) objA0U2).A02;
                            context = this.A00;
                            i2 = 2132023573;
                            objArr = new Object[1];
                            str2 = threadSummary.A1s;
                        }
                        objArr[0] = str2;
                        string = context.getString(i2, objArr);
                        C24750yX.A0C(string);
                    }
                    GIZ giz = new GIZ(new C35445GsN(string, null, null), immutableListA00, str);
                    ImmutableList.Builder builder = this.A06;
                    builder.add((Object) giz);
                    this.A05.A00(builder.build());
                }
                i = -1423980063;
            } catch (Exception e) {
                C18960nH.A0J("BroadcastFlowHoistedThreadsSectionLoader", "BroadcastFlowSectionsLoader failure", e);
                this.A05.A01(e);
                i = -131456709;
            }
            C02M.A00(i);
        } catch (Throwable th) {
            C02M.A00(-1838515411);
            throw th;
        }
    }
}
