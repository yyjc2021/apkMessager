package p000X;

import android.content.Intent;
import java.io.UnsupportedEncodingException;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.06V, reason: invalid class name */
/* loaded from: classes.dex */
public abstract class C06V {
    public static void A01(final C13J c13j) {
        c13j.A0h = new AtomicBoolean(false);
        c13j.A0f = new HashMap();
        c13j.A0k = false;
        c13j.A0u = false;
        c13j.A0I = A00();
        c13j.A0Y = new Object();
        c13j.A0G = new InterfaceC256612c() { // from class: X.12x
            @Override // p000X.InterfaceC256612c
            public void CH3(Intent intent) {
                if (C0C3.A00(intent.getAction(), "com.facebook.orca.ACTION_NETWORK_CONNECTIVITY_CHANGED")) {
                    C13J.A01(intent, c13j);
                }
            }
        };
        c13j.A0j = new AtomicLong();
        c13j.A0c = new Runnable() { // from class: X.12y
            public static final String __redex_internal_original_name = "FbnsConnectionManager$2";

            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
                C13J c13j2 = c13j;
                c13j2.A0J(c13j2.A0E.A0F);
            }
        };
        c13j.A0Z = new Runnable() { // from class: X.12z
            public static final String __redex_internal_original_name = "FbnsConnectionManager$3";

            @Override // java.lang.Runnable
            public void run() throws NoSuchAlgorithmException, UnsupportedEncodingException, C14K {
                c13j.A0J(C0RG.A08);
            }
        };
        c13j.A0a = new Runnable() { // from class: X.136
            public static final String __redex_internal_original_name = "FbnsConnectionManager$7";

            /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() throws UnsupportedEncodingException {
                boolean z;
                C13J c13j2 = c13j;
                if (!c13j2.A0N.D7N()) {
                    InterfaceC09660Lx interfaceC09660Lx = c13j2.A09;
                    if (interfaceC09660Lx != null) {
                        interfaceC09660Lx.Bet("keep_alive", "should_not_be_connected");
                    }
                    c13j2.A0B(C14T.A05);
                    return;
                }
                C14F c14f = c13j2.A12;
                if (c14f != null) {
                    z = c14f.A06();
                }
                InterfaceC09660Lx interfaceC09660Lx2 = c13j2.A09;
                if (z) {
                    if (interfaceC09660Lx2 != null) {
                        interfaceC09660Lx2.Bet("keep_alive", "send ping");
                    }
                    c13j2.A0M(null);
                    return;
                }
                if (interfaceC09660Lx2 != null) {
                    interfaceC09660Lx2.Bet("keep_alive", "not connected");
                }
                C14F c14f2 = c13j2.A12;
                if (c14f2 == null || !c14f2.A07()) {
                    c13j2.A0G();
                    C15N c15n = c13j2.A0W;
                    synchronized (c15n) {
                        Future future = c15n.A0D;
                        if (future == null || future.isDone()) {
                            if (c15n.A08 == null) {
                                C15N.A00(c15n);
                                c15n.A01();
                            } else {
                                c15n.A01();
                            }
                            c13j2.A0E.A0F = C0RG.A1G;
                        }
                    }
                }
            }
        };
        c13j.A0b = new Runnable() { // from class: X.137
            public static final String __redex_internal_original_name = "FbnsConnectionManager$8";

            @Override // java.lang.Runnable
            public void run() {
                C13J c13j2 = c13j;
                boolean z = c13j2.A0r;
                String str = c13j2.A0d;
                if (!z) {
                    C18960nH.A0F(str, "ping unreceived");
                    c13j2.A0A(c13j2.A12, C14T.A0A, C0RG.A01);
                    return;
                }
                C18960nH.A0F(str, "ping unreceived. Try to send a ping from client to server");
                C14F c14f = c13j2.A12;
                if (c14f == null || !c14f.A06()) {
                    return;
                }
                try {
                    c13j2.A0C();
                    C13J.A05(c13j2, c14f);
                } catch (C14W e) {
                    C18960nH.A0I(c13j2.A0d, "Error sending ping to server. Disconnecting", e);
                    c13j2.A0A(c13j2.A12, C14T.A0A, C0RG.A01);
                }
            }
        };
    }

    public static final C06W A00() {
        C06W c06w = C06W.A02;
        if (c06w != null) {
            return c06w;
        }
        C06W c06w2 = new C06W();
        C06W.A02 = c06w2;
        return c06w2;
    }
}
