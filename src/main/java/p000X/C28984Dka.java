package p000X;

import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(m488c = "com.facebook.messaging.aibot.botpicker.ugcbot.immersive.repository.AiBotImmersiveRepository", m489f = "AiBotImmersiveRepository.kt", i = {0, 0, 0, 0}, m490l = {122, 133}, m491m = "fetchAiBotPreviewItems", n = {"this", "shouldPrefetchAudioUrls", "isPrefetch", "useCache"}, s = {"L$0", "Z$0", "Z$1", "Z$2"})
/* renamed from: X.Dka, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28984Dka extends C0M7 {
    public Object L$0;
    public boolean Z$0;
    public boolean Z$1;
    public boolean Z$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AiBotImmersiveRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C28984Dka(AiBotImmersiveRepository aiBotImmersiveRepository, InterfaceC09350Kg interfaceC09350Kg) {
        super(interfaceC09350Kg);
        this.this$0 = aiBotImmersiveRepository;
    }

    @Override // p000X.AbstractC09620Lt
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.A03(this, false, false);
    }
}
