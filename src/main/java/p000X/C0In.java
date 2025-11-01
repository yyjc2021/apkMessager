package p000X;

/* renamed from: X.0In, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0In {
    public final /* synthetic */ C0Im A00;

    public C0In(C0Im c0Im) {
        this.A00 = c0Im;
    }

    public void A00(Object obj) {
        C09090Il c09090Il = AbstractC09080Ik.A00;
        synchronized (c09090Il) {
            if (c09090Il.A02) {
                C09090Il.A02(obj);
                C09090Il.A01(c09090Il.A04, System.identityHashCode(obj));
            }
        }
    }

    public void A01(Object obj) {
        C09090Il c09090Il = AbstractC09080Ik.A00;
        synchronized (c09090Il) {
            if (c09090Il.A02) {
                C09090Il.A02(obj);
                c09090Il.A01 += C09090Il.A00(c09090Il.A04, System.identityHashCode(obj));
            }
        }
    }
}
