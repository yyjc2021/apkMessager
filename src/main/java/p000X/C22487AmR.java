package p000X;

import com.google.common.collect.ImmutableList;

/* renamed from: X.AmR, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22487AmR implements InterfaceC163557ke {
    public final EAE A00;
    public final ImmutableList A01;
    public final ImmutableList A02;
    public final String A03;

    public C22487AmR(EAE eae, ImmutableList immutableList, ImmutableList immutableList2, String str) {
        this.A01 = immutableList2;
        this.A00 = eae;
        this.A02 = immutableList == null ? C18N.A0c() : immutableList;
        this.A03 = str == null ? "" : str;
    }

    @Override // p000X.InterfaceC163557ke
    public boolean Bak(InterfaceC163557ke interfaceC163557ke) {
        if (!(interfaceC163557ke instanceof C22487AmR)) {
            return false;
        }
        C22487AmR c22487AmR = (C22487AmR) interfaceC163557ke;
        return C24750yX.areEqual(this.A02, c22487AmR.A02) && C24750yX.areEqual(this.A01, c22487AmR.A01) && C24750yX.areEqual(this.A03, c22487AmR.A03);
    }

    @Override // p000X.InterfaceC163557ke
    public long getId() {
        return C22487AmR.class.hashCode() + 31;
    }
}
