package p000X;

/* renamed from: X.4s9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract /* synthetic */ class AbstractC103224s9 {
    public static final int A00(InterfaceC44831L7o interfaceC44831L7o, String str) {
        C24750yX.A0G(interfaceC44831L7o, 0);
        int columnCount = interfaceC44831L7o.getColumnCount();
        int i = 0;
        while (true) {
            if (i >= columnCount) {
                break;
            }
            if (!str.equals(interfaceC44831L7o.getColumnName(i))) {
                i++;
            } else if (i >= 0) {
                return i;
            }
        }
        String strA0O = AbstractC10760Rg.A0O(str, '`', '`');
        C24750yX.A0G(strA0O, 1);
        int columnCount2 = interfaceC44831L7o.getColumnCount();
        for (int i2 = 0; i2 < columnCount2; i2++) {
            if (strA0O.equals(interfaceC44831L7o.getColumnName(i2))) {
                if (i2 >= 0) {
                    return i2;
                }
                return -1;
            }
        }
        return -1;
    }
}
