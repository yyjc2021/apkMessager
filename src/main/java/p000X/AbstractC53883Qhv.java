package p000X;

import android.graphics.Rect;
import android.hardware.Camera;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.threadview.jumppill.UnopenedContentPillController;
import com.facebook.smartcapture.logging.C0251MC;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.Qhv */
/* loaded from: classes10.dex */
public abstract class AbstractC53883Qhv {
    public static final C53393QFe A0P = A03(0);
    public static final C53393QFe A0R = A03(1);
    public static final C53393QFe A0W = A03(2);
    public static final C53393QFe A0Z = A03(3);
    public static final C53393QFe A0Y = A03(60);
    public static final C53393QFe A0X = A03(4);
    public static final C53393QFe A0U = A03(5);
    public static final C53393QFe A0M = A03(6);
    public static final C53393QFe A02 = A03(55);
    public static final C53393QFe A0T = A03(7);
    public static final C53393QFe A0s = A03(8);
    public static final C53393QFe A0E = A03(9);
    public static final C53393QFe A0B = A03(10);
    public static final C53393QFe A00 = A03(11);
    public static final C53393QFe A07 = A03(12);
    public static final C53393QFe A09 = A03(13);
    public static final C53393QFe A0a = A03(14);
    public static final C53393QFe A0b = A03(15);
    public static final C53393QFe A0i = A03(16);
    public static final C53393QFe A0j = A03(17);
    public static final C53393QFe A0n = A03(18);
    public static final C53393QFe A0p = A03(19);
    public static final C53393QFe A0x = A03(20);
    public static final C53393QFe A0h = A03(21);
    public static final C53393QFe A0y = A03(59);
    public static final C53393QFe A0L = A03(22);
    public static final C53393QFe A0t = A03(23);
    public static final C53393QFe A10 = A03(24);
    public static final C53393QFe A12 = A03(25);
    public static final C53393QFe A0u = A03(26);
    public static final C53393QFe A0J = A03(27);
    public static final C53393QFe A0F = A03(30);
    public static final C53393QFe A0H = A03(31);
    public static final C53393QFe A0G = A03(32);
    public static final C53393QFe A0r = A03(33);
    public static final C53393QFe A0l = A03(34);
    public static final C53393QFe A11 = A03(58);
    public static final C53393QFe A0z = A03(35);
    public static final C53393QFe A0c = A03(36);
    public static final C53393QFe A0D = A03(37);
    public static final C53393QFe A0g = A03(38);
    public static final C53393QFe A0o = A03(39);
    public static final C53393QFe A0q = A03(40);
    public static final C53393QFe A0k = A03(41);
    public static final C53393QFe A0I = A03(42);
    public static final C53393QFe A0v = A03(43);
    public static final C53393QFe A0S = A03(44);
    public static final C53393QFe A0N = A03(45);
    public static final C53393QFe A0A = A03(46);
    public static final C53393QFe A08 = A03(47);
    public static final C53393QFe A01 = A03(48);
    public static final C53393QFe A0O = A03(53);
    public static final C53393QFe A0d = A03(54);
    public static final C53393QFe A0Q = A03(56);
    public static final C53393QFe A0V = A03(57);
    public static final C53393QFe A0f = A03(65);
    public static final C53393QFe A0e = A03(68);
    public static final C53393QFe A03 = A03(66);
    public static final C53393QFe A0C = A03(67);
    public static final C53393QFe A0w = A03(62);
    public static final C53393QFe A0K = A03(63);
    public static final C53393QFe A04 = A03(49);
    public static final C53393QFe A05 = A03(50);
    public static final C53393QFe A06 = A03(51);
    public static final C53393QFe A0m = A03(52);

    public static C53393QFe A03(int i) {
        return new C53393QFe(i);
    }

    public static String A04(List list) {
        if (list.isEmpty()) {
            return "()";
        }
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append('(');
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Camera.Area area = (Camera.Area) list.get(i);
            sbA0k.append('[');
            Rect rect = area.rect;
            C06D.A02(rect);
            sbA0k.append(rect.flattenToString());
            sbA0k.append(' ');
            sbA0k.append(area.weight);
            sbA0k.append("] ");
        }
        return C18P.A0o(sbA0k);
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0186  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A05(C53393QFe c53393QFe) {
        int iIntValue;
        Rect rect;
        if (this instanceof C51801P3g) {
            C51801P3g c51801P3g = (C51801P3g) this;
            int i = c53393QFe.A00;
            Float fA0o = AbstractC22355AkG.A0o();
            boolean z = true;
            iIntValue = 0;
            switch (i) {
                case 0:
                    return c51801P3g.A0B;
                case 1:
                    return c51801P3g.A0M;
                case 2:
                    if (AbstractC50865Og0.A0D(A0t, c51801P3g) != 17) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                case 3:
                    return c51801P3g.A0L;
                case 4:
                    return c51801P3g.A0I;
                case 5:
                    return c51801P3g.A0F;
                case 6:
                    return c51801P3g.A08;
                case 7:
                    if (c51801P3g.A0Z.intValue() != 0) {
                    }
                    return Boolean.valueOf(z);
                case 8:
                    return c51801P3g.A0K;
                case 9:
                    return c51801P3g.A0a;
                case 10:
                    return c51801P3g.A0Z;
                case 11:
                    return c51801P3g.A0U;
                case 12:
                    return c51801P3g.A0W;
                case 13:
                    return c51801P3g.A0Y;
                case 14:
                    return c51801P3g.A0c;
                case 15:
                    return c51801P3g.A0d;
                case 16:
                    C53992Qki c53992Qki = c51801P3g.A04;
                    if (c53992Qki != null) {
                        iIntValue = C53992Qki.A00(c53992Qki);
                        break;
                    }
                    break;
                case 17:
                    return c51801P3g.A0g;
                case 18:
                    iIntValue = 35;
                    break;
                case 19:
                    return c51801P3g.A0h;
                case 20:
                    return c51801P3g.A0j;
                case 21:
                    return c51801P3g.A0f;
                case 22:
                    return c51801P3g.A0b;
                case 23:
                    return c51801P3g.A0i;
                case 24:
                    return c51801P3g.A0k;
                case 25:
                    return c51801P3g.A0l;
                case 26:
                    return c51801P3g.A0T;
                case 27:
                    return c51801P3g.A0n;
                case 28:
                case 29:
                    return fA0o;
                case 30:
                    return c51801P3g.A0N;
                case 31:
                    return c51801P3g.A0P;
                case 32:
                    return c51801P3g.A0O;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    return c51801P3g.A05;
                case 34:
                    return c51801P3g.A04;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    return c51801P3g.A06;
                case 36:
                    return c51801P3g.A03;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    return c51801P3g.A0r;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    return c51801P3g.A0s;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    int[] iArr = c51801P3g.A0v;
                    return new int[]{iArr[0], iArr[1]};
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    rect = c51801P3g.A01;
                    return new Rect(rect);
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    rect = c51801P3g.A00;
                    return new Rect(rect);
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    return c51801P3g.A0p;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    return "";
                case 44:
                    return c51801P3g.A0E;
                case 45:
                    return c51801P3g.A09;
                case 46:
                    return c51801P3g.A0m;
                case 47:
                    return c51801P3g.A0X;
                case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                    return c51801P3g.A0Q;
                case 49:
                    return c51801P3g.A0t;
                case UnopenedContentPillController.PILL_APPEAR_ANIMATION_START_DIP /* 50 */:
                    return c51801P3g.A0V;
                case 51:
                    return c51801P3g.A0u;
                case 52:
                    return null;
                case 53:
                    return c51801P3g.A0A;
                case 54:
                    return c51801P3g.A0S;
                case 55:
                    return c51801P3g.A0q;
                case C0251MC.android_payment.__CONFIG__ /* 56 */:
                    return c51801P3g.A0C;
                case 57:
                case 59:
                case 61:
                case 64:
                default:
                    throw AbstractC50864Ofz.A11("Invalid Settings key: ", i);
                case 58:
                    return c51801P3g.A07;
                case 60:
                    return c51801P3g.A0J;
                case 62:
                    return c51801P3g.A0o;
                case StringTreeSet.PAYLOAD_MASK /* 63 */:
                    return c51801P3g.A0G;
                case 65:
                    return c51801P3g.A0e;
                case 66:
                    return c51801P3g.A0D;
                case 67:
                    return c51801P3g.A0R;
                case 68:
                    return c51801P3g.A0H;
            }
        } else {
            C51800P3f c51800P3f = (C51800P3f) this;
            int i2 = c53393QFe.A00;
            if (i2 == 45) {
                return c51800P3f.A07;
            }
            if (i2 == 52) {
                return null;
            }
            boolean z2 = true;
            switch (i2) {
                case 2:
                    Rect rect2 = AbstractC54004Qlc.A00;
                    if (AbstractC50865Og0.A0D(A0t, c51800P3f) != 17) {
                        z2 = false;
                    }
                    return Boolean.valueOf(z2);
                case 3:
                    return c51800P3f.A0B;
                case 4:
                case 5:
                case 6:
                    return Boolean.FALSE;
                case 7:
                    Integer num = c51800P3f.A0L;
                    C06D.A02(num);
                    if (num.intValue() != -1 && c51800P3f.A0L.intValue() != 0) {
                    }
                    return Boolean.valueOf(z2);
                case 8:
                    return c51800P3f.A0C;
                case 9:
                    return c51800P3f.A0M;
                case 10:
                    return c51800P3f.A0L;
                case 11:
                    return c51800P3f.A0I;
                case 12:
                    return c51800P3f.A0J;
                case 13:
                    return c51800P3f.A0K;
                case 14:
                    return c51800P3f.A0O;
                case 15:
                    return c51800P3f.A0P;
                case 16:
                    C53992Qki c53992Qki2 = c51800P3f.A04;
                    if (c53992Qki2 == null) {
                        return 0;
                    }
                    return Integer.valueOf(C53992Qki.A00(c53992Qki2));
                case 17:
                    return c51800P3f.A0R;
                case 18:
                    return c51800P3f.A0S;
                case 19:
                    return c51800P3f.A0T;
                case 20:
                    List listA13 = AbstractC50863Ofy.A13(QYE.A15, c51800P3f.A02);
                    Integer num2 = c51800P3f.A0T;
                    C06D.A02(num2);
                    iIntValue = num2.intValue();
                    int[] iArr2 = c51800P3f.A0d;
                    Rect rect3 = AbstractC54004Qlc.A00;
                    int i3 = 0;
                    int i4 = iArr2[0];
                    int i5 = iArr2[1];
                    Iterator it = listA13.iterator();
                    while (it.hasNext()) {
                        int iA08 = C18P.A08(it);
                        int i6 = iA08 * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        if (i6 >= i4 && i6 <= i5 && i6 > i3) {
                            i3 = iA08;
                        }
                    }
                    if (i3 != 0) {
                        iIntValue = i3;
                        break;
                    }
                    break;
                case 21:
                    return c51800P3f.A0Q;
                case 22:
                    return c51800P3f.A0N;
                case 23:
                    return c51800P3f.A0U;
                case 24:
                    return c51800P3f.A0W;
                case 25:
                    return c51800P3f.A0X;
                default:
                    switch (i2) {
                        case 27:
                            return c51800P3f.A0Y;
                        case 28:
                            return c51800P3f.A0H;
                        case 29:
                            return c51800P3f.A0G;
                        case 30:
                            return c51800P3f.A0D;
                        case 31:
                            return c51800P3f.A0F;
                        case 32:
                            return c51800P3f.A0E;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                            return c51800P3f.A05;
                        case 34:
                            return c51800P3f.A04;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                            return c51800P3f.A06;
                        case 36:
                            return c51800P3f.A03;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                            return c51800P3f.A0b;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                            return c51800P3f.A0c;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                            int[] iArr3 = c51800P3f.A0d;
                            return new int[]{iArr3[0], iArr3[1]};
                        case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                            return new Rect(c51800P3f.A01);
                        case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                            return new Rect(c51800P3f.A00);
                        case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                            return c51800P3f.A0Z;
                        case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                            return c51800P3f.A0a;
                        default:
                            if (57 != i2) {
                                throw AbstractC50864Ofz.A11("Invalid Settings key: ", i2);
                            }
                            return c51800P3f.A0A;
                    }
            }
        }
        return Integer.valueOf(iIntValue);
    }
}
