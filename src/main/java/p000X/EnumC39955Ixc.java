package p000X;

import android.content.Context;
import com.facebookpay.offsite.models.message.ServerW3CShippingAddressConstants;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Ixc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39955Ixc {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39955Ixc[] A01;
    public static final EnumC39955Ixc A02;
    public static final EnumC39955Ixc A03;
    public static final EnumC39955Ixc A04;

    static {
        EnumC39955Ixc enumC39955Ixc = new EnumC39955Ixc("ForceDarkMode", 0);
        A03 = enumC39955Ixc;
        EnumC39955Ixc enumC39955Ixc2 = new EnumC39955Ixc("ForceLightMode", 1);
        A04 = enumC39955Ixc2;
        EnumC39955Ixc enumC39955Ixc3 = new EnumC39955Ixc(ServerW3CShippingAddressConstants.DEFAULT, 2);
        A02 = enumC39955Ixc3;
        EnumC39955Ixc[] enumC39955IxcArr = {enumC39955Ixc, enumC39955Ixc2, enumC39955Ixc3};
        A01 = enumC39955IxcArr;
        A00 = AbstractC269016z.A00(enumC39955IxcArr);
    }

    public EnumC39955Ixc(String str, int i) {
    }

    public static EnumC39955Ixc valueOf(String str) {
        return (EnumC39955Ixc) Enum.valueOf(EnumC39955Ixc.class, str);
    }

    public static EnumC39955Ixc[] values() {
        return (EnumC39955Ixc[]) A01.clone();
    }

    public final boolean A00(Context context) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return true;
        }
        if (iOrdinal == 1) {
            return false;
        }
        if (iOrdinal == 2) {
            return JGK.A00(context);
        }
        throw C18N.A16();
    }
}
