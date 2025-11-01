package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.ComponentTree;
import com.facebook.litho.LithoView;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.p116ui.emoji.model.Emoji;

/* loaded from: classes6.dex */
public final class DMC implements E7X {

    /* renamed from: $t */
    public final int f1249$t;
    public final Object A00;
    public final Object A01;

    public DMC(Object obj, Object obj2, int i) {
        this.f1249$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.E7X
    public void C2l(CL1 cl1, Emoji emoji, String str, boolean z) {
        C41681s6 c41681s6;
        if (this.f1249$t != 0) {
            C24750yX.A0G(emoji, 0);
            C23110AxH c23110AxH = (C23110AxH) ((MsgrQuicksnapAudiencePickerFragment) this.A01).A09.getValue();
            String strA00 = emoji.A00();
            C24750yX.A0G(strA00, 0);
            C0WC c0wc = c23110AxH.A0E;
            BSW bsw = (BSW) c0wc.getValue();
            BSW.A01(bsw, AbstractC22354AkF.A0t(C23110AxH.A01(c23110AxH, strA00, null, 2) ? 1 : 0), strA00, bsw.A03, c0wc);
            AbstractC22352AkD.A1Q(this.A00);
            return;
        }
        C24750yX.A0G(emoji, 0);
        B53 b53 = (B53) this.A01;
        MagicWordsViewData magicWordsViewData = b53.A04;
        String str2 = "magicWordsViewData";
        if (magicWordsViewData != null) {
            if (!emoji.equals(magicWordsViewData.A0I)) {
                C190488y4 c190488y4 = (C190488y4) C273418w.A0D(b53.A0B);
                FbUserSession fbUserSession = b53.A02;
                if (fbUserSession == null) {
                    str2 = "fbUserSession";
                } else {
                    Bundle bundle = b53.mArguments;
                    if (bundle == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ThreadKey threadKeyA0T = AbstractC22355AkG.A0T(bundle);
                    Bundle bundle2 = b53.mArguments;
                    if (bundle2 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c190488y4.A03(fbUserSession, threadKeyA0T, 0, bundle2.getString("entry_point_key"));
                    MagicWordsViewData magicWordsViewData2 = b53.A04;
                    if (magicWordsViewData2 != null) {
                        magicWordsViewData2.A0I = emoji;
                        magicWordsViewData2.A00 = 0;
                        LithoView lithoView = b53.A03;
                        if (lithoView == null) {
                            str2 = "lithoView";
                        } else {
                            ComponentTree componentTree = lithoView.A00;
                            if (componentTree != null && (c41681s6 = componentTree.A0V) != null) {
                                C57162hE c57162hE = b53.A0D;
                                C24750yX.A0G(c57162hE, 1);
                                C52052Sj eventTrigger = C1GB.getEventTrigger(c41681s6, -2024464949, c57162hE);
                                if (eventTrigger != null) {
                                    C26825CkA c26825CkA = new C26825CkA();
                                    c26825CkA.A00 = emoji;
                                    AbstractC22352AkD.A1J(eventTrigger, c26825CkA);
                                }
                            }
                        }
                    }
                }
            }
            AbstractC22352AkD.A1Q((Fragment) this.A00);
            return;
        }
        C24750yX.A0O(str2);
        throw C0RU.createAndThrow();
    }
}
