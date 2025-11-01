package p000X;

import com.facebook.auth.usersession.FbUserSession;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.7dE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C159187dE implements InterfaceC164477mF {
    public int A00;
    public FbUserSession A01;
    public C865641e A02;
    public C865641e A03;
    public C113465Tw A04;
    public CopyOnWriteArrayList A05;
    public CopyOnWriteArrayList A06;

    @Override // p000X.InterfaceC164477mF
    public void CVU(C113475Ty c113475Ty) {
        ((InterfaceC164477mF) this.A05.get(this.A06.indexOf(c113475Ty))).CVU(c113475Ty);
    }

    @Override // p000X.InterfaceC164477mF
    public void CVW(C113475Ty c113475Ty) {
        ((InterfaceC164477mF) this.A05.get(this.A06.indexOf(c113475Ty))).CVW(c113475Ty);
    }

    @Override // p000X.InterfaceC164477mF
    public void CVX(C113475Ty c113475Ty) {
        ((InterfaceC164477mF) this.A05.get(this.A06.indexOf(c113475Ty))).CVX(c113475Ty);
    }

    @Override // p000X.InterfaceC164477mF
    public void CVa(C113475Ty c113475Ty) {
        int i;
        int i2;
        CopyOnWriteArrayList copyOnWriteArrayList = this.A06;
        int iIndexOf = copyOnWriteArrayList.indexOf(c113475Ty);
        InterfaceC164477mF interfaceC164477mF = (InterfaceC164477mF) this.A05.get(iIndexOf);
        int i3 = this.A00;
        if (iIndexOf != i3) {
            if (iIndexOf >= i3) {
                if (iIndexOf > i3) {
                    i = iIndexOf + 1;
                    i2 = -1;
                }
                interfaceC164477mF.CVa(c113475Ty);
            }
            i2 = iIndexOf - 1;
            if (i2 > -1 && i2 < copyOnWriteArrayList.size()) {
                ((C113475Ty) copyOnWriteArrayList.get(i2)).A07(c113475Ty.A09.A00);
            }
            interfaceC164477mF.CVa(c113475Ty);
        }
        i2 = iIndexOf - 1;
        i = iIndexOf + 1;
        if (i > -1 && i < copyOnWriteArrayList.size()) {
            ((C113475Ty) copyOnWriteArrayList.get(i)).A07(c113475Ty.A09.A00);
        }
        if (i2 > -1) {
            ((C113475Ty) copyOnWriteArrayList.get(i2)).A07(c113475Ty.A09.A00);
        }
        interfaceC164477mF.CVa(c113475Ty);
    }
}
