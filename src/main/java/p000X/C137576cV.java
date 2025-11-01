package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation;
import com.facebook.messaging.business.plugins.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation;
import com.facebook.messaging.editmessage.plugins.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C137576cV {
    public InstructionsVoiceClipTopSheetContainerImplementation A00;
    public WhatsAppNumberSharingTopSheetContainerImplementation A01;
    public SAYTTopSheetContainerImplementation A02;
    public SuggestedReplyTopSheetContainerImplementation A03;
    public OrcaEditMessageComposerTopSheetContainerImplementation A04;
    public BusinessInboxComposerTopSheetContainerImplementation A05;
    public MoveToSpamInstructionComposerTopSheet A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public final Context A0E;
    public final FbUserSession A0F;
    public final C136706ay A0G;
    public final InterfaceC161457h9 A0H;
    public final EBB A0I;
    public final C0X0 A0K;
    public final AbstractC90674Kz A0M;
    public final InterfaceC161447h8 A0N;
    public final C4H2 A0L = C1Y9.A02;
    public final C1YE A0J = C1YE.A01;

    public C137576cV(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136706ay c136706ay, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb) {
        this.A0E = context;
        this.A0I = ebb;
        this.A0N = interfaceC161447h8;
        this.A0H = interfaceC161457h9;
        this.A0G = c136706ay;
        this.A0K = c0x0;
        this.A0M = abstractC90674Kz;
        this.A0F = fbUserSession;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0058 A[Catch: Exception -> 0x005d, all -> 0x0063, TRY_LEAVE, TryCatch #1 {Exception -> 0x005d, blocks: (B:5:0x0014, B:7:0x001c, B:15:0x0036, B:17:0x0047, B:19:0x0051, B:20:0x0058, B:8:0x0021, B:10:0x0027, B:12:0x002b, B:13:0x0030), top: B:32:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A00(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.audio.voiceclip.instructions.topsheet.InstructionsVoiceClipTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c137576cV.A0F;
                        if (C18N.A1X(C1CO.A0B(fbUserSession, 1), 36313055134947842L)) {
                            InstructionsVoiceClipTopSheetContainerImplementation instructionsVoiceClipTopSheetContainerImplementation = new InstructionsVoiceClipTopSheetContainerImplementation();
                            instructionsVoiceClipTopSheetContainerImplementation.A00 = fbUserSession;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c137576cV.A00 = instructionsVoiceClipTopSheetContainerImplementation;
                            c137576cV.A07 = C1Y5.A02;
                        } else {
                            c137576cV.A07 = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    c137576cV.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A07 != C1Y5.A03;
    }

    public static boolean A01(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A08 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.business.ads.whatsappnumbersharing.topsheetcontainer.WhatsAppNumberSharingTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.BusinessAdsWhatsappnumbersharingKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180338dt.A00 != i || (bool = AbstractC180338dt.A01) == null) ? AbstractC180338dt.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137576cV.A0E;
                        EBB ebb = c137576cV.A0I;
                        C136706ay c136706ay = c137576cV.A0G;
                        FbUserSession fbUserSession = c137576cV.A0F;
                        C18Q.A0J(1, context, ebb, c136706ay, fbUserSession);
                        WhatsAppNumberSharingTopSheetContainerImplementation whatsAppNumberSharingTopSheetContainerImplementation = new WhatsAppNumberSharingTopSheetContainerImplementation();
                        whatsAppNumberSharingTopSheetContainerImplementation.A00 = context;
                        whatsAppNumberSharingTopSheetContainerImplementation.A05 = ebb;
                        whatsAppNumberSharingTopSheetContainerImplementation.A03 = c136706ay;
                        whatsAppNumberSharingTopSheetContainerImplementation.A01 = fbUserSession;
                        whatsAppNumberSharingTopSheetContainerImplementation.A07 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137576cV.A01 = whatsAppNumberSharingTopSheetContainerImplementation;
                        c137576cV.A08 = C1Y5.A02;
                    } else {
                        c137576cV.A08 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137576cV.A08 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A08 != C1Y5.A03;
    }

    public static boolean A02(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A09 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.business.suggestasyoutype.topsheetcontainer.SAYTTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.business.plugins.suggestasyoutype.SAYTKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180318dr.A00 != i || (bool = AbstractC180318dr.A01) == null) ? AbstractC180318dr.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        EBB ebb = c137576cV.A0I;
                        C0X0 c0x0 = c137576cV.A0K;
                        FbUserSession fbUserSession = c137576cV.A0F;
                        Context context = c137576cV.A0E;
                        AbstractC90674Kz abstractC90674Kz = c137576cV.A0M;
                        C136706ay c136706ay = c137576cV.A0G;
                        SAYTTopSheetContainerImplementation sAYTTopSheetContainerImplementation = new SAYTTopSheetContainerImplementation();
                        sAYTTopSheetContainerImplementation.A00 = context;
                        sAYTTopSheetContainerImplementation.A02 = fbUserSession;
                        sAYTTopSheetContainerImplementation.A09 = c136706ay.A00.A0P.B0P();
                        sAYTTopSheetContainerImplementation.A08 = ebb;
                        sAYTTopSheetContainerImplementation.A01 = c0x0;
                        sAYTTopSheetContainerImplementation.A03 = C271918d.A00(115339);
                        sAYTTopSheetContainerImplementation.A04 = C271918d.A00(115338);
                        sAYTTopSheetContainerImplementation.A06 = C41863Jqj.A00(context, fbUserSession, abstractC90674Kz);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137576cV.A02 = sAYTTopSheetContainerImplementation;
                        c137576cV.A09 = C1Y5.A02;
                    } else {
                        c137576cV.A09 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137576cV.A09 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A09 != C1Y5.A03;
    }

    public static boolean A03(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.business.suggestedreply.topsheetcontainer.SuggestedReplyTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.business.plugins.suggestedreply.SuggestedReplyKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180308dq.A00 != i || (bool = AbstractC180308dq.A01) == null) ? AbstractC180308dq.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C136706ay c136706ay = c137576cV.A0G;
                        EBB ebb = c137576cV.A0I;
                        C0X0 c0x0 = c137576cV.A0K;
                        Context context = c137576cV.A0E;
                        FbUserSession fbUserSession = c137576cV.A0F;
                        C18Q.A0J(1, c136706ay, ebb, c0x0, context);
                        C24750yX.A0G(fbUserSession, 5);
                        SuggestedReplyTopSheetContainerImplementation suggestedReplyTopSheetContainerImplementation = new SuggestedReplyTopSheetContainerImplementation();
                        suggestedReplyTopSheetContainerImplementation.A06 = ebb;
                        suggestedReplyTopSheetContainerImplementation.A01 = c0x0;
                        suggestedReplyTopSheetContainerImplementation.A00 = context;
                        suggestedReplyTopSheetContainerImplementation.A02 = fbUserSession;
                        suggestedReplyTopSheetContainerImplementation.A03 = C273318u.A00(115336);
                        suggestedReplyTopSheetContainerImplementation.A07 = AbstractC93734aB.A0m(c136706ay.A00.A0P);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137576cV.A03 = suggestedReplyTopSheetContainerImplementation;
                        c137576cV.A0A = C1Y5.A02;
                    } else {
                        c137576cV.A0A = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137576cV.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0086 A[Catch: Exception -> 0x008b, all -> 0x0091, TRY_LEAVE, TryCatch #1 {Exception -> 0x008b, blocks: (B:5:0x0017, B:7:0x001f, B:15:0x0039, B:17:0x0052, B:18:0x0054, B:20:0x005a, B:23:0x007f, B:24:0x0086, B:8:0x0024, B:10:0x002a, B:12:0x002e, B:13:0x0033), top: B:36:0x0017, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            String strA00 = AbstractC165597oP.A00(167);
            c1ye.A02("messaging.editmessage.editmessage.composertopsheet.OrcaEditMessageComposerTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU(strA00);
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8YR.A00 != i || (bool = C8YR.A01) == null) ? C8YR.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c137576cV.A0F;
                        Context context = c137576cV.A0E;
                        InterfaceC161457h9 interfaceC161457h9 = c137576cV.A0H;
                        C24750yX.A0G(interfaceC161457h9, 2);
                        C178908b1 c178908b1 = (C178908b1) AbstractC272018e.A05(67905);
                        C180208df c180208dfA00 = C136696ax.A00(interfaceC161457h9);
                        if (c178908b1.A01(c180208dfA00 != null ? c180208dfA00.A02 : null)) {
                            EBB ebb = c137576cV.A0I;
                            C136706ay c136706ay = c137576cV.A0G;
                            C24750yX.A0G(context, 1);
                            AbstractC93764aE.A0k(2, ebb, c136706ay, fbUserSession);
                            OrcaEditMessageComposerTopSheetContainerImplementation orcaEditMessageComposerTopSheetContainerImplementation = new OrcaEditMessageComposerTopSheetContainerImplementation();
                            orcaEditMessageComposerTopSheetContainerImplementation.A00 = context;
                            orcaEditMessageComposerTopSheetContainerImplementation.A03 = ebb;
                            orcaEditMessageComposerTopSheetContainerImplementation.A01 = fbUserSession;
                            orcaEditMessageComposerTopSheetContainerImplementation.A04 = AbstractC93734aB.A0m(c136706ay.A00.A0P);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c137576cV.A04 = orcaEditMessageComposerTopSheetContainerImplementation;
                            c137576cV.A0B = C1Y5.A02;
                        } else {
                            c137576cV.A0B = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    c137576cV.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A0B != C1Y5.A03;
    }

    public static boolean A05(C137576cV c137576cV) {
        boolean zBooleanValue;
        if (c137576cV.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.nativepagereply.core.composertopsheetcontainer.BusinessInboxComposerTopSheetContainerImplementation");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.nativepagereply.plugins.core.BusinessInboxCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C2AN.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C2AN.A01(c1ye, atomicIntegerA15, i);
                    }
                    if (zBooleanValue && ((C2AO) C272118f.A01(66068)).A09()) {
                        Context context = c137576cV.A0E;
                        EBB ebb = c137576cV.A0I;
                        C136706ay c136706ay = c137576cV.A0G;
                        BusinessInboxComposerTopSheetContainerImplementation businessInboxComposerTopSheetContainerImplementation = new BusinessInboxComposerTopSheetContainerImplementation();
                        businessInboxComposerTopSheetContainerImplementation.A03 = c136706ay.A00.A0P.Af5();
                        businessInboxComposerTopSheetContainerImplementation.A02 = ebb;
                        businessInboxComposerTopSheetContainerImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137576cV.A05 = businessInboxComposerTopSheetContainerImplementation;
                        c137576cV.A0C = C1Y5.A02;
                    } else {
                        c137576cV.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137576cV.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A0C != C1Y5.A03;
    }

    public static boolean A06(C137576cV c137576cV) {
        boolean zA00;
        Boolean bool;
        if (c137576cV.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137576cV.A0J;
            c1ye.A02("messaging.nativepagereply.spam.spamfolder.topsheet.MoveToSpamInstructionComposerTopSheet");
            try {
                try {
                    Boolean boolBZU = c137576cV.A0L.BZU("com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.SpamFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140116h4.A00 != i || (bool = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137576cV.A06 = new MoveToSpamInstructionComposerTopSheet();
                        c137576cV.A0D = C1Y5.A02;
                    } else {
                        c137576cV.A0D = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137576cV.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137576cV.A0D != C1Y5.A03;
    }
}
