package p000X;

import androidx.lifecycle.ViewModelKt;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* renamed from: X.Dgl, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28786Dgl implements Runnable {
    public static final String __redex_internal_original_name = "SelectAvatarImageFragment$onImageValidated$1";
    public final /* synthetic */ B5Y A00;
    public final /* synthetic */ String A01;
    public final /* synthetic */ String A02;

    public RunnableC28786Dgl(B5Y b5y, String str, String str2) {
        this.A00 = b5y;
        this.A01 = str;
        this.A02 = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B5Y b5y = this.A00;
        AbstractC27651CzM abstractC27651CzM = b5y.A03;
        if (abstractC27651CzM != null) {
            String str = this.A01;
            String str2 = this.A02;
            AiBotCreationViewModel aiBotCreationViewModel = ((C0C) abstractC27651CzM).A0A;
            if (aiBotCreationViewModel != null) {
                AbstractC42681u7.A02(null, null, new C29022Dlk(aiBotCreationViewModel, str, str2, (InterfaceC09350Kg) null, 3), ViewModelKt.getViewModelScope(aiBotCreationViewModel), 3);
            }
        }
        AbstractC27651CzM abstractC27651CzM2 = b5y.A03;
        if (abstractC27651CzM2 != null) {
            abstractC27651CzM2.A0H(EnumC25960CLg.A02, null, C29693Dwm.A02(b5y, 32), C29693Dwm.A02(b5y, 33));
        }
    }
}
