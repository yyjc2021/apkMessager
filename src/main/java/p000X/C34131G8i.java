package p000X;

/* renamed from: X.G8i */
/* loaded from: classes7.dex */
public final class C34131G8i {
    public final /* synthetic */ LG8 A00;

    public C34131G8i(LG8 lg8) {
        this.A00 = lg8;
    }

    public void A00(Object obj, String str) {
        C24750yX.A0G(obj, 0);
        LG8 lg8 = this.A00;
        if (!lg8.hasActiveObservers()) {
            throw AnonymousClass001.A0L("Data is inactive. Did you forget to unsubscribe?");
        }
        C33901cz c33901cz = (C33901cz) lg8.getValue();
        L9D l9d = new L9D(c33901cz, lg8, obj, str, 8);
        C273418w.A0G(lg8.A02);
        if (C18N.A1X(C1CO.A0B(lg8.A00, 0), 36319132513352656L)) {
            if (C24750yX.areEqual(str == null ? c33901cz.A01(obj.getClass()) : c33901cz.A02(str, null), obj)) {
                return;
            }
        }
        l9d.invoke();
    }
}
