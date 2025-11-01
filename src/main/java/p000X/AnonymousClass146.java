package p000X;

import android.net.NetworkInfo;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONException;

/* renamed from: X.146 */
/* loaded from: classes.dex */
public final class AnonymousClass146 {
    public final /* synthetic */ C14F A00;

    public AnonymousClass146(C14F c14f) {
        this.A00 = c14f;
    }

    public void A00() {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        synchronized (c14f) {
            c14f.notifyAll();
        }
    }

    public void A01(final C260913t c260913t) {
        String str;
        boolean z = c260913t.A05;
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        boolean z2 = c14f.A0T;
        if (z) {
            if (!z2 && (str = c14f.A0I.A0F) != null) {
                c14f.A0D.Cxc(str);
            }
            c14f.A0V = SystemClock.elapsedRealtime();
        } else if (z2) {
            C11L c11l = c260913t.A04;
            if (c11l.A04() && (c11l.A03() == C14S.FAILED_CONNECTION_UNKNOWN_CONNECT_HASH || c11l.A03() == C14S.FAILED_CONNECTION_REFUSED)) {
                c14f.A0D.AFR();
            }
        }
        String str2 = c14f.A0G.Agh().equals("WhistleClientCore") ? "WhistleClientcore" : "DefaultClientCore";
        C255211o c255211o = c14f.A09;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - c14f.A0U;
        C11L c11l2 = c260913t.A04;
        String string = c11l2.A04() ? c11l2.A03().toString() : null;
        C11L c11l3 = c260913t.A01;
        C11L c11l4 = c260913t.A00;
        long j = c14f.A0a;
        long jA00 = C256712d.A00(c14f.A0C);
        NetworkInfo networkInfo = c14f.A0b;
        C10l c10l = c14f.A05;
        boolean zA00 = c10l == null ? false : C10l.A00(c10l);
        String strValueOf = String.valueOf(z);
        String strValueOf2 = String.valueOf(jElapsedRealtime);
        HashMap mapA01 = C10W.A01("connect_result", strValueOf, "connect_duration_ms", strValueOf2);
        if (string != null) {
            mapA01.put("failure_reason", string);
        }
        boolean zA04 = c11l3.A04();
        if (zA04) {
            mapA01.put("exception", c11l3.A03().getClass().getCanonicalName());
            mapA01.put("error_message", ((Throwable) c11l3.A03()).getMessage());
        }
        if (c11l4.A04()) {
            mapA01.put("conack_rc", c11l4.A03().toString());
        }
        mapA01.put("mqtt_connect_type", str2);
        mapA01.put("fs", String.valueOf(zA00));
        mapA01.put("mqtt_session_id", Long.toString(j));
        C255211o.A05(mapA01, jA00);
        C255211o.A02(networkInfo, c255211o, mapA01);
        c255211o.A0H("mqtt_connect_attempt", mapA01);
        InterfaceC09660Lx interfaceC09660Lx = c255211o.A06;
        if (interfaceC09660Lx != null) {
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.put("connect_result", strValueOf);
            mapA0w.put("connect_duration_ms", strValueOf2);
            if (string != null) {
                mapA0w.put("failure_reason", string);
            }
            if (zA04) {
                mapA0w.put("exception", c11l3.A03().getClass().getCanonicalName());
            }
            interfaceC09660Lx.Beu("mqtt_connect_attempt", mapA0w);
        }
        final C13H c13h = c14f.A0c;
        if (c13h != null) {
            Handler handler = c13h.A02.A06;
            if (!z) {
                handler.post(new Runnable() { // from class: X.13C
                    public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$3";

                    @Override // java.lang.Runnable
                    public void run() {
                        C14S c14s = (C14S) c260913t.A04.A03();
                        C13H c13h2 = c13h;
                        C13J c13j = c13h2.A02;
                        C06W c06w = c13j.A0I;
                        String string2 = c14s.toString();
                        C24750yX.A0G(string2, 0);
                        List list = c06w.A01;
                        synchronized (list) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC09490Kz) it.next()).CG9(string2);
                            }
                        }
                        if (c14s.equals(C14S.FAILED_CONNECTION_REFUSED_SERVER_SHEDDING_LOAD) || c14s.equals(C14S.FAILED_CONNECTION_REFUSED_NOT_AUTHORIZED)) {
                            C15N c15n = c13j.A0W;
                            synchronized (c15n) {
                                c15n.A0F = true;
                            }
                        }
                        C14F c14f2 = c13j.A12;
                        C14F c14f3 = c13h2.A00;
                        if (c14f2 == c14f3) {
                            Integer num = C0RG.A00;
                            if (c14s.equals(C14S.FAILED_CONNECTION_REFUSED_BAD_USER_NAME_OR_PASSWORD)) {
                                c13j.A0J.clear();
                            } else if (c14s.equals(C14S.FAILED_CONNECTION_REFUSED_REVOKED_PUBLIC_KEY)) {
                                c13j.A0S.Ch5();
                                throw null;
                            }
                            C13J.A02(C11L.A01(c14s), c13j, num);
                        } else if (c13j.A13 == c14f3) {
                            C13J.A03(c13j);
                        }
                        ((AnonymousClass121) c13j.A0E.A05(AnonymousClass122.class)).A03(EnumC256311z.A05, c14s.name());
                    }
                });
                return;
            }
            handler.post(new C13B(c13h, c260913t));
        } else if (!z) {
            return;
        }
        c14f.A0H.Bjm(0);
    }

    public void A02(C0C8 c0c8) {
        int i;
        if (c0c8 != C0C8.CONNECTED) {
            i = c0c8 == C0C8.DISCONNECTED ? 10000001 : 10000002;
            C14F c14f = this.A00;
            EnumSet enumSet = C14F.A0h;
            c14f.A0d = c0c8;
        }
        C14F c14f2 = this.A00;
        EnumSet enumSet2 = C14F.A0h;
        C15J c15j = c14f2.A0K;
        if (c15j != null) {
            c15j.ACI(i);
        }
        C14F c14f3 = this.A00;
        EnumSet enumSet3 = C14F.A0h;
        c14f3.A0d = c0c8;
    }

    public void A03(C14P c14p, C14T c14t, Throwable th) {
        C14F c14f = this.A00;
        if (c14f.A0d != C0C8.DISCONNECTED) {
            C14F.A03(c14f, c14p, c14t, th);
        }
    }

    public void A04(final C261814c c261814c) {
        ExecutorService executorService;
        Runnable runnable;
        C14H c14h;
        int i;
        C15J c15j;
        Long lValueOf;
        final C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        C254511h c254511h = C254511h.A00;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        final C13H c13h = c14f.A0c;
        EnumC262814n enumC262814n = c261814c.A00.A02;
        switch (enumC262814n.ordinal()) {
            case 2:
                C263614v c263614v = (C263614v) c261814c;
                String strANE = c14f.A0G.ANE(c263614v);
                final int i2 = ((C263714w) c263614v.A02).A00;
                int i3 = c263614v.A00.A00;
                C11G c11g = c14f.A01;
                byte[] bArr = (byte[]) c263614v.A01;
                final Object objBge = c11g.Bge(strANE, bArr);
                C10l c10l = c14f.A04;
                if (c10l == null || !C14F.A0i.contains(strANE)) {
                    lValueOf = null;
                } else {
                    C5v7 c5v7 = (C5v7) c10l.get();
                    long jNextInt = new Random().nextInt();
                    lValueOf = Long.valueOf(jNextInt);
                    c5v7.A03(jNextInt, "trigger_source_mqtt");
                    c5v7.A04(jNextInt, "message_received");
                    c5v7.A05(jNextInt, "delivery_channel", "MQTT");
                    c5v7.A05(jNextInt, "mqtt_topic", strANE);
                }
                if (c13h != null) {
                    if ("/send_message_response".equals(strANE) || "/t_sm_rp".equals(strANE)) {
                        AnonymousClass121.A00(AnonymousClass129.MessageSendSuccess, (AnonymousClass121) c13h.A02.A0E.A05(C12A.class));
                    }
                    if ("/push_notification".equals(strANE) || "/t_push".equals(strANE)) {
                        AnonymousClass121.A00(AnonymousClass129.FbnsNotificationReceived, (AnonymousClass121) c13h.A02.A0E.A05(C12A.class));
                    }
                    if ("/fbns_msg".equals(strANE)) {
                        AnonymousClass121.A00(AnonymousClass129.FbnsLiteNotificationReceived, (AnonymousClass121) c13h.A02.A0E.A05(C12A.class));
                    }
                    C13J c13j = c13h.A02;
                    AnonymousClass121.A00(AnonymousClass129.PublishReceived, (AnonymousClass121) c13j.A0E.A05(C12A.class));
                    if (c13j.A09 != null && InterfaceC09660Lx.A00.contains(strANE)) {
                        InterfaceC09660Lx interfaceC09660Lx = c13j.A09;
                        StringBuilder sbA0o = AnonymousClass001.A0o("PUBLISH(topic=");
                        sbA0o.append(strANE);
                        sbA0o.append(", msgId=");
                        sbA0o.append(i2);
                        sbA0o.append(", time=");
                        sbA0o.append(jElapsedRealtime);
                        interfaceC09660Lx.Bet("received", AnonymousClass001.A0e(")", sbA0o));
                    }
                    c13j.A0N.CNF(c254511h, lValueOf, strANE, bArr, i2, jElapsedRealtime);
                    if (strANE.startsWith("/graphql")) {
                        c14f.A0H.BjW(strANE);
                    }
                }
                if (i3 == C0C1.A00(C0RG.A01)) {
                    executorService = c14f.A0O;
                    runnable = new Runnable() { // from class: X.142
                        public static final String __redex_internal_original_name = "MqttClient$10";

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                C14F c14f2 = c14f;
                                EnumSet enumSet2 = C14F.A0h;
                                c14f2.A0G.CvR(i2, objBge);
                            } catch (Throwable th) {
                                C14F c14f3 = c14f;
                                EnumSet enumSet3 = C14F.A0h;
                                c14f3.A0F.A07("Mqtt Uncaught Exception", "sendPubAck", th);
                                C14F.A03(c14f3, C14P.PUBACK, C14T.A01(th), th);
                            }
                        }
                    };
                    executorService.execute(runnable);
                    break;
                }
                break;
            case 3:
                i = ((C262714m) c261814c.A02).A00;
                String str = (String) c14f.A0g.remove(Integer.valueOf(i));
                if (!TextUtils.isEmpty(str) && (c15j = c14f.A0K) != null) {
                    c15j.A5Z(str, null, 31, 0);
                }
                c14h = c14f.A0H;
                c14h.Bjm(i);
                c14h.Bjn(i);
                break;
            case 8:
                c14f.A0H.Bjm(((C262714m) c261814c.A02).A00);
                break;
            case 10:
                c14h = c14f.A0H;
                i = ((C262714m) c261814c.A02).A00;
                c14h.Bjn(i);
                break;
            case 11:
                executorService = c14f.A0O;
                runnable = new Runnable() { // from class: X.143
                    public static final String __redex_internal_original_name = "MqttClient$11";

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            C14F c14f2 = c14f;
                            EnumSet enumSet2 = C14F.A0h;
                            C07840Cn c07840Cn = c14f2.A02;
                            c14f2.A0C.A04();
                            if (!c07840Cn.A00) {
                                c14f2.A0G.CvP();
                            }
                        } catch (Throwable th) {
                            C14F.A03(c14f, C14P.PINGRESP, C14T.A01(th), th);
                        }
                    }
                };
                executorService.execute(runnable);
                break;
        }
        if (c13h != null) {
            c13h.A02.A06.post(new Runnable() { // from class: X.13F
                public static final String __redex_internal_original_name = "FbnsConnectionManager$CallbackHandler$6";

                @Override // java.lang.Runnable
                public void run() {
                    int i4;
                    C14F c14f2;
                    String string;
                    C13R c13r;
                    C13H c13h2 = c13h;
                    C13J c13j2 = c13h2.A02;
                    if (c13j2.A12 == c13h2.A00) {
                        C11L c11lA01 = C072009u.A00;
                        C261814c c261814c2 = c261814c;
                        C262614k c262614k = c261814c2.A00;
                        switch (c262614k.A02.ordinal()) {
                            case 2:
                                if (c262614k.A00 == C0C1.A00(C0RG.A01)) {
                                    c13j2.A0C();
                                    break;
                                }
                                break;
                            case 3:
                            case 8:
                            case 10:
                                i4 = ((C262714m) c261814c2.A02).A00;
                                c11lA01 = C11L.A01(Integer.valueOf(i4));
                                break;
                            case 11:
                                c13j2.A0C();
                                if (c13j2.A08.A00 && (c14f2 = c13j2.A12) != null && c14f2.A06()) {
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime() - c14f2.A0a;
                                    C255811u c255811u = c13j2.A0E;
                                    try {
                                        string = AbstractC255611s.A00(null, null, null, C255811u.A00(c255811u), (AnonymousClass128) c255811u.A05(AnonymousClass128.class), C255811u.A01(c255811u, jElapsedRealtime2), null, null, false, true).toString();
                                    } catch (JSONException e) {
                                        AbstractC19000nL.A04("MqttHealthStats", "Failed to export MQTT health stats to JSON", e);
                                        string = "";
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        try {
                                            c13j2.A0L(C0RG.A00, "/mqtt_health_stats", string);
                                            break;
                                        } catch (C14W unused) {
                                            break;
                                        }
                                    }
                                }
                                break;
                            case 12:
                                i4 = -1;
                                c11lA01 = C11L.A01(Integer.valueOf(i4));
                                break;
                        }
                        if (c11lA01.A04()) {
                            c11lA01.A03();
                            C13V c13v = c13j2.A0P;
                            Number number = (Number) c11lA01.A03();
                            int iIntValue = number.intValue();
                            Map map = c13v.A05;
                            synchronized (map) {
                                c13r = (C13R) map.remove(number);
                            }
                            if (c13r != null) {
                                c13r.A00();
                                SystemClock.elapsedRealtime();
                                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - c13r.A02;
                                if (c13r.A04.equals(EnumC262814n.PUBACK)) {
                                    ((AnonymousClass128) c13v.A02.A05(AnonymousClass128.class)).A04(AnonymousClass127.PublishAcknowledgementMs, jElapsedRealtime3);
                                }
                                int i5 = c13r.A01;
                                boolean z = c13r instanceof C259213c;
                                if (z) {
                                    i5 = ((C259213c) c13r).A00;
                                }
                                c13v.A01.A0A(c13r.A05, C0C1.A00(C0RG.A01), iIntValue, i5, z ? ((C259213c) c13r).A01 : 0, jElapsedRealtime3, c13r.A03.A0a);
                            }
                            if (AnonymousClass001.A01(c11lA01.A03()) == c13j2.A00 && c13j2.A13 != null) {
                                final C14F c14f3 = c13j2.A13;
                                c14f3.A0O.execute(new Runnable() { // from class: X.148
                                    public static final String __redex_internal_original_name = "MqttClient$4";

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        C14F c14f4 = c14f3;
                                        EnumSet enumSet2 = C14F.A0h;
                                        c14f4.A0G.DDE();
                                    }
                                });
                            }
                        }
                        c13j2.A0N.CFC();
                    }
                }
            });
        }
        c14f.A0X = SystemClock.elapsedRealtime();
        C11L c11lA01 = c261814c instanceof C263614v ? C11L.A01(((C263714w) c261814c.A02).A01) : C072009u.A00;
        c14f.A0A.A02(String.format("I %s%s", enumC262814n.name(), c11lA01.A04() ? AbstractC10760Rg.A0Z(" ", (String) c11lA01.A03()) : ""));
        c14f.A0W = c14f.A0X;
    }

    public void A05(String str) throws NumberFormatException {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        AtomicReference atomicReference = c14f.A0Q;
        if (atomicReference != null) {
            Integer numValueOf = null;
            if (!TextUtils.isEmpty(str)) {
                try {
                    int i = Integer.parseInt(str);
                    byte[] bytes = ((String) ((Pair) c14f.A0I.A0B).first).getBytes();
                    int i2 = 0;
                    for (int i3 = 0; i3 < bytes.length && i3 < 10; i3++) {
                        i2 = (i2 << 1) + bytes[i3];
                    }
                    numValueOf = Integer.valueOf(((i * i2) + i2) ^ ((int) c14f.A0a));
                } catch (NumberFormatException unused) {
                }
            }
            atomicReference.set(numValueOf);
        }
    }

    public void A06(String str, String str2) {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        c14f.A0Y = SystemClock.elapsedRealtime();
        c14f.A0A.A02(String.format("O %s%s", str, str2));
        c14f.A0W = c14f.A0Y;
        c14f.A0B.A06(str, str2, c14f.A0f, false);
        c14f.A08.A00();
    }

    public void A07(String str, String str2, Throwable th) {
        C14F c14f = this.A00;
        EnumSet enumSet = C14F.A0h;
        C13H c13h = c14f.A0c;
        if (c13h != null) {
            c13h.A02.A06.post(new C13G(c13h, str, str2, th));
        }
    }
}
