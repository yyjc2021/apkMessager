package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.facebook.messaging.extensions.common.ExtensionParams;
import java.util.HashMap;

/* renamed from: X.Gki, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35108Gki implements InterfaceC36288HMo {
    public final /* synthetic */ C135466Wr A00;
    public final /* synthetic */ ExtensionParams A01;

    public C35108Gki(C135466Wr c135466Wr, ExtensionParams extensionParams) {
        this.A01 = extensionParams;
        this.A00 = c135466Wr;
    }

    @Override // p000X.InterfaceC36288HMo
    public void onSuccess() {
        String str;
        ExtensionParams extensionParams = this.A01;
        if (!extensionParams.A0C) {
            C135466Wr c135466Wr = this.A00;
            if (AbstractC31971Xk.A00(c135466Wr.A01)) {
                C135486Wt c135486Wt = c135466Wr.A05;
                if (c135486Wt == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Context context = c135466Wr.A01;
                if (context == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                Intent intentA00 = c135486Wt.A00(context, extensionParams.A07);
                intentA00.putExtra(AbstractC93724aA.A00(1142), extensionParams);
                AbstractC10200Or.A09(c135466Wr.A01, intentA00);
                return;
            }
        }
        C135466Wr c135466Wr2 = this.A00;
        C0X0 c0x0 = c135466Wr2.A02;
        if (c0x0 == null || c0x0.A0B) {
            return;
        }
        C0A7 c0a7A0F = ECF.A0F(c0x0);
        int i = c135466Wr2.A00;
        C29T c29t = C136426aV.A0a;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("params", extensionParams);
        C136426aV c136426aV = new C136426aV();
        c136426aV.setArguments(bundleA0G);
        c0a7A0F.A0T(c136426aV, AbstractC93724aA.A00(1137), i);
        c0a7A0F.A07();
        C135476Ws c135476Ws = c135466Wr2.A06;
        EnumC32538FOo enumC32538FOo = extensionParams.A06;
        HashMap mapA0w = AnonymousClass001.A0w();
        if (enumC32538FOo == null || (str = enumC32538FOo._name) == null) {
            str = "";
        }
        mapA0w.put("type", str);
        C135476Ws.A00(c135476Ws, "messenger_mini_app_opened", mapA0w);
    }
}
