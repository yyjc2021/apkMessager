package p000X;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.translation.nux.bottomsheetnux.TranslationNuxFragment;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* loaded from: classes5.dex */
public final class A7t implements View.OnClickListener {

    /* renamed from: $t */
    public final int f731$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public A7t(int i, Object obj, Object obj2, Object obj3) {
        this.f731$t = i;
        this.A02 = obj3;
        this.A01 = obj;
        this.A00 = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        switch (this.f731$t) {
            case 0:
                iA05 = C0DX.A05(1564315577);
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                ((C208309uk) AbstractC272018e.A05(67857)).A00((Context) this.A01, (C0X0) this.A00, fbUserSession, "ADMIN_TEXT");
                i = -612272523;
                break;
            case 1:
                iA05 = C0DX.A05(768656339);
                C44827L7j.A02((Context) this.A01, (C0X0) this.A00, null, AbstractC76803hP.A06(), AbstractC165607oQ.A0D("com.bloks.www.beast.faq.resolution.signal").A00(), C18N.A08(C1CO.A08(), 36599684071953500L), 48);
                i = -999297970;
                break;
            case 2:
                iA05 = C0DX.A05(-399109768);
                Context context = (Context) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A02;
                AbstractC202769jY.A00(C9ZY.VIEW_PROFILE, threadKey);
                Intent intentPutExtra = AbstractC93744aC.A04(new Intent().setAction("com.facebook.orca.notify.SECURE_VIEW"), "fb-messenger-sametask://threadsettings").putExtra("thread_key_for_settings", threadKey);
                C24750yX.A0C(intentPutExtra);
                AbstractC10200Or.A09(context, intentPutExtra);
                i = 968888272;
                break;
            case 3:
                iA05 = C0DX.A05(-1206104131);
                ((C140926iV) this.A02).A0M(((C208989wW) this.A00).A00, AbstractC93734aB.A0H("https://www.facebook.com/help/messenger-app/719578818758231/?help/ref=uf_share"), (FbUserSession) this.A01, "NullStateCallToActionRenderHelper.addPublicInfoSpanToLegalDisclaimer");
                i = 1165268537;
                break;
            case 4:
                iA05 = C0DX.A05(581377028);
                ThreadKey threadKey2 = (ThreadKey) this.A00;
                if (threadKey2 != null) {
                    BaseMigBottomSheetDialogFragment baseMigBottomSheetDialogFragment = (BaseMigBottomSheetDialogFragment) this.A02;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    FbUserSession fbUserSession2 = baseMigBottomSheetDialogFragment.fbUserSession;
                    C24750yX.A0G(fbUserSession2, 0);
                    A2F.A00(fbUserSession2, threadKey2, C0RG.A04);
                }
                TranslationNuxFragment translationNuxFragment = (TranslationNuxFragment) this.A02;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                C207649tL c207649tL = translationNuxFragment.A01;
                if (c207649tL != null) {
                    C21199ACd.A00(c207649tL.A00, c207649tL.A01, c207649tL.A03);
                    C209009wY c209009wY = c207649tL.A02;
                    C28051Cd c28051CdA00 = ((C29071Hm) C273418w.A0D(c209009wY.A02)).A00("translation_bottom_sheet_nux_in_e2ee_impression_count");
                    C0M4 c0m4 = c209009wY.A00.A00;
                    int iAtr = C18N.A0R(c0m4).Atr(c28051CdA00, 0) + 1;
                    C48c c48cA0U = C18P.A0U(c0m4);
                    c48cA0U.Ck8(c28051CdA00, iAtr);
                    c48cA0U.commit();
                }
                translationNuxFragment.A0z();
                i = 229800084;
                break;
            default:
                iA05 = C0DX.A05(-239933760);
                Message message = (Message) this.A02;
                if (message != null) {
                    ((C5w7) C272118f.A01(66024)).A0K((Context) this.A00, (FbUserSession) this.A01, message, EnumC125845w6.A0M.toString());
                }
                i = -1387653334;
                break;
        }
        C0DX.A0B(i, iA05);
    }
}
