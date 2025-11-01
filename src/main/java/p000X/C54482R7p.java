package p000X;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.CaptureResult;
import android.hardware.camera2.params.ColorSpaceTransform;
import android.hardware.camera2.params.RggbChannelVector;
import android.os.Build;
import java.util.Locale;

/* renamed from: X.R7p */
/* loaded from: classes10.dex */
public final class C54482R7p implements InterfaceC55912RsE, InterfaceC55808Rq2 {
    public static int A0L;
    public static boolean A0M;
    public static boolean A0N;
    public static final float[] A0O = new float[4];
    public static final int[] A0P = new int[18];
    public int A00;
    public C55160RbY A01;
    public QFV A02;
    public QMZ A03;
    public QFY A04;
    public QFZ A05;
    public C53389QFa A06;
    public QIN A07;
    public InterfaceC55695Rmw A08;
    public InterfaceC55696Rmx A09;
    public InterfaceC55697Rmy A0A;
    public QYS A0B;
    public InterfaceC55698Rmz A0C;
    public QQs A0D;
    public InterfaceC55937Rso A0E;
    public Boolean A0F;
    public Integer A0G;
    public boolean A0H;
    public volatile boolean A0I;
    public volatile boolean A0J;
    public volatile boolean A0K;

    private void A00(InterfaceC55937Rso interfaceC55937Rso) {
        QIN qin = this.A07;
        QIN.A00(qin);
        if ((qin.A00 & 1) == 0) {
            throw AnonymousClass001.A0T("Starting preview outside BLOCK_STATE_STARTING_PREVIEW state");
        }
        QIN.A00(qin);
        qin.A00 &= -2;
        this.A0F = AnonymousClass001.A0K();
        this.A0E = interfaceC55937Rso;
        this.A0D.A01();
        InterfaceC55697Rmy interfaceC55697Rmy = this.A0A;
        if (interfaceC55697Rmy != null) {
            interfaceC55697Rmy.CMG();
        }
    }

    private void A01(InterfaceC55937Rso interfaceC55937Rso) {
        QIN qin = this.A07;
        QIN.A00(qin);
        if ((qin.A00 & 2) == 0) {
            throw AnonymousClass001.A0T("Starting recording outside BLOCK_STATE_STARTING_RECORD state");
        }
        QIN.A00(qin);
        qin.A00 &= -3;
        this.A0F = AnonymousClass001.A0K();
        this.A0E = interfaceC55937Rso;
        this.A0D.A01();
    }

    public static boolean A02(QMb qMb) {
        Number number = (Number) qMb.A00(CaptureResult.SENSOR_EXPOSURE_TIME);
        Number number2 = (Number) qMb.A00(CaptureResult.SENSOR_SENSITIVITY);
        if (number == null || number2 == null) {
            return false;
        }
        boolean z = A0N;
        long jLongValue = number.longValue();
        if (z) {
            if (jLongValue <= 1.5E7d || number2.intValue() <= 200.0d) {
                return false;
            }
        } else if (jLongValue <= 30000000 || number2.intValue() <= 400) {
            return false;
        }
        return true;
    }

    @Override // p000X.InterfaceC55808Rq2
    public void AC6() {
        this.A0D.A00();
    }

    @Override // p000X.InterfaceC55808Rq2
    public /* bridge */ /* synthetic */ Object BAr() {
        Boolean bool = this.A0F;
        if (bool == null) {
            throw AnonymousClass001.A0P("Start Preview operation hasn't completed yet.");
        }
        if (bool.booleanValue()) {
            return this.A0E;
        }
        throw this.A01;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:299:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x02bd  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.QZs] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // p000X.InterfaceC55912RsE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void BtT(InterfaceC55937Rso interfaceC55937Rso, QMb qMb) {
        int i;
        int iIntValue;
        Number number;
        CaptureResult.Key key;
        boolean zA1P;
        float[] fArr;
        int[] iArr;
        float[] fArr2;
        Number number2;
        QYS qys;
        int iIntValue2;
        if (this.A0J) {
            Number number3 = (Number) qMb.A00(CaptureResult.CONTROL_AE_STATE);
            if (number3 != null && (iIntValue2 = number3.intValue()) != this.A00) {
                this.A00 = iIntValue2;
                C53389QFa c53389QFa = this.A06;
                if (c53389QFa != null) {
                    CallableC55032RXu callableC55032RXu = c53389QFa.A00;
                    C52888PvA c52888PvA = (C52888PvA) callableC55032RXu.A00;
                    if (c52888PvA.A0C && !c52888PvA.A0E && iIntValue2 == 1) {
                        c52888PvA.A02((CaptureRequest.Builder) callableC55032RXu.A02, (C54482R7p) callableC55032RXu.A01, 0L);
                    }
                }
            }
            if (this.A0K && (qys = this.A0B) != null) {
                ?? A01 = qys.A01(qMb);
                try {
                    RggbChannelVector rggbChannelVector = (RggbChannelVector) qMb.A00(CaptureResult.COLOR_CORRECTION_GAINS);
                    if (rggbChannelVector != null) {
                        float[] fArr3 = A0O;
                        rggbChannelVector.copyTo(fArr3, 0);
                        A01.A01(C53729QZs.A0H, fArr3);
                    }
                } catch (IllegalArgumentException unused) {
                }
                try {
                    ColorSpaceTransform colorSpaceTransform = (ColorSpaceTransform) qMb.A00(CaptureResult.COLOR_CORRECTION_TRANSFORM);
                    if (colorSpaceTransform != null) {
                        int[] iArr2 = A0P;
                        colorSpaceTransform.copyElements(iArr2, 0);
                        A01.A01(C53729QZs.A0I, iArr2);
                    }
                } catch (IllegalArgumentException unused2) {
                }
                InterfaceC55696Rmx interfaceC55696Rmx = this.A09;
                if (interfaceC55696Rmx != null) {
                    interfaceC55696Rmx.C6s(this);
                }
            }
            if (this.A0I) {
                qMb.A00(CaptureResult.SENSOR_EXPOSURE_TIME);
            }
            if (this.A04 != null) {
                int i2 = Build.VERSION.SDK_INT;
                if (i2 >= 36) {
                    try {
                        key = (CaptureResult.Key) CaptureResult.class.getField("EXTENSION_NIGHT_MODE_INDICATOR").get(null);
                    } catch (Exception unused3) {
                    }
                    if (key != null) {
                        Integer num = (Integer) qMb.A00(key);
                        if (num != null) {
                            try {
                                zA1P = AnonymousClass001.A1P(num.intValue(), 2);
                            } catch (Exception unused4) {
                                zA1P = false;
                            }
                        } else {
                            String str = Build.MANUFACTURER;
                            if ("samsung".equalsIgnoreCase(str)) {
                                if (i2 < 29 || (number2 = (Number) qMb.A00(new CaptureResult.Key("samsung.android.control.nightModeSuggestion", Integer.class))) == null) {
                                    zA1P = A02(qMb);
                                } else {
                                    zA1P = true;
                                    if (number2.intValue() != 1) {
                                        zA1P = false;
                                    }
                                }
                            } else if ("google".equalsIgnoreCase(str)) {
                                if (i2 >= 29 && (fArr2 = (float[]) qMb.A00(new CaptureResult.Key("com.google.pixel.experimental2019.GcamAE.Output", float[].class))) != null) {
                                    float f = fArr2[6];
                                    zA1P = true;
                                    if (f >= (!A0N ? -2.86d : -2.3d)) {
                                    }
                                }
                            } else if ("xiaomi".equalsIgnoreCase(str) || "oneplus".equalsIgnoreCase(str) || "oppo".equalsIgnoreCase(str)) {
                                String str2 = i2 >= 31 ? Build.SOC_MANUFACTURER : "";
                                Locale locale = Locale.ENGLISH;
                                if (str2.toLowerCase(locale).contains("mediatek") || str2.toLowerCase(locale).contains("mt")) {
                                    if (i2 >= 29) {
                                        CaptureResult.Key key2 = new CaptureResult.Key("com.mediatek.3afeature.aeLuxIndex", Integer.class);
                                        if (qMb.A00(key2) != null && ((Integer) qMb.A00(key2)).intValue() >= 470) {
                                            zA1P = true;
                                        }
                                    }
                                    zA1P = A02(qMb);
                                } else {
                                    if (i2 >= 29) {
                                        CaptureResult.Key key3 = new CaptureResult.Key("org.quic.camera2.statsconfigs.AECLuxIndex", Float.class);
                                        if (qMb.A00(key3) != null && ((Float) qMb.A00(key3)).floatValue() >= 385.0f) {
                                            zA1P = true;
                                        }
                                        zA1P = false;
                                    }
                                    zA1P = A02(qMb);
                                }
                            } else if ("tecno".equalsIgnoreCase(str)) {
                                if (i2 >= 29 && (iArr = (int[]) qMb.A00(new CaptureResult.Key("com.transsion.brightnessValue", int[].class))) != null) {
                                    zA1P = false;
                                    if (iArr[0] <= -5) {
                                        zA1P = true;
                                    }
                                }
                            } else if (!"vivo".equalsIgnoreCase(str)) {
                                if ("motorola".equalsIgnoreCase(str) && i2 >= 29) {
                                    CaptureResult.Key key4 = new CaptureResult.Key("com.lenovo.moto.envinfo.lux_std", Float.class);
                                    if (qMb.A00(key4) != null && ((Float) qMb.A00(key4)).floatValue() < 3.0f) {
                                        zA1P = true;
                                    }
                                    zA1P = false;
                                }
                                zA1P = A02(qMb);
                            } else if (i2 >= 29 && (fArr = (float[]) qMb.A00(new CaptureResult.Key("vivo.feedback.AECRealtimeDebugData", float[].class))) != null && fArr.length >= 2) {
                                zA1P = true;
                                if (fArr[1] > 370.0f) {
                                }
                            }
                        }
                        boolean z = A0M;
                        if (zA1P != z) {
                            A0M = zA1P;
                        } else {
                            int i3 = A0L + 1;
                            A0L = i3;
                            if (i3 >= 16) {
                                QFY qfy = this.A04;
                                int i4 = z ? 2 : 0;
                                R8G r8g = qfy.A00;
                                if (r8g.A02 != i4) {
                                    r8g.A02 = i4;
                                    C53958Qju.A00(new RR5(qfy, i4));
                                }
                                A0N = A0M;
                            }
                        }
                        A0L = 0;
                    }
                }
            }
            if (this.A05 != null) {
                ?? A1V = 0;
                A1V = 0;
                A1V = 0;
                if (Build.VERSION.SDK_INT >= 35) {
                    CaptureResult.Key key5 = null;
                    try {
                        key5 = (CaptureResult.Key) CaptureResult.class.getField("CONTROL_LOW_LIGHT_BOOST_STATE").get(null);
                    } catch (IllegalAccessException | IllegalArgumentException | NoSuchFieldException unused5) {
                    }
                    if (key5 != null && (number = (Number) qMb.A00(key5)) != null) {
                        A1V = AbstractC165627oS.A1V(number.intValue());
                    }
                }
                final QFZ qfz = this.A05;
                R8G r8g2 = qfz.A00;
                if (r8g2.A01 != A1V) {
                    r8g2.A01 = A1V;
                    C53958Qju.A00(new Runnable() { // from class: X.RN4
                        public static final String __redex_internal_original_name = "Camera2Device$6$$ExternalSyntheticLambda0";

                        @Override // java.lang.Runnable
                        public final void run() {
                        }
                    });
                }
            }
            if (this.A08 != null) {
                Number number4 = (Number) qMb.A00(CaptureResult.CONTROL_AF_STATE);
                if (number4 == null) {
                    InterfaceC55695Rmw interfaceC55695Rmw = this.A08;
                    if (interfaceC55695Rmw != null) {
                        if (number4 != null) {
                            boolean z2 = number4.intValue() == 4;
                            interfaceC55695Rmw.C6V(z2);
                        }
                    }
                } else {
                    InterfaceC55695Rmw interfaceC55695Rmw2 = this.A08;
                    if (interfaceC55695Rmw2 != null) {
                        int iIntValue3 = number4.intValue();
                        if (iIntValue3 == 1) {
                            this.A0H = true;
                        } else if (this.A0H) {
                            if (iIntValue3 == 2) {
                                interfaceC55695Rmw2.C6V(true);
                            } else if (iIntValue3 == 6) {
                                interfaceC55695Rmw2.C6V(false);
                            }
                            this.A0H = false;
                        }
                    }
                    int iIntValue4 = number4.intValue();
                    if (iIntValue4 == 4 || iIntValue4 == 5) {
                    }
                }
            }
            QIN qin = this.A07;
            QIN.A00(qin);
            if ((qin.A00 & 1) != 0) {
                A00(interfaceC55937Rso);
                return;
            }
            QIN.A00(qin);
            if ((qin.A00 & 2) != 0) {
                A01(interfaceC55937Rso);
                return;
            }
            QIN.A00(qin);
            if (qin.A00 != 4) {
                QIN.A00(qin);
                if (qin.A00 == 8) {
                    i = 16;
                    Integer num2 = (Integer) qMb.A00(CaptureResult.CONTROL_AE_STATE);
                    this.A0G = num2;
                    if (num2 != null && num2.intValue() != 5) {
                        return;
                    }
                } else {
                    QIN.A00(qin);
                    if (qin.A00 == 16) {
                        Integer num3 = (Integer) qMb.A00(CaptureResult.CONTROL_AE_STATE);
                        this.A0G = num3;
                        if (num3 != null && num3.intValue() == 5) {
                            return;
                        }
                    } else {
                        QIN.A00(qin);
                        if (qin.A00 == 32) {
                            i = 64;
                            Integer num4 = (Integer) qMb.A00(CaptureResult.CONTROL_AE_STATE);
                            this.A0G = num4;
                            if (num4 != null && num4.intValue() != 1) {
                                return;
                            }
                        } else {
                            QIN.A00(qin);
                            if (qin.A00 != 64) {
                                return;
                            }
                            Integer num5 = (Integer) qMb.A00(CaptureResult.CONTROL_AE_STATE);
                            this.A0G = num5;
                            if (num5 != null && num5.intValue() == 1) {
                                return;
                            }
                        }
                    }
                }
                QIN.A00(qin);
                qin.A00 = i;
                return;
            }
            this.A0G = (Integer) qMb.A00(CaptureResult.CONTROL_AE_STATE);
            Number number5 = (Number) qMb.A00(CaptureResult.CONTROL_AF_STATE);
            if (number5 != null && (iIntValue = number5.intValue()) != 4 && iIntValue != 5) {
                return;
            }
            QIN.A00(qin);
            if (qin.A00 != 4) {
                return;
            }
            QIN.A00(qin);
            qin.A00 = 0;
            this.A0D.A01();
        }
    }

    @Override // p000X.InterfaceC55912RsE
    public void BtZ(C53391QFc c53391QFc) {
        if (this.A0J) {
            QIN qin = this.A07;
            QIN.A00(qin);
            if ((qin.A00 & 1) == 0) {
                QIN.A00(qin);
                if ((qin.A00 & 2) == 0) {
                    return;
                }
            }
            QIN.A00(qin);
            qin.A00 = 0;
            this.A0F = false;
            this.A01 = new C55160RbY(AbstractC10760Rg.A0V("Failed to start operation. Reason: ", c53391QFc.A00));
            QMZ qmz = this.A03;
            if (qmz != null) {
                qmz.A00();
            }
            this.A0D.A01();
        }
    }

    @Override // p000X.InterfaceC55912RsE
    public void Btk(InterfaceC55937Rso interfaceC55937Rso) {
        if (this.A0J) {
            QIN qin = this.A07;
            QIN.A00(qin);
            if ((qin.A00 & 1) != 0) {
                A00(interfaceC55937Rso);
            }
            QIN.A00(qin);
            if ((qin.A00 & 2) != 0) {
                A01(interfaceC55937Rso);
            }
        }
    }

    @Override // p000X.InterfaceC55912RsE
    public void CDd(int i) {
    }
}
