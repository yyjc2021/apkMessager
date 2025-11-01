package p000X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation;
import com.facebook.messaging.composer.model.ComposerTopSheetOpenParams;
import com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet;
import com.facebook.messaging.threadview.scheme.interfaces.ThreadViewColorScheme;
import com.facebook.systrace.Systrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137556cT {
    public ThreadViewColorScheme A00;
    public final FbUserSession A01;
    public final C273418w A02;
    public final C137586cW A03;
    public final HashMap A04;
    public final ViewGroup A05;

    public C137556cT(ViewGroup viewGroup, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136706ay c136706ay, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        C24750yX.A0G(viewGroup, 1);
        C24750yX.A0G(ebb, 2);
        C24750yX.A0G(interfaceC161457h9, 4);
        C24750yX.A0G(c136706ay, 5);
        C24750yX.A0G(c0x0, 6);
        C24750yX.A0G(abstractC90674Kz, 7);
        C24750yX.A0G(fbUserSession, 8);
        this.A05 = viewGroup;
        this.A01 = fbUserSession;
        this.A02 = C273318u.A00(67883);
        this.A03 = new C137586cW((C137566cU) C1Y5.A00("com_facebook_messaging_composer_plugins_interfaces_topsheetcontainer_ComposerTopSheetContainerInterfaceSpec", "All", new Object[]{viewGroup.getContext(), ebb, interfaceC161447h8, interfaceC161457h9, c136706ay, c0x0, abstractC90674Kz, fbUserSession}));
        this.A00 = c136706ay.A00.A0P.Af5();
        this.A04 = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01ae A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final C7T8 A00(FbUserSession fbUserSession, ComposerTopSheetOpenParams composerTopSheetOpenParams, C137556cT c137556cT, String str) {
        long j;
        LithoView lithoView;
        long j2;
        boolean zA0F;
        C137576cV c137576cV = c137556cT.A03.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c137576cV.A0J;
        c1ye.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "createView");
        try {
            try {
                try {
                    if (str.equals("business_inbox_replies") && C137576cV.A05(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation", "createView");
                        BusinessInboxComposerTopSheetContainerImplementation businessInboxComposerTopSheetContainerImplementation = c137576cV.A05;
                        lithoView = new LithoView(c137576cV.A0E, (AttributeSet) null);
                        businessInboxComposerTopSheetContainerImplementation.A01 = lithoView;
                        if (zA0F) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("voice_clip") && C137576cV.A00(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.audio.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation", "createView");
                        try {
                            try {
                                InstructionsVoiceClipTopSheetContainerImplementation instructionsVoiceClipTopSheetContainerImplementation = c137576cV.A00;
                                C136706ay c136706ay = c137576cV.A0G;
                                Context context = c137576cV.A0E;
                                C24750yX.A0I(c136706ay, context);
                                instructionsVoiceClipTopSheetContainerImplementation.A02 = c136706ay.A00.A0P.Af5();
                                instructionsVoiceClipTopSheetContainerImplementation.A01 = new LithoView(context, (AttributeSet) null);
                                InstructionsVoiceClipTopSheetContainerImplementation.A00(context, instructionsVoiceClipTopSheetContainerImplementation, null);
                                lithoView = instructionsVoiceClipTopSheetContainerImplementation.A01;
                                C18P.A18(c1ye);
                                if (lithoView == null) {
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
                    } else if (str.equals("suggested_reply") && C137576cV.A03(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation", "createView");
                        SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation = c137576cV.A03;
                        lithoView = new LithoView(suggestedReplyTopSheetContainerImplementation.A00, (AttributeSet) null);
                        suggestedReplyTopSheetContainerImplementation.A04 = lithoView;
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("biim_suggest_as_you_type") && C137576cV.A02(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation", "createView");
                        SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation = c137576cV.A02;
                        lithoView = new LithoView(sAYTTopSheetContainerImplementation.A00, (AttributeSet) null);
                        sAYTTopSheetContainerImplementation.A05 = lithoView;
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("whatsapp_number_sharing") && C137576cV.A01(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.business.ads.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation", "createView");
                        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = c137576cV.A01;
                        lithoView = new LithoView(whatsAppNumberSharingTopSheetContainerImplementation.A00, (AttributeSet) null);
                        whatsAppNumberSharingTopSheetContainerImplementation.A02 = lithoView;
                        whatsAppNumberSharingTopSheetContainerImplementation.A06 = whatsAppNumberSharingTopSheetContainerImplementation.A03.A00.A0P.Af5();
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else if (str.equals("orca_edit_message") && C137576cV.A04(c137576cV)) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.editmessage.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation", "createView");
                        OrcaEditMessageComposerTopSheetContainerImplementation orcaEditMessageComposerTopSheetContainerImplementation = c137576cV.A04;
                        lithoView = new LithoView(orcaEditMessageComposerTopSheetContainerImplementation.A00, (AttributeSet) null);
                        orcaEditMessageComposerTopSheetContainerImplementation.A02 = lithoView;
                        j2 = c1ye.A00;
                        if (Systrace.A0F(j2)) {
                            C0CT.A00(j2, 820237276);
                        }
                    } else {
                        if (!str.equals("business_inbox_spam_instruction") || !C137576cV.A06(c137576cV)) {
                            return null;
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.nativepagereply.spam.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet", "createView");
                        try {
                            try {
                                MoveToSpamInstructionComposerTopSheet moveToSpamInstructionComposerTopSheet = c137576cV.A06;
                                Context context2 = c137576cV.A0E;
                                C136706ay c136706ay2 = c137576cV.A0G;
                                InterfaceC161457h9 interfaceC161457h9 = c137576cV.A0H;
                                FbUserSession fbUserSession2 = c137576cV.A0F;
                                EBB ebb = c137576cV.A0I;
                                C24750yX.A0G(context2, 0);
                                C18Q.A0J(1, c136706ay2, interfaceC161457h9, fbUserSession2, ebb);
                                moveToSpamInstructionComposerTopSheet.A01 = c136706ay2.A00.A0P.Af5();
                                moveToSpamInstructionComposerTopSheet.A00 = new LithoView(context2, (AttributeSet) null);
                                C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h9);
                                MoveToSpamInstructionComposerTopSheet.A00(context2, fbUserSession2, ebb, c180208dfA00 != null ? c180208dfA00.A01 : null, moveToSpamInstructionComposerTopSheet);
                                lithoView = moveToSpamInstructionComposerTopSheet.A00;
                                C18P.A18(c1ye);
                                c1ye.A00();
                                if (lithoView == null) {
                                    return null;
                                }
                            } catch (Exception e2) {
                                throw e2;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                            C0CT.A00(j, 820237276);
                            throw th;
                        }
                    }
                    C273418w.A0G(c137556cT.A02);
                    C7T8 c7t8 = new C7T8();
                    c7t8.A01 = fbUserSession;
                    c7t8.A00 = lithoView;
                    c7t8.A02 = composerTopSheetOpenParams;
                    C271918d.A00(67884).get();
                    C7YX c7yx = new C7YX();
                    c7yx.A00 = lithoView;
                    C113475Ty c113475Ty = new C113475Ty((C113465Tw) C271918d.A00(49282).get());
                    c113475Ty.A09(C7YX.A02);
                    c113475Ty.A05 = true;
                    c113475Ty.A02();
                    c113475Ty.A0A(new C39030If2(c7yx));
                    c7yx.A01 = c113475Ty;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c7t8.A03 = c7yx;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c137556cT.A04.put(str, c7t8);
                    c137556cT.A05.addView(lithoView, new ViewGroup.LayoutParams(-1, -2));
                    return c7t8;
                } finally {
                    th = th;
                    j = c1ye.A00;
                    if (!Systrace.A0F(j)) {
                    }
                    C0CT.A00(j, 820237276);
                    throw th;
                }
            } catch (Exception e3) {
                throw e3;
            }
        } finally {
            c1ye.A00();
        }
    }

    public final void A01() {
        Iterator it = this.A04.keySet().iterator();
        while (it.hasNext()) {
            A02((String) C18N.A0o(it));
        }
    }

    public final void A02(String str) {
        C24750yX.A0G(str, 0);
        C7T8 c7t8 = (C7T8) this.A04.get(str);
        if (c7t8 == null || !c7t8.A04) {
            return;
        }
        c7t8.A04 = false;
        c7t8.A03.A01.A07(0.0d);
        C137576cV c137576cV = this.A03.A00.A00;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = c137576cV.A0J;
        c1ye.A05("messaging.composer.topsheetcontainer.ComposerTopSheetContainerInterfaceSpec", "onTopSheetHidden");
        try {
            if (str.equals("business_inbox_replies") && C137576cV.A05(c137576cV)) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation", "onTopSheetHidden");
                try {
                    try {
                        ((C136726b0) c137576cV.A05.A02).A00.A1a();
                        C18P.A18(c1ye);
                    } catch (Exception e) {
                        throw e;
                    }
                } catch (Throwable th) {
                    C18P.A18(c1ye);
                    throw th;
                }
            }
        } finally {
            c1ye.A00();
        }
    }
}
