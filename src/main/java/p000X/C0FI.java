package p000X;

import java.lang.ref.WeakReference;

/* renamed from: X.0FI */
/* loaded from: classes.dex */
public final class C0FI extends C0S9 {
    public static WeakReference A00 = new WeakReference(null);

    public static synchronized C061504w A00() {
        C061504w c061504wA00;
        c061504wA00 = (C061504w) A00.get();
        if (c061504wA00 == null) {
            c061504wA00 = AbstractC061404v.A00();
            A00 = new WeakReference(c061504wA00);
        }
        return c061504wA00;
    }

    @Override // p000X.C0V8
    public C0QS A0D() {
        return C0QS.FAMILY;
    }

    @Override // p000X.C0V8
    public boolean A0K() {
        return true;
    }

    public C0FI(C070309c c070309c, AnonymousClass119 anonymousClass119, boolean z) {
        super(c070309c, anonymousClass119, A00(), "FamilyIntentScope", z);
    }
}
