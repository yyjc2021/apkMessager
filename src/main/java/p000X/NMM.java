package p000X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* loaded from: classes9.dex */
public abstract class NMM {
    public final View A00;
    public final NMM A01;
    public final NMM A02;
    public final List A03 = AnonymousClass001.A0t();
    public final NFD A04;
    public final List A05;
    public final Set A06;

    public NMM(View view, NMM nmm) {
        this.A00 = view;
        this.A01 = nmm;
        this.A02 = nmm == null ? this : nmm.A0c();
        this.A05 = AnonymousClass001.A0t();
        this.A04 = new NFD(this);
        this.A06 = AnonymousClass001.A0x();
    }

    public static NMM A0B(Object obj) {
        NMM nmm = ((AbstractC46446M1u) obj).A00;
        C06D.A02(nmm);
        return nmm;
    }

    public static void A0C(NFD nfd, SX7 sx7, Object obj, int i) {
        nfd.A01(sx7, new LAp(obj, i));
    }

    private void A0k(List list) {
        if (this instanceof AbstractC46446M1u) {
            A0B(this).A0k(list);
            return;
        }
        list.add(this);
        Iterator it = this.A03.iterator();
        while (it.hasNext()) {
            ((NMM) it.next()).A0k(list);
        }
    }

    public Rect A0W() {
        if (this instanceof AbstractC46446M1u) {
            return A0B(this).A0W();
        }
        Rect rectA0n = A0n();
        NMM nmmA0Z = A0Z();
        Rect rect = nmmA0Z == null ? new Rect() : nmmA0Z.A0n();
        rectA0n.offset(-rect.left, -rect.top);
        return rectA0n;
    }

    public View A0X() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0X() : this.A00;
    }

    public NFD A0Y() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0Y() : this.A04;
    }

    public NMM A0Z() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0Z() : this.A01;
    }

    public NMM A0a(Integer num) {
        int iIntValue = num.intValue();
        if (iIntValue != -1) {
            for (NMM nmm : A0f()) {
                if (nmm.A0X().getId() == iIntValue) {
                    return nmm;
                }
            }
        }
        return null;
    }

    public NMM A0b(Long l) {
        if (l.longValue() != -1) {
            for (NMM nmm : A0f()) {
                Number number = (Number) nmm.A0d().A00(SX7.A1Q);
                if (number != null && number.longValue() != -1 && number.equals(l)) {
                    return nmm;
                }
            }
        }
        return null;
    }

    public C46447M1v A0c() {
        return (C46447M1v) this.A02;
    }

    public MZI A0d() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0d() : this.A04.A00;
    }

    public List A0e() throws InterruptedException {
        C49822O0a c49822O0a;
        C47985Mra c47985Mra;
        Window window;
        if (this instanceof AbstractC46446M1u) {
            return A0B(this).A0e();
        }
        NFD nfd = this.A04;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Map map = nfd.A01;
        CountDownLatch countDownLatch = new CountDownLatch(map.size());
        Iterator itA0v = C18O.A0v(map);
        while (itA0v.hasNext()) {
            SX7 sx7 = (SX7) itA0v.next();
            try {
                c49822O0a = new C49822O0a(nfd, arrayListA0t);
                c47985Mra = (C47985Mra) map.get(sx7);
            } catch (Exception e) {
                arrayListA0t.add(e);
            }
            if (c47985Mra == null) {
                throw AnonymousClass001.A0T("null generator");
            }
            C49823O0b c49823O0b = new C49823O0b(c49822O0a, nfd, sx7, countDownLatch);
            C46447M1v c46447M1v = c47985Mra.A00;
            View view = ((NMM) c46447M1v).A00;
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            HandlerThread handlerThread = new HandlerThread("UIQScreenCapture");
            AbstractC11190Tg.A00(handlerThread);
            handlerThread.start();
            PixelCopyOnPixelCopyFinishedListenerC48789Nb2 pixelCopyOnPixelCopyFinishedListenerC48789Nb2 = new PixelCopyOnPixelCopyFinishedListenerC48789Nb2(1, bitmapCreateBitmap, handlerThread, c49823O0b, c47985Mra);
            Activity activityA0s = c46447M1v.A0s();
            Handler handlerA0W = AbstractC36437HSs.A0W(handlerThread);
            if (activityA0s != null) {
                try {
                    window = activityA0s.getWindow();
                } catch (Throwable unused) {
                    handlerThread.quitSafely();
                    C46447M1v.A08(c49823O0b, c47985Mra.A01);
                }
                if (window != null && view == window.getDecorView()) {
                    PixelCopy.request(window, bitmapCreateBitmap, pixelCopyOnPixelCopyFinishedListenerC48789Nb2, handlerA0W);
                }
            }
            C46447M1v.A06(bitmapCreateBitmap, handlerA0W, pixelCopyOnPixelCopyFinishedListenerC48789Nb2, view);
            arrayListA0t.add(e);
        }
        Iterator itA0v2 = C18O.A0v(nfd.A02);
        while (itA0v2.hasNext()) {
            try {
                NFD.A00(nfd, (SX7) itA0v2.next());
            } catch (Exception e2) {
                arrayListA0t.add(e2);
            }
        }
        try {
            countDownLatch.await(5L, TimeUnit.SECONDS);
            return arrayListA0t;
        } catch (InterruptedException e3) {
            arrayListA0t.add(e3);
            return arrayListA0t;
        }
    }

    public List A0f() {
        if (this instanceof AbstractC46446M1u) {
            return A0B(this).A0f();
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        A0k(arrayListA0t);
        return arrayListA0t;
    }

    public List A0g() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0g() : this.A03;
    }

    public List A0h(Map map) {
        if (this instanceof AbstractC46446M1u) {
            return A0B(this).A0h(map);
        }
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        HashSet hashSetA0x = AnonymousClass001.A0x();
        NFD nfd = this.A04;
        for (SX7 sx7 : nfd.A03) {
            if (this != this.A02 && sx7.mGlobal) {
                Set set = (Set) map.get(SUN.ROOT);
                if (set == null) {
                    throw AnonymousClass001.A0T("missing ROOT data");
                }
                set.add(sx7);
            } else if (hashSetA0x.add(sx7)) {
                try {
                    NFD.A00(nfd, sx7);
                } catch (Throwable th) {
                    arrayListA0t.add(th);
                }
            }
        }
        for (Object obj : this.A06) {
            if (map.containsKey(obj)) {
                for (SX7 sx72 : (Set) map.get(obj)) {
                    if (hashSetA0x.add(sx72)) {
                        try {
                            NFD.A00(nfd, sx72);
                        } catch (Throwable th2) {
                            arrayListA0t.add(th2);
                        }
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public Set A0i() {
        return this instanceof AbstractC46446M1u ? A0B(this).A0i() : this.A06;
    }

    public void A0j(NMM nmm) {
        if (this instanceof AbstractC46446M1u) {
            A0B(this).A0j(nmm);
        } else if (nmm != null) {
            this.A03.add(nmm);
        }
    }

    public boolean A0l() {
        if (!(this instanceof AbstractC46446M1u)) {
            return true;
        }
        NMM nmm = ((AbstractC46446M1u) this).A00;
        return nmm != null && nmm.A0l();
    }

    public boolean A0m() {
        if (this instanceof AbstractC46446M1u) {
            return A0B(this).A0m();
        }
        return false;
    }

    public Rect A0n() {
        return A0B(this).A0n();
    }

    public Rect A0o() {
        return A0B(this).A0o();
    }

    public String A0p() {
        return A0B(this).A0p();
    }

    public List A0q() {
        return Collections.emptyList();
    }

    public abstract boolean A0r();
}
