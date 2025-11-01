package p000X;

import com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.avatar.stickerguide.lib.impl.StickerTypeaheadImpl", m489f = "StickerTypeaheadImpl.kt", i = {0, 0}, m490l = {98}, m491m = "getStickers", n = {"this", "loggerInstanceKey"}, s = {"L$0", "I$0"})
/* renamed from: X.80w */
/* loaded from: classes5.dex */
public final class C1719680w extends C0M7 {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ StickerTypeaheadImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1719680w(StickerTypeaheadImpl stickerTypeaheadImpl, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = stickerTypeaheadImpl;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A00(null, null, this);
    }
}
