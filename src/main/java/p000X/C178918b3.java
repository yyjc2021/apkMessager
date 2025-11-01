package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin;
import com.facebook.messaging.bump.plugins.bump.sendercontext.BumpSenderContext;
import com.facebook.messaging.communitymessaging.plugins.chatcaptain.chatcaptainroleclick.ChatCaptainRoleClickImplementation;
import com.facebook.messaging.communitymessaging.plugins.takedowns.messagetakedownsendername.MessageTakedownSenderNameImplementation;
import com.facebook.messaging.editmessage.plugins.editmessage.sendercontext.EditMessageDecorationImplementation;
import com.facebook.messaging.forward.plugins.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration;
import com.facebook.messaging.forward.plugins.forward.messageindicator.MessageForwardIndicatorDecoration;
import com.facebook.messaging.groups.plugins.core.sendername.SenderNameDecoration;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.msys.thread.editwithai.message.plugins.eyebrow.EditedWithAiEyebrowTextImplementation;
import com.facebook.messaging.pinnedmessages.plugins.production.sendercontextdecoration.PinnedMessageSenderContext;
import com.facebook.messaging.replies.plugins.replies.sendercontextv2.ReplySenderContextV2;
import com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.sendercontextdecoration.BlockedUserSenderContextDecorationImplementation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.presence.note.plugins.mention.mention.NoteMentionImplementation;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.note.NoteMetadata;
import dalvik.annotation.optimization.NeverInline;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.8b3 */
/* loaded from: classes5.dex */
public final class C178918b3 {
    public AiForwardAttributionContextualSnippetPlugin A00;
    public BumpSenderContext A01;
    public ChatCaptainRoleClickImplementation A02;
    public MessageTakedownSenderNameImplementation A03;
    public EditMessageDecorationImplementation A04;
    public MessageHighlyForwardIndicatorDecoration A05;
    public MessageForwardIndicatorDecoration A06;
    public EditedWithAiEyebrowTextImplementation A07;
    public PinnedMessageSenderContext A08;
    public ReplySenderContextV2 A09;
    public BlockedUserSenderContextDecorationImplementation A0A;
    public NoteMentionImplementation A0B;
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
    public Object A0T;
    public final Context A0U;
    public final C4H2 A0V = C1Y9.A02;
    public final C1YE A0W = C1YE.A01;
    public final C181488gO A0X;
    public final C0X0 A0Y;
    public final FbUserSession A0Z;
    public final InterfaceC187048r6 A0a;
    public final InterfaceC165037nE A0b;

    public C178918b3(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, InterfaceC165037nE interfaceC165037nE, C181488gO c181488gO) {
        this.A0U = context;
        this.A0X = c181488gO;
        this.A0a = interfaceC187048r6;
        this.A0Y = c0x0;
        this.A0Z = fbUserSession;
        this.A0b = interfaceC165037nE;
    }

    @NeverInline
    public static AiForwardAttributionContextualSnippetPlugin A00(Context context, C0X0 c0x0, C181488gO c181488gO) {
        C24750yX.A0J(context, c0x0);
        AiForwardAttributionContextualSnippetPlugin aiForwardAttributionContextualSnippetPlugin = new AiForwardAttributionContextualSnippetPlugin();
        aiForwardAttributionContextualSnippetPlugin.A02 = c181488gO;
        aiForwardAttributionContextualSnippetPlugin.A00 = context;
        aiForwardAttributionContextualSnippetPlugin.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aiForwardAttributionContextualSnippetPlugin;
    }

    @NeverInline
    public static ChatCaptainRoleClickImplementation A01(Context context, C0X0 c0x0, C181488gO c181488gO) {
        C24750yX.A0G(c0x0, 3);
        ChatCaptainRoleClickImplementation chatCaptainRoleClickImplementation = new ChatCaptainRoleClickImplementation();
        chatCaptainRoleClickImplementation.A00 = context;
        chatCaptainRoleClickImplementation.A02 = c181488gO;
        chatCaptainRoleClickImplementation.A01 = c0x0;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return chatCaptainRoleClickImplementation;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0051 A[Catch: Exception -> 0x0072, all -> 0x0078, TryCatch #1 {Exception -> 0x0072, blocks: (B:47:0x0013, B:49:0x001b, B:55:0x0033, B:57:0x0047, B:63:0x0054, B:65:0x0063, B:66:0x006f, B:61:0x0050, B:62:0x0051, B:50:0x0020, B:52:0x0028, B:53:0x002d), top: B:80:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0085  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C178918b3 c178918b3) {
        boolean zBooleanValue;
        Object obj;
        long j;
        if (c178918b3.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.aibot.core.forwardsnippet.AiForwardAttributionContextualSnippetPlugin");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5TB.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178918b3.A0X;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        AiForwardedMetadata aiForwardedMetadata = c181488gO.A03.A0m;
                        if (aiForwardedMetadata == null || !aiForwardedMetadata.A01) {
                            obj = C1Y5.A03;
                            c178918b3.A0G = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            C272118f.A01(67762);
                            if (C18N.A1X(C1CO.A08(), 36326296518679582L)) {
                                c178918b3.A00 = A00(c178918b3.A0U, c178918b3.A0Y, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178918b3.A0G = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x004a, B:58:0x0055, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178918b3.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.bump.bump.sendercontext.BumpSenderContext");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.bump.plugins.bump.BumpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8Z4.A00 != i || (bool = C8Z4.A01) == null) ? C8Z4.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        if (C8ZZ.A00(message)) {
                            c178918b3.A01 = new BumpSenderContext(c178918b3.A0U, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178918b3.A0H = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0071 A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #1 {Exception -> 0x0081, blocks: (B:52:0x0013, B:54:0x001b, B:62:0x0035, B:64:0x004a, B:66:0x0052, B:68:0x0056, B:70:0x0065, B:71:0x0067, B:76:0x0074, B:77:0x007e, B:75:0x0071, B:55:0x0020, B:57:0x0026, B:59:0x002a, B:60:0x002f), top: B:91:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        if (c178918b3.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.communitymessaging.chatcaptain.chatcaptainroleclick.ChatCaptainRoleClickImplementation");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.communitymessaging.plugins.chatcaptain.CommunitymessagingChatcaptainKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180978fL.A00 != i || (bool = AbstractC180978fL.A01) == null) ? AbstractC180978fL.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178918b3.A0U;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(c181488gO, 2);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (threadSummary == null || C8ZE.A01(c181488gO.A0F) || c181488gO.A0a) {
                            obj = C1Y5.A03;
                            c178918b3.A0I = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            C182198hj c182198hj = (C182198hj) AbstractC272018e.A05(67838);
                            ParticipantInfo participantInfo = c181488gO.A03.A0L;
                            if (c182198hj.A00(fbUserSession, threadSummary, participantInfo != null ? participantInfo.A0G : null)) {
                                c178918b3.A02 = A01(context, c178918b3.A0Y, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178918b3.A0I = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0036 A[Catch: Exception -> 0x005a, all -> 0x0060, TryCatch #1 {Exception -> 0x005a, blocks: (B:42:0x0013, B:44:0x001b, B:54:0x0039, B:56:0x004a, B:57:0x0057, B:53:0x0036, B:45:0x0020, B:47:0x0026, B:49:0x002a, B:50:0x002f), top: B:71:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178918b3.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.editmessage.editmessage.sendercontext.EditMessageDecorationImplementation");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.editmessage.plugins.editmessage.EditmessageEditmessageKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8YR.A00 != i || (bool = C8YR.A01) == null) ? C8YR.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178918b3.A0U;
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 1);
                        if (c181488gO.A03.A1I.intValue() > 0) {
                            c178918b3.A04 = new EditMessageDecorationImplementation(context, c178918b3.A0Z, c178918b3.A0b, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178918b3.A0J = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0036 A[Catch: Exception -> 0x0096, all -> 0x009c, TryCatch #0 {Exception -> 0x0096, blocks: (B:51:0x0013, B:53:0x001b, B:63:0x0039, B:65:0x005a, B:67:0x0060, B:69:0x0071, B:71:0x0080, B:73:0x008a, B:74:0x0093, B:62:0x0036, B:54:0x0020, B:56:0x0026, B:58:0x002a, B:59:0x002f), top: B:88:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178918b3.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.forward.forward.highlyforwardedmessageindicator.MessageHighlyForwardIndicatorDecoration");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.forward.plugins.forward.MessageForwardKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178848av.A00 != i || (bool = AbstractC178848av.A01) == null) ? AbstractC178848av.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178918b3.A0X;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C113755Vh c113755Vh = (C113755Vh) AbstractC272018e.A05(68352);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        boolean zA002 = C113755Vh.A00(message);
                        Integer num = message.A1J;
                        if (num != null) {
                            int iIntValue = num.intValue();
                            if (zA002) {
                                C0M4 c0m4 = c113755Vh.A01.A00;
                                if (iIntValue < C1Vd.A00(AbstractC189258vq.A00, C1CO.A09(c0m4), 5) || !C18N.A1X(C1CO.A09(c0m4), 36312956350568636L) || c113755Vh.A03(message.A1d, message.A1e)) {
                                    obj = C1Y5.A03;
                                } else {
                                    c178918b3.A05 = new MessageHighlyForwardIndicatorDecoration(fbUserSession, c181488gO);
                                    obj = C1Y5.A02;
                                }
                                c178918b3.A0K = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0K = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0036 A[Catch: Exception -> 0x0060, all -> 0x0066, TryCatch #0 {Exception -> 0x0060, blocks: (B:43:0x0013, B:45:0x001b, B:55:0x0039, B:57:0x0054, B:58:0x005d, B:54:0x0036, B:46:0x0020, B:48:0x0026, B:50:0x002a, B:51:0x002f), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178918b3.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.forward.forward.messageindicator.MessageForwardIndicatorDecoration");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.forward.plugins.forward.MessageForwardKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178848av.A00 != i || (bool = AbstractC178848av.A01) == null) ? AbstractC178848av.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 1);
                        C113755Vh c113755Vh = (C113755Vh) AbstractC272018e.A05(68352);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        if (c113755Vh.A01(message)) {
                            c178918b3.A06 = new MessageForwardIndicatorDecoration(fbUserSession);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178918b3.A0L = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0L = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0034 A[Catch: Exception -> 0x0048, all -> 0x004e, TryCatch #0 {Exception -> 0x0048, blocks: (B:41:0x0013, B:43:0x001b, B:51:0x0037, B:53:0x0043, B:54:0x0045, B:50:0x0034, B:44:0x0020, B:46:0x0028, B:47:0x002d), top: B:68:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C178918b3 c178918b3) {
        boolean zBooleanValue;
        if (c178918b3.A0M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.groups.core.sendername.SenderNameDecoration");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.groups.plugins.core.GroupsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5S6.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5S6.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        Object obj = SenderNameDecoration.A00(c178918b3.A0U, c178918b3.A0Z, c178918b3.A0X) ? C1Y5.A02 : C1Y5.A03;
                        c178918b3.A0M = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0M = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0M != C1Y5.A03;
    }

    public static boolean A09(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        if (c178918b3.A0N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.highlightstab.message.contextsnippet.orca.sendercontext.birthday.HighlightsTabBirthdaySenderContextImplementation");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.highlightstab.message.contextsnippet.orca.plugins.sendercontext.HighlightstabMessageContextsnippetOrcaSendercontextKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178958b8.A00 != i || (bool = AbstractC178958b8.A01) == null) ? AbstractC178958b8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C24750yX.A0G(c178918b3.A0X, 0);
                    }
                    c178918b3.A0N = C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178918b3.A0N = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0034 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:43:0x0013, B:45:0x001b, B:53:0x0037, B:55:0x0043, B:57:0x004b, B:58:0x0056, B:52:0x0034, B:46:0x0020, B:48:0x0028, B:49:0x002d), top: B:72:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C178918b3 c178918b3) {
        boolean zBooleanValue;
        Object obj;
        if (c178918b3.A0O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.pinnedmessages.production.sendercontextdecoration.PinnedMessageSenderContext");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C8YY.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 0);
                        if (!AbstractC178588aR.A00(c181488gO) || C2TH.A04(c181488gO.A05)) {
                            obj = C1Y5.A03;
                        } else {
                            c178918b3.A08 = new PinnedMessageSenderContext(c178918b3.A0Z, c181488gO);
                            obj = C1Y5.A02;
                        }
                        c178918b3.A0O = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0O = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x006b A[Catch: Exception -> 0x00a9, all -> 0x00af, TryCatch #0 {Exception -> 0x00a9, blocks: (B:57:0x0013, B:59:0x001b, B:67:0x0035, B:72:0x006e, B:74:0x0072, B:75:0x0074, B:77:0x0078, B:79:0x0084, B:80:0x0086, B:81:0x0089, B:83:0x00a0, B:71:0x006b, B:60:0x0020, B:62:0x0026, B:64:0x002a, B:65:0x002f), top: B:100:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0084 A[Catch: Exception -> 0x00a9, all -> 0x00af, TryCatch #0 {Exception -> 0x00a9, blocks: (B:57:0x0013, B:59:0x001b, B:67:0x0035, B:72:0x006e, B:74:0x0072, B:75:0x0074, B:77:0x0078, B:79:0x0084, B:80:0x0086, B:81:0x0089, B:83:0x00a0, B:71:0x006b, B:60:0x0020, B:62:0x0026, B:64:0x002a, B:65:0x002f), top: B:100:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0089 A[Catch: Exception -> 0x00a9, all -> 0x00af, TryCatch #0 {Exception -> 0x00a9, blocks: (B:57:0x0013, B:59:0x001b, B:67:0x0035, B:72:0x006e, B:74:0x0072, B:75:0x0074, B:77:0x0078, B:79:0x0084, B:80:0x0086, B:81:0x0089, B:83:0x00a0, B:71:0x006b, B:60:0x0020, B:62:0x0026, B:64:0x002a, B:65:0x002f), top: B:100:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        MessageRepliedTo messageRepliedTo;
        if (c178918b3.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.replies.replies.sendercontext.ReplySenderContext");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.replies.plugins.replies.RepliesRepliesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178608aU.A00 != i || (bool = AbstractC178608aU.A01) == null) ? AbstractC178608aU.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178918b3.A0X;
                        Context context = c178918b3.A0U;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(context, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C271918d c271918d = new C271918d(67778);
                        C8Z1 c8z1 = (C8Z1) C1C7.A02(null, fbUserSession, 68163);
                        C27801Bb c27801Bb = new C27801Bb(context, 67745);
                        Message message = c181488gO.A03;
                        if (c8z1.A02(message)) {
                            if (((message == null || (messageRepliedTo = message.A0G) == null) ? null : messageRepliedTo.A05) == EnumC182988jL.A03) {
                                if (((C183778ko) c27801Bb.get()).A00(fbUserSession, c181488gO)) {
                                    obj = C1Y5.A03;
                                }
                                c178918b3.A0P = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        } else {
                            c271918d.get();
                            C24750yX.A0B(message);
                            if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160333545746773L) && C8ZZ.A00(message)) {
                                if (((C183778ko) c27801Bb.get()).A00(fbUserSession, c181488gO)) {
                                    obj = C1Y5.A02;
                                }
                                c178918b3.A0P = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                            obj = C1Y5.A03;
                            c178918b3.A0P = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x005b A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #2 {Exception -> 0x0081, blocks: (B:49:0x0013, B:51:0x001b, B:59:0x0035, B:65:0x005e, B:67:0x0069, B:69:0x0075, B:70:0x007e, B:63:0x005a, B:64:0x005b, B:52:0x0020, B:54:0x0026, B:56:0x002a, B:57:0x002f), top: B:84:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0C(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178918b3.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.replies.replies.sendercontextv2.ReplySenderContextV2");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.replies.plugins.replies.RepliesRepliesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178608aU.A00 != i || (bool = AbstractC178608aU.A01) == null) ? AbstractC178608aU.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178918b3.A0U;
                        C181488gO c181488gO = c178918b3.A0X;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(fbUserSession, 2);
                        C27801Bb c27801Bb = new C27801Bb(context, 67745);
                        if (c181488gO.A0P != null) {
                            C272118f.A01(67424);
                            Message message = c181488gO.A03;
                            C24750yX.A0B(message);
                            if (C8ZZ.A00(message) || ((C183778ko) c27801Bb.get()).A00(fbUserSession, c181488gO)) {
                                obj = C1Y5.A03;
                            } else {
                                c178918b3.A09 = new ReplySenderContextV2(c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178918b3.A0Q = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x0057 A[Catch: Exception -> 0x0078, all -> 0x007e, TryCatch #1 {Exception -> 0x0078, blocks: (B:55:0x0013, B:57:0x001b, B:73:0x005a, B:75:0x006c, B:76:0x006e, B:72:0x0057, B:58:0x0020, B:60:0x0026, B:62:0x002a, B:63:0x002f, B:69:0x004e, B:66:0x0035, B:68:0x004b, B:80:0x0074, B:81:0x0077), top: B:96:0x0013, outer: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(C178918b3 c178918b3) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178918b3.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.userstatus.userstatus.replysendercontext.StatusReplySenderContext");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.userstatus.plugins.userstatus.UserStatusReplyKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178928b4.A00;
                        if (i2 != i || (bool = AbstractC178928b4.A01) == null) {
                            if (AbstractC178928b4.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.userstatus.userstatus.UserStatusReplyKillSwitch");
                                try {
                                    try {
                                        AbstractC272018e.A05(68274);
                                        AbstractC178928b4.A01 = true;
                                        AbstractC178928b4.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178928b4.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 0);
                        Object obj = c181488gO.A03.A1C.containsKey("lightweight_status_reply") ? C1Y5.A02 : C1Y5.A03;
                        c178918b3.A0R = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178918b3.A0R = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0034 A[Catch: Exception -> 0x0065, all -> 0x006b, TryCatch #1 {Exception -> 0x0065, blocks: (B:40:0x0013, B:42:0x001b, B:50:0x0037, B:52:0x0059, B:53:0x0062, B:49:0x0034, B:43:0x0020, B:45:0x0028, B:46:0x002d), top: B:67:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C178918b3 c178918b3) {
        boolean zBooleanValue;
        Object obj;
        if (c178918b3.A0S == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("messaging.wellbeing.selfremediation.groupprotections.sendercontextdecoration.BlockedUserSenderContextDecorationImplementation");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.messaging.wellbeing.selfremediation.plugins.groupprotections.WellbeingSelfremediationGroupprotectionsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC54042au.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC54042au.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178918b3.A0X;
                        FbUserSession fbUserSession = c178918b3.A0Z;
                        Context context = c178918b3.A0U;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(context, 2);
                        if (((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, C0RG.A0C)) {
                            c178918b3.A0A = new BlockedUserSenderContextDecorationImplementation(context, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178918b3.A0S = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0S = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0036 A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:48:0x0013, B:50:0x001b, B:60:0x0039, B:62:0x0045, B:64:0x0049, B:65:0x004d, B:67:0x0051, B:68:0x005c, B:59:0x0036, B:51:0x0020, B:53:0x0026, B:55:0x002a, B:56:0x002f), top: B:83:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(C178918b3 c178918b3) {
        boolean zA00;
        Boolean bool;
        Object obj;
        C190878yk c190878yk;
        if (c178918b3.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178918b3.A0W;
            c1ye.A02("presence.note.mention.mention.NoteMentionImplementation");
            try {
                try {
                    Boolean boolBZU = c178918b3.A0V.BZU("com.facebook.presence.note.plugins.mention.NoteMentionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178108Za.A00 != i || (bool = AbstractC178108Za.A01) == null) ? AbstractC178108Za.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178918b3.A0X;
                        C24750yX.A0G(c181488gO, 0);
                        NoteMetadata noteMetadata = c181488gO.A03.A0v;
                        if (((noteMetadata == null || (c190878yk = noteMetadata.A00) == null) ? null : c190878yk.A0D()) == EnumC170697y2.MENTION) {
                            c178918b3.A0B = new NoteMentionImplementation(c178918b3.A0U, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178918b3.A0T = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178918b3.A0T = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178918b3.A0T != C1Y5.A03;
    }
}
