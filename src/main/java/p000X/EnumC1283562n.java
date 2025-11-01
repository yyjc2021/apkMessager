package p000X;

import com.facebook.smartcapture.logging.SmartCaptureQpl;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.62n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1283562n {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC1283562n[] A01;
    public static final EnumC1283562n A02;
    public static final EnumC1283562n A03;
    public static final EnumC1283562n A04;
    public final EnumC1283662o config;
    public final String textSize;

    static {
        EnumC1283562n enumC1283562n = new EnumC1283562n(EnumC1283662o.A04, "SMALL", "small", 0);
        A04 = enumC1283562n;
        EnumC1283562n enumC1283562n2 = new EnumC1283562n(EnumC1283662o.A03, "MEDIUM", SmartCaptureQpl.ANNOTATION_KEY_MEDIUM, 1);
        A03 = enumC1283562n2;
        EnumC1283562n enumC1283562n3 = new EnumC1283562n(EnumC1283662o.A02, "LARGE", "large", 2);
        A02 = enumC1283562n3;
        EnumC1283562n[] enumC1283562nArr = {enumC1283562n, enumC1283562n2, enumC1283562n3};
        A01 = enumC1283562nArr;
        A00 = AbstractC269016z.A00(enumC1283562nArr);
    }

    public EnumC1283562n(EnumC1283662o enumC1283662o, String str, String str2, int i) {
        this.textSize = str2;
        this.config = enumC1283662o;
    }

    public static EnumC1283562n valueOf(String str) {
        return (EnumC1283562n) Enum.valueOf(EnumC1283562n.class, str);
    }

    public static EnumC1283562n[] values() {
        return (EnumC1283562n[]) A01.clone();
    }
}
