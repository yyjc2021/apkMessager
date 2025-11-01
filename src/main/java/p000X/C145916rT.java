package p000X;

import com.facebook.user.profilepic.PicSquare;
import com.google.common.collect.ImmutableList;

/* renamed from: X.6rT */
/* loaded from: classes4.dex */
public final class C145916rT extends AbstractC63962v4 {
    public final InterfaceC163247k8 A00;

    public C145916rT(C4Lg c4Lg, InterfaceC163247k8 interfaceC163247k8) {
        super(c4Lg);
        this.A00 = interfaceC163247k8;
        InterfaceC76023eN interfaceC76023eNB7i = c4Lg.B7i();
        if (interfaceC76023eNB7i != null && !(interfaceC76023eNB7i instanceof C145876rP)) {
            throw C18P.A0d(interfaceC76023eNB7i, "baseData.getProfilePicUriProvider() must return an ImmediateProfilePicUriProvider or null, not ", AnonymousClass001.A0k());
        }
    }

    @Override // p000X.C4Lg
    public PicSquare B5X() {
        return null;
    }

    @Override // p000X.C4Lg
    public /* bridge */ /* synthetic */ InterfaceC76023eN B7i() {
        return super.A00.B7i();
    }

    @Override // p000X.InterfaceC78183kB
    public ImmutableList BMH(int i, int i2) {
        return this.A00.BMI(this);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof C145916rT)) {
                C145916rT c145916rT = (C145916rT) obj;
                if (!C24750yX.areEqual(super.A00, ((AbstractC63962v4) c145916rT).A00) || !C24750yX.areEqual(this.A00, c145916rT.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return super.A00.hashCode() + C18N.A06(this.A00);
    }
}
