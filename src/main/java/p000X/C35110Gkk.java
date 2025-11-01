package p000X;

import com.facebook.messaging.extensions.common.ExtensionParams;
import java.util.HashMap;

/* renamed from: X.Gkk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35110Gkk implements InterfaceC36288HMo {
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ InterfaceC36288HMo A01;
    public final /* synthetic */ C136426aV A02;
    public final /* synthetic */ C135466Wr A03;

    public C35110Gkk(C0X0 c0x0, InterfaceC36288HMo interfaceC36288HMo, C136426aV c136426aV, C135466Wr c135466Wr) {
        this.A02 = c136426aV;
        this.A03 = c135466Wr;
        this.A00 = c0x0;
        this.A01 = interfaceC36288HMo;
    }

    @Override // p000X.InterfaceC36288HMo
    public void onSuccess() {
        String str;
        C136426aV c136426aV = this.A02;
        ExtensionParams extensionParamsA1X = c136426aV.A1X();
        C135476Ws c135476Ws = this.A03.A06;
        EnumC32538FOo enumC32538FOo = extensionParamsA1X.A06;
        HashMap mapA0w = AnonymousClass001.A0w();
        String str2 = enumC32538FOo != null ? enumC32538FOo._name : null;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        mapA0w.put("type", str2);
        C135476Ws.A00(c135476Ws, "messenger_mini_app_dismissed", mapA0w);
        C1SJ c1sj = c135476Ws.A00;
        if (enumC32538FOo != null && (str = enumC32538FOo._name) != null) {
            str3 = str;
        }
        c1sj.A0F(str3, null);
        C0A7 c0a7A0F = ECF.A0F(this.A00);
        c0a7A0F.A0L(c136426aV);
        c0a7A0F.A07();
        InterfaceC36288HMo interfaceC36288HMo = this.A01;
        if (interfaceC36288HMo != null) {
            interfaceC36288HMo.onSuccess();
        }
    }
}
