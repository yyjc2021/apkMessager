package p000X;

import com.facebook.messaging.msys.thread.writewithai.event.WriteWithAiEntryPointEvent;
import com.facebook.xapp.messaging.composer.text.event.ReplaceTextEvent;
import redex.C$StoreFenceHelper;

/* renamed from: X.AOg, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21478AOg implements InterfaceC44492KxZ {

    /* renamed from: $t */
    public final int f832$t;
    public final Object A00;
    public final Object A01;

    public C21478AOg(Object obj, Object obj2, int i) {
        this.f832$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // p000X.InterfaceC44492KxZ
    public void onFailure(Throwable th) {
    }

    @Override // p000X.InterfaceC44492KxZ
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        String string;
        switch (this.f832$t) {
            case 0:
                ((C45401z8) this.A00).A0H(true);
                break;
            case 1:
                C40345JAo c40345JAo = (C40345JAo) obj;
                C24750yX.A0G(c40345JAo, 0);
                WriteWithAiEntryPointEvent writeWithAiEntryPointEvent = (WriteWithAiEntryPointEvent) this.A01;
                if (writeWithAiEntryPointEvent.A02 == C70z.A0B) {
                    string = AbstractC18130li.A0K(writeWithAiEntryPointEvent.A03, c40345JAo.A04, writeWithAiEntryPointEvent.A01, writeWithAiEntryPointEvent.A00).toString();
                } else {
                    string = c40345JAo.A04;
                }
                C137236bs c137236bs = (C137236bs) this.A00;
                C24750yX.A0G(string, 0);
                ReplaceTextEvent replaceTextEvent = new ReplaceTextEvent();
                replaceTextEvent.A00 = string;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC167517se.A02(c137236bs, replaceTextEvent);
                break;
        }
    }
}
