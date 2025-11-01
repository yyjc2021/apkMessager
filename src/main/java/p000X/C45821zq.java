package p000X;

import android.graphics.drawable.Drawable;
import java.util.WeakHashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.1zq */
/* loaded from: classes2.dex */
public final class C45821zq implements C4KD {
    public static C4KD A01;
    public static final C45831zr A02 = new C45831zr();
    public static final C4KD A03;
    public final WeakHashMap A00 = new WeakHashMap();

    static {
        C45841zs c45841zs = new C4KD() { // from class: X.1zs
            @Override // p000X.C4KD
            public void A58(String str, Drawable drawable) {
            }

            @Override // p000X.C4KD
            public void A59(Drawable drawable, String str, String str2, int i) {
            }

            @Override // p000X.C4KD
            public void A62(Drawable drawable, Drawable drawable2) {
            }

            @Override // p000X.C4KD
            public C68563Bb AW7(Drawable drawable) {
                return null;
            }
        };
        A03 = c45841zs;
        A01 = c45841zs;
    }

    @Override // p000X.C4KD
    public void A58(String str, Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        C68563Bb c68563Bb = new C68563Bb();
        c68563Bb.A01 = null;
        c68563Bb.A00 = null;
        c68563Bb.A03 = null;
        c68563Bb.A02 = str;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (this) {
            this.A00.put(drawable, c68563Bb);
        }
    }

    @Override // p000X.C4KD
    public void A59(Drawable drawable, String str, String str2, int i) {
        C68563Bb c68563Bb = new C68563Bb();
        c68563Bb.A01 = str;
        c68563Bb.A00 = Integer.valueOf(i);
        c68563Bb.A03 = str2;
        c68563Bb.A02 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        synchronized (this) {
            this.A00.put(drawable, c68563Bb);
        }
    }

    @Override // p000X.C4KD
    public synchronized void A62(Drawable drawable, Drawable drawable2) {
        C24750yX.A0I(drawable, drawable2);
        WeakHashMap weakHashMap = this.A00;
        C68563Bb c68563Bb = (C68563Bb) weakHashMap.get(drawable);
        if (c68563Bb != null) {
            weakHashMap.put(drawable2, c68563Bb);
        }
    }

    @Override // p000X.C4KD
    public synchronized C68563Bb AW7(Drawable drawable) {
        C24750yX.A0G(drawable, 0);
        return (C68563Bb) this.A00.get(drawable);
    }
}
