package p000X;

import com.facebook.messaging.msys.thread.bubbles.activity.StaxThreadViewBubblesActivity;
import com.facebook.widget.tokenizedtypeahead.TokenizedAutoCompleteTextView;

/* loaded from: classes7.dex */
public final class GnL implements InterfaceC76213eg {

    /* renamed from: $t */
    public final int f1880$t;
    public final Object A00;

    public GnL(Object obj, int i) {
        this.f1880$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC76213eg
    public void AGh() {
        switch (this.f1880$t) {
            case 0:
                ((StaxThreadViewBubblesActivity) this.A00).onBackPressed();
                break;
            case 1:
                C33721FuV c33721FuV = ((F01) this.A00).A04;
                if (c33721FuV != null) {
                    c33721FuV.A00.A17("chathead doesn't support inbox navigation via fragment listener");
                    break;
                }
                break;
        }
    }

    @Override // p000X.InterfaceC76213eg
    public void Ca4() {
        C30607EVz c30607EVz;
        TokenizedAutoCompleteTextView tokenizedAutoCompleteTextView;
        if (2 - this.f1880$t != 0 || (c30607EVz = ((G8J) this.A00).A00.A06) == null || (tokenizedAutoCompleteTextView = c30607EVz.A0K.A0N) == null) {
            return;
        }
        tokenizedAutoCompleteTextView.requestFocus();
    }
}
