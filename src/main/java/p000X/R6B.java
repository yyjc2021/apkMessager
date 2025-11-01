package p000X;

import android.opengl.GLES20;
import com.facebook.orca.R;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class R6B implements InterfaceC55910RsC {
    public int A00;
    public InterfaceC55992Rtt A01;
    public QjH A02;
    public AbstractC54072Qnj A03;
    public C51785P2q A04;
    public Integer A05;
    public Integer A06;
    public boolean A07;
    public boolean A08;
    public final QYK A09;
    public final InterfaceC55999Ru2 A0A;
    public final InterfaceC55911RsD A0B;
    public final R6Q A0C;

    public R6B(QYK qyk, InterfaceC55911RsD interfaceC55911RsD) {
        this(qyk, null, interfaceC55911RsD, true, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x00bf A[Catch: all -> 0x03e1, TryCatch #0 {all -> 0x03e1, blocks: (B:189:0x0000, B:191:0x000b, B:193:0x000f, B:194:0x0015, B:196:0x001c, B:197:0x0020, B:198:0x0025, B:200:0x0029, B:201:0x002e, B:203:0x0038, B:205:0x0046, B:206:0x0063, B:208:0x0077, B:212:0x008a, B:229:0x00bf, B:233:0x00c8, B:235:0x00ce, B:237:0x00d4, B:239:0x00da, B:241:0x00e0, B:243:0x00e8, B:244:0x00ed, B:248:0x00f6, B:275:0x0183, B:251:0x0104, B:253:0x010a, B:257:0x0114, B:259:0x011a, B:261:0x0120, B:263:0x0128, B:265:0x0131, B:267:0x0140, B:270:0x0152, B:271:0x016a, B:273:0x017a, B:278:0x0191, B:280:0x0195, B:284:0x01af, B:285:0x01b4, B:286:0x01cf, B:288:0x01d8, B:289:0x0227, B:290:0x0234, B:361:0x03d5, B:364:0x03dc, B:283:0x019f, B:269:0x014e, B:264:0x012d, B:268:0x0145, B:215:0x0099, B:223:0x00a9, B:225:0x00af, B:227:0x00b7, B:293:0x0238, B:360:0x03d4, B:294:0x0244, B:296:0x0248, B:297:0x024f, B:358:0x03ce, B:359:0x03d1, B:357:0x03c6, B:355:0x03bf, B:356:0x03c5), top: B:370:0x0000, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x03ad A[Catch: all -> 0x03be, TryCatch #3 {all -> 0x03be, blocks: (B:299:0x0255, B:301:0x0263, B:303:0x026f, B:307:0x0279, B:314:0x0289, B:317:0x02b9, B:319:0x02c5, B:322:0x02d1, B:323:0x02df, B:324:0x02e3, B:326:0x02ed, B:329:0x030a, B:332:0x0314, B:335:0x031e, B:343:0x0365, B:336:0x0339, B:339:0x0343, B:342:0x034d, B:345:0x038a, B:346:0x039a, B:353:0x03b6, B:351:0x03ad, B:349:0x03a4, B:347:0x039b), top: B:373:0x0255, outer: #2, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:353:0x03b6 A[Catch: all -> 0x03be, TRY_LEAVE, TryCatch #3 {all -> 0x03be, blocks: (B:299:0x0255, B:301:0x0263, B:303:0x026f, B:307:0x0279, B:314:0x0289, B:317:0x02b9, B:319:0x02c5, B:322:0x02d1, B:323:0x02df, B:324:0x02e3, B:326:0x02ed, B:329:0x030a, B:332:0x0314, B:335:0x031e, B:343:0x0365, B:336:0x0339, B:339:0x0343, B:342:0x034d, B:345:0x038a, B:346:0x039a, B:353:0x03b6, B:351:0x03ad, B:349:0x03a4, B:347:0x039b), top: B:373:0x0255, outer: #2, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ InterfaceC55999Ru2 A00(Long l) {
        int iAf8;
        C53554QNu c53554QNuBOC;
        QYK qyk;
        PhV phV;
        int iIntValue;
        int iIntValue2;
        int iA0A;
        int iA03;
        int iIntValue3;
        C53554QNu c53554QNuBOC2;
        int i;
        int i2;
        try {
            AbstractC53794QbQ.A01("getInputData");
            InterfaceC55999Ru2 interfaceC55999Ru2A00 = this.A0A;
            if (interfaceC55999Ru2A00 == null) {
                InterfaceC55911RsD interfaceC55911RsD = this.A0B;
                interfaceC55999Ru2A00 = interfaceC55911RsD != null ? interfaceC55911RsD.Apr(l) : null;
            }
            C06D.A02(interfaceC55999Ru2A00);
            if (this.A02 == null) {
                qyk = this.A09;
                phV = PhV.A05;
            } else {
                InterfaceC55992Rtt interfaceC55992Rtt = this.A01;
                if (interfaceC55992Rtt != null) {
                    if (!interfaceC55992Rtt.B9n().A01()) {
                        QjH qjH = this.A02;
                        C06D.A02(qjH);
                        InterfaceC55992Rtt interfaceC55992Rtt2 = this.A01;
                        C06D.A02(interfaceC55992Rtt2);
                        if (this.A04 == null) {
                            R6Q r6q = this.A0C;
                            QYK qyk2 = r6q.A00;
                            boolean z = r6q.A01;
                            C51785P2q c51785P2q = new C51785P2q(null);
                            c51785P2q.A00 = qyk2;
                            c51785P2q.A03 = z;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            this.A04 = c51785P2q;
                            c51785P2q.BTP(qjH);
                            this.A04.AAP(interfaceC55992Rtt2);
                        }
                        C51785P2q c51785P2q2 = this.A04;
                        boolean z2 = this.A07;
                        int i3 = this.A00;
                        boolean z3 = this.A08;
                        Integer num = this.A06;
                        Integer num2 = this.A05;
                        AbstractC54072Qnj c51788P2t = this.A03;
                        if (c51785P2q2.A05()) {
                            InterfaceC55992Rtt interfaceC55992Rtt3 = ((R6O) c51785P2q2).A00;
                            AnonymousClass066.A00(interfaceC55992Rtt3);
                            if (!interfaceC55992Rtt3.B9n().A01() && interfaceC55999Ru2A00 != null) {
                                if (z2) {
                                    QPw texture = interfaceC55999Ru2A00.getTexture();
                                    C06D.A02(texture);
                                    if (texture.A01 == 3553) {
                                        if (i3 != 0 || (((iAf8 = interfaceC55999Ru2A00.Af8()) != 0 && iAf8 != 3) || (z3 && num != null && num2 != null && (c53554QNuBOC = interfaceC55999Ru2A00.BOC()) != null && (c53554QNuBOC.A01 != num.intValue() || c53554QNuBOC.A00 != num2.intValue())))) {
                                            boolean z4 = false;
                                            if (c51785P2q2.A03 && num != null && num2 != null && num.intValue() != 0 && (iIntValue3 = num2.intValue()) != 0 && (c53554QNuBOC2 = interfaceC55999Ru2A00.BOC()) != null && c53554QNuBOC2.A00()) {
                                                if (interfaceC55999Ru2A00.Ajq() % 180 != 0) {
                                                    i = c53554QNuBOC2.A00;
                                                    i2 = c53554QNuBOC2.A01;
                                                } else {
                                                    i = c53554QNuBOC2.A01;
                                                    i2 = c53554QNuBOC2.A00;
                                                }
                                                if (i2 < iIntValue3 && i < iIntValue3) {
                                                    z4 = true;
                                                }
                                            }
                                            QjH qjH2 = ((R6O) c51785P2q2).A01;
                                            AnonymousClass066.A00(qjH2);
                                            InterfaceC55992Rtt interfaceC55992Rtt4 = ((R6O) c51785P2q2).A00;
                                            AnonymousClass066.A00(interfaceC55992Rtt4);
                                            if (z4) {
                                                C53554QNu c53554QNuBOC3 = interfaceC55999Ru2A00.BOC();
                                                if (c53554QNuBOC3 == null || !c53554QNuBOC3.A00() || num2 == null || num == null || (iIntValue = num2.intValue()) <= 0 || (iIntValue2 = num.intValue()) <= 0) {
                                                    interfaceC55999Ru2A00 = C51785P2q.A00(interfaceC55992Rtt4, qjH2, interfaceC55999Ru2A00, c51788P2t, c51785P2q2, num, num2, i3);
                                                } else {
                                                    if (interfaceC55999Ru2A00.Ajq() % 180 != 0) {
                                                        iA0A = c53554QNuBOC3.A00;
                                                        iA03 = c53554QNuBOC3.A01;
                                                    } else {
                                                        iA0A = c53554QNuBOC3.A01;
                                                        iA03 = c53554QNuBOC3.A00;
                                                    }
                                                    float f = iA0A;
                                                    float f2 = iA03;
                                                    float f3 = (iIntValue2 * 1.0f) / iIntValue;
                                                    if ((f * 1.0f) / f2 >= f3) {
                                                        iA03 = AbstractC50863Ofy.A03(f, f3);
                                                    } else {
                                                        iA0A = AbstractC36435HSq.A0A(f2, f3);
                                                    }
                                                    interfaceC55999Ru2A00 = C51785P2q.A00(interfaceC55992Rtt4, qjH2, interfaceC55999Ru2A00, c51788P2t, c51785P2q2, Integer.valueOf(iA0A), Integer.valueOf(iA03), i3);
                                                }
                                                QjH qjH3 = ((R6O) c51785P2q2).A01;
                                                AnonymousClass066.A00(qjH3);
                                                InterfaceC55992Rtt interfaceC55992Rtt5 = ((R6O) c51785P2q2).A00;
                                                AnonymousClass066.A00(interfaceC55992Rtt5);
                                                if (interfaceC55999Ru2A00.BOC() == null) {
                                                    qyk = c51785P2q2.A00;
                                                    phV = PhV.A0o;
                                                } else if (num != null && num2 != null) {
                                                    R6I r6i = c51785P2q2.A02;
                                                    if (r6i == null) {
                                                        QYK qyk3 = c51785P2q2.A00;
                                                        C51793P2y c51793P2y = new C51793P2y();
                                                        if (c51788P2t == null) {
                                                            c51788P2t = new C51788P2t();
                                                        }
                                                        R6I r6i2 = new R6I(qyk3, c51793P2y, c51788P2t);
                                                        c51785P2q2.A02 = r6i2;
                                                        r6i2.A02(num.intValue(), num2.intValue(), interfaceC55999Ru2A00.Ajq());
                                                        c51785P2q2.A02.AAP(interfaceC55992Rtt5);
                                                    } else {
                                                        r6i.A02(num.intValue(), num2.intValue(), interfaceC55999Ru2A00.Ajq());
                                                    }
                                                    c51785P2q2.A02.A03 = true;
                                                    if (((R6O) c51785P2q2).A02 == null) {
                                                        QYK qyk4 = c51785P2q2.A04;
                                                        Integer num3 = C0RG.A01;
                                                        R65 r65 = new R65();
                                                        r65.A01 = null;
                                                        r65.A02 = qyk4;
                                                        C8DB c8dbA0S = AbstractC50865Og0.A0S();
                                                        c8dbA0S.A00(new C8DA(new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f}), "aPosition");
                                                        c8dbA0S.A00(new C8DA(new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f}), "aTexCoord");
                                                        r65.A00 = new C8DC(c8dbA0S);
                                                        r65.A04 = num3;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        ((R6O) c51785P2q2).A02 = r65;
                                                        AnonymousClass066.A00(((R6O) c51785P2q2).A01);
                                                        R65 r652 = ((R6O) c51785P2q2).A02;
                                                        InterfaceC55992Rtt interfaceC55992Rtt6 = ((R6O) c51785P2q2).A00;
                                                        AnonymousClass066.A00(interfaceC55992Rtt6);
                                                        r652.AAP(interfaceC55992Rtt6);
                                                    }
                                                    R65 r653 = ((R6O) c51785P2q2).A02;
                                                    InterfaceC55992Rtt interfaceC55992RttA01 = qjH3.A01();
                                                    R6I r6i3 = c51785P2q2.A02;
                                                    AbstractC53794QbQ.A01("GlSuperResRenderer.renderFrame()");
                                                    synchronized (r6i3) {
                                                        if (interfaceC55992RttA01 == null) {
                                                            AbstractC53794QbQ.A00();
                                                            r653.A02.A00(PhV.A08);
                                                        } else {
                                                            if (interfaceC55992RttA01 != r653.A03) {
                                                                r653.A02.A00(PhV.A03);
                                                            }
                                                            if (interfaceC55999Ru2A00.getTexture() != null) {
                                                                try {
                                                                    AbstractC53794QbQ.A01("GlSuperResRenderer.makeCurrent()");
                                                                    if (r6i3.Bi2() == null) {
                                                                        C53554QNu c53554QNuDIe = r6i3.DIe(interfaceC55999Ru2A00, r6i3.A01);
                                                                        C53554QNu c53554QNuBOC4 = interfaceC55999Ru2A00.BOC();
                                                                        if (c53554QNuBOC4 != null) {
                                                                            boolean z5 = c53554QNuBOC4.A00() ? false : true;
                                                                            if (c53554QNuDIe != null) {
                                                                                boolean z6 = c53554QNuDIe.A00() ? false : true;
                                                                                if (c53554QNuBOC4 == null) {
                                                                                    r653.A02.A00(PhV.A0X);
                                                                                    if (c53554QNuDIe == null) {
                                                                                    }
                                                                                    if (z5) {
                                                                                        r653.A02.A00(PhV.A0b);
                                                                                    }
                                                                                    if (z6) {
                                                                                    }
                                                                                } else if (c53554QNuDIe != null) {
                                                                                    if (!z5) {
                                                                                        if (z6) {
                                                                                            r653.A02.A00(PhV.A0a);
                                                                                        } else {
                                                                                            AbstractC53794QbQ.A01("GlSuperResRenderer.draw()");
                                                                                            InterfaceC55907Rs9 interfaceC55907Rs9B7k = interfaceC55992RttA01.B7k();
                                                                                            boolean z7 = r6i3.A03;
                                                                                            int i4 = c53554QNuDIe.A01;
                                                                                            int i5 = c53554QNuDIe.A00;
                                                                                            AbstractC56314S0i.A02("GlSuperResRenderer::renderFrame:err - 00 - Already in error state entering renderAfterBind", new Object[0]);
                                                                                            GLES20.glDisable(3042);
                                                                                            GLES20.glDisable(2929);
                                                                                            GLES20.glDisable(2884);
                                                                                            GLES20.glViewport(0, 0, i4, i5);
                                                                                            GLES20.glClearColor(0.0f, 0.0f, 0.0f, z7 ? 0.0f : 1.0f);
                                                                                            GLES20.glClear(16640);
                                                                                            if (r653.A01 == null) {
                                                                                                Integer num4 = r653.A04;
                                                                                                Integer num5 = C0RG.A00;
                                                                                                int i6 = R.raw.super_res_bicubic_fs;
                                                                                                if (num4 == num5) {
                                                                                                    i6 = R.raw.super_res_lanczos_fs;
                                                                                                }
                                                                                                r653.A01 = interfaceC55907Rs9B7k.AIw(R.raw.super_res_vs, i6);
                                                                                                AbstractC50863Ofy.A1Q("GlSuperResRenderer::renderFrame:err6 - 01 - Failed to compile shaders");
                                                                                            }
                                                                                            QPw texture2 = interfaceC55999Ru2A00.getTexture();
                                                                                            try {
                                                                                                boolean zA1N = AnonymousClass001.A1N(interfaceC55999Ru2A00.Ajq() % 180);
                                                                                                C53554QNu c53554QNuBOC5 = interfaceC55999Ru2A00.BOC();
                                                                                                AnonymousClass066.A00(c53554QNuBOC5);
                                                                                                int i7 = c53554QNuBOC5.A01;
                                                                                                int i8 = interfaceC55999Ru2A00.BOC().A00;
                                                                                                if (r653.A04 == C0RG.A00) {
                                                                                                    C51046Oj8 c51046Oj8A01 = r653.A01.A01();
                                                                                                    int i9 = i7;
                                                                                                    if (zA1N) {
                                                                                                        i9 = i8;
                                                                                                    }
                                                                                                    GLES20.glUniform1i(C51046Oj8.A00(c51046Oj8A01, "uSrcWidth"), i9);
                                                                                                    if (!zA1N) {
                                                                                                        i7 = i8;
                                                                                                    }
                                                                                                    GLES20.glUniform1i(C51046Oj8.A00(c51046Oj8A01, "uSrcHeight"), i7);
                                                                                                    AnonymousClass066.A00(texture2);
                                                                                                    c51046Oj8A01.A03("sTexture", texture2);
                                                                                                    c51046Oj8A01.A02("uLanczosFactor", 2.0f);
                                                                                                    c51046Oj8A01.A01(r653.A00);
                                                                                                } else {
                                                                                                    C51046Oj8 c51046Oj8A012 = r653.A01.A01();
                                                                                                    int i10 = i7;
                                                                                                    if (zA1N) {
                                                                                                        i10 = i8;
                                                                                                    }
                                                                                                    GLES20.glUniform1i(C51046Oj8.A00(c51046Oj8A012, "uSrcWidth"), i10);
                                                                                                    if (!zA1N) {
                                                                                                        i7 = i8;
                                                                                                    }
                                                                                                    GLES20.glUniform1i(C51046Oj8.A00(c51046Oj8A012, "uSrcHeight"), i7);
                                                                                                    AnonymousClass066.A00(texture2);
                                                                                                    c51046Oj8A012.A03("sTexture", texture2);
                                                                                                    c51046Oj8A012.A02("uSharpness", 1.0f);
                                                                                                    c51046Oj8A012.A01(r653.A00);
                                                                                                }
                                                                                                AbstractC56314S0i.A02("GlSuperResRenderer::renderFrame: textureTarget: %s textureHandle: %s", Integer.valueOf(texture2.A01), Integer.valueOf(texture2.A00));
                                                                                                AbstractC53794QbQ.A00();
                                                                                                AbstractC53794QbQ.A01("GlSuperResRenderer.swapBuffers()");
                                                                                                r6i3.swapBuffers();
                                                                                                AbstractC53794QbQ.A00();
                                                                                            } catch (C55182Rc2 e) {
                                                                                                C55182Rc2 c55182Rc2 = new C55182Rc2(e.mLastErrorCode, AbstractC10760Rg.A1C("GlSuperResRenderer", e));
                                                                                                c55182Rc2.initCause(e);
                                                                                                throw c55182Rc2;
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    r653.A02.A00(PhV.A0b);
                                                                                    if (z6) {
                                                                                    }
                                                                                }
                                                                                r653.A02.A00(PhV.A0W);
                                                                                if (z5) {
                                                                                }
                                                                                if (z6) {
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    interfaceC55992RttA01.makeCurrent();
                                                                } catch (Throwable th) {
                                                                    interfaceC55992RttA01.makeCurrent();
                                                                    throw th;
                                                                }
                                                            } else {
                                                                r653.A02.A00(PhV.A0Y);
                                                            }
                                                            AbstractC53794QbQ.A00();
                                                        }
                                                    }
                                                    interfaceC55999Ru2A00 = c51785P2q2.A02.A0A;
                                                }
                                            } else {
                                                interfaceC55999Ru2A00 = C51785P2q.A00(interfaceC55992Rtt4, qjH2, interfaceC55999Ru2A00, c51788P2t, c51785P2q2, num, num2, i3);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return interfaceC55999Ru2A00;
                }
                qyk = this.A09;
                phV = PhV.A08;
            }
            qyk.A00(phV);
            return interfaceC55999Ru2A00;
        } finally {
            AbstractC53794QbQ.A00();
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AAP(InterfaceC55992Rtt interfaceC55992Rtt) {
        this.A01 = interfaceC55992Rtt;
        InterfaceC55911RsD interfaceC55911RsD = this.A0B;
        if (interfaceC55911RsD instanceof InterfaceC55910RsC) {
            ((InterfaceC55910RsC) interfaceC55911RsD).AAP(interfaceC55992Rtt);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void AO1() {
        this.A01 = null;
        InterfaceC55911RsD interfaceC55911RsD = this.A0B;
        if (interfaceC55911RsD instanceof InterfaceC55910RsC) {
            ((InterfaceC55910RsC) interfaceC55911RsD).AO1();
        }
        C51785P2q c51785P2q = this.A04;
        if (c51785P2q != null) {
            c51785P2q.AO1();
            ((R6O) this.A04).A01 = null;
            this.A04 = null;
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void BTP(QjH qjH) {
        this.A02 = qjH;
        InterfaceC55911RsD interfaceC55911RsD = this.A0B;
        if (interfaceC55911RsD instanceof InterfaceC55910RsC) {
            ((InterfaceC55910RsC) interfaceC55911RsD).BTP(qjH);
        }
    }

    @Override // p000X.InterfaceC55910RsC
    public void release() {
        this.A02 = null;
        InterfaceC55911RsD interfaceC55911RsD = this.A0B;
        if (interfaceC55911RsD instanceof InterfaceC55910RsC) {
            ((InterfaceC55910RsC) interfaceC55911RsD).release();
        }
    }

    public R6B(QYK qyk, InterfaceC55999Ru2 interfaceC55999Ru2, InterfaceC55911RsD interfaceC55911RsD, boolean z, boolean z2) {
        this.A09 = qyk;
        R6Q r6q = new R6Q();
        r6q.A00 = qyk;
        r6q.A01 = z2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0C = r6q;
        this.A0B = interfaceC55911RsD;
        this.A0A = interfaceC55999Ru2;
        this.A07 = z;
        this.A00 = 0;
    }
}
