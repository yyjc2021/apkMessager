package p000X;

import com.facebook.messaging.media.swipeablemediatray.SwipeableMediaTrayContainerView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes8.dex */
public final class IYR extends AbstractC39182Ii6 {
    public InterfaceC187048r6 A00;
    public SwipeableMediaTrayContainerView A01;
    public MigColorScheme A02;

    @Override // p000X.AbstractC39182Ii6
    public void A0W() {
        super.A0W();
        this.A01.A0X(AbstractC36439HSu.A0H(this));
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0Y() {
        super.A0Y();
        this.A01.A0V();
    }

    @Override // p000X.AbstractC39182Ii6
    public void A0c(MigColorScheme migColorScheme) {
        C24750yX.A0G(migColorScheme, 0);
        if (C24750yX.areEqual(this.A02, migColorScheme)) {
            return;
        }
        super.A0c(migColorScheme);
        this.A02 = migColorScheme;
        AbstractC165617oR.A11(this.A01, migColorScheme.Ap2());
    }
}
