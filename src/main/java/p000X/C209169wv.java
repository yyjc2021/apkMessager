package p000X;

import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.9wv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209169wv {
    public final /* synthetic */ FbUserSession A00;
    public final /* synthetic */ C273418w A01;
    public final /* synthetic */ C207239sW A02;
    public final /* synthetic */ C139236fY A03;
    public final /* synthetic */ C4H5 A04;
    public final /* synthetic */ InterfaceC875945w A05;
    public final /* synthetic */ C6BT A06;

    public C209169wv(FbUserSession fbUserSession, C273418w c273418w, C207239sW c207239sW, C139236fY c139236fY, C4H5 c4h5, InterfaceC875945w interfaceC875945w, C6BT c6bt) {
        this.A03 = c139236fY;
        this.A00 = fbUserSession;
        this.A04 = c4h5;
        this.A06 = c6bt;
        this.A02 = c207239sW;
        this.A05 = interfaceC875945w;
        this.A01 = c273418w;
    }

    public void A00() {
        C21074A1k c21074A1k = (C21074A1k) C273418w.A0D(this.A01);
        String str = this.A06.A08;
        Integer numA00 = C21074A1k.A00(c21074A1k, str);
        if (numA00 != null) {
            int iIntValue = numA00.intValue();
            C273418w.A0C(c21074A1k.A00).markerPoint(689574854, iIntValue, "nux_exit");
            C273418w.A0C(c21074A1k.A00).markerEnd(689574854, iIntValue, (short) 4);
            C07260Aa.A02(c21074A1k.A01).remove(str);
        }
    }
}
