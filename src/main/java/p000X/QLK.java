package p000X;

import androidx.navigation.Navigator$Name;
import java.util.Map;

/* loaded from: classes10.dex */
public final class QLK {
    public final String A00(Class cls) {
        String strValue;
        C24750yX.A0G(cls, 0);
        Map map = QZP.A02;
        String strA0c = AnonymousClass001.A0c(cls, map);
        if (strA0c != null) {
            return strA0c;
        }
        Navigator$Name navigator$Name = (Navigator$Name) cls.getAnnotation(Navigator$Name.class);
        if (navigator$Name == null || (strValue = navigator$Name.value()) == null || strValue.length() <= 0) {
            throw AbstractC10760Rg.A04("No @Navigator.Name annotation found for ", cls.getSimpleName());
        }
        map.put(cls, strValue);
        return strValue;
    }
}
