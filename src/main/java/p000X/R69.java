package p000X;

import android.opengl.GLES20;
import android.opengl.Matrix;
import com.facebook.orca.R;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes10.dex */
public final class R69 implements InterfaceC55910RsC {
    public C52878Puy A00;
    public QKQ A01;
    public InterfaceC55992Rtt A02;
    public final QYK A03;

    public R69(QYK qyk) {
        this.A03 = qyk;
    }

    public void A00(InterfaceC55992Rtt interfaceC55992Rtt, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM) {
        A01(interfaceC55992Rtt, interfaceC55999Ru2, interfaceC56016RuM, null, null, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:183:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0202 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #3 {all -> 0x038f, blocks: (B:173:0x005a, B:177:0x006c, B:179:0x0079, B:181:0x0080, B:185:0x008a, B:192:0x009a, B:194:0x00b5, B:195:0x0102, B:197:0x010a, B:198:0x010c, B:200:0x0110, B:201:0x0112, B:203:0x0125, B:204:0x0127, B:206:0x012b, B:207:0x012d, B:212:0x019a, B:218:0x01be, B:219:0x01c1, B:221:0x01dc, B:229:0x01fd, B:231:0x0202, B:233:0x020b, B:241:0x022c, B:245:0x0234, B:265:0x02db, B:246:0x0240, B:264:0x02d1, B:251:0x0258, B:252:0x0263, B:254:0x0271, B:255:0x0283, B:258:0x0292, B:259:0x029d, B:261:0x02aa, B:262:0x02b5, B:263:0x02c0, B:266:0x02e0, B:267:0x02e5, B:270:0x031b, B:272:0x031f, B:274:0x0324, B:276:0x0328, B:277:0x032d, B:279:0x0334, B:280:0x0344, B:281:0x0345, B:228:0x01ee, B:217:0x01af, B:210:0x0155, B:288:0x0384, B:286:0x037b, B:284:0x0372, B:282:0x0369, B:178:0x0073), top: B:309:0x005a, outer: #1, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x037b A[Catch: all -> 0x038f, TryCatch #3 {all -> 0x038f, blocks: (B:173:0x005a, B:177:0x006c, B:179:0x0079, B:181:0x0080, B:185:0x008a, B:192:0x009a, B:194:0x00b5, B:195:0x0102, B:197:0x010a, B:198:0x010c, B:200:0x0110, B:201:0x0112, B:203:0x0125, B:204:0x0127, B:206:0x012b, B:207:0x012d, B:212:0x019a, B:218:0x01be, B:219:0x01c1, B:221:0x01dc, B:229:0x01fd, B:231:0x0202, B:233:0x020b, B:241:0x022c, B:245:0x0234, B:265:0x02db, B:246:0x0240, B:264:0x02d1, B:251:0x0258, B:252:0x0263, B:254:0x0271, B:255:0x0283, B:258:0x0292, B:259:0x029d, B:261:0x02aa, B:262:0x02b5, B:263:0x02c0, B:266:0x02e0, B:267:0x02e5, B:270:0x031b, B:272:0x031f, B:274:0x0324, B:276:0x0328, B:277:0x032d, B:279:0x0334, B:280:0x0344, B:281:0x0345, B:228:0x01ee, B:217:0x01af, B:210:0x0155, B:288:0x0384, B:286:0x037b, B:284:0x0372, B:282:0x0369, B:178:0x0073), top: B:309:0x005a, outer: #1, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0384 A[Catch: all -> 0x038f, TRY_LEAVE, TryCatch #3 {all -> 0x038f, blocks: (B:173:0x005a, B:177:0x006c, B:179:0x0079, B:181:0x0080, B:185:0x008a, B:192:0x009a, B:194:0x00b5, B:195:0x0102, B:197:0x010a, B:198:0x010c, B:200:0x0110, B:201:0x0112, B:203:0x0125, B:204:0x0127, B:206:0x012b, B:207:0x012d, B:212:0x019a, B:218:0x01be, B:219:0x01c1, B:221:0x01dc, B:229:0x01fd, B:231:0x0202, B:233:0x020b, B:241:0x022c, B:245:0x0234, B:265:0x02db, B:246:0x0240, B:264:0x02d1, B:251:0x0258, B:252:0x0263, B:254:0x0271, B:255:0x0283, B:258:0x0292, B:259:0x029d, B:261:0x02aa, B:262:0x02b5, B:263:0x02c0, B:266:0x02e0, B:267:0x02e5, B:270:0x031b, B:272:0x031f, B:274:0x0324, B:276:0x0328, B:277:0x032d, B:279:0x0334, B:280:0x0344, B:281:0x0345, B:228:0x01ee, B:217:0x01af, B:210:0x0155, B:288:0x0384, B:286:0x037b, B:284:0x0372, B:282:0x0369, B:178:0x0073), top: B:309:0x005a, outer: #1, inners: #0, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:295:0x03a0 A[Catch: all -> 0x03b7, TryCatch #1 {, blocks: (B:162:0x0015, B:164:0x001b, B:165:0x0022, B:167:0x003a, B:169:0x003e, B:298:0x03b5, B:170:0x004a, B:289:0x038b, B:296:0x03a7, B:295:0x03a0, B:291:0x0390, B:292:0x0396, B:293:0x0397, B:297:0x03ab, B:173:0x005a, B:177:0x006c, B:179:0x0079, B:181:0x0080, B:185:0x008a, B:192:0x009a, B:194:0x00b5, B:195:0x0102, B:197:0x010a, B:198:0x010c, B:200:0x0110, B:201:0x0112, B:203:0x0125, B:204:0x0127, B:206:0x012b, B:207:0x012d, B:212:0x019a, B:218:0x01be, B:219:0x01c1, B:221:0x01dc, B:229:0x01fd, B:231:0x0202, B:233:0x020b, B:241:0x022c, B:245:0x0234, B:265:0x02db, B:246:0x0240, B:264:0x02d1, B:251:0x0258, B:252:0x0263, B:254:0x0271, B:255:0x0283, B:258:0x0292, B:259:0x029d, B:261:0x02aa, B:262:0x02b5, B:263:0x02c0, B:266:0x02e0, B:267:0x02e5, B:270:0x031b, B:272:0x031f, B:274:0x0324, B:276:0x0328, B:277:0x032d, B:279:0x0334, B:280:0x0344, B:281:0x0345, B:228:0x01ee, B:217:0x01af, B:210:0x0155, B:288:0x0384, B:286:0x037b, B:284:0x0372, B:282:0x0369, B:178:0x0073), top: B:305:0x0011, inners: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(InterfaceC55992Rtt interfaceC55992Rtt, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC56016RuM interfaceC56016RuM, AbstractC54072Qnj abstractC54072Qnj, Runnable runnable, boolean z, boolean z2) {
        C52878Puy c52878Puy;
        String str;
        C51046Oj8 c51046Oj8A01;
        float f;
        AbstractC53794QbQ.A01("GlCopyRenderer.renderFrame()");
        synchronized (interfaceC56016RuM.Awo()) {
            if (interfaceC55992Rtt == null) {
                AbstractC53794QbQ.A00();
                this.A03.A00(PhV.A08);
            } else {
                if (interfaceC55992Rtt != this.A02) {
                    this.A03.A00(PhV.A03);
                }
                QKQ qkq = this.A01;
                C53584QPs c53584QPsB9n = interfaceC55992Rtt.B9n();
                if (AnonymousClass001.A1U(AbstractC50864Ofz.A0t(c53584QPsB9n.A01, QH2.A0F, C18N.A0g()))) {
                    qkq = c53584QPsB9n.A03;
                }
                if (qkq == null) {
                    AbstractC53794QbQ.A00();
                    this.A03.A00(PhV.A05);
                } else {
                    QPw texture = interfaceC55999Ru2.getTexture();
                    boolean zBWu = interfaceC56016RuM.BWu(interfaceC55999Ru2);
                    if (texture != null) {
                        if (zBWu) {
                            try {
                                AbstractC53794QbQ.A01("GlCopyRenderer.makeCurrent()");
                                Exception excBi2 = interfaceC56016RuM.Bi2();
                                AbstractC53794QbQ.A00();
                                if (excBi2 == null) {
                                    C53554QNu c53554QNuDIe = abstractC54072Qnj != null ? interfaceC56016RuM.DIe(interfaceC55999Ru2, abstractC54072Qnj) : interfaceC56016RuM.DId(interfaceC55999Ru2);
                                    C53554QNu c53554QNuBOC = interfaceC55999Ru2.BOC();
                                    if (c53554QNuBOC != null) {
                                        boolean z3 = c53554QNuBOC.A00() ? false : true;
                                        if (c53554QNuDIe != null) {
                                            boolean z4 = c53554QNuDIe.A00() ? false : true;
                                            if (c53554QNuBOC == null) {
                                                this.A03.A00(PhV.A07);
                                                if (c53554QNuDIe == null) {
                                                }
                                                if (z3) {
                                                    this.A03.A00(PhV.A0E);
                                                }
                                                if (z4) {
                                                }
                                            } else if (c53554QNuDIe != null) {
                                                if (!z3) {
                                                    if (z4) {
                                                        this.A03.A00(PhV.A0D);
                                                    } else {
                                                        AbstractC53794QbQ.A01("GlCopyRenderer.draw()");
                                                        int iAf8 = interfaceC55999Ru2.Af8();
                                                        Boolean boolValueOf = Boolean.valueOf(z);
                                                        Boolean boolValueOf2 = Boolean.valueOf(z2);
                                                        C52376PmE c52376PmEArD = interfaceC55999Ru2.ArD();
                                                        C52878Puy c52878Puy2 = this.A00;
                                                        if (c52878Puy2 == null) {
                                                            int iB3k = interfaceC56016RuM.B3k();
                                                            boolean zBooleanValue = boolValueOf.booleanValue();
                                                            boolean zBZi = interfaceC56016RuM.BZi();
                                                            boolean zBc8 = interfaceC56016RuM.Bc8();
                                                            boolean zBooleanValue2 = boolValueOf2.booleanValue();
                                                            int i = c53554QNuDIe.A01;
                                                            int i2 = c53554QNuDIe.A00;
                                                            float[] fArr = c53554QNuBOC.A03;
                                                            float[] fArr2 = c53554QNuDIe.A03;
                                                            float[] fArr3 = c53554QNuBOC.A02;
                                                            float[] fArr4 = c53554QNuDIe.A02;
                                                            c52878Puy = new C52878Puy();
                                                            c52878Puy.A00 = iAf8;
                                                            c52878Puy.A01 = iB3k;
                                                            c52878Puy.A07 = zBooleanValue;
                                                            c52878Puy.A08 = true;
                                                            c52878Puy.A09 = zBZi;
                                                            c52878Puy.A0A = zBc8;
                                                            c52878Puy.A06 = zBooleanValue2;
                                                            c52878Puy.A03 = i;
                                                            c52878Puy.A02 = i2;
                                                            c52878Puy.A0E = fArr;
                                                            c52878Puy.A0C = fArr2;
                                                            c52878Puy.A0D = fArr3;
                                                            c52878Puy.A0B = fArr4;
                                                            c52878Puy.A04 = c52376PmEArD;
                                                            c52878Puy.A05 = runnable;
                                                            this.A00 = c52878Puy;
                                                        } else {
                                                            c52878Puy2.A00 = iAf8;
                                                            c52878Puy2.A01 = interfaceC56016RuM.B3k();
                                                            c52878Puy = this.A00;
                                                            c52878Puy.A07 = boolValueOf.booleanValue();
                                                            c52878Puy.A08 = true;
                                                            c52878Puy.A09 = interfaceC56016RuM.BZi();
                                                            c52878Puy.A0A = interfaceC56016RuM.Bc8();
                                                            c52878Puy.A06 = boolValueOf2.booleanValue();
                                                            c52878Puy.A03 = c53554QNuDIe.A01;
                                                            c52878Puy.A02 = c53554QNuDIe.A00;
                                                            c52878Puy.A0E = c53554QNuBOC.A03;
                                                            c52878Puy.A0C = c53554QNuDIe.A03;
                                                            c52878Puy.A0D = c53554QNuBOC.A02;
                                                            c52878Puy.A0B = c53554QNuDIe.A02;
                                                            c52878Puy.A04 = c52376PmEArD;
                                                            c52878Puy.A05 = runnable;
                                                        }
                                                        float[] fArr5 = qkq.A05;
                                                        float[] fArr6 = c52878Puy.A0E;
                                                        if (fArr6 == null) {
                                                            fArr6 = QKQ.A06;
                                                        }
                                                        float[] fArr7 = c52878Puy.A0C;
                                                        if (fArr7 == null) {
                                                            fArr7 = QKQ.A06;
                                                        }
                                                        Matrix.multiplyMM(fArr5, 0, fArr6, 0, fArr7, 0);
                                                        float[] fArr8 = qkq.A04;
                                                        float[] fArr9 = c52878Puy.A0B;
                                                        if (fArr9 == null) {
                                                            fArr9 = QKQ.A06;
                                                        }
                                                        float[] fArr10 = c52878Puy.A0D;
                                                        if (fArr10 == null) {
                                                            fArr10 = QKQ.A06;
                                                        }
                                                        Matrix.multiplyMM(fArr8, 0, fArr9, 0, fArr10, 0);
                                                        InterfaceC55907Rs9 interfaceC55907Rs9B7k = interfaceC55992Rtt.B7k();
                                                        int i3 = c52878Puy.A00;
                                                        int i4 = c52878Puy.A01;
                                                        boolean z5 = c52878Puy.A07;
                                                        boolean z6 = c52878Puy.A08;
                                                        boolean z7 = c52878Puy.A09;
                                                        boolean z8 = c52878Puy.A0A;
                                                        boolean z9 = c52878Puy.A06;
                                                        int i5 = c52878Puy.A03;
                                                        int i6 = c52878Puy.A02;
                                                        float[] fArr11 = QKQ.A06;
                                                        C52376PmE c52376PmE = c52878Puy.A04;
                                                        if (c52376PmE == null) {
                                                            c52376PmE = null;
                                                        }
                                                        Runnable runnable2 = c52878Puy.A05;
                                                        AbstractC56314S0i.A02("GlCoreCopyRenderer::renderFrame:err1 Already in error state entering renderAfterBind", new Object[0]);
                                                        if (z7 || z8 || z9) {
                                                            GLES20.glBlendFunc(1, 771);
                                                            GLES20.glBlendEquation(32774);
                                                            GLES20.glEnable(3042);
                                                        } else {
                                                            GLES20.glDisable(3042);
                                                        }
                                                        GLES20.glDisable(2929);
                                                        GLES20.glDisable(2884);
                                                        AbstractC50863Ofy.A1Q("GlCoreCopyRenderer::renderFrame:err4");
                                                        GLES20.glViewport(0, 0, i5, i6);
                                                        AbstractC50863Ofy.A1Q("GlCoreCopyRenderer::renderFrame:err4b glViewport");
                                                        if (runnable2 != null) {
                                                            runnable2.run();
                                                            str = "GlCoreCopyRenderer::renderFrame:err5c backgroundRenderer";
                                                        } else {
                                                            if (z5 || z7 || z8) {
                                                                GLES20.glClearColor(0.0f, 0.0f, 0.0f, z8 ? 0.0f : 1.0f);
                                                                AbstractC50863Ofy.A1Q("GlCoreCopyRenderer::renderFrame:err5a glClearColor");
                                                                GLES20.glClear(16640);
                                                                str = "GlCoreCopyRenderer::renderFrame:err5b glClear";
                                                            }
                                                            if (z6) {
                                                                boolean zA1P = AnonymousClass001.A1P(texture.A01, 36197);
                                                                int i7 = (zA1P ? 1 : 0) + (i3 * 2) + (i4 * 100);
                                                                Map map = qkq.A02;
                                                                Integer numValueOf = Integer.valueOf(i7);
                                                                C51047Oj9 c51047Oj9AIx = (C51047Oj9) map.get(numValueOf);
                                                                if (c51047Oj9AIx == null) {
                                                                    try {
                                                                        if (i3 == -1) {
                                                                            c51047Oj9AIx = interfaceC55907Rs9B7k.AIy(AbstractC165597oP.A00(238), AbstractC165597oP.A00(237), zA1P);
                                                                        } else if (i3 == 6) {
                                                                            c51047Oj9AIx = i4 == 3 ? c52376PmE != null ? interfaceC55907Rs9B7k.AIx(R.raw.hdr_yuv_to_rgb_sampler_vs, R.raw.wrapping_tonemap_pq_with_max_cl_uniform_fs, zA1P) : interfaceC55907Rs9B7k.AIx(R.raw.hdr_yuv_to_rgb_sampler_vs, R.raw.wrapping_tonemap_pq_fs, zA1P) : i4 == 7 ? interfaceC55907Rs9B7k.AIx(R.raw.hdr_yuv_to_rgb_sampler_vs, R.raw.wrapping_tonemap_pq_to_hlg_fs, zA1P) : interfaceC55907Rs9B7k.AIx(R.raw.hdr_yuv_to_rgb_sampler_vs, R.raw.hdr_yuv_to_rgb_sampler_fs, zA1P);
                                                                        } else if (i3 != 7) {
                                                                            c51047Oj9AIx = (zA1P && (qkq.A03 || i4 == 9)) ? interfaceC55907Rs9B7k.AIx(R.raw.passthrough_300_vs, R.raw.bt709_yuv_to_rgb_sampler_fs, true) : interfaceC55907Rs9B7k.AIx(R.raw.passthrough_vs, R.raw.copy_fs, zA1P);
                                                                        } else if (zA1P) {
                                                                            if (i4 != 3) {
                                                                                c51047Oj9AIx = interfaceC55907Rs9B7k.AIx(R.raw.hdr_yuv_to_rgb_sampler_vs, R.raw.hdr_yuv_to_rgb_sampler_fs, true);
                                                                            } else {
                                                                                c51047Oj9AIx = interfaceC55907Rs9B7k.AIx(R.raw.passthrough_300_vs, R.raw.wrapping_tonemap_hlg_fs, true);
                                                                                c51047Oj9AIx.A01().A02("alpha", 1.0f);
                                                                            }
                                                                        } else if (i4 == 3) {
                                                                            c51047Oj9AIx = interfaceC55907Rs9B7k.AIx(R.raw.passthrough_300_vs, R.raw.bt2020_rgb_to_bt709, false);
                                                                            c51047Oj9AIx.A01().A02("alpha", 1.0f);
                                                                        } else {
                                                                            c51047Oj9AIx = interfaceC55907Rs9B7k.AIx(R.raw.passthrough_vs, R.raw.copy_fs, false);
                                                                        }
                                                                    } catch (Exception unused) {
                                                                        c51047Oj9AIx = interfaceC55907Rs9B7k.AIx(R.raw.passthrough_vs, R.raw.copy_fs, zA1P);
                                                                    }
                                                                    qkq.A02.put(numValueOf, c51047Oj9AIx);
                                                                    AbstractC50863Ofy.A1Q("GlCoreCopyRenderer::renderFrame:err6");
                                                                    try {
                                                                        c51046Oj8A01 = c51047Oj9AIx.A01();
                                                                        c51046Oj8A01.A04("uTextureTransformMatrix", fArr5);
                                                                        c51046Oj8A01.A04("uCropTransformMatrix", fArr11);
                                                                        c51046Oj8A01.A04("uInContentTransformMatrix", fArr11);
                                                                        c51046Oj8A01.A04("uContentTransformMatrix", fArr8);
                                                                        c51046Oj8A01.A03("sTexture", texture);
                                                                        if (GLES20.glGetUniformLocation(c51046Oj8A01.A00.A00, "uMaxContentLuminance") != -1) {
                                                                            if (c52376PmE != null) {
                                                                                C52375PmD c52375PmD = c52376PmE.A00;
                                                                                f = c52375PmD != null ? c52375PmD.A00 : (short) 1000;
                                                                            } else {
                                                                                f = 1000.0f;
                                                                            }
                                                                            c51046Oj8A01.A02("uMaxContentLuminance", f);
                                                                        }
                                                                        c51046Oj8A01.A01(qkq.A00);
                                                                    } catch (C55182Rc2 e) {
                                                                        C55182Rc2 c55182Rc2 = new C55182Rc2(e.mLastErrorCode, AbstractC10760Rg.A1C("GlCoreCopyRenderer", e));
                                                                        c55182Rc2.initCause(e);
                                                                        throw c55182Rc2;
                                                                    }
                                                                } else {
                                                                    AbstractC50863Ofy.A1Q("GlCoreCopyRenderer::renderFrame:err6");
                                                                    c51046Oj8A01 = c51047Oj9AIx.A01();
                                                                    c51046Oj8A01.A04("uTextureTransformMatrix", fArr5);
                                                                    c51046Oj8A01.A04("uCropTransformMatrix", fArr11);
                                                                    c51046Oj8A01.A04("uInContentTransformMatrix", fArr11);
                                                                    c51046Oj8A01.A04("uContentTransformMatrix", fArr8);
                                                                    c51046Oj8A01.A03("sTexture", texture);
                                                                    if (GLES20.glGetUniformLocation(c51046Oj8A01.A00.A00, "uMaxContentLuminance") != -1) {
                                                                    }
                                                                    c51046Oj8A01.A01(qkq.A00);
                                                                }
                                                            }
                                                            AbstractC56314S0i.A02("GlCoreCopyRenderer::renderFrame: textureTarget: %s textureHandle: %s", Integer.valueOf(texture.A01), Integer.valueOf(texture.A00));
                                                            AbstractC53794QbQ.A00();
                                                            AbstractC53794QbQ.A01("GlCopyRenderer.swapBuffers()");
                                                            interfaceC56016RuM.swapBuffers();
                                                            AbstractC53794QbQ.A00();
                                                        }
                                                        AbstractC50863Ofy.A1Q(str);
                                                        if (z6) {
                                                        }
                                                        AbstractC56314S0i.A02("GlCoreCopyRenderer::renderFrame: textureTarget: %s textureHandle: %s", Integer.valueOf(texture.A01), Integer.valueOf(texture.A00));
                                                        AbstractC53794QbQ.A00();
                                                        AbstractC53794QbQ.A01("GlCopyRenderer.swapBuffers()");
                                                        interfaceC56016RuM.swapBuffers();
                                                        AbstractC53794QbQ.A00();
                                                    }
                                                }
                                                this.A03.A00(PhV.A0E);
                                                if (z4) {
                                                }
                                            }
                                            this.A03.A00(PhV.A06);
                                            if (z3) {
                                            }
                                            if (z4) {
                                            }
                                        }
                                    }
                                }
                                interfaceC55992Rtt.makeCurrent();
                            } catch (Throwable th) {
                                interfaceC55992Rtt.makeCurrent();
                                AbstractC53794QbQ.A00();
                                throw th;
                            }
                        } else {
                            this.A03.A00(PhV.A0A);
                        }
                        AbstractC53794QbQ.A00();
                    } else {
                        this.A03.A00(PhV.A09);
                        if (!zBWu) {
                        }
                        AbstractC53794QbQ.A00();
                    }
                }
            }
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        InterfaceC55992Rtt interfaceC55992Rtt2 = this.A02;
        if (interfaceC55992Rtt2 != null && interfaceC55992Rtt2 != interfaceC55992Rtt) {
            this.A03.A00(PhV.A02);
        }
        this.A02 = interfaceC55992Rtt;
        C53584QPs c53584QPsB9n = interfaceC55992Rtt.B9n();
        if (AnonymousClass001.A1U(AbstractC50864Ofz.A0t(c53584QPsB9n.A01, QH2.A0F, C18N.A0g())) || this.A01 != null) {
            return;
        }
        this.A01 = c53584QPsB9n.A00();
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        QKQ qkq = this.A01;
        if (qkq != null) {
            Map map = qkq.A02;
            Iterator itA0u = C18O.A0u(map);
            while (itA0u.hasNext()) {
                ((C51047Oj9) itA0u.next()).A02();
            }
            map.clear();
            this.A01 = null;
        }
        this.A02 = null;
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
    }
}
