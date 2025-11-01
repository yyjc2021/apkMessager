package p000X;

import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.Member;

/* renamed from: X.57W */
/* loaded from: classes4.dex */
public final class C57W extends AbstractC65042x3 implements Serializable {
    public static final long serialVersionUID = 1;
    public final transient Field A00;
    public C21489AOr _serialization;

    public C57W(C21489AOr c21489AOr) {
        super(null, null);
        this.A00 = null;
        this._serialization = c21489AOr;
    }

    @Override // p000X.C3K1
    public int A03() {
        return this.A00.getModifiers();
    }

    @Override // p000X.C3K1
    public AbstractC38111ku A04() {
        return this.A01.CsO(this.A00.getGenericType());
    }

    @Override // p000X.C3K1
    public Class A05() {
        return this.A00.getType();
    }

    @Override // p000X.C3K1
    public String A06() {
        return this.A00.getName();
    }

    @Override // p000X.C3K1
    public /* bridge */ /* synthetic */ AnnotatedElement A08() {
        return this.A00;
    }

    @Override // p000X.AbstractC65042x3
    public /* bridge */ /* synthetic */ C3K1 A09(C57T c57t) {
        return new C57W(c57t, this.A01, this.A00);
    }

    @Override // p000X.AbstractC65042x3
    public Class A0A() {
        return this.A00.getDeclaringClass();
    }

    @Override // p000X.AbstractC65042x3
    public Object A0B(Object obj) {
        try {
            return this.A00.get(obj);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0x("Failed to getValue() for field ", A0C(), ": ", e.getMessage()), e);
        }
    }

    @Override // p000X.AbstractC65042x3
    public Member A0D() {
        return this.A00;
    }

    public void A0F(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException {
        try {
            this.A00.set(obj, obj2);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException(AbstractC10760Rg.A0x("Failed to setValue() for field ", A0C(), ": ", e.getMessage()), e);
        }
    }

    @Override // p000X.C3K1
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (C38991mN.A0M(getClass(), obj)) {
            return AbstractC57752iI.A00(this.A00, ((C57W) obj).A00);
        }
        return false;
    }

    @Override // p000X.C3K1
    public int hashCode() {
        Field field = this.A00;
        if (field == null) {
            return 0;
        }
        return field.hashCode();
    }

    public Object readResolve() throws NoSuchFieldException {
        C21489AOr c21489AOr = this._serialization;
        Class cls = c21489AOr.clazz;
        try {
            Field declaredField = cls.getDeclaredField(c21489AOr.name);
            if (!declaredField.isAccessible()) {
                C38991mN.A0J(declaredField, false);
            }
            return new C57W(null, null, declaredField);
        } catch (Exception unused) {
            throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Could not find method '", this._serialization.name, "' from Class '", cls.getName()));
        }
    }

    @Override // p000X.C3K1
    public String toString() {
        return AbstractC10760Rg.A0k("[field ", A0C(), "]");
    }

    public Object writeReplace() {
        Field field = this.A00;
        C21489AOr c21489AOr = new C21489AOr();
        c21489AOr.clazz = field.getDeclaringClass();
        c21489AOr.name = field.getName();
        return new C57W(c21489AOr);
    }

    public C57W(C57T c57t, C4BL c4bl, Field field) {
        super(c57t, c4bl);
        field.getClass();
        this.A00 = field;
    }
}
