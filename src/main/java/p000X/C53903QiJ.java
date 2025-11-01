package p000X;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.QiJ */
/* loaded from: classes10.dex */
public final class C53903QiJ {
    public int A00;
    public Context A01;
    public Bitmap.CompressFormat A02;
    public C53917Qif A03;
    public C54014Qlp A04;
    public InterfaceC56077RvR A05;
    public C53926Qj3 A06;
    public InterfaceC55875RrU A07;
    public InterfaceC55726RnR A08;
    public InterfaceC55877RrW A09;
    public InterfaceC55918RsM A0A;
    public C54094Qom A0B;
    public QPb A0C;
    public QZ6 A0D;
    public InterfaceC55735Rna A0E;
    public C54578RBn A0F;
    public QJA A0G;
    public Boolean A0H;
    public HashMap A0I;
    public List A0J;
    public AtomicBoolean A0K;
    public boolean A0L;

    public static HashMap A00() {
        HashMap map = new HashMap();
        map.put("thumbnail_extraction_api_version", ConstantsKt.CAMERA_ID_BACK);
        return map;
    }

    private final void A01(long j, Throwable th) {
        QJA qja = this.A0G;
        if (qja != null) {
            Throwable exc = th instanceof Exception ? th : new Exception(th);
            C18960nH.A0H(AbstractC22351AkC.A00(426), "Frame extraction failed", exc);
            qja.A00.invoke(exc);
        }
        InterfaceC55970RtT interfaceC55970RtT = this.A0D.A0B;
        if (interfaceC55970RtT != null) {
            if ((th instanceof ExecutionException) && th.getCause() != null) {
                th = th.getCause();
                C24750yX.A0K(th, "null cannot be cast to non-null type kotlin.Throwable");
            }
            C53926Qj3 c53926Qj3 = new C53926Qj3();
            c53926Qj3.A05 = j;
            C24750yX.A0G(th, 1);
            interfaceC55970RtT.C3p(c53926Qj3, new C52313PkT(th));
        }
        this.A0H = C18N.A0g();
    }

    /* JADX WARN: Code restructure failed: missing block: B:284:0x02cb, code lost:
    
        throw p000X.AnonymousClass001.A0P("Required value was null.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:287:0x02cf, code lost:
    
        r2 = r47.A0D.A0B;
     */
    /* JADX WARN: Code restructure failed: missing block: B:288:0x02d3, code lost:
    
        if (r2 == null) goto L290;
     */
    /* JADX WARN: Code restructure failed: missing block: B:289:0x02d5, code lost:
    
        r2.Bwa(r47.A0J);
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x02dc, code lost:
    
        if (r47.A0H != null) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:292:0x02de, code lost:
    
        r47.A0H = p000X.AnonymousClass001.A0K();
     */
    /* JADX WARN: Removed duplicated region for block: B:280:0x02ba A[Catch: all -> 0x02cc, TryCatch #6 {all -> 0x02cc, blocks: (B:220:0x0186, B:222:0x018f, B:223:0x0199, B:224:0x019d, B:226:0x01a3, B:228:0x01af, B:229:0x01b4, B:231:0x01c4, B:232:0x01ce, B:234:0x01d6, B:236:0x01de, B:237:0x01e8, B:238:0x01ec, B:241:0x01f1, B:244:0x01f9, B:282:0x02c2, B:284:0x02cb, B:245:0x01fe, B:247:0x0203, B:249:0x0207, B:283:0x02c7, B:251:0x020b, B:253:0x020f, B:255:0x0213, B:256:0x0217, B:258:0x021f, B:260:0x0225, B:261:0x0229, B:280:0x02ba, B:281:0x02bd, B:264:0x023f, B:266:0x0255, B:268:0x0267, B:270:0x02a3, B:271:0x02a7, B:269:0x029e, B:278:0x02b5, B:275:0x02af, B:276:0x02b3, B:274:0x02aa), top: B:336:0x0186, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x02bd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:361:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A02(C53903QiJ c53903QiJ, List list) throws C52313PkT {
        long j;
        HashMap mapA00;
        String str;
        HashMap mapA002;
        String str2;
        C54578RBn c54578RBn;
        InterfaceC56024RuU interfaceC56024RuU;
        IllegalStateException illegalStateExceptionA0P;
        c53903QiJ.A0H = null;
        c53903QiJ.A0I = AnonymousClass001.A0w();
        QSX qsx = c53903QiJ.A0D.A0E;
        boolean zA16 = qsx.A16();
        boolean zA1H = qsx.A1H();
        HashMap mapA0w = AnonymousClass001.A0w();
        long jNanoTime = System.nanoTime();
        C54014Qlp c54014Qlp = c53903QiJ.A04;
        if (c54014Qlp != null) {
            C54014Qlp.A01(c54014Qlp, "media_player_thumbnail_extraction_started", A00());
        }
        C0VB.A01(list);
        try {
            if (!c53903QiJ.A0L) {
                Context context = c53903QiJ.A01;
                InterfaceC56077RvR interfaceC56077RvR = c53903QiJ.A05;
                InterfaceC55918RsM interfaceC55918RsM = c53903QiJ.A0A;
                InterfaceC55726RnR interfaceC55726RnR = c53903QiJ.A08;
                InterfaceC55877RrW interfaceC55877RrW = c53903QiJ.A09;
                C54583RBs c54583RBs = new C54583RBs();
                QZ6 qz6 = c53903QiJ.A0D;
                C53917Qif c53917Qif = c53903QiJ.A03;
                QZ6 qz6A00 = QZ6.A00(new C53913QiV(context, c53917Qif, null, interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW, interfaceC55918RsM, c54583RBs, qz6, AnonymousClass001.A0F(context.getCacheDir(), "transcodeCache"), C0RG.A00).A02(null, c53903QiJ.A0D.A0E.A0t()), c53903QiJ.A0D);
                c53903QiJ.A0D = qz6A00;
                try {
                    InterfaceC55826RqM interfaceC55826RqMAJN = c53903QiJ.A0E.AJN(c53903QiJ.A0D.A0C, AbstractC54083QoE.A0C(qz6A00));
                    if (!(interfaceC55826RqMAJN instanceof C54579RBo)) {
                        throw new C52313PkT("Incompatible transcoder");
                    }
                    c53903QiJ.A0F = new C54578RBn((C54579RBo) interfaceC55826RqMAJN);
                    C53734QZx c53734QZx = c53903QiJ.A0D.A0A;
                    if (c53734QZx == null) {
                        throw AnonymousClass001.A0P("mediaTranscodeParams should not be null");
                    }
                    QPb qPb = c53903QiJ.A0C;
                    qPb.A01(c53734QZx.A0C, c53734QZx.A0A);
                    C54578RBn c54578RBn2 = c53903QiJ.A0F;
                    if (c54578RBn2 == null) {
                        throw AnonymousClass001.A0O();
                    }
                    Surface surface = qPb.A00;
                    if (surface == null) {
                        throw new C52313PkT("Surface is not created");
                    }
                    c54578RBn2.A00(context, surface, c53734QZx, null, c53903QiJ.A0D.A0E);
                    AbstractC54086QoK.A09(AnonymousClass001.A1S(c53903QiJ.A0D.A0C), "Input should be given as MediaComposition");
                    C53980QkI c53980QkI = new C53980QkI(context, new Q8B(), new RAA(), interfaceC56077RvR, interfaceC55726RnR, interfaceC55877RrW);
                    long j2 = C54094Qom.A0r;
                    c53903QiJ.A0B = new C54094Qom(c53917Qif, null, new C54548RAj(), interfaceC56077RvR, c53903QiJ.A06, new QRI(null, null, null, null, null, null, null, c53903QiJ.A0F), null, c53903QiJ.A0D, interfaceC55826RqMAJN, c53980QkI);
                    c53903QiJ.A0L = true;
                    c53903QiJ.A0H = null;
                } catch (Throwable th) {
                    c53903QiJ.A03();
                    throw th;
                }
            }
            C54094Qom c54094Qom = c53903QiJ.A0B;
            if (c54094Qom == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            C54094Qom.A0F("preparePlayer", new Object[0]);
            c54094Qom.A0P(null, AnonymousClass001.A0x());
            if (!zA1H) {
                c54094Qom.A0Q(C0RG.A0N, ECI.A08(list, 0));
            }
            int size = list.size();
            int i = 0;
            j = -1;
            while (true) {
                if (i >= size) {
                    break;
                }
                try {
                    long jA08 = ECI.A08(list, i);
                    if (c53903QiJ.A0K.get()) {
                        break;
                    }
                    if (zA1H) {
                        try {
                            c54094Qom.A0Q(C0RG.A0N, jA08);
                            C54094Qom c54094Qom2 = c53903QiJ.A0B;
                            if (c54094Qom2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            PfR pfR = PfR.A05;
                            zA1H = false;
                            try {
                                Iterator it = C54094Qom.A04(pfR, c54094Qom2, c54094Qom2.A0p).iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        zA1H = true;
                                        break;
                                    }
                                    String strA0h = AnonymousClass001.A0h(it);
                                    if (!c53903QiJ.A0I.containsKey(strA0h)) {
                                        c53903QiJ.A0I.put(strA0h, null);
                                    }
                                    long jB1w = c54094Qom2.A0L(pfR, strA0h).B1w();
                                    if (c53903QiJ.A0I.get(strA0h) == null) {
                                        c53903QiJ.A0I.put(strA0h, Long.valueOf(jB1w));
                                    } else {
                                        Object obj = c53903QiJ.A0I.get(strA0h);
                                        if (obj == null) {
                                            throw AnonymousClass001.A0P("Required value was null.");
                                        }
                                        if (AnonymousClass001.A07(obj) == jB1w) {
                                            break;
                                        } else {
                                            c53903QiJ.A0I.put(strA0h, Long.valueOf(jB1w));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                mapA0w.put("debug_message", message);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = jA08;
                            try {
                                c53903QiJ.A01(j, th);
                                if (c54014Qlp == null) {
                                    long jA0J = AbstractC50863Ofy.A0J(jNanoTime);
                                    if (AnonymousClass001.A0K().equals(c53903QiJ.A0H)) {
                                        long millis = TimeUnit.NANOSECONDS.toMillis(jA0J);
                                        int size2 = list.size();
                                        mapA00 = A00();
                                        AbstractC44810L6p.A1N("latency_ms", mapA00, millis);
                                        AbstractC44810L6p.A1M("overall_rendered_frames", mapA00, size2);
                                        mapA00.putAll(mapA0w);
                                        str = "media_player_thumbnail_extraction_finished";
                                    } else {
                                        Boolean bool = false;
                                        if (bool.equals(c53903QiJ.A0H) || !c53903QiJ.A0K.get()) {
                                            long millis2 = TimeUnit.NANOSECONDS.toMillis(jA0J);
                                            mapA00 = A00();
                                            AbstractC44810L6p.A1N("latency_ms", mapA00, millis2);
                                            mapA00.putAll(mapA0w);
                                            str = "media_player_thumbnail_extraction_failed";
                                        } else {
                                            long millis3 = TimeUnit.NANOSECONDS.toMillis(jA0J);
                                            mapA00 = A00();
                                            AbstractC44810L6p.A1N("latency_ms", mapA00, millis3);
                                            mapA00.putAll(mapA0w);
                                            str = "media_player_thumbnail_extraction_cancelled";
                                        }
                                    }
                                    C54014Qlp.A01(c54014Qlp, str, mapA00);
                                    return;
                                }
                                return;
                            } catch (Throwable th3) {
                                if (c54014Qlp != null) {
                                    long jA0J2 = AbstractC50863Ofy.A0J(jNanoTime);
                                    if (AnonymousClass001.A0K().equals(c53903QiJ.A0H)) {
                                        long millis4 = TimeUnit.NANOSECONDS.toMillis(jA0J2);
                                        int size3 = list.size();
                                        mapA002 = A00();
                                        AbstractC44810L6p.A1N("latency_ms", mapA002, millis4);
                                        AbstractC44810L6p.A1M("overall_rendered_frames", mapA002, size3);
                                        mapA002.putAll(mapA0w);
                                        str2 = "media_player_thumbnail_extraction_finished";
                                    } else {
                                        Boolean bool2 = false;
                                        if (bool2.equals(c53903QiJ.A0H) || !c53903QiJ.A0K.get()) {
                                            long millis5 = TimeUnit.NANOSECONDS.toMillis(jA0J2);
                                            mapA002 = A00();
                                            AbstractC44810L6p.A1N("latency_ms", mapA002, millis5);
                                            mapA002.putAll(mapA0w);
                                            str2 = "media_player_thumbnail_extraction_failed";
                                        } else {
                                            long millis6 = TimeUnit.NANOSECONDS.toMillis(jA0J2);
                                            mapA002 = A00();
                                            AbstractC44810L6p.A1N("latency_ms", mapA002, millis6);
                                            mapA002.putAll(mapA0w);
                                            str2 = "media_player_thumbnail_extraction_cancelled";
                                        }
                                    }
                                    C54014Qlp.A01(c54014Qlp, str2, mapA002);
                                }
                                throw th3;
                            }
                        }
                    }
                    c54094Qom.A0O(jA08);
                    if (!zA16) {
                        C54578RBn c54578RBn3 = c53903QiJ.A0F;
                        if (c54578RBn3 == null) {
                            break;
                        } else {
                            c54578RBn3.Cpy(jA08);
                        }
                    }
                    Bitmap bitmapCtd = null;
                    try {
                        c54578RBn = c53903QiJ.A0F;
                    } catch (Exception e2) {
                        e = e2;
                    }
                    if (c54578RBn == null || (interfaceC56024RuU = c54578RBn.A00) == null) {
                        IllegalStateException illegalStateExceptionA0P2 = AnonymousClass001.A0P("Required value was null.");
                        throw illegalStateExceptionA0P2;
                    }
                    bitmapCtd = interfaceC56024RuU.Ctd();
                    try {
                        InterfaceC55970RtT interfaceC55970RtT = c53903QiJ.A0D.A0B;
                        QJA qja = c53903QiJ.A0G;
                        if (qja != null) {
                            Bitmap.Config config = bitmapCtd.getConfig();
                            Bitmap bitmapCopy = config != null ? bitmapCtd.copy(config, false) : null;
                            C03G c03g = qja.A01;
                            InterfaceC60214UDw interfaceC60214UDwCvr = ((InterfaceC60214UDw) c03g.element).Cvr(bitmapCopy, i);
                            c03g.element = interfaceC60214UDwCvr;
                            qja.A02.DGA(interfaceC60214UDwCvr);
                        } else if (interfaceC55970RtT != null) {
                            InterfaceC55875RrU interfaceC55875RrU = c53903QiJ.A07;
                            Bitmap.CompressFormat compressFormat = c53903QiJ.A02;
                            File fileALx = interfaceC55875RrU.ALx("frame", AbstractC10760Rg.A0N(compressFormat.name(), '.'));
                            if (fileALx != null) {
                                FileOutputStream fileOutputStreamA0b = AbstractC44810L6p.A0b(fileALx);
                                bitmapCtd.compress(compressFormat, c53903QiJ.A00, fileOutputStreamA0b);
                                fileOutputStreamA0b.close();
                                C53734QZx c53734QZx2 = c53903QiJ.A0D.A0A;
                                if (c53734QZx2 != null) {
                                    C53774Qan c53774Qan = new C53774Qan(null, new C53926Qj3(), c53734QZx2, PfR.A04, fileALx, null, -1.0d, c53734QZx2.A0C, c53734QZx2.A0A, -1, -1L, fileALx.length(), -1L, -1L, jA08, true);
                                    c53903QiJ.A0J.add(c53774Qan);
                                    interfaceC55970RtT.CSq(c53774Qan);
                                } else {
                                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                                }
                            } else {
                                illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                            }
                            throw illegalStateExceptionA0P;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        c53903QiJ.A01(jA08, e);
                        if (bitmapCtd == null) {
                        }
                        i++;
                        j = jA08;
                    }
                    if (bitmapCtd == null) {
                        bitmapCtd.recycle();
                    }
                    i++;
                    j = jA08;
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            j = -1;
            c53903QiJ.A01(j, th);
            if (c54014Qlp == null) {
            }
        }
    }

    public final void A03() throws Throwable {
        QZR qzr = new QZR();
        C54578RBn c54578RBn = this.A0F;
        if (c54578RBn != null) {
            try {
                c54578RBn.AUb();
            } catch (Throwable th) {
                QZR.A00(qzr, th);
            }
        }
        try {
            this.A0C.A00();
            this.A0I.clear();
        } catch (Throwable th2) {
            QZR.A00(qzr, th2);
        }
        try {
            C54094Qom c54094Qom = this.A0B;
            if (c54094Qom != null) {
                c54094Qom.A0N();
            }
        } catch (Throwable th3) {
            QZR.A00(qzr, th3);
        }
        qzr.A02();
    }
}
