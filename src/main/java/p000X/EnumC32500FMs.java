package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.Deprecated;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
@Deprecated(message = "We are moving to plugin-based modularity and should avoid new references to this\n      type. See https://fburl.com/threadsettingspluginization for more info.")
/* renamed from: X.FMs, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32500FMs {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32500FMs[] A01;
    public static final EnumC32500FMs A02;
    public static final EnumC32500FMs A03;
    public static final EnumC32500FMs A04;
    public static final EnumC32500FMs A05;
    public static final EnumC32500FMs A06;
    public static final EnumC32500FMs A07;
    public static final EnumC32500FMs A08;
    public final String text;

    static {
        EnumC32500FMs enumC32500FMs = new EnumC32500FMs("ADVANCED_CRYPTO", 0, "advanced_crypto");
        A02 = enumC32500FMs;
        EnumC32500FMs enumC32500FMs2 = new EnumC32500FMs("ADVANCED_CRYPTO_GROUP", 1, "advanced_crypto_group");
        A03 = enumC32500FMs2;
        EnumC32500FMs enumC32500FMs3 = new EnumC32500FMs("CANONICAL", 2, "one_to_one");
        A04 = enumC32500FMs3;
        EnumC32500FMs enumC32500FMs4 = new EnumC32500FMs("GROUP", 3, "group");
        A05 = enumC32500FMs4;
        EnumC32500FMs enumC32500FMs5 = new EnumC32500FMs("PAGE", 4, "pages");
        A06 = enumC32500FMs5;
        EnumC32500FMs enumC32500FMs6 = new EnumC32500FMs("SMS", 5, "sms");
        A07 = enumC32500FMs6;
        EnumC32500FMs enumC32500FMs7 = new EnumC32500FMs(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 6, XplatRemoteAsset.UNKNOWN);
        A08 = enumC32500FMs7;
        EnumC32500FMs[] enumC32500FMsArr = {enumC32500FMs, enumC32500FMs2, enumC32500FMs3, enumC32500FMs4, enumC32500FMs5, enumC32500FMs6, enumC32500FMs7};
        A01 = enumC32500FMsArr;
        A00 = AbstractC269016z.A00(enumC32500FMsArr);
    }

    public EnumC32500FMs(String str, int i, String str2) {
        this.text = str2;
    }

    public static EnumC32500FMs valueOf(String str) {
        return (EnumC32500FMs) Enum.valueOf(EnumC32500FMs.class, str);
    }

    public static EnumC32500FMs[] values() {
        return (EnumC32500FMs[]) A01.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.text;
    }
}
