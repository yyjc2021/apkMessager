package com.facebook.messaging.composer.mediasends;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.perf.MessagingPerformanceLogger;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.share.model.ComposerAppAttribution;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22353AkE;
import p000X.AbstractC31971Xk;
import p000X.AbstractC93724aA;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C136666au;
import p000X.C136726b0;
import p000X.C18N;
import p000X.C273418w;
import p000X.C32703FYz;
import p000X.C35047Gje;
import p000X.C4GG;
import p000X.C5QF;
import p000X.C5QV;
import p000X.EBB;
import p000X.ECF;
import p000X.ECH;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceC36273HLz;

@DebugMetadata(m488c = "com.facebook.messaging.composer.mediasends.MediaSender$sendMediaMessage$2", m489f = "MediaSender.kt", i = {}, m490l = {105}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MediaSender$sendMediaMessage$2 extends C0NU implements Function2 {
    public final /* synthetic */ ComposerAppAttribution $appAttribution;
    public final /* synthetic */ ImmutableMap $clientTags;
    public final /* synthetic */ EBB $composerHooks;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ int $currentOrientation;
    public final /* synthetic */ ImmutableMap $extensibleMessageData;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ boolean $isComposerLaunchSourceThreadView;
    public final /* synthetic */ InterfaceC36273HLz $listener;
    public final /* synthetic */ List $mediaResources;
    public final /* synthetic */ MessageRepliedTo $messageRepliedTo;
    public final /* synthetic */ String $messageRepliedToID;
    public final /* synthetic */ C5QV $messageSendTrigger;
    public final /* synthetic */ String $messageSendType;
    public final /* synthetic */ C03G $offlineMessageId;
    public final /* synthetic */ C5QV $sendTrigger;
    public final /* synthetic */ Capabilities $threadCapabilities;
    public final /* synthetic */ ThreadKey $threadKey;
    public final /* synthetic */ ThreadSummary $threadSummary;
    public int label;
    public final /* synthetic */ C32703FYz this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSender$sendMediaMessage$2(Context context, FbUserSession fbUserSession, C5QV c5qv, C5QV c5qv2, InterfaceC36273HLz interfaceC36273HLz, C32703FYz c32703FYz, EBB ebb, MessageRepliedTo messageRepliedTo, ThreadKey threadKey, ThreadSummary threadSummary, ComposerAppAttribution composerAppAttribution, Capabilities capabilities, ImmutableMap immutableMap, ImmutableMap immutableMap2, String str, String str2, List list, InterfaceC09350Kg interfaceC09350Kg, C03G c03g, int i, boolean z) {
        super(2, interfaceC09350Kg);
        this.this$0 = c32703FYz;
        this.$fbUserSession = fbUserSession;
        this.$context = context;
        this.$mediaResources = list;
        this.$sendTrigger = c5qv;
        this.$clientTags = immutableMap;
        this.$extensibleMessageData = immutableMap2;
        this.$threadKey = threadKey;
        this.$threadCapabilities = capabilities;
        this.$messageRepliedToID = str;
        this.$appAttribution = composerAppAttribution;
        this.$currentOrientation = i;
        this.$threadSummary = threadSummary;
        this.$offlineMessageId = c03g;
        this.$isComposerLaunchSourceThreadView = z;
        this.$messageSendType = str2;
        this.$messageSendTrigger = c5qv2;
        this.$messageRepliedTo = messageRepliedTo;
        this.$composerHooks = ebb;
        this.$listener = interfaceC36273HLz;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C32703FYz c32703FYz = this.this$0;
        FbUserSession fbUserSession = this.$fbUserSession;
        Context context = this.$context;
        List list = this.$mediaResources;
        C5QV c5qv = this.$sendTrigger;
        ImmutableMap immutableMap = this.$clientTags;
        ImmutableMap immutableMap2 = this.$extensibleMessageData;
        ThreadKey threadKey = this.$threadKey;
        Capabilities capabilities = this.$threadCapabilities;
        String str = this.$messageRepliedToID;
        ComposerAppAttribution composerAppAttribution = this.$appAttribution;
        int i = this.$currentOrientation;
        ThreadSummary threadSummary = this.$threadSummary;
        C03G c03g = this.$offlineMessageId;
        boolean z = this.$isComposerLaunchSourceThreadView;
        String str2 = this.$messageSendType;
        C5QV c5qv2 = this.$messageSendTrigger;
        MessageRepliedTo messageRepliedTo = this.$messageRepliedTo;
        return new MediaSender$sendMediaMessage$2(context, fbUserSession, c5qv, c5qv2, this.$listener, c32703FYz, this.$composerHooks, messageRepliedTo, threadKey, threadSummary, composerAppAttribution, capabilities, immutableMap, immutableMap2, str, str2, list, interfaceC09350Kg, c03g, i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((MediaSender$sendMediaMessage$2) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        String strA00;
        Object objA02 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA02);
            MediaMessageFactory mediaMessageFactory = (MediaMessageFactory) C273418w.A0D(this.this$0.A01);
            FbUserSession fbUserSession = this.$fbUserSession;
            Context context = this.$context;
            List list = this.$mediaResources;
            C5QV c5qv = this.$sendTrigger;
            ImmutableMap immutableMap = this.$clientTags;
            ImmutableMap immutableMap2 = this.$extensibleMessageData;
            ThreadKey threadKey = this.$threadKey;
            Capabilities capabilities = this.$threadCapabilities;
            String str = this.$messageRepliedToID;
            ComposerAppAttribution composerAppAttribution = this.$appAttribution;
            int i2 = this.$currentOrientation;
            ThreadSummary threadSummary = this.$threadSummary;
            String str2 = (String) this.$offlineMessageId.element;
            this.label = 1;
            objA02 = mediaMessageFactory.A02(context, fbUserSession, c5qv, threadKey, threadSummary, composerAppAttribution, capabilities, immutableMap, immutableMap2, str, str2, list, this, i2);
            if (objA02 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA02);
        }
        ImmutableList immutableList = (ImmutableList) objA02;
        C32703FYz c32703FYz = this.this$0;
        boolean z = this.$isComposerLaunchSourceThreadView;
        String str3 = this.$messageSendType;
        C5QV c5qv2 = this.$messageSendTrigger;
        MessageRepliedTo messageRepliedTo = this.$messageRepliedTo;
        EBB ebb = this.$composerHooks;
        AbstractC31971Xk.A00(this.$context);
        InterfaceC36273HLz interfaceC36273HLz = this.$listener;
        MessagingPerformanceLogger.A09(ECH.A0G(c32703FYz.A02)).markerEnd(5512262, (short) 2);
        if (immutableList != null) {
            if (interfaceC36273HLz != null) {
                final C35047Gje c35047Gje = (C35047Gje) interfaceC36273HLz;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                int size = immutableList.size();
                for (int i3 = 0; i3 < size; i3++) {
                    String str4 = AbstractC93734aB.A0i(immutableList, i3).A1g;
                    if (str4 != null) {
                        arrayListA0t.add(str4);
                    }
                }
                C136666au c136666au = c35047Gje.A00.A1b;
                final ImmutableMap immutableMap3 = c35047Gje.A02;
                final String str5 = c35047Gje.A03;
                final ImmutableList immutableList2 = c35047Gje.A01;
                c136666au.A00(arrayListA0t, new Function1() { // from class: X.HGy
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        final C35047Gje c35047Gje2 = c35047Gje;
                        final ImmutableMap immutableMap4 = immutableMap3;
                        final String str6 = str5;
                        final ImmutableList immutableList3 = immutableList2;
                        final List list2 = (List) obj2;
                        ExecutorService executorService = c35047Gje2.A00.A0a;
                        Preconditions.checkNotNull(executorService);
                        executorService.execute(new Runnable() { // from class: X.HEt
                            public static final String __redex_internal_original_name = "ComposeFragment$15$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C35047Gje c35047Gje3 = c35047Gje2;
                                List list3 = list2;
                                ImmutableMap immutableMap5 = immutableMap4;
                                String str7 = str6;
                                C136646ar.A0X(c35047Gje3.A00, immutableList3, immutableMap5, str7, list3);
                            }
                        });
                        return C0Es.A00;
                    }
                });
            }
            C4GG c4ggA0e = C18N.A0e(immutableList);
            while (c4ggA0e.hasNext()) {
                Message message = (Message) C18N.A0o(c4ggA0e);
                if (messageRepliedTo != null) {
                    C5QF c5qfA0k = ECF.A0k(message);
                    c5qfA0k.A0G = messageRepliedTo;
                    ((C136726b0) ebb).A00.A1n(c5qv2, AbstractC93734aB.A0g(c5qfA0k));
                } else {
                    ((C136726b0) ebb).A00.A1n(c5qv2, message);
                }
                if (z) {
                    MessagingPerformanceLogger messagingPerformanceLoggerA0G = ECH.A0G(c32703FYz.A02);
                    String str6 = message.A1q;
                    if (str3 == null) {
                        ImmutableList immutableList3 = message.A18;
                        boolean zA1a = AbstractC165607oQ.A1a(immutableList3);
                        strA00 = AbstractC93724aA.A00(323);
                        if (!zA1a) {
                            switch (AbstractC93734aB.A0r(immutableList3, 0).A0R.ordinal()) {
                                case 0:
                                case 10:
                                    strA00 = "image";
                                    break;
                                case 1:
                                    strA00 = "video";
                                    break;
                                case 2:
                                    strA00 = "audio";
                                    break;
                                case 3:
                                    strA00 = "file";
                                    break;
                                case 13:
                                    strA00 = "gif";
                                    break;
                            }
                        }
                    } else {
                        strA00 = str3;
                    }
                    messagingPerformanceLoggerA0G.A0b(message.A0V, str6, strA00, c5qv2.toString());
                }
            }
        }
        return C0Es.A00;
    }
}
