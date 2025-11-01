package p000X;

import android.widget.CompoundButton;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.facebook.payments.auth.pin.model.FbpayPin;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ncg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48884Ncg implements Observer {

    /* renamed from: $t */
    public final int f2858$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public C48884Ncg(int i, Object obj, Object obj2, Object obj3) {
        this.f2858$t = i;
        this.A00 = obj3;
        this.A01 = obj2;
        this.A02 = obj;
    }

    @Override // androidx.lifecycle.Observer
    public /* bridge */ /* synthetic */ void onChanged(Object obj) {
        InterfaceC44543KyP interfaceC44543KyP;
        C44871L9k c44871L9kA0Z;
        switch (this.f2858$t) {
            case 0:
                NPO npo = (NPO) obj;
                Integer num = npo.A00;
                if (num != C0RG.A00) {
                    if (num == C0RG.A01) {
                        AbstractC44810L6p.A19(this, this.A01);
                        ((AbstractC62992t9) this.A02).setException(npo.A02);
                        break;
                    }
                } else {
                    AbstractC44810L6p.A19(this, this.A01);
                    AbstractC62992t9 abstractC62992t9 = (AbstractC62992t9) this.A02;
                    String str = ((MPZ) npo.A01).A00;
                    FbpayPin fbpayPin = new FbpayPin();
                    fbpayPin.A00 = str;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    abstractC62992t9.set(fbpayPin);
                    break;
                }
                break;
            case 1:
                NPO npo2 = (NPO) obj;
                if (NPO.A05(npo2)) {
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                    c44871L9kA0Z = C44871L9k.A01;
                } else if (NPO.A07(npo2)) {
                    interfaceC44543KyP = (InterfaceC44543KyP) this.A02;
                    c44871L9kA0Z = AbstractC44810L6p.A0Z(AbstractC44810L6p.A0Y(), npo2.A01);
                }
                AbstractC44810L6p.A1H(c44871L9kA0Z, interfaceC44543KyP, this.A00);
                break;
            case 2:
                ((LiveData) this.A02).postValue(new C82663sU(((LiveData) this.A01).getValue(), obj));
                break;
            default:
                NPO npo3 = (NPO) obj;
                if (!NPO.A06(npo3)) {
                    CompoundButton compoundButton = (CompoundButton) this.A01;
                    compoundButton.setOnCheckedChangeListener(null);
                    compoundButton.setChecked(AnonymousClass001.A0K().equals(npo3.A01));
                    compoundButton.setOnCheckedChangeListener((CompoundButton.OnCheckedChangeListener) this.A02);
                    break;
                }
                break;
        }
    }
}
