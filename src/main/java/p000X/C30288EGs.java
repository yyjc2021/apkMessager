package p000X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* renamed from: X.EGs */
/* loaded from: classes7.dex */
public final class C30288EGs {
    public int A05;
    public int A06;
    public Integer A0C;
    public Integer A0D;
    public boolean A0E;
    public boolean A0F;
    public Context A0G;
    public GestureDetector A0H;
    public EnumC30325EIh A09 = EnumC30325EIh.VERTICAL;
    public float A00 = -1.0f;
    public float A01 = -1.0f;
    public float A02 = 0.0f;
    public float A03 = 0.0f;
    public Integer A0A = null;
    public Integer A0B = C0RG.A00;
    public VelocityTracker A0I = null;
    public int A04 = 0;
    public InterfaceC36333HOi A07 = null;
    public InterfaceC36388HQn A08 = null;

    public C30288EGs(Context context) {
        this.A0H = new GestureDetector(context, new DEd(this, 1));
        this.A0G = context;
    }

    private void A00() {
        if (this.A0E) {
            return;
        }
        Context context = this.A0G;
        if (context == null) {
            throw AnonymousClass001.A0P("Init Context must not be null");
        }
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        Integer num = this.A0C;
        int iIntValue = num != null ? num.intValue() : viewConfiguration.getScaledPagingTouchSlop();
        Integer num2 = this.A0D;
        int iIntValue2 = num2 != null ? num2.intValue() : viewConfiguration.getScaledTouchSlop();
        int scaledMinimumFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
        int scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.A0C = Integer.valueOf(iIntValue);
        this.A0D = Integer.valueOf(iIntValue2);
        this.A06 = scaledMinimumFlingVelocity;
        this.A05 = scaledMaximumFlingVelocity;
        this.A0E = true;
        this.A0E = true;
        this.A0G = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x007d A[PHI: r2
      0x007d: PHI (r2v4 java.lang.Integer) = 
      (r2v0 java.lang.Integer)
      (r2v1 java.lang.Integer)
      (r2v2 java.lang.Integer)
      (r2v3 java.lang.Integer)
      (r2v7 java.lang.Integer)
     binds: [B:144:0x00eb, B:146:0x00f6, B:152:0x0110, B:151:0x010c, B:110:0x007b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0110 A[PHI: r5
      0x0110: PHI (r5v1 java.lang.Integer) = (r5v0 java.lang.Integer), (r5v2 java.lang.Integer) binds: [B:148:0x00ff, B:150:0x010a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(MotionEvent motionEvent, C30288EGs c30288EGs) {
        Integer num;
        Integer num2;
        Integer num3;
        InterfaceC36388HQn interfaceC36388HQn;
        Integer num4;
        Integer num5;
        int i;
        int iA00;
        if (c30288EGs.A08 == null || c30288EGs.A04 <= 0) {
            return false;
        }
        int action = motionEvent.getAction();
        float rawX = c30288EGs.A0F ? motionEvent.getRawX() : motionEvent.getX();
        float rawY = c30288EGs.A0F ? motionEvent.getRawY() : motionEvent.getY();
        if (action == 0) {
            Integer num6 = C0RG.A01;
            c30288EGs.A0B = num6;
            c30288EGs.A02 = 0.0f;
            c30288EGs.A03 = 0.0f;
            InterfaceC36333HOi interfaceC36333HOi = c30288EGs.A07;
            if (interfaceC36333HOi != null && !interfaceC36333HOi.Bc1(rawX, rawY)) {
                c30288EGs.A03();
                return false;
            }
            c30288EGs.A00 = rawX;
            c30288EGs.A01 = rawY;
            InterfaceC36333HOi interfaceC36333HOi2 = c30288EGs.A07;
            if (interfaceC36333HOi2 != null && interfaceC36333HOi2.D7z()) {
                num = c30288EGs.A0A;
                if (num == null) {
                    num = C0RG.A0N;
                    int i2 = c30288EGs.A04;
                    int iA002 = AbstractC30289EGt.A00(num);
                    if ((i2 & iA002) != iA002) {
                        int i3 = c30288EGs.A04;
                        int iA003 = AbstractC30289EGt.A00(num6);
                        if ((i3 & iA003) != iA003) {
                            num6 = C0RG.A00;
                            int i4 = c30288EGs.A04;
                            int iA004 = AbstractC30289EGt.A00(num6);
                            num = (i4 & iA004) != iA004 ? C0RG.A0C : num6;
                        }
                    }
                }
                c30288EGs.A00 = rawX;
                c30288EGs.A01 = rawY;
                c30288EGs.A0A = num;
                num2 = c30288EGs.A0B;
                num3 = C0RG.A0C;
                c30288EGs.A0B = num3;
                if (num2 != num3) {
                    c30288EGs.A0B = num2;
                    c30288EGs.A03();
                }
            }
        } else if (action != 1 && action == 2 && (num4 = c30288EGs.A0B) != (num5 = C0RG.A0N) && num4 != (num = C0RG.A0C)) {
            c30288EGs.A00();
            int iA03 = C18P.A03(c30288EGs.A0C);
            c30288EGs.A00();
            int iA032 = C18P.A03(c30288EGs.A0D);
            int i5 = (int) (rawX - c30288EGs.A00);
            int i6 = (int) (rawY - c30288EGs.A01);
            int iAbs = Math.abs(i5);
            int iAbs2 = Math.abs(i6);
            c30288EGs.A02 += i5;
            c30288EGs.A03 += i6;
            if (iAbs2 > iA032 && (c30288EGs.A09 == EnumC30325EIh.VERTICAL || iAbs2 * 0.5f > iAbs)) {
                if (i6 < 0) {
                    num = C0RG.A00;
                } else {
                    if (i6 > 0) {
                        num = C0RG.A01;
                    }
                    c30288EGs.A03();
                }
                i = c30288EGs.A04;
                iA00 = AbstractC30289EGt.A00(num);
                if ((i & iA00) != iA00) {
                }
            } else if (iAbs > iA03 && (c30288EGs.A09 == EnumC30325EIh.HORIZONTAL || iAbs * 0.5f > iAbs2)) {
                if (i5 >= 0) {
                    if (i5 > 0) {
                        num = num5;
                        i = c30288EGs.A04;
                        iA00 = AbstractC30289EGt.A00(num5);
                    }
                    c30288EGs.A03();
                } else {
                    i = c30288EGs.A04;
                    iA00 = AbstractC30289EGt.A00(num);
                }
                if ((i & iA00) != iA00) {
                    c30288EGs.A00 = rawX;
                    c30288EGs.A01 = rawY;
                    c30288EGs.A0A = num;
                    num2 = c30288EGs.A0B;
                    num3 = C0RG.A0C;
                    c30288EGs.A0B = num3;
                    if (num2 != num3 && (interfaceC36388HQn = c30288EGs.A08) != null && !interfaceC36388HQn.C1z(num, rawX, rawY)) {
                        c30288EGs.A0B = num2;
                        c30288EGs.A03();
                    }
                } else {
                    c30288EGs.A03();
                }
            }
        }
        return c30288EGs.A0B == C0RG.A0C;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(MotionEvent motionEvent, C30288EGs c30288EGs) {
        InterfaceC36388HQn interfaceC36388HQn;
        boolean z;
        Integer num = c30288EGs.A0B;
        Integer num2 = C0RG.A0C;
        if (!C18O.A1W(num, num2)) {
            A01(motionEvent, c30288EGs);
            if (c30288EGs.A0B.intValue() != 3) {
                return true;
            }
        } else if (c30288EGs.A08 != null && c30288EGs.A04 > 0 && c30288EGs.A0A != null) {
            VelocityTracker velocityTrackerObtain = c30288EGs.A0I;
            if (velocityTrackerObtain == null) {
                velocityTrackerObtain = VelocityTracker.obtain();
                c30288EGs.A0I = velocityTrackerObtain;
            }
            velocityTrackerObtain.addMovement(motionEvent);
            int action = motionEvent.getAction();
            float rawX = c30288EGs.A0F ? motionEvent.getRawX() : motionEvent.getX();
            float rawY = c30288EGs.A0F ? motionEvent.getRawY() : motionEvent.getY();
            if (action != 1) {
                if (action == 2) {
                    float f = rawX - c30288EGs.A00;
                    float f2 = rawY - c30288EGs.A01;
                    c30288EGs.A00 = rawX;
                    c30288EGs.A01 = rawY;
                    c30288EGs.A02 += f;
                    c30288EGs.A03 += f2;
                    Integer num3 = c30288EGs.A0A;
                    Integer num4 = C0RG.A00;
                    if (num3 != num4) {
                        z = num3 == C0RG.A01;
                    }
                    InterfaceC36388HQn interfaceC36388HQn2 = c30288EGs.A08;
                    if (!z) {
                        num4 = f < 0.0f ? num2 : C0RG.A0N;
                    } else if (f2 >= 0.0f) {
                        num4 = C0RG.A01;
                    }
                    interfaceC36388HQn2.C1y(num4, f, f2);
                    return true;
                }
                if (action != 3) {
                    return true;
                }
            }
            VelocityTracker velocityTracker = c30288EGs.A0I;
            c30288EGs.A0I = null;
            c30288EGs.A00();
            velocityTracker.computeCurrentVelocity(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE, c30288EGs.A05);
            Integer num5 = c30288EGs.A0A;
            int xVelocity = (int) ((num5 == num2 || num5 == C0RG.A0N) ? velocityTracker.getXVelocity() : velocityTracker.getYVelocity());
            c30288EGs.A00();
            if (Math.abs(xVelocity) > c30288EGs.A06) {
                if (xVelocity < 0) {
                    interfaceC36388HQn = c30288EGs.A08;
                    Integer num6 = c30288EGs.A0A;
                    if (num6 != num2 && num6 != C0RG.A0N) {
                        num2 = C0RG.A00;
                    }
                } else if (xVelocity > 0) {
                    interfaceC36388HQn = c30288EGs.A08;
                    Integer num7 = c30288EGs.A0A;
                    num2 = (num7 == num2 || num7 == C0RG.A0N) ? C0RG.A0N : C0RG.A01;
                }
                interfaceC36388HQn.C1x(num2, xVelocity);
            } else {
                c30288EGs.A08.C1w();
            }
            c30288EGs.A0B = C0RG.A00;
            velocityTracker.recycle();
            return true;
        }
        return false;
    }

    public void A03() {
        InterfaceC36388HQn interfaceC36388HQn;
        if (this.A0B == C0RG.A0C && (interfaceC36388HQn = this.A08) != null) {
            interfaceC36388HQn.C1v();
        }
        this.A00 = -1.0f;
        this.A01 = -1.0f;
        this.A0B = C0RG.A0N;
        VelocityTracker velocityTracker = this.A0I;
        this.A0I = null;
        if (velocityTracker != null) {
            velocityTracker.recycle();
        }
    }
}
