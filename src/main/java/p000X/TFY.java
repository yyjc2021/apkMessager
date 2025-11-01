package p000X;

import android.content.Context;
import java.util.ArrayList;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public abstract class TFY {
    public final Map A00 = AnonymousClass001.A0w();

    /* JADX WARN: Multi-variable type inference failed */
    public Object A00(Object obj) {
        TDg tDg;
        if (this instanceof SSS) {
            AbstractC57055Sd1 abstractC57055Sd1 = (AbstractC57055Sd1) obj;
            TS2 ts2A00 = TS2.A00();
            Context context = (Context) TS2.A00().A01(Context.class);
            C59384TnO c59384TnO = new C59384TnO();
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            c59384TnO.A00 = arrayListA0t;
            SS8 ss8 = (SS8) abstractC57055Sd1;
            if (ss8.A02) {
                C59385TnP c59385TnP = new C59385TnP();
                c59385TnP.A00 = abstractC57055Sd1;
                C59368Tn4 c59368Tn4 = C59368Tn4.A01;
                C59369Tn5.A01(context);
                C59366Tn2 c59366Tn2A02 = C59369Tn5.A00().A02(c59368Tn4);
                if (C59368Tn4.A03.contains(new TGQ("json"))) {
                    C59540Trw c59540Trw = new C59540Trw();
                    c59540Trw.A00 = c59366Tn2A02;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59385TnP.A01 = new C33041bD(c59540Trw);
                }
                C59541Trx c59541Trx = new C59541Trx();
                c59541Trx.A00 = c59366Tn2A02;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59385TnP.A02 = new C33041bD(c59541Trx);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t.add(c59385TnP);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str = ss8.A01;
            Context context2 = (Context) ts2A00.A01(Context.class);
            C58415TEf c58415TEf = (C58415TEf) ts2A00.A01(C58415TEf.class);
            TSo tSo = new TSo();
            tSo.A08 = AnonymousClass001.A0w();
            tSo.A09 = AnonymousClass001.A0w();
            tSo.A05 = context2.getPackageName();
            tSo.A06 = NBF.A00(context2);
            tSo.A04 = c58415TEf;
            tSo.A01 = c59384TnO;
            tSo.A07 = str;
            TM7 tm7A00 = TM7.A00();
            CallableC59786Txd callableC59786Txd = new CallableC59786Txd();
            callableC59786Txd.A00 = str;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tSo.A02 = tm7A00.A01(callableC59786Txd);
            TM7 tm7A002 = TM7.A00();
            c58415TEf.getClass();
            CallableC59785Txc callableC59785Txc = new CallableC59785Txc();
            callableC59785Txc.A00 = c58415TEf;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tSo.A03 = tm7A002.A01(callableC59785Txc);
            C50205OGn c50205OGn = TSo.A0B;
            tSo.A00 = c50205OGn.containsKey(str) ? C48737NPs.A01(context2, (String) c50205OGn.get(str), false) : -1;
            tDg = tSo;
        } else if (this instanceof SSR) {
            AbstractC56954SbO abstractC56954SbO = (AbstractC56954SbO) obj;
            TS2 ts2A002 = TS2.A00();
            Context context3 = (Context) TS2.A00().A01(Context.class);
            C59381TnL c59381TnL = new C59381TnL();
            ArrayList arrayListA0t2 = AnonymousClass001.A0t();
            c59381TnL.A00 = arrayListA0t2;
            C56695SRy c56695SRy = (C56695SRy) abstractC56954SbO;
            if (c56695SRy.A02) {
                C59382TnM c59382TnM = new C59382TnM();
                c59382TnM.A00 = abstractC56954SbO;
                C59368Tn4 c59368Tn42 = C59368Tn4.A01;
                C59369Tn5.A01(context3);
                C59366Tn2 c59366Tn2A022 = C59369Tn5.A00().A02(c59368Tn42);
                if (C59368Tn4.A03.contains(new TGQ("json"))) {
                    C59538Tru c59538Tru = new C59538Tru();
                    c59538Tru.A00 = c59366Tn2A022;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59382TnM.A01 = new C33041bD(c59538Tru);
                }
                C59539Trv c59539Trv = new C59539Trv();
                c59539Trv.A00 = c59366Tn2A022;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59382TnM.A02 = new C33041bD(c59539Trv);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t2.add(c59382TnM);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str2 = c56695SRy.A01;
            Context context4 = (Context) ts2A002.A01(Context.class);
            C58415TEf c58415TEf2 = (C58415TEf) ts2A002.A01(C58415TEf.class);
            TDp tDp = new TDp();
            tDp.A08 = AnonymousClass001.A0w();
            tDp.A09 = AnonymousClass001.A0w();
            tDp.A05 = context4.getPackageName();
            tDp.A06 = NBF.A00(context4);
            tDp.A04 = c58415TEf2;
            tDp.A01 = c59381TnL;
            TKB.A00();
            tDp.A07 = str2;
            TM7 tm7A003 = TM7.A00();
            CallableC59784Txb callableC59784Txb = new CallableC59784Txb();
            callableC59784Txb.A00 = tDp;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tDp.A02 = tm7A003.A01(callableC59784Txb);
            TM7 tm7A004 = TM7.A00();
            c58415TEf2.getClass();
            CallableC59783Txa callableC59783Txa = new CallableC59783Txa();
            callableC59783Txa.A00 = c58415TEf2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tDp.A03 = tm7A004.A01(callableC59783Txa);
            C59778TxV c59778TxV = TDp.A0B;
            tDp.A00 = c59778TxV.containsKey(str2) ? C48737NPs.A01(context4, (String) c59778TxV.get(str2), false) : -1;
            tDg = tDp;
        } else {
            AbstractC56862SZg abstractC56862SZg = (AbstractC56862SZg) obj;
            C50206OGo c50206OGo = TDg.A07;
            TS2 ts2A003 = TS2.A00();
            Context context5 = (Context) TS2.A00().A01(Context.class);
            C59378TnI c59378TnI = new C59378TnI();
            ArrayList arrayListA0t3 = AnonymousClass001.A0t();
            c59378TnI.A00 = arrayListA0t3;
            C56691SRu c56691SRu = (C56691SRu) abstractC56862SZg;
            if (c56691SRu.A02) {
                C59379TnJ c59379TnJ = new C59379TnJ();
                c59379TnJ.A00 = abstractC56862SZg;
                C59368Tn4 c59368Tn43 = C59368Tn4.A01;
                C59369Tn5.A01(context5);
                C59366Tn2 c59366Tn2A023 = C59369Tn5.A00().A02(c59368Tn43);
                if (C59368Tn4.A03.contains(new TGQ("json"))) {
                    C59536Trs c59536Trs = new C59536Trs();
                    c59536Trs.A00 = c59366Tn2A023;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c59379TnJ.A01 = new C33041bD(c59536Trs);
                }
                C59537Trt c59537Trt = new C59537Trt();
                c59537Trt.A00 = c59366Tn2A023;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c59379TnJ.A02 = new C33041bD(c59537Trt);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                arrayListA0t3.add(c59379TnJ);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            String str3 = c56691SRu.A01;
            Context context6 = (Context) ts2A003.A01(Context.class);
            C58415TEf c58415TEf3 = (C58415TEf) ts2A003.A01(C58415TEf.class);
            TDg tDg2 = new TDg();
            tDg2.A05 = AnonymousClass001.A0w();
            tDg2.A06 = AnonymousClass001.A0w();
            context6.getPackageName();
            NBF.A00(context6);
            tDg2.A03 = c58415TEf3;
            tDg2.A00 = c59378TnI;
            synchronized (T8E.class) {
                if (T8E.A00 == null) {
                    T8E.A00 = new T8E();
                }
            }
            tDg2.A04 = str3;
            TM7 tm7A005 = TM7.A00();
            CallableC59781TxY callableC59781TxY = new CallableC59781TxY();
            callableC59781TxY.A00 = tDg2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tDg2.A01 = tm7A005.A01(callableC59781TxY);
            TM7 tm7A006 = TM7.A00();
            c58415TEf3.getClass();
            CallableC59782TxZ callableC59782TxZ = new CallableC59782TxZ();
            callableC59782TxZ.A00 = c58415TEf3;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            tDg2.A02 = tm7A006.A01(callableC59782TxZ);
            C50206OGo c50206OGo2 = TDg.A07;
            tDg = tDg2;
            if (c50206OGo2.containsKey(str3)) {
                C48737NPs.A01(context6, (String) c50206OGo2.get(str3), false);
                tDg = tDg2;
            }
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return tDg;
    }

    public Object A01(Object obj) {
        Object objA00;
        Map map = this.A00;
        synchronized (map) {
            if (map.containsKey(obj)) {
                objA00 = map.get(obj);
            } else {
                objA00 = A00(obj);
                map.put(obj, objA00);
            }
        }
        return objA00;
    }
}
