package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FKq, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32448FKq {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32448FKq[] A01;
    public static final EnumC32448FKq A02;
    public static final EnumC32448FKq A03;
    public static final EnumC32448FKq A04;
    public static final EnumC32448FKq A05;

    static {
        EnumC32448FKq enumC32448FKq = new EnumC32448FKq(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A05 = enumC32448FKq;
        EnumC32448FKq enumC32448FKq2 = new EnumC32448FKq("CONTACTS", 1);
        A03 = enumC32448FKq2;
        EnumC32448FKq enumC32448FKq3 = new EnumC32448FKq("CELEB", 2);
        A02 = enumC32448FKq3;
        EnumC32448FKq enumC32448FKq4 = new EnumC32448FKq("PAGES", 3);
        A04 = enumC32448FKq4;
        EnumC32448FKq[] enumC32448FKqArr = {enumC32448FKq, enumC32448FKq2, enumC32448FKq3, enumC32448FKq4};
        A01 = enumC32448FKqArr;
        A00 = AbstractC269016z.A00(enumC32448FKqArr);
    }

    public EnumC32448FKq(String str, int i) {
    }

    public static EnumC32448FKq valueOf(String str) {
        return (EnumC32448FKq) Enum.valueOf(EnumC32448FKq.class, str);
    }

    public static EnumC32448FKq[] values() {
        return (EnumC32448FKq[]) A01.clone();
    }
}
