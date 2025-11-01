package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CKx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25951CKx {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25951CKx[] A01;
    public static final EnumC25951CKx A02;
    public static final EnumC25951CKx A03;
    public static final EnumC25951CKx A04;
    public final Number status;

    static {
        EnumC25951CKx enumC25951CKx = new EnumC25951CKx(0, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = enumC25951CKx;
        EnumC25951CKx enumC25951CKx2 = new EnumC25951CKx(1, "NOT_NORMALIZED", 1);
        A03 = enumC25951CKx2;
        EnumC25951CKx enumC25951CKx3 = new EnumC25951CKx(2, "NORMALIZED", 2);
        A02 = enumC25951CKx3;
        EnumC25951CKx[] enumC25951CKxArr = {enumC25951CKx, enumC25951CKx2, enumC25951CKx3};
        A01 = enumC25951CKxArr;
        A00 = AbstractC269016z.A00(enumC25951CKxArr);
    }

    public EnumC25951CKx(Number number, String str, int i) {
        this.status = number;
    }

    public static EnumC25951CKx valueOf(String str) {
        return (EnumC25951CKx) Enum.valueOf(EnumC25951CKx.class, str);
    }

    public static EnumC25951CKx[] values() {
        return (EnumC25951CKx[]) A01.clone();
    }
}
