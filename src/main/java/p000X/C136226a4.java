package p000X;

import android.content.Context;
import android.graphics.RectF;
import android.os.Vibrator;
import android.view.Choreographer;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.6a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C136226a4 implements InterfaceC22140AgQ {
    public S3V A00;
    public WeakReference A01;
    public final Map A02 = new HashMap();
    public final Set A03 = new HashSet();

    @NeverInline
    public final void A00() {
        ViewGroup viewGroup;
        S3V s3v = this.A00;
        if (s3v != null) {
            this.A00 = null;
            ViewParent parent = s3v.getParent();
            if (!(parent instanceof ViewGroup) || (viewGroup = (ViewGroup) parent) == null) {
                return;
            }
            viewGroup.removeView(s3v);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a9, code lost:
    
        if (r7 == null) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean A01(String str, boolean z) {
        View view;
        C1932699w c1932699w = (C1932699w) this.A02.get(str);
        if (c1932699w == null) {
            this.A03.add(str);
            return true;
        }
        boolean z2 = false;
        if (!c1932699w.A03) {
            z2 = true;
            c1932699w.A03 = true;
            c1932699w.postDelayed(c1932699w.A02, 2000L);
        }
        if (z2) {
            S3V s3v = this.A00;
            if (s3v == null) {
                WeakReference weakReference = this.A01;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    ViewParent parent = view.getParent();
                    C24750yX.A0K(parent, AbstractC165597oP.A00(54));
                    ViewGroup viewGroup = (ViewGroup) parent;
                    if (viewGroup != null) {
                        Context contextA0B = AbstractC93734aB.A0B(view);
                        S3V s3v2 = new S3V(contextA0B, null, 0);
                        s3v2.A01 = new C41617JkX(s3v2, new C187308rY(s3v2, 6));
                        C56351S2g c56351S2g = new C56351S2g();
                        c56351S2g.A01 = contextA0B;
                        c56351S2g.A06 = TNv.A01(contextA0B);
                        c56351S2g.A07 = AnonymousClass001.A0t();
                        c56351S2g.A03 = Choreographer.getInstance();
                        c56351S2g.A05 = TNv.A02(255);
                        c56351S2g.A02 = new ChoreographerFrameCallbackC56260RzC(c56351S2g, 3);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        s3v2.A00 = c56351S2g;
                        s3v2.A02 = AnonymousClass001.A0t();
                        s3v2.setBackground(c56351S2g);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A00 = s3v2;
                        s3v2.A00.A04 = new TBG(this);
                        viewGroup.addView(s3v2, viewGroup.indexOfChild(view) + 1);
                        s3v = this.A00;
                    }
                }
            }
            List list = c1932699w.A00.A0F;
            C24750yX.A0G(list, 1);
            s3v.getLocationInWindow(new int[2]);
            int[] iArr = new int[2];
            c1932699w.getLocationInWindow(iArr);
            RectF rectF = new RectF(iArr[0], iArr[1] - r3[1], r2 + c1932699w.getWidth(), (iArr[1] + c1932699w.getHeight()) - r3[1]);
            List list2 = s3v.A02;
            List listA0m = AbstractC12100Xa.A0m(list);
            C57147Sgz c57147Sgz = new C57147Sgz();
            c57147Sgz.A01 = rectF;
            c57147Sgz.A00 = 1.0f;
            c57147Sgz.A02 = listA0m;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            list2.add(c57147Sgz);
            s3v.invalidate();
            if (!z) {
                Object systemService = AbstractC93734aB.A0B(s3v).getSystemService("vibrator");
                C24750yX.A0K(systemService, C18M.A00(13));
                AbstractC185038n3.A00((Vibrator) systemService, MapboxConstants.ANIMATION_DURATION_SHORT, 50L);
            }
            C56352S2h c56352S2h = c1932699w.A00;
            c56352S2h.A0E.clear();
            c56352S2h.invalidateSelf();
            return true;
        }
        return false;
    }

    @Override // p000X.InterfaceC22140AgQ
    public void ABl(C1932699w c1932699w, String str) {
        this.A02.put(str, c1932699w);
        if (this.A03.remove(str)) {
            A01(str, true);
        }
    }

    @Override // p000X.InterfaceC22140AgQ
    public void DGO(C1932699w c1932699w, String str) {
        Map map = this.A02;
        if (C24750yX.areEqual(map.get(str), c1932699w)) {
            map.remove(str);
        }
    }
}
