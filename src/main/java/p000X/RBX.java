package p000X;

import android.content.Context;
import android.util.Log;
import android.view.Surface;
import com.facebook.common.time.AwakeTimeSinceBootClock;
import com.facebook.quicklog.reliability.UserFlowLogger;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.io.File;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBX implements InterfaceC44622Kzg, InterfaceC55732RnX {
    public long A00;
    public RBW A01;
    public InterfaceC55732RnX A02;
    public InterfaceC55733RnY A03;
    public InterfaceC55734RnZ A04;
    public String A05;
    public long A06;
    public QL7 A07;
    public Map A08;
    public final Map A09;
    public final long A0A;
    public final long A0B;
    public final Context A0C;
    public final C0Js A0D;
    public final InterfaceC56076RvQ A0E;
    public final InterfaceC55716RnH A0F;
    public final C53917Qif A0G;
    public final C52547PpG A0H;
    public final InterfaceC55724RnP A0I;
    public final InterfaceC56077RvR A0J;
    public final InterfaceC55726RnR A0K;
    public final InterfaceC55877RrW A0L;
    public final InterfaceC55918RsM A0M;
    public final QRt A0N;
    public final C53585QPt A0O;
    public final InterfaceC55735Rna A0P;
    public final File A0Q;
    public final String A0R;
    public final List A0S;

    public RBX(Context context, InterfaceC56076RvQ interfaceC56076RvQ, InterfaceC55716RnH interfaceC55716RnH, C53917Qif c53917Qif, InterfaceC55724RnP interfaceC55724RnP, InterfaceC56077RvR interfaceC56077RvR, InterfaceC55726RnR interfaceC55726RnR, InterfaceC55877RrW interfaceC55877RrW, InterfaceC55918RsM interfaceC55918RsM, QRt qRt, QL7 ql7, InterfaceC55735Rna interfaceC55735Rna, File file, String str, Map map, long j, long j2) {
        C18P.A1I(context, str);
        AbstractC165617oR.A1W(c53917Qif, 9, interfaceC55724RnP);
        C24750yX.A0G(interfaceC55716RnH, 16);
        this.A0C = context;
        this.A0R = str;
        this.A0N = qRt;
        this.A0J = interfaceC56077RvR;
        this.A0K = interfaceC55726RnR;
        this.A0L = interfaceC55877RrW;
        this.A0P = interfaceC55735Rna;
        this.A07 = ql7;
        this.A0G = c53917Qif;
        this.A0Q = file;
        this.A0M = interfaceC55918RsM;
        this.A0I = interfaceC55724RnP;
        this.A0E = interfaceC56076RvQ;
        this.A08 = map;
        this.A0F = interfaceC55716RnH;
        this.A05 = null;
        this.A0A = j;
        this.A0B = j2;
        AwakeTimeSinceBootClock awakeTimeSinceBootClock = AwakeTimeSinceBootClock.INSTANCE;
        C24750yX.A0C(awakeTimeSinceBootClock);
        this.A0D = awakeTimeSinceBootClock;
        C53446QHs c53446QHs = this.A07.A06;
        Map map2 = this.A08;
        C52547PpG c52547PpG = new C52547PpG();
        HashMap mapA0w = AnonymousClass001.A0w();
        c52547PpG.A02 = mapA0w;
        c52547PpG.A00 = c53446QHs;
        mapA0w.put("composer_session_id", str);
        if (map2 != null) {
            mapA0w.putAll(map2);
        }
        c52547PpG.A01 = c53446QHs != null ? Long.valueOf(c53446QHs.A01.generateNewFlowId(c53446QHs.A00)) : null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0H = c52547PpG;
        this.A0S = AnonymousClass001.A0t();
        this.A01 = A00(null, (int) this.A00);
        this.A0O = new C53585QPt((int) j);
        Long l = c52547PpG.A01;
        if (l != null) {
            long jLongValue = l.longValue();
            C53446QHs c53446QHs2 = c52547PpG.A00;
            if (c53446QHs2 != null) {
                c53446QHs2.A01.flowStart(jLongValue, "", false);
            }
        }
        this.A09 = AnonymousClass001.A0w();
    }

    private final RBW A00(Long l, int i) {
        Object obj;
        if (i > 0) {
            Map map = this.A08;
            Object obj2 = "";
            if (map != null && (obj = map.get("source_type")) != null) {
                obj2 = obj;
            }
            LinkedHashMap linkedHashMapA07 = C05A.A07(C18N.A17("source_type", obj2));
            linkedHashMapA07.put("reason", "retry");
            ECG.A1T("retry_attempt_number", linkedHashMapA07, i);
            if (l != null) {
                linkedHashMapA07.put("retry_position_ns", String.valueOf(l.longValue()));
            }
            this.A08 = linkedHashMapA07;
        }
        Context context = this.A0C;
        String str = this.A0R;
        QRt qRt = this.A0N;
        InterfaceC56077RvR interfaceC56077RvR = this.A0J;
        InterfaceC55726RnR interfaceC55726RnR = this.A0K;
        InterfaceC55877RrW interfaceC55877RrW = this.A0L;
        InterfaceC55735Rna interfaceC55735Rna = this.A0P;
        QL7 ql7 = this.A07;
        C53917Qif c53917Qif = this.A0G;
        File file = this.A0Q;
        InterfaceC55918RsM interfaceC55918RsM = this.A0M;
        return new RBW(context, this.A0E, this.A0F, c53917Qif, this.A0I, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, qRt, ql7, interfaceC55735Rna, file, str, this.A05, this.A08);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void AOR() {
        this.A01.A0R = true;
    }

    @Override // p000X.InterfaceC44622Kzg
    public long Ahq() {
        return this.A01.Ahq();
    }

    @Override // p000X.InterfaceC44622Kzg
    public long Akq() {
        return this.A01.Akq();
    }

    @Override // p000X.InterfaceC55732RnX
    public void CKb(EnumC52188Pet enumC52188Pet, EnumC52176Peg enumC52176Peg, String str, String str2, Throwable th) {
        EnumC52176Peg enumC52176Peg2;
        AbstractC22361AkM.A0y(0, enumC52188Pet, str2, enumC52176Peg);
        long jAhq = this.A01.Ahq();
        long jNow = this.A0D.now();
        if (jNow - this.A06 > this.A0B) {
            long j = this.A00;
            if (j < this.A0A) {
                this.A06 = jNow;
                this.A00 = j + 1;
                RBW rbw = this.A01;
                String str3 = rbw.A0N;
                boolean z = rbw.A13;
                RBW rbw2 = this.A01;
                C51764P1g c51764P1g = rbw2.A0F;
                C54044Qmv c54044Qmv = rbw2.A0L.A0C;
                if (c54044Qmv == null) {
                    throw AnonymousClass001.A0O();
                }
                long j2 = rbw2.A09;
                QL7 ql7 = this.A07;
                int i = ql7.A05;
                int i2 = ql7.A04;
                QSX qsx = ql7.A0D;
                QSS qss = ql7.A07;
                int i3 = ql7.A01;
                int i4 = ql7.A03;
                boolean z2 = ql7.A0E;
                int i5 = ql7.A02;
                C52872Pus c52872Pus = ql7.A0A;
                InterfaceC55970RtT interfaceC55970RtT = ql7.A09;
                boolean z3 = ql7.A0F;
                HashSet hashSet = ql7.A00;
                this.A07 = new QL7(ql7.A06, qss, null, interfaceC55970RtT, c52872Pus, c54044Qmv, ql7.A0C, qsx, hashSet, i3, i5, i4, i2, i, z3, z2);
                RBW.A0F(rbw2, "releaseWithoutListening", C18N.A1Z());
                rbw2.A0K = null;
                rbw2.A0J = null;
                rbw2.A0I = null;
                try {
                    rbw2.release();
                } catch (Exception e) {
                    RBW.A0G(rbw2, e);
                }
                this.A0O.A01(this.A01.A06);
                C52547PpG c52547PpG = this.A0H;
                Long l = c52547PpG.A01;
                if (l != null) {
                    long jLongValue = l.longValue();
                    C53446QHs c53446QHs = c52547PpG.A00;
                    if (c53446QHs != null) {
                        String stackTraceString = Log.getStackTraceString(th);
                        C24750yX.A0F(stackTraceString);
                        C24750yX.A0G(stackTraceString, 2);
                        c53446QHs.A01.flowAnnotate(jLongValue, "error_trace", stackTraceString);
                    }
                }
                List list = this.A0S;
                Throwable cause = th;
                while (true) {
                    if (cause instanceof C52307PkM) {
                        enumC52176Peg2 = ((C52307PkM) cause).errorType;
                        break;
                    } else {
                        if (cause instanceof C55183Rc3) {
                            enumC52176Peg2 = ((C55183Rc3) cause).errorType;
                            break;
                        }
                        cause = cause.getCause();
                        if (cause == null) {
                            enumC52176Peg2 = EnumC52176Peg.A07;
                            break;
                        }
                    }
                }
                list.add(enumC52176Peg2);
                if (C53849QhG.A00(th)) {
                    C53849QhG.A05.add(th);
                }
                int i6 = (int) this.A00;
                this.A05 = str;
                this.A01 = A00(Long.valueOf(jAhq), i6);
                if (str3 != null) {
                    CyI(str3);
                }
                D4e(z);
                InterfaceC55734RnZ interfaceC55734RnZ = this.A04;
                if (interfaceC55734RnZ != null) {
                    D31(interfaceC55734RnZ);
                }
                InterfaceC55732RnX interfaceC55732RnX = this.A02;
                if (interfaceC55732RnX != null) {
                    D2t(interfaceC55732RnX);
                }
                InterfaceC55733RnY interfaceC55733RnY = this.A03;
                if (interfaceC55733RnY != null) {
                    D2x(interfaceC55733RnY, j2);
                }
                Cid(jAhq);
                Iterator itA12 = AnonymousClass001.A12(this.A09);
                while (itA12.hasNext()) {
                    C0MK c0mk = (C0MK) C18P.A0g(itA12);
                    this.A01.CvX((InterfaceC55820RqG) c0mk.first, (InterfaceC55821RqH) c0mk.second, (String) c0mk.third);
                }
                if (c51764P1g != null) {
                    D2r(c51764P1g);
                }
                C24750yX.A0F(Log.getStackTraceString(th));
                if (enumC52188Pet == EnumC52188Pet.A05) {
                    ChI();
                    return;
                }
                return;
            }
        }
        InterfaceC55734RnZ interfaceC55734RnZ2 = this.A04;
        if (interfaceC55734RnZ2 != null) {
            interfaceC55734RnZ2.CKq(enumC52188Pet, EnumC52188Pet.A02);
        }
        InterfaceC55732RnX interfaceC55732RnX2 = this.A02;
        if (interfaceC55732RnX2 != null) {
            String stackTraceString2 = Log.getStackTraceString(th);
            C24750yX.A0F(stackTraceString2);
            interfaceC55732RnX2.CKb(enumC52188Pet, EnumC52176Peg.A07, str, stackTraceString2, th);
        }
        C52547PpG c52547PpG2 = this.A0H;
        Long l2 = c52547PpG2.A01;
        if (l2 != null) {
            long jLongValue2 = l2.longValue();
            c52547PpG2.A01 = null;
            C53446QHs c53446QHs2 = c52547PpG2.A00;
            if (c53446QHs2 != null) {
                String stackTraceString3 = Log.getStackTraceString(th);
                C24750yX.A0F(stackTraceString3);
                C24750yX.A0G(stackTraceString3, 2);
                UserFlowLogger userFlowLogger = c53446QHs2.A01;
                userFlowLogger.flowAnnotate(jLongValue2, "error_trace", stackTraceString3);
                String string = th.toString();
                C24750yX.A0G(string, 1);
                userFlowLogger.flowEndFail(jLongValue2, string, null);
            }
        }
    }

    @Override // p000X.InterfaceC44622Kzg
    public void ChI() {
        this.A01.ChI();
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CiR() {
        C53849QhG.A04.clear();
        C53849QhG.A05.clear();
        this.A01.Cid(0L);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void Cid(long j) {
        this.A01.Cid(j);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CuY(long j) {
        this.A01.CuY(j);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CvX(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH, String str) {
        this.A09.put(interfaceC55820RqG.BLR(), new C0MK(interfaceC55820RqG, interfaceC55821RqH, str));
        this.A01.CvX(interfaceC55820RqG, interfaceC55821RqH, str);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void CyI(String str) {
        this.A01.A0N = str;
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2r(C51764P1g c51764P1g) {
        this.A01.D2r(c51764P1g);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2t(InterfaceC55732RnX interfaceC55732RnX) {
        this.A02 = interfaceC55732RnX;
        this.A01.D2t(this);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D2x(InterfaceC55733RnY interfaceC55733RnY, long j) {
        this.A03 = interfaceC55733RnY;
        this.A01.D2x(interfaceC55733RnY, j);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D31(InterfaceC55734RnZ interfaceC55734RnZ) {
        this.A04 = interfaceC55734RnZ;
        this.A01.D31(new KHU(this, 5));
    }

    @Override // p000X.InterfaceC44622Kzg
    public void D4e(boolean z) {
        this.A01.D4e(z);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DEl(InterfaceC55916RsK interfaceC55916RsK, File file, int i, int i2) {
        this.A01.DEl(interfaceC55916RsK, file, i, i2);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DHy(PfR pfR, MediaEffect mediaEffect, String str) {
        AbstractC93754aD.A1K(pfR, str);
        return this.A01.DHy(pfR, mediaEffect, str);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DI9(boolean z) {
        return this.A01.DI9(z);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean DIE(String str, Map map) {
        return this.A01.DIE(str, map);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DIS(C54044Qmv c54044Qmv) {
        this.A01.DIS(c54044Qmv);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DIT(C54044Qmv c54044Qmv, long j) {
        this.A01.DIT(c54044Qmv, j);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DIn(Surface surface) {
        this.A01.DIn(surface);
    }

    @Override // p000X.InterfaceC44622Kzg
    public void DJb(C51764P1g c51764P1g, String str) {
        this.A01.DJb(c51764P1g, str);
    }

    @Override // p000X.InterfaceC44622Kzg
    public boolean isPlaying() {
        return this.A01.isPlaying();
    }

    @Override // p000X.InterfaceC44622Kzg
    public void pause() {
        this.A01.pause();
    }

    @Override // p000X.InterfaceC44622Kzg
    public void release() {
        this.A01.release();
        C52547PpG c52547PpG = this.A0H;
        Long l = c52547PpG.A01;
        if (l != null) {
            long jLongValue = l.longValue();
            c52547PpG.A01 = null;
            C53446QHs c53446QHs = c52547PpG.A00;
            if (c53446QHs != null) {
                c53446QHs.A01.flowEndSuccess(jLongValue);
            }
        }
        C53849QhG.A04.clear();
        C53849QhG.A05.clear();
    }
}
