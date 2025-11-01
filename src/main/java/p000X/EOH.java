package p000X;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.blocking.ManageBlockingParam;
import com.facebook.messaging.contactacquisition.GmailAcquisitionBottomSheetDialogFragment;
import com.facebook.messaging.users.displayname.ChangeDisplayNameSettingsFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* loaded from: classes7.dex */
public final class EOH extends ClickableSpan {

    /* renamed from: $t */
    public final int f1701$t;
    public final Object A00;
    public final Object A01;

    public EOH(Object obj, Object obj2, int i) {
        this.f1701$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) throws NumberFormatException {
        switch (this.f1701$t) {
            case 0:
                GmailAcquisitionBottomSheetDialogFragment gmailAcquisitionBottomSheetDialogFragment = (GmailAcquisitionBottomSheetDialogFragment) this.A01;
                C140926iV c140926iV = (C140926iV) gmailAcquisitionBottomSheetDialogFragment.A05.get();
                FbUserSession fbUserSession = gmailAcquisitionBottomSheetDialogFragment.A02;
                AnonymousClass066.A00(fbUserSession);
                c140926iV.A0M(gmailAcquisitionBottomSheetDialogFragment.getContext(), AbstractC93734aB.A0H("https://www.facebook.com/help/297947214257999?ref=m4a_gmail_acquisition"), fbUserSession, "GmailAcquisitionBottomSheetDialogFragment.onLearnMore");
                return;
            case 1:
                ((C31921Evn) this.A01).A03.CPR(AbstractC480329m.A00((InterfaceC881248q) this.A00));
                return;
            case 2:
            case 4:
            default:
                G1C g1c = (G1C) this.A00;
                ManageBlockingParam manageBlockingParam = (ManageBlockingParam) this.A01;
                C24750yX.A0F(manageBlockingParam);
                g1c.A00.CDh(manageBlockingParam);
                return;
            case 3:
                G1C g1c2 = (G1C) this.A01;
                g1c2.A00.Buu(null, null, (C181488gO) this.A00);
                return;
            case 5:
                ChangeDisplayNameSettingsFragment changeDisplayNameSettingsFragment = (ChangeDisplayNameSettingsFragment) this.A01;
                GPW gpw = changeDisplayNameSettingsFragment.A07;
                if (gpw == null) {
                    C24750yX.A0O("editProfileLogger");
                    throw C0RU.createAndThrow();
                }
                GPW.A01(gpw, "edit_name_learn_more_clicked");
                ((C06I) C273418w.A0D(changeDisplayNameSettingsFragment.A0D)).A03().A0B(changeDisplayNameSettingsFragment.requireContext(), C18Q.A07("https://www.facebook.com/help/112146705538576"));
                return;
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        int iAwF;
        switch (this.f1701$t) {
            case 0:
                iAwF = ((MigColorScheme) this.A00).AwF();
                break;
            case 1:
                C24750yX.A0G(textPaint, 0);
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                return;
            case 2:
            case 3:
            case 4:
            default:
                super.updateDrawState(textPaint);
                return;
            case 5:
                C24750yX.A0G(textPaint, 0);
                iAwF = AnonymousClass001.A01(this.A00);
                break;
        }
        textPaint.setColor(iAwF);
    }
}
