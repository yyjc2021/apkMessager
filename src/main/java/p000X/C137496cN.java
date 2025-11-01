package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation;
import com.facebook.messaging.montage.plugins.quickreplydataloader.montagepill.MontagePillQuickReplyDataLoaderImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6cN */
/* loaded from: classes4.dex */
public final class C137496cN {
    public AvatarGreetingQuickReplyDataLoaderImplementation A01;
    public FandomQuickReplyDataLoaderPluginImplementation A02;
    public LastMessageQuickReplyDataLoaderImplementation A03;
    public MontagePillQuickReplyDataLoaderImplementation A04;
    public String[] A05;
    public Object A06;
    public Object A07;
    public Object A08;
    public Object A09;
    public final Context A0B;
    public final FbUserSession A0C;
    public final C137476cL A0E;
    public final C4H2 A0D = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0A = C1YE.A01;

    public C137496cN(Context context, FbUserSession fbUserSession, C137476cL c137476cL) {
        this.A0B = context;
        this.A0C = fbUserSession;
        this.A0E = c137476cL;
    }

    public static boolean A00(C137496cN c137496cN) {
        boolean zA00;
        Boolean bool;
        if (c137496cN.A06 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137496cN.A0A;
            c1ye.A02("messaging.composer.quickreply.quickreplydataloader.avatargreetingquickreply.AvatarGreetingQuickReplyDataLoaderImplementation");
            try {
                try {
                    Boolean boolBZU = c137496cN.A0D.BZU("com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.ComposerQuickreplyQuickreplydataloaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181588ge.A00 != i || (bool = AbstractC181588ge.A01) == null) ? AbstractC181588ge.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137496cN.A01 = new AvatarGreetingQuickReplyDataLoaderImplementation(c137496cN.A0B, c137496cN.A0C, c137496cN.A0E);
                        c137496cN.A06 = C1Y5.A02;
                    } else {
                        c137496cN.A06 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137496cN.A06 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137496cN.A06 != C1Y5.A03;
    }

    public static boolean A01(C137496cN c137496cN) {
        boolean zA00;
        Boolean bool;
        if (c137496cN.A07 == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137496cN.A0A;
            c1ye.A02("messaging.composer.quickreply.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation");
            try {
                try {
                    Boolean boolBZU = c137496cN.A0D.BZU("com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.ComposerQuickreplyQuickreplydataloaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181588ge.A00 != i || (bool = AbstractC181588ge.A01) == null) ? AbstractC181588ge.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c137496cN.A0B;
                        C137476cL c137476cL = c137496cN.A0E;
                        FbUserSession fbUserSession = c137496cN.A0C;
                        AbstractC93764aE.A0j(1, context, c137476cL, fbUserSession);
                        FandomQuickReplyDataLoaderPluginImplementation fandomQuickReplyDataLoaderPluginImplementation = new FandomQuickReplyDataLoaderPluginImplementation();
                        fandomQuickReplyDataLoaderPluginImplementation.A00 = context;
                        fandomQuickReplyDataLoaderPluginImplementation.A03 = c137476cL;
                        fandomQuickReplyDataLoaderPluginImplementation.A01 = fbUserSession;
                        fandomQuickReplyDataLoaderPluginImplementation.A02 = C273518x.A00(16421);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137496cN.A02 = fandomQuickReplyDataLoaderPluginImplementation;
                        c137496cN.A07 = C1Y5.A02;
                    } else {
                        c137496cN.A07 = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137496cN.A07 = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137496cN.A07 != C1Y5.A03;
    }

    public static boolean A02(C137496cN c137496cN) {
        boolean zA00;
        Boolean bool;
        if (c137496cN.A08 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137496cN.A0A;
            c1ye.A02("messaging.composer.quickreply.quickreplydataloader.lastmessage.LastMessageQuickReplyDataLoaderImplementation");
            try {
                try {
                    Boolean boolBZU = c137496cN.A0D.BZU("com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.ComposerQuickreplyQuickreplydataloaderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181588ge.A00 != i || (bool = AbstractC181588ge.A01) == null) ? AbstractC181588ge.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137496cN.A03 = new LastMessageQuickReplyDataLoaderImplementation(c137496cN.A0B, c137496cN.A0C, c137496cN.A0E);
                        c137496cN.A08 = C1Y5.A02;
                    } else {
                        c137496cN.A08 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137496cN.A08 = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137496cN.A08 != C1Y5.A03;
    }

    public static boolean A03(C137496cN c137496cN) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137496cN.A09 == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137496cN.A0A;
            c1ye.A02("messaging.montage.quickreplydataloader.montagepill.MontagePillQuickReplyDataLoaderImplementation");
            try {
                try {
                    Boolean boolBZU = c137496cN.A0D.BZU("com.facebook.messaging.montage.plugins.quickreplydataloader.MontageQuickreplydataloaderKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC181598gh.A00;
                        if (i2 != i || (bool = AbstractC181598gh.A01) == null) {
                            if (AbstractC181598gh.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.montage.quickreplydataloader.MontageQuickreplydataloaderKillSwitch");
                                try {
                                    try {
                                        AbstractC181598gh.A01 = true;
                                        AbstractC181598gh.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC181598gh.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c137496cN.A04 = new MontagePillQuickReplyDataLoaderImplementation(c137496cN.A0B, c137496cN.A0C, c137496cN.A0E);
                        c137496cN.A09 = C1Y5.A02;
                    } else {
                        c137496cN.A09 = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c137496cN.A09 = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137496cN.A09 != C1Y5.A03;
    }
}
