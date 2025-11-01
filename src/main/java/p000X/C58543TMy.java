package p000X;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.TMy, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C58543TMy {
    public String A00;
    public Map A01;

    public static C58543TMy A00(String str) {
        Map mapEmptyMap = Collections.emptyMap();
        C58543TMy c58543TMy = new C58543TMy();
        c58543TMy.A00 = str;
        c58543TMy.A01 = mapEmptyMap;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c58543TMy;
    }

    public static Annotation A01(C58543TMy c58543TMy, Object obj) {
        return (Annotation) c58543TMy.A01.get(obj);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C58543TMy) {
                C58543TMy c58543TMy = (C58543TMy) obj;
                if (!this.A00.equals(c58543TMy.A00) || !this.A01.equals(c58543TMy.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + this.A01.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("FieldDescriptor{name=");
        sbA0k.append(this.A00);
        sbA0k.append(", properties=");
        return AbstractC165637oT.A0v(this.A01.values(), sbA0k);
    }
}
