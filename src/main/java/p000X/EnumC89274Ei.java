package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.4Ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC89274Ei {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC89274Ei[] A01;
    public static final EnumC89274Ei A02;
    public static final EnumC89274Ei A03;
    public static final EnumC89274Ei A04;
    public static final EnumC89274Ei A05;
    public static final EnumC89274Ei A06;

    static {
        EnumC89274Ei enumC89274Ei = new EnumC89274Ei("IN_APP_ACTIVE_10S", 0);
        A02 = enumC89274Ei;
        EnumC89274Ei enumC89274Ei2 = new EnumC89274Ei("IN_APP_ACTIVE_30S", 1);
        A03 = enumC89274Ei2;
        EnumC89274Ei enumC89274Ei3 = new EnumC89274Ei("IN_APP_IDLE", 2);
        A04 = enumC89274Ei3;
        EnumC89274Ei enumC89274Ei4 = new EnumC89274Ei("NOT_IN_APP", 3);
        A05 = enumC89274Ei4;
        EnumC89274Ei enumC89274Ei5 = new EnumC89274Ei(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 4);
        A06 = enumC89274Ei5;
        EnumC89274Ei[] enumC89274EiArr = {enumC89274Ei, enumC89274Ei2, enumC89274Ei3, enumC89274Ei4, enumC89274Ei5};
        A01 = enumC89274EiArr;
        A00 = AbstractC269016z.A00(enumC89274EiArr);
    }

    public EnumC89274Ei(String str, int i) {
    }

    public static EnumC89274Ei valueOf(String str) {
        return (EnumC89274Ei) Enum.valueOf(EnumC89274Ei.class, str);
    }

    public static EnumC89274Ei[] values() {
        return (EnumC89274Ei[]) A01.clone();
    }
}
