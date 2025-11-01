package p000X;

import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.google.common.collect.ImmutableSet;

/* renamed from: X.6Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C135986Zd implements InterfaceC21983Adg {
    public final /* synthetic */ C6SR A00;

    public C135986Zd(C6SR c6sr) {
        this.A00 = c6sr;
    }

    @Override // p000X.InterfaceC21983Adg
    public void Buc() {
        UnopenedContentPillController unopenedContentPillController;
        int firstUnopenedPosition;
        C6SR c6sr = this.A00;
        ImmutableSet immutableSet = C6SR.A4C;
        c6sr.A2d.get();
        C134476Sv c134476Sv = c6sr.A0y;
        C135996Ze c135996Ze = c6sr.A0t;
        C24750yX.A0G(c134476Sv, 0);
        if (c135996Ze == null || (unopenedContentPillController = c135996Ze.A0E) == null || (firstUnopenedPosition = unopenedContentPillController.getFirstUnopenedPosition()) == Integer.MIN_VALUE || firstUnopenedPosition < 0) {
            return;
        }
        C158017b4.A01(c134476Sv, firstUnopenedPosition);
    }
}
