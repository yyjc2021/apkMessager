package p000X;

import com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.xapp.messaging.composer.broadcast.transportagnostic.sender.xma.XmaReplyMessageSender", m489f = "XmaReplyMessageSender.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, m490l = {70, 71, 305}, m491m = "sendStickerReplyMessage", n = {"this", "replyParams", "sendAttribution", "navigationChain", "logId", "localDataId", "sendDataclassParams", "replyPreviewUri", "threadPk", "replyOwnerPk", "this", "replyParams", "sendAttribution", "navigationChain", "logId", "localDataId", "sendDataclassParams", "stickerAsset", "threadPk", "replyOwnerPk", "this", "replyParams", "sendAttribution", "navigationChain", "logId", "localDataId", "sendDataclassParams", "stickerAsset", "imageResult", "previewToken", "stickerPreviewToken", "threadPk", "replyOwnerPk"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "J$0", "J$1"})
/* loaded from: classes7.dex */
public final class HIW extends C0M7 {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ XmaReplyMessageSender this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HIW(XmaReplyMessageSender xmaReplyMessageSender, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = xmaReplyMessageSender;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A01(null, null, null, null, null, null, null, this, 0L, 0L);
    }
}
