package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.GCn */
/* loaded from: classes7.dex */
public final class C34209GCn {
    public final C209379xT A01 = (C209379xT) C272118f.A01(65718);
    public final C125325v6 A00 = (C125325v6) AbstractC272018e.A05(65627);
    public final C8BU A02 = (C8BU) C272118f.A01(66506);
    public final C33479FqI A03 = (C33479FqI) AbstractC272018e.A05(98358);

    public void A00(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, HOM hom, String str, List list, boolean z) {
        C4H6 c4h6A0h;
        AbstractC93764aE.A13(fbUserSession, threadKey, list);
        AbstractC93764aE.A14(context, c0x0, hom);
        boolean zA1V = threadKey.A1V();
        if (!zA1V && (!threadKey.A1U() || !C18N.A1X(C1CO.A08(), 36326356648221755L))) {
            hom.C89(threadKey);
            A01(context, fbUserSession, threadKey, null, null, str, null, z);
            return;
        }
        AbstractC272018e.A05(99921);
        if (zA1V || threadKey.A1U()) {
            CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) C272118f.A01(99902);
            CreateGroupAggregatedLatencyLogger createGroupAggregatedLatencyLogger = (CreateGroupAggregatedLatencyLogger) C272118f.A01(99900);
            boolean zA1U = threadKey.A1U();
            long jA02 = zA1U ? threadKey.A03 : ((C51X) C272118f.A01(68224)).A02();
            GRV grv = createGroupAggregatedReliabilityLogger.A02;
            EnumC32457FKz enumC32457FKz = EnumC32457FKz.A06;
            String strValueOf = String.valueOf(jA02);
            grv.A03(enumC32457FKz, new C34082G3u(null, strValueOf, 0, zA1U, false));
            createGroupAggregatedLatencyLogger.A03(fbUserSession, jA02);
            GRV grv2 = createGroupAggregatedLatencyLogger.A03;
            FL8 fl8 = FL8.A02;
            FX5 fx5 = new FX5();
            fx5.A01 = strValueOf;
            fx5.A02 = zA1U;
            fx5.A00 = 0L;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            grv2.A03(fl8, fx5);
            LL8 ll8A01 = LL8.A01(c0x0, "createGroupBeforeCall");
            SettableFuture settableFutureA0f = C18N.A0f();
            ll8A01.A00 = new C30627EYm(context, fbUserSession, createGroupAggregatedLatencyLogger, hom, settableFutureA0f, jA02);
            ll8A01.A1S(((GDQ) AbstractC272018e.A07(context, 82473)).A02(context, 2132023278, false));
            Bundle bundleA0G = C18N.A0G();
            HashSet hashSetA0x = AnonymousClass001.A0x();
            ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) list);
            bundleA0G.putParcelable(C18M.A00(133), new CreateCustomizableGroupParams(null, null, null, null, null, null, null, null, null, immutableListCopyOf, null, null, null, null, null, null, null, null, ECJ.A0m(immutableListCopyOf, "participants", hashSetA0x, hashSetA0x), jA02, false, false, false, false));
            ll8A01.A1R(bundleA0G, fbUserSession, "create_group");
            c4h6A0h = settableFutureA0f;
        } else {
            c4h6A0h = AbstractC165617oR.A0h(AnonymousClass001.A0L("ThreadKey is not pending or optimistic"));
        }
        C1E6.A0D(new C49938O4x(context, fbUserSession, threadKey, this, str, 1, z), c4h6A0h);
    }

    public void A01(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, String str, String str2, String str3, boolean z) {
        String str4 = str;
        ThreadSummary threadSummaryA0p = threadSummary;
        C24750yX.A0G(fbUserSession, 0);
        C18O.A1P(threadKey, 1, context);
        if (threadKey.A1V()) {
            throw AnonymousClass001.A0L("Use startOrJoinGroupCallForMaybePendingThread if you have a pending ThreadKey.");
        }
        if (threadKey.A1L()) {
            C209379xT c209379xT = this.A01;
            c209379xT.A01(str2, z, AnonymousClass001.A1S(str4));
            if (threadSummary == null) {
                threadSummaryA0p = ECF.A0p(threadKey, C1C7.A02(null, fbUserSession, 16671));
            }
            String strA00 = AbstractC44809L6o.A00(265);
            if (threadSummaryA0p == null) {
                C78343kV.A03.A05(strA00, "Cannot start call because couldn't fetch ThreadSummary", new Object[0]);
                this.A00.A01(context, context.getString(2132032049), null, false);
                c209379xT.A00(fbUserSession, null, null, "GROUP", str2, "ThreadSummaryUnavailable", z);
                AbstractC272018e.A05(68463);
                C201419hA c201419hAA01 = C210099zF.A00().A01(AbstractC165597oP.A00(56));
                c201419hAA01.A01("location", strA00);
                c201419hAA01.A01("thread_summary_invalid", StrictModeDI.empty);
                c201419hAA01.A00();
                return;
            }
            if (!threadSummaryA0p.A29) {
                C78343kV.A03.A05(strA00, "Cannot start call because of permissions", new Object[0]);
                this.A00.A01(context, context.getString(2132032050), null, false);
                c209379xT.A00(fbUserSession, null, null, "GROUP", str2, "ThreadSummaryNotCallable", z);
                return;
            }
            if (!((C2PF) C272118f.A01(100108)).A01(fbUserSession, threadSummaryA0p) ? !(str == null || str4.length() == 0) : (str4 = threadSummaryA0p.BJ5().A03) != null) {
                if (str4.length() != 0) {
                    C78343kV.A03.A05(strA00, AbstractC93724aA.A00(750), str2);
                    ((AnonymousClass463) C1C7.A02(null, fbUserSession, 66124)).A0H(context, fbUserSession, AbstractC22352AkD.A0b(threadSummaryA0p), C5T5.A01(threadSummaryA0p), null, str4, str2, str3, z);
                    return;
                }
            }
            C78343kV.A03.A05(strA00, AbstractC93724aA.A00(850), str2);
            ((C186958qt) C1C7.A02(null, fbUserSession, 66841)).A0B(threadKey, z);
            ImmutableList immutableListA01 = C5T5.A01(threadSummaryA0p);
            if (immutableListA01 == null) {
                immutableListA01 = C18N.A0c();
            }
            ((AnonymousClass463) C1C7.A02(null, fbUserSession, 66124)).A0F(context, fbUserSession, new C1920293f(threadKey, immutableListA01, C18O.A0g(threadKey), str2, str3, C92K.A00(str2), null, C18O.A0e(), z, true, true));
        }
    }
}
