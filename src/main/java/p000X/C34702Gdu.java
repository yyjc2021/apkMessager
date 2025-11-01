package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.google.common.collect.ImmutableList;
import java.util.Collection;

/* renamed from: X.Gdu */
/* loaded from: classes7.dex */
public final class C34702Gdu implements C4EX {
    public Context A00;
    public FbUserSession A01;
    public C475727j A02;
    public C4G2 A03;
    public C273418w A04;
    public C273418w A05;
    public C273418w A06;
    public C273418w A07;
    public C33885Fxa A08;
    public GB3 A09;
    public GJ5 A0A;

    public static final ImmutableList A00(InterfaceC36423HSd interfaceC36423HSd, ImmutableList immutableList) {
        ImmutableList immutableListM410of = immutableList.isEmpty() ? ImmutableList.m410of() : EEX.A00(ImmutableList.copyOf((Collection) new C36721iF(ECW.A01(new C22540AnK(interfaceC36423HSd, 3), 46), immutableList)), C36242HKs.A00, 22);
        C24750yX.A0F(immutableListM410of);
        return immutableListM410of;
    }

    @Override // p000X.C4EX
    public void AEA() {
        C475727j c475727j = this.A02;
        if (c475727j != null) {
            c475727j.A00(true);
        }
    }

    @Override // p000X.C4EX
    public void Cwp(C4G2 c4g2) {
        this.A03 = c4g2;
    }

    @Override // p000X.C4EX
    public /* bridge */ /* synthetic */ void DCN(Object obj) {
        throw C0RU.createAndThrow();
    }
}
