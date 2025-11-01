package p000X;

import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;

/* renamed from: X.2pI */
/* loaded from: classes2.dex */
public final class C60802pI {
    public File A00;
    public boolean A01;
    public final Map A02;
    public final Executor A03;
    public final AnonymousClass027 A04;
    public final Queue A05;

    public C60802pI(AnonymousClass027 anonymousClass027, Executor executor) {
        C24750yX.A0G(executor, 1);
        C24750yX.A0G(anonymousClass027, 2);
        this.A03 = executor;
        this.A04 = anonymousClass027;
        this.A02 = new HashMap();
        this.A05 = new ConcurrentLinkedQueue();
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r2v0 X.2pI) */
    public static final synchronized File A00(C60802pI c60802pI) {
        File fileA0F;
        synchronized (c60802pI) {
            fileA0F = c60802pI.A00;
            if (fileA0F == null) {
                fileA0F = AnonymousClass001.A0F(c60802pI.A04.A01, "usage_log");
                c60802pI.A00 = fileA0F;
            }
        }
        return fileA0F;
    }

    public static final void A01(C60802pI c60802pI) {
        AnonymousClass510 anonymousClass510;
        while (true) {
            Queue queue = c60802pI.A05;
            if (queue.isEmpty() || (anonymousClass510 = (AnonymousClass510) queue.poll()) == null) {
                return;
            } else {
                c60802pI.A03(anonymousClass510.A00, anonymousClass510.A01, anonymousClass510.A02, true);
            }
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.2pI) */
    /* JADX WARN: Removed duplicated region for block: B:108:0x00a6 A[Catch: all -> 0x00c1, TryCatch #0 {all -> 0x00c1, blocks: (B:80:0x0022, B:83:0x0029, B:85:0x003d, B:87:0x0050, B:88:0x0058, B:90:0x005e, B:92:0x0064, B:93:0x0068, B:98:0x0074, B:100:0x0087, B:101:0x008f, B:103:0x0095, B:105:0x009b, B:106:0x009f, B:108:0x00a6, B:109:0x00ad, B:112:0x00b2, B:96:0x0070, B:113:0x00b5, B:114:0x00bb), top: B:128:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A02(C60802pI c60802pI) {
        List listA0t;
        int length;
        List listA0t2;
        String[] strArrA1b;
        synchronized (c60802pI) {
            if (A00(c60802pI).exists() && !c60802pI.A01) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(A00(c60802pI))));
                    try {
                        for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                            String[] strArrA1b2 = C18N.A1b(new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(line, 2), 0);
                            if (strArrA1b2.length == 2) {
                                String str = strArrA1b2[0];
                                List listA04 = new C03L(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1).A04(strArrA1b2[1], 0);
                                if (listA04.isEmpty()) {
                                    listA0t = C17700kr.A00;
                                    String[] strArrA1b3 = C18N.A1b(listA0t, 0);
                                    length = strArrA1b3.length;
                                    if (length <= 0) {
                                    }
                                } else {
                                    ListIterator listIterator = listA04.listIterator(listA04.size());
                                    while (listIterator.hasPrevious()) {
                                        if (C18P.A09(listIterator) != 0) {
                                            listA0t = C18P.A0t(listA04, listIterator);
                                            break;
                                        }
                                    }
                                    listA0t = C17700kr.A00;
                                    String[] strArrA1b32 = C18N.A1b(listA0t, 0);
                                    length = strArrA1b32.length;
                                    if (length <= 0) {
                                        int i = 0;
                                        do {
                                            List listA042 = new C03L(":").A04(strArrA1b32[i], 0);
                                            if (listA042.isEmpty()) {
                                                listA0t2 = C17700kr.A00;
                                                strArrA1b = C18N.A1b(listA0t2, 0);
                                                if (strArrA1b.length == 2) {
                                                }
                                                i++;
                                            } else {
                                                ListIterator listIterator2 = listA042.listIterator(listA042.size());
                                                while (listIterator2.hasPrevious()) {
                                                    if (C18P.A09(listIterator2) != 0) {
                                                        listA0t2 = C18P.A0t(listA042, listIterator2);
                                                        break;
                                                    }
                                                }
                                                listA0t2 = C17700kr.A00;
                                                strArrA1b = C18N.A1b(listA0t2, 0);
                                                if (strArrA1b.length == 2) {
                                                    c60802pI.A03(str, strArrA1b[0], strArrA1b[1], false);
                                                }
                                                i++;
                                            }
                                        } while (i < length);
                                    }
                                }
                            }
                        }
                        c60802pI.A01 = true;
                        bufferedReader.close();
                    } finally {
                    }
                } catch (IOException e) {
                    C18960nH.A0Q("LoggingMetadataStore", e, "Unable to read usage log");
                }
            }
        }
    }

    private final synchronized void A03(String str, String str2, String str3, boolean z) {
        Map map = this.A02;
        if (!map.containsKey(str)) {
            map.put(str, AnonymousClass001.A0w());
        }
        Map map2 = (Map) map.get(str);
        if (map2 != null && (z || !map2.containsKey(str2))) {
            map2.put(str2, str3);
        }
    }

    public final String A04(String str, String str2) {
        A02(this);
        A01(this);
        Map map = this.A02;
        if (!map.containsKey(str)) {
            return null;
        }
        Map map2 = (Map) map.get(str);
        if (map2 == null) {
            C24750yX.A08();
            throw C0RU.createAndThrow();
        }
        if (map2.containsKey(str2)) {
            return (String) map2.get(str2);
        }
        return null;
    }

    public final void A05(String str, String str2, String str3) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str3, 2);
        AnonymousClass510 anonymousClass510 = new AnonymousClass510(str, str2, str3);
        Queue queue = this.A05;
        if (queue.offer(anonymousClass510)) {
            return;
        }
        C18960nH.A0F("LoggingMetadataStore", "unable to add item to the queue, flushing");
        A01(this);
        queue.offer(anonymousClass510);
    }
}
