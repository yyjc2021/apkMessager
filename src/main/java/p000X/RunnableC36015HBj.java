package p000X;

import com.facebook.litho.LithoView;
import com.facebook.messaging.blocking.GroupCreateAskToUnblockDialog;
import com.facebook.user.model.User;

/* renamed from: X.HBj, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36015HBj implements Runnable {
    public static final String __redex_internal_original_name = "GroupCreateAskToUnblockDialog$3";
    public final /* synthetic */ C34820Gfu A00;
    public final /* synthetic */ GroupCreateAskToUnblockDialog A01;

    public RunnableC36015HBj(C34820Gfu c34820Gfu, GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog) {
        this.A01 = groupCreateAskToUnblockDialog;
        this.A00 = c34820Gfu;
    }

    @Override // java.lang.Runnable
    public void run() {
        User user;
        LithoView lithoView;
        Runnable runnable;
        this.A00.DDQ();
        GroupCreateAskToUnblockDialog groupCreateAskToUnblockDialog = this.A01;
        InterfaceC36272HLy interfaceC36272HLy = groupCreateAskToUnblockDialog.A02;
        if (interfaceC36272HLy == null || (user = groupCreateAskToUnblockDialog.A03) == null) {
            return;
        }
        C35002Giu c35002Giu = (C35002Giu) interfaceC36272HLy;
        switch (c35002Giu.f1840$t) {
            case 0:
                EVq.A06((EVq) ((C35067Gjy) c35002Giu.A00).A00, user);
                return;
            case 1:
                H8T h8t = (H8T) c35002Giu.A00;
                F2j f2j = (F2j) h8t.A02;
                F2j.A09(f2j, user, h8t.A00, h8t.A01);
                F2j.A0B(f2j, f2j.A0C, true);
                lithoView = f2j.A04;
                runnable = f2j.A0Y;
                break;
            case 2:
                F2m f2m = (F2m) c35002Giu.A00;
                F2m.A0K(f2m, user);
                F2m.A0N(f2m, f2m.A0P, true);
                lithoView = f2m.A0E;
                runnable = f2m.A19;
                break;
            default:
                ED8 ed8 = (ED8) c35002Giu.A00;
                C30607EVz.A0I((C30607EVz) ed8.A00, (User) ed8.A01);
                return;
        }
        lithoView.post(runnable);
    }
}
