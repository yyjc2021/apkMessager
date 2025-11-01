package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.BaseBundle;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.location.platform.api.Location;
import com.facebook.messaging.aibot.memu.intent.MemuOnboardingIntentHandler;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.livelocation.static_map.LocationMapCardDialogFragment;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.composer.model.MontageComposerFragmentParams;
import com.facebook.messaging.sharedalbum.model.SharedAlbumArgs;
import com.facebook.user.model.UserKey;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.memu.model.ImagineMEmuParams;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executor;

/* renamed from: X.6ZJ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6ZJ {
    public C135466Wr A00;
    public ThreadSummary A01;
    public C6ZK A02;
    public final Context A03;
    public final Fragment A04;
    public final FbUserSession A05;
    public final C0M4 A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final Map A0D;
    public final FiE A0E;

    public C6ZJ(Context context, Fragment fragment, FbUserSession fbUserSession) {
        C24750yX.A0G(context, 1);
        C24750yX.A0G(fbUserSession, 2);
        this.A03 = context;
        this.A05 = fbUserSession;
        this.A04 = fragment;
        this.A0E = (FiE) AbstractC272018e.A05(101206);
        this.A09 = C273318u.A00(65913);
        this.A08 = C273318u.A00(148175);
        this.A07 = C273518x.A00(16421);
        this.A0A = C273518x.A00(66230);
        this.A0C = C273318u.A00(49243);
        this.A0B = C273318u.A01(context, 82787);
        this.A0D = new HashMap();
        this.A06 = C27791Ba.A00(context, 68269);
    }

    public final ImmutableMap A00() {
        C0M4 c0m4 = this.A09.A00;
        final C6ZL c6zl = (C6ZL) c0m4.get();
        final FbUserSession fbUserSession = this.A05;
        final Fragment fragment = this.A04;
        InterfaceC22006Ae3 interfaceC22006Ae3 = new InterfaceC22006Ae3() { // from class: X.6ZM
            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj) {
                Message message = (Message) obj;
                boolean zA0V = C24750yX.A0V(message, c209359xQ);
                ((C138236df) AbstractC29061Hl.A06(fbUserSession, 67155)).A02(EnumC125845w6.A0O, null, message);
                BaseBundle baseBundle = (BaseBundle) c209359xQ.A00.getParcelable("extra_location_map_details");
                if (baseBundle != null) {
                    Fragment fragment2 = fragment;
                    G6d g6d = LocationMapCardDialogFragment.A0F;
                    String string = baseBundle.getString("title");
                    String string2 = baseBundle.getString("description");
                    String string3 = baseBundle.getString(ECE.A00(192));
                    double d = baseBundle.getDouble(Location.LATITUDE);
                    double d2 = baseBundle.getDouble("longitude");
                    ThreadKey threadKey = message.A0V;
                    C9YT c9yt = C9YT.A03;
                    LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                    Bundle bundleA00 = g6d.A00(string, string2, string3, d, d2);
                    bundleA00.putParcelable("threadKey", threadKey);
                    bundleA00.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                    locationMapCardDialogFragment.setArguments(bundleA00);
                    C6ZL.A00(fragment2, locationMapCardDialogFragment);
                }
                return zA0V;
            }
        };
        Map map = this.A0D;
        map.put("xma_action_view_map", interfaceC22006Ae3);
        final Object obj = c0m4.get();
        final int i = 3;
        map.put("xma_action_view_places_together_map", new InterfaceC22006Ae3(fragment, obj, i) { // from class: X.8sc

            /* renamed from: $t */
            public final int f534$t;
            public final Object A00;
            public final Object A01;

            {
                this.f534$t = i;
                this.A01 = obj;
                this.A00 = fragment;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                switch (this.f534$t) {
                    case 0:
                        Message message = (Message) obj2;
                        C24750yX.A0G(message, 0);
                        ((C138236df) ((C0M4) this.A00).get()).A02(EnumC125845w6.A0N, null, message);
                        C6ZK c6zk = ((C6ZJ) this.A01).A02;
                        if (c6zk == null) {
                            return true;
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar c136646ar = c6sr.A0a;
                        C0M4 c0m42 = c136646ar.A05;
                        Preconditions.checkNotNull(c0m42);
                        C137946dB c137946dB = (C137946dB) c0m42.get();
                        C180208df c180208df = c136646ar.A0I;
                        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1R, c180208df != null ? c180208df.A01 : null, "xma", C18M.A00(209));
                        c136646ar.A0X = C0RG.A01;
                        return true;
                    case 1:
                        C24750yX.A0G(c209359xQ, 1);
                        String string = c209359xQ.A00.getString("extra_mdotme_userid", null);
                        C24750yX.A0C(string);
                        UserKey userKeyA0a = C18N.A0a(string);
                        C51S c51s = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a);
                        ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                        C1289265n c1289265n = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A1r, "from_mdotme_xma");
                        return true;
                    case 2:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle = c209359xQ.A00;
                        String string2 = bundle.getString("extra_userid", null);
                        C24750yX.A0C(string2);
                        UserKey userKeyA0a2 = C18N.A0a(string2);
                        C51S c51s2 = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a2);
                        ThreadKey threadKeyA002 = C51S.A00(c51s2, userKeyA0a2);
                        EnumC28021Bz enumC28021Bz = (EnumC28021Bz) bundle.getSerializable("extra_source");
                        String string3 = bundle.getString("extra_analytics_reason", null);
                        C24750yX.A0C(string3);
                        C1289265n c1289265n2 = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA002 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (enumC28021Bz == null) {
                            enumC28021Bz = EnumC28021Bz.A1r;
                        }
                        c1289265n2.A05(threadKeyA002, null, enumC28021Bz, string3);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle2 = (Bundle) c209359xQ.A00.getParcelable("extra_multiple_location_map_details");
                        if (bundle2 != null) {
                            Fragment fragment2 = (Fragment) this.A00;
                            String string4 = bundle2.getString("title");
                            String string5 = bundle2.getString("description");
                            String strA00 = ECE.A00(192);
                            String string6 = bundle2.getString(strA00);
                            ArrayList<? extends Parcelable> parcelableArrayList = bundle2.getParcelableArrayList("coordinates");
                            C9YT c9yt = C9YT.A04;
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("places");
                            LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                            Bundle bundleA0G = C18N.A0G();
                            if (string4 == null) {
                                string4 = "";
                            }
                            bundleA0G.putString("title", string4);
                            bundleA0G.putString("description", string5);
                            bundleA0G.putString(strA00, string6);
                            if (parcelableArrayList == null) {
                                parcelableArrayList = AnonymousClass001.A0t();
                            }
                            bundleA0G.putParcelableArrayList("coordinates", parcelableArrayList);
                            if (stringArrayList == null) {
                                bundleA0G.putStringArrayList("places", AnonymousClass001.A0t());
                            } else {
                                bundleA0G.putStringArrayList("places", stringArrayList);
                            }
                            bundleA0G.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                            locationMapCardDialogFragment.setArguments(bundleA0G);
                            C6ZL.A00(fragment2, locationMapCardDialogFragment);
                        }
                        return true;
                }
            }
        });
        Context context = this.A03;
        C0X0 parentFragmentManager = fragment.mFragmentManager;
        if (parentFragmentManager == null) {
            parentFragmentManager = fragment.getParentFragmentManager();
        }
        map.put("xma_action_cta_clicked", new C6ZO(context, parentFragmentManager, fbUserSession, new C6ZN(this)));
        final int i2 = 1;
        map.put("xma_action_open_messenger_thread_with_delegated_intent", new C30187ECe(this, 1));
        map.put("xma_action_get_thread_key", new InterfaceC22006Ae3(this, i2) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i2;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i3;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i3 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i3 = 2132025603;
                        }
                        c23061AwOA04.A05(i3);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        final C273418w c273418wA00 = C27791Ba.A00(context, 65901);
        map.put("xma_action_open_mdotme_link", new InterfaceC22006Ae3(c273418wA00, this, i2) { // from class: X.8sc

            /* renamed from: $t */
            public final int f534$t;
            public final Object A00;
            public final Object A01;

            {
                this.f534$t = i2;
                this.A01 = this;
                this.A00 = c273418wA00;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                switch (this.f534$t) {
                    case 0:
                        Message message = (Message) obj2;
                        C24750yX.A0G(message, 0);
                        ((C138236df) ((C0M4) this.A00).get()).A02(EnumC125845w6.A0N, null, message);
                        C6ZK c6zk = ((C6ZJ) this.A01).A02;
                        if (c6zk == null) {
                            return true;
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar c136646ar = c6sr.A0a;
                        C0M4 c0m42 = c136646ar.A05;
                        Preconditions.checkNotNull(c0m42);
                        C137946dB c137946dB = (C137946dB) c0m42.get();
                        C180208df c180208df = c136646ar.A0I;
                        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1R, c180208df != null ? c180208df.A01 : null, "xma", C18M.A00(209));
                        c136646ar.A0X = C0RG.A01;
                        return true;
                    case 1:
                        C24750yX.A0G(c209359xQ, 1);
                        String string = c209359xQ.A00.getString("extra_mdotme_userid", null);
                        C24750yX.A0C(string);
                        UserKey userKeyA0a = C18N.A0a(string);
                        C51S c51s = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a);
                        ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                        C1289265n c1289265n = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A1r, "from_mdotme_xma");
                        return true;
                    case 2:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle = c209359xQ.A00;
                        String string2 = bundle.getString("extra_userid", null);
                        C24750yX.A0C(string2);
                        UserKey userKeyA0a2 = C18N.A0a(string2);
                        C51S c51s2 = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a2);
                        ThreadKey threadKeyA002 = C51S.A00(c51s2, userKeyA0a2);
                        EnumC28021Bz enumC28021Bz = (EnumC28021Bz) bundle.getSerializable("extra_source");
                        String string3 = bundle.getString("extra_analytics_reason", null);
                        C24750yX.A0C(string3);
                        C1289265n c1289265n2 = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA002 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (enumC28021Bz == null) {
                            enumC28021Bz = EnumC28021Bz.A1r;
                        }
                        c1289265n2.A05(threadKeyA002, null, enumC28021Bz, string3);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle2 = (Bundle) c209359xQ.A00.getParcelable("extra_multiple_location_map_details");
                        if (bundle2 != null) {
                            Fragment fragment2 = (Fragment) this.A00;
                            String string4 = bundle2.getString("title");
                            String string5 = bundle2.getString("description");
                            String strA00 = ECE.A00(192);
                            String string6 = bundle2.getString(strA00);
                            ArrayList<? extends Parcelable> parcelableArrayList = bundle2.getParcelableArrayList("coordinates");
                            C9YT c9yt = C9YT.A04;
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("places");
                            LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                            Bundle bundleA0G = C18N.A0G();
                            if (string4 == null) {
                                string4 = "";
                            }
                            bundleA0G.putString("title", string4);
                            bundleA0G.putString("description", string5);
                            bundleA0G.putString(strA00, string6);
                            if (parcelableArrayList == null) {
                                parcelableArrayList = AnonymousClass001.A0t();
                            }
                            bundleA0G.putParcelableArrayList("coordinates", parcelableArrayList);
                            if (stringArrayList == null) {
                                bundleA0G.putStringArrayList("places", AnonymousClass001.A0t());
                            } else {
                                bundleA0G.putStringArrayList("places", stringArrayList);
                            }
                            bundleA0G.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                            locationMapCardDialogFragment.setArguments(bundleA0G);
                            C6ZL.A00(fragment2, locationMapCardDialogFragment);
                        }
                        return true;
                }
            }
        });
        final C273418w c273418wA002 = C27791Ba.A00(context, 65901);
        final int i3 = 2;
        map.put("xma_action_open_thread", new InterfaceC22006Ae3(c273418wA002, this, i3) { // from class: X.8sc

            /* renamed from: $t */
            public final int f534$t;
            public final Object A00;
            public final Object A01;

            {
                this.f534$t = i3;
                this.A01 = this;
                this.A00 = c273418wA002;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                switch (this.f534$t) {
                    case 0:
                        Message message = (Message) obj2;
                        C24750yX.A0G(message, 0);
                        ((C138236df) ((C0M4) this.A00).get()).A02(EnumC125845w6.A0N, null, message);
                        C6ZK c6zk = ((C6ZJ) this.A01).A02;
                        if (c6zk == null) {
                            return true;
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar c136646ar = c6sr.A0a;
                        C0M4 c0m42 = c136646ar.A05;
                        Preconditions.checkNotNull(c0m42);
                        C137946dB c137946dB = (C137946dB) c0m42.get();
                        C180208df c180208df = c136646ar.A0I;
                        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1R, c180208df != null ? c180208df.A01 : null, "xma", C18M.A00(209));
                        c136646ar.A0X = C0RG.A01;
                        return true;
                    case 1:
                        C24750yX.A0G(c209359xQ, 1);
                        String string = c209359xQ.A00.getString("extra_mdotme_userid", null);
                        C24750yX.A0C(string);
                        UserKey userKeyA0a = C18N.A0a(string);
                        C51S c51s = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a);
                        ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                        C1289265n c1289265n = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A1r, "from_mdotme_xma");
                        return true;
                    case 2:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle = c209359xQ.A00;
                        String string2 = bundle.getString("extra_userid", null);
                        C24750yX.A0C(string2);
                        UserKey userKeyA0a2 = C18N.A0a(string2);
                        C51S c51s2 = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a2);
                        ThreadKey threadKeyA002 = C51S.A00(c51s2, userKeyA0a2);
                        EnumC28021Bz enumC28021Bz = (EnumC28021Bz) bundle.getSerializable("extra_source");
                        String string3 = bundle.getString("extra_analytics_reason", null);
                        C24750yX.A0C(string3);
                        C1289265n c1289265n2 = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA002 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (enumC28021Bz == null) {
                            enumC28021Bz = EnumC28021Bz.A1r;
                        }
                        c1289265n2.A05(threadKeyA002, null, enumC28021Bz, string3);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle2 = (Bundle) c209359xQ.A00.getParcelable("extra_multiple_location_map_details");
                        if (bundle2 != null) {
                            Fragment fragment2 = (Fragment) this.A00;
                            String string4 = bundle2.getString("title");
                            String string5 = bundle2.getString("description");
                            String strA00 = ECE.A00(192);
                            String string6 = bundle2.getString(strA00);
                            ArrayList<? extends Parcelable> parcelableArrayList = bundle2.getParcelableArrayList("coordinates");
                            C9YT c9yt = C9YT.A04;
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("places");
                            LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                            Bundle bundleA0G = C18N.A0G();
                            if (string4 == null) {
                                string4 = "";
                            }
                            bundleA0G.putString("title", string4);
                            bundleA0G.putString("description", string5);
                            bundleA0G.putString(strA00, string6);
                            if (parcelableArrayList == null) {
                                parcelableArrayList = AnonymousClass001.A0t();
                            }
                            bundleA0G.putParcelableArrayList("coordinates", parcelableArrayList);
                            if (stringArrayList == null) {
                                bundleA0G.putStringArrayList("places", AnonymousClass001.A0t());
                            } else {
                                bundleA0G.putStringArrayList("places", stringArrayList);
                            }
                            bundleA0G.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                            locationMapCardDialogFragment.setArguments(bundleA0G);
                            C6ZL.A00(fragment2, locationMapCardDialogFragment);
                        }
                        return true;
                }
            }
        });
        final C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 67155);
        final int i4 = 0;
        map.put("xma_action_open_live_location_keyboard", new InterfaceC22006Ae3(c273418wA02, this, i4) { // from class: X.8sc

            /* renamed from: $t */
            public final int f534$t;
            public final Object A00;
            public final Object A01;

            {
                this.f534$t = i4;
                this.A01 = this;
                this.A00 = c273418wA02;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                switch (this.f534$t) {
                    case 0:
                        Message message = (Message) obj2;
                        C24750yX.A0G(message, 0);
                        ((C138236df) ((C0M4) this.A00).get()).A02(EnumC125845w6.A0N, null, message);
                        C6ZK c6zk = ((C6ZJ) this.A01).A02;
                        if (c6zk == null) {
                            return true;
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar c136646ar = c6sr.A0a;
                        C0M4 c0m42 = c136646ar.A05;
                        Preconditions.checkNotNull(c0m42);
                        C137946dB c137946dB = (C137946dB) c0m42.get();
                        C180208df c180208df = c136646ar.A0I;
                        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1R, c180208df != null ? c180208df.A01 : null, "xma", C18M.A00(209));
                        c136646ar.A0X = C0RG.A01;
                        return true;
                    case 1:
                        C24750yX.A0G(c209359xQ, 1);
                        String string = c209359xQ.A00.getString("extra_mdotme_userid", null);
                        C24750yX.A0C(string);
                        UserKey userKeyA0a = C18N.A0a(string);
                        C51S c51s = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a);
                        ThreadKey threadKeyA00 = C51S.A00(c51s, userKeyA0a);
                        C1289265n c1289265n = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA00 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        c1289265n.A05(threadKeyA00, null, EnumC28021Bz.A1r, "from_mdotme_xma");
                        return true;
                    case 2:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle = c209359xQ.A00;
                        String string2 = bundle.getString("extra_userid", null);
                        C24750yX.A0C(string2);
                        UserKey userKeyA0a2 = C18N.A0a(string2);
                        C51S c51s2 = (C51S) AbstractC165617oR.A0o(this.A00);
                        AbstractC93754aD.A1J(userKeyA0a2);
                        ThreadKey threadKeyA002 = C51S.A00(c51s2, userKeyA0a2);
                        EnumC28021Bz enumC28021Bz = (EnumC28021Bz) bundle.getSerializable("extra_source");
                        String string3 = bundle.getString("extra_analytics_reason", null);
                        C24750yX.A0C(string3);
                        C1289265n c1289265n2 = (C1289265n) ((C6ZJ) this.A01).A06.get();
                        if (threadKeyA002 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        if (enumC28021Bz == null) {
                            enumC28021Bz = EnumC28021Bz.A1r;
                        }
                        c1289265n2.A05(threadKeyA002, null, enumC28021Bz, string3);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        Bundle bundle2 = (Bundle) c209359xQ.A00.getParcelable("extra_multiple_location_map_details");
                        if (bundle2 != null) {
                            Fragment fragment2 = (Fragment) this.A00;
                            String string4 = bundle2.getString("title");
                            String string5 = bundle2.getString("description");
                            String strA00 = ECE.A00(192);
                            String string6 = bundle2.getString(strA00);
                            ArrayList<? extends Parcelable> parcelableArrayList = bundle2.getParcelableArrayList("coordinates");
                            C9YT c9yt = C9YT.A04;
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("places");
                            LocationMapCardDialogFragment locationMapCardDialogFragment = new LocationMapCardDialogFragment();
                            Bundle bundleA0G = C18N.A0G();
                            if (string4 == null) {
                                string4 = "";
                            }
                            bundleA0G.putString("title", string4);
                            bundleA0G.putString("description", string5);
                            bundleA0G.putString(strA00, string6);
                            if (parcelableArrayList == null) {
                                parcelableArrayList = AnonymousClass001.A0t();
                            }
                            bundleA0G.putParcelableArrayList("coordinates", parcelableArrayList);
                            if (stringArrayList == null) {
                                bundleA0G.putStringArrayList("places", AnonymousClass001.A0t());
                            } else {
                                bundleA0G.putStringArrayList("places", stringArrayList);
                            }
                            bundleA0G.putSerializable(AbstractC36434HSp.A00(21), c9yt);
                            locationMapCardDialogFragment.setArguments(bundleA0G);
                            C6ZL.A00(fragment2, locationMapCardDialogFragment);
                        }
                        return true;
                }
            }
        });
        map.put("xma_action_open_appointment_reminder", new C30187ECe(this, 0));
        final int i5 = 5;
        map.put("xma_action_open_reply_composer", new InterfaceC22006Ae3(this, i5) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i5;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        map.put("xma_action_open_reply_composer_for_image", new InterfaceC22006Ae3() { // from class: X.6ZQ
            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) throws NumberFormatException {
                Message message = (Message) obj2;
                boolean zA0V = C24750yX.A0V(message, c209359xQ);
                C6ZJ c6zj = this.A00;
                if (c6zj.A02 != null && message.A0V != null && message.A1f != null) {
                    Bundle bundle = c209359xQ.A00;
                    String string = bundle.getString("extra_reply_composer_string", "");
                    C24750yX.A0C(string);
                    String string2 = bundle.getString("extra_reply_composer_photo_uri", "");
                    C24750yX.A0C(string2);
                    long jA09 = AbstractC93734aB.A09(bundle.getString("extra_reply_composer_index", ConstantsKt.CAMERA_ID_FRONT));
                    String string3 = bundle.getString("extra_reply_composer_page_id", "-1");
                    C24750yX.A0C(string3);
                    String string4 = bundle.getString("extra_reply_composer_customer_id", "-1");
                    C24750yX.A0C(string4);
                    String string5 = bundle.getString("extra_reply_composer_ad_id", "-1");
                    C24750yX.A0C(string5);
                    String string6 = bundle.getString("extra_reply_composer_action_title", "-1");
                    C24750yX.A0C(string6);
                    C7XP c7xp = (C7XP) C273418w.A0D(c6zj.A08);
                    long j = Long.parseLong(string3);
                    long j2 = Long.parseLong(string5);
                    C152767Cn c152767Cn = new C152767Cn();
                    c152767Cn.A06("index", Long.valueOf(jA09));
                    c152767Cn.A07("cta", "button");
                    c152767Cn.A06("ad_id", Long.valueOf(j2));
                    c152767Cn.A07(ECE.A00(9), string6);
                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c7xp.A00), "ctm_multi_photo_carousel_msgr_multi_photo_carousel_click");
                    if (c62112rgA0A.isSampled()) {
                        C62112rg.A06(c62112rgA0A, XplatRemoteAsset.UNKNOWN);
                        c62112rgA0A.A7h(c152767Cn, "event_data");
                        AbstractC93744aC.A1A(c62112rgA0A, j);
                        c62112rgA0A.A7f("consumer_id", string4);
                        c62112rgA0A.Beo();
                    }
                    C137366cA c137366cA = (C137366cA) C273418w.A0D(c6zj.A0A);
                    FbUserSession fbUserSession2 = c6zj.A05;
                    CallerContext callerContextA0C = CallerContext.A0C(AnonymousClass001.A0Y(this), "messenger_photo_view_reply_button");
                    Context context2 = c6zj.A03;
                    C51q c51qA00 = ((C51p) C273418w.A0D(c6zj.A0C)).A00(context2);
                    try {
                        Uri uriA04 = C0C4.A04(string2);
                        if (uriA04 != null) {
                            SettableFuture settableFutureA06 = c137366cA.A06(context2, uriA04, fbUserSession2, callerContextA0C, c51qA00);
                            C273418w.A0J(c6zj.A07, new AOM(message, c6zj, string5, string, zA0V ? 1 : 0), settableFutureA06);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                    throw AnonymousClass001.A0P("parsed photoUri should not be null");
                }
                return zA0V;
            }
        });
        final int i6 = 8;
        map.put("xma_action_open_polling_details", new InterfaceC22006Ae3(this, i6) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i6;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        final int i7 = 4;
        map.put("xma_action_open_poll_details_planning_actions_menu", new C30187ECe(this, 4));
        map.put("xma_action_open_event_rsvp_bottom_sheet", new InterfaceC22006Ae3(this, i4) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i4;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        map.put("xma_action_open_download_dialog", new C30187ECe(this, 2));
        map.put("xma_action_open_montage_viewer", new C30187ECe(this, 3));
        map.put("xma_action_launch_camera", new InterfaceC22006Ae3(this, i3) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i3;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        final int i8 = 7;
        map.put("xma_action_open_shared_album_viewer", new InterfaceC22006Ae3(this, i8) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i8;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        final int i9 = 6;
        map.put("xma_action_open_shared_album_media_tray", new InterfaceC22006Ae3(this, i9) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i9;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        map.put("xma_action_open_public_channel_join_to_interact_bottomsheet", new InterfaceC22006Ae3(this, i) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        map.put("xma_action_open_memu_onboarding", new InterfaceC22006Ae3(this, i7) { // from class: X.8ra

            /* renamed from: $t */
            public final int f490$t;
            public final Object A00;

            {
                this.f490$t = i7;
                this.A00 = this;
            }

            @Override // p000X.InterfaceC22006Ae3
            public /* bridge */ /* synthetic */ boolean Ch0(View view, C209359xQ c209359xQ, Object obj2) {
                ThreadKey threadKey;
                SharedAlbumArgs sharedAlbumArgs;
                ExtensionParams extensionParams;
                Executor executorA0E;
                Runnable asx;
                C23061AwO c23061AwOA04;
                int i32;
                SharedAlbumArgs sharedAlbumArgs2;
                ExtensionParams extensionParams2;
                switch (this.f490$t) {
                    case 0:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj = (C6ZJ) this.A00;
                        if (c6zj.A00 == null || (extensionParams = (ExtensionParams) c209359xQ.A00.getParcelable("extra_event_rsvp_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj.A07);
                        asx = new ASX(extensionParams, c6zj);
                        executorA0E.execute(asx);
                        return true;
                    case 1:
                        return false;
                    case 2:
                        Message message = (Message) obj2;
                        boolean zA0V = C24750yX.A0V(message, c209359xQ);
                        C6ZJ c6zj2 = (C6ZJ) this.A00;
                        if (c6zj2.A02 == null || message.A0V == null) {
                            return zA0V;
                        }
                        Bundle bundle = c209359xQ.A00;
                        C6HV c6hv = (C6HV) bundle.getSerializable("extra_montage_camera_entry_point");
                        MontageComposerFragmentParams.Builder builder = (MontageComposerFragmentParams.Builder) bundle.getParcelable("extra_montage_camera_params_builder");
                        C6ZK c6zk = c6zj2.A02;
                        C24750yX.A0F(c6zk);
                        if (c6hv == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        if (builder == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        C6SR c6sr = c6zk.A00;
                        ImmutableSet immutableSet = C6SR.A4C;
                        C136646ar.A0P(c6sr.A0a, c6hv, builder);
                        return zA0V;
                    case 3:
                        Message message2 = (Message) obj2;
                        C24750yX.A0I(message2, c209359xQ);
                        C0X0 childFragmentManager = ((C6ZJ) this.A00).A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager);
                        AbstractC272018e.A05(68575);
                        ThreadKey threadKey2 = message2.A0V;
                        if (threadKey2 == null) {
                            return false;
                        }
                        String string = c209359xQ.A00.getString("extra_thread_entrypoint", "");
                        C24750yX.A0C(string);
                        C157627aL.A00(childFragmentManager, threadKey2, string);
                        return true;
                    case 4:
                        Message message3 = (Message) obj2;
                        C24750yX.A0G(message3, 0);
                        C6ZJ c6zj3 = (C6ZJ) this.A00;
                        FbUserSession fbUserSession2 = c6zj3.A05;
                        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
                        ThreadKey threadKey3 = message3.A0V;
                        if (threadKey3 == null) {
                            return false;
                        }
                        boolean zA0Z = ThreadKey.A0Z(threadKey3);
                        String str = null;
                        if (zA0Z || C18N.A1X(interfaceC90164IoA08, 36321052375401613L)) {
                            C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                            if (!c45401z8.A0L()) {
                                Context context2 = c6zj3.A03;
                                if (AbstractC31971Xk.A00(context2)) {
                                    AbstractC10200Or.A0A(context2, MemuOnboardingIntentHandler.A00);
                                } else {
                                    if (zA0Z) {
                                        str = "AI_BOT";
                                    } else if (threadKey3.A1F()) {
                                        str = "ONE_TO_ONE";
                                    } else if (threadKey3.A1C()) {
                                        str = "GROUP";
                                    }
                                    String strA0i = C18P.A0i();
                                    EnumC56830SXs enumC56830SXs = EnumC56830SXs.A07;
                                    Integer num = C0RG.A01;
                                    BotResponseMetadata botResponseMetadata = message3.A0o;
                                    AbstractC42014Jtp.A05(context2, fbUserSession2, new ImagineMEmuParams(enumC56830SXs, null, null, num, null, strA0i, null, str, botResponseMetadata != null ? botResponseMetadata.A0B : null, null, AnonymousClass001.A0t(), null, false, false, false, false, true, true), new C21480AOi(c45401z8, message3, c6zj3, zA0Z));
                                }
                                return true;
                            }
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025602);
                            i32 = 2132025601;
                        } else {
                            c23061AwOA04 = ((C93784aG) AbstractC272018e.A05(68401)).A04(c6zj3.A03);
                            c23061AwOA04.A0M(2132025604);
                            i32 = 2132025603;
                        }
                        c23061AwOA04.A05(i32);
                        c23061AwOA04.A0A(null);
                        c23061AwOA04.A0K(false);
                        c23061AwOA04.A03();
                        return true;
                    case 5:
                        Message message4 = (Message) obj2;
                        boolean zA0V2 = C24750yX.A0V(message4, c209359xQ);
                        C6ZJ c6zj4 = (C6ZJ) this.A00;
                        if (c6zj4.A02 == null || (threadKey = message4.A0V) == null) {
                            return zA0V2;
                        }
                        String string2 = c209359xQ.A00.getString(AbstractC93724aA.A00(338), null);
                        C24750yX.A0C(string2);
                        C5QF c5qf = new C5QF();
                        c5qf.A0J(ImmutableMap.m424of((Object) AbstractC93724aA.A00(1246), (Object) ConstantsKt.CAMERA_ID_BACK));
                        c5qf.A0D(message4.A1f);
                        C5QF.A00(c5qf, string2);
                        c5qf.A0L = message4.A0L;
                        c5qf.A0V = threadKey;
                        AbstractC165647oU.A1A(c5qf, c6zj4);
                        return zA0V2;
                    case 6:
                        Message message5 = (Message) obj2;
                        boolean zA0U = C24750yX.A0U(message5, c209359xQ);
                        if (message5.A0V == null || (sharedAlbumArgs = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        C6ZJ c6zj5 = (C6ZJ) this.A00;
                        Context context3 = c6zj5.A03;
                        C0X0 childFragmentManager2 = c6zj5.A04.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager2);
                        AbstractC26508Ceh.A00(context3, childFragmentManager2, sharedAlbumArgs, zA0U, zA0U);
                        return true;
                    case 7:
                        Message message6 = (Message) obj2;
                        C24750yX.A0I(message6, c209359xQ);
                        C6ZJ c6zj6 = (C6ZJ) this.A00;
                        Fragment fragment2 = c6zj6.A04;
                        View view2 = fragment2.mView;
                        if (message6.A0V == null || view2 == null || (sharedAlbumArgs2 = (SharedAlbumArgs) c209359xQ.A00.getParcelable("extra_shared_album_args")) == null) {
                            return false;
                        }
                        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view2);
                        FbUserSession fbUserSession3 = c6zj6.A05;
                        Context context4 = c6zj6.A03;
                        C0X0 childFragmentManager3 = fragment2.getChildFragmentManager();
                        C24750yX.A0C(childFragmentManager3);
                        AbstractC26507Ceg.A00(context4, childFragmentManager3, fbUserSession3, interfaceC875145mA00, sharedAlbumArgs2);
                        return true;
                    default:
                        C24750yX.A0G(c209359xQ, 1);
                        C6ZJ c6zj7 = (C6ZJ) this.A00;
                        ThreadSummary threadSummary = c6zj7.A01;
                        if (threadSummary == null || threadSummary.A0i == null || c6zj7.A00 == null || C2TH.A0C(threadSummary) || (extensionParams2 = (ExtensionParams) c209359xQ.A00.getParcelable("extra_polling_extension_params")) == null) {
                            return false;
                        }
                        executorA0E = C273418w.A0E(c6zj7.A07);
                        asx = new ASY(extensionParams2, c6zj7);
                        executorA0E.execute(asx);
                        return true;
                }
            }
        });
        ImmutableMap immutableMapCopyOf = ImmutableMap.copyOf(map);
        C24750yX.A0C(immutableMapCopyOf);
        return immutableMapCopyOf;
    }
}
