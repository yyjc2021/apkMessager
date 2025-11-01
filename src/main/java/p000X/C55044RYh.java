package p000X;

import com.meta.common.monad.railway.Result;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.RYh */
/* loaded from: classes10.dex */
public final class C55044RYh implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3233$t;
    public final Object A00;
    public final Object A01;

    public C55044RYh(Object obj, Object obj2, int i) {
        this.f3233$t = i;
        this.A00 = obj2;
        this.A01 = obj;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Object next;
        C51137Okl c51137Okl;
        C17700kr c17700kr;
        SerialDescriptor descriptor;
        String str;
        switch (this.f3233$t) {
            case 0:
                Object obj2 = this.A00;
                AbstractC52687Prf abstractC52687Prf = (AbstractC52687Prf) this.A01;
                QJv qJv = (QJv) obj;
                C24750yX.A0G(qJv, 2);
                C0Es c0Es = C0Es.A00;
                QH7 qh7 = qJv.A04;
                qh7.A00 = 0;
                qh7.A01 = 0;
                if (!(obj2 instanceof C51513OuY)) {
                    return c0Es;
                }
                for (Object obj3 : C51134Oki.A00(obj2, 5)) {
                    AbstractC53780Qb1 abstractC53780Qb1A0A = abstractC52687Prf.A04.A0A();
                    if (C24750yX.areEqual(obj3, abstractC53780Qb1A0A != null ? abstractC53780Qb1A0A.A00 : null)) {
                        return c0Es;
                    }
                }
                C51513OuY c51513OuY = abstractC52687Prf.A04.A06;
                if (c51513OuY == null) {
                    throw AnonymousClass001.A0P("You must call setGraph() before calling getGraph()");
                }
                C0MR c0mrA00 = C51134Oki.A00(c51513OuY, 6);
                C24750yX.A0G(c0mrA00, 0);
                Iterator it = c0mrA00.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException("Sequence is empty.");
                }
                do {
                    next = it.next();
                } while (it.hasNext());
                qJv.A00 = ((AbstractC53780Qb1) next).A03.A00;
                qJv.A03 = true;
                return c0Es;
            case 1:
                AbstractC53762QaX abstractC53762QaX = (AbstractC53762QaX) this.A00;
                C52875Puv c52875Puv = (C52875Puv) this.A01;
                C54193Qy1 c54193Qy1 = (C54193Qy1) obj;
                C24750yX.A0G(c54193Qy1, 3);
                AbstractC53780Qb1 abstractC53780Qb1 = c54193Qy1.A01;
                if (abstractC53780Qb1 == null) {
                    return null;
                }
                C52877Pux c52877Pux = c54193Qy1.A05;
                AbstractC53780Qb1 abstractC53780Qb1A05 = abstractC53762QaX.A05(c52877Pux.A00(), abstractC53780Qb1, c52875Puv);
                if (abstractC53780Qb1A05 != null) {
                    return !abstractC53780Qb1A05.equals(abstractC53780Qb1) ? abstractC53762QaX.A04().A01(abstractC53780Qb1A05.A00(c52877Pux.A00()), abstractC53780Qb1A05) : c54193Qy1;
                }
                return null;
            case 2:
                AbstractC52734PsS abstractC52734PsS = (AbstractC52734PsS) this.A01;
                C52876Puw c52876Puw = (C52876Puw) obj;
                C24750yX.A0G(c52876Puw, 2);
                c52876Puw.A05 = C54049Qn5.A01(abstractC52734PsS);
                EnumC39776Iuj enumC39776IujA00 = abstractC52734PsS.A00();
                C24750yX.A0G(enumC39776IujA00, 0);
                c52876Puw.A03 = enumC39776IujA00;
                return C0Es.A00;
            case 3:
                C54049Qn5 c54049Qn5 = (C54049Qn5) this.A00;
                AbstractC52734PsS abstractC52734PsS2 = (AbstractC52734PsS) this.A01;
                C52876Puw c52876Puw2 = (C52876Puw) obj;
                C24750yX.A0G(c52876Puw2, 2);
                C54049Qn5.A02(abstractC52734PsS2, c54049Qn5.A04.A03(), c52876Puw2.A01, c54049Qn5);
                c52876Puw2.A04 = C54049Qn5.A00(abstractC52734PsS2);
                EnumC39776Iuj enumC39776IujA002 = abstractC52734PsS2.A00();
                C24750yX.A0G(enumC39776IujA002, 0);
                c52876Puw2.A02 = enumC39776IujA002;
                return C0Es.A00;
            case 4:
                UUID uuid = (UUID) this.A00;
                EnumC52261PjT enumC52261PjT = (EnumC52261PjT) this.A01;
                QR9 qr9 = (QR9) obj;
                C24750yX.A0G(qr9, 2);
                qr9.A06 = uuid;
                qr9.A04 = enumC52261PjT;
                return C0Es.A00;
            case 5:
                C51251OoY c51251OoY = (C51251OoY) this.A00;
                QHL qhl = (QHL) this.A01;
                Pg1 pg1 = (Pg1) obj;
                AbstractC50864Ofz.A1Q(AnonymousClass001.A0Z(pg1, "prepareDeviceConfig: error=", AbstractC50864Ofz.A18(pg1, 2)));
                Function1 function1 = c51251OoY.A0F;
                if (function1 != null) {
                    function1.invoke(pg1);
                }
                qhl.A00 = new C0AW(C0AX.A00(new Error(pg1.message)));
                qhl.A01.open();
                return C0Es.A00;
            case 6:
            case 8:
                Function2 function2 = (Function2) this.A00;
                Object obj4 = this.A01;
                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "getDeviceConfig: linkedDeviceConfig=", AbstractC50864Ofz.A18(obj, 2)));
                function2.invoke(obj, obj4);
                return C0Es.A00;
            case 7:
            case 9:
            default:
                C51251OoY c51251OoY2 = (C51251OoY) this.A00;
                Function1 function12 = (Function1) this.A01;
                AbstractC50864Ofz.A1Q(AnonymousClass001.A0Z(obj, "getDeviceConfig: error=", AbstractC50864Ofz.A18(obj, 2)));
                Function1 function13 = c51251OoY2.A0F;
                if (function13 != null) {
                    function13.invoke(obj);
                }
                function12.invoke(EnumC52208Pfx.A03);
                return C0Es.A00;
            case 10:
                C53914QiW c53914QiW = (C53914QiW) this.A00;
                AbstractC52734PsS abstractC52734PsS3 = (AbstractC52734PsS) this.A01;
                QR6 qr6 = (QR6) obj;
                StringBuilder sbA18 = AbstractC50864Ofz.A18(qr6, 2);
                sbA18.append("handleLinkSetup: info=");
                sbA18.append(qr6);
                sbA18.append(" ioLink=");
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0b(c53914QiW.A00, sbA18));
                C53999QlK c53999QlK = c53914QiW.A06;
                c53999QlK.A03();
                c53999QlK.A04();
                c53914QiW.A08.reset();
                UUID uuid2 = qr6.A05;
                UUID uuid3 = qr6.A04;
                InterfaceC55743Rnn interfaceC55743Rnn = qr6.A01;
                InterfaceC55743Rnn interfaceC55743Rnn2 = qr6.A02;
                C24750yX.A0G(uuid2, 1);
                C24750yX.A0G(uuid3, 2);
                P71 p71 = new P71(abstractC52734PsS3, interfaceC55743Rnn, interfaceC55743Rnn2, uuid2, uuid3);
                c53914QiW.A00 = p71;
                EnumC52261PjT enumC52261PjT2 = qr6.A03;
                EnumC52261PjT enumC52261PjT3 = EnumC52261PjT.MAIN;
                if (enumC52261PjT2 == enumC52261PjT3) {
                    AbstractC51209Omj.A00("lam:LinkedDevice", "handleLinkSetup: Attach and activate on pipeline");
                    C53999QlK c53999QlK2 = c53914QiW.A05;
                    C52742Psc c52742PscA04 = c53999QlK2.A04();
                    if (c52742PscA04 != null) {
                        c52742PscA04.A00();
                    }
                    c53999QlK2.A07(p71);
                    c53999QlK2.A0E.compareAndSet(false, true);
                    c53999QlK2.A03();
                    c53999QlK2.A08(p71, qr6.A00);
                    c53999QlK2.A06();
                }
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("handleLinkSetup: newLink tx=");
                sbA0k.append(p71.A08);
                sbA0k.append(" rx=");
                sbA0k.append(p71.A07);
                sbA0k.append(", type=");
                EnumC39776Iuj enumC39776Iuj = p71.A02;
                sbA0k.append(enumC39776Iuj);
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0Z(enumC52261PjT2, ", state=", sbA0k));
                C54049Qn5 c54049Qn52 = c53914QiW.A01;
                if (c54049Qn52 == null) {
                    c54049Qn52 = new C54049Qn5(p71, c53914QiW.A05, c53914QiW.A07);
                    AbstractC51209Omj.A00("lam:LinkedDevice", "handleLinkSetup: linkManager created");
                    c53914QiW.A01 = c54049Qn52;
                    c54049Qn52.A02 = new C51173OlY(c53914QiW, 13);
                    c54049Qn52.A03 = new C55046RYj(c53914QiW, 26);
                    c53914QiW.A0A.add(new C55043RYg(c53914QiW, 14));
                }
                if (enumC52261PjT2 != enumC52261PjT3) {
                    StringBuilder sbA0k2 = AnonymousClass001.A0k();
                    sbA0k2.append("Starting link switch, targetState=");
                    sbA0k2.append(enumC52261PjT2);
                    AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0Z(enumC39776Iuj, ", type=", sbA0k2));
                    Result resultA00 = C53914QiW.A00(p71, qr6.A00, c54049Qn52, c53914QiW, enumC52261PjT2);
                    resultA00.A06(new C55046RYj(c53914QiW, 22));
                    resultA00.A05(new C55046RYj(c53914QiW, 23));
                } else {
                    c53914QiW.A0F.invoke(c53914QiW);
                    C53562QOe c53562QOe = c53914QiW.A03;
                    if (c53562QOe != null) {
                        c53562QOe.A01();
                    }
                    C54038Qmm c54038Qmm = c53914QiW.A02;
                    if (c54038Qmm != null) {
                        c54038Qmm.A05();
                    }
                }
                return C0Es.A00;
            case 11:
                C47R c47r = (C47R) this.A00;
                C47R c47r2 = (C47R) this.A01;
                c51137Okl = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl, 2);
                SerialDescriptor descriptor2 = c47r.getDescriptor();
                c17700kr = C17700kr.A00;
                c51137Okl.A00("key", c17700kr, descriptor2);
                descriptor = c47r2.getDescriptor();
                str = "value";
                break;
            case 12:
                C47R c47r3 = (C47R) this.A00;
                C47R c47r4 = (C47R) this.A01;
                c51137Okl = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl, 2);
                SerialDescriptor descriptor3 = c47r3.getDescriptor();
                c17700kr = C17700kr.A00;
                c51137Okl.A00("first", c17700kr, descriptor3);
                descriptor = c47r4.getDescriptor();
                str = "second";
                break;
        }
        c51137Okl.A00(str, c17700kr, descriptor);
        return C0Es.A00;
    }
}
