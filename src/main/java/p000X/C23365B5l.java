package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.plugins.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.polling.datamodels.PollingPublishedOption;
import com.facebook.messaging.polling.plugins.core.voterslistdataprovider.PollVotersListDataProviderImplementation;
import com.facebook.messaging.polling.plugins.interfaces.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec$DataSourceOverride;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5l */
/* loaded from: classes6.dex */
public final class C23365B5l extends C62082rd implements InterfaceC30064E7b, InterfaceC30063E7a {
    public static final String __redex_internal_original_name = "PollVotersLithoFragment";
    public AbstractC89334Eq A00;
    public FbUserSession A01;
    public LithoView A02;
    public InterfaceC44599KzJ A03;
    public EnumC28011By A04;
    public ThreadKey A05;
    public PollingPublishedOption A06;
    public MigColorScheme A07;
    public String A08;

    @Override // p000X.InterfaceC30064E7b
    public void Ca3(ThreadViewColorScheme threadViewColorScheme) {
        MigColorScheme migColorScheme = threadViewColorScheme.A0E;
        C24750yX.A0C(migColorScheme);
        if (C24750yX.areEqual(this.A07, migColorScheme)) {
            return;
        }
        this.A07 = migColorScheme;
    }

    @Override // p000X.InterfaceC30063E7a
    public void Cwr(InterfaceC44599KzJ interfaceC44599KzJ) {
        C24750yX.A0G(interfaceC44599KzJ, 0);
        this.A03 = interfaceC44599KzJ;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        Serializable serializable;
        int iA02 = C0DX.A02(-1503270945);
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            this.A02 = AbstractC22361AkM.A0G(this);
            this.A08 = bundle2.getString("poll_id");
            Parcelable parcelable = bundle2.getParcelable("poll_published_option");
            if (parcelable != null) {
                this.A06 = (PollingPublishedOption) parcelable;
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 33) {
                    serializable = bundle2.getSerializable("folder_name", EnumC28011By.class);
                } else {
                    serializable = bundle2.getSerializable("folder_name");
                    C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.model.folders.FolderName");
                }
                this.A04 = (EnumC28011By) serializable;
                this.A05 = (ThreadKey) (i2 >= 34 ? bundle2.getParcelable("thread_key", ThreadKey.class) : bundle2.getParcelable("thread_key"));
                LithoView lithoView = this.A02;
                if (lithoView == null) {
                    AbstractC22352AkD.A12();
                    throw C0RU.createAndThrow();
                }
                C0DX.A08(2103598246, iA02);
                return lithoView;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = 351967196;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1897272639;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01a9 A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:134:0x01a3, B:136:0x01a9, B:138:0x01ba, B:139:0x01c1, B:141:0x01c7), top: B:158:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01c1 A[Catch: all -> 0x01f1, TryCatch #0 {all -> 0x01f1, blocks: (B:134:0x01a3, B:136:0x01a9, B:138:0x01ba, B:139:0x01c1, B:141:0x01c7), top: B:158:0x01a3 }] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01fb  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        InterfaceC44599KzJ interfaceC44599KzJ;
        Bundle bundle2;
        C27771D3g c27771D3g;
        boolean z;
        long j;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        PollingPublishedOption pollingPublishedOption = this.A06;
        String str = "option";
        C37556Hsp c37556Hsp = null;
        if (pollingPublishedOption != null) {
            int size = pollingPublishedOption.A00;
            if (size <= 0) {
                size = pollingPublishedOption.A01.size();
            }
            InterfaceC44599KzJ interfaceC44599KzJ2 = this.A03;
            if (interfaceC44599KzJ2 == null) {
                interfaceC44599KzJ = this.A03;
                if (interfaceC44599KzJ != null) {
                    interfaceC44599KzJ.D5u(true);
                }
                bundle2 = this.mArguments;
                if (bundle2 != null) {
                    throw AnonymousClass001.A0O();
                }
                Object parcelable = bundle2.getParcelable("data_source_override");
                this.A01 = C18P.A0K();
                Context contextRequireContext = requireContext();
                FbUserSession fbUserSession = this.A01;
                if (fbUserSession == null) {
                    str = "fbUserSession";
                } else {
                    String str2 = this.A08;
                    if (parcelable == null) {
                        parcelable = PollVotersListDataProviderInterfaceSpec$DataSourceOverride.A02;
                    }
                    Object objA0l = this.A07;
                    if (objA0l == null) {
                        objA0l = AbstractC165617oR.A0l(this, 66203);
                    }
                    PollingPublishedOption pollingPublishedOption2 = this.A06;
                    if (pollingPublishedOption2 != null) {
                        C26727Cia c26727Cia = (C26727Cia) C1Y5.A00("com_facebook_messaging_polling_plugins_interfaces_pollvoterslistdata_PollVotersListDataProviderInterfaceSpec", "All", new Object[]{contextRequireContext, fbUserSession, str2, parcelable, objA0l, pollingPublishedOption2, this.A04, this.A05, getParentFragmentManager(), new C27463CvX(this)});
                        CRR crr = new CRR();
                        crr.A00 = c26727Cia;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                        C27771D3g c27771D3g2 = crr.A00.A00;
                        AtomicInteger atomicIntegerA15 = C18N.A15();
                        C1YE c1ye = c27771D3g2.A07;
                        c1ye.A05("messaging.polling.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec", "observe");
                        try {
                            try {
                                try {
                                    try {
                                        if (!C27771D3g.A00(c27771D3g2)) {
                                            if (C27771D3g.A01(c27771D3g2)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.polling.core.voterslistdataprovider.PollVotersListDataProviderImplementation", "observe");
                                                PollVotersListDataProviderImplementation pollVotersListDataProviderImplementation = c27771D3g2.A09;
                                                ((C114305Yu) C273418w.A0D(pollVotersListDataProviderImplementation.A02)).A00(C18N.A0d(UserKey.A03(pollVotersListDataProviderImplementation.A03.A01))).A01(new DM7(pollVotersListDataProviderImplementation, 0));
                                            }
                                            c1ye.A00();
                                            c27771D3g = crr.A00.A00;
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye = c27771D3g.A07;
                                            c1ye.A05("messaging.polling.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec", "isDataPaginated");
                                            if (!C27771D3g.A00(c27771D3g)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.communitymessaging.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation", "isDataPaginated");
                                                z = true;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                if (z) {
                                                    c37556Hsp = new C37556Hsp(new C22590Ao9(crr, 20));
                                                }
                                            } else if (C27771D3g.A01(c27771D3g)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye.A04("messaging.polling.core.voterslistdataprovider.PollVotersListDataProviderImplementation", "isDataPaginated");
                                                z = false;
                                                j = c1ye.A00;
                                                if (Systrace.A0F(j)) {
                                                    C0CT.A00(j, 820237276);
                                                }
                                                c1ye.A00();
                                                if (z) {
                                                }
                                            }
                                            this.A00 = c37556Hsp;
                                            return;
                                        }
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.polls.votersdataprovider.CommunityMessagingVotersDataProviderImplementation", "observe");
                                        CommunityMessagingVotersDataProviderImplementation communityMessagingVotersDataProviderImplementation = c27771D3g2.A04;
                                        String str3 = communityMessagingVotersDataProviderImplementation.A09;
                                        if (str3 == null) {
                                            throw AnonymousClass001.A0O();
                                        }
                                        J3n j3n = (J3n) AbstractC29061Hl.A06(communityMessagingVotersDataProviderImplementation.A02, 115543);
                                        long j2 = Long.parseLong(str3);
                                        long jA09 = AbstractC93734aB.A09(communityMessagingVotersDataProviderImplementation.A05.A04);
                                        FbUserSession fbUserSession2 = j3n.A00;
                                        C52742Wq c52742Wq = (C52742Wq) C273418w.A0D(j3n.A01);
                                        C24750yX.A0H(fbUserSession2, 1, c52742Wq);
                                        CVk cVk = new CVk();
                                        cVk.A05 = fbUserSession2;
                                        cVk.A06 = c52742Wq;
                                        cVk.A01 = j2;
                                        cVk.A00 = jA09;
                                        C5Rt c5RtA00 = C5Rs.A00(C29675DwU.A00(cVk, 9), E33.A00);
                                        cVk.A03 = c5RtA00;
                                        C5Rt c5RtA002 = C5Rs.A00(C29675DwU.A00(cVk, 10), C29937E2e.A00);
                                        cVk.A04 = c5RtA002;
                                        cVk.A07 = new C46117Lql();
                                        LiveData liveDataDistinctUntilChanged = Transformations.distinctUntilChanged(AbstractC26232CZp.A00(c5RtA002, c5RtA00, new C22461Am1(cVk, 26)));
                                        cVk.A02 = liveDataDistinctUntilChanged;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        communityMessagingVotersDataProviderImplementation.A08 = cVk;
                                        DGL.A00(viewLifecycleOwner, liveDataDistinctUntilChanged, C29964E3f.A00(communityMessagingVotersDataProviderImplementation, 46), 48);
                                        if (!C27771D3g.A00(c27771D3g)) {
                                        }
                                        this.A00 = c37556Hsp;
                                        return;
                                    } finally {
                                    }
                                    C18P.A18(c1ye);
                                    c1ye.A00();
                                    c27771D3g = crr.A00.A00;
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye = c27771D3g.A07;
                                    c1ye.A05("messaging.polling.pollvoterslistdata.PollVotersListDataProviderInterfaceSpec", "isDataPaginated");
                                } catch (Throwable th) {
                                    C18P.A18(c1ye);
                                    throw th;
                                }
                            } catch (Exception e) {
                                throw e;
                            }
                        } finally {
                        }
                    }
                }
            } else {
                LithoView lithoView = this.A02;
                if (lithoView == null) {
                    str = "lithoView";
                } else {
                    Resources resources = lithoView.getResources();
                    Integer numValueOf = Integer.valueOf(size);
                    PollingPublishedOption pollingPublishedOption3 = this.A06;
                    if (pollingPublishedOption3 != null) {
                        String quantityString = resources.getQuantityString(R.plurals._name_removed__res_0x7f1200ea, size, numValueOf, pollingPublishedOption3.A05);
                        C24750yX.A0C(quantityString);
                        interfaceC44599KzJ2.D5a(quantityString);
                        interfaceC44599KzJ = this.A03;
                        if (interfaceC44599KzJ != null) {
                        }
                        bundle2 = this.mArguments;
                        if (bundle2 != null) {
                        }
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
