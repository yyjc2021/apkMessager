package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.pins.bottomsheet.PinnedMessagesLongClickBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.Daw */
/* loaded from: classes6.dex */
public final class C28451Daw implements InterfaceC22137AgN {
    public C0X0 A00;
    public EnumC26007CNh A01;
    public ThreadKey A02;

    @Override // p000X.InterfaceC22137AgN
    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
        C186248pg c186248pg = (C186248pg) ((C131016Ek) interfaceC21908AcS).A00.B09(C69M.A00);
        boolean z = false;
        if (c186248pg != null && c186248pg.A00) {
            z = true;
        }
        return !z;
    }

    @Override // p000X.InterfaceC22137AgN
    public void CDX(Context context, MotionEvent motionEvent, View view, FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
        C18O.A1M(fbUserSession, 0, interfaceC21908AcS);
        AbstractC272018e.A05(68055);
        ThreadKey threadKey = this.A02;
        C24750yX.A0G(threadKey, 0);
        if (((threadKey.A15() || threadKey.A1T() || threadKey.A1L()) ? C0RG.A01 : C0RG.A00) == C0RG.A01) {
            CHG chg = MigBottomSheetDialogFragment.A00;
            Bundle bundleA0G = C18N.A0G();
            C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
            String str = ((AbstractC187088rA) c131016Ek.A00).A08;
            bundleA0G.putString("ARG_MESSAGE_ID", str);
            bundleA0G.putParcelable("ARG_THREAD_KEY", threadKey);
            PinnedMessagesLongClickBottomSheet pinnedMessagesLongClickBottomSheet = new PinnedMessagesLongClickBottomSheet();
            pinnedMessagesLongClickBottomSheet.setArguments(bundleA0G);
            pinnedMessagesLongClickBottomSheet.A0x(this.A00, AbstractC165597oP.A00(683));
            view.performHapticFeedback(3);
            ((C27621Cym) AbstractC272018e.A05(83228)).A02(this.A01, threadKey, str, AbstractC22363AkO.A0o(c131016Ek));
        }
    }
}
