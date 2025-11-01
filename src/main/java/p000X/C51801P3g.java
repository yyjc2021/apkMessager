package p000X;

import android.graphics.Rect;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.P3g */
/* loaded from: classes10.dex */
public final class C51801P3g extends AbstractC53883Qhv implements Cloneable {
    public Rect A00;
    public Rect A01;
    public QYE A02;
    public C53992Qki A03;
    public C53992Qki A04;
    public C53992Qki A05;
    public C53992Qki A06;
    public C53992Qki A07;
    public Boolean A08;
    public Boolean A09;
    public Boolean A0A;
    public Boolean A0B;
    public Boolean A0C;
    public Boolean A0D;
    public Boolean A0E;
    public Boolean A0F;
    public Boolean A0G;
    public Boolean A0H;
    public Boolean A0I;
    public Boolean A0J;
    public Boolean A0K;
    public Boolean A0L;
    public Boolean A0M;
    public Double A0N;
    public Double A0O;
    public Double A0P;
    public Float A0Q;
    public Float A0R;
    public Float A0S;
    public Float A0T;
    public Integer A0U;
    public Integer A0V;
    public Integer A0W;
    public Integer A0X;
    public Integer A0Y;
    public Integer A0Z;
    public Integer A0a;
    public Integer A0b;
    public Integer A0c;
    public Integer A0d;
    public Integer A0e;
    public Integer A0f;
    public Integer A0g;
    public Integer A0h;
    public Integer A0i;
    public Integer A0j;
    public Integer A0k;
    public Integer A0l;
    public Long A0m;
    public Long A0n;
    public Long A0o;
    public String A0p;
    public HashMap A0q;
    public List A0r;
    public List A0s;
    public float[] A0t;
    public int[] A0u;
    public int[] A0v;

    public static void A00(C51801P3g c51801P3g, C53393QFe c53393QFe, int i) {
        c51801P3g.A02(c53393QFe, Integer.valueOf(i));
    }

    public static void A01(C51801P3g c51801P3g, C53393QFe c53393QFe, boolean z) {
        c51801P3g.A02(c53393QFe, Boolean.valueOf(z));
    }

    private void A02(C53393QFe c53393QFe, Object obj) {
        int i = c53393QFe.A00;
        switch (i) {
            case 0:
                this.A0B = (Boolean) obj;
                return;
            case 1:
                this.A0M = (Boolean) obj;
                return;
            case 2:
                if (AbstractC50864Ofz.A1a(QYE.A0Q, this.A02)) {
                    C06D.A02(obj);
                    boolean zA1U = AnonymousClass001.A1U(obj);
                    A00(this, AbstractC53883Qhv.A0t, zA1U ? 17 : 0);
                    if (zA1U) {
                        A01(this, AbstractC53883Qhv.A0s, false);
                        return;
                    }
                    return;
                }
                return;
            case 3:
                this.A0L = (Boolean) obj;
                return;
            case 4:
                this.A0I = (Boolean) obj;
                return;
            case 5:
                this.A0F = (Boolean) obj;
                return;
            case 6:
                this.A08 = (Boolean) obj;
                return;
            case 7:
            case 16:
            case 28:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 57:
            case 59:
            case 61:
            case 64:
            default:
                throw AbstractC50864Ofz.A11("Cannot directly set: ", i);
            case 8:
                this.A0K = (Boolean) obj;
                return;
            case 9:
                this.A0a = (Integer) obj;
                return;
            case 10:
                C06D.A02(obj);
                int iA01 = AnonymousClass001.A01(obj);
                this.A0Z = Integer.valueOf(iA01 != -1 ? iA01 : 0);
                return;
            case 11:
                this.A0U = (Integer) obj;
                return;
            case 12:
                this.A0W = (Integer) obj;
                return;
            case 13:
                this.A0Y = (Integer) obj;
                return;
            case 14:
                this.A0c = (Integer) obj;
                return;
            case 15:
                this.A0d = (Integer) obj;
                return;
            case 17:
                this.A0g = (Integer) obj;
                return;
            case 18:
            case 52:
                return;
            case 19:
                this.A0h = (Integer) obj;
                return;
            case 20:
                this.A0j = (Integer) obj;
                return;
            case 21:
                this.A0f = (Integer) obj;
                return;
            case 22:
                this.A0b = (Integer) obj;
                return;
            case 23:
                this.A0i = (Integer) obj;
                return;
            case 24:
                this.A0k = (Integer) obj;
                return;
            case 25:
                this.A0l = (Integer) obj;
                return;
            case 26:
                this.A0T = (Float) obj;
                return;
            case 27:
                this.A0n = (Long) obj;
                return;
            case 30:
                this.A0N = (Double) obj;
                return;
            case 31:
                this.A0P = (Double) obj;
                return;
            case 32:
                this.A0O = (Double) obj;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C53992Qki c53992Qki = (C53992Qki) obj;
                this.A05 = c53992Qki;
                this.A01 = c53992Qki != null ? new Rect(0, 0, c53992Qki.A02, c53992Qki.A01) : null;
                return;
            case 34:
                C53992Qki c53992Qki2 = (C53992Qki) obj;
                this.A04 = c53992Qki2;
                this.A00 = c53992Qki2 != null ? new Rect(0, 0, c53992Qki2.A02, c53992Qki2.A01) : null;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                this.A06 = (C53992Qki) obj;
                return;
            case 36:
                this.A03 = (C53992Qki) obj;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                this.A0r = QUV.A00((List) obj);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                this.A0s = QUV.A00((List) obj);
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int[] iArr = (int[]) obj;
                if (iArr == null || iArr.length != 2) {
                    return;
                }
                int[] iArr2 = this.A0v;
                iArr2[0] = iArr[0];
                iArr2[1] = iArr[1];
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                this.A0p = (String) obj;
                return;
            case 44:
                this.A0E = (Boolean) obj;
                return;
            case 45:
                this.A09 = (Boolean) obj;
                return;
            case 46:
                this.A0m = (Long) obj;
                return;
            case 47:
                this.A0X = (Integer) obj;
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                this.A0Q = (Float) obj;
                return;
            case 49:
                this.A0t = (float[]) obj;
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                this.A0V = (Integer) obj;
                return;
            case 51:
                this.A0u = (int[]) obj;
                return;
            case 53:
                this.A0A = (Boolean) obj;
                return;
            case 54:
                this.A0S = (Float) obj;
                return;
            case 55:
                this.A0q = (HashMap) obj;
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                this.A0C = (Boolean) obj;
                return;
            case 58:
                this.A07 = (C53992Qki) obj;
                return;
            case 60:
                this.A0J = (Boolean) obj;
                return;
            case 62:
                this.A0o = (Long) obj;
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                this.A0G = (Boolean) obj;
                return;
            case 65:
                this.A0e = (Integer) obj;
                return;
            case 66:
                this.A0D = (Boolean) obj;
                return;
            case 67:
                this.A0R = (Float) obj;
                return;
            case 68:
                this.A0H = (Boolean) obj;
                return;
        }
    }

    public boolean A06(C52802Ptd c52802Ptd) {
        boolean z;
        Integer num;
        if (c52802Ptd.A14) {
            A00(this, AbstractC53883Qhv.A0B, c52802Ptd.A0C);
            z = true;
        } else {
            z = false;
        }
        if (c52802Ptd.A10) {
            A00(this, AbstractC53883Qhv.A09, c52802Ptd.A0B);
            z = true;
        }
        if (c52802Ptd.A1I) {
            A01(this, AbstractC53883Qhv.A0W, c52802Ptd.A1H);
            z = true;
        }
        if (c52802Ptd.A1o) {
            A01(this, AbstractC53883Qhv.A0Z, c52802Ptd.A1n);
            z = true;
        }
        if (c52802Ptd.A1e) {
            A01(this, AbstractC53883Qhv.A0Y, c52802Ptd.A1d);
            z = true;
        }
        if (c52802Ptd.A1V) {
            A01(this, AbstractC53883Qhv.A0X, c52802Ptd.A1U);
            z = true;
        }
        if (c52802Ptd.A1g) {
            A01(this, AbstractC53883Qhv.A0s, c52802Ptd.A1f);
            z = true;
        }
        if (c52802Ptd.A0n) {
            A01(this, AbstractC53883Qhv.A0P, c52802Ptd.A0m);
            z = true;
        }
        if (c52802Ptd.A0r) {
            A01(this, AbstractC53883Qhv.A0R, c52802Ptd.A0q);
            z = true;
        }
        if (c52802Ptd.A1b) {
            A00(this, AbstractC53883Qhv.A0p, c52802Ptd.A0L);
            z = true;
        }
        if (c52802Ptd.A1a) {
            A02(AbstractC53883Qhv.A0o, c52802Ptd.A1u);
            z = true;
        }
        if (c52802Ptd.A17) {
            A00(this, AbstractC53883Qhv.A0E, c52802Ptd.A0D);
            z = true;
        }
        if (c52802Ptd.A0l) {
            A01(this, AbstractC53883Qhv.A0O, c52802Ptd.A0k);
            z = true;
        }
        if (c52802Ptd.A1P) {
            A02(AbstractC53883Qhv.A0d, Float.valueOf(c52802Ptd.A05));
            z = true;
        }
        if (c52802Ptd.A19) {
            A01(this, AbstractC53883Qhv.A0U, c52802Ptd.A18);
            z = true;
        }
        if (c52802Ptd.A0h) {
            A01(this, AbstractC53883Qhv.A0M, c52802Ptd.A0g);
            z = true;
        }
        if (c52802Ptd.A0f) {
            A02(AbstractC53883Qhv.A02, c52802Ptd.A0a);
            z = true;
        }
        if (c52802Ptd.A1p) {
            A00(this, AbstractC53883Qhv.A10, c52802Ptd.A0O);
            z = true;
        }
        if (c52802Ptd.A0d) {
            A00(this, AbstractC53883Qhv.A00, c52802Ptd.A07);
            z = true;
        }
        if (c52802Ptd.A0x) {
            A00(this, AbstractC53883Qhv.A07, c52802Ptd.A09);
            z = true;
        }
        if (c52802Ptd.A1M) {
            A00(this, AbstractC53883Qhv.A0a, c52802Ptd.A0F);
            z = true;
        }
        if (c52802Ptd.A1N) {
            A00(this, AbstractC53883Qhv.A0b, c52802Ptd.A0G);
            z = true;
        }
        if (c52802Ptd.A1O) {
            A02(AbstractC53883Qhv.A0c, c52802Ptd.A0T);
            z = true;
        }
        if (c52802Ptd.A1X) {
            A00(this, AbstractC53883Qhv.A0j, c52802Ptd.A0J);
            z = true;
        }
        if (c52802Ptd.A1W) {
            A00(this, AbstractC53883Qhv.A0h, c52802Ptd.A0I);
            z = true;
        }
        if (c52802Ptd.A1L) {
            A00(this, AbstractC53883Qhv.A0L, c52802Ptd.A0E);
            z = true;
        }
        if (c52802Ptd.A13) {
            A02(AbstractC53883Qhv.A0A, Long.valueOf(c52802Ptd.A0Q));
            z = true;
        }
        if (c52802Ptd.A0y) {
            A00(this, AbstractC53883Qhv.A08, c52802Ptd.A0A);
            z = true;
        }
        if (c52802Ptd.A0e) {
            A02(AbstractC53883Qhv.A01, Float.valueOf(c52802Ptd.A03));
            z = true;
        }
        if (c52802Ptd.A0u) {
            A02(AbstractC53883Qhv.A04, c52802Ptd.A1s);
            z = true;
        }
        if (c52802Ptd.A0v) {
            A00(this, AbstractC53883Qhv.A05, c52802Ptd.A08);
            z = true;
        }
        if (c52802Ptd.A0w) {
            A02(AbstractC53883Qhv.A06, c52802Ptd.A1t);
            z = true;
        }
        if (c52802Ptd.A1h) {
            A00(this, AbstractC53883Qhv.A0t, c52802Ptd.A0M);
            z = true;
        }
        if (c52802Ptd.A1r) {
            A00(this, AbstractC53883Qhv.A12, c52802Ptd.A0P);
            z = true;
        }
        if (c52802Ptd.A1i) {
            A02(AbstractC53883Qhv.A0u, Float.valueOf(c52802Ptd.A06));
            z = true;
        }
        if (c52802Ptd.A1E) {
            A02(AbstractC53883Qhv.A0J, Long.valueOf(c52802Ptd.A0R));
            z = true;
        }
        if (c52802Ptd.A1A) {
            A02(AbstractC53883Qhv.A0F, Double.valueOf(c52802Ptd.A00));
            z = true;
        }
        if (c52802Ptd.A1C) {
            A02(AbstractC53883Qhv.A0H, Double.valueOf(c52802Ptd.A02));
            z = true;
        }
        if (c52802Ptd.A1B) {
            A02(AbstractC53883Qhv.A0G, Double.valueOf(c52802Ptd.A01));
            z = true;
        }
        if (c52802Ptd.A1D) {
            A02(AbstractC53883Qhv.A0I, c52802Ptd.A0Z);
            z = true;
        }
        if (c52802Ptd.A16) {
            A02(AbstractC53883Qhv.A0D, c52802Ptd.A0b);
            z = true;
        }
        if (c52802Ptd.A1T) {
            A02(AbstractC53883Qhv.A0g, c52802Ptd.A0c);
            z = true;
        }
        if (c52802Ptd.A1c) {
            A02(AbstractC53883Qhv.A0r, c52802Ptd.A0V);
            z = true;
        }
        if (c52802Ptd.A1Y) {
            A02(AbstractC53883Qhv.A0l, c52802Ptd.A0U);
            z = true;
        }
        if (c52802Ptd.A1q) {
            A02(AbstractC53883Qhv.A11, c52802Ptd.A0X);
            z = true;
        }
        if (c52802Ptd.A1m) {
            A02(AbstractC53883Qhv.A0z, c52802Ptd.A0W);
            z = true;
        }
        if (c52802Ptd.A1k) {
            if (Boolean.TRUE.equals(this.A02.A02(QYE.A0r)) && (num = c52802Ptd.A0Y) != null && num.intValue() < 1000) {
                throw AnonymousClass001.A0T("Frame Rate normalization is enabled. Cannot set frame rate below 1000");
            }
            A02(AbstractC53883Qhv.A0x, c52802Ptd.A0Y);
            z = true;
        }
        if (c52802Ptd.A12) {
            A01(this, AbstractC53883Qhv.A0S, c52802Ptd.A11);
            z = true;
        }
        if (c52802Ptd.A0j) {
            A01(this, AbstractC53883Qhv.A0N, c52802Ptd.A0i);
            z = true;
        }
        if (c52802Ptd.A0z) {
            A02(AbstractC53883Qhv.A0m, null);
            z = true;
        }
        if (c52802Ptd.A0p) {
            A01(this, AbstractC53883Qhv.A0Q, c52802Ptd.A0o);
            z = true;
        }
        if (c52802Ptd.A1S) {
            A00(this, AbstractC53883Qhv.A0f, c52802Ptd.A0H);
            z = true;
        }
        if (c52802Ptd.A0t) {
            A01(this, AbstractC53883Qhv.A03, c52802Ptd.A0s);
            z = true;
        }
        if (c52802Ptd.A15) {
            A02(AbstractC53883Qhv.A0C, Float.valueOf(c52802Ptd.A04));
            z = true;
        }
        if (c52802Ptd.A1j) {
            A02(AbstractC53883Qhv.A0w, Long.valueOf(c52802Ptd.A0S));
            z = true;
        }
        if (c52802Ptd.A1G) {
            A01(this, AbstractC53883Qhv.A0K, c52802Ptd.A1F);
            z = true;
        }
        if (!c52802Ptd.A1R) {
            return z;
        }
        A01(this, AbstractC53883Qhv.A0e, c52802Ptd.A1Q);
        return true;
    }

    public Object clone() {
        return super.clone();
    }
}
