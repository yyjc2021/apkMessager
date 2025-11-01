package com.facebook.messaging.rtc.threadview.calllauncher.transportagnostic.impl;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import p000X.AF0;
import p000X.AF7;
import p000X.AbstractC29061Hl;
import p000X.AbstractC42681u7;
import p000X.AbstractC43031uk;
import p000X.AbstractC62092re;
import p000X.AnonymousClass001;
import p000X.C03G;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C125125um;
import p000X.C187098rB;
import p000X.C18P;
import p000X.C22797Arp;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C35952H8q;
import p000X.C41321rL;
import p000X.C5TV;
import p000X.C8BB;
import p000X.InterfaceC09350Kg;
import p000X.InterfaceExecutorC879147r;

@DebugMetadata(m488c = "com.facebook.messaging.rtc.threadview.calllauncher.transportagnostic.impl.RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1", m489f = "RtcCallHelperImpl.kt", i = {}, m490l = {123}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $callStartTrigger;
    public final /* synthetic */ Context $context;
    public final /* synthetic */ FbUserSession $fbUserSession;
    public final /* synthetic */ C03G $fetchMiThreadKeyIdJob;
    public final /* synthetic */ ListenableFuture $fetchThreadIdFuture;
    public final /* synthetic */ boolean $inChatHeadsOrBubbles;
    public final /* synthetic */ boolean $isVideo;
    public final /* synthetic */ ImmutableList $participantIds;
    public final /* synthetic */ NavigationTrigger $rtcNavigationTrigger;
    public final /* synthetic */ String $serverInfoData;
    public final /* synthetic */ boolean $shouldFetchServerInfoDataFromMsys;
    public final /* synthetic */ ThreadKey $threadKey;
    public int label;
    public final /* synthetic */ C125125um this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1(Context context, FbUserSession fbUserSession, ThreadKey threadKey, C125125um c125125um, NavigationTrigger navigationTrigger, ImmutableList immutableList, ListenableFuture listenableFuture, String str, String str2, InterfaceC09350Kg interfaceC09350Kg, C03G c03g, boolean z, boolean z2, boolean z3) {
        super(2, interfaceC09350Kg);
        this.this$0 = c125125um;
        this.$shouldFetchServerInfoDataFromMsys = z;
        this.$fbUserSession = fbUserSession;
        this.$threadKey = threadKey;
        this.$context = context;
        this.$callStartTrigger = str;
        this.$fetchThreadIdFuture = listenableFuture;
        this.$isVideo = z2;
        this.$inChatHeadsOrBubbles = z3;
        this.$participantIds = immutableList;
        this.$rtcNavigationTrigger = navigationTrigger;
        this.$serverInfoData = str2;
        this.$fetchMiThreadKeyIdJob = c03g;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C125125um c125125um = this.this$0;
        boolean z = this.$shouldFetchServerInfoDataFromMsys;
        FbUserSession fbUserSession = this.$fbUserSession;
        ThreadKey threadKey = this.$threadKey;
        Context context = this.$context;
        String str = this.$callStartTrigger;
        ListenableFuture listenableFuture = this.$fetchThreadIdFuture;
        boolean z2 = this.$isVideo;
        boolean z3 = this.$inChatHeadsOrBubbles;
        return new RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1(context, fbUserSession, threadKey, c125125um, this.$rtcNavigationTrigger, this.$participantIds, listenableFuture, str, this.$serverInfoData, interfaceC09350Kg, this.$fetchMiThreadKeyIdJob, z, z2, z3);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((RtcCallHelperImpl$startOrJoinMultiwayGroupCall$1) create(obj, (InterfaceC09350Kg) obj2)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objA00 = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA00);
            C125125um c125125um = this.this$0;
            boolean z = this.$shouldFetchServerInfoDataFromMsys;
            FbUserSession fbUserSession = this.$fbUserSession;
            ThreadKey threadKey = this.$threadKey;
            C187098rB c187098rB = new C187098rB(this.$fetchMiThreadKeyIdJob, 40);
            this.label = 1;
            objA00 = AbstractC42681u7.A00(this, AbstractC43031uk.A01(), new C22797Arp(c125125um, fbUserSession, threadKey, c187098rB, null, 3, z));
            if (objA00 == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(objA00);
        }
        Number number = (Number) objA00;
        C125125um c125125um2 = this.this$0;
        Context context = this.$context;
        FbUserSession fbUserSession2 = this.$fbUserSession;
        String str = this.$callStartTrigger;
        ListenableFuture listenableFuture = this.$fetchThreadIdFuture;
        boolean z2 = this.$isVideo;
        boolean z3 = this.$inChatHeadsOrBubbles;
        ImmutableList immutableList = this.$participantIds;
        NavigationTrigger navigationTrigger = this.$rtcNavigationTrigger;
        String str2 = this.$serverInfoData;
        ThreadKey threadKey2 = this.$threadKey;
        if (number != null) {
            MailboxFeature mailboxFeature = (MailboxFeature) AbstractC29061Hl.A06(fbUserSession2, 65706);
            long jLongValue = number.longValue();
            AF7 af7 = new AF7(context, fbUserSession2, threadKey2, c125125um2, navigationTrigger, immutableList, listenableFuture, z2, z3);
            InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
            MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm, af7);
            C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm, new AF0(3, jLongValue, mailboxFeature, mailboxFutureImplA06), false);
        } else {
            C273418w.A0J(c125125um2.A09, new C35952H8q(fbUserSession2, immutableList, threadKey2, c125125um2, context, navigationTrigger, str, str2, 1, z2), listenableFuture);
        }
        C273418w.A0G(c125125um2.A01);
        C8BB.A00(fbUserSession2, navigationTrigger, threadKey2.A02, true, z2);
        FbUserSession fbUserSessionA0K = C18P.A0K();
        C41321rL c41321rL = (C41321rL) C272118f.A01(66086);
        C5TV c5tv = (C5TV) AbstractC29061Hl.A06(fbUserSessionA0K, 49281);
        if (c5tv.A0P() && c41321rL.A0G(fbUserSessionA0K)) {
            c5tv.A04();
        }
        return C0Es.A00;
    }
}
