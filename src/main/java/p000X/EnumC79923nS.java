package p000X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.3nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC79923nS {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC79923nS[] A02;
    public static final EnumC79923nS A03;
    public static final EnumC79923nS A04;
    public static final EnumC79923nS A05;
    public static final EnumC79923nS A06;
    public final String uiType;

    static {
        EnumC79923nS enumC79923nS = new EnumC79923nS("PROMPT", 0, "prompt");
        A05 = enumC79923nS;
        EnumC79923nS enumC79923nS2 = new EnumC79923nS("COMPOSER_BLOCK", 1, "composer_block");
        A04 = enumC79923nS2;
        EnumC79923nS enumC79923nS3 = new EnumC79923nS("THREAD_BOTTOM_SHEET", 2, "thread_bottom_sheet");
        A06 = enumC79923nS3;
        EnumC79923nS enumC79923nS4 = new EnumC79923nS("ABOVE_COMPOSER", 3, "above_composer");
        A03 = enumC79923nS4;
        EnumC79923nS[] enumC79923nSArr = {enumC79923nS, enumC79923nS2, enumC79923nS3, enumC79923nS4};
        A02 = enumC79923nSArr;
        C268916y c268916yA00 = AbstractC269016z.A00(enumC79923nSArr);
        A01 = c268916yA00;
        int iA00 = C03S.A00(AnonymousClass177.A1Q(c268916yA00, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (Object obj : c268916yA00) {
            linkedHashMap.put(((EnumC79923nS) obj).uiType, obj);
        }
        A00 = linkedHashMap;
    }

    public EnumC79923nS(String str, int i, String str2) {
        this.uiType = str2;
    }

    public static EnumC79923nS valueOf(String str) {
        return (EnumC79923nS) Enum.valueOf(EnumC79923nS.class, str);
    }

    public static EnumC79923nS[] values() {
        return (EnumC79923nS[]) A02.clone();
    }
}
