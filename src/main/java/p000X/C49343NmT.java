package p000X;

import java.io.File;
import java.util.Collections;
import java.util.concurrent.CancellationException;
import redex.C$StoreFenceHelper;

/* renamed from: X.NmT, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49343NmT implements InterfaceC55930Rsg {

    /* renamed from: $t */
    public final int f2880$t;
    public final Object A00;
    public final Object A01;

    public C49343NmT(Object obj, Object obj2, int i) {
        this.f2880$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    @Override // p000X.InterfaceC55930Rsg
    public void BtI() {
        AbstractC62992t9 abstractC62992t9;
        Throwable c52312PkR;
        if (this.f2880$t != 0) {
            File file = ((C44926LCt) ((C03G) this.A00).element).A01;
            if (file != null) {
                file.delete();
            }
            abstractC62992t9 = (AbstractC62992t9) this.A01;
            c52312PkR = new CancellationException();
        } else {
            String strA0k = AbstractC10760Rg.A0k("Upload of file ", ((MQ7) this.A00).A00.getPath(), " Cancelled.");
            abstractC62992t9 = (AbstractC62992t9) this.A01;
            c52312PkR = new C52312PkR(null, null, strA0k, Collections.emptyMap(), 0, 0L, true, false);
        }
        abstractC62992t9.setException(c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void Bwf(C53928Qj7 c53928Qj7) {
        AbstractC62992t9 abstractC62992t9;
        Object obj;
        if (this.f2880$t != 0) {
            C24750yX.A0G(c53928Qj7, 0);
            File file = ((C44926LCt) ((C03G) this.A00).element).A01;
            if (file != null) {
                file.delete();
            }
            AbstractC62992t9 abstractC62992t92 = (AbstractC62992t9) this.A01;
            obj = c53928Qj7.A05;
            abstractC62992t9 = abstractC62992t92;
        } else {
            C24750yX.A0G(c53928Qj7, 0);
            AbstractC62992t9 abstractC62992t93 = (AbstractC62992t9) this.A01;
            String str = ((MQ7) this.A00).A01;
            C24750yX.A0G(str, 1);
            MQ8 mq8 = new MQ8();
            mq8.A01 = str;
            mq8.A00 = c53928Qj7;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            obj = mq8;
            abstractC62992t9 = abstractC62992t93;
        }
        abstractC62992t9.set(obj);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void C4V(C52312PkR c52312PkR) {
        if (this.f2880$t != 0) {
            C24750yX.A0G(c52312PkR, 0);
            File file = ((C44926LCt) ((C03G) this.A00).element).A01;
            if (file != null) {
                file.delete();
            }
        } else {
            C24750yX.A0G(c52312PkR, 0);
        }
        ((AbstractC62992t9) this.A01).setException(c52312PkR);
    }

    @Override // p000X.InterfaceC55930Rsg
    public void CMr(float f) {
    }

    @Override // p000X.InterfaceC55930Rsg
    public void onStart() {
    }
}
