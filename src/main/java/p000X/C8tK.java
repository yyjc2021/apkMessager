package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.8tK */
/* loaded from: classes5.dex */
public final class C8tK implements InterfaceC55676Rmd {

    /* renamed from: $t */
    public final int f555$t;
    public final Object A00;
    public final Object A01;

    public C8tK(Object obj, Object obj2, int i) {
        this.f555$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC55676Rmd
    public void CKa(Integer num) {
        if (this.f555$t == 0) {
            C24750yX.A0G(num, 0);
            int iIntValue = num.intValue();
            if (iIntValue == 0 || iIntValue == 6) {
                ((C6UX) this.A01).A0A.Cgh();
                return;
            }
            if (iIntValue == 9) {
                C6UX c6ux = (C6UX) this.A01;
                if (((C82503sC) C273418w.A0D(c6ux.A05)).A07.isEmpty()) {
                    C181488gO c181488gO = (C181488gO) this.A00;
                    InterfaceC164967n3 interfaceC164967n3 = c6ux.A0B;
                    C7MU c7muListIterator = interfaceC164967n3.AXj().listIterator();
                    while (c7muListIterator.hasNext()) {
                        InterfaceC22329Ajq interfaceC22329Ajq = (InterfaceC22329Ajq) c7muListIterator.next();
                        if (interfaceC22329Ajq instanceof C181488gO) {
                            C181488gO c181488gO2 = (C181488gO) interfaceC22329Ajq;
                            if (c181488gO2.Bat(c181488gO)) {
                                int iAoy = interfaceC164967n3.Aoy();
                                if (c7muListIterator.hasNext()) {
                                    C6UX.A00(c6ux.A02, c6ux, c7muListIterator, (c7muListIterator.nextIndex() - 1) - iAoy, c181488gO2.A0a);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        C24750yX.A0G(num, 0);
        switch (num.intValue()) {
            case 0:
                InterfaceC22246AiQ interfaceC22246AiQ = ((C148256vi) this.A01).A05;
                if (interfaceC22246AiQ != null) {
                    interfaceC22246AiQ.CWC();
                    break;
                }
                break;
            case 1:
            case 2:
                InterfaceC22246AiQ interfaceC22246AiQ2 = ((C148256vi) this.A01).A05;
                if (interfaceC22246AiQ2 != null) {
                    interfaceC22246AiQ2.CX6();
                    break;
                }
                break;
            case 3:
                C148256vi c148256vi = (C148256vi) this.A01;
                InterfaceC22246AiQ interfaceC22246AiQ3 = c148256vi.A05;
                if (interfaceC22246AiQ3 != null) {
                    interfaceC22246AiQ3.CcM(c148256vi.A00, 100.0f);
                }
                InterfaceC22246AiQ interfaceC22246AiQ4 = c148256vi.A05;
                if (interfaceC22246AiQ4 != null) {
                    interfaceC22246AiQ4.CJT(c148256vi.A00);
                }
                InterfaceC22246AiQ interfaceC22246AiQ5 = c148256vi.A05;
                if (interfaceC22246AiQ5 != null) {
                    interfaceC22246AiQ5.CKW();
                    break;
                }
                break;
            case 4:
                C148256vi c148256vi2 = (C148256vi) this.A01;
                C54003QlR c54003QlR = c148256vi2.A03;
                if (c54003QlR != null) {
                    int iA04 = c54003QlR.A04();
                    int iA03 = c54003QlR.A03();
                    if (iA03 != 0) {
                        long j = iA03 - iA04;
                        if (j > C148256vi.A0I * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE) {
                            C18960nH.A0E("AudioMessageManager", StringFormatUtil.formatStrLocaleSafe("Invalid audio clip progress: (%dms of %dms)", AnonymousClass001.A1a(Integer.valueOf(iA04), iA03)));
                            j = -1;
                        }
                        float f = (iA04 / iA03) * 100.0f;
                        InterfaceC22246AiQ interfaceC22246AiQ6 = c148256vi2.A05;
                        if (interfaceC22246AiQ6 != null) {
                            interfaceC22246AiQ6.CcM(j, f);
                            break;
                        }
                    }
                }
                break;
            case 5:
                C148256vi c148256vi3 = (C148256vi) this.A01;
                InterfaceC22246AiQ interfaceC22246AiQ7 = c148256vi3.A05;
                if (interfaceC22246AiQ7 != null) {
                    interfaceC22246AiQ7.CJT(c148256vi3.A03 != null ? r0.A04() : 0L);
                    break;
                }
                break;
            case 6:
                InterfaceC22246AiQ interfaceC22246AiQ8 = ((C148256vi) this.A01).A05;
                if (interfaceC22246AiQ8 != null) {
                    interfaceC22246AiQ8.CQi();
                    break;
                }
                break;
            case 11:
                InterfaceC22246AiQ interfaceC22246AiQ9 = ((C148256vi) this.A01).A05;
                if (interfaceC22246AiQ9 != null) {
                    interfaceC22246AiQ9.CKk();
                    break;
                }
                break;
        }
    }
}
