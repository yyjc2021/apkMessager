package p000X;

import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.FOj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class EnumC32533FOj implements C4BU {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC32533FOj[] A01;
    public static final EnumC32533FOj A02;
    public static final EnumC32533FOj A03;
    public static final EnumC32533FOj A04;
    public static final EnumC32533FOj A05;
    public static final EnumC32533FOj A06;
    public static final EnumC32533FOj A07;
    public static final EnumC32533FOj A08;
    public static final EnumC32533FOj A09;
    public static final EnumC32533FOj A0A;
    public final String loggingName;

    static {
        EnumC32533FOj enumC32533FOj = new EnumC32533FOj(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, XplatRemoteAsset.UNKNOWN);
        A0A = enumC32533FOj;
        EnumC32533FOj enumC32533FOj2 = new EnumC32533FOj("NULL_STATE", 1, "null_state");
        A06 = enumC32533FOj2;
        EnumC32533FOj enumC32533FOj3 = new EnumC32533FOj("TYPEAHEAD", 2, "typeahead");
        A09 = enumC32533FOj3;
        EnumC32533FOj enumC32533FOj4 = new EnumC32533FOj("ALL_TAB", 3, "all_tab");
        A02 = enumC32533FOj4;
        EnumC32533FOj enumC32533FOj5 = new EnumC32533FOj("PEOPLE_TAB", 4, "people_tab");
        A08 = enumC32533FOj5;
        EnumC32533FOj enumC32533FOj6 = new EnumC32533FOj("GROUPS_TAB", 5, "groups_tab");
        A05 = enumC32533FOj6;
        EnumC32533FOj enumC32533FOj7 = new EnumC32533FOj("PAGES_TAB", 6, "pages_tab");
        A07 = enumC32533FOj7;
        EnumC32533FOj enumC32533FOj8 = new EnumC32533FOj("GLOBAL_SEARCH_NULL_STATE", 7, "global_search_null_state");
        A04 = enumC32533FOj8;
        EnumC32533FOj enumC32533FOj9 = new EnumC32533FOj("GLOBAL_SEARCH_KEY_PRESSED", 8, "global_search_key_pressed");
        A03 = enumC32533FOj9;
        EnumC32533FOj[] enumC32533FOjArr = {enumC32533FOj, enumC32533FOj2, enumC32533FOj3, enumC32533FOj4, enumC32533FOj5, enumC32533FOj6, enumC32533FOj7, enumC32533FOj8, enumC32533FOj9};
        A01 = enumC32533FOjArr;
        A00 = AbstractC269016z.A00(enumC32533FOjArr);
    }

    public EnumC32533FOj(String str, int i, String str2) {
        this.loggingName = str2;
    }

    public static EnumC32533FOj valueOf(String str) {
        return (EnumC32533FOj) Enum.valueOf(EnumC32533FOj.class, str);
    }

    public static EnumC32533FOj[] values() {
        return (EnumC32533FOj[]) A01.clone();
    }

    @Override // p000X.C4BU
    public String AxF() {
        throw C0RU.createAndThrow();
    }
}
