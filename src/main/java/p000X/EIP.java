package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EIP implements InterfaceC88814Cc {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ EnumC30319EIa A01;
    public final /* synthetic */ EH2 A02;
    public final /* synthetic */ String A03;

    public EIP(FbUserSession fbUserSession, EnumC30319EIa enumC30319EIa, EH2 eh2, String str) {
        this.A02 = eh2;
        this.A03 = str;
        this.A01 = enumC30319EIa;
        this.A00 = fbUserSession;
    }

    @Override // p000X.InterfaceC88814Cc
    public /* bridge */ /* synthetic */ void CBv(Object obj) {
        ImmutableList immutableList = (ImmutableList) obj;
        C24750yX.A0G(immutableList, 0);
        EH2 eh2 = this.A02;
        String str = this.A03;
        EH2.A03(this.A00, this.A01, eh2, immutableList, str, true);
    }
}
