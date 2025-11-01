package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.common.util.TriState;
import com.facebook.fbservice.ops.BlueServiceOperationFactory;
import com.facebook.fbtrace.FbTraceNode;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedLatencyLogger;
import com.facebook.messaging.groups.create.logging.CreateGroupAggregatedReliabilityLogger;
import com.facebook.messaging.groups.create.model.CreateCustomizableGroupParams;
import com.facebook.messaging.groups.create.model.LoggingParams;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.GroupThreadData;
import com.facebook.messaging.model.threads.ThreadUpdate;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.user.model.User;
import com.google.common.base.Objects;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import redex.C$StoreFenceHelper;

/* renamed from: X.Gc2 */
/* loaded from: classes7.dex */
public final class C34591Gc2 implements C4H3, CallerContextable {
    public static final String __redex_internal_original_name = "CreateGroupThreadManager";
    public Context A00;
    public FbUserSession A01;
    public C4EB A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C0M4 A08;
    public C0M4 A09;
    public C0M4 A0A;
    public C0M4 A0B;
    public C0M4 A0C;
    public C0M4 A0D;
    public C0M4 A0E;
    public C0M4 A0F;
    public C0M4 A0G;
    public C0M4 A0H;
    public Object A0I;
    public LinkedList A0J;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.Gc2) */
    public static synchronized void A00(C34591Gc2 c34591Gc2, long j) {
        synchronized (c34591Gc2) {
            synchronized (c34591Gc2.A0I) {
                Iterator it = c34591Gc2.A0J.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    } else if (Objects.equal(Long.valueOf(((CreateCustomizableGroupParams) it.next()).A00), Long.valueOf(j))) {
                        it.remove();
                        break;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2AH A01(CreateCustomizableGroupParams createCustomizableGroupParams, boolean z) {
        ImmutableList immutableList = createCustomizableGroupParams.A09;
        TriState triState = createCustomizableGroupParams.A02;
        String str = createCustomizableGroupParams.A0B;
        String str2 = createCustomizableGroupParams.A0C;
        String str3 = createCustomizableGroupParams.A0D;
        String str4 = createCustomizableGroupParams.A0E;
        MediaResource mediaResource = createCustomizableGroupParams.A08;
        String str5 = createCustomizableGroupParams.A0F;
        EnumC32486FMe enumC32486FMe = createCustomizableGroupParams.A01;
        boolean z2 = createCustomizableGroupParams.A0K;
        TriState triState2 = createCustomizableGroupParams.A03;
        boolean z3 = createCustomizableGroupParams.A0L;
        TriState triState3 = createCustomizableGroupParams.A04;
        LoggingParams loggingParams = createCustomizableGroupParams.A07;
        long j = createCustomizableGroupParams.A00;
        ImmutableList immutableList2 = createCustomizableGroupParams.A0A;
        TriState triState4 = createCustomizableGroupParams.A05;
        boolean z4 = createCustomizableGroupParams.A0M;
        String str6 = createCustomizableGroupParams.A0G;
        String str7 = createCustomizableGroupParams.A0H;
        String str8 = createCustomizableGroupParams.A0I;
        boolean z5 = createCustomizableGroupParams.A0N;
        HashSet hashSetA0y = C18N.A0y(createCustomizableGroupParams.A0J);
        C0M4 c0m4 = this.A08;
        FbTraceNode fbTraceNodeA01 = ((C34370GKg) c0m4.get()).A01();
        InterfaceC36433HSo interfaceC36433HSoA00 = FhW.A00(fbTraceNodeA01);
        interfaceC36433HSoA00.put("op", "group_create");
        interfaceC36433HSoA00.put("offline_threading_id", Long.valueOf(createCustomizableGroupParams.A00));
        c0m4.get();
        Parcelable.Creator creator = FbTraceNode.CREATOR;
        CreateCustomizableGroupParams createCustomizableGroupParams2 = new CreateCustomizableGroupParams(enumC32486FMe, triState, triState2, triState3, triState4, fbTraceNodeA01, loggingParams, mediaResource, immutableList, immutableList2, str, str2, str3, str4, str5, str6, str7, str8, hashSetA0y, j, z2, z3, z4, z5);
        long j2 = createCustomizableGroupParams2.A00;
        CreateGroupAggregatedReliabilityLogger createGroupAggregatedReliabilityLogger = (CreateGroupAggregatedReliabilityLogger) this.A0F.get();
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0G(fbUserSession, 0);
        GRV grv = createGroupAggregatedReliabilityLogger.A02;
        EnumC32457FKz enumC32457FKz = EnumC32457FKz.A06;
        String strValueOf = String.valueOf(j2);
        grv.A03(enumC32457FKz, new C34082G3u(null, strValueOf, 0, z, false));
        GRV grv2 = ((CreateGroupAggregatedLatencyLogger) this.A0C.get()).A03;
        FL8 fl8 = FL8.A02;
        FX5 fx5 = new FX5();
        fx5.A01 = strValueOf;
        fx5.A02 = z;
        fx5.A00 = 0L;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        grv2.A03(fl8, fx5);
        GQB gqb = (GQB) this.A0A.get();
        EUB eub = new EUB();
        eub.A01 = "";
        eub.A02 = "";
        eub.A05 = z;
        eub.A03 = createCustomizableGroupParams2.A0B;
        eub.A04 = createCustomizableGroupParams2.A0E;
        eub.A06 = AnonymousClass001.A1S(createCustomizableGroupParams2.A08);
        String str9 = createCustomizableGroupParams2.A0C;
        if (str9 != null) {
            eub.A01 = str9;
            eub.A02 = "group";
        }
        ImmutableList immutableListA05 = createCustomizableGroupParams2.A05();
        eub.A00 = immutableListA05.size();
        LoggingParams loggingParams2 = createCustomizableGroupParams2.A07;
        if (loggingParams2 != null) {
            eub.A07 = loggingParams2.A00.asBoolean(false);
        }
        eub.A08 = createCustomizableGroupParams2.A0N;
        gqb.A00.A05(eub, strValueOf);
        C35261ff c35261ff = (C35261ff) ((C33906Fxv) this.A09.get()).A00.get();
        if (!z) {
            c35261ff.A00("android_regular_group_creation_start");
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable(C18M.A00(133), createCustomizableGroupParams2);
            C1EZ c1ezA00 = C1ER.A00(C1EO.A00(bundleA0G, fbUserSession, CallerContext.A06(C34591Gc2.class), (BlueServiceOperationFactory) this.A04.get(), "create_group", 1308676307), true);
            ECW ecwA00 = ECW.A00(this, 48);
            C1E5 c1e5 = C1E5.A01;
            C2AH c2ahA02 = C2AA.A02(ecwA00, c1ezA00, c1e5);
            C1E6.A0E(new KJK(2, j2, createCustomizableGroupParams2, this), c2ahA02, c1e5);
            return c2ahA02;
        }
        c35261ff.A00("android_optimistic_group_creation_start");
        G3R g3r = (G3R) this.A0E.get();
        Bundle bundleA0G2 = C18N.A0G();
        ArrayList arrayListA0u = AnonymousClass001.A0u(immutableListA05.size());
        User user = (User) AbstractC93744aC.A0b(69404);
        C2ME c2me = new C2ME();
        c2me.A05 = new ParticipantInfo(user);
        c2me.A0F = true;
        c2me.A02(C2MG.A05);
        ECG.A1I(c2me, arrayListA0u);
        int size = immutableListA05.size();
        boolean z6 = false;
        for (int i = 0; i < size; i++) {
            User user2 = (User) immutableListA05.get(i);
            if (user2.A0n.f3830id == null && !z6) {
                C18N.A0I(g3r.A01).DBI(AbstractC93724aA.A00(1464), AbstractC93744aC.A0u(AbstractC93724aA.A00(813), user2.A0n));
                z6 = true;
            }
            C2ME c2me2 = new C2ME();
            c2me2.A05 = new ParticipantInfo(user2);
            ECG.A1I(c2me2, arrayListA0u);
        }
        long j3 = createCustomizableGroupParams2.A00;
        ThreadKey threadKeyA0H = ThreadKey.A0H(j3);
        C477028b c477028b = g3r.A03;
        long jNow = c477028b.now();
        C50902Mt c50902Mt = new C50902Mt();
        c50902Mt.A0C = "GROUP";
        c50902Mt.A02 = j3;
        c50902Mt.A0H = createCustomizableGroupParams2.A0N;
        GroupThreadData groupThreadData = new GroupThreadData(c50902Mt);
        String str10 = createCustomizableGroupParams2.A0E;
        HT1 ht1 = g3r.A02;
        String strA0l = str10 != null ? AbstractC93744aC.A0l(ht1, str10, 2132027086) : ht1.getString(2132027087);
        C2MQ c2mqA0U = ECG.A0U(threadKeyA0H);
        c2mqA0U.A0c = EnumC28011By.A0M;
        c2mqA0U.A2W = true;
        c2mqA0U.A0D(ImmutableList.copyOf((Collection) arrayListA0u));
        c2mqA0U.A1s = str10;
        c2mqA0U.A0N = jNow;
        c2mqA0U.A0C = jNow;
        c2mqA0U.A2O = true;
        c2mqA0U.A0O = 0L;
        c2mqA0U.A29 = true;
        c2mqA0U.A0I("GROUP_THREAD_CREATED");
        c2mqA0U.A1i = strA0l;
        c2mqA0U.A03(groupThreadData);
        c2mqA0U.A06(C2U3.A04);
        MediaResource mediaResource2 = createCustomizableGroupParams2.A08;
        c2mqA0U.A0S = mediaResource2 != null ? mediaResource2.A0G : null;
        bundleA0G2.putParcelable("threadUpdate", new ThreadUpdate(MessagesCollection.A02(threadKeyA0H), ECF.A0q(c2mqA0U), immutableListA05, createCustomizableGroupParams2.A0L ? AbstractC33139Fkc.A00() : null, createCustomizableGroupParams2.A0F, c477028b.now()));
        C2AH c2ahA01 = C2AA.A01(ECW.A00(g3r, 49), C1ER.A00(C1EO.A00(bundleA0G2, fbUserSession, CallerContext.A06(C34591Gc2.class), (BlueServiceOperationFactory) g3r.A00.get(), AbstractC76793hO.A00(8), -2101357670), true));
        C272118f.A01(67424);
        return c2ahA01;
    }

    @Override // p000X.C4H3
    public void AG0() {
        if (this.A02.BaV()) {
            this.A02.DGl();
        }
    }
}
