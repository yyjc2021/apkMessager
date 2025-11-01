package p000X;

import com.facebook.messaging.friending.plugins.jewel.impressionhandler.FriendRequestJewelImpressionHandler;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.functions.Function0;

/* loaded from: classes6.dex */
public final class DRX implements HPY {

    /* renamed from: $t */
    public final int f1296$t;
    public final Object A00;

    public DRX(Object obj, int i) {
        this.f1296$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HPY
    public void CA3() {
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0095 A[Catch: all -> 0x016d, TRY_LEAVE, TryCatch #3 {all -> 0x016d, blocks: (B:14:0x0042, B:16:0x004a, B:18:0x004e, B:34:0x008c, B:64:0x014f, B:73:0x0169, B:74:0x016c, B:35:0x008f, B:37:0x0095, B:43:0x00bc, B:70:0x015e, B:38:0x009d, B:40:0x00a5, B:42:0x00ab, B:68:0x015c, B:19:0x005a, B:21:0x005e, B:23:0x0064, B:31:0x007e, B:33:0x008a, B:32:0x0088, B:24:0x0069, B:26:0x006f, B:28:0x0073, B:29:0x0078, B:61:0x0149, B:62:0x014d), top: B:83:0x0042, inners: #2, #4 }] */
    @Override // p000X.HPY
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CeO() {
        String str;
        long j;
        int i;
        Long lA0g;
        boolean zA00;
        Boolean bool;
        Object obj;
        Boolean boolBZU;
        switch (this.f1296$t) {
            case 0:
                C31967EwX c31967EwX = (C31967EwX) this.A00;
                C26911Cla c26911Cla = c31967EwX.A03;
                C5qI c5qI = c31967EwX.A01;
                EnumC25962CLi enumC25962CLi = c31967EwX.A02;
                int i2 = c31967EwX.A00;
                C24750yX.A0I(c5qI, enumC25962CLi);
                if (AbstractC122415pY.A00 == null) {
                    AbstractC122415pY.A00 = C18O.A0e();
                }
                B4V b4v = c26911Cla.A00;
                CRJ crj = b4v.A0B;
                if (crj == null) {
                    str = "jewelImpressionHandlerInterface";
                } else {
                    String str2 = c5qI.A04;
                    CUx cUx = crj.A00.A00;
                    AtomicInteger atomicIntegerA15 = C18N.A15();
                    C1YE c1ye = cUx.A04;
                    c1ye.A05("messaging.inbox.jewel.impressionhandler.JewelImpressionHandlerInterfaceSpec", "onImpression");
                    try {
                        if (str2.equals("friend")) {
                            if (cUx.A05 == null) {
                                atomicIntegerA15.getAndIncrement();
                                C1YE c1ye2 = cUx.A04;
                                c1ye2.A02("messaging.friending.jewel.impressionhandler.FriendRequestJewelImpressionHandler");
                                try {
                                    try {
                                        C4H2 c4h2 = cUx.A02;
                                        if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.friending.plugins.jewel.FriendingJewelKillSwitch")) == null) {
                                            int i3 = C1Y5.A00;
                                            zA00 = (AbstractC26690Chy.A00 != i3 || (bool = AbstractC26690Chy.A01) == null) ? AbstractC26690Chy.A00(c1ye2, atomicIntegerA15, i3) : bool.booleanValue();
                                        } else {
                                            zA00 = boolBZU.booleanValue();
                                        }
                                        if (zA00) {
                                            cUx.A03 = new FriendRequestJewelImpressionHandler();
                                            obj = C1Y5.A02;
                                        } else {
                                            obj = C1Y5.A03;
                                        }
                                        cUx.A05 = obj;
                                        C18P.A17(c1ye2);
                                        if (cUx.A05 != C1Y5.A03) {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.friending.jewel.impressionhandler.FriendRequestJewelImpressionHandler", "onImpression");
                                            try {
                                                try {
                                                    FriendRequestJewelImpressionHandler friendRequestJewelImpressionHandler = cUx.A03;
                                                    String strA00 = c5qI.A00();
                                                    if (strA00 != null && (lA0g = AbstractC18180ln.A0g(strA00)) != null) {
                                                        ((C22583Ao2) C273418w.A0D(friendRequestJewelImpressionHandler.A00)).A00(Pj5.A02, lA0g.longValue());
                                                    }
                                                    C18P.A18(c1ye);
                                                } catch (Throwable th) {
                                                    th = th;
                                                    j = c1ye.A00;
                                                    if (!Systrace.A0F(j)) {
                                                        throw th;
                                                    }
                                                    i = 820237276;
                                                    C0CT.A00(j, i);
                                                    throw th;
                                                }
                                            } catch (Exception e) {
                                                throw e;
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        j = c1ye2.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        i = -1763805368;
                                        C0CT.A00(j, i);
                                        throw th;
                                    }
                                } catch (Exception e2) {
                                    cUx.A05 = C1Y5.A03;
                                    throw e2;
                                }
                            } else if (cUx.A05 != C1Y5.A03) {
                            }
                        }
                        c1ye.A00();
                        if (b4v.A01 == null) {
                            str = "fbUserSession";
                        } else {
                            JewelDataProvider jewelDataProvider = b4v.A05;
                            if (jewelDataProvider != null) {
                                Long lValueOf = Long.valueOf(jewelDataProvider.A07());
                                String str3 = c5qI.A0A;
                                String str4 = c5qI.A0B;
                                String str5 = c5qI.A04;
                                boolean z = !c5qI.A02();
                                String str6 = enumC25962CLi.logTag;
                                String strA002 = c5qI.A00();
                                Long lA0l = C18N.A0l(i2);
                                if (AbstractC122415pY.A00 != null) {
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(AbstractC122415pY.A01), "messenger_jewel_notification_event");
                                    if (c62112rgA0A.isSampled()) {
                                        C122425pZ c122425pZ = new C122425pZ();
                                        AbstractC22360AkL.A14(C2KN.A0F, c122425pZ);
                                        C122435pa c122435paA0A = AbstractC22362AkN.A0A(c122425pZ, lValueOf);
                                        S9W s9wA00 = S9W.A00(str3, str4);
                                        s9wA00.A07("type", str5);
                                        B2K b2kA00 = B2K.A00(s9wA00, lA0l, str6, strA002, z);
                                        C122455pc c122455pc = new C122455pc();
                                        c122455pc.A01(C2KS.A0N, "type");
                                        c122455pc.A02(c122435paA0A, "badging");
                                        c122455pc.A02(s9wA00, "jewel_notification");
                                        c122455pc.A02(b2kA00, "ranking");
                                        AbstractC22362AkN.A1F(c122425pZ, c122455pc, c62112rgA0A);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            str = "jewelDataProvider";
                        }
                    } catch (Throwable th3) {
                        c1ye.A00();
                        throw th3;
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 1:
                Function0 function0 = (Function0) this.A00;
                if (function0 != null) {
                    function0.invoke();
                    return;
                }
                return;
            default:
                return;
        }
    }
}
