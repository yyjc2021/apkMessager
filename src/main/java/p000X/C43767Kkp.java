package p000X;

import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkp, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C43767Kkp extends C0RQ implements Function1 {
    public final /* synthetic */ VoiceCardBotTranscriptionComponentV3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43767Kkp(VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3) {
        super(1);
        this.this$0 = voiceCardBotTranscriptionComponentV3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        D5X d5x = (D5X) obj;
        C24750yX.A0G(d5x, 0);
        AtomicInteger atomicInteger = d5x.A04;
        int i = atomicInteger.get();
        String str = this.this$0.A02;
        if (str.length() != i) {
            String str2 = d5x.A01;
            C24750yX.A0G(str2, 1);
            if (!str.startsWith(str2)) {
                atomicInteger.set(0);
                ConcurrentLinkedQueue concurrentLinkedQueue = d5x.A03;
                concurrentLinkedQueue.clear();
                concurrentLinkedQueue.addAll(C18O.A0w(this.this$0.A02, "", 0));
                ConcurrentLinkedQueue concurrentLinkedQueue2 = d5x.A03;
                AtomicInteger atomicInteger2 = d5x.A04;
                C18O.A1N(concurrentLinkedQueue2, 3, atomicInteger2);
                D5X d5x2 = new D5X();
                d5x2.A00 = "";
                d5x2.A02 = "";
                d5x2.A05 = false;
                d5x2.A03 = concurrentLinkedQueue2;
                d5x2.A01 = "";
                d5x2.A04 = atomicInteger2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return d5x2;
            }
            d5x.A03.addAll(C18O.A0w(AbstractC93734aB.A18(this.this$0.A02, i), "", 0));
        }
        return d5x;
    }
}
