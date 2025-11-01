package p000X;

import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Itx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39728Itx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39728Itx[] A01;
    public static final EnumC39728Itx A02;
    public static final EnumC39728Itx A03;

    static {
        EnumC39728Itx enumC39728Itx = new EnumC39728Itx(ServerW3CShippingAddressConstants.DEFAULT, 0);
        A02 = enumC39728Itx;
        EnumC39728Itx enumC39728Itx2 = new EnumC39728Itx("UserInput", 1);
        A03 = enumC39728Itx2;
        EnumC39728Itx[] enumC39728ItxArr = {enumC39728Itx, enumC39728Itx2, new EnumC39728Itx("PreventUserInput", 2)};
        A01 = enumC39728ItxArr;
        A00 = AbstractC269016z.A00(enumC39728ItxArr);
    }

    public EnumC39728Itx(String str, int i) {
    }

    public static EnumC39728Itx valueOf(String str) {
        return (EnumC39728Itx) Enum.valueOf(EnumC39728Itx.class, str);
    }

    public static EnumC39728Itx[] values() {
        return (EnumC39728Itx[]) A01.clone();
    }
}
