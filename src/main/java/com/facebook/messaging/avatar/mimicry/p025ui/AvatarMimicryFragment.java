package com.facebook.messaging.avatar.mimicry.p025ui;

import android.content.Context;
import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.service.model.ModifyThreadParams;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.p116ui.emoji.model.Emoji;
import java.io.Serializable;
import p000X.AbstractC202229ib;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass001;
import p000X.AnonymousClass016;
import p000X.BWS;
import p000X.C03b;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C141576jp;
import p000X.C167887tK;
import p000X.C18M;
import p000X.C18N;
import p000X.C18O;
import p000X.C1C7;
import p000X.C208559vc;
import p000X.C22445All;
import p000X.C24750yX;
import p000X.C26761Cj8;
import p000X.C273418w;
import p000X.C28094DLo;
import p000X.C29253Dpe;
import p000X.C29254Dpf;
import p000X.C29255Dpg;
import p000X.C2PZ;
import p000X.C32899FeL;
import p000X.C41961JsW;
import p000X.C62112rg;
import p000X.C9ZC;
import p000X.DYZ;
import p000X.GRU;
import p000X.HRX;
import p000X.JU8;
import p000X.JYF;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class AvatarMimicryFragment extends MigBottomSheetDialogFragment {
    public final C0K4 A00 = C22445All.A00(this, 14);

    public static final C9ZC A06(AvatarMimicryFragment avatarMimicryFragment) {
        String string;
        Bundle bundle = avatarMimicryFragment.mArguments;
        if (bundle == null || (string = bundle.getString("ArgNuxType")) == null) {
            throw AnonymousClass001.A0O();
        }
        return C9ZC.valueOf(string);
    }

    public static final BWS A0B(AvatarMimicryFragment avatarMimicryFragment) {
        Bundle bundle = avatarMimicryFragment.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("ArgAvatarSticker") : null;
        if (serializable instanceof BWS) {
            return (BWS) serializable;
        }
        return null;
    }

    public static final void A0C(Context context, AvatarMimicryFragment avatarMimicryFragment) {
        ThreadKey threadKeyA0a;
        String str;
        C41961JsW c41961JsW;
        JU8 ju8;
        String str2;
        C9ZC c9zcA06 = A06(avatarMimicryFragment);
        AbstractC202229ib abstractC202229ib = AbstractC202229ib.$redex_init_class;
        int iOrdinal = c9zcA06.ordinal();
        if (iOrdinal == 4) {
            C141576jp c141576jp = (C141576jp) avatarMimicryFragment.A00.getValue();
            Integer num = C0RG.A00;
            C24750yX.A0G(num, 0);
            c141576jp.A00 = num;
            AbstractC22359AkK.A16(context, ((HRX) AbstractC272018e.A05(99865)).B3A(context, ((GRU) AbstractC272018e.A05(99862)).A01, C18N.A0c()));
            return;
        }
        if (iOrdinal != 0) {
            if (iOrdinal == 1 || iOrdinal == 2) {
                c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                ju8 = new JU8();
                str2 = "create_button";
            } else {
                if (iOrdinal != 3) {
                    return;
                }
                c41961JsW = (C41961JsW) AbstractC272018e.A05(132830);
                ju8 = new JU8();
                str2 = "edit_button";
            }
            ju8.A04 = str2;
            ju8.A07 = "messenger_avatar_mimicry";
            c41961JsW.A03(context, new JYF(ju8));
            return;
        }
        Bundle bundle = avatarMimicryFragment.mArguments;
        if (bundle == null || (threadKeyA0a = AbstractC22352AkD.A0a(bundle, "ArgThreadKey")) == null) {
            return;
        }
        if (!threadKeyA0a.A15()) {
            FbUserSession fbUserSession = avatarMimicryFragment.fbUserSession;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            BWS bwsA0B = A0B(avatarMimicryFragment);
            if (bwsA0B == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            ((C32899FeL) C1C7.A02(null, fbUserSession, 100120)).A00(null, new C28094DLo(0), new ModifyThreadParams(C2PZ.A00(threadKeyA0a), new ThreadCustomization(new NicknamesMap(), bwsA0B.instructionKeyId, bwsA0B.emoji.A00()), null, null, null, "promo_link", false, true, false, false), null);
            return;
        }
        AbstractC272018e.A05(164133);
        FbUserSession fbUserSession2 = avatarMimicryFragment.fbUserSession;
        C24750yX.A0G(fbUserSession2, 1);
        DYZ dyz = new DYZ();
        dyz.A00 = fbUserSession2;
        dyz.A02 = threadKeyA0a;
        dyz.A01 = AbstractC93734aB.A0W();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BWS bwsA0B2 = A0B(avatarMimicryFragment);
        Long lA0c = null;
        Emoji emoji = bwsA0B2 != null ? bwsA0B2.emoji : null;
        BWS bwsA0B3 = A0B(avatarMimicryFragment);
        if (bwsA0B3 != null && (str = bwsA0B3.instructionKeyId) != null) {
            lA0c = C18O.A0c(str);
        }
        dyz.Cy3(context, emoji, lA0c);
    }

    public static final void A0D(C9ZC c9zc, AvatarMimicryFragment avatarMimicryFragment, ThreadKey threadKey, BWS bws) {
        C03b c03bA01 = AnonymousClass016.A01(C29255Dpg.A00);
        C03b c03bA012 = AnonymousClass016.A01(C29254Dpf.A00);
        C03b c03bA013 = AnonymousClass016.A01(C29253Dpe.A00);
        AbstractC202229ib abstractC202229ib = AbstractC202229ib.$redex_init_class;
        int iOrdinal = c9zc.ordinal();
        if (iOrdinal == 4) {
            c03bA013.getValue();
            C167887tK.A00(avatarMimicryFragment.fbUserSession, C0RG.A01);
            return;
        }
        if (iOrdinal == 0) {
            if (bws != null) {
                if (threadKey == null || !threadKey.A15()) {
                    ((C208559vc) c03bA012.getValue()).A00(C0RG.A0C, bws.emoji.A00(), bws.instructionKeyName, bws.templateName, "");
                    return;
                } else {
                    ((C208559vc) c03bA012.getValue()).A00(C0RG.A0C, null, null, "", "");
                    return;
                }
            }
            return;
        }
        if (iOrdinal == 1 || iOrdinal == 2) {
            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(((C26761Cj8) c03bA01.getValue()).A00), C18M.A00(1792));
            if (c62112rgA0A.isSampled()) {
                AbstractC93734aB.A1M(c62112rgA0A, "create_avatar_nux");
                c62112rgA0A.A7f("has_avatar", "false");
                c62112rgA0A.A7f("is_sender", "false");
                c62112rgA0A.Beo();
            }
        }
    }
}
