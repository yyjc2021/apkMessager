package p000X;

import android.content.Context;
import android.view.View;

/* renamed from: X.LDe, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C44936LDe implements InterfaceC50568OZd {
    public Context A00;
    public View A01;
    public LD4 A02;
    public EnumC46564MFr A03;
    public String A04;

    @Override // p000X.InterfaceC50568OZd
    public boolean A8F() {
        return false;
    }

    @Override // p000X.InterfaceC50568OZd
    public void ANz() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        ld4.A06();
    }

    @Override // p000X.InterfaceC50568OZd
    public String AYv() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        LGO lgo = ld4.A08;
        String str = lgo.A08;
        return str == null ? lgo.A09 : str;
    }

    @Override // p000X.InterfaceC50568OZd
    public String Abw() {
        return this.A04;
    }

    @Override // p000X.InterfaceC50568OZd
    public View AgT(Context context) {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        Object obj = ld4.A04(context).first;
        if (obj != null) {
            return (View) obj;
        }
        throw AnonymousClass001.A0O();
    }

    @Override // p000X.InterfaceC50568OZd
    public View ArK() {
        return this.A01;
    }

    @Override // p000X.InterfaceC50568OZd
    public EnumC46564MFr B5v() {
        return this.A03;
    }

    @Override // p000X.InterfaceC50568OZd
    public View BO0(Context context) {
        return AgT(context);
    }

    @Override // p000X.InterfaceC50568OZd
    public void Bts() {
        ANz();
    }

    @Override // p000X.InterfaceC50568OZd
    public void C33() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        Integer num = ld4.A02;
        Integer num2 = C0RG.A01;
        if (num != num2) {
            ld4.A02 = num2;
            if (ld4.Abs() != null) {
                ld4.A04 = true;
                C36687Hba.A03.A06(ld4);
            }
        }
    }

    @Override // p000X.InterfaceC50568OZd
    public void C3x(boolean z) {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        if (ld4.A02 == C0RG.A01) {
            ld4.A02 = C0RG.A0C;
        }
    }

    @Override // p000X.InterfaceC50568OZd
    public void Ce8(C36809Hdd c36809Hdd) {
    }

    @Override // p000X.InterfaceC50568OZd
    public boolean Clf(Context context, int i) {
        return false;
    }

    @Override // p000X.InterfaceC50568OZd
    public void Clp() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        LDE lde = ld4.A00;
        if (lde != null) {
            lde.A01.ATL(1);
        }
    }

    @Override // p000X.InterfaceC50568OZd
    public void DHo(int i) {
    }

    @Override // p000X.InterfaceC50568OZd
    public void destroy() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        ld4.A05();
    }

    @Override // p000X.InterfaceC50568OZd
    public Context getContext() {
        return this.A00;
    }

    @Override // p000X.InterfaceC50568OZd
    public void stop() {
        LD4 ld4 = this.A02;
        if (ld4 == null) {
            C24750yX.A0O("bloksSurfaceController");
            throw C0RU.createAndThrow();
        }
        C4D5 c4d5 = ld4.A01;
        if (c4d5 != null) {
            c4d5.Bdj("BloksSurfaceController_onPause");
        }
    }
}
