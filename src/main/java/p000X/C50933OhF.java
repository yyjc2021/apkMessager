package p000X;

import java.util.Iterator;
import java.util.LinkedList;

/* renamed from: X.OhF, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C50933OhF {
    public int A00 = 0;
    public final boolean A01;
    public final String[] A02;

    public C50933OhF(int i, boolean z) {
        this.A02 = new String[i];
        this.A01 = z;
    }

    public synchronized String A00() {
        String string;
        String str;
        if (this.A01) {
            LinkedList linkedListA11 = C18N.A11();
            int length = this.A00;
            if (length - 1 < 0) {
                length = this.A02.length;
            }
            int i = length - 1;
            int i2 = 0;
            while (true) {
                String[] strArr = this.A02;
                int length2 = strArr.length;
                if (i2 >= length2 || (str = strArr[i]) == null) {
                    break;
                }
                linkedListA11.addFirst(str);
                i--;
                if (i < 0) {
                    i = length2 - 1;
                }
                i2++;
            }
            StringBuilder sbA0k = AnonymousClass001.A0k();
            Iterator it = linkedListA11.iterator();
            while (it.hasNext()) {
                sbA0k.append(AnonymousClass001.A0h(it));
                sbA0k.append(',');
            }
            string = sbA0k.toString();
        } else {
            string = "";
        }
        return string;
    }

    public synchronized void A01(String str) {
        if (this.A01) {
            int i = this.A00;
            String[] strArr = this.A02;
            int length = strArr.length;
            int i2 = i;
            if (i >= length) {
                i2 = 0;
            }
            strArr[i2] = str;
            int i3 = i + 1;
            this.A00 = i3;
            if (i3 >= length) {
                this.A00 = 0;
            }
        }
    }
}
