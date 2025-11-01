package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Environment;
import android.os.StatFs;
import com.facebook.auth.usersession.FbUserSession;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RC7 implements InterfaceC55737Rnc {
    public int A00;
    public InterfaceC55860RrE A01;
    public C52814Pts A02;
    public C52701Prt A03;
    public C53540QNf A04;
    public QJ2 A05;
    public C53733QZw A06;
    public C54044Qmv A07;
    public C54044Qmv A08;
    public InterfaceC55959RtF A09;
    public C52779PtF A0A;
    public InterfaceC55879RrY A0B;
    public File A0C;
    public Integer A0D;
    public boolean A0E;
    public C54540RAb A0F;
    public QK8 A0G;
    public final Context A0H;
    public final InterfaceC56076RvQ A0I;
    public final InterfaceC55721RnM A0J;
    public final C53446QHs A0K;
    public final InterfaceC55875RrU A0L;
    public final QNK A0M;
    public final C53603QRd A0N;
    public final QQI A0O;
    public final C52768Pt4 A0P;
    public final QSV A0Q;
    public final InterfaceC56004Ru8 A0R;
    public final InterfaceC55944Rsv A0S;
    public final String A0T;
    public final List A0U;
    public final ExecutorService A0V;
    public final QSS A0W;
    public final C54994RWc A0X;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public RC7(Context context, InterfaceC56076RvQ interfaceC56076RvQ, QQI qqi, InterfaceC55944Rsv interfaceC55944Rsv, String str) {
        long blockCountLong;
        InterfaceC55879RrY interfaceC55879RrYALW;
        AbstractC165637oT.A1P(str, context, interfaceC56076RvQ);
        this.A0T = str;
        this.A0H = context;
        this.A0O = qqi;
        this.A0K = qqi.A0P;
        Integer num = C0RG.A00;
        this.A0D = num;
        this.A0Q = qqi.A02;
        this.A0W = qqi.A00;
        this.A0L = qqi.A0T;
        this.A0J = new C54543RAe(this, interfaceC55944Rsv);
        C54994RWc c54994RWc = new C54994RWc();
        c54994RWc.A00 = AbstractC50863Ofy.A19(this);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0X = c54994RWc;
        InterfaceC55860RrE c104054tn = qqi.A0B;
        if (c104054tn == null) {
            C104044tm c104044tm = qqi.A0C;
            if (c104044tm == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c104054tn = new C104054tn(c104044tm);
        }
        this.A01 = c104054tn;
        C52401Pmh c52401Pmh = qqi.A0X;
        C52701Prt c52701Prt = null;
        this.A08 = c52401Pmh != null ? c52401Pmh.A00 : null;
        this.A0M = new QNK(qqi.A0O, this.A0O.A0M.A02(num, null));
        this.A0V = this.A0O.A0M.A02(C0RG.A0u, c54994RWc);
        this.A0S = interfaceC55944Rsv;
        R4U r4u = new R4U();
        r4u.A00 = interfaceC56076RvQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r4u.A04 = qqi.A0L;
        r4u.A01 = qqi.A0E;
        r4u.A02 = qqi.A0F;
        r4u.A03 = qqi.A0I;
        this.A0I = r4u;
        C53603QRd c53603QRd = new C53603QRd(this.A08, str, qqi.A0e, qqi.A0f);
        EnumC52195Pfc enumC52195Pfc = qqi.A0W;
        c53603QRd.A03 = C18O.A1W(enumC52195Pfc, EnumC52195Pfc.A08);
        Map map = c53603QRd.A05;
        int iOrdinal = enumC52195Pfc.ordinal();
        map.put("media_type", iOrdinal != 0 ? iOrdinal != 1 ? enumC52195Pfc.text : "photo" : "video");
        C53734QZx c53734QZx = qqi.A0S;
        if (c53603QRd.A03 && c53734QZx != null) {
            List list = c53734QZx.A0J;
            if (list != null) {
                boolean z = list.isEmpty();
                map.put("is_video_with_effects", String.valueOf(!z));
                RectF rectF = c53734QZx.A0E;
                if (rectF != null) {
                    map.put("video_crop_rectangle", String.valueOf(rectF));
                }
                Integer num2 = c53734QZx.A0H;
                if (num2 != null) {
                    boolean z2 = num2 != num;
                    map.put("is_mirror_mode_specified", String.valueOf(z2));
                    map.put("video_output_rotation_angle", String.valueOf(c53734QZx.A05));
                }
            }
        }
        C174378Ce c174378Ce = qqi.A08;
        if (c174378Ce != null) {
            map.put("original_photo_width", String.valueOf(c174378Ce.A01));
            map.put("original_photo_height", String.valueOf(c174378Ce.A00));
        }
        C174378Ce c174378Ce2 = qqi.A09;
        if (c174378Ce2 != null) {
            map.put("prepared_width", String.valueOf(c174378Ce2.A01));
            map.put("prepared_height", String.valueOf(c174378Ce2.A00));
        }
        map.put(AbstractC44809L6o.A00(98), enumC52195Pfc.name());
        if (c53603QRd.A03) {
            c53603QRd.A01(qqi.A07, qqi.A06);
            boolean z3 = qqi.A0j;
            if (c53603QRd.A03) {
                AbstractC93744aC.A1P("is_video_muted", z3, map);
            }
        }
        map.put("usable_space_in_device", String.valueOf(AbstractC54086QoK.A00()));
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
        } catch (Exception unused) {
            blockCountLong = -1;
        }
        map.put("total_space_in_device", String.valueOf(blockCountLong));
        C54044Qmv c54044Qmv = this.A08;
        if (c54044Qmv != null) {
            JSONObject jSONObject = new JSONObject(new QW7(c54044Qmv).A00);
            if (jSONObject.length() > 0) {
                AbstractC93734aB.A1S(jSONObject, "creation_feature_params", map);
            }
        }
        this.A0N = c53603QRd;
        this.A0R = qqi.A03;
        this.A0U = AnonymousClass001.A0t();
        if (this.A0Q instanceof C51856P6n) {
            HashMap mapA00 = c53603QRd.A00();
            InterfaceC56076RvQ interfaceC56076RvQ2 = this.A0I;
            QJ2 qj2 = new QJ2();
            HashMap mapA0w = AnonymousClass001.A0w();
            qj2.A02 = mapA0w;
            mapA0w.putAll(mapA00);
            qj2.A01 = interfaceC56076RvQ2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A05 = qj2;
        }
        if (this.A0W.A08() || this.A0W.A0D()) {
            HashMap mapA002 = this.A0N.A00();
            InterfaceC56076RvQ interfaceC56076RvQ3 = this.A0I;
            C53540QNf c53540QNf = new C53540QNf();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            c53540QNf.A02 = mapA0w2;
            mapA0w2.putAll(mapA002);
            mapA0w2.put("media_type", "video");
            c53540QNf.A01 = interfaceC56076RvQ3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A04 = c53540QNf;
        }
        if (this.A0Q.A0P()) {
            HashMap mapA003 = this.A0N.A00();
            InterfaceC56076RvQ interfaceC56076RvQ4 = this.A0I;
            QK8 qk8 = new QK8();
            qk8.A01 = 40;
            qk8.A00 = 0.1d;
            qk8.A02 = 100;
            C52741Psb c52741Psb = new C52741Psb();
            c52741Psb.A00 = qk8;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            RCS rcs = new RCS();
            rcs.A01 = c52741Psb;
            rcs.A00 = 100;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            RCT rct = new RCT();
            rct.A01 = c52741Psb;
            rct.A00 = 0.2d;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C54542RAd c54542RAd = new C54542RAd();
            RCU rcu = new RCU();
            rcu.A01 = c52741Psb;
            rcu.A00 = c54542RAd;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qk8.A04 = new InterfaceC55739Rne[]{rcs, rct, rcu};
            C52755Psq c52755Psq = new C52755Psq();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            c52755Psq.A01 = mapA0w3;
            mapA0w3.putAll(mapA003);
            c52755Psq.A00 = interfaceC56076RvQ4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            qk8.A03 = c52755Psq;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            this.A0G = qk8;
        }
        String str2 = this.A0T;
        Context context2 = this.A0H;
        QK8 qk82 = this.A0G;
        C52768Pt4 c52768Pt4 = new C52768Pt4();
        c52768Pt4.A02 = str2;
        c52768Pt4.A00 = context2;
        c52768Pt4.A01 = qk82;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0P = c52768Pt4;
        if (!this.A0Q.A0I()) {
            NF4 nf4 = NF4.A03;
            nf4.A01 = true;
            nf4.A00.clear();
        }
        QQI qqi2 = this.A0O;
        if (qqi2.A0k) {
            InterfaceC55740Rnf interfaceC55740Rnf = qqi2.A04;
            if (interfaceC55740Rnf == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC55879RrYALW = interfaceC55740Rnf.ALW(this.A0H, qqi2.A0M.A02(C0RG.A06, this.A0X), this.A0O, this.A0I);
            C24750yX.A0K(interfaceC55879RrYALW, "null cannot be cast to non-null type com.facebook.videolite.uploader.qualityScore.QualityScoreProcessor<com.facebook.videolite.uploader.VideoUploaderResult, java.lang.Exception>");
        } else {
            interfaceC55879RrYALW = null;
        }
        this.A0B = interfaceC55879RrYALW;
        QSV qsv = this.A0Q;
        if ((qsv instanceof C51856P6n) && !((C51856P6n) qsv).A01 && C18N.A1X(C1CO.A08(), 36321967192295899L)) {
            QQI qqi3 = this.A0O;
            C52682Pra c52682Pra = qqi3.A0N;
            if (c52682Pra == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            Context context3 = this.A0H;
            FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context3);
            List list2 = c52682Pra.A05;
            double d = c52682Pra.A00;
            C52473Pnx c52473Pnx = c52682Pra.A04;
            C52718PsA c52718PsA = c52682Pra.A03;
            long j = c52682Pra.A01;
            boolean z4 = c52682Pra.A06;
            long j2 = c52682Pra.A02;
            C18P.A1I(fbUserSessionA08, list2);
            c52701Prt = new C52701Prt();
            c52701Prt.A03 = fbUserSessionA08;
            C53861QhY c53861QhY = new C53861QhY();
            c53861QhY.A00 = 1.0d;
            c53861QhY.A00 = d;
            c53861QhY.A03 = list2;
            c52701Prt.A04 = c53861QhY;
            c52701Prt.A06 = c52473Pnx;
            c52701Prt.A05 = c52718PsA;
            c52701Prt.A00 = j;
            c52701Prt.A08 = z4;
            c52701Prt.A01 = j2;
            c52701Prt.A02 = context3;
            c52701Prt.A07 = qqi3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        this.A03 = c52701Prt;
    }

    public static final C52702Pru A00(RC7 rc7) {
        QQI qqi = rc7.A0O;
        InterfaceC55875RrU interfaceC55875RrU = qqi.A0T;
        C24750yX.A0G(interfaceC55875RrU, 0);
        InterfaceC56077RvR interfaceC56077RvR = qqi.A0R;
        QSS qss = qqi.A00;
        C24750yX.A0G(qss, 0);
        C53733QZw c53733QZw = rc7.A06;
        C53540QNf c53540QNf = rc7.A04;
        InterfaceC56008RuC interfaceC56008RuC = qqi.A0G;
        C52401Pmh c52401Pmh = qqi.A0X;
        C54044Qmv c54044Qmv = c52401Pmh != null ? c52401Pmh.A00 : null;
        String str = qqi.A0e;
        boolean zA0D = rc7.A0Q.A0D();
        C52702Pru c52702Pru = new C52702Pru();
        c52702Pru.A05 = interfaceC55875RrU;
        c52702Pru.A04 = interfaceC56077RvR;
        c52702Pru.A02 = qss;
        c52702Pru.A03 = c53733QZw;
        c52702Pru.A01 = c53540QNf;
        c52702Pru.A00 = interfaceC56008RuC;
        c52702Pru.A06 = c54044Qmv;
        c52702Pru.A07 = str;
        c52702Pru.A08 = zA0D;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52702Pru;
    }

    public static final void A01(RC7 rc7) {
        C54540RAb c54540RAb = rc7.A0F;
        if (c54540RAb == null) {
            throw AnonymousClass001.A0O();
        }
        Object obj = c54540RAb.A00;
        synchronized (obj) {
            obj.notifyAll();
            ((C2C4) c54540RAb.A01).A0U(C0Es.A00);
            c54540RAb.A02 = true;
            c54540RAb.A03 = null;
        }
    }

    public static final void A02(RC7 rc7) {
        InterfaceC55823RqJ interfaceC55823RqJ = rc7.A0O.A0K;
        if (rc7.A0Q.A0N() && interfaceC55823RqJ != null) {
            interfaceC55823RqJ.CoN(rc7.A0J);
        }
        QK8 qk8 = rc7.A0G;
        if (qk8 != null) {
            QK8.A00(qk8, new RSE(rc7.A0H, qk8));
        }
        rc7.A0X.A00.set(null);
    }

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.RC7) */
    public static final synchronized void A03(RC7 rc7, Exception exc) {
        synchronized (rc7) {
            QJ2 qj2 = rc7.A05;
            if (qj2 != null) {
                QJ2.A00(qj2, exc, C18M.A00(1550));
            }
            if (!rc7.A0E) {
                C53721QZc c53721QZc = new C53721QZc(rc7.A0I, rc7.A0K, rc7.A0N.A00());
                c53721QZc.A01();
                c53721QZc.A02(exc);
            }
            rc7.A0S.C4a(exc);
            rc7.A0R.onFailure(exc);
            InterfaceC55919RsN interfaceC55919RsN = rc7.A0O.A0c;
            if (interfaceC55919RsN != null) {
                interfaceC55919RsN.Cce(exc);
            }
            A02(rc7);
            A01(rc7);
        }
    }

    @Override // p000X.InterfaceC55737Rnc
    public synchronized InterfaceC55873RrS DJh() {
        C54540RAb c54540RAb;
        if (this.A0F != null) {
            throw AnonymousClass001.A0P("upload can be called only one time!");
        }
        C54540RAb c54540RAb2 = new C54540RAb();
        c54540RAb2.A03 = this;
        c54540RAb2.A00 = AnonymousClass001.A0S();
        c54540RAb2.A01 = new C2C4();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0F = c54540RAb2;
        ExecutorService executorService = this.A0V;
        if (executorService == null) {
            throw AnonymousClass001.A0O();
        }
        executorService.execute(new RWT(this));
        c54540RAb = this.A0F;
        if (c54540RAb == null) {
            throw AnonymousClass001.A0O();
        }
        return c54540RAb;
    }
}
