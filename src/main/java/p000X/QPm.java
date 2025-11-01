package p000X;

import android.util.SparseArray;
import com.facebook.videolite.transcoder.base.composition.MediaEffect;
import java.util.ArrayList;
import java.util.Iterator;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class QPm {
    public final QYK A00;
    public final C53912QiU A01;
    public final ArrayList A02;
    public final ArrayList A03;

    public QPm(InterfaceC55631Rlt interfaceC55631Rlt, QYK qyk, R68 r68, QFP qfp, boolean z) {
        C18P.A1I(interfaceC55631Rlt, r68);
        C24750yX.A0G(qfp, 7);
        this.A00 = qyk;
        C53912QiU c53912QiU = new C53912QiU();
        c53912QiU.A09 = z;
        c53912QiU.A04 = qfp;
        C8F9 c8f9A0U = AbstractC50863Ofy.A0U();
        c53912QiU.A06 = c8f9A0U;
        C53555QNv c53555QNv = new C53555QNv();
        c53912QiU.A05 = c53555QNv;
        c53912QiU.A07 = AnonymousClass001.A0w();
        c53912QiU.A08 = AnonymousClass001.A0w();
        c53912QiU.A00 = 0.5625f;
        C54356R2d c54356R2d = new C54356R2d();
        c54356R2d.A00 = qfp;
        c54356R2d.A01 = AnonymousClass001.A0w();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c53912QiU.A03 = c54356R2d;
        R70 r70 = new R70("layer_main_media", true);
        r70.A00 = 0.5625f;
        SparseArray sparseArray = c53555QNv.A00;
        sparseArray.put(1, r70);
        R70 r702 = new R70("layer_overlays", true);
        r702.A00 = 0.5625f;
        sparseArray.put(2, r702);
        c53555QNv.A00();
        c8f9A0U.A01(c54356R2d);
        c53912QiU.A01 = interfaceC55631Rlt.Aos(c53555QNv.A01);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A01 = c53912QiU;
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        this.A02 = arrayListA0t;
        this.A03 = AnonymousClass001.A0t();
        arrayListA0t.add(new C54438R5w());
        arrayListA0t.add(new C54431R5n());
        arrayListA0t.add(new C54432R5o());
        arrayListA0t.add(new C54434R5s());
        arrayListA0t.add(new C54440R5y());
        arrayListA0t.add(new C54427R5j());
        arrayListA0t.add(new C54428R5k());
        arrayListA0t.add(new C54433R5r());
        arrayListA0t.add(new R5q());
        C54436R5u c54436R5u = new C54436R5u();
        c54436R5u.A00 = r68;
        c54436R5u.A01 = new R67(c54436R5u);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        arrayListA0t.add(c54436R5u);
        arrayListA0t.add(new C54437R5v());
        arrayListA0t.add(new C54429R5l());
        arrayListA0t.add(new C54439R5x());
        arrayListA0t.add(new R5p());
        arrayListA0t.add(new C54435R5t());
        arrayListA0t.add(new C54430R5m());
    }

    public final InterfaceC55982Rti A00(InterfaceC55993Rtu interfaceC55993Rtu, Integer num, int i, int i2) {
        boolean z;
        boolean z2;
        String str;
        C24750yX.A0G(num, 6);
        C53912QiU c53912QiU = this.A01;
        float f = i / i2;
        if (c53912QiU.A00 == f) {
            z = false;
        } else {
            c53912QiU.A00 = f;
            z = true;
            SparseArray sparseArray = c53912QiU.A05.A00;
            R70 r70 = (R70) sparseArray.get(1);
            if (r70 != null) {
                r70.A00 = f;
            }
            R70 r702 = (R70) sparseArray.get(2);
            if (r702 != null) {
                r702.A00 = f;
            }
        }
        Iterator itA0z = C18N.A0z(this.A02);
        while (itA0z.hasNext()) {
            if (((InterfaceC55909RsB) C18N.A0o(itA0z)).DHz(c53912QiU)) {
                z = true;
            }
        }
        R70 r70A01 = C53912QiU.A01(c53912QiU, 1);
        R70 r70A012 = C53912QiU.A01(c53912QiU, 2);
        r70A01.A01 = true;
        r70A012.A01 = false;
        Iterator itA11 = AnonymousClass001.A11(c53912QiU.A07);
        loop1: while (true) {
            z2 = false;
            while (itA11.hasNext()) {
                R71 r71 = ((C52869Pup) C18N.A0o(itA11)).A03;
                if (r71 != null) {
                    boolean z3 = r71.A03;
                    QFQ qfq = r71.A01;
                    if (qfq != null && (str = qfq.A00) != null) {
                        boolean zA1S = AnonymousClass001.A1S(((C54448R6h) interfaceC55993Rtu).A06.A00.get(str));
                        r71.A03 = zA1S;
                        if (z2 || z3 != zA1S) {
                            z2 = true;
                        }
                    }
                }
            }
        }
        if (z2 || z) {
            c53912QiU.A05.A00();
        }
        return c53912QiU.A01;
    }

    public final void A01(MediaEffect mediaEffect, String str, String str2) {
        Iterator itA0z = C18N.A0z(this.A02);
        while (itA0z.hasNext()) {
            InterfaceC55909RsB interfaceC55909RsB = (InterfaceC55909RsB) C18N.A0o(itA0z);
            if (interfaceC55909RsB.isEffectSupported(mediaEffect)) {
                interfaceC55909RsB.A5k(this.A01, mediaEffect, str, str2);
                return;
            }
        }
        this.A00.A00(PhV.A0Q);
    }
}
