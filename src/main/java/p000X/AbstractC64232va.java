package p000X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.2va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC64232va {
    public float A00;
    public Map A03 = null;
    public ArrayList A02 = null;
    public long A01 = 0;

    public AbstractC64232va A02(String str) {
        String strA0k;
        AbstractC64232va abstractC64232va;
        Map map = this.A03;
        if (map != null && (abstractC64232va = (AbstractC64232va) map.get(str)) != null) {
            return abstractC64232va;
        }
        Map map2 = this.A03;
        if (map2 == null) {
            strA0k = "[]";
        } else {
            Iterator itA0v = C18O.A0v(map2);
            String strA0x = "";
            while (itA0v.hasNext()) {
                strA0x = AbstractC10760Rg.A0x(strA0x, "'", AnonymousClass001.A0h(itA0v), "'");
                if (!itA0v.hasNext()) {
                    strA0x = AbstractC10760Rg.A0Z(strA0x, ", ");
                }
            }
            strA0k = AbstractC10760Rg.A0k("[", strA0x, "]");
        }
        throw AnonymousClass001.A0T(AbstractC10760Rg.A0x("Tried to get non-existent input '", str, "'. Node only has these inputs: ", strA0k));
    }

    public abstract float A03(long j);
}
