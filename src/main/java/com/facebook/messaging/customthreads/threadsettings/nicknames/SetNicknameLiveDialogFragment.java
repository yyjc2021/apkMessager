package com.facebook.messaging.customthreads.threadsettings.nicknames;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.InputFilter;
import android.text.SpannableStringBuilder;
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import p000X.AbstractC165627oS;
import p000X.AbstractC22353AkE;
import p000X.AbstractC22354AkF;
import p000X.AbstractC22355AkG;
import p000X.AbstractC22356AkH;
import p000X.AbstractC22359AkK;
import p000X.AbstractC272018e;
import p000X.AbstractC29061Hl;
import p000X.AbstractC29281Ij;
import p000X.AbstractC40471JFq;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93724aA;
import p000X.AbstractC93744aC;
import p000X.AbstractC93764aE;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C18N;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2NK;
import p000X.C2NL;
import p000X.C2NN;
import p000X.C2P5;
import p000X.C32900FeM;
import p000X.C34081G3t;
import p000X.C34472Ga0;
import p000X.C37991kY;
import p000X.C40243J6g;
import p000X.C4GG;
import p000X.C5ET;
import p000X.DialogInterfaceC37358Hog;
import p000X.ECF;
import p000X.ECH;
import p000X.GUS;
import p000X.HT8;
import p000X.InterfaceC36284HMk;
import p000X.InterfaceC36342HOr;
import p000X.InterfaceC77103i2;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class SetNicknameLiveDialogFragment extends AbstractC48312Ay {
    public EditText A00;
    public FbUserSession A01;
    public InterfaceC36284HMk A02;
    public InterfaceC36342HOr A03;
    public C32900FeM A04;
    public ThreadSummary A05;
    public User A06;
    public C273418w A07;
    public C273418w A08;
    public C273418w A09;
    public User A0A;
    public boolean A0B;
    public final C273418w A0D = C273518x.A00(66287);
    public final C273418w A0C = C273318u.A00(147738);

    public static final void A06(SetNicknameLiveDialogFragment setNicknameLiveDialogFragment, CharSequence charSequence) {
        Dialog dialog = setNicknameLiveDialogFragment.mDialog;
        if (dialog == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Button button = ((DialogInterfaceC37358Hog) dialog).A00.A0K;
        if (button == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        button.setEnabled(!AbstractC29281Ij.A09(charSequence));
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    public Dialog A0y(Bundle bundle) throws Resources.NotFoundException {
        String string;
        String strA0z;
        String string2;
        String strA02;
        Context contextRequireContext = requireContext();
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        C24750yX.A0C(resourcesA05);
        ThreadSummary threadSummary = this.A05;
        C24750yX.A0F(threadSummary);
        C24750yX.A0C(threadSummary.A0i);
        if (this.A0B) {
            C273418w.A0G(this.A0C);
        }
        MigColorScheme migColorScheme = (MigColorScheme) AbstractC272018e.A07(contextRequireContext, 66203);
        C32900FeM c32900FeM = this.A04;
        String str = "viewData";
        if (c32900FeM != null) {
            User user = this.A0A;
            String strA01 = null;
            if (user != null) {
                C4GG c4ggA0e = C18N.A0e(c32900FeM.A03.A1B);
                while (true) {
                    if (!c4ggA0e.hasNext()) {
                        break;
                    }
                    ThreadParticipant threadParticipantA0O = ECH.A0O(c4ggA0e);
                    if (user.A17.equals(C2NN.A00(threadParticipantA0O).f3830id)) {
                        C2NK c2nk = c32900FeM.A01;
                        ParticipantInfo participantInfo = threadParticipantA0O.A05;
                        UserKey userKey = participantInfo.A0G;
                        C2NL c2nl = c2nk.A01;
                        if (userKey == null) {
                            user = null;
                        }
                        strA01 = c2nl.A01(user);
                        if (AbstractC29281Ij.A0A(strA01)) {
                            strA01 = participantInfo.A0A.A00;
                        }
                    }
                }
            }
            if (strA01 != null) {
                ThreadSummary threadSummary2 = this.A05;
                C24750yX.A0F(threadSummary2);
                string = AbstractC22359AkK.A11(resourcesA05, strA01, C2P5.A0A(threadSummary2) ? 2132027106 : 2132027415);
            } else {
                string = resourcesA05.getString(2132027414);
            }
            EditText editText = new EditText(contextRequireContext);
            this.A00 = editText;
            editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
            EditText editText2 = this.A00;
            C24750yX.A0F(editText2);
            AbstractC22355AkG.A16(editText2, migColorScheme);
            EditText editText3 = this.A00;
            C24750yX.A0F(editText3);
            Drawable background = editText3.getBackground();
            if (background == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            background.mutate().setColorFilter(migColorScheme.B7S(), PorterDuff.Mode.SRC_ATOP);
            EditText editText4 = this.A00;
            C24750yX.A0F(editText4);
            AbstractC40471JFq.A00(contextRequireContext, editText4);
            EditText editText5 = this.A00;
            C24750yX.A0F(editText5);
            editText5.setHint(resourcesA05.getString(2132027553));
            int dimensionPixelSize = resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
            C273418w c273418w = this.A09;
            if (c273418w == null) {
                str = "migAlertDialogBuilderFactory";
            } else {
                c273418w.get();
                C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorScheme);
                c23061AwO.A0M(2132027418);
                c23061AwO.A0J(string);
                EditText editText6 = this.A00;
                C40243J6g c40243J6g = ((HT8) c23061AwO).A00;
                c40243J6g.A0F = editText6;
                c40243J6g.A0P = true;
                c40243J6g.A01 = dimensionPixelSize;
                c40243J6g.A02 = dimensionPixelSize;
                GUS.A02(c23061AwO, this, 20, 2132027417);
                c23061AwO.A0C(null, 2132027413);
                C32900FeM c32900FeM2 = this.A04;
                if (c32900FeM2 != null) {
                    User user2 = this.A06;
                    if (user2 != null) {
                        String strA1H = ECF.A1H(user2);
                        NicknamesMap nicknamesMap = c32900FeM2.A03.BIp().A00;
                        if (nicknamesMap != null && (strA02 = nicknamesMap.A02(c32900FeM2.A00, strA1H)) != null && strA02.length() != 0) {
                            c23061AwO.A0B(GUS.A00(this, 19), 2132027416);
                        }
                        DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                        C5ET.A00(dialogInterfaceC37358HogA0L);
                        Window window = dialogInterfaceC37358HogA0L.getWindow();
                        if (window != null) {
                            window.setSoftInputMode(36);
                        }
                        C32900FeM c32900FeM3 = this.A04;
                        if (c32900FeM3 != null) {
                            User user3 = this.A06;
                            if (user3 != null) {
                                String strA1H2 = ECF.A1H(user3);
                                C4GG c4ggA0e2 = C18N.A0e(c32900FeM3.A03.A1B);
                                while (true) {
                                    if (!c4ggA0e2.hasNext()) {
                                        break;
                                    }
                                    ThreadParticipant threadParticipantA0O2 = ECH.A0O(c4ggA0e2);
                                    if (strA1H2.equals(C2NN.A00(threadParticipantA0O2).f3830id)) {
                                        ParticipantInfo participantInfo2 = threadParticipantA0O2.A05;
                                        if (participantInfo2 != null) {
                                            NicknamesMap nicknamesMap2 = c32900FeM3.A03.BIp().A00;
                                            if (nicknamesMap2 == null || (strA0z = nicknamesMap2.A02(c32900FeM3.A00, strA1H2)) == null) {
                                                strA0z = participantInfo2.A0G != null ? AbstractC22353AkE.A0z(user3) : participantInfo2.A0A.A00;
                                                if (strA0z == null) {
                                                    strA0z = participantInfo2.A09.A00;
                                                }
                                                if (strA0z == null) {
                                                    break;
                                                }
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                }
                                strA0z = "";
                                if (bundle != null && (string2 = bundle.getString("nickname_input")) != null) {
                                    strA0z = string2;
                                }
                                SpannableStringBuilder spannableStringBuilderValueOf = SpannableStringBuilder.valueOf(strA0z);
                                if (spannableStringBuilderValueOf == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                InterfaceC77103i2 interfaceC77103i2A0y = AbstractC165627oS.A0y(this.A0D);
                                EditText editText7 = this.A00;
                                C24750yX.A0F(editText7);
                                interfaceC77103i2A0y.A7c(spannableStringBuilderValueOf, (int) editText7.getTextSize());
                                EditText editText8 = this.A00;
                                C24750yX.A0F(editText8);
                                editText8.setText(spannableStringBuilderValueOf);
                                EditText editText9 = this.A00;
                                C24750yX.A0F(editText9);
                                EditText editText10 = this.A00;
                                C24750yX.A0F(editText10);
                                editText9.setSelection(0, editText10.length());
                                EditText editText11 = this.A00;
                                C24750yX.A0F(editText11);
                                editText11.addTextChangedListener(new C34472Ga0(this, 3));
                                return dialogInterfaceC37358HogA0L;
                            }
                            str = "viewer";
                        }
                    } else {
                        str = "viewer";
                    }
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }

    @Override // p000X.AbstractC48312Ay, p000X.C09Z, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        IllegalStateException illegalStateExceptionA0P;
        int i;
        String str;
        int iA02 = C0DX.A02(-154053506);
        super.onCreate(bundle);
        this.A01 = C18P.A0L(this);
        this.A09 = AbstractC22354AkF.A0O();
        Context contextRequireContext = requireContext();
        this.A07 = C273318u.A00(98420);
        FbUserSession fbUserSession = this.A01;
        C24750yX.A0F(fbUserSession);
        this.A08 = AbstractC29061Hl.A02(fbUserSession, 16775);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("thread_summary");
        if (parcelable != null) {
            ThreadSummary threadSummary = (ThreadSummary) parcelable;
            this.A05 = threadSummary;
            C24750yX.A0F(threadSummary);
            AbstractC272018e.A05(147730);
            FbUserSession fbUserSession2 = this.A01;
            C24750yX.A0F(fbUserSession2);
            C24750yX.A0G(fbUserSession2, 2);
            C34081G3t c34081G3t = new C34081G3t();
            c34081G3t.A00 = contextRequireContext;
            c34081G3t.A01 = fbUserSession2;
            c34081G3t.A04 = C273318u.A01(contextRequireContext, 100110);
            c34081G3t.A03 = ECF.A0b();
            c34081G3t.A02 = AbstractC22354AkF.A0F();
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            C273418w c273418w = this.A07;
            if (c273418w == null) {
                str = "fbObjectMapper";
            } else {
                C37991kY c37991kY = (C37991kY) C273418w.A0D(c273418w);
                C273418w c273418w2 = this.A08;
                if (c273418w2 == null) {
                    str = "messengerUserNameUtil";
                } else {
                    C2NK c2nk = (C2NK) C273418w.A0D(c273418w2);
                    AbstractC93764aE.A0k(1, threadSummary, c37991kY, c2nk);
                    C32900FeM c32900FeM = new C32900FeM();
                    c32900FeM.A03 = threadSummary;
                    c32900FeM.A02 = c34081G3t;
                    c32900FeM.A00 = c37991kY;
                    c32900FeM.A01 = c2nk;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    this.A04 = c32900FeM;
                    Parcelable parcelable2 = bundleRequireArguments.getParcelable("viewer_user");
                    if (parcelable2 != null) {
                        this.A06 = (User) parcelable2;
                        if (bundleRequireArguments.getParcelable("other_user") != null) {
                            this.A0A = (User) bundleRequireArguments.getParcelable("other_user");
                        }
                        this.A0B = bundleRequireArguments.getBoolean(AbstractC93724aA.A00(491));
                        C0DX.A08(773382887, iA02);
                        return;
                    }
                    illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
                    i = -1656324169;
                }
            }
            C24750yX.A0O(str);
            throw C0RU.createAndThrow();
        }
        illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
        i = -758801280;
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // p000X.AbstractC48312Ay, androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-323294298);
        super.onDestroy();
        if (isAdded() && !isStateSaved()) {
            A0z();
        }
        C0DX.A08(-1345467851, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-547066883);
        super.onResume();
        EditText editText = this.A00;
        if (editText != null) {
            Editable text = editText.getText();
            C24750yX.A0C(text);
            A06(this, text);
        }
        C0DX.A08(-1770464785, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        EditText editText = this.A00;
        if (editText != null) {
            bundle.putString("nickname_input", AbstractC22356AkH.A0p(editText));
        }
    }
}
