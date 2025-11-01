package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.util.Log;
import dalvik.annotation.optimization.NeverInline;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.5Tu */
/* loaded from: classes4.dex */
public class C113445Tu implements InterfaceC90284Je {
    public static final InterfaceC90284Je A00 = new C113445Tu();

    @NeverInline
    public static void A02(String str, Throwable th) {
        Log.e("FwdControllerListener2", AbstractC10760Rg.A0Z(C18M.A00(763), str), th);
    }

    @Override // p000X.InterfaceC90284Je
    public void C2m(Object obj) {
        C54Z c54z;
        Integer num;
        InterfaceC163527kb interfaceC163527kb;
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            long jA00 = c1077354a.A03.A00();
            c54z = c1077354a.A02;
            num = C0RG.A0j;
            C24750yX.A0G(num, 0);
            c54z.A0A = Long.valueOf(jA00);
            c1077354a.A01.Bmk(c54z, num);
            interfaceC163527kb = c1077354a.A00;
            if (interfaceC163527kb == null) {
                return;
            }
        } else {
            if (this instanceof C113455Tv) {
                List list = ((C113455Tv) this).A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        try {
                            ((InterfaceC90284Je) list.get(i)).C2m(obj);
                        } catch (Exception e) {
                            A02("onEmptyEvent", e);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        return;
                    }
                }
                return;
            }
            if (!(this instanceof C111745Lr)) {
                return;
            }
            C111745Lr c111745Lr = (C111745Lr) this;
            c54z = c111745Lr.A02;
            num = C0RG.A0j;
            C24750yX.A0G(num, 0);
            interfaceC163527kb = c111745Lr.A01;
        }
        interfaceC163527kb.Bmk(c54z, num);
    }

    @Override // p000X.InterfaceC90284Je
    public void C4l(C111725Lp c111725Lp, String str, Throwable th) {
        C54Z c54z;
        Integer num;
        InterfaceC163527kb interfaceC163527kb;
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            C24750yX.A0G(str, 0);
            AbstractC1519879f abstractC1519879f = c1077354a.A03;
            long millis = TimeUnit.NANOSECONDS.toMillis(abstractC1519879f.A00());
            c54z = c1077354a.A02;
            c54z.A06 = c111725Lp;
            c54z.A00 = millis;
            c54z.A0J = str;
            c54z.A0R = th;
            if (th != null) {
                c54z.A0K = th.getMessage();
                int iAn8 = c1077354a.A04.An8();
                if (iAn8 != 0) {
                    StringBuilder sbA0k = AnonymousClass001.A0k();
                    StackTraceElement[] stackTrace = th.getStackTrace();
                    int iMin = Math.min(stackTrace.length, iAn8);
                    if (iMin >= 0) {
                        int i = 0;
                        while (true) {
                            AnonymousClass001.A1H(sbA0k, stackTrace[i]);
                            sbA0k.append("\n");
                            if (i == iMin) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                    c54z.A0L = sbA0k.toString();
                }
                c54z.A08 = abstractC1519879f.A01(th);
            }
            C1077354a.A00(c54z, c1077354a, C0RG.A0Y);
            if (C24750yX.areEqual(c111725Lp.A0C, "reactnative")) {
                return;
            }
            num = C0RG.A0C;
            c54z.A09 = num;
            c54z.A04 = millis;
            c1077354a.A01.Bmp(c54z, num);
            interfaceC163527kb = c1077354a.A00;
            if (interfaceC163527kb == null) {
                return;
            }
        } else {
            if (this instanceof C113455Tv) {
                C24750yX.A0G(str, 0);
                List list = ((C113455Tv) this).A00;
                int size = list.size();
                for (int i2 = 0; i2 < size; i2++) {
                    try {
                        try {
                            ((InterfaceC90284Je) list.get(i2)).C4l(c111725Lp, str, th);
                        } catch (Exception e) {
                            A02("onFailure", e);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        return;
                    }
                }
                return;
            }
            if (!(this instanceof C111745Lr)) {
                return;
            }
            C111745Lr c111745Lr = (C111745Lr) this;
            long jNow = c111745Lr.A00.now();
            c54z = c111745Lr.A02;
            c54z.A06 = c111725Lp;
            c54z.A00 = jNow;
            c54z.A0J = str;
            c54z.A0R = th;
            Integer num2 = C0RG.A0Y;
            C24750yX.A0G(num2, 0);
            c111745Lr.A01.Bmk(c54z, num2);
            num = C0RG.A0C;
            c54z.A09 = num;
            c54z.A04 = jNow;
            interfaceC163527kb = c111745Lr.A01;
        }
        interfaceC163527kb.Bmp(c54z, num);
    }

    @Override // p000X.InterfaceC90284Je
    public void C5h(C111725Lp c111725Lp, Object obj, String str) {
        DisplayMetrics displayMetrics;
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            C24750yX.A0G(str, 0);
            long millis = TimeUnit.NANOSECONDS.toMillis(c1077354a.A03.A00());
            C54Z c54z = c1077354a.A02;
            c54z.A06 = c111725Lp;
            c54z.A01 = millis;
            c54z.A0J = str;
            c54z.A0E = obj;
            Context contextA0H = C18P.A0H();
            C24750yX.A0C(contextA0H);
            Resources resources = contextA0H.getResources();
            c54z.A07 = (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) ? null : Integer.valueOf(displayMetrics.densityDpi);
            C1077354a.A00(c54z, c1077354a, C0RG.A0N);
            return;
        }
        if (this instanceof C113455Tv) {
            C24750yX.A0G(str, 0);
            List list = ((C113455Tv) this).A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                try {
                    try {
                        ((InterfaceC90284Je) list.get(i)).C5h(c111725Lp, obj, str);
                    } catch (Exception e) {
                        A02("onFinalImageSet", e);
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return;
                }
            }
            return;
        }
        if (this instanceof C111745Lr) {
            C111745Lr c111745Lr = (C111745Lr) this;
            long jNow = c111745Lr.A00.now();
            C54Z c54z2 = c111745Lr.A02;
            c54z2.A06 = c111725Lp;
            c54z2.A01 = jNow;
            c54z2.A0J = str;
            c54z2.A0E = obj;
            Integer num = C0RG.A0N;
            C24750yX.A0G(num, 0);
            c111745Lr.A01.Bmk(c54z2, num);
        }
    }

    @Override // p000X.InterfaceC90284Je
    public void C9s(String str) {
        if (this instanceof C113455Tv) {
            C24750yX.A0G(str, 0);
            List list = ((C113455Tv) this).A00;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                try {
                    try {
                        ((InterfaceC90284Je) list.get(i)).C9s(str);
                    } catch (Exception e) {
                        A02("onIntermediateImageFailed", e);
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return;
                }
            }
        }
    }

    @Override // p000X.InterfaceC90284Je
    public void C9v(String str, Object obj) {
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            C4LF c4lf = (C4LF) obj;
            C24750yX.A0G(str, 0);
            long jA00 = c1077354a.A03.A00();
            C54Z c54z = c1077354a.A02;
            c54z.A02 = TimeUnit.NANOSECONDS.toMillis(jA00);
            c54z.A0J = str;
            c54z.A0E = c4lf;
            c54z.A0S = false;
            if (c4lf != null) {
                int i = ((C54572by) c4lf.B8L()).A00;
                c54z.A0V.add(new C03R((i < 0 || i >= 15) ? AbstractC10760Rg.A0V("quality-", i) : C7BA.A00[i], Long.valueOf(jA00)));
                c54z.A0S = true;
            }
            C1077354a.A00(c54z, c1077354a, C0RG.A0C);
            return;
        }
        if (this instanceof C113455Tv) {
            C24750yX.A0G(str, 0);
            List list = ((C113455Tv) this).A00;
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    try {
                        ((InterfaceC90284Je) list.get(i2)).C9v(str, obj);
                    } catch (Exception e) {
                        A02("onIntermediateImageSet", e);
                    }
                } catch (IndexOutOfBoundsException unused) {
                    return;
                }
            }
            return;
        }
        if (this instanceof C111745Lr) {
            C111745Lr c111745Lr = (C111745Lr) this;
            long jNow = c111745Lr.A00.now();
            C54Z c54z2 = c111745Lr.A02;
            c54z2.A02 = jNow;
            c54z2.A0J = str;
            c54z2.A0E = obj;
            Integer num = C0RG.A0C;
            C24750yX.A0G(num, 0);
            c111745Lr.A01.Bmk(c54z2, num);
        }
    }

    @Override // p000X.InterfaceC90284Je
    public void COo(C111725Lp c111725Lp, String str) {
        C54Z c54z;
        Integer num;
        InterfaceC163527kb interfaceC163527kb;
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            C24750yX.A0G(str, 0);
            long jA00 = c1077354a.A03.A00();
            long millis = TimeUnit.NANOSECONDS.toMillis(jA00);
            c54z = c1077354a.A02;
            c54z.A06 = c111725Lp;
            c54z.A0J = str;
            c54z.A0C = Long.valueOf(jA00);
            C1077354a.A00(c54z, c1077354a, C0RG.A0u);
            if ((c1077354a.A04.Alv() && C24750yX.areEqual(c111725Lp.A0C, "reactnative")) || !c1077354a.A06) {
                return;
            }
            num = C0RG.A0C;
            c54z.A09 = num;
            c54z.A04 = millis;
            c1077354a.A01.Bmp(c54z, num);
            interfaceC163527kb = c1077354a.A00;
            if (interfaceC163527kb == null) {
                return;
            }
        } else {
            if (this instanceof C113455Tv) {
                C24750yX.A0G(str, 0);
                List list = ((C113455Tv) this).A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        try {
                            ((InterfaceC90284Je) list.get(i)).COo(c111725Lp, str);
                        } catch (Exception e) {
                            A02("onRelease", e);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        return;
                    }
                }
                return;
            }
            if (!(this instanceof C111745Lr)) {
                return;
            }
            C111745Lr c111745Lr = (C111745Lr) this;
            long jNow = c111745Lr.A00.now();
            c54z = c111745Lr.A02;
            c54z.A06 = c111725Lp;
            c54z.A0J = str;
            Integer num2 = C0RG.A0u;
            C24750yX.A0G(num2, 0);
            c111745Lr.A01.Bmk(c54z, num2);
            if (!c111745Lr.A03) {
                return;
            }
            num = C0RG.A0C;
            c54z.A09 = num;
            c54z.A04 = jNow;
            interfaceC163527kb = c111745Lr.A01;
        }
        interfaceC163527kb.Bmp(c54z, num);
    }

    @Override // p000X.InterfaceC90284Je
    public void CXU(C111725Lp c111725Lp, Object obj, String str) {
        C54Z c54z;
        Integer num;
        InterfaceC163527kb interfaceC163527kb;
        if (this instanceof C1077354a) {
            C1077354a c1077354a = (C1077354a) this;
            C24750yX.A0G(str, 0);
            long millis = TimeUnit.NANOSECONDS.toMillis(c1077354a.A03.A00());
            c54z = c1077354a.A02;
            c54z.A02();
            c54z.A03 = millis;
            c54z.A0J = str;
            c54z.A0D = obj;
            c54z.A06 = c111725Lp;
            if (c54z.A05 == -1) {
                C1077354a.A01(c1077354a);
            }
            num = C0RG.A01;
            C1077354a.A00(c54z, c1077354a, num);
            if ((c1077354a.A04.Alv() && C24750yX.areEqual(c111725Lp.A0C, "reactnative")) || !c1077354a.A06) {
                return;
            }
            c54z.A09 = num;
            c54z.A05 = millis;
            C1077354a.A01(c1077354a);
            c1077354a.A01.Bmp(c54z, num);
            interfaceC163527kb = c1077354a.A00;
            if (interfaceC163527kb == null) {
                return;
            }
        } else {
            if (this instanceof C113455Tv) {
                C24750yX.A0G(str, 0);
                List list = ((C113455Tv) this).A00;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    try {
                        try {
                            ((InterfaceC90284Je) list.get(i)).CXU(c111725Lp, obj, str);
                        } catch (Exception e) {
                            A02("onSubmit", e);
                        }
                    } catch (IndexOutOfBoundsException unused) {
                        return;
                    }
                }
                return;
            }
            if (!(this instanceof C111745Lr)) {
                return;
            }
            C111745Lr c111745Lr = (C111745Lr) this;
            long jNow = c111745Lr.A00.now();
            c54z = c111745Lr.A02;
            c54z.A02();
            c54z.A03 = jNow;
            c54z.A0J = str;
            c54z.A0D = obj;
            c54z.A06 = c111725Lp;
            num = C0RG.A01;
            C24750yX.A0G(num, 0);
            c111745Lr.A01.Bmk(c54z, num);
            if (!c111745Lr.A03) {
                return;
            }
            c54z.A09 = num;
            c54z.A05 = jNow;
            interfaceC163527kb = c111745Lr.A01;
        }
        interfaceC163527kb.Bmp(c54z, num);
    }
}
