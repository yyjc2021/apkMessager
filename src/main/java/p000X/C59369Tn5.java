package p000X;

import android.content.Context;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tn5 */
/* loaded from: classes11.dex */
public final class C59369Tn5 implements U70 {
    public static volatile C59554TsF A04;
    public U72 A00;
    public C57206Sio A01;
    public InterfaceC60115U8q A02;
    public InterfaceC60115U8q A03;

    public static C59369Tn5 A00() {
        C59554TsF c59554TsF = A04;
        if (c59554TsF != null) {
            return (C59369Tn5) c59554TsF.A09.get();
        }
        throw AnonymousClass001.A0P("Not initialized!");
    }

    public static void A01(Context context) {
        if (A04 == null) {
            synchronized (C59369Tn5.class) {
                if (A04 == null) {
                    if (context == null) {
                        throw new NullPointerException();
                    }
                    C59554TsF c59554TsF = new C59554TsF();
                    RYY ryy = T87.A00;
                    C59814Ty6 c59814Ty6 = new C59814Ty6();
                    Object obj = C59814Ty6.A02;
                    c59814Ty6.A00 = obj;
                    c59814Ty6.A01 = ryy;
                    c59554TsF.A03 = c59814Ty6;
                    C59813Ty5 c59813Ty5 = new C59813Ty5();
                    c59813Ty5.A00 = context;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A08 = c59813Ty5;
                    C59811Ty3 c59811Ty3 = T8C.A00;
                    C59812Ty4 c59812Ty4 = T8D.A00;
                    C59800Txs c59800Txs = new C59800Txs();
                    c59800Txs.A00 = c59813Ty5;
                    c59800Txs.A02 = c59811Ty3;
                    c59800Txs.A01 = c59812Ty4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A01 = c59800Txs;
                    C59799Txr c59799Txr = new C59799Txr();
                    c59799Txr.A00 = c59813Ty5;
                    c59799Txr.A01 = c59800Txs;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C59814Ty6 c59814Ty62 = new C59814Ty6();
                    c59814Ty62.A00 = obj;
                    c59814Ty62.A01 = c59799Txr;
                    c59554TsF.A04 = c59814Ty62;
                    InterfaceC12750aj interfaceC12750aj = c59554TsF.A08;
                    C59808Ty0 c59808Ty0 = T89.A00;
                    C59809Ty1 c59809Ty1 = T8A.A00;
                    C59801Txt c59801Txt = new C59801Txt();
                    c59801Txt.A00 = interfaceC12750aj;
                    c59801Txt.A01 = c59808Ty0;
                    c59801Txt.A02 = c59809Ty1;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A07 = c59801Txt;
                    C59798Txq c59798Txq = new C59798Txq();
                    c59798Txq.A00 = interfaceC12750aj;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A05 = c59798Txq;
                    C59810Ty2 c59810Ty2 = T8B.A00;
                    C59806Txy c59806Txy = new C59806Txy();
                    c59806Txy.A04 = c59811Ty3;
                    c59806Txy.A00 = c59812Ty4;
                    c59806Txy.A01 = c59810Ty2;
                    c59806Txy.A03 = c59801Txt;
                    c59806Txy.A02 = c59798Txq;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C59814Ty6 c59814Ty63 = new C59814Ty6();
                    c59814Ty63.A00 = obj;
                    c59814Ty63.A01 = c59806Txy;
                    c59554TsF.A06 = c59814Ty63;
                    C59797Txp c59797Txp = new C59797Txp();
                    c59797Txp.A00 = c59811Ty3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A00 = c59797Txp;
                    InterfaceC12750aj interfaceC12750aj2 = c59554TsF.A08;
                    C59802Txu c59802Txu = new C59802Txu();
                    c59802Txu.A02 = interfaceC12750aj2;
                    c59802Txu.A03 = c59814Ty63;
                    c59802Txu.A01 = c59797Txp;
                    c59802Txu.A00 = c59812Ty4;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A0C = c59802Txu;
                    InterfaceC12750aj interfaceC12750aj3 = c59554TsF.A03;
                    InterfaceC12750aj interfaceC12750aj4 = c59554TsF.A04;
                    C59805Txx c59805Txx = new C59805Txx();
                    c59805Txx.A02 = interfaceC12750aj3;
                    c59805Txx.A00 = interfaceC12750aj4;
                    c59805Txx.A04 = c59802Txu;
                    c59805Txx.A01 = c59814Ty63;
                    c59805Txx.A03 = c59814Ty63;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A02 = c59805Txx;
                    C59807Txz c59807Txz = new C59807Txz();
                    c59807Txz.A03 = interfaceC12750aj2;
                    c59807Txz.A00 = interfaceC12750aj4;
                    c59807Txz.A04 = c59814Ty63;
                    c59807Txz.A08 = c59802Txu;
                    c59807Txz.A05 = interfaceC12750aj3;
                    c59807Txz.A06 = c59814Ty63;
                    c59807Txz.A02 = c59811Ty3;
                    c59807Txz.A07 = c59812Ty4;
                    c59807Txz.A01 = c59814Ty63;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A0A = c59807Txz;
                    C59803Txv c59803Txv = new C59803Txv();
                    c59803Txv.A00 = interfaceC12750aj3;
                    c59803Txv.A03 = c59814Ty63;
                    c59803Txv.A02 = c59802Txu;
                    c59803Txv.A01 = c59814Ty63;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59554TsF.A0B = c59803Txv;
                    C59804Txw c59804Txw = new C59804Txw();
                    c59804Txw.A00 = c59811Ty3;
                    c59804Txw.A04 = c59812Ty4;
                    c59804Txw.A02 = c59805Txx;
                    c59804Txw.A03 = c59807Txz;
                    c59804Txw.A01 = c59803Txv;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    C59814Ty6 c59814Ty64 = new C59814Ty6();
                    c59814Ty64.A00 = obj;
                    c59814Ty64.A01 = c59804Txw;
                    c59554TsF.A09 = c59814Ty64;
                    A04 = c59554TsF;
                }
            }
        }
    }

    public C59366Tn2 A02(InterfaceC60082U6z interfaceC60082U6z) {
        Set setUnmodifiableSet = Collections.unmodifiableSet(C59368Tn4.A03);
        SU6 su6 = SU6.DEFAULT;
        String str = ((C59368Tn4) interfaceC60082U6z).A00;
        SRC srcA00 = AbstractC57718Sts.A00(su6, "cct", str == null ? null : String.format("%s%s%s%s", "1$", str, "\\", "").getBytes(Charset.forName("UTF-8")));
        C59366Tn2 c59366Tn2 = new C59366Tn2();
        c59366Tn2.A02 = setUnmodifiableSet;
        c59366Tn2.A00 = srcA00;
        c59366Tn2.A01 = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c59366Tn2;
    }
}
