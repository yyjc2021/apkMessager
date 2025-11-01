package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.surfacefromsettingsitem.SubThreadListSettingsSurfaceFromSettingsItem;
import com.facebook.messaging.communitymessaging.threadedreplies.plugins.threadsettings.surfacefromthreadview.SubThreadListSettingsSurfaceFromThreadView;
import com.facebook.messaging.customthreads.plugins.threadsettings.secondarysurface.CustomizeChatSecondarySurface;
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
import com.facebook.messaging.wellbeing.selfremediation.plugins.block.threadsettingssurface.blockmember.BlockGroupMemberSurface;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TWJ {
    public long A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public SubThreadListSettingsSurfaceFromSettingsItem A04;
    public SubThreadListSettingsSurfaceFromThreadView A05;
    public CustomizeChatSecondarySurface A06;
    public ChannelInviteLinkSettingsSurface A07;
    public ChannelMembersSurface A08;
    public EventsSurface A09;
    public DiscoverablePublicChatsEventsSurfaceImplementation A0A;
    public GroupInviteLinkSettingsSurface A0B;
    public JoinRequestsSurface A0C;
    public GroupMembersSurface A0D;
    public ProactiveMetaAIResponseSurface A0E;
    public ThreadKey A0F;
    public ThreadSummary A0G;
    public DisappearingMessagesSettingSurface A0H;
    public C1YE A0I;
    public BlockAndBanUserThreadSettingsSurfaceImplementation A0J;
    public BlockAndBanUserChannelThreadSettingsSurfaceImplementation A0K;
    public SocialChannelMembersSurface A0L;
    public DiscoverableChatsMemberSurface A0M;
    public InterfaceC30151EAl A0N;
    public InterfaceC30126E9m A0O;
    public HPU A0P;
    public InterfaceC30127E9n A0Q;
    public BlockGroupMemberSurface A0R;
    public UserKey A0S;
    public Capabilities A0T;
    public Object A0U;
    public String A0V;
    public boolean A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public Object A0i;
    public Object A0j;
    public Object A0k;
    public Object A0l;
    public Object A0m;
    public Object A0n;
    public Object A0o;
    public Object A0p;
    public Object A0q;
    public Object A0r;
    public Object A0s;
    public Object A0t;
    public Object A0u;
    public Object A0v;
    public Object A0w;
    public Object A0x;
    public Object A0y;
    public Object A0z;
    public Object A10;
    public Object A11;
    public Object A12;
    public Object A13;
    public Object A14;
    public Object A15;

    public static boolean A00(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.connectedapps.secondarysurface.ThreadSettingsManageAiConnectedAppsSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0X = (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0X != C1Y5.A03;
    }

    public static boolean A01(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.customization.modes.ThreadSettingsCustomizeMetaAiModesSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0Y = (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0Y != C1Y5.A03;
    }

    public static boolean A02(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.voice.settings.ThreadSettingsAiBotVoiceSettingsSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0Z = (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0Z != C1Y5.A03;
    }

    public static boolean A03(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.aibot.core.threadsettings.voice.voiceselection.ThreadSettingsAiBotVoiceSelectionSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0a = (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch")) == null) ? ECJ.A1W(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0a != C1Y5.A03;
    }

    public static boolean A04(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (twj.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(49);
            c1ye.A02("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromsettingsitem.SubThreadListSettingsSurfaceFromSettingsItem");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33578Frw.A00 != i || (bool = AbstractC33578Frw.A01) == null) ? AbstractC33578Frw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        ThreadKey threadKey = twj.A0F;
                        C24750yX.A0H(interfaceC30151EAl, 1, threadKey);
                        SubThreadListSettingsSurfaceFromSettingsItem subThreadListSettingsSurfaceFromSettingsItem = new SubThreadListSettingsSurfaceFromSettingsItem();
                        subThreadListSettingsSurfaceFromSettingsItem.A01 = interfaceC30151EAl;
                        subThreadListSettingsSurfaceFromSettingsItem.A00 = threadKey;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A04 = subThreadListSettingsSurfaceFromSettingsItem;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0b = obj;
                } catch (Exception e) {
                    twj.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0b != C1Y5.A03;
    }

    public static boolean A05(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (twj.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(49);
            c1ye.A02("messaging.communitymessaging.threadedreplies.threadsettings.surfacefromthreadview.SubThreadListSettingsSurfaceFromThreadView");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33578Frw.A00 != i || (bool = AbstractC33578Frw.A01) == null) ? AbstractC33578Frw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        ThreadKey threadKey = twj.A0F;
                        C24750yX.A0H(interfaceC30151EAl, 1, threadKey);
                        SubThreadListSettingsSurfaceFromThreadView subThreadListSettingsSurfaceFromThreadView = new SubThreadListSettingsSurfaceFromThreadView();
                        subThreadListSettingsSurfaceFromThreadView.A01 = interfaceC30151EAl;
                        subThreadListSettingsSurfaceFromThreadView.A00 = threadKey;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A05 = subThreadListSettingsSurfaceFromThreadView;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0c = obj;
                } catch (Exception e) {
                    twj.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0c != C1Y5.A03;
    }

    public static boolean A06(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (twj.A0d == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(166);
            c1ye.A02("messaging.customthreads.threadsettings.secondarysurface.CustomizeChatSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33581Frz.A00 != i || (bool = AbstractC33581Frz.A01) == null) ? AbstractC33581Frz.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        ThreadSummary threadSummary = twj.A0G;
                        String str = twj.A0V;
                        Capabilities capabilities = twj.A0T;
                        long j = twj.A00;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        CustomizeChatSecondarySurface customizeChatSecondarySurface = new CustomizeChatSecondarySurface();
                        customizeChatSecondarySurface.A01 = threadKey;
                        customizeChatSecondarySurface.A03 = interfaceC30151EAl;
                        customizeChatSecondarySurface.A02 = threadSummary;
                        customizeChatSecondarySurface.A05 = str;
                        customizeChatSecondarySurface.A04 = capabilities;
                        customizeChatSecondarySurface.A00 = j;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A06 = customizeChatSecondarySurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0d = obj;
                } catch (Exception e) {
                    twj.A0d = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0d != C1Y5.A03;
    }

    public static boolean A07(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0e == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.channelinvitelinksurface.ChannelInviteLinkSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        ChannelInviteLinkSettingsSurface channelInviteLinkSettingsSurface = new ChannelInviteLinkSettingsSurface();
                        channelInviteLinkSettingsSurface.A00 = threadKey;
                        channelInviteLinkSettingsSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A07 = channelInviteLinkSettingsSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0e = obj;
                } catch (Exception e) {
                    twj.A0e = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0e != C1Y5.A03;
    }

    public static boolean A08(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0f == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.channelmemberssurface.ChannelMembersSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        ChannelMembersSurface channelMembersSurface = new ChannelMembersSurface();
                        channelMembersSurface.A00 = threadKey;
                        channelMembersSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A08 = channelMembersSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0f = obj;
                } catch (Exception e) {
                    twj.A0f = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0f != C1Y5.A03;
    }

    public static boolean A09(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0g == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.communitymessagingeventssurface.EventsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        EventsSurface eventsSurface = new EventsSurface();
                        eventsSurface.A00 = threadKey;
                        eventsSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A09 = eventsSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0g = obj;
                } catch (Exception e) {
                    twj.A0g = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0g != C1Y5.A03;
    }

    public static boolean A0A(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0h == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.discoverablepublicchatseventssurface.DiscoverablePublicChatsEventsSurfaceImplementation");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        DiscoverablePublicChatsEventsSurfaceImplementation discoverablePublicChatsEventsSurfaceImplementation = new DiscoverablePublicChatsEventsSurfaceImplementation();
                        discoverablePublicChatsEventsSurfaceImplementation.A00 = threadKey;
                        discoverablePublicChatsEventsSurfaceImplementation.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0A = discoverablePublicChatsEventsSurfaceImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0h = obj;
                } catch (Exception e) {
                    twj.A0h = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0h != C1Y5.A03;
    }

    public static boolean A0B(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0i == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.invitelinksurface.GroupInviteLinkSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        GroupInviteLinkSettingsSurface groupInviteLinkSettingsSurface = new GroupInviteLinkSettingsSurface();
                        groupInviteLinkSettingsSurface.A00 = threadKey;
                        groupInviteLinkSettingsSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0B = groupInviteLinkSettingsSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0i = obj;
                } catch (Exception e) {
                    twj.A0i = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0i != C1Y5.A03;
    }

    public static boolean A0C(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0j == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.joinrequestssurface.JoinRequestsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        HPU hpu = twj.A0P;
                        FbUserSession fbUserSession = twj.A02;
                        C18Q.A0J(1, threadKey, interfaceC30151EAl, hpu, fbUserSession);
                        JoinRequestsSurface joinRequestsSurface = new JoinRequestsSurface();
                        joinRequestsSurface.A02 = threadKey;
                        joinRequestsSurface.A03 = interfaceC30151EAl;
                        joinRequestsSurface.A04 = hpu;
                        joinRequestsSurface.A00 = fbUserSession;
                        joinRequestsSurface.A01 = C273518x.A00(83061);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0C = joinRequestsSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0j = obj;
                } catch (Exception e) {
                    twj.A0j = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0j != C1Y5.A03;
    }

    public static boolean A0D(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0k == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.memberssurface.GroupMembersSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = twj.A01;
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        InterfaceC30127E9n interfaceC30127E9n = twj.A0Q;
                        HPU hpu = twj.A0P;
                        FbUserSession fbUserSession = twj.A02;
                        C18Q.A0J(1, context, threadKey, interfaceC30151EAl, interfaceC30127E9n);
                        C24750yX.A0G(hpu, 5);
                        C24750yX.A0G(fbUserSession, 6);
                        GroupMembersSurface groupMembersSurface = new GroupMembersSurface();
                        groupMembersSurface.A00 = context;
                        groupMembersSurface.A05 = threadKey;
                        groupMembersSurface.A06 = interfaceC30151EAl;
                        groupMembersSurface.A08 = interfaceC30127E9n;
                        groupMembersSurface.A07 = hpu;
                        groupMembersSurface.A01 = fbUserSession;
                        groupMembersSurface.A03 = C273318u.A00(101073);
                        groupMembersSurface.A04 = C273518x.A00(65894);
                        groupMembersSurface.A02 = C273318u.A01(context, 99573);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0D = groupMembersSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0k = obj;
                } catch (Exception e) {
                    twj.A0k = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0k != C1Y5.A03;
    }

    public static boolean A0E(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0l == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.groups.core.threadsettings.proactivemetaairesponsesurface.ProactiveMetaAIResponseSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        ProactiveMetaAIResponseSurface proactiveMetaAIResponseSurface = new ProactiveMetaAIResponseSurface();
                        proactiveMetaAIResponseSurface.A00 = threadKey;
                        proactiveMetaAIResponseSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0E = proactiveMetaAIResponseSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0l = obj;
                } catch (Exception e) {
                    twj.A0l = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0l != C1Y5.A03;
    }

    public static boolean A0F(TWJ twj) {
        boolean zBooleanValue;
        Boolean bool;
        Boolean boolBZU;
        if (twj.A0m == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.media.sharedcontent.threadsettingssurface.ThreadSharedContentSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.media.plugins.sharedcontent.MediaSharedcontentKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        int i2 = AbstractC57077SdU.A00;
                        if (i2 != i || (bool = AbstractC57077SdU.A01) == null) {
                            if (AbstractC57077SdU.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.media.sharedcontent.MediaSharedcontentKillSwitch");
                                try {
                                    try {
                                        AbstractC57077SdU.A01 = true;
                                        AbstractC57077SdU.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC57077SdU.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    twj.A0m = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e2) {
                    twj.A0m = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0m != C1Y5.A03;
    }

    public static boolean A0G(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (twj.A0n == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(170);
            c1ye.A02("messaging.messagepermissions.threadsettingsurface.MessagePermissionsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC33590Fs8.A00 != i || (bool = AbstractC33590Fs8.A01) == null) ? AbstractC33590Fs8.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    twj.A0n = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0n = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0n != C1Y5.A03;
    }

    public static boolean A0H(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0o == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.comparekeys.CompareKeysSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0o = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0o = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0o != C1Y5.A03;
    }

    public static boolean A0I(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0p == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.disappearingmessages.DisappearingMessagesSettingSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        FbUserSession fbUserSession = twj.A02;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        AbstractC93764aE.A0j(1, threadKey, fbUserSession, interfaceC30151EAl);
                        DisappearingMessagesSettingSurface disappearingMessagesSettingSurface = new DisappearingMessagesSettingSurface();
                        disappearingMessagesSettingSurface.A02 = threadKey;
                        disappearingMessagesSettingSurface.A00 = fbUserSession;
                        disappearingMessagesSettingSurface.A03 = interfaceC30151EAl;
                        disappearingMessagesSettingSurface.A01 = C273318u.A00(67734);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0H = disappearingMessagesSettingSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0p = obj;
                } catch (Exception e) {
                    twj.A0p = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0p != C1Y5.A03;
    }

    public static boolean A0J(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.groupmemberaddmode.GroupAddModeThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0q = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0q != C1Y5.A03;
    }

    public static boolean A0K(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0r == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.groupusers.GroupUsersThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0r = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0r = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0r != C1Y5.A03;
    }

    public static boolean A0L(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0s == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.keyverification.KeyVerificationThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0s = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0s = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0s != C1Y5.A03;
    }

    public static boolean A0M(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0t == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC93724aA.A00(6);
            c1ye.A02("messaging.msys.advancedcrypto.viewpinnedmessages.secondarysurface.PinnedMessagesSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0t = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1G(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0t = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0t != C1Y5.A03;
    }

    public static boolean A0N(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0u == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.notify.mutexapp.threadsettingssurface.ThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0u = (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.notify.plugins.mutexapp.NotifyMutexappKillSwitch")) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0u = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0u != C1Y5.A03;
    }

    public static boolean A0O(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (twj.A0v == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.publicchats.blockandbanuser.blockandbanuserthreadsettingssurface.BlockAndBanUserThreadSettingsSurfaceImplementation");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.blockandbanuser.PublicchatsBlockandbanuserKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58310T8x.A00 != i || (bool = AbstractC58310T8x.A01) == null) ? AbstractC58310T8x.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = twj.A0F;
                        HPU hpu = twj.A0P;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        AbstractC93764aE.A0j(1, threadKey, hpu, interfaceC30151EAl);
                        BlockAndBanUserThreadSettingsSurfaceImplementation blockAndBanUserThreadSettingsSurfaceImplementation = new BlockAndBanUserThreadSettingsSurfaceImplementation();
                        blockAndBanUserThreadSettingsSurfaceImplementation.A00 = threadKey;
                        blockAndBanUserThreadSettingsSurfaceImplementation.A02 = hpu;
                        blockAndBanUserThreadSettingsSurfaceImplementation.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0J = blockAndBanUserThreadSettingsSurfaceImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0v = obj;
                } catch (Exception e) {
                    twj.A0v = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0v != C1Y5.A03;
    }

    public static boolean A0P(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (twj.A0w == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            c1ye.A02("messaging.publicchats.blockandbanuser.channelthreadsettingssurface.BlockAndBanUserChannelThreadSettingsSurfaceImplementation");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.publicchats.plugins.blockandbanuser.PublicchatsBlockandbanuserKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58310T8x.A00 != i || (bool = AbstractC58310T8x.A01) == null) ? AbstractC58310T8x.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        ThreadKey threadKey = twj.A0F;
                        HPU hpu = twj.A0P;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        AbstractC93764aE.A0j(1, threadKey, hpu, interfaceC30151EAl);
                        BlockAndBanUserChannelThreadSettingsSurfaceImplementation blockAndBanUserChannelThreadSettingsSurfaceImplementation = new BlockAndBanUserChannelThreadSettingsSurfaceImplementation();
                        blockAndBanUserChannelThreadSettingsSurfaceImplementation.A00 = threadKey;
                        blockAndBanUserChannelThreadSettingsSurfaceImplementation.A02 = hpu;
                        blockAndBanUserChannelThreadSettingsSurfaceImplementation.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0K = blockAndBanUserChannelThreadSettingsSurfaceImplementation;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0w = obj;
                } catch (Exception e) {
                    twj.A0w = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0w != C1Y5.A03;
    }

    public static boolean A0Q(TWJ twj) {
        Boolean boolBZU;
        if (twj.A0x == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.bestpractices.bestpracticessecondarysurface.BestPracticesSecondarySurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A0x = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A0x = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0x != C1Y5.A03;
    }

    public static boolean A0R(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.channelmemberssurface.SocialChannelMembersSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        SocialChannelMembersSurface socialChannelMembersSurface = new SocialChannelMembersSurface();
                        socialChannelMembersSurface.A00 = threadKey;
                        socialChannelMembersSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0L = socialChannelMembersSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0y = obj;
                } catch (Exception e) {
                    twj.A0y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0y != C1Y5.A03;
    }

    public static boolean A0S(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A0z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(3);
            c1ye.A02("messaging.publicchats.threaddetails.memberssurface.DiscoverableChatsMemberSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC33604FsM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        C24750yX.A0H(threadKey, 1, interfaceC30151EAl);
                        DiscoverableChatsMemberSurface discoverableChatsMemberSurface = new DiscoverableChatsMemberSurface();
                        discoverableChatsMemberSurface.A00 = threadKey;
                        discoverableChatsMemberSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0M = discoverableChatsMemberSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A0z = obj;
                } catch (Exception e) {
                    twj.A0z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A0z != C1Y5.A03;
    }

    public static boolean A0T(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (twj.A10 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(93);
            c1ye.A02("messaging.tincan.core.threadsettings.secondarysurface.otheruserkeys.OtherUserKeysSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T92.A00 != i || (bool = T92.A01) == null) ? T92.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    twj.A10 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A10 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A10 != C1Y5.A03;
    }

    public static boolean A0U(TWJ twj) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (twj.A11 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(93);
            c1ye.A02("messaging.tincan.core.threadsettings.secondarysurface.selfkeys.SelfKeysSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T92.A00 != i || (bool = T92.A01) == null) ? T92.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    twj.A11 = zA00 ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A11 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A11 != C1Y5.A03;
    }

    public static boolean A0V(TWJ twj) {
        Object obj;
        Boolean boolBZU;
        if (twj.A12 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(21);
            c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockmember.BlockGroupMemberSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        ThreadKey threadKey = twj.A0F;
                        HPU hpu = twj.A0P;
                        InterfaceC30151EAl interfaceC30151EAl = twj.A0N;
                        AbstractC93764aE.A0j(1, threadKey, hpu, interfaceC30151EAl);
                        BlockGroupMemberSurface blockGroupMemberSurface = new BlockGroupMemberSurface();
                        blockGroupMemberSurface.A00 = threadKey;
                        blockGroupMemberSurface.A02 = hpu;
                        blockGroupMemberSurface.A01 = interfaceC30151EAl;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        twj.A0R = blockGroupMemberSurface;
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    twj.A12 = obj;
                } catch (Exception e) {
                    twj.A12 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A12 != C1Y5.A03;
    }

    public static boolean A0W(TWJ twj) {
        Boolean boolBZU;
        if (twj.A13 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(21);
            c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromincomingcall.IncomingCallBlockUserThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A13 = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A13 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A13 != C1Y5.A03;
    }

    public static boolean A0X(TWJ twj) {
        Boolean boolBZU;
        if (twj.A14 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(21);
            c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.frompostdeclinecall.PostDeclineCallBlockUserThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A14 = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A14 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A14 != C1Y5.A03;
    }

    public static boolean A0Y(TWJ twj) {
        Boolean boolBZU;
        if (twj.A15 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = twj.A0I;
            String strA00 = AbstractC165597oP.A00(21);
            c1ye.A02("messaging.wellbeing.selfremediation.block.threadsettingssurface.blockuser.fromthread.BlockUserThreadSettingsSurface");
            try {
                try {
                    C4H2 c4h2 = twj.A03;
                    twj.A15 = (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? GHM.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue() ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    twj.A15 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return twj.A15 != C1Y5.A03;
    }
}
