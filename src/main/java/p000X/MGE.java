package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class MGE {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ MGE[] A01;
    public static final MGE A02;
    public static final MGE A03;
    public static final MGE A04;
    public static final MGE A05;

    static {
        MGE mge = new MGE(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = mge;
        MGE mge2 = new MGE("CREATE", 1);
        A02 = mge2;
        MGE mge3 = new MGE("DELETE", 2);
        A03 = mge3;
        MGE mge4 = new MGE("UPDATE", 3);
        A05 = mge4;
        MGE[] mgeArr = {mge, mge2, mge3, mge4};
        A01 = mgeArr;
        A00 = AbstractC269016z.A00(mgeArr);
    }

    public MGE(String str, int i) {
    }

    public static MGE valueOf(String str) {
        return (MGE) Enum.valueOf(MGE.class, str);
    }

    public static MGE[] values() {
        return (MGE[]) A01.clone();
    }
}
