package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.dialtone.plugins.messenger.messagenux.DialtoneNuxDecoration;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.aibot.plugins.feedback.aibuttonrail.AIButtonRailDecorator;
import com.facebook.messaging.aibot.plugins.feedback.gutterfeedback.AIFeedbackGutterDecoration;
import com.facebook.messaging.business.plugins.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration;
import com.facebook.messaging.model.messages.Message;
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
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8bA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178978bA {
    public final InterfaceC22091AfZ A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public C178978bA(final Context context, final C0X0 c0x0, final FbUserSession fbUserSession, final AbstractC90674Kz abstractC90674Kz, final InterfaceC187048r6 interfaceC187048r6, final InterfaceC141096ir interfaceC141096ir, final C134776Tz c134776Tz, final InterfaceC165037nE interfaceC165037nE, final InterfaceC22117Afz interfaceC22117Afz, final C178368a2 c178368a2, final C181488gO c181488gO, final EnumC182458iJ enumC182458iJ, final Capabilities capabilities, String str, final boolean z) {
        InterfaceC22091AfZ aae;
        switch (str.hashCode()) {
            case 84277:
                if (str.equals("Top")) {
                    aae = new InterfaceC22091AfZ(context, c0x0, fbUserSession, abstractC90674Kz, interfaceC187048r6, interfaceC141096ir, c134776Tz, interfaceC165037nE, interfaceC22117Afz, c178368a2, c181488gO, capabilities) { // from class: X.8bB
                        public int[] A01;
                        public final Context A02;
                        public final C0X0 A03;
                        public final FbUserSession A04;
                        public final AbstractC90674Kz A06;
                        public final InterfaceC187048r6 A07;
                        public final InterfaceC141096ir A09;
                        public final C134776Tz A0A;
                        public final InterfaceC165037nE A0B;
                        public final InterfaceC22117Afz A0C;
                        public final C178368a2 A0D;
                        public final C181488gO A0E;
                        public final Capabilities A0F;
                        public final C4H2 A05 = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A08 = C1YE.A01;

                        {
                            this.A02 = context;
                            this.A0E = c181488gO;
                            this.A07 = interfaceC187048r6;
                            this.A03 = c0x0;
                            this.A06 = abstractC90674Kz;
                            this.A0D = c178368a2;
                            this.A0F = capabilities;
                            this.A0A = c134776Tz;
                            this.A0B = interfaceC165037nE;
                            this.A09 = interfaceC141096ir;
                            this.A0C = interfaceC22117Afz;
                            this.A04 = fbUserSession;
                        }

                        @Override // p000X.InterfaceC22091AfZ
                        public int[] B1e() {
                            int[] iArr = this.A01;
                            if (iArr != null) {
                                return iArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = 0;
                                this.A00 = 0;
                            }
                            int[] iArr2 = new int[i];
                            this.A01 = iArr2;
                            return iArr2;
                        }

                        @Override // p000X.InterfaceC22091AfZ
                        public C1GB DLz(C1GB c1gb, C41681s6 c41681s6, int i) {
                            C18N.A19();
                            C1YE c1ye = this.A08;
                            c1ye.A05("messaging.threadview.message.decorations.topbottom.TopBottomMessageDecorationInterfaceSpec", "wrapComponent");
                            c1ye.A00();
                            return null;
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            case 802550751:
                if (str.equals("Bottom_Pinned_Messages")) {
                    aae = new AAE(context, c0x0, fbUserSession, abstractC90674Kz, interfaceC187048r6, interfaceC141096ir, c134776Tz, interfaceC165037nE, interfaceC22117Afz, c178368a2, c181488gO, enumC182458iJ, capabilities, z);
                    break;
                }
                throw C18P.A0h(str);
            case 1995605579:
                if (str.equals("Bottom")) {
                    aae = new InterfaceC22091AfZ(context, c0x0, fbUserSession, abstractC90674Kz, interfaceC187048r6, interfaceC141096ir, c134776Tz, interfaceC165037nE, interfaceC22117Afz, c178368a2, c181488gO, enumC182458iJ, capabilities, z) { // from class: X.8bD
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
                        public Object A0S;
                        public int[] A0T;
                        public final Context A0U;
                        public final C0X0 A0V;
                        public final FbUserSession A0W;
                        public final AbstractC90674Kz A0Y;
                        public final InterfaceC187048r6 A0Z;
                        public final InterfaceC141096ir A0b;
                        public final C134776Tz A0c;
                        public final InterfaceC165037nE A0d;
                        public final InterfaceC22117Afz A0e;
                        public final C178368a2 A0f;
                        public final C181488gO A0g;
                        public final EnumC182458iJ A0h;
                        public final Capabilities A0i;
                        public final boolean A0j;
                        public final C4H2 A0X = C1Y9.A02;
                        public int A00 = -1;
                        public final C1YE A0a = C1YE.A01;

                        {
                            this.A0U = context;
                            this.A0g = c181488gO;
                            this.A0h = enumC182458iJ;
                            this.A0Z = interfaceC187048r6;
                            this.A0V = c0x0;
                            this.A0Y = abstractC90674Kz;
                            this.A0f = c178368a2;
                            this.A0i = capabilities;
                            this.A0c = c134776Tz;
                            this.A0d = interfaceC165037nE;
                            this.A0b = interfaceC141096ir;
                            this.A0j = z;
                            this.A0e = interfaceC22117Afz;
                            this.A0W = fbUserSession;
                        }

                        @NeverInline
                        public static AIFeedbackGutterDecoration A00(FbUserSession fbUserSession2, InterfaceC187048r6 interfaceC187048r62, C181488gO c181488gO2) {
                            C18Q.A0W(c181488gO2, interfaceC187048r62, fbUserSession2);
                            AIFeedbackGutterDecoration aIFeedbackGutterDecoration = new AIFeedbackGutterDecoration();
                            aIFeedbackGutterDecoration.A02 = c181488gO2;
                            aIFeedbackGutterDecoration.A01 = interfaceC187048r62;
                            aIFeedbackGutterDecoration.A00 = fbUserSession2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return aIFeedbackGutterDecoration;
                        }

                        @NeverInline
                        public static BusinessResponseFeedbackGutterDecoration A01(FbUserSession fbUserSession2, InterfaceC187048r6 interfaceC187048r62, C181488gO c181488gO2) {
                            C18Q.A0W(c181488gO2, interfaceC187048r62, fbUserSession2);
                            BusinessResponseFeedbackGutterDecoration businessResponseFeedbackGutterDecoration = new BusinessResponseFeedbackGutterDecoration();
                            businessResponseFeedbackGutterDecoration.A02 = c181488gO2;
                            businessResponseFeedbackGutterDecoration.A01 = interfaceC187048r62;
                            businessResponseFeedbackGutterDecoration.A00 = fbUserSession2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return businessResponseFeedbackGutterDecoration;
                        }

                        @NeverInline
                        public static ChatEntityUserControlMessageFooterDecoration A02(FbUserSession fbUserSession2, InterfaceC187048r6 interfaceC187048r62, C181488gO c181488gO2) {
                            C18Q.A0W(c181488gO2, interfaceC187048r62, fbUserSession2);
                            ChatEntityUserControlMessageFooterDecoration chatEntityUserControlMessageFooterDecoration = new ChatEntityUserControlMessageFooterDecoration();
                            chatEntityUserControlMessageFooterDecoration.A02 = c181488gO2;
                            chatEntityUserControlMessageFooterDecoration.A01 = interfaceC187048r62;
                            chatEntityUserControlMessageFooterDecoration.A00 = fbUserSession2;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return chatEntityUserControlMessageFooterDecoration;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x004c, all -> 0x0052, TryCatch #1 {Exception -> 0x004c, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0047, B:20:0x0049, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A03() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0B == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("dialtone.messenger.messagenux.DialtoneNuxDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.dialtone.plugins.messenger.MessengerKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179088bO.A00 != i || (bool = AbstractC179088bO.A01) == null) ? AbstractC179088bO.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Object obj = DialtoneNuxDecoration.A01(this.A0U, this.A0W, this.A0g, this.A0h) ? C1Y5.A02 : C1Y5.A03;
                                            this.A0B = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0B = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0B != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x0057, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A04() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0C == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.aibot.feedback.aibuttonrail.AIButtonRailDecorator");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.aibot.plugins.feedback.AiBotFeedbackKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            FbUserSession fbUserSession2 = this.A0W;
                                            if (AIButtonRailDecorator.A00(fbUserSession2, c181488gO2)) {
                                                this.A01 = AbstractC202189iX.A00(this.A0V, fbUserSession2, this.A0Z, this.A0b, this.A0c, this.A0d, c181488gO2, this.A0i);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0C = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0C = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0C != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0050, all -> 0x0056, TryCatch #0 {Exception -> 0x0050, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x004d, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A05() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0D == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.aibot.feedback.gutterfeedback.AIFeedbackGutterDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.aibot.plugins.feedback.AiBotFeedbackKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC178028Yl.A00 != i || (bool = AbstractC178028Yl.A01) == null) ? AbstractC178028Yl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            FbUserSession fbUserSession2 = this.A0W;
                                            if (AIFeedbackGutterDecoration.A01(fbUserSession2, c181488gO2)) {
                                                this.A02 = A00(fbUserSession2, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0D = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0D = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0D != C1Y5.A03;
                        }

                        private boolean A06() {
                            int i;
                            if (this.A0E == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.aibot.remindersandsubscriptions.reminders.RemindersAndSubscriptionsDecorator");
                                try {
                                    try {
                                        if (this.A0X.BZU("com.facebook.messaging.aibot.plugins.remindersandsubscriptions.RemindersAndSubscriptionsKillSwitch") == null && (AbstractC179268bl.A00 != (i = C1Y5.A00) || AbstractC179268bl.A01 == null)) {
                                            AbstractC179268bl.A00(c1ye, atomicInteger, i);
                                        }
                                        this.A0E = C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0E = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0E != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0050, all -> 0x0056, TryCatch #0 {Exception -> 0x0050, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0043, B:20:0x004d, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A07() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0F == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.business.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.business.plugins.feedback.BusinessFeedbackKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179248bi.A00 != i || (bool = AbstractC179248bi.A01) == null) ? AbstractC179248bi.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            FbUserSession fbUserSession2 = this.A0W;
                                            if (BusinessResponseFeedbackGutterDecoration.A00(fbUserSession2, c181488gO2)) {
                                                this.A03 = A01(fbUserSession2, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0F = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0F = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0F != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0050, all -> 0x0056, TryCatch #0 {Exception -> 0x0050, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0041, B:20:0x004d, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A08() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0G == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.quickpromotion.chatentity.usercontrol.messagefooterdecoration.ChatEntityUserControlMessageFooterDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.quickpromotion.chatentity.plugins.usercontrol.QuickpromotionChatentityUsercontrolKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC183628kY.A00 != i || (bool = AbstractC183628kY.A01) == null) ? AbstractC183628kY.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            if (ChatEntityUserControlMessageFooterDecoration.A01(c181488gO2)) {
                                                this.A04 = A02(this.A0W, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0G = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0G = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0G != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0037, B:17:0x0045, B:18:0x0047, B:14:0x0034, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:32:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A09() {
                            boolean zBooleanValue;
                            if (this.A0H == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.reactions.reactions.messagenux.decoration.MessageNuxDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.reactions.plugins.reactions.ReactionsReactionsKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC183848kw.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC183848kw.A01(c1ye, atomicInteger, i);
                                        }
                                        if (zBooleanValue) {
                                            Object obj = AbstractC179018bF.A00(this.A0U, this.A0W, this.A0f, this.A0g) ? C1Y5.A02 : C1Y5.A03;
                                            this.A0H = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0H = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0H != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0051, all -> 0x0057, TryCatch #1 {Exception -> 0x0051, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0041, B:20:0x004e, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0A() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0I == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.threadview.mustachetext.decoration.MustacheTextDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.threadview.plugins.mustachetext.ThreadviewMustachetextKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179068bL.A00 != i || (bool = AbstractC179068bL.A01) == null) ? AbstractC179068bL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            if (AbstractC179078bM.A00(c181488gO2)) {
                                                this.A05 = new MustacheTextDecoration(this.A0W, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0I = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0I = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0I != C1Y5.A03;
                        }

                        private boolean A0B() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0J == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.threadview.readstatus.decoration.MessageReadStateDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.threadview.plugins.readstatus.ThreadviewReadstatusKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC177988Ye.A00 != i || (bool = AbstractC177988Ye.A01) == null) ? AbstractC177988Ye.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        this.A0J = (zA00 && MessageReadStateDecoration.A01(this.A0W, this.A0g)) ? C1Y5.A02 : C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0J = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0J != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0045, B:20:0x0047, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0C() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0K == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.threadview.senderror.indicator.SendErrorDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.threadview.plugins.senderror.ThreadviewSenderrorKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC178618aV.A00 != i || (bool = AbstractC178618aV.A01) == null) ? AbstractC178618aV.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            C24750yX.A0G(c181488gO2, 0);
                                            Object obj = AbstractC178448aC.A01(c181488gO2) ? C1Y5.A02 : C1Y5.A03;
                                            this.A0K = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0K = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0K != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:29:0x0061 A[Catch: Exception -> 0x006d, all -> 0x0073, TryCatch #1 {Exception -> 0x006d, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004a, B:19:0x004e, B:31:0x0066, B:33:0x006a, B:30:0x0063, B:27:0x005d, B:29:0x0061, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:47:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0D() {
                            boolean zA00;
                            Boolean bool;
                            C8YD c8yd;
                            int iOrdinal;
                            if (this.A0L == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.threadview.sendstatus.decoration.MessageSendStateDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.threadview.plugins.sendstatus.ThreadviewSendstatusKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC52412Tz.A00 != i || (bool = AbstractC52412Tz.A01) == null) ? AbstractC52412Tz.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            FbUserSession fbUserSession2 = this.A0W;
                                            C24750yX.A0G(c181488gO2, 0);
                                            C24750yX.A0G(fbUserSession2, 1);
                                            C272118f.A01(67706);
                                            Object obj = (c181488gO2.A0Z || (c8yd = c181488gO2.A07) == null || ((iOrdinal = c8yd.ordinal()) == 0 ? !c181488gO2.A0h : !((iOrdinal == 1 || iOrdinal == 3 || iOrdinal == 2) && c181488gO2.A0i))) ? C1Y5.A03 : C1Y5.A02;
                                            this.A0L = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0L = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0L != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0057, all -> 0x005d, TryCatch #0 {Exception -> 0x0057, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0045, B:20:0x0054, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0E() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0M == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.enforcementfairness.takedown.message.mustachetext.MessageTakeDownMustacheTextImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.enforcementfairness.plugins.takedown.message.WellbeingEnforcementfairnessTakedownMessageKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179098bR.A00 != i || (bool = AbstractC179098bR.A01) == null) ? AbstractC179098bR.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            C24750yX.A0G(c181488gO2, 0);
                                            if (c181488gO2.A09 == EnumC113165Sn.A02) {
                                                this.A06 = new MessageTakeDownMustacheTextImplementation(this.A0U, this.A0W, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0M = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0M = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0M != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0045, B:20:0x0055, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0F() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0N == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetext.InformTreatmentMustacheTextImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.WellbeingSafetyecosystemBroadcastchannelsInformtreatmentKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179128bU.A00 != i || (bool = AbstractC179128bU.A01) == null) ? AbstractC179128bU.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            C24750yX.A0G(c181488gO2, 0);
                                            if (c181488gO2.A03.A25) {
                                                this.A07 = AbstractC203419kk.A00(this.A0U, this.A0V, this.A0W, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0N = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0N = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0N != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[Catch: Exception -> 0x0052, all -> 0x0058, TryCatch #1 {Exception -> 0x0052, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x003f, B:19:0x004f, B:18:0x004d, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:33:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0G() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0O == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.safetyecosystem.broadcastchannels.informtreatment.informtreatmentmustachetextv2.InformTreatmentMustacheTextV2Implementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.safetyecosystem.broadcastchannels.plugins.informtreatment.WellbeingSafetyecosystemBroadcastchannelsInformtreatmentKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179128bU.A00 != i || (bool = AbstractC179128bU.A01) == null) ? AbstractC179128bU.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            FbUserSession fbUserSession2 = this.A0W;
                                            if (AbstractC179138bV.A00(fbUserSession2, c181488gO2)) {
                                                this.A08 = new InformTreatmentMustacheTextV2Implementation(this.A0U, fbUserSession2, this.A0Z, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0O = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0O = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0O != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x005c, all -> 0x0062, TryCatch #1 {Exception -> 0x005c, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0045, B:21:0x0049, B:22:0x0059, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:36:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0H() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0P == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.adminassist.spammitigation.SpamMustacheTextImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.adminassist.WellbeingSafetyecosystemCommunitymessagingAdminassistKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC179118bT.A00 != i || (bool = AbstractC179118bT.A01) == null) ? AbstractC179118bT.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            C181488gO c181488gO2 = this.A0g;
                                            InterfaceC187048r6 interfaceC187048r62 = this.A0Z;
                                            C24750yX.A0G(c181488gO2, 0);
                                            if (c181488gO2.A0a || !c181488gO2.A0k) {
                                                obj = C1Y5.A03;
                                            } else {
                                                this.A09 = Cf4.A00(this.A0U, this.A0V, this.A0W, interfaceC187048r62, c181488gO2, this.A0i);
                                                obj = C1Y5.A02;
                                            }
                                            this.A0P = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0P = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0P != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0054, all -> 0x005a, TryCatch #1 {Exception -> 0x0054, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0047, B:20:0x0051, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0I() {
                            boolean zA00;
                            Boolean bool;
                            Object obj;
                            if (this.A0Q == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.safetyecosystem.communitymessaging.postsendfriction.mustachetext.PostSendFrictionMustacheTextImplementation");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.safetyecosystem.communitymessaging.plugins.postsendfriction.WellbeingSafetyecosystemCommunitymessagingPostsendfrictionKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC183668kc.A00 != i || (bool = AbstractC183668kc.A01) == null) ? AbstractC183668kc.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            FbUserSession fbUserSession2 = this.A0W;
                                            Context context2 = this.A0U;
                                            C181488gO c181488gO2 = this.A0g;
                                            InterfaceC187048r6 interfaceC187048r62 = this.A0Z;
                                            if (AbstractC179108bS.A00(context2, fbUserSession2, c181488gO2)) {
                                                this.A0A = Cf5.A00(context2, this.A0V, fbUserSession2, interfaceC187048r62, c181488gO2);
                                                obj = C1Y5.A02;
                                            } else {
                                                obj = C1Y5.A03;
                                            }
                                            this.A0Q = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0Q = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0Q != C1Y5.A03;
                        }

                        private boolean A0J() {
                            boolean zBooleanValue;
                            if (this.A0R == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.topbottommessagedecoration.GroupProtectionsNuxDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
                                        if (boolBZU != null) {
                                            zBooleanValue = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            Boolean boolA00 = AbstractC54042au.A00(i);
                                            zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC54042au.A01(c1ye, atomicInteger, i);
                                        }
                                        this.A0R = (zBooleanValue && GroupProtectionsNuxDecoration.A00(this.A0U, this.A0W, this.A0g)) ? C1Y5.A02 : C1Y5.A03;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    } catch (Exception e) {
                                        this.A0R = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0R != C1Y5.A03;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x004c, all -> 0x0052, TryCatch #1 {Exception -> 0x004c, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0047, B:20:0x0049, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                        */
                        private boolean A0K() {
                            boolean zA00;
                            Boolean bool;
                            if (this.A0S == null) {
                                AtomicInteger atomicInteger = C1Y5.A04;
                                atomicInteger.getAndIncrement();
                                C1YE c1ye = this.A0a;
                                c1ye.A02("zero.messenger.messenger.semi.nux.SemiFreeNuxDecoration");
                                try {
                                    try {
                                        Boolean boolBZU = this.A0X.BZU("com.facebook.zero.messenger.plugins.messenger.MessengerMessengerKillSwitch");
                                        if (boolBZU != null) {
                                            zA00 = boolBZU.booleanValue();
                                        } else {
                                            int i = C1Y5.A00;
                                            zA00 = (AbstractC181178fl.A00 != i || (bool = AbstractC181178fl.A01) == null) ? AbstractC181178fl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                                        }
                                        if (zA00) {
                                            Object obj = SemiFreeNuxDecoration.A01(this.A0U, this.A0W, this.A0g, this.A0h) ? C1Y5.A02 : C1Y5.A03;
                                            this.A0S = obj;
                                            long j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                                C0CT.A00(j, -1763805368);
                                            }
                                        }
                                    } catch (Exception e) {
                                        this.A0S = C1Y5.A03;
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    C18P.A17(c1ye);
                                    throw th;
                                }
                            }
                            return this.A0S != C1Y5.A03;
                        }

                        @Override // p000X.InterfaceC22091AfZ
                        public int[] B1e() {
                            int[] iArr = this.A0T;
                            if (iArr != null) {
                                return iArr;
                            }
                            int i = this.A00;
                            if (i == -1) {
                                i = A0J() ? 1 : 0;
                                if (A09()) {
                                    i++;
                                }
                                if (A0K()) {
                                    i++;
                                }
                                if (A0A()) {
                                    i++;
                                }
                                if (A0D()) {
                                    i++;
                                }
                                if (A0B()) {
                                    i++;
                                }
                                if (A0C()) {
                                    i++;
                                }
                                if (A03()) {
                                    i++;
                                }
                                if (A08()) {
                                    i++;
                                }
                                if (A0E()) {
                                    i++;
                                }
                                if (A0I()) {
                                    i++;
                                }
                                if (A0H()) {
                                    i++;
                                }
                                if (A0G()) {
                                    i++;
                                }
                                if (A0F()) {
                                    i++;
                                }
                                if (A05()) {
                                    i++;
                                }
                                if (A04()) {
                                    i++;
                                }
                                if (A07()) {
                                    i++;
                                }
                                if (A06()) {
                                    i++;
                                }
                                this.A00 = i;
                            }
                            int[] iArr2 = new int[i];
                            int i2 = 0;
                            if (A0J()) {
                                iArr2[0] = 38;
                                i2 = 1;
                            }
                            if (A09()) {
                                iArr2[i2] = 25;
                                i2++;
                            }
                            if (A0K()) {
                                iArr2[i2] = 26;
                                i2++;
                            }
                            if (A0A()) {
                                iArr2[i2] = 45;
                                i2++;
                            }
                            if (A0D()) {
                                iArr2[i2] = 27;
                                i2++;
                            }
                            if (A0B()) {
                                iArr2[i2] = 28;
                                i2++;
                            }
                            if (A0C()) {
                                iArr2[i2] = 29;
                                i2++;
                            }
                            if (A03()) {
                                iArr2[i2] = 31;
                                i2++;
                            }
                            if (A08()) {
                                iArr2[i2] = 44;
                                i2++;
                            }
                            if (A0E()) {
                                iArr2[i2] = 52;
                                i2++;
                            }
                            if (A0I()) {
                                iArr2[i2] = 54;
                                i2++;
                            }
                            if (A0H()) {
                                iArr2[i2] = 53;
                                i2++;
                            }
                            if (A0G()) {
                                iArr2[i2] = 63;
                                i2++;
                            }
                            if (A0F()) {
                                iArr2[i2] = 58;
                                i2++;
                            }
                            if (A05()) {
                                iArr2[i2] = 59;
                                i2++;
                            }
                            if (A04()) {
                                iArr2[i2] = 65;
                                i2++;
                            }
                            if (A07()) {
                                iArr2[i2] = 66;
                                i2++;
                            }
                            if (A06()) {
                                iArr2[i2] = 67;
                            }
                            this.A0T = iArr2;
                            return iArr2;
                        }

                        @Override // p000X.InterfaceC22091AfZ
                        public C1GB DLz(C1GB c1gb, C41681s6 c41681s6, int i) {
                            long j;
                            C1GB c1gbA01;
                            long j2;
                            boolean zA0F;
                            AtomicInteger atomicInteger = C1Y5.A04;
                            atomicInteger.getAndIncrement();
                            C1YE c1ye = this.A0a;
                            c1ye.A05("messaging.threadview.message.decorations.topbottom.TopBottomMessageDecorationInterfaceSpec", "wrapComponent");
                            try {
                                try {
                                    try {
                                        if (i == 38) {
                                            if (A0J()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.wellbeing.selfremediation.groupprotections.topbottommessagedecoration.GroupProtectionsNuxDecoration", "wrapComponent");
                                                InterfaceC187048r6 interfaceC187048r62 = this.A0Z;
                                                C18O.A1N(c1gb, 2, interfaceC187048r62);
                                                C26u c26uA0V = AbstractC165607oQ.A0V(c1gb, c41681s6);
                                                C195389Jl c195389Jl = new C195389Jl();
                                                c195389Jl.A00 = interfaceC187048r62;
                                                c1gbA01 = AbstractC165617oR.A0G(c26uA0V, c195389Jl);
                                                if (zA0F) {
                                                    C0CT.A00(j2, 820237276);
                                                }
                                            }
                                            return null;
                                        }
                                        if (i == 25) {
                                            if (A09()) {
                                                atomicInteger.getAndIncrement();
                                                c1ye.A04("messaging.reactions.reactions.messagenux.decoration.MessageNuxDecoration", "wrapComponent");
                                                C181488gO c181488gO2 = this.A0g;
                                                InterfaceC187048r6 interfaceC187048r63 = this.A0Z;
                                                C0X0 c0x02 = this.A0V;
                                                C178368a2 c178368a22 = this.A0f;
                                                c1gbA01 = MessageNuxDecoration.A00(c0x02, this.A0W, c1gb, c41681s6, interfaceC187048r63, this.A0b, c178368a22, c181488gO2);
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
                                                    if (A0K()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("zero.messenger.messenger.semi.nux.SemiFreeNuxDecoration", "wrapComponent");
                                                        c1gbA01 = SemiFreeNuxDecoration.A00(c1gb, c41681s6, this.A0g);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 45) {
                                                    if (A0A()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadview.mustachetext.decoration.MustacheTextDecoration", "wrapComponent");
                                                        c1gbA01 = this.A05.A00(c1gb, c41681s6);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 27) {
                                                    if (A0D()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadview.sendstatus.decoration.MessageSendStateDecoration", "wrapComponent");
                                                        C181488gO c181488gO3 = this.A0g;
                                                        final InterfaceC187048r6 interfaceC187048r64 = this.A0Z;
                                                        final boolean z2 = this.A0j;
                                                        final FbUserSession fbUserSession2 = this.A0W;
                                                        C24750yX.A0G(c1gb, 1);
                                                        C24750yX.A0G(c181488gO3, 2);
                                                        C24750yX.A0G(interfaceC187048r64, 3);
                                                        C24750yX.A0G(fbUserSession2, 5);
                                                        try {
                                                            ComponentsSystrace.A01("createDeliveryStatusComponent");
                                                            C272118f.A01(67706);
                                                            C26u c26uA01 = C26D.A01(c41681s6, null, 0);
                                                            c26uA01.A2P(c1gb);
                                                            final Message message = c181488gO3.A03;
                                                            C24750yX.A0B(message);
                                                            final C8YD c8yd = c181488gO3.A07;
                                                            if (c8yd == null) {
                                                                c8yd = C8YD.A06;
                                                            }
                                                            final Long l = c181488gO3.A0H;
                                                            c26uA01.A2P(new C1H4(fbUserSession2, interfaceC187048r64, message, c8yd, l, z2) { // from class: X.8m1
                                                                public final long A00 = 3000;
                                                                public final C8YD A01;
                                                                public final Long A02;
                                                                public final FbUserSession A03;
                                                                public final InterfaceC187048r6 A04;
                                                                public final Message A05;
                                                                public final boolean A06;

                                                                {
                                                                    this.A03 = fbUserSession2;
                                                                    this.A05 = message;
                                                                    this.A01 = c8yd;
                                                                    this.A02 = l;
                                                                    this.A04 = interfaceC187048r64;
                                                                    this.A06 = z2;
                                                                }

                                                                @Override // p000X.C1H4
                                                                public C1GB render(C479229a c479229a) {
                                                                    C24750yX.A0G(c479229a, 0);
                                                                    boolean z3 = this.A06;
                                                                    long j3 = 0;
                                                                    if (!z3) {
                                                                        long j4 = this.A00;
                                                                        if (j4 != 0 && this.A01 == C8YD.A09) {
                                                                            Long l2 = this.A02;
                                                                            if (l2 != null) {
                                                                                long time = new Date().getTime() - l2.longValue();
                                                                                if (time > 0) {
                                                                                    j4 -= time;
                                                                                    if (j4 < 0) {
                                                                                        j4 = 0;
                                                                                    }
                                                                                }
                                                                            }
                                                                            j3 = j4;
                                                                        }
                                                                    }
                                                                    C1075453g c1075453gA00 = C5EN.A00(c479229a, C184508m2.A00);
                                                                    C2JG c2jgA00 = C2JB.A00(c479229a, new C186508q9(j3, 0));
                                                                    C8YD c8yd2 = this.A01;
                                                                    C2JI.A00(c479229a, new C186708qU(c1075453gA00, c2jgA00, 0, j3), new Object[]{c8yd2});
                                                                    EnumC49622Gn enumC49622Gn = EnumC49622Gn.FLEX_END;
                                                                    C28u c28u = C28u.CENTER;
                                                                    C29Y c29y = C29X.A02;
                                                                    C29X c29x = new C29X(null, new C61692qy(C0RG.A0C, true, 2));
                                                                    C41681s6 c41681s62 = c479229a.A06;
                                                                    C2H4 c2h4 = new C2H4(c41681s62, new ArrayList());
                                                                    if (((Boolean) c2jgA00.A00()).booleanValue()) {
                                                                        c2h4.A00(new C184518m3(this.A03, this.A04, this.A05, c8yd2, z3));
                                                                    }
                                                                    return C2H5.A0g(c41681s62, c2h4, c29x, null, null, c28u, enumC49622Gn, null, false);
                                                                }
                                                            });
                                                            c1gbA01 = c26uA01.A00;
                                                            j2 = c1ye.A00;
                                                            if (Systrace.A0F(j2)) {
                                                                C0CT.A00(j2, 820237276);
                                                            }
                                                        } finally {
                                                            ComponentsSystrace.A00();
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 28) {
                                                    if (A0B()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadview.readstatus.decoration.MessageReadStateDecoration", "wrapComponent");
                                                        AbstractC90674Kz abstractC90674Kz2 = this.A0Y;
                                                        C181488gO c181488gO4 = this.A0g;
                                                        c1gbA01 = MessageReadStateDecoration.A00(this.A0W, abstractC90674Kz2, c1gb, c41681s6, this.A0Z, c181488gO4, this.A0j);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 29) {
                                                    if (A0C()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.threadview.senderror.indicator.SendErrorDecoration", "wrapComponent");
                                                        try {
                                                            try {
                                                                C181488gO c181488gO5 = this.A0g;
                                                                c1gbA01 = SendErrorDecoration.A00(this.A0W, c1gb, c41681s6, this.A0Z, c181488gO5);
                                                                j2 = c1ye.A00;
                                                                if (Systrace.A0F(j2)) {
                                                                    C0CT.A00(j2, 820237276);
                                                                }
                                                            } finally {
                                                                th = th;
                                                                j = c1ye.A00;
                                                                if (!Systrace.A0F(j)) {
                                                                }
                                                                C0CT.A00(j, 820237276);
                                                                throw th;
                                                            }
                                                        } catch (Exception e) {
                                                            throw e;
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 31) {
                                                    if (A03()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("dialtone.messenger.messagenux.DialtoneNuxDecoration", "wrapComponent");
                                                        c1gbA01 = DialtoneNuxDecoration.A00(this.A0W, c1gb, c41681s6, this.A0g);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                    return null;
                                                }
                                                if (i == 44) {
                                                    if (A08()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A0E()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A0I()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A0H()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A0G()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A0F()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A05()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A04()) {
                                                        atomicInteger.getAndIncrement();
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
                                                    if (A07()) {
                                                        atomicInteger.getAndIncrement();
                                                        c1ye.A04("messaging.business.feedback.gutterfeedback.BusinessResponseFeedbackGutterDecoration", "wrapComponent");
                                                        c1gbA01 = this.A03.A01(c1gb, c41681s6);
                                                        j2 = c1ye.A00;
                                                        if (Systrace.A0F(j2)) {
                                                            C0CT.A00(j2, 820237276);
                                                        }
                                                    }
                                                } else if (i == 67 && A06()) {
                                                    atomicInteger.getAndIncrement();
                                                    c1ye.A04("messaging.aibot.remindersandsubscriptions.reminders.RemindersAndSubscriptionsDecorator", "wrapComponent");
                                                    throw AnonymousClass001.A0R("wrapComponent");
                                                }
                                                return null;
                                            } catch (Throwable th) {
                                                th = th;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                            }
                                        } catch (Exception e2) {
                                            throw e2;
                                        }
                                        return c1gbA01;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                    }
                                } finally {
                                    c1ye.A00();
                                }
                            } catch (Exception e3) {
                                throw e3;
                            }
                        }
                    };
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        this.A00 = aae;
    }
}
