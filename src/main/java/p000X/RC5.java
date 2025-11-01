package p000X;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RC5 implements InterfaceC55959RtF {
    public int A00;
    public long A01;
    public InterfaceC56076RvQ A02;
    public C53540QNf A03;
    public C53606QRl A04;
    public C52702Pru A05;
    public C53733QZw A06;
    public QNK A07;
    public QXA A08;
    public QQI A09;
    public C54066QnY A0A;
    public InterfaceC56004Ru8 A0B;
    public InterfaceC55944Rsv A0C;
    public Integer A0D;
    public String A0E;
    public String A0F;
    public List A0G;
    public List A0H;
    public Map A0I;
    public ExecutorService A0J;
    public QO0 A0K;

    public static final JSONObject A00(RC5 rc5) {
        JSONObject jSONObjectA00;
        JSONObject jSONObjectA15 = AnonymousClass001.A15();
        if (rc5.A09.A02.A05()) {
            try {
                jSONObjectA15.put("mTranscodeSuccessCount", rc5.A00);
                jSONObjectA15.put("mTranscodeTokens", rc5.A0H.size());
                jSONObjectA15.put("mState", AbstractC53232Q8f.A00(rc5.A0D));
                List list = rc5.A0G;
                JSONArray jSONArrayA12 = AbstractC44810L6p.A12();
                for (Object obj : list) {
                    if (obj instanceof C52882Pv4) {
                        jSONObjectA00 = ((C52882Pv4) obj).A00();
                    } else if (obj instanceof C53774Qan) {
                        jSONObjectA00 = ((C53774Qan) obj).A00();
                    }
                    jSONArrayA12.put(jSONObjectA00);
                }
                jSONObjectA15.put("mTranscodeResults", jSONArrayA12);
            } catch (JSONException unused) {
            }
        }
        return jSONObjectA15;
    }

    public static final void A01(RC5 rc5, Exception exc) {
        String message = exc.getMessage();
        if (rc5.A0H.size() != rc5.A00) {
            Iterator it = rc5.A0H.iterator();
            while (it.hasNext()) {
                ((InterfaceC55873RrS) it.next()).ADu(message);
            }
        }
        rc5.A0A.A08();
        rc5.A0C.C4a(exc);
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CSs(C53769Qah c53769Qah, float f) {
        this.A0C.CMr(f);
        QO0 qo0 = this.A0K;
        if (qo0 != null) {
            qo0.A00(c53769Qah, f);
        }
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void CbG(Exception exc) {
        this.A0A.A08();
        this.A0C.C4a(exc);
    }

    @Override // p000X.InterfaceC55959RtF
    public synchronized void Ccg(C52653Pr1 c52653Pr1) {
        this.A0C.onSuccess(new QPc(PeU.A04, c52653Pr1, AnonymousClass001.A0t()));
    }

    @Override // p000X.InterfaceC55959RtF
    public void Ctm() {
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x00f0: IGET (r0 I:X.Rsv) = (r2 I:X.RC5) X.RC5.A0C X.Rsv, block:B:37:0x00f0 */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.RC5] */
    @Override // p000X.InterfaceC55959RtF
    public void DJi() {
        ?? r2;
        C53734QZx c53734QZx;
        int size;
        try {
            this.A0C.onStart();
            QQI qqi = this.A09;
            C52401Pmh c52401Pmh = qqi.A0X;
            if (c52401Pmh != null && (c53734QZx = qqi.A0S) != null) {
                int i = (int) this.A01;
                c53734QZx.A0A = i;
                c53734QZx.A0C = i;
                c53734QZx.A0D = 100;
                InterfaceC56004Ru8 interfaceC56004Ru8 = this.A0B;
                interfaceC56004Ru8.CbA();
                this.A0D = C0RG.A01;
                C53606QRl c53606QRl = new C53606QRl(this.A02, c53734QZx, this.A0I);
                this.A04 = c53606QRl;
                c53606QRl.A02();
                C53920Qiv c53920Qiv = new C53920Qiv(this.A02, this.A0I);
                QQI qqi2 = this.A09;
                InterfaceC55878RrX interfaceC55878RrX = qqi2.A0a;
                if (interfaceC55878RrX == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C52401Pmh c52401Pmh2 = qqi2.A0X;
                if (c52401Pmh2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C54044Qmv c54044Qmv = c52401Pmh2.A00;
                if (c54044Qmv == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                File fileA0G = AnonymousClass001.A0G(this.A0E);
                RCC rcc = new RCC(c53920Qiv, this);
                ExecutorService executorService = this.A0J;
                C24750yX.A0G(executorService, 2);
                RCB rcb = new RCB();
                rcb.A00 = rcc;
                rcb.A01 = executorService;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                List listAM6 = interfaceC55878RrX.AM6(this.A06, c53734QZx, c54044Qmv, qqi2, rcb, PeU.A04, fileA0G, AnonymousClass001.A0t(), AnonymousClass001.A0t(), 1L, 1L, false, false, true);
                Iterator it = listAM6.iterator();
                while (it.hasNext()) {
                    this.A0H.add(this.A07.A00((InterfaceC55874RrT) it.next()));
                }
                if (listAM6.isEmpty()) {
                    List list = this.A0G;
                    if (!list.isEmpty()) {
                        QXA qxa = this.A08;
                        qxa.A01 = 1.0f;
                        QXA.A00(qxa);
                        interfaceC56004Ru8.CbB(c52401Pmh.A00, qqi, list);
                    }
                }
                C54066QnY c54066QnY = this.A0A;
                synchronized (c54066QnY) {
                    try {
                        size = c54066QnY.A0I.size();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                this.A0K = new QO0(this.A08, size, 1);
                c54066QnY.A0A();
            }
        } catch (Exception e) {
            r2.A0C.C4a(e);
        }
    }

    @Override // p000X.InterfaceC55959RtF
    public void cancel() {
        synchronized (this) {
            this.A0A.A08();
        }
        this.A0C.BtM(new CancellationException("ResizedPTVMediaUploadStrategy canceled by user"));
    }
}
