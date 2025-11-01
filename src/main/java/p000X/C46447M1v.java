package p000X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.WindowManager;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.Callable;

/* renamed from: X.M1v */
/* loaded from: classes9.dex */
public final class C46447M1v extends NMM {
    public static Field A02;
    public static Field A03;
    public static Field A04;
    public static Field A05;
    public static Field A06;
    public static Method A07;
    public final C48383N1o A00;
    public final OXq A01;

    public C46447M1v(View view, C48383N1o c48383N1o, OXq oXq) {
        super(view, null);
        this.A01 = oXq;
        this.A00 = c48383N1o;
        A05();
        A04();
        A03();
    }

    public Context A00() {
        return super.A00.getContext();
    }

    public static Rect A02(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (A06 == null || A03 == null || A05 == null || A04 == null) {
            try {
                Class<?> cls = obj.getClass();
                Field declaredField = cls.getDeclaredField("mWindowAttributes");
                A06 = declaredField;
                declaredField.setAccessible(true);
                Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("surfaceInsets");
                A03 = declaredField2;
                declaredField2.setAccessible(true);
                Field declaredField3 = cls.getDeclaredField("mWidth");
                A05 = declaredField3;
                declaredField3.setAccessible(true);
                Field declaredField4 = cls.getDeclaredField("mHeight");
                A04 = declaredField4;
                declaredField4.setAccessible(true);
            } catch (IllegalAccessException | NoSuchFieldException unused) {
                return null;
            }
        }
        Rect rect = (Rect) A03.get(A06.get(obj));
        int iA01 = AnonymousClass001.A01(A05.get(obj));
        int iA012 = AnonymousClass001.A01(A04.get(obj));
        int i = rect.left;
        int i2 = rect.top;
        return new Rect(i, i2, i + iA01, i2 + iA012);
    }

    private void A03() {
        NFD nfd = this.A04;
        NMM.A0C(nfd, SX7.A0A, this, 29);
        NMM.A0C(nfd, SX7.A0H, this, 28);
        NMM.A0C(nfd, SX7.A16, this, 27);
        NMM.A0C(nfd, SX7.A0y, this, 26);
        NMM.A0C(nfd, SX7.A1B, this, 25);
        NMM.A0C(nfd, SX7.A1C, this, 24);
        NMM.A0C(nfd, SX7.A1D, this, 23);
        NMM.A0C(nfd, SX7.A1c, this, 22);
        this.A01.A5v(A00(), nfd);
        A0A(new LAp(this, 30));
    }

    private void A04() {
        NFD nfd = this.A04;
        SX7 sx7 = SX7.A01;
        Set set = nfd.A03;
        set.add(sx7);
        set.add(SX7.A1D);
    }

    private void A05() {
        this.A06.add(SUN.ROOT);
    }

    public static void A06(Bitmap bitmap, Handler handler, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, View view) throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (A07 == null) {
            Method declaredMethod = View.class.getDeclaredMethod("getViewRootImpl", null);
            A07 = declaredMethod;
            declaredMethod.setAccessible(true);
        }
        Object objInvoke = A07.invoke(view, null);
        if (objInvoke == null) {
            throw AnonymousClass001.A0P("Couldn't find viewRoot");
        }
        if (A02 == null) {
            Field declaredField = objInvoke.getClass().getDeclaredField("mSurface");
            A02 = declaredField;
            declaredField.setAccessible(true);
        }
        Surface surface = (Surface) A02.get(objInvoke);
        if (surface == null) {
            throw AnonymousClass001.A0P("Couldn't find surface");
        }
        Rect rectA02 = A02(objInvoke);
        if (rectA02 == null) {
            throw AnonymousClass001.A0P("Couldn't find srcRect");
        }
        PixelCopy.request(surface, rectA02, bitmap, onPixelCopyFinishedListener, handler);
    }

    public static void A08(InterfaceC50484OUw interfaceC50484OUw, Callable callable) {
        try {
            C49823O0b c49823O0b = (C49823O0b) interfaceC50484OUw;
            c49823O0b.A01.A00.A01(c49823O0b.A02, (Bitmap) callable.call());
            c49823O0b.A03.countDown();
        } catch (Throwable th) {
            interfaceC50484OUw.onFailure(th);
        }
    }

    private void A0A(Callable callable) {
        NFD nfd = this.A04;
        nfd.A01.put(SX7.A1F, new C47985Mra(this, callable));
    }

    @Override // p000X.NMM
    public Rect A0n() {
        return new Rect((Rect) A0d().A00(SX7.A1D));
    }

    @Override // p000X.NMM
    public Rect A0o() {
        Rect rect = (Rect) A0d().A00(SX7.A1D);
        return rect == null ? new Rect() : new Rect(0, 0, rect.width(), rect.height());
    }

    @Override // p000X.NMM
    public String A0p() {
        return "";
    }

    @Override // p000X.NMM
    public boolean A0r() {
        return false;
    }

    public Activity A0s() {
        Stack stack = new Stack();
        stack.push(this);
        while (!stack.empty()) {
            NMM nmm = (NMM) stack.pop();
            Activity activityAU1 = this.A01.AU1(nmm.A0X().getContext());
            if (activityAU1 != null) {
                return activityAU1;
            }
            Iterator it = nmm.A0g().iterator();
            while (it.hasNext()) {
                stack.push(it.next());
            }
        }
        return null;
    }

    public C48383N1o A0t() {
        return this.A00;
    }

    public TC5 A0u() {
        return this.A01.B2C();
    }
}
