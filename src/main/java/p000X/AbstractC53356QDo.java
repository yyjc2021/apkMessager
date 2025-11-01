package p000X;

import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.QDo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public abstract class AbstractC53356QDo {
    public static final C53450QHw A00;
    public static final C53451QHx A01;
    public static final C53452QHy A02;
    public static final C53453QHz A03;
    public static final Map A04;
    public static final Map A05;
    public static final QRP A06;

    static {
        QRP qrpA01 = AbstractC53963Qjz.A01("type.googleapis.com/google.crypto.tink.AesSivKey");
        A06 = qrpA01;
        A03 = new C53453QHz(new REY(8), PPD.class);
        A02 = REX.A00(qrpA01, 8);
        A01 = new C53451QHx(new REU(8), C51931POs.class);
        A00 = RET.A00(qrpA01, 8);
        HashMap mapA0w = AnonymousClass001.A0w();
        C53534QMz c53534QMz = C53534QMz.A02;
        PjK pjK = PjK.RAW;
        mapA0w.put(c53534QMz, pjK);
        C53534QMz c53534QMz2 = C53534QMz.A03;
        PjK pjK2 = PjK.TINK;
        mapA0w.put(c53534QMz2, pjK2);
        C53534QMz c53534QMz3 = C53534QMz.A01;
        PjK pjK3 = PjK.CRUNCHY;
        mapA0w.put(c53534QMz3, pjK3);
        A05 = Collections.unmodifiableMap(mapA0w);
        EnumMap enumMap = new EnumMap(PjK.class);
        enumMap.put((EnumMap) pjK, (PjK) c53534QMz);
        enumMap.put((EnumMap) pjK2, (PjK) c53534QMz2);
        enumMap.put((EnumMap) pjK3, (PjK) c53534QMz3);
        enumMap.put((EnumMap) PjK.LEGACY, (PjK) c53534QMz3);
        A04 = Collections.unmodifiableMap(enumMap);
    }
}
