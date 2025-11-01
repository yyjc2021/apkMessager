package p000X;

import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Pdu, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52164Pdu {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52164Pdu[] A01;
    public static final EnumC52164Pdu A02;
    public static final EnumC52164Pdu A03;

    static {
        EnumC52164Pdu enumC52164Pdu = new EnumC52164Pdu("ASPECT_RATIO_MISMATCH", 0);
        A02 = enumC52164Pdu;
        EnumC52164Pdu enumC52164Pdu2 = new EnumC52164Pdu("FAILED_TO_DRAW", 1);
        A03 = enumC52164Pdu2;
        EnumC52164Pdu[] enumC52164PduArr = {enumC52164Pdu, enumC52164Pdu2};
        A01 = enumC52164PduArr;
        A00 = AbstractC269016z.A00(enumC52164PduArr);
    }

    public EnumC52164Pdu(String str, int i) {
    }

    public static EnumC52164Pdu valueOf(String str) {
        return (EnumC52164Pdu) Enum.valueOf(EnumC52164Pdu.class, str);
    }

    public static EnumC52164Pdu[] values() {
        return (EnumC52164Pdu[]) A01.clone();
    }
}
