package p000X;

/* renamed from: X.CYi, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26201CYi {
    public final Object A00() {
        if (this instanceof C0W) {
            return null;
        }
        if (this instanceof C0V) {
            return ((C0V) this).A00;
        }
        throw C18N.A16();
    }

    public final Object A01() throws Throwable {
        if (this instanceof C0W) {
            throw ((C0W) this).A00;
        }
        if (this instanceof C0V) {
            return ((C0V) this).A00;
        }
        throw C18N.A16();
    }

    public final Throwable A02() {
        if (this instanceof C0W) {
            return ((C0W) this).A00;
        }
        if (this instanceof C0V) {
            return null;
        }
        throw C18N.A16();
    }
}
