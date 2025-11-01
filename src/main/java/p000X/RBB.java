package p000X;

import android.content.Context;
import android.content.res.AssetManager;
import android.opengl.EGLContext;
import android.os.Handler;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.impl.messenger.MessengerFilterFactoryProvider;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.textureloader.SimpleTextureLoader;
import com.facebook.common.dextricks.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class RBB implements InterfaceC55917RsL {
    public final Context A02;
    public final QXN A03;
    public final InterfaceC55680Rmh A05;
    public final boolean A06;
    public final QYK A04 = QYK.A01;
    public InterfaceC55822RqI A00 = null;
    public C53734QZx A01 = null;

    public RBB(Context context, QXN qxn, boolean z) {
        this.A02 = context;
        this.A03 = qxn;
        InterfaceC55680Rmh interfaceC55680Rmh = qxn.A01;
        this.A05 = interfaceC55680Rmh == null ? new C54420R5c() : interfaceC55680Rmh;
        this.A06 = z;
    }

    public void A00(Context context, InterfaceC56149Rwo interfaceC56149Rwo, InterfaceC56158Rwx interfaceC56158Rwx, R6N r6n, QSX qsx, List list, float f, boolean z) {
        QT9.A01(context, interfaceC56149Rwo, interfaceC56158Rwx, r6n, qsx, list, f, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0181  */
    @Override // p000X.InterfaceC55917RsL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean AHa(C53734QZx c53734QZx, C54044Qmv c54044Qmv, C52399Pmf c52399Pmf, QSX qsx) {
        InterfaceC56156Rwv c51794P2z;
        int i;
        int i2;
        C54448R6h c54448R6h;
        String strA0V;
        int i3;
        int i4;
        this.A01 = c53734QZx;
        InterfaceC56149Rwo interfaceC56149Rwo = (InterfaceC56149Rwo) c52399Pmf.A00.AfJ(InterfaceC56149Rwo.A01);
        InterfaceC55993Rtu interfaceC55993RtuAyT = interfaceC56149Rwo.AyT();
        PfR pfR = PfR.A05;
        HashMap mapA0E = c54044Qmv.A0E(pfR);
        AnonymousClass066.A00(mapA0E);
        QXN qxn = this.A03;
        boolean zA1N = qxn.A09 ? AnonymousClass001.A1N(c53734QZx.A0B % 180) : false;
        Iterator itA10 = AnonymousClass001.A10(mapA0E);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (this.A06) {
                strA0V = ((C53778Qax) entryA13.getValue()).A02;
                c54448R6h = (C54448R6h) interfaceC55993RtuAyT;
            } else {
                c54448R6h = (C54448R6h) interfaceC55993RtuAyT;
                strA0V = AbstractC10760Rg.A0V("input_", AbstractC50864Ofz.A0G(entryA13));
            }
            R6B r6bA00 = c54448R6h.A06.A00(strA0V);
            r6bA00.A07 = false;
            if (zA1N) {
                i3 = c53734QZx.A0A;
                i4 = c53734QZx.A0C;
            } else {
                i3 = c53734QZx.A0C;
                i4 = c53734QZx.A0A;
            }
            C51789P2u c51789P2u = new C51789P2u();
            c51789P2u.A01 = AbstractC50863Ofy.A1Y();
            c51789P2u.A00 = true;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            r6bA00.A06 = Integer.valueOf(i3);
            r6bA00.A05 = Integer.valueOf(i4);
            r6bA00.A03 = c51789P2u;
            r6bA00.A08 = true;
        }
        if (!this.A06) {
            QYK qyk = this.A04;
            R6N r6nA00 = QT9.A00(interfaceC56149Rwo, qyk, c54044Qmv, qsx);
            if (r6nA00 != null) {
                HashMap map = c54044Qmv.A00;
                if (map.get(pfR) != null) {
                    List listA14 = AbstractC50863Ofy.A14(pfR, map);
                    Context context = this.A02;
                    boolean z = qxn.A08;
                    float f = qxn.A00;
                    InterfaceC56158Rwx interfaceC56158RwxAny = this.A05.Any();
                    AnonymousClass066.A00(interfaceC56158RwxAny);
                    A00(context, interfaceC56149Rwo, interfaceC56158RwxAny, r6nA00, qsx, listA14, f, z);
                    this.A00 = r6nA00;
                    c51794P2z = r6nA00;
                } else {
                    c51794P2z = new C51794P2z(qyk);
                }
            }
        } else {
            if (!(this instanceof C51680OxZ)) {
                throw AnonymousClass001.A0q("Not implemented");
            }
            AssetManager assets = ((C51680OxZ) this).A00.getAssets();
            C24750yX.A0C(assets);
            QHD qhd = new QHD(assets, false);
            SimpleTextureLoader simpleTextureLoader = new SimpleTextureLoader();
            C54365R2p c54365R2p = new C54365R2p();
            c54365R2p.A00 = new MessengerFilterFactoryProvider();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C53716QYx c53716QYx = new C53716QYx();
            c53716QYx.A01 = qhd;
            c53716QYx.A02 = simpleTextureLoader;
            c53716QYx.A03 = new R68();
            c53716QYx.A09 = new C51793P2y();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            boolean zA1X = C18N.A1X(C1CO.A03(), 72340593729279580L);
            QFP qfp = new QFP();
            P31 p31 = new P31(QYK.A01);
            p31.A03 = c53716QYx;
            p31.A02 = c54365R2p;
            p31.A04 = qfp;
            p31.A06 = zA1X;
            p31.A07 = true;
            p31.A05 = new QPm(c54365R2p, ((R6L) p31).A01, c53716QYx.A03, qfp, zA1X);
            p31.A00 = 1.0f;
            p31.A01 = 720;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c51794P2z = p31;
        }
        interfaceC56149Rwo.D1E(c51794P2z);
        Iterator itA102 = AnonymousClass001.A10(mapA0E);
        while (itA102.hasNext()) {
            int iA0G = AbstractC50864Ofz.A0G(AnonymousClass001.A13(itA102));
            if (zA1N) {
                i = c53734QZx.A0A;
                i2 = c53734QZx.A0C;
            } else {
                i = c53734QZx.A0C;
                i2 = c53734QZx.A0A;
            }
            interfaceC56149Rwo.DIl(iA0G, i, i2, i, i2, false);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // p000X.InterfaceC55917RsL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C52399Pmf ALa(EGLContext eGLContext, Handler handler, InterfaceC55628Rlq interfaceC55628Rlq, C8DN c8dn, C53734QZx c53734QZx, C54044Qmv c54044Qmv, QSX qsx, Object obj) {
        boolean z;
        InterfaceC55689Rmq interfaceC55689Rmq;
        if (c53734QZx.A09 == 7 && qsx.A2D()) {
            z = true;
            if (!qsx.A0c()) {
            }
        } else {
            z = false;
        }
        QYK qyk = this.A04;
        Context context = this.A02;
        QXN qxn = this.A03;
        boolean z2 = qxn.A07;
        boolean z3 = qxn.A0A;
        InterfaceC56158Rwx interfaceC56158RwxAny = this.A05.Any();
        InterfaceC55689Rmq interfaceC55689Rmq2 = qxn.A02;
        C24750yX.A0G(context, 1);
        C8DN c8dn2 = new C8DN(obj, 3);
        int iA00 = z ? 8225 : 1;
        if (c8dn != null) {
            int i = c8dn.A00;
            if ((i & 256) != 0) {
                iA00 |= 256;
            }
            if ((i & 32) != 0) {
                iA00 = PxD.A00(c8dn, iA00 | 32);
                if ((i & Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED) != 0) {
                    iA00 |= Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED;
                }
            }
            c8dn2.A0C(c8dn, iA00);
        } else {
            C24750yX.A0F(eGLContext);
            c8dn2.A0B(eGLContext, iA00);
        }
        QMV qmv = new QMV("LiteVideoProcessor");
        qmv.A00(InterfaceC56062RvB.A0A, Boolean.valueOf(z3));
        qmv.A00(InterfaceC56062RvB.A0J, handler);
        qmv.A00(InterfaceC56062RvB.A01, Boolean.valueOf(z2));
        qmv.A00(InterfaceC56062RvB.A0G, interfaceC55628Rlq);
        qmv.A00(InterfaceC56062RvB.A03, c8dn2);
        qmv.A00(InterfaceC56062RvB.A02, obj);
        qmv.A00(InterfaceC56062RvB.A00, qyk);
        R5U r5uA00 = P35.A00(context, qmv);
        P34 p34 = new P34();
        ((AbstractC54465R6y) p34).A00 = r5uA00;
        InterfaceC56158Rwx interfaceC56158Rwx = interfaceC56158RwxAny;
        if (interfaceC56158RwxAny == null) {
            C174988Ev c174988Ev = new C174988Ev();
            c174988Ev.A00 = r5uA00;
            interfaceC56158Rwx = c174988Ev;
        }
        p34.A00 = interfaceC56158Rwx;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        r5uA00.A02(p34);
        if (interfaceC55689Rmq2 != null) {
            ((AbstractC54465R6y) interfaceC55689Rmq2).A00 = r5uA00;
            interfaceC55689Rmq = interfaceC55689Rmq2;
        } else {
            C90R c90r = new C90R();
            c90r.A00 = r5uA00;
            interfaceC55689Rmq = c90r;
        }
        r5uA00.A02(interfaceC55689Rmq);
        r5uA00.A01(new C51665OxI(r5uA00), InterfaceC56149Rwo.A01);
        C52399Pmf c52399Pmf = new C52399Pmf();
        c52399Pmf.A00 = r5uA00;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c52399Pmf;
    }

    @Override // p000X.InterfaceC55917RsL
    public InterfaceC55822RqI B9l() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55917RsL
    public boolean Bc5() {
        return this.A06;
    }
}
