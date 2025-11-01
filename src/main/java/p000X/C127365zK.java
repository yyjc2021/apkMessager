package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;

/* renamed from: X.5zK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C127365zK extends C3lQ implements OX3 {
    public final int A00;
    public final float A01;
    public final int A02;

    public C127365zK(int i, float f, int i2) {
        this.A00 = i;
        this.A01 = f;
        this.A02 = i2;
    }

    @Override // p000X.C3lQ
    public Uri A01(Context context) {
        return C3lQ.A00(context, this.A00);
    }

    @Override // p000X.C3lQ
    public C3lQ A02(float f, int i) {
        return new C127365zK(this.A00, f, i);
    }

    @Override // p000X.C3lQ
    public boolean A03(FbUserSession fbUserSession, C1288265b c1288265b) {
        c1288265b.A09(fbUserSession, this.A01, this.A00, 1);
        return true;
    }

    @Override // p000X.C3lQ
    public boolean A04(C1288265b c1288265b) {
        c1288265b.A07(this.A00, this.A01);
        return true;
    }

    @Override // p000X.C3lQ
    public boolean A05(C1288265b c1288265b, float f, int i) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
        FbUserSession fbUserSession = C19p.A07;
        c1288265b.A09(C1BN.A06(interfaceC90234Iy), f, this.A00, i);
        return true;
    }

    @Override // p000X.OX3
    public int AjP() {
        return this.A02;
    }

    @Override // p000X.OX3
    public float BOO() {
        return this.A01;
    }
}
