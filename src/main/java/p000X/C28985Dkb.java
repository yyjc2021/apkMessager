package p000X;

import com.facebook.messaging.avatar.stickersuggestions.datasource.IntentStickerFetcher;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.avatar.stickersuggestions.datasource.IntentStickerFetcher", m489f = "IntentStickerFetcher.kt", i = {0, 0, 0, 0}, m490l = {138}, m491m = "fetchInternal", n = {"this", "intents", "isE2ee", "isPrefetch"}, s = {"L$0", "L$1", "Z$0", "Z$1"})
/* renamed from: X.Dkb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28985Dkb extends C0M7 {
    public Object L$0;
    public Object L$1;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ IntentStickerFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28985Dkb(IntentStickerFetcher intentStickerFetcher, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = intentStickerFetcher;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return IntentStickerFetcher.A00(this.this$0, null, this, false, false);
    }
}
