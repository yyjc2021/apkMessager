package p000X;

import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.facebook.exoplayer.monitor.VpsEventCallback;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import redex.C$StoreFenceHelper;

/* renamed from: X.Qpy */
/* loaded from: classes10.dex */
public final class C54135Qpy implements Handler.Callback {
    public Handler A00;
    public InterfaceC163387kN A01;
    public C51469Otq A02;
    public InterfaceC55560RkT A03;
    public C6NL A04;
    public TreeMap A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;

    public static void A00(C54135Qpy c54135Qpy, String str) {
        if (c54135Qpy.A06) {
            c54135Qpy.A07 = true;
            c54135Qpy.A06 = false;
            C51450OtX c51450OtX = ((RDR) c54135Qpy.A03).A00;
            c51450OtX.A08.removeCallbacks(c51450OtX.A0X);
            C51450OtX.A06(c51450OtX, str);
        }
    }

    public void A01(String str) {
        C51450OtX c51450OtX = ((RDR) this.A03).A00;
        if (c51450OtX.A0H) {
            return;
        }
        C7ZD c7zd = c51450OtX.A0T;
        if (c7zd.A0m) {
            c51450OtX.A0H = true;
            if (c7zd.A0E <= 0 || c51450OtX.A0K) {
                c51450OtX.A08.removeCallbacks(c51450OtX.A0X);
                C51450OtX.A06(c51450OtX, str);
            }
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        C51450OtX c51450OtX;
        InterfaceC56100Rvq interfaceC56100Rvq;
        if (!this.A08) {
            int i = message.what;
            if (i != 1) {
                if (i == 1001) {
                    C52483Po8 c52483Po8 = (C52483Po8) message.obj;
                    InterfaceC55560RkT interfaceC55560RkT = this.A03;
                    final Uri uri = c52483Po8.A00;
                    final String str = c52483Po8.A01;
                    c51450OtX = ((RDR) interfaceC55560RkT).A00;
                    interfaceC56100Rvq = new InterfaceC56100Rvq() { // from class: X.QyU
                        @Override // p000X.InterfaceC56100Rvq
                        public final void accept(Object obj) throws JSONException {
                            QP8 qp8;
                            C52460Pnk[] c52460PnkArr;
                            C116525do c116525do;
                            Uri uri2 = uri;
                            String str2 = str;
                            C6K2 c6k2 = (C6K2) obj;
                            C51450OtX c51450OtX2 = C51450OtX.$redex_init_class;
                            R4E r4e = c6k2.A0B;
                            if (r4e == null || (qp8 = c6k2.A0A) == null || uri2 == null) {
                                return;
                            }
                            String string = uri2.toString();
                            String str3 = c6k2.A04.A0R.A0K;
                            AbstractMap.SimpleEntry[] simpleEntryArr = C116525do.A0A;
                            try {
                                JSONArray jSONArray = new JSONArray(str2);
                                ArrayList arrayListA0u = AnonymousClass001.A0u(jSONArray.length());
                                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                    try {
                                        JSONArray jSONArray2 = jSONArray.getJSONArray(i2);
                                        long j = jSONArray2.getLong(0);
                                        long j2 = 1000 * jSONArray2.getLong(1);
                                        C52460Pnk c52460Pnk = new C52460Pnk();
                                        c52460Pnk.A00 = j2;
                                        c52460Pnk.A01 = j;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        arrayListA0u.add(c52460Pnk);
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                c52460PnkArr = (C52460Pnk[]) arrayListA0u.toArray(new C52460Pnk[arrayListA0u.size()]);
                            } catch (JSONException unused2) {
                                c52460PnkArr = null;
                            }
                            C116525do c116525do2 = null;
                            str = null;
                            String str4 = null;
                            c116525do2 = null;
                            if (c52460PnkArr != null && c52460PnkArr.length != 0) {
                                long j3 = c52460PnkArr[0].A01;
                                synchronized (qp8) {
                                    PriorityQueue priorityQueue = qp8.A00;
                                    Iterator it = priorityQueue.iterator();
                                    while (true) {
                                        if (it.hasNext()) {
                                            QJM qjm = (QJM) it.next();
                                            c116525do = qjm.A01;
                                            if (c116525do.A06[qjm.A00].A01 == j3) {
                                                break;
                                            }
                                        } else {
                                            synchronized (qp8) {
                                                Iterator it2 = priorityQueue.iterator();
                                                while (it2.hasNext()) {
                                                    c116525do = ((QJM) it2.next()).A01;
                                                    if (c116525do.A04 == null || !c116525do.equals(string)) {
                                                    }
                                                }
                                            }
                                            c116525do = null;
                                        }
                                    }
                                }
                                String str5 = (String) C116525do.A07.get(string);
                                if (str5 != null) {
                                    if (c116525do != null) {
                                        str4 = c116525do.A01;
                                    }
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    C116525do c116525do3 = new C116525do();
                                    c116525do3.A04 = string;
                                    c116525do3.A05 = str3;
                                    c116525do3.A06 = c52460PnkArr;
                                    c116525do3.A02 = str5;
                                    c116525do3.A03 = "SUCCESS";
                                    c116525do3.A01 = str4;
                                    c116525do3.A00 = jCurrentTimeMillis;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c116525do2 = c116525do3;
                                } else if (c116525do != null) {
                                    str5 = c116525do.A02;
                                    str4 = c116525do.A01;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    C116525do c116525do32 = new C116525do();
                                    c116525do32.A04 = string;
                                    c116525do32.A05 = str3;
                                    c116525do32.A06 = c52460PnkArr;
                                    c116525do32.A02 = str5;
                                    c116525do32.A03 = "SUCCESS";
                                    c116525do32.A01 = str4;
                                    c116525do32.A00 = jCurrentTimeMillis2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c116525do2 = c116525do32;
                                } else {
                                    str5 = null;
                                    long jCurrentTimeMillis22 = System.currentTimeMillis();
                                    C116525do c116525do322 = new C116525do();
                                    c116525do322.A04 = string;
                                    c116525do322.A05 = str3;
                                    c116525do322.A06 = c52460PnkArr;
                                    c116525do322.A02 = str5;
                                    c116525do322.A03 = "SUCCESS";
                                    c116525do322.A01 = str4;
                                    c116525do322.A00 = jCurrentTimeMillis22;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    c116525do2 = c116525do322;
                                }
                            }
                            if (r4e.A03 != null) {
                                long j4 = c116525do2.A00;
                                int i3 = (int) (j4 - r4e.A02);
                                boolean zBVl = r4e.A04.BVl(Uri.parse(c116525do2.A04), null, c116525do2.A05, 0L, 0L);
                                C52460Pnk[] c52460PnkArr2 = c116525do2.A06;
                                int length = c52460PnkArr2.length;
                                long[] jArr = new long[length];
                                for (int i4 = 0; i4 < length; i4++) {
                                    VpsEventCallback vpsEventCallback = r4e.A05;
                                    long j5 = r4e.A01;
                                    r4e.A01 = 1 + j5;
                                    String str6 = r4e.A03;
                                    int i5 = r4e.A00;
                                    String str7 = c116525do2.A01;
                                    P5F p5f = new P5F(c116525do2, EnumC132206Jy.A0E, C116525do.A08.A03, c116525do2.A02, str6, i4, i5, j5, c116525do2.A00, zBVl);
                                    p5f.latencyMs = i3;
                                    p5f.hitCache = str7;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    vpsEventCallback.ADL(p5f);
                                    QP8 qp82 = r4e.A06;
                                    QJM qjm2 = new QJM();
                                    qjm2.A01 = c116525do2;
                                    qjm2.A00 = i4;
                                    qjm2.A02 = zBVl;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    qp82.A01(qjm2);
                                    jArr[i4] = c52460PnkArr2[i4].A01;
                                }
                                R4E.A00(r4e, jArr, 0, j4);
                            }
                        }
                    };
                } else {
                    if (i != 1004) {
                        return false;
                    }
                    Object[] objArr = (Object[]) message.obj;
                    InterfaceC55560RkT interfaceC55560RkT2 = this.A03;
                    final byte[] bArr = (byte[]) objArr[0];
                    final String str2 = (String) objArr[1];
                    final long jA07 = AnonymousClass001.A07(objArr[2]);
                    c51450OtX = ((RDR) interfaceC55560RkT2).A00;
                    interfaceC56100Rvq = new InterfaceC56100Rvq() { // from class: X.QyV
                        @Override // p000X.InterfaceC56100Rvq
                        public final void accept(Object obj) {
                            byte[] bArr2 = bArr;
                            String str3 = str2;
                            long j = jA07;
                            C51450OtX c51450OtX2 = C51450OtX.$redex_init_class;
                            ((C6K2) obj).A09.BDJ().C93(str3, bArr2, j);
                        }
                    };
                }
                C6N1 c6n1 = c51450OtX.A0B;
                if (c6n1 == null) {
                    c6n1 = new C6N1(null, ((AbstractC51019Oid) c51450OtX).A04.A02, 0, 0L);
                    c51450OtX.A0B = c6n1;
                }
                c6n1.A06(new C54214QyS(interfaceC56100Rvq, 1));
                return true;
            }
            C52484Po9 c52484Po9 = (C52484Po9) message.obj;
            long j = c52484Po9.A00;
            long j2 = c52484Po9.A01;
            TreeMap treeMap = this.A05;
            Long lValueOf = Long.valueOf(j2);
            Number numberA0j = AbstractC50863Ofy.A0j(lValueOf, treeMap);
            if (numberA0j == null || numberA0j.longValue() > j) {
                AbstractC93734aB.A1T(lValueOf, treeMap, j);
            }
        }
        return true;
    }
}
