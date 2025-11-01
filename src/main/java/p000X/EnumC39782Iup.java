package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.Iup, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class EnumC39782Iup {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC39782Iup[] A01;
    public static final EnumC39782Iup A02;
    public static final EnumC39782Iup A03;
    public static final EnumC39782Iup A04;

    static {
        EnumC39782Iup enumC39782Iup = new EnumC39782Iup(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0);
        A04 = enumC39782Iup;
        EnumC39782Iup enumC39782Iup2 = new EnumC39782Iup("CREATED", 1);
        A02 = enumC39782Iup2;
        EnumC39782Iup enumC39782Iup3 = new EnumC39782Iup("NOT_CREATED", 2);
        A03 = enumC39782Iup3;
        EnumC39782Iup[] enumC39782IupArr = {enumC39782Iup, enumC39782Iup2, enumC39782Iup3};
        A01 = enumC39782IupArr;
        A00 = AbstractC269016z.A00(enumC39782IupArr);
    }

    public EnumC39782Iup(String str, int i) {
    }

    public static EnumC39782Iup valueOf(String str) {
        return (EnumC39782Iup) Enum.valueOf(EnumC39782Iup.class, str);
    }

    public static EnumC39782Iup[] values() {
        return (EnumC39782Iup[]) A01.clone();
    }
}
