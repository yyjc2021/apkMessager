package p000X;

import java.io.Serializable;

/* renamed from: X.110, reason: invalid class name */
/* loaded from: classes.dex */
public class AnonymousClass110 implements C0RP, Serializable {
    public final int arity;
    public final int flags;
    public final boolean isTopLevel;
    public final String name;
    public final Class owner;
    public final Object receiver;
    public final String signature;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass110) {
                AnonymousClass110 anonymousClass110 = (AnonymousClass110) obj;
                if (this.isTopLevel != anonymousClass110.isTopLevel || this.arity != anonymousClass110.arity || this.flags != anonymousClass110.flags || !C24750yX.areEqual(this.receiver, anonymousClass110.receiver) || !C24750yX.areEqual(this.owner, anonymousClass110.owner) || !this.name.equals(anonymousClass110.name) || !this.signature.equals(anonymousClass110.signature)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p000X.C0RP
    public int getArity() {
        return this.arity;
    }

    public int hashCode() {
        int iA03 = AnonymousClass001.A03(this.receiver) * 31;
        Class cls = this.owner;
        return ((((AnonymousClass001.A04(this.signature, AnonymousClass001.A04(this.name, (iA03 + (cls != null ? cls.hashCode() : 0)) * 31)) + (this.isTopLevel ? 1231 : 1237)) * 31) + this.arity) * 31) + this.flags;
    }

    public AnonymousClass110(int i, Object obj, Class cls, String str, String str2, int i2) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = AnonymousClass001.A1P(i2 & 1, 1);
        this.arity = i;
        this.flags = i2 >> 1;
    }

    public String toString() {
        return C0w5.A00(this);
    }
}
