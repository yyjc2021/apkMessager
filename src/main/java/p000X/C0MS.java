package p000X;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* renamed from: X.0MS */
/* loaded from: classes.dex */
public abstract class C0MS implements C0LB, Serializable {
    public static final Object NO_RECEIVER = C02T.A00;
    public final boolean isTopLevel;
    public final String name;
    public final Class owner;
    public final Object receiver;
    public transient C0LB reflected;
    public final String signature;

    public abstract C0LB computeReflected();

    public C0LB compute() {
        C0LB c0lb = this.reflected;
        if (c0lb != null) {
            return c0lb;
        }
        this.reflected = this;
        return this;
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public C0LW getOwner() {
        final Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        return this.isTopLevel ? new InterfaceC09300Jz(cls) { // from class: X.0RA
            public final Class A00;

            @Override // p000X.InterfaceC09300Jz
            public Class Aun() {
                return this.A00;
            }

            public boolean equals(Object obj) {
                return (obj instanceof C0RA) && C24750yX.areEqual(this.A00, ((C0RA) obj).A00);
            }

            public int hashCode() {
                return this.A00.hashCode();
            }

            {
                this.A00 = cls;
            }

            public String toString() {
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append(this.A00);
                return AnonymousClass001.A0e(" (Kotlin reflection is not available)", sbA0k);
            }
        } : new C08O(cls);
    }

    public String getSignature() {
        return this.signature;
    }

    public C0MS(Object obj, Class cls, String str, String str2, boolean z) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z;
    }

    @Override // p000X.C0LB
    public Object call(Object... objArr) {
        getReflected().call(objArr);
        throw null;
    }

    @Override // p000X.C0LB
    public Object callBy(Map map) {
        getReflected().callBy(map);
        throw null;
    }

    @Override // p000X.InterfaceC09480Ky
    public List getAnnotations() {
        getReflected().getAnnotations();
        throw null;
    }

    @Override // p000X.C0LB
    public List getParameters() {
        getReflected().getParameters();
        throw null;
    }

    public C0LB getReflected() {
        C0LB c0lbCompute = compute();
        if (c0lbCompute != this) {
            return c0lbCompute;
        }
        throw new Error() { // from class: X.12H
        };
    }

    @Override // p000X.C0LB
    public InterfaceC24730yV getReturnType() {
        getReflected().getReturnType();
        throw null;
    }

    @Override // p000X.C0LB
    public List getTypeParameters() {
        getReflected().getTypeParameters();
        throw null;
    }

    @Override // p000X.C0LB
    public EnumC21120r8 getVisibility() {
        getReflected().getVisibility();
        throw null;
    }

    @Override // p000X.C0LB
    public boolean isAbstract() {
        getReflected().isAbstract();
        throw null;
    }

    @Override // p000X.C0LB
    public boolean isFinal() {
        getReflected().isFinal();
        throw null;
    }

    @Override // p000X.C0LB
    public boolean isOpen() {
        getReflected().isOpen();
        throw null;
    }

    @Override // p000X.C0LB
    public boolean isSuspend() {
        getReflected().isSuspend();
        throw null;
    }
}
