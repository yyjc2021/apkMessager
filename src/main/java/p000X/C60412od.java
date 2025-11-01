package p000X;

import android.app.Activity;
import android.content.Context;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import java.util.Arrays;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.2od, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C60412od implements InterfaceC76513fS {
    public final C1P1 A00;
    public final InterfaceC76513fS A01;
    public final AtomicInteger A02;

    public C60412od(Context context) {
        InterfaceC76513fS interfaceC76513fSA00 = AbstractC60422oe.A00(context.getApplicationContext());
        C24750yX.A0C(interfaceC76513fSA00);
        this.A01 = interfaceC76513fSA00;
        this.A00 = new C1P1(30);
        this.A02 = new AtomicInteger();
        try {
            interfaceC76513fSA00.CmQ(new InterfaceC76733fw() { // from class: X.2ov
                @Override // p000X.InterfaceC76053eQ
                public /* bridge */ /* synthetic */ void CWN(Object obj) {
                    C3LD c3ld = (C3LD) obj;
                    C24750yX.A0G(c3ld, 0);
                    C37H c37h = (C37H) c3ld;
                    this.A00.A01("State updated id: %d status: %d errorCode: %d", C18O.A1a(Integer.valueOf(c37h.A00), Integer.valueOf(c37h.A01), c37h.A02));
                }
            });
        } catch (RuntimeException e) {
            this.A00.A04(e.toString());
        }
    }

    public static final String A00(List list) {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = list.iterator();
        String str = "";
        while (it.hasNext()) {
            String strA0h = AnonymousClass001.A0h(it);
            sbA0k.append(str);
            sbA0k.append(strA0h);
            str = InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1;
        }
        return C24750yX.A03(sbA0k);
    }

    public final void A01(String str, Object... objArr) {
        try {
            C1P1 c1p1 = this.A00;
            Long lA06 = AnonymousClass002.A06();
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            String str2 = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            C24750yX.A0C(str2);
            String str3 = String.format("%d: %s", Arrays.copyOf(new Object[]{lA06, str2}, 2));
            C24750yX.A0C(str3);
            c1p1.A04(str3);
        } catch (IllegalFormatException unused) {
            this.A00.A04("caught exception when enqueueing");
        }
    }

    @Override // p000X.InterfaceC76513fS
    public AnonymousClass416 AE9(int i) {
        A01("cancelInstall: %d", AnonymousClass001.A1Z(i));
        AnonymousClass416 anonymousClass416AE9 = this.A01.AE9(i);
        C24750yX.A0C(anonymousClass416AE9);
        anonymousClass416AE9.A08(new C59388TnS(this, i, 0));
        return anonymousClass416AE9;
    }

    @Override // p000X.InterfaceC76513fS
    public AnonymousClass416 ANR(List list) {
        C24750yX.A0G(list, 0);
        String strA00 = A00(list);
        A01("deferredInstall: %s", strA00);
        AnonymousClass416 anonymousClass416ANR = this.A01.ANR(list);
        C24750yX.A0C(anonymousClass416ANR);
        anonymousClass416ANR.A08(new TnT(this, strA00, 0));
        return anonymousClass416ANR;
    }

    @Override // p000X.InterfaceC76513fS
    public AnonymousClass416 ANS(List list) {
        String strA00 = A00(list);
        A01("deferredUninstall: %s", strA00);
        AnonymousClass416 anonymousClass416ANS = this.A01.ANS(list);
        C24750yX.A0C(anonymousClass416ANS);
        anonymousClass416ANS.A08(new TnT(this, strA00, 1));
        return anonymousClass416ANS;
    }

    @Override // p000X.InterfaceC76513fS
    public Set Atn() {
        A01("getInstalledModules", C18N.A1Z());
        Set setAtn = this.A01.Atn();
        C24750yX.A0C(setAtn);
        StringBuilder sbA0k = AnonymousClass001.A0k();
        Iterator it = setAtn.iterator();
        while (it.hasNext()) {
            sbA0k.append(AnonymousClass001.A0h(it));
            sbA0k.append(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1);
        }
        A01("getInstalledModules result: %s", sbA0k.toString());
        return setAtn;
    }

    @Override // p000X.InterfaceC76513fS
    public AnonymousClass416 BDP() {
        A01("getSessionStates", C18N.A1Z());
        AnonymousClass416 anonymousClass416BDP = this.A01.BDP();
        C24750yX.A0C(anonymousClass416BDP);
        anonymousClass416BDP.A08(new C59387TnR(this));
        return anonymousClass416BDP;
    }

    @Override // p000X.InterfaceC76513fS
    public void CmQ(InterfaceC76733fw interfaceC76733fw) {
        A01("registerListener %s", interfaceC76733fw.toString());
        this.A01.CmQ(interfaceC76733fw);
    }

    @Override // p000X.InterfaceC76513fS
    public boolean DBx(Activity activity, C3LD c3ld) {
        C24750yX.A0G(c3ld, 0);
        return this.A01.DBx(activity, c3ld);
    }

    @Override // p000X.InterfaceC76513fS
    public AnonymousClass416 DCG(C68643Cd c68643Cd) {
        int andIncrement = this.A02.getAndIncrement();
        List list = c68643Cd.A00;
        A01("startInstall internal_id: %d modules:{%s}", Integer.valueOf(andIncrement), list == null ? "" : A00(list));
        AnonymousClass416 anonymousClass416DCG = this.A01.DCG(c68643Cd);
        if (anonymousClass416DCG == null) {
            throw AnonymousClass001.A0T("returnTask is null");
        }
        anonymousClass416DCG.A08(new C59388TnS(this, andIncrement, 1));
        return anonymousClass416DCG;
    }
}
