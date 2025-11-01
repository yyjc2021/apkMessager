package p000X;

import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

/* renamed from: X.0GT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0GT implements InterfaceC20860qg {
    public Iterator A00;
    public final Map A01;

    @Override // p000X.InterfaceC20860qg
    public void reset() {
        this.A00 = null;
    }

    @Override // p000X.InterfaceC20860qg
    public void A63(Properties properties) {
        this.A01.putAll(properties);
    }

    @Override // p000X.InterfaceC20860qg
    public Properties Aay() {
        return (Properties) this.A01;
    }

    @Override // p000X.InterfaceC20860qg
    public boolean B21(C0GZ c0gz) {
        Iterator it = this.A00;
        if (it == null) {
            it = this.A01.entrySet().iterator();
            this.A00 = it;
        }
        if (!it.hasNext()) {
            return false;
        }
        Map.Entry entry = (Map.Entry) this.A00.next();
        c0gz.A00 = entry.getKey().toString();
        c0gz.A01 = entry.getValue().toString();
        return true;
    }

    public C0GT(Properties properties) {
        this.A01 = properties;
    }

    @Override // p000X.InterfaceC20860qg
    public String[] B81(List list) {
        String[] strArr = new String[list.size()];
        for (int i = 0; i < list.size(); i++) {
            Object obj = this.A01.get(list.get(i));
            strArr[i] = obj != null ? obj.toString() : null;
        }
        return strArr;
    }

    public C0GT() {
        this.A01 = new Properties();
    }
}
