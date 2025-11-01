package p000X;

import android.content.Context;
import android.os.Handler;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6N implements InterfaceC55910RsC, InterfaceC56155Rwu, InterfaceC55822RqI {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public P30 A05;
    public QYK A06;
    public QjH A07;
    public InterfaceC55993Rtu A08;
    public C53541QNg A09;
    public Map A0A;
    public Map A0B;
    public boolean A0C;
    public boolean A0D;
    public R6I[] A0E;

    private final InterfaceC55999Ru2 A00(InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56156Rwv interfaceC56156Rwv, InterfaceC55993Rtu interfaceC55993Rtu, Long l, boolean z) {
        InterfaceC56016RuM interfaceC56016RuM;
        try {
            AbstractC53794QbQ.A01("CompositeMediaGraph.renderMediaGraph");
            if (interfaceC55999Ru2 == null) {
                interfaceC55999Ru2 = interfaceC55993Rtu.AtE(interfaceC56156Rwv.AjC());
            }
            if (z && interfaceC55993Rtu.AqG() == 1) {
                List listAqH = interfaceC55993Rtu.AqH();
                C24750yX.A0F(listAqH);
                synchronized (listAqH) {
                    try {
                        interfaceC56016RuM = (InterfaceC56016RuM) listAqH.get(0);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else {
                interfaceC56016RuM = null;
            }
            if (z && interfaceC56016RuM != null) {
                C53541QNg c53541QNg = this.A09;
                if (interfaceC55999Ru2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                c53541QNg.A00 = interfaceC55999Ru2.getTimestamp();
                interfaceC56016RuM.D21(c53541QNg);
            } else if (interfaceC55999Ru2 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            interfaceC55999Ru2 = interfaceC56156Rwv.Cpt(interfaceC55999Ru2, interfaceC56016RuM, interfaceC55993Rtu, l);
            if (z && interfaceC56016RuM != null) {
                interfaceC56016RuM.D21(null);
            }
        } finally {
            try {
                return interfaceC55999Ru2;
            } finally {
            }
        }
        return interfaceC55999Ru2;
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x00bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A01(Context context, Handler handler, InterfaceC56158Rwx interfaceC56158Rwx, List list, float f, boolean z, boolean z2, boolean z3, boolean z4) {
        P30 p30;
        Handler handlerAqv = handler;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            MediaEffect mediaEffectA00 = C53906QiN.A00(it);
            C24750yX.A0K(mediaEffectA00, "null cannot be cast to non-null type com.facebook.videolite.mediapipeline.GlRendererMediaEffect");
            InterfaceC22245AiP interfaceC22245AiP = ((P6P) mediaEffectA00).A00;
            if (interfaceC22245AiP == null) {
                C24750yX.A0O("glRenderer");
                throw C0RU.createAndThrow();
            }
            arrayListA0t.add(interfaceC22245AiP);
        }
        if (this.A05 != null && z2 && (!z4 || this.A0B.containsKey(EnumC52202Pfk.A02))) {
            if (f == 0.0f) {
                throw AnonymousClass001.A0P("scaleFactor cannot be 0");
            }
            if (z4) {
                Map map = this.A0B;
                EnumC52202Pfk enumC52202Pfk = EnumC52202Pfk.A02;
                p30 = map.containsKey(enumC52202Pfk) ? (P30) map.get(enumC52202Pfk) : this.A05;
            }
            if (p30 == null) {
                throw AnonymousClass001.A0O();
            }
            p30.A06(f);
            p30.A07(arrayListA0t);
            return;
        }
        P35 p35 = new P35();
        C54370R2u c54370R2u = new C54370R2u(list, z3);
        QYK qyk = new QYK();
        if (handler == null) {
            handlerAqv = p35.Aqv("Lite-SurfacePipe-Thread");
            C24750yX.A0C(handlerAqv);
        }
        Handler handlerAqv2 = p35.Aqv("Lite-CPU-Frames-Thread");
        C24750yX.A0C(handlerAqv2);
        P30 p302 = new P30(context, handlerAqv, handlerAqv2, c54370R2u, qyk, interfaceC56158Rwx, false, false, z, false);
        if (f == 0.0f) {
            throw AnonymousClass001.A0P("scaleFactor cannot be 0");
        }
        p302.A06(f);
        p302.A0D = arrayListA0t;
        if (z4) {
            this.A0B.put(EnumC52202Pfk.A02, p302);
        } else {
            this.A05 = p302;
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public void A5j(MediaEffect mediaEffect, String str, String str2) {
        if (mediaEffect instanceof P6O) {
            P6O p6o = (P6O) mediaEffect;
            InterfaceC56156Rwv interfaceC56156Rwv = p6o.A01;
            interfaceC56156Rwv.DIl(0, this.A02, this.A01, this.A04, this.A03, false);
            EnumC52202Pfk enumC52202Pfk = p6o.A00;
            EnumC52202Pfk enumC52202Pfk2 = EnumC52202Pfk.A05;
            if (enumC52202Pfk == enumC52202Pfk2 || enumC52202Pfk == EnumC52202Pfk.A0A) {
                this.A0B.put(enumC52202Pfk2, interfaceC56156Rwv);
            } else {
                this.A0B.put(enumC52202Pfk, interfaceC56156Rwv);
            }
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public void A7o(String str, int i) {
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        C24750yX.A0G(interfaceC55992Rtt, 0);
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC55910RsC) itA0u.next()).AAP(interfaceC55992Rtt);
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.AAP(interfaceC55992Rtt);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC55910RsC) itA0u.next()).AO1();
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.AO1();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // p000X.InterfaceC56156Rwv
    public int Adz() {
        boolean zA1S = AnonymousClass001.A1S(this.A05);
        Iterator itA0u = C18O.A0u(this.A0B);
        ?? Adz = zA1S;
        while (itA0u.hasNext()) {
            Adz |= ((InterfaceC56156Rwv) itA0u.next()).Adz();
        }
        return Adz;
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ int AjC() {
        return 0;
    }

    @Override // p000X.InterfaceC56156Rwv
    public boolean BRv() {
        Collection collectionValues = this.A0B.values();
        if (collectionValues == null || !collectionValues.isEmpty()) {
            Iterator it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((InterfaceC56156Rwv) it.next()).BRv()) {
                    return true;
                }
            }
        }
        P30 p30 = this.A05;
        return p30 != null && p30.BRv();
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        C24750yX.A0G(qjH, 0);
        this.A07 = qjH;
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC55910RsC) itA0u.next()).BTP(qjH);
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.BTP(qjH);
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BWx(InterfaceC55993Rtu interfaceC55993Rtu) {
        return BRv();
    }

    @Override // p000X.InterfaceC56155Rwu
    public /* synthetic */ boolean BYO() {
        return false;
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ boolean BaY() {
        return false;
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjM(InterfaceC55820RqG interfaceC55820RqG) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        if (interfaceC55820RqG.BLR() != C8F8.A05 && interfaceC55820RqG.BLR() != C8F8.A0l) {
            P30 p30 = this.A05;
            if (p30 != null) {
                P30.A02(p30, interfaceC55820RqG, null);
                return;
            }
            return;
        }
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            InterfaceC56156Rwv interfaceC56156Rwv = (InterfaceC56156Rwv) itA0u.next();
            if (interfaceC56156Rwv instanceof InterfaceC55822RqI) {
                ((InterfaceC55822RqI) interfaceC56156Rwv).CjM(interfaceC55820RqG);
            }
        }
    }

    @Override // p000X.InterfaceC55822RqI
    public void CjN(InterfaceC55820RqG interfaceC55820RqG, InterfaceC55821RqH interfaceC55821RqH) {
        C24750yX.A0G(interfaceC55820RqG, 0);
        P30 p30 = this.A05;
        if (p30 != null) {
            P30.A02(p30, interfaceC55820RqG, interfaceC55821RqH);
            return;
        }
        if (interfaceC55820RqG.BLR() == C8F8.A05 || interfaceC55820RqG.BLR() == C8F8.A0l) {
            Iterator itA0u = C18O.A0u(this.A0B);
            while (itA0u.hasNext()) {
                InterfaceC56156Rwv interfaceC56156Rwv = (InterfaceC56156Rwv) itA0u.next();
                if (interfaceC56156Rwv instanceof InterfaceC55822RqI) {
                    ((InterfaceC55822RqI) interfaceC56156Rwv).CjN(interfaceC55820RqG, interfaceC55821RqH);
                }
            }
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public void CoX(MediaEffect mediaEffect, String str, String str2) {
        if (mediaEffect instanceof P6O) {
            this.A0B.remove(((P6O) mediaEffect).A00);
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public void Cpg(String str) {
    }

    /* JADX WARN: Code restructure failed: missing block: B:249:0x00e4, code lost:
    
        if (r24.A0B.size() == r24.A0A.size()) goto L306;
     */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x02a9: IGET (r1 I:X.QjH) = (r3 I:X.R6N) A[Catch: all -> 0x02b6, TRY_ENTER] X.R6N.A07 X.QjH, block:B:323:0x02a9 */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x011e A[Catch: all -> 0x02a8, TryCatch #1 {all -> 0x02a8, blocks: (B:190:0x0006, B:192:0x0012, B:194:0x0016, B:200:0x0028, B:201:0x002f, B:203:0x0036, B:205:0x0042, B:206:0x0045, B:208:0x0049, B:210:0x004f, B:211:0x0051, B:212:0x005c, B:214:0x0062, B:216:0x006a, B:219:0x0076, B:221:0x0086, B:223:0x008c, B:227:0x0096, B:228:0x009a, B:230:0x009e, B:232:0x00a4, B:235:0x00aa, B:237:0x00ae, B:238:0x00bd, B:321:0x02a7, B:241:0x00c7, B:242:0x00cc, B:244:0x00d0, B:246:0x00d4, B:248:0x00d8, B:306:0x025e, B:307:0x0264, B:309:0x026a, B:311:0x0282, B:312:0x0288, B:313:0x028d, B:315:0x0291, B:317:0x0295, B:318:0x0299, B:250:0x00e6, B:252:0x00f7, B:251:0x00ee, B:259:0x0108, B:260:0x010e, B:262:0x0114, B:305:0x025c, B:304:0x025a, B:263:0x011e, B:265:0x0128, B:266:0x0131, B:268:0x0135, B:270:0x0139, B:272:0x013f, B:273:0x0155, B:274:0x0158, B:290:0x01d4, B:292:0x01db, B:293:0x020e, B:294:0x0215, B:278:0x016c, B:280:0x0173, B:282:0x0177, B:284:0x0182, B:320:0x02a3, B:285:0x019f, B:287:0x01aa, B:289:0x01b0, B:295:0x0222, B:296:0x0228, B:297:0x022d, B:299:0x0231, B:301:0x0240, B:302:0x0250, B:303:0x0255, B:319:0x029e), top: B:333:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x026a A[Catch: all -> 0x02a8, TryCatch #1 {all -> 0x02a8, blocks: (B:190:0x0006, B:192:0x0012, B:194:0x0016, B:200:0x0028, B:201:0x002f, B:203:0x0036, B:205:0x0042, B:206:0x0045, B:208:0x0049, B:210:0x004f, B:211:0x0051, B:212:0x005c, B:214:0x0062, B:216:0x006a, B:219:0x0076, B:221:0x0086, B:223:0x008c, B:227:0x0096, B:228:0x009a, B:230:0x009e, B:232:0x00a4, B:235:0x00aa, B:237:0x00ae, B:238:0x00bd, B:321:0x02a7, B:241:0x00c7, B:242:0x00cc, B:244:0x00d0, B:246:0x00d4, B:248:0x00d8, B:306:0x025e, B:307:0x0264, B:309:0x026a, B:311:0x0282, B:312:0x0288, B:313:0x028d, B:315:0x0291, B:317:0x0295, B:318:0x0299, B:250:0x00e6, B:252:0x00f7, B:251:0x00ee, B:259:0x0108, B:260:0x010e, B:262:0x0114, B:305:0x025c, B:304:0x025a, B:263:0x011e, B:265:0x0128, B:266:0x0131, B:268:0x0135, B:270:0x0139, B:272:0x013f, B:273:0x0155, B:274:0x0158, B:290:0x01d4, B:292:0x01db, B:293:0x020e, B:294:0x0215, B:278:0x016c, B:280:0x0173, B:282:0x0177, B:284:0x0182, B:320:0x02a3, B:285:0x019f, B:287:0x01aa, B:289:0x01b0, B:295:0x0222, B:296:0x0228, B:297:0x022d, B:299:0x0231, B:301:0x0240, B:302:0x0250, B:303:0x0255, B:319:0x029e), top: B:333:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0291 A[Catch: all -> 0x02a8, TryCatch #1 {all -> 0x02a8, blocks: (B:190:0x0006, B:192:0x0012, B:194:0x0016, B:200:0x0028, B:201:0x002f, B:203:0x0036, B:205:0x0042, B:206:0x0045, B:208:0x0049, B:210:0x004f, B:211:0x0051, B:212:0x005c, B:214:0x0062, B:216:0x006a, B:219:0x0076, B:221:0x0086, B:223:0x008c, B:227:0x0096, B:228:0x009a, B:230:0x009e, B:232:0x00a4, B:235:0x00aa, B:237:0x00ae, B:238:0x00bd, B:321:0x02a7, B:241:0x00c7, B:242:0x00cc, B:244:0x00d0, B:246:0x00d4, B:248:0x00d8, B:306:0x025e, B:307:0x0264, B:309:0x026a, B:311:0x0282, B:312:0x0288, B:313:0x028d, B:315:0x0291, B:317:0x0295, B:318:0x0299, B:250:0x00e6, B:252:0x00f7, B:251:0x00ee, B:259:0x0108, B:260:0x010e, B:262:0x0114, B:305:0x025c, B:304:0x025a, B:263:0x011e, B:265:0x0128, B:266:0x0131, B:268:0x0135, B:270:0x0139, B:272:0x013f, B:273:0x0155, B:274:0x0158, B:290:0x01d4, B:292:0x01db, B:293:0x020e, B:294:0x0215, B:278:0x016c, B:280:0x0173, B:282:0x0177, B:284:0x0182, B:320:0x02a3, B:285:0x019f, B:287:0x01aa, B:289:0x01b0, B:295:0x0222, B:296:0x0228, B:297:0x022d, B:299:0x0231, B:301:0x0240, B:302:0x0250, B:303:0x0255, B:319:0x029e), top: B:333:0x0006 }] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.R6N] */
    @Override // p000X.InterfaceC56156Rwv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Cps(InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        boolean z;
        QjH qjH;
        int i;
        C54448R6h c54448R6h;
        Iterator itA12;
        P30 p30;
        C24750yX.A0G(interfaceC55993Rtu, 0);
        try {
            AbstractC53794QbQ.A01("CompositeMediaGraph.render");
            z = true;
            qjH = this.A07;
        } finally {
            try {
            } finally {
            }
        }
        if (qjH == null) {
            throw AnonymousClass001.A0O();
        }
        InterfaceC55992Rtt interfaceC55992Rtt = qjH.A0F;
        if (interfaceC55992Rtt == null || !interfaceC55992Rtt.B9n().A01()) {
            z = false;
        }
        if (z) {
            Iterator itA0u = C18O.A0u(this.A0B);
            int i2 = 0;
            while (itA0u.hasNext()) {
                if (((InterfaceC56156Rwv) itA0u.next()).BWx(interfaceC55993Rtu)) {
                    i2++;
                }
            }
            P30 p302 = this.A05;
            if (p302 != null && p302.BRv()) {
                i2++;
            }
            Iterator itA0u2 = C18O.A0u(this.A0B);
            InterfaceC55999Ru2 interfaceC55999Ru2A00 = null;
            int i3 = 0;
            boolean z2 = true;
            while (itA0u2.hasNext()) {
                InterfaceC56156Rwv interfaceC56156Rwv = (InterfaceC56156Rwv) itA0u2.next();
                if (interfaceC56156Rwv != null && interfaceC56156Rwv.BWx(interfaceC55993Rtu)) {
                    i3++;
                    boolean zA1P = AnonymousClass001.A1P(i3, i2);
                    interfaceC55999Ru2A00 = A00(interfaceC55999Ru2A00, interfaceC56156Rwv, interfaceC55993Rtu, l, zA1P);
                    if (zA1P && interfaceC56156Rwv.BaY() && interfaceC55993Rtu.AqG() == 1) {
                        z2 = false;
                    }
                }
            }
            if (interfaceC55999Ru2A00 == null) {
                interfaceC55999Ru2A00 = interfaceC55993Rtu.AtE(0);
            }
            P30 p303 = this.A05;
            if (p303 != null && p303.BRv()) {
                boolean z3 = i3 + 1 == i2;
                P30 p304 = this.A05;
                if (p304 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC55999Ru2A00 = A00(interfaceC55999Ru2A00, p304, interfaceC55993Rtu, l, z3);
            }
            if (z2 && interfaceC55999Ru2A00 != null) {
                interfaceC55993Rtu.CvN(interfaceC55999Ru2A00);
            }
        } else if (!this.A0C) {
            int size = this.A0B.size();
            P30 p305 = this.A05;
            i = size + (AnonymousClass001.A1S(p305) ? 1 : 0);
            if (i != 1) {
                InterfaceC55999Ru2 interfaceC55999Ru2AtE = interfaceC55993Rtu.AtE(0);
                C53554QNu c53554QNuBOC = interfaceC55999Ru2AtE.BOC();
                if (c53554QNuBOC == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                int i4 = c53554QNuBOC.A01;
                int i5 = c53554QNuBOC.A00;
                int iAjq = interfaceC55999Ru2AtE.Ajq();
                for (int i6 = 0; i6 < i - 1 && i6 < this.A00; i6++) {
                    R6I[] r6iArr = this.A0E;
                    if (r6iArr[i6] == null) {
                        R6I r6i = new R6I(this.A06, new C51793P2y(), new C51788P2t());
                        r6i.A02(i4, i5, iAjq);
                        r6iArr[i6] = r6i;
                    }
                }
                ArrayList arrayListA0v = AnonymousClass001.A0v(this.A0B.keySet());
                int size2 = arrayListA0v.size();
                for (int i7 = 0; i7 < size2; i7++) {
                    if (i7 == 0) {
                        C54448R6h c54448R6h2 = (C54448R6h) interfaceC55993Rtu;
                        c54448R6h = c54448R6h2.A04;
                        if (c54448R6h == null) {
                            QYK qyk = c54448R6h2.A01;
                            QjH qjH2 = c54448R6h2.A03;
                            QMX qmx = c54448R6h2.A06;
                            C53537QNc c53537QNc = new C53537QNc();
                            c53537QNc.A01 = AbstractC36435HSq.A0f();
                            c53537QNc.A00 = AbstractC36435HSq.A0f();
                            c53537QNc.A02 = qyk;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c54448R6h = new C54448R6h();
                            c54448R6h.A01 = qyk;
                            c54448R6h.A03 = qjH2;
                            c54448R6h.A00 = qjH2.A00;
                            c54448R6h.A06 = qmx;
                            c54448R6h.A07 = c53537QNc;
                            c54448R6h.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c54448R6h2.A04 = c54448R6h;
                        }
                        c54448R6h.A65(this.A0E[0], 0);
                    } else if (i7 == arrayListA0v.size() - 1 && this.A05 == null) {
                        R6I r6i2 = this.A0E[(i7 - 1) % this.A00];
                        if (r6i2 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c54448R6h = interfaceC55993Rtu.Arz();
                        c54448R6h.D04(new R6B(this.A06, r6i2.A0A, null, true, false), 0);
                    } else {
                        R6I[] r6iArr2 = this.A0E;
                        int i8 = this.A00;
                        R6I r6i3 = r6iArr2[(i7 - 1) % i8];
                        if (r6i3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        QYK qyk2 = this.A06;
                        QjH qjH3 = this.A07;
                        if (qjH3 == null) {
                            throw AnonymousClass001.A0P("Required value was null.");
                        }
                        c54448R6h = new C54448R6h(qyk2, null, qjH3);
                        c54448R6h.D04(new R6B(qyk2, r6i3.A0A, null, true, false), 0);
                        c54448R6h.A65(r6iArr2[i7 % i8], 0);
                    }
                    this.A0A.put(arrayListA0v.get(i7), c54448R6h);
                }
                if (this.A05 != null) {
                    C54448R6h c54448R6hArz = interfaceC55993Rtu.Arz();
                    this.A08 = c54448R6hArz;
                    R6I r6i4 = this.A0E[i % this.A00];
                    if (r6i4 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c54448R6hArz.D04(new R6B(this.A06, r6i4.A0A, null, true, false), 0);
                }
            } else if (p305 != null) {
                this.A08 = interfaceC55993Rtu;
            } else {
                Iterator itA122 = AnonymousClass001.A12(this.A0B);
                while (itA122.hasNext()) {
                    this.A0A.put(AbstractC50864Ofz.A0x(itA122), interfaceC55993Rtu);
                }
            }
            this.A0C = true;
            itA12 = AnonymousClass001.A12(this.A0B);
            while (itA12.hasNext()) {
                Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                EnumC52202Pfk enumC52202Pfk = (EnumC52202Pfk) entryA13.getKey();
                InterfaceC56156Rwv interfaceC56156Rwv2 = (InterfaceC56156Rwv) entryA13.getValue();
                Object obj = this.A0A.get(enumC52202Pfk);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                interfaceC56156Rwv2.Cps((InterfaceC55993Rtu) obj, l);
            }
            p30 = this.A05;
            if (p30 != null) {
                InterfaceC55993Rtu interfaceC55993Rtu2 = this.A08;
                if (interfaceC55993Rtu2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                p30.Cps(interfaceC55993Rtu2, l);
            }
        } else if (this.A05 != null) {
            if (this.A08 != null) {
            }
            this.A0A.clear();
            this.A08 = null;
            int size3 = this.A0B.size();
            P30 p3052 = this.A05;
            i = size3 + (AnonymousClass001.A1S(p3052) ? 1 : 0);
            if (i != 1) {
            }
            this.A0C = true;
            itA12 = AnonymousClass001.A12(this.A0B);
            while (itA12.hasNext()) {
            }
            p30 = this.A05;
            if (p30 != null) {
            }
        } else {
            if (this.A08 == null) {
            }
            this.A0A.clear();
            this.A08 = null;
            int size32 = this.A0B.size();
            P30 p30522 = this.A05;
            i = size32 + (AnonymousClass001.A1S(p30522) ? 1 : 0);
            if (i != 1) {
            }
            this.A0C = true;
            itA12 = AnonymousClass001.A12(this.A0B);
            while (itA12.hasNext()) {
            }
            p30 = this.A05;
            if (p30 != null) {
            }
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public /* synthetic */ InterfaceC55999Ru2 Cpt(InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, InterfaceC55993Rtu interfaceC55993Rtu, Long l) {
        return interfaceC55999Ru2;
    }

    @Override // p000X.InterfaceC56155Rwu
    public /* synthetic */ void Cya(int i) {
    }

    @Override // p000X.InterfaceC56155Rwu
    public void D20(QGF qgf) {
        this.A09.A01 = qgf;
    }

    @Override // p000X.InterfaceC56155Rwu
    public /* synthetic */ void D27(QGG qgg) {
    }

    @Override // p000X.InterfaceC56155Rwu
    public /* synthetic */ void DHx(MediaEffect mediaEffect, String str, String str2) {
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DIl(int i, int i2, int i3, int i4, int i5, boolean z) {
        this.A02 = i2;
        this.A01 = i3;
        this.A04 = i4;
        this.A03 = i5;
        this.A0D = true;
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC56156Rwv) itA0u.next()).DIl(i, i2, i3, i4, i5, z);
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.DIl(i, i2, i3, i4, i5, z);
        }
    }

    @Override // p000X.InterfaceC56156Rwv
    public void DJt(Object obj) {
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC56156Rwv) itA0u.next()).DJt(obj);
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.DJt(obj);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        Iterator itA0u = C18O.A0u(this.A0B);
        while (itA0u.hasNext()) {
            ((InterfaceC55910RsC) itA0u.next()).release();
        }
        P30 p30 = this.A05;
        if (p30 != null) {
            p30.release();
        }
    }

    @Override // p000X.InterfaceC56155Rwu
    public /* synthetic */ void reset() {
    }
}
