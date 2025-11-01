package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FQ3 implements HMI {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ FQ3[] A02;
    public static final FQ3 A03;
    public static final FQ3 A04;
    public final String imageName;

    static {
        FQ3 fq3 = new FQ3("EXCLAMATION_MARK_WARNING", 0, "exclamation_mark_warning");
        A03 = fq3;
        FQ3 fq32 = new FQ3("SCAM_WARNING", 1, "scam_warning");
        A04 = fq32;
        FQ3[] fq3Arr = {fq3, fq32};
        A02 = fq3Arr;
        C268916y c268916yA00 = AbstractC269016z.A00(fq3Arr);
        A01 = c268916yA00;
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC93764aE.A03(c268916yA00));
        for (Object obj : c268916yA00) {
            linkedHashMap.put(((FQ3) obj).imageName, obj);
        }
        A00 = linkedHashMap;
    }

    public FQ3(String str, int i, String str2) {
        this.imageName = str2;
    }

    public static FQ3 valueOf(String str) {
        return (FQ3) Enum.valueOf(FQ3.class, str);
    }

    public static FQ3[] values() {
        return (FQ3[]) A02.clone();
    }
}
