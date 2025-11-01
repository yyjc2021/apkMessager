package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKc, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32435FKc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32435FKc[] A01;
    public static final EnumC32435FKc A02;
    public static final EnumC32435FKc A03;
    public static final EnumC32435FKc A04;

    static {
        EnumC32435FKc enumC32435FKc = new EnumC32435FKc("LOADING", 0);
        A03 = enumC32435FKc;
        EnumC32435FKc enumC32435FKc2 = new EnumC32435FKc("LOADED", 1);
        A02 = enumC32435FKc2;
        EnumC32435FKc enumC32435FKc3 = new EnumC32435FKc(MessageAvailabilityResponseId$Companion.NOT_AVAILABLE, 2);
        A04 = enumC32435FKc3;
        EnumC32435FKc[] enumC32435FKcArr = {enumC32435FKc, enumC32435FKc2, enumC32435FKc3};
        A01 = enumC32435FKcArr;
        A00 = AbstractC269016z.A00(enumC32435FKcArr);
    }

    public EnumC32435FKc(String str, int i) {
    }

    public static EnumC32435FKc valueOf(String str) {
        return (EnumC32435FKc) Enum.valueOf(EnumC32435FKc.class, str);
    }

    public static EnumC32435FKc[] values() {
        return (EnumC32435FKc[]) A01.clone();
    }
}
