package p000X;

import com.facebook.messaging.montage.model.art.EffectItem;

/* renamed from: X.92Q, reason: invalid class name */
/* loaded from: classes5.dex */
public class C92Q {
    public final int A00;
    public static final C92Q A04 = new C44897LAv(C8I3.EFFECT, -1);
    public static final C92Q A05 = new C44897LAv(C8I3.TOUCH_UP, -3);
    public static final C92Q A03 = new C44897LAv(C8I3.FILTERS, -2);
    public static final C0K4 A07 = AnonymousClass016.A00(C0RG.A0C, C92R.A00);
    public static final C92Q A06 = new C92Q(2);
    public static final C92Q A01 = new C92Q(4);
    public static final C92Q A02 = new C92Q(5);

    public C92Q(int i) {
        this.A00 = i;
    }

    public long A00() {
        if (this instanceof C9Cp) {
            return ((C9Cp) this).A00.A01();
        }
        if (this instanceof C193779Co) {
            return ((AD4) ((C193779Co) this).A00).A02;
        }
        if (this instanceof C193769Cn) {
            return ((C193769Cn) this).A00;
        }
        return -1L;
    }

    public EffectItem A01() {
        if (this instanceof C9Cp) {
            return ((C9Cp) this).A00;
        }
        return null;
    }

    public boolean equals(Object obj) {
        C92Q c92q = obj instanceof C92Q ? (C92Q) obj : null;
        return c92q != null && c92q.A00 == this.A00;
    }

    public int hashCode() {
        return this.A00;
    }
}
