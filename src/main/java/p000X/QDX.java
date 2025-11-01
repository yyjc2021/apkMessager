package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public abstract class QDX {
    public static final InterfaceC55774RpA A00;
    public static final InterfaceC55774RpA A01;
    public static final InterfaceC55775RpB A02;
    public static final InterfaceC55775RpB A03;

    static {
        InterfaceC55775RpB c55107RaO;
        InterfaceC55775RpB c55107RaO2;
        InterfaceC55774RpA c55105RaM;
        InterfaceC55774RpA c55105RaM2;
        C51134Oki c51134Oki = new C51134Oki(29);
        boolean z = QCV.A00;
        if (z) {
            c55107RaO = new C55107RaO(c51134Oki);
        } else {
            C55106RaN c55106RaN = new C55106RaN();
            c55106RaN.A01 = c51134Oki;
            c55106RaN.A00 = AbstractC50863Ofy.A15();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55107RaO = c55106RaN;
        }
        A02 = c55107RaO;
        C51134Oki c51134Oki2 = new C51134Oki(30);
        if (z) {
            c55107RaO2 = new C55107RaO(c51134Oki2);
        } else {
            C55106RaN c55106RaN2 = new C55106RaN();
            c55106RaN2.A01 = c51134Oki2;
            c55106RaN2.A00 = AbstractC50863Ofy.A15();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55107RaO2 = c55106RaN2;
        }
        A03 = c55107RaO2;
        C55047RYk c55047RYk = new C55047RYk(3);
        if (z) {
            c55105RaM = new C55105RaM(c55047RYk);
        } else {
            C55104RaL c55104RaL = new C55104RaL();
            c55104RaL.A01 = c55047RYk;
            c55104RaL.A00 = AbstractC50863Ofy.A15();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55105RaM = c55104RaL;
        }
        A00 = c55105RaM;
        C55047RYk c55047RYk2 = new C55047RYk(4);
        if (z) {
            c55105RaM2 = new C55105RaM(c55047RYk2);
        } else {
            C55104RaL c55104RaL2 = new C55104RaL();
            c55104RaL2.A01 = c55047RYk2;
            c55104RaL2.A00 = AbstractC50863Ofy.A15();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c55105RaM2 = c55104RaL2;
        }
        A01 = c55105RaM2;
    }
}
