package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GrG, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35392GrG implements InterfaceC36382HQh {
    public Context A00;
    public FbUserSession A01;
    public C273418w A02;

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKn(G3Q g3q) {
        return null;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DKt(C30246EEu c30246EEu) {
        C24750yX.A0G(c30246EEu, 0);
        C273418w.A0G(this.A02);
        ImmutableList immutableList = (ImmutableList) c30246EEu.A08(new C35407GrX(this.A01, this.A00));
        if (immutableList == null || immutableList.size() != 1) {
            return null;
        }
        return immutableList.get(0);
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL3(Integer num) {
        return null;
    }

    @Override // p000X.InterfaceC36382HQh
    public /* bridge */ /* synthetic */ Object DL5() {
        return null;
    }
}
