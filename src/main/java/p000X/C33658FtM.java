package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import redex.C$StoreFenceHelper;

/* renamed from: X.FtM, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C33658FtM {
    public final InterfaceC36368HPt A00;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    public C33658FtM(Context context, FbUserSession fbUserSession, CKX ckx, HNK hnk, String str) {
        EM1 em1;
        switch (str.hashCode()) {
            case -1756302858:
                if (str.equals("Unused")) {
                    C34725GeI c34725GeI = new C34725GeI();
                    c34725GeI.A03 = C1Y9.A02;
                    c34725GeI.A00 = -1;
                    c34725GeI.A06 = C1YE.A01;
                    c34725GeI.A01 = context;
                    c34725GeI.A05 = hnk;
                    c34725GeI.A02 = fbUserSession;
                    c34725GeI.A04 = ckx;
                    em1 = c34725GeI;
                    break;
                }
                throw C18P.A0h(str);
            case 2404213:
                if (str.equals("More")) {
                    C34724GeH c34724GeH = new C34724GeH();
                    c34724GeH.A03 = C1Y9.A02;
                    c34724GeH.A00 = -1;
                    c34724GeH.A05 = C1YE.A01;
                    c34724GeH.A01 = context;
                    c34724GeH.A04 = hnk;
                    c34724GeH.A02 = fbUserSession;
                    em1 = c34724GeH;
                    break;
                }
                throw C18P.A0h(str);
            case 475415621:
                if (str.equals("MoreMenuRedesign")) {
                    C34726GeJ c34726GeJ = new C34726GeJ();
                    c34726GeJ.A03 = C1Y9.A02;
                    c34726GeJ.A00 = -1;
                    c34726GeJ.A06 = C1YE.A01;
                    c34726GeJ.A01 = context;
                    c34726GeJ.A05 = hnk;
                    c34726GeJ.A02 = fbUserSession;
                    c34726GeJ.A04 = ckx;
                    em1 = c34726GeJ;
                    break;
                }
                throw C18P.A0h(str);
            case 1499275331:
                if (str.equals("Settings")) {
                    C30412ELz c30412ELz = new C30412ELz();
                    c30412ELz.A03 = C1Y9.A02;
                    c30412ELz.A00 = -1;
                    c30412ELz.A06 = C1YE.A01;
                    c30412ELz.A01 = context;
                    c30412ELz.A05 = hnk;
                    c30412ELz.A02 = fbUserSession;
                    c30412ELz.A04 = ckx;
                    em1 = c30412ELz;
                    break;
                }
                throw C18P.A0h(str);
            case 1771566186:
                if (str.equals("AllChatsMenuRedesign")) {
                    C34727GeK c34727GeK = new C34727GeK();
                    c34727GeK.A03 = C1Y9.A02;
                    c34727GeK.A00 = -1;
                    c34727GeK.A06 = C1YE.A01;
                    c34727GeK.A01 = context;
                    c34727GeK.A05 = hnk;
                    c34727GeK.A02 = fbUserSession;
                    c34727GeK.A04 = ckx;
                    em1 = c34727GeK;
                    break;
                }
                throw C18P.A0h(str);
            case 1836691226:
                if (str.equals("AllChats")) {
                    EM1 em12 = new EM1();
                    em12.A03 = C1Y9.A02;
                    em12.A00 = -1;
                    em12.A06 = C1YE.A01;
                    em12.A01 = context;
                    em12.A05 = hnk;
                    em12.A02 = fbUserSession;
                    em12.A04 = ckx;
                    em1 = em12;
                    break;
                }
                throw C18P.A0h(str);
            default:
                throw C18P.A0h(str);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = em1;
    }
}
