package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.5Vb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC113705Vb {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC113705Vb[] A01;
    public static final EnumC113705Vb A02;
    public static final EnumC113705Vb A03;
    public static final EnumC113705Vb A04;
    public String analyticsName;

    static {
        EnumC113705Vb enumC113705Vb = new EnumC113705Vb("BACK_FACING", 0, "back_facing");
        A02 = enumC113705Vb;
        EnumC113705Vb enumC113705Vb2 = new EnumC113705Vb("FRONT_FACING", 1, "front_facing");
        A03 = enumC113705Vb2;
        EnumC113705Vb enumC113705Vb3 = new EnumC113705Vb(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 2, XplatRemoteAsset.UNKNOWN);
        A04 = enumC113705Vb3;
        EnumC113705Vb[] enumC113705VbArr = {enumC113705Vb, enumC113705Vb2, enumC113705Vb3};
        A01 = enumC113705VbArr;
        A00 = AbstractC269016z.A00(enumC113705VbArr);
    }

    public EnumC113705Vb(String str, int i, String str2) {
        this.analyticsName = str2;
    }

    public static EnumC113705Vb valueOf(String str) {
        return (EnumC113705Vb) Enum.valueOf(EnumC113705Vb.class, str);
    }

    public static EnumC113705Vb[] values() {
        return (EnumC113705Vb[]) A01.clone();
    }
}
