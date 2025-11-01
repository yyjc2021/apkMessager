package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class CL7 {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ CL7[] A02;
    public static final CL7 A03;
    public static final CL7 A04;
    public static final CL7 A05;
    public final int status;

    static {
        CL7 cl7 = new CL7("PENDING", 0, 0);
        A04 = cl7;
        CL7 cl72 = new CL7("SUCCESS", 1, 1);
        A05 = cl72;
        CL7 cl73 = new CL7("FAILURE", 2, 2);
        A03 = cl73;
        CL7[] cl7Arr = {cl7, cl72, cl73};
        A02 = cl7Arr;
        A01 = AbstractC269016z.A00(cl7Arr);
        CL7[] cl7ArrValues = values();
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC22361AkM.A01(cl7ArrValues.length));
        for (CL7 cl74 : cl7ArrValues) {
            C18N.A1M(cl74, linkedHashMapA0s, cl74.status);
        }
        A00 = linkedHashMapA0s;
    }

    public CL7(String str, int i, int i2) {
        this.status = i2;
    }

    public static CL7 valueOf(String str) {
        return (CL7) Enum.valueOf(CL7.class, str);
    }

    public static CL7[] values() {
        return (CL7[]) A02.clone();
    }
}
