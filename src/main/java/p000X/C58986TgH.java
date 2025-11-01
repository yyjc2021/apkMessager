package p000X;

import com.facebook.messaging.inbox.jewel.plugins.securityalert.actionhandler.SecurityAlertJewelActionHandler;

/* renamed from: X.TgH, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58986TgH implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f3370$t;
    public final Object A00;

    public C58986TgH(Object obj, int i) {
        this.f3370$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        switch (this.f3370$t) {
            case 0:
                ((C09Z) this.A00).A0z();
                break;
            case 1:
                ((SecurityAlertJewelActionHandler) this.A00).A02.Coh(C25707C6e.__redex_internal_original_name);
                break;
            case 2:
                ((AbstractC39182Ii6) this.A00).A0h();
                break;
        }
    }
}
