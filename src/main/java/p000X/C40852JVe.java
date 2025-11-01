package p000X;

import com.facebook.messaging.nativepagereply.savedreplies.model.SavedReplyItem;

/* renamed from: X.JVe, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40852JVe {
    public final /* synthetic */ C39189IiE A00;

    public C40852JVe(C39189IiE c39189IiE) {
        this.A00 = c39189IiE;
    }

    public void A00(SavedReplyItem savedReplyItem, Integer num) {
        if (num == C0RG.A0C && savedReplyItem != null) {
            C39189IiE c39189IiE = this.A00;
            c39189IiE.A0U(new C42533KBf(c39189IiE, Long.valueOf(savedReplyItem.A00), savedReplyItem.A0C, savedReplyItem.A0B, savedReplyItem.A06, savedReplyItem.A07));
            return;
        }
        Integer num2 = C0RG.A01;
        C39189IiE c39189IiE2 = this.A00;
        if (num == num2) {
            c39189IiE2.A0U(new C42532KBe(this, num));
        } else {
            c39189IiE2.A0V(num);
        }
    }
}
