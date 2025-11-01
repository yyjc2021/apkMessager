package p000X;

import androidx.lifecycle.ViewModelKt;

/* renamed from: X.Gi8, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34955Gi8 implements HMU {
    public final /* synthetic */ EWE A00;

    public C34955Gi8(EWE ewe) {
        this.A00 = ewe;
    }

    @Override // p000X.HMU
    public void CRx(Object obj) {
        Object value;
        C31771EsO c31771EsO;
        EWE ewe = this.A00;
        C23122AxY c23122AxY = ewe.A05;
        AbstractC34230GDr abstractC34230GDr = ewe.A04;
        if (c23122AxY == null || !c23122AxY.A07 || ewe.A0B || ewe.A0D) {
            if (abstractC34230GDr == null) {
                return;
            }
            boolean z = abstractC34230GDr instanceof C32162F3a;
            if (!(z ? ((C32162F3a) abstractC34230GDr).A09 : ((F3Z) abstractC34230GDr).A01)) {
                return;
            }
            if (z ? ((C32162F3a) abstractC34230GDr).A0B : ((F3Z) abstractC34230GDr).A03) {
                return;
            }
        }
        if (ewe.A03 == null || ewe.getContext() == null) {
            return;
        }
        if (abstractC34230GDr != null) {
            if (abstractC34230GDr instanceof C32162F3a) {
                ((C32162F3a) abstractC34230GDr).A0B = true;
            } else {
                ((F3Z) abstractC34230GDr).A03 = true;
            }
        }
        if (c23122AxY != null) {
            C0WC c0wc = c23122AxY.A02;
            do {
                value = c0wc.getValue();
                c31771EsO = (C31771EsO) value;
            } while (!c0wc.AH4(value, new C31771EsO(c31771EsO.A00, 0, c31771EsO.A02, c31771EsO.A01, true)));
        }
        EWE.A03(ewe);
        if (c23122AxY != null) {
            AbstractC42681u7.A02(null, null, new C22411AlB(c23122AxY, null, 30), ViewModelKt.getViewModelScope(c23122AxY), 3);
        }
        C273418w.A0E(ewe.A0I).execute(new RunnableC36004HAy(abstractC34230GDr));
    }
}
