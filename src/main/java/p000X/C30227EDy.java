package p000X;

import android.content.res.Resources;
import com.facebook.messaging.contactstab.plugins.loader.activenow.ContactsTabActiveNowLoader;

/* renamed from: X.EDy */
/* loaded from: classes7.dex */
public final class C30227EDy implements C44D {

    /* renamed from: $t */
    public final int f1629$t;
    public final Object A00;

    public C30227EDy(Object obj, int i) {
        this.f1629$t = i;
        this.A00 = obj;
    }

    @Override // p000X.C44D
    public void Ccv() throws Resources.NotFoundException {
        switch (this.f1629$t) {
            case 0:
                ((C48Q) C273418w.A0D(((C30222EDt) this.A00).A06)).DCN(C18N.A0g());
                break;
            case 1:
                ((C48Q) C273418w.A0D(((ContactsTabActiveNowLoader) this.A00).A02)).DCN(C18N.A0g());
                break;
            case 2:
                F4P.A01((F4P) this.A00);
                break;
            default:
                C30229EEa c30229EEa = (C30229EEa) this.A00;
                String str = c30229EEa.A0f;
                if (str != null && str.length() != 0) {
                    C30229EEa.A0Q(c30229EEa, str, true, false, false);
                    break;
                } else if (c30229EEa.getContext() != null) {
                    AnonymousClass001.A09().postDelayed(new RunnableC35993HAn(c30229EEa), 100L);
                    break;
                }
                break;
        }
    }
}
