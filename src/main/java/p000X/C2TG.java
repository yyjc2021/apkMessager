package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.2TG, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C2TG {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ C2TG[] A02;
    public static final C2TG A03;
    public static final C2TG A04;
    public static final C2TG A05;
    public final int takedownState;

    static {
        C2TG c2tg = new C2TG("TAKEN_DOWN", 0, 1);
        A05 = c2tg;
        C2TG c2tg2 = new C2TG("RESTORED", 1, 2);
        A04 = c2tg2;
        C2TG c2tg3 = new C2TG("GEO_BLOCKED", 2, 3);
        A03 = c2tg3;
        C2TG[] c2tgArr = {c2tg, c2tg2, c2tg3};
        A02 = c2tgArr;
        C268916y c268916yA00 = AbstractC269016z.A00(c2tgArr);
        A01 = c268916yA00;
        int iA00 = C03S.A00(AnonymousClass177.A1Q(c268916yA00, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (Object obj : c268916yA00) {
            linkedHashMap.put(Integer.valueOf(((C2TG) obj).takedownState), obj);
        }
        A00 = linkedHashMap;
    }

    public C2TG(String str, int i, int i2) {
        this.takedownState = i2;
    }

    public static C2TG valueOf(String str) {
        return (C2TG) Enum.valueOf(C2TG.class, str);
    }

    public static C2TG[] values() {
        return (C2TG[]) A02.clone();
    }
}
