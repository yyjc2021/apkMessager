package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.R9u, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54533R9u implements InterfaceC44538KyK {
    public FbUserSession A00;
    public QXR A01;

    @Override // p000X.InterfaceC44538KyK
    public boolean AQd() {
        QXR qxr = this.A01;
        if (qxr.A01) {
            return qxr.A00;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72339313892525072L);
        qxr.A00 = zA1V;
        qxr.A01 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44538KyK
    public boolean DJu() {
        return C18N.A1X(C1CO.A03(), 72341263743523518L);
    }

    @Override // p000X.InterfaceC44538KyK
    public boolean DK6() {
        QXR qxr = this.A01;
        if (qxr.A0B) {
            return qxr.A0A;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, qxr.A0C, 72343574435538981L);
        qxr.A0A = zA1V;
        qxr.A0B = true;
        return zA1V;
    }
}
