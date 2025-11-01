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
import android.view.Window;
import android.widget.Button;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.NicknamesMap;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import p000X.AbstractC29061Hl;
import p000X.AbstractC29281Ij;
import p000X.AbstractC40471JFq;
import p000X.AbstractC48312Ay;
import p000X.AbstractC93734aB;
import p000X.AbstractC93744aC;
import p000X.AbstractC93754aD;
import p000X.AnonymousClass001;
import p000X.C0DX;
import p000X.C0RU;
import p000X.C187298rX;
import p000X.C18N;
import p000X.C18P;
import p000X.C23061AwO;
import p000X.C24750yX;
import p000X.C273318u;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2NK;
import p000X.C2NN;
import p000X.C2P5;
import p000X.C40243J6g;
import p000X.C47P;
import p000X.C4GG;
import p000X.C5ET;
import p000X.DialogInterfaceC37358Hog;
import p000X.HT8;
import p000X.InterfaceC12750aj;
import p000X.TAx;
import p000X.TWT;

/* loaded from: classes4.dex */
public final class SetNicknameDialogFragment extends AbstractC48312Ay {
    public EditText A00;
    public C273418w A01;
    public ThreadSummary A02;
    public TAx A03;
    public String A04;
    public InterfaceC12750aj A05;
    public FbUserSession A06;
    public C273418w A07;
    public boolean A08;
    public final C273418w A0A = C273518x.A00(66287);
    public final C273418w A0B = C273318u.A00(98420);
    public final C273418w A0C = C273518x.A00(32914);
    public final C273418w A09 = C273318u.A00(147738);

    public static final void A06(SetNicknameDialogFragment setNicknameDialogFragment, CharSequence charSequence) {
        Dialog dialog = setNicknameDialogFragment.mDialog;
        if (dialog == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        Button button = ((DialogInterfaceC37358Hog) dialog).A00.A0K;
        if (button == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        button.setEnabled(!AbstractC29281Ij.A09(charSequence));
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01ce, code lost:
    
        if (r11 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01d0, code lost:
    
        r0 = r11.getString("nickname_input");
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x01d7, code lost:
    
        if (r0 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x01d9, code lost:
    
        r1 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x01da, code lost:
    
        r3 = android.text.SpannableStringBuilder.valueOf(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x01de, code lost:
    
        if (r3 == null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01e0, code lost:
    
        r1 = (p000X.InterfaceC77103i2) p000X.C273418w.A0D(r10.A0A);
        r0 = r10.A00;
        p000X.C24750yX.A0F(r0);
        r1.A7c(r3, (int) r0.getTextSize());
        r0 = r10.A00;
        p000X.C24750yX.A0F(r0);
        r0.setText(r3);
        r1 = r10.A00;
        p000X.C24750yX.A0F(r1);
        r0 = r10.A00;
        p000X.C24750yX.A0F(r0);
        r1.setSelection(0, r0.length());
        r1 = r10.A00;
        p000X.C24750yX.A0F(r1);
        r1.addTextChangedListener(new p000X.TXj(r10));
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x021b, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x021c, code lost:
    
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x022d, code lost:
    
        r0 = "messengerUserNameUtil";
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x023c, code lost:
    
        throw p000X.AnonymousClass001.A0P("Required value was null.");
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0091 A[EDGE_INSN: B:172:0x0091->B:113:0x0091 BREAK  A[LOOP:0: B:104:0x005c->B:175:?], PHI: r7
      0x0091: PHI (r7v1 java.lang.String) = 
      (r7v0 java.lang.String)
      (r7v0 java.lang.String)
      (r7v0 java.lang.String)
      (r7v5 java.lang.String)
      (r7v0 java.lang.String)
     binds: [B:96:0x002e, B:102:0x004f, B:172:0x0091, B:112:0x0085, B:100:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x023d  */
    @Override // p000X.AbstractC48312Ay, p000X.C09Z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Dialog A0y(Bundle bundle) throws Resources.NotFoundException {
        MigColorScheme migColorSchemeA0Y;
        String string;
        Drawable background;
        String str;
        Context contextRequireContext = requireContext();
        Resources resourcesA05 = AbstractC93744aC.A05(this);
        C24750yX.A0C(resourcesA05);
        ThreadSummary threadSummary = this.A02;
        C24750yX.A0F(threadSummary);
        C24750yX.A0C(threadSummary.A0i);
        if (this.A08) {
            C273418w.A0G(this.A09);
            migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        } else {
            migColorSchemeA0Y = AbstractC93754aD.A0Y(contextRequireContext);
        }
        ThreadSummary threadSummary2 = this.A02;
        C24750yX.A0F(threadSummary2);
        String strA01 = null;
        if (!threadSummary2.A0i.A1L()) {
            C273418w.A0G(this.A0C);
            ThreadSummary threadSummary3 = this.A02;
            C24750yX.A0F(threadSummary3);
            ThreadKey threadKey = threadSummary3.A0i;
            if (threadKey == null || !threadKey.A1Q()) {
                ThreadSummary threadSummary4 = this.A02;
                C24750yX.A0F(threadSummary4);
                if (threadSummary4.A0i.A1X()) {
                    if (strA01 == null) {
                    }
                    EditText editText = new EditText(contextRequireContext);
                    this.A00 = editText;
                    editText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
                    EditText editText2 = this.A00;
                    C24750yX.A0F(editText2);
                    editText2.setTextColor(migColorSchemeA0Y.B7S());
                    EditText editText3 = this.A00;
                    C24750yX.A0F(editText3);
                    background = editText3.getBackground();
                    if (background != null) {
                    }
                } else {
                    ThreadSummary threadSummary5 = this.A02;
                    C24750yX.A0F(threadSummary5);
                    C4GG c4ggA0e = C18N.A0e(threadSummary5.A1B);
                    while (true) {
                        if (!c4ggA0e.hasNext()) {
                            break;
                        }
                        ThreadParticipant threadParticipantA0j = AbstractC93734aB.A0j(c4ggA0e);
                        InterfaceC12750aj interfaceC12750aj = this.A05;
                        if (interfaceC12750aj == null) {
                            throw AnonymousClass001.A0O();
                        }
                        String str2 = ((User) interfaceC12750aj.get()).A17;
                        C24750yX.A0F(threadParticipantA0j);
                        if (!C24750yX.areEqual(str2, C2NN.A00(threadParticipantA0j).f3830id)) {
                            C273418w c273418w = this.A01;
                            if (c273418w != null) {
                                strA01 = ((C2NK) C273418w.A0D(c273418w)).A01(threadParticipantA0j.A05);
                            }
                        }
                    }
                    if (strA01 == null) {
                        ThreadSummary threadSummary6 = this.A02;
                        C24750yX.A0F(threadSummary6);
                        string = AbstractC93744aC.A0l(resourcesA05, strA01, C2P5.A0A(threadSummary6) ? 2132027106 : 2132027415);
                        C24750yX.A0C(string);
                    } else {
                        string = resourcesA05.getString(2132027414);
                    }
                    EditText editText4 = new EditText(contextRequireContext);
                    this.A00 = editText4;
                    editText4.setFilters(new InputFilter[]{new InputFilter.LengthFilter(50)});
                    EditText editText22 = this.A00;
                    C24750yX.A0F(editText22);
                    editText22.setTextColor(migColorSchemeA0Y.B7S());
                    EditText editText32 = this.A00;
                    C24750yX.A0F(editText32);
                    background = editText32.getBackground();
                    if (background != null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    background.mutate().setColorFilter(migColorSchemeA0Y.B7S(), PorterDuff.Mode.SRC_ATOP);
                    EditText editText5 = this.A00;
                    C24750yX.A0F(editText5);
                    AbstractC40471JFq.A00(contextRequireContext, editText5);
                    int dimensionPixelSize = resourcesA05.getDimensionPixelSize(C01882._name_removed__res_0x7f190014);
                    C273418w c273418w2 = this.A07;
                    if (c273418w2 == null) {
                        str = "migAlertDialogBuilderFactory";
                    } else {
                        c273418w2.get();
                        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA0Y);
                        c23061AwO.A0M(2132027418);
                        c23061AwO.A0J(string);
                        EditText editText6 = this.A00;
                        C40243J6g c40243J6g = ((HT8) c23061AwO).A00;
                        c40243J6g.A0F = editText6;
                        c40243J6g.A0P = true;
                        c40243J6g.A01 = dimensionPixelSize;
                        c40243J6g.A02 = dimensionPixelSize;
                        c23061AwO.A0D(new TWT(this, 1), 2132027417);
                        c23061AwO.A0C(null, 2132027413);
                        ThreadSummary threadSummary7 = this.A02;
                        C24750yX.A0F(threadSummary7);
                        NicknamesMap nicknamesMap = threadSummary7.BIp().A00;
                        String str3 = this.A04;
                        if (str3 != null) {
                            String strA02 = nicknamesMap.A02((C47P) C273418w.A0D(this.A0B), str3);
                            if (strA02 != null && strA02.length() != 0) {
                                c23061AwO.A0B(new TWT(this, 0), 2132027416);
                            }
                            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = c23061AwO.A0L();
                            C5ET.A00(dialogInterfaceC37358HogA0L);
                            Window window = dialogInterfaceC37358HogA0L.getWindow();
                            if (window != null) {
                                window.setSoftInputMode(36);
                            }
                            ThreadSummary threadSummary8 = this.A02;
                            C24750yX.A0F(threadSummary8);
                            C4GG c4ggA0e2 = C18N.A0e(threadSummary8.A1B);
                            while (true) {
                                if (!c4ggA0e2.hasNext()) {
                                    break;
                                }
                                ThreadParticipant threadParticipantA0j2 = AbstractC93734aB.A0j(c4ggA0e2);
                                String str4 = this.A04;
                                if (str4 == null) {
                                    break;
                                }
                                C24750yX.A0F(threadParticipantA0j2);
                                if (str4.equals(C2NN.A00(threadParticipantA0j2).f3830id)) {
                                    ParticipantInfo participantInfo = threadParticipantA0j2.A05;
                                    if (participantInfo != null) {
                                        ThreadSummary threadSummary9 = this.A02;
                                        C24750yX.A0F(threadSummary9);
                                        NicknamesMap nicknamesMap2 = threadSummary9.BIp().A00;
                                        String str5 = this.A04;
                                        if (str5 != null) {
                                            String strA022 = nicknamesMap2.A02((C47P) C273418w.A0D(this.A0B), str5);
                                            if (strA022 == null) {
                                                C273418w c273418w3 = this.A01;
                                                if (c273418w3 != null) {
                                                    strA022 = ((C2NK) C273418w.A0D(c273418w3)).A00(participantInfo);
                                                    if (strA022 == null) {
                                                        break;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        str = "participantId";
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
        int iA02 = C0DX.A02(1716288845);
        super.onCreate(bundle);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        this.A06 = fbUserSessionA0L;
        this.A05 = new C187298rX(this, 17);
        if (fbUserSessionA0L == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A01 = AbstractC29061Hl.A02(fbUserSessionA0L, 16775);
        this.A07 = C273318u.A00(68401);
        Bundle bundleRequireArguments = requireArguments();
        Parcelable parcelable = bundleRequireArguments.getParcelable("thread_summary");
        if (parcelable != null) {
            this.A02 = (ThreadSummary) parcelable;
            String string = bundleRequireArguments.getString("participant_id");
            if (string != null) {
                this.A04 = string;
                this.A08 = bundleRequireArguments.getBoolean("use_thread_mode_color_scheme");
                C0DX.A08(-27875690, iA02);
                return;
            }
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -212191455;
        } else {
            illegalStateExceptionA0P = AnonymousClass001.A0P("Required value was null.");
            i = -1256952732;
        }
        C0DX.A08(i, iA02);
        throw illegalStateExceptionA0P;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1950049475);
        super.onResume();
        EditText editText = this.A00;
        if (editText != null) {
            Editable text = editText.getText();
            C24750yX.A0C(text);
            A06(this, text);
        }
        C0DX.A08(1214735216, iA02);
    }

    @Override // p000X.C09Z, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        C24750yX.A0G(bundle, 0);
        super.onSaveInstanceState(bundle);
        EditText editText = this.A00;
        if (editText != null) {
            bundle.putString("nickname_input", editText.getText().toString());
        }
    }
}
