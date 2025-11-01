package com.facebook.messaging.emoji;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.p116ui.emoji.model.BasicEmoji;
import p000X.AbstractC22352AkD;
import p000X.AnonymousClass066;
import p000X.C0DX;
import p000X.C1C7;
import p000X.C201289gp;
import p000X.C272118f;
import p000X.C2IP;
import p000X.C37522HsH;
import p000X.C40613JLe;
import p000X.C56642gE;
import p000X.ECF;
import p000X.ECJ;
import p000X.InterfaceC77103i2;

/* loaded from: classes8.dex */
public class MessengerEmojiColorPickerFragment extends SlidingSheetDialogFragment {
    public FbUserSession A00;
    public InterfaceC77103i2 A01;
    public C201289gp A02;
    public MessengerEmojiColorPickerView A03;

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int iA02 = C0DX.A02(-928500292);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A00 = fbUserSessionA09;
        this.A02 = (C201289gp) C1C7.A04(fbUserSessionA09, 69490);
        this.A01 = (InterfaceC77103i2) C272118f.A01(66287);
        C0DX.A08(-1264053133, iA02);
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1436790403);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0424);
        C0DX.A08(-1994349699, iA02);
        return viewA0C;
    }

    @Override // com.facebook.messaging.widget.dialog.SlidingSheetDialogFragment, p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MessengerEmojiColorPickerView messengerEmojiColorPickerView = (MessengerEmojiColorPickerView) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b078e);
        this.A03 = messengerEmojiColorPickerView;
        AnonymousClass066.A00(this.A00);
        C201289gp c201289gp = this.A02;
        AnonymousClass066.A00(c201289gp);
        int iA00 = c201289gp.A00();
        BasicEmoji basicEmojiA03 = null;
        if (iA00 != -1) {
            basicEmojiA03 = C2IP.A03((C2IP) messengerEmojiColorPickerView.A03, C56642gE.A02(128077, iA00));
        }
        C37522HsH c37522HsH = messengerEmojiColorPickerView.A01;
        c37522HsH.A04 = basicEmojiA03;
        c37522HsH.A07();
        this.A03.A02 = new C40613JLe(this);
    }
}
