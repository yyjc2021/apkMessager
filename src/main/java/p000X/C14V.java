package p000X;

import android.os.RemoteException;
import java.util.concurrent.ExecutionException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.14V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C14V {
    public static final /* synthetic */ C14V[] A00;
    public static final C14V A01;
    public static final C14V A02;
    public static final C14V A03;
    public static final C14V A04;
    public static final C14V A05;
    public static final C14V A06;
    public static final C14V A07;

    @Deprecated
    public static final C14V A08;
    public static final C14V A09;
    public static final C14V A0A;
    public static final C14V A0B;
    public static final C14V A0C;
    public static final C14V A0D;
    public static final C14V A0E;
    public static final C14V A0F;
    public static final C14V A0G;
    public static final C14V A0H;
    public static final C14V A0I;
    public static final C14V A0J;
    public static final C14V A0K;
    public static final C14V A0L;
    public static final C14V A0M;
    public static final C14V A0N;
    public static final C14V A0O;
    public static final C14V A0P;
    public static final C14V A0Q;
    public static final C14V A0R;

    @Deprecated
    public static final C14V A0S;

    @Deprecated
    public static final C14V A0T;
    public static final C14V A0U;
    public static final C14V A0V;
    public static final C14V A0W;
    public static final C14V A0X;
    public static final C14V A0Y;
    public static final C14V A0Z;
    public static final C14V A0a;
    public static final C14V A0b;
    public static final C14V A0c;
    public static final C14V A0d;
    public static final C14V A0e;
    public static final C14V A0f;
    public static final C14V A0g;
    public static final C14V A0h;
    public static final C14V A0i;
    public static final C14V A0j;
    public static final C14V A0k;

    @Deprecated
    public static final C14V A0l;
    public static final C14V A0m;
    public static final C14V A0n;
    public static final C14V A0o;
    public static final C14V A0p;
    public static final C14V A0q;

    @Deprecated
    public static final C14V A0r;
    public static final C14V A0s;
    public static final C14V A0t;
    public static final C14V A0u;
    public static final C14V A0v;
    public static final C14V A0w;
    public static final C14V A0x;
    public static final C14V A0y;
    public static final C14V A0z;

    static {
        C14V c14vA02 = A02("UNCATEGORIZED_ERROR", 0);
        A0r = c14vA02;
        C14V c14vA022 = A02("EXECUTION_EXCEPTION", 1);
        A08 = c14vA022;
        C14V c14vA023 = A02("INTERRUPTED_EXCEPTION", 2);
        A0T = c14vA023;
        C14V c14vA024 = A02("REMOTE_EXCEPTION", 3);
        A0l = c14vA024;
        C14V c14vA025 = A02("HUMAN_ERROR", 4);
        A0S = c14vA025;
        C14V c14vA026 = A02("REF_CODE_EXPIRED", 5);
        A0k = c14vA026;
        C14V c14vA027 = A02("USER_ABORT", 6);
        A0t = c14vA027;
        C14V c14vA028 = A02("NOT_CONNECTED", 7);
        A0Z = c14vA028;
        C14V c14vA029 = A02("CONNECT_FAILED", 8);
        A05 = c14vA029;
        C14V c14vA0210 = A02("CONNECTION_LOST", 9);
        A04 = c14vA0210;
        C14V c14vA0211 = A02("BY_REQUEST", 10);
        A03 = c14vA0211;
        C14V c14vA0212 = A02("DISCONNECTED", 11);
        A06 = c14vA0212;
        C14V c14vA0213 = A02("STALED_CONNECTION", 12);
        A0q = c14vA0213;
        C14V c14vA0214 = A02("NETWORK_ERROR", 13);
        A0Y = c14vA0214;
        C14V c14vA0215 = A02("MQTT_ERROR", 14);
        A0X = c14vA0215;
        C14V c14vA0216 = A02("FAILED_SOCKET_ERROR", 15);
        A0P = c14vA0216;
        C14V c14vA0217 = A02("FAILED_SOCKET_CONNECT_ERROR", 16);
        A0M = c14vA0217;
        C14V c14vA0218 = A02("FAILED_SOCKET_CONNECT_TIMEOUT", 17);
        A0O = c14vA0218;
        C14V c14vA0219 = A02("FAILED_DNS_RESOLVE_TIMEOUT", 18);
        A0I = c14vA0219;
        C14V c14vA0220 = A02("FAILED_MQTT_CONACK_TIMEOUT", 19);
        A0L = c14vA0220;
        C14V c14vA0221 = A02("FAILED_CONNECT_MESSAGE", 20);
        A0G = c14vA0221;
        C14V c14vA0222 = A02("FAILED_CONNACK_READ", 21);
        A0A = c14vA0222;
        C14V c14vA0223 = A02("FAILED_INVALID_CONACK", 22);
        A0K = c14vA0223;
        C14V c14vA0224 = A02("FAILED_DNS_UNRESOLVED", 23);
        A0J = c14vA0224;
        C14V c14vA0225 = A02("FAILED_CREATE_IOSTREAM", 24);
        A0H = c14vA0225;
        C14V c14vA0226 = A02("FAILED_CONNECTION_REFUSED", 25);
        A0B = c14vA0226;
        C14V c14vA0227 = A02("FAILED_CONNECTION_REFUSED_SERVER_SHEDDING_LOAD", 26);
        A0E = c14vA0227;
        C14V c14vA0228 = A02("FAILED_UNEXPECTED_DISCONNECT", 27);
        A0R = c14vA0228;
        C14V c14vA0229 = A02("FAILED_CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD", 28);
        A0C = c14vA0229;
        C14V c14vA0230 = A02("FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED", 29);
        A0D = c14vA0230;
        C14V c14vA0231 = A02("FAILED_CONNECTION_UNKNOWN_CONNECT_HASH", 30);
        A0F = c14vA0231;
        C14V c14vA0232 = A02("FAILED_SOCKET_CONNECT_ERROR_SSL_CLOCK_SKEW", 31);
        A0N = c14vA0232;
        C14V c14vA0233 = A02("FAILED_STOPPED_BEFORE_SSL", 32);
        A0Q = c14vA0233;
        C14V c14vA0234 = A02("SERVICE_DESTROY", 33);
        A0o = c14vA0234;
        C14V c14vA0235 = A02("SERVICE_STOP", 34);
        A0p = c14vA0235;
        C14V c14vA0236 = A02("KICK_SHOULD_NOT_CONNECT", 35);
        A0W = c14vA0236;
        C14V c14vA0237 = A02("KICK_CONFIG_CHANGED", 36);
        A0V = c14vA0237;
        C14V c14vA0238 = A02("KEEPALIVE_SHOULD_NOT_CONNECT", 37);
        A0U = c14vA0238;
        C14V c14vA0239 = A02("EXPIRE_CONNECTION", 38);
        A09 = c14vA0239;
        C14V c14vA0240 = A02("OPERATION_TIMEOUT", 39);
        A0a = c14vA0240;
        C14V c14vA0241 = A02("PING_UNRECEIVED", 40);
        A0b = c14vA0241;
        C14V c14vA0242 = A02("READ_TIMEOUT", 41);
        A0j = c14vA0242;
        C14V c14vA0243 = A02("READ_EOF", 42);
        A0d = c14vA0243;
        C14V c14vA0244 = A02("READ_SOCKET", 43);
        A0h = c14vA0244;
        C14V c14vA0245 = A02("READ_SSL", 44);
        A0i = c14vA0245;
        C14V c14vA0246 = A02("READ_IO", 45);
        A0g = c14vA0246;
        C14V c14vA0247 = A02("READ_FORMAT", 46);
        A0f = c14vA0247;
        C14V c14vA0248 = A02("READ_FAILURE_UNCLASSIFIED", 47);
        A0e = c14vA0248;
        C14V c14vA0249 = A02("WRITE_TIMEOUT", 48);
        A0z = c14vA0249;
        C14V c14vA0250 = A02("WRITE_EOF", 49);
        A0u = c14vA0250;
        C14V c14vA0251 = A02("WRITE_SOCKET", 50);
        A0x = c14vA0251;
        C14V c14vA0252 = A02("WRITE_SSL", 51);
        A0y = c14vA0252;
        C14V c14vA0253 = A02("WRITE_IO", 52);
        A0w = c14vA0253;
        C14V c14vA0254 = A02("WRITE_FAILURE_UNCLASSIFIED", 53);
        A0v = c14vA0254;
        C14V c14vA0255 = A02("UNKNOWN_RUNTIME", 54);
        A0s = c14vA0255;
        C14V c14vA0256 = A02("SEND_FAILURE", 55);
        A0m = c14vA0256;
        C14V c14vA0257 = A02("DISCONNECT_FROM_SERVER", 56);
        A07 = c14vA0257;
        C14V c14vA0258 = A02("SERIALIZER_FAILURE", 57);
        A0n = c14vA0258;
        C14V c14vA0259 = A02("PREEMPTIVE_RECONNECT_SUCCESS", 58);
        A0c = c14vA0259;
        C14V c14vA0260 = A02("ABORTED_PREEMPTIVE_RECONNECT", 59);
        A01 = c14vA0260;
        C14V c14vA0261 = A02("AUTH_CREDENTIALS_CHANGE", 60);
        A02 = c14vA0261;
        C14V c14vA0262 = A02("NETWORK_LOST", 61);
        C14V[] c14vArr = new C14V[62];
        System.arraycopy(new C14V[]{c14vA02, c14vA022, c14vA023, c14vA024, c14vA025, c14vA026, c14vA027, c14vA028, c14vA029, c14vA0210, c14vA0211, c14vA0212, c14vA0213, c14vA0214, c14vA0215, c14vA0216, c14vA0217, c14vA0218, c14vA0219, c14vA0220, c14vA0221, c14vA0222, c14vA0223, c14vA0224, c14vA0225, c14vA0226, c14vA0227}, 0, c14vArr, 0, 27);
        System.arraycopy(new C14V[]{c14vA0228, c14vA0229, c14vA0230, c14vA0231, c14vA0232, c14vA0233, c14vA0234, c14vA0235, c14vA0236, c14vA0237, c14vA0238, c14vA0239, c14vA0240, c14vA0241, c14vA0242, c14vA0243, c14vA0244, c14vA0245, c14vA0246, c14vA0247, c14vA0248, c14vA0249, c14vA0250, c14vA0251, c14vA0252, c14vA0253, c14vA0254}, 0, c14vArr, 27, 27);
        System.arraycopy(new C14V[]{c14vA0255, c14vA0256, c14vA0257, c14vA0258, c14vA0259, c14vA0260, c14vA0261, c14vA0262}, 0, c14vArr, 54, 8);
        A00 = c14vArr;
    }

    @Deprecated
    public static C14V A00(Exception exc) {
        return exc instanceof C14W ? ((C14W) exc).mError : exc instanceof ExecutionException ? A08 : exc instanceof InterruptedException ? A0T : exc instanceof RemoteException ? A0l : exc instanceof NullPointerException ? A0S : A0r;
    }

    public static C14V A02(String str, int i) {
        return new C14V(str, i);
    }

    public static C14V valueOf(String str) {
        return (C14V) Enum.valueOf(C14V.class, str);
    }

    public static C14V[] values() {
        return (C14V[]) A00.clone();
    }

    public static C14V A01(String str) {
        for (C14V c14v : values()) {
            if (c14v.name().equals(str)) {
                return c14v;
            }
        }
        return A0r;
    }

    public C14V(String str, int i) {
    }
}
