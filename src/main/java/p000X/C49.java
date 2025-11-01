package p000X;

import com.facebook.xapp.messaging.composer.expandable.event.DrawerExpandStatusChangedEvent;

/* loaded from: classes6.dex */
public final class C49 extends AbstractC39182Ii6 {
    public C26815Ck0 A00;

    @Override // p000X.AbstractC39182Ii6
    public void A0d(boolean z) {
        C26815Ck0 c26815Ck0 = this.A00;
        if (c26815Ck0 != null) {
            c26815Ck0.A00.ARf(z ^ true ? DrawerExpandStatusChangedEvent.A04 : DrawerExpandStatusChangedEvent.A03);
        }
    }
}
