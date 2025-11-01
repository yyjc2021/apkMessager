package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.facebook.common.dextricks.Constants;
import dalvik.annotation.optimization.NeverInline;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.6Rn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC134146Rn {
    public static final Map A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC134146Rn[] A02;
    public static final EnumC134146Rn A03;
    public static final EnumC134146Rn A04;
    public static final EnumC134146Rn A05;
    public static final EnumC134146Rn A06;
    public static final EnumC134146Rn A07;
    public static final EnumC134146Rn A08;
    public static final EnumC134146Rn A09;
    public static final EnumC134146Rn A0A;
    public static final EnumC134146Rn A0B;
    public static final EnumC134146Rn A0C;
    public static final EnumC134146Rn A0D;
    public static final EnumC134146Rn A0E;
    public static final EnumC134146Rn A0F;
    public static final EnumC134146Rn A0G;
    public static final EnumC134146Rn A0H;
    public static final EnumC134146Rn A0I;
    public static final EnumC134146Rn A0J;
    public static final EnumC134146Rn A0K;
    public static final EnumC134146Rn A0L;
    public static final EnumC134146Rn A0M;

    /* renamed from: id */
    public final int f386id;

    static {
        EnumC134146Rn enumC134146Rn = new EnumC134146Rn("CSAM_BLOCK_ACCESS", 0, 1);
        A03 = enumC134146Rn;
        EnumC134146Rn enumC134146Rn2 = new EnumC134146Rn("CSAM_COMPOSER_BLOCK", 1, 2);
        A0A = enumC134146Rn2;
        EnumC134146Rn enumC134146Rn3 = new EnumC134146Rn("DISABLE_DOWNLOADS", 2, 4);
        A0E = enumC134146Rn3;
        EnumC134146Rn enumC134146Rn4 = new EnumC134146Rn("DISABLE_FORWARDING", 3, 8);
        A0F = enumC134146Rn4;
        EnumC134146Rn enumC134146Rn5 = new EnumC134146Rn("CSAM_DISABLE_ADDING_RISKY_USERS", 4, 16);
        A0B = enumC134146Rn5;
        EnumC134146Rn enumC134146Rn6 = new EnumC134146Rn("CSAM_EDUCATE", 5, 32);
        A0C = enumC134146Rn6;
        EnumC134146Rn enumC134146Rn7 = new EnumC134146Rn("CSAM_EDUCATE_REPORT_UPSELL", 6, 64);
        A0D = enumC134146Rn7;
        EnumC134146Rn enumC134146Rn8 = new EnumC134146Rn("PROACTIVE_WARNING_IIC", 7, 128);
        A0M = enumC134146Rn8;
        EnumC134146Rn enumC134146Rn9 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_NAME_BYSTANDER", 8, 256);
        A06 = enumC134146Rn9;
        EnumC134146Rn enumC134146Rn10 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_NAME_UPLOADER", 9, 512);
        A07 = enumC134146Rn10;
        EnumC134146Rn enumC134146Rn11 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_PHOTO_BYSTANDER", 10, 1024);
        A08 = enumC134146Rn11;
        EnumC134146Rn enumC134146Rn12 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_PHOTO_UPLOADER", 11, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
        A09 = enumC134146Rn12;
        EnumC134146Rn enumC134146Rn13 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_NAME_AND_PHOTO_BYSTANDER", 12, 4096);
        A04 = enumC134146Rn13;
        EnumC134146Rn enumC134146Rn14 = new EnumC134146Rn("CSAM_BLOCK_ACCESS_THREAD_NAME_AND_PHOTO_UPLOADER", 13, Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
        A05 = enumC134146Rn14;
        EnumC134146Rn enumC134146Rn15 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_NAME_BYSTANDER", 14, Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET);
        A0I = enumC134146Rn15;
        EnumC134146Rn enumC134146Rn16 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_NAME_UPLOADER", 15, Constants.LOAD_RESULT_PGO);
        A0J = enumC134146Rn16;
        EnumC134146Rn enumC134146Rn17 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_PHOTO_BYSTANDER", 16, 65536);
        A0K = enumC134146Rn17;
        EnumC134146Rn enumC134146Rn18 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_PHOTO_UPLOADER", 17, 131072);
        A0L = enumC134146Rn18;
        EnumC134146Rn enumC134146Rn19 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_NAME_AND_PHOTO_BYSTANDER", 18, Constants.LOAD_RESULT_DEX2OAT_TRY_PERIODIC_PGO_COMP_ATTEMPTED);
        A0G = enumC134146Rn19;
        EnumC134146Rn enumC134146Rn20 = new EnumC134146Rn("DOI_BLOCK_ACCESS_THREAD_NAME_AND_PHOTO_UPLOADER", 19, Constants.LOAD_RESULT_WITH_VDEX_ODEX);
        A0H = enumC134146Rn20;
        EnumC134146Rn[] enumC134146RnArr = {enumC134146Rn, enumC134146Rn2, enumC134146Rn3, enumC134146Rn4, enumC134146Rn5, enumC134146Rn6, enumC134146Rn7, enumC134146Rn8, enumC134146Rn9, enumC134146Rn10, enumC134146Rn11, enumC134146Rn12, enumC134146Rn13, enumC134146Rn14, enumC134146Rn15, enumC134146Rn16, enumC134146Rn17, enumC134146Rn18, enumC134146Rn19, enumC134146Rn20};
        A02 = enumC134146RnArr;
        A01 = AbstractC269016z.A00(enumC134146RnArr);
        EnumC134146Rn[] enumC134146RnArrValues = values();
        int iA00 = C03S.A00(enumC134146RnArrValues.length);
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA00 < 16 ? 16 : iA00);
        for (EnumC134146Rn enumC134146Rn21 : enumC134146RnArrValues) {
            linkedHashMap.put(Integer.valueOf(enumC134146Rn21.f386id), enumC134146Rn21);
        }
        A00 = linkedHashMap;
    }

    public EnumC134146Rn(String str, int i, int i2) {
        this.f386id = i2;
    }

    public static EnumC134146Rn valueOf(String str) {
        return (EnumC134146Rn) Enum.valueOf(EnumC134146Rn.class, str);
    }

    public static EnumC134146Rn[] values() {
        return (EnumC134146Rn[]) A02.clone();
    }

    @NeverInline
    public final boolean A00() {
        return this == A06 || this == A07 || this == A08 || this == A09 || this == A04 || this == A05;
    }

    @NeverInline
    public final boolean A01() {
        return this == A0I || this == A0J || this == A0K || this == A0L || this == A0G || this == A0H;
    }
}
