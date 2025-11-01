package p000X;

/* renamed from: X.1vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43241vC {
    public static final C43251vD A01 = new C43251vD();
    public final Object A00;

    public /* synthetic */ C43241vC(Object obj) {
        this.A00 = obj;
    }

    public static final Object A00(Object obj) {
        if (obj instanceof C43251vD) {
            return null;
        }
        return obj;
    }

    public static final Throwable A01(Object obj) {
        C103774tF c103774tF;
        if (!(obj instanceof C103774tF) || (c103774tF = (C103774tF) obj) == null) {
            return null;
        }
        return c103774tF.A00;
    }

    public static final /* synthetic */ C43241vC A02(Object obj) {
        return new C43241vC(obj);
    }

    public final /* synthetic */ Object A03() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C43241vC) && C24750yX.areEqual(this.A00, ((C43241vC) obj).A00);
    }

    public int hashCode() {
        Object obj = this.A00;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public String toString() {
        Object obj;
        Object obj2 = this.A00;
        if (obj2 instanceof C103774tF) {
            obj = obj2;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("Value(");
            sbA0k.append(obj2);
            sbA0k.append(')');
            obj = sbA0k;
        }
        return obj.toString();
    }
}
