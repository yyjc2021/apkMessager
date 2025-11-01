package com.facebook.messaging.analytics.perf.efficiency.connectiontimeline;

import com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.rsys.networkinfo.gen.NetworkInfoCallback;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import p000X.C0JW;
import p000X.C1T9;
import p000X.C1Ur;
import p000X.C272118f;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C671932m;
import p000X.InterfaceC17960lN;
import p000X.InterfaceC90164Io;

/* loaded from: classes2.dex */
public final class MessagingConnectionTimelineLogger {
    public InterfaceC17960lN A00;
    public C671932m A01;
    public Queue A02;
    public Queue A03;
    public final long A04;
    public final C273418w A05;
    public final C1T9 A06;
    public final C1T9 A07;
    public final C1T9 A08;
    public final C1T9 A09;
    public final NetworkInfoCallback A0A;
    public final boolean A0B;
    public final boolean A0C;

    public MessagingConnectionTimelineLogger() {
        C273418w c273418wA00 = C273518x.A00(131091);
        this.A05 = c273418wA00;
        this.A0B = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) c273418wA00.A00.get())).Ac4(36310581238891159L);
        this.A04 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).AxI(36592056215667055L);
        this.A0C = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(36313287066524646L);
        C1T9 c1t9 = new C1T9();
        c1t9.A00 = 4;
        c1t9.A04 = null;
        c1t9.A01 = 0L;
        c1t9.A03 = 0L;
        c1t9.A02 = 0L;
        this.A09 = c1t9;
        C1T9 c1t92 = new C1T9();
        c1t92.A00 = 4;
        c1t92.A04 = null;
        c1t92.A01 = 0L;
        c1t92.A03 = 0L;
        c1t92.A02 = 0L;
        this.A06 = c1t92;
        C1T9 c1t93 = new C1T9();
        c1t93.A00 = 4;
        c1t93.A04 = null;
        c1t93.A01 = 0L;
        c1t93.A03 = 0L;
        c1t93.A02 = 0L;
        this.A08 = c1t93;
        C1T9 c1t94 = new C1T9();
        c1t94.A00 = 4;
        c1t94.A04 = null;
        c1t94.A01 = 0L;
        c1t94.A03 = 0L;
        c1t94.A02 = 0L;
        this.A07 = c1t94;
        this.A00 = (InterfaceC17960lN) C272118f.A01(131160);
        this.A02 = new ConcurrentLinkedQueue();
        this.A03 = new ConcurrentLinkedQueue();
        this.A0A = new NetworkInfoCallback() { // from class: X.1TA
            public static String A00(Map.Entry entry) {
                return String.valueOf(entry.getValue());
            }

            @Override // com.facebook.rsys.networkinfo.gen.NetworkInfoCallback
            public void onUpdateRadioSignals(int i, Map map) {
                C24750yX.A0G(map, 1);
                MessagingConnectionTimelineLogger messagingConnectionTimelineLogger = this.A00;
                long jNow = messagingConnectionTimelineLogger.A00.now();
                C671932m c671932m = new C671932m();
                c671932m.A01 = jNow;
                c671932m.A00 = i;
                c671932m.A0B = null;
                c671932m.A0A = null;
                c671932m.A03 = null;
                c671932m.A0E = null;
                c671932m.A0C = null;
                c671932m.A0D = null;
                c671932m.A04 = null;
                c671932m.A02 = null;
                c671932m.A09 = null;
                c671932m.A0F = null;
                c671932m.A0G = null;
                c671932m.A0H = null;
                c671932m.A0I = null;
                c671932m.A05 = null;
                c671932m.A06 = null;
                c671932m.A07 = null;
                c671932m.A08 = null;
                c671932m.A0J = null;
                c671932m.A0K = null;
                c671932m.A0N = null;
                c671932m.A0M = null;
                c671932m.A0Q = null;
                c671932m.A0O = null;
                c671932m.A0R = null;
                c671932m.A0P = null;
                c671932m.A0L = null;
                Iterator itA12 = AnonymousClass001.A12(map);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    Number number = (Number) entryA13.getKey();
                    if (number != null) {
                        int iIntValue = number.intValue();
                        if (iIntValue == 0) {
                            c671932m.A0B = A00(entryA13);
                        } else if (iIntValue == 1) {
                            c671932m.A0A = A00(entryA13);
                        } else if (iIntValue == 2) {
                            c671932m.A03 = A00(entryA13);
                        } else if (iIntValue == 3) {
                            c671932m.A0E = A00(entryA13);
                        } else if (iIntValue == 4) {
                            c671932m.A0C = A00(entryA13);
                        } else if (iIntValue == 5) {
                            c671932m.A0D = A00(entryA13);
                        } else if (iIntValue == 6) {
                            c671932m.A04 = A00(entryA13);
                        } else if (iIntValue == 7) {
                            c671932m.A02 = A00(entryA13);
                        } else if (iIntValue == 8) {
                            c671932m.A09 = A00(entryA13);
                        } else if (iIntValue == 11) {
                            c671932m.A0F = A00(entryA13);
                        } else if (iIntValue == 12) {
                            c671932m.A0G = A00(entryA13);
                        } else if (iIntValue == 13) {
                            c671932m.A0H = A00(entryA13);
                        } else if (iIntValue == 14) {
                            c671932m.A0I = A00(entryA13);
                        } else if (iIntValue == 15) {
                            c671932m.A05 = A00(entryA13);
                        } else if (iIntValue == 16) {
                            c671932m.A06 = A00(entryA13);
                        } else if (iIntValue == 17) {
                            c671932m.A07 = A00(entryA13);
                        } else if (iIntValue == 18) {
                            c671932m.A08 = A00(entryA13);
                        } else if (iIntValue == 19) {
                            c671932m.A0J = A00(entryA13);
                        } else if (iIntValue == 20) {
                            c671932m.A0K = A00(entryA13);
                        } else if (iIntValue == 21) {
                            c671932m.A0N = A00(entryA13);
                        } else if (iIntValue == 22) {
                            c671932m.A0M = A00(entryA13);
                        } else if (iIntValue == 23) {
                            c671932m.A0Q = A00(entryA13);
                        } else if (iIntValue == 24) {
                            c671932m.A0O = A00(entryA13);
                        } else if (iIntValue == 25) {
                            c671932m.A0R = A00(entryA13);
                        } else if (iIntValue == 26) {
                            c671932m.A0P = A00(entryA13);
                        } else if (iIntValue == 27) {
                            c671932m.A0L = A00(entryA13);
                        }
                    }
                    C18960nH.A0E("MessagingConnectionTimelineLogger", "Unknown signal type");
                }
                if (c671932m.equals(messagingConnectionTimelineLogger.A01)) {
                    return;
                }
                Queue queue = messagingConnectionTimelineLogger.A03;
                queue.add(c671932m);
                if (queue.size() > messagingConnectionTimelineLogger.A04) {
                    queue.poll();
                }
                messagingConnectionTimelineLogger.A01 = c671932m;
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v2, types: [X.1Ur] */
    public final synchronized void A00(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final int i, final int i2) {
        C1Ur c1Ur;
        if (this.A0B) {
            final long jNow = this.A00.now();
            C1Ur c1Ur2 = i2 != 1 ? new C0JW(str, str2, str3, str4, str5, str6, str7, str8, i, i2, jNow) { // from class: X.1Ur
                public final int A00;
                public final int A01;
                public final long A02;
                public final String A03;
                public final String A04;
                public final String A05;
                public final String A06;
                public final String A07;
                public final String A08;
                public final String A09;
                public final String A0A;

                {
                    this.A02 = jNow;
                    this.A00 = i;
                    this.A01 = i2;
                    this.A08 = str;
                    this.A07 = str2;
                    this.A09 = str3;
                    this.A0A = str4;
                    this.A05 = str5;
                    this.A06 = str6;
                    this.A03 = str7;
                    this.A04 = str8;
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (C24750yX.areEqual(getClass(), obj != null ? obj.getClass() : null)) {
                        if (obj == null) {
                            C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.messaging.analytics.perf.efficiency.connectiontimeline.MessagingConnectionTimelineLogger.ConnectionEventRecord");
                            throw C0RU.createAndThrow();
                        }
                        C1Ur c1Ur3 = (C1Ur) obj;
                        if (this.A00 == c1Ur3.A00 && this.A01 == c1Ur3.A01 && C24750yX.areEqual(this.A08, c1Ur3.A08) && C24750yX.areEqual(this.A07, c1Ur3.A07) && C24750yX.areEqual(this.A09, c1Ur3.A09) && C24750yX.areEqual(this.A05, c1Ur3.A05) && C24750yX.areEqual(this.A06, c1Ur3.A06) && C24750yX.areEqual(this.A03, c1Ur3.A03) && C24750yX.areEqual(this.A04, c1Ur3.A04)) {
                            return true;
                        }
                    }
                    return false;
                }

                public int hashCode() {
                    int iA06 = ((((((((((((((((this.A00 * 31) + this.A01) * 31) + C18P.A06(this.A08)) * 31) + C18P.A06(this.A07)) * 31) + C18P.A06(this.A09)) * 31) + C18P.A06(this.A0A)) * 31) + C18P.A06(this.A05)) * 31) + C18P.A06(this.A06)) * 31) + C18P.A06(this.A03)) * 31;
                    String str9 = this.A04;
                    return iA06 + (str9 != null ? str9.hashCode() : 0);
                }

                public String toString() {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    sbA0k.append(C8BH.A01(this.A02));
                    sbA0k.append(" ");
                    int i3 = this.A00;
                    sbA0k.append(i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID : "MOBILE" : "DGW" : "CHATD" : "MQTT");
                    sbA0k.append(" ");
                    sbA0k.append(C8BH.A00(this.A01));
                    String str9 = this.A08;
                    if (str9 != null) {
                        sbA0k.append(" source:");
                        sbA0k.append(str9);
                    }
                    String str10 = this.A07;
                    if (str10 != null) {
                        sbA0k.append(" reason:");
                        sbA0k.append(str10);
                    }
                    String str11 = this.A09;
                    if (str11 != null) {
                        sbA0k.append(" winnerIp:");
                        sbA0k.append(str11);
                    }
                    String str12 = this.A0A;
                    if (str12 != null) {
                        sbA0k.append(" winnerPort:");
                        sbA0k.append(str12);
                    }
                    String str13 = this.A05;
                    if (str13 != null) {
                        sbA0k.append(" dns:");
                        sbA0k.append(str13);
                    }
                    String str14 = this.A06;
                    if (str14 != null) {
                        sbA0k.append(" ips:[");
                        sbA0k.append(str14);
                        sbA0k.append("]");
                    }
                    String str15 = this.A03;
                    if (str15 != null) {
                        sbA0k.append(" connect_fail:");
                        sbA0k.append(str15);
                    }
                    String str16 = this.A04;
                    if (str16 != null) {
                        sbA0k.append(" disconnect_reason:");
                        sbA0k.append(str16);
                    }
                    return C24750yX.A03(sbA0k);
                }
            } : null;
            C1T9 c1t9 = i != 1 ? i != 2 ? i != 3 ? this.A08 : this.A07 : this.A06 : this.A09;
            if (c1t9.A00 != i2) {
                c1t9.A00 = i2;
                if (c1Ur2 != null && ((c1Ur = c1t9.A04) == null || !c1Ur2.equals(c1Ur))) {
                    Queue queue = this.A02;
                    queue.add(c1Ur2);
                    if (queue.size() > this.A04) {
                        queue.poll();
                    }
                    c1t9.A04 = c1Ur2;
                }
                if (i2 == 1) {
                    c1t9.A02 = jNow;
                } else if (i2 != 2) {
                    c1t9.A03 = jNow;
                } else {
                    c1t9.A01 = jNow;
                }
            }
        }
    }
}
