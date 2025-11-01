package p000X;

import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.66P, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C66P {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ C66P[] A01;
    public static final C66P A02;
    public static final C66P A03;
    public static final C66P A04;
    public static final C66P A05;
    public static final C66P A06;
    public static final C66P A07;
    public static final C66P A08;
    public static final C66P A09;
    public static final C66P A0A;
    public static final C66P A0B;
    public static final C66P A0C;
    public static final C66P A0D;
    public static final C66P A0E;
    public static final C66P A0F;
    public static final C66P A0G;
    public static final C66P A0H;
    public static final C66P A0I;
    public static final C66P A0J;
    public static final C66P A0K;
    public static final C66P A0L;
    public static final C66P A0M;
    public static final C66P A0N;
    public static final C66P A0O;
    public static final C66P A0P;
    public static final C66P A0Q;
    public static final C66P A0R;
    public static final C66P A0S;
    public static final C66P A0T;
    public static final C66P A0U;
    public static final C66P A0V;
    public static final C66P A0W;
    public static final C66P A0X;
    public static final C66P A0Y;
    public final int value;

    static {
        C66P c66p = new C66P(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, 0, 0);
        A0V = c66p;
        C66P c66p2 = new C66P("LOCALLY_SENT", 1, 1);
        A0D = c66p2;
        C66P c66p3 = new C66P("RESOLVED_FROM_WA", 2, 2);
        A0S = c66p3;
        C66P c66p4 = new C66P("RESOLVED_FROM_EB", 3, 3);
        A0K = c66p4;
        C66P c66p5 = new C66P("RESOLVED_FROM_DISK_CACHE", 4, 4);
        A0J = c66p5;
        C66P c66p6 = new C66P("RESOLVED_FROM_IN_MEMORY_FILE_PATH", 5, 5);
        A0N = c66p6;
        C66P c66p7 = new C66P("RESOLVED_FROM_LOCAL_MAPPING", 6, 6);
        A0O = c66p7;
        C66P c66p8 = new C66P("RESOLVED_FROM_RECEIVER_FETCH", 7, 7);
        A0Q = c66p8;
        C66P c66p9 = new C66P("RESOLVED_FROM_IN_MEMORY_DATA_BLOB", 8, 8);
        A0M = c66p9;
        C66P c66p10 = new C66P("LOCALLY_SENT_TEMP_FILE_LOCATION", 9, 9);
        A0E = c66p10;
        C66P c66p11 = new C66P("RESOLVED_FROM_STICKER_TRANSPORT", 10, 10);
        A0R = c66p11;
        C66P c66p12 = new C66P("RESOLVED_FROM_MEDIA_PLATFORM", 11, 11);
        A0P = c66p12;
        C66P c66p13 = new C66P("RESOLVED_FROM_WA_FULL_FALLBACK", 12, 12);
        A0T = c66p13;
        C66P c66p14 = new C66P("RESOLVED_FROM_EB_FULL_FALLBACK", 13, 13);
        A0L = c66p14;
        C66P c66p15 = new C66P("PENDING_DOWNLOAD", 14, -1);
        A0I = c66p15;
        C66P c66p16 = new C66P("CONTENT_EXPIRED", 15, -2);
        A04 = c66p16;
        C66P c66p17 = new C66P("USER_DELETED", 16, -3);
        A0X = c66p17;
        C66P c66p18 = new C66P("CONTENT_REPLACED", 17, -4);
        A05 = c66p18;
        C66P c66p19 = new C66P("FILE_NOT_FOUND", 18, -5);
        A08 = c66p19;
        C66P c66p20 = new C66P("CONTENT_DELETED_BY_MESSAGE_EXPIRATION", 19, -6);
        A03 = c66p20;
        C66P c66p21 = new C66P("UNKNOWN_FAILURE", 20, -7);
        A0W = c66p21;
        C66P c66p22 = new C66P("TRANSPORT_FAILURE", 21, -8);
        A0U = c66p22;
        C66P c66p23 = new C66P("WCMMS_FAILURE", 22, -9);
        A0Y = c66p23;
        C66P c66p24 = new C66P("MEM_FAILURE", 23, -10);
        A0G = c66p24;
        C66P c66p25 = new C66P("LEGACY_DOWNLOAD_FAILURE", 24, -11);
        A0C = c66p25;
        C66P c66p26 = new C66P("CONNECTION_BLOCK_FAILURE", 25, -12);
        A02 = c66p26;
        C66P c66p27 = new C66P("FULL_FALLBACK_FAILURE", 26, -13);
        A09 = c66p27;
        C66P c66p28 = new C66P("DISK_CACHE_FILE_NOT_FOUND", 27, -14);
        A06 = c66p28;
        C66P c66p29 = new C66P("DOWNLOAD_NOT_SUPPORTED_IN_REQUEST_LEVEL", 28, -15);
        A07 = c66p29;
        C66P c66p30 = new C66P("MISSING_ATTACHMENT_ROW", 29, -16);
        A0H = c66p30;
        C66P c66p31 = new C66P("INVALID_CONTENT_TOKEN", 30, -17);
        A0A = c66p31;
        C66P c66p32 = new C66P("MEDIA_VALIDATION_FAILURE", 31, -18);
        A0F = c66p32;
        C66P c66p33 = new C66P("INVALID_METADATA", 32, -101);
        A0B = c66p33;
        C66P c66p34 = new C66P("INVALID_EMPTY_SIDECAR_STREAMING_DOWNLOAD", 33, -102);
        C66P[] c66pArr = new C66P[34];
        System.arraycopy(new C66P[]{c66p, c66p2, c66p3, c66p4, c66p5, c66p6, c66p7, c66p8, c66p9, c66p10, c66p11, c66p12, c66p13, c66p14, c66p15, c66p16, c66p17, c66p18, c66p19, c66p20, c66p21, c66p22, c66p23, c66p24, c66p25, c66p26, c66p27}, 0, c66pArr, 0, 27);
        System.arraycopy(new C66P[]{c66p28, c66p29, c66p30, c66p31, c66p32, c66p33, c66p34}, 0, c66pArr, 27, 7);
        A01 = c66pArr;
        A00 = AbstractC269016z.A00(c66pArr);
    }

    public C66P(String str, int i, int i2) {
        this.value = i2;
    }

    public static C66P valueOf(String str) {
        return (C66P) Enum.valueOf(C66P.class, str);
    }

    public static C66P[] values() {
        return (C66P[]) A01.clone();
    }
}
