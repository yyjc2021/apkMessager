package p000X;

import android.graphics.Bitmap;
import androidx.media3.common.util.Util;
import com.mapbox.mapboxsdk.location.LocationComponentOptions;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import redex.C$StoreFenceHelper;

/* renamed from: X.OtN */
/* loaded from: classes10.dex */
public final class C51440OtN extends AbstractC50896Oga {
    public int A00;
    public int A01;
    public int A02;
    public long A03;
    public long A04;
    public Bitmap A05;
    public C132756Mc A06;
    public C6KI A07;
    public C6KI A08;
    public InterfaceC56036Ruk A09;
    public InterfaceC56109Rw9 A0A;
    public InterfaceC56037Rul A0B;
    public QIJ A0C;
    public C52516Poj A0D;
    public C52516Poj A0E;
    public ArrayDeque A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;

    private void A00() throws Ot0 {
        String str = this.A06.A0b;
        if (str == null || !AbstractC116985ea.A06(str) || !Util.A0V(str)) {
            throw AbstractC50896Oga.A0K(this.A06, this, new C51434OtH("Provided decoder factory can't create decoder for format."), 4005);
        }
        InterfaceC56109Rw9 interfaceC56109Rw9 = this.A0A;
        if (interfaceC56109Rw9 != null) {
            interfaceC56109Rw9.release();
        }
        InterfaceC55517Rji interfaceC55517Rji = ((C54273QzT) this.A09).A00;
        C51438OtL c51438OtL = new C51438OtL(new C6KI[1], new C51437OtK[1]);
        c51438OtL.A00 = interfaceC55517Rji;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0A = c51438OtL;
    }

    private void A01() {
        this.A08 = null;
        this.A01 = 0;
        this.A03 = -9223372036854775807L;
        InterfaceC56109Rw9 interfaceC56109Rw9 = this.A0A;
        if (interfaceC56109Rw9 != null) {
            interfaceC56109Rw9.release();
            this.A0A = null;
        }
    }

    @Override // p000X.AbstractC50896Oga
    public void A0e() {
        A01();
        this.A02 = Math.min(this.A02, 1);
    }

    @Override // p000X.AbstractC50896Oga
    public void A0f() {
        this.A06 = null;
        this.A0C = QIJ.A02;
        this.A0F.clear();
        A01();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0g(long j, boolean z) {
        this.A02 = Math.min(this.A02, 1);
        this.A0H = false;
        this.A0G = false;
        this.A05 = null;
        this.A0E = null;
        this.A0D = null;
        this.A0I = false;
        this.A08 = null;
        InterfaceC56109Rw9 interfaceC56109Rw9 = this.A0A;
        if (interfaceC56109Rw9 != null) {
            interfaceC56109Rw9.flush();
        }
        this.A0F.clear();
    }

    @Override // p000X.AbstractC50896Oga
    public void A0h(boolean z, boolean z2) {
        this.A02 = z2 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0023, code lost:
    
        if (r1 >= r5) goto L28;
     */
    @Override // p000X.AbstractC50896Oga
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A0i(C132756Mc[] c132756McArr, long j, long j2) {
        if (this.A0C.A01 != -9223372036854775807L) {
            ArrayDeque arrayDeque = this.A0F;
            if (arrayDeque.isEmpty()) {
                long j3 = this.A03;
                if (j3 != -9223372036854775807L) {
                    long j4 = this.A04;
                    if (j4 != -9223372036854775807L) {
                    }
                }
            }
            long j5 = this.A03;
            QIJ qij = new QIJ();
            qij.A00 = j5;
            qij.A01 = j2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayDeque.add(qij);
            return;
        }
        QIJ qij2 = new QIJ();
        qij2.A00 = -9223372036854775807L;
        qij2.A01 = j2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = qij2;
    }

    @Override // p000X.AbstractC50896Oga, p000X.InterfaceC55597RlK
    public void BQT(int i, Object obj) {
        InterfaceC56037Rul interfaceC56037Rul;
        if (i == 15) {
            if (!(obj instanceof InterfaceC56037Rul) || (interfaceC56037Rul = (InterfaceC56037Rul) obj) == null) {
                interfaceC56037Rul = InterfaceC56037Rul.A00;
            }
            this.A0B = interfaceC56037Rul;
        }
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BX2() {
        return this.A0H;
    }

    @Override // p000X.InterfaceC56110RwA
    public boolean BaO() {
        int i = this.A02;
        if (i != 3) {
            return i == 0 && this.A0I;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:226:0x0076 A[Catch: OtH -> 0x0288, PHI: r1
      0x0076: PHI (r1v16 X.6KI) = (r1v15 X.6KI), (r1v22 X.6KI) binds: [B:222:0x0069, B:224:0x0073] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x00df A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0123 A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x012e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0137 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:276:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x014b A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x01bb A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x025f A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0273 A[Catch: OtH -> 0x0288, TryCatch #0 {OtH -> 0x0288, blocks: (B:205:0x0038, B:206:0x003d, B:208:0x0041, B:210:0x0045, B:212:0x004a, B:214:0x004e, B:215:0x0053, B:217:0x005e, B:219:0x0063, B:221:0x0067, B:223:0x006b, B:226:0x0076, B:228:0x007b, B:229:0x008b, B:347:0x0283, B:348:0x0287, B:236:0x009b, B:238:0x00ad, B:241:0x00ca, B:243:0x00d7, B:244:0x00df, B:246:0x00f9, B:248:0x0101, B:251:0x0108, B:253:0x010c, B:258:0x0118, B:260:0x0123, B:262:0x0127, B:269:0x0133, B:274:0x013e, B:278:0x014f, B:279:0x0151, B:277:0x014b, B:273:0x013a, B:240:0x00ba, B:282:0x0159, B:283:0x0164, B:285:0x0168, B:290:0x0173, B:292:0x0182, B:294:0x0189, B:296:0x018d, B:297:0x019a, B:299:0x01a5, B:300:0x01a9, B:301:0x01b7, B:303:0x01bb, B:305:0x01c0, B:307:0x01c4, B:309:0x01cd, B:316:0x01da, B:321:0x01e5, B:322:0x0216, B:320:0x01e1, B:323:0x0218, B:325:0x022a, B:346:0x027e, B:333:0x023b, B:334:0x023d, B:336:0x0245, B:338:0x0251, B:339:0x025a, B:341:0x025f, B:344:0x0275, B:343:0x0273, B:313:0x01d4), top: B:353:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x0045 A[EDGE_INSN: B:357:0x0045->B:379:? BREAK  A[LOOP:0: B:206:0x003d->B:344:0x0275], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0045 A[EDGE_INSN: B:361:0x0045->B:379:? BREAK  A[LOOP:0: B:206:0x003d->B:344:0x0275], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x004e A[EDGE_INSN: B:365:0x004e->B:214:0x004e BREAK  A[LOOP:1: B:210:0x0045->B:376:0x0045], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:374:0x00d7 A[SYNTHETIC] */
    @Override // p000X.InterfaceC56110RwA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cpp(long j, long j2) throws Ot0 {
        C52516Poj c52516Poj;
        ArrayDeque arrayDeque;
        boolean z;
        C6KI c6ki;
        boolean z2;
        C52516Poj c52516Poj2;
        boolean z3;
        int i;
        boolean z4;
        int i2;
        if (this.A0H) {
            return;
        }
        if (this.A06 == null) {
            C6KH c6kh = super.A0D;
            c6kh.A01 = null;
            c6kh.A00 = null;
            C6KI c6ki2 = this.A07;
            c6ki2.A01();
            int iA0Y = A0Y(c6ki2, c6kh, 2);
            if (iA0Y != -5) {
                if (iA0Y == -4) {
                    AbstractC116205dI.A06(c6ki2.A00(4));
                    this.A0G = true;
                    this.A0H = true;
                    return;
                }
                return;
            }
            C132756Mc c132756Mc = c6kh.A00;
            AbstractC116205dI.A02(c132756Mc);
            this.A06 = c132756Mc;
            A00();
        }
        try {
            AbstractC115865ce.A01("drainAndFeedDecoder");
            while (true) {
                Bitmap bitmap = this.A05;
                if ((bitmap != null && this.A0E == null) || (this.A02 == 0 && super.A01 != 2)) {
                    break;
                }
                if (bitmap == null) {
                    InterfaceC164667mZ interfaceC164667mZ = this.A0A;
                    AbstractC116205dI.A02(interfaceC164667mZ);
                    C51437OtK c51437OtK = (C51437OtK) ((AbstractC54247Qyz) interfaceC164667mZ).ANp();
                    if (c51437OtK != null) {
                        if (!c51437OtK.A00(4)) {
                            AbstractC116205dI.A04(c51437OtK.A00, "Non-EOS buffer came back from the decoder without bitmap.");
                            this.A05 = c51437OtK.A00;
                            c51437OtK.A02();
                            if (this.A0I) {
                                break;
                            }
                            Bitmap bitmap2 = this.A05;
                            Bitmap bitmapCreateBitmap = bitmap2;
                            if (bitmap2 == null || (c52516Poj = this.A0E) == null) {
                                break;
                            }
                            C132756Mc c132756Mc2 = this.A06;
                            AbstractC116205dI.A02(c132756Mc2);
                            int i3 = c132756Mc2.A0O;
                            if ((i3 != 1 || c132756Mc2.A0P != 1) && i3 != -1) {
                                boolean z5 = c132756Mc2.A0P != -1;
                                if (c52516Poj.A02 == null) {
                                    if (z5) {
                                        int i4 = c52516Poj.A00;
                                        AbstractC116205dI.A02(bitmap2);
                                        int width = bitmap2.getWidth();
                                        C132756Mc c132756Mc3 = this.A06;
                                        AbstractC116205dI.A02(c132756Mc3);
                                        int i5 = width / c132756Mc3.A0O;
                                        int height = this.A05.getHeight();
                                        C132756Mc c132756Mc4 = this.A06;
                                        AbstractC116205dI.A02(c132756Mc4);
                                        int i6 = height / c132756Mc4.A0P;
                                        int i7 = c132756Mc4.A0O;
                                        Bitmap bitmap3 = this.A05;
                                        AbstractC11090Sv.A00(bitmap3);
                                        bitmapCreateBitmap = Bitmap.createBitmap(bitmap3, i5 * (i4 % i7), i6 * (i4 / i7), i5, i6);
                                    } else {
                                        AbstractC116205dI.A02(bitmap2);
                                    }
                                    c52516Poj.A02 = bitmapCreateBitmap;
                                }
                                C52516Poj c52516Poj3 = this.A0E;
                                AbstractC116205dI.A02(c52516Poj3.A02);
                                long j3 = c52516Poj3.A01;
                                long j4 = j3 - j;
                                boolean zA1P = AnonymousClass001.A1P(super.A01, 2);
                                int i8 = this.A02;
                                if (i8 != 0) {
                                    if (i8 != 1) {
                                        if (i8 != 3) {
                                            throw AbstractC50863Ofy.A0g();
                                        }
                                        if (j4 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                                            break;
                                        }
                                    }
                                    this.A04 = j3;
                                    while (true) {
                                        arrayDeque = this.A0F;
                                        if (!!arrayDeque.isEmpty() || j3 < ((QIJ) arrayDeque.peek()).A00) {
                                            break;
                                        } else {
                                            this.A0C = (QIJ) arrayDeque.removeFirst();
                                        }
                                    }
                                    this.A02 = 3;
                                    if (!z5) {
                                        C52516Poj c52516Poj4 = this.A0E;
                                        AbstractC116205dI.A02(c52516Poj4);
                                        int i9 = c52516Poj4.A00;
                                        C132756Mc c132756Mc5 = this.A06;
                                        AbstractC116205dI.A02(c132756Mc5);
                                        if (i9 == (c132756Mc5.A0P * c132756Mc5.A0O) - 1) {
                                            this.A05 = null;
                                        }
                                    }
                                    this.A0E = this.A0D;
                                    this.A0D = null;
                                } else {
                                    if (!zA1P) {
                                        if (j4 >= LocationComponentOptions.STALE_STATE_DELAY_MS) {
                                        }
                                    }
                                    this.A04 = j3;
                                    while (true) {
                                        arrayDeque = this.A0F;
                                        if (!arrayDeque.isEmpty()) {
                                            break;
                                        }
                                        break;
                                        break;
                                        this.A0C = (QIJ) arrayDeque.removeFirst();
                                    }
                                    this.A02 = 3;
                                    if (!z5) {
                                    }
                                    this.A0E = this.A0D;
                                    this.A0D = null;
                                }
                            }
                        } else if (this.A01 == 3) {
                            A01();
                            AbstractC116205dI.A02(this.A06);
                            A00();
                        } else {
                            c51437OtK.A02();
                            if (this.A0F.isEmpty()) {
                                this.A0H = true;
                            }
                        }
                    } else {
                        break;
                    }
                } else if (this.A0I) {
                }
            }
            while (true) {
                if (this.A0I && this.A0E != null) {
                    break;
                }
                C6KH c6kh2 = super.A0D;
                c6kh2.A01 = null;
                c6kh2.A00 = null;
                InterfaceC56109Rw9 interfaceC56109Rw9 = this.A0A;
                if (interfaceC56109Rw9 == null || this.A01 == 3 || this.A0G) {
                    break;
                }
                C6KI c6ki3 = this.A08;
                if (c6ki3 == null) {
                    c6ki3 = (C6KI) interfaceC56109Rw9.ANj();
                    this.A08 = c6ki3;
                    if (c6ki3 == null) {
                        break;
                    }
                    if (this.A01 == 2) {
                        ((AbstractC50902Ogg) c6ki3).A00 = 4;
                        InterfaceC56109Rw9 interfaceC56109Rw92 = this.A0A;
                        AbstractC116205dI.A02(interfaceC56109Rw92);
                        interfaceC56109Rw92.CkT(c6ki3);
                        this.A08 = null;
                        this.A01 = 3;
                        break;
                    }
                    int iA0Y2 = A0Y(c6ki3, c6kh2, 0);
                    if (iA0Y2 == -5) {
                        C132756Mc c132756Mc6 = c6kh2.A00;
                        AbstractC116205dI.A02(c132756Mc6);
                        this.A06 = c132756Mc6;
                        this.A01 = 2;
                    } else if (iA0Y2 == -4) {
                        this.A08.A02();
                        ByteBuffer byteBuffer = this.A08.A01;
                        AbstractC116205dI.A02(byteBuffer);
                        if (byteBuffer.remaining() <= 0) {
                            C6KI c6ki4 = this.A08;
                            AbstractC116205dI.A02(c6ki4);
                            z = false;
                            if (c6ki4.A00(4)) {
                            }
                            c6ki = this.A08;
                            AbstractC116205dI.A02(c6ki);
                            boolean z6 = true;
                            if (!c6ki.A00(4)) {
                                this.A0I = true;
                                this.A0G = true;
                                this.A08 = null;
                                break;
                            }
                            int i10 = this.A00;
                            long j5 = c6ki.A00;
                            C52516Poj c52516Poj5 = new C52516Poj();
                            c52516Poj5.A00 = i10;
                            c52516Poj5.A01 = j5;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A0D = c52516Poj5;
                            this.A00 = i10 + 1;
                            if (!this.A0I) {
                                if (j5 - LocationComponentOptions.STALE_STATE_DELAY_MS <= j) {
                                    z2 = true;
                                    if (j > LocationComponentOptions.STALE_STATE_DELAY_MS + j5) {
                                    }
                                    c52516Poj2 = this.A0E;
                                    if (c52516Poj2 != null && c52516Poj2.A01 <= j) {
                                        z3 = true;
                                        if (j >= j5) {
                                        }
                                        C132756Mc c132756Mc7 = this.A06;
                                        AbstractC116205dI.A02(c132756Mc7);
                                        i = c132756Mc7.A0O;
                                        z4 = true;
                                        if (i != -1 && (i2 = c132756Mc7.A0P) != -1 && i10 != (i2 * i) - 1) {
                                            z4 = false;
                                        }
                                        if (!z2 && !z3 && !z4) {
                                            z6 = false;
                                        }
                                        this.A0I = z6;
                                        if (z3 || z2) {
                                        }
                                        this.A03 = Math.max(this.A03, c6ki.A00);
                                        if (z) {
                                            c6ki.A01();
                                        } else {
                                            this.A08 = null;
                                        }
                                        if (!this.A0I) {
                                            break;
                                        }
                                    }
                                    z3 = false;
                                    C132756Mc c132756Mc72 = this.A06;
                                    AbstractC116205dI.A02(c132756Mc72);
                                    i = c132756Mc72.A0O;
                                    z4 = true;
                                    if (i != -1) {
                                        z4 = false;
                                    }
                                    if (!z2) {
                                        z6 = false;
                                    }
                                    this.A0I = z6;
                                    if (z3) {
                                    }
                                }
                                z2 = false;
                                c52516Poj2 = this.A0E;
                                if (c52516Poj2 != null) {
                                    z3 = true;
                                    if (j >= j5) {
                                    }
                                    C132756Mc c132756Mc722 = this.A06;
                                    AbstractC116205dI.A02(c132756Mc722);
                                    i = c132756Mc722.A0O;
                                    z4 = true;
                                    if (i != -1) {
                                    }
                                    if (!z2) {
                                    }
                                    this.A0I = z6;
                                    if (z3) {
                                    }
                                }
                                z3 = false;
                                C132756Mc c132756Mc7222 = this.A06;
                                AbstractC116205dI.A02(c132756Mc7222);
                                i = c132756Mc7222.A0O;
                                z4 = true;
                                if (i != -1) {
                                }
                                if (!z2) {
                                }
                                this.A0I = z6;
                                if (z3) {
                                }
                            }
                            this.A0E = c52516Poj5;
                            this.A0D = null;
                            this.A03 = Math.max(this.A03, c6ki.A00);
                            if (z) {
                            }
                            if (!this.A0I) {
                            }
                        }
                        z = true;
                        InterfaceC56109Rw9 interfaceC56109Rw93 = this.A0A;
                        AbstractC116205dI.A02(interfaceC56109Rw93);
                        C6KI c6ki5 = this.A08;
                        AbstractC116205dI.A02(c6ki5);
                        interfaceC56109Rw93.CkT(c6ki5);
                        this.A00 = 0;
                        c6ki = this.A08;
                        AbstractC116205dI.A02(c6ki);
                        boolean z62 = true;
                        if (!c6ki.A00(4)) {
                        }
                    } else if (iA0Y2 != -3) {
                        throw AbstractC50863Ofy.A0g();
                    }
                }
            }
            AbstractC115865ce.A00();
        } catch (C51434OtH e) {
            throw AbstractC50896Oga.A0K(null, this, e, 4003);
        }
    }

    @Override // p000X.InterfaceC55898Rs0
    public int DED(C132756Mc c132756Mc) {
        int i;
        String str = c132756Mc.A0b;
        if (str == null || !AbstractC116985ea.A06(str)) {
            i = 0;
        } else {
            i = 1;
            if (Util.A0V(str)) {
                i = 4;
            }
        }
        return i | 0 | 128;
    }

    @Override // p000X.InterfaceC56110RwA, p000X.InterfaceC55898Rs0
    public String getName() {
        return "ImageRenderer";
    }
}
