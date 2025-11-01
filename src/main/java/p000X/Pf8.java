package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Pf8 {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ Pf8[] A02;
    public static final Pf8 A03;
    public final int value;

    static {
        Pf8 pf8 = new Pf8("DEFAULT", 0, 0);
        A03 = pf8;
        Pf8[] pf8Arr = {pf8, new Pf8("LIVE_KIT", 1, 1)};
        A02 = pf8Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(pf8Arr);
        A01 = c268916yA00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c268916yA00));
        for (Object obj : c268916yA00) {
            C18N.A1M(obj, linkedHashMap, ((Pf8) obj).value);
        }
        A00 = linkedHashMap;
    }

    public Pf8(String str, int i, int i2) {
        this.value = i2;
    }

    public static Pf8 valueOf(String str) {
        return (Pf8) Enum.valueOf(Pf8.class, str);
    }

    public static Pf8[] values() {
        return (Pf8[]) A02.clone();
    }
}
