package p000X;

import android.os.BaseBundle;
import com.facebook.wearable.airshield.stream.CipherBuilder;
import com.facebook.wearable.datax.Connection;
import com.facebook.wearable.datax.LocalChannel;
import com.google.repack.protobuf.MessageLite;
import com.oculus.atc.EndLinkSetup;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* renamed from: X.RYj */
/* loaded from: classes10.dex */
public final class C55046RYj implements C0RO, Function1 {

    /* renamed from: $t */
    public final int f3235$t;
    public final Object A00;

    public C55046RYj(Object obj, int i) {
        this.f3235$t = i;
        this.A00 = obj;
    }

    public static void A00(C54038Qmm c54038Qmm, Connection connection) {
        LocalChannel localChannel = new LocalChannel(connection, 5);
        localChannel.onReceived = new C51173OlY(c54038Qmm, 6);
        localChannel.onError = new C55046RYj(c54038Qmm, 10);
        localChannel.onClosed = new C51055OjH(4);
        c54038Qmm.A02 = localChannel;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d6  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invoke(Object obj) {
        boolean zContainsKey;
        Function1 function1;
        QHL qhl;
        C0AW c0aw;
        C53914QiW c53914QiW;
        C53562QOe c53562QOe;
        C54038Qmm c54038Qmm;
        switch (this.f3235$t) {
            case 0:
            case 6:
                BaseBundle baseBundle = (BaseBundle) this.A00;
                String str = (String) obj;
                C24750yX.A0G(str, 1);
                C24750yX.A0G(baseBundle, 0);
                zContainsKey = baseBundle.containsKey(str);
                return Boolean.valueOf(!zContainsKey);
            case 1:
                Object obj2 = this.A00;
                C24750yX.A0G(obj, 1);
                return new C54192Qy0(obj2, obj, 1);
            case 2:
            case 3:
                C54076Qnv c54076Qnv = (C54076Qnv) this.A00;
                AbstractC53780Qb1 abstractC53780Qb1 = (AbstractC53780Qb1) obj;
                C24750yX.A0G(abstractC53780Qb1, 1);
                zContainsKey = AbstractC50863Ofy.A1U(c54076Qnv.A0A, abstractC53780Qb1.A03.A00);
                return Boolean.valueOf(!zContainsKey);
            case 4:
            case 5:
                C54050Qn6 c54050Qn6 = (C54050Qn6) this.A00;
                C24750yX.A0G(obj, 1);
                List list = c54050Qn6.A07;
                Collection collectionValues = ((Map) c54050Qn6.A0F.getValue()).values();
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    AbstractC11850Vz.A05(((QH6) it.next()).A01, arrayListA0t);
                }
                zContainsKey = AbstractC12100Xa.A0e((Iterable) c54050Qn6.A08.getValue(), AbstractC12100Xa.A0e(arrayListA0t, list)).contains(obj);
                return Boolean.valueOf(!zContainsKey);
            case 7:
                C115635cD c115635cD = (C115635cD) this.A00;
                int iA01 = AnonymousClass001.A01(obj);
                C116395db c116395db = c115635cD.A0g;
                if (c116395db != null) {
                    C0T6.A01("HeroServicePlayerPool.trim", -1896050282);
                    try {
                        c116395db.A03.A09(iA01);
                        c116395db.A02("trim", iA01);
                        C0T6.A00(-58894617);
                    } catch (Throwable th) {
                        C0T6.A00(-1431045052);
                        throw th;
                    }
                }
                return C0Es.A00;
            case 8:
                CipherBuilder cipherBuilder = (CipherBuilder) this.A00;
                C53590QQe c53590QQe = (C53590QQe) obj;
                C24750yX.A0G(c53590QQe, 1);
                c53590QQe.A01 = cipherBuilder.buildTxChallenge();
                return C0Es.A00;
            case 9:
                QNN qnn = (QNN) this.A00;
                QR9 qr9 = (QR9) obj;
                C24750yX.A0G(qr9, 1);
                qr9.A00 = qnn;
                return C0Es.A00;
            case 10:
                C54038Qmm c54038Qmm2 = (C54038Qmm) this.A00;
                C24750yX.A0G(obj, 1);
                c54038Qmm2.A04.A04(new QNO(AnonymousClass001.A0Z(obj, "Link setup failed with: ", AnonymousClass001.A0k())));
                function1 = c54038Qmm2.A0G;
                function1.invoke(obj);
                return C0Es.A00;
            case 11:
                MessageLite messageLite = (MessageLite) this.A00;
                QR9 qr92 = (QR9) obj;
                C24750yX.A0G(qr92, 1);
                EndLinkSetup endLinkSetup = (EndLinkSetup) messageLite;
                byte[] bArrA05 = endLinkSetup.uuid_.A05();
                C24750yX.A0C(bArrA05);
                qr92.A05 = AbstractC50867Og2.A0n(bArrA05);
                EnumC52261PjT enumC52261PjTForNumber = EnumC52261PjT.forNumber(endLinkSetup.state_);
                if (enumC52261PjTForNumber == null) {
                    enumC52261PjTForNumber = EnumC52261PjT.UNRECOGNIZED;
                }
                qr92.A03 = enumC52261PjTForNumber;
                return C0Es.A00;
            case 12:
                RD5 rd5 = (RD5) this.A00;
                QR9 qr93 = (QR9) obj;
                C24750yX.A0G(qr93, 1);
                qr93.A01 = rd5;
                return C0Es.A00;
            case 13:
                CipherBuilder cipherBuilder2 = (CipherBuilder) this.A00;
                C53590QQe c53590QQe2 = (C53590QQe) obj;
                C24750yX.A0G(c53590QQe2, 1);
                c53590QQe2.A00 = cipherBuilder2.buildRxChallenge();
                return C0Es.A00;
            case 14:
                RD6 rd6 = (RD6) this.A00;
                QR9 qr94 = (QR9) obj;
                C24750yX.A0G(qr94, 1);
                qr94.A02 = rd6;
                return C0Es.A00;
            case 15:
            case 18:
            case 19:
            case 21:
                function1 = (Function1) this.A00;
                C24750yX.A0G(obj, 1);
                function1.invoke(obj);
                return C0Es.A00;
            case 16:
                qhl = (QHL) this.A00;
                AbstractC51209Omj.A00("lam:LinkedAppManager", AnonymousClass001.A0Z(obj, "prepareDeviceConfig: linkedDeviceConfig=", AbstractC50864Ofz.A18(obj, 1)));
                c0aw = new C0AW(obj);
                qhl.A00 = c0aw;
                qhl.A01.open();
                return C0Es.A00;
            case 17:
                qhl = (QHL) this.A00;
                Pg1 pg1 = (Pg1) obj;
                C24750yX.A0G(pg1, 1);
                c0aw = new C0AW(C0AX.A00(new Error(pg1.message)));
                qhl.A00 = c0aw;
                qhl.A01.open();
                return C0Es.A00;
            case 20:
                ((Function1) this.A00).invoke(EnumC52208Pfx.A05);
                return C0Es.A00;
            case 22:
                c53914QiW = (C53914QiW) this.A00;
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0Z(obj, "Link switched to ", AbstractC50864Ofz.A18(obj, 1)));
                c53914QiW.A0F.invoke(c53914QiW);
                c53562QOe = c53914QiW.A03;
                if (c53562QOe != null) {
                    c53562QOe.A01();
                }
                c54038Qmm = c53914QiW.A02;
                if (c54038Qmm != null) {
                    c54038Qmm.A05();
                }
                return C0Es.A00;
            case 23:
                c53914QiW = (C53914QiW) this.A00;
                Throwable th2 = (Throwable) obj;
                C24750yX.A0G(th2, 1);
                C18960nH.A0Q("lam:LinkedDevice", th2, "Failed to switch link");
                c53562QOe = c53914QiW.A03;
                if (c53562QOe != null) {
                }
                c54038Qmm = c53914QiW.A02;
                if (c54038Qmm != null) {
                }
                return C0Es.A00;
            case 24:
                function1 = (Function1) this.A00;
                AbstractC51209Omj.A00("lam:LinkedDevice", AnonymousClass001.A0Z(obj, "Link switched to ", AbstractC50864Ofz.A18(obj, 1)));
                function1.invoke(obj);
                return C0Es.A00;
            case 25:
                Function0 function0 = (Function0) this.A00;
                Throwable th3 = (Throwable) obj;
                C24750yX.A0G(th3, 1);
                C18960nH.A0Q("lam:LinkedDevice", th3, "Failed to switch link. Establish link again.");
                function0.invoke();
                return C0Es.A00;
            case 26:
                C53914QiW c53914QiW2 = (C53914QiW) this.A00;
                C53914QiW.A01(c53914QiW2, new C51055OjH(7));
                c53914QiW2.A01 = null;
                return C0Es.A00;
            case 27:
                C51139Okn c51139Okn = (C51139Okn) this.A00;
                int iA012 = AnonymousClass001.A01(obj);
                return AbstractC10760Rg.A0k(c51139Okn.A03[iA012], ": ", c51139Okn.A04[iA012].BD6());
            case 28:
                C55070RZj c55070RZj = (C55070RZj) this.A00;
                C51137Okl c51137Okl = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl, 1);
                c51137Okl.A00 = c55070RZj.A00;
                return C0Es.A00;
            case 29:
                C55068RZh c55068RZh = (C55068RZh) this.A00;
                C51137Okl c51137Okl2 = (C51137Okl) obj;
                C24750yX.A0G(c51137Okl2, 1);
                SerialDescriptor descriptor = c55068RZh.A00.getDescriptor();
                C17700kr c17700kr = C17700kr.A00;
                c51137Okl2.A00("first", c17700kr, descriptor);
                c51137Okl2.A00("second", c17700kr, c55068RZh.A01.getDescriptor());
                c51137Okl2.A00("third", c17700kr, c55068RZh.A02.getDescriptor());
                return C0Es.A00;
            default:
                return null;
        }
    }
}
