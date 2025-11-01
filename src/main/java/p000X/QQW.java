package p000X;

import java.util.List;

/* loaded from: classes10.dex */
public final class QQW {
    public final List A00 = AnonymousClass001.A0u(20);

    public void A00(String str) {
        int i = 0;
        while (true) {
            List list = this.A00;
            if (i >= list.size()) {
                return;
            }
            if (str.equalsIgnoreCase(C18N.A0w(list, i))) {
                list.remove(i);
                list.remove(i);
                i -= 2;
            }
            i += 2;
        }
    }

    public void A01(String str, String str2) {
        List list = this.A00;
        list.add(str);
        list.add(str2.trim());
    }

    public void A02(String str, String str2) {
        Qm5.A02(str);
        Qm5.A03(str2, str);
        A00(str);
        A01(str, str2);
    }
}
