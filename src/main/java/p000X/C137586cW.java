package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.model.SuggestedReplyOpenTopSheetParams;
import com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.6cW */
/* loaded from: classes4.dex */
public final class C137586cW {
    public final C137566cU A00;

    public C137586cW(C137566cU c137566cU) {
        this.A00 = c137566cU;
    }

    public void A00(ComposerTopSheetOpenParams composerTopSheetOpenParams, String str) {
        long j;
        long j2;
        boolean zA0F;
        C137576cV c137576cV = this.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c137576cV.A0J;
        c1ye.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "onTopSheetOpened");
        try {
            try {
                try {
                    if (str.equals("business_inbox_replies") && C137576cV.A05(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation", "onTopSheetOpened");
                        BusinessInboxComposerTopSheetContainerImplementation.A00(c137576cV.A0F, composerTopSheetOpenParams, c137576cV.A05);
                    } else if (str.equals("voice_clip") && C137576cV.A00(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.audio.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation", "onTopSheetOpened");
                        InstructionsVoiceClipTopSheetContainerImplementation instructionsVoiceClipTopSheetContainerImplementation = c137576cV.A00;
                        Context context = c137576cV.A0E;
                        C24750yX.A0G(context, 1);
                        InstructionsVoiceClipTopSheetContainerImplementation.A00(context, instructionsVoiceClipTopSheetContainerImplementation, composerTopSheetOpenParams);
                    } else if (str.equals("suggested_reply") && C137576cV.A03(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation", "onTopSheetOpened");
                        SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation = c137576cV.A03;
                        suggestedReplyTopSheetContainerImplementation.A05 = composerTopSheetOpenParams;
                        SuggestedReplyTopSheetContainerImplementation.A00(suggestedReplyTopSheetContainerImplementation.A02, suggestedReplyTopSheetContainerImplementation);
                    } else if (str.equals("biim_suggest_as_you_type") && C137576cV.A02(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation", "onTopSheetOpened");
                        SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation = c137576cV.A02;
                        SuggestedReplyOpenTopSheetParams suggestedReplyOpenTopSheetParams = composerTopSheetOpenParams instanceof SuggestedReplyOpenTopSheetParams ? (SuggestedReplyOpenTopSheetParams) composerTopSheetOpenParams : null;
                        sAYTTopSheetContainerImplementation.A07 = suggestedReplyOpenTopSheetParams;
                        SAYTTopSheetContainerImplementation.A01(sAYTTopSheetContainerImplementation, suggestedReplyOpenTopSheetParams);
                    } else if (str.equals("whatsapp_number_sharing") && C137576cV.A01(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.ads.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation", "onTopSheetOpened");
                        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = c137576cV.A01;
                        whatsAppNumberSharingTopSheetContainerImplementation.A04 = composerTopSheetOpenParams;
                        C24750yX.A0K(composerTopSheetOpenParams, "null cannot be cast to non-null type com.facebook.messaging.business.ads.whatsapp.model.WhatsAppNumberSharingTopSheetOpenParams");
                        AbstractC93764aE.A0x(whatsAppNumberSharingTopSheetContainerImplementation, composerTopSheetOpenParams);
                    } else {
                        if (!str.equals("orca_edit_message") || !C137576cV.A04(c137576cV)) {
                            if (str.equals("business_inbox_spam_instruction") && C137576cV.A06(c137576cV)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.nativepagereply.spam.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet", "onTopSheetOpened");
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
                                } finally {
                                    th = th;
                                    j = c1ye.A00;
                                    if (!Systrace.A0F(j)) {
                                    }
                                    C0CT.A00(j, 820237276);
                                    throw th;
                                }
                            }
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.editmessage.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation", "onTopSheetOpened");
                        OrcaEditMessageComposerTopSheetContainerImplementation orcaEditMessageComposerTopSheetContainerImplementation = c137576cV.A04;
                        OrcaEditMessageComposerTopSheetContainerImplementation.A00(orcaEditMessageComposerTopSheetContainerImplementation.A01, orcaEditMessageComposerTopSheetContainerImplementation);
                    }
                    if (zA0F) {
                        C0CT.A00(j2, 820237276);
                    }
                } catch (Exception e2) {
                    throw e2;
                }
            } catch (Throwable th) {
                th = th;
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
