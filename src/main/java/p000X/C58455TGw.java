package p000X;

import com.facebook.common.dextricks.DalvikInternals;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.TGw */
/* loaded from: classes11.dex */
public final class C58455TGw {
    public final C58438TFl A00;
    public final String A01;
    public final List A02;

    public C58455TGw(C58438TFl c58438TFl, String str, List list) {
        this.A01 = str;
        if (c58438TFl == null) {
            throw new NullPointerException();
        }
        this.A00 = c58438TFl;
        this.A02 = list == null ? Collections.emptyList() : AnonymousClass001.A0v(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(C1EN c1en) {
        String str = this.A01;
        int iA04 = str == null ? -1 : c1en.A04(str);
        C58438TFl c58438TFl = this.A00;
        AbstractC57226SjD abstractC57226SjD = c58438TFl.A00;
        if ((abstractC57226SjD instanceof C56462S9a) || (abstractC57226SjD instanceof S9Z) || (abstractC57226SjD instanceof C56468S9g) || (abstractC57226SjD instanceof C56467S9f)) {
            c1en.A08(0);
        } else if (abstractC57226SjD instanceof C56464S9c) {
            C56464S9c c56464S9c = (C56464S9c) abstractC57226SjD;
            c1en.A08(2);
            c1en.A0C(0, c56464S9c.A00, 0);
            c1en.A0E(1, c56464S9c.A01);
        } else if (abstractC57226SjD instanceof C56463S9b) {
            c1en.A08(1);
            short s = ((C56463S9b) abstractC57226SjD).A00.flatbufID;
            if (s != 0) {
                C1EN.A01(c1en, s);
                C1EN.A00(c1en, 0);
            }
        }
        int iA02 = c1en.A02();
        List list = this.A02;
        int size = list.size();
        int[] iArr = new int[size];
        for (int i = 0; i < list.size(); i++) {
            iArr[i] = ((C58455TGw) list.get(i)).A00(c1en);
        }
        c1en.A0D(4, size, 4);
        for (int i2 = size - 1; i2 >= 0; i2--) {
            c1en.A06(iArr[i2]);
        }
        int iA03 = c1en.A03();
        Map map = c58438TFl.A01;
        int size2 = map.size();
        int[] iArr2 = new int[size2];
        Iterator itA12 = AnonymousClass001.A12(map);
        for (int i3 = 0; i3 < size2; i3++) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            int iA042 = c1en.A04(AnonymousClass001.A0j(entryA13));
            int iA043 = c1en.A04(AnonymousClass001.A0i(entryA13));
            c1en.A08(2);
            c1en.A0A(0, iA042);
            c1en.A0A(1, iA043);
            iArr2[i3] = c1en.A02();
        }
        c1en.A0D(4, size2, 4);
        while (true) {
            size2--;
            if (size2 < 0) {
                break;
            }
            c1en.A06(iArr2[size2]);
        }
        int iA032 = c1en.A03();
        c1en.A08(7);
        if (str != null) {
            c1en.A0A(0, iA04);
        }
        boolean z = c58438TFl.A02;
        byte b = 0;
        c1en.A0E(1, z);
        switch ((abstractC57226SjD instanceof C56462S9a ? C56462S9a.A01 : abstractC57226SjD instanceof S9Z ? S9Z.A01 : abstractC57226SjD instanceof C56468S9g ? C56468S9g.A01 : abstractC57226SjD instanceof C56467S9f ? C56467S9f.A01 : abstractC57226SjD instanceof C56464S9c ? C56464S9c.A02 : abstractC57226SjD instanceof C56463S9b ? C56463S9b.A01 : abstractC57226SjD instanceof C56466S9e ? C56466S9e.A01 : C56465S9d.A01).intValue()) {
            case 1:
                b = DalvikInternals.IOPRIO_CLASS_SHIFT;
                break;
            case 2:
                b = 12;
                break;
            case 3:
                b = 16;
                break;
            case 4:
                b = 14;
                break;
            case 5:
                b = 2;
                break;
            case 6:
                b = 3;
                break;
            case 7:
                b = 5;
                break;
            case 8:
                b = 4;
                break;
            case 9:
                b = 15;
                break;
            case 10:
                b = 6;
                break;
            case 11:
                b = 7;
                break;
            case 12:
                b = 8;
                break;
            case 13:
                b = 9;
                break;
            case 14:
                b = 10;
                break;
            case 15:
                b = 11;
                break;
            case 16:
                b = 18;
                break;
            case 17:
                break;
            default:
                b = 1;
                break;
        }
        c1en.A09(2, b);
        c1en.A0A(3, iA02);
        c1en.A0A(5, iA03);
        c1en.A0A(6, iA032);
        return c1en.A02();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C58455TGw) {
                C58455TGw c58455TGw = (C58455TGw) obj;
                if (!this.A01.equals(c58455TGw.A01) || !this.A00.equals(c58455TGw.A00) || !this.A02.equals(c58455TGw.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A03(this.A00, AnonymousClass001.A04(this.A01, 527)) + this.A02.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        String str = this.A01;
        if (str != null) {
            sbA0k.append(str);
            sbA0k.append(": ");
        }
        C58438TFl c58438TFl = this.A00;
        sbA0k.append(c58438TFl.A00);
        List list = this.A02;
        if (!list.isEmpty()) {
            sbA0k.append("<");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AnonymousClass001.A1H(sbA0k, it.next());
                AnonymousClass001.A1G(sbA0k);
            }
            sbA0k.deleteCharAt(sbA0k.length() - 1);
            sbA0k.append(">");
        }
        if (!c58438TFl.A02) {
            sbA0k.append(" not null");
        }
        return sbA0k.toString();
    }
}
