package p000X;

import com.facebook.auth.usersession.FbUserSession;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public final class GnU implements InterfaceC21958AdH {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C32839Fd6 A01;
    public final /* synthetic */ Function1 A02;
    public final /* synthetic */ boolean A03;
    public final /* synthetic */ boolean A04;
    public final /* synthetic */ boolean A05;
    public final /* synthetic */ int[] A06;

    public GnU(FbUserSession fbUserSession, C32839Fd6 c32839Fd6, Function1 function1, int[] iArr, boolean z, boolean z2, boolean z3) {
        this.A01 = c32839Fd6;
        this.A00 = fbUserSession;
        this.A05 = z;
        this.A06 = iArr;
        this.A03 = z2;
        this.A04 = z3;
        this.A02 = function1;
    }

    @Override // p000X.InterfaceC21958AdH
    public void CQK(C2JS c2js, C2JT c2jt) {
        C32839Fd6 c32839Fd6 = this.A01;
        boolean z = this.A05;
        C35063Gju c35063Gju = new C35063Gju(c32839Fd6, this.A02, this.A06, z, this.A03, this.A04);
        AbstractC272018e.A05(99361);
        C30434EMx c30434EMx = new C30434EMx(c32839Fd6.A00, this.A00, c35063Gju, null);
        if (c2js == null || c2jt == null) {
            return;
        }
        c30434EMx.A00(c2js, c2jt);
    }
}
