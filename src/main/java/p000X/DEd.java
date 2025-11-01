package p000X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function1;

/* loaded from: classes6.dex */
public final class DEd implements GestureDetector.OnGestureListener {

    /* renamed from: $t */
    public final int f1172$t;
    public final Object A00;

    @NeverInline
    public DEd(Object obj, int i) {
        this.f1172$t = i;
        this.A00 = obj;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.f1172$t) {
            case 0:
            case 1:
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    @Override // android.view.GestureDetector.OnGestureListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        boolean z;
        boolean z2;
        int i;
        C2JG c2jg;
        int iA10;
        switch (this.f1172$t) {
            case 0:
                break;
            case 1:
                Integer num = f > f2 ? f > 0.0f ? C0RG.A0N : C0RG.A0C : f2 > 0.0f ? C0RG.A01 : C0RG.A00;
                C30288EGs c30288EGs = (C30288EGs) this.A00;
                Integer num2 = C0RG.A0C;
                int i2 = c30288EGs.A04;
                int iA00 = AbstractC30289EGt.A00(num2);
                if ((i2 & iA00) != iA00 || num != num2) {
                    Integer num3 = C0RG.A0N;
                    int i3 = c30288EGs.A04;
                    int iA002 = AbstractC30289EGt.A00(num3);
                    z = (i3 & iA002) == iA002 && num == num3;
                }
                Integer num4 = C0RG.A01;
                int i4 = c30288EGs.A04;
                int iA003 = AbstractC30289EGt.A00(num4);
                if ((i4 & iA003) != iA003 || num != num4) {
                    Integer num5 = C0RG.A00;
                    int i5 = c30288EGs.A04;
                    int iA004 = AbstractC30289EGt.A00(num5);
                    z2 = (i5 & iA004) == iA004 && num == num5;
                }
                InterfaceC36388HQn interfaceC36388HQn = c30288EGs.A08;
                if (interfaceC36388HQn != null) {
                    if (z || z2) {
                        if (c30288EGs.A0F) {
                            motionEvent2.getRawX();
                        } else {
                            motionEvent2.getX();
                        }
                        if (c30288EGs.A0F) {
                            motionEvent2.getRawY();
                        } else {
                            motionEvent2.getY();
                        }
                        Integer num6 = C0RG.A00;
                        if (num != num6) {
                            i = (int) f;
                            if (num == num4) {
                                i = (int) f2;
                            }
                        }
                        interfaceC36388HQn.C1x(num, i);
                        c30288EGs.A0B = num6;
                        break;
                    }
                }
                break;
            case 2:
                C27336Csu c27336Csu = (C27336Csu) this.A00;
                if (AbstractC165627oS.A1a(c27336Csu.A04)) {
                    c27336Csu.A00 = f;
                    break;
                }
                break;
            default:
                C24750yX.A0G(motionEvent2, 1);
                float x = motionEvent2.getX() - (motionEvent != null ? motionEvent.getX() : 0.0f);
                if (x > 0.0f) {
                    c2jg = (C2JG) this.A00;
                    iA10 = AbstractC93734aB.A10();
                } else if (x < 0.0f) {
                    c2jg = (C2JG) this.A00;
                    iA10 = 1;
                }
                c2jg.A03(iA10);
                break;
        }
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.f1172$t) {
            case 2:
                C27336Csu c27336Csu = (C27336Csu) this.A00;
                if (!AbstractC165627oS.A1a(c27336Csu.A04)) {
                    return false;
                }
                C113475Ty c113475Ty = c27336Csu.A03.A02;
                c113475Ty.A06(c113475Ty.A09.A00 - (f / (c27336Csu.A01 * 3)));
                return true;
            case 3:
                return true;
            default:
                return false;
        }
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        switch (this.f1172$t) {
            case 2:
                C27336Csu c27336Csu = (C27336Csu) this.A00;
                Function1 function1 = c27336Csu.A06;
                float fAbs = Math.abs(((float) c27336Csu.A03.A02.A09.A00) * 180.0f) % 360.0f;
                return AbstractC165627oS.A1Z((fAbs < 90.0f || fAbs > 270.0f) ? EnumC25888CIi.A03 : EnumC25888CIi.A02, function1);
            case 3:
                return true;
            default:
                return false;
        }
    }
}
