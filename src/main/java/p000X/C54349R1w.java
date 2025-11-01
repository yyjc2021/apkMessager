package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import com.facebook.wearable.common.comms.hera.shared.host.HeraHostSharedImplKt;
import com.google.common.util.concurrent.SettableFuture;
import java.io.File;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.R1w */
/* loaded from: classes10.dex */
public final class C54349R1w implements InterfaceC22263Aij, Handler.Callback {
    public final Handler A00;
    public final C53995QlD A01;
    public final Handler A02 = AnonymousClass001.A09();
    public final R7O A03;

    public C54349R1w(Context context, Looper looper, EnumC174368Cd enumC174368Cd, C174348Cb c174348Cb, InterfaceC56158Rwx interfaceC56158Rwx, InterfaceC56020RuQ interfaceC56020RuQ, boolean z) {
        InterfaceC56020RuQ interfaceC56020RuQ2 = interfaceC56020RuQ;
        this.A00 = new Handler(looper, this);
        C53995QlD c53995QlD = new C53995QlD(interfaceC56158Rwx, new HandlerC51362Ori(looper));
        this.A01 = c53995QlD;
        Handler handler = new Handler(looper);
        C208939wQ c208939wQ = new C208939wQ();
        InterfaceC56158Rwx interfaceC56158Rwx2 = c53995QlD.A01;
        String strB7f = interfaceC56158Rwx2.B7f();
        InterfaceC22331Ajs interfaceC22331Ajs = c174348Cb.A01;
        boolean z2 = !z ? !interfaceC22331Ajs.BXU(96) : !interfaceC22331Ajs.BXU(92);
        R8F r8fA00 = Q6K.A00(context, handler, z ? EnumC52151Pdb.CAMERA2 : EnumC52151Pdb.CAMERA1, false);
        R7P r7p = new R7P();
        r7p.A01 = r8fA00;
        r7p.A04 = UUID.randomUUID();
        r7p.A02 = new AtomicInteger();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        QPv qPv = new QPv();
        qPv.A04 = strB7f;
        qPv.A01 = c53995QlD;
        qPv.A00 = r7p;
        qPv.A02 = r8fA00;
        qPv.A05 = z2;
        qPv.A03 = interfaceC56020RuQ == null ? new R8I(null) : interfaceC56020RuQ2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        R7W r7w = new R7W();
        C8FP c8fp = new C8FP(interfaceC56158Rwx2);
        R23 r23 = new R23();
        R7O r7o = new R7O();
        r7o.A0F = c53995QlD;
        r7o.A0E = c174348Cb;
        r7o.A07 = enumC174368Cd;
        r7o.A0C = qPv;
        r7o.A0B = r7w;
        r7o.A05 = c8fp;
        r7o.A0A = r23;
        r7o.A06 = c208939wQ;
        r7w.A00 = qPv;
        r23.A00 = r7o;
        r23.A01 = qPv;
        if (qPv.A05) {
            InterfaceC56033Ruf interfaceC56033Ruf = qPv.A02;
            interfaceC56033Ruf.Cx1();
            interfaceC56033Ruf.Czc();
        }
        r7o.A0H = z;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = r7o;
    }

    public static Map A00(Map map) {
        if (map == null) {
            return Collections.emptyMap();
        }
        HashMap map2 = new HashMap(map.size());
        Iterator itA12 = AnonymousClass001.A12(map);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            map2.put(Integer.valueOf(C18O.A1W(entryA13.getKey(), EnumC174368Cd.FRONT) ? 1 : 0), entryA13.getValue());
        }
        return map2;
    }

    @Override // p000X.InterfaceC22263Aij
    public void A61(InterfaceC21928Acm interfaceC21928Acm) {
        C18N.A1C(this.A00, interfaceC21928Acm, 18);
    }

    @Override // p000X.InterfaceC22263Aij
    public SettableFuture AGH(InterfaceC22158Agm interfaceC22158Agm, C4LW c4lw, boolean z) {
        SettableFuture settableFuture = new SettableFuture();
        if (c4lw != null) {
            C1E6.A0D(c4lw, settableFuture);
        }
        R7O r7o = this.A03;
        R7P r7p = r7o.A0C.A00;
        r7p.A06 = false;
        r7p.A00 = null;
        r7p.A02.incrementAndGet();
        C18N.A1C(this.A00, new C51656Ox8(this.A02, interfaceC22158Agm, r7o, this, settableFuture), 3);
        return settableFuture;
    }

    @Override // p000X.InterfaceC22263Aij
    public Integer AdU() {
        return this.A03.A0H ? C0RG.A01 : C0RG.A00;
    }

    @Override // p000X.InterfaceC22263Aij
    public InterfaceC22253AiZ AdV() {
        return this.A03.A0A;
    }

    @Override // p000X.InterfaceC22263Aij
    public EnumC174368Cd Adb() {
        R7O r7o = this.A03;
        QPv qPv = r7o.A0C;
        if (!QPv.A00(qPv)) {
            return r7o.A07;
        }
        try {
            if (qPv.A02.Ada() == 1) {
                return EnumC174368Cd.FRONT;
            }
        } catch (C55179Rbs unused) {
        }
        return EnumC174368Cd.BACK;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0013  */
    @Override // p000X.InterfaceC22263Aij
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C208939wQ Ahs() {
        AbstractC53883Qhv abstractC53883QhvBDS;
        R7O r7o = this.A03;
        QPv qPv = r7o.A0C;
        if (QPv.A00(qPv)) {
            try {
                abstractC53883QhvBDS = qPv.A02.BDS();
            } catch (C55179Rbs unused) {
            }
            if (abstractC53883QhvBDS != null) {
                r7o.A06.A00 = AnonymousClass001.A01(abstractC53883QhvBDS.A05(AbstractC53883Qhv.A0L));
            } else {
                r7o.A0F.A01.BfI(C51784P2p.A01("Settings is null"), "camera_error", "FbCameraDeviceImpl", "low", "FbCameraDeviceImpl.getCurrentPreviewSensorExposureSetting", null, AbstractC165607oQ.A06(r7o));
            }
        }
        return r7o.A06;
    }

    @Override // p000X.InterfaceC22263Aij
    public int AiB() {
        QPv qPv = this.A03.A0C;
        if (QPv.A00(qPv)) {
            return qPv.A02.BPa();
        }
        return 0;
    }

    @Override // p000X.InterfaceC22263Aij
    public int Ajs() {
        return this.A03.A00;
    }

    @Override // p000X.InterfaceC22263Aij
    public int B9c() {
        return this.A03.A00 * 90;
    }

    @Override // p000X.InterfaceC22263Aij
    public int BD3() {
        return this.A03.A0A.BD3();
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean BVr() {
        QPv qPv = this.A03.A0C;
        return QPv.A00(qPv) && qPv.A02.BXi();
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean BaF() {
        QPv qPv = this.A03.A0C;
        return QPv.A00(qPv) && !qPv.A02.BaH();
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean Bab() {
        return this.A01 != null;
    }

    @Override // p000X.InterfaceC22263Aij
    public void Bel(InterfaceC22084AfR interfaceC22084AfR, C208939wQ c208939wQ) {
        C18N.A1C(this.A00, new Object[]{c208939wQ, new C51655Ox7(this.A02, interfaceC22084AfR, this, 3)}, 14);
    }

    @Override // p000X.InterfaceC22263Aij
    public void Bem(InterfaceC22084AfR interfaceC22084AfR) {
        C18N.A1C(this.A00, new C51655Ox7(this.A02, interfaceC22084AfR, this, 1), 11);
    }

    @Override // p000X.InterfaceC22263Aij
    public void BkQ(C53568QOk c53568QOk) {
        C18N.A1C(this.A00, new Object[]{c53568QOk, new C51655Ox7(this.A02, this)}, 9);
    }

    @Override // p000X.InterfaceC22263Aij
    public void CfF(InterfaceC22158Agm interfaceC22158Agm) {
        C18N.A1C(this.A00, new Ox9(this.A02, interfaceC22158Agm, this.A03, this, 0), 2);
    }

    @Override // p000X.InterfaceC22263Aij
    public void CfK(C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, C208129uN c208129uN) {
        C18N.A1C(this.A00, new Object[]{c208129uN, c53568QOk, new Ox9(this.A02, interfaceC22158Agm, this.A03, this, 2)}, 16);
    }

    @Override // p000X.InterfaceC22263Aij
    public void Coj(InterfaceC21928Acm interfaceC21928Acm) {
        C18N.A1C(this.A00, interfaceC21928Acm, 19);
    }

    @Override // p000X.InterfaceC22263Aij
    public void CwZ(InterfaceC22297AjK interfaceC22297AjK) {
        this.A03.A01 = interfaceC22297AjK;
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cx7(C208129uN c208129uN) {
        R7O r7o = this.A03;
        r7o.A09 = c208129uN;
        C207269sa c207269sa = c208129uN.A08;
        r7o.A08 = c207269sa;
        r7o.A00 = c208129uN.A05;
        if (c207269sa != null) {
            int i = c207269sa.A01;
            int i2 = c207269sa.A00;
            int i3 = c208129uN.A01;
            int i4 = c208129uN.A00;
            C54492R7z c54492R7z = new C54492R7z();
            c54492R7z.A03 = i;
            c54492R7z.A02 = i2;
            c54492R7z.A01 = i3;
            c54492R7z.A00 = i4;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r7o.A0G = c54492R7z;
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cyq(InterfaceC21927Acl interfaceC21927Acl) {
        R7O r7o = this.A03;
        r7o.A04 = new C54348R1v(this.A02, interfaceC21927Acl, r7o, this);
    }

    @Override // p000X.InterfaceC22263Aij
    public void Cz9(int i, int i2, float f, float f2) {
        C18N.A1C(this.A00, new Object[]{Float.valueOf(f), Float.valueOf(f2)}, 10);
    }

    @Override // p000X.InterfaceC22263Aij
    public void D3M(C208499vR c208499vR) {
        this.A03.A0D = c208499vR;
    }

    @Override // p000X.InterfaceC22263Aij
    public void D4D(InterfaceC22084AfR interfaceC22084AfR, int i) {
        R7O r7o = this.A03;
        C51655Ox7 c51655Ox7 = new C51655Ox7(this.A02, interfaceC22084AfR, this, 5);
        int i2 = r7o.A00;
        if (i2 != i) {
            r7o.A00 = i;
            QPv qPv = r7o.A0C;
            if (QPv.A00(qPv) && !qPv.A02.BaH()) {
                QPv qPv2 = r7o.A0C;
                C51657OxA c51657OxA = new C51657OxA(r7o, c51655Ox7, i2);
                if (!QPv.A00(qPv2)) {
                    QQJ.A02(c51657OxA);
                    return;
                } else {
                    qPv2.A02.CIj((360 - (i * 90)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
                    c51657OxA.A04(null);
                    return;
                }
            }
        }
        c51655Ox7.A04(null);
    }

    @Override // p000X.InterfaceC22263Aij
    public void D6z(int i) {
        QPv qPv = this.A03.A0C;
        if (QPv.A00(qPv)) {
            qPv.A02.D70(null, i);
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public void DCZ(C53568QOk c53568QOk, InterfaceC22158Agm interfaceC22158Agm, boolean z) {
        C18N.A1C(this.A00, new Object[]{c53568QOk, new Ox9(this.A02, interfaceC22158Agm, this.A03, this, 1)}, 4);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DDK() {
        C18N.A1C(this.A00, new Ox9(this.A02, this.A03, this), 5);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DEP(InterfaceC22158Agm interfaceC22158Agm) {
        C18N.A1C(this.A00, new Ox9(this.A02, interfaceC22158Agm, this.A03, this, 3), 17);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DEb(C53568QOk c53568QOk, InterfaceC22295AjI interfaceC22295AjI) {
        C18N.A1C(this.A00, new Object[]{c53568QOk, new C54351R1y(this.A02, interfaceC22295AjI, this)}, 6);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DGd(InterfaceC22084AfR interfaceC22084AfR) {
        C18N.A1C(this.A00, new C51655Ox7(this.A02, interfaceC22084AfR, this, 4), 15);
    }

    @Override // p000X.InterfaceC22263Aij
    public void DGe(InterfaceC22084AfR interfaceC22084AfR) {
        C18N.A1C(this.A00, new C51655Ox7(this.A02, interfaceC22084AfR, this, 2), 12);
    }

    @Override // p000X.InterfaceC22263Aij
    public void close() {
        AGH(null, null, false);
    }

    @Override // p000X.InterfaceC22263Aij
    public void destroy() {
        AGH(null, null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:346:0x03c0 A[Catch: all -> 0x04a2, TryCatch #3 {all -> 0x04a2, blocks: (B:201:0x0005, B:202:0x000a, B:203:0x000d, B:204:0x0013, B:205:0x0014, B:207:0x0024, B:209:0x002e, B:324:0x0313, B:210:0x0037, B:211:0x0044, B:213:0x004c, B:214:0x0053, B:216:0x005d, B:218:0x0067, B:219:0x006e, B:220:0x0072, B:222:0x0076, B:224:0x007a, B:226:0x0083, B:228:0x00a6, B:230:0x00bd, B:232:0x00c5, B:233:0x00c8, B:235:0x00d2, B:236:0x00d7, B:237:0x00dd, B:238:0x00e1, B:240:0x00e5, B:242:0x00f5, B:332:0x034b, B:243:0x00fd, B:245:0x0101, B:246:0x0109, B:248:0x010d, B:250:0x0114, B:252:0x012d, B:344:0x03b6, B:346:0x03c0, B:347:0x03c7, B:349:0x03cb, B:249:0x0110, B:253:0x013e, B:255:0x014a, B:256:0x0150, B:258:0x0156, B:259:0x015c, B:261:0x016a, B:262:0x0173, B:264:0x0179, B:266:0x017d, B:268:0x018c, B:270:0x0190, B:272:0x01a9, B:359:0x0442, B:273:0x01af, B:275:0x01bb, B:276:0x01c1, B:278:0x01c7, B:280:0x01d7, B:282:0x01fa, B:283:0x01ff, B:285:0x020b, B:287:0x0211, B:289:0x021e, B:354:0x0429, B:290:0x0226, B:292:0x0234, B:293:0x023c, B:295:0x0249, B:296:0x0251, B:298:0x025f, B:299:0x0267, B:301:0x0275, B:303:0x0279, B:305:0x028d, B:307:0x02a0, B:309:0x02a4, B:310:0x02b7, B:312:0x02bf, B:313:0x02c5, B:315:0x02d1, B:316:0x02d7, B:318:0x02e3, B:320:0x02f2, B:321:0x0309, B:323:0x030f, B:325:0x0317, B:326:0x0323, B:329:0x032a, B:331:0x0345, B:334:0x034f, B:336:0x0357, B:337:0x035e, B:339:0x0389, B:341:0x0390, B:343:0x03a7, B:340:0x038c, B:351:0x041b, B:353:0x0423, B:356:0x042d, B:358:0x043e, B:360:0x0446, B:361:0x0451, B:364:0x0458, B:366:0x046a, B:367:0x046d, B:369:0x0475, B:371:0x047b, B:373:0x0492, B:375:0x049b), top: B:387:0x0005, inners: #0, #1, #2, #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x03cb A[Catch: all -> 0x04a2, TryCatch #3 {all -> 0x04a2, blocks: (B:201:0x0005, B:202:0x000a, B:203:0x000d, B:204:0x0013, B:205:0x0014, B:207:0x0024, B:209:0x002e, B:324:0x0313, B:210:0x0037, B:211:0x0044, B:213:0x004c, B:214:0x0053, B:216:0x005d, B:218:0x0067, B:219:0x006e, B:220:0x0072, B:222:0x0076, B:224:0x007a, B:226:0x0083, B:228:0x00a6, B:230:0x00bd, B:232:0x00c5, B:233:0x00c8, B:235:0x00d2, B:236:0x00d7, B:237:0x00dd, B:238:0x00e1, B:240:0x00e5, B:242:0x00f5, B:332:0x034b, B:243:0x00fd, B:245:0x0101, B:246:0x0109, B:248:0x010d, B:250:0x0114, B:252:0x012d, B:344:0x03b6, B:346:0x03c0, B:347:0x03c7, B:349:0x03cb, B:249:0x0110, B:253:0x013e, B:255:0x014a, B:256:0x0150, B:258:0x0156, B:259:0x015c, B:261:0x016a, B:262:0x0173, B:264:0x0179, B:266:0x017d, B:268:0x018c, B:270:0x0190, B:272:0x01a9, B:359:0x0442, B:273:0x01af, B:275:0x01bb, B:276:0x01c1, B:278:0x01c7, B:280:0x01d7, B:282:0x01fa, B:283:0x01ff, B:285:0x020b, B:287:0x0211, B:289:0x021e, B:354:0x0429, B:290:0x0226, B:292:0x0234, B:293:0x023c, B:295:0x0249, B:296:0x0251, B:298:0x025f, B:299:0x0267, B:301:0x0275, B:303:0x0279, B:305:0x028d, B:307:0x02a0, B:309:0x02a4, B:310:0x02b7, B:312:0x02bf, B:313:0x02c5, B:315:0x02d1, B:316:0x02d7, B:318:0x02e3, B:320:0x02f2, B:321:0x0309, B:323:0x030f, B:325:0x0317, B:326:0x0323, B:329:0x032a, B:331:0x0345, B:334:0x034f, B:336:0x0357, B:337:0x035e, B:339:0x0389, B:341:0x0390, B:343:0x03a7, B:340:0x038c, B:351:0x041b, B:353:0x0423, B:356:0x042d, B:358:0x043e, B:360:0x0446, B:361:0x0451, B:364:0x0458, B:366:0x046a, B:367:0x046d, B:369:0x0475, B:371:0x047b, B:373:0x0492, B:375:0x049b), top: B:387:0x0005, inners: #0, #1, #2, #4, #5, #6, #7 }] */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        QQJ qqj;
        QQJ c51658OxB;
        CancellationException cancellationExceptionA18;
        C51784P2p c51784P2pA01;
        R7O r7o;
        QQJ qqj2;
        InterfaceC56101Rvr p3p;
        QPv qPv;
        SurfaceTexture surfaceTexture;
        int i;
        int i2;
        int i3;
        QQJ c51659OxC;
        C51784P2p c51784P2pA012;
        QQJ qqj3;
        CancellationException cancellationExceptionA182;
        CancellationException cancellationExceptionA183;
        int i4;
        int i5;
        View view;
        int i6;
        R7P r7p;
        CancellationException cancellationException;
        int i7 = message.what;
        try {
            Object obj = message.obj;
            switch (i7) {
                case 1:
                    R7O r7o2 = this.A03;
                    qqj3 = (QQJ) obj;
                    C53995QlD c53995QlD = this.A01;
                    QPv qPv2 = r7o2.A0C;
                    boolean zA1W = C18O.A1W(r7o2.A07, EnumC174368Cd.FRONT);
                    if (qPv2.A00.A02.get() > 0) {
                        cancellationExceptionA182 = new CancellationException("Warm camera cancelled");
                        qqj3.A05(cancellationExceptionA182);
                        return true;
                    }
                    qPv2.A02.DLP(c53995QlD, qPv2.A04, zA1W ? 1 : 0);
                    qqj3.A04(null);
                    return true;
                case 2:
                    R7O r7o3 = this.A03;
                    QQJ qqj4 = (QQJ) obj;
                    if (r7o3.A04 == null) {
                        r7o3.A04 = new C90U(r7o3, qqj4, 1);
                    }
                    QPv qPv3 = r7o3.A0C;
                    boolean zA1W2 = C18O.A1W(r7o3.A07, EnumC174368Cd.FRONT);
                    R7P r7p2 = qPv3.A00;
                    if (r7p2.A02.get() > 0) {
                        cancellationException = new CancellationException("Open camera cancelled");
                    } else {
                        if (!r7p2.A05 || !r7p2.A06) {
                            qPv3.A02.CfI(new C51658OxB(qqj4, qPv3, 2), qPv3.A04, zA1W2 ? 1 : 0);
                            r7p2.A00(null);
                            r7p2.A04 = UUID.randomUUID();
                            r7p2.A00 = r7o3;
                            r7p2.A05 = true;
                            r7p2.A06 = true;
                            r7p2.A01.A5r(r7p2);
                            return true;
                        }
                        cancellationException = new CancellationException("Camera already open/opening");
                    }
                    qqj4.A05(cancellationException);
                    return true;
                case 3:
                    R7O r7o4 = this.A03;
                    QQJ qqj5 = (QQJ) obj;
                    r7o4.A01 = null;
                    r7o4.A0D = null;
                    r7o4.A08 = null;
                    r7o4.A0G = null;
                    r7o4.A04 = null;
                    QPv qPv4 = r7o4.A0C;
                    if (QPv.A00(qPv4) && qPv4.A02.BaU()) {
                        r7o4.A02();
                    } else {
                        r7o4.A02 = null;
                    }
                    QPv qPv5 = r7o4.A0C;
                    R7P r7p3 = qPv5.A00;
                    if (r7p3.A01()) {
                        qPv5.A02.AOd(qqj5);
                    } else {
                        QQJ.A02(qqj5);
                    }
                    r7p3.A02.decrementAndGet();
                    return true;
                case 4:
                    Object[] objArr = (Object[]) obj;
                    r7o = this.A03;
                    C53568QOk c53568QOk = (C53568QOk) objArr[0];
                    qqj2 = (QQJ) objArr[1];
                    if (r7o.A08 == null) {
                        c51784P2pA012 = C51784P2p.A01("OutputSurface is null");
                    } else {
                        if (r7o.A0G != null) {
                            r7o.A03 = c53568QOk;
                            Map mapEmptyMap = c53568QOk != null ? c53568QOk.A0C : Collections.emptyMap();
                            Map map = C54488R7v.A01;
                            p3p = new P3P(r7o.A0E, r7o.A0G, A00(mapEmptyMap));
                            qPv = r7o.A0C;
                            boolean zA1W3 = C18O.A1W(r7o.A07, EnumC174368Cd.FRONT);
                            C207269sa c207269sa = r7o.A08;
                            surfaceTexture = c207269sa.A02;
                            i = c207269sa.A01;
                            i2 = c207269sa.A00;
                            i3 = r7o.A00;
                            c51659OxC = new C51659OxC(c53568QOk, r7o, qqj2, 0);
                            i6 = zA1W3;
                            r7p = qPv.A00;
                            if (r7p.A02.get() <= 0) {
                                cancellationExceptionA183 = new CancellationException("Start camera preview cancelled");
                                c51659OxC.A05(cancellationExceptionA183);
                                return true;
                            }
                            InterfaceC56020RuQ interfaceC56020RuQ = qPv.A03;
                            QPx qPxA00 = QPx.A00(interfaceC56020RuQ, null, i, i2, true);
                            qPxA00.A04 = false;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            InterfaceC56033Ruf interfaceC56033Ruf = qPv.A02;
                            interfaceC56033Ruf.AHl(qPv.A01, new C51660OxD(qPv, c51659OxC, i, i2), p3p, qPxA00, qPv.A04, i6, 0);
                            interfaceC56020RuQ.CRf(surfaceTexture, i, i2);
                            interfaceC56033Ruf.CIj((360 - (i3 * 90)) % HeraHostSharedImplKt.DEFAULT_RECV_VIDEO_INIT_WIDTH);
                            r7p.A00(null);
                            r7p.A04 = UUID.randomUUID();
                            r7p.A00 = r7o;
                            r7p.A05 = true;
                            r7p.A06 = true;
                            r7p.A01.A5r(r7p);
                            return true;
                        }
                        c51784P2pA012 = C51784P2p.A01("SizeSetter is null");
                    }
                    qqj2.A03(c51784P2pA012);
                    return true;
                case 5:
                    qqj3 = (QQJ) obj;
                    QPv qPv6 = this.A03.A0C;
                    if (QPv.A00(qPv6)) {
                        try {
                            qPv6.A02.Cgm(qqj3);
                            return true;
                        } catch (C55179Rbs unused) {
                            cancellationExceptionA182 = AbstractC50865Og0.A18();
                        }
                    } else {
                        cancellationExceptionA182 = AbstractC50865Og0.A18();
                    }
                    qqj3.A05(cancellationExceptionA182);
                    return true;
                case 6:
                    Object[] objArr2 = (Object[]) obj;
                    R7O r7o5 = this.A03;
                    C53568QOk c53568QOk2 = (C53568QOk) objArr2[0];
                    InterfaceC22295AjI interfaceC22295AjI = (InterfaceC22295AjI) objArr2[1];
                    if (c53568QOk2 == null) {
                        interfaceC22295AjI.BtW(C51784P2p.A01("CaptureSettings is null"));
                    }
                    if (c53568QOk2.A03 != PeY.A05 || (view = c53568QOk2.A01) == null) {
                        R7O.A00(c53568QOk2, interfaceC22295AjI, r7o5);
                        return true;
                    }
                    C8FP c8fp = r7o5.A05;
                    c8fp.A00 = view;
                    c8fp.A03(new C54350R1x(c53568QOk2, interfaceC22295AjI, r7o5), 2000);
                    return true;
                case 7:
                    Object[] objArr3 = (Object[]) obj;
                    R7O r7o6 = this.A03;
                    File file = (File) objArr3[0];
                    InterfaceC22157Agl interfaceC22157Agl = (InterfaceC22157Agl) objArr3[1];
                    QPv qPv7 = r7o6.A0C;
                    c51658OxB = new P3T(interfaceC22157Agl, r7o6, 0);
                    if (QPv.A00(qPv7)) {
                        try {
                            qPv7.A02.DCy(new C51658OxB(c51658OxB, qPv7, 3), file);
                            return true;
                        } catch (C55179Rbs unused2) {
                            cancellationExceptionA18 = AbstractC50865Og0.A18();
                        }
                    } else {
                        cancellationExceptionA18 = AbstractC50865Og0.A18();
                    }
                    c51658OxB.A05(cancellationExceptionA18);
                    return true;
                case 8:
                    this.A03.A02();
                    return true;
                case 9:
                    Object[] objArr4 = (Object[]) obj;
                    this.A03.A03((C53568QOk) objArr4[0], (QQJ) objArr4[1]);
                    return true;
                case 10:
                    Object[] objArr5 = (Object[]) obj;
                    R7O r7o7 = this.A03;
                    float[] fArr = {((Float) objArr5[0]).floatValue(), ((Float) objArr5[1]).floatValue()};
                    QPv qPv8 = r7o7.A0C;
                    if (QPv.A00(qPv8)) {
                        qPv8.A02.Bi6(fArr);
                    }
                    int i8 = (int) fArr[0];
                    int i9 = (int) fArr[1];
                    if (QPv.A00(qPv8)) {
                        qPv8.A02.AV9(i8, i9);
                        return true;
                    }
                    return true;
                case 11:
                    qqj = (QQJ) obj;
                    QPv qPv9 = this.A03.A0C;
                    if (QPv.A00(qPv9)) {
                        try {
                            qPv9.A02.Bek(new P3R(1), false, false);
                            qqj.A04(null);
                            return true;
                        } catch (C55179Rbs unused3) {
                            c51784P2pA01 = C51784P2p.A01("Lock camera focus cancelled.");
                        }
                    } else {
                        c51784P2pA01 = C51784P2p.A01("Lock camera focus cancelled.");
                    }
                    qqj.A03(c51784P2pA01);
                    return true;
                case 12:
                    qqj = (QQJ) obj;
                    QPv qPv10 = this.A03.A0C;
                    if (QPv.A00(qPv10)) {
                        try {
                            qPv10.A02.DGc(new P3R(1), false, false);
                            qqj.A04(null);
                            return true;
                        } catch (C55179Rbs unused4) {
                            c51784P2pA01 = C51784P2p.A01("Unlock camera focus cancelled.");
                        }
                    } else {
                        c51784P2pA01 = C51784P2p.A01("Unlock camera focus cancelled.");
                    }
                    qqj.A03(c51784P2pA01);
                    return true;
                case 13:
                    Object[] objArr6 = (Object[]) obj;
                    R7O r7o8 = this.A03;
                    C208939wQ c208939wQ = (C208939wQ) objArr6[0];
                    QQJ qqj6 = (QQJ) objArr6[1];
                    if (c208939wQ != null && (i5 = c208939wQ.A00) > 0) {
                        C53735QZy c53735QZy = new C53735QZy();
                        C53735QZy.A00(AbstractC53883Qhv.A0L, c53735QZy, i5);
                        r7o8.A0C.A02(qqj6, c53735QZy.A01());
                        return true;
                    }
                    return true;
                case 14:
                    Object[] objArr7 = (Object[]) obj;
                    R7O r7o9 = this.A03;
                    C208939wQ c208939wQ2 = (C208939wQ) objArr7[0];
                    c51659OxC = (QQJ) objArr7[1];
                    C51795P3a c51795P3a = new C51795P3a(r7o9, 1);
                    if (c208939wQ2 != null && (i4 = c208939wQ2.A00) > 0) {
                        C53735QZy c53735QZy2 = new C53735QZy();
                        C53735QZy.A00(AbstractC53883Qhv.A0L, c53735QZy2, i4);
                        r7o9.A0C.A02(c51795P3a, c53735QZy2.A01());
                    }
                    QPv qPv11 = r7o9.A0C;
                    if (QPv.A00(qPv11)) {
                        try {
                            qPv11.A02.Bek(new C51658OxB(c51659OxC, qPv11, 5), true, true);
                            return true;
                        } catch (C55179Rbs unused5) {
                            cancellationExceptionA183 = AbstractC50865Og0.A18();
                        }
                    } else {
                        cancellationExceptionA183 = AbstractC50865Og0.A18();
                    }
                    c51659OxC.A05(cancellationExceptionA183);
                    return true;
                case 15:
                    R7O r7o10 = this.A03;
                    qqj3 = (QQJ) obj;
                    QPv qPv12 = r7o10.A0C;
                    QYE qyeA01 = qPv12.A01();
                    if (qyeA01 != null) {
                        Integer num = (Integer) qyeA01.A02(QYE.A02);
                        if (num.intValue() != -1) {
                            C53735QZy c53735QZy3 = new C53735QZy();
                            c53735QZy3.A02(AbstractC53883Qhv.A0L, num);
                            qPv12.A02(new C51795P3a(r7o10, 2), c53735QZy3.A01());
                        }
                    }
                    if (QPv.A00(qPv12)) {
                        try {
                            qPv12.A02.DGc(new C51658OxB(qqj3, qPv12, 6), true, true);
                            return true;
                        } catch (C55179Rbs unused6) {
                            cancellationExceptionA182 = AbstractC50865Og0.A18();
                        }
                    } else {
                        cancellationExceptionA182 = AbstractC50865Og0.A18();
                    }
                    qqj3.A05(cancellationExceptionA182);
                    return true;
                case 16:
                    Object[] objArr8 = (Object[]) obj;
                    r7o = this.A03;
                    C208129uN c208129uN = (C208129uN) objArr8[0];
                    C53568QOk c53568QOk3 = (C53568QOk) objArr8[1];
                    qqj2 = (QQJ) objArr8[2];
                    r7o.A09 = c208129uN;
                    r7o.A03 = c53568QOk3;
                    C207269sa c207269sa2 = c208129uN.A08;
                    r7o.A08 = c207269sa2;
                    if (c207269sa2 == null) {
                        c51784P2pA012 = C51784P2p.A01("Output surface is null");
                        qqj2.A03(c51784P2pA012);
                        return true;
                    }
                    r7o.A00 = c208129uN.A05;
                    if (r7o.A04 == null) {
                        r7o.A04 = new C90U(r7o, qqj2, 2);
                    }
                    int i10 = c208129uN.A04;
                    int i11 = c208129uN.A03;
                    int i12 = c208129uN.A01;
                    int i13 = c208129uN.A00;
                    int i14 = c208129uN.A07;
                    int i15 = c208129uN.A06;
                    int i16 = c208129uN.A02;
                    C174348Cb c174348Cb = r7o.A0E;
                    R80 r80 = new R80();
                    r80.A04 = i10;
                    r80.A03 = i11;
                    r80.A02 = i12;
                    r80.A00 = i13;
                    r80.A06 = i14;
                    r80.A05 = i15;
                    r80.A01 = i16;
                    r80.A07 = c174348Cb;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    r7o.A0G = r80;
                    Map mapEmptyMap2 = c53568QOk3 != null ? c53568QOk3.A0C : Collections.emptyMap();
                    Map map2 = C54488R7v.A01;
                    p3p = new P3P(c174348Cb, r7o.A0G, A00(mapEmptyMap2));
                    qPv = r7o.A0C;
                    boolean zA1W4 = C18O.A1W(r7o.A07, EnumC174368Cd.FRONT);
                    C207269sa c207269sa3 = r7o.A08;
                    surfaceTexture = c207269sa3.A02;
                    i = c207269sa3.A01;
                    i2 = c207269sa3.A00;
                    i3 = r7o.A00;
                    c51659OxC = new C51659OxC(c53568QOk3, r7o, qqj2, 1);
                    i6 = zA1W4;
                    r7p = qPv.A00;
                    if (r7p.A02.get() <= 0) {
                    }
                    break;
                case 17:
                    R7O r7o11 = this.A03;
                    qqj = (QQJ) obj;
                    C207269sa c207269sa4 = r7o11.A08;
                    if (c207269sa4 == null) {
                        c51784P2pA01 = C51784P2p.A01("Output surface is null");
                        qqj.A03(c51784P2pA01);
                        return true;
                    }
                    c51658OxB = new C51658OxB(qqj, r7o11, 1);
                    QPv qPv13 = r7o11.A0C;
                    int i17 = c207269sa4.A01;
                    int i18 = c207269sa4.A00;
                    if (QPv.A00(qPv13)) {
                        try {
                            qPv13.A02.DEQ(new C51660OxD(qPv13, c51658OxB, i17, i18));
                            return true;
                        } catch (C55179Rbs unused7) {
                            cancellationExceptionA18 = AbstractC50865Og0.A18();
                        }
                    } else {
                        cancellationExceptionA18 = AbstractC50865Og0.A18();
                    }
                    c51658OxB.A05(cancellationExceptionA18);
                    return true;
                case 18:
                    InterfaceC21928Acm interfaceC21928Acm = (InterfaceC21928Acm) obj;
                    R7W r7w = this.A03.A0B;
                    C8F9 c8f9 = r7w.A01.A00;
                    if (!c8f9.A00.contains(interfaceC21928Acm)) {
                        c8f9.A01(interfaceC21928Acm);
                    }
                    QPv qPv14 = r7w.A00;
                    if (QPv.A00(qPv14)) {
                        qPv14.A00.A00(r7w);
                        return true;
                    }
                    return true;
                case 19:
                    R7W r7w2 = this.A03.A0B;
                    C8FT c8ft = r7w2.A01;
                    c8ft.A00.A02((InterfaceC21928Acm) obj);
                    if (c8ft.A00.A00.isEmpty()) {
                        QPv qPv15 = r7w2.A00;
                        if (QPv.A00(qPv15)) {
                            qPv15.A00.A00(null);
                            return true;
                        }
                    }
                    return true;
                default:
                    throw AbstractC50864Ofz.A11("Unknown message:", i7);
            }
        } catch (Throwable th) {
            this.A01.A01.BfI(C51784P2p.A02(th), "camera_error", "FbCameraDeviceWrapper", "low", AbstractC10760Rg.A0V("Failure handling the message:", i7), null, AbstractC165607oQ.A06(this));
            return true;
        }
    }

    @Override // p000X.InterfaceC22263Aij
    public boolean isOpen() {
        return QPv.A00(this.A03.A0C);
    }
}
