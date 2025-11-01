package p000X;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.mimicry.p025ui.AvatarMimicryFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes6.dex */
public final class D3m {
    public static final void A00(C0X0 c0x0, FbUserSession fbUserSession, C9ZC c9zc, ThreadKey threadKey, BWS bws) {
        C208559vc c208559vc;
        Integer num;
        if (c0x0.A1S() || (c0x0.A0a("AvatarMimicryFragment") instanceof AvatarMimicryFragment)) {
            return;
        }
        CHG chg = MigBottomSheetDialogFragment.A00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(c9zc, 2);
        AvatarMimicryFragment avatarMimicryFragment = new AvatarMimicryFragment();
        Bundle bundleA00 = AbstractC071909t.A00(AbstractC93754aD.A1b("ArgNuxType", c9zc.name()));
        if (bws != null) {
            bundleA00.putSerializable("ArgAvatarSticker", bws);
        }
        if (threadKey != null) {
            bundleA00.putParcelable("ArgThreadKey", threadKey);
        }
        avatarMimicryFragment.setArguments(bundleA00);
        C03b c03bA01 = AnonymousClass016.A01(C29252Dpd.A00);
        C03b c03bA012 = AnonymousClass016.A01(C29251Dpc.A00);
        C03b c03bA013 = AnonymousClass016.A01(C29250Dpb.A00);
        AbstractC202219ia abstractC202219ia = AbstractC202219ia.$redex_init_class;
        int iOrdinal = c9zc.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                c208559vc = (C208559vc) c03bA012.getValue();
                num = C0RG.A00;
                c208559vc.A00(num, null, null, "", "");
            } else if (iOrdinal == 2) {
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C26761Cj8) c03bA01.getValue()).A00), "mimicry_upsell_shown");
                if (c62112rgA0A.isSampled()) {
                    AbstractC93734aB.A1M(c62112rgA0A, "create_avatar_nux");
                    c62112rgA0A.A7f("has_avatar", "false");
                    c62112rgA0A.A7f("is_sender", "false");
                    c62112rgA0A.Beo();
                }
            } else if (iOrdinal == 4) {
                c03bA013.getValue();
                C167887tK.A00(fbUserSession, C0RG.A00);
            }
        } else if (bws != null) {
            if (threadKey == null || !threadKey.A15()) {
                ((C208559vc) c03bA012.getValue()).A00(C0RG.A01, bws.emoji.A00(), bws.instructionKeyName, bws.templateName, "");
            } else {
                c208559vc = (C208559vc) c03bA012.getValue();
                num = C0RG.A01;
                c208559vc.A00(num, null, null, "", "");
            }
        }
        avatarMimicryFragment.A0x(c0x0, "AvatarMimicryFragment");
    }

    public void A01(Context context, C0X0 c0x0, FbUserSession fbUserSession, ThreadKey threadKey, String str) {
        C24750yX.A0G(str, 3);
        ((D4G) AbstractC272018e.A05(82486)).A01(fbUserSession, new C28364DWh(context, c0x0, fbUserSession, this, C9ZC.A05, threadKey), str);
    }
}
