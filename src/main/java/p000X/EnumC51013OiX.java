package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.OiX, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class EnumC51013OiX {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC51013OiX[] A01;
    public static final EnumC51013OiX A02;
    public static final EnumC51013OiX A03;
    public static final EnumC51013OiX A04;
    public static final EnumC51013OiX A05;
    public static final EnumC51013OiX A06;
    public static final EnumC51013OiX A07;
    public static final EnumC51013OiX A08;
    public static final EnumC51013OiX A09;
    public final String channelConfiguration;
    public final boolean isSpatial;
    public final String key;

    static {
        EnumC51013OiX enumC51013OiX = new EnumC51013OiX(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN, XplatRemoteAsset.UNKNOWN, false);
        A09 = enumC51013OiX;
        EnumC51013OiX enumC51013OiX2 = new EnumC51013OiX("STEREO", 1, "stereo", "2", false);
        A03 = enumC51013OiX2;
        EnumC51013OiX enumC51013OiX3 = new EnumC51013OiX("AMBIX_4", 2, "ambiX_4", "ambiX_4", true);
        A02 = enumC51013OiX3;
        EnumC51013OiX enumC51013OiX4 = new EnumC51013OiX("TBE_4", 3, "tbe_4", "tbe_4", true);
        A04 = enumC51013OiX4;
        EnumC51013OiX enumC51013OiX5 = new EnumC51013OiX("TBE_4_2", 4, "tbe_4.2", "tbe_4.2", true);
        A05 = enumC51013OiX5;
        EnumC51013OiX enumC51013OiX6 = new EnumC51013OiX("TBE_6", 5, "tbe_6", "tbe_6", true);
        A06 = enumC51013OiX6;
        EnumC51013OiX enumC51013OiX7 = new EnumC51013OiX("TBE_6_2", 6, "tbe_6.2", "tbe_6.2", true);
        A07 = enumC51013OiX7;
        EnumC51013OiX enumC51013OiX8 = new EnumC51013OiX("TBE_8", 7, "tbe_8", "tbe_8", true);
        A08 = enumC51013OiX8;
        EnumC51013OiX[] enumC51013OiXArr = {enumC51013OiX, enumC51013OiX2, enumC51013OiX3, enumC51013OiX4, enumC51013OiX5, enumC51013OiX6, enumC51013OiX7, enumC51013OiX8, new EnumC51013OiX("TBE_8_2", 8, "tbe_8.2", "tbe_8.2", true)};
        A01 = enumC51013OiXArr;
        A00 = AbstractC269016z.A00(enumC51013OiXArr);
    }

    public EnumC51013OiX(String str, int i, String str2, String str3, boolean z) {
        this.key = str2;
        this.channelConfiguration = str3;
        this.isSpatial = z;
    }

    public static EnumC51013OiX valueOf(String str) {
        return (EnumC51013OiX) Enum.valueOf(EnumC51013OiX.class, str);
    }

    public static EnumC51013OiX[] values() {
        return (EnumC51013OiX[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.key;
    }
}
