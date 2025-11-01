package p000X;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;

/* renamed from: X.3K1, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C3K1 {
    public int A03() {
        if (this instanceof C36q) {
            return 0;
        }
        return ((C38381lL) this).A05.getModifiers();
    }

    public AbstractC38111ku A04() {
        return this instanceof C36q ? ((C36q) this)._type : ((C38381lL) this).A03;
    }

    public Class A05() {
        return this instanceof C36q ? ((C36q) this)._type._class : ((C38381lL) this).A05;
    }

    public String A06() {
        return this instanceof C36q ? ((C36q) this)._name : ((C38381lL) this).A05.getName();
    }

    public Annotation A07(Class cls) {
        if (this instanceof C38381lL) {
            return ((C38381lL) this).A04.AWQ(cls);
        }
        C57T c57t = ((AbstractC65042x3) this).A00;
        if (c57t == null || c57t.A00 == null) {
            return null;
        }
        return c57t.AWQ(cls);
    }

    public AnnotatedElement A08() {
        if (this instanceof C36q) {
            return null;
        }
        throw C0RU.createAndThrow();
    }

    public abstract boolean equals(Object obj);

    public abstract int hashCode();

    public abstract String toString();
}
