package p000X;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.widget.FrameLayout;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.Qmk, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54037Qmk {
    public int A00;
    public int A01;
    public BTS A02;
    public String A03;
    public String A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;
    public boolean A08;
    public final FrameLayout A09;
    public final Set A0A;
    public final ConcurrentLinkedQueue A0B;
    public final P1C[] A0C;
    public final C51383Os8[] A0D;
    public final long A0E;
    public final QG4 A0F;

    public C54037Qmk(Context context, long j) {
        C24750yX.A0G(context, 1);
        this.A0E = j;
        this.A09 = new FrameLayout(context);
        int i = 0;
        C51383Os8[] c51383Os8Arr = {new C51383Os8(context, 0), new C51383Os8(context, 1)};
        this.A0D = c51383Os8Arr;
        this.A0C = new P1C[]{new P1C(0, 0, 0.0f), new P1C(0, 0, 0.0f)};
        this.A0B = new ConcurrentLinkedQueue();
        this.A0F = new QG4(this);
        Set setA16 = ECH.A16();
        C24750yX.A0C(setA16);
        this.A0A = setA16;
        this.A01 = -1;
        do {
            C51383Os8 c51383Os8 = c51383Os8Arr[i];
            c51383Os8.A04 = this.A0F;
            c51383Os8.setAlpha(0.0f);
            this.A09.addView(c51383Os8);
            i++;
        } while (i < 2);
    }

    public static C118835ih A00(C54037Qmk c54037Qmk) {
        return c54037Qmk.A0D[c54037Qmk.A00 % 2].A08;
    }

    public static final void A01(C132016Je c132016Je, C54037Qmk c54037Qmk, boolean z) {
        String str = c132016Je.A0R.A0K;
        C51383Os8 c51383Os8 = c54037Qmk.A0D[(c54037Qmk.A00 + 1) % 2];
        c54037Qmk.A03 = str;
        c54037Qmk.A04 = null;
        C118835ih c118835ih = c51383Os8.A08;
        C118835ih.A0A(c118835ih, "stop", C18N.A1Z());
        C118835ih.A02(c118835ih.A0F.obtainMessage(37), c118835ih);
        c51383Os8.A08.A0S(c132016Je);
        c51383Os8.A06 = z;
        c51383Os8.A03 = c132016Je;
        String str2 = c132016Je.A0Z;
        if (str2 == null) {
            str2 = "";
        }
        c51383Os8.A05 = str2;
        c51383Os8.A00 = 0L;
        c54037Qmk.A06 = true;
    }

    public static final void A02(C54037Qmk c54037Qmk, int i) {
        int height;
        int width;
        float height2;
        if (i == c54037Qmk.A00 % 2) {
            P1C p1c = c54037Qmk.A0C[i];
            if (p1c.A04) {
                FrameLayout frameLayout = c54037Qmk.A09;
                if (frameLayout.getWidth() <= 0 || frameLayout.getHeight() <= 0 || frameLayout.getParent() == null) {
                    return;
                }
                Object parent = frameLayout.getParent();
                C24750yX.A0K(parent, C18M.A00(0));
                View view = (View) parent;
                if (view.getWidth() <= 0 || view.getHeight() <= 0) {
                    return;
                }
                float width2 = view.getWidth() / view.getHeight();
                float f = p1c.A00;
                float width3 = 0.0f;
                if (f <= width2) {
                    width = view.getWidth();
                    height = (int) (width / f);
                    height2 = (view.getHeight() - height) * 0.0f;
                } else {
                    height = view.getHeight();
                    width = (int) (height * f);
                    width3 = (view.getWidth() - width) * 0.0f;
                    height2 = 0.0f;
                }
                frameLayout.getLayoutParams().width = width;
                frameLayout.getLayoutParams().height = height;
                frameLayout.setX(width3);
                frameLayout.setY(height2);
                frameLayout.requestLayout();
            }
        }
    }

    public static final void A03(C54037Qmk c54037Qmk, String str, boolean z) {
        c54037Qmk.A05 = true;
        if (c54037Qmk.A03 != null) {
            Iterator it = c54037Qmk.A0A.iterator();
            while (it.hasNext()) {
                ((InterfaceC55977Rtd) it.next()).CbZ(str);
            }
        }
        int i = (c54037Qmk.A00 + 1) % 2;
        C51383Os8[] c51383Os8Arr = c54037Qmk.A0D;
        C51383Os8 c51383Os8 = c51383Os8Arr[i];
        A02(c54037Qmk, i);
        c51383Os8.A08.A0J();
        c51383Os8.bringToFront();
        c51383Os8.setAlpha(0.0f);
        C51383Os8 c51383Os82 = c51383Os8Arr[c54037Qmk.A00 % 2];
        c51383Os8.clearAnimation();
        c51383Os82.clearAnimation();
        c51383Os8.animate().setDuration(z ? c54037Qmk.A0E : 0L).alpha(1.0f).withEndAction(new RunnableC54894RRt(c54037Qmk, c51383Os82)).start();
    }

    public static final boolean A04(C54037Qmk c54037Qmk) {
        String str = c54037Qmk.A03;
        return str != null && str.equals(c54037Qmk.A04);
    }

    public final void A05() {
        this.A02 = null;
        C51383Os8[] c51383Os8Arr = this.A0D;
        int i = 0;
        do {
            C51383Os8 c51383Os8 = c51383Os8Arr[i];
            c51383Os8.A03 = null;
            c51383Os8.A06 = false;
            c51383Os8.A04 = null;
            Surface surface = c51383Os8.A01;
            if (surface != null) {
                surface.release();
            }
            c51383Os8.A01 = null;
            SurfaceTexture surfaceTexture = c51383Os8.getSurfaceTexture();
            if (surfaceTexture != null) {
                surfaceTexture.release();
            }
            c51383Os8.A08.A0K();
            i++;
        } while (i < 2);
    }

    public final void A06(BTS bts) {
        C132016Je c132016Je;
        C132016Je c132016Je2 = (C132016Je) bts.A01;
        Number number = (Number) bts.A00;
        if (this.A05) {
            this.A02 = bts;
            return;
        }
        int iIntValue = number.intValue();
        if (iIntValue == 0) {
            ConcurrentLinkedQueue concurrentLinkedQueue = this.A0B;
            concurrentLinkedQueue.add(c132016Je2);
            if (this.A06 || concurrentLinkedQueue.isEmpty() || (c132016Je = (C132016Je) concurrentLinkedQueue.poll()) == null) {
                return;
            }
            A01(c132016Je, this, false);
            return;
        }
        if (iIntValue == 1) {
            this.A0B.clear();
            A01(c132016Je2, this, false);
        } else {
            if (iIntValue != 2) {
                throw C18N.A16();
            }
            this.A0B.clear();
            this.A01 = -1;
            A01(c132016Je2, this, c132016Je2.A0e);
        }
    }
}
