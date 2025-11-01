package p000X;

import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import kotlin.jvm.functions.Function1;

/* renamed from: X.8qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C186818qf extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f465$t;
    public final Object A00;
    public final String A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C186818qf(String str, Object obj, int i) {
        super(1);
        this.f465$t = i;
        this.A00 = obj;
        this.A01 = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        int i;
        if (this.f465$t != 0) {
            C189608wU c189608wU = (C189608wU) obj;
            C24750yX.A0G(c189608wU, 0);
            C02M.A05("SubscriptionInitializerV3.selectModel", 1366039271);
            try {
                C02M.A05("SubscriptionInitializerV3.selectModel", -597601749);
                try {
                    C06A c06a = c189608wU.A04;
                    c06a.put(CallModel.class, null);
                    C02M.A00(1900476325);
                    C02M.A00(-117531368);
                    C02M.A05("SubscriptionInitializerV3.selectModel", -1559163582);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectModel", 682989382);
                        try {
                            c06a.put(State.class, null);
                            C02M.A00(-1191039206);
                            C02M.A00(-494588107);
                            final C185578o2 c185578o2 = (C185578o2) this.A00;
                            final String str = this.A01;
                            C8US c8us = new C8US() { // from class: X.8o8
                                @Override // p000X.C8US
                                public final void BUh(C80023nd c80023nd) {
                                    C24750yX.A0G(c80023nd, 0);
                                    c185578o2.A0Q.invoke(str, c80023nd);
                                }
                            };
                            if (c189608wU.A00 != null) {
                                throw AbstractC165607oQ.A10();
                            }
                            c189608wU.A00 = c8us;
                        } catch (Throwable th) {
                            C02M.A00(-1020108529);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        i = 2110894940;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th3) {
                    C02M.A00(2027650030);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
                i = 637874545;
            }
        } else {
            String str2 = ((ImageAttachmentData) this.A00).A0D;
            if (C24750yX.areEqual(str2, EnumC118355hZ.A02.value) || C24750yX.areEqual(str2, EnumC118355hZ.A08.value)) {
                AbstractC204039mO.A00("PhotoComponentSpec", AnonymousClass001.A1S(this.A01));
            }
        }
        return C0Es.A00;
    }
}
