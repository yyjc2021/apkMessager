package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ivf, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39834Ivf {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39834Ivf[] A01;
    public static final EnumC39834Ivf A02;
    public static final EnumC39834Ivf A03;
    public static final EnumC39834Ivf A04;
    public static final EnumC39834Ivf A05;
    public static final EnumC39834Ivf A06;
    public static final EnumC39834Ivf A07;
    public static final EnumC39834Ivf A08;

    static {
        EnumC39834Ivf enumC39834Ivf = new EnumC39834Ivf(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A08 = enumC39834Ivf;
        EnumC39834Ivf enumC39834Ivf2 = new EnumC39834Ivf("SYNC_STARTING", 1);
        A07 = enumC39834Ivf2;
        EnumC39834Ivf enumC39834Ivf3 = new EnumC39834Ivf("DELTA_SYNC_STARTING", 2);
        A02 = enumC39834Ivf3;
        EnumC39834Ivf enumC39834Ivf4 = new EnumC39834Ivf("SYNC_COMPLETE", 3);
        A06 = enumC39834Ivf4;
        EnumC39834Ivf enumC39834Ivf5 = new EnumC39834Ivf("RESNAPSHOT_STARTING", 4);
        A05 = enumC39834Ivf5;
        EnumC39834Ivf enumC39834Ivf6 = new EnumC39834Ivf("RESNAPSHOT_COMPLETE", 5);
        A04 = enumC39834Ivf6;
        EnumC39834Ivf enumC39834Ivf7 = new EnumC39834Ivf("DISCONNECTED", 6);
        A03 = enumC39834Ivf7;
        EnumC39834Ivf[] enumC39834IvfArr = {enumC39834Ivf, enumC39834Ivf2, enumC39834Ivf3, enumC39834Ivf4, enumC39834Ivf5, enumC39834Ivf6, enumC39834Ivf7};
        A01 = enumC39834IvfArr;
        A00 = AbstractC269016z.A00(enumC39834IvfArr);
    }

    public EnumC39834Ivf(String str, int i) {
    }

    public static EnumC39834Ivf valueOf(String str) {
        return (EnumC39834Ivf) Enum.valueOf(EnumC39834Ivf.class, str);
    }

    public static EnumC39834Ivf[] values() {
        return (EnumC39834Ivf[]) A01.clone();
    }
}
