package p000X;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class KZE implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$5";
    public final /* synthetic */ C41601rw A00;
    public final /* synthetic */ D50 A01;
    public final /* synthetic */ C37105Hic A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;
    public final /* synthetic */ boolean A05;

    public KZE(C41601rw c41601rw, D50 d50, C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g, boolean z) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = c37105Hic;
        this.A01 = d50;
        this.A00 = c41601rw;
        this.A05 = z;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x01be: IGET (r1 I:X.Jnk) = (r5 I:X.KZE) X.KZE.A03 X.Jnk, block:B:133:0x01be */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f5 A[PHI: r11
      0x00f5: PHI (r11v2 int) = (r11v0 int), (r11v4 int) binds: [B:71:0x00f3, B:57:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0110 A[PHI: r2 r11
      0x0110: PHI (r2v3 java.lang.Integer) = (r2v2 java.lang.Integer), (r2v7 java.lang.Integer) binds: [B:80:0x010e, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]
      0x0110: PHI (r11v5 int) = (r11v1 int), (r11v7 int) binds: [B:80:0x010e, B:27:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.KZE] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ?? r5;
        EnumC41571rt enumC41571rt;
        int iIntValue;
        Integer num;
        int i;
        float f;
        float f2;
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "color_calculations");
            C03G c03g = this.A04;
            C37105Hic c37105Hic = this.A02;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            Paint paint = c37105Hic.A0B;
            D50 d50 = this.A01;
            C41601rw c41601rw = this.A00;
            boolean z = this.A05;
            if (z) {
                enumC41571rt = EnumC41571rt.A0m;
            } else if (d50.A03.intValue() == 0 || (iIntValue = d50.A02.intValue()) == 0 || iIntValue == 1 || iIntValue == 2) {
                enumC41571rt = EnumC41571rt.A0l;
            } else {
                if (iIntValue != 3) {
                    throw C18N.A16();
                }
                enumC41571rt = EnumC41571rt.A07;
            }
            paint.setColor(c41601rw.A00(enumC41571rt));
            Integer num2 = d50.A02;
            boolean zA00 = AbstractC40384JCb.A00(c41601rw, num2);
            boolean z2 = c37105Hic.A08;
            if (z || z2) {
                num = d50.A03;
                int iIntValue2 = num.intValue();
                if (z2) {
                    f = 0.34f;
                    i = 2;
                    if (iIntValue2 != 0) {
                        int iIntValue3 = num2.intValue();
                        if (iIntValue3 != 0 && iIntValue3 != 1 && iIntValue3 != 2) {
                            if (iIntValue3 != 3) {
                                throw C18N.A16();
                            }
                            f = 0.92f;
                            if (zA00) {
                                f = 0.4f;
                            }
                        }
                    } else {
                        int iIntValue4 = num2.intValue();
                        if (iIntValue4 != 0 && iIntValue4 != 1 && iIntValue4 != 2) {
                            if (iIntValue4 != 3) {
                                throw C18N.A16();
                            }
                            f = 0.44f;
                            if (!zA00) {
                                f = 1.0f;
                            }
                        }
                    }
                    if (!zA00) {
                        f = 0.7f;
                    }
                } else {
                    i = 2;
                    if (iIntValue2 != 0) {
                        int iIntValue5 = num2.intValue();
                        if (iIntValue5 == 0 || iIntValue5 == 1 || iIntValue5 == 2) {
                            f = 0.34f;
                            if (!zA00) {
                            }
                        } else {
                            if (iIntValue5 != 3) {
                                throw C18N.A16();
                            }
                            f = 0.92f;
                            if (zA00) {
                            }
                        }
                    } else {
                        int iIntValue6 = num2.intValue();
                        if (iIntValue6 == 0 || iIntValue6 == 1 || iIntValue6 == 2) {
                            f = 0.8f;
                            if (zA00) {
                                f = 0.48f;
                            }
                        } else {
                            if (iIntValue6 != 3) {
                                throw C18N.A16();
                            }
                            f = 0.44f;
                            if (!zA00) {
                            }
                        }
                    }
                }
            } else {
                num = d50.A03;
                i = 2;
                if (num.intValue() != 0) {
                    int iIntValue7 = num2.intValue();
                    f = 0.1f;
                    if (iIntValue7 == 0 || iIntValue7 == 1 || iIntValue7 == 2) {
                        if (!zA00) {
                            f = 0.07f;
                        }
                    } else {
                        if (iIntValue7 != 3) {
                            throw C18N.A16();
                        }
                        if (zA00) {
                        }
                    }
                } else {
                    int iIntValue8 = num2.intValue();
                    if (iIntValue8 != 0 && iIntValue8 != 1 && iIntValue8 != 2 && iIntValue8 != 3) {
                        throw C18N.A16();
                    }
                    f = 0.17f;
                    if (zA00) {
                        f = 0.2f;
                    }
                }
            }
            int iA0A = AbstractC36435HSq.A0A(255.0f, f);
            boolean zA002 = AbstractC40384JCb.A00(c41601rw, num2);
            boolean z3 = c37105Hic.A08;
            if (z || z3) {
                f2 = 0.08f;
                if (num.intValue() != 0) {
                    int iIntValue9 = num2.intValue();
                    if (iIntValue9 != 0 && iIntValue9 != 1 && iIntValue9 != i) {
                        if (iIntValue9 != 3) {
                            throw C18N.A16();
                        }
                        f2 = 0.5f;
                    }
                } else {
                    int iIntValue10 = num2.intValue();
                    if (iIntValue10 != 0 && iIntValue10 != 1 && iIntValue10 != i && iIntValue10 != 3) {
                        throw C18N.A16();
                    }
                }
                if (zA002) {
                    f2 = 0.1f;
                }
            } else {
                f2 = 0.04f;
                if (num.intValue() != 0) {
                    int iIntValue11 = num2.intValue();
                    if (iIntValue11 != 0 && iIntValue11 != 1 && iIntValue11 != i) {
                        if (iIntValue11 != 3) {
                            throw C18N.A16();
                        }
                        f2 = 0.65f;
                    }
                } else {
                    int iIntValue12 = num2.intValue();
                    if (iIntValue12 != 0 && iIntValue12 != 1 && iIntValue12 != i && iIntValue12 != 3) {
                        throw C18N.A16();
                    }
                }
                if (zA002) {
                    f2 = 0.05f;
                }
            }
            int iA0A2 = AbstractC36435HSq.A0A(255.0f, f2);
            c37105Hic.setAlpha(iA0A);
            ValueAnimator valueAnimator = c37105Hic.A04;
            if (valueAnimator != null) {
                valueAnimator.setIntValues(iA0A, iA0A2);
            }
            c37105Hic.A05 = d50;
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "color_calculations", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(r5.A03, "color_calculations");
            throw th;
        }
    }
}
