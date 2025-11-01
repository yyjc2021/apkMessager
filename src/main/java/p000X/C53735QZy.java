package p000X;

import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.QZy */
/* loaded from: classes10.dex */
public final class C53735QZy {
    public double A00;
    public double A01;
    public double A02;
    public float A03;
    public float A04;
    public float A05;
    public float A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public int A0C;
    public int A0D;
    public int A0E;
    public int A0F;
    public int A0G;
    public int A0H;
    public int A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;
    public int A0N;
    public int A0O;
    public int A0P;
    public long A0Q;
    public long A0R;
    public long A0S;
    public C53992Qki A0T;
    public C53992Qki A0U;
    public C53992Qki A0V;
    public C53992Qki A0W;
    public C53992Qki A0X;
    public Integer A0Y;
    public String A0Z;
    public HashMap A0a = AnonymousClass001.A0w();
    public List A0b;
    public List A0c;
    public boolean A0d;
    public boolean A0e;
    public boolean A0f;
    public boolean A0g;
    public boolean A0h;
    public boolean A0i;
    public boolean A0j;
    public boolean A0k;
    public boolean A0l;
    public boolean A0m;
    public boolean A0n;
    public boolean A0o;
    public boolean A0p;
    public boolean A0q;
    public boolean A0r;
    public boolean A0s;
    public boolean A0t;
    public boolean A0u;
    public boolean A0v;
    public boolean A0w;
    public boolean A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;
    public boolean A1B;
    public boolean A1C;
    public boolean A1D;
    public boolean A1E;
    public boolean A1F;
    public boolean A1G;
    public boolean A1H;
    public boolean A1I;
    public boolean A1J;
    public boolean A1K;
    public boolean A1L;
    public boolean A1M;
    public boolean A1N;
    public boolean A1O;
    public boolean A1P;
    public boolean A1Q;
    public boolean A1R;
    public boolean A1S;
    public boolean A1T;
    public boolean A1U;
    public boolean A1V;
    public boolean A1W;
    public boolean A1X;
    public boolean A1Y;
    public boolean A1Z;
    public boolean A1a;
    public boolean A1b;
    public boolean A1c;
    public boolean A1d;
    public boolean A1e;
    public boolean A1f;
    public boolean A1g;
    public boolean A1h;
    public boolean A1i;
    public boolean A1j;
    public boolean A1k;
    public boolean A1l;
    public boolean A1m;
    public boolean A1n;
    public boolean A1o;
    public boolean A1p;
    public boolean A1q;
    public boolean A1r;
    public float[] A1s;
    public int[] A1t;
    public int[] A1u;

    public static void A00(C53393QFe c53393QFe, C53735QZy c53735QZy, int i) {
        c53735QZy.A02(c53393QFe, Integer.valueOf(i));
    }

    public C52802Ptd A01() {
        boolean z = this.A1U;
        if (z && this.A1n) {
            throw AnonymousClass001.A0P("Unable to build setting modifications, video stabilization will not work correctly if optical stabilization is also enabled, please enable one at a time only.");
        }
        C52802Ptd c52802Ptd = new C52802Ptd();
        c52802Ptd.A17 = this.A17;
        c52802Ptd.A1P = this.A1P;
        c52802Ptd.A0d = this.A0d;
        c52802Ptd.A0x = this.A0x;
        c52802Ptd.A0n = this.A0n;
        c52802Ptd.A0r = this.A0r;
        c52802Ptd.A14 = this.A14;
        c52802Ptd.A0l = this.A0l;
        c52802Ptd.A10 = this.A10;
        c52802Ptd.A16 = this.A16;
        c52802Ptd.A1M = this.A1M;
        c52802Ptd.A1N = this.A1N;
        c52802Ptd.A1O = this.A1O;
        c52802Ptd.A1T = this.A1T;
        c52802Ptd.A1X = this.A1X;
        c52802Ptd.A1Y = this.A1Y;
        c52802Ptd.A1q = this.A1q;
        c52802Ptd.A1Z = this.A1Z;
        c52802Ptd.A1b = this.A1b;
        c52802Ptd.A1a = this.A1a;
        c52802Ptd.A1c = this.A1c;
        c52802Ptd.A1h = this.A1h;
        c52802Ptd.A1o = this.A1o;
        c52802Ptd.A1e = this.A1e;
        c52802Ptd.A1V = this.A1V;
        c52802Ptd.A1m = this.A1m;
        c52802Ptd.A1k = this.A1k;
        c52802Ptd.A1p = this.A1p;
        c52802Ptd.A1r = this.A1r;
        c52802Ptd.A1i = this.A1i;
        c52802Ptd.A1I = this.A1I;
        c52802Ptd.A1g = this.A1g;
        c52802Ptd.A1A = this.A1A;
        c52802Ptd.A1C = this.A1C;
        c52802Ptd.A1B = this.A1B;
        c52802Ptd.A1D = this.A1D;
        c52802Ptd.A1E = this.A1E;
        c52802Ptd.A1W = this.A1W;
        c52802Ptd.A1l = this.A1l;
        c52802Ptd.A1L = this.A1L;
        c52802Ptd.A13 = this.A13;
        c52802Ptd.A19 = this.A19;
        c52802Ptd.A0h = this.A0h;
        c52802Ptd.A0f = this.A0f;
        c52802Ptd.A12 = this.A12;
        c52802Ptd.A0j = this.A0j;
        c52802Ptd.A0y = this.A0y;
        c52802Ptd.A0e = this.A0e;
        c52802Ptd.A0u = this.A0u;
        c52802Ptd.A0v = this.A0v;
        c52802Ptd.A0w = this.A0w;
        c52802Ptd.A0z = this.A0z;
        c52802Ptd.A0p = this.A0p;
        c52802Ptd.A1K = this.A1K;
        c52802Ptd.A1S = this.A1S;
        c52802Ptd.A0t = this.A0t;
        c52802Ptd.A15 = this.A15;
        c52802Ptd.A1j = this.A1j;
        c52802Ptd.A1G = this.A1G;
        c52802Ptd.A1R = this.A1R;
        c52802Ptd.A0D = this.A0D;
        c52802Ptd.A05 = this.A05;
        c52802Ptd.A07 = this.A07;
        c52802Ptd.A09 = this.A09;
        c52802Ptd.A0m = this.A0m;
        c52802Ptd.A0q = this.A0q;
        c52802Ptd.A0C = this.A0C;
        c52802Ptd.A0k = this.A0k;
        c52802Ptd.A0B = this.A0B;
        c52802Ptd.A0b = this.A0b;
        c52802Ptd.A0F = this.A0F;
        c52802Ptd.A0G = this.A0G;
        c52802Ptd.A0T = this.A0T;
        c52802Ptd.A0c = this.A0c;
        c52802Ptd.A0J = this.A0J;
        c52802Ptd.A0U = this.A0U;
        c52802Ptd.A0X = this.A0X;
        c52802Ptd.A0K = this.A0K;
        c52802Ptd.A0L = this.A0L;
        c52802Ptd.A1u = this.A1u;
        c52802Ptd.A0V = this.A0V;
        c52802Ptd.A0M = this.A0M;
        c52802Ptd.A1n = this.A1n;
        c52802Ptd.A1d = this.A1d;
        c52802Ptd.A1U = z;
        c52802Ptd.A0W = this.A0W;
        c52802Ptd.A0Y = this.A0Y;
        c52802Ptd.A0O = this.A0O;
        c52802Ptd.A0P = this.A0P;
        c52802Ptd.A06 = this.A06;
        c52802Ptd.A1H = this.A1H;
        c52802Ptd.A1f = this.A1f;
        c52802Ptd.A00 = this.A00;
        c52802Ptd.A02 = this.A02;
        c52802Ptd.A01 = this.A01;
        c52802Ptd.A0Z = this.A0Z;
        c52802Ptd.A0R = this.A0R;
        c52802Ptd.A0I = this.A0I;
        c52802Ptd.A0N = this.A0N;
        c52802Ptd.A0E = this.A0E;
        c52802Ptd.A0Q = this.A0Q;
        c52802Ptd.A0A = this.A0A;
        c52802Ptd.A18 = this.A18;
        c52802Ptd.A0g = this.A0g;
        c52802Ptd.A0a = this.A0a;
        c52802Ptd.A11 = this.A11;
        c52802Ptd.A0i = this.A0i;
        c52802Ptd.A03 = this.A03;
        c52802Ptd.A1s = this.A1s;
        c52802Ptd.A08 = this.A08;
        c52802Ptd.A1t = this.A1t;
        c52802Ptd.A0o = this.A0o;
        c52802Ptd.A1J = this.A1J;
        c52802Ptd.A0H = this.A0H;
        c52802Ptd.A0s = this.A0s;
        c52802Ptd.A04 = this.A04;
        c52802Ptd.A0S = this.A0S;
        c52802Ptd.A1F = this.A1F;
        c52802Ptd.A1Q = this.A1Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52802Ptd;
    }

    public void A02(C53393QFe c53393QFe, Object obj) {
        int i = c53393QFe.A00;
        switch (i) {
            case 0:
                this.A0m = AnonymousClass001.A1U(obj);
                this.A0n = true;
                return;
            case 1:
                this.A0q = AnonymousClass001.A1U(obj);
                this.A0r = true;
                return;
            case 2:
                this.A1H = AnonymousClass001.A1U(obj);
                this.A1I = true;
                return;
            case 3:
                this.A1n = AnonymousClass001.A1U(obj);
                this.A1o = true;
                return;
            case 4:
                this.A1U = AnonymousClass001.A1U(obj);
                this.A1V = true;
                return;
            case 5:
                this.A18 = AnonymousClass001.A1U(obj);
                this.A19 = true;
                return;
            case 6:
                this.A0g = AnonymousClass001.A1U(obj);
                this.A0h = true;
                return;
            case 7:
            case 16:
            case 28:
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 61:
            case 64:
            default:
                throw AbstractC50864Ofz.A11("Invalid Settings key: ", i);
            case 8:
                this.A1f = AnonymousClass001.A1U(obj);
                this.A1g = true;
                return;
            case 9:
                this.A0D = AnonymousClass001.A01(obj);
                this.A17 = true;
                return;
            case 10:
                this.A0C = AnonymousClass001.A01(obj);
                this.A14 = true;
                return;
            case 11:
                this.A07 = AnonymousClass001.A01(obj);
                this.A0d = true;
                return;
            case 12:
                this.A09 = AnonymousClass001.A01(obj);
                this.A0x = true;
                return;
            case 13:
                this.A0B = AnonymousClass001.A01(obj);
                this.A10 = true;
                return;
            case 14:
                this.A0F = AnonymousClass001.A01(obj);
                this.A1M = true;
                return;
            case 15:
                this.A0G = AnonymousClass001.A01(obj);
                this.A1N = true;
                return;
            case 17:
                this.A0J = AnonymousClass001.A01(obj);
                this.A1X = true;
                return;
            case 18:
                this.A0K = AnonymousClass001.A01(obj);
                this.A1Z = true;
                return;
            case 19:
                this.A0L = AnonymousClass001.A01(obj);
                this.A1b = true;
                return;
            case 20:
                this.A0Y = (Integer) obj;
                this.A1k = true;
                return;
            case 21:
                this.A0I = AnonymousClass001.A01(obj);
                this.A1W = true;
                return;
            case 22:
                this.A0E = AnonymousClass001.A01(obj);
                this.A1L = true;
                return;
            case 23:
                this.A0M = AnonymousClass001.A01(obj);
                this.A1h = true;
                return;
            case 24:
                this.A0O = AnonymousClass001.A01(obj);
                this.A1p = true;
                return;
            case 25:
                this.A0P = AnonymousClass001.A01(obj);
                this.A1r = true;
                return;
            case 26:
                this.A06 = C18N.A00(obj);
                this.A1i = true;
                return;
            case 27:
                this.A0R = AnonymousClass001.A07(obj);
                this.A1E = true;
                return;
            case 30:
                this.A00 = AbstractC50863Ofy.A01(obj);
                this.A1A = true;
                return;
            case 31:
                this.A02 = AbstractC50863Ofy.A01(obj);
                this.A1C = true;
                return;
            case 32:
                this.A01 = AbstractC50863Ofy.A01(obj);
                this.A1B = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                this.A0V = (C53992Qki) obj;
                this.A1c = true;
                return;
            case 34:
                this.A0U = (C53992Qki) obj;
                this.A1Y = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                this.A0W = (C53992Qki) obj;
                this.A1m = true;
                return;
            case 36:
                this.A0T = (C53992Qki) obj;
                this.A1O = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                this.A0b = QUV.A00((List) obj);
                this.A16 = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                this.A0c = QUV.A00((List) obj);
                this.A1T = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                int[] iArr = (int[]) obj;
                if (iArr == null || iArr.length != 2) {
                    return;
                }
                this.A1u = new int[]{AbstractC50863Ofy.A0G(iArr), iArr[1]};
                this.A1a = true;
                return;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                this.A0Z = (String) obj;
                this.A1D = true;
                return;
            case 44:
                this.A11 = AnonymousClass001.A1U(obj);
                this.A12 = true;
                return;
            case 45:
                this.A0i = AnonymousClass001.A1U(obj);
                this.A0j = true;
                return;
            case 46:
                this.A0Q = AnonymousClass001.A07(obj);
                this.A13 = true;
                return;
            case 47:
                this.A0A = AnonymousClass001.A01(obj);
                this.A0y = true;
                return;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                this.A03 = C18N.A00(obj);
                this.A0e = true;
                return;
            case 49:
                float[] fArr = (float[]) obj;
                if (fArr != null && fArr.length != 4) {
                    throw AnonymousClass001.A0L("Color Correction Gains invalid length");
                }
                this.A1s = fArr;
                this.A0u = true;
                return;
            case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                this.A08 = AnonymousClass001.A01(obj);
                this.A0v = true;
                return;
            case 51:
                int[] iArr2 = (int[]) obj;
                if (iArr2 != null && iArr2.length != 18) {
                    throw AnonymousClass001.A0L("Color Correction Transform invalid length");
                }
                this.A1t = iArr2;
                this.A0w = true;
                return;
            case 52:
                this.A0z = true;
                return;
            case 53:
                this.A0k = AnonymousClass001.A1U(obj);
                this.A0l = true;
                return;
            case 54:
                this.A05 = C18N.A00(obj);
                this.A1P = true;
                return;
            case 55:
                this.A0a = (HashMap) obj;
                this.A0f = true;
                return;
            case C0251MC.android_payment.__CONFIG__ /* 56 */:
                this.A0o = AnonymousClass001.A1U(obj);
                this.A0p = true;
                return;
            case 57:
                this.A1J = AnonymousClass001.A1U(obj);
                this.A1K = true;
                return;
            case 58:
                this.A0X = (C53992Qki) obj;
                this.A1q = true;
                return;
            case 59:
                this.A0N = AnonymousClass001.A01(obj);
                this.A1l = true;
                return;
            case 60:
                this.A1d = AnonymousClass001.A1U(obj);
                this.A1e = true;
                return;
            case 62:
                this.A0S = AnonymousClass001.A07(obj);
                this.A1j = true;
                return;
            case StringTreeSet.PAYLOAD_MASK /* 63 */:
                this.A1F = AnonymousClass001.A1U(obj);
                this.A1G = true;
                return;
            case 65:
                this.A0H = AnonymousClass001.A01(obj);
                this.A1S = true;
                return;
            case 66:
                this.A0s = AnonymousClass001.A1U(obj);
                this.A0t = true;
                return;
            case 67:
                this.A04 = C18N.A00(obj);
                this.A15 = true;
                return;
            case 68:
                this.A1Q = AnonymousClass001.A1U(obj);
                this.A1R = true;
                return;
        }
    }
}
