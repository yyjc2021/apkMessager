package p000X;

import android.util.Log;
import com.facebook.common.stringformat.StringFormatUtil;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import redex.C$StoreFenceHelper;

/* renamed from: X.0l4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C17820l4 {
    public static final C17810l3 A0B = new C17810l3();
    public int A00;
    public int A01;
    public int A02;
    public C17810l3 A03;
    public Class A04;
    public Object A05;
    public String A06;
    public Constructor A07;
    public Constructor A08;
    public Method A09;
    public InterfaceC15560fU[] A0A;

    public static C17820l4 A03(Class cls, Class[] clsArr, int i) throws NoSuchMethodException, SecurityException {
        int i2;
        Object obj;
        String str;
        Method declaredMethod;
        C17820l4 c17820l4 = new C17820l4();
        c17820l4.A05 = AnonymousClass001.A0S();
        c17820l4.A04 = cls;
        String strA0Z = AbstractC10760Rg.A0Z("ObjPool_", cls.getSimpleName());
        c17820l4.A06 = strA0Z;
        c17820l4.A02 = i;
        try {
            declaredMethod = cls.getDeclaredMethod("newInitWith", clsArr);
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException e) {
            e.getMessage();
            int i3 = 0;
            int i4 = 0;
            while (true) {
                if (i2 >= clsArr.length) {
                    obj = A0B;
                    break;
                }
                Class cls2 = clsArr[i2];
                if (cls2.isPrimitive()) {
                    if (Integer.TYPE.equals(cls2) && 2 >= (i4 = i4 + 1)) {
                    }
                    Constructor declaredConstructor = cls.getDeclaredConstructor(clsArr);
                    declaredConstructor.setAccessible(true);
                    obj = declaredConstructor;
                    break;
                }
                i3++;
                i2 = 2 >= i3 ? i2 + 1 : 0;
                try {
                    Constructor declaredConstructor2 = cls.getDeclaredConstructor(clsArr);
                    declaredConstructor2.setAccessible(true);
                    obj = declaredConstructor2;
                    break;
                } catch (NoSuchMethodException e2) {
                    e2.getMessage();
                    String str2 = String.format("%s: Can't create an inst with the given types, \n you must either use default handled types (any combination of at most 2 objs and 2 ints) \n OR a ctor or method initer with name newInitWith which takes args (%s).\n\t Method init errmsg: %s\n\t ctor init errmsg: %s", strA0Z, Arrays.toString(clsArr), e.getMessage(), e2.getMessage());
                    Log.e(strA0Z, str2);
                    throw new RuntimeException(str2, e);
                }
            }
        }
        if (Modifier.isStatic(declaredMethod.getModifiers())) {
            throw new NoSuchMethodException(String.format("%s: Method %s. newInitWith (%s) cannot be static.", strA0Z, cls, Arrays.toString(clsArr)));
        }
        try {
            cls.getDeclaredConstructor(null);
            obj = declaredMethod;
            AnonymousClass066.A00(obj);
            try {
                if (obj instanceof C17810l3) {
                    c17820l4.A03 = (C17810l3) obj;
                    c17820l4.A09 = null;
                    c17820l4.A07 = null;
                    str = "default initer";
                } else {
                    if (!(obj instanceof Method)) {
                        if (!(obj instanceof Constructor)) {
                            throw AnonymousClass001.A0P(AnonymousClass001.A0Y(obj));
                        }
                        c17820l4.A03 = null;
                        c17820l4.A09 = null;
                        c17820l4.A07 = (Constructor) obj;
                        c17820l4.A08 = null;
                        c17820l4.A0A = new InterfaceC15560fU[i];
                        c17820l4.A00 = 0;
                        c17820l4.A01 = 0;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        return c17820l4;
                    }
                    c17820l4.A03 = null;
                    c17820l4.A09 = (Method) obj;
                    c17820l4.A07 = null;
                    str = "method initer";
                }
                Constructor declaredConstructor3 = cls.getDeclaredConstructor(new Class[0]);
                declaredConstructor3.setAccessible(true);
                c17820l4.A08 = declaredConstructor3;
                c17820l4.A0A = new InterfaceC15560fU[i];
                c17820l4.A00 = 0;
                c17820l4.A01 = 0;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c17820l4;
            } catch (NoSuchMethodException e3) {
                Log.w(strA0Z, AbstractC10760Rg.A0x("Could not find empty ctor ", str, ": ", e3.getMessage()));
                throw AnonymousClass001.A0U(e3);
            }
        } catch (NoSuchMethodException e4) {
            throw new NoSuchMethodException(String.format("%s: Ctor %s. newInitWith (%s) cannot be used if there is no empty ctor. Err msg: %s", strA0Z, cls, Arrays.toString(clsArr), e4.getMessage()));
        }
    }

    private InterfaceC15560fU A00() {
        if (this.A00 == this.A01) {
            return null;
        }
        synchronized (this.A05) {
            int i = this.A00;
            if (i == this.A01) {
                return null;
            }
            InterfaceC15560fU[] interfaceC15560fUArr = this.A0A;
            InterfaceC15560fU interfaceC15560fU = interfaceC15560fUArr[i];
            interfaceC15560fUArr[i] = null;
            int i2 = i + 1;
            int i3 = this.A02;
            if (i3 <= i2) {
                i2 -= i3;
            }
            this.A00 = i2;
            return interfaceC15560fU;
        }
    }

    public static InterfaceC15560fU A01(C17820l4 c17820l4, Object obj, Object obj2, int i, int i2) {
        AnonymousClass066.A00(c17820l4.A03);
        InterfaceC15560fU interfaceC15560fUA00 = c17820l4.A00();
        if (interfaceC15560fUA00 == null) {
            Constructor constructor = c17820l4.A08;
            String str = c17820l4.A06;
            AnonymousClass066.A02(constructor, "%s: Must have an empty ctor to create obj pool item", str);
            try {
                interfaceC15560fUA00 = (InterfaceC15560fU) constructor.newInstance(null);
                AbstractC15570fV abstractC15570fV = (AbstractC15570fV) interfaceC15560fUA00;
                AnonymousClass066.A05(AnonymousClass001.A1T(abstractC15570fV.A00));
                abstractC15570fV.A00 = c17820l4;
            } catch (Exception e) {
                throw new RuntimeException(String.format("%s: Failed to init %s with args (obj1: %s, obj2: %s, arg1: %s, arg2: %s)", str, c17820l4.A04, obj != null ? AnonymousClass001.A0Y(obj) : "<Unknown Class>", obj2 != null ? AnonymousClass001.A0Y(obj2) : "<Unknown Class>", Integer.valueOf(i), Integer.valueOf(i2)), e);
            }
        }
        interfaceC15560fUA00.CHY(i, obj, obj2);
        return interfaceC15560fUA00;
    }

    public static void A04(Object obj, boolean z) {
        if (obj == null || !(obj instanceof InterfaceC15560fU)) {
            return;
        }
        if (obj instanceof AbstractC15570fV) {
            ((AbstractC15570fV) obj).A02(z);
            return;
        }
        InterfaceC15560fU interfaceC15560fU = (InterfaceC15560fU) obj;
        if (!z || ((AbstractC15570fV) interfaceC15560fU).A02) {
            C17820l4 c17820l4 = ((AbstractC15570fV) interfaceC15560fU).A00;
            AnonymousClass066.A00(c17820l4);
            if (c17820l4 != null) {
                c17820l4.A05(interfaceC15560fU);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035 A[Catch: all -> 0x004d, PHI: r2
      0x0035: PHI (r2v3 boolean) = (r2v2 boolean), (r2v4 boolean) binds: [B:18:0x002e, B:20:0x0032] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {, blocks: (B:17:0x0029, B:19:0x0030, B:31:0x004b, B:22:0x0035, B:27:0x0041, B:29:0x0047, B:30:0x0049), top: B:39:0x0029 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0011  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A05(InterfaceC15560fU interfaceC15560fU) {
        boolean z;
        if (interfaceC15560fU != null) {
            C17820l4 c17820l4 = ((AbstractC15570fV) interfaceC15560fU).A00;
            AnonymousClass066.A00(c17820l4);
            if (c17820l4 != null) {
                z = c17820l4 == this;
            }
            String str = this.A06;
            if (!z) {
                throw AnonymousClass001.A0L(StringFormatUtil.formatStrLocaleSafe("%s: Recycle was given an inst of another pool", str));
            }
            int i = this.A00;
            int i2 = this.A01;
            if (i == 0) {
                i = this.A02;
            }
            if (i2 != i - 1) {
                interfaceC15560fU.Clg();
                synchronized (this.A05) {
                    int i3 = this.A00;
                    int i4 = this.A01;
                    boolean z2 = false;
                    if (i3 != 0) {
                        z2 = true;
                        if (i4 != i3 - 1) {
                            boolean zA1P = AnonymousClass001.A1P(i4, this.A02 - 1);
                            if (z2 || !zA1P) {
                                this.A0A[i4] = interfaceC15560fU;
                                this.A01 = zA1P ? 0 : i4 + 1;
                            }
                        }
                    }
                }
            }
        }
    }

    public static InterfaceC15560fU A02(C17820l4 c17820l4, Object... objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        InterfaceC15560fU interfaceC15560fUA00;
        InterfaceC15560fU interfaceC15560fUA002 = c17820l4.A00();
        if (interfaceC15560fUA002 != null) {
            if (c17820l4.A03 != null) {
                C17810l3.A00(interfaceC15560fUA002, null, objArr, true);
                return interfaceC15560fUA002;
            }
            Method method = c17820l4.A09;
            if (method != null) {
                try {
                    method.invoke(interfaceC15560fUA002, objArr);
                } catch (Exception e) {
                    throw new RuntimeException(String.format("%s: Cannot reuse class %s with method %s. Err %s: %s", c17820l4.A06, c17820l4.A04, method.getName(), e.getClass(), e.getMessage()), e);
                }
            }
            ((AbstractC15570fV) interfaceC15560fUA002).CHY(0, null, null);
            return interfaceC15560fUA002;
        }
        try {
            Constructor constructor = c17820l4.A08;
            if (c17820l4.A03 != null) {
                interfaceC15560fUA00 = C17810l3.A00(null, c17820l4, objArr, false);
            } else {
                Constructor constructor2 = c17820l4.A07;
                if (constructor2 != null) {
                    interfaceC15560fUA00 = (InterfaceC15560fU) constructor2.newInstance(objArr);
                } else {
                    Method method2 = c17820l4.A09;
                    if (method2 == null) {
                        throw new IllegalStateException();
                    }
                    AnonymousClass066.A02(constructor, "%s: Must have an empty ctor to use method init", c17820l4.A06);
                    interfaceC15560fUA00 = (InterfaceC15560fU) constructor.newInstance(null);
                    method2.invoke(interfaceC15560fUA00, objArr);
                }
            }
            AbstractC15570fV abstractC15570fV = (AbstractC15570fV) interfaceC15560fUA00;
            AnonymousClass066.A05(AnonymousClass001.A1T(abstractC15570fV.A00));
            abstractC15570fV.A00 = c17820l4;
            return interfaceC15560fUA00;
        } catch (Exception e2) {
            throw new RuntimeException(String.format("Failed to init %s with %d args (%s)", c17820l4.A04, Integer.valueOf(objArr.length), Arrays.toString(objArr)), e2);
        }
    }
}
