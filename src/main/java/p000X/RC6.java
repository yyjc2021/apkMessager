package p000X;

import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RC6 implements InterfaceC55959RtF {
    public int A00;
    public long A01;
    public long A02;
    public InterfaceC56076RvQ A03;
    public C53540QNf A04;
    public C53606QRl A05;
    public C52702Pru A06;
    public C53733QZw A07;
    public C53734QZx A08;
    public QNK A09;
    public C54044Qmv A0A;
    public EnumC52195Pfc A0B;
    public QXA A0C;
    public QQI A0D;
    public PeU A0E;
    public C54066QnY A0F;
    public InterfaceC56004Ru8 A0G;
    public InterfaceC55944Rsv A0H;
    public File A0I;
    public Exception A0J;
    public Integer A0K;
    public Integer A0L;
    public String A0M;
    public HashMap A0N;
    public HashMap A0O;
    public List A0P;
    public List A0Q;
    public List A0R;
    public Map A0S;
    public TreeSet A0T;
    public ExecutorService A0U;
    public boolean A0V;
    public boolean A0W;
    public QO0 A0X;

    public static final JSONArray A00(List list) throws JSONException {
        JSONObject jSONObjectA00;
        JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
        for (Object obj : list) {
            if (obj instanceof C52882Pv4) {
                jSONObjectA00 = ((C52882Pv4) obj).A00();
            } else if (obj instanceof C53774Qan) {
                jSONObjectA00 = ((C53774Qan) obj).A00();
            }
            jSONArrayA12.put(jSONObjectA00);
        }
        return jSONArrayA12;
    }

    public static final JSONObject A01(RC6 rc6) {
        JSONObject jSONObject = null;
        if (rc6.A0D.A02.A05()) {
            try {
                JSONObject jSONObjectA15 = AnonymousClass001.A15();
                Iterator itA10 = AnonymousClass001.A10(rc6.A0O);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    jSONObjectA15.put(String.valueOf(((PfG) entryA13.getKey()).value), ((C52882Pv4) entryA13.getValue()).A00());
                }
                JSONObject jSONObjectA152 = AnonymousClass001.A15();
                jSONObjectA152.put("mPrevUploadedSegmentByType", jSONObjectA15);
                jSONObjectA152.put("mTranscodeResults", A00(rc6.A0Q));
                jSONObjectA152.put("mSucceededTranscoderSegments", A00(rc6.A0P));
                jSONObject = jSONObjectA152;
                C52882Pv4[] c52882Pv4Arr = (C52882Pv4[]) rc6.A0T.toArray(new C52882Pv4[0]);
                jSONObjectA152.put("mPendingSegmentsToUpload", A00(AbstractC50864Ofz.A1H(c52882Pv4Arr, c52882Pv4Arr.length)));
                jSONObjectA152.put("mTranscodeSuccessCount", rc6.A00);
                jSONObjectA152.put("mTranscodeTokens", rc6.A0R.size());
                jSONObjectA152.put("mState", AbstractC53232Q8f.A00(rc6.A0L));
                jSONObjectA152.put("mTransferException", rc6.A0J != null);
                jSONObjectA152.put("mFileToSegmentMap", rc6.A0N);
            } catch (JSONException unused) {
            }
        }
        return jSONObject;
    }

    public static final void A02(C53920Qiv c53920Qiv, C53774Qan c53774Qan, RC6 rc6, C52882Pv4 c52882Pv4) {
        if (rc6.A0D.A02.A05()) {
            String strName = c52882Pv4.A04.name();
            int i = c52882Pv4.A00;
            JSONObject jSONObjectA01 = A01(rc6);
            synchronized (c53920Qiv) {
                C24750yX.A0G(strName, 0);
                C53920Qiv.A00(c53920Qiv, c53774Qan, "media_upload_debug_info", strName, jSONObjectA01, i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:59:0x0149, code lost:
    
        throw p000X.AnonymousClass001.A0O();
     */
    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r19v0 X.RC6) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized void A03(RC6 rc6) {
        int i;
        boolean z;
        synchronized (rc6) {
            while (true) {
                try {
                    TreeSet treeSet = rc6.A0T;
                    if (treeSet.isEmpty()) {
                        break;
                    }
                    Object objFirst = treeSet.first();
                    if (objFirst == null) {
                        throw AnonymousClass001.A0O();
                    }
                    C52882Pv4 c52882Pv4 = (C52882Pv4) objFirst;
                    HashMap map = rc6.A0O;
                    PfG pfG = c52882Pv4.A04;
                    C52882Pv4 c52882Pv42 = (C52882Pv4) map.get(pfG);
                    Iterator itA11 = AnonymousClass001.A11(rc6.A0O);
                    long j = -1;
                    C52882Pv4 c52882Pv43 = null;
                    while (itA11.hasNext()) {
                        C52882Pv4 c52882Pv44 = (C52882Pv4) itA11.next();
                        long j2 = c52882Pv44.A03;
                        if (j2 > j) {
                            j = j2;
                            c52882Pv43 = c52882Pv44;
                        }
                    }
                    boolean z2 = false;
                    if (c52882Pv42 == null) {
                        i = c52882Pv4.A00;
                        if (i == 0) {
                            z = true;
                            if ((c52882Pv43 != null || c52882Pv43.A02 != -1) && (c52882Pv4.A02 != -1 || C54085QoJ.A0B(c52882Pv4.A05))) {
                                z2 = true;
                            }
                        }
                        z = false;
                    } else {
                        int i2 = c52882Pv42.A00 + 1;
                        i = c52882Pv4.A00;
                        if (i2 == i) {
                            z = true;
                            if (c52882Pv43 != null) {
                            }
                            z2 = true;
                        } else {
                            z = false;
                        }
                    }
                    if (rc6.A0D.A02.A05()) {
                        rc6.A0F.A0E.append(AbstractC10760Rg.A16(AbstractC10760Rg.A1D("Can upload segment: ", z2), AbstractC10760Rg.A1D(" hasPreviousSegmentUploaded: ", z), c52882Pv42 == null ? " prevSegment: null" : AbstractC10760Rg.A0V(" prevSegment.segmentId: ", c52882Pv42.A00), AbstractC10760Rg.A0V(" segment.segmentId: ", i), AbstractC36438HSt.A0y(pfG, " segment.Type: ").toString(), c52882Pv43 == null ? " recentlyScheduledUploadSegment: null" : AbstractC10760Rg.A0W("recentlyScheduledUploadSegment.filesize: ", c52882Pv43.A02), AbstractC10760Rg.A0W(" segment.fileSize: ", c52882Pv4.A02), AbstractC10760Rg.A1D(" VideoUploadUtil.isStreamingMode(segment.file): ", C54085QoJ.A0B(c52882Pv4.A05))));
                    }
                    if (!z2) {
                        break;
                    }
                    Object objPollFirst = treeSet.pollFirst();
                    if (objPollFirst == null) {
                        break;
                    }
                    C52882Pv4 c52882Pv45 = (C52882Pv4) objPollFirst;
                    Iterator itA112 = AnonymousClass001.A11(rc6.A0O);
                    long j3 = -1;
                    C52882Pv4 c52882Pv46 = null;
                    while (itA112.hasNext()) {
                        C52882Pv4 c52882Pv47 = (C52882Pv4) itA112.next();
                        long j4 = c52882Pv47.A03;
                        if (j4 > j3) {
                            j3 = j4;
                            c52882Pv46 = c52882Pv47;
                        }
                    }
                    long j5 = c52882Pv46 == null ? 0L : c52882Pv46.A03 + c52882Pv46.A02;
                    c52882Pv45.A03 = j5;
                    C54066QnY c54066QnY = rc6.A0F;
                    c54066QnY.A0B(new C53769Qah(c52882Pv45.A04, c52882Pv45.A05, c52882Pv45.A06, c52882Pv45.A00, c52882Pv45.A02, j5, c52882Pv45.A01));
                    HashMap map2 = rc6.A0O;
                    PfG pfG2 = c52882Pv45.A04;
                    map2.put(pfG2, c52882Pv45);
                    if (rc6.A0D.A02.A05()) {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("prevUploadedSegmentByTypeDebugInfo: Added segment type: ");
                        sbA0k.append(pfG2);
                        sbA0k.append(" id: ");
                        c54066QnY.A0E.append(AbstractC93734aB.A1A(sbA0k, c52882Pv45.A00));
                    }
                } catch (Exception e) {
                    A04(rc6, e);
                    C53606QRl c53606QRl = rc6.A05;
                    if (c53606QRl == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c53606QRl.A03(e);
                }
            }
        }
    }

    public static final void A04(RC6 rc6, Exception exc) {
        String message = exc.getMessage();
        if (message == null) {
            message = "";
        }
        rc6.A05(message);
        rc6.A0H.C4a(exc);
    }

    private final void A05(String str) {
        if (this.A0R.size() != this.A00) {
            Iterator it = this.A0R.iterator();
            while (it.hasNext()) {
                ((InterfaceC55873RrS) it.next()).ADu(str);
            }
        }
        this.A0F.A08();
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CSs(C53769Qah c53769Qah, float f) {
        QO0 qo0 = this.A0X;
        if (qo0 == null) {
            throw AnonymousClass001.A0O();
        }
        qo0.A00(c53769Qah, f);
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CbG(Exception exc) {
        if (this.A0L == C0RG.A01) {
            if (this.A0R.size() == this.A00) {
                this.A0L = C0RG.A0N;
                A04(this, exc);
            } else {
                this.A0J = exc;
            }
        }
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void Ccg(C52653Pr1 c52653Pr1) {
        this.A0H.onSuccess(new QPc(this.A0E, c52653Pr1, this.A0Q));
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void Ctm() {
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void DJi() {
        C53606QRl c53606QRl;
        QQI qqi;
        InterfaceC55878RrX interfaceC55878RrX;
        int size;
        InterfaceC55944Rsv interfaceC55944Rsv = this.A0H;
        interfaceC55944Rsv.onStart();
        InterfaceC56004Ru8 interfaceC56004Ru8 = this.A0G;
        interfaceC56004Ru8.CbA();
        try {
            c53606QRl = this.A05;
        } catch (C52313PkT | RuntimeException e) {
            interfaceC55944Rsv.C4a(e);
        }
        if (c53606QRl == null) {
            throw AnonymousClass001.A0O();
        }
        c53606QRl.A02();
        this.A0L = C0RG.A01;
        RCD rcd = new RCD(new C53920Qiv(this.A03, this.A0S), this);
        ExecutorService executorService = this.A0U;
        C24750yX.A0G(executorService, 2);
        RCB rcb = new RCB();
        rcb.A00 = rcd;
        rcb.A01 = executorService;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        int iOrdinal = this.A0B.ordinal();
        if (iOrdinal == 0) {
            qqi = this.A0D;
            interfaceC55878RrX = qqi.A0b;
        } else {
            if (iOrdinal != 1) {
                throw new C52313PkT("Unsupported mimetype for transcoding");
            }
            qqi = this.A0D;
            interfaceC55878RrX = qqi.A0a;
        }
        if (interfaceC55878RrX == null) {
            throw AnonymousClass001.A0O();
        }
        File file = this.A0I;
        C53733QZw c53733QZw = this.A07;
        C53734QZx c53734QZx = this.A08;
        List list = this.A0P;
        List list2 = this.A0Q;
        PeU peU = this.A0E;
        QQI qqi2 = qqi;
        InterfaceC55878RrX interfaceC55878RrX2 = interfaceC55878RrX;
        List<InterfaceC55874RrT> listAM6 = interfaceC55878RrX2.AM6(c53733QZw, c53734QZx, this.A0A, qqi2, rcb, peU, file, list, list2, this.A02, this.A01, this.A0W, this.A0V, false);
        int iMax = 0;
        for (InterfaceC55874RrT interfaceC55874RrT : listAM6) {
            iMax += interfaceC55874RrT.Aye();
            this.A0R.add(this.A09.A00(interfaceC55874RrT));
        }
        if (iMax == 0) {
            iMax = Math.max(this.A0P.size(), 1);
        }
        if (listAM6.isEmpty()) {
            List list3 = this.A0Q;
            if (!list3.isEmpty()) {
                QXA qxa = this.A0C;
                qxa.A01 = 1.0f;
                QXA.A00(qxa);
                interfaceC56004Ru8.CbB(this.A0A, this.A0D, list3);
            }
        }
        C54066QnY c54066QnY = this.A0F;
        synchronized (c54066QnY) {
            try {
                size = c54066QnY.A0I.size();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.A0X = new QO0(this.A0C, size, iMax);
        c54066QnY.A0A();
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void cancel() {
        if (this.A0L == C0RG.A01) {
            this.A0L = C0RG.A0C;
            A05("SegmentedMediaUploadStrategy canceled by user");
            this.A0H.BtM(new CancellationException("SegmentedMediaUploadStrategy canceled by user"));
        }
    }
}
