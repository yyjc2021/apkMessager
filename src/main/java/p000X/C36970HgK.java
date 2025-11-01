package p000X;

import android.animation.Animator;
import android.content.Context;

/* renamed from: X.HgK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C36970HgK implements InterfaceC89214Ea {
    public final /* synthetic */ C36979HgT A00;
    public final /* synthetic */ C118825ig A01;
    public final /* synthetic */ HTZ A02;
    public final /* synthetic */ String A03;

    public C36970HgK(C36979HgT c36979HgT, C118825ig c118825ig, HTZ htz, String str) {
        this.A00 = c36979HgT;
        this.A02 = htz;
        this.A03 = str;
        this.A01 = c118825ig;
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ Object ABW(Context context, Object obj, Object obj2, Object obj3) {
        C36979HgT c36979HgT = this.A00;
        IF7 if7 = c36979HgT.A01;
        String str = if7.A03;
        boolean z = if7.A04;
        int i = if7.A01;
        float f = if7.A00;
        C24750yX.A0G(str, 0);
        HTZ htz = this.A02;
        InterfaceC44543KyP interfaceC44543KyPA0A = htz.A0A();
        Hh5 hh5 = interfaceC44543KyPA0A != null ? new Hh5(0, htz, interfaceC44543KyPA0A, this.A01) : null;
        String str2 = this.A03;
        if (!C24750yX.areEqual(str2, if7.A03)) {
            z = htz.getBoolean(35, true);
            i = htz.getInt(38, 1);
            f = 0.0f;
        }
        if7.A03 = str2;
        if7.A04 = z;
        if7.A01 = i;
        if7.A02 = hh5;
        if7.A00 = f;
        if (c36979HgT.A00 == null) {
            return null;
        }
        C36979HgT.A00(c36979HgT);
        return null;
    }

    @Override // p000X.C4H0
    public /* synthetic */ Object ABe(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3) {
        return AbstractC50392Jv.A00(interfaceC89194Dx, this, obj, obj2, obj3);
    }

    @Override // p000X.C4H0
    public /* synthetic */ String Ajd() {
        return C2GW.A01(this);
    }

    @Override // p000X.C4H0
    public /* synthetic */ InterfaceC90814Lr Aux() {
        return C2GW.A00(this);
    }

    @Override // p000X.C4H0
    public /* bridge */ /* synthetic */ boolean D95(Object obj, Object obj2, Object obj3, Object obj4) {
        return true;
    }

    @Override // p000X.C4H0
    public /* synthetic */ void DGK(InterfaceC89194Dx interfaceC89194Dx, Object obj, Object obj2, Object obj3, Object obj4) {
        AbstractC50392Jv.A01(interfaceC89194Dx, this, obj, obj2, obj3, obj4);
    }

    @Override // p000X.InterfaceC89214Ea
    public /* bridge */ /* synthetic */ void DGL(Object obj, Object obj2, Object obj3, Object obj4) {
        float fB7m;
        C36979HgT c36979HgT = this.A00;
        InterfaceC76573fZ interfaceC76573fZ = c36979HgT.A00;
        if (interfaceC76573fZ != null) {
            IF7 if7 = c36979HgT.A01;
            if (interfaceC76573fZ.BXc()) {
                if7.A04 = false;
                fB7m = 1.0f;
            } else {
                if7.A04 = interfaceC76573fZ.isPlaying();
                if (if7.A01 != 0) {
                    if7.A01 = interfaceC76573fZ.B9t();
                }
                fB7m = interfaceC76573fZ.B7m();
            }
            if7.A00 = fB7m;
            Animator.AnimatorListener animatorListener = if7.A02;
            if (animatorListener != null) {
                interfaceC76573fZ.Coq(animatorListener);
            }
            interfaceC76573fZ.pause();
        }
    }
}
