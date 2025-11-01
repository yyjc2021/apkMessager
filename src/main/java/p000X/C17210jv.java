package p000X;

import android.os.SystemClock;
import android.view.InputEvent;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManagerGlobal;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17210jv {
    public static final C17210jv A03 = new C17210jv();
    public C13730cK A00;
    public Class A01;
    public final boolean A02;

    public static void A00(View view, final C17210jv c17210jv) {
        final Window.Callback callback;
        if (view != null) {
            if (c17210jv.A01 == null) {
                Class<?> cls = view.getClass();
                if (cls.getName().contains("DecorView")) {
                    c17210jv.A01 = cls;
                }
            }
            Class<?> cls2 = c17210jv.A01;
            if (cls2 == null || view.getClass() == cls2) {
                try {
                    final Window window = (Window) AnonymousClass001.A0s(view.getClass(), "mWindow").get(view);
                    if (window == null || (callback = window.getCallback()) == null || Proxy.isProxyClass(callback.getClass())) {
                        return;
                    }
                    window.setCallback((Window.Callback) Proxy.newProxyInstance(C17210jv.class.getClassLoader(), new Class[]{Window.Callback.class}, new InvocationHandler(callback, window, c17210jv) { // from class: X.0ju
                        public final Window.Callback A00;
                        public final Window A01;
                        public final /* synthetic */ C17210jv A02;

                        {
                            this.A02 = c17210jv;
                            this.A01 = window;
                            this.A00 = callback;
                        }

                        @Override // java.lang.reflect.InvocationHandler
                        public Object invoke(Object obj, Method method, Object[] objArr) {
                            C17210jv c17210jv2 = this.A02;
                            C17210jv c17210jv3 = C17210jv.A03;
                            if (c17210jv2.A00 != null && objArr != null && objArr.length == 1) {
                                Object obj2 = objArr[0];
                                if (obj2 instanceof MotionEvent) {
                                    InputEvent inputEvent = (InputEvent) obj2;
                                    C13320be c13320be = C13320be.A0F;
                                    if (c13320be != null) {
                                        c13320be.A02++;
                                        c13320be.A04 = Math.max(c13320be.A04, SystemClock.uptimeMillis() - inputEvent.getEventTime());
                                    }
                                } else if (obj2 instanceof KeyEvent) {
                                    InputEvent inputEvent2 = (InputEvent) obj2;
                                    C13320be c13320be2 = C13320be.A0F;
                                    if (c13320be2 != null) {
                                        c13320be2.A00++;
                                        c13320be2.A03 = Math.max(c13320be2.A03, SystemClock.uptimeMillis() - inputEvent2.getEventTime());
                                    }
                                }
                            }
                            return method.invoke(this.A00, objArr);
                        }
                    }));
                } catch (Throwable unused) {
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C17210jv() {
        boolean z;
        try {
            WindowManagerGlobal windowManagerGlobal = WindowManagerGlobal.getInstance();
            Field declaredField = Field.class.getDeclaredField("accessFlags");
            declaredField.setAccessible(true);
            Class<?> cls = windowManagerGlobal.getClass();
            Field fieldA0r = AnonymousClass001.A0r(cls, "mRoots");
            declaredField.setInt(fieldA0r, fieldA0r.getModifiers() & (-17));
            Object obj = fieldA0r.get(windowManagerGlobal);
            if (obj != null) {
                final ArrayList arrayList = (ArrayList) obj;
                fieldA0r.set(windowManagerGlobal, new ArrayList<T>(arrayList) { // from class: X.0jt
                    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
                    public /* bridge */ /* synthetic */ boolean add(Object obj2) {
                        C17210jv c17210jv = C17210jv.A03;
                        return super.add(obj2);
                    }

                    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                    public /* bridge */ /* synthetic */ Object remove(int i) {
                        Object objRemove = super.remove(i);
                        C17210jv c17210jv = C17210jv.A03;
                        return objRemove;
                    }
                });
                Field fieldA0r2 = AnonymousClass001.A0r(cls, "mViews");
                declaredField.setInt(fieldA0r2, fieldA0r2.getModifiers() & (-17));
                Object obj2 = fieldA0r2.get(windowManagerGlobal);
                if (obj2 != null) {
                    final ArrayList arrayList2 = (ArrayList) obj2;
                    fieldA0r2.set(windowManagerGlobal, new ArrayList<T>(arrayList2) { // from class: X.0js
                        {
                            super(arrayList2);
                            Iterator it = arrayList2.iterator();
                            while (it.hasNext()) {
                                C17210jv.A00((View) it.next(), this.this$0);
                            }
                        }

                        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
                        public /* bridge */ /* synthetic */ boolean add(Object obj3) {
                            View view = (View) obj3;
                            C17210jv.A00(view, this.this$0);
                            return super.add(view);
                        }

                        @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                        public /* bridge */ /* synthetic */ Object remove(int i) {
                            return super.remove(i);
                        }
                    });
                    z = true;
                } else {
                    z = false;
                }
            }
        } catch (Throwable unused) {
            z = false;
        }
        this.A02 = z;
    }
}
