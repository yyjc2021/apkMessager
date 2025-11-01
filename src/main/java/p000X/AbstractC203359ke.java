package p000X;

import android.os.Bundle;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.wellbeing.harmfulcontent.forward.friction.bottomsheet.ForwardFrictionBottomSheetFragment;

/* renamed from: X.9ke, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC203359ke {
    public static final void A00(C0X0 c0x0, InterfaceC22305AjS interfaceC22305AjS, ThreadKey threadKey, InterfaceC22005Ae2 interfaceC22005Ae2) {
        String strA0t;
        String strA0t2;
        C138736ef c138736efAyI;
        C118275hO c118275hOAzx;
        C24750yX.A0G(c0x0, 0);
        C58462jc c58462jcA0x = (interfaceC22305AjS == null || (c118275hOAzx = interfaceC22305AjS.Azx()) == null) ? null : c118275hOAzx.A0x();
        if (c58462jcA0x != null) {
            strA0t = c58462jcA0x.A0t(-1342911918);
            strA0t2 = c58462jcA0x.A0t(-1342710015);
        } else {
            strA0t = null;
            strA0t2 = null;
        }
        Integer numA00 = (interfaceC22305AjS == null || (c138736efAyI = interfaceC22305AjS.AyI()) == null) ? null : AbstractC203399ki.A00(c138736efAyI);
        ForwardFrictionBottomSheetFragment forwardFrictionBottomSheetFragment = new ForwardFrictionBottomSheetFragment();
        forwardFrictionBottomSheetFragment.A03 = interfaceC22005Ae2;
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("INFORM_TREATMENT_NAME", strA0t);
        bundleA0G.putString("INFORM_TREATMENT_TYPE", strA0t2);
        bundleA0G.putString("INFORM_TREATMENT_MEDIA_TYPE", numA00 != null ? 1 - numA00.intValue() != 0 ? "PHOTO" : "VIDEO" : "");
        bundleA0G.putString("MESSAGE_THREAD_TYPE", String.valueOf(threadKey != null ? AbstractC156197Uf.A00(threadKey) : null));
        forwardFrictionBottomSheetFragment.setArguments(bundleA0G);
        forwardFrictionBottomSheetFragment.A0x(c0x0, "FORWARD_FRICTION");
    }
}
