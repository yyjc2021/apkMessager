package p000X;

import com.facebook.contacts.picker.SingleTapActionConfig;
import com.facebook.messaging.model.threads.ThreadSummary;

@Deprecated
/* loaded from: classes7.dex */
public final class EYA extends AbstractC34804Gfb {
    public InterfaceC36268HLu A00;
    public SingleTapActionConfig A01;
    public ThreadSummary A02;
    public InterfaceC36422HSc A03;
    public String A04;
    public boolean A05;
    public boolean A06;

    @Override // p000X.HMP
    public Object A3e(InterfaceC36399HQz interfaceC36399HQz, Object obj) {
        return interfaceC36399HQz.DKa(this, obj);
    }

    @Override // p000X.AbstractC34804Gfb
    public boolean equals(Object obj) {
        if (obj == null || obj.getClass() != getClass()) {
            return false;
        }
        return ((EYA) obj).A02.A0i.equals(this.A02.A0i);
    }

    @Override // p000X.AbstractC34804Gfb
    public int hashCode() {
        return this.A02.A0i.hashCode();
    }

    public String toString() {
        String str = this.A04;
        return str == null ? "" : str;
    }
}
