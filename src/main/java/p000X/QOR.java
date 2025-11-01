package p000X;

import java.lang.reflect.Field;

/* loaded from: classes10.dex */
public final class QOR {
    public boolean A06;
    public long A00 = -1;
    public long A05 = -1;
    public long A03 = -1;
    public long A02 = -1;
    public long A01 = -1;
    public long A04 = -1;

    public String toString() {
        Field[] declaredFields = getClass().getDeclaredFields();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        C09U c09uA00 = C09T.A00(declaredFields);
        while (c09uA00.hasNext()) {
            Field field = (Field) c09uA00.next();
            sbA0k.append(field.getName());
            sbA0k.append(":");
            try {
                sbA0k.append(field.get(this));
            } catch (IllegalAccessException e) {
                sbA0k.append("IllegalAccess");
                e.printStackTrace();
            }
            sbA0k.append(System.getProperty(C18M.A00(28)));
        }
        return C24750yX.A03(sbA0k);
    }
}
