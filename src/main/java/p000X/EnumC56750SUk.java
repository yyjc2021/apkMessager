package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.SUk, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class EnumC56750SUk {
    public static final EnumC56750SUk[] A00;
    public static final /* synthetic */ EnumEntries A01;
    public static final /* synthetic */ EnumC56750SUk[] A02;
    public static final EnumC56750SUk A03;
    public static final EnumC56750SUk A04;
    public static final EnumC56750SUk A05;
    public static final EnumC56750SUk A06;
    public static final EnumC56750SUk A07;
    public static final EnumC56750SUk A08;
    public static final EnumC56750SUk A09;
    public static final EnumC56750SUk A0A;
    public static final EnumC56750SUk A0B;
    public static final EnumC56750SUk A0C;
    public static final EnumC56750SUk A0D;
    public static final EnumC56750SUk A0E;
    public static final EnumC56750SUk A0F;
    public static final EnumC56750SUk A0G;
    public static final EnumC56750SUk A0H;
    public static final EnumC56750SUk A0I;
    public static final EnumC56750SUk A0J;
    public static final EnumC56750SUk A0K;
    public static final EnumC56750SUk A0L;
    public static final EnumC56750SUk A0M;
    public static final EnumC56750SUk A0N;
    public final String loggingName;
    public final Number value;

    static {
        EnumC56750SUk enumC56750SUk = new EnumC56750SUk(0, "NONE", "SAP_VESTA_ERROR_CODE_NONE", 0);
        A0G = enumC56750SUk;
        EnumC56750SUk enumC56750SUk2 = new EnumC56750SUk(1, "INTERNAL", "SAP_VESTA_ERROR_CODE_INTERNAL", 1);
        A0A = enumC56750SUk2;
        EnumC56750SUk enumC56750SUk3 = new EnumC56750SUk(2, "ITEM_NOT_FOUND", "SAP_VESTA_ERROR_CODE_ITEM_NOT_FOUND", 2);
        A0B = enumC56750SUk3;
        EnumC56750SUk enumC56750SUk4 = new EnumC56750SUk(3, "LOGIN_REQUEST_RATE_LIMIT", "SAP_VESTA_ERROR_CODE_LOGIN_REQUEST_RATE_LIMIT", 3);
        A0C = enumC56750SUk4;
        EnumC56750SUk enumC56750SUk5 = new EnumC56750SUk(4, "NOT_AUTHORIZED", "SAP_VESTA_ERROR_CODE_NOT_AUTHORIZED", 4);
        A0H = enumC56750SUk5;
        EnumC56750SUk enumC56750SUk6 = new EnumC56750SUk(5, "INCORRECT_PASSWORD", "SAP_VESTA_ERROR_CODE_WRONG_PASSWORD", 5);
        A09 = enumC56750SUk6;
        EnumC56750SUk enumC56750SUk7 = new EnumC56750SUk(6, "FORBIDDEN", "SAP_VESTA_ERROR_CODE_FORBIDDEN", 6);
        A07 = enumC56750SUk7;
        EnumC56750SUk enumC56750SUk8 = new EnumC56750SUk(7, "GRAPH_QL_NETWORK_ERROR", "SAP_VESTA_ERROR_CODE_GRAPH_QL_NETWORK_ERROR", 7);
        A08 = enumC56750SUk8;
        EnumC56750SUk enumC56750SUk9 = new EnumC56750SUk(8, "POST_LOGIN_FAILURE_NOT_RETRYABLE", "SAP_VESTA_ERROR_CODE_POST_LOGIN_FAILURE_NONRETRYABLE", 8);
        A0K = enumC56750SUk9;
        EnumC56750SUk enumC56750SUk10 = new EnumC56750SUk(9, "PIN_NORMALIZATION_FAILED", "SAP_VESTA_ERROR_CODE_PIN_NORMALIZATION_FAILED", 9);
        A0J = enumC56750SUk10;
        EnumC56750SUk enumC56750SUk11 = new EnumC56750SUk(10, "SECURITY_QUESTION_NORMALIZATION_FAILED", "SAP_VESTA_ERROR_CODE_SECURITY_QUESTION_NORMALIZATION_FAILED", 10);
        A0L = enumC56750SUk11;
        EnumC56750SUk enumC56750SUk12 = new EnumC56750SUk(11, "FAILED_HSM_VDID_FETCH", "SAP_VESTA_ERROR_CODE_FAILED_HSM_VDID_FETCH", 11);
        A05 = enumC56750SUk12;
        EnumC56750SUk enumC56750SUk13 = new EnumC56750SUk(12, "MISSING_ADD_DEVICE_RESULT", "SAP_VESTA_ERROR_CODE_MISSING_ADD_DEVICE_RESULT", 12);
        A0D = enumC56750SUk13;
        EnumC56750SUk enumC56750SUk14 = new EnumC56750SUk(13, "ADD_DEVICE_ERROR", "SAP_VESTA_ERROR_CODE_ADD_DEVICE_ERROR", 13);
        A03 = enumC56750SUk14;
        EnumC56750SUk enumC56750SUk15 = new EnumC56750SUk(14, "WRONG_RECOVERY_CODE", "SAP_VESTA_ERROR_CODE_WRONG_RECOVERY_CODE", 14);
        A0N = enumC56750SUk15;
        EnumC56750SUk enumC56750SUk16 = new EnumC56750SUk(15, "NULL_VIRTUAL_DEVICE_ID", "SAP_VESTA_ERROR_CODE_VIRTUAL_DEVICE_ID_NOT_FOUND", 15);
        A0I = enumC56750SUk16;
        EnumC56750SUk enumC56750SUk17 = new EnumC56750SUk(16, "FAILED_RECOVERY_CODE_GENERATION", "SAP_VESTA_ERROR_CODE_FAILED_RECOVERY_CODE_GENERATION", 16);
        A06 = enumC56750SUk17;
        EnumC56750SUk enumC56750SUk18 = new EnumC56750SUk(17, "MISSING_VIRTUAL_DEVICE_RESULT", "SAP_VESTA_ERROR_CODE_MISSING_VIRTUAL_DEVICE_RESULT", 17);
        A0F = enumC56750SUk18;
        EnumC56750SUk enumC56750SUk19 = new EnumC56750SUk(18, "CREATE_UNIQUE_VIRTUAL_DEVICE_FAILURE", "SAP_VESTA_ERROR_CODE_CREATE_UNIQUE_VIRTUAL_DEVICE_FAILURE", 18);
        A04 = enumC56750SUk19;
        EnumC56750SUk enumC56750SUk20 = new EnumC56750SUk(19, "MISSING_HSM_VDID", "SAP_VESTA_ERROR_CODE_MISSING_HSM_VDID", 19);
        A0E = enumC56750SUk20;
        EnumC56750SUk enumC56750SUk21 = new EnumC56750SUk(20, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 20);
        A0M = enumC56750SUk21;
        EnumC56750SUk[] enumC56750SUkArr = {enumC56750SUk, enumC56750SUk2, enumC56750SUk3, enumC56750SUk4, enumC56750SUk5, enumC56750SUk6, enumC56750SUk7, enumC56750SUk8, enumC56750SUk9, enumC56750SUk10, enumC56750SUk11, enumC56750SUk12, enumC56750SUk13, enumC56750SUk14, enumC56750SUk15, enumC56750SUk16, enumC56750SUk17, enumC56750SUk18, enumC56750SUk19, enumC56750SUk20, enumC56750SUk21};
        A02 = enumC56750SUkArr;
        A01 = AbstractC269016z.A00(enumC56750SUkArr);
        A00 = values();
    }

    public EnumC56750SUk(Number number, String str, String str2, int i) {
        this.value = number;
        this.loggingName = str2;
    }

    public static EnumC56750SUk valueOf(String str) {
        return (EnumC56750SUk) Enum.valueOf(EnumC56750SUk.class, str);
    }

    public static EnumC56750SUk[] values() {
        return (EnumC56750SUk[]) A02.clone();
    }
}
