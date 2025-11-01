package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5jM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC119175jM {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC119175jM[] A01;
    public static final EnumC119175jM A02;
    public static final EnumC119175jM A03;
    public static final EnumC119175jM A04;
    public static final EnumC119175jM A05;

    static {
        EnumC119175jM enumC119175jM = new EnumC119175jM("AND", 0);
        A02 = enumC119175jM;
        EnumC119175jM enumC119175jM2 = new EnumC119175jM("OR", 1);
        A04 = enumC119175jM2;
        EnumC119175jM enumC119175jM3 = new EnumC119175jM("NOR", 2);
        A03 = enumC119175jM3;
        EnumC119175jM enumC119175jM4 = new EnumC119175jM(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 3);
        A05 = enumC119175jM4;
        EnumC119175jM[] enumC119175jMArr = {enumC119175jM, enumC119175jM2, enumC119175jM3, enumC119175jM4};
        A01 = enumC119175jMArr;
        A00 = AbstractC269016z.A00(enumC119175jMArr);
    }

    public EnumC119175jM(String str, int i) {
    }

    public static EnumC119175jM valueOf(String str) {
        return (EnumC119175jM) Enum.valueOf(EnumC119175jM.class, str);
    }

    public static EnumC119175jM[] values() {
        return (EnumC119175jM[]) A01.clone();
    }
}
