package p000X;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import java.util.ArrayList;

/* renamed from: X.62D */
/* loaded from: classes4.dex */
public final class C62D implements U6K {
    public static final AbstractC37423HqO A0E;
    public static final AbstractC37423HqO A0F;
    public static final AbstractC37423HqO A0G;
    public static final AbstractC37423HqO A0H;
    public static final AbstractC37423HqO A0I;
    public static final AbstractC37423HqO A0J;
    public static final AbstractC37423HqO A0K;
    public static final AbstractC37423HqO A0L;
    public float A00;
    public float A01;
    public float A02;
    public float A03;
    public float A04;
    public float A05;
    public long A06;
    public C62G A07;
    public boolean A08;
    public boolean A09;
    public final C7TF A0A;
    public final Object A0B;
    public final ArrayList A0C;
    public final ArrayList A0D;

    static {
        final int i = 1;
        A0K = new AbstractC37423HqO(i) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i2 = 2;
        A0L = new AbstractC37423HqO(i2) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i2;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i3 = 3;
        A0I = new AbstractC37423HqO(i3) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i3;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i4 = 4;
        A0J = new AbstractC37423HqO(i4) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i4;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i5 = 5;
        A0F = new AbstractC37423HqO(i5) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i5;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i6 = 6;
        A0G = new AbstractC37423HqO(i6) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i6;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i7 = 7;
        A0H = new AbstractC37423HqO(i7) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i7;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
        final int i8 = 0;
        A0E = new AbstractC37423HqO(i8) { // from class: X.2vl

            /* renamed from: $t */
            public final int f269$t;

            {
                this.f269$t = i8;
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ float A00(Object obj) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        return view.getAlpha();
                    case 1:
                        return view.getTranslationX();
                    case 2:
                        return view.getTranslationY();
                    case 3:
                        return view.getScaleX();
                    case 4:
                        return view.getScaleY();
                    case 5:
                        return view.getRotation();
                    case 6:
                        return view.getRotationX();
                    default:
                        return view.getRotationY();
                }
            }

            @Override // p000X.C7TF
            public /* bridge */ /* synthetic */ void A01(Object obj, float f) {
                View view = (View) obj;
                switch (this.f269$t) {
                    case 0:
                        view.setAlpha(f);
                        break;
                    case 1:
                        view.setTranslationX(f);
                        break;
                    case 2:
                        view.setTranslationY(f);
                        break;
                    case 3:
                        view.setScaleX(f);
                        break;
                    case 4:
                        view.setScaleY(f);
                        break;
                    case 5:
                        view.setRotation(f);
                        break;
                    case 6:
                        view.setRotationX(f);
                        break;
                    default:
                        view.setRotationY(f);
                        break;
                }
            }
        };
    }

    public C62D(C62E c62e) {
        this.A03 = 0.0f;
        this.A02 = Float.MAX_VALUE;
        this.A09 = false;
        this.A08 = false;
        this.A00 = Float.MAX_VALUE;
        this.A01 = -3.4028235E38f;
        this.A06 = 0L;
        this.A0C = AnonymousClass001.A0t();
        this.A0D = AnonymousClass001.A0t();
        this.A0B = null;
        this.A0A = new C62F(c62e, this);
        this.A04 = 1.0f;
        this.A07 = null;
        this.A05 = Float.MAX_VALUE;
    }

    public static void A00(C62D c62d, float f) {
        ArrayList arrayList;
        c62d.A0A.A01(c62d.A0B, f);
        int i = 0;
        while (true) {
            arrayList = c62d.A0D;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((InterfaceC161697hX) arrayList.get(i)).BpE(c62d.A02);
            }
            i++;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public static void A01(C62D c62d, boolean z) {
        ArrayList arrayList;
        int i = 0;
        c62d.A08 = false;
        ThreadLocal threadLocal = C62K.A05;
        if (threadLocal.get() == null) {
            threadLocal.set(new C62K());
        }
        C62K c62k = (C62K) threadLocal.get();
        c62k.A02.remove(c62d);
        ArrayList arrayList2 = c62k.A04;
        int iIndexOf = arrayList2.indexOf(c62d);
        if (iIndexOf >= 0) {
            arrayList2.set(iIndexOf, null);
            c62k.A01 = true;
        }
        c62d.A06 = 0L;
        c62d.A09 = false;
        while (true) {
            arrayList = c62d.A0C;
            if (i >= arrayList.size()) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((InterfaceC161687hW) arrayList.get(i)).Bp6(c62d, c62d.A02, c62d.A03, z);
            }
            i++;
        }
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                return;
            }
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public void A02() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.A08) {
            A01(this, true);
        }
        float f = this.A05;
        if (f != Float.MAX_VALUE) {
            C62G c62g = this.A07;
            if (c62g == null) {
                this.A07 = new C62G(f);
            } else {
                c62g.A02 = f;
            }
            this.A05 = Float.MAX_VALUE;
        }
    }

    public void A03() {
        C62G c62g = this.A07;
        if (c62g == null) {
            throw AnonymousClass001.A0q("Incomplete SpringAnimation: Either final position or a spring force needs to be set.");
        }
        double d = (float) c62g.A02;
        if (d > this.A00) {
            throw AnonymousClass001.A0q("Final position of the spring cannot be greater than the max value.");
        }
        if (d < this.A01) {
            throw AnonymousClass001.A0q("Final position of the spring cannot be less than the min value.");
        }
        double dAbs = Math.abs(this.A04 * 0.75f);
        c62g.A06 = dAbs;
        c62g.A07 = dAbs * 62.5d;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.A08) {
            return;
        }
        this.A08 = true;
        if (!this.A09) {
            this.A02 = this.A0A.A00(this.A0B);
        }
        float f = this.A02;
        if (f > this.A00 || f < this.A01) {
            throw AnonymousClass001.A0L("Starting value need to be in between min value and max value");
        }
        ThreadLocal threadLocal = C62K.A05;
        if (threadLocal.get() == null) {
            threadLocal.set(new C62K());
        }
        C62K c62k = (C62K) threadLocal.get();
        ArrayList arrayList = c62k.A04;
        if (arrayList.size() == 0) {
            C62M c62m = c62k.A00;
            if (c62m == null) {
                c62m = new C62M(c62k.A03);
                c62k.A00 = c62m;
            }
            c62m.A01.postFrameCallback(c62m.A00);
        }
        if (arrayList.contains(this)) {
            return;
        }
        arrayList.add(this);
    }

    public void A04(float f) {
        if (this.A08) {
            this.A05 = f;
            return;
        }
        C62G c62g = this.A07;
        if (c62g == null) {
            c62g = new C62G(f);
            this.A07 = c62g;
        }
        c62g.A02 = f;
        A03();
    }

    public void A05(InterfaceC161687hW interfaceC161687hW) {
        ArrayList arrayList = this.A0C;
        if (arrayList.contains(interfaceC161687hW)) {
            return;
        }
        arrayList.add(interfaceC161687hW);
    }

    public void A06(InterfaceC161697hX interfaceC161697hX) {
        if (this.A08) {
            throw AnonymousClass001.A0q("Error: Update listeners must be added beforethe animation.");
        }
        ArrayList arrayList = this.A0D;
        if (arrayList.contains(interfaceC161697hX)) {
            return;
        }
        arrayList.add(interfaceC161697hX);
    }

    public C62D(C7TF c7tf, Object obj, int i) {
        float f;
        this.A03 = 0.0f;
        this.A02 = Float.MAX_VALUE;
        this.A09 = false;
        this.A08 = false;
        this.A00 = Float.MAX_VALUE;
        this.A01 = -3.4028235E38f;
        this.A06 = 0L;
        this.A0C = AnonymousClass001.A0t();
        this.A0D = AnonymousClass001.A0t();
        this.A0B = obj;
        this.A0A = c7tf;
        if (c7tf != A0F && c7tf != A0G && c7tf != A0H) {
            if (c7tf != A0E && c7tf != A0I && c7tf != A0J) {
                f = 1.0f;
            } else {
                this.A04 = 0.00390625f;
                return;
            }
        } else {
            f = 0.1f;
        }
        this.A04 = f;
    }

    public C62D(C7TF c7tf, Object obj) {
        this(c7tf, obj, 0);
        this.A07 = null;
        this.A05 = Float.MAX_VALUE;
    }
}
