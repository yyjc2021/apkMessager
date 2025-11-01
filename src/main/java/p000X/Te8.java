package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.plugins.channelinvite.channelinvitebutton.ChannelInviteButtonImplementation;
import com.facebook.messaging.customthreads.plugins.core.customize.threadsettingsactionbutton.ThreadSettingsCustomizeChatActionButton;
import com.facebook.messaging.customthreads.plugins.core.nicknames.threadsettingsactionbutton.ThreadSettingsNicknamesActionButton;
import com.facebook.messaging.groups.plugins.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction;
import com.facebook.messaging.integrity.frx.plugins.reportinthreadsettings.actionbutton.ReportActionButton;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.notify.plugins.mutexapp.threadsettingsaction.MuteUnmuteAction;
import com.facebook.messaging.rtc.plugins.threadsettings.calloptions.RtcCallOptionsActionButton;
import com.facebook.messaging.rtc.plugins.threadsettings.videocalling.RtcVideoActionButton;
import com.facebook.messaging.rtc.plugins.threadsettings.voip.RtcVoipActionButton;
import com.facebook.messaging.search.messages.plugins.core.threadsettingsactionbutton.ThreadSettingsSearchInConversationActionButton;
import com.facebook.payments.p2p.messenger.plugins.threadsettingsactionbutton.payentrypoint.ThreadSettingsPaymentsActionButton;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class Te8 implements HQS {
    public int A00;
    public long A01;
    public Context A02;
    public AbstractC10740Re A03;
    public C0X0 A04;
    public FbUserSession A05;
    public C4H2 A06;
    public ThreadKey A07;
    public ThreadSummary A08;
    public C1YE A09;
    public HRZ A0A;
    public InterfaceC30126E9m A0B;
    public HPU A0C;
    public InterfaceC30127E9n A0D;
    public User A0E;
    public Capabilities A0F;
    public C33901cz A0G;
    public ChannelInviteButtonImplementation A0H;
    public ThreadSettingsCustomizeChatActionButton A0I;
    public ThreadSettingsNicknamesActionButton A0J;
    public AddMembersThreadSettingsAction A0K;
    public ReportActionButton A0L;
    public MuteUnmuteAction A0M;
    public RtcCallOptionsActionButton A0N;
    public RtcVideoActionButton A0O;
    public RtcVoipActionButton A0P;
    public ThreadSettingsSearchInConversationActionButton A0Q;
    public ThreadSettingsPaymentsActionButton A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public String[] A0d;

    /* JADX WARN: Removed duplicated region for block: B:52:0x0037 A[Catch: Exception -> 0x0077, all -> 0x007d, TryCatch #0 {Exception -> 0x0077, blocks: (B:41:0x0014, B:43:0x0018, B:45:0x001e, B:53:0x003a, B:55:0x0048, B:56:0x0074, B:52:0x0037, B:46:0x0023, B:48:0x002b, B:49:0x0030), top: B:68:0x0014, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A00() {
        boolean zBooleanValue;
        Object obj;
        Boolean boolBZU;
        if (this.A0S == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(1);
            c1ye.A02("messaging.communitymessaging.channelinvite.channelinvitebutton.ChannelInviteButtonImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC181958hK.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC181958hK.A01(c1ye, atomicIntegerA15, i);
                    } else {
                        zBooleanValue = boolBZU.booleanValue();
                    }
                    if (zBooleanValue) {
                        Context context = this.A02;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC57504Sow.A00(threadSummary, capabilities, this.A0G)) {
                            ThreadKey threadKey = this.A07;
                            C0X0 c0x0 = this.A04;
                            FbUserSession fbUserSession = this.A05;
                            C18Q.A0W(context, threadKey, c0x0);
                            C24750yX.A0G(fbUserSession, 5);
                            ChannelInviteButtonImplementation channelInviteButtonImplementation = new ChannelInviteButtonImplementation();
                            channelInviteButtonImplementation.A00 = context;
                            channelInviteButtonImplementation.A04 = threadKey;
                            channelInviteButtonImplementation.A01 = c0x0;
                            channelInviteButtonImplementation.A05 = threadSummary;
                            channelInviteButtonImplementation.A02 = fbUserSession;
                            channelInviteButtonImplementation.A03 = C273318u.A00(82871);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0H = channelInviteButtonImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0S = obj;
                    }
                } catch (Exception e) {
                    this.A0S = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x002c A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:38:0x0016, B:40:0x001a, B:42:0x0020, B:47:0x002f, B:49:0x003b, B:50:0x004b, B:46:0x002c, B:43:0x0025), top: B:62:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        Object obj;
        Boolean boolBZU;
        if (this.A0T == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(14);
            c1ye.A02("messaging.customthreads.core.customize.threadsettingsactionbutton.ThreadSettingsCustomizeChatActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1E(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        Capabilities capabilities = this.A0F;
                        ThreadKey threadKey = this.A07;
                        if (AbstractC26360CcC.A00(fbUserSession, threadKey, capabilities)) {
                            this.A0I = AbstractC33060FjH.A00(fbUserSession, threadKey, this.A08, this.A0B, this.A0D, capabilities, this.A01);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0T = obj;
                    }
                } catch (Exception e) {
                    this.A0T = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x004d A[Catch: Exception -> 0x0052, all -> 0x0058, TryCatch #1 {Exception -> 0x0052, blocks: (B:38:0x0016, B:40:0x001a, B:42:0x0020, B:45:0x002b, B:47:0x0039, B:49:0x0048, B:51:0x004f, B:50:0x004d, B:43:0x0025), top: B:63:0x0016, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        Object obj;
        Boolean boolBZU;
        if (this.A0U == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA00 = AbstractC165597oP.A00(14);
            c1ye.A02("messaging.customthreads.core.nicknames.threadsettingsactionbutton.ThreadSettingsNicknamesActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA00)) == null) ? AbstractC44813L6s.A1E(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC47189Mdx.A00(fbUserSession, this.A07, threadSummary, capabilities)) {
                            C24750yX.A0G(fbUserSession, 1);
                            ThreadSettingsNicknamesActionButton threadSettingsNicknamesActionButton = new ThreadSettingsNicknamesActionButton();
                            threadSettingsNicknamesActionButton.A00 = fbUserSession;
                            threadSettingsNicknamesActionButton.A01 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0J = threadSettingsNicknamesActionButton;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0U = obj;
                    }
                } catch (Exception e) {
                    this.A0U = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x003b, B:49:0x0047, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        Object obj;
        Boolean boolBZU;
        if (this.A0V == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.groups.core.threadsettings.addmembersaction.AddMembersThreadSettingsAction");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch")) == null) ? ECJ.A1Z(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        Context context = this.A02;
                        Capabilities capabilities = this.A0F;
                        ThreadKey threadKey = this.A07;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC57509Spc.A00(threadKey, threadSummary, capabilities)) {
                            this.A0K = AbstractC33101Fjx.A00(context, this.A03, fbUserSession, threadKey, threadSummary, this.A0A);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0V = obj;
                    }
                } catch (Exception e) {
                    this.A0V = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0V != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0042, B:57:0x0052, B:56:0x0050, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0W == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.integrity.frx.reportinthreadsettings.actionbutton.ReportActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.integrity.frx.plugins.reportinthreadsettings.IntegrityFrxReportinthreadsettingsKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC58306T8t.A00 != i || (bool = AbstractC58306T8t.A01) == null) ? AbstractC58306T8t.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A05;
                        ThreadKey threadKey = this.A07;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC33120FkJ.A00(fbUserSession, threadKey, threadSummary)) {
                            this.A0L = new ReportActionButton(this.A02, this.A04, fbUserSession, threadSummary);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0W = obj;
                    }
                } catch (Exception e) {
                    this.A0W = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0025 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:38:0x000f, B:40:0x0013, B:42:0x0019, B:47:0x0028, B:49:0x0036, B:50:0x0046, B:46:0x0025, B:43:0x001e), top: B:62:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        Object obj;
        Boolean boolBZU;
        if (this.A0X == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            String strA0j = AbstractC56224RyX.A0j(c1ye);
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU(strA0j)) == null) ? AbstractC44813L6s.A1L(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        Capabilities capabilities = this.A0F;
                        ThreadKey threadKey = this.A07;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC33227Fm3.A00(fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0M = AbstractC33228Fm4.A00(this.A02, this.A04, fbUserSession, threadKey, threadSummary, this.A0A, this.A0G);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0X = obj;
                    }
                } catch (Exception e) {
                    this.A0X = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0X != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0028 A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:38:0x0012, B:40:0x0016, B:42:0x001c, B:47:0x002b, B:49:0x003b, B:50:0x0045, B:46:0x0028, B:43:0x0021), top: B:62:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Y == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.rtc.threadsettings.calloptions.RtcCallOptionsActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.plugins.threadsettings.RtcThreadsettingsKillSwitch")) == null) ? GHK.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A02;
                        ThreadKey threadKey = this.A07;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC33274Fmo.A00(context, fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0N = AbstractC33275Fmp.A00(context, fbUserSession, threadKey, threadSummary, this.A0E, capabilities);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Y = obj;
                    }
                } catch (Exception e) {
                    this.A0Y = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x003b, B:49:0x0047, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        Object obj;
        Boolean boolBZU;
        if (this.A0Z == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.rtc.threadsettings.videocalling.RtcVideoActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.plugins.threadsettings.RtcThreadsettingsKillSwitch")) == null) ? GHK.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A02;
                        ThreadKey threadKey = this.A07;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC33276Fmq.A00(context, fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0O = AbstractC47226MeZ.A00(context, fbUserSession, threadKey, threadSummary, this.A0A, this.A0E);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0Z = obj;
                    }
                } catch (Exception e) {
                    this.A0Z = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Z != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0028 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:37:0x0012, B:39:0x0016, B:41:0x001c, B:46:0x002b, B:48:0x003b, B:49:0x0047, B:45:0x0028, B:42:0x0021), top: B:61:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        Object obj;
        Boolean boolBZU;
        if (this.A0a == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.rtc.threadsettings.voip.RtcVoipActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.rtc.plugins.threadsettings.RtcThreadsettingsKillSwitch")) == null) ? GHK.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        Context context = this.A02;
                        ThreadKey threadKey = this.A07;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        FbUserSession fbUserSession = this.A05;
                        if (AbstractC33277Fmr.A00(context, fbUserSession, threadKey, threadSummary, capabilities)) {
                            this.A0P = AbstractC47227Mea.A00(context, fbUserSession, threadKey, threadSummary, this.A0A, this.A0E);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0a = obj;
                    }
                } catch (Exception e) {
                    this.A0a = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0a != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x0044 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:39:0x0012, B:41:0x0016, B:43:0x001c, B:46:0x0027, B:48:0x0035, B:50:0x003f, B:52:0x0046, B:51:0x0044, B:44:0x0021), top: B:64:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A09() {
        Object obj;
        Boolean boolBZU;
        if (this.A0b == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("messaging.search.messages.core.threadsettingsactionbutton.ThreadSettingsSearchInConversationActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if ((c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.search.messages.plugins.core.MessageSearchCoreKillSwitch")) == null) ? AbstractC48590NBg.A00(c1ye, atomicIntegerA15) : boolBZU.booleanValue()) {
                        FbUserSession fbUserSession = this.A05;
                        Capabilities capabilities = this.A0F;
                        ThreadSummary threadSummary = this.A08;
                        if (AbstractC47229Mec.A00(fbUserSession, this.A07, threadSummary, capabilities)) {
                            ThreadSettingsSearchInConversationActionButton threadSettingsSearchInConversationActionButton = new ThreadSettingsSearchInConversationActionButton();
                            threadSettingsSearchInConversationActionButton.A00 = threadSummary;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0Q = threadSettingsSearchInConversationActionButton;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0b = obj;
                    }
                } catch (Exception e) {
                    this.A0b = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0b != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0050 A[Catch: Exception -> 0x0055, all -> 0x005b, TryCatch #1 {Exception -> 0x0055, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0046, B:57:0x0052, B:56:0x0050, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:69:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        if (this.A0c == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A09;
            c1ye.A02("payments.p2p.messenger.threadsettingsactionbutton.payentrypoint.ThreadSettingsPaymentsActionButton");
            try {
                try {
                    C4H2 c4h2 = this.A06;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.payments.p2p.messenger.plugins.threadsettingsactionbutton.ThreadSettingsPaymentsActionButtonKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (T94.A00 != i || (bool = T94.A01) == null) ? T94.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        if (ThreadSettingsPaymentsActionButton.A00(this.A05, this.A07, this.A08, this.A0E, this.A0F)) {
                            this.A0R = new ThreadSettingsPaymentsActionButton();
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0c = obj;
                    }
                } catch (Exception e) {
                    this.A0c = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0c != C1Y5.A03;
    }

    @Override // p000X.HQS
    public C209469xc AX8(String str) {
        long j;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A09;
        String strA0i = AbstractC56224RyX.A0i(c1ye);
        C209469xc c209469xcA00 = null;
        try {
            try {
                try {
                    if (str.equals("rtc_call_options") && A06()) {
                        AbstractC56224RyX.A12(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0N.A00();
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("rtc_voip") && A08()) {
                        AbstractC56224RyX.A0x(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0P.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("rtc_video") && A07()) {
                        AbstractC56224RyX.A1A(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0O.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("payments") && A0A()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("payments.p2p.messenger.threadsettingsactionbutton.payentrypoint.ThreadSettingsPaymentsActionButton", strA0i);
                        try {
                            try {
                                c209469xcA00 = this.A0R.A01(this.A05, this.A0B);
                                C18P.A18(c1ye);
                            } catch (Throwable th) {
                                th = th;
                                j = c1ye.A00;
                                if (!Systrace.A0F(j)) {
                                    throw th;
                                }
                                C0CT.A00(j, 820237276);
                                throw th;
                            }
                        } catch (Exception e) {
                            throw e;
                        }
                    } else if (str.equals("add_members") && A03()) {
                        AbstractC56224RyX.A17(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0K.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("channel_invite") && A00()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.communitymessaging.channelinvite.channelinvitebutton.ChannelInviteButtonImplementation", strA0i);
                        c209469xcA00 = this.A0H.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("report") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.integrity.frx.reportinthreadsettings.actionbutton.ReportActionButton", strA0i);
                        c209469xcA00 = this.A0L.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("nicknames") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.customthreads.core.nicknames.threadsettingsactionbutton.ThreadSettingsNicknamesActionButton", strA0i);
                        c209469xcA00 = this.A0J.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("search_in_conversation") && A09()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.search.messages.core.threadsettingsactionbutton.ThreadSettingsSearchInConversationActionButton", strA0i);
                        c209469xcA00 = this.A0Q.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("change_theme") && A01()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.customthreads.core.customize.threadsettingsactionbutton.ThreadSettingsCustomizeChatActionButton", strA0i);
                        c209469xcA00 = this.A0I.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (AbstractC56224RyX.A1V(str) && A05()) {
                        AbstractC56224RyX.A19(c1ye, strA0i, atomicIntegerA15);
                        c209469xcA00 = this.A0M.A00();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    }
                    return c209469xcA00;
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
        } finally {
            c1ye.A00();
        }
    }

    /* JADX WARN: Type inference failed for: r1v11, types: [boolean, int] */
    @Override // p000X.HQS
    public String[] B1f() {
        String[] strArr = this.A0d;
        if (strArr != null) {
            return strArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A06() ? 1 : 0);
            int i3 = A1N;
            if (A08()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A07()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A0A()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A03()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A00()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A04()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A02()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A09()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A01()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A05()) {
                i12 = i11 + 1;
            }
            this.A00 = i12;
            i2 = i12;
        }
        String[] strArr2 = new String[i2];
        boolean zA1X = AbstractC56224RyX.A1X(strArr2, A06() ? 1 : 0);
        boolean zA08 = A08();
        int iA0F = AbstractC56224RyX.A0F(strArr2, zA08 ? 1 : 0, zA1X ? 1 : 0);
        if (A07()) {
            strArr2[iA0F] = "rtc_video";
            iA0F++;
        }
        if (A0A()) {
            strArr2[iA0F] = "payments";
            iA0F++;
        }
        if (A03()) {
            strArr2[iA0F] = "add_members";
            iA0F++;
        }
        if (A00()) {
            strArr2[iA0F] = "channel_invite";
            iA0F++;
        }
        if (A04()) {
            strArr2[iA0F] = "report";
            iA0F++;
        }
        if (A02()) {
            strArr2[iA0F] = "nicknames";
            iA0F++;
        }
        if (A09()) {
            strArr2[iA0F] = "search_in_conversation";
            iA0F++;
        }
        if (A01()) {
            strArr2[iA0F] = "change_theme";
            iA0F++;
        }
        AbstractC56224RyX.A1P(strArr2, A05() ? 1 : 0, iA0F);
        this.A0d = strArr2;
        return strArr2;
    }

    @Override // p000X.HQS
    public C31732ErX BPC(String str) {
        C18N.A19();
        return AbstractC56224RyX.A0d(this.A09);
    }

    @Override // p000X.HQS
    public HOZ Bub(String str) {
        C18N.A19();
        return AbstractC56226RyZ.A0d(this.A09);
    }
}
