package p000X;

import java.lang.annotation.Annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

/* renamed from: X.7BI, reason: invalid class name */
/* loaded from: classes4.dex */
public class C7BI {
    public static final C57T[] A01 = new C57T[0];
    public static final Annotation[] A02 = new Annotation[0];
    public final AbstractC72713Vx A00;

    public C7BI(AbstractC72713Vx abstractC72713Vx) {
        this.A00 = abstractC72713Vx;
    }

    private final AbstractC38401lN A04(AbstractC38401lN abstractC38401lN, Annotation annotation) {
        for (Annotation annotation2 : C38991mN.A0P(annotation.annotationType())) {
            if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention)) {
                if (!this.A00.A0x(annotation2)) {
                    abstractC38401lN = abstractC38401lN.A00(annotation2);
                } else if (!abstractC38401lN.A03(annotation2)) {
                    abstractC38401lN = A04(abstractC38401lN.A00(annotation2), annotation2);
                }
            }
        }
        return abstractC38401lN;
    }

    public final AbstractC38401lN A05(AbstractC38401lN abstractC38401lN, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            abstractC38401lN = abstractC38401lN.A00(annotation);
            if (this.A00.A0x(annotation)) {
                abstractC38401lN = A04(abstractC38401lN, annotation);
            }
        }
        return abstractC38401lN;
    }

    public final AbstractC38401lN A06(AbstractC38401lN abstractC38401lN, Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (!abstractC38401lN.A03(annotation)) {
                abstractC38401lN = abstractC38401lN.A00(annotation);
                AbstractC72713Vx abstractC72713Vx = this.A00;
                if (abstractC72713Vx.A0x(annotation)) {
                    for (Annotation annotation2 : C38991mN.A0P(annotation.annotationType())) {
                        if (!(annotation2 instanceof Target) && !(annotation2 instanceof Retention) && !abstractC38401lN.A03(annotation2)) {
                            abstractC38401lN = abstractC38401lN.A00(annotation2);
                            if (abstractC72713Vx.A0x(annotation2)) {
                                abstractC38401lN = A04(abstractC38401lN, annotation2);
                            }
                        }
                    }
                }
            }
        }
        return abstractC38401lN;
    }

    public final AbstractC38401lN A07(Annotation[] annotationArr) {
        AbstractC38401lN abstractC38401lNA00 = C83143tK.A00;
        for (Annotation annotation : annotationArr) {
            abstractC38401lNA00 = abstractC38401lNA00.A00(annotation);
            if (this.A00.A0x(annotation)) {
                abstractC38401lNA00 = A04(abstractC38401lNA00, annotation);
            }
        }
        return abstractC38401lNA00;
    }
}
