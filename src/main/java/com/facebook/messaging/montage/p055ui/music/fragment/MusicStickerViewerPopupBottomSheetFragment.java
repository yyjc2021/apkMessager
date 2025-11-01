package com.facebook.messaging.montage.p055ui.music.fragment;

import android.os.Bundle;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.montage.p055ui.music.uistate.MusicStickerViewerPopupUiState;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import p000X.AbstractC22352AkD;
import p000X.AbstractC22354AkF;
import p000X.AbstractC93734aB;
import p000X.AnonymousClass016;
import p000X.C08O;
import p000X.C0DX;
import p000X.C0K4;
import p000X.C0RG;
import p000X.C0WC;
import p000X.C22380Akg;
import p000X.C22387Akn;
import p000X.C23095Ax1;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C29096Dn5;
import p000X.C29097Dn6;
import p000X.C29691Dwk;

/* loaded from: classes6.dex */
public final class MusicStickerViewerPopupBottomSheetFragment extends BaseMigBottomSheetDialogFragment {
    public final C273418w A00;
    public final C0K4 A01;
    public final C0K4 A02;
    public final C0K4 A03;

    public MusicStickerViewerPopupBottomSheetFragment() {
        C22387Akn c22387Akn = new C22387Akn(this, 14);
        Integer num = C0RG.A0C;
        C0K4 c0k4A00 = C22387Akn.A00(num, c22387Akn, 15);
        C08O c08oA1G = AbstractC93734aB.A1G(C23095Ax1.class);
        this.A02 = AbstractC22352AkD.A0C(new C22387Akn(c0k4A00, 16), C29691Dwk.A01(this, c0k4A00, 48), C29691Dwk.A01(c0k4A00, null, 47), c08oA1G);
        this.A01 = AnonymousClass016.A00(num, new C29096Dn5(this));
        this.A03 = AnonymousClass016.A00(num, new C29097Dn6(this));
        this.A00 = C273318u.A00(101122);
    }

    @Override // com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(532897980);
        super.onCreate(bundle);
        C23095Ax1 c23095Ax1 = (C23095Ax1) this.A02.getValue();
        FbUserSession fbUserSession = this.fbUserSession;
        MontageMusicSticker montageMusicSticker = (MontageMusicSticker) this.A01.getValue();
        C24750yX.A0I(fbUserSession, montageMusicSticker);
        if (c23095Ax1.A00 == null) {
            c23095Ax1.A00 = fbUserSession;
            C22380Akg.A09(montageMusicSticker, c23095Ax1, ViewModelKt.getViewModelScope(c23095Ax1), 23);
            C0WC c0wc = c23095Ax1.A03;
            String str = montageMusicSticker.A0A;
            C24750yX.A0C(str);
            String str2 = montageMusicSticker.A07;
            C24750yX.A0C(str2);
            String str3 = montageMusicSticker.A06;
            C24750yX.A0C(str3);
            AbstractC22352AkD.A1W(c0wc, null, new MusicStickerViewerPopupUiState(str, str2, str3, false));
        }
        C0DX.A08(34806089, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1926467807);
        super.onDestroy();
        AbstractC22354AkF.A14(new Bundle(0), this, "fragment_dismissed_request_key");
        C0DX.A08(2057909103, iA02);
    }
}
