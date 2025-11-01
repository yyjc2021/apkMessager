package p000X;

import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryPresendViewerFragment;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DOG implements E9Y {
    public final /* synthetic */ MemoryPresendViewerFragment A00;
    public final /* synthetic */ Function0 A01;

    public DOG(MemoryPresendViewerFragment memoryPresendViewerFragment, Function0 function0) {
        this.A00 = memoryPresendViewerFragment;
        this.A01 = function0;
    }

    @Override // p000X.E9Y
    public void C5E() {
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A00;
        C273418w.A0E(memoryPresendViewerFragment.A0K).execute(new RunnableC28610Ddl(memoryPresendViewerFragment));
    }

    @Override // p000X.E9Y
    public void C5P(MemoryViewModel memoryViewModel) throws NumberFormatException {
        MemoryPresendViewerFragment memoryPresendViewerFragment = this.A00;
        memoryPresendViewerFragment.A06 = memoryViewModel;
        C03G c03gA0x = AbstractC22352AkD.A0x();
        D8K d8k = (D8K) C273418w.A0D(memoryPresendViewerFragment.A0I);
        if (memoryPresendViewerFragment.A00 != null) {
            C28061Ce c28061Ce = D8K.A06;
            EnumC198219Yb enumC198219YbA00 = AbstractC209829yd.A00(C273418w.A0B(d8k.A00).Atr(D8K.A04, -1));
            c03gA0x.element = enumC198219YbA00;
            if (enumC198219YbA00 == null) {
                enumC198219YbA00 = EnumC198219Yb.A04;
                c03gA0x.element = enumC198219YbA00;
            }
            MemoryViewModel memoryViewModel2 = memoryPresendViewerFragment.A06;
            if (memoryViewModel2 != null) {
                Long lValueOf = Long.valueOf(memoryViewModel2.A05);
                String str = memoryViewModel2.A0E;
                if (lValueOf != null && str != null && enumC198219YbA00 == EnumC198219Yb.A02) {
                    AbstractC272018e.A05(82671);
                    if (memoryPresendViewerFragment.A00 != null) {
                        Long.parseLong(str);
                        return;
                    }
                }
            }
            C273418w.A0E(memoryPresendViewerFragment.A0K).execute(new RunnableC28809Dh8(memoryPresendViewerFragment, this.A01, c03gA0x));
            return;
        }
        C18N.A1A();
        throw C0RU.createAndThrow();
    }
}
