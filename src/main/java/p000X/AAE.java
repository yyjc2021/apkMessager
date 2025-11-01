package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.plugins.messenger.messagenux.DialtoneNuxDecoration;
import com.facebook.messaging.aibot.plugins.feedback.aibuttonrail.AIButtonRailDecorator;
import com.facebook.messaging.aibot.plugins.feedback.gutterfeedback.AIFeedbackGutterDecoration;
import com.facebook.messaging.business.plugins.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration;
import com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.messagefooterdecoration.ChatEntityUserControlMessageFooterDecoration;
import com.facebook.messaging.reactions.plugins.reactions.messagenux.decoration.MessageNuxDecoration;
import com.facebook.messaging.threadview.plugins.mustachetext.decoration.MustacheTextDecoration;
import com.facebook.messaging.threadview.plugins.readstatus.decoration.MessageReadStateDecoration;
import com.facebook.messaging.threadview.plugins.senderror.indicator.SendErrorDecoration;
import com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.message.mustachetext.MessageTakeDownMustacheTextImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.informtreatmentmustachetextv2.InformTreatmentMustacheTextV2Implementation;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.spammitigation.SpamMustacheTextImplementation;
import com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.topbottommessagedecoration.GroupProtectionsNuxDecoration;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.zero.messenger.plugins.messenger.semi.nux.SemiFreeNuxDecoration;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class AAE implements InterfaceC22091AfZ {
    public AIButtonRailDecorator A01;
    public AIFeedbackGutterDecoration A02;
    public BusinessResponseFeedbackGutterDecoration A03;
    public ChatEntityUserControlMessageFooterDecoration A04;
    public MustacheTextDecoration A05;
    public MessageTakeDownMustacheTextImplementation A06;
    public InformTreatmentMustacheTextImplementation A07;
    public InformTreatmentMustacheTextV2Implementation A08;
    public SpamMustacheTextImplementation A09;
    public PostSendFrictionMustacheTextImplementation A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public int[] A0S;
    public final Context A0U;
    public final C0X0 A0V;
    public final FbUserSession A0W;
    public final AbstractC90674Kz A0X;
    public final InterfaceC187048r6 A0Y;
    public final InterfaceC141096ir A0a;
    public final C134776Tz A0b;
    public final InterfaceC165037nE A0c;
    public final InterfaceC22117Afz A0d;
    public final C178368a2 A0e;
    public final C181488gO A0f;
    public final EnumC182458iJ A0g;
    public final Capabilities A0h;
    public final boolean A0i;
    public final C4H2 A0T = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0Z = C1YE.A01;

    public AAE(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC141096ir interfaceC141096ir, C134776Tz c134776Tz, InterfaceC165037nE interfaceC165037nE, InterfaceC22117Afz interfaceC22117Afz, C178368a2 c178368a2, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, Capabilities capabilities, boolean z) {
        this.A0U = context;
        this.A0f = c181488gO;
        this.A0g = enumC182458iJ;
        this.A0Y = interfaceC187048r6;
        this.A0V = c0x0;
        this.A0X = abstractC90674Kz;
        this.A0e = c178368a2;
        this.A0h = capabilities;
        this.A0b = c134776Tz;
        this.A0c = interfaceC165037nE;
        this.A0a = interfaceC141096ir;
        this.A0i = z;
        this.A0d = interfaceC22117Afz;
        this.A0W = fbUserSession;
    }

    public static Boolean A00(AAE aae, String str) {
        return aae.A0T.BZU(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0044, B:20:0x0046, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("dialtone.messenger.messagenux.DialtoneNuxDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.dialtone.plugins.messenger.MessengerKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179088bO.A00 != i || (bool = AbstractC179088bO.A01) == null) ? AbstractC179088bO.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Object obj = DialtoneNuxDecoration.A01(this.A0U, this.A0W, this.A0f, this.A0g) ? C1Y5.A02 : C1Y5.A03;
                        this.A0B = obj;
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0080, all -> 0x0086, TryCatch #0 {Exception -> 0x0080, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0040, B:20:0x007d, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.aibot.feedback.aibuttonrail.AIButtonRailDecorator");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.aibot.plugins.feedback.AiBotFeedbackKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        FbUserSession fbUserSession = this.A0W;
                        if (AIButtonRailDecorator.A00(fbUserSession, c181488gO)) {
                            C134776Tz c134776Tz = this.A0b;
                            Capabilities capabilities = this.A0h;
                            C0X0 c0x0 = this.A0V;
                            InterfaceC141096ir interfaceC141096ir = this.A0a;
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            InterfaceC165037nE interfaceC165037nE = this.A0c;
                            AbstractC93764aE.A0k(1, c181488gO, capabilities, c0x0);
                            C18O.A1P(interfaceC187048r6, 6, interfaceC165037nE);
                            C24750yX.A0G(fbUserSession, 8);
                            AIButtonRailDecorator aIButtonRailDecorator = new AIButtonRailDecorator();
                            aIButtonRailDecorator.A07 = c181488gO;
                            aIButtonRailDecorator.A05 = c134776Tz;
                            aIButtonRailDecorator.A08 = capabilities;
                            aIButtonRailDecorator.A00 = c0x0;
                            aIButtonRailDecorator.A04 = interfaceC141096ir;
                            aIButtonRailDecorator.A03 = interfaceC187048r6;
                            aIButtonRailDecorator.A06 = interfaceC165037nE;
                            aIButtonRailDecorator.A01 = fbUserSession;
                            aIButtonRailDecorator.A02 = C273318u.A00(69311);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A01 = aIButtonRailDecorator;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0C = obj;
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0040, B:20:0x0057, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.aibot.feedback.gutterfeedback.AIFeedbackGutterDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.aibot.plugins.feedback.AiBotFeedbackKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        FbUserSession fbUserSession = this.A0W;
                        if (AIFeedbackGutterDecoration.A01(fbUserSession, c181488gO)) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            AbstractC93764aE.A0j(1, c181488gO, interfaceC187048r6, fbUserSession);
                            AIFeedbackGutterDecoration aIFeedbackGutterDecoration = new AIFeedbackGutterDecoration();
                            aIFeedbackGutterDecoration.A02 = c181488gO;
                            aIFeedbackGutterDecoration.A01 = interfaceC187048r6;
                            aIFeedbackGutterDecoration.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A02 = aIFeedbackGutterDecoration;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0D = obj;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    private boolean A04() {
        int i;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.aibot.remindersandsubscriptions.reminders.RemindersAndSubscriptionsDecorator");
            try {
                try {
                    if (A00(this, "com.facebook.messaging.aibot.plugins.remindersandsubscriptions.RemindersAndSubscriptionsKillSwitch") == null && (AbstractC179268bl.A00 != (i = C1Y5.A00) || AbstractC179268bl.A01 == null)) {
                        AbstractC179268bl.A00(c1ye, atomicIntegerA15, i);
                    }
                    this.A0E = C1Y5.A03;
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0040, B:20:0x0057, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.business.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.business.plugins.feedback.BusinessFeedbackKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179248bi.A00 != i || (bool = AbstractC179248bi.A01) == null) ? AbstractC179248bi.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        FbUserSession fbUserSession = this.A0W;
                        if (BusinessResponseFeedbackGutterDecoration.A00(fbUserSession, c181488gO)) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            AbstractC93764aE.A0j(1, c181488gO, interfaceC187048r6, fbUserSession);
                            BusinessResponseFeedbackGutterDecoration businessResponseFeedbackGutterDecoration = new BusinessResponseFeedbackGutterDecoration();
                            businessResponseFeedbackGutterDecoration.A02 = c181488gO;
                            businessResponseFeedbackGutterDecoration.A01 = interfaceC187048r6;
                            businessResponseFeedbackGutterDecoration.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A03 = businessResponseFeedbackGutterDecoration;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0F = obj;
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x003e, B:20:0x0057, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.quickpromotion.chatentity.usercontrol.messagefooterdecoration.ChatEntityUserControlMessageFooterDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.QuickpromotionChatentityUsercontrolKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183628kY.A00 != i || (bool = AbstractC183628kY.A01) == null) ? AbstractC183628kY.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        if (ChatEntityUserControlMessageFooterDecoration.A01(c181488gO)) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            FbUserSession fbUserSession = this.A0W;
                            AbstractC93764aE.A0j(1, c181488gO, interfaceC187048r6, fbUserSession);
                            ChatEntityUserControlMessageFooterDecoration chatEntityUserControlMessageFooterDecoration = new ChatEntityUserControlMessageFooterDecoration();
                            chatEntityUserControlMessageFooterDecoration.A02 = c181488gO;
                            chatEntityUserControlMessageFooterDecoration.A01 = interfaceC187048r6;
                            chatEntityUserControlMessageFooterDecoration.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A04 = chatEntityUserControlMessageFooterDecoration;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0G = obj;
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0012, B:7:0x0018, B:15:0x0034, B:17:0x0042, B:18:0x0044, B:14:0x0031, B:8:0x001d, B:10:0x0025, B:11:0x002a), top: B:30:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zBooleanValue;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.reactions.reactions.messagenux.decoration.MessageNuxDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA002 = AbstractC183848kw.A00(i);
                        zBooleanValue = boolA002 != null ? boolA002.booleanValue() : AbstractC183848kw.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue) {
                        Object obj = AbstractC179018bF.A00(this.A0U, this.A0W, this.A0e, this.A0f) ? C1Y5.A02 : C1Y5.A03;
                        this.A0H = obj;
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x004e, all -> 0x0054, TryCatch #0 {Exception -> 0x004e, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x003e, B:20:0x004b, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0I == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.threadview.mustachetext.decoration.MustacheTextDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.threadview.plugins.mustachetext.ThreadviewMustachetextKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179068bL.A00 != i || (bool = AbstractC179068bL.A01) == null) ? AbstractC179068bL.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        if (AbstractC179078bM.A00(c181488gO)) {
                            this.A05 = new MustacheTextDecoration(this.A0W, this.A0Y, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0I = obj;
                    }
                } catch (Exception e) {
                    this.A0I = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0I != C1Y5.A03;
    }

    private boolean A09() {
        boolean zA00;
        Boolean bool;
        if (this.A0J == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.threadview.readstatus.decoration.MessageReadStateDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.threadview.plugins.readstatus.ThreadviewReadstatusKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC177988Ye.A00 != i || (bool = AbstractC177988Ye.A01) == null) ? AbstractC177988Ye.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    this.A0J = (zA00 && MessageReadStateDecoration.A01(this.A0W, this.A0f)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0J = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0047, all -> 0x004d, TryCatch #0 {Exception -> 0x0047, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0042, B:20:0x0044, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0A() {
        boolean zA00;
        Boolean bool;
        if (this.A0K == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.threadview.senderror.indicator.SendErrorDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.threadview.plugins.senderror.ThreadviewSenderrorKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178618aV.A00 != i || (bool = AbstractC178618aV.A01) == null) ? AbstractC178618aV.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        C24750yX.A0G(c181488gO, 0);
                        Object obj = AbstractC178448aC.A01(c181488gO) ? C1Y5.A02 : C1Y5.A03;
                        this.A0K = obj;
                    }
                } catch (Exception e) {
                    this.A0K = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0042, B:20:0x0051, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0B() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.enforcementfairness.takedown.message.mustachetext.MessageTakeDownMustacheTextImplementation");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.message.WellbeingEnforcementfairnessTakedownMessageKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179098bR.A00 != i || (bool = AbstractC179098bR.A01) == null) ? AbstractC179098bR.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        C24750yX.A0G(c181488gO, 0);
                        if (c181488gO.A09 == EnumC113165Sn.A02) {
                            this.A06 = new MessageTakeDownMustacheTextImplementation(this.A0U, this.A0W, this.A0Y, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0L = obj;
                    }
                } catch (Exception e) {
                    this.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0065 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #1 {Exception -> 0x006a, blocks: (B:5:0x0012, B:7:0x0018, B:15:0x0032, B:17:0x003e, B:19:0x0067, B:18:0x0065, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:31:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0C() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.WellbeingSafetyecosystemBroadcastchannelsInformtreatmentKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179128bU.A00 != i || (bool = AbstractC179128bU.A01) == null) ? AbstractC179128bU.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        C24750yX.A0G(c181488gO, 0);
                        if (c181488gO.A03.A25) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            Context context = this.A0U;
                            C0X0 c0x0 = this.A0V;
                            FbUserSession fbUserSession = this.A0W;
                            AbstractC93764aE.A0k(2, interfaceC187048r6, context, c0x0);
                            C24750yX.A0G(fbUserSession, 5);
                            InformTreatmentMustacheTextImplementation informTreatmentMustacheTextImplementation = new InformTreatmentMustacheTextImplementation();
                            informTreatmentMustacheTextImplementation.A04 = c181488gO;
                            informTreatmentMustacheTextImplementation.A03 = interfaceC187048r6;
                            informTreatmentMustacheTextImplementation.A00 = context;
                            informTreatmentMustacheTextImplementation.A01 = c0x0;
                            informTreatmentMustacheTextImplementation.A02 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A07 = informTreatmentMustacheTextImplementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0M = obj;
                    }
                } catch (Exception e) {
                    this.A0M = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0M != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0012, B:7:0x0018, B:15:0x0032, B:17:0x003c, B:19:0x0053, B:21:0x005a, B:20:0x0058, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:33:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0D() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetextv2.InformTreatmentMustacheTextV2Implementation");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.WellbeingSafetyecosystemBroadcastchannelsInformtreatmentKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179128bU.A00 != i || (bool = AbstractC179128bU.A01) == null) ? AbstractC179128bU.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        FbUserSession fbUserSession = this.A0W;
                        if (AbstractC179138bV.A00(fbUserSession, c181488gO)) {
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            Context context = this.A0U;
                            C18Q.A0J(1, c181488gO, interfaceC187048r6, context, fbUserSession);
                            InformTreatmentMustacheTextV2Implementation informTreatmentMustacheTextV2Implementation = new InformTreatmentMustacheTextV2Implementation();
                            informTreatmentMustacheTextV2Implementation.A03 = c181488gO;
                            informTreatmentMustacheTextV2Implementation.A02 = interfaceC187048r6;
                            informTreatmentMustacheTextV2Implementation.A00 = context;
                            informTreatmentMustacheTextV2Implementation.A01 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A08 = informTreatmentMustacheTextV2Implementation;
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0N = obj;
                    }
                } catch (Exception e) {
                    this.A0N = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0042, B:21:0x0046, B:22:0x0056, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:34:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0E() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.adminassist.spammitigation.SpamMustacheTextImplementation");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.WellbeingSafetyecosystemCommunitymessagingAdminassistKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC179118bT.A00 != i || (bool = AbstractC179118bT.A01) == null) ? AbstractC179118bT.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = this.A0f;
                        InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                        C24750yX.A0G(c181488gO, 0);
                        if (c181488gO.A0a || !c181488gO.A0k) {
                            obj = C1Y5.A03;
                        } else {
                            this.A09 = Cf4.A00(this.A0U, this.A0V, this.A0W, interfaceC187048r6, c181488gO, this.A0h);
                            obj = C1Y5.A02;
                        }
                        this.A0O = obj;
                    }
                } catch (Exception e) {
                    this.A0O = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0044, B:20:0x004e, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0F() {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (this.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.WellbeingSafetyecosystemCommunitymessagingPostsendfrictionKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183668kc.A00 != i || (bool = AbstractC183668kc.A01) == null) ? AbstractC183668kc.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A0W;
                        Context context = this.A0U;
                        C181488gO c181488gO = this.A0f;
                        InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                        if (AbstractC179108bS.A00(context, fbUserSession, c181488gO)) {
                            this.A0A = Cf5.A00(context, this.A0V, fbUserSession, interfaceC187048r6, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        this.A0P = obj;
                    }
                } catch (Exception e) {
                    this.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0P != C1Y5.A03;
    }

    private boolean A0G() {
        boolean zBooleanValue;
        if (this.A0Q == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.topbottommessagedecoration.GroupProtectionsNuxDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
                    if (boolA00 != null) {
                        zBooleanValue = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA002 = AbstractC54042au.A00(i);
                        zBooleanValue = boolA002 != null ? boolA002.booleanValue() : AbstractC54042au.A01(c1ye, atomicIntegerA15, i);
                    }
                    this.A0Q = (zBooleanValue && GroupProtectionsNuxDecoration.A00(this.A0U, this.A0W, this.A0f)) ? C1Y5.A02 : C1Y5.A03;
                } catch (Exception e) {
                    this.A0Q = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033 A[Catch: Exception -> 0x0049, all -> 0x004f, TryCatch #0 {Exception -> 0x0049, blocks: (B:5:0x0012, B:7:0x0018, B:17:0x0036, B:19:0x0044, B:20:0x0046, B:16:0x0033, B:8:0x001d, B:10:0x0023, B:12:0x0027, B:13:0x002c), top: B:32:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0H() {
        boolean zA00;
        Boolean bool;
        if (this.A0R == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A0Z;
            c1ye.A02("zero.messenger.messenger.semi.nux.SemiFreeNuxDecoration");
            try {
                try {
                    Boolean boolA00 = A00(this, "com.facebook.zero.messenger.plugins.messenger.MessengerMessengerKillSwitch");
                    if (boolA00 != null) {
                        zA00 = boolA00.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181178fl.A00 != i || (bool = AbstractC181178fl.A01) == null) ? AbstractC181178fl.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Object obj = SemiFreeNuxDecoration.A01(this.A0U, this.A0W, this.A0f, this.A0g) ? C1Y5.A02 : C1Y5.A03;
                        this.A0R = obj;
                    }
                } catch (Exception e) {
                    this.A0R = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0R != C1Y5.A03;
    }

    /* JADX WARN: Type inference failed for: r1v17, types: [boolean, int] */
    @Override // p000X.InterfaceC22091AfZ
    public int[] B1e() {
        int[] iArr = this.A0S;
        if (iArr != null) {
            return iArr;
        }
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A0G() ? 1 : 0);
            int i3 = A1N;
            if (A07()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A0H()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A08()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A09()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A0A()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A01()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A06()) {
                i9 = i8 + 1;
            }
            int i10 = i9;
            if (A0B()) {
                i10 = i9 + 1;
            }
            int i11 = i10;
            if (A0F()) {
                i11 = i10 + 1;
            }
            int i12 = i11;
            if (A0E()) {
                i12 = i11 + 1;
            }
            int i13 = i12;
            if (A0D()) {
                i13 = i12 + 1;
            }
            int i14 = i13;
            if (A0C()) {
                i14 = i13 + 1;
            }
            int i15 = i14;
            if (A03()) {
                i15 = i14 + 1;
            }
            int i16 = i15;
            if (A02()) {
                i16 = i15 + 1;
            }
            int i17 = i16;
            if (A05()) {
                i17 = i16 + 1;
            }
            int i18 = i17;
            if (A04()) {
                i18 = i17 + 1;
            }
            this.A00 = i18;
            i2 = i18;
        }
        int[] iArr2 = new int[i2];
        int i19 = 0;
        if (A0G()) {
            iArr2[0] = 38;
            i19 = 1;
        }
        if (A07()) {
            iArr2[i19] = 25;
            i19++;
        }
        if (A0H()) {
            iArr2[i19] = 26;
            i19++;
        }
        if (A08()) {
            iArr2[i19] = 45;
            i19++;
        }
        if (A09()) {
            iArr2[i19] = 28;
            i19++;
        }
        if (A0A()) {
            iArr2[i19] = 29;
            i19++;
        }
        if (A01()) {
            iArr2[i19] = 31;
            i19++;
        }
        if (A06()) {
            iArr2[i19] = 44;
            i19++;
        }
        if (A0B()) {
            iArr2[i19] = 52;
            i19++;
        }
        if (A0F()) {
            iArr2[i19] = 54;
            i19++;
        }
        if (A0E()) {
            iArr2[i19] = 53;
            i19++;
        }
        if (A0D()) {
            iArr2[i19] = 63;
            i19++;
        }
        if (A0C()) {
            iArr2[i19] = 58;
            i19++;
        }
        if (A03()) {
            iArr2[i19] = 59;
            i19++;
        }
        if (A02()) {
            iArr2[i19] = 65;
            i19++;
        }
        if (A05()) {
            iArr2[i19] = 66;
            i19++;
        }
        if (A04()) {
            iArr2[i19] = 67;
        }
        this.A0S = iArr2;
        return iArr2;
    }

    @Override // p000X.InterfaceC22091AfZ
    public C1GB DLz(C1GB c1gb, C41681s6 c41681s6, int i) {
        long j;
        C1GB c1gbA01;
        long j2;
        boolean zA0F;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0Z;
        c1ye.A05("messaging.threadview.message.decorations.topbottom.TopBottomMessageDecorationInterfaceSpec", "wrapComponent");
        try {
            try {
                try {
                    if (i == 38) {
                        if (A0G()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.topbottommessagedecoration.GroupProtectionsNuxDecoration", "wrapComponent");
                            InterfaceC187048r6 interfaceC187048r6 = this.A0Y;
                            C18O.A1N(c1gb, 2, interfaceC187048r6);
                            C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
                            C195389Jl c195389Jl = new C195389Jl();
                            c195389Jl.A00 = interfaceC187048r6;
                            c1gbA01 = AbstractC165617oR.A0G(c26uA0V, c195389Jl);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    if (i == 25) {
                        if (A07()) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.reactions.reactions.messagenux.decoration.MessageNuxDecoration", "wrapComponent");
                            C181488gO c181488gO = this.A0f;
                            InterfaceC187048r6 interfaceC187048r62 = this.A0Y;
                            C0X0 c0x0 = this.A0V;
                            C178368a2 c178368a2 = this.A0e;
                            c1gbA01 = MessageNuxDecoration.A00(c0x0, this.A0W, c1gb, c41681s6, interfaceC187048r62, this.A0a, c178368a2, c181488gO);
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        }
                        return null;
                    }
                    try {
                        try {
                            if (i == 26) {
                                if (A0H()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("zero.messenger.messenger.semi.nux.SemiFreeNuxDecoration", "wrapComponent");
                                    c1gbA01 = SemiFreeNuxDecoration.A00(c1gb, c41681s6, this.A0f);
                                    if (zA0F) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 45) {
                                if (A08()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadview.mustachetext.decoration.MustacheTextDecoration", "wrapComponent");
                                    c1gbA01 = this.A05.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 28) {
                                if (A09()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadview.readstatus.decoration.MessageReadStateDecoration", "wrapComponent");
                                    AbstractC90674Kz abstractC90674Kz = this.A0X;
                                    C181488gO c181488gO2 = this.A0f;
                                    c1gbA01 = MessageReadStateDecoration.A00(this.A0W, abstractC90674Kz, c1gb, c41681s6, this.A0Y, c181488gO2, this.A0i);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 29) {
                                if (A0A()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadview.senderror.indicator.SendErrorDecoration", "wrapComponent");
                                    try {
                                        try {
                                            C181488gO c181488gO3 = this.A0f;
                                            c1gbA01 = SendErrorDecoration.A00(this.A0W, c1gb, c41681s6, this.A0Y, c181488gO3);
                                            j2 = c1ye.A00;
                                            if (Systrace.A0F(j2)) {
                                                C0CT.A00(j2, 820237276);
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
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                }
                                return null;
                            }
                            if (i == 31) {
                                if (A01()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("dialtone.messenger.messagenux.DialtoneNuxDecoration", "wrapComponent");
                                    c1gbA01 = DialtoneNuxDecoration.A00(this.A0W, c1gb, c41681s6, this.A0f);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 44) {
                                if (A06()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.quickpromotion.chatentity.usercontrol.messagefooterdecoration.ChatEntityUserControlMessageFooterDecoration", "wrapComponent");
                                    c1gbA01 = this.A04.A02(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 52) {
                                if (A0B()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.enforcementfairness.takedown.message.mustachetext.MessageTakeDownMustacheTextImplementation", "wrapComponent");
                                    c1gbA01 = this.A06.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 54) {
                                if (A0F()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation", "wrapComponent");
                                    c1gbA01 = this.A0A.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 53) {
                                if (A0E()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.safetyecosystem.communitymessaging.adminassist.spammitigation.SpamMustacheTextImplementation", "wrapComponent");
                                    c1gbA01 = this.A09.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 63) {
                                if (A0D()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetextv2.InformTreatmentMustacheTextV2Implementation", "wrapComponent");
                                    c1gbA01 = this.A08.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 58) {
                                if (A0C()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation", "wrapComponent");
                                    c1gbA01 = this.A07.A00(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 59) {
                                if (A03()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.feedback.gutterfeedback.AIFeedbackGutterDecoration", "wrapComponent");
                                    c1gbA01 = this.A02.A02(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 65) {
                                if (A02()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.feedback.aibuttonrail.AIButtonRailDecorator", "wrapComponent");
                                    c1gbA01 = this.A01.A01(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                                return null;
                            }
                            if (i == 66) {
                                if (A05()) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.business.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration", "wrapComponent");
                                    c1gbA01 = this.A03.A01(c1gb, c41681s6);
                                    j2 = c1ye.A00;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                    }
                                }
                            } else if (i == 67 && A04()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.aibot.remindersandsubscriptions.reminders.RemindersAndSubscriptionsDecorator", "wrapComponent");
                                throw AnonymousClass001.A0R("wrapComponent");
                            }
                            return null;
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        j = c1ye.A00;
                        if (!Systrace.A0F(j)) {
                            throw th;
                        }
                    }
                    return c1gbA01;
                } catch (Exception e3) {
                    throw e3;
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
}
