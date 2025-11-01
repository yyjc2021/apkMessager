package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC136396aQ {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC136396aQ[] A01;
    public static final EnumC136396aQ A02;
    public static final EnumC136396aQ A03;
    public static final EnumC136396aQ A04;
    public final String analyticsName;
    public final EnumC136406aR secondaryViewPriority;

    static {
        EnumC136396aQ enumC136396aQ = new EnumC136396aQ(EnumC136406aR.A02, "MESSENGER_KIDS_PENDING_CONTACT_REQUESTS", "messenger_kids_pending_contact_requests", 0);
        A03 = enumC136396aQ;
        EnumC136406aR enumC136406aR = EnumC136406aR.A04;
        EnumC136396aQ enumC136396aQ2 = new EnumC136396aQ(enumC136406aR, "ADS", "ads", 1);
        A02 = enumC136396aQ2;
        EnumC136396aQ enumC136396aQ3 = new EnumC136396aQ(enumC136406aR, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, XplatRemoteAsset.UNKNOWN, 2);
        A04 = enumC136396aQ3;
        EnumC136396aQ[] enumC136396aQArr = {enumC136396aQ, enumC136396aQ2, enumC136396aQ3};
        A01 = enumC136396aQArr;
        A00 = AbstractC269016z.A00(enumC136396aQArr);
    }

    public EnumC136396aQ(EnumC136406aR enumC136406aR, String str, String str2, int i) {
        this.analyticsName = str2;
        this.secondaryViewPriority = enumC136406aR;
    }

    public static EnumC136396aQ valueOf(String str) {
        return (EnumC136396aQ) Enum.valueOf(EnumC136396aQ.class, str);
    }

    public static EnumC136396aQ[] values() {
        return (EnumC136396aQ[]) A01.clone();
    }
}
