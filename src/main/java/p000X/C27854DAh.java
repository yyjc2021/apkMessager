package p000X;

import android.content.res.Resources;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.nativepagereply.savedreplies.mtv.event.ChangeSavedRepliesModeEvent;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.android.material.textfield.TextInputLayout;
import redex.C$StoreFenceHelper;

/* renamed from: X.DAh, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27854DAh {
    public TextWatcher A00;
    public EditText A01;
    public EditText A02;
    public C0X0 A03;
    public FbUserSession A04;
    public DialogC37896Hzm A05;
    public C273418w A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public C273418w A0A;
    public C41681s6 A0B;
    public LithoView A0C;
    public ThreadKey A0D;
    public MigColorScheme A0E;
    public MediaResource A0F;
    public C4H5 A0G;
    public TextInputLayout A0H;
    public TextInputLayout A0I;
    public Long A0J;
    public boolean A0K;

    public static void A00(C27854DAh c27854DAh) {
        c27854DAh.A0G.ARf(new ChangeSavedRepliesModeEvent(null, C0RG.A00));
        A01(c27854DAh);
    }

    public static final void A01(C27854DAh c27854DAh) {
        DialogC37896Hzm dialogC37896Hzm = c27854DAh.A05;
        if (dialogC37896Hzm != null) {
            if (dialogC37896Hzm.isShowing()) {
                dialogC37896Hzm.dismiss();
            }
            c27854DAh.A05 = null;
        }
    }

    public static final void A02(C27854DAh c27854DAh) {
        C22415AlF c22415AlFA00 = C22415AlF.A00(c27854DAh, 4);
        C22415AlF c22415AlFA002 = C22415AlF.A00(c27854DAh, 5);
        C22415AlF c22415AlFA003 = C22415AlF.A00(c27854DAh, 1);
        C22415AlF c22415AlFA004 = C22415AlF.A00(c27854DAh, 3);
        C22415AlF c22415AlFA005 = C22415AlF.A00(c27854DAh, 2);
        LithoView lithoView = c27854DAh.A0C;
        if (lithoView == null) {
            AbstractC22352AkD.A12();
            throw C0RU.createAndThrow();
        }
        FbUserSession fbUserSession = c27854DAh.A04;
        MigColorScheme migColorScheme = c27854DAh.A0E;
        boolean z = !c27854DAh.A0D.A1P();
        boolean z2 = c27854DAh.A0K;
        C4H5 c4h5 = c27854DAh.A0G;
        MediaResource mediaResource = c27854DAh.A0F;
        C24750yX.A0G(fbUserSession, 1);
        C18O.A1N(migColorScheme, 2, c4h5);
        C24815Bls c24815Bls = new C24815Bls();
        c24815Bls.A00 = fbUserSession;
        c24815Bls.A01 = migColorScheme;
        c24815Bls.A0A = z;
        c24815Bls.A09 = z2;
        c24815Bls.A03 = c4h5;
        c24815Bls.A05 = c22415AlFA00;
        c24815Bls.A07 = c22415AlFA004;
        c24815Bls.A06 = c22415AlFA005;
        c24815Bls.A08 = c22415AlFA002;
        c24815Bls.A04 = c22415AlFA003;
        c24815Bls.A02 = mediaResource;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24815Bls);
    }

    public static final void A03(C27854DAh c27854DAh, String str) {
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(c27854DAh.A0B.A0C, C01942._name_removed__res_0x7f1f04eb);
        dialogC37896Hzm.A04(str);
        dialogC37896Hzm.A03 = 0;
        dialogC37896Hzm.setCancelable(true);
        dialogC37896Hzm.A05(true);
        C5ET.A00(dialogC37896Hzm);
        dialogC37896Hzm.show();
        c27854DAh.A05 = dialogC37896Hzm;
    }

    public static final void A04(C27854DAh c27854DAh, Throwable th) {
        C125865w9 c125865w9 = (C125865w9) C273418w.A0D(c27854DAh.A06);
        GD1 gd1A00 = GRP.A00(c27854DAh.A0B.A0C);
        gd1A00.A00 = c27854DAh.A0E.Ajy();
        gd1A00.A03 = ServiceException.A00(th);
        c125865w9.A02(new GRP(gd1A00));
    }

    public static final boolean A05(C27854DAh c27854DAh) {
        TextInputLayout textInputLayout;
        Resources resourcesA09;
        int i;
        EditText editText = c27854DAh.A01;
        if (editText != null) {
            Editable text = editText.getText();
            C24750yX.A0C(text);
            if (text.length() == 0) {
                textInputLayout = c27854DAh.A0H;
                if (textInputLayout != null) {
                    resourcesA09 = AbstractC165607oQ.A09(c27854DAh.A0B);
                    i = 2132032579;
                    textInputLayout.A0Y(resourcesA09.getString(i));
                    return false;
                }
                C24750yX.A0O("messageContainer");
            } else {
                EditText editText2 = c27854DAh.A01;
                if (editText2 != null) {
                    int length = editText2.getText().length();
                    textInputLayout = c27854DAh.A0H;
                    if (length > 1000) {
                        if (textInputLayout != null) {
                            resourcesA09 = AbstractC165607oQ.A09(c27854DAh.A0B);
                            i = 2132032580;
                            textInputLayout.A0Y(resourcesA09.getString(i));
                            return false;
                        }
                    } else if (textInputLayout != null) {
                        textInputLayout.A0Y(null);
                        return true;
                    }
                    C24750yX.A0O("messageContainer");
                }
                C24750yX.A0O("messageText");
            }
        } else {
            C24750yX.A0O("messageText");
        }
        throw C0RU.createAndThrow();
    }
}
