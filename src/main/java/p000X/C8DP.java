package p000X;

import android.graphics.RectF;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Pair;
import android.view.Surface;
import com.facebook.tigon.tigonhuc.HucClient;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.8DP */
/* loaded from: classes5.dex */
public final class C8DP implements InterfaceC22161Agp, InterfaceC55638Rm1 {
    public final Handler A00;
    public final HandlerThread A01;
    public final C8D7 A02;
    public final C8DR A03;
    public final InterfaceC56158Rwx A04;
    public final Object A05 = new Object();
    public final WeakReference A06;
    public final boolean A07;
    public volatile boolean A08;

    public C8DP(HandlerThread handlerThread, C8D6 c8d6, final C174348Cb c174348Cb, C8D7 c8d7, C8DD c8dd, C8D3 c8d3, C8DN c8dn, InterfaceC56158Rwx interfaceC56158Rwx, C8D8 c8d8, List list, int i, boolean z) {
        this.A06 = new WeakReference(c8d6);
        this.A04 = interfaceC56158Rwx;
        this.A02 = c8d7;
        this.A03 = new C8DR(c174348Cb, c8d7, c8dd, this, this, c8d3, this, new InterfaceC22088AfV(c174348Cb, this) { // from class: X.8DQ
            public C174348Cb A00;
            public final /* synthetic */ C8DP A01;

            {
                this.A01 = this;
                this.A00 = c174348Cb;
            }

            @Override // p000X.InterfaceC22088AfV
            public void DEL(Surface surface, InterfaceC22252AiY interfaceC22252AiY) {
                C8DP.A01(this.A01, new Object[]{interfaceC22252AiY, surface}, 10);
            }

            @Override // p000X.InterfaceC22088AfV
            public void DEM(InterfaceC22252AiY interfaceC22252AiY) {
                C8DP c8dp = this.A01;
                C8DR c8dr = c8dp.A03;
                synchronized (interfaceC22252AiY) {
                    c8dr.A0f.add(interfaceC22252AiY);
                }
                C8DP.A00(c8dp, interfaceC22252AiY, 11);
            }
        }, this, c8dn, interfaceC56158Rwx, c8d8, list, i);
        this.A01 = handlerThread;
        this.A07 = z;
        if (z) {
            handlerThread.start();
        }
        this.A00 = new Handler(handlerThread.getLooper(), new Handler.Callback() { // from class: X.8Dg
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:223:0x04b1 A[Catch: Exception -> 0x04b5, TryCatch #4 {Exception -> 0x04b5, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x0018, B:10:0x0020, B:11:0x0024, B:12:0x0027, B:13:0x0032, B:14:0x0033, B:15:0x003f, B:35:0x0099, B:36:0x009d, B:200:0x0437, B:42:0x00aa, B:44:0x00ba, B:45:0x00be, B:46:0x00c0, B:202:0x0439, B:203:0x043a, B:205:0x0457, B:206:0x045a, B:208:0x045e, B:209:0x0461, B:210:0x0476, B:212:0x047c, B:214:0x0489, B:215:0x0494, B:216:0x0498, B:218:0x049c, B:219:0x04a1, B:221:0x04aa, B:51:0x00cb, B:53:0x00e4, B:54:0x00fe, B:55:0x0106, B:56:0x0108, B:63:0x0113, B:64:0x0115, B:71:0x0120, B:72:0x0129, B:74:0x0137, B:76:0x013f, B:78:0x0143, B:82:0x014d, B:84:0x0169, B:86:0x016d, B:94:0x019d, B:96:0x01a1, B:98:0x01a5, B:100:0x01a9, B:101:0x01b0, B:103:0x01ba, B:105:0x01c8, B:106:0x01cb, B:108:0x01cf, B:88:0x0171, B:91:0x017b, B:93:0x018e, B:81:0x0149, B:109:0x01d4, B:110:0x01db, B:111:0x01e6, B:113:0x01f9, B:115:0x0209, B:117:0x0230, B:118:0x023c, B:120:0x0244, B:122:0x025c, B:128:0x0271, B:123:0x025f, B:125:0x0267, B:126:0x026b, B:130:0x0285, B:131:0x0293, B:136:0x029e, B:137:0x02aa, B:138:0x02b3, B:139:0x02bc, B:140:0x02c5, B:141:0x02ce, B:143:0x02dd, B:144:0x02e5, B:146:0x02ed, B:147:0x02f6, B:149:0x0302, B:151:0x031a, B:152:0x031f, B:154:0x0333, B:156:0x0343, B:157:0x0348, B:159:0x0354, B:160:0x035a, B:162:0x0366, B:163:0x0371, B:165:0x0377, B:167:0x0381, B:168:0x0389, B:170:0x0395, B:171:0x039a, B:173:0x03a3, B:174:0x03a7, B:176:0x03ad, B:178:0x03b3, B:180:0x03b9, B:181:0x03c1, B:183:0x03c7, B:184:0x03d1, B:185:0x03db, B:187:0x03e3, B:188:0x03f4, B:189:0x03f8, B:191:0x0404, B:192:0x040b, B:193:0x0415, B:195:0x0419, B:199:0x0432, B:223:0x04b1, B:9:0x001e), top: B:281:0x000a }] */
            /* JADX WARN: Removed duplicated region for block: B:9:0x001e A[Catch: Exception -> 0x04b5, TryCatch #4 {Exception -> 0x04b5, blocks: (B:4:0x000a, B:6:0x0010, B:8:0x0018, B:10:0x0020, B:11:0x0024, B:12:0x0027, B:13:0x0032, B:14:0x0033, B:15:0x003f, B:35:0x0099, B:36:0x009d, B:200:0x0437, B:42:0x00aa, B:44:0x00ba, B:45:0x00be, B:46:0x00c0, B:202:0x0439, B:203:0x043a, B:205:0x0457, B:206:0x045a, B:208:0x045e, B:209:0x0461, B:210:0x0476, B:212:0x047c, B:214:0x0489, B:215:0x0494, B:216:0x0498, B:218:0x049c, B:219:0x04a1, B:221:0x04aa, B:51:0x00cb, B:53:0x00e4, B:54:0x00fe, B:55:0x0106, B:56:0x0108, B:63:0x0113, B:64:0x0115, B:71:0x0120, B:72:0x0129, B:74:0x0137, B:76:0x013f, B:78:0x0143, B:82:0x014d, B:84:0x0169, B:86:0x016d, B:94:0x019d, B:96:0x01a1, B:98:0x01a5, B:100:0x01a9, B:101:0x01b0, B:103:0x01ba, B:105:0x01c8, B:106:0x01cb, B:108:0x01cf, B:88:0x0171, B:91:0x017b, B:93:0x018e, B:81:0x0149, B:109:0x01d4, B:110:0x01db, B:111:0x01e6, B:113:0x01f9, B:115:0x0209, B:117:0x0230, B:118:0x023c, B:120:0x0244, B:122:0x025c, B:128:0x0271, B:123:0x025f, B:125:0x0267, B:126:0x026b, B:130:0x0285, B:131:0x0293, B:136:0x029e, B:137:0x02aa, B:138:0x02b3, B:139:0x02bc, B:140:0x02c5, B:141:0x02ce, B:143:0x02dd, B:144:0x02e5, B:146:0x02ed, B:147:0x02f6, B:149:0x0302, B:151:0x031a, B:152:0x031f, B:154:0x0333, B:156:0x0343, B:157:0x0348, B:159:0x0354, B:160:0x035a, B:162:0x0366, B:163:0x0371, B:165:0x0377, B:167:0x0381, B:168:0x0389, B:170:0x0395, B:171:0x039a, B:173:0x03a3, B:174:0x03a7, B:176:0x03ad, B:178:0x03b3, B:180:0x03b9, B:181:0x03c1, B:183:0x03c7, B:184:0x03d1, B:185:0x03db, B:187:0x03e3, B:188:0x03f4, B:189:0x03f8, B:191:0x0404, B:192:0x040b, B:193:0x0415, B:195:0x0419, B:199:0x0432, B:223:0x04b1, B:9:0x001e), top: B:281:0x000a }] */
            @Override // android.os.Handler.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean handleMessage(Message message) {
                String strA0V;
                C21058A0l c21058A0l;
                Object obj;
                C190688yP c190688yP;
                int i2 = message.what;
                InterfaceC22086AfT interfaceC22086AfT = null;
                if (message.arg1 == 1) {
                    try {
                        Object obj2 = message.obj;
                        if (obj2 instanceof Pair) {
                            Pair pair = (Pair) obj2;
                            Object obj3 = pair.second;
                            if (obj3 instanceof InterfaceC22086AfT) {
                                obj = pair.first;
                                interfaceC22086AfT = (InterfaceC22086AfT) obj3;
                            } else {
                                obj = message.obj;
                            }
                            C8DP c8dp = this.A00;
                            Object obj4 = obj;
                            switch (i2) {
                                case 3:
                                    c8dp.A03.A0I((InterfaceC22222Ahz) obj);
                                    if (interfaceC22086AfT != null) {
                                        interfaceC22086AfT.onSuccess();
                                        return true;
                                    }
                                    break;
                                case 4:
                                    C8DR c8dr = c8dp.A03;
                                    C190688yP c190688yP2 = (C190688yP) c8dr.A0e.get((InterfaceC22256Aic) obj);
                                    if (c190688yP2 != null && c8dr.A06.A00() && (c190688yP = c8dr.A07) != null) {
                                        InterfaceC22256Aic interfaceC22256Aic = c190688yP.A08;
                                        boolean z2 = !(interfaceC22256Aic == null ? false : interfaceC22256Aic.Cq8());
                                        int iAtR = c190688yP2.A08.AtR();
                                        int iAtG = c190688yP2.A08.AtG();
                                        boolean zBXU = c190688yP2.A0C.A01.BXU(77);
                                        if (iAtR != c190688yP2.A02 || iAtG != c190688yP2.A00 || zBXU != c190688yP2.A0B) {
                                            c190688yP2.A02 = iAtR;
                                            c190688yP2.A00 = iAtG;
                                            c190688yP2.A0B = zBXU;
                                            if (iAtG != 0 && iAtR != 0) {
                                                c190688yP2.A03 = c190688yP2.A08.BBH(c190688yP2.A03) / 90;
                                                C190688yP.A00(c190688yP2);
                                                if (!c190688yP2.A0B) {
                                                    C190688yP.A01(c190688yP2, c190688yP2.A08.AtR(), c190688yP2.A08.AtG());
                                                }
                                            }
                                        }
                                        if (c190688yP2.A02 > 0 && c190688yP2.A00 > 0) {
                                            if (c190688yP2.A09 == null) {
                                                c190688yP2.A09 = new C8DF();
                                            }
                                            C8DF c8dfApq = c190688yP2.A08.Apq();
                                            if (c8dfApq.A01 != null) {
                                                C8DF c8df = c190688yP2.A09;
                                                c8df.A03(c8dfApq);
                                                float[] fArr = c190688yP2.A0H;
                                                C24750yX.A0G(fArr, 0);
                                                c8df.A05 = fArr;
                                                if (z2) {
                                                    c190688yP2.A06(c190688yP);
                                                }
                                                InterfaceC22222Ahz interfaceC22222Ahz = c190688yP2.A06;
                                                if (interfaceC22222Ahz != null) {
                                                    interfaceC22222Ahz.onFrameAvailable();
                                                }
                                            }
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 5:
                                    C8DR.A05(c8dp.A03);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 6:
                                    C8DR c8dr2 = c8dp.A03;
                                    c8dr2.A09 = true;
                                    c8dr2.A0A = false;
                                    C8DR.A06(c8dr2);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 7:
                                    Handler handler = c8dp.A00;
                                    handler.removeMessages(3);
                                    handler.removeMessages(4);
                                    C8DR c8dr3 = c8dp.A03;
                                    InterfaceC22256Aic interfaceC22256Aic2 = (InterfaceC22256Aic) obj;
                                    C190688yP c190688yP3 = c8dr3.A07;
                                    if (c190688yP3 != null) {
                                        c8dr3.A0e.remove(c190688yP3.A08);
                                        c8dr3.A07.A03();
                                        c8dr3.A07 = null;
                                    }
                                    if (interfaceC22256Aic2 != null) {
                                        C174348Cb c174348Cb2 = c8dr3.A0H;
                                        C190688yP c190688yP4 = new C190688yP(c174348Cb2, c8dr3.A0K, c8dr3.A0L, c8dr3.A0Q, c8dr3.A0R, interfaceC22256Aic2);
                                        c8dr3.A07 = c190688yP4;
                                        c8dr3.A0e.put(interfaceC22256Aic2, c190688yP4);
                                        C190688yP c190688yP5 = c8dr3.A07;
                                        InterfaceC22222Ahz interfaceC22222Ahz2 = c8dr3.A05;
                                        c190688yP5.A06 = interfaceC22222Ahz2;
                                        interfaceC22222Ahz2.D6K(c190688yP5);
                                        c8dr3.A0P.A00 = interfaceC22256Aic2;
                                        RectF rectF = c8dr3.A03;
                                        if (rectF != null) {
                                            c190688yP5.A04 = new RectF(rectF);
                                            C190688yP.A00(c190688yP5);
                                            c8dr3.A03 = null;
                                        }
                                        if (c8dr3.A06.A00()) {
                                            c8dr3.A07.A05(c8dr3.A0N, c8dr3.A0U, c8dr3.A01);
                                            C8DR.A07(c8dr3);
                                            if (c174348Cb2.A01.BXU(77)) {
                                                C8DR.A04(c8dr3);
                                            } else {
                                                InterfaceC22160Ago interfaceC22160Ago = c8dr3.A07.A0D;
                                                c8dr3.A0J.A03(interfaceC22160Ago.Ah3(), interfaceC22160Ago.Ah1());
                                            }
                                        }
                                    }
                                    InterfaceC56158Rwx interfaceC56158Rwx2 = c8dr3.A0X;
                                    InterfaceC22238AiI interfaceC22238AiIAdl = interfaceC56158Rwx2.Adl();
                                    interfaceC22238AiIAdl.Cxw(interfaceC22256Aic2 != null ? interfaceC22256Aic2.Ax5() : null);
                                    interfaceC22238AiIAdl.Cxx(interfaceC22256Aic2 != null ? AbstractC10760Rg.A0B(interfaceC22256Aic2.AtR(), interfaceC22256Aic2.AtG(), "x") : null);
                                    interfaceC56158Rwx2.Bg6(interfaceC22256Aic2 != null ? "media_pipeline_add_input" : "media_pipeline_remove_input", "RenderThreadManager", null, AbstractC165607oQ.A06(c8dr3));
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 8:
                                    c8dp.A03.A0K((List) obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 9:
                                    c8dp.A03.A0L((List) obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 10:
                                    Object[] objArr = (Object[]) obj;
                                    C8DR c8dr4 = c8dp.A03;
                                    InterfaceC22252AiY interfaceC22252AiY = (InterfaceC22252AiY) objArr[0];
                                    Surface surface = (Surface) objArr[1];
                                    synchronized (interfaceC22252AiY) {
                                        try {
                                            if (!c8dr4.A06.A01() && !c8dr4.A0f.contains(interfaceC22252AiY)) {
                                                try {
                                                    if (surface.isValid()) {
                                                        C8DR.A03(surface, c8dr4, interfaceC22252AiY);
                                                    }
                                                } catch (C55182Rc2 e) {
                                                    C9TT c9tt = new C9TT(e.getMessage(), e, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                                                    HashMap map = new HashMap(1);
                                                    map.put("output", interfaceC22252AiY.Ax5());
                                                    C8DR.A09(c8dr4, c9tt, "RenderThreadManager::outputSurfaceCreated", map);
                                                    if (e.mLastErrorCode != 12291 || !c8dr4.A09) {
                                                        throw e;
                                                    }
                                                    c8dr4.A0X.DBO("MediaPipeline::outputSurfaceCreated", e, true);
                                                    c8dr4.A09 = false;
                                                    C8DR.A05(c8dr4);
                                                    C8DR.A06(c8dr4);
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 11:
                                    C8DR c8dr5 = c8dp.A03;
                                    InterfaceC22252AiY interfaceC22252AiY2 = (InterfaceC22252AiY) obj;
                                    synchronized (c8dr5) {
                                        if (interfaceC22252AiY2 != null) {
                                            try {
                                                c8dr5.A0f.remove(interfaceC22252AiY2);
                                            } catch (Throwable th2) {
                                                throw th2;
                                            }
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 12:
                                    c8dp.A03.A0J((C1921093p) obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 13:
                                case 16:
                                case 17:
                                case 18:
                                case 20:
                                default:
                                    throw new AWK(AbstractC10760Rg.A0V("unknown msg ", i2));
                                case 14:
                                    C8DR c8dr6 = c8dp.A03;
                                    if (AbstractC165607oQ.A01(c8dr6.A00, 1.0f) >= Float.MIN_NORMAL) {
                                        c8dr6.A00 = 1.0f;
                                        c8dr6.A0B = true;
                                    }
                                    C8DZ c8dz = c8dr6.A06;
                                    synchronized (c8dz) {
                                        try {
                                            c8dz.A00 = C0RG.A00;
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                    c8dr6.A0M(AnonymousClass001.A0t());
                                    c8dr6.A0X.Bg6("media_pipeline_stop", "RenderThreadManager", null, AbstractC165607oQ.A06(c8dr6));
                                    C8D7 c8d72 = c8dr6.A0I;
                                    c8d72.A05 = false;
                                    C21068A0z c21068A0z = c8d72.A01;
                                    if (c21068A0z != null) {
                                        C21068A0z.A00(c21068A0z);
                                    }
                                    C190688yP c190688yP6 = c8dr6.A07;
                                    if (c190688yP6 != null) {
                                        c190688yP6.A03();
                                    }
                                    c8dr6.A0Z.CYe();
                                    c8dr6.A0J.A02();
                                    c8dr6.A0K.A00();
                                    Iterator it = c8dr6.A0c.iterator();
                                    while (it.hasNext()) {
                                        InterfaceC22252AiY interfaceC22252AiY3 = (InterfaceC22252AiY) it.next();
                                        interfaceC22252AiY3.destroy();
                                        if (interfaceC22252AiY3 instanceof InterfaceC22298AjL) {
                                            c8dr6.A0d.add(((InterfaceC22298AjL) interfaceC22252AiY3).B9k());
                                        }
                                        it.remove();
                                    }
                                    C9C7 c9c7 = c8dr6.A04;
                                    if (c9c7 != null) {
                                        c9c7.release();
                                        c8dr6.A04 = null;
                                    }
                                    c8dr6.A0M.A00();
                                    if (c8dp.A07) {
                                        c8dp.A01.quit();
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 15:
                                    c8dp.A03.A0M((List) obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 19:
                                    C8DR c8dr7 = c8dp.A03;
                                    InterfaceC22222Ahz interfaceC22222Ahz3 = (InterfaceC22222Ahz) obj;
                                    c8dr7.A05.stop();
                                    c8dr7.A05 = interfaceC22222Ahz3;
                                    C190688yP c190688yP7 = c8dr7.A07;
                                    if (c190688yP7 != null) {
                                        c190688yP7.A06 = interfaceC22222Ahz3;
                                        interfaceC22222Ahz3.D6K(c190688yP7);
                                        interfaceC22222Ahz3.D6K(c190688yP7);
                                    }
                                    if (c8dr7.A06.A00()) {
                                        c8dr7.A05.DBc(c8dr7.A0N);
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 21:
                                    C8DR c8dr8 = c8dp.A03;
                                    C174578Db c174578Db = (C174578Db) obj;
                                    C8DR.A0B(c8dr8, c174578Db.A02);
                                    c8dr8.A0J.A04(c174578Db.A01);
                                    c8dr8.A0b.add(c174578Db);
                                    InterfaceC22256Aic interfaceC22256Aic3 = c174578Db.A00;
                                    if (interfaceC22256Aic3 != null) {
                                        new C190688yP(c8dr8.A0H, c8dr8.A0K, c8dr8.A0L, c8dr8.A0Q, c8dr8.A0R, interfaceC22256Aic3).A06 = null;
                                        throw AnonymousClass001.A0R("setVideoInputHolder");
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 22:
                                    C8DR c8dr9 = c8dp.A03;
                                    C174578Db c174578Db2 = (C174578Db) obj;
                                    if (c8dr9.A0b.remove(c174578Db2)) {
                                        C8DR.A0A(c8dr9, c174578Db2.A02);
                                        c8dr9.A0J.A05(c174578Db2.A01);
                                        C190688yP c190688yP8 = (C190688yP) c8dr9.A0e.remove(c174578Db2.A00);
                                        if (c190688yP8 != null) {
                                            c190688yP8.A03();
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 23:
                                    Object[] objArr2 = (Object[]) obj;
                                    C8DR c8dr10 = c8dp.A03;
                                    C9Y1 c9y1 = (C9Y1) objArr2[0];
                                    InterfaceC22256Aic interfaceC22256Aic4 = (InterfaceC22256Aic) objArr2[1];
                                    Map map2 = c8dr10.A0e;
                                    if (map2.containsKey(interfaceC22256Aic4)) {
                                        ((C190688yP) map2.get(interfaceC22256Aic4)).A07 = c9y1;
                                        if (c8dr10.A06.A00()) {
                                            C8DR.A07(c8dr10);
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 24:
                                    C8DR c8dr11 = c8dp.A03;
                                    int iIntValue = ((Integer) obj).intValue();
                                    if (c8dr11.A01 != iIntValue) {
                                        c8dr11.A02 = iIntValue;
                                        c8dr11.A0D = true;
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 25:
                                    C8DR c8dr12 = c8dp.A03;
                                    int i3 = c8dr12.A02;
                                    c8dr12.A01 = i3;
                                    c8dr12.A0D = false;
                                    C190688yP c190688yP9 = c8dr12.A07;
                                    if (c190688yP9 != null) {
                                        c190688yP9.A03 = i3;
                                        C190688yP.A00(c190688yP9);
                                        Iterator it2 = c8dr12.A0c.iterator();
                                        while (it2.hasNext()) {
                                            InterfaceC22252AiY interfaceC22252AiY4 = (InterfaceC22252AiY) it2.next();
                                            if (interfaceC22252AiY4 instanceof C9C8) {
                                                ((C9C8) interfaceC22252AiY4).A00(c8dr12.A01);
                                            }
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 26:
                                    C8DR c8dr13 = c8dp.A03;
                                    List list2 = (List) obj;
                                    boolean zA00 = c8dr13.A06.A00();
                                    if (zA00) {
                                        c8dr13.A0K.A00();
                                    }
                                    List list3 = c8dr13.A0K.A02;
                                    list3.clear();
                                    if (list2 != null) {
                                        for (Object obj5 : list2) {
                                            if (obj5 != null) {
                                                list3.add(obj5);
                                            }
                                        }
                                    }
                                    if (zA00) {
                                        InterfaceC55907Rs9 interfaceC55907Rs9 = c8dr13.A0J.A0B;
                                        Iterator it3 = list3.iterator();
                                        while (it3.hasNext()) {
                                            ((InterfaceC22239AiJ) it3.next()).BTV(interfaceC55907Rs9);
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 27:
                                    c8dp.A03.A0C = AnonymousClass001.A1U(obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 28:
                                    C8DR c8dr14 = c8dp.A03;
                                    RectF rectF2 = (RectF) obj;
                                    C190688yP c190688yP10 = c8dr14.A07;
                                    if (c190688yP10 != null) {
                                        c190688yP10.A04 = new RectF(rectF2);
                                        C190688yP.A00(c190688yP10);
                                        C8DR.A08(c8dr14, c8dr14.A07);
                                    } else {
                                        c8dr14.A03 = rectF2;
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 29:
                                    C8DR c8dr15 = c8dp.A03;
                                    int iIntValue2 = ((Integer) obj).intValue();
                                    C190688yP c190688yP11 = c8dr15.A07;
                                    if (c190688yP11 != null) {
                                        c190688yP11.A01 = iIntValue2;
                                        C190688yP.A00(c190688yP11);
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 30:
                                    throw AnonymousClass001.A0R("getInstance");
                                case 31:
                                    C8DR.A03(null, c8dp.A03, (InterfaceC22252AiY) obj);
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 32:
                                case 36:
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                    if (obj instanceof Float) {
                                        C8DR c8dr16 = c8dp.A03;
                                        float fFloatValue = ((Float) obj).floatValue();
                                        if (AbstractC165607oQ.A01(c8dr16.A00, fFloatValue) >= Float.MIN_NORMAL && fFloatValue > 0.0f) {
                                            c8dr16.A00 = fFloatValue;
                                            c8dr16.A0B = true;
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case 34:
                                    InterfaceC22252AiY interfaceC22252AiY5 = (InterfaceC22252AiY) obj;
                                    synchronized (obj4) {
                                        try {
                                            interfaceC22252AiY5.setEnabled(true);
                                        } catch (Throwable th4) {
                                            throw th4;
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    InterfaceC22252AiY interfaceC22252AiY6 = (InterfaceC22252AiY) obj;
                                    synchronized (obj4) {
                                        try {
                                            interfaceC22252AiY6.setEnabled(false);
                                        } catch (Throwable th5) {
                                            throw th5;
                                        }
                                    }
                                    if (interfaceC22086AfT != null) {
                                    }
                                    break;
                            }
                        }
                    } catch (Exception e2) {
                        C8DP c8dp2 = this.A00;
                        C8D7 c8d73 = c8dp2.A02;
                        if (c8d73.A04 && c8d73.A05 && (c21058A0l = c8d73.A00) != null) {
                            C21058A0l.A00(c21058A0l);
                        }
                        C8DR c8dr17 = c8dp2.A03;
                        if (!c8dr17.A0A) {
                            C9TT c9tt2 = new C9TT(e2.getMessage(), e2, HucClient.DEFAULT_READ_TIMEOUT_MILLISECONDS);
                            HashMap map3 = new HashMap(1);
                            switch (i2) {
                                case 3:
                                    strA0V = "MSG_RENDER_FRAME";
                                    break;
                                case 4:
                                    strA0V = "MSG_FRAME_AVAILABLE";
                                    break;
                                case 5:
                                    strA0V = "MSG_PAUSE";
                                    break;
                                case 6:
                                    strA0V = "MSG_RESUME";
                                    break;
                                case 7:
                                    strA0V = "MSG_SET_INPUT";
                                    break;
                                case 8:
                                    strA0V = "MSG_ADD_OUTPUTS";
                                    break;
                                case 9:
                                    strA0V = "MSG_REMOVE_OUTPUTS";
                                    break;
                                case 10:
                                    strA0V = "MSG_OUTPUT_SURFACE_CREATED";
                                    break;
                                case 11:
                                    strA0V = "MSG_OUTPUT_SURFACE_DESTROYED";
                                    break;
                                case 12:
                                    strA0V = "MSG_RENDERER_EVENT";
                                    break;
                                case 13:
                                case 16:
                                case 17:
                                case 18:
                                case 20:
                                default:
                                    strA0V = AbstractC10760Rg.A0V("", i2);
                                    break;
                                case 14:
                                    strA0V = "MSG_DESTROY";
                                    break;
                                case 15:
                                    strA0V = "MSG_SET_EFFECTS";
                                    break;
                                case 19:
                                    strA0V = "MSG_SET_RENDER_CONTROLLER";
                                    break;
                                case 21:
                                    strA0V = "MSG_ADD_ADDITIONAL_RENDER_PASS";
                                    break;
                                case 22:
                                    strA0V = "MSG_REMOVE_ADDITIONAL_RENDER_PASS";
                                    break;
                                case 23:
                                    strA0V = "MSG_SET_FRAMEPROCESSOR_MODE";
                                    break;
                                case 24:
                                    strA0V = "MSG_ROTATION_START";
                                    break;
                                case 25:
                                    strA0V = "MSG_ROTATION_END";
                                    break;
                                case 26:
                                    strA0V = "MSG_SET_FRAMEPROCESSORS";
                                    break;
                                case 27:
                                    strA0V = "MSG_SET_RENDERING_ENABLED";
                                    break;
                                case 28:
                                    strA0V = "MSG_SET_INPUT_CROP";
                                    break;
                                case 29:
                                    strA0V = "MSG_INPUT_ROTATION";
                                    break;
                                case 30:
                                    strA0V = "MSG_SET_CUSTOM_COPY_RENDERER";
                                    break;
                                case 31:
                                    strA0V = "MSG_FRAMEBUFFER_READY";
                                    break;
                                case 32:
                                    strA0V = "MSG_ENABLEDISABLE_CUSTOM_COPY_RENDERER";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                                    strA0V = "MSG_SET_FRAME_BUFFER_MULTIPLIER";
                                    break;
                                case 34:
                                    strA0V = "MSG_ENABLE_OUTPUT";
                                    break;
                                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                                    strA0V = "MSG_DISABLE_OUTPUT";
                                    break;
                                case 36:
                                    strA0V = "MSG_SET_METADATA_PROCESSOR";
                                    break;
                            }
                            map3.put("handler_msg", strA0V);
                            c8dp2.A04.Bg5(c9tt2, "RenderManagerHandlerCallback", "high", "RenderManagerHandlerCallback::handleMessage", map3, AbstractC165607oQ.A06(this));
                            c8dr17.A0A = true;
                        }
                        if (0 != 0) {
                            interfaceC22086AfT.onError(e2);
                        }
                        C8D6 c8d62 = (C8D6) c8dp2.A06.get();
                        if (c8d62 != null) {
                            c8d62.A00.A0R.post(new ARI(c8d62, e2));
                        }
                    }
                }
                return true;
            }
        });
    }

    @NeverInline
    public static void A00(C8DP c8dp, Object obj, int i) {
        Handler handler = c8dp.A00;
        handler.sendMessage(obj != null ? handler.obtainMessage(i, 0, 0, obj) : handler.obtainMessage(i, 0, 0));
    }

    public static void A01(C8DP c8dp, Object[] objArr, int i) {
        Handler handler = c8dp.A00;
        handler.sendMessage(handler.obtainMessage(i, 0, 0, objArr));
    }

    public C1921093p A02() {
        C8DY c8dy = this.A03.A0S;
        synchronized (c8dy) {
            List list = c8dy.A00;
            if (list.isEmpty()) {
                return new C1921093p();
            }
            return (C1921093p) list.remove(0);
        }
    }

    public void A03(C1921093p c1921093p) {
        InterfaceC55820RqG interfaceC55820RqG = c1921093p.A00;
        if (interfaceC55820RqG != null) {
            if (!interfaceC55820RqG.ANi() || Thread.currentThread() == this.A01) {
                this.A03.A0J(c1921093p);
            } else {
                A00(this, c1921093p, 12);
            }
        }
    }

    public void A04(InterfaceC22252AiY interfaceC22252AiY) {
        ArrayList arrayListA0u = AnonymousClass001.A0u(1);
        arrayListA0u.add(interfaceC22252AiY);
        Iterator it = arrayListA0u.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C8DR c8dr = this.A03;
            if (next != null) {
                synchronized (next) {
                    c8dr.A0f.add(next);
                }
            }
        }
        A00(this, arrayListA0u, 9);
    }

    @Override // p000X.InterfaceC22161Agp
    public C8DN Akx() {
        return this.A03.A0H();
    }

    @Override // p000X.InterfaceC22161Agp
    public void Blv(InterfaceC22256Aic interfaceC22256Aic) {
        this.A00.removeMessages(4);
        A00(this, interfaceC22256Aic, 4);
    }

    @Override // p000X.InterfaceC22161Agp
    public void CzO(C9Y1 c9y1, InterfaceC22256Aic interfaceC22256Aic) {
        A01(this, new Object[]{c9y1, interfaceC22256Aic}, 23);
    }

    @Override // p000X.InterfaceC55638Rm1
    public void D78(C8DN c8dn) {
        AnonymousClass066.A06(AbstractC93744aC.A1X(Thread.currentThread(), this.A01), "You cannot set up a shared context on the RenderThread");
        c8dn.A0C(this.A03.A0H(), 1);
    }
}
