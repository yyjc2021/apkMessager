package p000X;

import com.facebookpay.offsite.models.message.MessageAvailabilityResponseId$Companion;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import kotlin.enums.EnumEntries;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FN3 {
    public static final /* synthetic */ EnumEntries A00;
    public static final /* synthetic */ FN3[] A01;
    public static final FN3 A02;
    public static final FN3 A03;
    public static final FN3 A04;
    public static final FN3 A05;
    public static final FN3 A06;
    public static final FN3 A07;
    public static final FN3 A08;
    public static final FN3 A09;
    public static final FN3 A0A;
    public static final FN3 A0B;
    public static final FN3 A0C;
    public static final FN3 A0D;
    public static final FN3 A0E;
    public static final FN3 A0F;
    public static final FN3 A0G;
    public static final FN3 A0H;
    public static final FN3 A0I;
    public static final FN3 A0J;
    public static final FN3 A0K;
    public static final FN3 A0L;
    public static final FN3 A0M;
    public static final FN3 A0N;
    public static final FN3 A0O;
    public static final FN3 A0P;
    public static final FN3 A0Q;
    public static final FN3 A0R;
    public static final FN3 A0S;
    public static final FN3 A0T;
    public static final FN3 A0U;
    public static final FN3 A0V;
    public static final FN3 A0W;
    public static final FN3 A0X;
    public static final FN3 A0Y;
    public static final FN3 A0Z;
    public final int code;
    public final String message;

    static {
        FN3 fn3A00 = A00(OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID, "Unknown error", 0);
        A0X = fn3A00;
        FN3 fn3A002 = A00("ACCOUNT_NOT_MATCH", "Accounts do not match", 1);
        A03 = fn3A002;
        FN3 fn3A003 = A00("INVALID_CONTACT", "Invalid contact", 2);
        A0A = fn3A003;
        FN3 fn3A004 = A00("NETWORK_ERROR", "Network error", 3);
        A0K = fn3A004;
        FN3 fn3A005 = A00("PERMISSION_ERROR", "Permission error", 4);
        A0Q = fn3A005;
        FN3 fn3A006 = A00("CALL_IN_PROGRESS", "Call already in progress", 5);
        A05 = fn3A006;
        FN3 fn3A007 = A00("VOIP_DISABLED", "Voip disabled", 6);
        A0Z = fn3A007;
        FN3 fn3A008 = A00("INVALID_REQUEST", "Invalid request", 7);
        A0B = fn3A008;
        FN3 fn3A009 = A00("FEATURE_NOT_ENABLED", "Feature is not enabled", 8);
        A08 = fn3A009;
        FN3 fn3A0010 = A00("SEND_OPERATION_FAILED", "Send message operation failed", 9);
        A0T = fn3A0010;
        FN3 fn3A0011 = A00("RECEIVE_EXTERNAL_FILE_FAILED", "Receiving external file failed", 10);
        A0R = fn3A0011;
        FN3 fn3A0012 = A00("TIMEOUT", "Operation timed out", 11);
        A0V = fn3A0012;
        FN3 fn3A0013 = A00(MessageAvailabilityResponseId$Companion.NOT_SUPPORTED, "Operation not supported", 12);
        A0M = fn3A0013;
        FN3 fn3A0014 = A00("UNSUPPORTED_PROTOCOL_VERSION", "This protocol version is no longer supported", 13);
        A0Y = fn3A0014;
        FN3 fn3A0015 = A00("APP_NOT_LOGGED_IN", "App is not logged in", 14);
        A04 = fn3A0015;
        FN3 fn3A0016 = A00("MESSAGE_THREAD_IN_VANISH_MODE", "The thread is in vanish mode", 15);
        A0H = fn3A0016;
        FN3 fn3A0017 = A00("CALL_THREAD_IN_VANISH_MODE", "Try to call thread in vanish mode", 16);
        A06 = fn3A0017;
        FN3 fn3A0018 = A00("MESSAGE_THREAD_E2EE", "The thread is E2E encrypted", 17);
        A0G = fn3A0018;
        FN3 fn3A0019 = A00("FETCH_CONTACTS_ERROR", "Failed to fetch contacts", 18);
        A09 = fn3A0019;
        FN3 fn3A0020 = A00("SERIALIZATION_ERROR", "Failed to serialize response", 19);
        A0U = fn3A0020;
        FN3 fn3A0021 = A00("TRANSIENT_ASYNC_OPERATION_ERROR", "Async operation error", 20);
        A0W = fn3A0021;
        FN3 fn3A0022 = A00("OFFLINE_ERROR", "No network connection", 21);
        A0P = fn3A0022;
        FN3 fn3A0023 = A00("LOAD_THREADS_ERROR", "Failed to load threads", 22);
        A0E = fn3A0023;
        FN3 fn3A0024 = A00("MEDIA_PERMISSION_ERROR", "Media Permission error", 23);
        A0F = fn3A0024;
        FN3 fn3A0025 = A00("ACCOUNT_NOT_CONNECTED", "Account not connected", 24);
        A02 = fn3A0025;
        FN3 fn3A0026 = A00("LOAD_MESSAGES_ERROR", "Failed to load messages", 25);
        A0D = fn3A0026;
        FN3 fn3A0027 = A00("SEND_ON_OPEN_THREAD_ERROR", "Cannot send messages on an open 1:1 thread", 26);
        A0S = fn3A0027;
        FN3 fn3A0028 = A00("EXECUTION_ERROR", "Unknown error", 27);
        A07 = fn3A0028;
        FN3 fn3A0029 = A00("NOT_TRUSTED_APP", "Caller app is not trusted", 28);
        A0N = fn3A0029;
        FN3 fn3A0030 = A00("NOT_ALLOWED_USER", "User is not allowed to IPC", 29);
        A0L = fn3A0030;
        FN3 fn3A0031 = A00("MISSING_VIDEO_CALLING_PERMISSION", "Camera permission is denied", 30);
        A0J = fn3A0031;
        FN3 fn3A0032 = A00("LIVE_LOCATION_SESSION_ALREADY_EXISTS", "Live location session already exists for this conversation", 31);
        A0C = fn3A0032;
        FN3 fn3A0033 = A00("MISSING_LOCATION_PERMISSION", "Location permission is denied", 32);
        A0I = fn3A0033;
        FN3 fn3A0034 = A00("NO_ACTIVE_LIVE_LOCATION_SESSION", "No active live location sharing found for this conversation", 33);
        A0O = fn3A0034;
        FN3[] fn3Arr = new FN3[34];
        System.arraycopy(new FN3[]{fn3A0028, fn3A0029, fn3A0030, fn3A0031, fn3A0032, fn3A0033, fn3A0034}, C18O.A1X(new FN3[]{fn3A00, fn3A002, fn3A003, fn3A004, fn3A005, fn3A006, fn3A007, fn3A008, fn3A009, fn3A0010, fn3A0011, fn3A0012, fn3A0013, fn3A0014, fn3A0015, fn3A0016, fn3A0017, fn3A0018, fn3A0019, fn3A0020, fn3A0021, fn3A0022, fn3A0023, fn3A0024, fn3A0025, fn3A0026, fn3A0027}, fn3Arr) ? 1 : 0, fn3Arr, 27, 7);
        A01 = fn3Arr;
        A00 = AbstractC269016z.A00(fn3Arr);
    }

    public FN3(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }

    public static FN3 A00(String str, String str2, int i) {
        return new FN3(str, i, i, str2);
    }

    public static FN3 valueOf(String str) {
        return (FN3) Enum.valueOf(FN3.class, str);
    }

    public static FN3[] values() {
        return (FN3[]) A01.clone();
    }
}
