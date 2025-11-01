package p000X;

import android.os.Bundle;
import android.text.style.ClickableSpan;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.whatsappupsell.contextmenu.PhoneNumberContextMenuArgs;
import com.facebook.messaging.msys.thread.whatsappupsell.contextmenu.PhoneNumberContextMenuFragment;
import com.facebook.xapp.messaging.threadview.model.xma.citations.AISearchSource;
import com.facebook.xapp.messaging.xma.event.OnXmaCtaClicked;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.99b */
/* loaded from: classes5.dex */
public abstract class AbstractC1930899b extends ClickableSpan {
    public void A00(View view, MotionEvent motionEvent) {
        if (!(this instanceof C9WE)) {
            C9WF c9wf = (C9WF) this;
            if (motionEvent.getAction() == 1) {
                InterfaceC164647mX interfaceC164647mX = c9wf.A00;
                if (interfaceC164647mX instanceof C113955Wf) {
                    C9X7 c9x7 = c9wf.A02;
                    Map map = C9X7.A08;
                    if (C18N.A1X((C4A5) C273418w.A0D(c9x7.A02), 72341104829798929L)) {
                        OnXmaCtaClicked.A00(new C130906Du(null, null, EnumC125845w6.A0B, null, null, "cta"), c9x7.A06, (C113955Wf) interfaceC164647mX, null);
                    }
                }
                C9X7 c9x72 = c9wf.A02;
                Map map2 = C9X7.A08;
                InterfaceC22034AeW interfaceC22034AeW = c9x72.A05;
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                ThreadKey threadKey = c9x72.A03;
                AISearchSource aISearchSource = c9wf.A01;
                String strA05 = C6EI.A05(interfaceC164647mX);
                String str = ((AbstractC187088rA) interfaceC164647mX).A05.A06;
                C24750yX.A0C(str);
                interfaceC22034AeW.But(threadKey, aISearchSource, strA05, str, rawX, rawY);
                return;
            }
            return;
        }
        C9WE c9we = (C9WE) this;
        if (motionEvent.getAction() == 1) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            C206909rf c206909rf = c9we.A00;
            float f = iArr[0];
            float f2 = iArr[1];
            int height = view.getHeight();
            String str2 = c9we.A01;
            C24750yX.A0G(str2, 3);
            C0X0 c0x0BjJ = c206909rf.A01.BjJ();
            if (c0x0BjJ != null) {
                ThreadKey threadKey2 = c206909rf.A00;
                PhoneNumberContextMenuFragment phoneNumberContextMenuFragment = new PhoneNumberContextMenuFragment();
                PhoneNumberContextMenuArgs phoneNumberContextMenuArgs = new PhoneNumberContextMenuArgs();
                phoneNumberContextMenuArgs.A01 = str2;
                phoneNumberContextMenuArgs.A00 = threadKey2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                phoneNumberContextMenuFragment.setArguments(AbstractC071909t.A00(AbstractC93754aD.A1b("PhoneNumberContextMenuFragment.arg_phone_number_context_menu", phoneNumberContextMenuArgs)));
                int iA01 = C09670Ly.A01(f);
                Integer numValueOf = Integer.valueOf(iA01);
                int iA012 = C09670Ly.A01(f2);
                Bundle bundle = phoneNumberContextMenuFragment.mArguments;
                if (bundle == null) {
                    bundle = new Bundle(0);
                }
                if (numValueOf != null) {
                    bundle.putInt(AbstractC22351AkC.A00(231), iA01);
                }
                bundle.putInt(AbstractC22351AkC.A00(232), iA012);
                bundle.putInt("AbstractContextMenuFragment.arg_view_height_px", height);
                phoneNumberContextMenuFragment.setArguments(bundle);
                phoneNumberContextMenuFragment.A0x(c0x0BjJ, "PhoneNumberContextMenuFragment_tag");
            }
        }
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(View view) {
    }
}
