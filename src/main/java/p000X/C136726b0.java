package p000X;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.Selection;
import android.view.View;
import android.view.ViewManager;
import android.view.Window;
import android.view.WindowManager;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation;
import com.facebook.messaging.composer.ComposerActionButton;
import com.facebook.messaging.composer.ComposerKeyboardManager;
import com.facebook.messaging.composer.OneLineComposerView;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation;
import com.facebook.messaging.extensions.common.ExtensionParams;
import com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.systrace.Systrace;
import com.facebook.widget.text.BetterEditTextView;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6b0 */
/* loaded from: classes4.dex */
public final class C136726b0 implements EBB {
    public final /* synthetic */ C136646ar A00;

    public C136726b0(C136646ar c136646ar) {
        this.A00 = c136646ar;
    }

    @Override // p000X.EBB
    public void A5a(MediaResource mediaResource) {
        C136646ar c136646ar = this.A00;
        c136646ar.A1D.get();
        if (C183888l0.A00(mediaResource)) {
            C136866bE c136866bE = c136646ar.A0C;
            Preconditions.checkNotNull(c136866bE);
            C180208df c180208df = c136646ar.A0I;
            c136866bE.A00(c180208df != null ? c180208df.A01 : null, mediaResource);
        }
    }

    @Override // p000X.EBB
    public void ADI(Integer num, Object obj, String str) {
        C136646ar c136646ar = this.A00;
        c136646ar.A0X = num;
        C0M4 c0m4 = c136646ar.A05;
        Preconditions.checkNotNull(c0m4);
        C137946dB c137946dB = (C137946dB) c0m4.get();
        C180208df c180208df = c136646ar.A0I;
        c137946dB.A02(c136646ar.mFragmentManager, c136646ar.A1Q, c180208df != null ? c180208df.A01 : null, obj, str);
    }

    @Override // p000X.EBB
    public void BSc(String str) {
        C137556cT c137556cT = ((OneLineComposerView) this.A00.A0B).A0k;
        if (c137556cT != null) {
            c137556cT.A02(str);
        }
    }

    @Override // p000X.EBB
    public void BSd() {
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00.A0B;
        C137276c1 c137276c1 = oneLineComposerView.A0e;
        if (c137276c1 != null) {
            c137276c1.A01();
        }
        C137556cT c137556cT = oneLineComposerView.A0k;
        if (c137556cT != null) {
            c137556cT.A01();
        }
    }

    @Override // p000X.EBB
    public void BdG(Intent intent, int i) {
        C136646ar c136646ar = this.A00;
        ((C06I) c136646ar.A1N.get()).A01().A0D(intent, c136646ar, i);
    }

    @Override // p000X.EBB
    public void BjR(String str) {
        ComposerKeyboardManager.A02(this.A00.A0A, null, str, null);
    }

    @Override // p000X.EBB
    public void BjT(final ExtensionParams extensionParams) {
        this.A00.A1a.BjR("more_drawer");
        AnonymousClass001.A09().postDelayed(new Runnable() { // from class: X.ARj
            public static final String __redex_internal_original_name = "ComposeFragment$5$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                C136726b0 c136726b0 = this.A00;
                c136726b0.A00.A1a.D9l(extensionParams);
            }
        }, 500L);
    }

    @Override // p000X.EBB
    public void Bjc(EnumC147206tq enumC147206tq) {
        C136646ar c136646ar = this.A00;
        View view = c136646ar.mView;
        if (view != null) {
            InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
            c136646ar.A1A.get();
            D0G.A00(view.getContext(), interfaceC875145mA00, enumC147206tq);
        }
    }

    @Override // p000X.EBB
    public boolean Bje(C92454Ub c92454Ub) {
        return ((OneLineComposerView) this.A00.A0B).A0j.A01(c92454Ub);
    }

    @Override // p000X.EBB
    public void CgE(ComposerTopSheetOpenParams composerTopSheetOpenParams, String str) {
        long j;
        boolean zA0F;
        long j2;
        C137556cT c137556cT = ((OneLineComposerView) this.A00.A0B).A0k;
        if (c137556cT != null) {
            C7T8 c7t8 = (C7T8) c137556cT.A04.get(str);
            if (c7t8 == null) {
                C7T8 c7t8A00 = C137556cT.A00(c137556cT.A01, composerTopSheetOpenParams, c137556cT, str);
                c137556cT.A03.A00(composerTopSheetOpenParams, str);
                if (c7t8A00 != null) {
                    c7t8A00.A00();
                    return;
                }
                return;
            }
            if (c7t8.A04) {
                C137576cV c137576cV = c137556cT.A03.A00.A00;
                AtomicInteger atomicIntegerA15 = C18N.A15();
                C1YE c1ye = c137576cV.A0J;
                c1ye.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "onTopSheetReopened");
                try {
                    try {
                        try {
                            if (str.equals("business_inbox_replies") && C137576cV.A05(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation", "onTopSheetReopened");
                                BusinessInboxComposerTopSheetContainerImplementation.A00(c137576cV.A0F, composerTopSheetOpenParams, c137576cV.A05);
                            } else if (str.equals("voice_clip") && C137576cV.A00(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.audio.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation", "onTopSheetReopened");
                                InstructionsVoiceClipTopSheetContainerImplementation instructionsVoiceClipTopSheetContainerImplementation = c137576cV.A00;
                                Context context = c137576cV.A0E;
                                C24750yX.A0G(context, 1);
                                InstructionsVoiceClipTopSheetContainerImplementation.A00(context, instructionsVoiceClipTopSheetContainerImplementation, composerTopSheetOpenParams);
                            } else if (str.equals("suggested_reply") && C137576cV.A03(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation", "onTopSheetReopened");
                                SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation = c137576cV.A03;
                                suggestedReplyTopSheetContainerImplementation.A05 = composerTopSheetOpenParams;
                                SuggestedReplyTopSheetContainerImplementation.A00(suggestedReplyTopSheetContainerImplementation.A02, suggestedReplyTopSheetContainerImplementation);
                            } else if (str.equals("biim_suggest_as_you_type") && C137576cV.A02(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation", "onTopSheetReopened");
                                SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation = c137576cV.A02;
                                SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = composerTopSheetOpenParams instanceof SuggestedReplyOpenTopSheetParams ? (SuggestedReplyOpenTopSheetParams) composerTopSheetOpenParams : null;
                                sAYTTopSheetContainerImplementation.A07 = suggestedReplyOpenTopSheetParams;
                                SAYTTopSheetContainerImplementation.A01(sAYTTopSheetContainerImplementation, suggestedReplyOpenTopSheetParams);
                            } else if (str.equals("whatsapp_number_sharing") && C137576cV.A01(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.business.ads.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation", "onTopSheetReopened");
                                WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = c137576cV.A01;
                                whatsAppNumberSharingTopSheetContainerImplementation.A04 = composerTopSheetOpenParams;
                                C24750yX.A0K(composerTopSheetOpenParams, "null cannot be cast to non-null type com.facebook.messaging.business.ads.whatsapp.model.WhatsAppNumberSharingTopSheetOpenParams");
                                AbstractC93764aE.A0x(whatsAppNumberSharingTopSheetContainerImplementation, composerTopSheetOpenParams);
                            } else if (str.equals("orca_edit_message") && C137576cV.A04(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.editmessage.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation", "onTopSheetReopened");
                                OrcaEditMessageComposerTopSheetContainerImplementation orcaEditMessageComposerTopSheetContainerImplementation = c137576cV.A04;
                                OrcaEditMessageComposerTopSheetContainerImplementation.A00(orcaEditMessageComposerTopSheetContainerImplementation.A01, orcaEditMessageComposerTopSheetContainerImplementation);
                            } else if (str.equals("business_inbox_spam_instruction") && C137576cV.A06(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.spam.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet", "onTopSheetReopened");
                                try {
                                    try {
                                        MoveToSpamInstructionComposerTopSheet moveToSpamInstructionComposerTopSheet = c137576cV.A06;
                                        InterfaceC161457h9 interfaceC161457h9 = c137576cV.A0H;
                                        Context context2 = c137576cV.A0E;
                                        FbUserSession fbUserSession = c137576cV.A0F;
                                        EBB ebb = c137576cV.A0I;
                                        C18Q.A0J(1, interfaceC161457h9, context2, fbUserSession, ebb);
                                        C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h9);
                                        MoveToSpamInstructionComposerTopSheet.A00(context2, fbUserSession, ebb, c180208dfA00 != null ? c180208dfA00.A01 : null, moveToSpamInstructionComposerTopSheet);
                                        j2 = c1ye.A00;
                                        if (Systrace.A0F(j2)) {
                                            C0CT.A00(j2, 820237276);
                                        }
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                        throw th;
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            }
                            j2 = c1ye.A00;
                            if (Systrace.A0F(j2)) {
                                C0CT.A00(j2, 820237276);
                            }
                        } catch (Exception e2) {
                            throw e2;
                        }
                    } finally {
                        th = th;
                        if (!zA0F) {
                        }
                        C0CT.A00(j, 820237276);
                        throw th;
                    }
                } finally {
                    c1ye.A00();
                }
            } else {
                c137556cT.A03.A00(composerTopSheetOpenParams, str);
                c7t8.A00();
            }
            c7t8.A02 = composerTopSheetOpenParams;
        }
    }

    @Override // p000X.EBB
    public void CqD(CharSequence charSequence, int i, int i2) {
        AbstractC93754aD.A0U(this.A00).A06(charSequence, i, i2);
    }

    @Override // p000X.EBB
    public void CqJ(CharSequence charSequence) {
        C866241k c866241kA0U = AbstractC93754aD.A0U(this.A00);
        C24750yX.A0G(charSequence, 0);
        BetterEditTextView betterEditTextView = c866241kA0U.A02;
        Editable text = betterEditTextView.getText();
        C24750yX.A0C(text);
        int selectionStart = Selection.getSelectionStart(text);
        Editable text2 = betterEditTextView.getText();
        C24750yX.A0C(text2);
        c866241kA0U.A06(charSequence, selectionStart, Selection.getSelectionEnd(text2));
    }

    @Override // p000X.EBB
    public void Cv7(C5QV c5qv, ImmutableList immutableList, String str) {
        C136646ar.A0G(c5qv, this.A00, str, immutableList);
    }

    @Override // p000X.EBB
    public void CxW(Integer num) {
        OneLineComposerView oneLineComposerView = (OneLineComposerView) this.A00.A0B;
        Integer num2 = oneLineComposerView.A0s;
        oneLineComposerView.A0s = num;
        if (num != num2) {
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                if (oneLineComposerView.A0W.isEnabled()) {
                    oneLineComposerView.A0W.setEnabled(false);
                    int i = oneLineComposerView.A01;
                    OneLineComposerView.A0F(oneLineComposerView, i, i);
                }
                ComposerActionButton composerActionButton = oneLineComposerView.A0W;
                C0M4 c0m4 = oneLineComposerView.A0L;
                Preconditions.checkNotNull(c0m4);
                composerActionButton.setImageResource(((C45761zk) c0m4.get()).A04(EnumC34131dQ.A1p));
                return;
            }
            if (iIntValue == 1) {
                if (oneLineComposerView.A0W.isEnabled()) {
                    oneLineComposerView.A0W.setEnabled(false);
                    return;
                }
                return;
            }
            if (iIntValue != 2) {
                ComposerActionButton composerActionButton2 = oneLineComposerView.A0W;
                C0M4 c0m42 = oneLineComposerView.A0L;
                Preconditions.checkNotNull(c0m42);
                composerActionButton2.setImageResource(((C45761zk) c0m42.get()).A04(EnumC34131dQ.A6g));
            }
            if (oneLineComposerView.A0W.isEnabled()) {
                return;
            }
            oneLineComposerView.A0W.setEnabled(true);
        }
    }

    @Override // p000X.EBB
    public void CxZ(CharSequence charSequence) {
        AbstractC93754aD.A0U(this.A00).A05(charSequence);
    }

    @Override // p000X.EBB
    public void Cy2() {
        C866241k c866241kA0U = AbstractC93754aD.A0U(this.A00);
        c866241kA0U.A03(c866241kA0U.A02.length());
    }

    @Override // p000X.EBB
    public void D0c(String str, Drawable drawable) {
        InterfaceC164957n2 interfaceC164957n2 = this.A00.A0B;
        if (interfaceC164957n2 != null) {
            OneLineComposerView oneLineComposerView = (OneLineComposerView) interfaceC164957n2;
            if (Objects.equal(oneLineComposerView.A06, drawable)) {
                return;
            }
            OneLineComposerView.A06(drawable, oneLineComposerView, str);
        }
    }

    @Override // p000X.EBB
    public void D4n(int i) {
        Window window;
        C136646ar c136646ar = this.A00;
        FragmentActivity activity = c136646ar.getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            window.setSoftInputMode(i);
            return;
        }
        View view = c136646ar.mView;
        View rootView = view != null ? view.getRootView() : null;
        if (c136646ar.getContext() == null || rootView == null) {
            return;
        }
        ViewManager viewManager = (ViewManager) c136646ar.getContext().getSystemService("window");
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) rootView.getLayoutParams();
        if (viewManager == null || layoutParams == null) {
            return;
        }
        layoutParams.softInputMode = i;
        viewManager.updateViewLayout(rootView, layoutParams);
    }

    @Override // p000X.EBB
    public void D9Y(String str) {
        C136646ar c136646ar = this.A00;
        C180058dK c180058dKA00 = c136646ar.A0D.A00(str);
        if (c180058dKA00 != null) {
            c136646ar.A0B.D9j(c180058dKA00);
        }
    }

    @Override // p000X.EBB
    public void D9l(ExtensionParams extensionParams) {
        C136646ar c136646ar = this.A00;
        C135466Wr c135466Wr = c136646ar.A0Q;
        if (c135466Wr != null) {
            c135466Wr.A01(extensionParams);
            return;
        }
        C0NH c0nhA0I = C18N.A0I(c136646ar.A18);
        EnumC32538FOo enumC32538FOo = extensionParams.A06;
        Preconditions.checkNotNull(enumC32538FOo);
        c0nhA0I.DBR(C136646ar.__redex_internal_original_name, AbstractC10760Rg.A0Z("Extensions: No extension controller to open ", enumC32538FOo._name));
    }

    @Override // p000X.EBB
    public void DAZ(View.OnClickListener onClickListener, MigColorScheme migColorScheme, String str, String str2) {
        View view = (View) this.A00.A0B;
        View viewA02 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0549);
        C93834aM c93834aM = (C93834aM) AbstractC272018e.A07(view.getContext(), 67082);
        C24750yX.A0H(migColorScheme, 1, str);
        c93834aM.A00(onClickListener, viewA02, null, migColorScheme, null, str, str2, -1, 1, false);
    }
}
