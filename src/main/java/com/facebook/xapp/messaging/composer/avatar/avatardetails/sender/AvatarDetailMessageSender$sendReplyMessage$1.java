package com.facebook.xapp.messaging.composer.avatar.avatardetails.sender;

import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender;
import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.data.SendTamXMAMessageParams;
import com.google.common.collect.ImmutableList;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;
import p000X.AbstractC18180ln;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22360AkL;
import p000X.AbstractC32582FQg;
import p000X.AnonymousClass001;
import p000X.C0AX;
import p000X.C0AY;
import p000X.C0Es;
import p000X.C0NU;
import p000X.C112715Pz;
import p000X.C112725Qa;
import p000X.C18N;
import p000X.C273418w;
import p000X.C32725FaA;
import p000X.C42811uK;
import p000X.C5QY;
import p000X.C5QZ;
import p000X.ECr;
import p000X.EEM;
import p000X.FGD;
import p000X.FGE;
import p000X.FNB;
import p000X.Ff7;
import p000X.InterfaceC09350Kg;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.composer.avatar.avatardetails.sender.AvatarDetailMessageSender$sendReplyMessage$1", m489f = "AvatarDetailMessageSender.kt", i = {}, m490l = {54, 58, 79, 93}, m491m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class AvatarDetailMessageSender$sendReplyMessage$1 extends C0NU implements Function2 {
    public final /* synthetic */ String $logId;
    public final /* synthetic */ String $navigationChain;
    public final /* synthetic */ String $offlineThreadingId;
    public final /* synthetic */ long $replyOwnerFbId;
    public final /* synthetic */ SendTamXMAMessageParams $replyParams;
    public final /* synthetic */ String $sendAttribution;
    public final /* synthetic */ long $senderPk;
    public final /* synthetic */ long $threadPk;
    public final /* synthetic */ AbstractC32582FQg $type;
    public int label;
    public final /* synthetic */ C32725FaA this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarDetailMessageSender$sendReplyMessage$1(AbstractC32582FQg abstractC32582FQg, C32725FaA c32725FaA, SendTamXMAMessageParams sendTamXMAMessageParams, String str, String str2, String str3, String str4, InterfaceC09350Kg interfaceC09350Kg, long j, long j2, long j3) {
        super(2, interfaceC09350Kg);
        this.this$0 = c32725FaA;
        this.$replyOwnerFbId = j;
        this.$type = abstractC32582FQg;
        this.$offlineThreadingId = str;
        this.$threadPk = j2;
        this.$senderPk = j3;
        this.$replyParams = sendTamXMAMessageParams;
        this.$sendAttribution = str2;
        this.$navigationChain = str3;
        this.$logId = str4;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        C32725FaA c32725FaA = this.this$0;
        long j = this.$replyOwnerFbId;
        return new AvatarDetailMessageSender$sendReplyMessage$1(this.$type, c32725FaA, this.$replyParams, this.$offlineThreadingId, this.$sendAttribution, this.$navigationChain, this.$logId, interfaceC09350Kg, j, this.$threadPk, this.$senderPk);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((AvatarDetailMessageSender$sendReplyMessage$1) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) throws JSONException {
        Long lA0g;
        Object objA01;
        Object objA0F = obj;
        C0AY c0ay = C0AY.A02;
        int i = this.label;
        if (i == 0) {
            C0AX.A01(objA0F);
            C32725FaA c32725FaA = this.this$0;
            long j = this.$replyOwnerFbId;
            this.label = 1;
            C42811uK c42811uKA0w = AbstractC22360AkL.A0w(this);
            ((C112715Pz) C273418w.A0D(c32725FaA.A01)).A03(ECr.A00(c42811uKA0w, 123), j);
            objA0F = c42811uKA0w.A0F();
            if (objA0F == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                if (i != 2 && i != 3 && i != 4) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA0F);
                return C0Es.A00;
            }
            C0AX.A01(objA0F);
        }
        Number number = (Number) objA0F;
        if (number != null) {
            long jLongValue = number.longValue();
            AbstractC32582FQg abstractC32582FQg = this.$type;
            if (abstractC32582FQg instanceof FGE) {
                XmaReplyMessageSender xmaReplyMessageSender = (XmaReplyMessageSender) this.this$0.A03.getValue();
                String str = ((FGE) this.$type).A00;
                String str2 = this.$offlineThreadingId;
                lA0g = str2 != null ? AbstractC18180ln.A0g(str2) : null;
                C112725Qa c112725QaA00 = EEM.A00(new C5QZ(), new C5QY(), ImmutableList.m411of((Object) FNB.A03));
                long j2 = this.$threadPk;
                SendTamXMAMessageParams sendTamXMAMessageParams = this.$replyParams;
                String str3 = this.$sendAttribution;
                String str4 = this.$navigationChain;
                String str5 = this.$logId;
                this.label = 2;
                objA01 = xmaReplyMessageSender.A02(c112725QaA00, sendTamXMAMessageParams, lA0g, str, str3, str4, str5, this, j2, jLongValue);
            } else {
                if (!(abstractC32582FQg instanceof FGD)) {
                    throw C18N.A16();
                }
                Sticker stickerA00 = ((Ff7) C273418w.A0D(this.this$0.A02)).A00(((FGD) this.$type).A00);
                if (stickerA00 != null) {
                    XmaReplyMessageSender xmaReplyMessageSender2 = (XmaReplyMessageSender) this.this$0.A03.getValue();
                    String str6 = this.$offlineThreadingId;
                    lA0g = str6 != null ? AbstractC18180ln.A0g(str6) : null;
                    C112725Qa c112725QaA002 = EEM.A00(new C5QZ(), new C5QY(), ImmutableList.m411of((Object) FNB.A03));
                    long j3 = this.$threadPk;
                    SendTamXMAMessageParams sendTamXMAMessageParams2 = this.$replyParams;
                    String str7 = this.$sendAttribution;
                    String str8 = this.$navigationChain;
                    String str9 = this.$logId;
                    this.label = 3;
                    objA01 = xmaReplyMessageSender2.A01(c112725QaA002, stickerA00, sendTamXMAMessageParams2, lA0g, str7, str8, str9, this, j3, jLongValue);
                }
            }
            if (objA01 == c0ay) {
                return c0ay;
            }
        }
        return C0Es.A00;
    }
}
