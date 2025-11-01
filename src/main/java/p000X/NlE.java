package p000X;

import java.lang.ref.WeakReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NlE implements InterfaceC18620mY {
    public static final NlE A00 = new NlE();

    @Override // p000X.InterfaceC18620mY
    public /* bridge */ /* synthetic */ Object AJB() {
        C09a c09a;
        final EnumC259313d enumC259313d = EnumC259313d.A03;
        final Integer num = C0RG.A0N;
        final C49806Nzj c49806Nzj = new C49806Nzj();
        synchronized (enumC259313d) {
            c09a = new C09a(c49806Nzj, enumC259313d, num) { // from class: X.11U
                public final /* synthetic */ AnonymousClass119 A00;
                public final /* synthetic */ EnumC259313d A01;

                @Override // p000X.C23940wd
                public synchronized C12280Xy A07() {
                    C12280Xy c12280Xy;
                    C070309c c070309c = C23940wd.A0A;
                    C09b c09b = C23940wd.A09;
                    C061504w c061504wA01 = this.A01.A01();
                    c12280Xy = new C12280Xy(c070309c, c09b);
                    c12280Xy.A00 = c061504wA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    return c12280Xy;
                }

                @Override // p000X.C09a
                public synchronized C0FI A0G() {
                    WeakReference weakReference = C0FI.A00;
                    return new C0FI(C23940wd.A0A, C23940wd.A09, this.A01.A00(), "FamilyIntentScope", false);
                }

                {
                    this.A01 = enumC259313d;
                    this.A00 = c49806Nzj;
                    C070309c c070309c = C23940wd.A0A;
                    synchronized (c070309c) {
                        c070309c.A00 = num;
                    }
                    C09b c09b = C23940wd.A09;
                    synchronized (c09b) {
                        c09b.A00 = c49806Nzj;
                    }
                }
            };
        }
        return c09a;
    }
}
