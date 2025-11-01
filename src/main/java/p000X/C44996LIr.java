package p000X;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.messaging.communitymessaging.model.CommunityExtraData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.orca.R$color.C01872;
import com.facebook.quicksilver.webviewservice.QuicksilverSandboxConsentBottomSheetActivity;

/* renamed from: X.LIr */
/* loaded from: classes9.dex */
public final class C44996LIr extends ClickableSpan {

    /* renamed from: $t */
    public final int f2710$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public C44996LIr(Object obj, Object obj2, String str, int i) {
        this.f2710$t = i;
        this.A00 = obj2;
        this.A02 = str;
        this.A01 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        N0K n0k;
        String str;
        Object obj;
        switch (this.f2710$t) {
            case 0:
                C24750yX.A0G(view, 0);
                ThreadKey threadKey = (ThreadKey) this.A01;
                String str2 = this.A02;
                long jA0w = threadKey.A0w();
                InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
                C27797D4s c27797D4s = new C27797D4s();
                c27797D4s.A02(new CommunityExtraData(null, null, false, null, null, null, str2, null, jA0w));
                EVl.A0O.A00(interfaceC875145mA00, threadKey, c27797D4s.A01());
                return;
            case 1:
                String str3 = this.A02;
                if (str3 != null) {
                    QuicksilverSandboxConsentBottomSheetActivity quicksilverSandboxConsentBottomSheetActivity = (QuicksilverSandboxConsentBottomSheetActivity) this.A00;
                    Handler handler = quicksilverSandboxConsentBottomSheetActivity.A00;
                    if (handler != null) {
                        handler.removeCallbacksAndMessages(null);
                    }
                    Intent intentA0C = AbstractC93734aB.A0C();
                    AbstractC36436HSr.A12(intentA0C, str3);
                    AbstractC36435HSq.A10(quicksilverSandboxConsentBottomSheetActivity.A0M).A02().A0B(quicksilverSandboxConsentBottomSheetActivity.getBaseContext(), intentA0C);
                    n0k = quicksilverSandboxConsentBottomSheetActivity.A0N;
                    str = "click";
                    obj = this.A01;
                    break;
                } else {
                    return;
                }
            default:
                String str4 = this.A02;
                if (str4 != null) {
                    Intent intentA0C2 = AbstractC93734aB.A0C();
                    AbstractC36436HSr.A12(intentA0C2, str4);
                    NFY nfy = (NFY) this.A01;
                    ((C06I) C273418w.A0D(nfy.A0C)).A02().A0B(AbstractC41929Jru.A01(nfy.A01), intentA0C2);
                    n0k = nfy.A0E;
                    str = "click";
                    obj = this.A00;
                    break;
                } else {
                    return;
                }
        }
        n0k.A00((EnumC46648MKa) obj, str);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        Context contextA01;
        switch (this.f2710$t) {
            case 0:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 1:
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                contextA01 = (Context) this.A00;
                break;
            default:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                contextA01 = AbstractC41929Jru.A01(((NFY) this.A01).A01);
                break;
        }
        textPaint.setColor(contextA01.getColor(C01872._name_removed__res_0x7f18036a));
    }
}
