package com.facebook.messaging.nativepagereply.savedreplies.creation.p056ui;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.net.Uri;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.litho.LithoView;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.widget.CustomFrameLayout;
import com.google.android.material.textfield.TextInputLayout;
import java.util.BitSet;
import p000X.AbstractC07540Bh;
import p000X.AbstractC165607oQ;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22357AkI;
import p000X.AbstractC22361AkM;
import p000X.AbstractC272018e;
import p000X.AbstractC93734aB;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0M4;
import p000X.C0X0;
import p000X.C125865w9;
import p000X.C24003BXc;
import p000X.C25423BwN;
import p000X.C271818c;
import p000X.C271918d;
import p000X.C27801Bb;
import p000X.C29T;
import p000X.C40852JVe;
import p000X.C41918Jrj;
import p000X.C42131JyC;
import p000X.C5ET;
import p000X.C64X;
import p000X.DFI;
import p000X.DP6;
import p000X.DialogC37896Hzm;
import p000X.EnumC45451zD;
import p000X.GD1;
import p000X.GRP;
import p000X.K09;
import p000X.K0A;

/* loaded from: classes6.dex */
public class SwipeableSavedRepliesTrayCreationView extends CustomFrameLayout {
    public EditText A00;
    public EditText A01;
    public C0X0 A02;
    public C0M4 A03;
    public C0M4 A04;
    public C0M4 A05;
    public C0M4 A06;
    public C0M4 A07;
    public C40852JVe A08;
    public MigColorScheme A09;
    public MediaResource A0A;
    public TextInputLayout A0B;
    public TextInputLayout A0C;
    public Long A0D;
    public boolean A0E;
    public boolean A0F;
    public C0M4 A0G;
    public DialogC37896Hzm A0H;
    public LithoView A0I;

    public SwipeableSavedRepliesTrayCreationView(Context context) {
        super(context);
        A00(AbstractC93754aD.A0N(context));
    }

    private void A00(FbUserSession fbUserSession) {
        this.A07 = C271818c.A00(16398);
        this.A05 = AbstractC93734aB.A0L(fbUserSession, 83014);
        this.A04 = C271818c.A00(100955);
        Context context = getContext();
        this.A06 = new C27801Bb(context, 49494);
        this.A0G = new C27801Bb(context, 49309);
        this.A03 = C271918d.A00(68401);
        this.A09 = ((ThreadViewColorScheme) AbstractC272018e.A07(context, 66153)).A0E;
        A0T(C01932._name_removed__res_0x7f1e0780);
        EditText editText = (EditText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b138a);
        this.A01 = editText;
        editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE)});
        this.A00 = (EditText) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b138b);
        this.A0C = (TextInputLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1622);
        this.A0B = (TextInputLayout) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1624);
        this.A0I = (LithoView) AbstractC07540Bh.A02(this, R.id._name_removed__res_0x7f0b1620);
        EditText editText2 = this.A01;
        C29T c29t = C29T.A09;
        editText2.setTextSize(AbstractC165607oQ.A03(c29t));
        TextInputLayout textInputLayout = this.A0C;
        textInputLayout.A06 = 0;
        textInputLayout.A0Q();
        this.A0C.A0S(C01942._name_removed__res_0x7f1f04a3);
        this.A00.setTextSize(AbstractC165607oQ.A03(c29t));
        this.A00.addTextChangedListener(new C42131JyC(this, 5));
        this.A0B.A0b(true);
        this.A0B.A0e(true);
        this.A0B.A0R(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
        TextInputLayout textInputLayout2 = this.A0B;
        textInputLayout2.A06 = 0;
        textInputLayout2.A0Q();
        this.A0B.A0S(C01942._name_removed__res_0x7f1f04a3);
        A0V(fbUserSession);
    }

    public static void A01(FbUserSession fbUserSession, SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView) {
        Uri uri;
        C64X c64x = new C64X(swipeableSavedRepliesTrayCreationView.A09.Aoq());
        Context context = swipeableSavedRepliesTrayCreationView.getContext();
        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
        AbstractC22361AkM.A10(context, c64x, enumC45451zD);
        AbstractC22355AkG.A16(swipeableSavedRepliesTrayCreationView.A01, swipeableSavedRepliesTrayCreationView.A09);
        swipeableSavedRepliesTrayCreationView.A01.setHintTextColor(swipeableSavedRepliesTrayCreationView.A09.BCT());
        swipeableSavedRepliesTrayCreationView.A0C.setBackground(c64x);
        C64X c64x2 = new C64X(swipeableSavedRepliesTrayCreationView.A09.Aoq());
        AbstractC22361AkM.A10(context, c64x2, enumC45451zD);
        swipeableSavedRepliesTrayCreationView.A0C.A0U(ColorStateList.valueOf(swipeableSavedRepliesTrayCreationView.A09.BCT()));
        AbstractC22355AkG.A16(swipeableSavedRepliesTrayCreationView.A00, swipeableSavedRepliesTrayCreationView.A09);
        swipeableSavedRepliesTrayCreationView.A00.setHintTextColor(swipeableSavedRepliesTrayCreationView.A09.BCT());
        TextInputLayout textInputLayout = swipeableSavedRepliesTrayCreationView.A0B;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(swipeableSavedRepliesTrayCreationView.A09.Amk());
        C41918Jrj c41918Jrj = textInputLayout.A1F;
        c41918Jrj.A07 = colorStateListValueOf;
        TextView textView = c41918Jrj.A0A;
        if (textView != null && colorStateListValueOf != null) {
            textView.setTextColor(colorStateListValueOf);
        }
        TextInputLayout textInputLayout2 = swipeableSavedRepliesTrayCreationView.A0B;
        ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(swipeableSavedRepliesTrayCreationView.A09.Amk());
        if (textInputLayout2.A0K != colorStateListValueOf2) {
            textInputLayout2.A0K = colorStateListValueOf2;
            TextInputLayout.A0H(textInputLayout2);
        }
        swipeableSavedRepliesTrayCreationView.A0B.setBackground(c64x2);
        TextInputLayout textInputLayout3 = swipeableSavedRepliesTrayCreationView.A0B;
        ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(swipeableSavedRepliesTrayCreationView.A09.BCT());
        if (textInputLayout3.A0L != colorStateListValueOf3) {
            textInputLayout3.A0L = colorStateListValueOf3;
            TextInputLayout.A0H(textInputLayout3);
        }
        swipeableSavedRepliesTrayCreationView.A0B.A0U(ColorStateList.valueOf(swipeableSavedRepliesTrayCreationView.A09.BCT()));
        LithoView lithoView = swipeableSavedRepliesTrayCreationView.A0I;
        C24003BXc c24003BXcA05 = C25423BwN.A05(lithoView.A0A);
        C25423BwN c25423BwN = c24003BXcA05.A01;
        c25423BwN.A05 = fbUserSession;
        BitSet bitSet = c24003BXcA05.A02;
        bitSet.set(3);
        c25423BwN.A07 = swipeableSavedRepliesTrayCreationView.A09;
        bitSet.set(1);
        MediaResource mediaResource = swipeableSavedRepliesTrayCreationView.A0A;
        if (mediaResource == null) {
            uri = null;
        } else {
            uri = mediaResource.A0F;
            if (uri == null) {
                uri = mediaResource.A0G;
            }
        }
        c25423BwN.A00 = uri;
        bitSet.set(6);
        c25423BwN.A09 = AnonymousClass001.A1S(swipeableSavedRepliesTrayCreationView.A0D);
        bitSet.set(8);
        c25423BwN.A06 = new DP6(swipeableSavedRepliesTrayCreationView);
        bitSet.set(5);
        c25423BwN.A02 = new K0A(fbUserSession, swipeableSavedRepliesTrayCreationView, 44);
        bitSet.set(2);
        c25423BwN.A01 = DFI.A01(swipeableSavedRepliesTrayCreationView, fbUserSession, 47);
        bitSet.set(0);
        c25423BwN.A04 = new K09(swipeableSavedRepliesTrayCreationView, 109);
        bitSet.set(4);
        c25423BwN.A08 = swipeableSavedRepliesTrayCreationView.A0F;
        bitSet.set(7);
        AbstractC22357AkI.A1H(c24003BXcA05, bitSet, c24003BXcA05.A03);
        lithoView.A10(c24003BXcA05.A01);
    }

    public static void A02(SwipeableSavedRepliesTrayCreationView swipeableSavedRepliesTrayCreationView, String str) {
        DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(swipeableSavedRepliesTrayCreationView.getContext(), C01942._name_removed__res_0x7f1f04eb);
        swipeableSavedRepliesTrayCreationView.A0H = dialogC37896Hzm;
        dialogC37896Hzm.A04(str);
        DialogC37896Hzm dialogC37896Hzm2 = swipeableSavedRepliesTrayCreationView.A0H;
        dialogC37896Hzm2.A03 = 0;
        dialogC37896Hzm2.setCancelable(false);
        swipeableSavedRepliesTrayCreationView.A0H.A05(true);
        C5ET.A00(swipeableSavedRepliesTrayCreationView.A0H);
        swipeableSavedRepliesTrayCreationView.A0H.show();
    }

    public void A0U() {
        DialogC37896Hzm dialogC37896Hzm = this.A0H;
        if (dialogC37896Hzm == null || !dialogC37896Hzm.isShowing()) {
            return;
        }
        try {
            this.A0H.dismiss();
        } catch (IllegalArgumentException unused) {
        }
        this.A0H = null;
    }

    public void A0V(FbUserSession fbUserSession) {
        this.A01.getText().clear();
        this.A00.getText().clear();
        this.A0D = null;
        this.A0A = null;
        this.A0B.A0Y(null);
        this.A0E = false;
        A01(fbUserSession, this);
    }

    public void A0W(Throwable th) {
        GD1 gd1A00 = GRP.A00(getContext());
        gd1A00.A00 = this.A09.Ajy();
        gd1A00.A03 = ServiceException.A00(th);
        ((C125865w9) this.A0G.get()).A02(new GRP(gd1A00));
    }

    public boolean A0X() {
        TextInputLayout textInputLayout;
        Resources resources;
        int i;
        if (AbstractC22356AkH.A0p(this.A00).isEmpty()) {
            textInputLayout = this.A0B;
            resources = getContext().getResources();
            i = 2132032579;
        } else {
            int length = AbstractC22356AkH.A0p(this.A00).length();
            textInputLayout = this.A0B;
            if (length <= 1000) {
                textInputLayout.A0Y(null);
                return true;
            }
            resources = getContext().getResources();
            i = 2132032580;
        }
        textInputLayout.A0Y(resources.getString(i));
        return false;
    }

    public SwipeableSavedRepliesTrayCreationView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        A00(AbstractC93754aD.A0N(context));
    }

    public SwipeableSavedRepliesTrayCreationView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        A00(AbstractC93754aD.A0N(context));
    }
}
