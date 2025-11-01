package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.IvO, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39817IvO {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39817IvO[] A01;
    public static final EnumC39817IvO A02;
    public static final EnumC39817IvO A03;
    public static final EnumC39817IvO A04;
    public static final EnumC39817IvO A05;
    public static final EnumC39817IvO A06;

    static {
        EnumC39817IvO enumC39817IvO = new EnumC39817IvO("NOT_STARTED", 0);
        A04 = enumC39817IvO;
        EnumC39817IvO enumC39817IvO2 = new EnumC39817IvO("QUEUED", 1);
        A05 = enumC39817IvO2;
        EnumC39817IvO enumC39817IvO3 = new EnumC39817IvO("IN_PROGRESS", 2);
        A03 = enumC39817IvO3;
        EnumC39817IvO enumC39817IvO4 = new EnumC39817IvO("COMPLETED", 3);
        A02 = enumC39817IvO4;
        EnumC39817IvO enumC39817IvO5 = new EnumC39817IvO(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 4);
        A06 = enumC39817IvO5;
        EnumC39817IvO[] enumC39817IvOArr = {enumC39817IvO, enumC39817IvO2, enumC39817IvO3, enumC39817IvO4, enumC39817IvO5};
        A01 = enumC39817IvOArr;
        A00 = AbstractC269016z.A00(enumC39817IvOArr);
    }

    public EnumC39817IvO(String str, int i) {
    }

    public static EnumC39817IvO valueOf(String str) {
        return (EnumC39817IvO) Enum.valueOf(EnumC39817IvO.class, str);
    }

    public static EnumC39817IvO[] values() {
        return (EnumC39817IvO[]) A01.clone();
    }
}
