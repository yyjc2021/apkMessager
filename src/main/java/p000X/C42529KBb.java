package p000X;

import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.nativepagereply.savedreplies.keyboard.p057ui.SwipeableSavedRepliesTrayKeyboardView;

/* renamed from: X.KBb */
/* loaded from: classes8.dex */
public final class C42529KBb implements InterfaceC44518Ky0 {

    /* renamed from: $t */
    public final int f2385$t;
    public final Object A00;

    public C42529KBb(Object obj, int i) {
        this.f2385$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC44518Ky0
    public boolean BW6() {
        boolean zA1Z;
        switch (this.f2385$t) {
            case 0:
                RecyclerView recyclerView = ((IYR) this.A00).A01.A0U().A03;
                if (recyclerView != null) {
                    zA1Z = AbstractC22354AkF.A1Z(recyclerView);
                    break;
                } else {
                    C24750yX.A0O("recyclerView");
                    throw C0RU.createAndThrow();
                }
            case 1:
                C39189IiE c39189IiE = ((SwipeableSavedRepliesTrayKeyboardView) this.A00).A02;
                if (c39189IiE.A0D != C0RG.A00) {
                    zA1Z = false;
                    break;
                } else {
                    zA1Z = c39189IiE.A0A.A0G;
                    break;
                }
            case 2:
                return ((SIP) this.A00).A00.getScrollY() == 0;
            default:
                SIQ siq = (SIQ) this.A00;
                AbstractC57340Slf abstractC57340SlfA00 = SIQ.A00(siq, siq.A00);
                if (abstractC57340SlfA00 == null) {
                    return false;
                }
                zA1Z = abstractC57340SlfA00.A0L();
                break;
        }
        return !zA1Z;
    }

    @Override // p000X.InterfaceC44518Ky0
    public boolean BYG() {
        return ((AbstractC39182Ii6) this.A00).A0g();
    }

    @Override // p000X.InterfaceC44518Ky0
    public boolean D7Z() {
        switch (this.f2385$t) {
            case 0:
                return ((IYR) this.A00).A01.A0U().A0m;
            case 1:
                SwipeableSavedRepliesTrayKeyboardView swipeableSavedRepliesTrayKeyboardView = (SwipeableSavedRepliesTrayKeyboardView) this.A00;
                if (swipeableSavedRepliesTrayKeyboardView.A0g()) {
                    return false;
                }
                C39189IiE c39189IiE = swipeableSavedRepliesTrayKeyboardView.A02;
                return c39189IiE.A0D == C0RG.A00 && c39189IiE.A0A.A0G;
            case 2:
                return false;
            default:
                SIQ siq = (SIQ) this.A00;
                SIQ.A00(siq, siq.A00);
                return false;
        }
    }
}
