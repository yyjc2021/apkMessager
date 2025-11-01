package p000X;

import android.content.Context;
import android.widget.TextView;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychatslist.suggestedcommunitychatslist.SuggestedCommunityChatsListImplementation;
import com.facebook.messaging.communitymessaging.threadbans.data.ThreadBansModel;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsGenericNuxFragment;
import com.facebook.messaging.communitymessaging.threadedreplies.p038qp.SidechatsQpBottomSheetFragment;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3e */
/* loaded from: classes6.dex */
public final class C29963E3e extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1555$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29963E3e(Object obj, int i) {
        super(1);
        this.f1555$t = i;
        this.A00 = obj;
    }

    public static C29963E3e A00(Object obj, int i) {
        return new C29963E3e(obj, i);
    }

    /* JADX WARN: Code restructure failed: missing block: B:676:0x06c5, code lost:
    
        if (p000X.C1C4.A01(r9).contains(r2) != false) goto L677;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0127 A[Catch: Exception -> 0x09f7, all -> 0x09fd, TRY_LEAVE, TryCatch #4 {Exception -> 0x09f7, blocks: (B:482:0x0095, B:484:0x0099, B:486:0x009f, B:500:0x00d4, B:502:0x00e0, B:503:0x0127, B:487:0x00a4, B:489:0x00aa, B:491:0x00ae, B:492:0x00b3, B:498:0x00cc, B:495:0x00b9, B:497:0x00c9, B:857:0x09f3, B:858:0x09f6), top: B:896:0x0095, outer: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:507:0x0134 A[Catch: all -> 0x0a1c, TRY_LEAVE, TryCatch #6 {all -> 0x0a1c, blocks: (B:479:0x0083, B:481:0x0089, B:504:0x012b, B:863:0x09fe, B:872:0x0a18, B:873:0x0a1b, B:505:0x012e, B:507:0x0134, B:509:0x017d, B:869:0x0a0d, B:508:0x013c, B:867:0x0a0b, B:482:0x0095, B:484:0x0099, B:486:0x009f, B:500:0x00d4, B:502:0x00e0, B:503:0x0127, B:487:0x00a4, B:489:0x00aa, B:491:0x00ae, B:492:0x00b3, B:498:0x00cc, B:495:0x00b9, B:497:0x00c9, B:857:0x09f3, B:858:0x09f6, B:860:0x09f8, B:861:0x09fc), top: B:898:0x0083, inners: #5, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:556:0x0307  */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.6Dt] */
    /* JADX WARN: Type inference failed for: r0v28, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v29, types: [com.facebook.auth.usersession.FbUserSession] */
    /* JADX WARN: Type inference failed for: r0v36, types: [X.HRk] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v44, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v52, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v53, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r0v57, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v67, types: [androidx.fragment.app.Fragment] */
    /* JADX WARN: Type inference failed for: r0v77, types: [com.facebook.messaging.model.threadkey.ThreadKey] */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v68, types: [X.BV9, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v99, types: [X.1GB, X.Bgb] */
    /* JADX WARN: Type inference failed for: r5v15, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r6v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v16, types: [X.Pj8] */
    /* JADX WARN: Type inference failed for: r7v13, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v10, types: [X.BVC] */
    /* JADX WARN: Type inference failed for: r8v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v6, types: [X.Ay3, androidx.lifecycle.ViewModel] */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.lang.String] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        boolean z;
        ThreadKey threadKey;
        C0X0 c0x0;
        FbUserSession fbUserSession;
        InterfaceC36410HRk interfaceC36410HRk;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        HT4 ht4A0J3;
        int i;
        C27484Cvt c27484CvtA0P;
        Function1 function1;
        BVH bvh;
        String strA0v;
        InterfaceC09350Kg interfaceC09350Kg;
        BVH bvh2;
        C4D0 viewModelScope;
        int i2;
        Function0 function0;
        CJN cjn;
        boolean zA1U;
        C0WC c0wc;
        BVH bvhA00;
        C0WC c0wc2;
        BVH bvh3;
        C0WC c0wc3;
        C23142Axt c23142Axt;
        BVH bvh4;
        ThreadSummary threadSummary;
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String str2;
        ImmutableList immutableList;
        B69 b69;
        boolean z2;
        ThreadKey threadKeyA01;
        String strA03;
        C22724AqU c22724AqUA00;
        String strValueOf;
        CO8 co8;
        String str3;
        String str4;
        String str5;
        C22724AqU c22724AqUA002;
        String strValueOf2;
        CO8 co82;
        String strA00;
        C24487Bga c24487Bga;
        LithoView lithoView;
        B3o b3o;
        LithoView lithoView2;
        C24723BkO c24723BkO;
        LithoView lithoView3;
        EnumC35341fo enumC35341fo;
        long j;
        int i3;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        switch (this.f1555$t) {
            case 0:
                List list = (List) obj;
                C22724AqU c22724AqUA0a = AbstractC165627oS.A0a();
                B4G b4g = (B4G) this.A00;
                str = "fbUserSession";
                if (b4g.A00 != null) {
                    C0K4 c0k4 = b4g.A07;
                    c22724AqUA0a.A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(AbstractC22358AkJ.A0C(c0k4)), null, null, null, null, "chat_suggestion_queue", "chat_suggestion_queue_rendered", "messenger", null, C18O.A0x("suggestion_count", String.valueOf(list.size()))));
                    FbUserSession fbUserSession2 = b4g.A00;
                    if (fbUserSession2 != null) {
                        MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(b4g.A05);
                        C273418w.A0G(b4g.A06);
                        long jA0C = AbstractC22358AkJ.A0C(c0k4);
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        for (Object obj2 : list) {
                            BQW bqw = (BQW) obj2;
                            if (bqw.A00 != 1 && bqw.A01 == jA0C) {
                                arrayListA0t.add(obj2);
                            }
                        }
                        C1GB c1gbA01 = B4G.A01(b4g, arrayListA0t);
                        C28261DSh c28261DShA00 = C28261DSh.A00(b4g, 71);
                        boolean zA1Z = AbstractC22357AkI.A1Z(migColorSchemeA0o);
                        C24487Bga c24487Bga2 = new C24487Bga();
                        c24487Bga2.A00 = fbUserSession2;
                        c24487Bga2.A02 = migColorSchemeA0o;
                        c24487Bga2.A01 = c1gbA01;
                        c24487Bga2.A04 = zA1Z;
                        c24487Bga2.A03 = c28261DShA00;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        if (b4g.getContext() != null && b4g.isAdded()) {
                            LithoView lithoView4 = b4g.A02;
                            lithoView = lithoView4;
                            c24487Bga = c24487Bga2;
                            if (lithoView4 != null) {
                                lithoView.A11(c24487Bga);
                            }
                        }
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                List list2 = ((C31743Eri) obj).A00;
                if (!list2.isEmpty() && (lithoView2 = (b3o = (B3o) this.A00).A01) != null) {
                    FbUserSession fbUserSession3 = b3o.A04;
                    C0M4 c0m4 = b3o.A05.A00;
                    MigColorScheme migColorSchemeA0i = AbstractC22354AkF.A0i(c0m4);
                    InterfaceC88804Cb interfaceC88804Cb = b3o.A02;
                    if (interfaceC88804Cb == null || (lithoView3 = b3o.A01) == null || (enumC35341fo = b3o.A03) == null) {
                        c24723BkO = null;
                    } else {
                        c24723BkO = null;
                        CW7 cw7 = ((C26717CiQ) C1Y5.A00("com_facebook_messaging_communitymessaging_plugins_interfaces_suggestedcommunitychatslist_SuggestedCommunityChatsListInterfaceSpec", "All", new Object[]{lithoView3.A0A, c0m4.get(), list2, b3o.requireContext(), b3o.mFragmentManager, fbUserSession3, interfaceC88804Cb, enumC35341fo, C22592AoB.A00(b3o, 48)})).A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye2 = cw7.A07;
                        c1ye2.A05("messaging.communitymessaging.suggestedcommunitychatslist.SuggestedCommunityChatsListInterfaceSpec", "getComponent");
                        try {
                            if (cw7.A0A == null) {
                                try {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye = cw7.A07;
                                    c1ye.A02("messaging.communitymessaging.suggestedcommunitychatslist.suggestedcommunitychatslist.SuggestedCommunityChatsListImplementation");
                                    try {
                                        C4H2 c4h2 = cw7.A03;
                                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.suggestedcommunitychatslist.CommunitymessagingSuggestedcommunitychatslistKillSwitch")) == null) {
                                            int i4 = C1Y5.A00;
                                            int i5 = CQQ.A00;
                                            if (i5 != i4 || (bool = CQQ.A01) == null) {
                                                if (CQQ.A01 == null || i5 != i4) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    c1ye.A03("messaging.communitymessaging.suggestedcommunitychatslist.CommunitymessagingSuggestedcommunitychatslistKillSwitch");
                                                    try {
                                                        try {
                                                            CQQ.A01 = true;
                                                            CQQ.A00 = i4;
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    } finally {
                                                        c1ye.A01();
                                                    }
                                                }
                                                zBooleanValue = CQQ.A01.booleanValue();
                                            } else {
                                                zBooleanValue = bool.booleanValue();
                                            }
                                        } else {
                                            zBooleanValue = boolBZU.booleanValue();
                                        }
                                        if (zBooleanValue) {
                                            List list3 = cw7.A0B;
                                            C24750yX.A0G(list3, 0);
                                            if (AbstractC165607oQ.A1b(list3)) {
                                                MigColorScheme migColorScheme = cw7.A09;
                                                Context context = cw7.A00;
                                                C0X0 c0x02 = cw7.A01;
                                                FbUserSession fbUserSession4 = cw7.A02;
                                                InterfaceC88804Cb interfaceC88804Cb2 = cw7.A06;
                                                EnumC35341fo enumC35341fo2 = cw7.A08;
                                                Function0 function02 = cw7.A0C;
                                                C24750yX.A0J(migColorScheme, context);
                                                C24750yX.A0G(c0x02, 4);
                                                C24750yX.A0G(fbUserSession4, 5);
                                                C24750yX.A0G(interfaceC88804Cb2, 6);
                                                C24750yX.A0G(enumC35341fo2, 7);
                                                C24750yX.A0G(function02, 8);
                                                SuggestedCommunityChatsListImplementation suggestedCommunityChatsListImplementation = new SuggestedCommunityChatsListImplementation();
                                                suggestedCommunityChatsListImplementation.A06 = list3;
                                                suggestedCommunityChatsListImplementation.A05 = migColorScheme;
                                                suggestedCommunityChatsListImplementation.A00 = context;
                                                suggestedCommunityChatsListImplementation.A01 = c0x02;
                                                suggestedCommunityChatsListImplementation.A02 = fbUserSession4;
                                                suggestedCommunityChatsListImplementation.A03 = interfaceC88804Cb2;
                                                suggestedCommunityChatsListImplementation.A04 = enumC35341fo2;
                                                suggestedCommunityChatsListImplementation.A07 = function02;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                cw7.A05 = suggestedCommunityChatsListImplementation;
                                                cw7.A0A = C1Y5.A02;
                                            } else {
                                                cw7.A0A = C1Y5.A03;
                                            }
                                            C18P.A17(c1ye);
                                            if (cw7.A0A != C1Y5.A03) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A04("messaging.communitymessaging.suggestedcommunitychatslist.suggestedcommunitychatslist.SuggestedCommunityChatsListImplementation", "getComponent");
                                                try {
                                                    try {
                                                        SuggestedCommunityChatsListImplementation suggestedCommunityChatsListImplementation2 = cw7.A05;
                                                        List list4 = suggestedCommunityChatsListImplementation2.A06;
                                                        MigColorScheme migColorScheme2 = suggestedCommunityChatsListImplementation2.A05;
                                                        Context context2 = suggestedCommunityChatsListImplementation2.A00;
                                                        FbUserSession fbUserSession5 = suggestedCommunityChatsListImplementation2.A02;
                                                        C0X0 c0x03 = suggestedCommunityChatsListImplementation2.A01;
                                                        InterfaceC88804Cb interfaceC88804Cb3 = suggestedCommunityChatsListImplementation2.A03;
                                                        EnumC35341fo enumC35341fo3 = suggestedCommunityChatsListImplementation2.A04;
                                                        Function0 function03 = suggestedCommunityChatsListImplementation2.A07;
                                                        AbstractC93764aE.A0j(1, list4, migColorScheme2, context2);
                                                        C24750yX.A0G(fbUserSession5, 4);
                                                        C24750yX.A0G(c0x03, 5);
                                                        C24750yX.A0G(interfaceC88804Cb3, 6);
                                                        C24750yX.A0G(function03, 8);
                                                        c24723BkO = new C24723BkO();
                                                        c24723BkO.A06 = list4;
                                                        c24723BkO.A05 = migColorScheme2;
                                                        c24723BkO.A00 = context2;
                                                        c24723BkO.A02 = fbUserSession5;
                                                        c24723BkO.A01 = c0x03;
                                                        c24723BkO.A03 = interfaceC88804Cb3;
                                                        c24723BkO.A04 = enumC35341fo3;
                                                        c24723BkO.A07 = function03;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        C18P.A18(c1ye2);
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        j = c1ye2.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i3 = 820237276;
                                                        C0CT.A00(j, i3);
                                                        throw th;
                                                    }
                                                } catch (Exception e2) {
                                                    throw e2;
                                                }
                                            }
                                        }
                                    } catch (Exception e3) {
                                        cw7.A0A = C1Y5.A03;
                                        throw e3;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i3 = -1763805368;
                                    C0CT.A00(j, i3);
                                    throw th;
                                }
                            } else if (cw7.A0A != C1Y5.A03) {
                            }
                            lithoView.A11(c24487Bga);
                        } finally {
                            c1ye2.A00();
                        }
                    }
                    C28261DSh c28261DShA002 = C28261DSh.A00(b3o, 72);
                    C24750yX.A0H(fbUserSession3, 1, migColorSchemeA0i);
                    ?? c24488Bgb = new C24488Bgb();
                    c24488Bgb.A00 = fbUserSession3;
                    c24488Bgb.A02 = migColorSchemeA0i;
                    c24488Bgb.A01 = c24723BkO;
                    c24488Bgb.A04 = true;
                    c24488Bgb.A03 = c28261DShA002;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    lithoView = lithoView2;
                    c24487Bga = c24488Bgb;
                    lithoView.A11(c24487Bga);
                }
                return C0Es.A00;
            case 2:
                function0 = ((C24346BeJ) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 3:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                int integer = ecsA0e != null ? ecsA0e.mResultSet.getInteger(0, 0) : 0;
                ThreadBansModel threadBansModel = new ThreadBansModel();
                threadBansModel.A00 = integer;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return threadBansModel;
            case 4:
                SidechatsGenericNuxFragment sidechatsGenericNuxFragment = ((C24671BjY) this.A00).A01.A00;
                sidechatsGenericNuxFragment.A0z();
                C27395CuI c27395CuI = SidechatsGenericNuxFragment.A04;
                A0O a0o = sidechatsGenericNuxFragment.A01;
                if (a0o != null) {
                    FbUserSession fbUserSession6 = sidechatsGenericNuxFragment.fbUserSession;
                    ThreadKey threadKey2 = sidechatsGenericNuxFragment.A02;
                    if (threadKey2 == null) {
                        str = "parentThreadKey";
                    } else {
                        long jA0w = threadKey2.A0w();
                        CL9 cl9 = sidechatsGenericNuxFragment.A00;
                        if (cl9 != null) {
                            str5 = cl9.parentSurface;
                            AbstractC93754aD.A1K(fbUserSession6, str5);
                            c22724AqUA002 = A0O.A00(a0o);
                            strValueOf2 = String.valueOf(jA0w);
                            co82 = null;
                            strA00 = "sidechat_nux";
                            C22724AqU.A01(c22724AqUA002, new CommunityMessagingLoggerModel(co82, co82, co82, co82, strValueOf2, co82, co82, strA00, "contextual_upsell_nux", str5, co82, co82), "dismiss");
                            return C0Es.A00;
                        }
                        str = "entryPoint";
                    }
                } else {
                    str = "falcoLogger";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 5:
                SidechatsQpBottomSheetFragment sidechatsQpBottomSheetFragment = ((C9MP) this.A00).A04.A00;
                sidechatsQpBottomSheetFragment.A0z();
                CHG chg = MigBottomSheetDialogFragment.A00;
                A0O a0o2 = sidechatsQpBottomSheetFragment.A02;
                if (a0o2 != null) {
                    FbUserSession fbUserSession7 = sidechatsQpBottomSheetFragment.fbUserSession;
                    long j2 = sidechatsQpBottomSheetFragment.A00;
                    CL9 cl92 = sidechatsQpBottomSheetFragment.A01;
                    if (cl92 != null) {
                        str5 = cl92.parentSurface;
                        AbstractC93754aD.A1K(fbUserSession7, str5);
                        c22724AqUA002 = A0O.A00(a0o2);
                        strValueOf2 = String.valueOf(j2);
                        co82 = null;
                        strA00 = AbstractC165597oP.A00(730);
                        C22724AqU.A01(c22724AqUA002, new CommunityMessagingLoggerModel(co82, co82, co82, co82, strValueOf2, co82, co82, strA00, "contextual_upsell_nux", str5, co82, co82), "dismiss");
                        return C0Es.A00;
                    }
                    str = "entryPoint";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                str = "falcoLogger";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 6:
                C24759Bky c24759Bky = (C24759Bky) this.A00;
                if (c24759Bky.A07) {
                    b69 = c24759Bky.A02.A00;
                    z2 = false;
                    threadKeyA01 = B69.A01(b69);
                    if (threadKeyA01 != null) {
                        A0O a0o3 = (A0O) C272118f.A01(69537);
                        str = "fbUserSession";
                        FbUserSession fbUserSession8 = b69.A01;
                        if (z2) {
                            if (fbUserSession8 != null) {
                                long j3 = threadKeyA01.A04;
                                strA03 = B69.A03(b69);
                                c22724AqUA00 = A0O.A00(a0o3);
                                strValueOf = String.valueOf(j3);
                                co8 = null;
                                str3 = "subthread_list_null_state_view";
                                str4 = "subthread_list_null_state_message";
                                c22724AqUA00.A02(new CommunityMessagingLoggerModel(co8, co8, co8, co8, strValueOf, co8, co8, str3, str4, strA03, co8, co8));
                            }
                            C24750yX.A0O(str);
                            throw C0RU.createAndThrow();
                        }
                        if (fbUserSession8 != null) {
                            long j4 = threadKeyA01.A04;
                            strA03 = B69.A03(b69);
                            c22724AqUA00 = A0O.A00(a0o3);
                            strValueOf = String.valueOf(j4);
                            co8 = null;
                            str3 = "subthread_list_view";
                            str4 = "subthread_list_header_message";
                            c22724AqUA00.A02(new CommunityMessagingLoggerModel(co8, co8, co8, co8, strValueOf, co8, co8, str3, str4, strA03, co8, co8));
                        }
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                }
                return C0Es.A00;
            case 7:
                B69 b692 = (B69) this.A00;
                b692.A07 = true;
                B69.A05(b692);
                B69.A04(null, b692);
                return C0Es.A00;
            case 8:
                C24489Bgc c24489Bgc = (C24489Bgc) this.A00;
                if (c24489Bgc.A04) {
                    b69 = c24489Bgc.A02.A00;
                    z2 = true;
                    threadKeyA01 = B69.A01(b69);
                    if (threadKeyA01 != null) {
                    }
                }
                return C0Es.A00;
            case 9:
                C22571Anq c22571Anq = obj == null ? D3T.A07 : new C22571Anq(obj, 8);
                D3T d3t = (D3T) this.A00;
                AbstractC22357AkI.A0G(d3t.A03).A00(d3t.A01, c22571Anq);
                return C0Es.A00;
            case 10:
                C1925195w c1925195w = (C1925195w) obj;
                C24750yX.A0G(c1925195w, 0);
                C177668Wg c177668Wg = (C177668Wg) this.A00;
                EnumC177648We enumC177648We = c177668Wg.A00;
                int iOrdinal = enumC177648We.ordinal();
                if (iOrdinal == 2) {
                    i = c1925195w.A00 + 1;
                } else {
                    if (iOrdinal == 1) {
                        String str6 = c177668Wg.A03;
                        int i6 = c1925195w.A00;
                        C24750yX.A0G(str6, 2);
                        return new C1925195w(enumC177648We, str6, i6);
                    }
                    if (iOrdinal != 0) {
                        throw C18N.A16();
                    }
                    i = c1925195w.A00;
                }
                String str7 = c1925195w.A02;
                C24750yX.A0G(str7, 2);
                return new C1925195w(enumC177648We, str7, i);
            case 11:
                C24991Boi c24991Boi = (C24991Boi) this.A00;
                FbUserSession fbUserSession9 = c24991Boi.A00;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "avatar_greetings_presented");
                if (c62112rgA0A.isSampled() && (threadSummary = c24991Boi.A03) != null && (threadParticipantA02 = C2P5.A02(threadSummary)) != null && (participantInfo = threadParticipantA02.A05) != null && (userKey = participantInfo.A0G) != null && (str2 = userKey.f3830id) != null && (immutableList = c24991Boi.A02.A00) != null) {
                    int size = immutableList.size();
                    c62112rgA0A.A6X("user_id", C18O.A0c(((FbUserSessionImpl) fbUserSession9).A02));
                    c62112rgA0A.A6X("stickers_count", C18N.A0l(size));
                    c62112rgA0A.A7f(AbstractC93724aA.A00(98), str2);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 12:
                if (obj instanceof CancellationException) {
                    C27305CsL c27305CsL = (C27305CsL) this.A00;
                    C5Qk c5Qk = c27305CsL.A02;
                    if (c5Qk != null) {
                        c5Qk.A00.cancel(true);
                    }
                    C5Qk c5Qk2 = c27305CsL.A02;
                    if (c5Qk2 != null) {
                        c5Qk2.A01.cancel(true);
                    }
                    c27305CsL.A02 = null;
                    InterfaceC880948m interfaceC880948m = c27305CsL.A03;
                    if (interfaceC880948m != null) {
                        interfaceC880948m.ADv(null);
                    }
                    c27305CsL.A03 = null;
                }
                return C0Es.A00;
            case 13:
                C137466cK c137466cK = (C137466cK) obj;
                C24750yX.A0G(c137466cK, 0);
                ImmutableList immutableList2 = c137466cK.A00;
                if (immutableList2 != null) {
                    ArrayList arrayListA1R = AnonymousClass177.A1R(immutableList2);
                    Iterator it = immutableList2.iterator();
                    while (it.hasNext()) {
                        arrayListA1R.add(((QuickReplyItem) it.next()).A0B);
                    }
                }
                ((LastMessageQuickReplyDataLoaderImplementation) this.A00).A06.A01(c137466cK);
                return C0Es.A00;
            case 14:
            case 15:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 16:
                C170877yM c170877yM = (C170877yM) obj;
                C24750yX.A0G(c170877yM, 0);
                ((C4H5) this.A00).ARf(c170877yM.A01());
                return C0Es.A00;
            case 17:
                ImmutableList immutableList3 = (ImmutableList) obj;
                C475027a c475027a = (C475027a) this.A00;
                synchronized (c475027a) {
                    c475027a.A00 = immutableList3;
                    C273418w.A0H(c475027a.A01);
                }
                return immutableList3;
            case 18:
                if (obj == null) {
                    throw AnonymousClass001.A0O();
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.addAll((ImmutableCollection) this.A00);
                builder.addAll((ImmutableCollection) obj);
                return C1C4.A01(builder);
            case 19:
                if (obj != null) {
                    return ((FFw) this.A00).A00.AJL(AbstractC33636Fsv.A03, obj);
                }
                throw AnonymousClass001.A0P("Unexpected null group participant");
            case 20:
                HT4 ht4 = (HT4) ((AbstractC1519679d) obj).A03;
                HT4 ht4A0N = ht4 != null ? AbstractC22353AkE.A0N(ht4, C23513BBe.class, 1827264023) : null;
                C26817Ck2 c26817Ck2 = (C26817Ck2) C273418w.A0D(((DHV) this.A00).A02);
                if (ht4A0N == null || ht4A0N.A0W(C23512BBd.class, 807185633, 95659194, -1650386065) == null) {
                    C273418w.A06(c26817Ck2.A00).DBI("neo_context_query_result", "Graphql NeoContextQuery result is null");
                    return null;
                }
                HT4 ht4A0O = AbstractC22353AkE.A0O(ht4A0N, C23512BBd.class, 807185633, 95659194, -1650386065);
                if (ht4A0O != null) {
                    try {
                        ht4A0J = C18N.A0J(ht4A0O, C23511BBc.class, -1190243591, -1494747859);
                    } catch (NullPointerException e4) {
                        C273418w.A06(c26817Ck2.A00).softReport("neo_context_query_result_fields", "Graphql NeoContextQuery has unexpected null fields", e4);
                        return null;
                    }
                } else {
                    ht4A0J = null;
                }
                if (ht4A0J == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                HT4 ht4A0J4 = C18N.A0J(ht4A0J, C23509BBa.class, 1623762304, -724815203);
                if (ht4A0J4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0n = ht4A0J4.A0n();
                HT4 ht4A0J5 = C18N.A0J(ht4A0O, C23511BBc.class, -1190243591, -1494747859);
                if (ht4A0J5 == null || (ht4A0J2 = C18N.A0J(ht4A0J5, C23510BBb.class, -2060497896, 1645224106)) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String strA0k = ht4A0J2.A0k();
                HT4 ht4A0J6 = C18N.A0J(ht4A0O, C23511BBc.class, -1190243591, -1494747859);
                String strA0k2 = (ht4A0J6 == null || (ht4A0J3 = C18N.A0J(ht4A0J6, BBZ.class, -1335224239, -2082542050)) == null) ? null : ht4A0J3.A0k();
                C8VK c8vk = new C8VK();
                if (strA0n == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c8vk.A01 = strA0n;
                if (strA0k == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c8vk.A02 = strA0k;
                if (strA0k2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c8vk.A00 = strA0k2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c8vk;
            case 21:
                C24724BkP c24724BkP = (C24724BkP) this.A00;
                C27792D4l c27792D4lA03 = AbstractC22358AkJ.A0c().A03(c24724BkP.A02);
                c27792D4lA03.A01 = EnumC26023CNx.A0B;
                c27792D4lA03.A00 = CO3.A0O;
                C27792D4l.A00(c24724BkP.A04, c27792D4lA03);
                return C0Es.A00;
            case 22:
                AbstractC165617oR.A1Z(((C24672BjZ) this.A00).A04, true);
                return C0Es.A00;
            case 23:
                function0 = ((C24672BjZ) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 24:
                function0 = ((C25017Bp8) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 25:
                strA0v = AbstractC22356AkH.A0v(obj);
                ?? A0Y = AbstractC22359AkK.A0Y(this.A00);
                A0Y.A01.A09 = strA0v;
                C0WF c0wf = A0Y.A06;
                if (c0wf.getValue() instanceof BVC) {
                    Object value = c0wf.getValue();
                    C24750yX.A0K(value, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.UsernameSetupScreen");
                    ?? r8 = (BVC) value;
                    C0WC c0wc4 = A0Y.A04;
                    interfaceC09350Kg = null;
                    BTL btl = r8.A00;
                    E6P e6p = r8.A01;
                    boolean z3 = r8.A03;
                    C24750yX.A0H(btl, 1, e6p);
                    c0wc4.DG3(new BVC(btl, e6p, strA0v, true, z3));
                    viewModelScope = ViewModelKt.getViewModelScope(A0Y);
                    i2 = 9;
                    bvh4 = r8;
                    c23142Axt = A0Y;
                    AbstractC42681u7.A02(null, null, new C29026Dlo(bvh4, c23142Axt, strA0v, interfaceC09350Kg, i2), viewModelScope, 3);
                }
                return C0Es.A00;
            case 26:
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(this.A00);
                C0WF c0wf2 = c23151Ay3A0Y.A06;
                if ((c0wf2.getValue() instanceof C28089DLj) || (c0wf2.getValue() instanceof BVD)) {
                    C23151Ay3.A01(c23151Ay3A0Y, zA1U2);
                }
                return C0Es.A00;
            case 27:
                zA1U = AnonymousClass001.A1U(obj);
                C23151Ay3 c23151Ay3A0Y2 = AbstractC22359AkK.A0Y(this.A00);
                C0WF c0wf3 = c23151Ay3A0Y2.A06;
                if ((c0wf3.getValue() instanceof BVA) || (c0wf3.getValue() instanceof BVD)) {
                    C0WC c0wc5 = c23151Ay3A0Y2.A04;
                    cjn = c23151Ay3A0Y2.A01.A06;
                    C24750yX.A0G(cjn, 1);
                    c0wc3 = c0wc5;
                    ?? bv9 = new BV9();
                    bv9.A00 = cjn;
                    bv9.A01 = zA1U;
                    bvh3 = bv9;
                    c0wc2 = c0wc3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bvhA00 = bvh3;
                    c0wc = c0wc2;
                    c0wc.DG3(bvhA00);
                }
                return C0Es.A00;
            case 28:
                cjn = (CJN) obj;
                C24750yX.A0G(cjn, 0);
                C23151Ay3 c23151Ay3A0Y3 = AbstractC22359AkK.A0Y(this.A00);
                E6P e6p2 = (E6P) c23151Ay3A0Y3.A06.getValue();
                if (e6p2 instanceof BV9) {
                    c23151Ay3A0Y3.A01.A06 = cjn;
                    zA1U = ((BV9) e6p2).A01;
                    if (zA1U) {
                        c0wc3 = c23151Ay3A0Y3.A04;
                        ?? bv92 = new BV9();
                        bv92.A00 = cjn;
                        bv92.A01 = zA1U;
                        bvh3 = bv92;
                        c0wc2 = c0wc3;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        bvhA00 = bvh3;
                        c0wc = c0wc2;
                        c0wc.DG3(bvhA00);
                    } else {
                        AbstractC42681u7.A02(null, null, new C22938AuA(c23151Ay3A0Y3, cjn, e6p2, (InterfaceC09350Kg) null, 39), ViewModelKt.getViewModelScope(c23151Ay3A0Y3), 3);
                    }
                }
                return C0Es.A00;
            case 29:
                function0 = ((C24725BkQ) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 30:
                function0 = ((C24726BkR) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 31:
                c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                function1 = ((C24726BkR) this.A00).A06;
                function1.invoke(c27484CvtA0P.A00());
                return C0Es.A00;
            case 32:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                BR7 br7 = (BR7) obj;
                C24750yX.A0G(br7, 0);
                C23142Axt c23142AxtA0S = AbstractC22356AkH.A0S((C23344B4p) this.A00);
                UserFlowLogger userFlowLoggerA0O = AbstractC93744aC.A0O(c23142AxtA0S.A02);
                long j5 = c23142AxtA0S.A00;
                userFlowLoggerA0O.flowAnnotate(j5, "3p_app_id", br7.A00);
                AbstractC93744aC.A0O(c23142AxtA0S.A02).flowMarkPoint(j5, "3p_app_selector_name_click");
                Object value2 = c23142AxtA0S.A09.getValue();
                if (value2 instanceof BVF) {
                    C0WC c0wc6 = c23142AxtA0S.A07;
                    Integer num = C0RG.A00;
                    BVH bvh5 = new BVH();
                    bvh5.A00 = br7;
                    bvh5.A02 = true;
                    bvh5.A01 = num;
                    bvh5.A03 = false;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c0wc6.DG3(bvh5);
                    AbstractC93744aC.A0O(c23142AxtA0S.A02).flowMarkPoint(j5, "3p_new_message_impression");
                } else if (value2 instanceof BVG) {
                    C0WC c0wc7 = c23142AxtA0S.A07;
                    Integer num2 = C0RG.A00;
                    BVH bvh6 = new BVH();
                    bvh6.A00 = br7;
                    bvh6.A02 = false;
                    bvh6.A01 = num2;
                    bvh6.A03 = false;
                    bvh3 = bvh6;
                    c0wc2 = c0wc7;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    bvhA00 = bvh3;
                    c0wc = c0wc2;
                    c0wc.DG3(bvhA00);
                }
                return C0Es.A00;
            case 34:
                strA0v = AbstractC22356AkH.A0v(obj);
                C23142Axt c23142AxtA0S2 = AbstractC22356AkH.A0S((C23344B4p) this.A00);
                Object value3 = c23142AxtA0S2.A09.getValue();
                interfaceC09350Kg = null;
                if ((value3 instanceof BVH) && (bvh2 = (BVH) value3) != null) {
                    AbstractC93744aC.A0O(c23142AxtA0S2.A02).flowMarkPoint(c23142AxtA0S2.A00, "3p_new_message_create_click");
                    if (!bvh2.A03) {
                        c23142AxtA0S2.A07.DG3(BVH.A00(bvh2.A00, C0RG.A00, bvh2.A02, true));
                        viewModelScope = ViewModelKt.getViewModelScope(c23142AxtA0S2);
                        i2 = 10;
                        bvh4 = bvh2;
                        c23142Axt = c23142AxtA0S2;
                        AbstractC42681u7.A02(null, null, new C29026Dlo(bvh4, c23142Axt, strA0v, interfaceC09350Kg, i2), viewModelScope, 3);
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                String str8 = (String) obj;
                C24750yX.A0G(str8, 0);
                C23142Axt c23142AxtA0S3 = AbstractC22356AkH.A0S((C23344B4p) this.A00);
                Object value4 = c23142AxtA0S3.A09.getValue();
                if ((value4 instanceof BVH) && (bvh = (BVH) value4) != null && !bvh.A03) {
                    C0WC c0wc8 = c23142AxtA0S3.A07;
                    c0wc8.DG3(BVH.A00(bvh.A00, C0RG.A00, bvh.A02, true));
                    ThreadSummary threadSummary2 = c23142AxtA0S3.A04;
                    if (threadSummary2 != null) {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        if (threadSummary2.A0i.A1N()) {
                            C4GG c4ggA0e = C18N.A0e(threadSummary2.A1B);
                            while (c4ggA0e.hasNext()) {
                                ParticipantInfo participantInfo2 = AbstractC93734aB.A0j(c4ggA0e).A05;
                                if (participantInfo2.A0M != null) {
                                    String str9 = participantInfo2.A0A.A00;
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    builderA0x.add((Object) str9);
                                }
                            }
                        }
                        break;
                    } else {
                        String strA0b = AbstractC10760Rg.A0b(bvh.A00.A02, str8, ':');
                        List list5 = c23142AxtA0S3.A05;
                        if (!(list5 instanceof Collection) || !list5.isEmpty()) {
                            Iterator it2 = list5.iterator();
                            while (it2.hasNext()) {
                                if (C24750yX.areEqual(C18N.A0Z(it2).A17, strA0b)) {
                                    bvhA00 = BVH.A00(bvh.A00, C0RG.A0C, bvh.A02, false);
                                    c0wc = c0wc8;
                                    c0wc.DG3(bvhA00);
                                }
                            }
                        }
                        AbstractC42681u7.A02(null, null, C29053DmF.A01(c23142AxtA0S3, bvh, str8, null, 13), ViewModelKt.getViewModelScope(c23142AxtA0S3), 3);
                    }
                }
                return C0Es.A00;
            case 36:
                JRT jrt = (JRT) obj;
                C24673Bja c24673Bja = (C24673Bja) this.A00;
                int i7 = jrt.A00;
                TextView textView = jrt.A02;
                if (textView == null) {
                    str = "view";
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                CharSequence text = textView.getText();
                C24750yX.A0C(text);
                if (i7 == 2) {
                    c24673Bja.A05.invoke(text.toString());
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c27484CvtA0P = (C27484Cvt) obj;
                function1 = ((C24673Bja) this.A00).A04;
                function1.invoke(c27484CvtA0P.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C150246z2 c150246z2 = (C150246z2) obj;
                C25695C4q c25695C4q = (C25695C4q) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession10 = c25695C4q.A06;
                fbUserSession = fbUserSession10;
                if (fbUserSession10 != null) {
                    c150246z2.A00 = fbUserSession10;
                    ?? r0 = c25695C4q.A0a;
                    interfaceC36410HRk = r0;
                    if (r0 != 0) {
                        c150246z2.A01 = r0;
                        return new C150256z3(c150246z2);
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C150266z4 c150266z4 = (C150266z4) obj;
                C25695C4q c25695C4q2 = (C25695C4q) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession11 = c25695C4q2.A06;
                fbUserSession = fbUserSession11;
                if (fbUserSession11 != null) {
                    c150266z4.A02 = fbUserSession11;
                    ?? r02 = c25695C4q2.A04;
                    interfaceC36410HRk = r02;
                    if (r02 != 0) {
                        c150266z4.A00 = r02;
                        C0X0 c0x04 = c25695C4q2.A05;
                        c0x0 = c0x04;
                        if (c0x04 != null) {
                            c150266z4.A01 = c0x04;
                            threadKey = c25695C4q2.A0a;
                            if (threadKey != null) {
                                c150266z4.A03 = threadKey;
                                return new C150276z5(c150266z4);
                            }
                            Preconditions.checkNotNull(threadKey);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(c0x0);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C150286z6 c150286z6 = (C150286z6) obj;
                C25695C4q c25695C4q3 = (C25695C4q) this.A00;
                ImmutableSet immutableSet3 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession12 = c25695C4q3.A06;
                fbUserSession = fbUserSession12;
                if (fbUserSession12 != null) {
                    c150286z6.A02 = fbUserSession12;
                    ?? r03 = c25695C4q3.A04;
                    interfaceC36410HRk = r03;
                    if (r03 != 0) {
                        c150286z6.A00 = r03;
                        C0X0 c0x05 = c25695C4q3.A05;
                        c0x0 = c0x05;
                        if (c0x05 != null) {
                            c150286z6.A01 = c0x05;
                            threadKey = c25695C4q3.A0a;
                            if (threadKey != null) {
                                c150286z6.A03 = threadKey;
                                return new C150296z7(c150286z6);
                            }
                            Preconditions.checkNotNull(threadKey);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(c0x0);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C150306z8 c150306z8 = (C150306z8) obj;
                C25695C4q c25695C4q4 = (C25695C4q) this.A00;
                ImmutableSet immutableSet4 = AbstractC22421AlL.A1Z;
                ?? r04 = c25695C4q4.A05;
                fbUserSession = r04;
                if (r04 != 0) {
                    c150306z8.A00 = r04;
                    ?? r05 = c25695C4q4.A0a;
                    interfaceC36410HRk = r05;
                    if (r05 != 0) {
                        c150306z8.A01 = r05;
                        return new C150316z9(c150306z8);
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                C150326zA c150326zA = (C150326zA) obj;
                C25695C4q c25695C4q5 = (C25695C4q) this.A00;
                ImmutableSet immutableSet5 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession13 = c25695C4q5.A06;
                fbUserSession = fbUserSession13;
                if (fbUserSession13 != null) {
                    c150326zA.A01 = fbUserSession13;
                    ?? r06 = c25695C4q5.A05;
                    interfaceC36410HRk = r06;
                    if (r06 != 0) {
                        c150326zA.A00 = r06;
                        ?? r07 = c25695C4q5.A0a;
                        c0x0 = r07;
                        if (r07 != 0) {
                            c150326zA.A02 = r07;
                            return new C150336zB(c150326zA);
                        }
                        Preconditions.checkNotNull(c0x0);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C150346zC c150346zC = (C150346zC) obj;
                C25695C4q c25695C4q6 = (C25695C4q) this.A00;
                ImmutableSet immutableSet6 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession14 = c25695C4q6.A06;
                fbUserSession = fbUserSession14;
                if (fbUserSession14 != null) {
                    c150346zC.A01 = fbUserSession14;
                    ?? r08 = c25695C4q6.A05;
                    interfaceC36410HRk = r08;
                    if (r08 != 0) {
                        c150346zC.A00 = r08;
                        ?? r09 = c25695C4q6.A0a;
                        c0x0 = r09;
                        if (r09 != 0) {
                            c150346zC.A02 = r09;
                            return new C150356zD(c150346zC);
                        }
                        Preconditions.checkNotNull(c0x0);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case 44:
                C146876tI c146876tI = (C146876tI) obj;
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                ?? A0X = abstractC22421AlL.A0X();
                fbUserSession = A0X;
                if (A0X != 0) {
                    c146876tI.A02 = A0X;
                    c146876tI.A04 = abstractC22421AlL.A0a.A06.toString();
                    return new C146896tK(c146876tI);
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case 45:
                C147026tX c147026tX = (C147026tX) obj;
                AbstractC22421AlL abstractC22421AlL2 = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet7 = AbstractC22421AlL.A1Z;
                c147026tX.A01 = abstractC22421AlL2.A0a;
                return new C147036tY(c147026tX);
            case 46:
                C149776yG c149776yG = (C149776yG) obj;
                C25695C4q c25695C4q7 = (C25695C4q) this.A00;
                ImmutableSet immutableSet8 = AbstractC22421AlL.A1Z;
                ?? r010 = c25695C4q7.A01;
                fbUserSession = r010;
                if (r010 != 0) {
                    c149776yG.A00 = r010;
                    ?? r011 = c25695C4q7.A06;
                    interfaceC36410HRk = r011;
                    if (r011 != 0) {
                        c149776yG.A02 = r011;
                        C0X0 c0x06 = c25695C4q7.A05;
                        c0x0 = c0x06;
                        if (c0x06 != null) {
                            c149776yG.A01 = c0x06;
                            threadKey = c25695C4q7.A0a;
                            if (threadKey != null) {
                                c149776yG.A03 = threadKey;
                                return new C149786yH(c149776yG);
                            }
                            Preconditions.checkNotNull(threadKey);
                            throw C0RU.createAndThrow();
                        }
                        Preconditions.checkNotNull(c0x0);
                        throw C0RU.createAndThrow();
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case 47:
                C150146ys c150146ys = (C150146ys) obj;
                C25695C4q c25695C4q8 = (C25695C4q) this.A00;
                ImmutableSet immutableSet9 = AbstractC22421AlL.A1Z;
                ?? r012 = (C130896Dt) C273418w.A0D(c25695C4q8.A08);
                fbUserSession = r012;
                if (r012 != 0) {
                    c150146ys.A00 = r012;
                    InterfaceC36410HRk interfaceC36410HRkA0X = c25695C4q8.A0X();
                    interfaceC36410HRk = interfaceC36410HRkA0X;
                    if (interfaceC36410HRkA0X != null) {
                        c150146ys.A01 = interfaceC36410HRkA0X;
                        return new C150156yt(c150146ys);
                    }
                    Preconditions.checkNotNull(interfaceC36410HRk);
                    throw C0RU.createAndThrow();
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C150166yu c150166yu = (C150166yu) obj;
                C25695C4q c25695C4q9 = (C25695C4q) this.A00;
                ImmutableSet immutableSet10 = AbstractC22421AlL.A1Z;
                FbUserSession fbUserSession15 = c25695C4q9.A06;
                fbUserSession = fbUserSession15;
                if (fbUserSession15 != null) {
                    c150166yu.A00 = fbUserSession15;
                    return new C150176yv(c150166yu);
                }
                Preconditions.checkNotNull(fbUserSession);
                throw C0RU.createAndThrow();
            case 49:
                C26950CmE c26950CmE = (C26950CmE) obj;
                C146356sR c146356sR = ((AbstractC22421AlL) this.A00).A0o;
                Preconditions.checkNotNull(c146356sR);
                c26950CmE.A00 = c146356sR;
                return new C42699KHr(c26950CmE);
        }
    }
}
