package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ped, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC52173Ped {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC52173Ped[] A01;
    public static final EnumC52173Ped A02;
    public static final EnumC52173Ped A03;
    public static final EnumC52173Ped A04;
    public static final EnumC52173Ped A05;
    public static final EnumC52173Ped A06;
    public static final EnumC52173Ped A07;

    static {
        EnumC52173Ped enumC52173Ped = new EnumC52173Ped("STREAM_INIT_REJECTION", 0);
        A04 = enumC52173Ped;
        EnumC52173Ped enumC52173Ped2 = new EnumC52173Ped("TRANSIENT", 1);
        A06 = enumC52173Ped2;
        EnumC52173Ped enumC52173Ped3 = new EnumC52173Ped("AUTH_FAILURE", 2);
        A02 = enumC52173Ped3;
        EnumC52173Ped enumC52173Ped4 = new EnumC52173Ped("DEAUTH", 3);
        A03 = enumC52173Ped4;
        EnumC52173Ped enumC52173Ped5 = new EnumC52173Ped("STREAM_REJECTED", 4);
        A05 = enumC52173Ped5;
        EnumC52173Ped enumC52173Ped6 = new EnumC52173Ped(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 5);
        A07 = enumC52173Ped6;
        EnumC52173Ped[] enumC52173PedArr = {enumC52173Ped, enumC52173Ped2, enumC52173Ped3, enumC52173Ped4, enumC52173Ped5, enumC52173Ped6};
        A01 = enumC52173PedArr;
        A00 = AbstractC269016z.A00(enumC52173PedArr);
    }

    public EnumC52173Ped(String str, int i) {
    }

    public static EnumC52173Ped valueOf(String str) {
        return (EnumC52173Ped) Enum.valueOf(EnumC52173Ped.class, str);
    }

    public static EnumC52173Ped[] values() {
        return (EnumC52173Ped[]) A01.clone();
    }
}
