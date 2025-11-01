package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4wF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC105004wF {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC105004wF[] A01;
    public static final EnumC105004wF A02;
    public static final EnumC105004wF A03;
    public static final EnumC105004wF A04;

    static {
        EnumC105004wF enumC105004wF = new EnumC105004wF("ON", 0);
        A03 = enumC105004wF;
        EnumC105004wF enumC105004wF2 = new EnumC105004wF("OFF", 1);
        A02 = enumC105004wF2;
        EnumC105004wF enumC105004wF3 = new EnumC105004wF(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2);
        A04 = enumC105004wF3;
        EnumC105004wF[] enumC105004wFArr = {enumC105004wF, enumC105004wF2, enumC105004wF3};
        A01 = enumC105004wFArr;
        A00 = AbstractC269016z.A00(enumC105004wFArr);
    }

    public EnumC105004wF(String str, int i) {
    }

    public static EnumC105004wF valueOf(String str) {
        return (EnumC105004wF) Enum.valueOf(EnumC105004wF.class, str);
    }

    public static EnumC105004wF[] values() {
        return (EnumC105004wF[]) A01.clone();
    }
}
