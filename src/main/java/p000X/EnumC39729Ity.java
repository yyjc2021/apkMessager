package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ity, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39729Ity {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39729Ity[] A01;
    public static final EnumC39729Ity A02;
    public static final EnumC39729Ity A03;

    static {
        EnumC39729Ity enumC39729Ity = new EnumC39729Ity(ServerW3CShippingAddressConstants.DEFAULT, 0);
        A02 = enumC39729Ity;
        EnumC39729Ity enumC39729Ity2 = new EnumC39729Ity("UserInput", 1);
        A03 = enumC39729Ity2;
        EnumC39729Ity[] enumC39729ItyArr = {enumC39729Ity, enumC39729Ity2, new EnumC39729Ity("PreventUserInput", 2)};
        A01 = enumC39729ItyArr;
        A00 = AbstractC269016z.A00(enumC39729ItyArr);
    }

    public EnumC39729Ity(String str, int i) {
    }

    public static EnumC39729Ity valueOf(String str) {
        return (EnumC39729Ity) Enum.valueOf(EnumC39729Ity.class, str);
    }

    public static EnumC39729Ity[] values() {
        return (EnumC39729Ity[]) A01.clone();
    }
}
