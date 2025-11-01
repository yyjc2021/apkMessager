package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.google.common.collect.ImmutableList;

/* renamed from: X.1g1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35471g1 implements C4D8 {
    public final Context A00;
    public final C0X0 A01;
    public final FbUserSession A02;
    public final C273418w A03 = C273318u.A00(100586);
    public final C273418w A04;
    public final InterfaceC883249o A05;

    public C35471g1(Context context, C0X0 c0x0, FbUserSession fbUserSession, InterfaceC883249o interfaceC883249o) {
        this.A02 = fbUserSession;
        this.A00 = context;
        this.A01 = c0x0;
        this.A04 = C273318u.A01(context, 82787);
        this.A05 = interfaceC883249o;
    }

    @Override // p000X.C4D8
    public void CFi(FbUserSession fbUserSession, long j, boolean z) {
        C0X0 c0x0 = this.A01;
        if (c0x0.A0a("montage_viewer_fragment") == null) {
            EnumC143056mU enumC143056mU = z ? EnumC143056mU.A0D : EnumC143056mU.A0E;
            C34365GKb c34365GKbA02 = ((C145666r4) C273418w.A0D(this.A04)).A02(fbUserSession, enumC143056mU);
            c34365GKbA02.A0K = ImmutableList.m411of((Object) String.valueOf(j));
            C273418w.A0G(this.A03);
            c34365GKbA02.A09 = GF9.A00(this.A00, c0x0, this.A02, new HN0() { // from class: X.3Rn
                @Override // p000X.HN0
                public final void CPo(ThreadViewParams threadViewParams) {
                    this.A00.A05.Cg8(threadViewParams);
                }
            }, enumC143056mU);
            c34365GKbA02.A02(c0x0);
        }
    }

    @Override // p000X.C4D8
    public void CfY(BRJ brj) {
        this.A05.CfZ(brj, EnumC680738j.INBOX_FOLDER);
    }

    @Override // p000X.C4D8
    public void Cfx(Integer num) {
        C24750yX.A0G(num, 0);
        this.A05.Cfx(num);
    }

    @Override // p000X.C4D8
    public void Cg8(ThreadViewParams threadViewParams) {
        this.A05.Cg8(threadViewParams);
    }

    @Override // p000X.C4D8
    public void CgA(EnumC77733jJ enumC77733jJ) {
        C24750yX.A0G(enumC77733jJ, 0);
        this.A05.Cff(enumC77733jJ);
    }

    @Override // p000X.C4D8
    public void DAV(C70203Jt c70203Jt) {
        this.A05.DAV(c70203Jt);
    }
}
