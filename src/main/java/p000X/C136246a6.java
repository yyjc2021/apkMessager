package p000X;

import android.graphics.Rect;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.6a6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136246a6 implements OYF {
    public S3S A00;
    public WeakReference A01;
    public final Map A04 = new LinkedHashMap();
    public final Set A05 = new LinkedHashSet();
    public final C136256a7 A03 = new C136256a7(this);
    public final Function1 A02 = new C186588qH(this, 31);

    @NeverInline
    public void A00() {
        this.A04.clear();
        this.A05.clear();
        S3S s3s = this.A00;
        if (s3s != null) {
            s3s.A07.clear();
            s3s.removeCallbacks(s3s.A06);
            s3s.invalidate();
            this.A02.invoke(s3s);
        }
    }

    public void A01(View view) {
        WeakReference weakReference = this.A01;
        if ((weakReference != null ? weakReference.get() : null) != view) {
            if (weakReference != null) {
                A00();
            }
            this.A01 = new WeakReference(view);
        }
    }

    @Override // p000X.OYF
    public void ABt(C56358S3b c56358S3b, String str) {
        this.A04.put(str, c56358S3b);
    }

    @Override // p000X.OYF
    public boolean BRf(String str) {
        C24750yX.A0G(str, 0);
        return this.A05.contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x015d  */
    @Override // p000X.OYF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Chf(String str) {
        View view;
        ViewGroup viewGroup;
        C24750yX.A0G(str, 0);
        C56358S3b c56358S3b = (C56358S3b) this.A04.get(str);
        if (c56358S3b != null) {
            this.A05.add(str);
            C136256a7 c136256a7 = this.A03;
            C24750yX.A0G(c136256a7, 0);
            C56353S2i c56353S2i = c56358S3b.A01;
            if (c56353S2i != null) {
                c56353S2i.setCallback(null);
                c56358S3b.A01 = null;
                c56358S3b.removeCallbacks(c56358S3b.A03);
                c56358S3b.invalidate();
                C136246a6 c136246a6 = c136256a7.A00;
                S3S s3s = c136246a6.A00;
                if (s3s == null) {
                    WeakReference weakReference = c136246a6.A01;
                    ViewParent parent = null;
                    if (weakReference != null) {
                        view = (View) weakReference.get();
                        if (view != null) {
                            parent = view.getParent();
                        }
                    } else {
                        view = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        s3s = new S3S(AbstractC93734aB.A0B(view), null, 0);
                        s3s.A07 = AnonymousClass001.A0t();
                        s3s.A06 = new Tu5(s3s);
                        C24750yX.A0C(s3s.getResources());
                        s3s.A03 = C0CS.A03(r1, 4.0f);
                        s3s.A02 = C0CS.A03(r1, 15.0f);
                        s3s.A01 = C0CS.A03(r1, -200.0f);
                        s3s.A00 = C0CS.A03(r1, 800.0f);
                        s3s.A05 = new C41617JkX(s3s, new C187308rY(s3s, 7));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s3s.A08 = c136246a6.A02;
                        c136246a6.A00 = s3s;
                        viewGroup.addView(s3s, viewGroup.indexOfChild(view) + 1);
                        c56353S2i.setCallback(s3s);
                        int[] iArr = new int[2];
                        c56358S3b.getLocationInWindow(iArr);
                        Rect bounds = c56353S2i.getBounds();
                        C24750yX.A0C(bounds);
                        iArr[0] = iArr[0] + bounds.left;
                        iArr[1] = iArr[1] + bounds.top;
                        int[] iArr2 = new int[2];
                        s3s.getLocationInWindow(iArr2);
                        int i = iArr[0] - iArr2[0];
                        int i2 = iArr[1] - iArr2[1];
                        c56353S2i.setBounds(0, 0, bounds.width(), bounds.height());
                        C57164ShW c57164ShW = new C57164ShW();
                        c57164ShW.A01 = c56353S2i;
                        TFF tff = new TFF();
                        tff.A05 = 0.0f;
                        tff.A06 = 0.0f;
                        tff.A02 = 0.0f;
                        tff.A03 = 1.0f;
                        tff.A04 = 1.0f;
                        tff.A00 = 0.0f;
                        tff.A01 = 0.0f;
                        c57164ShW.A03 = tff;
                        TG4 tg4 = new TG4();
                        tg4.A00 = 0.0f;
                        tg4.A01 = 0.0f;
                        tg4.A08 = 0.0f;
                        tg4.A09 = 0.0f;
                        tg4.A07 = 0.0f;
                        tg4.A04 = 0.0f;
                        tg4.A05 = 0.0f;
                        tg4.A06 = 0.0f;
                        tg4.A03 = -3.4028235E38f;
                        tg4.A02 = Float.MAX_VALUE;
                        c57164ShW.A02 = tg4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        tff.A05 = i;
                        tff.A06 = i2;
                        tff.A00 = c56353S2i.getBounds().centerX();
                        tff.A01 = c56353S2i.getBounds().centerY();
                        TG4 tg42 = c57164ShW.A02;
                        tg42.A09 = s3s.A01;
                        tg42.A01 = s3s.A00;
                        s3s.A07.add(c57164ShW);
                        s3s.invalidate();
                        Runnable runnable = s3s.A06;
                        s3s.removeCallbacks(runnable);
                        if (s3s.getWindowToken() != null) {
                            s3s.postOnAnimation(runnable);
                        }
                    }
                } else {
                    c56353S2i.setCallback(s3s);
                    int[] iArr3 = new int[2];
                    c56358S3b.getLocationInWindow(iArr3);
                    Rect bounds2 = c56353S2i.getBounds();
                    C24750yX.A0C(bounds2);
                    iArr3[0] = iArr3[0] + bounds2.left;
                    iArr3[1] = iArr3[1] + bounds2.top;
                    int[] iArr22 = new int[2];
                    s3s.getLocationInWindow(iArr22);
                    int i3 = iArr3[0] - iArr22[0];
                    int i22 = iArr3[1] - iArr22[1];
                    c56353S2i.setBounds(0, 0, bounds2.width(), bounds2.height());
                    C57164ShW c57164ShW2 = new C57164ShW();
                    c57164ShW2.A01 = c56353S2i;
                    TFF tff2 = new TFF();
                    tff2.A05 = 0.0f;
                    tff2.A06 = 0.0f;
                    tff2.A02 = 0.0f;
                    tff2.A03 = 1.0f;
                    tff2.A04 = 1.0f;
                    tff2.A00 = 0.0f;
                    tff2.A01 = 0.0f;
                    c57164ShW2.A03 = tff2;
                    TG4 tg43 = new TG4();
                    tg43.A00 = 0.0f;
                    tg43.A01 = 0.0f;
                    tg43.A08 = 0.0f;
                    tg43.A09 = 0.0f;
                    tg43.A07 = 0.0f;
                    tg43.A04 = 0.0f;
                    tg43.A05 = 0.0f;
                    tg43.A06 = 0.0f;
                    tg43.A03 = -3.4028235E38f;
                    tg43.A02 = Float.MAX_VALUE;
                    c57164ShW2.A02 = tg43;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    tff2.A05 = i3;
                    tff2.A06 = i22;
                    tff2.A00 = c56353S2i.getBounds().centerX();
                    tff2.A01 = c56353S2i.getBounds().centerY();
                    TG4 tg422 = c57164ShW2.A02;
                    tg422.A09 = s3s.A01;
                    tg422.A01 = s3s.A00;
                    s3s.A07.add(c57164ShW2);
                    s3s.invalidate();
                    Runnable runnable2 = s3s.A06;
                    s3s.removeCallbacks(runnable2);
                    if (s3s.getWindowToken() != null) {
                    }
                }
            }
            Object systemService = AbstractC93734aB.A0B(c56358S3b).getSystemService("vibrator");
            C24750yX.A0K(systemService, C18M.A00(13));
            AbstractC185038n3.A00((Vibrator) systemService, 50, 50L);
        }
    }

    @Override // p000X.OYF
    public void DGS(C56358S3b c56358S3b, String str) {
        Map map = this.A04;
        if (map.get(str) == c56358S3b) {
            map.remove(str);
        }
    }
}
