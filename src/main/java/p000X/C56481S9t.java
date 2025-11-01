package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinChatInfo;
import com.facebook.messaging.communitymessaging.memberlist.extradata.RequestToJoinVersion;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.surfacefromsettingsitem.SubThreadListSettingsSurfaceFromSettingsItem;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.surfacefromthreadview.SubThreadListSettingsSurfaceFromThreadView;
import com.facebook.messaging.customthreads.plugins.threadsettings.secondarysurface.CustomizeChatSecondarySurface;
import com.facebook.messaging.data.communitymessaging.memberlist.model.CommunityMemberListSource;
import com.facebook.messaging.groups.plugins.core.threadsettings.channelinvitelinksurface.ChannelInviteLinkSettingsSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.channelmemberssurface.ChannelMembersSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.communitymessagingeventssurface.EventsSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.discoverablepublicchatseventssurface.DiscoverablePublicChatsEventsSurfaceImplementation;
import com.facebook.messaging.groups.plugins.core.threadsettings.invitelinksurface.GroupInviteLinkSettingsSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.joinrequestssurface.JoinRequestsSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.memberssurface.GroupMembersSurface;
import com.facebook.messaging.groups.plugins.core.threadsettings.proactivemetaairesponsesurface.ProactiveMetaAIResponseSurface;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.advancedcrypto.plugins.disappearingmessages.DisappearingMessagesSettingSurface;
import com.facebook.messaging.publicchats.plugins.blockandbanuser.blockandbanuserthreadsettingssurface.BlockAndBanUserThreadSettingsSurfaceImplementation;
import com.facebook.messaging.publicchats.plugins.blockandbanuser.channelthreadsettingssurface.BlockAndBanUserChannelThreadSettingsSurfaceImplementation;
import com.facebook.messaging.publicchats.plugins.threaddetails.channelmemberssurface.SocialChannelMembersSurface;
import com.facebook.messaging.publicchats.plugins.threaddetails.memberssurface.DiscoverableChatsMemberSurface;
import com.facebook.messaging.wellbeing.selfremediation.block.group.blockmember.BlockMemberFragment;
import com.facebook.messaging.wellbeing.selfremediation.block.plugins.interfaces.blockmemberlistdata.EnumC0183xc6a3c454;
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingssurface.blockmember.BlockGroupMemberSurface;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.model.secondarydata.ParcelableSecondaryData;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.style.layers.Property;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.S9t, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56481S9t extends C62082rd {
    public static final int A0I = View.generateViewId();
    public static final String __redex_internal_original_name = "ThreadSettingsSecondaryFragment";
    public InterfaceC30126E9m A00;
    public HPU A01;
    public InterfaceC30127E9n A02;
    public HO3 A03;
    public FbUserSession A04;
    public SeM A05;
    public final C273418w A06 = C273318u.A02(this, 132573);
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;
    public final C0K4 A0D;
    public final C0K4 A0E;
    public final C35524Gtn A0F;
    public final C58980Tg8 A0G;
    public final C58981Tg9 A0H;

    public C56481S9t() {
        Integer num = C0RG.A0C;
        this.A0C = A02(num, this, 7);
        this.A08 = A02(num, this, 3);
        this.A09 = A02(num, this, 4);
        this.A0A = A02(num, this, 5);
        this.A0D = A02(num, this, 8);
        this.A0E = A02(num, this, 9);
        this.A0B = A02(num, this, 6);
        this.A07 = A02(num, this, 2);
        this.A0G = new C58980Tg8(this);
        this.A0H = new C58981Tg9(this);
        this.A0F = new C35524Gtn(this);
    }

    public static EWH A01(Parcelable parcelable, Serializable serializable, Serializable serializable2) {
        EWH ewh = new EWH();
        Bundle bundle = new Bundle();
        bundle.putString("from", Property.SYMBOL_Z_ORDER_SOURCE);
        bundle.putParcelable("thread_key", parcelable);
        bundle.putSerializable("srx_source", serializable);
        bundle.putSerializable(ECE.A00(697), serializable2);
        ewh.setArguments(bundle);
        return ewh;
    }

    public static C0K4 A02(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22443Alj(obj, i));
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        this.A04 = C18P.A0L(this);
        C0M4 c0m4 = this.A06.A00;
        NE4 ne4 = (NE4) c0m4.get();
        GwU gwU = new GwU(this, 30);
        ne4.A00 = context;
        ne4.A05 = (MigColorScheme) AbstractC272018e.A07(context, 66203);
        ne4.A07 = gwU;
        FbUserSession fbUserSession = this.A04;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        TAC tac = (TAC) C1Y5.A00("com_facebook_messaging_threadsettings_plugins_interfaces_secondarysurface_SecondarySurfaceInterfaceSpec", "All", new Object[]{fbUserSession, requireContext(), this.A0C.getValue(), this.A08.getValue(), this.A0A.getValue(), ((NE4) c0m4.get()).A04, this.A0G, this.A0H, this.A0F, this.A0E.getValue(), this.A0D.getValue(), this.A0B.getValue(), Long.valueOf(AnonymousClass001.A07(this.A07.getValue()))});
        SeM seM = new SeM();
        seM.A00 = tac;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A05 = seM;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        InterfaceC36323HNy interfaceC36323HNy;
        C77 c77;
        C70 c70;
        B62 b62;
        C25727C6z c25727C6z;
        B67 b67;
        B6D b6d;
        B69 b69;
        C71 c71;
        C74 c74;
        C73 c73;
        B69 b692;
        C23338B4i c23338B4i;
        C23340B4k c23340B4k;
        B63 b63;
        F4R f4r;
        BlockMemberFragment blockMemberFragment;
        BlockMemberFragment blockMemberFragment2;
        C23338B4i c23338B4i2;
        C23340B4k c23340B4k2;
        C23338B4i c23338B4i3;
        EWI ewi;
        C76 c76;
        C72 c72;
        B68 b68;
        InterfaceC36323HNy interfaceC36323HNy2;
        B61 b61;
        B65 b65;
        EWG ewg;
        B6A b6a;
        BlockMemberFragment blockMemberFragment3;
        InterfaceC30151EAl interfaceC30151EAl;
        EWH ewh;
        EWH ewh2;
        InterfaceC30151EAl interfaceC30151EAl2;
        B64 b64;
        F4S f4s;
        LTT ltt;
        C24750yX.A0G(fragment, 0);
        super.onAttachFragment(fragment);
        SeM seM = this.A05;
        if (seM == null) {
            C24750yX.A0O("pluginInterface");
            throw C0RU.createAndThrow();
        }
        int iA0A = C18P.A0A(this.A09);
        TWJ twj = seM.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = twj.A0I;
        c1ye.A05("messaging.threadsettings.secondarysurface.SecondarySurfaceInterfaceSpec", "onAttachFragment");
        try {
            try {
                try {
                    if (iA0A == 20) {
                        if (TWJ.A0E(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.proactivemetaairesponsesurface.ProactiveMetaAIResponseSurface", "onAttachFragment");
                            ProactiveMetaAIResponseSurface proactiveMetaAIResponseSurface = twj.A0E;
                            if ((fragment instanceof LTT) && (ltt = (LTT) fragment) != null) {
                                ltt.A04 = proactiveMetaAIResponseSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1009) {
                        if (TWJ.A0N(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.notify.mutexapp.threadsettingssurface.ThreadSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl3 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl3, 0);
                            if ((fragment instanceof F4S) && (f4s = (F4S) fragment) != null) {
                                f4s.A05 = interfaceC30151EAl3;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1) {
                        if (TWJ.A0U(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.tincan.core.threadsettings.secondarysurface.selfkeys.SelfKeysSurface", "onAttachFragment");
                            interfaceC30151EAl2 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl2, 0);
                            if ((fragment instanceof B64) && (b64 = (B64) fragment) != null) {
                                b64.A03 = interfaceC30151EAl2;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 2) {
                        if (TWJ.A0T(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.tincan.core.threadsettings.secondarysurface.otheruserkeys.OtherUserKeysSurface", "onAttachFragment");
                            interfaceC30151EAl2 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl2, 0);
                            if ((fragment instanceof B64) && (b64 = (B64) fragment) != null) {
                                b64.A03 = interfaceC30151EAl2;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 3) {
                        if (TWJ.A0Y(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromthread.BlockUserThreadSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl4 = twj.A0N;
                            HPU hpu = twj.A0P;
                            C18O.A1K(interfaceC30151EAl4, 0, hpu);
                            if ((fragment instanceof EWH) && (ewh2 = (EWH) fragment) != null) {
                                ewh2.Cvx(interfaceC30151EAl4);
                                ewh2.A01 = hpu;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1005) {
                        if (TWJ.A0W(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromincomingcall.IncomingCallBlockUserThreadSettingsSurface", "onAttachFragment");
                            interfaceC30151EAl = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl, 0);
                            if ((fragment instanceof EWH) && (ewh = (EWH) fragment) != null) {
                                ewh.Cvx(interfaceC30151EAl);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1006) {
                        if (TWJ.A0X(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.frompostdeclinecall.PostDeclineCallBlockUserThreadSettingsSurface", "onAttachFragment");
                            interfaceC30151EAl = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl, 0);
                            if ((fragment instanceof EWH) && (ewh = (EWH) fragment) != null) {
                                ewh.Cvx(interfaceC30151EAl);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 4) {
                        if (TWJ.A0V(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockmember.BlockGroupMemberSurface", "onAttachFragment");
                            BlockGroupMemberSurface blockGroupMemberSurface = twj.A0R;
                            if ((fragment instanceof BlockMemberFragment) && (blockMemberFragment3 = (BlockMemberFragment) fragment) != null) {
                                blockMemberFragment3.Cvx(blockGroupMemberSurface.A01);
                                blockMemberFragment3.A04 = blockGroupMemberSurface.A02;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1002) {
                        if (TWJ.A0D(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.memberssurface.GroupMembersSurface", "onAttachFragment");
                            GroupMembersSurface groupMembersSurface = twj.A0D;
                            if ((fragment instanceof B6A) && (b6a = (B6A) fragment) != null) {
                                b6a.A0A = groupMembersSurface.A06;
                                b6a.A07 = new C27231Cr4(fragment, b6a, groupMembersSurface);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1012) {
                        if (TWJ.A0B(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.invitelinksurface.GroupInviteLinkSettingsSurface", "onAttachFragment");
                            GroupInviteLinkSettingsSurface groupInviteLinkSettingsSurface = twj.A0B;
                            if ((fragment instanceof EWG) && (ewg = (EWG) fragment) != null) {
                                ewg.A04 = groupInviteLinkSettingsSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1014) {
                        if (TWJ.A07(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.channelinvitelinksurface.ChannelInviteLinkSettingsSurface", "onAttachFragment");
                            ChannelInviteLinkSettingsSurface channelInviteLinkSettingsSurface = twj.A07;
                            if ((fragment instanceof B65) && (b65 = (B65) fragment) != null) {
                                b65.A07 = channelInviteLinkSettingsSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 5) {
                        if (TWJ.A0K(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.groupusers.GroupUsersThreadSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl5 = twj.A0N;
                            InterfaceC30127E9n interfaceC30127E9n = twj.A0Q;
                            C18P.A1I(interfaceC30151EAl5, interfaceC30127E9n);
                            if ((fragment instanceof B61) && (b61 = (B61) fragment) != null) {
                                b61.A05 = interfaceC30151EAl5;
                                b61.A06 = interfaceC30127E9n;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 6) {
                        if (TWJ.A0F(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.media.sharedcontent.threadsettingssurface.ThreadSharedContentSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl6 = twj.A0N;
                            InterfaceC30126E9m interfaceC30126E9m = twj.A0O;
                            C18O.A1K(interfaceC30151EAl6, 0, interfaceC30126E9m);
                            if ((fragment instanceof InterfaceC36323HNy) && (interfaceC36323HNy2 = (InterfaceC36323HNy) fragment) != null) {
                                interfaceC36323HNy2.Cvx(interfaceC30151EAl6);
                            }
                            if ((fragment instanceof B68) && (b68 = (B68) fragment) != null) {
                                b68.A09 = interfaceC30126E9m;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1011) {
                        if (TWJ.A0I(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.disappearingmessages.DisappearingMessagesSettingSurface", "onAttachFragment");
                            DisappearingMessagesSettingSurface disappearingMessagesSettingSurface = twj.A0H;
                            C273418w.A0G(disappearingMessagesSettingSurface.A01);
                            if (C18N.A1X(C1CO.A0B(disappearingMessagesSettingSurface.A00, 0), 36314927744361577L)) {
                                if ((fragment instanceof C72) && (c72 = (C72) fragment) != null) {
                                    c72.A02 = disappearingMessagesSettingSurface.A03;
                                }
                            } else if ((fragment instanceof C76) && (c76 = (C76) fragment) != null) {
                                c76.A04 = disappearingMessagesSettingSurface.A03;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1001) {
                        if (TWJ.A0C(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.joinrequestssurface.JoinRequestsSurface", "onAttachFragment");
                            JoinRequestsSurface joinRequestsSurface = twj.A0C;
                            if ((fragment instanceof EWI) && (ewi = (EWI) fragment) != null) {
                                ewi.A0E = joinRequestsSurface.A03;
                                ewi.A09 = new C58334TAi(joinRequestsSurface);
                                ewi.mFragmentManager.A1J(new C34547GbK(fragment, ewi, 1));
                            }
                            if ((fragment instanceof C23338B4i) && (c23338B4i3 = (C23338B4i) fragment) != null) {
                                c23338B4i3.A0E = joinRequestsSurface.A03;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1015) {
                        if (TWJ.A09(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.communitymessagingeventssurface.EventsSurface", "onAttachFragment");
                            EventsSurface eventsSurface = twj.A09;
                            if ((fragment instanceof C23340B4k) && (c23340B4k2 = (C23340B4k) fragment) != null) {
                                c23340B4k2.A03 = eventsSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1016) {
                        if (TWJ.A08(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.channelmemberssurface.ChannelMembersSurface", "onAttachFragment");
                            ChannelMembersSurface channelMembersSurface = twj.A08;
                            if ((fragment instanceof C23338B4i) && (c23338B4i2 = (C23338B4i) fragment) != null) {
                                c23338B4i2.A0E = channelMembersSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 10) {
                        if (TWJ.A0O(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.blockandbanuser.blockandbanuserthreadsettingssurface.BlockAndBanUserThreadSettingsSurfaceImplementation", "onAttachFragment");
                            BlockAndBanUserThreadSettingsSurfaceImplementation blockAndBanUserThreadSettingsSurfaceImplementation = twj.A0J;
                            if ((fragment instanceof BlockMemberFragment) && (blockMemberFragment2 = (BlockMemberFragment) fragment) != null) {
                                blockMemberFragment2.Cvx(blockAndBanUserThreadSettingsSurfaceImplementation.A01);
                                blockMemberFragment2.A04 = blockAndBanUserThreadSettingsSurfaceImplementation.A02;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 12) {
                        if (TWJ.A0P(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.blockandbanuser.channelthreadsettingssurface.BlockAndBanUserChannelThreadSettingsSurfaceImplementation", "onAttachFragment");
                            BlockAndBanUserChannelThreadSettingsSurfaceImplementation blockAndBanUserChannelThreadSettingsSurfaceImplementation = twj.A0K;
                            if ((fragment instanceof BlockMemberFragment) && (blockMemberFragment = (BlockMemberFragment) fragment) != null) {
                                blockMemberFragment.Cvx(blockAndBanUserChannelThreadSettingsSurfaceImplementation.A01);
                                blockMemberFragment.A04 = blockAndBanUserChannelThreadSettingsSurfaceImplementation.A02;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1018) {
                        if (TWJ.A0J(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.groupmemberaddmode.GroupAddModeThreadSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl7 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl7, 1);
                            if ((fragment instanceof F4R) && (f4r = (F4R) fragment) != null) {
                                f4r.A02 = interfaceC30151EAl7;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 11) {
                        if (TWJ.A0S(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.memberssurface.DiscoverableChatsMemberSurface", "onAttachFragment");
                            DiscoverableChatsMemberSurface discoverableChatsMemberSurface = twj.A0M;
                            if ((fragment instanceof B63) && (b63 = (B63) fragment) != null) {
                                b63.Cvx(discoverableChatsMemberSurface.A01);
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1019) {
                        if (TWJ.A0A(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.groups.core.threadsettings.discoverablepublicchatseventssurface.DiscoverablePublicChatsEventsSurfaceImplementation", "onAttachFragment");
                            DiscoverablePublicChatsEventsSurfaceImplementation discoverablePublicChatsEventsSurfaceImplementation = twj.A0A;
                            if ((fragment instanceof C23340B4k) && (c23340B4k = (C23340B4k) fragment) != null) {
                                c23340B4k.A03 = discoverablePublicChatsEventsSurfaceImplementation.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1020) {
                        if (TWJ.A0R(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.channelmemberssurface.SocialChannelMembersSurface", "onAttachFragment");
                            SocialChannelMembersSurface socialChannelMembersSurface = twj.A0L;
                            if ((fragment instanceof C23338B4i) && (c23338B4i = (C23338B4i) fragment) != null) {
                                c23338B4i.A0E = socialChannelMembersSurface.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1022) {
                        if (TWJ.A05(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromthreadview.SubThreadListSettingsSurfaceFromThreadView", "onAttachFragment");
                            SubThreadListSettingsSurfaceFromThreadView subThreadListSettingsSurfaceFromThreadView = twj.A05;
                            if ((fragment instanceof B69) && (b692 = (B69) fragment) != null) {
                                b692.A05 = subThreadListSettingsSurfaceFromThreadView.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1030) {
                        if (TWJ.A02(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.voice.settings.ThreadSettingsAiBotVoiceSettingsSecondarySurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl8 = twj.A0N;
                            InterfaceC30127E9n interfaceC30127E9n2 = twj.A0Q;
                            C18P.A1I(interfaceC30151EAl8, interfaceC30127E9n2);
                            if ((fragment instanceof C73) && (c73 = (C73) fragment) != null) {
                                c73.A00 = interfaceC30151EAl8;
                                c73.A01 = interfaceC30127E9n2;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1024) {
                        if (TWJ.A03(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.voice.voiceselection.ThreadSettingsAiBotVoiceSelectionSecondarySurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl9 = twj.A0N;
                            InterfaceC30126E9m interfaceC30126E9m2 = twj.A0O;
                            C18P.A1I(interfaceC30151EAl9, interfaceC30126E9m2);
                            if ((fragment instanceof C74) && (c74 = (C74) fragment) != null) {
                                c74.A01 = interfaceC30151EAl9;
                                c74.A02 = interfaceC30126E9m2;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1029) {
                        if (TWJ.A01(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.customization.modes.ThreadSettingsCustomizeMetaAiModesSecondarySurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl10 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl10, 1);
                            if ((fragment instanceof C71) && (c71 = (C71) fragment) != null) {
                                c71.A00 = interfaceC30151EAl10;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 14) {
                        if (TWJ.A04(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromsettingsitem.SubThreadListSettingsSurfaceFromSettingsItem", "onAttachFragment");
                            SubThreadListSettingsSurfaceFromSettingsItem subThreadListSettingsSurfaceFromSettingsItem = twj.A04;
                            if ((fragment instanceof B69) && (b69 = (B69) fragment) != null) {
                                b69.A05 = subThreadListSettingsSurfaceFromSettingsItem.A01;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1025) {
                        if (TWJ.A0M(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.viewpinnedmessages.secondarysurface.PinnedMessagesSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl11 = twj.A0N;
                            InterfaceC30126E9m interfaceC30126E9m3 = twj.A0O;
                            C18P.A1I(interfaceC30151EAl11, interfaceC30126E9m3);
                            if ((fragment instanceof B6D) && (b6d = (B6D) fragment) != null) {
                                b6d.actionBarTitleDelegate = interfaceC30151EAl11;
                                b6d.threadActionHandler = interfaceC30126E9m3;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 13) {
                        if (TWJ.A0L(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.keyverification.KeyVerificationThreadSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl12 = twj.A0N;
                            InterfaceC30127E9n interfaceC30127E9n3 = twj.A0Q;
                            C18P.A1I(interfaceC30151EAl12, interfaceC30127E9n3);
                            if ((fragment instanceof B67) && (b67 = (B67) fragment) != null) {
                                b67.A04 = interfaceC30151EAl12;
                                b67.A05 = interfaceC30127E9n3;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 15) {
                        if (TWJ.A00(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.aibot.core.threadsettings.connectedapps.secondarysurface.ThreadSettingsManageAiConnectedAppsSecondarySurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl13 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl13, 1);
                            if ((fragment instanceof C25727C6z) && (c25727C6z = (C25727C6z) fragment) != null) {
                                c25727C6z.A00 = interfaceC30151EAl13;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 16) {
                        if (TWJ.A0H(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.comparekeys.CompareKeysSettingsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl14 = twj.A0N;
                            InterfaceC30127E9n interfaceC30127E9n4 = twj.A0Q;
                            C18P.A1I(interfaceC30151EAl14, interfaceC30127E9n4);
                            if ((fragment instanceof B62) && (b62 = (B62) fragment) != null) {
                                b62.A05 = interfaceC30151EAl14;
                                b62.A06 = interfaceC30127E9n4;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1028) {
                        if (TWJ.A0Q(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.publicchats.threaddetails.bestpractices.bestpracticessecondarysurface.BestPracticesSecondarySurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl15 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl15, 1);
                            if ((fragment instanceof C70) && (c70 = (C70) fragment) != null) {
                                c70.A01 = interfaceC30151EAl15;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 1027) {
                        if (TWJ.A0G(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.messagepermissions.threadsettingsurface.MessagePermissionsSurface", "onAttachFragment");
                            InterfaceC30151EAl interfaceC30151EAl16 = twj.A0N;
                            C24750yX.A0G(interfaceC30151EAl16, 1);
                            if ((fragment instanceof C77) && (c77 = (C77) fragment) != null) {
                                c77.A03 = interfaceC30151EAl16;
                            }
                            C18P.A18(c1ye);
                        }
                    } else if (iA0A == 21 && TWJ.A06(twj)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.customthreads.threadsettings.secondarysurface.CustomizeChatSecondarySurface", "onAttachFragment");
                        CustomizeChatSecondarySurface customizeChatSecondarySurface = twj.A06;
                        if ((fragment instanceof InterfaceC36323HNy) && (interfaceC36323HNy = (InterfaceC36323HNy) fragment) != null) {
                            interfaceC36323HNy.Cvx(customizeChatSecondarySurface.A03);
                        }
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A18(c1ye);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(395696586);
        LinearLayout linearLayout = new LinearLayout(requireContext());
        linearLayout.setOrientation(1);
        AbstractC22355AkG.A15(linearLayout, -1);
        NE4 ne4 = (NE4) C273418w.A0D(this.A06);
        if (this.A04 == null) {
            str = "fbUserSession";
        } else {
            Context context = ne4.A00;
            if (context == null) {
                str = "context";
            } else {
                ne4.A03 = new LithoView(context);
                NE4.A01(ne4);
                LithoView lithoView = ne4.A03;
                if (lithoView != null) {
                    linearLayout.addView(lithoView);
                    FrameLayout frameLayout = new FrameLayout(requireContext());
                    frameLayout.setId(A0I);
                    AbstractC22355AkG.A15(frameLayout, -1);
                    linearLayout.addView(frameLayout);
                    C0DX.A08(958623927, iA02);
                    return linearLayout;
                }
                str = "view";
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x0384 A[Catch: Exception -> 0x0866, all -> 0x0868, TRY_LEAVE, TryCatch #4 {Exception -> 0x0866, blocks: (B:13:0x0058, B:19:0x0082, B:28:0x00ae, B:37:0x00ef, B:39:0x00f8, B:41:0x00fc, B:45:0x011c, B:396:0x0865, B:51:0x0135, B:60:0x0179, B:69:0x01a4, B:78:0x01ce, B:87:0x01f4, B:96:0x0228, B:105:0x0257, B:114:0x028a, B:129:0x02da, B:131:0x0310, B:132:0x0318, B:133:0x031e, B:142:0x0343, B:144:0x034d, B:146:0x0363, B:147:0x0381, B:148:0x0384, B:157:0x03b6, B:166:0x03da, B:202:0x045d, B:211:0x049a, B:220:0x04e0, B:229:0x0526, B:238:0x0553, B:247:0x058c, B:256:0x05b0, B:265:0x05db, B:274:0x0603, B:283:0x0624, B:287:0x0631, B:288:0x0633, B:286:0x062e, B:297:0x0660, B:306:0x068d, B:315:0x06b5, B:324:0x06e2, B:333:0x070f, B:342:0x0730, B:369:0x07a9, B:378:0x07d5, B:380:0x07df, B:382:0x07e5, B:395:0x0861, B:394:0x085c), top: B:417:0x0048, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0847  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0880 A[SYNTHETIC] */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        long j;
        int i;
        long j2;
        long j3;
        boolean zA0F;
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        Fragment ewi;
        Fragment c76;
        Fragment fragment;
        Fragment fragment2;
        String str;
        Fragment fragment3;
        Fragment fragment4;
        Fragment fragment5;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC165617oR.A11(view, ((MigColorScheme) AbstractC272018e.A07(requireContext(), 66203)).BHB());
        if (bundle == null) {
            SeM seM = this.A05;
            if (seM == null) {
                C24750yX.A0O("pluginInterface");
                throw C0RU.createAndThrow();
            }
            C0K4 c0k4 = this.A09;
            int iA0A = C18P.A0A(c0k4);
            TWJ twj = seM.A00.A00;
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AnonymousClass000.A00(226);
            c1ye.A05("messaging.threadsettings.secondarysurface.SecondarySurfaceInterfaceSpec", strA00);
            try {
                try {
                    try {
                        if (iA0A == 20) {
                            if (TWJ.A0E(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettings.proactivemetaairesponsesurface.ProactiveMetaAIResponseSurface", strA00);
                                ThreadKey threadKey = twj.A0E.A00;
                                C24750yX.A0G(threadKey, 0);
                                Bundle bundleA0G = C18N.A0G();
                                AbstractC22364AkP.A0o(bundleA0G, threadKey);
                                Fragment ltt = new LTT();
                                ltt.setArguments(bundleA0G);
                                j2 = c1ye.A00;
                                fragment5 = ltt;
                                fragment4 = ltt;
                                if (Systrace.A0F(j2)) {
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                    C0X0 childFragmentManager = getChildFragmentManager();
                                    C24750yX.A0C(childFragmentManager);
                                    C0A7 c0a7 = new C0A7(childFragmentManager);
                                    c0a7.A0O(fragment3, A0I);
                                    c0a7.A06();
                                    return;
                                }
                            }
                        } else if (iA0A == 1009) {
                            if (TWJ.A0N(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.notify.mutexapp.threadsettingssurface.ThreadSettingsSurface", strA00);
                                ThreadKey threadKey2 = twj.A0F;
                                C24750yX.A0G(threadKey2, 0);
                                Bundle bundleA0A = AbstractC22359AkK.A0A(threadKey2);
                                Fragment f4s = new F4S();
                                f4s.setArguments(bundleA0A);
                                j2 = c1ye.A00;
                                fragment4 = f4s;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = f4s;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1) {
                            if (TWJ.A0U(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.tincan.core.threadsettings.secondarysurface.selfkeys.SelfKeysSurface", strA00);
                                ThreadKey threadKey3 = twj.A0F;
                                C24750yX.A0G(threadKey3, 0);
                                String str2 = ((UserKey) AbstractC272018e.A05(66272)).f3830id;
                                Bundle bundleA0G2 = C18N.A0G();
                                bundleA0G2.putString("user_id", str2);
                                bundleA0G2.putParcelable("thread_key", threadKey3);
                                Fragment b64 = new B64();
                                b64.setArguments(bundleA0G2);
                                j2 = c1ye.A00;
                                fragment4 = b64;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = b64;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 2) {
                            if (TWJ.A0T(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.tincan.core.threadsettings.secondarysurface.otheruserkeys.OtherUserKeysSurface", strA00);
                                ThreadKey threadKey4 = twj.A0F;
                                UserKey userKey = twj.A0S;
                                C24750yX.A0G(threadKey4, 0);
                                if (userKey == null || (str = userKey.f3830id) == null) {
                                    throw AnonymousClass001.A0L("Required value was null.");
                                }
                                Bundle bundleA0G3 = C18N.A0G();
                                bundleA0G3.putString("user_id", str);
                                bundleA0G3.putParcelable("thread_key", threadKey4);
                                Fragment b642 = new B64();
                                b642.setArguments(bundleA0G3);
                                j2 = c1ye.A00;
                                fragment4 = b642;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = b642;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 3) {
                            if (TWJ.A0Y(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromthread.BlockUserThreadSettingsSurface", strA00);
                                ThreadKey threadKey5 = twj.A0F;
                                UserKey userKey2 = twj.A0S;
                                C24750yX.A0G(threadKey5, 0);
                                Fragment ewh = new EWH();
                                Bundle bundleA0G4 = C18N.A0G();
                                bundleA0G4.putString("from", "thread");
                                bundleA0G4.putParcelable("thread_key", threadKey5);
                                bundleA0G4.putParcelable(AbstractC93724aA.A00(195), userKey2);
                                ewh.setArguments(bundleA0G4);
                                j2 = c1ye.A00;
                                fragment4 = ewh;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = ewh;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1005) {
                            if (TWJ.A0W(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromincomingcall.IncomingCallBlockUserThreadSettingsSurface", strA00);
                                ThreadKey threadKey6 = twj.A0F;
                                C24750yX.A0G(threadKey6, 0);
                                int i2 = EWH.A08;
                                Fragment fragmentA01 = A01(threadKey6, EnumC32502FMu.A09, FNA.A0W);
                                j2 = c1ye.A00;
                                fragment4 = fragmentA01;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = fragmentA01;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1006) {
                            if (TWJ.A0X(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.frompostdeclinecall.PostDeclineCallBlockUserThreadSettingsSurface", strA00);
                                ThreadKey threadKey7 = twj.A0F;
                                C24750yX.A0G(threadKey7, 0);
                                int i3 = EWH.A08;
                                Fragment fragmentA012 = A01(threadKey7, EnumC32502FMu.A0D, FNA.A0X);
                                j2 = c1ye.A00;
                                fragment4 = fragmentA012;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = fragmentA012;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 4) {
                            if (TWJ.A0V(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockmember.BlockGroupMemberSurface", strA00);
                                Fragment fragmentA00 = AbstractC33421FpM.A00(twj.A0R.A00, FNA.A0c);
                                j2 = c1ye.A00;
                                fragment4 = fragmentA00;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = fragmentA00;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1002) {
                            if (TWJ.A0D(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettings.memberssurface.GroupMembersSurface", strA00);
                                GroupMembersSurface groupMembersSurface = twj.A0D;
                                ImmutableList immutableList = B6A.A0Z;
                                ThreadKey threadKey8 = groupMembersSurface.A05;
                                C24750yX.A0G(threadKey8, 0);
                                Fragment b6a = new B6A();
                                Bundle bundleA0G5 = C18N.A0G();
                                AbstractC22364AkP.A0o(bundleA0G5, threadKey8);
                                b6a.setArguments(bundleA0G5);
                                j2 = c1ye.A00;
                                fragment4 = b6a;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = b6a;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1012) {
                            if (TWJ.A0B(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettings.invitelinksurface.GroupInviteLinkSettingsSurface", strA00);
                                ThreadKey threadKey9 = twj.A0B.A00;
                                C24750yX.A0G(threadKey9, 0);
                                Bundle bundleA0A2 = AbstractC22359AkK.A0A(threadKey9);
                                Fragment ewg = new EWG();
                                ewg.setArguments(bundleA0A2);
                                j2 = c1ye.A00;
                                fragment4 = ewg;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = ewg;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A == 1014) {
                            if (TWJ.A07(twj)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.groups.core.threadsettings.channelinvitelinksurface.ChannelInviteLinkSettingsSurface", strA00);
                                ThreadKey threadKey10 = twj.A07.A00;
                                C24750yX.A0G(threadKey10, 0);
                                Bundle bundleA0G6 = C18N.A0G();
                                bundleA0G6.putParcelable("THREAD_KEY", threadKey10);
                                Fragment b65 = new B65();
                                b65.setArguments(bundleA0G6);
                                j2 = c1ye.A00;
                                fragment4 = b65;
                                if (Systrace.A0F(j2)) {
                                    fragment5 = b65;
                                    C0CT.A00(j2, 820237276);
                                    fragment4 = fragment5;
                                }
                                c1ye.A00();
                                fragment3 = fragment4;
                                if (fragment3 == null) {
                                }
                            }
                        } else if (iA0A != 5) {
                            try {
                                try {
                                    if (iA0A == 6) {
                                        if (TWJ.A0F(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.media.sharedcontent.threadsettingssurface.ThreadSharedContentSurface", strA00);
                                            ThreadKey threadKey11 = twj.A0F;
                                            C24750yX.A0G(threadKey11, 1);
                                            AbstractC272018e.A05(148018);
                                            Fragment fragmentA002 = AbstractC26510Cej.A00(threadKey11, false);
                                            j3 = c1ye.A00;
                                            fragment2 = fragmentA002;
                                            fragment = fragmentA002;
                                            if (Systrace.A0F(j3)) {
                                                C0CT.A00(j3, 820237276);
                                                fragment = fragment2;
                                            }
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1011) {
                                        if (TWJ.A0I(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.disappearingmessages.DisappearingMessagesSettingSurface", strA00);
                                            DisappearingMessagesSettingSurface disappearingMessagesSettingSurface = twj.A0H;
                                            C273418w.A0G(disappearingMessagesSettingSurface.A01);
                                            boolean zA1X = C18N.A1X(C1CO.A0B(disappearingMessagesSettingSurface.A00, 0), 36314927744361577L);
                                            ThreadKey threadKey12 = disappearingMessagesSettingSurface.A02;
                                            C24750yX.A0G(threadKey12, 0);
                                            Bundle bundleA0G7 = C18N.A0G();
                                            long j4 = threadKey12.A01;
                                            boolean zA11 = threadKey12.A11();
                                            bundleA0G7.putLong(AbstractC93724aA.A00(1404), j4);
                                            String strA002 = AbstractC93724aA.A00(157);
                                            if (zA1X) {
                                                bundleA0G7.putBoolean(strA002, zA11);
                                                c76 = new C72();
                                            } else {
                                                bundleA0G7.putBoolean(strA002, zA11);
                                                c76 = new C76();
                                            }
                                            c76.setArguments(bundleA0G7);
                                            Fragment fragment6 = c76;
                                            j2 = c1ye.A00;
                                            fragment4 = fragment6;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragment6;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1001) {
                                        if (TWJ.A0C(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.threadsettings.joinrequestssurface.JoinRequestsSurface", strA00);
                                            JoinRequestsSurface joinRequestsSurface = twj.A0C;
                                            ThreadKey threadKey13 = joinRequestsSurface.A02;
                                            if (threadKey13.A17()) {
                                                C273418w.A0G(joinRequestsSurface.A01);
                                                if (C18N.A1X(C1CO.A0B(joinRequestsSurface.A00, 0), 36320489723019699L)) {
                                                    C27797D4s c27797D4s = new C27797D4s();
                                                    c27797D4s.A02(CommunityMemberListSource.A0L);
                                                    c27797D4s.A02(new RequestToJoinChatInfo(RequestToJoinVersion.A04));
                                                    ewi = C27775D3n.A00(EnumC28011By.A0E, threadKey13, c27797D4s.A01(), false);
                                                } else {
                                                    Bundle bundleA0G8 = C18N.A0G();
                                                    bundleA0G8.putParcelable(AbstractC22351AkC.A00(51), threadKey13);
                                                    ewi = new EWI();
                                                    ewi.setArguments(bundleA0G8);
                                                }
                                                Fragment fragment7 = ewi;
                                                j2 = c1ye.A00;
                                                fragment4 = fragment7;
                                                if (Systrace.A0F(j2)) {
                                                    fragment5 = fragment7;
                                                    C0CT.A00(j2, 820237276);
                                                    fragment4 = fragment5;
                                                }
                                                c1ye.A00();
                                                fragment3 = fragment4;
                                                if (fragment3 == null) {
                                                }
                                            }
                                        }
                                    } else if (iA0A == 1015) {
                                        if (TWJ.A09(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.threadsettings.communitymessagingeventssurface.EventsSurface", strA00);
                                            Fragment fragmentA003 = D08.A00(twj.A09.A00);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA003;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA003;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1016) {
                                        if (TWJ.A08(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.threadsettings.channelmemberssurface.ChannelMembersSurface", strA00);
                                            ThreadKey threadKey14 = twj.A08.A00;
                                            EnumC28011By enumC28011By = EnumC28011By.A0E;
                                            ParcelableSecondaryData parcelableSecondaryData = ParcelableSecondaryData.A01;
                                            C24750yX.A0D(parcelableSecondaryData);
                                            Fragment fragmentA004 = C27775D3n.A00(enumC28011By, threadKey14, parcelableSecondaryData, false);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA004;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA004;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1017) {
                                        if (twj.A0U == null) {
                                            atomicIntegerA15.getAndIncrement();
                                            C1YE c1ye2 = twj.A0I;
                                            String strA003 = AbstractC44809L6o.A00(368);
                                            c1ye2.A02("messaging.business.notificationmessages.threadsettingrow.topicssurface.EditTopicSurface");
                                            try {
                                                try {
                                                    C4H2 c4h2 = twj.A03;
                                                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA003)) == null) {
                                                        int i4 = C1Y5.A00;
                                                        zA00 = (AbstractC47570Mka.A00 != i4 || (bool = AbstractC47570Mka.A01) == null) ? AbstractC47570Mka.A00(c1ye2, atomicIntegerA15, i4) : bool.booleanValue();
                                                    } else {
                                                        zA00 = boolBZU.booleanValue();
                                                    }
                                                    twj.A0U = zA00 ? C1Y5.A02 : C1Y5.A03;
                                                    C18P.A17(c1ye2);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye2.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = -1763805368;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e) {
                                                twj.A0U = C1Y5.A03;
                                                throw e;
                                            }
                                        }
                                        if (twj.A0U != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.business.notificationmessages.threadsettingrow.topicssurface.EditTopicSurface", strA00);
                                            ThreadKey threadKey15 = twj.A0F;
                                            C24750yX.A0G(threadKey15, 0);
                                            int iA00 = FiM.A00(C0RG.A0Y);
                                            Bundle bundleA0G9 = C18N.A0G();
                                            bundleA0G9.putParcelable("THREAD_KEY", threadKey15);
                                            bundleA0G9.putInt("ENTRY_POINT", iA00);
                                            Fragment f4q = new F4Q();
                                            f4q.setArguments(bundleA0G9);
                                            j2 = c1ye.A00;
                                            fragment4 = f4q;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = f4q;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 10) {
                                        if (TWJ.A0O(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.blockandbanuser.blockandbanuserthreadsettingssurface.BlockAndBanUserThreadSettingsSurfaceImplementation", strA00);
                                            ThreadKey threadKey16 = twj.A0J.A00;
                                            C24750yX.A0G(threadKey16, 0);
                                            Fragment blockMemberFragment = new BlockMemberFragment();
                                            Bundle bundleA0G10 = C18N.A0G();
                                            bundleA0G10.putParcelable("group_thread_key", threadKey16);
                                            blockMemberFragment.setArguments(bundleA0G10);
                                            bundleA0G10.putString("select_user_action", "BAN_AND_BLOCK");
                                            bundleA0G10.putParcelable(ECE.A00(139), EnumC0183xc6a3c454.A03);
                                            j2 = c1ye.A00;
                                            fragment4 = blockMemberFragment;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = blockMemberFragment;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 12) {
                                        if (TWJ.A0P(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.blockandbanuser.channelthreadsettingssurface.BlockAndBanUserChannelThreadSettingsSurfaceImplementation", strA00);
                                            ThreadKey threadKey17 = twj.A0K.A00;
                                            C24750yX.A0G(threadKey17, 0);
                                            Fragment blockMemberFragment2 = new BlockMemberFragment();
                                            Bundle bundleA0G11 = C18N.A0G();
                                            bundleA0G11.putParcelable("group_thread_key", threadKey17);
                                            blockMemberFragment2.setArguments(bundleA0G11);
                                            bundleA0G11.putString("select_user_action", "BAN_AND_BLOCK");
                                            bundleA0G11.putParcelable(ECE.A00(139), EnumC0183xc6a3c454.A02);
                                            j2 = c1ye.A00;
                                            fragment4 = blockMemberFragment2;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = blockMemberFragment2;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1018) {
                                        if (TWJ.A0J(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.groupmemberaddmode.GroupAddModeThreadSettingsSurface", strA00);
                                            ThreadKey threadKey18 = twj.A0F;
                                            C24750yX.A0G(threadKey18, 0);
                                            Bundle bundleA0A3 = AbstractC22359AkK.A0A(threadKey18);
                                            Fragment f4r = new F4R();
                                            f4r.setArguments(bundleA0A3);
                                            j2 = c1ye.A00;
                                            fragment4 = f4r;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = f4r;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 11) {
                                        if (TWJ.A0S(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.threaddetails.memberssurface.DiscoverableChatsMemberSurface", strA00);
                                            ThreadKey threadKey19 = twj.A0M.A00;
                                            C24750yX.A0G(threadKey19, 0);
                                            Bundle bundleA00 = AbstractC071909t.A00(C18N.A17("thread_key", threadKey19));
                                            Fragment b63 = new B63();
                                            b63.setArguments(bundleA00);
                                            j2 = c1ye.A00;
                                            fragment4 = b63;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = b63;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1019) {
                                        if (TWJ.A0A(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.groups.core.threadsettings.discoverablepublicchatseventssurface.DiscoverablePublicChatsEventsSurfaceImplementation", strA00);
                                            Fragment fragmentA013 = D08.A01(twj.A0A.A00);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA013;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA013;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1020) {
                                        if (TWJ.A0R(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.threaddetails.channelmemberssurface.SocialChannelMembersSurface", strA00);
                                            ThreadKey threadKey20 = twj.A0L.A00;
                                            EnumC28011By enumC28011By2 = EnumC28011By.A0M;
                                            ParcelableSecondaryData parcelableSecondaryData2 = ParcelableSecondaryData.A01;
                                            C24750yX.A0D(parcelableSecondaryData2);
                                            Fragment fragmentA005 = C27775D3n.A00(enumC28011By2, threadKey20, parcelableSecondaryData2, false);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA005;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA005;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1022) {
                                        if (TWJ.A05(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromthreadview.SubThreadListSettingsSurfaceFromThreadView", strA00);
                                            Fragment fragmentA006 = B69.A0R.A00(twj.A05.A00, C0RG.A00);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA006;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA006;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1030) {
                                        if (TWJ.A02(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.threadsettings.voice.settings.ThreadSettingsAiBotVoiceSettingsSecondarySurface", strA00);
                                            Fragment c73 = new C73();
                                            j2 = c1ye.A00;
                                            fragment4 = c73;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = c73;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1024) {
                                        if (TWJ.A03(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.threadsettings.voice.voiceselection.ThreadSettingsAiBotVoiceSelectionSecondarySurface", strA00);
                                            ThreadKey threadKey21 = twj.A0F;
                                            boolean z = twj.A0W;
                                            C24750yX.A0G(threadKey21, 0);
                                            C2ON c2on = z ? C2ON.A0j : C2ON.A0k;
                                            Fragment c74 = new C74();
                                            Bundle bundleA0A4 = AbstractC22359AkK.A0A(threadKey21);
                                            bundleA0A4.putSerializable("entry_point", c2on);
                                            c74.setArguments(bundleA0A4);
                                            j2 = c1ye.A00;
                                            fragment4 = c74;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = c74;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1029) {
                                        if (TWJ.A01(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.threadsettings.customization.modes.ThreadSettingsCustomizeMetaAiModesSecondarySurface", strA00);
                                            ThreadKey threadKey22 = twj.A0F;
                                            C24750yX.A0G(threadKey22, 0);
                                            Fragment c71 = new C71();
                                            c71.setArguments(AbstractC22359AkK.A0A(threadKey22));
                                            j2 = c1ye.A00;
                                            fragment4 = c71;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = c71;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 14) {
                                        if (TWJ.A04(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromsettingsitem.SubThreadListSettingsSurfaceFromSettingsItem", strA00);
                                            Fragment fragmentA007 = B69.A0R.A00(twj.A04.A00, C0RG.A01);
                                            j2 = c1ye.A00;
                                            fragment4 = fragmentA007;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = fragmentA007;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1025) {
                                        if (TWJ.A0M(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.viewpinnedmessages.secondarysurface.PinnedMessagesSettingsSurface", strA00);
                                            ThreadKey threadKey23 = twj.A0F;
                                            C24750yX.A0G(threadKey23, 0);
                                            Bundle bundleA0A5 = AbstractC22359AkK.A0A(threadKey23);
                                            Fragment b6d = new B6D();
                                            b6d.setArguments(bundleA0A5);
                                            j2 = c1ye.A00;
                                            fragment4 = b6d;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = b6d;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 13) {
                                        if (TWJ.A0L(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.keyverification.KeyVerificationThreadSettingsSurface", strA00);
                                            ThreadKey threadKey24 = twj.A0F;
                                            C24750yX.A0G(threadKey24, 0);
                                            Fragment b67 = new B67();
                                            b67.setArguments(AbstractC22359AkK.A0A(threadKey24));
                                            j2 = c1ye.A00;
                                            fragment4 = b67;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = b67;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 15) {
                                        if (TWJ.A00(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.threadsettings.connectedapps.secondarysurface.ThreadSettingsManageAiConnectedAppsSecondarySurface", strA00);
                                            Fragment c25727C6z = new C25727C6z();
                                            j2 = c1ye.A00;
                                            fragment4 = c25727C6z;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = c25727C6z;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 16) {
                                        if (TWJ.A0H(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.msys.advancedcrypto.comparekeys.CompareKeysSettingsSurface", strA00);
                                            ThreadKey threadKey25 = twj.A0F;
                                            C24750yX.A0G(threadKey25, 0);
                                            Fragment b62 = new B62();
                                            b62.setArguments(AbstractC22359AkK.A0A(threadKey25));
                                            j2 = c1ye.A00;
                                            fragment4 = b62;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = b62;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1028) {
                                        if (TWJ.A0Q(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.publicchats.threaddetails.bestpractices.bestpracticessecondarysurface.BestPracticesSecondarySurface", strA00);
                                            InterfaceC30126E9m interfaceC30126E9m = twj.A0O;
                                            ThreadKey threadKey26 = twj.A0F;
                                            boolean z2 = twj.A0W;
                                            C18O.A1K(interfaceC30126E9m, 0, threadKey26);
                                            C70 c70 = new C70();
                                            c70.A02 = interfaceC30126E9m;
                                            c70.A00 = threadKey26;
                                            c70.A03 = z2;
                                            if (zA0F) {
                                                fragment2 = c70;
                                                C0CT.A00(j3, 820237276);
                                                fragment = fragment2;
                                            }
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 1027) {
                                        if (TWJ.A0G(twj)) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.messagepermissions.threadsettingsurface.MessagePermissionsSurface", strA00);
                                            ThreadKey threadKey27 = twj.A0F;
                                            C24750yX.A0G(threadKey27, 0);
                                            Bundle bundleA0A6 = AbstractC22359AkK.A0A(threadKey27);
                                            Fragment c77 = new C77();
                                            c77.setArguments(bundleA0A6);
                                            j2 = c1ye.A00;
                                            fragment4 = c77;
                                            if (Systrace.A0F(j2)) {
                                                fragment5 = c77;
                                                C0CT.A00(j2, 820237276);
                                                fragment4 = fragment5;
                                            }
                                            c1ye.A00();
                                            fragment3 = fragment4;
                                            if (fragment3 == null) {
                                            }
                                        }
                                    } else if (iA0A == 21 && TWJ.A06(twj)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.customthreads.threadsettings.secondarysurface.CustomizeChatSecondarySurface", strA00);
                                        CustomizeChatSecondarySurface customizeChatSecondarySurface = twj.A06;
                                        ThreadKey threadKey28 = customizeChatSecondarySurface.A01;
                                        ThreadSummary threadSummary = customizeChatSecondarySurface.A02;
                                        if (threadSummary == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        String str3 = customizeChatSecondarySurface.A05;
                                        Capabilities capabilities = customizeChatSecondarySurface.A04;
                                        if (capabilities == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        long j5 = customizeChatSecondarySurface.A00;
                                        C24750yX.A0G(threadKey28, 0);
                                        Fragment b66 = new B66();
                                        Bundle bundleA0G12 = C18N.A0G();
                                        AbstractC22364AkP.A0o(bundleA0G12, threadKey28);
                                        bundleA0G12.putParcelable(C18M.A00(36), new OpaqueParcelable(threadSummary));
                                        bundleA0G12.putString(AbstractC22351AkC.A00(30), str3);
                                        bundleA0G12.putParcelable(ECE.A00(90), new OpaqueParcelable(capabilities));
                                        bundleA0G12.putLong(AbstractC22351AkC.A00(142), j5);
                                        b66.setArguments(bundleA0G12);
                                        j2 = c1ye.A00;
                                        fragment4 = b66;
                                        if (Systrace.A0F(j2)) {
                                            fragment5 = b66;
                                            C0CT.A00(j2, 820237276);
                                            fragment4 = fragment5;
                                        }
                                        c1ye.A00();
                                        fragment3 = fragment4;
                                        if (fragment3 == null) {
                                        }
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    i = 820237276;
                                    C0CT.A00(j, i);
                                    throw th;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } else if (TWJ.A0K(twj)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.msys.advancedcrypto.groupusers.GroupUsersThreadSettingsSurface", strA00);
                            ThreadKey threadKey29 = twj.A0F;
                            C24750yX.A0G(threadKey29, 0);
                            Fragment b61 = new B61();
                            b61.setArguments(AbstractC22359AkK.A0A(threadKey29));
                            j2 = c1ye.A00;
                            fragment4 = b61;
                            if (Systrace.A0F(j2)) {
                                fragment5 = b61;
                                C0CT.A00(j2, 820237276);
                                fragment4 = fragment5;
                            }
                            c1ye.A00();
                            fragment3 = fragment4;
                            if (fragment3 == null) {
                            }
                        }
                        throw AbstractC10760Rg.A05("Unable to load fragment for key ", ". Is the plugin enabled?", C18P.A0A(c0k4));
                    } catch (Exception e3) {
                        throw e3;
                    }
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    i = 820237276;
                    C0CT.A00(j, i);
                    throw th;
                }
            } finally {
                c1ye.A00();
            }
        }
    }
}
