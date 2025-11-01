package p000X;

import com.facebook.user.model.User;

/* renamed from: X.5rC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C123255rC extends C0JW implements UBS {
    public final C186438pz A00;
    public final C31778EtD A01;
    public final User A02;

    public C123255rC(C186438pz c186438pz, C31778EtD c31778EtD, User user) {
        this.A02 = user;
        this.A00 = c186438pz;
        this.A01 = c31778EtD;
    }

    @Override // p000X.UBS
    public /* bridge */ /* synthetic */ InterfaceC60148UAs B8T() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C123255rC) {
                C123255rC c123255rC = (C123255rC) obj;
                if (!C24750yX.areEqual(this.A02, c123255rC.A02) || !C24750yX.areEqual(this.A00, c123255rC.A00) || !C24750yX.areEqual(this.A01, c123255rC.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A02.hashCode() * 31) + this.A00.hashCode()) * 31) + this.A01.hashCode();
    }
}
