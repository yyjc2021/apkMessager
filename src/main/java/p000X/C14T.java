package p000X;

import java.io.EOFException;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.concurrent.TimeoutException;
import java.util.zip.DataFormatException;
import javax.net.ssl.SSLException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: X.14T, reason: invalid class name */
/* loaded from: classes.dex */
public final class C14T {
    public static final /* synthetic */ C14T[] A00;
    public static final C14T A01;
    public static final C14T A02;
    public static final C14T A03;
    public static final C14T A04;
    public static final C14T A05;
    public static final C14T A06;
    public static final C14T A07;
    public static final C14T A08;
    public static final C14T A09;
    public static final C14T A0A;
    public static final C14T A0B;
    public static final C14T A0C;
    public static final C14T A0D;
    public static final C14T A0E;
    public static final C14T A0F;
    public static final C14T A0G;
    public static final C14T A0H;
    public static final C14T A0I;
    public static final C14T A0J;
    public static final C14T A0K;
    public static final C14T A0L;
    public static final C14T A0M;
    public static final C14T A0N;
    public static final C14T A0O;
    public static final C14T A0P;
    public static final C14T A0Q;
    public static final C14T A0R;
    public static final C14T A0S;
    public static final C14T A0T;

    static {
        C14T c14t = new C14T("SERVICE_DESTROY", 0);
        A0L = c14t;
        C14T c14t2 = new C14T("SERVICE_STOP", 1);
        A0M = c14t2;
        C14T c14t3 = new C14T("KICK_SHOULD_NOT_CONNECT", 2);
        A07 = c14t3;
        C14T c14t4 = new C14T("KICK_CONFIG_CHANGED", 3);
        A06 = c14t4;
        C14T c14t5 = new C14T("KEEPALIVE_SHOULD_NOT_CONNECT", 4);
        A05 = c14t5;
        C14T c14t6 = new C14T("EXPIRE_CONNECTION", 5);
        A04 = c14t6;
        C14T c14t7 = new C14T("OPERATION_TIMEOUT", 6);
        A09 = c14t7;
        C14T c14t8 = new C14T("PING_UNRECEIVED", 7);
        A0A = c14t8;
        C14T c14t9 = new C14T("READ_TIMEOUT", 8);
        A0I = c14t9;
        C14T c14t10 = new C14T("READ_EOF", 9);
        A0C = c14t10;
        C14T c14t11 = new C14T("READ_SOCKET", 10);
        A0G = c14t11;
        C14T c14t12 = new C14T("READ_SSL", 11);
        A0H = c14t12;
        C14T c14t13 = new C14T("READ_IO", 12);
        A0F = c14t13;
        C14T c14t14 = new C14T("READ_FORMAT", 13);
        A0E = c14t14;
        C14T c14t15 = new C14T("READ_FAILURE_UNCLASSIFIED", 14);
        A0D = c14t15;
        C14T c14t16 = new C14T("WRITE_TIMEOUT", 15);
        A0T = c14t16;
        C14T c14t17 = new C14T("WRITE_EOF", 16);
        A0O = c14t17;
        C14T c14t18 = new C14T("WRITE_SOCKET", 17);
        A0R = c14t18;
        C14T c14t19 = new C14T("WRITE_SSL", 18);
        A0S = c14t19;
        C14T c14t20 = new C14T("WRITE_IO", 19);
        A0Q = c14t20;
        C14T c14t21 = new C14T("WRITE_FAILURE_UNCLASSIFIED", 20);
        A0P = c14t21;
        C14T c14t22 = new C14T("UNKNOWN_RUNTIME", 21);
        A0N = c14t22;
        C14T c14t23 = new C14T("SEND_FAILURE", 22);
        A0J = c14t23;
        C14T c14t24 = new C14T("DISCONNECT_FROM_SERVER", 23);
        A03 = c14t24;
        C14T c14t25 = new C14T("SERIALIZER_FAILURE", 24);
        A0K = c14t25;
        C14T c14t26 = new C14T("PREEMPTIVE_RECONNECT_SUCCESS", 25);
        A0B = c14t26;
        C14T c14t27 = new C14T("ABORTED_PREEMPTIVE_RECONNECT", 26);
        A01 = c14t27;
        C14T c14t28 = new C14T("AUTH_CREDENTIALS_CHANGE", 27);
        A02 = c14t28;
        C14T c14t29 = new C14T("NETWORK_LOST", 28);
        A08 = c14t29;
        C14T[] c14tArr = new C14T[29];
        System.arraycopy(new C14T[]{c14t, c14t2, c14t3, c14t4, c14t5, c14t6, c14t7, c14t8, c14t9, c14t10, c14t11, c14t12, c14t13, c14t14, c14t15, c14t16, c14t17, c14t18, c14t19, c14t20, c14t21, c14t22, c14t23, c14t24, c14t25, c14t26, c14t27}, 0, c14tArr, 0, 27);
        System.arraycopy(new C14T[]{c14t28, c14t29}, 0, c14tArr, 27, 2);
        A00 = c14tArr;
    }

    public static C14T A00(Throwable th) {
        return ((th instanceof TimeoutException) || (th instanceof SocketTimeoutException)) ? A0I : th instanceof EOFException ? A0C : th instanceof SocketException ? A0G : th instanceof SSLException ? A0H : th instanceof IOException ? A0F : th instanceof DataFormatException ? A0E : A0D;
    }

    public static C14T A01(Throwable th) {
        return ((th instanceof TimeoutException) || (th instanceof SocketTimeoutException)) ? A0T : th instanceof EOFException ? A0O : th instanceof SocketException ? A0R : th instanceof SSLException ? A0S : th instanceof IOException ? A0Q : A0P;
    }

    public static C14T valueOf(String str) {
        return (C14T) Enum.valueOf(C14T.class, str);
    }

    public static C14T[] values() {
        return (C14T[]) A00.clone();
    }

    public C14T(String str, int i) {
    }
}
