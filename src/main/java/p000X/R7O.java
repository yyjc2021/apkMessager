package p000X;

import com.facebook.cameracore.camerasdk.common.CameraStateException;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public final class R7O implements InterfaceC55690Rmr {
    public int A00;
    public InterfaceC22297AjK A01;
    public InterfaceC22157Agl A02;
    public C53568QOk A03;
    public InterfaceC21927Acl A04;
    public C8FP A05;
    public C208939wQ A06;
    public EnumC174368Cd A07;
    public C207269sa A08;
    public C208129uN A09;
    public R23 A0A;
    public R7W A0B;
    public QPv A0C;
    public C208499vR A0D;
    public C174348Cb A0E;
    public C53995QlD A0F;
    public InterfaceC55913RsF A0G;
    public boolean A0H;

    public static void A00(C53568QOk c53568QOk, InterfaceC22295AjI interfaceC22295AjI, R7O r7o) {
        QPv qPv = r7o.A0C;
        R88 r88 = new R88(interfaceC22295AjI, r7o, 0);
        boolean z = !c53568QOk.A0E;
        if (!QPv.A00(qPv)) {
            r88.C3K(AbstractC50865Og0.A18());
            return;
        }
        try {
            InterfaceC56033Ruf interfaceC56033Ruf = qPv.A02;
            C53719QZa c53719QZa = new C53719QZa();
            c53719QZa.A01(C53719QZa.A04, AnonymousClass001.A0K());
            c53719QZa.A01(C53719QZa.A07, Boolean.valueOf(z));
            interfaceC56033Ruf.DEf(r88, c53719QZa);
        } catch (C55179Rbs unused) {
            r88.C3K(AbstractC50865Og0.A18());
        }
    }

    public static void A01(R7O r7o, C53992Qki c53992Qki, C53992Qki c53992Qki2, C53992Qki c53992Qki3, int i) {
        r7o.A07 = i == 1 ? EnumC174368Cd.FRONT : EnumC174368Cd.BACK;
        C208499vR c208499vR = r7o.A0D;
        if (c208499vR != null) {
            c208499vR.A00(c53992Qki == null ? null : new C174378Ce(c53992Qki.A02, c53992Qki.A01), c53992Qki2 == null ? null : new C174378Ce(c53992Qki2.A02, c53992Qki2.A01), c53992Qki3 == null ? null : new C174378Ce(c53992Qki3.A02, c53992Qki3.A01));
        }
    }

    public void A02() {
        QPv qPv = this.A0C;
        C51795P3a c51795P3a = new C51795P3a(this, 0);
        if (!QPv.A00(qPv)) {
            QQJ.A02(c51795P3a);
            return;
        }
        try {
            qPv.A02.DDS(new C51658OxB(c51795P3a, qPv, 4), true);
        } catch (C55179Rbs unused) {
            QQJ.A02(c51795P3a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A03(C53568QOk c53568QOk, QQJ qqj) {
        boolean z;
        Number numberA0m;
        Number numberA0m2;
        QYE qyeA01;
        QYE qyeA012;
        QYE qyeA013;
        QYE qyeA014;
        QYE qyeA015;
        Number numberA0m3;
        Number numberA0m4;
        C53735QZy c53735QZy = new C53735QZy();
        PeZ peZ = c53568QOk.A04;
        if (peZ == null || (numberA0m4 = C18N.A0m(peZ, AbstractC53359QDr.A04)) == null || numberA0m4.intValue() == -1) {
            z = false;
        } else {
            c53735QZy.A02(AbstractC53883Qhv.A0E, numberA0m4);
            z = true;
        }
        PeY peY = c53568QOk.A03;
        if (peY != null && (numberA0m3 = C18N.A0m(peY, AbstractC53359QDr.A02)) != null && numberA0m3.intValue() != -1) {
            c53735QZy.A02(AbstractC53883Qhv.A0B, numberA0m3);
            z = true;
        }
        Integer num = c53568QOk.A0A;
        if (num != null && (qyeA015 = this.A0C.A01()) != null) {
            int iIntValue = num.intValue() * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
            List listA13 = AbstractC50863Ofy.A13(QYE.A14, qyeA015);
            if (listA13 != null && !listA13.isEmpty()) {
                int[] iArr = (int[]) listA13.get(0);
                int i = iArr[0];
                int i2 = iArr[1];
                for (int i3 = 1; i3 < listA13.size(); i3++) {
                    int[] iArr2 = (int[]) listA13.get(i3);
                    int i4 = iArr2[0];
                    int i5 = iArr2[1];
                    if (i2 <= iIntValue) {
                        if (i5 <= iIntValue && (i5 > i2 || (i5 == i2 && i4 < i))) {
                            iArr = iArr2;
                            i = i4;
                            i2 = i5;
                        }
                    } else if (i5 <= iIntValue || i5 < i2 || (i5 == i2 && i4 < i)) {
                    }
                }
                c53735QZy.A02(AbstractC53883Qhv.A0o, iArr);
                z = true;
            }
        }
        Float f = c53568QOk.A08;
        if (f != null && (qyeA014 = this.A0C.A01()) != null && AbstractC50864Ofz.A1a(QYE.A0L, qyeA014)) {
            float fFloatValue = f.floatValue();
            float fA00 = C18N.A00(qyeA014.A02(QYE.A03));
            float fA09 = AbstractC50864Ofz.A09(QYE.A0p, qyeA014) * fA00;
            float fA092 = AbstractC50864Ofz.A09(QYE.A0l, qyeA014) * fA00;
            if (fFloatValue < fA09) {
                fFloatValue = fA09;
            } else if (fFloatValue > fA092) {
                fFloatValue = fA092;
            }
            C53735QZy.A00(AbstractC53883Qhv.A09, c53735QZy, AbstractC50863Ofy.A03(fFloatValue, fA00));
            z = true;
        }
        Boolean bool = c53568QOk.A07;
        if (bool != null && (qyeA013 = this.A0C.A01()) != null && AbstractC50864Ofz.A1a(QYE.A0O, qyeA013)) {
            c53735QZy.A02(AbstractC53883Qhv.A0U, bool);
            z = true;
        }
        Boolean bool2 = c53568QOk.A06;
        if (bool2 != null && (qyeA012 = this.A0C.A01()) != null && AbstractC50864Ofz.A1a(QYE.A07, qyeA012)) {
            c53735QZy.A02(AbstractC53883Qhv.A0M, bool2);
            z = true;
        }
        HashMap map = c53568QOk.A0B;
        if (map != null && (qyeA01 = this.A0C.A01()) != null && AbstractC50864Ofz.A1a(QYE.A00, qyeA01)) {
            c53735QZy.A02(AbstractC53883Qhv.A02, map);
            z = true;
        }
        EnumC52181Pem enumC52181Pem = c53568QOk.A05;
        if (enumC52181Pem != null && (numberA0m2 = C18N.A0m(enumC52181Pem, AbstractC53359QDr.A05)) != null && numberA0m2.intValue() != -1) {
            c53735QZy.A02(AbstractC53883Qhv.A10, numberA0m2);
            z = true;
        }
        EnumC52168Pdy enumC52168Pdy = c53568QOk.A02;
        if (enumC52168Pdy != null && (numberA0m = C18N.A0m(enumC52168Pdy, AbstractC53359QDr.A00)) != null && numberA0m.intValue() != -1) {
            c53735QZy.A02(AbstractC53883Qhv.A00, numberA0m);
        } else if (!z) {
            qqj.A04(null);
            return;
        }
        this.A0C.A02(new C51658OxB(qqj, this, 0), c53735QZy.A01());
    }

    @Override // p000X.InterfaceC55690Rmr
    public void C3I(C55177Rbq c55177Rbq) {
        int i = c55177Rbq.mCameraError;
        String message = c55177Rbq.getMessage();
        if (i == 2 || i == 100) {
            this.A01 = null;
            this.A0D = null;
            this.A08 = null;
            this.A0G = null;
            InterfaceC22157Agl interfaceC22157Agl = this.A02;
            if (interfaceC22157Agl != null) {
                interfaceC22157Agl.BtW(C51784P2p.A01(AbstractC10760Rg.A0F(i, "Video recording failed - Code:", " - ", message)));
                this.A02 = null;
            }
        }
        InterfaceC21927Acl interfaceC21927Acl = this.A04;
        if (interfaceC21927Acl != null) {
            interfaceC21927Acl.Bsk(CameraStateException.A00(message, i));
            this.A04 = null;
        }
    }
}
