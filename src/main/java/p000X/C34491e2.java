package p000X;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.litho.LithoView;
import com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentInvisible;
import com.facebook.messaging.analytics.ttrc.surface.folder.event.FolderFragmentVisible;
import com.facebook.messaging.archivedchats.plugins.archivedchats.archivedfoldersemptystate.ArchivedFolderEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.DirectAddDisclosureBottomSheetFragment;
import com.facebook.messaging.communitymessaging.directadd.disclosurebottomsheet.model.DisclosureBottomSheetParentSurface;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.communitymessaging.plugins.channellist.channellistemptystate.ChannelListAdmodsEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.itemslogging.ChannelListItemsLoggingImplementation;
import com.facebook.messaging.communitymessaging.plugins.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation;
import com.facebook.messaging.communitymessaging.plugins.channelorganization.manageemptystate.managechannelemptystate.ManageChannelEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.communitieschatsdrawerfoldersection.folderemptystate.CommunitiesFolderEmptyStateImplementation;
import com.facebook.messaging.communitymessaging.plugins.directadd.foldersbottomsheet.DirectAddFoldersBottomSheetImplementation;
import com.facebook.messaging.history.plugins.HistoryKillSwitch;
import com.facebook.messaging.inbox.impressiontracker.model.InboxSourceLoggingData;
import com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel;
import com.facebook.messaging.inboxfolders.model.FoldersEmptyStateDecorImage;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.itemslogger.SpamFolderItemsLoggerImplementation;
import com.facebook.messaging.navigation.home.drawer.model.DrawerFolderKey;
import com.facebook.messaging.service.model.MarkThreadFields;
import com.facebook.messaging.service.model.MarkThreadsParams;
import com.facebook.messaging.threadlist.multiselect.broadcast.MultiSelectBroadcastReceiver$BulkActionsConfig;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.threadlist.MessageRequestsHomeFragment;
import com.facebook.messenger.platform_logger.MPLTracker;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.events.common.data.RequestLoadMoreData;
import com.facebook.xapp.messaging.events.common.lifecycle.OnDestroy;
import com.facebook.xapp.messaging.events.common.lifecycle.OnInvisible;
import com.facebook.xapp.messaging.events.common.lifecycle.OnPause;
import com.facebook.xapp.messaging.events.common.lifecycle.OnVisible;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.facebook.xapp.messaging.threadlist.events.OnThreadTypeFilterChanged;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.mapbox.mapboxsdk.C0424R;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.1e2 */
/* loaded from: classes2.dex */
public final class C34491e2 extends C62082rd implements CallerContextable, C4IY, C4EI {
    public static final String __redex_internal_original_name = "FoldersFragment";
    public FbUserSession A01;
    public InterfaceC875145m A05;
    public C0M4 A06;
    public C1GB A07;
    public LithoView A08;
    public C4W2 A09;
    public C27616Cyg A0A;
    public C35401fu A0B;
    public C44791xx A0C;
    public C44941yE A0D;
    public C4KC A0E;
    public C35521g8 A0F;
    public C27599CyL A0G;
    public C3AV A0H;
    public C22943AuF A0I;
    public C3AW A0J;
    public C65422xj A0K;
    public C3HG A0L;
    public C3HH A0M;
    public C3GZ A0N;
    public EnumC28011By A0O;
    public ThreadKey A0P;
    public C4CP A0Q;
    public InterfaceC75833dh A0R;
    public C37311jI A0S;
    public C22798Arq A0T;
    public C69643Gt A0U;
    public InterfaceC875945w A0V;
    public ParcelableSecondaryData A0W;
    public ImmutableList A0Y;
    public Long A0Z;
    public Runnable A0a;
    public String A0b;
    public boolean A0c;
    public boolean A0e;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public C65422xj A0k;
    public C3C1 A0l;
    public C3AZ A0m;
    public C124375tN A0n;
    public boolean A0p;
    public final C34921ew A0r = new C34921ew(this, __redex_internal_original_name);
    public final C3GV A12 = new C3GV();
    public boolean A0d = false;
    public boolean A0f = true;
    public boolean A0o = false;
    public final C0M4 A11 = new C27801Bb(this, 68269);
    public final C0M4 A0v = C271918d.A00(67960);
    public final C0M4 A0w = C271918d.A00(65895);
    public final C0M4 A0u = C271918d.A00(65897);
    public final C0M4 A0y = C271818c.A00(67327);
    public final C0M4 A0z = C271818c.A00(67762);
    public final C0M4 A0t = C271918d.A00(100287);
    public final C0M4 A16 = C271818c.A00(66011);
    public final C0M4 A0x = C271818c.A00(67351);
    public final C0M4 A0s = C271918d.A00(147656);
    public final C0M4 A10 = C271918d.A00(67747);
    public final C0M4 A17 = C271918d.A00(16995);
    public final C0M4 A15 = C271918d.A00(82767);
    public boolean A0g = true;
    public C33901cz A0X = C33901cz.A01;
    public C4EB A04 = null;
    public C4EB A02 = null;
    public C4EB A03 = null;
    public AbstractC10740Re A00 = null;
    public final AbstractC89334Eq A0q = new AbstractC89334Eq() { // from class: X.2yG
        @Override // p000X.AbstractC89334Eq
        public void A06(RecyclerView recyclerView, int i) {
            if (i == 0) {
                ((C1OI) this.A00.A0x.get()).A02 = false;
            } else if (i == 1 || i == 2) {
                ((C1OI) this.A00.A0x.get()).A02 = true;
            }
        }

        @Override // p000X.AbstractC89334Eq
        public void A07(RecyclerView recyclerView, int i, int i2) {
            boolean z = !recyclerView.canScrollVertically(-1);
            C34491e2 c34491e2 = this.A00;
            recyclerView.canScrollVertically(1);
            if (z != c34491e2.A0g) {
                c34491e2.A0g = z;
            }
        }
    };
    public final C4FL A18 = new C65002wy(this, 0);
    public final C3GW A19 = new C3GW(this);
    public final C33780Fvb A1A = new C33780Fvb(this);
    public final C3GX A13 = new Object() { // from class: X.3GX
        public C3GX() {
        }
    };
    public final C3GY A1B = new Object() { // from class: X.3GY
        public C3GY() {
        }
    };
    public final C4GZ A14 = new C3SM(this, 0);

    public static final Pair A01(C35581gE c35581gE, Set set) {
        ImmutableList.Builder builder = ImmutableList.builder();
        C4GG c4ggA0e = C18N.A0e(c35581gE.A00());
        int i = 0;
        while (c4ggA0e.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(c4ggA0e);
            if (set.contains(threadSummaryA0M.A0i)) {
                builder.add((Object) threadSummaryA0M);
                if (C2P5.A0H(threadSummaryA0M)) {
                    i++;
                }
            }
        }
        return C18O.A09(builder.build(), i);
    }

    public static C34491e2 A02(C70203Jt c70203Jt) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("title", c70203Jt.A03);
        bundleA0G.putSerializable("folder_name", c70203Jt.A00());
        bundleA0G.putBoolean("app_bar_enabled", c70203Jt.A04);
        bundleA0G.putParcelable("extra_data_key", c70203Jt.A01);
        bundleA0G.putParcelable(AbstractC93724aA.A00(8), c70203Jt.A00);
        bundleA0G.putSerializable("category_id_key", c70203Jt.A02);
        bundleA0G.putBoolean("setup_for_new_tab_bar_key", c70203Jt.A05);
        C34491e2 c34491e2 = new C34491e2();
        c34491e2.setArguments(bundleA0G);
        return c34491e2;
    }

    public static EnumC35341fo A03(C34491e2 c34491e2) {
        AbstractC68883Dl abstractC68883Dl = AbstractC68883Dl.$redex_init_class;
        switch (c34491e2.A0O.ordinal()) {
            case 2:
            case 3:
                return EnumC35341fo.A0D;
            case 4:
                return EnumC35341fo.A03;
            case 14:
                return EnumC35341fo.A0C;
            case 15:
                return EnumC35341fo.A0E;
            case 16:
                return EnumC35341fo.A08;
            case 17:
                return EnumC35341fo.A06;
            case 21:
                return EnumC35341fo.A0B;
            case 23:
                return EnumC35341fo.A05;
            case 26:
                return EnumC35341fo.A0G;
            case 31:
                return EnumC35341fo.A09;
            case 34:
                return EnumC35341fo.A0F;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                return EnumC35341fo.A0H;
            default:
                return EnumC35341fo.A0A;
        }
    }

    public static String A04(EnumC28011By enumC28011By, Long l, String str) {
        String strA0n;
        String strName = enumC28011By.name();
        if (l != null) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("category_");
            sbA0k.append(l);
            sbA0k.append("_");
            strA0n = C18P.A0n(str, "_", sbA0k);
        } else {
            strA0n = "";
        }
        return AbstractC10760Rg.A0x(strName, "_", strA0n, "fragment");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A05(final Context context, final C34491e2 c34491e2) {
        boolean z;
        ImmutableList immutableListM410of = ImmutableList.m410of();
        C65422xj c65422xj = c34491e2.A0k;
        if (c65422xj != null) {
            ArrayList arrayListAyz = c65422xj.A00.A00.Ayz();
            ImmutableList.Builder builder = ImmutableList.builder();
            Iterator it = arrayListAyz.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    builder.add(next);
                }
            }
            immutableListM410of = builder.build();
        }
        C61612qq c61612qq = (C61612qq) c34491e2.A17.get();
        FbUserSession fbUserSession = c34491e2.A01;
        if (fbUserSession == null) {
            Preconditions.checkNotNull(fbUserSession);
            throw C0RU.createAndThrow();
        }
        Context contextRequireContext = c34491e2.requireContext();
        int iAbh = ((MigColorScheme) AbstractC272018e.A08(context, null, 66203)).Abh();
        E8C e8c = new E8C() { // from class: X.2xl
            @Override // p000X.E8C
            public ImmutableList Az2() {
                C34491e2 c34491e22 = c34491e2;
                Context context2 = context;
                C65412xi c65412xi = (C65412xi) c34491e22.A0t.get();
                FbUserSession fbUserSession2 = c34491e22.A01;
                Preconditions.checkNotNull(fbUserSession2);
                EnumC28011By enumC28011By = c34491e22.A0O;
                C0X0 childFragmentManager = c34491e22.mHost != null ? c34491e22.mChildFragmentManager : c34491e22.getChildFragmentManager();
                InterfaceC875145m interfaceC875145m = c34491e22.A05;
                Long l = c34491e22.A0Z;
                C65422xj c65422xjA00 = c65412xi.A00(context2, childFragmentManager, fbUserSession2, interfaceC875145m, c34491e22.A0L, enumC28011By, c34491e22.A0P, c34491e22.A0W, c34491e22.A0X, l);
                c34491e22.A0K = c65422xjA00;
                return c65422xjA00 != null ? ImmutableList.copyOf((Collection) c65422xjA00.A00.A00.Ayz()) : ImmutableList.m410of();
            }
        };
        E8D e8d = new E8D() { // from class: X.2xm
            @Override // p000X.E8D
            public void CEf() {
                C34491e2 c34491e22 = this.A00;
                Preconditions.checkNotNull(c34491e22.A01);
                EnumC28011By enumC28011By = c34491e22.A0O;
                ParcelableSecondaryData parcelableSecondaryData = c34491e22.A0W;
                ThreadKey threadKey = c34491e22.A0P;
                c34491e22.requireContext();
                if (enumC28011By == EnumC28011By.A0E) {
                    ((C22724AqU) AbstractC272018e.A05(83048)).A03(new CommunityMessagingLoggerModel(null, null, (threadKey == null || !threadKey.A1K()) ? null : C18O.A0g(threadKey), AbstractC34254GEx.A01(parcelableSecondaryData), null, null, "ellipsis_button", "channel_list", "render_channel_list_menu", "messenger", null, null));
                }
            }
        };
        C37311jI c37311jI = c34491e2.A0S;
        if (c37311jI.A01) {
            z = c37311jI.A02.size() == 0;
        }
        C22798Arq c22798ArqA04 = c61612qq.A04(contextRequireContext, fbUserSession, e8c, e8d, immutableListM410of, iAbh, z);
        c34491e2.A0T = c22798ArqA04;
        c34491e2.A0Y = ImmutableList.m411of((Object) c22798ArqA04);
    }

    private void A06(Bundle bundle) {
        Preconditions.checkNotNull(bundle);
        this.A0b = bundle.getString("title");
        Serializable serializable = bundle.getSerializable("folder_name");
        Preconditions.checkNotNull(serializable);
        this.A0O = (EnumC28011By) serializable;
        this.A0c = bundle.getBoolean("app_bar_enabled", true);
        this.A0P = (ThreadKey) bundle.getParcelable(AbstractC93724aA.A00(8));
        this.A0W = (ParcelableSecondaryData) bundle.getParcelable("extra_data_key");
        this.A0Z = (Long) bundle.getSerializable("category_id_key");
        this.A0p = bundle.getBoolean("setup_for_new_tab_bar_key", false);
        EnumC28011By enumC28011By = this.A0O;
        C4GK c4gk = this.A09;
        if (c4gk != null) {
            A1U(c4gk);
        }
        this.A0s.get();
        C35441fy c35441fy = (C35441fy) this.A10.get();
        C24750yX.A0G(c35441fy, 1);
        C4W2 c4w2 = new C4W2();
        c4w2.A00 = c35441fy;
        c4w2.A02 = AnonymousClass016.A00(C0RG.A01, C3c3.A00);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c4w2;
        C24750yX.A0H(enumC28011By, 1, A03(this));
        C35441fy c35441fy2 = c4w2.A00;
        A1T(c35441fy2);
        c35441fy2.A00 = "folder";
        c4w2.A01 = enumC28011By;
    }

    public static void A07(InterfaceC875145m interfaceC875145m, C70203Jt c70203Jt) {
        if (interfaceC875145m.Baj()) {
            interfaceC875145m.DA5(A02(c70203Jt), A04(c70203Jt.A00(), c70203Jt.A02, c70203Jt.A03));
        }
    }

    public static void A08(C34491e2 c34491e2) {
        if (c34491e2.mView == null || !c34491e2.A05.Baj()) {
            return;
        }
        c34491e2.A05.Coh(A04(c34491e2.A0O, c34491e2.A0Z, c34491e2.A0b));
    }

    public static void A09(C34491e2 c34491e2) {
        boolean z;
        C0M4 c0m4 = c34491e2.A0t;
        C65412xi c65412xi = (C65412xi) c0m4.get();
        Context contextRequireContext = c34491e2.requireContext();
        FbUserSession fbUserSession = c34491e2.A01;
        Preconditions.checkNotNull(fbUserSession);
        EnumC28011By enumC28011By = c34491e2.A0O;
        C0X0 childFragmentManager = c34491e2.mHost != null ? c34491e2.mChildFragmentManager : c34491e2.getChildFragmentManager();
        c34491e2.A0K = c65412xi.A00(contextRequireContext, childFragmentManager, fbUserSession, c34491e2.A05, c34491e2.A0L, enumC28011By, c34491e2.A0P, c34491e2.A0W, c34491e2.A0X, c34491e2.A0Z);
        C65412xi c65412xi2 = (C65412xi) c0m4.get();
        Context contextRequireContext2 = c34491e2.requireContext();
        FbUserSession fbUserSession2 = c34491e2.A01;
        Preconditions.checkNotNull(fbUserSession2);
        EnumC28011By enumC28011By2 = c34491e2.A0O;
        C0X0 childFragmentManager2 = c34491e2.mHost != null ? c34491e2.mChildFragmentManager : c34491e2.getChildFragmentManager();
        InterfaceC875145m interfaceC875145m = c34491e2.A05;
        Long l = c34491e2.A0Z;
        ParcelableSecondaryData parcelableSecondaryData = c34491e2.A0W;
        C33901cz c33901cz = c34491e2.A0X;
        ThreadKey threadKey = c34491e2.A0P;
        C3HG c3hg = c34491e2.A0L;
        boolean z2 = c34491e2.A0S.A01;
        boolean z3 = c34491e2.A1X() != 0;
        C0SN c0sn = c34491e2.A0S.A02;
        int size = c0sn.size();
        ImmutableSet immutableSetA08 = ImmutableSet.A08(c0sn);
        C24750yX.A0C(immutableSetA08);
        C4GG it = c34491e2.A0F.A00().A00().iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            ThreadKey threadKey2 = ((ThreadSummary) it.next()).A0i;
            if (immutableSetA08.contains(threadKey2) && ThreadKey.A0l(threadKey2)) {
                z = true;
                break;
            }
        }
        MultiSelectBroadcastReceiver$BulkActionsConfig multiSelectBroadcastReceiver$BulkActionsConfig = new MultiSelectBroadcastReceiver$BulkActionsConfig(size, z2, z3, false, z, false, false);
        C24750yX.A0G(fbUserSession2, 1);
        C24750yX.A0G(enumC28011By2, 2);
        C24750yX.A0G(childFragmentManager2, 3);
        C24750yX.A0G(interfaceC875145m, 4);
        C24750yX.A0G(c33901cz, 7);
        C24750yX.A0G(c3hg, 9);
        c34491e2.A0k = (!((enumC28011By2 == EnumC28011By.A0E && threadKey != null) || enumC28011By2 == EnumC28011By.A0O || enumC28011By2 == EnumC28011By.A09 || enumC28011By2 == EnumC28011By.A0N || enumC28011By2 == EnumC28011By.A0F) || parcelableSecondaryData == null) ? null : new C65422xj((C65432xk) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_menu_FoldersMenuItemInterfaceSpec", "ProminentItems", new Object[]{contextRequireContext2, parcelableSecondaryData, c33901cz, enumC28011By2, interfaceC875145m, childFragmentManager2, fbUserSession2, threadKey, l, c65412xi2.A00, c3hg, multiSelectBroadcastReceiver$BulkActionsConfig}));
    }

    public static void A0A(C34491e2 c34491e2, ImmutableList immutableList, boolean z) {
        String str;
        boolean z2;
        Throwable th;
        long j;
        Uri uri;
        C1GB c1gbMakeShallowCopy;
        boolean zA0F;
        c34491e2.A0C.A04(immutableList);
        LithoView lithoView = c34491e2.A08;
        C65392xg c65392xg = new C65392xg(lithoView.A0A, new C77373ia());
        EnumC28011By enumC28011By = c34491e2.A0O;
        C77373ia c77373ia = c65392xg.A01;
        c77373ia.A0H = enumC28011By;
        BitSet bitSet = c65392xg.A02;
        bitSet.set(5);
        ParcelableSecondaryData parcelableSecondaryData = c34491e2.A0W;
        c77373ia.A09 = (parcelableSecondaryData == null || ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null) == null) ? null : ((CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)).A02;
        bitSet.set(3);
        c77373ia.A0I = (MigColorScheme) AbstractC272018e.A08(c34491e2.A08.getContext(), null, 66203);
        bitSet.set(2);
        FbUserSession fbUserSession = c34491e2.A01;
        Preconditions.checkNotNull(fbUserSession);
        c77373ia.A04 = fbUserSession;
        bitSet.set(4);
        ENH enh = (ENH) c34491e2.A0F.A00().A00.A02(null, ENH.class);
        if (enh == null || (str = enh.A03) == null) {
            str = c34491e2.A0b;
        }
        c77373ia.A0O = str;
        c77373ia.A0Q = c34491e2.A0c;
        bitSet.set(1);
        Context context = c34491e2.A08.getContext();
        ParcelableSecondaryData parcelableSecondaryData2 = c34491e2.A0W;
        if (parcelableSecondaryData2 == null) {
            parcelableSecondaryData2 = ParcelableSecondaryData.A01;
        }
        InterfaceC875145m interfaceC875145m = c34491e2.A05;
        ThreadKey threadKey = c34491e2.A0P;
        FbUserSession fbUserSession2 = c34491e2.A01;
        if (fbUserSession2 == null) {
            Preconditions.checkNotNull(fbUserSession2);
            throw C0RU.createAndThrow();
        }
        C22792Ark c22792Ark = ((C22793Arl) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_profilepicture_FoldersFragmentProfileImageClickHandlerInterfaceSpec", "All", new Object[]{context, parcelableSecondaryData2, interfaceC875145m, threadKey, fbUserSession2})).A00;
        AtomicInteger atomicInteger = C1Y5.A04;
        atomicInteger.getAndIncrement();
        C1YE c1ye = c22792Ark.A02;
        c1ye.A05("messaging.inboxfolders.profilepicture.FoldersFragmentProfileImageClickHandlerInterfaceSpec", "isClickable");
        try {
            if (C22792Ark.A00(c22792Ark)) {
                atomicInteger.getAndIncrement();
                c1ye.A04("messaging.communitymessaging.channellist.communityprofileimage.CommunityProfileImageClickHandlerImplementation", "isClickable");
                try {
                    try {
                        CommunityProfileImageClickHandlerImplementation communityProfileImageClickHandlerImplementation = c22792Ark.A00;
                        z2 = ((C52712Wn) communityProfileImageClickHandlerImplementation.A04.A00.get()).A00(97, communityProfileImageClickHandlerImplementation.A06.A0w());
                        long j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                        throw th;
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } else {
                c1ye.A00();
                z2 = false;
            }
            c77373ia.A0V = z2;
            bitSet.set(12);
            c77373ia.A0D = c34491e2.A0G;
            bitSet.set(6);
            ENH enh2 = (ENH) c34491e2.A0F.A00().A00.A02(null, ENH.class);
            if (enh2 == null || (uri = enh2.A01) == null) {
                uri = null;
            }
            c77373ia.A01 = uri;
            c77373ia.A0N = immutableList;
            bitSet.set(11);
            c77373ia.A0B = c34491e2.A0D;
            bitSet.set(10);
            c77373ia.A0A = c34491e2.A0C;
            bitSet.set(9);
            c77373ia.A0C = c34491e2.A0E;
            bitSet.set(13);
            c77373ia.A0G = c34491e2.A0N;
            bitSet.set(18);
            c77373ia.A0F = c34491e2.A0M;
            c77373ia.A03 = c34491e2.A0q;
            bitSet.set(15);
            c77373ia.A0M = c34491e2.A0Y;
            c77373ia.A0E = new C22794Arm(c34491e2);
            bitSet.set(7);
            C272118f.A01(67967);
            EnumC28011By enumC28011By2 = c34491e2.A0O;
            boolean z3 = true;
            if (enumC28011By2 == EnumC28011By.A0O || enumC28011By2 == EnumC28011By.A09 ? c34491e2.A01 == null : enumC28011By2 != EnumC28011By.A0W && enumC28011By2 != EnumC28011By.A0F && enumC28011By2 != EnumC28011By.A0N) {
                z3 = false;
            }
            c77373ia.A0R = z3;
            C1GB c1gb = c34491e2.A07;
            c77373ia.A05 = c1gb == null ? null : c1gb.makeShallowCopy();
            C3GV c3gv = c34491e2.A12;
            MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(c34491e2.A08.getContext(), null, 66203);
            C24750yX.A0G(migColorScheme, 0);
            C3AY c3ay = c3gv.A00;
            if (c3ay != null) {
                C30407ELr c30407ELr = c3ay.A00.A00;
                atomicInteger.getAndIncrement();
                c1ye = c30407ELr.A07;
                c1ye.A05("messaging.inboxfolders.subheader.FoldersSubheaderInterfaceSpec", "getComponent");
                if (C30407ELr.A01(c30407ELr)) {
                    atomicInteger.getAndIncrement();
                    c1ye.A04("messaging.communitymessaging.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation", "getComponent");
                    try {
                        try {
                            CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = c30407ELr.A04;
                            C1GB c479929i = ((FbSharedPreferences) communityMessagingFolderSubheaderImplementation.A03.A00.get()).Ac7(communityMessagingFolderSubheaderImplementation.A09, false) ? new C479929i() : new C22800Ars(communityMessagingFolderSubheaderImplementation.A01, migColorScheme, Boolean.valueOf(communityMessagingFolderSubheaderImplementation.A0C.get()), Long.valueOf(communityMessagingFolderSubheaderImplementation.A0E.get()), Long.valueOf(communityMessagingFolderSubheaderImplementation.A0D.get()));
                            if (zA0F) {
                                C0CT.A00(c1ye.A00, 820237276);
                            }
                            c1ye.A00();
                            c1gbMakeShallowCopy = c479929i.makeShallowCopy();
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                        th = th;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } else {
                    c1gbMakeShallowCopy = null;
                }
            } else {
                c1gbMakeShallowCopy = null;
            }
            c77373ia.A07 = c1gbMakeShallowCopy;
            c77373ia.A06 = null;
            c65392xg.A2E(true);
            c77373ia.A0K = new EN2(c34491e2);
            bitSet.set(17);
            c77373ia.A0J = A0B(c34491e2) ? new C63972v5(c34491e2, 0) : null;
            c77373ia.A0S = A0B(c34491e2);
            InterfaceC875945w interfaceC875945w = c34491e2.A0V;
            if (interfaceC875945w == null) {
                interfaceC875945w = C96P.A00;
            }
            c77373ia.A0L = interfaceC875945w;
            bitSet.set(16);
            C37311jI c37311jI = c34491e2.A0S;
            c77373ia.A0U = c37311jI.A01;
            c77373ia.A00 = c37311jI.A02.size();
            c34491e2.A0z.get();
            C24750yX.A0G(c34491e2.A01, 0);
            c77373ia.A0P = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052385559764L);
            bitSet.set(0);
            c77373ia.A02 = c34491e2.mFragmentManager;
            bitSet.set(8);
            c77373ia.A08 = (C50932Nd) c34491e2.A0y.get();
            bitSet.set(14);
            c77373ia.A0T = c34491e2.A0O == EnumC28011By.A0F;
            AbstractC88894Cm.A05(bitSet, c65392xg.A03, 19);
            if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                c65392xg.A0D();
            }
            if (z) {
                lithoView.A11(c77373ia);
            } else {
                lithoView.A10(c77373ia);
            }
        } finally {
            c1ye.A00();
        }
    }

    public static boolean A0B(C34491e2 c34491e2) {
        C272118f.A01(68049);
        return c34491e2.A0p && !C34831en.A00();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x014c  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) throws Throwable {
        String strA01;
        Long l;
        C35401fu c35401fu;
        int i;
        FbUserSession fbUserSession;
        this.A01 = ((C19p) this.A16.get()).A02();
        Context contextRequireContext = requireContext();
        C34921ew c34921ew = this.A0r;
        c34921ew.A00 = contextRequireContext;
        final C23K c23k = (C23K) C1C7.A04(this.A01, 66145);
        this.A06 = C271818c.A00(67834);
        this.A0S = (C37311jI) c34921ew.A00(68240);
        this.A0B = (C35401fu) c34921ew.A00(69568);
        this.A0S.A00 = new C4DZ() { // from class: X.3SC
            @Override // p000X.C4DZ
            public final void CT8() {
            }
        };
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.A0o = activity.getIntent().getBooleanExtra("from_notification", false);
        }
        this.A0V = AbstractC35351fp.A00(contextRequireContext, this.A01, c34921ew, this.A0P, A03(this));
        A06(this.mArguments);
        if (this.A0O == EnumC28011By.A0F && (fbUserSession = this.A01) != null) {
            this.A0A = new C27616Cyg(fbUserSession);
        }
        final Context contextRequireContext2 = requireContext();
        AbstractC272018e.A05(67414);
        Context contextRequireContext3 = requireContext();
        FbUserSession fbUserSession2 = this.A01;
        Preconditions.checkNotNull(fbUserSession2);
        C35521g8 c35521g8 = new C35521g8(contextRequireContext3, fbUserSession2, this, c34921ew, C96P.A00, ImmutableList.m411of((Object) A03(this)));
        this.A0F = c35521g8;
        c35521g8.A05(this.A0O);
        if (this.A0O == EnumC28011By.A0L) {
            this.A0F.A06(EnumC28201Db.A0A);
        }
        ThreadKey threadKey = this.A0P;
        if (threadKey != null) {
            C35541gA c35541gA = this.A0F.A07;
            C02M.A05("InboxLoaderCoordinator.setParentThreadKey", -811857344);
            try {
                C35651gL c35651gL = c35541gA.A01;
                if (c35651gL == null) {
                    C24750yX.A0O("itemSupplierPluginLifecycle");
                    throw C0RU.createAndThrow();
                }
                C35641gK c35641gKA00 = C35651gL.A00(c35651gL);
                Long l2 = c35641gKA00.A04;
                c35651gL.A05(new C35641gK(c35641gKA00.A00, c35641gKA00.A01, threadKey, c35641gKA00.A03, l2, c35641gKA00.A05, C18N.A0y(c35641gKA00.A06), true));
                C02M.A00(390178778);
                strA01 = AbstractC34254GEx.A01(this.A0W);
                if (strA01 != null) {
                    l = this.A0Z;
                    if (l != null) {
                    }
                    this.A0F.A07.observe(this, new Observer() { // from class: X.2xh
                        /* JADX WARN: Code restructure failed: missing block: B:100:0x01e0, code lost:
                        
                            if (p000X.EM6.A01(r10) == false) goto L129;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:101:0x01e2, code lost:
                        
                            r7.getAndIncrement();
                            r0.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logLoadedItems");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
                        
                            r7 = r10.A03;
                            r6 = r7.A03;
                            r16 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:103:0x01f0, code lost:
                        
                            if (r6 == null) goto L127;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:104:0x01f2, code lost:
                        
                            r4 = (com.facebook.messaging.communitymessaging.model.CommunityExtraData) com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData.A01(r6, com.facebook.messaging.communitymessaging.model.CommunityExtraData.class, null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:105:0x01fa, code lost:
                        
                            if (r4 == null) goto L127;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:106:0x01fc, code lost:
                        
                            r12 = r4.A07;
                            r16 = java.lang.Long.valueOf(r4.A00);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:107:0x0204, code lost:
                        
                            r6 = (p000X.C22724AqU) p000X.AbstractC272018e.A05(83048);
                            r15 = p000X.C18N.A0e(r3);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:109:0x0215, code lost:
                        
                            if (r15.hasNext() == false) goto L166;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:110:0x0217, code lost:
                        
                            r4 = (p000X.InterfaceC877646s) r15.next();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:111:0x0221, code lost:
                        
                            if (r4.Auj() != r8) goto L169;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:112:0x0223, code lost:
                        
                            r13 = r7.A01;
                            r20 = java.lang.String.valueOf(r16);
                            r11 = ((p000X.C29B) r4).A01;
                            r22 = java.lang.String.valueOf(r11.A0i.A04);
                            p000X.C272118f.A01(101187);
                            r4 = r7.A03;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:113:0x023d, code lost:
                        
                            if (r4 == null) goto L126;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:114:0x023f, code lost:
                        
                            r3 = (com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel) com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData.A01(r4, com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel.class, null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:115:0x0247, code lost:
                        
                            if (r3 == null) goto L126;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:116:0x0249, code lost:
                        
                            r3 = r3.A00;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:117:0x024b, code lost:
                        
                            r10 = p000X.C05A.A07(p000X.C18N.A17("is_community_preview", java.lang.String.valueOf(p000X.C34235GEb.A00(r3))));
                            r11 = r11.A1g;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:118:0x0263, code lost:
                        
                            if (r11 == null) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:120:0x0269, code lost:
                        
                            if (r11.length() == 0) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:121:0x026b, code lost:
                        
                            p000X.C272118f.A01(67864);
                            r14 = p000X.C18N.A1X(p000X.C1CO.A0B(r13, 0), 36320820435501954L);
                            r3 = p000X.C18N.A1X(p000X.C1CO.A08(), 36320820435698564L);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:122:0x028b, code lost:
                        
                            if (r14 != false) goto L124;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:123:0x028d, code lost:
                        
                            if (r3 == false) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:124:0x028f, code lost:
                        
                            r10.put("chat_indicator_str", r11);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:125:0x0294, code lost:
                        
                            p000X.C22724AqU.A01(r6, new com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel(null, null, r20, r12, r22, null, "channel_item", "channels_list", "channel_row_loaded", null, null, r10), null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:126:0x02b4, code lost:
                        
                            r3 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:127:0x02b6, code lost:
                        
                            r12 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:128:0x02b9, code lost:
                        
                            p000X.C18P.A18(r0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:129:0x02bc, code lost:
                        
                            r0.A00();
                            r2.A0j = true;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:142:0x02dd, code lost:
                        
                            r1 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:143:0x02de, code lost:
                        
                            throw r1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:144:0x02df, code lost:
                        
                            r4 = th;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:173:?, code lost:
                        
                            throw r4;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:96:0x01bd, code lost:
                        
                            r4 = r2.A0J;
                            r11 = r2.A0O.dbName;
                            r10 = r4.A00.A00;
                            r7 = p000X.C18N.A15();
                            r0 = r10.A05;
                            r0.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logLoadedItems");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:98:0x01da, code lost:
                        
                            if (r11.equals("community") == false) goto L129;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:132:0x02c5  */
                        /* JADX WARN: Removed duplicated region for block: B:163:0x02c1 A[EDGE_INSN: B:163:0x02c1->B:130:0x02c1 BREAK  A[LOOP:1: B:92:0x01a9->B:165:?], SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x015d A[Catch: Exception -> 0x02d1, all -> 0x02d3, TryCatch #3 {Exception -> 0x02d1, blocks: (B:38:0x00ad, B:40:0x00b3, B:51:0x00da, B:53:0x00de, B:55:0x00e8, B:57:0x00f4, B:59:0x00fa, B:61:0x00fe, B:66:0x0109, B:68:0x0127, B:70:0x0131, B:71:0x0133, B:73:0x014d, B:75:0x0157, B:76:0x0159, B:78:0x015d, B:79:0x0163, B:43:0x00bb, B:44:0x00c0, B:46:0x00c6, B:48:0x00d4, B:134:0x02c9, B:135:0x02d0), top: B:154:0x00ad, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x018f  */
                        /* JADX WARN: Removed duplicated region for block: B:84:0x0191  */
                        /* JADX WARN: Removed duplicated region for block: B:94:0x01af  */
                        @Override // androidx.lifecycle.Observer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                            boolean z;
                            InterfaceC75833dh interfaceC75833dh;
                            C4GG it;
                            long j;
                            C3AW c3aw;
                            int i2;
                            String str;
                            Long lValueOf;
                            boolean z2;
                            FolderEntryPointDataModel folderEntryPointDataModel;
                            FolderEntryPointDataModel folderEntryPointDataModel2;
                            CommunityExtraData communityExtraData;
                            Integer num;
                            C35581gE c35581gE = (C35581gE) obj;
                            C34491e2 c34491e2 = this;
                            if (C34491e2.A03(c34491e2) == EnumC35341fo.A05 && c35581gE.A01.isEmpty() && c35581gE.A00.A01(ENH.class) == null) {
                                C34491e2.A08(c34491e2);
                                return;
                            }
                            C33901cz c33901cz = c35581gE.A00;
                            if (!c34491e2.A0X.equals(c33901cz)) {
                                c34491e2.A0X = c33901cz;
                            }
                            ENH enh = (ENH) c34491e2.A0X.A02(null, ENH.class);
                            if (enh != null && enh.A02 != null) {
                                C34491e2.A09(c34491e2);
                                C34491e2.A05(contextRequireContext2, c34491e2);
                            }
                            ImmutableList immutableList = c35581gE.A01;
                            C34491e2.A0A(c34491e2, immutableList, true);
                            if (immutableList.size() == 1) {
                                z = ((InterfaceC877646s) immutableList.get(0)).Auj().equals(C29L.A0c);
                            }
                            if (!c34491e2.A0h || c34491e2.A0i || z || immutableList.isEmpty() || (c3aw = c34491e2.A0J) == null) {
                                if (c34491e2.A0J != null && !c34491e2.A0j) {
                                    it = immutableList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            break;
                                        }
                                        C29L c29lAuj = ((InterfaceC877646s) it.next()).Auj();
                                        C29L c29l = C29L.A1N;
                                        if (c29lAuj == c29l) {
                                            break;
                                        }
                                    }
                                }
                                interfaceC75833dh = c34491e2.A0R;
                                if (interfaceC75833dh == null) {
                                    interfaceC75833dh.Crf();
                                    return;
                                }
                                return;
                            }
                            String str2 = c34491e2.A0O.dbName;
                            boolean z3 = c34491e2.A0f;
                            EM6 em6 = c3aw.A00.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = em6.A05;
                            c1ye.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logLoadedItemCount");
                            try {
                                if (str2.equals("community") && EM6.A01(em6)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logLoadedItemCount");
                                    try {
                                        try {
                                            ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = em6.A03;
                                            if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                                                i2 = 0;
                                            } else {
                                                Iterator<E> it2 = immutableList.iterator();
                                                i2 = 0;
                                                while (it2.hasNext()) {
                                                    if (((InterfaceC877646s) it2.next()).Auj() == C29L.A1N && (i2 = i2 + 1) < 0) {
                                                        AbstractC16250gj.A1K();
                                                        throw C0RU.createAndThrow();
                                                    }
                                                }
                                            }
                                            ParcelableSecondaryData parcelableSecondaryData = channelListItemsLoggingImplementation.A03;
                                            if (parcelableSecondaryData == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null)) == null) {
                                                str = null;
                                                lValueOf = null;
                                            } else {
                                                str = communityExtraData.A07;
                                                lValueOf = Long.valueOf(communityExtraData.A00);
                                                String str3 = communityExtraData.A06;
                                                if (str3 != null && !AbstractC18130li.A0Q(str3) && (num = communityExtraData.A04) != null) {
                                                    z2 = true;
                                                    if (num.intValue() <= 0) {
                                                    }
                                                    C03R c03rA17 = C18N.A17("channel_count", String.valueOf(i2));
                                                    C03R c03rA172 = C18N.A17("is_first_load", String.valueOf(z3));
                                                    C272118f.A01(101187);
                                                    ParcelableSecondaryData parcelableSecondaryData2 = channelListItemsLoggingImplementation.A03;
                                                    LinkedHashMap linkedHashMapA07 = C05A.A07(c03rA17, c03rA172, C18N.A17("is_community_preview", String.valueOf(C34235GEb.A00((parcelableSecondaryData2 != null || (folderEntryPointDataModel2 = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData2, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel2.A00))));
                                                    ParcelableSecondaryData parcelableSecondaryData3 = channelListItemsLoggingImplementation.A03;
                                                    ((C22724AqU) AbstractC272018e.A05(83048)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf), str, null, null, "channel_item", "channels_list", "channel_list_rendered", ((parcelableSecondaryData3 != null || (folderEntryPointDataModel = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData3, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel.A00) != CKX.A04 ? AbstractC22351AkC.A00(72) : z2 ? "member_new_badge_community_list" : "messenger", null, linkedHashMapA07));
                                                    C18P.A18(c1ye);
                                                }
                                            }
                                            z2 = false;
                                            C03R c03rA173 = C18N.A17("channel_count", String.valueOf(i2));
                                            C03R c03rA1722 = C18N.A17("is_first_load", String.valueOf(z3));
                                            C272118f.A01(101187);
                                            ParcelableSecondaryData parcelableSecondaryData22 = channelListItemsLoggingImplementation.A03;
                                            if (parcelableSecondaryData22 != null) {
                                                LinkedHashMap linkedHashMapA072 = C05A.A07(c03rA173, c03rA1722, C18N.A17("is_community_preview", String.valueOf(C34235GEb.A00((parcelableSecondaryData22 != null || (folderEntryPointDataModel2 = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData22, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel2.A00))));
                                                ParcelableSecondaryData parcelableSecondaryData32 = channelListItemsLoggingImplementation.A03;
                                                if (parcelableSecondaryData32 != null) {
                                                    ((C22724AqU) AbstractC272018e.A05(83048)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf), str, null, null, "channel_item", "channels_list", "channel_list_rendered", ((parcelableSecondaryData32 != null || (folderEntryPointDataModel = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData32, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel.A00) != CKX.A04 ? AbstractC22351AkC.A00(72) : z2 ? "member_new_badge_community_list" : "messenger", null, linkedHashMapA072));
                                                    C18P.A18(c1ye);
                                                }
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                }
                                c1ye.A00();
                                c34491e2.A0i = true;
                                c34491e2.A0f = false;
                                if (c34491e2.A0J != null) {
                                    it = immutableList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                        }
                                    }
                                }
                                interfaceC75833dh = c34491e2.A0R;
                                if (interfaceC75833dh == null) {
                                }
                            } catch (Throwable th2) {
                                c1ye.A00();
                                throw th2;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    });
                    c35401fu = this.A0B;
                    if (c35401fu != null) {
                    }
                    this.A0E = new C4KC() { // from class: X.2yU
                        @Override // p000X.C4KC
                        public void CUE() {
                            C34491e2 c34491e2 = this.A00;
                            InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                            if (interfaceC875945w != null) {
                                interfaceC875945w.Cjl(RequestLoadMoreData.A00);
                            }
                            c34491e2.A0F.A04();
                        }
                    };
                    this.A0M = new C3HH(this, c23k);
                    this.A0N = new C3GZ(this);
                    AbstractC272018e.A05(147820);
                    FbUserSession fbUserSession3 = this.A01;
                    C3GW c3gw = this.A19;
                    MigColorScheme migColorSchemeA0T = C18P.A0T(contextRequireContext);
                    EnumC28011By enumC28011By = this.A0O;
                    ThreadKey threadKey2 = this.A0P;
                    ParcelableSecondaryData parcelableSecondaryData = this.A0W;
                    C18P.A1J(fbUserSession3, c3gw);
                    C18P.A1K(migColorSchemeA0T, enumC28011By);
                    final C3C1 c3c1 = new C3C1();
                    c3c1.A00 = fbUserSession3;
                    c3c1.A01 = this;
                    c3c1.A04 = c3gw;
                    c3c1.A05 = migColorSchemeA0T;
                    InterfaceC88964Cw interfaceC88964Cw = new InterfaceC88964Cw() { // from class: X.3Ri
                        @Override // p000X.InterfaceC88964Cw
                        public void Br8(String str) {
                            C3C1 c3c12 = c3c1;
                            if (AbstractC18140lj.A0c(c3c12.A06, str, false)) {
                                C34491e2 c34491e2 = c3c12.A04.A00;
                                if (c34491e2.A0Z == null) {
                                    c34491e2.A07 = null;
                                    C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, false);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC88964Cw
                        public boolean CrY(String str, String str2, boolean z) {
                            final C3C1 c3c12 = c3c1;
                            Context context = c3c12.A01.getContext();
                            if (context == null) {
                                return false;
                            }
                            C44061wg c44061wg = c3c12.A02;
                            if (c44061wg == null) {
                                C24750yX.A0O("promotionBannerInterface");
                                throw C0RU.createAndThrow();
                            }
                            final C1GB c1gbAb9 = c44061wg.A00.A00.Ab9(new C41681s6(context), c3c12.A05, str);
                            if (c1gbAb9 != null) {
                                c3c12.A06 = str;
                            }
                            ((C1CI) C272118f.A01(16424)).A06(new Runnable() { // from class: X.3Y1
                                public static final String __redex_internal_original_name = "FoldersPromotionController$promotionBannerCallback$1$requestShowBanner$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C3GW c3gw2 = c3c12.A04;
                                    C1GB c1gb = c1gbAb9;
                                    C34491e2 c34491e2 = c3gw2.A00;
                                    if (c34491e2.A0Z == null) {
                                        c34491e2.A07 = c1gb;
                                        C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, false);
                                    }
                                }
                            });
                            return true;
                        }
                    };
                    c3c1.A03 = interfaceC88964Cw;
                    c3c1.A02 = new C44061wg((C44041we) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_promotionbanner_PromotionBannerInterfaceSpec", "FoldersPromotionBanner", new Object[]{requireContext(), interfaceC88964Cw, AbstractC35081fI.A00(this, new C64722wU(c3c1, 0)), this.mFragmentManager, c34921ew, new C44031wc(enumC28011By, threadKey2), C18P.A0L(this), parcelableSecondaryData}));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0l = c3c1;
                    this.A0n = (C124375tN) C28231Dh.A01(contextRequireContext, 82511);
                    this.A0L = new Object() { // from class: X.3HG
                        public final /* synthetic */ Context A00;
                        public final /* synthetic */ C34491e2 A01;

                        public C3HG(Context contextRequireContext4, final C34491e2 this) {
                            c34491e2 = this;
                            context = contextRequireContext4;
                        }
                    };
                    C35101fK c35101fKA00 = AbstractC35081fI.A00(this, new InterfaceC878747m() { // from class: X.2xY
                        @Override // p000X.InterfaceC878747m
                        public void C6m() {
                            C1YE c1ye;
                            C34491e2 c34491e2 = this.A00;
                            c34491e2.A0h = false;
                            C44791xx c44791xx = c34491e2.A0C;
                            FbUserSession fbUserSession4 = c34491e2.A01;
                            if (fbUserSession4 != null) {
                                c44791xx.A05(false);
                                c34491e2.A0C.A06(false);
                                c34491e2.A0F.A02();
                                C3AW c3aw = c34491e2.A0J;
                                if (c3aw != null) {
                                    String str = c34491e2.A0O.dbName;
                                    EM6 em6 = c3aw.A00.A00;
                                    AtomicInteger atomicIntegerA15 = C18N.A15();
                                    c1ye = em6.A05;
                                    c1ye.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logSurfaceLeft");
                                    try {
                                        if (str.equals("community") && EM6.A01(em6)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logSurfaceLeft");
                                            try {
                                                try {
                                                    ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = em6.A03;
                                                    GA2 ga2 = (GA2) C273418w.A0D(channelListItemsLoggingImplementation.A02);
                                                    C24750yX.A0G(channelListItemsLoggingImplementation.A01, 0);
                                                    C32139Ezf c32139Ezf = (C32139Ezf) C273418w.A0D(ga2.A01);
                                                    long jCurrentMonotonicTimestamp = AbstractC63092tJ.A04(c32139Ezf).currentMonotonicTimestamp();
                                                    if (c32139Ezf.A0b()) {
                                                        Context contextA0H = C18P.A0H();
                                                        C24750yX.A0C(contextA0H);
                                                        C1BN.A0G(AbstractC272018e.A08(contextA0H, null, 65552));
                                                        if (C18N.A1X(C1CO.A08(), 36323702358495808L) && AbstractC07660Bt.A03) {
                                                            c32139Ezf.A0X("ignore_cancel_on_splash_activity_recreate", true);
                                                        } else {
                                                            Integer num = c32139Ezf.A02;
                                                            if (num == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            int iIntValue = num.intValue();
                                                            Integer num2 = c32139Ezf.A01;
                                                            if (num2 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            MPLTracker.surfaceLeft(iIntValue, num2.intValue(), jCurrentMonotonicTimestamp, "on_fragment_invisible");
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th) {
                                                C18P.A18(c1ye);
                                                throw th;
                                            }
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                }
                                C44961yG c44961yG = c34491e2.A0D.A00.A00.A00;
                                AtomicInteger atomicIntegerA152 = C18N.A15();
                                C1YE c1ye2 = c44961yG.A1O;
                                c1ye2.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "onFragmentInvisible");
                                c1ye2.A00();
                                C3GV c3gv = c34491e2.A12;
                                C23K c23k2 = c23k;
                                C24750yX.A0G(c23k2, 0);
                                C3AY c3ay = c3gv.A00;
                                if (c3ay != null) {
                                    C30407ELr c30407ELr = c3ay.A00.A00;
                                    atomicIntegerA152.getAndIncrement();
                                    c1ye = c30407ELr.A07;
                                    c1ye.A05("messaging.inboxfolders.subheader.FoldersSubheaderInterfaceSpec", "removeSubscription");
                                    if (C30407ELr.A01(c30407ELr)) {
                                        atomicIntegerA152.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation", "removeSubscription");
                                        try {
                                            try {
                                                CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = c30407ELr.A04;
                                                if (communityMessagingFolderSubheaderImplementation.A0B == null) {
                                                    C273418w.A0G(communityMessagingFolderSubheaderImplementation.A02);
                                                    if (C18N.A1X(C1CO.A0B(communityMessagingFolderSubheaderImplementation.A01, 0), 36317710879437636L)) {
                                                        c23k2.A01(communityMessagingFolderSubheaderImplementation.A08);
                                                        C273418w.A0B(communityMessagingFolderSubheaderImplementation.A03).DH1(communityMessagingFolderSubheaderImplementation.A0A, communityMessagingFolderSubheaderImplementation.A09);
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    }
                                }
                                InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                                if (interfaceC875945w != null) {
                                    interfaceC875945w.Cjl(OnInvisible.A00);
                                }
                                C4W2 c4w2 = c34491e2.A09;
                                if (c4w2 != null) {
                                    fbUserSession4 = c34491e2.A01;
                                    if (fbUserSession4 != null) {
                                        InterfaceC875945w interfaceC875945w2 = (InterfaceC875945w) c4w2.A02.getValue();
                                        EnumC28011By enumC28011By2 = c4w2.A01;
                                        interfaceC875945w2.Cjl(new FolderFragmentInvisible(AbstractC10760Rg.A0k("folder/", enumC28011By2 != null ? enumC28011By2.dbName : null, "/fragment/invisible")));
                                    }
                                }
                                C27616Cyg c27616Cyg = c34491e2.A0A;
                                if (c27616Cyg != null) {
                                    c27616Cyg.A00();
                                    return;
                                }
                                return;
                            }
                            Preconditions.checkNotNull(fbUserSession4);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC878747m
                        public void C6q() {
                            FbUserSession fbUserSession4;
                            C34491e2 c34491e2 = this.A00;
                            c34491e2.A0h = true;
                            c34491e2.A0i = false;
                            c34491e2.A0j = false;
                            c34491e2.A0d = false;
                            c34491e2.A0F.A03();
                            C44791xx c44791xx = c34491e2.A0C;
                            Preconditions.checkNotNull(c34491e2.A01);
                            c44791xx.A05(true);
                            c34491e2.A0C.A06(true);
                            EnumC35341fo enumC35341foA03 = C34491e2.A03(c34491e2);
                            if (enumC35341foA03 == EnumC35341fo.A06 || enumC35341foA03 == EnumC35341fo.A05) {
                                C1289365o c1289365o = (C1289365o) c34491e2.A06.get();
                                Preconditions.checkNotNull(c34491e2.A01);
                                c1289365o.A01(C34491e2.__redex_internal_original_name);
                            }
                            InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                            if (interfaceC875945w != null) {
                                interfaceC875945w.Cjl(OnVisible.A00);
                            }
                            C4W2 c4w2 = c34491e2.A09;
                            if (c4w2 != null) {
                                Preconditions.checkNotNull(c34491e2.A01);
                                InterfaceC875945w interfaceC875945w2 = (InterfaceC875945w) c4w2.A02.getValue();
                                EnumC28011By enumC28011By2 = c4w2.A01;
                                FolderFragmentVisible folderFragmentVisible = new FolderFragmentVisible(AbstractC10760Rg.A0k("folder/", enumC28011By2 != null ? enumC28011By2.dbName : null, "/fragment/visible"));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC875945w2.Cjl(folderFragmentVisible);
                            }
                            C27616Cyg c27616Cyg = c34491e2.A0A;
                            if (c27616Cyg == null || (fbUserSession4 = c34491e2.A01) == null) {
                                return;
                            }
                            c27616Cyg.A01(fbUserSession4, null);
                        }
                    });
                    if (A1W()) {
                    }
                    AbstractC272018e.A05(67379);
                    new C37741k8(this.A01, contextRequireContext4).A00(c35101fKA00);
                    return;
                }
                C35541gA c35541gA2 = this.A0F.A07;
                C02M.A05("InboxLoaderCoordinator.setGroupId", 412577908);
                try {
                    C35651gL c35651gL2 = c35541gA2.A01;
                    if (c35651gL2 == null) {
                        C24750yX.A0O("itemSupplierPluginLifecycle");
                        throw C0RU.createAndThrow();
                    }
                    C35641gK c35641gKA002 = C35651gL.A00(c35651gL2);
                    Long l3 = c35641gKA002.A04;
                    c35651gL2.A05(new C35641gK(c35641gKA002.A00, c35641gKA002.A01, c35641gKA002.A02, c35641gKA002.A03, l3, strA01, C18N.A0y(c35641gKA002.A06), true));
                    C02M.A00(196815304);
                    l = this.A0Z;
                    if (l != null) {
                        C35541gA c35541gA3 = this.A0F.A07;
                        C02M.A05("InboxLoaderCoordinator.setCategoryId", 1415707348);
                        try {
                            C35651gL c35651gL3 = c35541gA3.A01;
                            if (c35651gL3 == null) {
                                C24750yX.A0O("itemSupplierPluginLifecycle");
                                throw C0RU.createAndThrow();
                            }
                            C35641gK c35641gKA003 = C35651gL.A00(c35651gL3);
                            EnumC28011By enumC28011By2 = c35641gKA003.A00;
                            String str = c35641gKA003.A05;
                            c35651gL3.A05(new C35641gK(enumC28011By2, c35641gKA003.A01, c35641gKA003.A02, c35641gKA003.A03, l, str, C18N.A0y(c35641gKA003.A06), true));
                            C02M.A00(-192892752);
                        } catch (Throwable th) {
                            th = th;
                            i = 621875802;
                        }
                    }
                    this.A0F.A07.observe(this, new Observer() { // from class: X.2xh
                        /* JADX WARN: Code restructure failed: missing block: B:100:0x01e0, code lost:
                        
                            if (p000X.EM6.A01(r10) == false) goto L129;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:101:0x01e2, code lost:
                        
                            r7.getAndIncrement();
                            r0.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logLoadedItems");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:102:0x01ea, code lost:
                        
                            r7 = r10.A03;
                            r6 = r7.A03;
                            r16 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:103:0x01f0, code lost:
                        
                            if (r6 == null) goto L127;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:104:0x01f2, code lost:
                        
                            r4 = (com.facebook.messaging.communitymessaging.model.CommunityExtraData) com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData.A01(r6, com.facebook.messaging.communitymessaging.model.CommunityExtraData.class, null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:105:0x01fa, code lost:
                        
                            if (r4 == null) goto L127;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:106:0x01fc, code lost:
                        
                            r12 = r4.A07;
                            r16 = java.lang.Long.valueOf(r4.A00);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:107:0x0204, code lost:
                        
                            r6 = (p000X.C22724AqU) p000X.AbstractC272018e.A05(83048);
                            r15 = p000X.C18N.A0e(r3);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:109:0x0215, code lost:
                        
                            if (r15.hasNext() == false) goto L166;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:110:0x0217, code lost:
                        
                            r4 = (p000X.InterfaceC877646s) r15.next();
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:111:0x0221, code lost:
                        
                            if (r4.Auj() != r8) goto L169;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:112:0x0223, code lost:
                        
                            r13 = r7.A01;
                            r20 = java.lang.String.valueOf(r16);
                            r11 = ((p000X.C29B) r4).A01;
                            r22 = java.lang.String.valueOf(r11.A0i.A04);
                            p000X.C272118f.A01(101187);
                            r4 = r7.A03;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:113:0x023d, code lost:
                        
                            if (r4 == null) goto L126;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:114:0x023f, code lost:
                        
                            r3 = (com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel) com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData.A01(r4, com.facebook.messaging.inboxfolders.model.FolderEntryPointDataModel.class, null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:115:0x0247, code lost:
                        
                            if (r3 == null) goto L126;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:116:0x0249, code lost:
                        
                            r3 = r3.A00;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:117:0x024b, code lost:
                        
                            r10 = p000X.C05A.A07(p000X.C18N.A17("is_community_preview", java.lang.String.valueOf(p000X.C34235GEb.A00(r3))));
                            r11 = r11.A1g;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:118:0x0263, code lost:
                        
                            if (r11 == null) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:120:0x0269, code lost:
                        
                            if (r11.length() == 0) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:121:0x026b, code lost:
                        
                            p000X.C272118f.A01(67864);
                            r14 = p000X.C18N.A1X(p000X.C1CO.A0B(r13, 0), 36320820435501954L);
                            r3 = p000X.C18N.A1X(p000X.C1CO.A08(), 36320820435698564L);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:122:0x028b, code lost:
                        
                            if (r14 != false) goto L124;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:123:0x028d, code lost:
                        
                            if (r3 == false) goto L125;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:124:0x028f, code lost:
                        
                            r10.put("chat_indicator_str", r11);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:125:0x0294, code lost:
                        
                            p000X.C22724AqU.A01(r6, new com.facebook.messaging.communitymessaging.analytics.CommunityMessagingLoggerModel(null, null, r20, r12, r22, null, "channel_item", "channels_list", "channel_row_loaded", null, null, r10), null);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:126:0x02b4, code lost:
                        
                            r3 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:127:0x02b6, code lost:
                        
                            r12 = null;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:128:0x02b9, code lost:
                        
                            p000X.C18P.A18(r0);
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:129:0x02bc, code lost:
                        
                            r0.A00();
                            r2.A0j = true;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:142:0x02dd, code lost:
                        
                            r1 = move-exception;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:143:0x02de, code lost:
                        
                            throw r1;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:144:0x02df, code lost:
                        
                            r4 = th;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:173:?, code lost:
                        
                            throw r4;
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:96:0x01bd, code lost:
                        
                            r4 = r2.A0J;
                            r11 = r2.A0O.dbName;
                            r10 = r4.A00.A00;
                            r7 = p000X.C18N.A15();
                            r0 = r10.A05;
                            r0.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logLoadedItems");
                         */
                        /* JADX WARN: Code restructure failed: missing block: B:98:0x01da, code lost:
                        
                            if (r11.equals("community") == false) goto L129;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:132:0x02c5  */
                        /* JADX WARN: Removed duplicated region for block: B:163:0x02c1 A[EDGE_INSN: B:163:0x02c1->B:130:0x02c1 BREAK  A[LOOP:1: B:92:0x01a9->B:165:?], SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:171:? A[RETURN, SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
                        /* JADX WARN: Removed duplicated region for block: B:78:0x015d A[Catch: Exception -> 0x02d1, all -> 0x02d3, TryCatch #3 {Exception -> 0x02d1, blocks: (B:38:0x00ad, B:40:0x00b3, B:51:0x00da, B:53:0x00de, B:55:0x00e8, B:57:0x00f4, B:59:0x00fa, B:61:0x00fe, B:66:0x0109, B:68:0x0127, B:70:0x0131, B:71:0x0133, B:73:0x014d, B:75:0x0157, B:76:0x0159, B:78:0x015d, B:79:0x0163, B:43:0x00bb, B:44:0x00c0, B:46:0x00c6, B:48:0x00d4, B:134:0x02c9, B:135:0x02d0), top: B:154:0x00ad, outer: #1 }] */
                        /* JADX WARN: Removed duplicated region for block: B:80:0x0187  */
                        /* JADX WARN: Removed duplicated region for block: B:83:0x018f  */
                        /* JADX WARN: Removed duplicated region for block: B:84:0x0191  */
                        /* JADX WARN: Removed duplicated region for block: B:94:0x01af  */
                        @Override // androidx.lifecycle.Observer
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                            boolean z;
                            InterfaceC75833dh interfaceC75833dh;
                            C4GG it;
                            long j;
                            C3AW c3aw;
                            int i2;
                            String str2;
                            Long lValueOf;
                            boolean z2;
                            FolderEntryPointDataModel folderEntryPointDataModel;
                            FolderEntryPointDataModel folderEntryPointDataModel2;
                            CommunityExtraData communityExtraData;
                            Integer num;
                            C35581gE c35581gE = (C35581gE) obj;
                            C34491e2 c34491e2 = this;
                            if (C34491e2.A03(c34491e2) == EnumC35341fo.A05 && c35581gE.A01.isEmpty() && c35581gE.A00.A01(ENH.class) == null) {
                                C34491e2.A08(c34491e2);
                                return;
                            }
                            C33901cz c33901cz = c35581gE.A00;
                            if (!c34491e2.A0X.equals(c33901cz)) {
                                c34491e2.A0X = c33901cz;
                            }
                            ENH enh = (ENH) c34491e2.A0X.A02(null, ENH.class);
                            if (enh != null && enh.A02 != null) {
                                C34491e2.A09(c34491e2);
                                C34491e2.A05(contextRequireContext2, c34491e2);
                            }
                            ImmutableList immutableList = c35581gE.A01;
                            C34491e2.A0A(c34491e2, immutableList, true);
                            if (immutableList.size() == 1) {
                                z = ((InterfaceC877646s) immutableList.get(0)).Auj().equals(C29L.A0c);
                            }
                            if (!c34491e2.A0h || c34491e2.A0i || z || immutableList.isEmpty() || (c3aw = c34491e2.A0J) == null) {
                                if (c34491e2.A0J != null && !c34491e2.A0j) {
                                    it = immutableList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            break;
                                        }
                                        C29L c29lAuj = ((InterfaceC877646s) it.next()).Auj();
                                        C29L c29l = C29L.A1N;
                                        if (c29lAuj == c29l) {
                                            break;
                                        }
                                    }
                                }
                                interfaceC75833dh = c34491e2.A0R;
                                if (interfaceC75833dh == null) {
                                    interfaceC75833dh.Crf();
                                    return;
                                }
                                return;
                            }
                            String str22 = c34491e2.A0O.dbName;
                            boolean z3 = c34491e2.A0f;
                            EM6 em6 = c3aw.A00.A00;
                            AtomicInteger atomicIntegerA15 = C18N.A15();
                            C1YE c1ye = em6.A05;
                            c1ye.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logLoadedItemCount");
                            try {
                                if (str22.equals("community") && EM6.A01(em6)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logLoadedItemCount");
                                    try {
                                        try {
                                            ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = em6.A03;
                                            if ((immutableList instanceof Collection) && immutableList.isEmpty()) {
                                                i2 = 0;
                                            } else {
                                                Iterator<E> it2 = immutableList.iterator();
                                                i2 = 0;
                                                while (it2.hasNext()) {
                                                    if (((InterfaceC877646s) it2.next()).Auj() == C29L.A1N && (i2 = i2 + 1) < 0) {
                                                        AbstractC16250gj.A1K();
                                                        throw C0RU.createAndThrow();
                                                    }
                                                }
                                            }
                                            ParcelableSecondaryData parcelableSecondaryData2 = channelListItemsLoggingImplementation.A03;
                                            if (parcelableSecondaryData2 == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData2, CommunityExtraData.class, null)) == null) {
                                                str2 = null;
                                                lValueOf = null;
                                            } else {
                                                str2 = communityExtraData.A07;
                                                lValueOf = Long.valueOf(communityExtraData.A00);
                                                String str3 = communityExtraData.A06;
                                                if (str3 != null && !AbstractC18130li.A0Q(str3) && (num = communityExtraData.A04) != null) {
                                                    z2 = true;
                                                    if (num.intValue() <= 0) {
                                                    }
                                                    C03R c03rA173 = C18N.A17("channel_count", String.valueOf(i2));
                                                    C03R c03rA1722 = C18N.A17("is_first_load", String.valueOf(z3));
                                                    C272118f.A01(101187);
                                                    ParcelableSecondaryData parcelableSecondaryData22 = channelListItemsLoggingImplementation.A03;
                                                    LinkedHashMap linkedHashMapA072 = C05A.A07(c03rA173, c03rA1722, C18N.A17("is_community_preview", String.valueOf(C34235GEb.A00((parcelableSecondaryData22 != null || (folderEntryPointDataModel2 = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData22, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel2.A00))));
                                                    ParcelableSecondaryData parcelableSecondaryData32 = channelListItemsLoggingImplementation.A03;
                                                    ((C22724AqU) AbstractC272018e.A05(83048)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf), str2, null, null, "channel_item", "channels_list", "channel_list_rendered", ((parcelableSecondaryData32 != null || (folderEntryPointDataModel = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData32, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel.A00) != CKX.A04 ? AbstractC22351AkC.A00(72) : z2 ? "member_new_badge_community_list" : "messenger", null, linkedHashMapA072));
                                                    C18P.A18(c1ye);
                                                }
                                            }
                                            z2 = false;
                                            C03R c03rA1732 = C18N.A17("channel_count", String.valueOf(i2));
                                            C03R c03rA17222 = C18N.A17("is_first_load", String.valueOf(z3));
                                            C272118f.A01(101187);
                                            ParcelableSecondaryData parcelableSecondaryData222 = channelListItemsLoggingImplementation.A03;
                                            if (parcelableSecondaryData222 != null) {
                                                LinkedHashMap linkedHashMapA0722 = C05A.A07(c03rA1732, c03rA17222, C18N.A17("is_community_preview", String.valueOf(C34235GEb.A00((parcelableSecondaryData222 != null || (folderEntryPointDataModel2 = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData222, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel2.A00))));
                                                ParcelableSecondaryData parcelableSecondaryData322 = channelListItemsLoggingImplementation.A03;
                                                if (parcelableSecondaryData322 != null) {
                                                    ((C22724AqU) AbstractC272018e.A05(83048)).A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(lValueOf), str2, null, null, "channel_item", "channels_list", "channel_list_rendered", ((parcelableSecondaryData322 != null || (folderEntryPointDataModel = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData322, FolderEntryPointDataModel.class, null)) == null) ? null : folderEntryPointDataModel.A00) != CKX.A04 ? AbstractC22351AkC.A00(72) : z2 ? "member_new_badge_community_list" : "messenger", null, linkedHashMapA0722));
                                                    C18P.A18(c1ye);
                                                }
                                            }
                                        } catch (Exception e) {
                                            throw e;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                }
                                c1ye.A00();
                                c34491e2.A0i = true;
                                c34491e2.A0f = false;
                                if (c34491e2.A0J != null) {
                                    it = immutableList.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                        }
                                    }
                                }
                                interfaceC75833dh = c34491e2.A0R;
                                if (interfaceC75833dh == null) {
                                }
                            } catch (Throwable th22) {
                                c1ye.A00();
                                throw th22;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    });
                    c35401fu = this.A0B;
                    if (c35401fu != null) {
                        c35401fu.A00 = new AnonymousClass489() { // from class: X.3Rg
                            @Override // p000X.AnonymousClass489
                            public void AEW(EnumC28201Db enumC28201Db) {
                                C34491e2 c34491e2 = this.A00;
                                c34491e2.A0F.A06(enumC28201Db);
                                InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                                if (interfaceC875945w != null) {
                                    OnThreadTypeFilterChanged onThreadTypeFilterChanged = new OnThreadTypeFilterChanged();
                                    onThreadTypeFilterChanged.A00 = enumC28201Db;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    interfaceC875945w.Cjl(onThreadTypeFilterChanged);
                                }
                            }
                        };
                    }
                    this.A0E = new C4KC() { // from class: X.2yU
                        @Override // p000X.C4KC
                        public void CUE() {
                            C34491e2 c34491e2 = this.A00;
                            InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                            if (interfaceC875945w != null) {
                                interfaceC875945w.Cjl(RequestLoadMoreData.A00);
                            }
                            c34491e2.A0F.A04();
                        }
                    };
                    this.A0M = new C3HH(this, c23k);
                    this.A0N = new C3GZ(this);
                    AbstractC272018e.A05(147820);
                    FbUserSession fbUserSession32 = this.A01;
                    C3GW c3gw2 = this.A19;
                    MigColorScheme migColorSchemeA0T2 = C18P.A0T(contextRequireContext4);
                    EnumC28011By enumC28011By3 = this.A0O;
                    ThreadKey threadKey22 = this.A0P;
                    ParcelableSecondaryData parcelableSecondaryData2 = this.A0W;
                    C18P.A1J(fbUserSession32, c3gw2);
                    C18P.A1K(migColorSchemeA0T2, enumC28011By3);
                    final C3C1 c3c12 = new C3C1();
                    c3c12.A00 = fbUserSession32;
                    c3c12.A01 = this;
                    c3c12.A04 = c3gw2;
                    c3c12.A05 = migColorSchemeA0T2;
                    InterfaceC88964Cw interfaceC88964Cw2 = new InterfaceC88964Cw() { // from class: X.3Ri
                        @Override // p000X.InterfaceC88964Cw
                        public void Br8(String str2) {
                            C3C1 c3c122 = c3c12;
                            if (AbstractC18140lj.A0c(c3c122.A06, str2, false)) {
                                C34491e2 c34491e2 = c3c122.A04.A00;
                                if (c34491e2.A0Z == null) {
                                    c34491e2.A07 = null;
                                    C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, false);
                                }
                            }
                        }

                        @Override // p000X.InterfaceC88964Cw
                        public boolean CrY(String str2, String str22, boolean z) {
                            final C3C1 c3c122 = c3c12;
                            Context context = c3c122.A01.getContext();
                            if (context == null) {
                                return false;
                            }
                            C44061wg c44061wg = c3c122.A02;
                            if (c44061wg == null) {
                                C24750yX.A0O("promotionBannerInterface");
                                throw C0RU.createAndThrow();
                            }
                            final C1GB c1gbAb9 = c44061wg.A00.A00.Ab9(new C41681s6(context), c3c122.A05, str2);
                            if (c1gbAb9 != null) {
                                c3c122.A06 = str2;
                            }
                            ((C1CI) C272118f.A01(16424)).A06(new Runnable() { // from class: X.3Y1
                                public static final String __redex_internal_original_name = "FoldersPromotionController$promotionBannerCallback$1$requestShowBanner$1";

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C3GW c3gw22 = c3c122.A04;
                                    C1GB c1gb = c1gbAb9;
                                    C34491e2 c34491e2 = c3gw22.A00;
                                    if (c34491e2.A0Z == null) {
                                        c34491e2.A07 = c1gb;
                                        C34491e2.A0A(c34491e2, c34491e2.A0F.A00().A01, false);
                                    }
                                }
                            });
                            return true;
                        }
                    };
                    c3c12.A03 = interfaceC88964Cw2;
                    c3c12.A02 = new C44061wg((C44041we) C1Y5.A00("com_facebook_messaging_inbox_plugins_interfaces_promotionbanner_PromotionBannerInterfaceSpec", "FoldersPromotionBanner", new Object[]{requireContext(), interfaceC88964Cw2, AbstractC35081fI.A00(this, new C64722wU(c3c12, 0)), this.mFragmentManager, c34921ew, new C44031wc(enumC28011By3, threadKey22), C18P.A0L(this), parcelableSecondaryData2}));
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A0l = c3c12;
                    this.A0n = (C124375tN) C28231Dh.A01(contextRequireContext4, 82511);
                    this.A0L = new Object() { // from class: X.3HG
                        public final /* synthetic */ Context A00;
                        public final /* synthetic */ C34491e2 A01;

                        public C3HG(Context contextRequireContext4, final C34491e2 this) {
                            c34491e2 = this;
                            context = contextRequireContext4;
                        }
                    };
                    C35101fK c35101fKA002 = AbstractC35081fI.A00(this, new InterfaceC878747m() { // from class: X.2xY
                        @Override // p000X.InterfaceC878747m
                        public void C6m() {
                            C1YE c1ye;
                            C34491e2 c34491e2 = this.A00;
                            c34491e2.A0h = false;
                            C44791xx c44791xx = c34491e2.A0C;
                            FbUserSession fbUserSession4 = c34491e2.A01;
                            if (fbUserSession4 != null) {
                                c44791xx.A05(false);
                                c34491e2.A0C.A06(false);
                                c34491e2.A0F.A02();
                                C3AW c3aw = c34491e2.A0J;
                                if (c3aw != null) {
                                    String str2 = c34491e2.A0O.dbName;
                                    EM6 em6 = c3aw.A00.A00;
                                    AtomicInteger atomicIntegerA15 = C18N.A15();
                                    c1ye = em6.A05;
                                    c1ye.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logSurfaceLeft");
                                    try {
                                        if (str2.equals("community") && EM6.A01(em6)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.channellist.itemslogging.ChannelListItemsLoggingImplementation", "logSurfaceLeft");
                                            try {
                                                try {
                                                    ChannelListItemsLoggingImplementation channelListItemsLoggingImplementation = em6.A03;
                                                    GA2 ga2 = (GA2) C273418w.A0D(channelListItemsLoggingImplementation.A02);
                                                    C24750yX.A0G(channelListItemsLoggingImplementation.A01, 0);
                                                    C32139Ezf c32139Ezf = (C32139Ezf) C273418w.A0D(ga2.A01);
                                                    long jCurrentMonotonicTimestamp = AbstractC63092tJ.A04(c32139Ezf).currentMonotonicTimestamp();
                                                    if (c32139Ezf.A0b()) {
                                                        Context contextA0H = C18P.A0H();
                                                        C24750yX.A0C(contextA0H);
                                                        C1BN.A0G(AbstractC272018e.A08(contextA0H, null, 65552));
                                                        if (C18N.A1X(C1CO.A08(), 36323702358495808L) && AbstractC07660Bt.A03) {
                                                            c32139Ezf.A0X("ignore_cancel_on_splash_activity_recreate", true);
                                                        } else {
                                                            Integer num = c32139Ezf.A02;
                                                            if (num == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            int iIntValue = num.intValue();
                                                            Integer num2 = c32139Ezf.A01;
                                                            if (num2 == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            MPLTracker.surfaceLeft(iIntValue, num2.intValue(), jCurrentMonotonicTimestamp, "on_fragment_invisible");
                                                        }
                                                    }
                                                } catch (Exception e) {
                                                    throw e;
                                                }
                                            } catch (Throwable th2) {
                                                C18P.A18(c1ye);
                                                throw th2;
                                            }
                                        }
                                    } finally {
                                        c1ye.A00();
                                    }
                                }
                                C44961yG c44961yG = c34491e2.A0D.A00.A00.A00;
                                AtomicInteger atomicIntegerA152 = C18N.A15();
                                C1YE c1ye2 = c44961yG.A1O;
                                c1ye2.A05("messaging.inbox.itemviewbinder.ItemViewBinderInterfaceSpec", "onFragmentInvisible");
                                c1ye2.A00();
                                C3GV c3gv = c34491e2.A12;
                                C23K c23k2 = c23k;
                                C24750yX.A0G(c23k2, 0);
                                C3AY c3ay = c3gv.A00;
                                if (c3ay != null) {
                                    C30407ELr c30407ELr = c3ay.A00.A00;
                                    atomicIntegerA152.getAndIncrement();
                                    c1ye = c30407ELr.A07;
                                    c1ye.A05("messaging.inboxfolders.subheader.FoldersSubheaderInterfaceSpec", "removeSubscription");
                                    if (C30407ELr.A01(c30407ELr)) {
                                        atomicIntegerA152.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.channellist.foldersubheader.CommunityMessagingFolderSubheaderImplementation", "removeSubscription");
                                        try {
                                            try {
                                                CommunityMessagingFolderSubheaderImplementation communityMessagingFolderSubheaderImplementation = c30407ELr.A04;
                                                if (communityMessagingFolderSubheaderImplementation.A0B == null) {
                                                    C273418w.A0G(communityMessagingFolderSubheaderImplementation.A02);
                                                    if (C18N.A1X(C1CO.A0B(communityMessagingFolderSubheaderImplementation.A01, 0), 36317710879437636L)) {
                                                        c23k2.A01(communityMessagingFolderSubheaderImplementation.A08);
                                                        C273418w.A0B(communityMessagingFolderSubheaderImplementation.A03).DH1(communityMessagingFolderSubheaderImplementation.A0A, communityMessagingFolderSubheaderImplementation.A09);
                                                    }
                                                }
                                            } catch (Exception e2) {
                                                throw e2;
                                            }
                                        } finally {
                                            C18P.A18(c1ye);
                                        }
                                    }
                                }
                                InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                                if (interfaceC875945w != null) {
                                    interfaceC875945w.Cjl(OnInvisible.A00);
                                }
                                C4W2 c4w2 = c34491e2.A09;
                                if (c4w2 != null) {
                                    fbUserSession4 = c34491e2.A01;
                                    if (fbUserSession4 != null) {
                                        InterfaceC875945w interfaceC875945w2 = (InterfaceC875945w) c4w2.A02.getValue();
                                        EnumC28011By enumC28011By22 = c4w2.A01;
                                        interfaceC875945w2.Cjl(new FolderFragmentInvisible(AbstractC10760Rg.A0k("folder/", enumC28011By22 != null ? enumC28011By22.dbName : null, "/fragment/invisible")));
                                    }
                                }
                                C27616Cyg c27616Cyg = c34491e2.A0A;
                                if (c27616Cyg != null) {
                                    c27616Cyg.A00();
                                    return;
                                }
                                return;
                            }
                            Preconditions.checkNotNull(fbUserSession4);
                            throw C0RU.createAndThrow();
                        }

                        @Override // p000X.InterfaceC878747m
                        public void C6q() {
                            FbUserSession fbUserSession4;
                            C34491e2 c34491e2 = this.A00;
                            c34491e2.A0h = true;
                            c34491e2.A0i = false;
                            c34491e2.A0j = false;
                            c34491e2.A0d = false;
                            c34491e2.A0F.A03();
                            C44791xx c44791xx = c34491e2.A0C;
                            Preconditions.checkNotNull(c34491e2.A01);
                            c44791xx.A05(true);
                            c34491e2.A0C.A06(true);
                            EnumC35341fo enumC35341foA03 = C34491e2.A03(c34491e2);
                            if (enumC35341foA03 == EnumC35341fo.A06 || enumC35341foA03 == EnumC35341fo.A05) {
                                C1289365o c1289365o = (C1289365o) c34491e2.A06.get();
                                Preconditions.checkNotNull(c34491e2.A01);
                                c1289365o.A01(C34491e2.__redex_internal_original_name);
                            }
                            InterfaceC875945w interfaceC875945w = c34491e2.A0V;
                            if (interfaceC875945w != null) {
                                interfaceC875945w.Cjl(OnVisible.A00);
                            }
                            C4W2 c4w2 = c34491e2.A09;
                            if (c4w2 != null) {
                                Preconditions.checkNotNull(c34491e2.A01);
                                InterfaceC875945w interfaceC875945w2 = (InterfaceC875945w) c4w2.A02.getValue();
                                EnumC28011By enumC28011By22 = c4w2.A01;
                                FolderFragmentVisible folderFragmentVisible = new FolderFragmentVisible(AbstractC10760Rg.A0k("folder/", enumC28011By22 != null ? enumC28011By22.dbName : null, "/fragment/visible"));
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                interfaceC875945w2.Cjl(folderFragmentVisible);
                            }
                            C27616Cyg c27616Cyg = c34491e2.A0A;
                            if (c27616Cyg == null || (fbUserSession4 = c34491e2.A01) == null) {
                                return;
                            }
                            c27616Cyg.A01(fbUserSession4, null);
                        }
                    });
                    if (A1W()) {
                        this.A00 = C18O.A0M().A08(new C3NI(this, 0), this, new C069708t());
                    }
                    AbstractC272018e.A05(67379);
                    new C37741k8(this.A01, contextRequireContext4).A00(c35101fKA002);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    i = -1891265019;
                }
            } catch (Throwable th3) {
                th = th3;
                i = -632343593;
            }
        } else {
            strA01 = AbstractC34254GEx.A01(this.A0W);
            if (strA01 != null) {
            }
        }
        C02M.A00(i);
        throw th;
    }

    public int A1X() {
        ImmutableSet immutableSetA08 = ImmutableSet.A08(this.A0S.A02);
        C24750yX.A0C(immutableSetA08);
        C4GG it = this.A0F.A00().A00().iterator();
        int i = 0;
        while (it.hasNext()) {
            ThreadSummary threadSummary = (ThreadSummary) it.next();
            if (immutableSetA08.contains(threadSummary.A0i) && C2P5.A0H(threadSummary)) {
                i++;
            }
        }
        return i;
    }

    public void A1Y() throws JSONException {
        C272118f.A01(67967);
        ImmutableSet immutableSet = EnumC28011By.A01;
        if (immutableSet.contains(this.A0O)) {
            FbUserSession fbUserSession = this.A01;
            Preconditions.checkNotNull(fbUserSession);
            if (fbUserSession != null) {
                FbUserSession fbUserSession2 = this.A01;
                Preconditions.checkNotNull(fbUserSession2);
                if (!C18N.A1X(C1CO.A0A(fbUserSession2), 36324140445619439L)) {
                    GAN gan = (GAN) this.A15.get();
                    FbUserSession fbUserSession3 = this.A01;
                    Preconditions.checkNotNull(fbUserSession3);
                    ImmutableList immutableListAsList = C37311jI.A00(this.A0S).asList();
                    C0X0 childFragmentManager = getChildFragmentManager();
                    EnumC28011By enumC28011By = this.A0O;
                    gan.A00(childFragmentManager, fbUserSession3, enumC28011By, new InterfaceC36376HQb() { // from class: X.3Ru
                        @Override // p000X.InterfaceC36376HQb
                        public void Bzi() {
                        }

                        @Override // p000X.InterfaceC36376HQb
                        public void Bzm() {
                            this.A00.A1Z();
                        }

                        @Override // p000X.InterfaceC36376HQb
                        public void Bzo() {
                        }

                        @Override // p000X.InterfaceC36376HQb
                        public void Bzu() {
                        }
                    }, immutableListAsList, C3EG.A00(enumC28011By), A1X(), this.A0o);
                    return;
                }
            }
        }
        FbUserSession fbUserSession4 = this.A01;
        Preconditions.checkNotNull(fbUserSession4);
        if (fbUserSession4 != null) {
            ImmutableSet immutableSetA00 = C37311jI.A00(this.A0S);
            Context contextRequireContext = requireContext();
            FbUserSession fbUserSession5 = this.A01;
            Preconditions.checkNotNull(fbUserSession5);
            boolean z = this.A0o;
            EnumC28011By enumC28011By2 = this.A0O;
            int iA1X = A1X();
            C24750yX.A0G(fbUserSession5, 2);
            C24750yX.A0G(enumC28011By2, 4);
            String strA0i = C18P.A0i();
            MigColorScheme migColorSchemeA0T = C18P.A0T(contextRequireContext);
            AbstractC272018e.A05(68401);
            C24750yX.A0I(contextRequireContext, migColorSchemeA0T);
            C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA0T);
            int size = immutableSetA00.size();
            if (immutableSet.contains(enumC28011By2)) {
                ((EN0) AbstractC272018e.A05(100081)).A02(z ? C39A.NOTIFICATIONS : C39A.SETTINGS, enumC28011By2, strA0i, 4, size, iA1X);
            }
            c23061AwO.A0P(contextRequireContext.getResources().getQuantityString(R.plurals._name_removed__res_0x7f120015, immutableSetA00.size(), AnonymousClass001.A1Z(immutableSetA00.size())));
            c23061AwO.A05(2132019492);
            c23061AwO.A0D(new DialogInterfaceOnClickListenerC34454GTj(contextRequireContext, fbUserSession5, enumC28011By2, immutableSetA00, strA0i, iA1X, z), 2132019494);
            c23061AwO.A0B(new DialogInterface.OnClickListener() { // from class: X.3Mz
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    dialogInterface.dismiss();
                }
            }, 2132019493);
            c23061AwO.A0L().show();
        }
    }

    public void A1Z() {
        this.A0S.A03(false);
        C37311jI c37311jI = this.A0S;
        c37311jI.A02.clear();
        C37311jI.A01(c37311jI);
        InterfaceC75833dh interfaceC75833dh = this.A0R;
        if (interfaceC75833dh != null) {
            interfaceC75833dh.Crf();
        }
        C69643Gt c69643Gt = this.A0U;
        if (c69643Gt != null) {
            MessageRequestsHomeFragment.A05(c69643Gt.A00);
        }
        A09(this);
        A05(requireContext(), this);
    }

    public void A1a() {
        this.A0S.A03(true);
        if (this.A0O != EnumC28011By.A0F) {
            C37311jI c37311jI = this.A0S;
            c37311jI.A02.clear();
            C37311jI.A01(c37311jI);
        }
        InterfaceC75833dh interfaceC75833dh = this.A0R;
        if (interfaceC75833dh != null) {
            interfaceC75833dh.Crf();
        }
        C69643Gt c69643Gt = this.A0U;
        if (c69643Gt != null) {
            MessageRequestsHomeFragment.A05(c69643Gt.A00);
        }
        A09(this);
        A05(requireContext(), this);
    }

    public void A1b() {
        ImmutableSet immutableSetA00 = C37311jI.A00(this.A0S);
        C35581gE c35581gEA00 = this.A0F.A00();
        boolean z = this.A0o;
        EnumC28011By enumC28011By = this.A0O;
        requireContext();
        FbUserSession fbUserSession = this.A01;
        Preconditions.checkNotNull(fbUserSession);
        C24750yX.A0G(enumC28011By, 2);
        C24750yX.A0G(fbUserSession, 5);
        Pair pairA01 = A01(c35581gEA00, immutableSetA00);
        AbstractCollection abstractCollection = (AbstractCollection) pairA01.first;
        Number number = (Number) pairA01.second;
        GAN gan = (GAN) AbstractC272018e.A05(82767);
        EnumC680638i enumC680638i = EnumC680638i.READ;
        C30440ENe.A03(enumC680638i, enumC28011By, immutableSetA00.size());
        C24750yX.A0F(abstractCollection);
        C24750yX.A0F(number);
        int iIntValue = number.intValue();
        C24750yX.A0G(abstractCollection, 0);
        int size = abstractCollection.size();
        ((EN0) C273418w.A0D(gan.A01)).A02(z ? C39A.NOTIFICATIONS : C39A.SETTINGS, enumC28011By, C18P.A0i(), 5, size, iIntValue);
        C117575fp c117575fp = (C117575fp) C1C7.A05(fbUserSession, 49297);
        ImmutableList.Builder builder = ImmutableList.builder();
        Integer num = C0RG.A00;
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            ThreadKey threadKey = threadSummaryA0M.A0i;
            long j = threadSummaryA0M.A0L;
            EnumC28011By enumC28011By2 = threadSummaryA0M.A0c;
            Preconditions.checkNotNull(enumC28011By2);
            long j2 = threadSummaryA0M.A0N;
            builder.add((Object) new MarkThreadFields(enumC28011By2, threadKey, -1L, j, j2, j2, true));
        }
        C117575fp.A03(c117575fp, new MarkThreadsParams(builder, num, true), true);
        AbstractC33390Foj.A00(FNi.SUCCESS, enumC680638i, enumC28011By, immutableSetA00);
        A1Z();
    }

    public void A1c() {
        ImmutableSet immutableSetA00 = C37311jI.A00(this.A0S);
        C35581gE c35581gEA00 = this.A0F.A00();
        boolean z = this.A0o;
        EnumC28011By enumC28011By = this.A0O;
        requireContext();
        FbUserSession fbUserSession = this.A01;
        Preconditions.checkNotNull(fbUserSession);
        C18O.A1N(enumC28011By, 2, fbUserSession);
        Pair pairA01 = A01(c35581gEA00, immutableSetA00);
        AbstractCollection abstractCollection = (AbstractCollection) pairA01.first;
        Number number = (Number) pairA01.second;
        GAN gan = (GAN) AbstractC272018e.A05(82767);
        EnumC680638i enumC680638i = EnumC680638i.UNREAD;
        C30440ENe.A03(enumC680638i, enumC28011By, immutableSetA00.size());
        C24750yX.A0F(abstractCollection);
        C24750yX.A0F(number);
        int iIntValue = number.intValue();
        C24750yX.A0G(abstractCollection, 0);
        int size = abstractCollection.size();
        ((EN0) C273418w.A0D(gan.A01)).A02(z ? C39A.NOTIFICATIONS : C39A.SETTINGS, enumC28011By, C18P.A0i(), 6, size, iIntValue);
        C117575fp c117575fp = (C117575fp) C1C7.A05(fbUserSession, 49297);
        ImmutableList.Builder builder = ImmutableList.builder();
        Integer num = C0RG.A00;
        Iterator it = abstractCollection.iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            ThreadKey threadKey = threadSummaryA0M.A0i;
            long j = threadSummaryA0M.A0L;
            EnumC28011By enumC28011By2 = threadSummaryA0M.A0c;
            Preconditions.checkNotNull(enumC28011By2);
            long j2 = threadSummaryA0M.A0N;
            builder.add((Object) new MarkThreadFields(enumC28011By2, threadKey, -1L, j, j2, j2, false));
        }
        C117575fp.A03(c117575fp, new MarkThreadsParams(builder, num, true), true);
        AbstractC33390Foj.A00(FNi.SUCCESS, enumC680638i, enumC28011By, immutableSetA00);
        A1Z();
    }

    public void A1d() {
        C37311jI c37311jI = this.A0S;
        ImmutableList immutableListA00 = this.A0F.A00().A00();
        C24750yX.A0G(immutableListA00, 0);
        c37311jI.A02.addAll(AbstractC29301Ir.A04(c37311jI.A03, immutableListA00));
        C37311jI.A01(c37311jI);
    }

    public void A1e(InterfaceC75833dh interfaceC75833dh) {
        this.A0R = interfaceC75833dh;
    }

    public boolean A1f() {
        ImmutableSet immutableSetA00 = C37311jI.A00(this.A0S);
        C4GG it = this.A0F.A00().A00().iterator();
        while (it.hasNext()) {
            if (!immutableSetA00.contains(C18N.A0M(it).A0i)) {
                return false;
            }
        }
        return true;
    }

    public boolean A1g() {
        return this.A0S.A02.size() > 0;
    }

    public boolean A1h() {
        ImmutableSet immutableSetA00 = C37311jI.A00(this.A0S);
        C4GG it = this.A0F.A00().A00().iterator();
        while (it.hasNext()) {
            ThreadSummary threadSummaryA0M = C18N.A0M(it);
            if (immutableSetA00.contains(threadSummaryA0M.A0i) && C2P5.A0H(threadSummaryA0M)) {
                return true;
            }
        }
        return false;
    }

    public boolean A1i() {
        return !this.A0F.A00().A00().isEmpty();
    }

    @Override // p000X.C4IY
    public DrawerFolderKey Akf() {
        return AbstractC34254GEx.A00(this.A0W);
    }

    @Override // p000X.C4EI
    public void Czm(C4CP c4cp) {
        this.A0Q = c4cp;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1993449891);
        if (A03(this) == EnumC35341fo.A06 && this.A01 != null) {
            C65412xi c65412xi = (C65412xi) this.A0t.get();
            final C4CP c4cp = this.A0Q;
            final FbUserSession fbUserSession = this.A01;
            C24750yX.A0G(fbUserSession, 1);
            if (getActivity() != null && isAdded()) {
                c65412xi.A00 = registerForActivityResult(new C069708t(), new C0NP() { // from class: X.3NJ
                    @Override // p000X.C0NP
                    public /* bridge */ /* synthetic */ void Bnz(Object obj) {
                        C4CP c4cp2;
                        ActivityResult activityResult = (ActivityResult) obj;
                        C24750yX.A0G(activityResult, 0);
                        if (activityResult.A00 != 106 || (c4cp2 = c4cp) == null) {
                            return;
                        }
                        Context context = this.getContext();
                        c4cp2.CfZ(context != null ? AbstractC26426CdH.A00(context, fbUserSession) : null, EnumC680738j.FOLDER);
                    }
                });
            }
        }
        LithoView lithoView = new LithoView(layoutInflater.getContext(), (AttributeSet) null);
        C0DX.A08(-1191803477, iA02);
        return lithoView;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1822620977);
        super.onDestroy();
        InterfaceC875945w interfaceC875945w = this.A0V;
        if (interfaceC875945w != null) {
            interfaceC875945w.Cjl(OnDestroy.A00);
        }
        C4W2 c4w2 = this.A09;
        if (c4w2 != null) {
            A1U(c4w2);
            this.A09 = null;
        }
        C0DX.A08(892404324, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        LithoView lithoView;
        int iA02 = C0DX.A02(-1979518420);
        super.onDestroyView();
        if (this.A01 != null && C18N.A1X(C1CO.A03(), 72341890808946568L) && (lithoView = this.A08) != null) {
            lithoView.A0y();
        }
        C0DX.A08(-762945813, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        C3AV c3av;
        ParcelableSecondaryData parcelableSecondaryData;
        String str;
        int iA02 = C0DX.A02(633945819);
        super.onPause();
        C4EB c4eb = this.A04;
        if (c4eb != null) {
            c4eb.DGl();
            this.A04 = null;
        }
        C4EB c4eb2 = this.A02;
        if (c4eb2 != null) {
            c4eb2.DGl();
            this.A02 = null;
        }
        C4EB c4eb3 = this.A03;
        if (c4eb3 != null) {
            c4eb3.DGl();
            this.A03 = null;
        }
        if (this.A0F.A00().A01.isEmpty() && this.A07 == null && (c3av = this.A0H) != null && this.A0G != null) {
            C3Ir c3Ir = c3av.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c3Ir.A0A;
            c1ye.A05("messaging.inboxfolders.emptystate.FoldersEmptyStateInterfaceSpec", "logImpression");
            try {
                if (C3Ir.A00(c3Ir)) {
                    try {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channellist.channellistemptystate.ChannelListAdmodsEmptyStateImplementation", "logImpression");
                        try {
                            ChannelListAdmodsEmptyStateImplementation channelListAdmodsEmptyStateImplementation = c3Ir.A07;
                            C22724AqU c22724AqU = (C22724AqU) AbstractC272018e.A05(83048);
                            C61622qr c61622qr = channelListAdmodsEmptyStateImplementation.A03;
                            if (c61622qr == null || (parcelableSecondaryData = (ParcelableSecondaryData) c61622qr.A00) == null) {
                                throw AnonymousClass001.A0P("extradata shouldn't be null");
                            }
                            CommunityExtraData communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                            if (communityExtraData == null || (str = communityExtraData.A07) == null) {
                                throw AnonymousClass001.A0P("groupId shouldn't be null");
                            }
                            CommunityExtraData communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                            if (communityExtraData2 != null) {
                                long j = communityExtraData2.A00;
                                if (Long.valueOf(j) != null) {
                                    CommunityExtraData communityExtraData3 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData, CommunityExtraData.class, null);
                                    c22724AqU.A02(new CommunityMessagingLoggerModel(null, null, String.valueOf(j), str, null, null, "channel_list", "messenger", "channel_empty_list_rendered", C24750yX.areEqual(communityExtraData3 != null ? communityExtraData3.A06 : null, channelListAdmodsEmptyStateImplementation.A00.getString(2132029066)) ? AbstractC22351AkC.A00(653) : null, null, null));
                                    C18P.A18(c1ye);
                                }
                            }
                            throw AnonymousClass001.A0P("communityId shouldn't be null");
                        } catch (Exception e) {
                            throw e;
                        }
                    } catch (Throwable th) {
                        C18P.A18(c1ye);
                        throw th;
                    }
                }
            } finally {
                c1ye.A00();
            }
        }
        C44941yE c44941yE = this.A0D;
        if (c44941yE != null) {
            c44941yE.A00();
        }
        C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
        Context contextRequireContext = requireContext();
        Preconditions.checkNotNull(this.A01);
        C42261tN c42261tNA00 = c45421zA.A00(contextRequireContext);
        if (c42261tNA00 != null) {
            FbUserSession fbUserSession = this.A01;
            Preconditions.checkNotNull(fbUserSession);
            c42261tNA00.A03(fbUserSession, this.A18);
        }
        C22798Arq c22798Arq = this.A0T;
        JY9 jy9 = c22798Arq.A00;
        if (jy9 != null) {
            jy9.A05.A01();
            c22798Arq.A00 = null;
        }
        EnumC35341fo enumC35341foA03 = A03(this);
        if (enumC35341foA03 == EnumC35341fo.A06 || enumC35341foA03 == EnumC35341fo.A05) {
            C1289365o c1289365o = (C1289365o) this.A06.get();
            Preconditions.checkNotNull(this.A01);
            c1289365o.A00();
        }
        C65422xj c65422xj = this.A0k;
        if (c65422xj != null) {
            c65422xj.A00.A00.DHE();
        }
        C4EB c4eb4 = this.A04;
        if (c4eb4 != null) {
            c4eb4.DGl();
            this.A04 = null;
        }
        InterfaceC875945w interfaceC875945w = this.A0V;
        if (interfaceC875945w != null) {
            interfaceC875945w.Cjl(OnPause.A00);
        }
        ((C1OI) this.A0x.get()).A02 = false;
        C0DX.A08(1112645045, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-969726192);
        super.onResume();
        if (this.A02 == null) {
            FbUserSession fbUserSession = this.A01;
            Preconditions.checkNotNull(fbUserSession);
            Context contextRequireContext = requireContext();
            C28924Diz c28924Diz = new C28924Diz(this, 1);
            C24750yX.A0G(fbUserSession, 0);
            C1Dq c1DqA00 = C1Dq.A00(C28231Dh.A01(contextRequireContext, 65619));
            c1DqA00.A05(new C63632uO(c28924Diz, 3), "FOLDER_MULTI_SELECT_BULK_ACTION_BUTTON_CLICKED");
            C28301Dr c28301DrA02 = c1DqA00.A02();
            this.A02 = c28301DrA02;
            c28301DrA02.Cm1();
        }
        if (this.A04 == null) {
            FbUserSession fbUserSession2 = this.A01;
            Preconditions.checkNotNull(fbUserSession2);
            Context contextRequireContext2 = requireContext();
            C28924Diz c28924Diz2 = new C28924Diz(this, 0);
            C24750yX.A0G(fbUserSession2, 0);
            C1Dq c1DqA002 = C1Dq.A00(C28231Dh.A01(contextRequireContext2, 65619));
            c1DqA002.A05(new C63632uO(c28924Diz2, 4), "FOLDER_MULTI_SELECT_MODE_TOGGLED");
            C28301Dr c28301DrA022 = c1DqA002.A02();
            this.A04 = c28301DrA022;
            c28301DrA022.Cm1();
        }
        if (this.A03 == null) {
            Preconditions.checkNotNull(this.A01);
            Context contextRequireContext3 = requireContext();
            C63622uN c63622uN = new C63622uN(this, 4);
            C1Dq c1DqA003 = C1Dq.A00(C28231Dh.A01(contextRequireContext3, 65619));
            c1DqA003.A05(new C62222rs(c63622uN, 10), "FOLDER_MULTI_SELECT_THREAD_SELECTED");
            C28301Dr c28301DrA023 = c1DqA003.A02();
            this.A03 = c28301DrA023;
            c28301DrA023.Cm1();
        }
        C45421zA c45421zA = (C45421zA) C272118f.A01(82676);
        Context contextRequireContext4 = requireContext();
        Preconditions.checkNotNull(this.A01);
        C42261tN c42261tNA00 = c45421zA.A00(contextRequireContext4);
        C65422xj c65422xj = this.A0k;
        if (c65422xj != null) {
            c65422xj.A00.A00.DDt();
        }
        if (c42261tNA00 != null) {
            FbUserSession fbUserSession3 = this.A01;
            Preconditions.checkNotNull(fbUserSession3);
            c42261tNA00.A04(fbUserSession3, this.A18);
            this.A0n.A00(AbstractC34254GEx.A00(this.A0W));
        }
        EnumC35341fo enumC35341foA03 = A03(this);
        if (enumC35341foA03 == EnumC35341fo.A06 || enumC35341foA03 == EnumC35341fo.A05) {
            C1289365o c1289365o = (C1289365o) this.A06.get();
            Preconditions.checkNotNull(this.A01);
            c1289365o.A01(__redex_internal_original_name);
        }
        C44941yE c44941yE = this.A0D;
        if (c44941yE != null) {
            c44941yE.A01();
        }
        C0DX.A08(-321855685, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("interstitial_seen", this.A0e);
        bundle.putBoolean("is_multi_select_mode_enabled", this.A0S.A01);
        bundle.putParcelableArrayList("selected_thread_keys", AnonymousClass001.A0v(C37311jI.A00(this.A0S)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:488:0x017c A[Catch: Exception -> 0x018f, all -> 0x0195, TryCatch #14 {Exception -> 0x018f, blocks: (B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184), top: B:866:0x00d8, outer: #23 }] */
    /* JADX WARN: Removed duplicated region for block: B:506:0x01a9 A[Catch: all -> 0x0a13, TRY_LEAVE, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:511:0x01dd A[Catch: all -> 0x0a13, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:535:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x02d4 A[Catch: all -> 0x0a13, TRY_LEAVE, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0312 A[Catch: all -> 0x0a13, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:580:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:593:0x0389 A[Catch: all -> 0x0a13, TRY_LEAVE, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:601:0x03ba A[Catch: all -> 0x0a13, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:623:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:643:0x0448 A[Catch: all -> 0x0a13, TRY_LEAVE, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:648:0x0467 A[Catch: all -> 0x0a13, TryCatch #22 {all -> 0x0a13, blocks: (B:455:0x00c8, B:457:0x00cc, B:503:0x01a0, B:500:0x0196, B:698:0x0528, B:699:0x052b, B:504:0x01a3, B:506:0x01a9, B:508:0x01d3, B:690:0x0510, B:695:0x051d, B:511:0x01dd, B:513:0x01e3, B:688:0x0508, B:521:0x0247, B:523:0x024b, B:553:0x02cd, B:550:0x02c3, B:554:0x02d0, B:556:0x02d4, B:558:0x0308, B:561:0x0312, B:563:0x0316, B:579:0x0367, B:590:0x0382, B:587:0x0378, B:591:0x0385, B:593:0x0389, B:598:0x03b0, B:601:0x03ba, B:603:0x03be, B:640:0x0441, B:637:0x0437, B:641:0x0444, B:643:0x0448, B:645:0x045d, B:648:0x0467, B:650:0x046b, B:666:0x04b4, B:677:0x04d1, B:674:0x04c5, B:678:0x04d4, B:680:0x04d8, B:685:0x04ff, B:604:0x03ca, B:606:0x03ce, B:608:0x03d4, B:624:0x0419, B:626:0x0426, B:627:0x0428, B:609:0x03d9, B:611:0x03df, B:613:0x03e3, B:614:0x03e8, B:620:0x040e, B:617:0x03ee, B:619:0x040b, B:631:0x042e, B:632:0x0431, B:634:0x0433, B:635:0x0435, B:564:0x0326, B:566:0x032a, B:568:0x0330, B:576:0x034c, B:578:0x0359, B:581:0x036c, B:582:0x0370, B:569:0x0335, B:571:0x033b, B:573:0x033f, B:574:0x0344, B:584:0x0374, B:585:0x0376, B:524:0x0257, B:526:0x025b, B:528:0x0261, B:536:0x027e, B:538:0x028d, B:540:0x0297, B:542:0x02a9, B:544:0x02b9, B:545:0x02bb, B:529:0x0266, B:531:0x026e, B:532:0x0273, B:547:0x02bf, B:548:0x02c1, B:651:0x047a, B:653:0x047e, B:655:0x0484, B:663:0x04a0, B:665:0x04ad, B:668:0x04b9, B:669:0x04bd, B:656:0x0489, B:658:0x048f, B:660:0x0493, B:661:0x0498, B:671:0x04c1, B:672:0x04c3, B:458:0x00d8, B:460:0x00dc, B:462:0x00e2, B:476:0x0117, B:478:0x012c, B:480:0x013b, B:482:0x0145, B:484:0x014d, B:486:0x0153, B:489:0x017e, B:494:0x0188, B:495:0x018e, B:487:0x0175, B:488:0x017c, B:463:0x00e7, B:465:0x00ed, B:467:0x00f1, B:468:0x00f6, B:474:0x010f, B:471:0x00fc, B:473:0x010c, B:493:0x0184, B:497:0x0190, B:498:0x0194, B:507:0x01b1, B:693:0x051b, B:514:0x01eb, B:516:0x0207, B:518:0x020d, B:519:0x0240, B:520:0x0246, B:557:0x02dc, B:594:0x0391, B:597:0x03a6, B:644:0x0450, B:681:0x04e0, B:684:0x04f8), top: B:874:0x00c8, inners: #9, #11, #15, #17, #23, #25 }] */
    /* JADX WARN: Removed duplicated region for block: B:667:0x04b7  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:718:0x0712  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x0727  */
    /* JADX WARN: Removed duplicated region for block: B:744:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x08f2  */
    /* JADX WARN: Removed duplicated region for block: B:797:0x093f A[Catch: all -> 0x0a0e, TryCatch #19 {all -> 0x0a0e, blocks: (B:746:0x085f, B:748:0x0863, B:796:0x093c, B:793:0x0930, B:820:0x0995, B:821:0x0998, B:797:0x093f, B:799:0x0943, B:811:0x097e, B:817:0x098a, B:749:0x0873, B:751:0x0877, B:753:0x087d, B:761:0x0899, B:763:0x08a9, B:765:0x08b3, B:767:0x08bf, B:768:0x08c7, B:774:0x08d6, B:776:0x08dc, B:778:0x08e6, B:779:0x08e8, B:785:0x08f4, B:787:0x0903, B:788:0x0928, B:783:0x08f1, B:754:0x0882, B:756:0x0888, B:758:0x088c, B:759:0x0891, B:790:0x092c, B:791:0x092e, B:800:0x094b, B:802:0x0957, B:804:0x095f, B:806:0x0969, B:808:0x096d, B:809:0x0971, B:812:0x0982, B:813:0x0986, B:815:0x0988), top: B:871:0x085f, inners: #6, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:799:0x0943 A[Catch: all -> 0x0a0e, TRY_LEAVE, TryCatch #19 {all -> 0x0a0e, blocks: (B:746:0x085f, B:748:0x0863, B:796:0x093c, B:793:0x0930, B:820:0x0995, B:821:0x0998, B:797:0x093f, B:799:0x0943, B:811:0x097e, B:817:0x098a, B:749:0x0873, B:751:0x0877, B:753:0x087d, B:761:0x0899, B:763:0x08a9, B:765:0x08b3, B:767:0x08bf, B:768:0x08c7, B:774:0x08d6, B:776:0x08dc, B:778:0x08e6, B:779:0x08e8, B:785:0x08f4, B:787:0x0903, B:788:0x0928, B:783:0x08f1, B:754:0x0882, B:756:0x0888, B:758:0x088c, B:759:0x0891, B:790:0x092c, B:791:0x092e, B:800:0x094b, B:802:0x0957, B:804:0x095f, B:806:0x0969, B:808:0x096d, B:809:0x0971, B:812:0x0982, B:813:0x0986, B:815:0x0988), top: B:871:0x085f, inners: #6, #18 }] */
    /* JADX WARN: Removed duplicated region for block: B:824:0x09aa  */
    /* JADX WARN: Removed duplicated region for block: B:856:0x0863 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:888:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v25, types: [com.facebook.auth.usersession.FbUserSession, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v27, types: [X.1YE] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) throws Throwable {
        long j;
        C1YE c1ye;
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        int i;
        Object obj2;
        Object obj3;
        boolean zBooleanValue2;
        Boolean bool2;
        Boolean boolBZU2;
        C27599CyL c27599CyL;
        long j2;
        boolean zA00;
        Boolean bool3;
        Object obj4;
        Boolean boolBZU3;
        boolean zA002;
        Boolean bool4;
        Object obj5;
        Boolean boolBZU4;
        boolean zBooleanValue3;
        Object obj6;
        CommunityExtraData communityExtraData;
        Boolean boolBZU5;
        final ParcelableSecondaryData parcelableSecondaryData;
        EnumC28011By enumC28011By;
        ThreadKey threadKey;
        FbUserSession fbUserSession;
        C3AW c3aw;
        FbUserSession fbUserSession2;
        C3CD c3cd;
        long j3;
        int i2;
        boolean zA003;
        Boolean bool5;
        Object obj7;
        CommunityExtraData communityExtraData2;
        Boolean boolBZU6;
        CommunityExtraData communityExtraData3;
        String str;
        Integer numA02;
        boolean zA0F;
        super.onViewCreated(view, bundle);
        ((C40461pg) C272118f.A01(65982)).A01(this, this.A14);
        this.A08 = (LithoView) view;
        C24750yX.A0G(view, 0);
        this.A05 = new C112925Rc(view);
        if (bundle != null) {
            this.A0e = bundle.getBoolean("interstitial_seen", false);
            this.A0S.A03(bundle.getBoolean("is_multi_select_mode_enabled", false));
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("selected_thread_keys");
            Preconditions.checkNotNull(parcelableArrayList);
            Iterator it = parcelableArrayList.iterator();
            while (it.hasNext()) {
                this.A0S.A02((ThreadKey) it.next());
            }
        }
        A09(this);
        Context contextRequireContext = requireContext();
        InterfaceC875145m interfaceC875145m = this.A05;
        C0X0 c0x0 = this.mFragmentManager;
        C61622qr c61622qr = new C61622qr(this.A0O, this.A0W);
        FbUserSession fbUserSession3 = this.A01;
        Preconditions.checkNotNull(fbUserSession3);
        C3GC c3gc = (C3GC) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_emptystate_FoldersEmptyStateInterfaceSpec", "All", new Object[]{contextRequireContext, interfaceC875145m, c0x0, c61622qr, fbUserSession3, this.A0Z});
        C3AV c3av = new C3AV();
        c3av.A00 = c3gc;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c3av;
        requireContext();
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A08(requireContext(), null, 66203);
        C3Ir c3Ir = c3av.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye2 = c3Ir.A0A;
        c1ye2.A05("messaging.inboxfolders.emptystate.FoldersEmptyStateInterfaceSpec", "getEmptyFolderConfig");
        try {
            if (c3Ir.A0E != null) {
                obj2 = c3Ir.A0E;
                obj3 = C1Y5.A03;
                if (obj2 == obj3) {
                }
                this.A0G = c27599CyL;
                Context context = view.getContext();
                A05(context, this);
                Integer num = C0RG.A04;
                enumC28011By = this.A0O;
                if (enumC28011By != EnumC28011By.A0V) {
                }
                this.A0w.get();
                FbUserSession fbUserSession4 = this.A01;
                Preconditions.checkNotNull(fbUserSession4);
                C44751xt c44751xt = new C44751xt(fbUserSession4, new InboxSourceLoggingData("MESSENGER_INBOX2", num, null));
                AbstractC272018e.A05(65896);
                EnumC35341fo enumC35341foA03 = A03(this);
                Context contextRequireContext2 = requireContext();
                FbUserSession fbUserSession5 = this.A01;
                Preconditions.checkNotNull(fbUserSession5);
                C44771xv c44771xv = new C44771xv(contextRequireContext2, fbUserSession5, c44751xt, enumC35341foA03);
                this.A0u.get();
                FbUserSession fbUserSession6 = this.A01;
                Preconditions.checkNotNull(fbUserSession6);
                this.A0C = new C44791xx(fbUserSession6, c44771xv, c44751xt);
                Preconditions.checkNotNull(this.A01);
                this.A0v.get();
                Context contextRequireContext3 = requireContext();
                CallerContext callerContextA06 = CallerContext.A06(C34491e2.class);
                EnumC35341fo enumC35341foA032 = A03(this);
                C34921ew c34921ew = this.A0r;
                C44791xx c44791xx = this.A0C;
                C0X0 c0x02 = this.mFragmentManager;
                LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
                InterfaceC875145m interfaceC875145m2 = this.A05;
                Set set = C672933j.A08;
                Context contextRequireContext4 = requireContext();
                C1289265n c1289265n = (C1289265n) this.A11.get();
                EnumC28011By enumC28011By2 = this.A0O;
                C4CP c4cp = this.A0Q;
                FbUserSession fbUserSession7 = this.A01;
                Preconditions.checkNotNull(fbUserSession7);
                InterfaceC875145m interfaceC875145m3 = this.A05;
                C18O.A1L(c1289265n, 2, enumC28011By2);
                C24750yX.A0G(fbUserSession7, 5);
                C24750yX.A0G(interfaceC875145m3, 6);
                C672933j c672933j = new C672933j();
                c672933j.A00 = contextRequireContext4;
                c672933j.A07 = c1289265n;
                c672933j.A05 = enumC28011By2;
                c672933j.A06 = c4cp;
                c672933j.A01 = fbUserSession7;
                c672933j.A02 = interfaceC875145m3;
                c672933j.A04 = C273518x.A00(66918);
                c672933j.A03 = C273318u.A00(82770);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbUserSession fbUserSession8 = this.A01;
                Preconditions.checkNotNull(fbUserSession8);
                this.A0D = new C44941yE(contextRequireContext3, this.A00, c0x02, viewLifecycleOwner, fbUserSession8, callerContextA06, c34921ew, interfaceC875145m2, c44791xx, c44751xt, c672933j, enumC35341foA032, C96P.A00, __redex_internal_original_name);
                Context contextRequireContext5 = requireContext();
                ParcelableSecondaryData parcelableSecondaryData2 = this.A0W;
                FbUserSession fbUserSession9 = this.A01;
                Preconditions.checkNotNull(fbUserSession9);
                C33653FtH c33653FtH = (C33653FtH) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_logging_FoldersItemsLoggingInterfaceSpec", "All", new Object[]{contextRequireContext5, parcelableSecondaryData2, fbUserSession9});
                C3AW c3aw2 = new C3AW();
                c3aw2.A00 = c33653FtH;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0J = c3aw2;
                LithoView lithoView = this.A08;
                C18P.A11(lithoView, C18P.A0T(lithoView.getContext()));
                threadKey = this.A0P;
                if (threadKey != null) {
                    FbUserSession fbUserSession10 = this.A01;
                    Preconditions.checkNotNull(fbUserSession10);
                    new C34P((C4GJ) C1C7.A04(fbUserSession10, 16585)).A00(threadKey.A04);
                    numA02 = EnumC28011By.A0F.A02();
                    if (numA02 != null) {
                        AbstractC272018e.A05(147909);
                        long jIntValue = numA02.intValue();
                        FbUserSession fbUserSession11 = this.A01;
                        C24750yX.A0G(fbUserSession11, 1);
                        C273418w c273418wA00 = C273518x.A00(16587);
                        CB2 cb2 = new CB2(((MailboxFeature) C1C7.A01(null, null, fbUserSession11, 65705)).mMailboxApiHandleMetaProvider);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(cb2, 0);
                        MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                        C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new C35636Gwl(2, jIntValue, cb2, mailboxFutureImplA04), false);
                        mailboxFutureImplA04.addResultCallback(new C35636Gwl(1, jIntValue, fbUserSession11, c273418wA00));
                    }
                }
                fbUserSession = this.A01;
                if (fbUserSession != null) {
                }
                c3aw = this.A0J;
                if (c3aw != null) {
                }
                fbUserSession2 = this.A01;
                if (fbUserSession2 != null) {
                }
                FbUserSession fbUserSession12 = this.A01;
                Preconditions.checkNotNull(fbUserSession12);
                C47692Mmc c47692Mmc = (C47692Mmc) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_touchinterceptor_FoldersTouchInterceptorInterfaceSpec", "All", new Object[]{fbUserSession12, A03(this), getChildFragmentManager(), this.A0P, this.A0W});
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                MUp mUp = c47692Mmc.A00;
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye3 = mUp.A04;
                c1ye3.A05("messaging.inboxfolders.touchinterceptor.FoldersTouchInterceptorInterfaceSpec", "getTouchInterceptorCallback");
                c1ye3.A00();
                C1YE c1ye4 = this.A01;
                Preconditions.checkNotNull(c1ye4);
                C3GB c3gb = (C3GB) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_bottomsheet_FoldersBottomSheetInterfaceSpec", "All", new Object[]{c1ye4, A03(this), getChildFragmentManager(), EnumC680738j.UNKNOWN, this.A0P, this.A0W, this.A0Q});
                AbstractC272018e.A08(context, null, 66203);
                c3cd = c3gb.A00;
                atomicIntegerA15.getAndIncrement();
                C1YE c1ye5 = c3cd.A07;
                c1ye5.A05("messaging.inboxfolders.bottomsheet.FoldersBottomSheetInterfaceSpec", "showBottomSheet");
                if (c3cd.A0A != null) {
                }
                C0CT.A00(j3, i2);
                throw th;
            }
            try {
                atomicIntegerA15.getAndIncrement();
                c1ye = c3Ir.A0A;
                c1ye.A02("messaging.communitymessaging.channelorganization.manageemptystate.managechannelemptystate.ManageChannelEmptyStateImplementation");
                try {
                    C4H2 c4h2 = c3Ir.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.communitymessaging.plugins.channelorganization.manageemptystate.CommunitymessagingChannelorganizationManageemptystateKillSwitch")) == null) {
                        int i3 = C1Y5.A00;
                        int i4 = C3AA.A00;
                        if (i4 != i3 || (bool = C3AA.A01) == null) {
                            if (C3AA.A01 == null || i4 != i3) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.channelorganization.manageemptystate.CommunitymessagingChannelorganizationManageemptystateKillSwitch");
                                try {
                                    try {
                                        C3AA.A01 = true;
                                        C3AA.A00 = i3;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    c1ye.A01();
                                    throw th;
                                }
                            }
                            zBooleanValue = C3AA.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        C61622qr c61622qr2 = c3Ir.A05;
                        Context context2 = c3Ir.A00;
                        FbUserSession fbUserSession13 = c3Ir.A02;
                        C24750yX.A0G(c61622qr2, 0);
                        C24750yX.A0G(fbUserSession13, 2);
                        if (((EnumC28011By) c61622qr2.A01) == EnumC28011By.A0D) {
                            C52712Wn c52712Wn = (C52712Wn) C1C7.A01(null, null, fbUserSession13, 67855);
                            ParcelableSecondaryData parcelableSecondaryData3 = (ParcelableSecondaryData) c61622qr2.A00;
                            if (parcelableSecondaryData3 == null) {
                                throw AnonymousClass001.A0P("extradata shouldn't be null");
                            }
                            CommunityExtraData communityExtraData4 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData3, CommunityExtraData.class, null);
                            if (communityExtraData4 != null) {
                                long j4 = communityExtraData4.A00;
                                if (Long.valueOf(j4) != null) {
                                    if (c52712Wn.A00(0, j4)) {
                                        InterfaceC875145m interfaceC875145m4 = c3Ir.A04;
                                        Long l = c3Ir.A0B;
                                        C24750yX.A0G(context2, 1);
                                        C24750yX.A0G(interfaceC875145m4, 2);
                                        ManageChannelEmptyStateImplementation manageChannelEmptyStateImplementation = new ManageChannelEmptyStateImplementation();
                                        manageChannelEmptyStateImplementation.A00 = context2;
                                        manageChannelEmptyStateImplementation.A02 = interfaceC875145m4;
                                        manageChannelEmptyStateImplementation.A04 = l;
                                        manageChannelEmptyStateImplementation.A03 = c61622qr2;
                                        manageChannelEmptyStateImplementation.A01 = fbUserSession13;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        c3Ir.A08 = manageChannelEmptyStateImplementation;
                                        obj = C1Y5.A02;
                                    } else {
                                        obj = C1Y5.A03;
                                    }
                                    c3Ir.A0E = obj;
                                    C18P.A17(c1ye);
                                    obj2 = c3Ir.A0E;
                                    obj3 = C1Y5.A03;
                                    try {
                                        try {
                                            if (obj2 == obj3) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A04("messaging.communitymessaging.channelorganization.manageemptystate.managechannelemptystate.ManageChannelEmptyStateImplementation", "getEmptyFolderConfig");
                                                ManageChannelEmptyStateImplementation manageChannelEmptyStateImplementation2 = c3Ir.A08;
                                                c27599CyL = new C27599CyL(new C3N6(manageChannelEmptyStateImplementation2, 2), null, manageChannelEmptyStateImplementation2.A00.getString(2132017987), 2132022089, 2132022090);
                                                if (zA0F) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else if (C3Ir.A00(c3Ir)) {
                                                atomicIntegerA15.getAndIncrement();
                                                c1ye2.A04("messaging.communitymessaging.channellist.channellistemptystate.ChannelListAdmodsEmptyStateImplementation", "getEmptyFolderConfig");
                                                final ChannelListAdmodsEmptyStateImplementation channelListAdmodsEmptyStateImplementation = c3Ir.A07;
                                                C24750yX.A0G(migColorScheme, 1);
                                                final FbUserSession fbUserSession14 = channelListAdmodsEmptyStateImplementation.A01;
                                                int iA03 = ((D9f) C272118f.A01(69450)).A03(COA.A0Y, migColorScheme);
                                                C61622qr c61622qr3 = channelListAdmodsEmptyStateImplementation.A03;
                                                if (c61622qr3 == null || (parcelableSecondaryData = (ParcelableSecondaryData) c61622qr3.A00) == null) {
                                                    throw AnonymousClass001.A0P("extradata shouldn't be null");
                                                }
                                                FoldersEmptyStateDecorImage foldersEmptyStateDecorImage = new FoldersEmptyStateDecorImage();
                                                foldersEmptyStateDecorImage.A00 = iA03;
                                                foldersEmptyStateDecorImage.A01 = iA03;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                final C273418w c273418wA002 = C273318u.A00(83048);
                                                c27599CyL = new C27599CyL(new View.OnClickListener() { // from class: X.3NA
                                                    @Override // android.view.View.OnClickListener
                                                    public final void onClick(View view2) {
                                                        IllegalStateException illegalStateExceptionA0P;
                                                        int i5;
                                                        String str2;
                                                        int iA05 = C0DX.A05(731341073);
                                                        ParcelableSecondaryData parcelableSecondaryData4 = parcelableSecondaryData;
                                                        CommunityExtraData communityExtraData5 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData4, CommunityExtraData.class, null);
                                                        if (communityExtraData5 == null || (str2 = communityExtraData5.A07) == null) {
                                                            illegalStateExceptionA0P = AnonymousClass001.A0P("groupId shouldn't be null");
                                                            i5 = 2038678662;
                                                        } else {
                                                            CommunityExtraData communityExtraData6 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData4, CommunityExtraData.class, null);
                                                            if (communityExtraData6 != null) {
                                                                long j5 = communityExtraData6.A00;
                                                                if (Long.valueOf(j5) != null) {
                                                                    ((C22724AqU) C273418w.A0D(c273418wA002)).A03(new CommunityMessagingLoggerModel(null, null, String.valueOf(j5), str2, null, null, "channel_list", "messenger", "channel_create_channel_list_empty", null, null, null));
                                                                    AbstractC272018e.A05(82555);
                                                                    ChannelListAdmodsEmptyStateImplementation channelListAdmodsEmptyStateImplementation2 = channelListAdmodsEmptyStateImplementation;
                                                                    C27553CxM.A00(fbUserSession14, D03.A00(channelListAdmodsEmptyStateImplementation2.A00, channelListAdmodsEmptyStateImplementation2.A02, null, channelListAdmodsEmptyStateImplementation2.A04, "channel_list", null, null, str2, AbstractC22351AkC.A00(268), j5), false);
                                                                    C0DX.A0B(705585451, iA05);
                                                                    return;
                                                                }
                                                            }
                                                            illegalStateExceptionA0P = AnonymousClass001.A0P("communityId shouldn't be null");
                                                            i5 = 1230582340;
                                                        }
                                                        C0DX.A0B(i5, iA05);
                                                        throw illegalStateExceptionA0P;
                                                    }
                                                }, foldersEmptyStateDecorImage, channelListAdmodsEmptyStateImplementation.A00.getString(2132019901), 2132019902, 2132019903);
                                                j2 = c1ye2.A00;
                                                if (Systrace.A0F(j2)) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            } else {
                                                C1YE c1ye6 = context2;
                                                if (c3Ir.A0D == null) {
                                                    atomicIntegerA15.getAndIncrement();
                                                    C1YE c1ye7 = c3Ir.A0A;
                                                    c1ye7.A02("messaging.communitymessaging.channellist.channellistmemberemptystate.ChannelListBannedMemberEmptyStateImplementation");
                                                    try {
                                                        try {
                                                            C4H2 c4h22 = c3Ir.A03;
                                                            if (c4h22 == null || (boolBZU5 = c4h22.BZU("com.facebook.messaging.communitymessaging.plugins.channellist.CommunitymessagingChannellistKillSwitch")) == null) {
                                                                int i5 = C1Y5.A00;
                                                                Boolean boolA00 = C2ZO.A00(i5);
                                                                zBooleanValue3 = boolA00 != null ? boolA00.booleanValue() : C2ZO.A01(c1ye7, atomicIntegerA15, i5);
                                                            } else {
                                                                zBooleanValue3 = boolBZU5.booleanValue();
                                                            }
                                                            if (zBooleanValue3) {
                                                                C61622qr c61622qr4 = c3Ir.A05;
                                                                FbUserSession fbUserSession15 = c3Ir.A02;
                                                                C24750yX.A0H(c61622qr4, 1, fbUserSession15);
                                                                ParcelableSecondaryData parcelableSecondaryData4 = (ParcelableSecondaryData) c61622qr4.A00;
                                                                if (parcelableSecondaryData4 == null || (communityExtraData = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData4, CommunityExtraData.class, null)) == null) {
                                                                    obj6 = obj3;
                                                                    c3Ir.A0D = obj6;
                                                                    C18P.A17(c1ye7);
                                                                    c1ye6 = c1ye7;
                                                                    if (c3Ir.A0D != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye2.A04("messaging.communitymessaging.channellist.channellistmemberemptystate.ChannelListBannedMemberEmptyStateImplementation", "getEmptyFolderConfig");
                                                                        C24750yX.A0G(migColorScheme, 1);
                                                                        int iA032 = ((D9f) C272118f.A01(69450)).A03(COA.A0r, migColorScheme);
                                                                        FoldersEmptyStateDecorImage foldersEmptyStateDecorImage2 = new FoldersEmptyStateDecorImage();
                                                                        foldersEmptyStateDecorImage2.A00 = iA032;
                                                                        foldersEmptyStateDecorImage2.A01 = 0;
                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                        c27599CyL = new C27599CyL(null, foldersEmptyStateDecorImage2, null, 2132019904, 2132019905);
                                                                        j2 = c1ye2.A00;
                                                                        if (Systrace.A0F(j2)) {
                                                                            C0CT.A00(j2, 820237276);
                                                                        }
                                                                    } else if (c3Ir.A0C == null) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        C1YE c1ye8 = c3Ir.A0A;
                                                                        String strA00 = AbstractC165597oP.A00(157);
                                                                        c1ye8.A02("messaging.archivedchats.archivedchats.archivedfoldersemptystate.ArchivedFolderEmptyStateImplementation");
                                                                        try {
                                                                            try {
                                                                                C4H2 c4h23 = c3Ir.A03;
                                                                                if (c4h23 == null || (boolBZU4 = c4h23.BZU(strA00)) == null) {
                                                                                    int i6 = C1Y5.A00;
                                                                                    zA002 = (AbstractC33564Fri.A00 != i6 || (bool4 = AbstractC33564Fri.A01) == null) ? AbstractC33564Fri.A00(c1ye8, atomicIntegerA15, i6) : bool4.booleanValue();
                                                                                } else {
                                                                                    zA002 = boolBZU4.booleanValue();
                                                                                }
                                                                                if (zA002) {
                                                                                    C61622qr c61622qr5 = c3Ir.A05;
                                                                                    C24750yX.A0G(c61622qr5, 0);
                                                                                    if (((EnumC28011By) c61622qr5.A01) == EnumC28011By.A09) {
                                                                                        Context context3 = c3Ir.A00;
                                                                                        C24750yX.A0G(context3, 1);
                                                                                        ArchivedFolderEmptyStateImplementation archivedFolderEmptyStateImplementation = new ArchivedFolderEmptyStateImplementation();
                                                                                        archivedFolderEmptyStateImplementation.A00 = context3;
                                                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                        c3Ir.A06 = archivedFolderEmptyStateImplementation;
                                                                                        obj5 = C1Y5.A02;
                                                                                    } else {
                                                                                        obj5 = obj3;
                                                                                    }
                                                                                    c3Ir.A0C = obj5;
                                                                                    C18P.A17(c1ye8);
                                                                                    if (c3Ir.A0C == obj3) {
                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                        c1ye2.A04("messaging.archivedchats.archivedchats.archivedfoldersemptystate.ArchivedFolderEmptyStateImplementation", "getEmptyFolderConfig");
                                                                                        c27599CyL = new C27599CyL(null, null, null, ((C41121qz) C272118f.A01(83029)).A02() ? 2132018712 : 2132022087, 2132022088);
                                                                                        j2 = c1ye2.A00;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                            C0CT.A00(j2, 820237276);
                                                                                        }
                                                                                    } else if (c3Ir.A0G == null) {
                                                                                        try {
                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                            c1ye6 = c3Ir.A0A;
                                                                                            c1ye6.A02("messaging.history.historynullstate.DeletionFlowNullStateImplementation");
                                                                                            try {
                                                                                                C4H2 c4h24 = c3Ir.A03;
                                                                                                if (c4h24 == null || (boolBZU2 = c4h24.BZU("com.facebook.messaging.history.plugins.HistoryKillSwitch")) == null) {
                                                                                                    int i7 = C1Y5.A00;
                                                                                                    int i8 = C3AC.A00;
                                                                                                    if (i8 != i7 || (bool2 = C3AC.A01) == null) {
                                                                                                        if (C3AC.A01 == null || i8 != i7) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye6.A03("messaging.history.HistoryKillSwitch");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    C3AC.A01 = C18P.A0b((InterfaceC90164Io) C273418w.A0D(HistoryKillSwitch.A00), 36323534854705441L);
                                                                                                                    C3AC.A00 = i7;
                                                                                                                } finally {
                                                                                                                    c1ye6.A01();
                                                                                                                }
                                                                                                            } catch (Exception e2) {
                                                                                                                throw e2;
                                                                                                            }
                                                                                                        }
                                                                                                        zBooleanValue2 = C3AC.A01.booleanValue();
                                                                                                    } else {
                                                                                                        zBooleanValue2 = bool2.booleanValue();
                                                                                                    }
                                                                                                } else {
                                                                                                    zBooleanValue2 = boolBZU2.booleanValue();
                                                                                                }
                                                                                                if (zBooleanValue2) {
                                                                                                    C61622qr c61622qr6 = c3Ir.A05;
                                                                                                    C24750yX.A0G(c61622qr6, 0);
                                                                                                    Object obj8 = ((EnumC28011By) c61622qr6.A01) == EnumC28011By.A0L ? C1Y5.A02 : obj3;
                                                                                                    c3Ir.A0G = obj8;
                                                                                                    C18P.A17(c1ye6);
                                                                                                    if (c3Ir.A0G == obj3) {
                                                                                                        atomicIntegerA15.getAndIncrement();
                                                                                                        c1ye2.A04("messaging.history.historynullstate.DeletionFlowNullStateImplementation", "getEmptyFolderConfig");
                                                                                                        c27599CyL = new C27599CyL(null, null, null, 2132023567, 2132023568);
                                                                                                        j2 = c1ye2.A00;
                                                                                                        if (Systrace.A0F(j2)) {
                                                                                                            C0CT.A00(j2, 820237276);
                                                                                                        }
                                                                                                    } else {
                                                                                                        if (c3Ir.A0F == null) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            C1YE c1ye9 = c3Ir.A0A;
                                                                                                            String strA002 = ECE.A00(2);
                                                                                                            c1ye9.A02("messaging.communitymessaging.communitieschatsdrawerfoldersection.folderemptystate.CommunitiesFolderEmptyStateImplementation");
                                                                                                            try {
                                                                                                                try {
                                                                                                                    C4H2 c4h25 = c3Ir.A03;
                                                                                                                    if (c4h25 == null || (boolBZU3 = c4h25.BZU(strA002)) == null) {
                                                                                                                        int i9 = C1Y5.A00;
                                                                                                                        zA00 = (AbstractC69393Fo.A00 != i9 || (bool3 = AbstractC69393Fo.A01) == null) ? AbstractC69393Fo.A00(c1ye9, atomicIntegerA15, i9) : bool3.booleanValue();
                                                                                                                    } else {
                                                                                                                        zA00 = boolBZU3.booleanValue();
                                                                                                                    }
                                                                                                                    if (zA00) {
                                                                                                                        C61622qr c61622qr7 = c3Ir.A05;
                                                                                                                        C24750yX.A0G(c61622qr7, 0);
                                                                                                                        if (((EnumC28011By) c61622qr7.A01) == EnumC28011By.A0F) {
                                                                                                                            CommunitiesFolderEmptyStateImplementation communitiesFolderEmptyStateImplementation = new CommunitiesFolderEmptyStateImplementation();
                                                                                                                            communitiesFolderEmptyStateImplementation.A00 = c61622qr7;
                                                                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                                                            c3Ir.A09 = communitiesFolderEmptyStateImplementation;
                                                                                                                            obj4 = C1Y5.A02;
                                                                                                                        } else {
                                                                                                                            obj4 = obj3;
                                                                                                                        }
                                                                                                                        c3Ir.A0F = obj4;
                                                                                                                        C18P.A17(c1ye9);
                                                                                                                    }
                                                                                                                } catch (Exception e3) {
                                                                                                                    c3Ir.A0F = obj3;
                                                                                                                    throw e3;
                                                                                                                }
                                                                                                            } finally {
                                                                                                                th = th;
                                                                                                                j = c1ye9.A00;
                                                                                                                if (!Systrace.A0F(j)) {
                                                                                                                }
                                                                                                                i = -1763805368;
                                                                                                                C0CT.A00(j, i);
                                                                                                                throw th;
                                                                                                            }
                                                                                                        }
                                                                                                        if (c3Ir.A0F != obj3) {
                                                                                                            atomicIntegerA15.getAndIncrement();
                                                                                                            c1ye2.A04("messaging.communitymessaging.communitieschatsdrawerfoldersection.folderemptystate.CommunitiesFolderEmptyStateImplementation", "getEmptyFolderConfig");
                                                                                                            int i10 = 2132022589;
                                                                                                            int i11 = 2132022588;
                                                                                                            if (((EnumC28011By) c3Ir.A09.A00.A01) == EnumC28011By.A0F) {
                                                                                                                i10 = 2132020386;
                                                                                                                i11 = 2132020385;
                                                                                                            }
                                                                                                            c27599CyL = new C27599CyL(null, null, null, i11, i10);
                                                                                                            j2 = c1ye2.A00;
                                                                                                            if (Systrace.A0F(j2)) {
                                                                                                                C0CT.A00(j2, 820237276);
                                                                                                            }
                                                                                                        } else {
                                                                                                            c1ye2.A00();
                                                                                                            c27599CyL = null;
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            } catch (Exception e4) {
                                                                                                c3Ir.A0G = obj3;
                                                                                                throw e4;
                                                                                            }
                                                                                        } catch (Throwable th2) {
                                                                                            th = th2;
                                                                                            j = c1ye6.A00;
                                                                                            if (!Systrace.A0F(j)) {
                                                                                                throw th;
                                                                                            }
                                                                                            i = -1763805368;
                                                                                            C0CT.A00(j, i);
                                                                                            throw th;
                                                                                        }
                                                                                    } else if (c3Ir.A0G == obj3) {
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                j = c1ye8.A00;
                                                                                if (!Systrace.A0F(j)) {
                                                                                    throw th;
                                                                                }
                                                                                i = -1763805368;
                                                                                C0CT.A00(j, i);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e5) {
                                                                            c3Ir.A0C = obj3;
                                                                            throw e5;
                                                                        }
                                                                    } else if (c3Ir.A0C == obj3) {
                                                                    }
                                                                } else {
                                                                    Integer num2 = C1C7.A00;
                                                                    C29931Lm c29931Lm = new C29931Lm(fbUserSession15, 67855);
                                                                    if (((EnumC28011By) c61622qr4.A01) == EnumC28011By.A0E && ((C52712Wn) c29931Lm.get()).A00(84, communityExtraData.A00)) {
                                                                        obj6 = C1Y5.A02;
                                                                    }
                                                                    c3Ir.A0D = obj6;
                                                                    C18P.A17(c1ye7);
                                                                    c1ye6 = c1ye7;
                                                                    if (c3Ir.A0D != obj3) {
                                                                    }
                                                                }
                                                            }
                                                        } catch (Exception e6) {
                                                            c3Ir.A0D = obj3;
                                                            throw e6;
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        j = c1ye7.A00;
                                                        if (!Systrace.A0F(j)) {
                                                            throw th;
                                                        }
                                                        i = -1763805368;
                                                        C0CT.A00(j, i);
                                                        throw th;
                                                    }
                                                } else if (c3Ir.A0D != obj3) {
                                                }
                                            }
                                            this.A0G = c27599CyL;
                                            Context context4 = view.getContext();
                                            A05(context4, this);
                                            Integer num3 = C0RG.A04;
                                            enumC28011By = this.A0O;
                                            if (enumC28011By != EnumC28011By.A0V) {
                                                num3 = C0RG.A02;
                                            } else if (enumC28011By == EnumC28011By.A0T) {
                                                num3 = C0RG.A03;
                                            }
                                            this.A0w.get();
                                            FbUserSession fbUserSession42 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession42);
                                            C44751xt c44751xt2 = new C44751xt(fbUserSession42, new InboxSourceLoggingData("MESSENGER_INBOX2", num3, null));
                                            AbstractC272018e.A05(65896);
                                            EnumC35341fo enumC35341foA033 = A03(this);
                                            Context contextRequireContext22 = requireContext();
                                            FbUserSession fbUserSession52 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession52);
                                            C44771xv c44771xv2 = new C44771xv(contextRequireContext22, fbUserSession52, c44751xt2, enumC35341foA033);
                                            this.A0u.get();
                                            FbUserSession fbUserSession62 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession62);
                                            this.A0C = new C44791xx(fbUserSession62, c44771xv2, c44751xt2);
                                            Preconditions.checkNotNull(this.A01);
                                            this.A0v.get();
                                            Context contextRequireContext32 = requireContext();
                                            CallerContext callerContextA062 = CallerContext.A06(C34491e2.class);
                                            EnumC35341fo enumC35341foA0322 = A03(this);
                                            C34921ew c34921ew2 = this.A0r;
                                            C44791xx c44791xx2 = this.A0C;
                                            C0X0 c0x022 = this.mFragmentManager;
                                            LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
                                            InterfaceC875145m interfaceC875145m22 = this.A05;
                                            Set set2 = C672933j.A08;
                                            Context contextRequireContext42 = requireContext();
                                            C1289265n c1289265n2 = (C1289265n) this.A11.get();
                                            EnumC28011By enumC28011By22 = this.A0O;
                                            C4CP c4cp2 = this.A0Q;
                                            FbUserSession fbUserSession72 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession72);
                                            InterfaceC875145m interfaceC875145m32 = this.A05;
                                            C18O.A1L(c1289265n2, 2, enumC28011By22);
                                            C24750yX.A0G(fbUserSession72, 5);
                                            C24750yX.A0G(interfaceC875145m32, 6);
                                            C672933j c672933j2 = new C672933j();
                                            c672933j2.A00 = contextRequireContext42;
                                            c672933j2.A07 = c1289265n2;
                                            c672933j2.A05 = enumC28011By22;
                                            c672933j2.A06 = c4cp2;
                                            c672933j2.A01 = fbUserSession72;
                                            c672933j2.A02 = interfaceC875145m32;
                                            c672933j2.A04 = C273518x.A00(66918);
                                            c672933j2.A03 = C273318u.A00(82770);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            FbUserSession fbUserSession82 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession82);
                                            this.A0D = new C44941yE(contextRequireContext32, this.A00, c0x022, viewLifecycleOwner2, fbUserSession82, callerContextA062, c34921ew2, interfaceC875145m22, c44791xx2, c44751xt2, c672933j2, enumC35341foA0322, C96P.A00, __redex_internal_original_name);
                                            Context contextRequireContext52 = requireContext();
                                            ParcelableSecondaryData parcelableSecondaryData22 = this.A0W;
                                            FbUserSession fbUserSession92 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession92);
                                            C33653FtH c33653FtH2 = (C33653FtH) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_logging_FoldersItemsLoggingInterfaceSpec", "All", new Object[]{contextRequireContext52, parcelableSecondaryData22, fbUserSession92});
                                            C3AW c3aw22 = new C3AW();
                                            c3aw22.A00 = c33653FtH2;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            this.A0J = c3aw22;
                                            LithoView lithoView2 = this.A08;
                                            C18P.A11(lithoView2, C18P.A0T(lithoView2.getContext()));
                                            threadKey = this.A0P;
                                            if (threadKey != null && threadKey.A1K()) {
                                                FbUserSession fbUserSession102 = this.A01;
                                                Preconditions.checkNotNull(fbUserSession102);
                                                new C34P((C4GJ) C1C7.A04(fbUserSession102, 16585)).A00(threadKey.A04);
                                                numA02 = EnumC28011By.A0F.A02();
                                                if (numA02 != null && threadKey.A0w() == -14) {
                                                    AbstractC272018e.A05(147909);
                                                    long jIntValue2 = numA02.intValue();
                                                    FbUserSession fbUserSession112 = this.A01;
                                                    C24750yX.A0G(fbUserSession112, 1);
                                                    C273418w c273418wA003 = C273518x.A00(16587);
                                                    CB2 cb22 = new CB2(((MailboxFeature) C1C7.A01(null, null, fbUserSession112, 65705)).mMailboxApiHandleMetaProvider);
                                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P2 = C18N.A0P(cb22, 0);
                                                    MailboxFutureImpl mailboxFutureImplA042 = AbstractC62092re.A04(interfaceExecutorC879147rA0P2);
                                                    C18P.A1A(mailboxFutureImplA042, interfaceExecutorC879147rA0P2, new C35636Gwl(2, jIntValue2, cb22, mailboxFutureImplA042), false);
                                                    mailboxFutureImplA042.addResultCallback(new C35636Gwl(1, jIntValue2, fbUserSession112, c273418wA003));
                                                }
                                            }
                                            fbUserSession = this.A01;
                                            if (fbUserSession != null) {
                                                C3GV c3gv = this.A12;
                                                EnumC35341fo enumC35341foA034 = A03(this);
                                                C33780Fvb c33780Fvb = this.A1A;
                                                LithoView lithoView3 = this.A08;
                                                Long l2 = this.A0Z;
                                                ThreadKey threadKey2 = this.A0P;
                                                C24750yX.A0G(context4, 0);
                                                C24750yX.A0G(enumC35341foA034, 1);
                                                C18O.A1M(c33780Fvb, 2, lithoView3);
                                                C33654FtI c33654FtI = (C33654FtI) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_subheader_FoldersSubheaderInterfaceSpec", "All", new Object[]{context4, enumC35341foA034, c33780Fvb, fbUserSession, lithoView3, l2, threadKey2});
                                                C3AY c3ay = new C3AY();
                                                c3ay.A00 = c33654FtI;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c3gv.A00 = c3ay;
                                            }
                                            c3aw = this.A0J;
                                            if (c3aw != null) {
                                                String str2 = this.A0O.dbName;
                                                EM6 em6 = c3aw.A00.A00;
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye10 = em6.A05;
                                                c1ye10.A05("messaging.inboxfolders.logging.FoldersItemsLoggingInterfaceSpec", "logInboxViewCreated");
                                                try {
                                                    if (str2.equals("other") && EM6.A02(em6)) {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye10.A04("messaging.nativepagereply.spam.spamfolder.itemslogger.SpamFolderItemsLoggerImplementation", "logInboxViewCreated");
                                                        try {
                                                            try {
                                                                SpamFolderItemsLoggerImplementation spamFolderItemsLoggerImplementation = em6.A04;
                                                                spamFolderItemsLoggerImplementation.A01 = false;
                                                                FbUserSession fbUserSession16 = spamFolderItemsLoggerImplementation.A00;
                                                                if (fbUserSession16 != null) {
                                                                    String str3 = ((FbUserSessionImpl) fbUserSession16).A02;
                                                                    C272118f.A01(147907);
                                                                    C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "messenger_business_biim_spam_folder_click");
                                                                    if (c62112rgA0A.isSampled()) {
                                                                        C62112rg.A06(c62112rgA0A, "biim_spam_folder");
                                                                        C62112rg.A04(new C66412zV(), c62112rgA0A, str3);
                                                                    }
                                                                }
                                                                C18P.A18(c1ye10);
                                                            } catch (Throwable th5) {
                                                                C18P.A18(c1ye10);
                                                                throw th5;
                                                            }
                                                        } catch (Exception e7) {
                                                            throw e7;
                                                        }
                                                    }
                                                } finally {
                                                    c1ye10.A00();
                                                }
                                            }
                                            fbUserSession2 = this.A01;
                                            if (fbUserSession2 != null) {
                                                EnumC35341fo enumC35341foA035 = A03(this);
                                                C3GY c3gy = this.A1B;
                                                LithoView lithoView4 = this.A08;
                                                ThreadKey threadKey3 = this.A0P;
                                                ParcelableSecondaryData parcelableSecondaryData5 = this.A0W;
                                                C4CP c4cp3 = this.A0Q;
                                                C18O.A1L(context4, 2, enumC35341foA035);
                                                C24750yX.A0G(c3gy, 4);
                                                C24750yX.A0G(lithoView4, 6);
                                                C3AZ c3az = new C3AZ();
                                                AbstractC35081fI.A00(this, new C64722wU(c3az, 1));
                                                TA3 ta3 = (TA3) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_stickyfooter_FoldersStickyFooterInterfaceSpec", "All", new Object[]{context4, enumC35341foA035, getChildFragmentManager(), c3gy, fbUserSession2, lithoView4, threadKey3, parcelableSecondaryData5, c4cp3});
                                                C3AX c3ax = new C3AX();
                                                c3ax.A00 = ta3;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c3az.A00 = c3ax;
                                                C57209Sir c57209Sir = ta3.A00;
                                                atomicIntegerA15.getAndIncrement();
                                                C1YE c1ye11 = c57209Sir.A08;
                                                c1ye11.A05("messaging.inboxfolders.stickyfooter.FoldersStickyFooterInterfaceSpec", "setup");
                                                c1ye11.A00();
                                                this.A0m = c3az;
                                            }
                                            FbUserSession fbUserSession122 = this.A01;
                                            Preconditions.checkNotNull(fbUserSession122);
                                            C47692Mmc c47692Mmc2 = (C47692Mmc) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_touchinterceptor_FoldersTouchInterceptorInterfaceSpec", "All", new Object[]{fbUserSession122, A03(this), getChildFragmentManager(), this.A0P, this.A0W});
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            MUp mUp2 = c47692Mmc2.A00;
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye32 = mUp2.A04;
                                            c1ye32.A05("messaging.inboxfolders.touchinterceptor.FoldersTouchInterceptorInterfaceSpec", "getTouchInterceptorCallback");
                                            c1ye32.A00();
                                            C1YE c1ye42 = this.A01;
                                            Preconditions.checkNotNull(c1ye42);
                                            C3GB c3gb2 = (C3GB) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_bottomsheet_FoldersBottomSheetInterfaceSpec", "All", new Object[]{c1ye42, A03(this), getChildFragmentManager(), EnumC680738j.UNKNOWN, this.A0P, this.A0W, this.A0Q});
                                            AbstractC272018e.A08(context4, null, 66203);
                                            c3cd = c3gb2.A00;
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye52 = c3cd.A07;
                                            c1ye52.A05("messaging.inboxfolders.bottomsheet.FoldersBottomSheetInterfaceSpec", "showBottomSheet");
                                            try {
                                                if (c3cd.A0A != null) {
                                                    try {
                                                        atomicIntegerA15.getAndIncrement();
                                                        c1ye42 = c3cd.A07;
                                                        String strA003 = AbstractC165597oP.A00(163);
                                                        c1ye42.A02("messaging.communitymessaging.directadd.foldersbottomsheet.DirectAddFoldersBottomSheetImplementation");
                                                        try {
                                                            C4H2 c4h26 = c3cd.A02;
                                                            if (c4h26 == null || (boolBZU6 = c4h26.BZU(strA003)) == null) {
                                                                int i12 = C1Y5.A00;
                                                                zA003 = (AbstractC33573Frr.A00 != i12 || (bool5 = AbstractC33573Frr.A01) == null) ? AbstractC33573Frr.A00(c1ye42, atomicIntegerA15, i12) : bool5.booleanValue();
                                                            } else {
                                                                zA003 = boolBZU6.booleanValue();
                                                            }
                                                            if (zA003) {
                                                                EnumC35341fo enumC35341fo = c3cd.A08;
                                                                ThreadKey threadKey4 = c3cd.A04;
                                                                ParcelableSecondaryData parcelableSecondaryData6 = c3cd.A09;
                                                                FbUserSession fbUserSession17 = c3cd.A01;
                                                                C24750yX.A0G(enumC35341fo, 0);
                                                                C24750yX.A0G(fbUserSession17, 3);
                                                                if (parcelableSecondaryData6 == null || (communityExtraData2 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData6, CommunityExtraData.class, null)) == null) {
                                                                    obj7 = obj3;
                                                                    c3cd.A0A = obj7;
                                                                    C18P.A17(c1ye42);
                                                                    if (c3cd.A0A != obj3) {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye52.A04("messaging.communitymessaging.directadd.foldersbottomsheet.DirectAddFoldersBottomSheetImplementation", "showBottomSheet");
                                                                        try {
                                                                            try {
                                                                                final DirectAddFoldersBottomSheetImplementation directAddFoldersBottomSheetImplementation = c3cd.A03;
                                                                                C27392CuF c27392CuF = DirectAddDisclosureBottomSheetFragment.A0C;
                                                                                C0X0 c0x03 = directAddFoldersBottomSheetImplementation.A00;
                                                                                DisclosureBottomSheetParentSurface disclosureBottomSheetParentSurface = DisclosureBottomSheetParentSurface.A03;
                                                                                ThreadKey threadKey5 = directAddFoldersBottomSheetImplementation.A01;
                                                                                if (threadKey5 == null) {
                                                                                    throw AnonymousClass001.A0O();
                                                                                }
                                                                                long jA0w = threadKey5.A0w();
                                                                                ParcelableSecondaryData parcelableSecondaryData7 = directAddFoldersBottomSheetImplementation.A04;
                                                                                c27392CuF.A00(c0x03, new E7O() { // from class: X.3RO
                                                                                    @Override // p000X.E7O
                                                                                    public void BwK() {
                                                                                        DirectAddFoldersBottomSheetImplementation directAddFoldersBottomSheetImplementation2 = directAddFoldersBottomSheetImplementation;
                                                                                        C4CP c4cp4 = directAddFoldersBottomSheetImplementation2.A03;
                                                                                        if (c4cp4 != null) {
                                                                                            c4cp4.AGS(directAddFoldersBottomSheetImplementation2.A02);
                                                                                        }
                                                                                    }
                                                                                }, disclosureBottomSheetParentSurface, (parcelableSecondaryData7 == null || (communityExtraData3 = (CommunityExtraData) ParcelableSecondaryData.A01(parcelableSecondaryData7, CommunityExtraData.class, null)) == null || (str = communityExtraData3.A07) == null) ? null : C18O.A0c(str), null, jA0w);
                                                                                C18P.A18(c1ye52);
                                                                            } catch (Exception e8) {
                                                                                throw e8;
                                                                            }
                                                                        } catch (Throwable th6) {
                                                                            th = th6;
                                                                            j3 = c1ye52.A00;
                                                                            if (!Systrace.A0F(j3)) {
                                                                                throw th;
                                                                            }
                                                                            i2 = 820237276;
                                                                        }
                                                                    }
                                                                    c1ye52.A00();
                                                                    this.A08.post(new Runnable() { // from class: X.AuC
                                                                        public static final String __redex_internal_original_name = "FoldersFragment$$ExternalSyntheticLambda0";

                                                                        /* JADX WARN: Removed duplicated region for block: B:18:0x0089 A[Catch: Exception -> 0x008c, all -> 0x0092, TRY_LEAVE, TryCatch #2 {Exception -> 0x008c, blocks: (B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089), top: B:50:0x004f, outer: #1 }] */
                                                                        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:9:0x0043, B:11:0x0047, B:26:0x009f, B:23:0x0093, B:41:0x0106, B:42:0x0109, B:27:0x00a2, B:29:0x00a8, B:34:0x00f4, B:38:0x00fb, B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089, B:20:0x008d, B:21:0x0091, B:30:0x00b0, B:32:0x00c3, B:33:0x00d4, B:36:0x00f9), top: B:49:0x0043, inners: #1, #4 }] */
                                                                        @Override // java.lang.Runnable
                                                                        /*
                                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                                        */
                                                                        public final void run() {
                                                                            FbUserSession fbUserSession18;
                                                                            long j5;
                                                                            int i13;
                                                                            Object obj9;
                                                                            C34491e2 c34491e2 = this.A00;
                                                                            Context context5 = c34491e2.getContext();
                                                                            if (context5 == null || (fbUserSession18 = c34491e2.A01) == null || c34491e2.A0e) {
                                                                                return;
                                                                            }
                                                                            C22943AuF c22943AuF = new C22943AuF((C22942AuE) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_interstitials_FolderInterstitialInterfaceSpec", "All", new Object[]{context5, c34491e2.mFragmentManager, fbUserSession18, c34491e2.getViewLifecycleOwner(), c34491e2.A13, c34491e2.A0W}));
                                                                            c34491e2.A0I = c22943AuF;
                                                                            C22941AuD c22941AuD = c22943AuF.A00.A00;
                                                                            AtomicInteger atomicIntegerA152 = C18N.A15();
                                                                            C1YE c1ye12 = c22941AuD.A07;
                                                                            c1ye12.A05("messaging.inboxfolders.interstitials.FolderInterstitialInterfaceSpec", "launchInterstitial");
                                                                            try {
                                                                                if (c22941AuD.A01 != null) {
                                                                                    if (c22941AuD.A01 != C1Y5.A03) {
                                                                                    }
                                                                                    c1ye12.A00();
                                                                                    c34491e2.A0e = true;
                                                                                    return;
                                                                                }
                                                                                atomicIntegerA152.getAndIncrement();
                                                                                c1ye12.A02("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation");
                                                                                try {
                                                                                    try {
                                                                                        if (C18Q.A0e(c22941AuD.A06, c1ye12, atomicIntegerA152)) {
                                                                                            FbUserSession fbUserSession19 = c22941AuD.A05;
                                                                                            C24750yX.A0G(fbUserSession19, 0);
                                                                                            if (C18N.A1X(AbstractC93744aC.A0L(((C22937Au9) C272118f.A01(82551)).A02), 36314786018632517L)) {
                                                                                                c22941AuD.A00 = new QuickPromotionFolderInterstitialImplementation(c22941AuD.A02, c22941AuD.A03, c22941AuD.A04, fbUserSession19);
                                                                                                obj9 = C1Y5.A02;
                                                                                            } else {
                                                                                                obj9 = C1Y5.A03;
                                                                                            }
                                                                                            c22941AuD.A01 = obj9;
                                                                                            C18P.A17(c1ye12);
                                                                                            if (c22941AuD.A01 != C1Y5.A03) {
                                                                                                atomicIntegerA152.getAndIncrement();
                                                                                                c1ye12.A04("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation", "launchInterstitial");
                                                                                                try {
                                                                                                    try {
                                                                                                        QuickPromotionFolderInterstitialImplementation quickPromotionFolderInterstitialImplementation = c22941AuD.A00;
                                                                                                        ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(quickPromotionFolderInterstitialImplementation.A00);
                                                                                                        InterstitialTrigger interstitialTrigger = new InterstitialTrigger(799, (String) null);
                                                                                                        if (componentCallbacks2A00 instanceof LifecycleOwner) {
                                                                                                            C43081up c43081upA13 = AbstractC22356AkH.A13((LifecycleOwner) componentCallbacks2A00);
                                                                                                            AbstractC42681u7.A02(null, null, new C22561Ang(quickPromotionFolderInterstitialImplementation, interstitialTrigger, c43081upA13, componentCallbacks2A00, (InterfaceC09350Kg) null, 33), c43081upA13, 3);
                                                                                                        }
                                                                                                        AbstractC42681u7.A02(null, null, new C22938AuA(quickPromotionFolderInterstitialImplementation, new InterstitialTrigger(798, (String) null), C273518x.A00(68137), (InterfaceC09350Kg) null, 33), LifecycleOwnerKt.getLifecycleScope(quickPromotionFolderInterstitialImplementation.A02), 3);
                                                                                                        C18P.A18(c1ye12);
                                                                                                    } catch (Exception e9) {
                                                                                                        throw e9;
                                                                                                    }
                                                                                                } catch (Throwable th7) {
                                                                                                    th = th7;
                                                                                                    j5 = c1ye12.A00;
                                                                                                    if (!Systrace.A0F(j5)) {
                                                                                                        throw th;
                                                                                                    }
                                                                                                    i13 = 820237276;
                                                                                                }
                                                                                            }
                                                                                            c1ye12.A00();
                                                                                            c34491e2.A0e = true;
                                                                                            return;
                                                                                        }
                                                                                    } catch (Exception e10) {
                                                                                        c22941AuD.A01 = C1Y5.A03;
                                                                                        throw e10;
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    j5 = c1ye12.A00;
                                                                                    if (!Systrace.A0F(j5)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i13 = -1763805368;
                                                                                }
                                                                                C0CT.A00(j5, i13);
                                                                                throw th;
                                                                            } catch (Throwable th9) {
                                                                                c1ye12.A00();
                                                                                throw th9;
                                                                            }
                                                                        }
                                                                    });
                                                                    if (this.A01 == null || this.A0O != EnumC28011By.A0W) {
                                                                        return;
                                                                    }
                                                                    if (C18N.A1X(C53222Yx.A00((C53222Yx) C272118f.A01(68618)), 36318990787492691L)) {
                                                                        C65T c65t = (C65T) C1C7.A04(this.A01, 131338);
                                                                        requireContext();
                                                                        C65U c65u = c65t.A02;
                                                                        if (c65u == null) {
                                                                            c65u = (C65U) AbstractC29061Hl.A06(c65t.A00, 82759);
                                                                            c65t.A02 = c65u;
                                                                        }
                                                                        if (c65u == null) {
                                                                            C24750yX.A0O("mailboxMarkInboxFolderSeen");
                                                                            throw C0RU.createAndThrow();
                                                                        }
                                                                        InterfaceExecutorC879147r interfaceExecutorC879147rA0P3 = C18N.A0P(c65u, 0);
                                                                        MailboxFutureImpl mailboxFutureImplA043 = AbstractC62092re.A04(interfaceExecutorC879147rA0P3);
                                                                        if (interfaceExecutorC879147rA0P3.CtE(new C28284DTe(mailboxFutureImplA043, c65u, 9))) {
                                                                            return;
                                                                        }
                                                                        mailboxFutureImplA043.cancel(false);
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                boolean zA01 = C1289065j.A01(threadKey4 != null ? Long.valueOf(threadKey4.A0w()) : null, Long.parseLong(communityExtraData2.A07));
                                                                if (enumC35341fo == EnumC35341fo.A06 && threadKey4 != null && zA01 && communityExtraData2.A01 == EnumC182918jA.A02) {
                                                                    FolderEntryPointDataModel folderEntryPointDataModel = (FolderEntryPointDataModel) ParcelableSecondaryData.A01(parcelableSecondaryData6, FolderEntryPointDataModel.class, null);
                                                                    if ((folderEntryPointDataModel != null ? folderEntryPointDataModel.A00 : null) != CKX.A0C) {
                                                                        C272118f.A01(67843);
                                                                        if (C18N.A1X(C1CO.A03(), 72341006044895528L)) {
                                                                            C0X0 c0x04 = c3cd.A00;
                                                                            C4CP c4cp4 = c3cd.A06;
                                                                            EnumC680738j enumC680738j = c3cd.A05;
                                                                            C24750yX.A0G(c0x04, 1);
                                                                            C24750yX.A0G(enumC680738j, 5);
                                                                            DirectAddFoldersBottomSheetImplementation directAddFoldersBottomSheetImplementation2 = new DirectAddFoldersBottomSheetImplementation();
                                                                            directAddFoldersBottomSheetImplementation2.A00 = c0x04;
                                                                            directAddFoldersBottomSheetImplementation2.A01 = threadKey4;
                                                                            directAddFoldersBottomSheetImplementation2.A03 = c4cp4;
                                                                            directAddFoldersBottomSheetImplementation2.A04 = parcelableSecondaryData6;
                                                                            directAddFoldersBottomSheetImplementation2.A02 = enumC680738j;
                                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                            c3cd.A03 = directAddFoldersBottomSheetImplementation2;
                                                                            obj7 = C1Y5.A02;
                                                                        }
                                                                        c3cd.A0A = obj7;
                                                                        C18P.A17(c1ye42);
                                                                        if (c3cd.A0A != obj3) {
                                                                        }
                                                                        c1ye52.A00();
                                                                        this.A08.post(new Runnable() { // from class: X.AuC
                                                                            public static final String __redex_internal_original_name = "FoldersFragment$$ExternalSyntheticLambda0";

                                                                            /* JADX WARN: Removed duplicated region for block: B:18:0x0089 A[Catch: Exception -> 0x008c, all -> 0x0092, TRY_LEAVE, TryCatch #2 {Exception -> 0x008c, blocks: (B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089), top: B:50:0x004f, outer: #1 }] */
                                                                            /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:9:0x0043, B:11:0x0047, B:26:0x009f, B:23:0x0093, B:41:0x0106, B:42:0x0109, B:27:0x00a2, B:29:0x00a8, B:34:0x00f4, B:38:0x00fb, B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089, B:20:0x008d, B:21:0x0091, B:30:0x00b0, B:32:0x00c3, B:33:0x00d4, B:36:0x00f9), top: B:49:0x0043, inners: #1, #4 }] */
                                                                            @Override // java.lang.Runnable
                                                                            /*
                                                                                Code decompiled incorrectly, please refer to instructions dump.
                                                                            */
                                                                            public final void run() {
                                                                                FbUserSession fbUserSession18;
                                                                                long j5;
                                                                                int i13;
                                                                                Object obj9;
                                                                                C34491e2 c34491e2 = this.A00;
                                                                                Context context5 = c34491e2.getContext();
                                                                                if (context5 == null || (fbUserSession18 = c34491e2.A01) == null || c34491e2.A0e) {
                                                                                    return;
                                                                                }
                                                                                C22943AuF c22943AuF = new C22943AuF((C22942AuE) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_interstitials_FolderInterstitialInterfaceSpec", "All", new Object[]{context5, c34491e2.mFragmentManager, fbUserSession18, c34491e2.getViewLifecycleOwner(), c34491e2.A13, c34491e2.A0W}));
                                                                                c34491e2.A0I = c22943AuF;
                                                                                C22941AuD c22941AuD = c22943AuF.A00.A00;
                                                                                AtomicInteger atomicIntegerA152 = C18N.A15();
                                                                                C1YE c1ye12 = c22941AuD.A07;
                                                                                c1ye12.A05("messaging.inboxfolders.interstitials.FolderInterstitialInterfaceSpec", "launchInterstitial");
                                                                                try {
                                                                                    if (c22941AuD.A01 != null) {
                                                                                        if (c22941AuD.A01 != C1Y5.A03) {
                                                                                        }
                                                                                        c1ye12.A00();
                                                                                        c34491e2.A0e = true;
                                                                                        return;
                                                                                    }
                                                                                    atomicIntegerA152.getAndIncrement();
                                                                                    c1ye12.A02("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation");
                                                                                    try {
                                                                                        try {
                                                                                            if (C18Q.A0e(c22941AuD.A06, c1ye12, atomicIntegerA152)) {
                                                                                                FbUserSession fbUserSession19 = c22941AuD.A05;
                                                                                                C24750yX.A0G(fbUserSession19, 0);
                                                                                                if (C18N.A1X(AbstractC93744aC.A0L(((C22937Au9) C272118f.A01(82551)).A02), 36314786018632517L)) {
                                                                                                    c22941AuD.A00 = new QuickPromotionFolderInterstitialImplementation(c22941AuD.A02, c22941AuD.A03, c22941AuD.A04, fbUserSession19);
                                                                                                    obj9 = C1Y5.A02;
                                                                                                } else {
                                                                                                    obj9 = C1Y5.A03;
                                                                                                }
                                                                                                c22941AuD.A01 = obj9;
                                                                                                C18P.A17(c1ye12);
                                                                                                if (c22941AuD.A01 != C1Y5.A03) {
                                                                                                    atomicIntegerA152.getAndIncrement();
                                                                                                    c1ye12.A04("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation", "launchInterstitial");
                                                                                                    try {
                                                                                                        try {
                                                                                                            QuickPromotionFolderInterstitialImplementation quickPromotionFolderInterstitialImplementation = c22941AuD.A00;
                                                                                                            ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(quickPromotionFolderInterstitialImplementation.A00);
                                                                                                            InterstitialTrigger interstitialTrigger = new InterstitialTrigger(799, (String) null);
                                                                                                            if (componentCallbacks2A00 instanceof LifecycleOwner) {
                                                                                                                C43081up c43081upA13 = AbstractC22356AkH.A13((LifecycleOwner) componentCallbacks2A00);
                                                                                                                AbstractC42681u7.A02(null, null, new C22561Ang(quickPromotionFolderInterstitialImplementation, interstitialTrigger, c43081upA13, componentCallbacks2A00, (InterfaceC09350Kg) null, 33), c43081upA13, 3);
                                                                                                            }
                                                                                                            AbstractC42681u7.A02(null, null, new C22938AuA(quickPromotionFolderInterstitialImplementation, new InterstitialTrigger(798, (String) null), C273518x.A00(68137), (InterfaceC09350Kg) null, 33), LifecycleOwnerKt.getLifecycleScope(quickPromotionFolderInterstitialImplementation.A02), 3);
                                                                                                            C18P.A18(c1ye12);
                                                                                                        } catch (Exception e9) {
                                                                                                            throw e9;
                                                                                                        }
                                                                                                    } catch (Throwable th7) {
                                                                                                        th = th7;
                                                                                                        j5 = c1ye12.A00;
                                                                                                        if (!Systrace.A0F(j5)) {
                                                                                                            throw th;
                                                                                                        }
                                                                                                        i13 = 820237276;
                                                                                                    }
                                                                                                }
                                                                                                c1ye12.A00();
                                                                                                c34491e2.A0e = true;
                                                                                                return;
                                                                                            }
                                                                                        } catch (Exception e10) {
                                                                                            c22941AuD.A01 = C1Y5.A03;
                                                                                            throw e10;
                                                                                        }
                                                                                    } catch (Throwable th8) {
                                                                                        th = th8;
                                                                                        j5 = c1ye12.A00;
                                                                                        if (!Systrace.A0F(j5)) {
                                                                                            throw th;
                                                                                        }
                                                                                        i13 = -1763805368;
                                                                                    }
                                                                                    C0CT.A00(j5, i13);
                                                                                    throw th;
                                                                                } catch (Throwable th9) {
                                                                                    c1ye12.A00();
                                                                                    throw th9;
                                                                                }
                                                                            }
                                                                        });
                                                                        if (this.A01 == null) {
                                                                            return;
                                                                        } else {
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        } catch (Exception e9) {
                                                            c3cd.A0A = obj3;
                                                            throw e9;
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        j3 = c1ye42.A00;
                                                        if (!Systrace.A0F(j3)) {
                                                            throw th;
                                                        }
                                                        i2 = -1763805368;
                                                    }
                                                } else {
                                                    if (c3cd.A0A != obj3) {
                                                    }
                                                    c1ye52.A00();
                                                    this.A08.post(new Runnable() { // from class: X.AuC
                                                        public static final String __redex_internal_original_name = "FoldersFragment$$ExternalSyntheticLambda0";

                                                        /* JADX WARN: Removed duplicated region for block: B:18:0x0089 A[Catch: Exception -> 0x008c, all -> 0x0092, TRY_LEAVE, TryCatch #2 {Exception -> 0x008c, blocks: (B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089), top: B:50:0x004f, outer: #1 }] */
                                                        /* JADX WARN: Removed duplicated region for block: B:29:0x00a8 A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #0 {all -> 0x0111, blocks: (B:9:0x0043, B:11:0x0047, B:26:0x009f, B:23:0x0093, B:41:0x0106, B:42:0x0109, B:27:0x00a2, B:29:0x00a8, B:34:0x00f4, B:38:0x00fb, B:12:0x004f, B:14:0x0057, B:16:0x0077, B:17:0x0086, B:18:0x0089, B:20:0x008d, B:21:0x0091, B:30:0x00b0, B:32:0x00c3, B:33:0x00d4, B:36:0x00f9), top: B:49:0x0043, inners: #1, #4 }] */
                                                        @Override // java.lang.Runnable
                                                        /*
                                                            Code decompiled incorrectly, please refer to instructions dump.
                                                        */
                                                        public final void run() {
                                                            FbUserSession fbUserSession18;
                                                            long j5;
                                                            int i13;
                                                            Object obj9;
                                                            C34491e2 c34491e2 = this.A00;
                                                            Context context5 = c34491e2.getContext();
                                                            if (context5 == null || (fbUserSession18 = c34491e2.A01) == null || c34491e2.A0e) {
                                                                return;
                                                            }
                                                            C22943AuF c22943AuF = new C22943AuF((C22942AuE) C1Y5.A00("com_facebook_messaging_inboxfolders_plugins_interfaces_interstitials_FolderInterstitialInterfaceSpec", "All", new Object[]{context5, c34491e2.mFragmentManager, fbUserSession18, c34491e2.getViewLifecycleOwner(), c34491e2.A13, c34491e2.A0W}));
                                                            c34491e2.A0I = c22943AuF;
                                                            C22941AuD c22941AuD = c22943AuF.A00.A00;
                                                            AtomicInteger atomicIntegerA152 = C18N.A15();
                                                            C1YE c1ye12 = c22941AuD.A07;
                                                            c1ye12.A05("messaging.inboxfolders.interstitials.FolderInterstitialInterfaceSpec", "launchInterstitial");
                                                            try {
                                                                if (c22941AuD.A01 != null) {
                                                                    if (c22941AuD.A01 != C1Y5.A03) {
                                                                    }
                                                                    c1ye12.A00();
                                                                    c34491e2.A0e = true;
                                                                    return;
                                                                }
                                                                atomicIntegerA152.getAndIncrement();
                                                                c1ye12.A02("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation");
                                                                try {
                                                                    try {
                                                                        if (C18Q.A0e(c22941AuD.A06, c1ye12, atomicIntegerA152)) {
                                                                            FbUserSession fbUserSession19 = c22941AuD.A05;
                                                                            C24750yX.A0G(fbUserSession19, 0);
                                                                            if (C18N.A1X(AbstractC93744aC.A0L(((C22937Au9) C272118f.A01(82551)).A02), 36314786018632517L)) {
                                                                                c22941AuD.A00 = new QuickPromotionFolderInterstitialImplementation(c22941AuD.A02, c22941AuD.A03, c22941AuD.A04, fbUserSession19);
                                                                                obj9 = C1Y5.A02;
                                                                            } else {
                                                                                obj9 = C1Y5.A03;
                                                                            }
                                                                            c22941AuD.A01 = obj9;
                                                                            C18P.A17(c1ye12);
                                                                            if (c22941AuD.A01 != C1Y5.A03) {
                                                                                atomicIntegerA152.getAndIncrement();
                                                                                c1ye12.A04("messaging.communitymessaging.channellist.quickpromotioninterstitial.QuickPromotionFolderInterstitialImplementation", "launchInterstitial");
                                                                                try {
                                                                                    try {
                                                                                        QuickPromotionFolderInterstitialImplementation quickPromotionFolderInterstitialImplementation = c22941AuD.A00;
                                                                                        ComponentCallbacks2 componentCallbacks2A00 = AbstractC460220k.A00(quickPromotionFolderInterstitialImplementation.A00);
                                                                                        InterstitialTrigger interstitialTrigger = new InterstitialTrigger(799, (String) null);
                                                                                        if (componentCallbacks2A00 instanceof LifecycleOwner) {
                                                                                            C43081up c43081upA13 = AbstractC22356AkH.A13((LifecycleOwner) componentCallbacks2A00);
                                                                                            AbstractC42681u7.A02(null, null, new C22561Ang(quickPromotionFolderInterstitialImplementation, interstitialTrigger, c43081upA13, componentCallbacks2A00, (InterfaceC09350Kg) null, 33), c43081upA13, 3);
                                                                                        }
                                                                                        AbstractC42681u7.A02(null, null, new C22938AuA(quickPromotionFolderInterstitialImplementation, new InterstitialTrigger(798, (String) null), C273518x.A00(68137), (InterfaceC09350Kg) null, 33), LifecycleOwnerKt.getLifecycleScope(quickPromotionFolderInterstitialImplementation.A02), 3);
                                                                                        C18P.A18(c1ye12);
                                                                                    } catch (Exception e92) {
                                                                                        throw e92;
                                                                                    }
                                                                                } catch (Throwable th72) {
                                                                                    th = th72;
                                                                                    j5 = c1ye12.A00;
                                                                                    if (!Systrace.A0F(j5)) {
                                                                                        throw th;
                                                                                    }
                                                                                    i13 = 820237276;
                                                                                }
                                                                            }
                                                                            c1ye12.A00();
                                                                            c34491e2.A0e = true;
                                                                            return;
                                                                        }
                                                                    } catch (Exception e10) {
                                                                        c22941AuD.A01 = C1Y5.A03;
                                                                        throw e10;
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    j5 = c1ye12.A00;
                                                                    if (!Systrace.A0F(j5)) {
                                                                        throw th;
                                                                    }
                                                                    i13 = -1763805368;
                                                                }
                                                                C0CT.A00(j5, i13);
                                                                throw th;
                                                            } catch (Throwable th9) {
                                                                c1ye12.A00();
                                                                throw th9;
                                                            }
                                                        }
                                                    });
                                                    if (this.A01 == null) {
                                                    }
                                                }
                                                C0CT.A00(j3, i2);
                                                throw th;
                                            } catch (Throwable th8) {
                                                c1ye52.A00();
                                                throw th8;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            j = c1ye2.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            i = 820237276;
                                        }
                                    } catch (Exception e10) {
                                        throw e10;
                                    }
                                }
                            }
                            throw AnonymousClass001.A0P("communityId shouldn't be null");
                        }
                    }
                } catch (Exception e11) {
                    c3Ir.A0E = C1Y5.A03;
                    throw e11;
                }
            } catch (Throwable th10) {
                th = th10;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
                i = -1763805368;
                C0CT.A00(j, i);
                throw th;
            }
            C0CT.A00(j, i);
            throw th;
        } finally {
            c1ye2.A00();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
        A06(bundle);
    }
}
