package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.R9v, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54534R9v implements InterfaceC44538KyK {
    public FbUserSession A00;
    public C53691QWz A01;

    @Override // p000X.InterfaceC44538KyK
    public boolean AQd() {
        C53691QWz c53691QWz = this.A01;
        if (c53691QWz.A03) {
            return c53691QWz.A02;
        }
        boolean zA1V = C18N.A1V(C1DO.A09, c53691QWz.A04, 72341560108915887L);
        c53691QWz.A02 = zA1V;
        c53691QWz.A03 = true;
        return zA1V;
    }

    @Override // p000X.InterfaceC44538KyK
    public /* synthetic */ boolean DJu() {
        return false;
    }

    @Override // p000X.InterfaceC44538KyK
    public /* synthetic */ boolean DK6() {
        return false;
    }
}
