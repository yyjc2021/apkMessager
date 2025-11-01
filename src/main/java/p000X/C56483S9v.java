package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.plugins.polls.polldetailsdata.CmPollDetailsDataImplementation;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.polling.PollingInputParams;
import com.facebook.messaging.polling.plugins.core.openpolldetailsdata.OpenPollDetailsDataImplementation;
import com.facebook.messaging.polling.plugins.interfaces.polldetailsdata.PollDetailsDataInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.polling.plugins.interfaces.pollmutation.PollMutationHandlerInterfaceSpec$MutationHandlerOverride;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.S9v */
/* loaded from: classes11.dex */
public final class C56483S9v extends C62082rd implements InterfaceC30064E7b, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "PollVotingLithoFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC44599KzJ A02;
    public C26966CmU A03;
    public Fe7 A04;
    public C57237SjO A05;
    public TSA A06;
    public C57198SiY A07;
    public MigColorScheme A08;
    public final C58345TAt A0A = new C58345TAt(this);
    public final C58346TAu A09 = new C58346TAu(this);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        this.A04 = (Fe7) AbstractC272018e.A07(requireContext(), 98827);
        FbUserSession fbUserSession = this.A00;
        String str = "fbUserSession";
        if (fbUserSession != null) {
            TSA tsa = (TSA) C1C7.A05(fbUserSession, 163930);
            this.A06 = tsa;
            Bundle bundle2 = this.mArguments;
            if (bundle2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            if (tsa != null) {
                Bundle bundle3 = bundle;
                if (bundle == null) {
                    bundle3 = bundle2;
                }
                Parcelable parcelable = bundle3.getParcelable("polling_params");
                if (parcelable == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                PollingInputParams pollingInputParams = (PollingInputParams) parcelable;
                tsa.A07 = pollingInputParams;
                if (pollingInputParams != null) {
                    if (pollingInputParams.A04 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ArrayList parcelableArrayList = bundle3.getParcelableArrayList("thread_participants");
                    if (parcelableArrayList != null) {
                        tsa.A0A = ImmutableList.copyOf((Collection) parcelableArrayList);
                    }
                    String string = bundle3.getString("poll_question");
                    tsa.A0B = string;
                    if (string == null || string.length() == 0) {
                        PollingInputParams pollingInputParams2 = tsa.A07;
                        if (pollingInputParams2 != null) {
                            tsa.A0B = pollingInputParams2.A05;
                        }
                    }
                    List list = tsa.A0D;
                    list.clear();
                    ArrayList parcelableArrayList2 = bundle3.getParcelableArrayList("poll_published_options");
                    if (parcelableArrayList2 != null) {
                        list.addAll(parcelableArrayList2);
                    }
                    tsa.A0E = bundle3.getBoolean("disable_draft_options", false);
                    List list2 = tsa.A0C;
                    list2.clear();
                    ArrayList parcelableArrayList3 = bundle3.getParcelableArrayList("poll_draft_options");
                    if (parcelableArrayList3 != null) {
                        list2.addAll(parcelableArrayList3);
                    } else if (!tsa.A0E) {
                        AbstractC56225RyY.A1M(tsa.A0C);
                    }
                    tsa.A0F = bundle3.getBoolean("is_community_thread", false);
                    tsa.A0G = bundle3.getBoolean("poll_data_loaded", false);
                    tsa.A0I = bundle3.getBoolean("is_polls_v2_enabled", false);
                    Capabilities capabilities = (Capabilities) bundle3.getParcelable("capabilities");
                    if (capabilities != null) {
                        tsa.A09 = capabilities;
                    }
                    if (this.A08 == null) {
                        this.A08 = bundle != null ? (MigColorScheme) bundle.getParcelable("color_scheme") : LightColorScheme.A00();
                    }
                    Parcelable parcelable2 = bundle2.getParcelable("thread_key");
                    if (parcelable2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Context contextRequireContext = requireContext();
                    PollMutationHandlerInterfaceSpec$MutationHandlerOverride pollMutationHandlerInterfaceSpec$MutationHandlerOverride = bundle2.getBoolean(AbstractC22351AkC.A00(158)) ? PollMutationHandlerInterfaceSpec$MutationHandlerOverride.A03 : PollMutationHandlerInterfaceSpec$MutationHandlerOverride.A02;
                    FbUserSession fbUserSession2 = this.A00;
                    if (fbUserSession2 != null) {
                        TA6 ta6 = (TA6) C1Y5.A00("com_facebook_messaging_polling_plugins_interfaces_pollmutation_PollMutationHandlerInterfaceSpec", "All", new Object[]{contextRequireContext, pollMutationHandlerInterfaceSpec$MutationHandlerOverride, parcelable2, fbUserSession2});
                        C57237SjO c57237SjO = new C57237SjO();
                        c57237SjO.A00 = ta6;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A05 = c57237SjO;
                        return;
                    }
                }
                C24750yX.A0O("pollingInputParams");
                throw C0RU.createAndThrow();
            }
            str = "presenter";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    public void A1X(String str, String str2) {
        String str3;
        Context context = getContext();
        if (context != null) {
            if (str == null) {
                str = getString(2132030609);
                str2 = getString(2132030611);
            }
            Fe7 fe7 = this.A04;
            if (fe7 == null) {
                str3 = "dialogUtil";
            } else {
                if (this.A00 != null) {
                    fe7.A00(context, null, str, str2);
                    return;
                }
                str3 = "fbUserSession";
            }
            C24750yX.A0O(str3);
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.InterfaceC30064E7b
    public void Ca3(ThreadViewColorScheme threadViewColorScheme) {
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        if (C24750yX.areEqual(this.A08, migColorScheme)) {
            return;
        }
        this.A08 = migColorScheme;
        TSA tsa = this.A06;
        if (tsa != null) {
            tsa.A03();
        }
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A02 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(-1748296075);
        C41681s6 c41681s6 = new C41681s6(requireContext());
        LithoView lithoView = new LithoView(c41681s6);
        this.A01 = lithoView;
        TSA tsa = this.A06;
        if (tsa == null) {
            str = "presenter";
        } else {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Context contextA0B = AbstractC93734aB.A0B(lithoView);
            tsa.A08 = this;
            tsa.A01 = viewLifecycleOwner;
            tsa.A00 = contextA0B;
            FbUserSession fbUserSession = this.A00;
            if (fbUserSession != null) {
                C58345TAt c58345TAt = this.A0A;
                C24750yX.A0G(c58345TAt, 3);
                C57198SiY c57198SiY = new C57198SiY();
                c57198SiY.A01 = c41681s6;
                c57198SiY.A00 = fbUserSession;
                c57198SiY.A06 = c58345TAt;
                c57198SiY.A02 = new C52082Sn();
                c57198SiY.A05 = new C58969Tfw(c57198SiY);
                c57198SiY.A04 = new C58968Tfv(c57198SiY);
                c57198SiY.A03 = new C58967Tfu(c57198SiY);
                c57198SiY.A07 = new C58985TgG(c57198SiY, 1);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A07 = c57198SiY;
                C0DX.A08(2103802198, iA02);
                return lithoView;
            }
            str = "fbUserSession";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        String str;
        LiveData liveData;
        int iA02 = C0DX.A02(-1656878015);
        super.onDestroyView();
        TSA tsa = this.A06;
        if (tsa == null) {
            str = "presenter";
        } else {
            ECH.A0d(((C57159ShM) C273418w.A0D(tsa.A04)).A03).A06("task_key_load_poll");
            ECH.A0d(((C57160ShN) C273418w.A0D(tsa.A06)).A03).A06("task_key_update_vote_batch");
            LifecycleOwner lifecycleOwner = tsa.A01;
            if (lifecycleOwner != null && (liveData = tsa.A02) != null) {
                liveData.removeObservers(lifecycleOwner);
            }
            tsa.A08 = null;
            C57237SjO c57237SjO = this.A05;
            if (c57237SjO != null) {
                TRq tRq = c57237SjO.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = tRq.A04;
                c1ye.A05("messaging.polling.pollmutation.PollMutationHandlerInterfaceSpec", "cancelUpdatePoll");
                try {
                    if (TRq.A02(tRq)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.tammutation.PollMutationTamImplementation", "cancelUpdatePoll");
                    } else {
                        if (!TRq.A01(tRq)) {
                            if (TRq.A00(tRq)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.polling.core.graphqlmutation.PollMutationGraphQLImplementation", "cancelUpdatePoll");
                                try {
                                    try {
                                        ECH.A0d(((C57160ShN) C273418w.A0D(tRq.A05.A04)).A03).A06("task_key_update_vote_batch");
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            }
                            c1ye.A00();
                            this.A01 = null;
                            C0DX.A08(260828593, iA02);
                            return;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.polling.core.msysmutation.PollMutationMsysImplementation", "cancelUpdatePoll");
                    }
                    C18P.A18(c1ye);
                    c1ye.A00();
                    this.A01 = null;
                    C0DX.A08(260828593, iA02);
                    return;
                } catch (Throwable th2) {
                    c1ye.A00();
                    throw th2;
                }
            }
            str = "mutationHandler";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        String str;
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        TSA tsa = this.A06;
        if (tsa == null) {
            str = "presenter";
        } else {
            PollingInputParams pollingInputParams = tsa.A07;
            if (pollingInputParams != null) {
                bundle.putParcelable("polling_params", pollingInputParams);
                bundle.putString("poll_question", tsa.A0B);
                bundle.putParcelableArrayList("poll_published_options", AnonymousClass001.A0v(tsa.A0D));
                bundle.putParcelableArrayList("poll_draft_options", AnonymousClass001.A0v(tsa.A0C));
                bundle.putParcelableArrayList("thread_participants", AnonymousClass001.A0v(tsa.A0A));
                bundle.putBoolean("is_community_thread", tsa.A0F);
                bundle.putBoolean("disable_draft_options", tsa.A0E);
                bundle.putBoolean("poll_data_loaded", tsa.A0G);
                bundle.putBoolean("is_polls_v2_enabled", tsa.A0I);
                bundle.putParcelable("color_scheme", this.A08);
                return;
            }
            str = "pollingInputParams";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:243:0x0107 A[Catch: Exception -> 0x014c, all -> 0x0152, TryCatch #2 {Exception -> 0x014c, blocks: (B:230:0x00e2, B:232:0x00e6, B:234:0x00ec, B:244:0x010a, B:246:0x0113, B:247:0x0149, B:243:0x0107, B:235:0x00f1, B:237:0x00f7, B:239:0x00fb, B:240:0x0100), top: B:364:0x00e2, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0166 A[Catch: all -> 0x02b4, TRY_LEAVE, TryCatch #3 {all -> 0x02b4, blocks: (B:227:0x00cd, B:229:0x00d2, B:255:0x015d, B:252:0x0153, B:318:0x02b0, B:319:0x02b3, B:256:0x0160, B:258:0x0166, B:309:0x0292, B:311:0x029a, B:315:0x02a5, B:279:0x01f1, B:281:0x01f5, B:290:0x022f, B:301:0x024c, B:298:0x0240, B:302:0x024f, B:304:0x0253, B:306:0x0289, B:230:0x00e2, B:232:0x00e6, B:234:0x00ec, B:244:0x010a, B:246:0x0113, B:247:0x0149, B:243:0x0107, B:235:0x00f1, B:237:0x00f7, B:239:0x00fb, B:240:0x0100, B:249:0x014d, B:250:0x0151, B:259:0x016e, B:261:0x0185, B:263:0x018f, B:265:0x019e, B:266:0x01a4, B:268:0x01aa, B:270:0x01b5, B:272:0x01b9, B:274:0x01bd, B:276:0x01c3, B:277:0x01c7, B:313:0x02a3, B:305:0x025b, B:282:0x0205, B:284:0x0209, B:286:0x020f, B:289:0x021a, B:292:0x0234, B:293:0x0238, B:287:0x0214, B:295:0x023c, B:296:0x023e), top: B:367:0x00cd, inners: #0, #1, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01f1 A[Catch: all -> 0x02b4, TRY_ENTER, TryCatch #3 {all -> 0x02b4, blocks: (B:227:0x00cd, B:229:0x00d2, B:255:0x015d, B:252:0x0153, B:318:0x02b0, B:319:0x02b3, B:256:0x0160, B:258:0x0166, B:309:0x0292, B:311:0x029a, B:315:0x02a5, B:279:0x01f1, B:281:0x01f5, B:290:0x022f, B:301:0x024c, B:298:0x0240, B:302:0x024f, B:304:0x0253, B:306:0x0289, B:230:0x00e2, B:232:0x00e6, B:234:0x00ec, B:244:0x010a, B:246:0x0113, B:247:0x0149, B:243:0x0107, B:235:0x00f1, B:237:0x00f7, B:239:0x00fb, B:240:0x0100, B:249:0x014d, B:250:0x0151, B:259:0x016e, B:261:0x0185, B:263:0x018f, B:265:0x019e, B:266:0x01a4, B:268:0x01aa, B:270:0x01b5, B:272:0x01b9, B:274:0x01bd, B:276:0x01c3, B:277:0x01c7, B:313:0x02a3, B:305:0x025b, B:282:0x0205, B:284:0x0209, B:286:0x020f, B:289:0x021a, B:292:0x0234, B:293:0x0238, B:287:0x0214, B:295:0x023c, B:296:0x023e), top: B:367:0x00cd, inners: #0, #1, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x038f  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws NumberFormatException {
        Object obj;
        Object obj2;
        long j;
        boolean zA0F;
        int i;
        long j2;
        Object obj3;
        Boolean boolBZU;
        Object next;
        ParticipantInfo participantInfo;
        String str;
        boolean zA00;
        Boolean bool;
        Object obj4;
        Boolean boolBZU2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        TSA tsa = this.A06;
        String str2 = "presenter";
        if (tsa != null) {
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Context contextA0B = AbstractC93734aB.A0B(view);
            tsa.A08 = this;
            tsa.A01 = viewLifecycleOwner;
            tsa.A00 = contextA0B;
            TSA tsa2 = this.A06;
            if (tsa2 != null) {
                if (!tsa2.A03()) {
                    C56483S9v c56483S9v = tsa2.A08;
                    if (c56483S9v == null) {
                        throw AnonymousClass001.A0O();
                    }
                    MigColorScheme migColorScheme = c56483S9v.A08;
                    if (migColorScheme == null) {
                        throw AnonymousClass001.A0O();
                    }
                    LithoView lithoView = c56483S9v.A01;
                    if (lithoView != null) {
                        BZP bzpA05 = C25452Bwq.A05(lithoView.A0A);
                        FbUserSession fbUserSession = c56483S9v.A00;
                        if (fbUserSession == null) {
                            C18N.A1A();
                            throw C0RU.createAndThrow();
                        }
                        bzpA05.A2Q(fbUserSession);
                        bzpA05.A15(migColorScheme.AlR());
                        bzpA05.A2R(migColorScheme);
                        lithoView.A11(bzpA05.A2N());
                    }
                    C273418w c273418wA00 = C273518x.A00(100097);
                    PollingInputParams pollingInputParams = tsa2.A07;
                    str2 = "pollingInputParams";
                    if (pollingInputParams != null) {
                        ThreadKey threadKey = pollingInputParams.A01;
                        C24750yX.A0C(threadKey);
                        if (tsa2.A0I || (((C41201r9) C273418w.A0D(c273418wA00)).A07(threadKey) && threadKey.A1T())) {
                            PollingInputParams pollingInputParams2 = tsa2.A07;
                            if (pollingInputParams2 != null) {
                                String str3 = pollingInputParams2.A04;
                                if (str3 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long j3 = Long.parseLong(str3);
                                LiveData liveDataSwitchMap = null;
                                Context context = tsa2.A00;
                                if (context == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                C57217Sj1 c57217Sj1 = ((TA5) C1Y5.A00("com_facebook_messaging_polling_plugins_interfaces_polldetailsdata_PollDetailsDataInterfaceSpec", "All", new Object[]{context, tsa2.A03, tsa2.A0I ? PollDetailsDataInterfaceSpec$DataSourceOverride.A03 : PollDetailsDataInterfaceSpec$DataSourceOverride.A02, tsa2.A09, tsa2.A0A, threadKey})).A00;
                                AtomicInteger atomicIntegerA15 = C18N.A15();
                                C1YE c1ye = c57217Sj1.A05;
                                c1ye.A05("messaging.polling.polldetailsdata.PollDetailsDataInterfaceSpec", "getPollDetailsLiveData");
                                try {
                                    if (c57217Sj1.A0A == null) {
                                        atomicIntegerA15.getAndIncrement();
                                        C1YE c1ye2 = c57217Sj1.A05;
                                        String strA00 = AbstractC165597oP.A00(165);
                                        c1ye2.A02("messaging.communitymessaging.polls.polldetailsdata.CmPollDetailsDataImplementation");
                                        try {
                                            try {
                                                C4H2 c4h2 = c57217Sj1.A02;
                                                if (c4h2 == null || (boolBZU2 = c4h2.BZU(strA00)) == null) {
                                                    int i2 = C1Y5.A00;
                                                    zA00 = (AbstractC26685Cht.A00 != i2 || (bool = AbstractC26685Cht.A01) == null) ? AbstractC26685Cht.A00(c1ye2, atomicIntegerA15, i2) : bool.booleanValue();
                                                } else {
                                                    zA00 = boolBZU2.booleanValue();
                                                }
                                                if (zA00) {
                                                    PollDetailsDataInterfaceSpec$DataSourceOverride pollDetailsDataInterfaceSpec$DataSourceOverride = c57217Sj1.A07;
                                                    C24750yX.A0G(pollDetailsDataInterfaceSpec$DataSourceOverride, 0);
                                                    if (pollDetailsDataInterfaceSpec$DataSourceOverride == PollDetailsDataInterfaceSpec$DataSourceOverride.A03) {
                                                        Context context2 = c57217Sj1.A00;
                                                        FbUserSession fbUserSession2 = c57217Sj1.A01;
                                                        Capabilities capabilities = c57217Sj1.A08;
                                                        ImmutableList immutableList = c57217Sj1.A09;
                                                        ThreadKey threadKey2 = c57217Sj1.A04;
                                                        C24750yX.A0G(context2, 1);
                                                        C24750yX.A0G(fbUserSession2, 2);
                                                        C24750yX.A0G(capabilities, 3);
                                                        C24750yX.A0G(immutableList, 4);
                                                        C24750yX.A0G(threadKey2, 5);
                                                        CmPollDetailsDataImplementation cmPollDetailsDataImplementation = new CmPollDetailsDataImplementation();
                                                        cmPollDetailsDataImplementation.A00 = context2;
                                                        cmPollDetailsDataImplementation.A01 = fbUserSession2;
                                                        cmPollDetailsDataImplementation.A03 = capabilities;
                                                        cmPollDetailsDataImplementation.A04 = immutableList;
                                                        cmPollDetailsDataImplementation.A02 = threadKey2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c57217Sj1.A03 = cmPollDetailsDataImplementation;
                                                        obj4 = C1Y5.A02;
                                                    } else {
                                                        obj4 = C1Y5.A03;
                                                    }
                                                    c57217Sj1.A0A = obj4;
                                                    C18P.A17(c1ye2);
                                                    obj = c57217Sj1.A0A;
                                                    obj2 = C1Y5.A03;
                                                    try {
                                                        try {
                                                            if (obj == obj2) {
                                                                atomicIntegerA15.getAndIncrement();
                                                                c1ye.A04("messaging.communitymessaging.polls.polldetailsdata.CmPollDetailsDataImplementation", "getPollDetailsLiveData");
                                                                CmPollDetailsDataImplementation cmPollDetailsDataImplementation2 = c57217Sj1.A03;
                                                                J2W j2w = (J2W) AbstractC29061Hl.A06(cmPollDetailsDataImplementation2.A01, 115542);
                                                                Long lA0c = null;
                                                                if (cmPollDetailsDataImplementation2.A02.A1J() && cmPollDetailsDataImplementation2.A03.A00(223) && C18N.A1X(C1CO.A08(), 36318990785657663L)) {
                                                                    Iterator<E> it = cmPollDetailsDataImplementation2.A04.iterator();
                                                                    while (true) {
                                                                        if (!it.hasNext()) {
                                                                            next = null;
                                                                            break;
                                                                        } else {
                                                                            next = it.next();
                                                                            if (((ThreadParticipant) next).A0F) {
                                                                                break;
                                                                            }
                                                                        }
                                                                    }
                                                                    ThreadParticipant threadParticipant = (ThreadParticipant) next;
                                                                    if (threadParticipant != null && (participantInfo = threadParticipant.A05) != null && (str = participantInfo.A0G.f3830id) != null) {
                                                                        lA0c = C18O.A0c(str);
                                                                    }
                                                                }
                                                                C40173J3m c40173J3m = (C40173J3m) AbstractC29061Hl.A06(j2w.A00, 115541);
                                                                liveDataSwitchMap = Transformations.distinctUntilChanged(C5Rs.A00(new C29110DnJ(8, j3, c40173J3m, lA0c), new C22611AoV(c40173J3m, 23)));
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                                c1ye.A00();
                                                                tsa2.A02 = liveDataSwitchMap;
                                                                if (liveDataSwitchMap != null) {
                                                                    TSA.A01(tsa2);
                                                                    LifecycleOwner lifecycleOwner = tsa2.A01;
                                                                    if (lifecycleOwner == null) {
                                                                        throw AnonymousClass001.A0P("Required value was null.");
                                                                    }
                                                                    liveDataSwitchMap.observe(lifecycleOwner, new HUD(new C22404Al4(tsa2, 0), 21));
                                                                }
                                                            } else {
                                                                if (c57217Sj1.A0B == null) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye = c57217Sj1.A05;
                                                                    String strA002 = AbstractC93724aA.A00(33);
                                                                    c1ye.A02("messaging.polling.core.openpolldetailsdata.OpenPollDetailsDataImplementation");
                                                                    try {
                                                                        try {
                                                                            C4H2 c4h22 = c57217Sj1.A02;
                                                                            if ((c4h22 == null || (boolBZU = c4h22.BZU(strA002)) == null) ? AbstractC56225RyY.A1U(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                                                                                Context context3 = c57217Sj1.A00;
                                                                                FbUserSession fbUserSession3 = c57217Sj1.A01;
                                                                                C24750yX.A0G(context3, 1);
                                                                                C24750yX.A0G(fbUserSession3, 2);
                                                                                OpenPollDetailsDataImplementation openPollDetailsDataImplementation = new OpenPollDetailsDataImplementation();
                                                                                openPollDetailsDataImplementation.A00 = context3;
                                                                                openPollDetailsDataImplementation.A01 = fbUserSession3;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                c57217Sj1.A06 = openPollDetailsDataImplementation;
                                                                                obj3 = C1Y5.A02;
                                                                            } else {
                                                                                obj3 = obj2;
                                                                            }
                                                                            c57217Sj1.A0B = obj3;
                                                                            C18P.A17(c1ye);
                                                                        } finally {
                                                                            th = th;
                                                                            j = c1ye.A00;
                                                                            if (!Systrace.A0F(j)) {
                                                                            }
                                                                            i = -1763805368;
                                                                            C0CT.A00(j, i);
                                                                            throw th;
                                                                        }
                                                                    } catch (Exception e) {
                                                                        c57217Sj1.A0B = obj2;
                                                                        throw e;
                                                                    }
                                                                }
                                                                if (c57217Sj1.A0B != obj2) {
                                                                    atomicIntegerA15.getAndIncrement();
                                                                    c1ye.A04("messaging.polling.core.openpolldetailsdata.OpenPollDetailsDataImplementation", "getPollDetailsLiveData");
                                                                    OpenPollDetailsDataImplementation openPollDetailsDataImplementation2 = c57217Sj1.A06;
                                                                    C273418w c273418wA02 = AbstractC29061Hl.A02(openPollDetailsDataImplementation2.A01, 83001);
                                                                    liveDataSwitchMap = Transformations.switchMap(C5Rs.A00(new C29110DnJ(2, j3, openPollDetailsDataImplementation2, c273418wA02), new C22597AoG(openPollDetailsDataImplementation2, 49)), new C29974E3p(35, openPollDetailsDataImplementation2, c273418wA02));
                                                                    j2 = c1ye.A00;
                                                                    if (Systrace.A0F(j2)) {
                                                                        C0CT.A00(j2, 820237276);
                                                                    }
                                                                }
                                                                c1ye.A00();
                                                                tsa2.A02 = liveDataSwitchMap;
                                                                if (liveDataSwitchMap != null) {
                                                                }
                                                            }
                                                        } catch (Exception e2) {
                                                            throw e2;
                                                        }
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        if (!zA0F) {
                                                            throw th;
                                                        }
                                                        i = 820237276;
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                c57217Sj1.A0A = C1Y5.A03;
                                                throw e3;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            j = c1ye2.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = -1763805368;
                                            C0CT.A00(j, i);
                                            throw th;
                                        }
                                    } else {
                                        obj = c57217Sj1.A0A;
                                        obj2 = C1Y5.A03;
                                        if (obj == obj2) {
                                        }
                                    }
                                    C0CT.A00(j, i);
                                    throw th;
                                } catch (Throwable th3) {
                                    c1ye.A00();
                                    throw th3;
                                }
                            }
                        } else if (threadKey.A11()) {
                            Context context4 = tsa2.A00;
                            if (context4 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            SeI seI = new SeI();
                            seI.A00 = context4;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            PollingInputParams pollingInputParams3 = tsa2.A07;
                            if (pollingInputParams3 != null) {
                                String str4 = pollingInputParams3.A04;
                                if (str4 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                long j4 = Long.parseLong(str4);
                                FbUserSession fbUserSession4 = tsa2.A03;
                                long j5 = Long.parseLong(((FbUserSessionImpl) fbUserSession4).A02);
                                TAv tAv = new TAv(tsa2);
                                C24750yX.A0G(fbUserSession4, 0);
                                C37781kC c37781kC = (C37781kC) C1C7.A05(fbUserSession4, 65700);
                                c37781kC.A0J(new C59012Tgj(2, tAv, AnonymousClass001.A0t(), c37781kC, seI), j4, j5);
                            }
                        } else {
                            TSA.A01(tsa2);
                            C57159ShM c57159ShM = (C57159ShM) C273418w.A0D(tsa2.A04);
                            FbUserSession fbUserSession5 = tsa2.A03;
                            PollingInputParams pollingInputParams4 = tsa2.A07;
                            if (pollingInputParams4 != null) {
                                String str5 = pollingInputParams4.A04;
                                if (str5 == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                TAw tAw = new TAw(tsa2);
                                C24750yX.A0G(fbUserSession5, 0);
                                C64352vo c64352vo = new C64352vo(70);
                                c64352vo.A0A(str5, "id");
                                c64352vo.A07("poll_voters_count", 250);
                                C5LB c5lbA0d = ECH.A0d(c57159ShM.A03);
                                C1OB c1obA02 = C1O9.A02(fbUserSession5);
                                C84793wt c84793wtA00 = C84793wt.A00(c64352vo);
                                c84793wtA00.A07 = new C53582a8(303710824046315L);
                                c5lbA0d.A04(new SAH(c57159ShM, tAw, 0), AbstractC119455kA.A00(c1obA02.A03(c84793wtA00)), "task_key_load_poll");
                            }
                        }
                    }
                }
                InterfaceC44599KzJ interfaceC44599KzJ = this.A02;
                if (interfaceC44599KzJ != null) {
                    interfaceC44599KzJ.D5u(false);
                    String string = getString(2132030613);
                    C24750yX.A0C(string);
                    interfaceC44599KzJ.D5a(string);
                    interfaceC44599KzJ.D5c();
                    return;
                }
                return;
            }
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
