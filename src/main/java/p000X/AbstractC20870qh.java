package p000X;

import java.util.List;
import java.util.Properties;

/* renamed from: X.0qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC20870qh implements InterfaceC20860qg {
    public final InterfaceC20860qg A00;

    public abstract boolean A00(C0GZ c0gz);

    @Override // p000X.InterfaceC20860qg
    public boolean B21(C0GZ c0gz) {
        while (this.A00.B21(c0gz)) {
            if (A00(c0gz)) {
                return true;
            }
        }
        return false;
    }

    @Override // p000X.InterfaceC20860qg
    public void A63(Properties properties) {
        this.A00.A63(properties);
    }

    @Override // p000X.InterfaceC20860qg
    public Properties Aay() {
        String str;
        C0GZ c0gz = new C0GZ();
        Properties properties = new Properties();
        while (B21(c0gz)) {
            String str2 = c0gz.A00;
            if (str2 != null && (str = c0gz.A01) != null) {
                properties.put(str2, str);
            }
        }
        return properties;
    }

    @Override // p000X.InterfaceC20860qg
    public String[] B81(List list) {
        String[] strArrB81 = this.A00.B81(list);
        C0GZ c0gz = new C0GZ();
        for (int i = 0; i < strArrB81.length; i++) {
            c0gz.A00 = (String) list.get(i);
            c0gz.A01 = strArrB81[i];
            strArrB81[i] = !A00(c0gz) ? null : c0gz.A01;
        }
        reset();
        return strArrB81;
    }

    @Override // p000X.InterfaceC20860qg
    public void reset() {
        this.A00.reset();
    }

    public AbstractC20870qh(InterfaceC20860qg interfaceC20860qg) {
        this.A00 = interfaceC20860qg;
    }
}
