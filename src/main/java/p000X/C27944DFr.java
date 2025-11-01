package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.MenuItem;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.memories.appsettingsui.MemoriesAppSettingsActivity;
import com.facebook.messaging.memories.model.MemoryViewModel;
import com.facebook.messaging.memories.viewer.MemoryViewerHideBottomSheetFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.viewer.progressindicator.MontageProgressIndicatorView;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;

/* renamed from: X.DFr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27944DFr implements InterfaceC44202Ksk {

    /* renamed from: $t */
    public final int f1203$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;

    public C27944DFr(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.f1203$t = i;
        this.A00 = obj;
        this.A01 = obj3;
        this.A02 = obj2;
        this.A03 = obj4;
        this.A04 = obj5;
    }

    @Override // p000X.InterfaceC44202Ksk
    public final boolean onMenuItemClick(MenuItem menuItem) {
        String str;
        if (this.f1203$t != 0) {
            Context context = (Context) this.A00;
            FbUserSession fbUserSession = (FbUserSession) this.A01;
            C0X0 c0x0 = (C0X0) this.A02;
            ThreadKey threadKey = (ThreadKey) this.A03;
            ThreadSummary threadSummary = (ThreadSummary) this.A04;
            if (menuItem == null || menuItem.getItemId() != R.id._name_removed__res_0x7f0b12ec) {
                return false;
            }
            if (threadSummary == null) {
                ((C5Rw) C273318u.A05(context, 99300)).A02(threadKey).A03(new DLx(6, context, c0x0, fbUserSession));
            } else {
                GFI.A01(context, c0x0, fbUserSession, threadSummary);
            }
            return true;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 0) {
            ((D9D) this.A02).A04((MemoryViewModel) this.A03);
            return true;
        }
        if (itemId == 1) {
            D9D d9d = (D9D) this.A02;
            View view = d9d.A01;
            str = "view";
            if (view != null) {
                Intent intentA0E = C18N.A0E(view.getContext(), MemoriesAppSettingsActivity.class);
                View view2 = d9d.A01;
                if (view2 != null) {
                    AbstractC10200Or.A09(view2.getContext(), intentA0E);
                    return true;
                }
            }
        } else {
            if (itemId != 2) {
                return false;
            }
            D9D d9d2 = (D9D) this.A02;
            FbUserSession fbUserSession2 = (FbUserSession) this.A01;
            Context context2 = (Context) this.A00;
            MigColorScheme migColorScheme = ((CTQ) this.A04).A02;
            MemoryViewModel memoryViewModel = (MemoryViewModel) this.A03;
            C24750yX.A0G(context2, 1);
            C24750yX.A0G(migColorScheme, 2);
            MontageProgressIndicatorView montageProgressIndicatorView = d9d2.A08;
            if (montageProgressIndicatorView != null) {
                montageProgressIndicatorView.A01();
            }
            String str2 = memoryViewModel.A0E;
            if (str2 == null) {
                return true;
            }
            C27337Csw c27337Csw = new C27337Csw(context2, fbUserSession2, memoryViewModel, d9d2, migColorScheme, str2);
            CHG chg = MigBottomSheetDialogFragment.A00;
            C0X0 c0x02 = d9d2.A02;
            if (c0x02 != null) {
                if (!C0A8.A01(c0x02)) {
                    return true;
                }
                MemoryViewerHideBottomSheetFragment memoryViewerHideBottomSheetFragment = new MemoryViewerHideBottomSheetFragment();
                memoryViewerHideBottomSheetFragment.A00 = c27337Csw;
                memoryViewerHideBottomSheetFragment.A0x(c0x02, "MemoryViewerHideBottomSheetFragment");
                return true;
            }
            str = "fragmentManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
