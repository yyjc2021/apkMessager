package p000X;

import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.sharing.broadcastflow.model.SendButtonStates;
import com.facebook.messaging.sharing.broadcastflow.model.SendState;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.ratelimit.common.data.ForwardRateLimitInfo;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.fbpay.w3c.CardDetails;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class OIB implements InterfaceC17470kT {

    /* renamed from: $t */
    public final int f3036$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public OIB(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f3036$t = i;
        this.A00 = obj3;
        this.A04 = obj4;
        this.A03 = obj;
        this.A01 = obj5;
        this.A02 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object A00(MailboxNullable mailboxNullable, InterfaceC09350Kg interfaceC09350Kg) {
        OLV olv;
        GQT gqt;
        C32808FcS c32808FcS;
        View view;
        MigColorScheme migColorScheme;
        ThreadKey threadKey;
        int iIntValue;
        String strA0q;
        String strA0r;
        if (interfaceC09350Kg instanceof OLV) {
            olv = (OLV) interfaceC09350Kg;
            int i = olv.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                olv.label = i - Integer.MIN_VALUE;
            } else {
                olv = new OLV(this, interfaceC09350Kg);
            }
        }
        Object obj = olv.result;
        C0AY c0ay = C0AY.A02;
        int i2 = olv.label;
        if (i2 == 0) {
            C0AX.A01(obj);
            ECS ecs = (ECS) mailboxNullable.value;
            if (ecs != null) {
                gqt = (GQT) this.A00;
                c32808FcS = (C32808FcS) this.A04;
                view = (View) this.A03;
                migColorScheme = (MigColorScheme) this.A01;
                threadKey = (ThreadKey) this.A02;
                if (ecs.mResultSet.getBoolean(0, 2)) {
                    Integer nullableInteger = ecs.mResultSet.getNullableInteger(0, 1);
                    if (nullableInteger != null) {
                        iIntValue = nullableInteger.intValue();
                        strA0q = AbstractC22357AkI.A0q(ecs, 0);
                        if (strA0q != null && (strA0r = AbstractC22357AkI.A0r(ecs, 0)) != null) {
                            olv.L$0 = gqt;
                            olv.L$1 = c32808FcS;
                            olv.L$2 = view;
                            olv.L$3 = migColorScheme;
                            olv.L$4 = threadKey;
                            olv.L$5 = strA0q;
                            olv.L$6 = strA0r;
                            olv.I$0 = iIntValue;
                            olv.label = 1;
                            if (AbstractC43451vZ.A01(olv, 100L) == c0ay) {
                                return c0ay;
                            }
                        }
                    }
                } else {
                    c32808FcS.A07 = false;
                }
            }
            return C0Es.A00;
        }
        if (i2 != 1) {
            throw AnonymousClass001.A0N();
        }
        iIntValue = olv.I$0;
        strA0r = (String) olv.L$6;
        strA0q = (String) olv.L$5;
        threadKey = (ThreadKey) olv.L$4;
        migColorScheme = (MigColorScheme) olv.L$3;
        view = (View) olv.L$2;
        c32808FcS = (C32808FcS) olv.L$1;
        gqt = (GQT) olv.L$0;
        C0AX.A01(obj);
        G6B g6bA02 = gqt.A02();
        g6bA02.A0K = new ForwardRateLimitInfo(iIntValue, strA0q, strA0r);
        SendButtonStates sendButtonStates = gqt.A00.A0I;
        ImmutableMap.Builder builder = new ImmutableMap.Builder(4);
        C4GG it = sendButtonStates.A01.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(it);
            builder.put(entryA13.getKey(), entryA13.getValue().equals(SendState.SEND) ? SendState.LIMIT : entryA13.getValue());
        }
        ImmutableMap immutableMapBuild = builder.build();
        SendButtonStates sendButtonStates2 = new SendButtonStates();
        sendButtonStates2.A00 = C271918d.A00(68383);
        sendButtonStates2.A01 = immutableMapBuild;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        g6bA02.A0I = sendButtonStates2;
        gqt.A03(new G6C(g6bA02));
        if (!c32808FcS.A07) {
            C273418w.A0G(c32808FcS.A06);
            GGB.A00(AbstractC93734aB.A0B(view), view, migColorScheme);
            ((C34133G8k) C273418w.A0D(c32808FcS.A02)).A00(threadKey, 4, iIntValue);
        }
        c32808FcS.A07 = false;
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x005d  */
    @Override // p000X.InterfaceC17470kT
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object emit(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        LiveData liveData;
        NPO npoA03;
        if (this.f3036$t != 0) {
            return A00((MailboxNullable) obj, interfaceC09350Kg);
        }
        NPO npo = (NPO) obj;
        if (NPO.A07(npo)) {
            Object obj2 = npo.A01;
            Boolean boolA0K = AnonymousClass001.A0K();
            if (C24750yX.areEqual(obj2, boolA0K)) {
                NG9 ng9 = (NG9) this.A00;
                C46092Lpy c46092Lpy = ng9.A07.A06;
                C17700kr c17700kr = C17700kr.A00;
                C24750yX.A0G(c17700kr, 0);
                c46092Lpy.A02 = c17700kr;
                C99434ki c99434ki = ng9.A0J;
                String str = ng9.A07.A03.A03;
                NMS.A02(EnumC99524kr.A06, (EnumC46598MHg) this.A03, c99434ki, (BTK) this.A02, C0RG.A00, str, null, AbstractC48419N4h.A00((CardDetails) this.A01), false);
                liveData = (LiveData) this.A04;
                npoA03 = NPO.A02(boolA0K);
            } else if (NPO.A05(npo) || C18O.A1Y(npo.A01, false)) {
                NG9 ng92 = (NG9) this.A00;
                C99434ki c99434ki2 = ng92.A0J;
                String str2 = ng92.A07.A03.A03;
                EnumC99524kr enumC99524kr = EnumC99524kr.A06;
                List listA00 = AbstractC48419N4h.A00((CardDetails) this.A01);
                Throwable th = npo.A02;
                NMS.A00(enumC99524kr, (EnumC46598MHg) this.A03, c99434ki2, (BTK) this.A02, null, null, C0RG.A00, str2, null, th != null ? th.getMessage() : null, listA00);
                liveData = (LiveData) this.A04;
                npoA03 = NPO.A03(null, th);
            }
            liveData.postValue(npoA03);
        }
        return C0Es.A00;
    }
}
