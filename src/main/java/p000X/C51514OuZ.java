package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.OuZ */
/* loaded from: classes10.dex */
public final class C51514OuZ extends C51525Ouk {
    public final Class A00;

    public C51514OuZ(Class cls) {
        super(false);
        if (!Serializable.class.isAssignableFrom(cls)) {
            throw AnonymousClass001.A0M(" does not implement Serializable.", AbstractC44811L6q.A0o(cls));
        }
        ((C51525Ouk) this).A00 = cls;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!cls.isEnum()) {
            throw AnonymousClass001.A0M(" is not an Enum type.", AbstractC44811L6q.A0o(cls));
        }
        this.A00 = cls;
    }
}
