package p000X;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

/* renamed from: X.57n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1084757n extends C7BI {
    public C1084857o A00;
    public final C4BL A01;
    public final boolean A02;

    public C1084757n(AbstractC72713Vx abstractC72713Vx, C4BL c4bl, boolean z) {
        super(abstractC72713Vx);
        this.A01 = c4bl;
        this.A02 = z;
    }

    public static C1084857o A00(C1084757n c1084757n, C39001mO c39001mO, C39001mO c39001mO2) {
        C57T[] c57tArrA03;
        int i;
        Annotation[][] annotationArr;
        int i2;
        C4BL c4bl;
        Constructor constructor;
        C57T c57tA02;
        C57T[] c57tArr;
        int parameterCount = c39001mO.A00;
        if (parameterCount < 0) {
            parameterCount = c39001mO.A01.getParameterCount();
            c39001mO.A00 = parameterCount;
        }
        if (((C7BI) c1084757n).A00 == null) {
            c4bl = c1084757n.A01;
            constructor = c39001mO.A01;
            c57tA02 = new C57T();
            if (parameterCount != 0) {
                c57tArr = new C57T[parameterCount];
                for (int i3 = 0; i3 < parameterCount; i3++) {
                    c57tArr[i3] = new C57T();
                }
            }
            return new C1084857o(c57tA02, c4bl, constructor, c57tArr);
        }
        if (parameterCount != 0) {
            Annotation[][] parameterAnnotations = c39001mO.A03;
            if (parameterAnnotations == null) {
                parameterAnnotations = c39001mO.A01.getParameterAnnotations();
                c39001mO.A03 = parameterAnnotations;
            }
            int length = parameterAnnotations.length;
            Annotation[][] parameterAnnotations2 = null;
            if (parameterCount != length) {
                Constructor constructor2 = c39001mO.A01;
                Class<?> declaringClass = constructor2.getDeclaringClass();
                C39001mO[] c39001mOArr = C38991mN.A01;
                if (Enum.class.isAssignableFrom(declaringClass) && parameterCount == (i2 = length + 2)) {
                    annotationArr = new Annotation[i2][];
                    System.arraycopy(parameterAnnotations, 0, annotationArr, 2, length);
                } else {
                    if (!declaringClass.isMemberClass() || parameterCount != (i = length + 1)) {
                        throw AnonymousClass001.A0P(String.format("Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations", C18O.A1a(constructor2.getDeclaringClass().getName(), Integer.valueOf(parameterCount), length)));
                    }
                    annotationArr = new Annotation[i][];
                    System.arraycopy(parameterAnnotations, 0, annotationArr, 1, length);
                    annotationArr[0] = C7BI.A02;
                }
                c57tArrA03 = c1084757n.A03(annotationArr, null);
            } else {
                if (c39001mO2 != null && (parameterAnnotations2 = c39001mO2.A03) == null) {
                    parameterAnnotations2 = c39001mO2.A01.getParameterAnnotations();
                    c39001mO2.A03 = parameterAnnotations2;
                }
                c57tArrA03 = c1084757n.A03(parameterAnnotations, parameterAnnotations2);
            }
            return new C1084857o(A02(c1084757n, c39001mO, c39001mO2), c1084757n.A01, c39001mO.A01, c57tArrA03);
        }
        c4bl = c1084757n.A01;
        constructor = c39001mO.A01;
        c57tA02 = A02(c1084757n, c39001mO, c39001mO2);
        c57tArr = C7BI.A01;
        return new C1084857o(c57tA02, c4bl, constructor, c57tArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004d A[PHI: r2
      0x004d: PHI (r2v1 X.57T) = (r2v0 X.57T), (r2v3 X.57T) binds: [B:14:0x0035, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1084557k A01(C1084757n c1084757n, C4BL c4bl, Method method, Method method2) {
        C57T c57tA01;
        C57T[] c57tArrA03;
        int length = method.getParameterTypes().length;
        if (((C7BI) c1084757n).A00 == null) {
            c57tA01 = new C57T();
            if (length != 0) {
                c57tArrA03 = new C57T[length];
                int i = 0;
                do {
                    c57tArrA03[i] = new C57T();
                    i++;
                } while (i < length);
            } else {
                c57tArrA03 = C7BI.A01;
            }
        } else {
            AbstractC38401lN abstractC38401lNA07 = c1084757n.A07(method.getDeclaredAnnotations());
            if (method2 != null) {
                abstractC38401lNA07 = c1084757n.A05(abstractC38401lNA07, method2.getDeclaredAnnotations());
            }
            c57tA01 = abstractC38401lNA07.A01();
            if (length != 0) {
                c57tArrA03 = c1084757n.A03(method.getParameterAnnotations(), method2 == null ? null : method2.getParameterAnnotations());
            }
        }
        return new C1084557k(c57tA01, c4bl, method, c57tArrA03);
    }

    public static C57T A02(C1084757n c1084757n, C39001mO c39001mO, C39001mO c39001mO2) {
        if (!c1084757n.A02) {
            return new C57T();
        }
        Annotation[] declaredAnnotations = c39001mO.A02;
        if (declaredAnnotations == null) {
            declaredAnnotations = c39001mO.A01.getDeclaredAnnotations();
            c39001mO.A02 = declaredAnnotations;
        }
        AbstractC38401lN abstractC38401lNA05 = C83143tK.A00;
        if (0 < declaredAnnotations.length) {
            abstractC38401lNA05 = c1084757n.A07(declaredAnnotations);
        }
        if (c39001mO2 != null) {
            Annotation[] declaredAnnotations2 = c39001mO2.A02;
            if (declaredAnnotations2 == null) {
                declaredAnnotations2 = c39001mO2.A01.getDeclaredAnnotations();
                c39001mO2.A02 = declaredAnnotations2;
            }
            abstractC38401lNA05 = c1084757n.A05(abstractC38401lNA05, declaredAnnotations2);
        }
        return abstractC38401lNA05.A01();
    }

    private C57T[] A03(Annotation[][] annotationArr, Annotation[][] annotationArr2) {
        if (!this.A02) {
            return C7BI.A01;
        }
        int length = annotationArr.length;
        C57T[] c57tArr = new C57T[length];
        for (int i = 0; i < length; i++) {
            AbstractC38401lN abstractC38401lNA05 = C83143tK.A00;
            Annotation[] annotationArr3 = annotationArr[i];
            if (0 < annotationArr3.length) {
                abstractC38401lNA05 = A05(abstractC38401lNA05, annotationArr3);
            }
            if (annotationArr2 != null) {
                abstractC38401lNA05 = A05(abstractC38401lNA05, annotationArr2[i]);
            }
            c57tArr[i] = abstractC38401lNA05.A01();
        }
        return c57tArr;
    }
}
