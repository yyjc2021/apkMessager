package p000X;

import androidx.lifecycle.LiveData;
import com.facebook.fbpay.w3c.api.FbW3CGraphApi;
import com.google.common.base.Preconditions;
import java.security.KeyStoreException;

/* loaded from: classes9.dex */
public final class O20 implements OVF {

    /* renamed from: $t */
    public final int f2979$t;
    public final Object A00;

    public O20(Object obj, int i) {
        this.f2979$t = i;
        this.A00 = obj;
    }

    @Override // p000X.OVF
    public /* bridge */ /* synthetic */ void CcJ(Object obj) throws KeyStoreException {
        RuntimeException runtimeExceptionA06;
        NPO npoA03;
        switch (this.f2979$t) {
            case 0:
                MX4 mx4 = (MX4) obj;
                C45037LLf c45037LLf = (C45037LLf) this.A00;
                if (mx4.A01 == null) {
                    Object obj2 = mx4.A00;
                    Preconditions.checkNotNull(obj2);
                    InterfaceC50818Oem interfaceC50818Oem = (InterfaceC50818Oem) obj2;
                    String str = c45037LLf.A01;
                    C4GG it = interfaceC50818Oem.AXL().iterator();
                    while (it.hasNext()) {
                        InterfaceC50790OeK interfaceC50790OeKA9j = ((InterfaceC50704Ocw) it.next()).A9j();
                        if (interfaceC50790OeKA9j.AXJ() != null && interfaceC50790OeKA9j.AXJ().name().equals(str)) {
                            npoA03 = NPO.A02(new C82663sU(interfaceC50790OeKA9j, interfaceC50818Oem));
                            c45037LLf.postValue(npoA03);
                            break;
                        }
                    }
                    runtimeExceptionA06 = AbstractC10760Rg.A06("No content found for the flow ", str);
                } else {
                    runtimeExceptionA06 = AbstractC10760Rg.A06("Failed to fetch the flows content for payment type: ", c45037LLf.A02);
                }
                npoA03 = NPO.A03(null, runtimeExceptionA06);
                c45037LLf.postValue(npoA03);
                break;
            case 1:
            case 2:
            default:
                NGK ngk = (NGK) ((FbW3CGraphApi) this.A00).A07.A00;
                if (ngk != null) {
                    C48460N6a.A00().deleteEntry(ngk.A00);
                    break;
                }
                break;
            case 3:
                ((LiveData) this.A00).postValue(obj);
                break;
            case 4:
                MX4 mx42 = (MX4) obj;
                C48117Mu2 c48117Mu2 = (C48117Mu2) this.A00;
                c48117Mu2.A01.A06.execute(new OEL(c48117Mu2, mx42.A00, mx42.A01));
                break;
        }
    }
}
