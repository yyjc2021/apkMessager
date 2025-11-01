package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JZ8 {
    public EnumC39879IwO A00;
    public boolean A01;
    public boolean A02;

    public JZ8() {
        EnumC39879IwO enumC39879IwO = EnumC39879IwO.A02;
        this.A02 = false;
        this.A01 = false;
        this.A00 = enumC39879IwO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JZ8) {
                JZ8 jz8 = (JZ8) obj;
                if (this.A02 != jz8.A02 || this.A01 != jz8.A01 || this.A00 != jz8.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, AbstractC56782gY.A01(AbstractC93734aB.A06(this.A02), this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LinkedAppConfig(enableFBPermissionService=");
        sbA0k.append(this.A02);
        sbA0k.append(", elevateLogLevel=");
        sbA0k.append(this.A01);
        sbA0k.append(ECE.A00(233));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
