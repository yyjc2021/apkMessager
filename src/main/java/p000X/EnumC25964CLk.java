package p000X;

import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import java.util.List;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.CLk, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class EnumC25964CLk {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ EnumC25964CLk[] A01;
    public static final EnumC25964CLk A02;
    public static final EnumC25964CLk A03;
    public static final EnumC25964CLk A04;
    public static final EnumC25964CLk A05;
    public static final EnumC25964CLk A06;
    public static final EnumC25964CLk A07;
    public static final EnumC25964CLk A08;
    public static final EnumC25964CLk A09;
    public final ImmutableList immutablePayload;
    public final List payload;
    public final CK6 scoreType;

    static {
        CK6 ck6 = CK6.A04;
        A05 = new EnumC25964CLk(ck6, "ONE_TO_FIVE", AbstractC16250gj.A1H(ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5"), 0);
        A03 = new EnumC25964CLk(ck6, "FIVE_STARS", AbstractC16250gj.A1H(ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5"), 1);
        A02 = new EnumC25964CLk(ck6, "FIVE_EMOJIS", AbstractC16250gj.A1H(ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5"), 2);
        CK6 ck62 = CK6.A02;
        A07 = new EnumC25964CLk(ck62, "TWO_THUMBS", AbstractC165617oR.A0y("NO", "YES"), 3);
        A08 = new EnumC25964CLk(ck62, "YES_NO", AbstractC165617oR.A0y("NO", "YES"), 4);
        A09 = new EnumC25964CLk(CK6.A06, "ZERO_TO_TEN", AbstractC16250gj.A1H(ConstantsKt.CAMERA_ID_FRONT, ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5", "6", "7", "8", "9", "10"), 5);
        A06 = new EnumC25964CLk(CK6.A03, "ONE_TO_SEVEN", AbstractC16250gj.A1H(ConstantsKt.CAMERA_ID_BACK, "2", "3", "4", "5", "6", "7"), 6);
        EnumC25964CLk enumC25964CLk = new EnumC25964CLk(CK6.A05, "FREE_FORM", C17700kr.A00, 7);
        A04 = enumC25964CLk;
        EnumC25964CLk[] enumC25964CLkArr = {A05, A03, A02, A07, A08, A09, A06, enumC25964CLk};
        A01 = enumC25964CLkArr;
        A00 = AbstractC269016z.A00(enumC25964CLkArr);
    }

    public EnumC25964CLk(CK6 ck6, String str, List list, int i) {
        this.scoreType = ck6;
        this.payload = list;
        ImmutableList.Builder builder = ImmutableList.builder();
        builder.addAll(list);
        this.immutablePayload = C1C4.A01(builder);
    }

    public static EnumC25964CLk valueOf(String str) {
        return (EnumC25964CLk) Enum.valueOf(EnumC25964CLk.class, str);
    }

    public static EnumC25964CLk[] values() {
        return (EnumC25964CLk[]) A01.clone();
    }
}
