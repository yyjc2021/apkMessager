package p000X;

import android.util.Log;
import com.facebook.proxygen.TraceFieldType;
import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.QnY */
/* loaded from: classes10.dex */
public final class C54066QnY {
    public int A00;
    public C51316OqH A01;
    public InterfaceC55860RrE A02;
    public C53733QZw A03;
    public InterfaceC55736Rnb A04;
    public C52402Pmi A05;
    public QQI A06;
    public InterfaceC55943Rsu A07;
    public PeU A08;
    public EnumC52180Pel A09;
    public C52652Pr0 A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public StringBuilder A0E;
    public Map A0F;
    public Map A0G;
    public Set A0H;
    public Set A0I;
    public Set A0J;
    public ExecutorService A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;

    private final RC8 A00(Integer num) {
        C24750yX.A0G(num, 2);
        RC9 rc9 = new RC9();
        rc9.A02 = num;
        rc9.A01 = null;
        rc9.A00 = null;
        rc9.A03 = AbstractC50863Ofy.A19(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ExecutorService executorService = this.A0K;
        C24750yX.A0G(executorService, 2);
        RC8 rc8 = new RC8();
        rc8.A00 = rc9;
        rc8.A01 = executorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rc8;
    }

    public static final JSONObject A01(C54066QnY c54066QnY) throws JSONException {
        JSONObject jSONObjectA15;
        JSONObject jSONObject = null;
        if (c54066QnY.A06.A02.A05()) {
            try {
                synchronized (c54066QnY) {
                    jSONObjectA15 = AnonymousClass001.A15();
                    jSONObjectA15.put("mStartInvoked", c54066QnY.A0O);
                    jSONObjectA15.put("mEndInvoked", c54066QnY.A0L);
                    C52402Pmi c52402Pmi = c54066QnY.A05;
                    if (c52402Pmi != null) {
                        jSONObjectA15.put("mStartResponse", c52402Pmi.A00);
                    }
                    Set set = c54066QnY.A0H;
                    JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        jSONArrayA12.put(((C53769Qah) it.next()).A00());
                    }
                    jSONObjectA15.put("mSegments", jSONArrayA12);
                    Set set2 = c54066QnY.A0I;
                    JSONArray jSONArrayA122 = AbstractC44810L6p.A12();
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        jSONArrayA122.put(((C53769Qah) it2.next()).A00());
                    }
                    jSONObjectA15.put("mTransfedSegments", jSONArrayA122);
                    Map map = c54066QnY.A0F;
                    JSONArray jSONArrayA123 = AbstractC44810L6p.A12();
                    Iterator itA12 = AnonymousClass001.A12(map);
                    while (itA12.hasNext()) {
                        Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                        C53769Qah c53769Qah = (C53769Qah) entryA13.getKey();
                        C53928Qj7 c53928Qj7 = (C53928Qj7) entryA13.getValue();
                        JSONObject jSONObjectA152 = AnonymousClass001.A15();
                        jSONObjectA152.put("Segment", c53769Qah.A00());
                        jSONObjectA152.put("UploadResult", c53928Qj7.A02());
                        jSONArrayA123.put(jSONObjectA152);
                    }
                    jSONObjectA15.put("mTransferResults", jSONArrayA123);
                }
                jSONObject = jSONObjectA15;
                jSONObjectA15.put("mState", c54066QnY.A09);
                String str = c54066QnY.A0C;
                if (str != null && str.length() != 0) {
                    jSONObjectA15.put("upload_domain", str);
                    return jSONObject;
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    private final void A02() {
        Map mapA0w;
        Object objBKp;
        InterfaceC55942Rst interfaceC55942RstBAJ;
        InterfaceC55942Rst interfaceC55942RstBAJ2;
        EnumC52180Pel enumC52180Pel = this.A09;
        if (enumC52180Pel == EnumC52180Pel.A03 || enumC52180Pel == EnumC52180Pel.A04 || enumC52180Pel == EnumC52180Pel.A02) {
            return;
        }
        if (enumC52180Pel == EnumC52180Pel.A05 && this.A0O) {
            enumC52180Pel = EnumC52180Pel.A07;
            this.A09 = enumC52180Pel;
        }
        if (enumC52180Pel == EnumC52180Pel.A07) {
            if (this.A05 != null) {
                this.A09 = EnumC52180Pel.A08;
            } else if (!this.A0N) {
                QKM qkm = this.A0A.A03;
                qkm.A02 = qkm.A03.now();
                Q8G.A00(qkm.A03, null, C18M.A00(1553), qkm.A04, -1L);
                InterfaceC55943Rsu interfaceC55943Rsu = this.A07;
                if (interfaceC55943Rsu != null) {
                    RC8 rc8A00 = A00(C0RG.A00);
                    C53733QZw c53733QZw = this.A03;
                    C52401Pmh c52401Pmh = this.A06.A0X;
                    interfaceC55943Rsu.CvY(c53733QZw, c52401Pmh != null ? c52401Pmh.A00 : null, rc8A00);
                } else {
                    C52402Pmi c52402Pmi = new C52402Pmi();
                    c52402Pmi.A00 = "";
                    C24750yX.A0C(Collections.emptyMap());
                    A05(c52402Pmi, this);
                }
                this.A0N = true;
            }
        }
        EnumC52180Pel enumC52180Pel2 = this.A09;
        EnumC52180Pel enumC52180Pel3 = EnumC52180Pel.A08;
        if (enumC52180Pel2 == enumC52180Pel3) {
            TreeSet treeSet = new TreeSet(RX6.A00);
            treeSet.addAll(this.A0H);
            treeSet.removeAll(this.A0I);
            Set set = this.A0J;
            treeSet.removeAll(set);
            int size = this.A00 - this.A0G.size();
            int size2 = treeSet.size();
            if (size > size2) {
                size = size2;
            }
            Iterator it = treeSet.iterator();
            for (int i = 0; i < size; i++) {
                C53769Qah c53769Qah = (C53769Qah) it.next();
                File file = c53769Qah.A05;
                boolean zA0B = C54085QoJ.A0B(file);
                try {
                    try {
                        InterfaceC55943Rsu interfaceC55943Rsu2 = this.A07;
                        Map mapB8y = null;
                        if (interfaceC55943Rsu2 != null && (interfaceC55942RstBAJ2 = interfaceC55943Rsu2.BAJ()) != null) {
                            C52402Pmi c52402Pmi2 = this.A05;
                            if (c52402Pmi2 == null) {
                                throw AnonymousClass001.A0O();
                            }
                            mapB8y = interfaceC55942RstBAJ2.B8y(null, c52402Pmi2, c53769Qah);
                        }
                        InterfaceC55736Rnb interfaceC55736Rnb = this.A04;
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(this.A0B);
                        sbA0k.append("_");
                        PfG pfG = c53769Qah.A04;
                        sbA0k.append(pfG.name());
                        sbA0k.append("_");
                        sbA0k.append(c53769Qah.A00);
                        try {
                            C52402Pmi c52402Pmi3 = this.A05;
                            if (c52402Pmi3 != null) {
                                JSONObject jSONObjectA18 = C18N.A18(c52402Pmi3.A00);
                                String strOptString = jSONObjectA18.optString(TraceFieldType.VideoId, "");
                                C24750yX.A0C(strOptString);
                                String strOptString2 = jSONObjectA18.optString("stream_id", "");
                                C24750yX.A0C(strOptString2);
                                if (strOptString.length() > 0) {
                                    sbA0k.append("_");
                                    sbA0k.append(strOptString);
                                }
                                if (strOptString2.length() > 0) {
                                    sbA0k.append("_");
                                    sbA0k.append(strOptString2);
                                }
                            }
                        } catch (JSONException unused) {
                        }
                        String strA03 = C24750yX.A03(sbA0k);
                        QQI qqi = this.A06;
                        HashMap mapA01 = C54085QoJ.A01(interfaceC55736Rnb, qqi.A0W, strA03);
                        HashMap mapA0w2 = AnonymousClass001.A0w();
                        C51316OqH c51316OqH = this.A01;
                        mapA0w2.putAll(c51316OqH.A0F);
                        mapA0w2.putAll(mapA01);
                        if (mapB8y != null) {
                            mapA0w2.putAll(mapB8y);
                        }
                        QSV qsv = qqi.A02;
                        if (qsv.A0K()) {
                            mapA0w = C18N.A10();
                            Iterator itA10 = AnonymousClass001.A10(mapA0w2);
                            while (itA10.hasNext()) {
                                Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                                String strA0j = AnonymousClass001.A0j(entryA13);
                                String strA0i = AnonymousClass001.A0i(entryA13);
                                int i2 = 0;
                                while (true) {
                                    if (i2 >= strA0j.length()) {
                                        for (int i3 = 0; i3 < strA0i.length(); i3++) {
                                            if (strA0i.charAt(i3) <= '\u007f') {
                                            }
                                        }
                                    } else if (strA0j.charAt(i2) > '\u007f') {
                                        break;
                                    } else {
                                        i2++;
                                    }
                                }
                                AbstractC93754aD.A1Q(entryA13, mapA0w);
                            }
                        } else {
                            mapA0w = AnonymousClass001.A0w();
                        }
                        if (!mapA0w.isEmpty()) {
                            String strA0b = AbstractC12100Xa.A0b(", ", "", "", mapA0w.keySet(), null, -1);
                            if (interfaceC55943Rsu2 == null || (interfaceC55942RstBAJ = interfaceC55943Rsu2.BAJ()) == null || (objBKp = interfaceC55942RstBAJ.BKp()) == null) {
                                objBKp = "";
                            }
                            StringBuilder sbA0k2 = AnonymousClass001.A0k();
                            sbA0k2.append("Invalid headers: ");
                            sbA0k2.append(strA0b);
                            C52312PkR c52312PkR = new C52312PkR(null, null, AnonymousClass001.A0Z(objBKp, ", namespace: ", sbA0k2), Collections.emptyMap(), 0, 0L, false, false);
                            Map mapEmptyMap = Collections.emptyMap();
                            C24750yX.A0C(mapEmptyMap);
                            A07(this, c52312PkR, mapEmptyMap, 400);
                        }
                        C51313OqE c51313OqE = new C51313OqE(c51316OqH);
                        c51313OqE.A0E = mapA0w2;
                        c51313OqE.A0I = AbstractC50864Ofz.A1X(zA0B ? 1 : 0);
                        this.A0C = null;
                        C52402Pmi c52402Pmi4 = this.A05;
                        if (c52402Pmi4 != null) {
                            try {
                                String strOptString3 = C18N.A18(c52402Pmi4.A00).optString("urlgen_upload_domain");
                                C24750yX.A0C(strOptString3);
                                this.A0C = strOptString3;
                                if (strOptString3.length() > 0) {
                                    c51313OqE.A0A = strOptString3;
                                    c51313OqE.A0H = true;
                                }
                            } catch (JSONException unused2) {
                            }
                        }
                        if (interfaceC55943Rsu2 != null) {
                            c51313OqE.A03(interfaceC55943Rsu2.BAJ().BKp());
                        }
                        if (qsv.A0L()) {
                            c51313OqE.A0D = this.A08.ordinal() == 0 ? "Single" : "Segmented";
                        }
                        c51313OqE.A0J = qsv.A0Q();
                        c51313OqE.A0F = qsv.A0R();
                        C51316OqH c51316OqH2 = new C51316OqH(c51313OqE);
                        R4Y r4y = new R4Y(c53769Qah, this);
                        InterfaceC55860RrE interfaceC55860RrE = this.A02;
                        long length = zA0B ? c53769Qah.A01 : file.length();
                        if (length == 0) {
                            Q8F.A00(this.A06.A0O, new Exception("file size is incorrect", new Throwable(C18N.A0x(Locale.ROOT, "Error with the file size. exists=%s; canRead=%s; mSourceFile=%s; fileSize=%s;segmentSize=%s; estimateFileSize=%s; segmentType=%s", Arrays.copyOf(new Object[]{Boolean.valueOf(file.exists()), Boolean.valueOf(file.canRead()), file.getPath(), Long.valueOf(file.length()), Long.valueOf(c53769Qah.A02), Long.valueOf(c53769Qah.A01), pfG}, 7)))), "videolite_video_upload", "Incorrect file size");
                        }
                        C44926LCt c44926LCt = new C44926LCt(file, c53769Qah.A06, length);
                        ExecutorService executorService = this.A0K;
                        C24750yX.A0G(executorService, 2);
                        R4W r4w = new R4W();
                        r4w.A00 = r4y;
                        r4w.A01 = executorService;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A0G.put(c53769Qah, interfaceC55860RrE.DBu(c51316OqH2, c44926LCt, r4w));
                        this.A0J.add(c53769Qah);
                    } catch (C52312PkR e) {
                        A07(this, e, e.responseHeaders, e.statusCode);
                    }
                } catch (AbstractC52289Pjw | JSONException e2) {
                    Map mapEmptyMap2 = Collections.emptyMap();
                    C24750yX.A0C(mapEmptyMap2);
                    A07(this, e2, mapEmptyMap2, 0);
                }
            }
            if (this.A09 == enumC52180Pel3 && set.isEmpty() && this.A0L) {
                this.A09 = EnumC52180Pel.A06;
            }
        }
        if (this.A09 == EnumC52180Pel.A06) {
            C52652Pr0 c52652Pr0 = this.A0A;
            Map map = this.A0F;
            C24750yX.A0G(map, 0);
            C53461QIk c53461QIk = c52652Pr0.A00;
            long jNow = c53461QIk.A01.now() - c53461QIk.A00;
            String strA00 = C18M.A00(1565);
            HashMap mapA0w3 = AnonymousClass001.A0w();
            mapA0w3.putAll(c53461QIk.A02);
            if (jNow >= 0) {
                AbstractC44810L6p.A1N("elapsed_time", mapA0w3, jNow);
            }
            c53461QIk.A01.logEvent(strA00, mapA0w3);
            c52652Pr0.A04.CbN(new LinkedHashMap(map));
            if (this.A0M) {
                return;
            }
            QKM qkm2 = c52652Pr0.A03;
            qkm2.A00 = qkm2.A03.now();
            Q8G.A00(qkm2.A03, null, C18M.A00(1540), qkm2.A04, -1L);
            InterfaceC55943Rsu interfaceC55943Rsu3 = this.A07;
            if (interfaceC55943Rsu3 != null) {
                RC8 rc8A002 = A00(C0RG.A0C);
                C52402Pmi c52402Pmi5 = this.A05;
                if (c52402Pmi5 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC55943Rsu3.Cv0(c52402Pmi5, rc8A002);
            } else {
                C52402Pmi c52402Pmi6 = new C52402Pmi();
                c52402Pmi6.A00 = "";
                C24750yX.A0C(Collections.emptyMap());
                A04(c52402Pmi6, this);
            }
            this.A0M = true;
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r11v0 X.QnY) */
    public static final synchronized void A03(C53928Qj7 c53928Qj7, C53769Qah c53769Qah, C54066QnY c54066QnY) {
        synchronized (c54066QnY) {
            c54066QnY.A0G.remove(c53769Qah);
            c54066QnY.A0J.remove(c53769Qah);
            c54066QnY.A0I.add(c53769Qah);
            c54066QnY.A0F.put(c53769Qah, c53928Qj7);
            C52652Pr0 c52652Pr0 = c54066QnY.A0A;
            JSONObject jSONObjectA01 = A01(c54066QnY);
            C53678QWk c53678QWk = c52652Pr0.A02;
            synchronized (c53678QWk) {
                Long l = (Long) c53678QWk.A01.get(c53769Qah);
                C53678QWk.A00(c53769Qah, c53678QWk, null, C18M.A00(1547), jSONObjectA01, InterfaceC56076RvQ.A00(c53678QWk.A00, l != null ? l.longValue() : 0L));
            }
            c52652Pr0.A01.Ctm();
            c54066QnY.A02();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r17v0 X.QnY) */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A04(C52402Pmi c52402Pmi, C54066QnY c54066QnY) {
        boolean z;
        C54044Qmv c54044Qmv;
        C52891PvD c52891PvDA00;
        synchronized (c54066QnY) {
            c54066QnY.A09 = EnumC52180Pel.A03;
            C52652Pr0 c52652Pr0 = c54066QnY.A0A;
            c52652Pr0.A01.Ctm();
            QKM qkm = c52652Pr0.A03;
            Q8G.A00(qkm.A03, null, C18M.A00(1541), qkm.A04, qkm.A03.now() - qkm.A00);
            C52402Pmi c52402Pmi2 = c54066QnY.A05;
            if (c52402Pmi2 == null) {
                throw AnonymousClass001.A0O();
            }
            Map map = c54066QnY.A0F;
            QQI qqi = c54066QnY.A06;
            C52401Pmh c52401Pmh = qqi.A0X;
            if (c52401Pmh != null && (c54044Qmv = c52401Pmh.A00) != null) {
                z = (C54085QoJ.A04(c54044Qmv) && ((c52891PvDA00 = C54085QoJ.A00(PfR.A05, c54044Qmv)) == null || c52891PvDA00.A02 <= 0 || C54085QoJ.A07(c54044Qmv, qqi))) ? false : true;
            } else if (!qqi.A00()) {
                z = false;
                if (C54085QoJ.A09(qqi)) {
                    z = true;
                }
            }
            C24750yX.A0J(c52402Pmi, map);
            C52653Pr1 c52653Pr1 = new C52653Pr1();
            c52653Pr1.A01 = c52402Pmi2;
            c52653Pr1.A00 = c52402Pmi;
            c52653Pr1.A03 = map;
            c52653Pr1.A02 = null;
            c52653Pr1.A04 = z;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c52652Pr0.A04.CMr(1.0f);
            c52652Pr0.A01.Ccg(c52653Pr1);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r14v0 X.QnY) */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0060 A[Catch: all -> 0x008f, TryCatch #3 {, blocks: (B:41:0x0001, B:42:0x001b, B:45:0x0034, B:48:0x003f, B:59:0x005c, B:61:0x0060, B:62:0x0067, B:58:0x0054), top: B:74:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A05(C52402Pmi c52402Pmi, C54066QnY c54066QnY) {
        String strOptString;
        String strOptString2;
        synchronized (c54066QnY) {
            c54066QnY.A05 = c52402Pmi;
            C52652Pr0 c52652Pr0 = c54066QnY.A0A;
            c52652Pr0.A01.Ctm();
            QKM qkm = c52652Pr0.A03;
            StringBuilder sbA0k = AnonymousClass001.A0k();
            String str = null;
            try {
                sbA0k.append("StartResponse: ");
                String str2 = c52402Pmi.A00;
                sbA0k.append(str2);
                JSONObject jSONObjectA18 = C18N.A18(str2);
                strOptString = jSONObjectA18.optString("stream_id", "");
                if (strOptString.length() == 0) {
                    strOptString = null;
                }
                try {
                    strOptString2 = jSONObjectA18.optString("upload_session_id", "");
                    if (strOptString2.length() == 0) {
                        strOptString2 = null;
                    }
                } catch (JSONException e) {
                    e = e;
                    strOptString2 = null;
                }
                try {
                    String strOptString3 = jSONObjectA18.optString(TraceFieldType.VideoId, "");
                    if (strOptString3.length() == 0) {
                        strOptString3 = null;
                    }
                    str = strOptString3;
                } catch (JSONException e2) {
                    e = e2;
                    sbA0k.append("\n Exception: ");
                    sbA0k.append(e);
                    if (qkm.A05) {
                    }
                    Map map = qkm.A04;
                    map.put("stream_id", strOptString);
                    map.put("upload_session_id", strOptString2);
                    map.put(TraceFieldType.VideoId, str);
                    long j = qkm.A02;
                    InterfaceC56076RvQ interfaceC56076RvQ = qkm.A03;
                    Q8G.A00(interfaceC56076RvQ, null, C18M.A00(1554), map, interfaceC56076RvQ.now() - j);
                    c52652Pr0.A04.CW4(c52402Pmi);
                    c54066QnY.A02();
                }
            } catch (JSONException e3) {
                e = e3;
                strOptString = null;
                strOptString2 = null;
            }
            if (qkm.A05) {
                AbstractC93734aB.A1S(sbA0k, "debug", qkm.A04);
            }
            Map map2 = qkm.A04;
            map2.put("stream_id", strOptString);
            map2.put("upload_session_id", strOptString2);
            map2.put(TraceFieldType.VideoId, str);
            long j2 = qkm.A02;
            InterfaceC56076RvQ interfaceC56076RvQ2 = qkm.A03;
            Q8G.A00(interfaceC56076RvQ2, null, C18M.A00(1554), map2, interfaceC56076RvQ2.now() - j2);
            c52652Pr0.A04.CW4(c52402Pmi);
            c54066QnY.A02();
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r12v0 X.QnY) */
    public static final synchronized void A06(C53769Qah c53769Qah, C54066QnY c54066QnY, Exception exc, Map map, int i) {
        synchronized (c54066QnY) {
            C53678QWk c53678QWk = c54066QnY.A0A.A02;
            synchronized (c53678QWk) {
                Long l = (Long) c53678QWk.A01.get(c53769Qah);
                long jLongValue = l != null ? l.longValue() : 0L;
                JSONObject jSONObjectA15 = null;
                if (exc instanceof C52312PkR) {
                    try {
                        jSONObjectA15 = AnonymousClass001.A15();
                        jSONObjectA15.put("transfered_bytes", String.valueOf(((C52312PkR) exc).bytesTransferred));
                    } catch (JSONException unused) {
                    }
                }
                C53678QWk.A00(c53769Qah, c53678QWk, exc, C18M.A00(1545), jSONObjectA15, InterfaceC56076RvQ.A00(c53678QWk.A00, jLongValue));
            }
            c54066QnY.A0G.remove(c53769Qah);
            c54066QnY.A0J.remove(c53769Qah);
            A07(c54066QnY, exc, map, i);
        }
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r9v0 X.QnY) */
    public static final synchronized void A07(C54066QnY c54066QnY, Exception exc, Map map, int i) {
        synchronized (c54066QnY) {
            c54066QnY.A09 = EnumC52180Pel.A04;
            C52652Pr0 c52652Pr0 = c54066QnY.A0A;
            C24750yX.A0G(map, 2);
            C53461QIk c53461QIk = c52652Pr0.A00;
            long jNow = c53461QIk.A01.now() - c53461QIk.A00;
            String strA00 = C18M.A00(1563);
            HashMap mapA0w = AnonymousClass001.A0w();
            mapA0w.putAll(c53461QIk.A02);
            AbstractC93744aC.A1M(exc, "error", mapA0w);
            String stackTraceString = Log.getStackTraceString(exc);
            C24750yX.A0F(stackTraceString);
            mapA0w.put(TraceFieldType.Error, stackTraceString);
            if (jNow >= 0) {
                AbstractC44810L6p.A1N("elapsed_time", mapA0w, jNow);
            }
            c53461QIk.A01.logEvent(strA00, mapA0w);
            c52652Pr0.A01.CbG(exc);
            c52652Pr0.A04.CbF(exc, new LinkedHashMap(map), i);
        }
    }

    public final synchronized void A08() {
        EnumC52180Pel enumC52180Pel = this.A09;
        EnumC52180Pel enumC52180Pel2 = EnumC52180Pel.A02;
        if (enumC52180Pel != enumC52180Pel2) {
            InterfaceC55943Rsu interfaceC55943Rsu = this.A07;
            if (interfaceC55943Rsu != null && this.A05 != null) {
                RC8 rc8A00 = A00(C0RG.A0N);
                C52402Pmi c52402Pmi = this.A05;
                if (c52402Pmi == null) {
                    throw AnonymousClass001.A0O();
                }
                interfaceC55943Rsu.Cut(c52402Pmi, rc8A00);
            }
            Iterator itA0u = C18O.A0u(this.A0G);
            while (itA0u.hasNext()) {
                this.A02.AE0((InterfaceC50405ORe) itA0u.next());
            }
            this.A09 = enumC52180Pel2;
        }
    }

    public final synchronized void A09() {
        if (!this.A0O) {
            throw AnonymousClass001.A0P("UploadJob.start() not called.");
        }
        if (this.A0H.isEmpty()) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("UploadJob.addSegments() not called, debugInfo: ");
            sbA0k.append((Object) this.A0E);
            throw AbstractC50864Ofz.A0q(sbA0k);
        }
        this.A0L = true;
        A02();
    }

    public final synchronized void A0A() {
        this.A0O = true;
        C52652Pr0 c52652Pr0 = this.A0A;
        C53461QIk c53461QIk = c52652Pr0.A00;
        c53461QIk.A00 = c53461QIk.A01.now();
        String strA00 = C18M.A00(1564);
        HashMap mapA0w = AnonymousClass001.A0w();
        mapA0w.putAll(c53461QIk.A02);
        c53461QIk.A01.logEvent(strA00, mapA0w);
        c52652Pr0.A04.CbK();
        A02();
    }

    public final synchronized void A0B(C53769Qah c53769Qah) {
        if (!this.A0O) {
            throw AnonymousClass001.A0P("UploadJob.start() not called.");
        }
        this.A0H.add(c53769Qah);
        A02();
    }
}
