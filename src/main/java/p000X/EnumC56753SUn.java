package p000X;

import java.util.Locale;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56753SUn {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC56753SUn[] A01;
    public static final EnumC56753SUn A02;
    public static final EnumC56753SUn A03;

    static {
        EnumC56753SUn enumC56753SUn = new EnumC56753SUn("RIGHT_TO_LEFT", 0);
        A03 = enumC56753SUn;
        EnumC56753SUn enumC56753SUn2 = new EnumC56753SUn("LEFT_TO_RIGHT", 1);
        A02 = enumC56753SUn2;
        EnumC56753SUn[] enumC56753SUnArr = {enumC56753SUn, enumC56753SUn2};
        A01 = enumC56753SUnArr;
        A00 = AbstractC269016z.A00(enumC56753SUnArr);
    }

    public EnumC56753SUn(String str, int i) {
    }

    public static EnumC56753SUn valueOf(String str) {
        return (EnumC56753SUn) Enum.valueOf(EnumC56753SUn.class, str);
    }

    public static EnumC56753SUn[] values() {
        return (EnumC56753SUn[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        String strName = name();
        Locale locale = Locale.ROOT;
        C24750yX.A0D(locale);
        String lowerCase = strName.toLowerCase(locale);
        C24750yX.A0C(lowerCase);
        return lowerCase;
    }
}
