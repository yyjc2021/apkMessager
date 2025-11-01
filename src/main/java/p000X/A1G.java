package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.InstructionsVoiceClipParams;
import com.facebook.messaging.audio.plugins.voiceclip.instructions.listener.InstructionsVoiceClipListenerImplementation;
import com.facebook.messaging.audio.plugins.voiceclip.orientation.LockOrientationVoiceClipListener;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* loaded from: classes5.dex */
public final class A1G {
    public Context A00;
    public FbUserSession A01;
    public C4H2 A02;
    public AbstractC90674Kz A03;
    public InstructionsVoiceClipListenerImplementation A04;
    public LockOrientationVoiceClipListener A05;
    public C205599pA A06;
    public InterfaceC161457h9 A07;
    public EBB A08;
    public C1YE A09;
    public Object A0A;
    public Object A0B;

    public static boolean A00(A1G a1g) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (a1g.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a1g.A09;
            c1ye.A02("messaging.audio.voiceclip.instructions.listener.InstructionsVoiceClipListenerImplementation");
            try {
                try {
                    C4H2 c4h2 = a1g.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && C18N.A1X(C1CO.A0B(a1g.A01, 1), 36313055134947842L)) {
                        EBB ebb = a1g.A08;
                        C24750yX.A0G(ebb, 1);
                        InstructionsVoiceClipListenerImplementation instructionsVoiceClipListenerImplementation = new InstructionsVoiceClipListenerImplementation();
                        instructionsVoiceClipListenerImplementation.A04 = ebb;
                        InstructionsVoiceClipParams instructionsVoiceClipParams = new InstructionsVoiceClipParams();
                        instructionsVoiceClipParams.A00 = 2132033402;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        instructionsVoiceClipListenerImplementation.A03 = instructionsVoiceClipParams;
                        InstructionsVoiceClipParams instructionsVoiceClipParams2 = new InstructionsVoiceClipParams();
                        instructionsVoiceClipParams2.A00 = 2132033405;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        instructionsVoiceClipListenerImplementation.A01 = instructionsVoiceClipParams2;
                        InstructionsVoiceClipParams instructionsVoiceClipParams3 = new InstructionsVoiceClipParams();
                        instructionsVoiceClipParams3.A00 = 2132033406;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        instructionsVoiceClipListenerImplementation.A02 = instructionsVoiceClipParams3;
                        InstructionsVoiceClipParams instructionsVoiceClipParams4 = new InstructionsVoiceClipParams();
                        instructionsVoiceClipParams4.A00 = 2132033404;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        instructionsVoiceClipListenerImplementation.A00 = instructionsVoiceClipParams4;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        a1g.A04 = instructionsVoiceClipListenerImplementation;
                        a1g.A0A = C1Y5.A02;
                    } else {
                        a1g.A0A = C1Y5.A03;
                    }
                } catch (Exception e) {
                    a1g.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return a1g.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0083 A[Catch: Exception -> 0x0088, all -> 0x008e, TRY_LEAVE, TryCatch #0 {Exception -> 0x0088, blocks: (B:44:0x0016, B:46:0x001a, B:48:0x0020, B:56:0x003a, B:58:0x004d, B:60:0x005c, B:62:0x007c, B:63:0x0083, B:49:0x0025, B:51:0x002b, B:53:0x002f, B:54:0x0034), top: B:75:0x0016, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(A1G a1g) {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (a1g.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = a1g.A09;
            c1ye.A02(AbstractC93724aA.A00(1345));
            try {
                try {
                    C4H2 c4h2 = a1g.A02;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Context context = a1g.A00;
                        if (C18N.A1X(C1CO.A0B(a1g.A01, 1), 36320846205174668L) || !C18N.A1X(C1CO.A08(), 36313055135996422L)) {
                            a1g.A0B = C1Y5.A03;
                        } else {
                            C24750yX.A0G(context, 1);
                            LockOrientationVoiceClipListener lockOrientationVoiceClipListener = new LockOrientationVoiceClipListener();
                            lockOrientationVoiceClipListener.A00 = context;
                            lockOrientationVoiceClipListener.A01 = ((C186188pa) C271918d.A00(65538).get()).A00(context);
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            a1g.A05 = lockOrientationVoiceClipListener;
                            a1g.A0B = C1Y5.A02;
                        }
                    }
                } catch (Exception e) {
                    a1g.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return a1g.A0B != C1Y5.A03;
    }
}
