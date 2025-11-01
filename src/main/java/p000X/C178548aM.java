package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.litho.ComponentsSystrace;
import com.facebook.messaging.aibot.plugins.core.memu.messagedecoration.MemuOnboardingXmaLoggingDecoration;
import com.facebook.messaging.aibot.plugins.core.search.decoration.AISearchXmaDecoration;
import com.facebook.messaging.attachments.ImageAttachmentData;
import com.facebook.messaging.attachments.ImageAttachmentUris;
import com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.messagedecoration.CommunityMessagingInThreadTranslationMessageDecoration;
import com.facebook.messaging.communitymessaging.plugins.multireact.messagewrapperdecoration.MessageMultiReactPillWrapper;
import com.facebook.messaging.communitymessaging.plugins.vpvd.messagedecoration.CommunityMessagingMessageDecorationVpvdLoggingImplementation;
import com.facebook.messaging.ephemeral.plugins.ephemeralmessages.disablecomponent.DisableMessageDecoration;
import com.facebook.messaging.model.attachment.Attachment;
import com.facebook.messaging.model.attribution.ContentAppAttribution;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessageRepliedTo;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.powerups.plugins.fire.messagewrapperdecoration.FireMessageWrapperDecoration;
import com.facebook.messaging.powerupsavatar.plugins.common.messagedecoration.AvatarPowerUpDecoration;
import com.facebook.messaging.publicchats.plugins.seencount.messagewrapperdecoration.BroadcastChannelSeenCountMessageWrapper;
import com.facebook.messaging.publicchats.plugins.sharetostory.sharetostorybutton.ShareToStoryButtonDecoration;
import com.facebook.messaging.publicchats.plugins.threadview.multireactionslongpressnux.MultiReactionsLongPressNuxImplementation;
import com.facebook.messaging.replies.plugins.replies.messagedecoration.ReplyContextMessageDecoration;
import com.facebook.messaging.threadview.plugins.interfaceextensions.gutter.GutterDecoration;
import com.facebook.messaging.threadview.plugins.interfaceextensions.pill.MessagePillsDecoration;
import com.facebook.messaging.threadview.plugins.messagedetails.decoration.ExpandDetailsDecoration;
import com.facebook.messaging.xma.logging.plugins.messagewrapperdecoration.xmaeventsloggingmessagewrapperdecoration.XmaEventsLoggingMessageWrapperDecorationImplementation;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.orca.R;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.stickers.model.Sticker;
import com.facebook.systrace.Systrace;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.threadview.model.attribution.AttributionApp;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.8aM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C178548aM {
    public int[] A01;
    public MemuOnboardingXmaLoggingDecoration A02;
    public AISearchXmaDecoration A03;
    public CommunityMessagingInThreadTranslationMessageDecoration A04;
    public MessageMultiReactPillWrapper A05;
    public CommunityMessagingMessageDecorationVpvdLoggingImplementation A06;
    public DisableMessageDecoration A07;
    public BroadcastChannelSeenCountMessageWrapper A08;
    public ReplyContextMessageDecoration A09;
    public GutterDecoration A0A;
    public ExpandDetailsDecoration A0B;
    public XmaEventsLoggingMessageWrapperDecorationImplementation A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public Object A0I;
    public Object A0J;
    public Object A0K;
    public Object A0L;
    public Object A0M;
    public Object A0N;
    public Object A0O;
    public Object A0P;
    public Object A0Q;
    public Object A0R;
    public Object A0S;
    public Object A0T;
    public Object A0U;
    public Object A0V;
    public Object A0W;
    public Object A0X;
    public Object A0Y;
    public Object A0Z;
    public Object A0a;
    public Object A0b;
    public Object A0c;
    public Object A0d;
    public Object A0e;
    public Object A0f;
    public Object A0g;
    public Object A0h;
    public final Context A0j;
    public final C0X0 A0k;
    public final FbUserSession A0l;
    public final AbstractC90674Kz A0n;
    public final InterfaceC187048r6 A0o;
    public final InterfaceC30123E9j A0p;
    public final InterfaceC21980Add A0q;
    public final InterfaceC141096ir A0r;
    public final C134776Tz A0s;
    public final InterfaceC165037nE A0t;
    public final InterfaceC22326Ajn A0u;
    public final InterfaceC22117Afz A0v;
    public final InterfaceC21989Adm A0w;
    public final InterfaceC21992Adp A0x;
    public final InterfaceC21994Adr A0y;
    public final C178368a2 A0z;
    public final C181488gO A10;
    public final EnumC182458iJ A11;
    public final C6T8 A12;
    public final Sticker A13;
    public final Capabilities A14;
    public final C28u A15;
    public final EnumC49622Gn A16;
    public final boolean A17;
    public final boolean A18;
    public final C4H2 A0m = C1Y9.A02;
    public int A00 = -1;
    public final C1YE A0i = C1YE.A01;

    public C178548aM(Context context, C0X0 c0x0, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC187048r6 interfaceC187048r6, InterfaceC30123E9j interfaceC30123E9j, InterfaceC21980Add interfaceC21980Add, InterfaceC141096ir interfaceC141096ir, C134776Tz c134776Tz, InterfaceC165037nE interfaceC165037nE, InterfaceC22326Ajn interfaceC22326Ajn, InterfaceC22117Afz interfaceC22117Afz, InterfaceC21989Adm interfaceC21989Adm, InterfaceC21992Adp interfaceC21992Adp, InterfaceC21994Adr interfaceC21994Adr, C178368a2 c178368a2, C181488gO c181488gO, EnumC182458iJ enumC182458iJ, C6T8 c6t8, Sticker sticker, Capabilities capabilities, C28u c28u, EnumC49622Gn enumC49622Gn, boolean z, boolean z2) {
        this.A0j = context;
        this.A10 = c181488gO;
        this.A11 = enumC182458iJ;
        this.A14 = capabilities;
        this.A0o = interfaceC187048r6;
        this.A15 = c28u;
        this.A16 = enumC49622Gn;
        this.A0z = c178368a2;
        this.A13 = sticker;
        this.A0k = c0x0;
        this.A0n = abstractC90674Kz;
        this.A0s = c134776Tz;
        this.A0t = interfaceC165037nE;
        this.A0q = interfaceC21980Add;
        this.A0p = interfaceC30123E9j;
        this.A0v = interfaceC22117Afz;
        this.A0w = interfaceC21989Adm;
        this.A0x = interfaceC21992Adp;
        this.A0y = interfaceC21994Adr;
        this.A0u = interfaceC22326Ajn;
        this.A12 = c6t8;
        this.A0r = interfaceC141096ir;
        this.A17 = z;
        this.A18 = z2;
        this.A0l = fbUserSession;
    }

    @NeverInline
    public static AISearchXmaDecoration A00(FbUserSession fbUserSession, InterfaceC187048r6 interfaceC187048r6, C181488gO c181488gO) {
        C24750yX.A0J(interfaceC187048r6, fbUserSession);
        AISearchXmaDecoration aISearchXmaDecoration = new AISearchXmaDecoration();
        aISearchXmaDecoration.A02 = c181488gO;
        aISearchXmaDecoration.A01 = interfaceC187048r6;
        aISearchXmaDecoration.A00 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return aISearchXmaDecoration;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x0059, all -> 0x005f, TryCatch #0 {Exception -> 0x0059, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0037, B:17:0x0043, B:18:0x0045, B:20:0x0049, B:21:0x0054, B:14:0x0034, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:36:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A01(C178548aM c178548aM) {
        boolean zBooleanValue;
        Object obj;
        if (c178548aM.A0D == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.aibot.core.memu.messagedecoration.MemuOnboardingXmaLoggingDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5TB.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        BotResponseMetadata botResponseMetadata = c181488gO.A03.A0o;
                        if ((botResponseMetadata != null ? botResponseMetadata.A02 : null) == EnumC142716lv.A02) {
                            c178548aM.A02 = new MemuOnboardingXmaLoggingDecoration(c178548aM.A0l, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178548aM.A0D = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0D = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0D != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005f A[Catch: Exception -> 0x0071, all -> 0x0077, TryCatch #1 {Exception -> 0x0071, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x003d, B:17:0x0041, B:19:0x0047, B:21:0x004d, B:27:0x0062, B:28:0x006e, B:26:0x005f, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:42:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A02(C178548aM c178548aM) {
        boolean zBooleanValue;
        Object obj;
        long j;
        InterfaceC22304AjR interfaceC22304AjR;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y;
        if (c178548aM.A0E == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.aibot.core.search.decoration.AISearchXmaDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.aibot.plugins.core.AiBotKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C5TB.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C5TB.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message == null || (interfaceC22304AjR = message.A09) == null || (c118265hNBG0 = interfaceC22304AjR.BG0()) == null || (c118275hOA0y = c118265hNBG0.A0y()) == null) {
                            obj = C1Y5.A03;
                            c178548aM.A0E = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            int intValue = c118275hOA0y.getIntValue(1208616083);
                            if (Integer.valueOf(intValue) != null && intValue == 3008) {
                                c178548aM.A03 = A00(c178548aM.A0l, c178548aM.A0o, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178548aM.A0E = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0E = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #2 {Exception -> 0x006a, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x005e, B:26:0x0060, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:30:0x0066, B:31:0x0069), top: B:45:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A03(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178548aM.A0F == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.bloksxma.threadview.decoration.BloksXmaAttachmentDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.bloksxma.plugins.threadview.BloksxmaThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178638aY.A00;
                        if (i2 != i || (bool = AbstractC178638aY.A01) == null) {
                            if (AbstractC178638aY.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.bloksxma.threadview.BloksxmaThreadviewKillSwitch");
                                try {
                                    try {
                                        AbstractC178638aY.A01 = true;
                                        AbstractC178638aY.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178638aY.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0Y ? C1Y5.A02 : C1Y5.A03;
                        c178548aM.A0F = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0F = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009b A[Catch: Exception -> 0x00bc, all -> 0x00c2, TryCatch #1 {Exception -> 0x00bc, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x005b, B:19:0x005f, B:21:0x0065, B:31:0x009e, B:33:0x00a2, B:35:0x00a8, B:37:0x00ae, B:38:0x00b9, B:29:0x009a, B:30:0x009b, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:52:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        ThreadKey threadKey;
        if (c178548aM.A0G == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.communitymessaging.inthreadtranslation.messagedecoration.CommunityMessagingInThreadTranslationMessageDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.inthreadtranslation.CommunitymessagingInthreadtranslationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183688ke.A00 != i || (bool = AbstractC183688ke.A01) == null) ? AbstractC183688ke.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178548aM.A0j;
                        C181488gO c181488gO = c178548aM.A10;
                        Capabilities capabilities = c178548aM.A14;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(capabilities, 2);
                        C24750yX.A0G(fbUserSession, 3);
                        AbstractC272018e.A05(67845);
                        C28051Cd c28051Cd = AbstractC178738ak.A00;
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (threadSummary == null || (threadKey = threadSummary.A0i) == null || !threadKey.A1H()) {
                            obj = C1Y5.A03;
                            c178548aM.A0G = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            C272118f.A01(68275);
                            Message message = c181488gO.A03;
                            C24750yX.A0B(message);
                            InterfaceC36394HQt interfaceC36394HQtA00 = C8Z8.A00(message);
                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) C272118f.A01(65663);
                            C4JC c4jcA06 = AbstractC178738ak.A00.A06(AbstractC10760Rg.A0N(((FbUserSessionImpl) fbUserSession).A00, '/'));
                            C24750yX.A0C(c4jcA06);
                            if (fbSharedPreferences.Atr((C28051Cd) c4jcA06, 0) < 3 && c181488gO.A0e && interfaceC36394HQtA00.AZd(message, capabilities) && !c181488gO.A06(fbUserSession, capabilities)) {
                                c178548aM.A04 = new CommunityMessagingInThreadTranslationMessageDecoration(context, fbUserSession, c178548aM.A0o, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178548aM.A0G = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0G = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0095 A[Catch: Exception -> 0x00eb, all -> 0x00f1, TryCatch #2 {Exception -> 0x00eb, blocks: (B:5:0x0015, B:7:0x001d, B:15:0x0037, B:19:0x0087, B:25:0x0098, B:27:0x009c, B:28:0x00a4, B:30:0x00aa, B:32:0x00b6, B:34:0x00c2, B:35:0x00e5, B:23:0x0094, B:24:0x0095, B:8:0x0022, B:10:0x0028, B:12:0x002c, B:13:0x0031), top: B:50:0x0015, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A05(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        Boolean boolValueOf;
        EnumC52332Tp enumC52332Tp;
        if (c178548aM.A0H == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.communitymessaging.multireact.messagewrapperdecoration.MessageMultiReactPillWrapper");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.multireact.CommunitymessagingMultireactKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178668ac.A00 != i || (bool = AbstractC178668ac.A01) == null) ? AbstractC178668ac.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178548aM.A0j;
                        C181488gO c181488gO = c178548aM.A10;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        boolean z = c178548aM.A17;
                        Capabilities capabilities = c178548aM.A14;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(enumC182458iJ, 2);
                        C24750yX.A0G(capabilities, 4);
                        C24750yX.A0G(fbUserSession, 5);
                        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
                        ThreadKey threadKey = c181488gO.A03.A0V;
                        User userA00 = c48332Ba.A00(ThreadKey.A0R(threadKey));
                        C27801Bb c27801Bb = new C27801Bb(context, 68367);
                        C27801Bb c27801Bb2 = new C27801Bb(context, 66930);
                        if (enumC182458iJ == EnumC182458iJ.A0L || z || !(userA00 == null || userA00.A02() == C2MA.NOT_BLOCKED)) {
                            obj = C1Y5.A03;
                            c178548aM.A0H = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            C272118f.A01(67853);
                            ThreadSummary threadSummary = c181488gO.A05;
                            if (threadSummary != null) {
                                boolValueOf = Boolean.valueOf(threadSummary.A2W);
                                enumC52332Tp = threadSummary.A0U;
                            } else {
                                boolValueOf = null;
                                enumC52332Tp = null;
                            }
                            if (C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf) && !((C182088hX) c27801Bb.get()).A01(fbUserSession, c181488gO, null) && !((C182098hY) c27801Bb2.get()).A00(fbUserSession, c181488gO, null)) {
                                c178548aM.A05 = new MessageMultiReactPillWrapper(context, c178548aM.A0k, fbUserSession, c178548aM.A0n, c178548aM.A0o, c178548aM.A0t, c178548aM.A0w, c181488gO, capabilities);
                                obj = C1Y5.A02;
                            }
                            c178548aM.A0H = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0H = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0H != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ec A[Catch: Exception -> 0x00f4, all -> 0x00fa, TryCatch #2 {Exception -> 0x00f4, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0079, B:19:0x0080, B:22:0x008b, B:24:0x0092, B:25:0x009a, B:27:0x00a0, B:32:0x00cf, B:34:0x00d5, B:36:0x00e3, B:43:0x00ef, B:44:0x00f1, B:41:0x00eb, B:42:0x00ec, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:60:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A06(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        EnumC52332Tp enumC52332Tp;
        if (c178548aM.A0I == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.communitymessaging.threadview.multireactionnux.MultiReactionNuxImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178548aM.A0j;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        Capabilities capabilities = c178548aM.A14;
                        boolean z = c178548aM.A17;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(c181488gO, 2);
                        C24750yX.A0G(capabilities, 3);
                        C24750yX.A0G(enumC182458iJ, 5);
                        C272118f.A01(67264);
                        Integer num = C1C7.A00;
                        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68324);
                        C27801Bb c27801Bb = new C27801Bb(context, 67263);
                        if (c181488gO.A04.A02("reactionEnabled")) {
                            c29931Lm.get();
                            if (c181488gO.A0f) {
                                ThreadSummary threadSummary = c181488gO.A05;
                                if (!C2TH.A07(threadSummary)) {
                                    C272118f.A01(67853);
                                    ThreadKey threadKey = c181488gO.A03.A0V;
                                    Boolean boolValueOf = null;
                                    if (threadSummary != null) {
                                        boolValueOf = Boolean.valueOf(threadSummary.A2W);
                                        enumC52332Tp = threadSummary.A0U;
                                    } else {
                                        enumC52332Tp = null;
                                    }
                                    if (C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf)) {
                                        C95T c95t = (C95T) c27801Bb.get();
                                        C4JC c4jcA06 = C95T.A00(c95t.A00).A06(C95T.A01(c95t, c181488gO));
                                        C24750yX.A0C(c4jcA06);
                                        String strBGH = ((FbSharedPreferences) c95t.A02.A00.get()).BGH((C28051Cd) c4jcA06);
                                        if (strBGH == null) {
                                            strBGH = "";
                                        }
                                        Object obj = ((!strBGH.equals("") && !strBGH.equals(String.valueOf(c181488gO.Auf()))) || enumC182458iJ == EnumC182458iJ.A0L || z) ? C1Y5.A03 : C1Y5.A02;
                                        c178548aM.A0I = obj;
                                        long j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                            C0CT.A00(j, -1763805368);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0I = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0I != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc A[Catch: Exception -> 0x0113, all -> 0x0119, TryCatch #2 {Exception -> 0x0113, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:19:0x0060, B:21:0x0089, B:23:0x0090, B:25:0x0094, B:27:0x0098, B:29:0x009e, B:31:0x00a2, B:33:0x00a8, B:35:0x00b0, B:37:0x00c0, B:40:0x00e5, B:47:0x00ff, B:49:0x010e, B:50:0x0110, B:45:0x00fb, B:46:0x00fc, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:64:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0126  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A07(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        ThreadKey threadKey;
        String str;
        if (c178548aM.A0J == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.communitymessaging.threadview.sidechatsnux.SidechatsNuxImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.threadview.CommunitymessagingThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC141336jP.A00 != i || (bool = AbstractC141336jP.A01) == null) ? AbstractC141336jP.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178548aM.A0j;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        boolean z = c178548aM.A17;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        Capabilities capabilities = c178548aM.A14;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(c181488gO, 2);
                        C24750yX.A0G(enumC182458iJ, 4);
                        C24750yX.A0G(capabilities, 5);
                        if (enumC182458iJ == EnumC182458iJ.A0L || z) {
                            obj = C1Y5.A03;
                            c178548aM.A0J = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else {
                            C272118f.A01(67527);
                            C178718ai c178718ai = (C178718ai) C28231Dh.A01(context, 67746);
                            Integer num = C1C7.A00;
                            C29931Lm c29931Lm = new C29931Lm(fbUserSession, 67526);
                            C29931Lm c29931Lm2 = new C29931Lm(fbUserSession, 68324);
                            Message message = c181488gO.A03;
                            C24750yX.A0B(message);
                            if (c178718ai.A01(fbUserSession, message, capabilities)) {
                                c29931Lm2.get();
                                ThreadSummary threadSummary = c181488gO.A05;
                                if (threadSummary != null && c181488gO.A0d && ((!c181488gO.A0a || c181488gO.A07 == C8YD.A0A) && (threadKey = threadSummary.A0i) != null && threadKey.A17() && (str = message.A0F().A00) != null && Pattern.compile("[^[:punct:]]{2,}\\?").matcher(str).find())) {
                                    C1927296w c1927296w = (C1927296w) c29931Lm.get();
                                    Context context2 = c1927296w.A01;
                                    C24750yX.A0B(context2);
                                    if (((FbSharedPreferences) c1927296w.A03.A00.get()).Atr(C1927296w.A00(context2, c1927296w), 0) <= 3) {
                                        Object objA01 = C272118f.A01(67757);
                                        if (!C18N.A1X(C1CO.A08(), 36320794666287950L)) {
                                            if (objA01 == null) {
                                                C272118f.A01(67757);
                                            }
                                            if (C18N.A1X(C1CO.A08(), 36320794666353487L)) {
                                            }
                                            c178548aM.A0J = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                        obj = C1Y5.A02;
                                        c178548aM.A0J = obj;
                                        j = c1ye.A00;
                                        if (Systrace.A0F(j)) {
                                        }
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0J = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0J != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00af A[Catch: Exception -> 0x00c5, all -> 0x00cb, TryCatch #3 {Exception -> 0x00c5, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x0067, B:24:0x0069, B:26:0x006f, B:34:0x007e, B:35:0x0080, B:37:0x0086, B:39:0x008a, B:41:0x008e, B:42:0x0090, B:44:0x0094, B:51:0x00b2, B:52:0x00bb, B:50:0x00af, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:56:0x00c1, B:57:0x00c4), top: B:73:0x0013, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A08(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        long j;
        boolean z;
        boolean z2;
        ParticipantInfo participantInfo;
        if (c178548aM.A0K == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.communitymessaging.vpvd.messagedecoration.CommunityMessagingMessageDecorationVpvdLoggingImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.vpvd.CommunitymessagingVpvdKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178758am.A00;
                        if (i2 != i || (bool = AbstractC178758am.A01) == null) {
                            if (AbstractC178758am.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.communitymessaging.vpvd.CommunitymessagingVpvdKillSwitch");
                                try {
                                    try {
                                        AbstractC178758am.A01 = true;
                                        AbstractC178758am.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178758am.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C271818c c271818c = new C271818c(67791);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (ThreadKey.A0i(threadSummary != null ? threadSummary.A0i : null)) {
                            c271818c.get();
                            z = true;
                        } else {
                            z = false;
                        }
                        C1CR c1cr = null;
                        if (ThreadKey.A0q(threadSummary != null ? threadSummary.A0i : null)) {
                            Message message = c181488gO.A03;
                            if (message != null && (participantInfo = message.A0L) != null) {
                                c1cr = participantInfo.A08;
                            }
                            if (c1cr == C1CR.A08) {
                                c271818c.get();
                                z2 = true;
                                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36324329423656437L)) {
                                }
                                if (z) {
                                }
                                c178548aM.A06 = new CommunityMessagingMessageDecorationVpvdLoggingImplementation(fbUserSession, c181488gO);
                                obj = C1Y5.A02;
                                c178548aM.A0K = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        } else {
                            z2 = false;
                            if (!z || z2) {
                                c178548aM.A06 = new CommunityMessagingMessageDecorationVpvdLoggingImplementation(fbUserSession, c181488gO);
                                obj = C1Y5.A02;
                            } else {
                                obj = C1Y5.A03;
                            }
                            c178548aM.A0K = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0K = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0K != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[Catch: Exception -> 0x0081, all -> 0x0087, TryCatch #3 {Exception -> 0x0081, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0063, B:25:0x006d, B:27:0x0075, B:28:0x0077, B:22:0x0060, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0057, B:16:0x0035, B:18:0x0054, B:32:0x007d, B:33:0x0080), top: B:49:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A09(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178548aM.A0L == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.editmessage.editmessagehistory.editmessagehistorywrapper.EditMessageHistoryWrapperImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.editmessage.plugins.editmessagehistory.EditmessageEditmessagehistoryKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178598aT.A00;
                        if (i2 != i || (bool = AbstractC178598aT.A01) == null) {
                            if (AbstractC178598aT.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.editmessage.editmessagehistory.EditmessageEditmessagehistoryKillSwitch");
                                try {
                                    try {
                                        AbstractC178598aT.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36319493291654505L));
                                        AbstractC178598aT.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC178598aT.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        Object obj = (!c181488gO.A0X || C4IA.A03(c181488gO.A03)) ? C1Y5.A03 : C1Y5.A02;
                        c178548aM.A0L = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0L = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0L != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0077 A[Catch: Exception -> 0x0083, all -> 0x0089, TryCatch #2 {Exception -> 0x0083, blocks: (B:5:0x0013, B:7:0x001b, B:21:0x0050, B:23:0x0067, B:25:0x006d, B:27:0x0079, B:26:0x0077, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:31:0x007f, B:32:0x0082), top: B:48:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0A(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c178548aM.A0M == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.ephemeral.ephemeralmessages.disablecomponent.DisableMessageDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.ephemeral.plugins.ephemeralmessages.EphemeralEphemeralmessagesKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178748al.A00;
                        if (i2 != i || (bool = AbstractC178748al.A01) == null) {
                            if (AbstractC178748al.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.ephemeral.ephemeralmessages.EphemeralEphemeralmessagesKillSwitch");
                                try {
                                    try {
                                        AbstractC178748al.A01 = true;
                                        AbstractC178748al.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC178748al.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        C82Q c82q = (C82Q) C272118f.A01(66521);
                        Message message = c181488gO.A03;
                        ImmutableList immutableList = C2A7.A06;
                        if (message.A1V == null || !c82q.A01(message)) {
                            obj = C1Y5.A03;
                        } else {
                            c178548aM.A07 = new DisableMessageDecoration(c181488gO);
                            obj = C1Y5.A02;
                        }
                        c178548aM.A0M = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0M = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0M != C1Y5.A03;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0097 A[Catch: Exception -> 0x00ae, all -> 0x00b4, TryCatch #0 {Exception -> 0x00ae, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004d, B:19:0x0051, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:27:0x0071, B:29:0x0079, B:31:0x0085, B:33:0x0097, B:35:0x00a6, B:37:0x00ab, B:36:0x00a9, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:51:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a9 A[Catch: Exception -> 0x00ae, all -> 0x00b4, TryCatch #0 {Exception -> 0x00ae, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x004d, B:19:0x0051, B:21:0x0057, B:23:0x0061, B:25:0x006b, B:27:0x0071, B:29:0x0079, B:31:0x0085, B:33:0x0097, B:35:0x00a6, B:37:0x00ab, B:36:0x00a9, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:51:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0B(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        String str;
        if (c178548aM.A0N == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.media.threadview.messagedecoration.contentattribution.ContentAttributionDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.media.plugins.threadview.MediaThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178218Zl.A00 != i || (bool = AbstractC178218Zl.A01) == null) ? AbstractC178218Zl.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        Context context = c178548aM.A0j;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(context, 2);
                        Message message = c181488gO.A03;
                        ContentAppAttribution contentAppAttribution = message.A0A;
                        if (contentAppAttribution == null || (str = contentAppAttribution.A04) == null || str.length() == 0 || !(str.equals(C9YS.A02.value) || str.equals(C9YS.A04.value))) {
                            obj = C1Y5.A03;
                            c178548aM.A0N = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        } else if (!C2A7.A0E(message)) {
                            ImmutableList immutableList = message.A10;
                            if (!immutableList.isEmpty() && ((Attachment) immutableList.get(0)).A04 == EnumC55002cn.ANIMATED_IMAGE && EnumC118355hZ.A04.value.equals(((Attachment) immutableList.get(0)).A0N)) {
                                if (!((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null)) {
                                    obj = C1Y5.A02;
                                }
                                c178548aM.A0N = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0N = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0N != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034 A[Catch: Exception -> 0x004f, all -> 0x0055, TryCatch #0 {Exception -> 0x004f, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0037, B:17:0x0042, B:19:0x004a, B:20:0x004c, B:14:0x0034, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:34:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0C(C178548aM c178548aM) {
        boolean zBooleanValue;
        if (c178548aM.A0O == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.pinnedmessages.production.messagewrapperdecoration.PinnedMessageWrapperDecorationImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.pinnedmessages.plugins.production.PinnedmessagesProductionKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = C8YY.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : C8YY.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 1);
                        Object obj = (!AbstractC178588aR.A00(c181488gO) || C2TH.A04(c181488gO.A05)) ? C1Y5.A03 : C1Y5.A02;
                        c178548aM.A0O = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0O = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #2 {Exception -> 0x0062, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:18:0x0048, B:24:0x0057, B:26:0x005d, B:27:0x005f, B:22:0x0053, B:23:0x0054, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:43:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0D(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0P == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.powerups.fire.messagewrapperdecoration.FireMessageWrapperDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.powerups.plugins.fire.PowerupsFireKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC181558gX.A00 != i || (bool = AbstractC181558gX.A01) == null) ? AbstractC181558gX.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message != null) {
                            C272118f.A01(68077);
                            if (C8aP.A00(c181488gO) != null) {
                                C272118f.A01(68075);
                                Object obj = C8YL.A00(message) ? C1Y5.A02 : C1Y5.A03;
                                c178548aM.A0P = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0P = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0P != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0054 A[Catch: Exception -> 0x0062, all -> 0x0068, TryCatch #2 {Exception -> 0x0062, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:18:0x0048, B:24:0x0057, B:26:0x005d, B:27:0x005f, B:22:0x0053, B:23:0x0054, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:43:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0E(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0Q == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.powerups.giftbox.overlaydecoration.GiftBoxMessageOverlayDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.powerups.plugins.giftbox.PowerupsGiftboxKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136236a5.A00 != i || (bool = AbstractC136236a5.A01) == null) ? AbstractC136236a5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        Message message = c181488gO.A03;
                        if (message != null) {
                            C272118f.A01(68077);
                            if (C8aP.A00(c181488gO) != null) {
                                C272118f.A01(68074);
                                Object obj = C8YM.A00(message) ? C1Y5.A02 : C1Y5.A03;
                                c178548aM.A0Q = obj;
                                long j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0Q = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0Q != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0050 A[Catch: Exception -> 0x0063, all -> 0x0069, TryCatch #1 {Exception -> 0x0063, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:21:0x0053, B:23:0x005e, B:24:0x0060, B:19:0x004f, B:20:0x0050, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:38:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0F(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0R == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.powerups.hearts.messagewrapperdecoration.HeartsMessageWrapperDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.powerups.plugins.hearts.HeartsPowerupKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC136266a8.A00 != i || (bool = AbstractC136266a8.A01) == null) ? AbstractC136266a8.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        C272118f.A01(68077);
                        if (C8aP.A00(c181488gO) != null) {
                            C272118f.A01(68073);
                            Message message = c181488gO.A03;
                            C24750yX.A0B(message);
                            Object obj = C8YN.A00(message) ? C1Y5.A02 : C1Y5.A03;
                            c178548aM.A0R = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0R = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0R != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x0058, all -> 0x005e, TryCatch #0 {Exception -> 0x0058, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0053, B:20:0x0055, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0G(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0S == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.powerupsavatar.common.messagedecoration.AvatarPowerUpDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.powerupsavatar.plugins.common.CommonAvatarPowerUpKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C6X5.A00 != i || (bool = C6X5.A01) == null) ? C6X5.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        C8YO c8yo = (C8YO) C272118f.A01(68071);
                        Message message = c181488gO.A03;
                        C24750yX.A0B(message);
                        Object obj = c8yo.A01(message) ? C1Y5.A02 : C1Y5.A03;
                        c178548aM.A0S = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0S = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0S != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075 A[Catch: Exception -> 0x008a, all -> 0x0090, TryCatch #2 {Exception -> 0x008a, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0051, B:20:0x005d, B:27:0x0078, B:29:0x007c, B:30:0x0087, B:25:0x0074, B:26:0x0075, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:44:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0H(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        if (c178548aM.A0T == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.publicchats.seencount.messagewrapperdecoration.BroadcastChannelSeenCountMessageWrapper");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.publicchats.plugins.seencount.PublicchatsSeencountKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183698kf.A00 != i || (bool = AbstractC183698kf.A01) == null) ? AbstractC183698kf.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        Capabilities capabilities = c178548aM.A14;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(capabilities, 2);
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (C2TH.A07(threadSummary) && capabilities.A00(140)) {
                            if (((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) C272118f.A01(68618))).Ac4(36318990783298356L) && threadSummary != null && threadSummary.A2W) {
                                c178548aM.A08 = new BroadcastChannelSeenCountMessageWrapper(fbUserSession, c178548aM.A0o, c181488gO);
                                obj = C1Y5.A02;
                            }
                            c178548aM.A0T = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        } else {
                            obj = C1Y5.A03;
                            c178548aM.A0T = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0T = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0T != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0135 A[Catch: Exception -> 0x013d, all -> 0x0143, TryCatch #2 {Exception -> 0x013d, blocks: (B:5:0x0013, B:7:0x001b, B:13:0x0033, B:15:0x0064, B:17:0x007e, B:19:0x0082, B:21:0x0088, B:26:0x009e, B:28:0x00b0, B:31:0x00e6, B:33:0x00f4, B:43:0x0134, B:36:0x0102, B:38:0x012c, B:45:0x0138, B:46:0x013a, B:23:0x008c, B:44:0x0135, B:8:0x0020, B:10:0x0028, B:11:0x002d), top: B:62:0x0013, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0I(C178548aM c178548aM) {
        boolean zBooleanValue;
        Object obj;
        long j;
        if (c178548aM.A0U == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.publicchats.threadview.multireactionslongpressnux.MultiReactionsLongPressNuxImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.publicchats.plugins.threadview.PublicchatsThreadviewKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        Boolean boolA00 = AbstractC135766Yc.A00(i);
                        zBooleanValue = boolA00 != null ? boolA00.booleanValue() : AbstractC135766Yc.A01(c1ye, atomicInteger, i);
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        Capabilities capabilities = c178548aM.A14;
                        boolean z = c178548aM.A17;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        C24750yX.A0G(fbUserSession, 0);
                        C24750yX.A0G(c181488gO, 1);
                        C24750yX.A0G(capabilities, 2);
                        C24750yX.A0G(enumC182458iJ, 4);
                        C178698ag c178698ag = (C178698ag) MultiReactionsLongPressNuxImplementation.A00.A00.get();
                        if (c181488gO.A04.A02("reactionEnabled")) {
                            C178688ae c178688ae = (C178688ae) AbstractC29061Hl.A06(((C19p) C272118f.A01(66011)).A02(), 68324);
                            ThreadSummary threadSummary = c181488gO.A05;
                            if (threadSummary == null || !c181488gO.A0g) {
                                obj = C1Y5.A03;
                                c178548aM.A0U = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            } else if (!C2TH.A07(threadSummary) || !threadSummary.A2W) {
                                c178688ae.A02.A00.get();
                                if (C1281061o.A01(threadSummary.A0i)) {
                                    try {
                                        C272118f.A01(67853);
                                        if (C113245Sz.A00(threadSummary.A0U, c181488gO.A03.A0V, capabilities, Boolean.valueOf(threadSummary.A2W))) {
                                            C94v c94v = (C94v) c178698ag.A00.A00.get();
                                            c94v.A00 = (C28051Cd) C1DM.A2u.A06(AbstractC10760Rg.A0N((String) C273318u.A05(c94v.A01, 66274), '/'));
                                            c94v.A02.A00.get();
                                            String str = C1281061o.A01(threadSummary.A0i) ? "msgr_open_multi_reaction_long_press_nux_shown_times" : "msgr_bc_multi_reaction_long_press_nux_shown_times";
                                            FbSharedPreferences fbSharedPreferences = (FbSharedPreferences) c94v.A03.A00.get();
                                            C28051Cd c28051Cd = c94v.A00;
                                            if (c28051Cd == null) {
                                                C24750yX.A0O("userNuxPrefKey");
                                                throw C0RU.createAndThrow();
                                            }
                                            C24750yX.A0C(c28051Cd.A06(str));
                                            if (fbSharedPreferences.Atr((C28051Cd) r0, 0) <= ((MobileConfigUnsafeContext) C53222Yx.A00((C53222Yx) C272118f.A01(68618))).AxI(36600465760327031L) && enumC182458iJ != EnumC182458iJ.A0L && !z) {
                                                obj = C1Y5.A02;
                                            }
                                            c178548aM.A0U = obj;
                                            j = c1ye.A00;
                                            if (Systrace.A0F(j)) {
                                            }
                                        }
                                    } catch (Throwable th) {
                                        throw th;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0U = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th2) {
                C18P.A17(c1ye);
                throw th2;
            }
        }
        return c178548aM.A0U != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0086 A[Catch: Exception -> 0x00b2, all -> 0x00b8, TryCatch #1 {Exception -> 0x00b2, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0068, B:22:0x007b, B:24:0x007f, B:25:0x0081, B:33:0x00a6, B:34:0x00af, B:29:0x0089, B:31:0x00a0, B:28:0x0086, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:48:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089 A[Catch: Exception -> 0x00b2, all -> 0x00b8, TryCatch #1 {Exception -> 0x00b2, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0068, B:22:0x007b, B:24:0x007f, B:25:0x0081, B:33:0x00a6, B:34:0x00af, B:29:0x0089, B:31:0x00a0, B:28:0x0086, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:48:0x0013, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0J(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        MessageRepliedTo messageRepliedTo;
        if (c178548aM.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.replies.replies.messagedecoration.ReplyContextMessageDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.replies.plugins.replies.RepliesRepliesKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178608aU.A00 != i || (bool = AbstractC178608aU.A01) == null) ? AbstractC178608aU.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        Context context = c178548aM.A0j;
                        C24750yX.A0G(c181488gO, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(context, 2);
                        C271918d c271918d = new C271918d(67778);
                        Integer num = C1C7.A00;
                        C29931Lm c29931Lm = new C29931Lm(fbUserSession, 68163);
                        if (!((C182088hX) C28231Dh.A01(context, 68367)).A01(fbUserSession, c181488gO, null)) {
                            C8Z1 c8z1 = (C8Z1) c29931Lm.get();
                            Message message = c181488gO.A03;
                            if (c8z1.A02(message)) {
                                if (((message == null || (messageRepliedTo = message.A0G) == null) ? null : messageRepliedTo.A05) == EnumC182988jL.A03) {
                                }
                                c178548aM.A09 = new ReplyContextMessageDecoration();
                                obj = C1Y5.A02;
                                c178548aM.A0V = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                c271918d.get();
                                C24750yX.A0B(message);
                                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(2342160333545746773L) || !C8ZZ.A00(message)) {
                                    obj = C1Y5.A03;
                                } else {
                                    c178548aM.A09 = new ReplyContextMessageDecoration();
                                    obj = C1Y5.A02;
                                }
                                c178548aM.A0V = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0V = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0V != C1Y5.A03;
    }

    public static boolean A0K(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.defaults.tileanddeliverystatus.decoration.TileAndDeliveryStatusDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.defaults.ThreadviewDefaultsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C8ZS.A00 != i || (bool = C8ZS.A01) == null) ? C8ZS.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c178548aM.A0W = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178548aM.A0W = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0W != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: Exception -> 0x006a, all -> 0x0070, TryCatch #2 {Exception -> 0x006a, blocks: (B:5:0x0013, B:7:0x001b, B:23:0x0054, B:25:0x005e, B:26:0x0060, B:22:0x0051, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:19:0x0048, B:16:0x0035, B:18:0x0045, B:30:0x0066, B:31:0x0069), top: B:45:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0L(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178548aM.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.hscroll.decoration.HScrollXmaAttachmentDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.hscroll.ThreadviewHscrollKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = C8aX.A00;
                        if (i2 != i || (bool = C8aX.A01) == null) {
                            if (C8aX.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.hscroll.ThreadviewHscrollKillSwitch");
                                try {
                                    try {
                                        C8aX.A01 = true;
                                        C8aX.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = C8aX.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        C24750yX.A0G(enumC182458iJ, 0);
                        Object obj = enumC182458iJ == EnumC182458iJ.A0Z ? C1Y5.A02 : C1Y5.A03;
                        c178548aM.A0X = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0X = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0X != C1Y5.A03;
    }

    public static boolean A0M(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178548aM.A0Y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.interfaceextensions.gutter.GutterDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c178548aM.A0A = new GutterDecoration();
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c178548aM.A0Y = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178548aM.A0Y = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0Y != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x009e A[Catch: Exception -> 0x00b8, all -> 0x00be, TryCatch #0 {Exception -> 0x00b8, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0076, B:19:0x0080, B:20:0x0082, B:26:0x0090, B:32:0x00a1, B:34:0x00a7, B:36:0x00b3, B:37:0x00b5, B:30:0x009d, B:31:0x009e, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:51:0x0013, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0N(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        long j;
        Boolean boolValueOf;
        EnumC52332Tp enumC52332Tp;
        if (c178548aM.A0Z == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.interfaceextensions.pill.MessagePillsDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        Context context = c178548aM.A0j;
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        boolean z = c178548aM.A17;
                        Capabilities capabilities = c178548aM.A14;
                        C24750yX.A0G(context, 0);
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(c181488gO, 2);
                        C24750yX.A0G(enumC182458iJ, 3);
                        C24750yX.A0G(capabilities, 5);
                        C48332Ba c48332Ba = (C48332Ba) C1C7.A02(null, fbUserSession, 65744);
                        C27801Bb c27801Bb = new C27801Bb(context, 68367);
                        ThreadKey threadKey = c181488gO.A03.A0V;
                        User userA00 = c48332Ba.A00(ThreadKey.A0R(threadKey));
                        ThreadSummary threadSummary = c181488gO.A05;
                        if (threadSummary != null) {
                            boolValueOf = Boolean.valueOf(threadSummary.A2W);
                            enumC52332Tp = threadSummary.A0U;
                            if (enumC52332Tp == null) {
                            }
                            if (enumC182458iJ == EnumC182458iJ.A0L && !z && (userA00 == null || userA00.A02() == C2MA.NOT_BLOCKED)) {
                                C272118f.A01(67853);
                                if (!C113245Sz.A00(enumC52332Tp, threadKey, capabilities, boolValueOf) && !((C182088hX) c27801Bb.get()).A01(fbUserSession, c181488gO, null)) {
                                    obj = C1Y5.A02;
                                }
                                c178548aM.A0Z = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                }
                            } else {
                                obj = C1Y5.A03;
                                c178548aM.A0Z = obj;
                                j = c1ye.A00;
                                if (Systrace.A0F(j)) {
                                    C0CT.A00(j, -1763805368);
                                }
                            }
                        } else {
                            boolValueOf = null;
                        }
                        enumC52332Tp = EnumC52332Tp.A0E;
                        if (enumC182458iJ == EnumC182458iJ.A0L) {
                            obj = C1Y5.A03;
                            c178548aM.A0Z = obj;
                            j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0Z = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0Z != C1Y5.A03;
    }

    public static boolean A0O(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0a == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.interfaceextensions.sendercontext.SenderContextDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c178548aM.A0a = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178548aM.A0a = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0a != C1Y5.A03;
    }

    public static boolean A0P(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0b == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.interfaceextensions.topbottomdecoration.TopBottomDecorationWrapper");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.interfaceextensions.ThreadviewInterfaceextensionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC182268hu.A00 != i || (bool = AbstractC182268hu.A01) == null) ? AbstractC182268hu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    c178548aM.A0b = zA00 ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178548aM.A0b = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0b != C1Y5.A03;
    }

    public static boolean A0Q(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        if (c178548aM.A0c == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.messagecontent.viewtag.MessageContentViewTagDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.messagecontent.ThreadviewMessagecontentKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178578aQ.A00;
                        if (i2 != i || (bool = AbstractC178578aQ.A01) == null) {
                            if (AbstractC178578aQ.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.threadview.messagecontent.ThreadviewMessagecontentKillSwitch");
                                try {
                                    try {
                                        AbstractC178578aQ.A01 = true;
                                        AbstractC178578aQ.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178578aQ.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    c178548aM.A0c = zBooleanValue ? C1Y5.A02 : C1Y5.A03;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c178548aM.A0c = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0c != C1Y5.A03;
    }

    public static boolean A0R(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        Object obj;
        if (c178548aM.A0d == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.messagedetails.decoration.ExpandDetailsDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.messagedetails.ThreadviewMessagedetailsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178658aa.A00 != i || (bool = AbstractC178658aa.A01) == null) ? AbstractC178658aa.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c178548aM.A0B = new ExpandDetailsDecoration(c178548aM.A0l);
                        obj = C1Y5.A02;
                    } else {
                        obj = C1Y5.A03;
                    }
                    c178548aM.A0d = obj;
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c178548aM.A0d = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0d != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TryCatch #1 {Exception -> 0x0061, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0048, B:19:0x0059, B:21:0x005e, B:20:0x005c, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:35:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0S(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0e == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.senderror.disableandretry.ErrorDisableAndRetryDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.senderror.ThreadviewSenderrorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178618aV.A00 != i || (bool = AbstractC178618aV.A01) == null) ? AbstractC178618aV.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 1);
                        C271918d c271918d = new C271918d(67860);
                        if (AbstractC178448aC.A01(c181488gO)) {
                            C208339un c208339un = (C208339un) c271918d.get();
                            Message message = c181488gO.A03;
                            C24750yX.A0B(message);
                            Object obj = !c208339un.A00(message) ? C1Y5.A02 : C1Y5.A03;
                            c178548aM.A0e = obj;
                            long j = c1ye.A00;
                            if (Systrace.A0F(j)) {
                                C0CT.A00(j, -1763805368);
                            }
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0e = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0e != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0036 A[Catch: Exception -> 0x004a, all -> 0x0050, TryCatch #1 {Exception -> 0x004a, blocks: (B:5:0x0013, B:7:0x001b, B:17:0x0039, B:19:0x0045, B:20:0x0047, B:16:0x0036, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:34:0x0013, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0T(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0f == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.threadview.senderror.semitranslucency.ErrorSemiTranslucencyDecoration");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.threadview.plugins.senderror.ThreadviewSenderrorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178618aV.A00 != i || (bool = AbstractC178618aV.A01) == null) ? AbstractC178618aV.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        Object obj = AbstractC178448aC.A01(c181488gO) ? C1Y5.A02 : C1Y5.A03;
                        c178548aM.A0f = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0f = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0f != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005f A[Catch: Exception -> 0x0067, all -> 0x006d, TryCatch #0 {Exception -> 0x0067, blocks: (B:5:0x0013, B:7:0x001b, B:15:0x0035, B:17:0x0058, B:22:0x0062, B:23:0x0064, B:21:0x005f, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f), top: B:37:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0U(C178548aM c178548aM) {
        boolean zA00;
        Boolean bool;
        if (c178548aM.A0g == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.translation.messagewrapper.TranslationMustacheTextImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.translation.plugins.TranslationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC183638kZ.A00 != i || (bool = AbstractC183638kZ.A01) == null) ? AbstractC183638kZ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c178548aM.A0l;
                        C181488gO c181488gO = c178548aM.A10;
                        boolean z = c178548aM.A17;
                        EnumC182458iJ enumC182458iJ = c178548aM.A11;
                        C24750yX.A0G(fbUserSession, 1);
                        C24750yX.A0G(c181488gO, 2);
                        C24750yX.A0G(enumC182458iJ, 5);
                        AbstractC272018e.A05(68276);
                        Object obj = (!c181488gO.A04.A02("translation_message_nux_eligibility") || enumC182458iJ == EnumC182458iJ.A0L || z) ? C1Y5.A03 : C1Y5.A02;
                        c178548aM.A0g = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e) {
                    c178548aM.A0g = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0g != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0088 A[Catch: Exception -> 0x00b0, all -> 0x00b6, TryCatch #0 {Exception -> 0x00b0, blocks: (B:5:0x0013, B:7:0x001b, B:27:0x008b, B:29:0x0097, B:30:0x00a6, B:26:0x0088, B:8:0x0020, B:10:0x0026, B:12:0x002a, B:13:0x002f, B:23:0x007f, B:16:0x0035, B:22:0x007c, B:34:0x00ac, B:35:0x00af), top: B:49:0x0013, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A0V(C178548aM c178548aM) {
        boolean zBooleanValue;
        Boolean bool;
        Object obj;
        if (c178548aM.A0h == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c178548aM.A0i;
            c1ye.A02("messaging.xma.logging.messagewrapperdecoration.xmaeventsloggingmessagewrapperdecoration.XmaEventsLoggingMessageWrapperDecorationImplementation");
            try {
                try {
                    Boolean boolBZU = c178548aM.A0m.BZU("com.facebook.messaging.xma.logging.plugins.messagewrapperdecoration.MessagewrapperdecorationKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC178558aN.A00;
                        if (i2 != i || (bool = AbstractC178558aN.A01) == null) {
                            if (AbstractC178558aN.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.xma.logging.messagewrapperdecoration.MessagewrapperdecorationKillSwitch");
                                try {
                                    try {
                                        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                                        C24750yX.A0C(contextA00);
                                        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                                        FbUserSession fbUserSession = C19p.A07;
                                        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                                        AbstractC272018e.A05(68387);
                                        C24750yX.A0G(fbUserSessionA06, 0);
                                        AbstractC178558aN.A01 = Boolean.valueOf(((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36318428138583909L));
                                        AbstractC178558aN.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC178558aN.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        C181488gO c181488gO = c178548aM.A10;
                        C24750yX.A0G(c181488gO, 0);
                        if (c181488gO.A03.A09 != null) {
                            c178548aM.A0C = new XmaEventsLoggingMessageWrapperDecorationImplementation(c178548aM.A0j, c178548aM.A0l, c178548aM.A0t, c181488gO);
                            obj = C1Y5.A02;
                        } else {
                            obj = C1Y5.A03;
                        }
                        c178548aM.A0h = obj;
                        long j = c1ye.A00;
                        if (Systrace.A0F(j)) {
                            C0CT.A00(j, -1763805368);
                        }
                    }
                } catch (Exception e2) {
                    c178548aM.A0h = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c178548aM.A0h != C1Y5.A03;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1039:0x0777 A[EDGE_INSN: B:1039:0x0777->B:247:0x0777 BREAK  A[LOOP:2: B:234:0x074d->B:246:0x0773], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x068d A[Catch: all -> 0x0805, TRY_LEAVE, TryCatch #56 {all -> 0x0805, blocks: (B:188:0x0611, B:190:0x0619, B:192:0x0621, B:194:0x0627, B:195:0x0629, B:197:0x062f, B:198:0x0631, B:199:0x0633, B:201:0x063d, B:207:0x0684, B:229:0x073b, B:231:0x0743, B:232:0x0749, B:208:0x0687, B:210:0x068d, B:218:0x06f7, B:215:0x06ee, B:219:0x06fa, B:221:0x0700, B:233:0x074a, B:226:0x0732, B:234:0x074d, B:236:0x0757, B:238:0x075f, B:240:0x0765, B:241:0x0767, B:243:0x076d, B:244:0x076f, B:246:0x0773, B:222:0x0708, B:224:0x0730, B:211:0x0695, B:213:0x06ec, B:202:0x0645, B:204:0x0680), top: B:1018:0x0611, inners: #9, #39, #50 }] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x06fa A[Catch: all -> 0x0805, TryCatch #56 {all -> 0x0805, blocks: (B:188:0x0611, B:190:0x0619, B:192:0x0621, B:194:0x0627, B:195:0x0629, B:197:0x062f, B:198:0x0631, B:199:0x0633, B:201:0x063d, B:207:0x0684, B:229:0x073b, B:231:0x0743, B:232:0x0749, B:208:0x0687, B:210:0x068d, B:218:0x06f7, B:215:0x06ee, B:219:0x06fa, B:221:0x0700, B:233:0x074a, B:226:0x0732, B:234:0x074d, B:236:0x0757, B:238:0x075f, B:240:0x0765, B:241:0x0767, B:243:0x076d, B:244:0x076f, B:246:0x0773, B:222:0x0708, B:224:0x0730, B:211:0x0695, B:213:0x06ec, B:202:0x0645, B:204:0x0680), top: B:1018:0x0611, inners: #9, #39, #50 }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0700 A[Catch: all -> 0x0805, TRY_LEAVE, TryCatch #56 {all -> 0x0805, blocks: (B:188:0x0611, B:190:0x0619, B:192:0x0621, B:194:0x0627, B:195:0x0629, B:197:0x062f, B:198:0x0631, B:199:0x0633, B:201:0x063d, B:207:0x0684, B:229:0x073b, B:231:0x0743, B:232:0x0749, B:208:0x0687, B:210:0x068d, B:218:0x06f7, B:215:0x06ee, B:219:0x06fa, B:221:0x0700, B:233:0x074a, B:226:0x0732, B:234:0x074d, B:236:0x0757, B:238:0x075f, B:240:0x0765, B:241:0x0767, B:243:0x076d, B:244:0x076f, B:246:0x0773, B:222:0x0708, B:224:0x0730, B:211:0x0695, B:213:0x06ec, B:202:0x0645, B:204:0x0680), top: B:1018:0x0611, inners: #9, #39, #50 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0757 A[Catch: all -> 0x0805, TRY_LEAVE, TryCatch #56 {all -> 0x0805, blocks: (B:188:0x0611, B:190:0x0619, B:192:0x0621, B:194:0x0627, B:195:0x0629, B:197:0x062f, B:198:0x0631, B:199:0x0633, B:201:0x063d, B:207:0x0684, B:229:0x073b, B:231:0x0743, B:232:0x0749, B:208:0x0687, B:210:0x068d, B:218:0x06f7, B:215:0x06ee, B:219:0x06fa, B:221:0x0700, B:233:0x074a, B:226:0x0732, B:234:0x074d, B:236:0x0757, B:238:0x075f, B:240:0x0765, B:241:0x0767, B:243:0x076d, B:244:0x076f, B:246:0x0773, B:222:0x0708, B:224:0x0730, B:211:0x0695, B:213:0x06ec, B:202:0x0645, B:204:0x0680), top: B:1018:0x0611, inners: #9, #39, #50 }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x0773 A[Catch: all -> 0x0805, LOOP:2: B:234:0x074d->B:246:0x0773, LOOP_END, TRY_LEAVE, TryCatch #56 {all -> 0x0805, blocks: (B:188:0x0611, B:190:0x0619, B:192:0x0621, B:194:0x0627, B:195:0x0629, B:197:0x062f, B:198:0x0631, B:199:0x0633, B:201:0x063d, B:207:0x0684, B:229:0x073b, B:231:0x0743, B:232:0x0749, B:208:0x0687, B:210:0x068d, B:218:0x06f7, B:215:0x06ee, B:219:0x06fa, B:221:0x0700, B:233:0x074a, B:226:0x0732, B:234:0x074d, B:236:0x0757, B:238:0x075f, B:240:0x0765, B:241:0x0767, B:243:0x076d, B:244:0x076f, B:246:0x0773, B:222:0x0708, B:224:0x0730, B:211:0x0695, B:213:0x06ec, B:202:0x0645, B:204:0x0680), top: B:1018:0x0611, inners: #9, #39, #50 }] */
    /* JADX WARN: Removed duplicated region for block: B:258:0x079c A[Catch: Exception -> 0x086d, all -> 0x086f, TryCatch #1 {Exception -> 0x086d, blocks: (B:182:0x0584, B:184:0x05d2, B:187:0x05de, B:247:0x0777, B:249:0x0785, B:252:0x078c, B:276:0x0824, B:277:0x0845, B:278:0x0848, B:279:0x084a, B:256:0x0796, B:258:0x079c, B:260:0x07a2, B:261:0x07af, B:263:0x07ba, B:264:0x07bf, B:265:0x07e4, B:266:0x07ea, B:267:0x07f5, B:269:0x07fb, B:271:0x0806, B:272:0x0809, B:273:0x080a), top: B:950:0x0584, outer: #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:273:0x080a A[Catch: Exception -> 0x086d, all -> 0x086f, TryCatch #1 {Exception -> 0x086d, blocks: (B:182:0x0584, B:184:0x05d2, B:187:0x05de, B:247:0x0777, B:249:0x0785, B:252:0x078c, B:276:0x0824, B:277:0x0845, B:278:0x0848, B:279:0x084a, B:256:0x0796, B:258:0x079c, B:260:0x07a2, B:261:0x07af, B:263:0x07ba, B:264:0x07bf, B:265:0x07e4, B:266:0x07ea, B:267:0x07f5, B:269:0x07fb, B:271:0x0806, B:272:0x0809, B:273:0x080a), top: B:950:0x0584, outer: #41 }] */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x086b  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0d23 A[Catch: Exception -> 0x0d89, all -> 0x0d8b, TryCatch #18 {Exception -> 0x0d89, blocks: (B:422:0x0ccb, B:424:0x0cdd, B:425:0x0cf0, B:437:0x0d18, B:439:0x0d23, B:440:0x0d29, B:426:0x0cf8, B:428:0x0cfc, B:431:0x0d05), top: B:972:0x0ccb, outer: #62 }] */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0d87  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x0e31 A[Catch: Exception -> 0x1090, all -> 0x1092, TRY_ENTER, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0e51  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0e5b A[Catch: Exception -> 0x1090, all -> 0x1092, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0e9a A[Catch: Exception -> 0x1090, all -> 0x1092, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:530:0x0ea3  */
    /* JADX WARN: Removed duplicated region for block: B:533:0x0eaa  */
    /* JADX WARN: Removed duplicated region for block: B:535:0x0ead  */
    /* JADX WARN: Removed duplicated region for block: B:555:0x0ef2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0f02  */
    /* JADX WARN: Removed duplicated region for block: B:562:0x0f0d  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0f18  */
    /* JADX WARN: Removed duplicated region for block: B:570:0x0f1d A[PHI: r17
      0x0f1d: PHI (r17v10 java.lang.String) = (r17v6 java.lang.String), (r17v6 java.lang.String), (r17v6 java.lang.String), (r17v11 java.lang.String) binds: [B:582:0x0f3d, B:584:0x0f43, B:586:0x0f49, B:568:0x0f1a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0f22 A[PHI: r16 r17
      0x0f22: PHI (r16v16 java.lang.String) = (r16v14 java.lang.String), (r16v14 java.lang.String), (r16v14 java.lang.String), (r16v17 java.lang.String) binds: [B:589:0x0f54, B:591:0x0f5a, B:593:0x0f60, B:571:0x0f1f] A[DONT_GENERATE, DONT_INLINE]
      0x0f22: PHI (r17v9 java.lang.String) = (r17v7 java.lang.String), (r17v7 java.lang.String), (r17v7 java.lang.String), (r17v10 java.lang.String) binds: [B:589:0x0f54, B:591:0x0f5a, B:593:0x0f60, B:571:0x0f1f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:588:0x0f52 A[Catch: Exception -> 0x1090, all -> 0x1092, PHI: r16 r17
      0x0f52: PHI (r16v14 java.lang.String) = (r16v13 java.lang.String), (r16v17 java.lang.String) binds: [B:587:0x0f4b, B:571:0x0f1f] A[DONT_GENERATE, DONT_INLINE]
      0x0f52: PHI (r17v7 java.lang.String) = (r17v6 java.lang.String), (r17v10 java.lang.String) binds: [B:587:0x0f4b, B:571:0x0f1f] A[DONT_GENERATE, DONT_INLINE], TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:597:0x0f73 A[Catch: Exception -> 0x1090, all -> 0x1092, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0f79 A[Catch: Exception -> 0x1090, all -> 0x1092, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:604:0x0feb A[Catch: Exception -> 0x1090, all -> 0x1092, TryCatch #16 {Exception -> 0x1090, blocks: (B:455:0x0da8, B:457:0x0db2, B:459:0x0db6, B:461:0x0dbc, B:463:0x0dc2, B:465:0x0dc8, B:466:0x0dcc, B:467:0x0dd3, B:475:0x0de5, B:477:0x0deb, B:479:0x0df8, B:481:0x0dfc, B:483:0x0e02, B:485:0x0e08, B:487:0x0e0e, B:489:0x0e1b, B:491:0x0e21, B:494:0x0e2b, B:602:0x0fce, B:603:0x0fe5, B:495:0x0e31, B:497:0x0e37, B:499:0x0e3b, B:501:0x0e41, B:503:0x0e47, B:506:0x0e52, B:508:0x0e5b, B:510:0x0e66, B:512:0x0e6a, B:514:0x0e70, B:516:0x0e76, B:517:0x0e7a, B:519:0x0e7e, B:521:0x0e84, B:523:0x0e8a, B:529:0x0e9a, B:537:0x0eb0, B:539:0x0eb4, B:541:0x0eba, B:543:0x0ec0, B:545:0x0ec6, B:546:0x0eca, B:553:0x0ee1, B:556:0x0ef4, B:559:0x0f04, B:563:0x0f0e, B:595:0x0f6d, B:597:0x0f73, B:598:0x0f75, B:600:0x0f79, B:601:0x0f7d, B:588:0x0f52, B:590:0x0f56, B:592:0x0f5c, B:594:0x0f62, B:581:0x0f3b, B:583:0x0f3f, B:585:0x0f45, B:587:0x0f4b, B:574:0x0f24, B:576:0x0f28, B:578:0x0f2e, B:580:0x0f34, B:548:0x0ece, B:550:0x0ed4, B:552:0x0eda, B:604:0x0feb, B:606:0x0ff5, B:608:0x0ff9, B:610:0x0fff, B:612:0x1005, B:613:0x1009, B:615:0x100f, B:617:0x1015, B:621:0x101f, B:624:0x1027, B:627:0x1030, B:630:0x1038, B:634:0x1045, B:637:0x104e, B:641:0x1056, B:642:0x105a), top: B:969:0x0da8, outer: #64 }] */
    /* JADX WARN: Removed duplicated region for block: B:658:0x1104  */
    /* JADX WARN: Removed duplicated region for block: B:719:0x12e4 A[Catch: Exception -> 0x1349, all -> 0x134b, TryCatch #57 {Exception -> 0x1349, blocks: (B:709:0x124e, B:711:0x126f, B:713:0x1279, B:715:0x127d, B:720:0x12e8, B:721:0x12eb, B:722:0x12ee, B:724:0x1308, B:726:0x130e, B:731:0x133c, B:732:0x1345, B:718:0x12dc, B:729:0x1338, B:730:0x133b, B:719:0x12e4), top: B:976:0x124e, outer: #20 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02eb A[Catch: Exception -> 0x03f5, all -> 0x03f7, TryCatch #5 {Exception -> 0x03f5, blocks: (B:31:0x00c6, B:34:0x00f6, B:37:0x0109, B:36:0x0108, B:46:0x0164, B:48:0x018c, B:49:0x0199, B:55:0x021e, B:57:0x023f, B:66:0x0277, B:68:0x02aa, B:70:0x02b7, B:72:0x02bb, B:74:0x02bf, B:76:0x02c9, B:77:0x02cc, B:79:0x02eb, B:81:0x02f6, B:82:0x030b, B:83:0x030f, B:85:0x0313, B:87:0x031e, B:88:0x0334, B:90:0x0338, B:92:0x0343, B:93:0x0357, B:95:0x035b, B:97:0x0366, B:120:0x03c9), top: B:956:0x00b6, outer: #45 }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030f A[Catch: Exception -> 0x03f5, all -> 0x03f7, TryCatch #5 {Exception -> 0x03f5, blocks: (B:31:0x00c6, B:34:0x00f6, B:37:0x0109, B:36:0x0108, B:46:0x0164, B:48:0x018c, B:49:0x0199, B:55:0x021e, B:57:0x023f, B:66:0x0277, B:68:0x02aa, B:70:0x02b7, B:72:0x02bb, B:74:0x02bf, B:76:0x02c9, B:77:0x02cc, B:79:0x02eb, B:81:0x02f6, B:82:0x030b, B:83:0x030f, B:85:0x0313, B:87:0x031e, B:88:0x0334, B:90:0x0338, B:92:0x0343, B:93:0x0357, B:95:0x035b, B:97:0x0366, B:120:0x03c9), top: B:956:0x00b6, outer: #45 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0334 A[Catch: Exception -> 0x03f5, all -> 0x03f7, TryCatch #5 {Exception -> 0x03f5, blocks: (B:31:0x00c6, B:34:0x00f6, B:37:0x0109, B:36:0x0108, B:46:0x0164, B:48:0x018c, B:49:0x0199, B:55:0x021e, B:57:0x023f, B:66:0x0277, B:68:0x02aa, B:70:0x02b7, B:72:0x02bb, B:74:0x02bf, B:76:0x02c9, B:77:0x02cc, B:79:0x02eb, B:81:0x02f6, B:82:0x030b, B:83:0x030f, B:85:0x0313, B:87:0x031e, B:88:0x0334, B:90:0x0338, B:92:0x0343, B:93:0x0357, B:95:0x035b, B:97:0x0366, B:120:0x03c9), top: B:956:0x00b6, outer: #45 }] */
    /* JADX WARN: Removed duplicated region for block: B:921:0x17ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0357 A[Catch: Exception -> 0x03f5, all -> 0x03f7, TryCatch #5 {Exception -> 0x03f5, blocks: (B:31:0x00c6, B:34:0x00f6, B:37:0x0109, B:36:0x0108, B:46:0x0164, B:48:0x018c, B:49:0x0199, B:55:0x021e, B:57:0x023f, B:66:0x0277, B:68:0x02aa, B:70:0x02b7, B:72:0x02bb, B:74:0x02bf, B:76:0x02c9, B:77:0x02cc, B:79:0x02eb, B:81:0x02f6, B:82:0x030b, B:83:0x030f, B:85:0x0313, B:87:0x031e, B:88:0x0334, B:90:0x0338, B:92:0x0343, B:93:0x0357, B:95:0x035b, B:97:0x0366, B:120:0x03c9), top: B:956:0x00b6, outer: #45 }] */
    /* JADX WARN: Type inference failed for: r2v58, types: [X.1GB, X.9Lg] */
    /* JADX WARN: Type inference failed for: r3v59, types: [X.26u] */
    /* JADX WARN: Type inference failed for: r3v60, types: [X.4Cm] */
    /* JADX WARN: Type inference failed for: r3v61, types: [X.2GO] */
    /* JADX WARN: Type inference failed for: r5v1, types: [X.2GM] */
    /* JADX WARN: Type inference failed for: r5v11, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v138 */
    /* JADX WARN: Type inference failed for: r5v139, types: [X.2GM] */
    /* JADX WARN: Type inference failed for: r5v14, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v157, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v170, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v20, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v27, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v3, types: [X.1GB] */
    /* JADX WARN: Type inference failed for: r5v5, types: [X.26T] */
    /* JADX WARN: Type inference failed for: r5v6, types: [X.1GB, X.9KV] */
    /* JADX WARN: Type inference failed for: r5v7, types: [X.2GM] */
    /* JADX WARN: Type inference failed for: r5v73 */
    /* JADX WARN: Type inference failed for: r5v74 */
    /* JADX WARN: Type inference failed for: r6v60, types: [X.1GB, X.9LC] */
    /* JADX WARN: Type inference failed for: r8v65, types: [X.8kj] */
    /* JADX WARN: Type inference failed for: r9v83, types: [X.1GB, X.9LW] */
    /* JADX WARN: Type inference failed for: r9v84, types: [X.1GB, X.9Ln] */
    /* JADX WARN: Type inference failed for: r9v86, types: [X.1GB, X.9Ll] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0W(C1GB c1gb, C41681s6 c41681s6, int i, int i2) {
        long j;
        ?? A2N;
        long j2;
        C195779Ky c195779Ky;
        C196739Os c196739Os;
        C1GB c1gbA2N;
        int i3;
        C118275hO c118275hOA0y;
        String strA16;
        String strA0t;
        Message message;
        boolean z;
        InterfaceC22304AjR interfaceC22304AjR;
        C26T c26tA0X;
        C118275hO c118275hOA0y2;
        C118275hO c118275hOA0y3;
        C118285hP c118285hPA0y;
        String strA0t2;
        String strA0q;
        String strA17;
        String strA172;
        String strA0t3;
        InterfaceC187048r6 interfaceC187048r6;
        C26u c26uA01;
        Uri uriA04;
        Uri uriA042;
        InterfaceC22304AjR interfaceC22304AjR2;
        C118265hN c118265hNBG0;
        C118275hO c118275hOA0y4;
        String strA0t4;
        InterfaceC22304AjR interfaceC22304AjR3;
        C118265hN c118265hNBG02;
        C118275hO c118275hOA0y5;
        String strA0t5;
        C118265hN c118265hNBG03;
        C118275hO c118275hOA0y6;
        C118265hN c118265hNBG04;
        C118275hO c118275hOA0y7;
        InterfaceC22304AjR interfaceC22304AjR4;
        C118265hN c118265hNBG05;
        C118275hO c118275hOA0y8;
        C118285hP c118285hPA11;
        C118265hN c118265hNBG06;
        C118275hO c118275hOA0y9;
        InterfaceC22304AjR interfaceC22304AjR5;
        C118265hN c118265hNBG07;
        C118275hO c118275hOA0y10;
        InterfaceC22304AjR interfaceC22304AjR6;
        C118265hN c118265hNBG08;
        C118275hO c118275hOA0y11;
        C9OS c9os;
        InterfaceC22304AjR interfaceC22304AjR7;
        C118265hN c118265hNBG09;
        C118275hO c118275hOA0y12;
        C118285hP c118285hPA0y2;
        InterfaceC22304AjR interfaceC22304AjR8;
        C118265hN c118265hNBG010;
        C118285hP c118285hPA0y3;
        Resources resourcesA09;
        float dimension;
        float f;
        ThreadKey threadKey;
        ImmutableList immutableList;
        C1GB c1gb2;
        C9O9 c9o9;
        C178898b0 c178898b0A05;
        C1GB c1gbA2N2;
        int size;
        int i4;
        int i5;
        boolean z2;
        ?? A01;
        EnumC45451zD enumC45451zD;
        long j3;
        boolean zA0F;
        C26T c26t;
        EnumC113145Sj enumC113145SjA00;
        C195919Lm c195919Lm;
        C1GB c1gb3;
        C26T c26t2;
        boolean zA0F2;
        int i6;
        C1GB c1gb4;
        C1GB c1gb5;
        C1GB c1gbA2N3;
        C1GB c1gb6 = c1gb;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A0i;
        c1ye.A05("messaging.threadview.message.decorations.wrapper.MessageWrapperDecorationInterfaceSpec", "wrapComponent");
        Uri uriA043 = null;
        C1GB c1gb7 = null;
        Uri uriA044 = null;
        try {
            try {
                try {
                    if (i == 24) {
                        if (A0V(this)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.xma.logging.messagewrapperdecoration.xmaeventsloggingmessagewrapperdecoration.XmaEventsLoggingMessageWrapperDecorationImplementation", "wrapComponent");
                            XmaEventsLoggingMessageWrapperDecorationImplementation xmaEventsLoggingMessageWrapperDecorationImplementation = this.A0C;
                            Context context = xmaEventsLoggingMessageWrapperDecorationImplementation.A00;
                            C2GO c2goA0e = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                            c2goA0e.A1d(AbstractC165607oQ.A0b(new C186668qQ(37, context, xmaEventsLoggingMessageWrapperDecorationImplementation)));
                            c1gbA2N3 = c2goA0e.A2N();
                            j2 = c1ye.A00;
                            c1gb4 = c1gbA2N3;
                            if (Systrace.A0F(j2)) {
                                c1gb5 = c1gbA2N3;
                                C0CT.A00(j2, 820237276);
                                c1gb4 = c1gb5;
                            }
                        }
                        return null;
                    }
                    if (i == 22) {
                        if (A0B(this)) {
                            atomicIntegerA15.getAndIncrement();
                            c1ye.A04("messaging.media.threadview.messagedecoration.contentattribution.ContentAttributionDecoration", "wrapComponent");
                            C181488gO c181488gO = this.A10;
                            C24750yX.A0G(c181488gO, 3);
                            InterfaceC21908AcS interfaceC21908AcS = c181488gO.A0C;
                            if (interfaceC21908AcS == null) {
                                throw AnonymousClass001.A0O();
                            }
                            AttributionApp attributionApp = AbstractC187088rA.A03(((C131016Ek) interfaceC21908AcS).A00, 0).A07;
                            c1gbA2N3 = c1gb6;
                            if (attributionApp != null) {
                                String str = attributionApp.A00;
                                if (C24750yX.areEqual(str, C9YS.A02.value)) {
                                    i6 = C01892.messenger_gif_attribution_giphy;
                                } else {
                                    c1gbA2N3 = c1gb6;
                                    if (C24750yX.areEqual(str, C9YS.A04.value)) {
                                        i6 = C01892.messenger_gif_attribution_tenor;
                                    }
                                }
                                C21448ANc c21448ANc = new C21448ANc(Integer.valueOf(i6));
                                C44101wk c44101wk = new C44101wk(c41681s6);
                                C6BA c6ba = C6BA.A00;
                                C24750yX.A0D(c6ba);
                                c1gbA2N3 = c21448ANc.ANG(c1gb6, c44101wk, c6ba, interfaceC21908AcS, C24750yX.A07(interfaceC21908AcS), 0);
                            }
                            j2 = c1ye.A00;
                            c1gb4 = c1gbA2N3;
                            if (Systrace.A0F(j2)) {
                            }
                        }
                        return null;
                    }
                    try {
                        try {
                            if (i == 17) {
                                if (A0D(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.powerups.fire.messagewrapperdecoration.FireMessageWrapperDecoration", "wrapComponent");
                                    FbUserSession fbUserSession = this.A0l;
                                    C28u c28u = this.A15;
                                    C181488gO c181488gO2 = this.A10;
                                    AbstractC90674Kz abstractC90674Kz = this.A0n;
                                    Context context2 = this.A0j;
                                    C24750yX.A0G(fbUserSession, 0);
                                    AbstractC93764aE.A14(c28u, c181488gO2, abstractC90674Kz);
                                    C24750yX.A0G(context2, 8);
                                    C27801Bb c27801Bb = new C27801Bb(context2, 68316);
                                    C272118f.A01(68077);
                                    String strA00 = C8aP.A00(c181488gO2);
                                    if (strA00 == null) {
                                        C0NH c0nh = (C0NH) C272118f.A01(65727);
                                        Map map = C08O.A03;
                                        c0nh.DBR(AbstractC069208n.A01(FireMessageWrapperDecoration.class), "Got to wrapComponent without an invalid message ID");
                                        c26t2 = null;
                                    } else {
                                        C1290065y c1290065yA01 = ((C179488c8) c27801Bb.get()).A01(EnumC179518cB.A04, EnumC179498c9.A03, false);
                                        C7BO c7bo = (C7BO) abstractC90674Kz.A00(67627);
                                        C26u c26uA012 = C26D.A01(c41681s6, null, 0);
                                        int i7 = c1290065yA01.A02;
                                        C29Y c29y = C29X.A02;
                                        c26uA012.A2P(new C38540IPh(c1gb6, C61682qx.A00(null, C0RG.A0u, 0, Double.doubleToRawLongBits(50.0d)), c7bo, strA00, i7, i2));
                                        c26uA012.A2R(c28u);
                                        c26t2 = c26uA012.A00;
                                    }
                                    if (zA0F2) {
                                        c1gb5 = c26t2;
                                        C0CT.A00(j2, 820237276);
                                        c1gb4 = c1gb5;
                                    }
                                }
                                return null;
                            }
                            if (i == 16) {
                                if (A0E(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.powerups.giftbox.overlaydecoration.GiftBoxMessageOverlayDecoration", "wrapComponent");
                                    FbUserSession fbUserSession2 = this.A0l;
                                    C181488gO c181488gO3 = this.A10;
                                    InterfaceC22326Ajn interfaceC22326Ajn = this.A0u;
                                    AbstractC90674Kz abstractC90674Kz2 = this.A0n;
                                    Context context3 = this.A0j;
                                    C18O.A1M(fbUserSession2, 0, c181488gO3);
                                    AbstractC93764aE.A14(interfaceC22326Ajn, abstractC90674Kz2, context3);
                                    Context contextA00 = C41681s6.A00(c41681s6);
                                    C27801Bb c27801Bb2 = new C27801Bb(contextA00, 68316);
                                    C272118f.A01(68077);
                                    String strA002 = C8aP.A00(c181488gO3);
                                    if (strA002 == null) {
                                        C18P.A0O().DBR("GiftBoxMessageOverlayDecoration", "Got to wrapComponent with an invalid messageId.");
                                        c1gb3 = c1gb6;
                                    } else {
                                        C1290065y c1290065yA012 = ((C179488c8) c27801Bb2.get()).A01(EnumC179518cB.A04, EnumC179498c9.A03, false);
                                        Resources resourcesA0F = C18N.A0F(contextA00);
                                        int iMax = Math.max(0, C0CS.A03(resourcesA0F, 1.0f) - i2);
                                        int iMax2 = Math.max(0, i2 - C0CS.A03(resourcesA0F, 1.0f));
                                        OYF oyf = (OYF) abstractC90674Kz2.A00(67614);
                                        C26u c26uA013 = C26D.A01(c41681s6, null, 0);
                                        AnonymousClass277 anonymousClass277 = AnonymousClass277.BOTTOM;
                                        c26uA013.A20(anonymousClass277, iMax);
                                        c26uA013.A2P(c1gb6);
                                        C46131Lrl c46131LrlA05 = C46154LsP.A05(c41681s6);
                                        c46131LrlA05.A2Q(strA002);
                                        c46131LrlA05.A2P(oyf);
                                        c46131LrlA05.A0R();
                                        c46131LrlA05.A0Q();
                                        c46131LrlA05.A22(AnonymousClass277.TOP, 0);
                                        c46131LrlA05.A22(AnonymousClass277.RIGHT, 0);
                                        c46131LrlA05.A22(anonymousClass277, iMax2);
                                        c46131LrlA05.A01.A01 = new AnonymousClass946(c181488gO3, interfaceC22326Ajn, 1);
                                        c46131LrlA05.A2O(c1290065yA012.A02);
                                        c26uA013.A2O(c46131LrlA05);
                                        c1gb3 = c26uA013.A00;
                                    }
                                    j2 = c1ye.A00;
                                    c1gb5 = c1gb3;
                                    c1gb4 = c1gb3;
                                    if (Systrace.A0F(j2)) {
                                        C0CT.A00(j2, 820237276);
                                        c1gb4 = c1gb5;
                                    }
                                }
                                return null;
                            }
                            if (i == 15) {
                                if (A0F(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.powerups.hearts.messagewrapperdecoration.HeartsMessageWrapperDecoration", "wrapComponent");
                                    FbUserSession fbUserSession3 = this.A0l;
                                    C28u c28u2 = this.A15;
                                    C181488gO c181488gO4 = this.A10;
                                    AbstractC90674Kz abstractC90674Kz3 = this.A0n;
                                    Context context4 = this.A0j;
                                    C24750yX.A0G(fbUserSession3, 0);
                                    AbstractC93764aE.A14(c28u2, c181488gO4, abstractC90674Kz3);
                                    C24750yX.A0G(context4, 8);
                                    C272118f.A01(68077);
                                    String strA003 = C8aP.A00(c181488gO4);
                                    C1GB c1gb8 = c1gb6;
                                    if (strA003 != null) {
                                        C136286aA c136286aA = (C136286aA) abstractC90674Kz3.A00(65929);
                                        C26u c26uA014 = C26D.A01(c41681s6, null, 0);
                                        c26uA014.A2P(new Ls0(c1gb6, c136286aA, strA003, C17700kr.A00));
                                        c26uA014.A2R(c28u2);
                                        c1gb8 = c26uA014.A00;
                                    }
                                    j2 = c1ye.A00;
                                    c1gb4 = c1gb8;
                                    if (Systrace.A0F(j2)) {
                                        c1gb5 = c1gb8;
                                        C0CT.A00(j2, 820237276);
                                        c1gb4 = c1gb5;
                                    }
                                }
                                return null;
                            }
                            if (i == 40) {
                                if (A0G(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.powerupsavatar.common.messagedecoration.AvatarPowerUpDecoration", "wrapComponent");
                                    C181488gO c181488gO5 = this.A10;
                                    C28u c28u3 = this.A15;
                                    AbstractC90674Kz abstractC90674Kz4 = this.A0n;
                                    FbUserSession fbUserSession4 = this.A0l;
                                    AbstractC93764aE.A0k(2, c181488gO5, c28u3, abstractC90674Kz4);
                                    C24750yX.A0G(fbUserSession4, 5);
                                    C8YO c8yo = (C8YO) C272118f.A01(68071);
                                    C27801Bb c27801Bb3 = new C27801Bb(C41681s6.A00(c41681s6), 68316);
                                    String strA004 = C8YO.A00(c181488gO5);
                                    Map map2 = AvatarPowerUpDecoration.A00;
                                    Uri uri = (Uri) map2.get(strA004);
                                    if (uri == null) {
                                        List list = c181488gO5.A0R;
                                        C24750yX.A0B(list);
                                        ImageAttachmentData imageAttachmentData = (ImageAttachmentData) AbstractC12100Xa.A0V(list);
                                        C1GB c1gb9 = c1gb6;
                                        if (imageAttachmentData != null) {
                                            ImageAttachmentUris imageAttachmentUris = imageAttachmentData.A06;
                                            c1gb9 = c1gb6;
                                            if (imageAttachmentUris != null) {
                                                uri = imageAttachmentUris.A02;
                                                c1gb9 = c1gb6;
                                                if (uri != null) {
                                                    c1gb9 = c1gb6;
                                                    if (!AbstractC18130li.A0Q(C24750yX.A03(uri))) {
                                                        map2.put(strA004, uri);
                                                        float f2 = ((C179488c8) c27801Bb3.get()).A01(EnumC179518cB.A04, EnumC179498c9.A03, false).A02;
                                                        enumC113145SjA00 = c181488gO5.A03.A0B().A00();
                                                        if (enumC113145SjA00 != EnumC113145Sj.A08) {
                                                            C273418w.A0G(c8yo.A00);
                                                            if (C6X6.A00()) {
                                                                C24750yX.A0G(strA004, 4);
                                                                ?? c195909Ll = new C195909Ll();
                                                                c195909Ll.A02 = fbUserSession4;
                                                                c195909Ll.A03 = c1gb6;
                                                                c195909Ll.A00 = f2;
                                                                c195909Ll.A05 = strA004;
                                                                c195909Ll.A04 = c28u3;
                                                                c195909Ll.A01 = uri;
                                                                c195919Lm = c195909Ll;
                                                            } else if (enumC113145SjA00 == EnumC113145Sj.A0A) {
                                                                C273418w.A0G(c8yo.A00);
                                                                if (C6X6.A00()) {
                                                                    C24750yX.A0G(strA004, 4);
                                                                    ?? c195929Ln = new C195929Ln();
                                                                    c195929Ln.A02 = fbUserSession4;
                                                                    c195929Ln.A03 = c1gb6;
                                                                    c195929Ln.A00 = f2;
                                                                    c195929Ln.A05 = strA004;
                                                                    c195929Ln.A04 = c28u3;
                                                                    c195929Ln.A01 = uri;
                                                                    c195919Lm = c195929Ln;
                                                                } else if (enumC113145SjA00 == EnumC113145Sj.A07) {
                                                                    C273418w.A0G(c8yo.A00);
                                                                    if (C6X6.A00()) {
                                                                        C24750yX.A0G(strA004, 3);
                                                                        ?? c9lw = new C9LW();
                                                                        c9lw.A02 = c1gb6;
                                                                        c9lw.A00 = f2;
                                                                        c9lw.A04 = strA004;
                                                                        c9lw.A03 = c28u3;
                                                                        c9lw.A01 = uri;
                                                                        c195919Lm = c9lw;
                                                                    } else {
                                                                        c1gb9 = c1gb6;
                                                                        if (enumC113145SjA00 == EnumC113145Sj.A09) {
                                                                            C273418w.A0G(c8yo.A00);
                                                                            c1gb9 = c1gb6;
                                                                            if (C6X6.A00()) {
                                                                                C24750yX.A0G(strA004, 3);
                                                                                C195919Lm c195919Lm2 = new C195919Lm();
                                                                                c195919Lm2.A01 = fbUserSession4;
                                                                                c195919Lm2.A03 = c1gb6;
                                                                                c195919Lm2.A05 = strA004;
                                                                                c195919Lm2.A02 = abstractC90674Kz4;
                                                                                c195919Lm2.A04 = c28u3;
                                                                                c195919Lm2.A00 = uri;
                                                                                c195919Lm = c195919Lm2;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                            c1gb9 = c195919Lm;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        j2 = c1ye.A00;
                                        c1gb4 = c1gb9;
                                        if (Systrace.A0F(j2)) {
                                            c1gb5 = c1gb9;
                                            C0CT.A00(j2, 820237276);
                                            c1gb4 = c1gb5;
                                        }
                                    } else {
                                        float f22 = ((C179488c8) c27801Bb3.get()).A01(EnumC179518cB.A04, EnumC179498c9.A03, false).A02;
                                        enumC113145SjA00 = c181488gO5.A03.A0B().A00();
                                        if (enumC113145SjA00 != EnumC113145Sj.A08) {
                                        }
                                    }
                                }
                                return null;
                            }
                            if (i == 5) {
                                if (A0Q(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.threadview.messagecontent.viewtag.MessageContentViewTagDecoration", "wrapComponent");
                                    C2GO c2goA0e2 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                    c2goA0e2.A27("message_content");
                                    c2goA0e2.A2F(false);
                                    c1gbA2N3 = c2goA0e2.A2N();
                                    j2 = c1ye.A00;
                                    c1gb4 = c1gbA2N3;
                                    if (Systrace.A0F(j2)) {
                                    }
                                }
                            } else if (i == 20) {
                                if (A0C(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.pinnedmessages.production.messagewrapperdecoration.PinnedMessageWrapperDecorationImplementation", "wrapComponent");
                                    C181488gO c181488gO6 = this.A10;
                                    FbUserSession fbUserSession5 = this.A0l;
                                    C18P.A1K(c181488gO6, fbUserSession5);
                                    C26u c26uA015 = C26D.A01(c41681s6, null, 0);
                                    c26uA015.A2S(EnumC49622Gn.FLEX_END);
                                    c26uA015.A2P(c1gb6);
                                    boolean z3 = c181488gO6.A0a;
                                    C195489Jv c195489Jv = new C195489Jv();
                                    c195489Jv.A01 = z3;
                                    c195489Jv.A00 = fbUserSession5;
                                    C26T c26tA0G = AbstractC165617oR.A0G(c26uA015, c195489Jv);
                                    j2 = c1ye.A00;
                                    c1gb4 = c26tA0G;
                                    if (Systrace.A0F(j2)) {
                                        c1gb5 = c26tA0G;
                                        C0CT.A00(j2, 820237276);
                                        c1gb4 = c1gb5;
                                    }
                                }
                            } else if (i == 4) {
                                if (A0N(this)) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.interfaceextensions.pill.MessagePillsDecoration", "wrapComponent");
                                        try {
                                            Capabilities capabilities = this.A14;
                                            C28u c28u4 = this.A15;
                                            FbUserSession fbUserSession6 = this.A0l;
                                            C181488gO c181488gO7 = this.A10;
                                            InterfaceC187048r6 interfaceC187048r62 = this.A0o;
                                            InterfaceC21989Adm interfaceC21989Adm = this.A0w;
                                            InterfaceC165037nE interfaceC165037nE = this.A0t;
                                            AbstractC90674Kz abstractC90674Kz5 = this.A0n;
                                            C0X0 c0x0 = this.A0k;
                                            C24750yX.A0G(capabilities, 3);
                                            C24750yX.A0G(c28u4, 4);
                                            AbstractC93764aE.A14(fbUserSession6, c181488gO7, interfaceC187048r62);
                                            AbstractC165637oT.A1O(interfaceC21989Adm, interfaceC165037nE);
                                            AbstractC165617oR.A1V(abstractC90674Kz5, 10, c0x0);
                                            C183708kg c183708kg = (C183708kg) C272118f.A01(100166);
                                            try {
                                                ComponentsSystrace.A01("createReactionsComponent");
                                                Context context5 = c41681s6.A0C;
                                                C2GI c2gi = null;
                                                ArrayList arrayListA00 = ((C178768an) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_pill_MessagePillDecorationInterfaceSpec", "All", new Object[]{context5, fbUserSession6, c181488gO7, interfaceC187048r62, c0x0, interfaceC165037nE, interfaceC21989Adm, abstractC90674Kz5, capabilities})).A00(c41681s6);
                                                if (!arrayListA00.isEmpty()) {
                                                    int iA03 = C0CS.A03(C18N.A0F(context5), C273418w.A0K(c183708kg.A00) ^ true ? -20.0f : -21.5f) + i2;
                                                    C2GK c2gkA05 = C2GI.A05(c41681s6);
                                                    c2gkA05.A0R();
                                                    c2gkA05.A22(AnonymousClass277.END, 0);
                                                    c2gkA05.A22(AnonymousClass277.BOTTOM, iA03);
                                                    c2gkA05.A2O(AbstractC165607oQ.A02(EnumC45451zD.A07));
                                                    Iterator it = arrayListA00.iterator();
                                                    while (it.hasNext()) {
                                                        c2gkA05.A2P((C1GB) it.next());
                                                    }
                                                    C18Q.A0O(c2gkA05);
                                                    c2gi = c2gkA05.A01;
                                                }
                                                ComponentsSystrace.A00();
                                                for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                                                    if (stackTraceElement.getFileName() != null && !stackTraceElement.getFileName().contains("ProbablyNotNull") && (!stackTraceElement.getMethodName().contains("StackTrace") || (!stackTraceElement.getFileName().endsWith("Thread.java") && !stackTraceElement.getFileName().endsWith("Stack.java")))) {
                                                        ConcurrentMap concurrentMap = AbstractC178788ap.A00;
                                                        final String fileName = stackTraceElement.getFileName();
                                                        final String className = stackTraceElement.getClassName();
                                                        final String methodName = stackTraceElement.getMethodName();
                                                        final Integer numValueOf = Integer.valueOf(stackTraceElement.getLineNumber());
                                                        final boolean zA1T = AnonymousClass001.A1T(c2gi);
                                                        C18N.A1O(new C0JW(numValueOf, fileName, className, methodName, zA1T) { // from class: X.8aq
                                                            public final Integer A00;
                                                            public final String A01;
                                                            public final String A02;
                                                            public final String A03;
                                                            public final boolean A04;

                                                            {
                                                                this.A03 = fileName;
                                                                this.A02 = className;
                                                                this.A01 = methodName;
                                                                this.A00 = numValueOf;
                                                                this.A04 = zA1T;
                                                            }

                                                            public boolean equals(Object obj) {
                                                                if (this != obj) {
                                                                    if (obj instanceof C178798aq) {
                                                                        C178798aq c178798aq = (C178798aq) obj;
                                                                        if (!C24750yX.areEqual(this.A03, c178798aq.A03) || !C24750yX.areEqual(this.A02, c178798aq.A02) || !C24750yX.areEqual(this.A01, c178798aq.A01) || !C24750yX.areEqual(this.A00, c178798aq.A00) || this.A04 != c178798aq.A04) {
                                                                        }
                                                                    }
                                                                    return false;
                                                                }
                                                                return true;
                                                            }

                                                            public int hashCode() {
                                                                String str2 = this.A03;
                                                                int iHashCode = (str2 == null ? 0 : str2.hashCode()) * 31;
                                                                String str3 = this.A02;
                                                                int iHashCode2 = (iHashCode + (str3 == null ? 0 : str3.hashCode())) * 31;
                                                                String str4 = this.A01;
                                                                int iHashCode3 = (iHashCode2 + (str4 == null ? 0 : str4.hashCode())) * 31;
                                                                Integer num = this.A00;
                                                                return ((iHashCode3 + (num != null ? num.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A04);
                                                            }
                                                        }, true, concurrentMap);
                                                        break;
                                                    }
                                                }
                                                if (c2gi == null) {
                                                    c26t = null;
                                                } else {
                                                    C26u c26uA016 = C26D.A01(c41681s6, null, 0);
                                                    C26u c26uA0T = AbstractC165627oS.A0T(c1gb6, c2gi, c41681s6);
                                                    c26uA0T.A2R(c28u4);
                                                    c26uA0T.A1y(AnonymousClass277.BOTTOM, MessagePillsDecoration.A00(C18N.A0F(context5), i2));
                                                    c26uA016.A2P(c26uA0T.A00);
                                                    c26uA016.A2R(c28u4);
                                                    c26t = c26uA016.A00;
                                                }
                                                j2 = c1ye.A00;
                                                c1gb4 = c26t;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c26t;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Throwable th) {
                                                ComponentsSystrace.A00();
                                                throw th;
                                            }
                                        } catch (Exception e) {
                                            throw e;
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
                            } else if (i == 3) {
                                if (A0M(this)) {
                                    try {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.interfaceextensions.gutter.GutterDecoration", "wrapComponent");
                                        try {
                                            GutterDecoration gutterDecoration = this.A0A;
                                            AbstractC90674Kz abstractC90674Kz6 = this.A0n;
                                            C181488gO c181488gO8 = this.A10;
                                            EnumC182458iJ enumC182458iJ = this.A11;
                                            InterfaceC187048r6 interfaceC187048r63 = this.A0o;
                                            C28u c28u5 = this.A15;
                                            EnumC49622Gn enumC49622Gn = this.A16;
                                            C0X0 c0x02 = this.A0k;
                                            C178368a2 c178368a2 = this.A0z;
                                            boolean z4 = this.A17;
                                            InterfaceC22117Afz interfaceC22117Afz = this.A0v;
                                            FbUserSession fbUserSession7 = this.A0l;
                                            C24750yX.A0G(abstractC90674Kz6, 3);
                                            C24750yX.A0G(c181488gO8, 4);
                                            AbstractC93764aE.A14(enumC182458iJ, interfaceC187048r63, c28u5);
                                            AbstractC165637oT.A1O(enumC49622Gn, c0x02);
                                            AbstractC165617oR.A1W(c178368a2, 10, interfaceC22117Afz);
                                            C24750yX.A0G(fbUserSession7, 13);
                                            AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
                                            anonymousClass273A01.A2P(c1gb6);
                                            C273418w.A0G(gutterDecoration.A00);
                                            if (enumC182458iJ != EnumC182458iJ.A0L) {
                                                Message message2 = c181488gO8.A03;
                                                if (C4IA.A03(message2) || z4) {
                                                    c178898b0A05 = C178888az.A05(c41681s6);
                                                    c178898b0A05.A01.A00 = AbstractC165637oT.A00(C18N.A0F(c41681s6.A0C));
                                                    c178898b0A05.A0L();
                                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                                        c178898b0A05.A0D();
                                                    }
                                                    c1gbA2N2 = c178898b0A05.A01;
                                                    C24750yX.A0C(c1gbA2N2);
                                                    anonymousClass273A01.A2P(c1gbA2N2);
                                                    boolean z5 = c181488gO8.A0a;
                                                    AnonymousClass271 anonymousClass271 = anonymousClass273A01.A00;
                                                    anonymousClass271.A05 = z5;
                                                    anonymousClass273A01.A0f(100.0f);
                                                    anonymousClass273A01.A2U();
                                                    anonymousClass273A01.A2S(enumC49622Gn);
                                                    j2 = c1ye.A00;
                                                    c1gb4 = anonymousClass271;
                                                    if (Systrace.A0F(j2)) {
                                                        c1gb5 = anonymousClass271;
                                                        C0CT.A00(j2, 820237276);
                                                        c1gb4 = c1gb5;
                                                    }
                                                } else {
                                                    Context context6 = c41681s6.A0C;
                                                    C178838au c178838au = ((C178828at) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_MessageDecorationInterfaceSpec", "Gutter", new Object[]{context6, c181488gO8, enumC182458iJ, interfaceC187048r63, c0x02, abstractC90674Kz6, c178368a2, interfaceC22117Afz, fbUserSession7})).A00;
                                                    atomicIntegerA15.getAndIncrement();
                                                    C1YE c1ye2 = c178838au.A08;
                                                    c1ye2.A05("messaging.threadview.message.decorations.MessageDecorationInterfaceSpec", "createComponent");
                                                    try {
                                                        int i8 = c178838au.A00;
                                                        int i9 = i8;
                                                        if (i8 == -1) {
                                                            ?? A1N = AnonymousClass001.A1N(C178838au.A00(c178838au) ? 1 : 0);
                                                            int i10 = A1N;
                                                            if (C178838au.A01(c178838au)) {
                                                                i10 = A1N + 1;
                                                            }
                                                            int i11 = i10;
                                                            if (C178838au.A02(c178838au)) {
                                                                i11 = i10 + 1;
                                                            }
                                                            c178838au.A00 = i11;
                                                            i9 = i11;
                                                        }
                                                        ArrayList arrayListA0u = AnonymousClass001.A0u(i9);
                                                        if (C178838au.A00(c178838au)) {
                                                            atomicIntegerA15.getAndIncrement();
                                                            c1ye2.A04("messaging.forward.forward.messagebutton.ForwardButtonMessageDecoration", "createComponent");
                                                            try {
                                                                try {
                                                                    C181488gO c181488gO9 = c178838au.A09;
                                                                    InterfaceC187048r6 interfaceC187048r64 = c178838au.A07;
                                                                    FbUserSession fbUserSession8 = c178838au.A06;
                                                                    C0X0 c0x03 = c178838au.A05;
                                                                    C24750yX.A0G(c181488gO9, 1);
                                                                    C24750yX.A0G(interfaceC187048r64, 2);
                                                                    C24750yX.A0G(fbUserSession8, 3);
                                                                    C24750yX.A0G(c0x03, 4);
                                                                    C29Y c29y2 = C29X.A02;
                                                                    arrayListA0u.add(new C177418Ux(c0x03, fbUserSession8, C61672qw.A00(null, C0RG.A0C, 0.0f, 1), interfaceC187048r64, c181488gO9));
                                                                    C18P.A18(c1ye2);
                                                                    if (C178838au.A01(c178838au)) {
                                                                        if (C178838au.A02(c178838au)) {
                                                                        }
                                                                        while (true) {
                                                                            size = arrayListA0u.size();
                                                                            i4 = c178838au.A00;
                                                                            i5 = i4;
                                                                            if (i4 == -1) {
                                                                            }
                                                                            if (size < i5) {
                                                                            }
                                                                            arrayListA0u.add(null);
                                                                        }
                                                                        c1ye2.A00();
                                                                        z2 = false;
                                                                        if (c181488gO8.A04.A02("ai_bot_feedback_upsell_eligibility")) {
                                                                            z2 = true;
                                                                        }
                                                                        if (AbstractC182408iA.A05(message2)) {
                                                                        }
                                                                        if (!arrayListA0u.isEmpty()) {
                                                                        }
                                                                        c178898b0A05 = C178888az.A05(c41681s6);
                                                                        c178898b0A05.A01.A00 = AbstractC165637oT.A00(C18N.A0F(c41681s6.A0C));
                                                                        c178898b0A05.A0L();
                                                                        if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                                                        }
                                                                        c1gbA2N2 = c178898b0A05.A01;
                                                                        C24750yX.A0C(c1gbA2N2);
                                                                        anonymousClass273A01.A2P(c1gbA2N2);
                                                                        boolean z52 = c181488gO8.A0a;
                                                                        AnonymousClass271 anonymousClass2712 = anonymousClass273A01.A00;
                                                                        anonymousClass2712.A05 = z52;
                                                                        anonymousClass273A01.A0f(100.0f);
                                                                        anonymousClass273A01.A2U();
                                                                        anonymousClass273A01.A2S(enumC49622Gn);
                                                                        j2 = c1ye.A00;
                                                                        c1gb4 = anonymousClass2712;
                                                                        if (Systrace.A0F(j2)) {
                                                                        }
                                                                    } else {
                                                                        atomicIntegerA15.getAndIncrement();
                                                                        c1ye2.A04("messaging.integrity.frx.reportonmediabubble.reportonmediabubble.ReportOnMediaBubbleDecoration", "createComponent");
                                                                        try {
                                                                            try {
                                                                                C181488gO c181488gO10 = c178838au.A09;
                                                                                InterfaceC187048r6 interfaceC187048r65 = c178838au.A07;
                                                                                C0X0 c0x04 = c178838au.A05;
                                                                                FbUserSession fbUserSession9 = c178838au.A06;
                                                                                C24750yX.A0G(c181488gO10, 1);
                                                                                C24750yX.A0G(interfaceC187048r65, 2);
                                                                                C24750yX.A0G(c0x04, 3);
                                                                                C24750yX.A0G(fbUserSession9, 4);
                                                                                C29Y c29y3 = C29X.A02;
                                                                                C29X c29xA00 = C61682qx.A00(C61672qw.A00(null, C0RG.A0C, 0.0f, 1), C0RG.A0A, 0, AbstractC165617oR.A08(c41681s6, EnumC45451zD.A03.sizeRes));
                                                                                C9LG c9lg = new C9LG();
                                                                                c9lg.A01 = fbUserSession9;
                                                                                c9lg.A03 = interfaceC187048r65;
                                                                                c9lg.A04 = c181488gO10;
                                                                                c9lg.A00 = c0x04;
                                                                                c9lg.A02 = c29xA00;
                                                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                arrayListA0u.add(c9lg);
                                                                                C18P.A18(c1ye2);
                                                                                if (C178838au.A02(c178838au)) {
                                                                                    atomicIntegerA15.getAndIncrement();
                                                                                    c1ye2.A04("messaging.publicchats.sharetostory.sharetostorybutton.ShareToStoryButtonDecoration", "createComponent");
                                                                                    try {
                                                                                        try {
                                                                                            ShareToStoryButtonDecoration shareToStoryButtonDecoration = c178838au.A01;
                                                                                            arrayListA0u.add(new C1926796q(shareToStoryButtonDecoration.A00, AbstractC165607oQ.A0b(new C22404Al4(shareToStoryButtonDecoration, 30)), ((C135306Wa) AbstractC272018e.A05(68314)).A02(shareToStoryButtonDecoration.A01)));
                                                                                            C18P.A18(c1ye2);
                                                                                        } catch (Exception e2) {
                                                                                            throw e2;
                                                                                        }
                                                                                    } catch (Throwable th3) {
                                                                                        th = th3;
                                                                                        j3 = c1ye2.A00;
                                                                                        if (!Systrace.A0F(j3)) {
                                                                                            throw th;
                                                                                        }
                                                                                        C0CT.A00(j3, 820237276);
                                                                                        throw th;
                                                                                    }
                                                                                }
                                                                                while (true) {
                                                                                    size = arrayListA0u.size();
                                                                                    i4 = c178838au.A00;
                                                                                    i5 = i4;
                                                                                    if (i4 == -1) {
                                                                                        ?? A1N2 = AnonymousClass001.A1N(C178838au.A00(c178838au) ? 1 : 0);
                                                                                        int i12 = A1N2;
                                                                                        if (C178838au.A01(c178838au)) {
                                                                                            i12 = A1N2 + 1;
                                                                                        }
                                                                                        int i13 = i12;
                                                                                        if (C178838au.A02(c178838au)) {
                                                                                            i13 = i12 + 1;
                                                                                        }
                                                                                        c178838au.A00 = i13;
                                                                                        i5 = i13;
                                                                                    }
                                                                                    if (size < i5) {
                                                                                        break;
                                                                                    }
                                                                                    arrayListA0u.add(null);
                                                                                }
                                                                                c1ye2.A00();
                                                                                z2 = false;
                                                                                if (c181488gO8.A04.A02("ai_bot_feedback_upsell_eligibility") && !AbstractC182408iA.A06(message2)) {
                                                                                    z2 = true;
                                                                                }
                                                                                if (AbstractC182408iA.A05(message2) || z2) {
                                                                                    if (!arrayListA0u.isEmpty()) {
                                                                                        if (arrayListA0u.size() == 1) {
                                                                                            A01 = C2GL.A00(c41681s6);
                                                                                            A01.A2P((C1GB) arrayListA0u.get(0));
                                                                                        } else {
                                                                                            A01 = C26D.A01(c41681s6, null, 0);
                                                                                            A01.A2U();
                                                                                            Iterator it2 = arrayListA0u.iterator();
                                                                                            while (it2.hasNext()) {
                                                                                                A01.A2P((C1GB) it2.next());
                                                                                            }
                                                                                        }
                                                                                        A01.A0G();
                                                                                        AnonymousClass277 anonymousClass2772 = AnonymousClass277.START;
                                                                                        Resources resources = context6.getResources();
                                                                                        if (z2) {
                                                                                            C24750yX.A0C(resources);
                                                                                            enumC45451zD = EnumC45451zD.A07;
                                                                                        } else {
                                                                                            C24750yX.A0C(resources);
                                                                                            enumC45451zD = EnumC45451zD.A04;
                                                                                        }
                                                                                        A01.A1y(anonymousClass2772, resources.getDimensionPixelSize(enumC45451zD.sizeRes));
                                                                                        A01.A1y(AnonymousClass277.END, resources.getDimensionPixelSize(EnumC45451zD.A04.sizeRes));
                                                                                        A01.A1y(AnonymousClass277.BOTTOM, i2);
                                                                                        A01.A0L();
                                                                                        c1gbA2N2 = A01.A2N();
                                                                                        C24750yX.A0C(c1gbA2N2);
                                                                                        anonymousClass273A01.A2P(c1gbA2N2);
                                                                                        boolean z522 = c181488gO8.A0a;
                                                                                        AnonymousClass271 anonymousClass27122 = anonymousClass273A01.A00;
                                                                                        anonymousClass27122.A05 = z522;
                                                                                        anonymousClass273A01.A0f(100.0f);
                                                                                        anonymousClass273A01.A2U();
                                                                                        anonymousClass273A01.A2S(enumC49622Gn);
                                                                                        j2 = c1ye.A00;
                                                                                        c1gb4 = anonymousClass27122;
                                                                                        if (Systrace.A0F(j2)) {
                                                                                        }
                                                                                    }
                                                                                    c178898b0A05 = C178888az.A05(c41681s6);
                                                                                    c178898b0A05.A01.A00 = AbstractC165637oT.A00(C18N.A0F(c41681s6.A0C));
                                                                                    c178898b0A05.A0L();
                                                                                    if (AnonymousClass050.isZeroAlphaLoggingEnabled) {
                                                                                    }
                                                                                    c1gbA2N2 = c178898b0A05.A01;
                                                                                    C24750yX.A0C(c1gbA2N2);
                                                                                    anonymousClass273A01.A2P(c1gbA2N2);
                                                                                    boolean z5222 = c181488gO8.A0a;
                                                                                    AnonymousClass271 anonymousClass271222 = anonymousClass273A01.A00;
                                                                                    anonymousClass271222.A05 = z5222;
                                                                                    anonymousClass273A01.A0f(100.0f);
                                                                                    anonymousClass273A01.A2U();
                                                                                    anonymousClass273A01.A2S(enumC49622Gn);
                                                                                    j2 = c1ye.A00;
                                                                                    c1gb4 = anonymousClass271222;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                    }
                                                                                } else {
                                                                                    Resources resourcesA0F2 = C18N.A0F(context6);
                                                                                    int dimensionPixelSize = (resourcesA0F2.getDimensionPixelSize(EnumC45451zD.A04.sizeRes) * 2) + resourcesA0F2.getDimensionPixelSize(C01882._name_removed__res_0x7f19008c);
                                                                                    c178898b0A05 = C178888az.A05(c41681s6);
                                                                                    c178898b0A05.A01.A00 = dimensionPixelSize;
                                                                                    c178898b0A05.A0L();
                                                                                    c178898b0A05.A0D();
                                                                                    c1gbA2N2 = c178898b0A05.A01;
                                                                                    C24750yX.A0C(c1gbA2N2);
                                                                                    anonymousClass273A01.A2P(c1gbA2N2);
                                                                                    boolean z52222 = c181488gO8.A0a;
                                                                                    AnonymousClass271 anonymousClass2712222 = anonymousClass273A01.A00;
                                                                                    anonymousClass2712222.A05 = z52222;
                                                                                    anonymousClass273A01.A0f(100.0f);
                                                                                    anonymousClass273A01.A2U();
                                                                                    anonymousClass273A01.A2S(enumC49622Gn);
                                                                                    j2 = c1ye.A00;
                                                                                    c1gb4 = anonymousClass2712222;
                                                                                    if (Systrace.A0F(j2)) {
                                                                                    }
                                                                                }
                                                                            } catch (Throwable th4) {
                                                                                th = th4;
                                                                                j3 = c1ye2.A00;
                                                                                if (!Systrace.A0F(j3)) {
                                                                                    throw th;
                                                                                }
                                                                                C0CT.A00(j3, 820237276);
                                                                                throw th;
                                                                            }
                                                                        } catch (Exception e3) {
                                                                            throw e3;
                                                                        }
                                                                    }
                                                                } finally {
                                                                    th = th;
                                                                    if (!zA0F) {
                                                                    }
                                                                    C0CT.A00(j3, 820237276);
                                                                    throw th;
                                                                }
                                                            } catch (Exception e4) {
                                                                throw e4;
                                                            }
                                                        } else if (C178838au.A01(c178838au)) {
                                                        }
                                                    } catch (Throwable th5) {
                                                        c1ye2.A00();
                                                        throw th5;
                                                    }
                                                }
                                            }
                                        } catch (Exception e5) {
                                            throw e5;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                }
                            } else if (i == 57) {
                                if (A09(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.editmessage.editmessagehistory.editmessagehistorywrapper.EditMessageHistoryWrapperImplementation", "wrapComponent");
                                    try {
                                        try {
                                            FbUserSession fbUserSession10 = this.A0l;
                                            C181488gO c181488gO11 = this.A10;
                                            C28u c28u6 = this.A15;
                                            InterfaceC187048r6 interfaceC187048r66 = this.A0o;
                                            C24750yX.A0H(fbUserSession10, 0, c181488gO11);
                                            C24750yX.A0G(c28u6, 3);
                                            C24750yX.A0G(interfaceC187048r66, 4);
                                            C26u c26uA017 = C26D.A01(c41681s6, null, 0);
                                            Message message3 = c181488gO11.A03;
                                            ImmutableList immutableList2 = message3.A12;
                                            if (immutableList2 == null || immutableList2.isEmpty()) {
                                                c26uA017.A2P(c1gb6);
                                            } else {
                                                Iterator it3 = immutableList2.iterator();
                                                int i14 = 0;
                                                while (it3.hasNext()) {
                                                    int i15 = i14 + 1;
                                                    String str2 = (String) it3.next();
                                                    boolean z6 = c181488gO11.A0a;
                                                    ThreadSummary threadSummary = c181488gO11.A05;
                                                    C24750yX.A0F(str2);
                                                    String strA0V = AbstractC10760Rg.A0V("edit_message_history_wrapper", i14);
                                                    C18O.A1P(str2, 5, strA0V);
                                                    C9NV c9nv = new C9NV();
                                                    c9nv.A00 = fbUserSession10;
                                                    c9nv.A06 = z6;
                                                    c9nv.A02 = message3;
                                                    c9nv.A03 = threadSummary;
                                                    c9nv.A04 = str2;
                                                    c9nv.A01 = interfaceC187048r66;
                                                    c9nv.A05 = strA0V;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c26uA017.A2P(c9nv);
                                                    i14 = i15;
                                                }
                                                c26uA017.A2P(c1gb6);
                                                c26uA017.A2R(c28u6);
                                            }
                                            C26T c26t3 = c26uA017.A00;
                                            j2 = c1ye.A00;
                                            c1gb4 = c26t3;
                                            if (Systrace.A0F(j2)) {
                                                c1gb5 = c26t3;
                                                C0CT.A00(j2, 820237276);
                                                c1gb4 = c1gb5;
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        throw e6;
                                    }
                                }
                            } else if (i != 1) {
                                if (i == 6) {
                                    if (A0T(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.senderror.semitranslucency.ErrorSemiTranslucencyDecoration", "wrapComponent");
                                        try {
                                            try {
                                                C2GO c2goA0e3 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                                c2goA0e3.A0U(0.5f);
                                                A2N = c2goA0e3.A2N();
                                                c1gb2 = A2N;
                                            } catch (Throwable th8) {
                                                th = th8;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e7) {
                                            throw e7;
                                        }
                                    }
                                } else if (i == 7) {
                                    if (A0O(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.interfaceextensions.sendercontext.SenderContextDecoration", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO12 = this.A10;
                                                final InterfaceC187048r6 interfaceC187048r67 = this.A0o;
                                                final C28u c28u7 = this.A15;
                                                C0X0 c0x05 = this.A0k;
                                                InterfaceC165037nE interfaceC165037nE2 = this.A0t;
                                                final FbUserSession fbUserSession11 = this.A0l;
                                                int iA0A = AbstractC165627oS.A0A(c181488gO12, interfaceC187048r67, 2);
                                                C18O.A1N(c28u7, 4, c0x05);
                                                C24750yX.A0G(interfaceC165037nE2, 6);
                                                C24750yX.A0G(fbUserSession11, 7);
                                                C0M4 c0m4 = ((C178908b1) AbstractC272018e.A05(67905)).A02.A00;
                                                boolean zA1X = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36319493291654505L);
                                                Context context7 = c41681s6.A0C;
                                                if (!zA1X) {
                                                    interfaceC165037nE2 = null;
                                                }
                                                C8b2 c8b2 = (C8b2) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_sendercontext_SenderContextDecorationInterfaceSpec", "All", new Object[]{context7, c181488gO12, interfaceC187048r67, c0x05, fbUserSession11, interfaceC165037nE2});
                                                final CharSequence charSequenceA02 = c8b2.A02();
                                                int iA00 = AbstractC165637oT.A00(C18N.A0F(context7));
                                                if (charSequenceA02 != null) {
                                                    String string = charSequenceA02.toString();
                                                    boolean zA1X2 = C18N.A1X((InterfaceC90164Io) c0m4.get(), 36319493291654505L);
                                                    Message message4 = c181488gO12.A03;
                                                    C24750yX.A0B(message4);
                                                    boolean z7 = false;
                                                    if (zA1X2 && (immutableList = message4.A12) != null && !immutableList.isEmpty() && string != null && (AbstractC18130li.A0V(string, c41681s6.A0K(2132025963), false) || AbstractC18130li.A0V(string, c41681s6.A0K(2132025964), false))) {
                                                        z7 = true;
                                                    }
                                                    if (z7) {
                                                        final EnumC34131dQ enumC34131dQA00 = c8b2.A00();
                                                        c8b2.A05();
                                                        final C49332Fj c49332FjA01 = c8b2.A01();
                                                        C29Y c29y4 = C29X.A02;
                                                        boolean z8 = c181488gO12.A0a;
                                                        long j4 = (z8 ? iA00 : 0) | 9221401712017801216L;
                                                        if (z8) {
                                                            iA00 = 0;
                                                        }
                                                        final C29X c29xA0X = AbstractC165627oS.A0X(c41681s6, AbstractC165637oT.A0M(null, AbstractC165607oQ.A0s(C0RG.A09, 0, j4), 0, iA00 | 9221401712017801216L), EnumC51922Rv.GLOBAL, "sender_context");
                                                        c1gb7 = new C1H4(fbUserSession11, enumC34131dQA00, c49332FjA01, c29xA0X, interfaceC187048r67, c28u7, charSequenceA02) { // from class: X.96j
                                                            public final FbUserSession A00;
                                                            public final EnumC34131dQ A01;
                                                            public final C89744Gn A02;
                                                            public final C29X A03;
                                                            public final InterfaceC187048r6 A04;
                                                            public final C28u A05;
                                                            public final CharSequence A06;

                                                            {
                                                                this.A00 = fbUserSession11;
                                                                this.A06 = charSequenceA02;
                                                                this.A04 = interfaceC187048r67;
                                                                this.A05 = c28u7;
                                                                this.A01 = enumC34131dQA00;
                                                                this.A02 = c49332FjA01;
                                                                this.A03 = c29xA0X;
                                                            }

                                                            public static final boolean A05(InterfaceC881248q interfaceC881248q, String str3) {
                                                                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                                                                return C24750yX.areEqual(str3, c41681s6AgU.A0K(2132025964)) || C24750yX.areEqual(str3, c41681s6AgU.A0K(2132025963));
                                                            }

                                                            @Override // p000X.C1H4
                                                            public C1GB render(C479229a c479229a) {
                                                                C24750yX.A0G(c479229a, 0);
                                                                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                                                CharSequence charSequence = this.A06;
                                                                InterfaceC187048r6 interfaceC187048r68 = this.A04;
                                                                C89744Gn c89744Gn = this.A02;
                                                                C41681s6 c41681s62 = c479229a.A06;
                                                                C2GF c2gfA0C = null;
                                                                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                                                                List listA0m = AbstractC12100Xa.A0m(AbstractC18130li.A0N(charSequence, new String[]{"\u2022"}, 0));
                                                                ArrayList arrayListA0t = AnonymousClass001.A0t();
                                                                int size2 = listA0m.size();
                                                                for (int i16 = 0; i16 < size2; i16++) {
                                                                    if (i16 > 0) {
                                                                        C2HE c2heA0p = AbstractC165607oQ.A0p(c2h4A0V, 0);
                                                                        c2heA0p.A2t(false);
                                                                        C2H9 c2h9 = c2heA0p.A01;
                                                                        c2h9.A0X = false;
                                                                        c2heA0p.A2g(1);
                                                                        c2heA0p.A2q(" \u2022 ");
                                                                        c2heA0p.A2W();
                                                                        InterfaceC187048r6.A00(interfaceC187048r68, c2heA0p);
                                                                        AbstractC165617oR.A1R(c2heA0p, interfaceC187048r68.BOW());
                                                                        c2h9.A0E = AbstractC109225Ar.A00(AbstractC480329m.A00(c2h4A0V));
                                                                        arrayListA0t.add(c2heA0p.A2N());
                                                                    }
                                                                    String str3 = (String) listA0m.get(i16);
                                                                    C2HE c2heA05 = C2H9.A05(c2h4A0V.A00, 0);
                                                                    c2heA05.A2t(false);
                                                                    c2heA05.A2i(TextUtils.TruncateAt.END);
                                                                    C2H9 c2h92 = c2heA05.A01;
                                                                    c2h92.A0X = false;
                                                                    c2heA05.A2g(1);
                                                                    c2heA05.A2q(AbstractC18130li.A0A(str3).toString());
                                                                    c2heA05.A2o(A05(c2h4A0V, AbstractC18130li.A0A(str3).toString()) ? C29T.A05 : C29T.A04);
                                                                    c2heA05.A2p(interfaceC187048r68.B0P());
                                                                    int iBOV = A05(c2h4A0V, AbstractC18130li.A0A(str3).toString()) ? interfaceC187048r68.BOV() : interfaceC187048r68.BOW();
                                                                    c2heA05.A2n(new C2O6(iBOV, iBOV));
                                                                    C89744Gn c89744Gn2 = null;
                                                                    if (A05(c2h4A0V, AbstractC18130li.A0A(str3).toString())) {
                                                                        c89744Gn2 = c89744Gn;
                                                                    }
                                                                    c2heA05.A1a(c89744Gn2);
                                                                    c2h92.A0E = AbstractC109225Ar.A00(AbstractC480329m.A00(c2h4A0V));
                                                                    arrayListA0t.add(c2heA05.A2N());
                                                                }
                                                                Iterator it4 = arrayListA0t.iterator();
                                                                while (it4.hasNext()) {
                                                                    c2h4A0V.A00((C1GB) it4.next());
                                                                }
                                                                AnonymousClass271 anonymousClass271A0T = C2H5.A0T(c41681s62, c2h4A0V);
                                                                C28u c28u8 = C28u.FLEX_START;
                                                                C29Y c29y5 = C29X.A02;
                                                                C29X c29xA002 = C61692qy.A01(AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, AbstractC165627oS.A0G()), 0, AbstractC480029j.A02(c479229a)), C0RG.A00, this.A05, 1).A00(this.A03);
                                                                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
                                                                EnumC34131dQ enumC34131dQ = this.A01;
                                                                if (enumC34131dQ != null) {
                                                                    C2GG c2ggA05 = C2GF.A05(c2h4A0V2.A00);
                                                                    AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zkA0O);
                                                                    c2ggA05.A0p(16.0f);
                                                                    c2ggA05.A2P(interfaceC187048r68.BOW());
                                                                    c2ggA05.A1s(AnonymousClass277.RIGHT, 2.0f);
                                                                    c2gfA0C = AbstractC165617oR.A0C(c2ggA05);
                                                                }
                                                                c2h4A0V2.A00(c2gfA0C);
                                                                c2h4A0V2.A00(anonymousClass271A0T);
                                                                return C2H5.A0j(c41681s62, c2h4A0V2, c29xA002, c28u8);
                                                            }
                                                        };
                                                    } else {
                                                        C177678Wh c177678Wh = new C177678Wh(c41681s6, new C177638Wc());
                                                        C177638Wc c177638Wc = c177678Wh.A01;
                                                        c177638Wc.A00 = fbUserSession11;
                                                        BitSet bitSet = c177678Wh.A02;
                                                        bitSet.set(1);
                                                        c177638Wc.A04 = c28u7;
                                                        bitSet.set(0);
                                                        c177638Wc.A05 = charSequenceA02;
                                                        bitSet.set(2);
                                                        c177638Wc.A03 = interfaceC187048r67;
                                                        bitSet.set(iA0A);
                                                        c177638Wc.A01 = c8b2.A00();
                                                        c177638Wc.A06 = c8b2.A05();
                                                        c8b2.A03();
                                                        c8b2.A03();
                                                        c8b2.A03();
                                                        C178918b3 c178918b3 = c8b2.A00;
                                                        atomicIntegerA15.getAndIncrement();
                                                        C1YE c1ye3 = c178918b3.A0W;
                                                        c1ye3.A05("messaging.threadview.message.decorations.sendercontext.SenderContextDecorationInterfaceSpec", "getImageClickHandler");
                                                        c1ye3.A00();
                                                        c177638Wc.A02 = c8b2.A01();
                                                        AnonymousClass277 anonymousClass2773 = AnonymousClass277.START;
                                                        boolean z9 = c181488gO12.A0a;
                                                        c177678Wh.A1y(anonymousClass2773, z9 ? iA00 : 0);
                                                        AnonymousClass277 anonymousClass2774 = AnonymousClass277.END;
                                                        if (z9) {
                                                            iA00 = 0;
                                                        }
                                                        c177678Wh.A1y(anonymousClass2774, iA00);
                                                        c177678Wh.A2C("sender_context");
                                                        c177678Wh.A0S();
                                                        AbstractC165627oS.A1F(c177678Wh, bitSet, c177678Wh.A03, 4);
                                                        c1gb7 = c177638Wc;
                                                    }
                                                }
                                                c8b2.A04();
                                                C26u c26uA0W = AbstractC165607oQ.A0W(c1gb7, c41681s6);
                                                C2GO c2goA0e4 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                                c2goA0e4.A2C("sender_context_content");
                                                c2goA0e4.A0S();
                                                c2goA0e4.A2F(false);
                                                c26uA0W.A2P(c2goA0e4.A2N());
                                                c26uA0W.A2R(c28u7);
                                                C26T c26t4 = c26uA0W.A00;
                                                j2 = c1ye.A00;
                                                c1gb4 = c26t4;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c26t4;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Exception e8) {
                                                throw e8;
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 55) {
                                    if (A0L(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.hscroll.decoration.HScrollXmaAttachmentDecoration", "wrapComponent");
                                        try {
                                            try {
                                                Context context8 = this.A0j;
                                                C181488gO c181488gO13 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r68 = this.A0o;
                                                InterfaceC22326Ajn interfaceC22326Ajn2 = this.A0u;
                                                FbUserSession fbUserSession12 = this.A0l;
                                                AbstractC165627oS.A1R(context8, c181488gO13, 3);
                                                C18O.A1N(interfaceC187048r68, 4, interfaceC22326Ajn2);
                                                C24750yX.A0G(fbUserSession12, 6);
                                                C183018jO c183018jO = new C183018jO(fbUserSession12, c181488gO13.A03, null, (C183008jN) C272118f.A01(68334), (C6TL) C28231Dh.A01(context8, 114696));
                                                C26u c26uA018 = C26D.A01(c41681s6, null, 0);
                                                AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A012.A2P(c1gb6);
                                                anonymousClass273A012.A21(AnonymousClass277.LEFT, C01882._name_removed__res_0x7f190043);
                                                AbstractC165607oQ.A1K(c26uA018, anonymousClass273A012);
                                                C178498aH c178498aHA05 = C178488aG.A05(c41681s6);
                                                c178498aHA05.A2P(fbUserSession12);
                                                C196919Pk c196919Pk = new C196919Pk();
                                                C9J7 c9j7 = new C9J7(c196919Pk, c41681s6, 0, 0);
                                                c9j7.A03 = new String[]{"fbUserSession", "item", "theme", "xmaCallback"};
                                                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                                                c9j7.A02 = bitSetA1D;
                                                c9j7.A01 = c196919Pk;
                                                c9j7.A00 = c41681s6;
                                                bitSetA1D.clear();
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c196919Pk.A00 = fbUserSession12;
                                                bitSetA1D.set(0);
                                                c196919Pk.A02 = c181488gO13;
                                                bitSetA1D.set(1);
                                                c196919Pk.A01 = interfaceC187048r68;
                                                bitSetA1D.set(2);
                                                c196919Pk.A03 = c183018jO;
                                                bitSetA1D.set(3);
                                                c9j7.A1z(AnonymousClass277.TOP, C01882._name_removed__res_0x7f190008);
                                                AbstractC88894Cm.A05(c9j7.A02, c9j7.A03, 4);
                                                c9j7.A0D();
                                                c178498aHA05.A2Q(c9j7.A01);
                                                c178498aHA05.A2S(c181488gO13);
                                                c178498aHA05.A2R(interfaceC22326Ajn2);
                                                c178498aHA05.A01.A07 = true;
                                                C26T c26tA0X2 = AbstractC165607oQ.A0X(c26uA018, c178498aHA05.A2N());
                                                j2 = c1ye.A00;
                                                c1gb4 = c26tA0X2;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c26tA0X2;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Exception e9) {
                                                throw e9;
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 67) {
                                    if (A03(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.bloksxma.threadview.decoration.BloksXmaAttachmentDecoration", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO14 = this.A10;
                                                FbUserSession fbUserSession13 = this.A0l;
                                                InterfaceC22326Ajn interfaceC22326Ajn3 = this.A0u;
                                                Capabilities capabilities2 = this.A14;
                                                AbstractC165627oS.A1R(c181488gO14, fbUserSession13, 3);
                                                C18O.A1N(interfaceC22326Ajn3, 4, capabilities2);
                                                boolean z10 = c181488gO14.A0a;
                                                if (z10) {
                                                    resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                                                    dimension = resourcesA09.getDimension(C01882._name_removed__res_0x7f19000e) - resourcesA09.getDimension(C01882._name_removed__res_0x7f190043);
                                                } else if (c181488gO14.A0e || !C8ZE.A00(c181488gO14.A0F)) {
                                                    resourcesA09 = AbstractC165607oQ.A09(c41681s6);
                                                    dimension = resourcesA09.getDimension(C01882._name_removed__res_0x7f190043);
                                                } else {
                                                    f = 0.0f;
                                                    threadKey = c181488gO14.A03.A0V;
                                                    SparseArray sparseArray = new SparseArray();
                                                    if (threadKey != null) {
                                                        sparseArray.put(R.id._name_removed__res_0x7f0b026f, threadKey);
                                                    }
                                                    sparseArray.put(R.id._name_removed__res_0x7f0b026e, capabilities2);
                                                    AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A013.A2P(new HXW(sparseArray, fbUserSession13, null, c181488gO14.A0I, null));
                                                    anonymousClass273A013.A0s(2.0f);
                                                    AnonymousClass277 anonymousClass2775 = AnonymousClass277.START;
                                                    anonymousClass273A013.A1s(anonymousClass2775, f - 60.0f);
                                                    anonymousClass273A013.A0t(f - 20.0f);
                                                    AnonymousClass271 anonymousClass2713 = anonymousClass273A013.A00;
                                                    C26u c26uA019 = C26D.A01(c41681s6, null, 0);
                                                    AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A014.A2P(c1gb6);
                                                    anonymousClass273A014.A1t(anonymousClass2775, f);
                                                    AbstractC165607oQ.A1K(c26uA019, anonymousClass273A014);
                                                    C178498aH c178498aHA06 = C178498aH.A06(fbUserSession13, anonymousClass2713, c41681s6, c181488gO14);
                                                    c178498aHA06.A2R(interfaceC22326Ajn3);
                                                    c178498aHA06.A01.A07 = true;
                                                    C26T c26tA0X3 = AbstractC165607oQ.A0X(c26uA019, c178498aHA06.A2N());
                                                    j2 = c1ye.A00;
                                                    c1gb4 = c26tA0X3;
                                                    if (Systrace.A0F(j2)) {
                                                        c1gb5 = c26tA0X3;
                                                        C0CT.A00(j2, 820237276);
                                                        c1gb4 = c1gb5;
                                                    }
                                                }
                                                f = dimension / resourcesA09.getDisplayMetrics().density;
                                                float f3 = z10 ? 0.0f : 8.0f;
                                                threadKey = c181488gO14.A03.A0V;
                                                SparseArray sparseArray2 = new SparseArray();
                                                if (threadKey != null) {
                                                }
                                                sparseArray2.put(R.id._name_removed__res_0x7f0b026e, capabilities2);
                                                AnonymousClass273 anonymousClass273A0132 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A0132.A2P(new HXW(sparseArray2, fbUserSession13, null, c181488gO14.A0I, null));
                                                anonymousClass273A0132.A0s(2.0f);
                                                AnonymousClass277 anonymousClass27752 = AnonymousClass277.START;
                                                anonymousClass273A0132.A1s(anonymousClass27752, f - 60.0f);
                                                anonymousClass273A0132.A0t(f3 - 20.0f);
                                                AnonymousClass271 anonymousClass27132 = anonymousClass273A0132.A00;
                                                C26u c26uA0192 = C26D.A01(c41681s6, null, 0);
                                                AnonymousClass273 anonymousClass273A0142 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A0142.A2P(c1gb6);
                                                anonymousClass273A0142.A1t(anonymousClass27752, f);
                                                AbstractC165607oQ.A1K(c26uA0192, anonymousClass273A0142);
                                                C178498aH c178498aHA062 = C178498aH.A06(fbUserSession13, anonymousClass27132, c41681s6, c181488gO14);
                                                c178498aHA062.A2R(interfaceC22326Ajn3);
                                                c178498aHA062.A01.A07 = true;
                                                C26T c26tA0X32 = AbstractC165607oQ.A0X(c26uA0192, c178498aHA062.A2N());
                                                j2 = c1ye.A00;
                                                c1gb4 = c26tA0X32;
                                                if (Systrace.A0F(j2)) {
                                                }
                                            } catch (Throwable th11) {
                                                th = th11;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e10) {
                                            throw e10;
                                        }
                                    }
                                } else if (i == 47) {
                                    if (A02(this)) {
                                        try {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.aibot.core.search.decoration.AISearchXmaDecoration", "wrapComponent");
                                            try {
                                                AISearchXmaDecoration aISearchXmaDecoration = this.A03;
                                                A2N = c1gb6;
                                                Message message5 = aISearchXmaDecoration.A02.A03;
                                                if (message5 == null || (interfaceC22304AjR8 = message5.A09) == null || (c118265hNBG010 = interfaceC22304AjR8.BG0()) == null) {
                                                    c118275hOA0y = null;
                                                } else {
                                                    c118275hOA0y = c118265hNBG010.A0y();
                                                    if (c118275hOA0y != null && (c118285hPA0y3 = c118275hOA0y.A0y()) != null) {
                                                        strA16 = AbstractC165607oQ.A16(c118285hPA0y3);
                                                    }
                                                    if (C24750yX.areEqual(strA16, C6FS.A0F.actionName) || !(strA0t == null || strA0t.length() == 0)) {
                                                        message = aISearchXmaDecoration.A02.A03;
                                                        if (message != null || (interfaceC22304AjR6 = message.A09) == null || (c118265hNBG08 = interfaceC22304AjR6.BG0()) == null || (c118275hOA0y11 = c118265hNBG08.A0y()) == null) {
                                                            z = false;
                                                            FbUserSession fbUserSession14 = aISearchXmaDecoration.A00;
                                                            if (z) {
                                                                C273418w c273418wA00 = C273518x.A00(66024);
                                                                C181488gO c181488gO15 = aISearchXmaDecoration.A02;
                                                                Message message6 = c181488gO15.A03;
                                                                if (message6 == null || (interfaceC22304AjR5 = message6.A09) == null || (c118265hNBG07 = interfaceC22304AjR5.BG0()) == null || (c118275hOA0y10 = c118265hNBG07.A0y()) == null) {
                                                                    c118285hPA0y = null;
                                                                    if (message6 != null) {
                                                                    }
                                                                    if (c118285hPA0y == null) {
                                                                        strA0q = c118285hPA0y.A0q();
                                                                        strA17 = AbstractC165607oQ.A17(c118285hPA0y);
                                                                    } else {
                                                                        strA0q = null;
                                                                        strA17 = null;
                                                                    }
                                                                    if (message6 != null || (interfaceC22304AjR4 = message6.A09) == null || (c118265hNBG05 = interfaceC22304AjR4.BG0()) == null || (c118275hOA0y8 = c118265hNBG05.A0y()) == null || (c118285hPA11 = c118275hOA0y8.A11()) == null) {
                                                                        strA172 = null;
                                                                        if (message6 != null) {
                                                                        }
                                                                        interfaceC187048r6 = aISearchXmaDecoration.A01;
                                                                        ColorDrawable colorDrawable = new ColorDrawable(interfaceC187048r6.B0P().Az7());
                                                                        if (strA0q != null && strA0t3 != null) {
                                                                            c26uA01 = C26D.A01(c41681s6, null, 0);
                                                                            boolean z11 = C9OS.A0H;
                                                                            MigColorScheme migColorSchemeA0m = AbstractC93734aB.A0m(interfaceC187048r6);
                                                                            if (strA17 == null) {
                                                                                strA17 = "";
                                                                            }
                                                                            try {
                                                                                uriA04 = C0C4.A04(strA17);
                                                                            } catch (SecurityException | UnsupportedOperationException unused) {
                                                                                uriA04 = null;
                                                                            }
                                                                            if (strA172 == null) {
                                                                                strA172 = "";
                                                                            }
                                                                            try {
                                                                                uriA042 = C0C4.A04(strA172);
                                                                            } catch (SecurityException | UnsupportedOperationException unused2) {
                                                                                uriA042 = null;
                                                                            }
                                                                            if (message6 != null || (interfaceC22304AjR2 = message6.A09) == null || (c118265hNBG0 = interfaceC22304AjR2.BG0()) == null || (c118275hOA0y4 = c118265hNBG0.A0y()) == null) {
                                                                                strA0t4 = null;
                                                                                if (message6 == null) {
                                                                                    strA0t5 = null;
                                                                                    if (message6 == null) {
                                                                                        InterfaceC22304AjR interfaceC22304AjR9 = message6.A09;
                                                                                        EnumC142696ls enumC142696ls = (interfaceC22304AjR9 != null || (c118265hNBG03 = interfaceC22304AjR9.BG0()) == null || (c118275hOA0y6 = c118265hNBG03.A0y()) == null) ? null : (EnumC142696ls) c118275hOA0y6.A0h(EnumC142696ls.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1224923567);
                                                                                        boolean z12 = c181488gO15.A0a;
                                                                                        BotResponseMetadata botResponseMetadata = message6.A0o;
                                                                                        String str3 = botResponseMetadata != null ? botResponseMetadata.A0E : null;
                                                                                        ThreadKey threadKey2 = message6.A0V;
                                                                                        String strA0n = threadKey2 != null ? AbstractC93744aC.A0n(threadKey2) : null;
                                                                                        C22368AkU c22368AkU = new C22368AkU(18, c41681s6, c273418wA00, aISearchXmaDecoration, fbUserSession14);
                                                                                        C22368AkU c22368AkU2 = new C22368AkU(19, c41681s6, c273418wA00, aISearchXmaDecoration, fbUserSession14);
                                                                                        C24750yX.A0G(fbUserSession14, 1);
                                                                                        C9OS c9os2 = new C9OS();
                                                                                        c9os2.A04 = fbUserSession14;
                                                                                        c9os2.A06 = migColorSchemeA0m;
                                                                                        c9os2.A00 = colorDrawable;
                                                                                        c9os2.A0C = strA0q;
                                                                                        c9os2.A02 = uriA04;
                                                                                        c9os2.A01 = uriA042;
                                                                                        c9os2.A0B = strA0t4;
                                                                                        c9os2.A0A = strA0t2;
                                                                                        c9os2.A09 = strA0t5;
                                                                                        c9os2.A03 = enumC142696ls;
                                                                                        c9os2.A0G = z12;
                                                                                        c9os2.A08 = str3;
                                                                                        c9os2.A07 = strA0n;
                                                                                        c9os2.A0F = false;
                                                                                        c9os2.A05 = c1gb6;
                                                                                        c9os2.A0D = c22368AkU;
                                                                                        c9os2.A0E = c22368AkU2;
                                                                                        c9os = c9os2;
                                                                                        c26tA0X = AbstractC165617oR.A0G(c26uA01, c9os);
                                                                                        if (c26tA0X != null) {
                                                                                            A2N = c26tA0X;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                strA0t4 = c118275hOA0y4.A0t(-628465240);
                                                                            }
                                                                            interfaceC22304AjR3 = message6.A09;
                                                                            if (interfaceC22304AjR3 == null && (c118265hNBG02 = interfaceC22304AjR3.BG0()) != null && (c118275hOA0y5 = c118265hNBG02.A0y()) != null) {
                                                                                strA0t5 = c118275hOA0y5.A0t(1149221114);
                                                                            }
                                                                            InterfaceC22304AjR interfaceC22304AjR92 = message6.A09;
                                                                            if (interfaceC22304AjR92 != null) {
                                                                                boolean z122 = c181488gO15.A0a;
                                                                                BotResponseMetadata botResponseMetadata2 = message6.A0o;
                                                                                if (botResponseMetadata2 != null) {
                                                                                }
                                                                                ThreadKey threadKey22 = message6.A0V;
                                                                                if (threadKey22 != null) {
                                                                                }
                                                                                C22368AkU c22368AkU3 = new C22368AkU(18, c41681s6, c273418wA00, aISearchXmaDecoration, fbUserSession14);
                                                                                C22368AkU c22368AkU22 = new C22368AkU(19, c41681s6, c273418wA00, aISearchXmaDecoration, fbUserSession14);
                                                                                C24750yX.A0G(fbUserSession14, 1);
                                                                                C9OS c9os22 = new C9OS();
                                                                                c9os22.A04 = fbUserSession14;
                                                                                c9os22.A06 = migColorSchemeA0m;
                                                                                c9os22.A00 = colorDrawable;
                                                                                c9os22.A0C = strA0q;
                                                                                c9os22.A02 = uriA04;
                                                                                c9os22.A01 = uriA042;
                                                                                c9os22.A0B = strA0t4;
                                                                                c9os22.A0A = strA0t2;
                                                                                c9os22.A09 = strA0t5;
                                                                                c9os22.A03 = enumC142696ls;
                                                                                c9os22.A0G = z122;
                                                                                c9os22.A08 = str3;
                                                                                c9os22.A07 = strA0n;
                                                                                c9os22.A0F = false;
                                                                                c9os22.A05 = c1gb6;
                                                                                c9os22.A0D = c22368AkU3;
                                                                                c9os22.A0E = c22368AkU22;
                                                                                c9os = c9os22;
                                                                                c26tA0X = AbstractC165617oR.A0G(c26uA01, c9os);
                                                                                if (c26tA0X != null) {
                                                                                }
                                                                            }
                                                                        }
                                                                    } else {
                                                                        strA172 = AbstractC165607oQ.A17(c118285hPA11);
                                                                    }
                                                                    InterfaceC22304AjR interfaceC22304AjR10 = message6.A09;
                                                                    strA0t3 = (interfaceC22304AjR10 == null || (c118265hNBG04 = interfaceC22304AjR10.BG0()) == null || (c118275hOA0y7 = c118265hNBG04.A0y()) == null) ? null : c118275hOA0y7.A0t(-628465240);
                                                                    interfaceC187048r6 = aISearchXmaDecoration.A01;
                                                                    ColorDrawable colorDrawable2 = new ColorDrawable(interfaceC187048r6.B0P().Az7());
                                                                    if (strA0q != null) {
                                                                        c26uA01 = C26D.A01(c41681s6, null, 0);
                                                                        boolean z112 = C9OS.A0H;
                                                                        MigColorScheme migColorSchemeA0m2 = AbstractC93734aB.A0m(interfaceC187048r6);
                                                                        if (strA17 == null) {
                                                                        }
                                                                        uriA04 = C0C4.A04(strA17);
                                                                        if (strA172 == null) {
                                                                        }
                                                                        uriA042 = C0C4.A04(strA172);
                                                                        if (message6 != null) {
                                                                            strA0t4 = null;
                                                                            if (message6 == null) {
                                                                                interfaceC22304AjR3 = message6.A09;
                                                                                if (interfaceC22304AjR3 == null) {
                                                                                    strA0t5 = null;
                                                                                    if (message6 == null) {
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    c118285hPA0y = c118275hOA0y10.A0y();
                                                                }
                                                                InterfaceC22304AjR interfaceC22304AjR11 = message6.A09;
                                                                strA0t2 = (interfaceC22304AjR11 == null || (c118265hNBG06 = interfaceC22304AjR11.BG0()) == null || (c118275hOA0y9 = c118265hNBG06.A0y()) == null) ? null : c118275hOA0y9.A0t(271657354);
                                                                if (c118285hPA0y == null) {
                                                                }
                                                                if (message6 != null) {
                                                                    strA172 = null;
                                                                    if (message6 != null) {
                                                                    }
                                                                    interfaceC187048r6 = aISearchXmaDecoration.A01;
                                                                    ColorDrawable colorDrawable22 = new ColorDrawable(interfaceC187048r6.B0P().Az7());
                                                                    if (strA0q != null) {
                                                                    }
                                                                }
                                                            } else {
                                                                C273418w c273418wA002 = C273518x.A00(66024);
                                                                C181488gO c181488gO16 = aISearchXmaDecoration.A02;
                                                                Message message7 = c181488gO16.A03;
                                                                if (message7 != null && (interfaceC22304AjR = message7.A09) != null) {
                                                                    C118265hN c118265hNBG011 = interfaceC22304AjR.BG0();
                                                                    C118285hP c118285hPA0y4 = (c118265hNBG011 == null || (c118275hOA0y3 = c118265hNBG011.A0y()) == null) ? null : c118275hOA0y3.A0y();
                                                                    C118265hN c118265hNBG012 = interfaceC22304AjR.BG0();
                                                                    C118285hP c118285hPA0z = (c118265hNBG012 == null || (c118275hOA0y2 = c118265hNBG012.A0y()) == null) ? null : c118275hOA0y2.A0z();
                                                                    String strA0q2 = c118285hPA0y4 != null ? c118285hPA0y4.A0q() : null;
                                                                    String strA0q3 = c118285hPA0z != null ? c118285hPA0z.A0q() : null;
                                                                    String strA173 = c118285hPA0y4 != null ? AbstractC165607oQ.A17(c118285hPA0y4) : null;
                                                                    String strA0t6 = c118285hPA0z != null ? c118285hPA0z.A0t(-1190436537) : null;
                                                                    if (strA0q2 != null && strA0q3 != null) {
                                                                        C26u c26uA0110 = C26D.A01(c41681s6, null, 0);
                                                                        if (strA173 == null) {
                                                                            strA173 = "";
                                                                        }
                                                                        try {
                                                                            uriA043 = C0C4.A04(strA173);
                                                                        } catch (SecurityException | UnsupportedOperationException unused3) {
                                                                        }
                                                                        if (strA0t6 == null) {
                                                                            strA0t6 = "";
                                                                        }
                                                                        Uri uriA045 = null;
                                                                        try {
                                                                            uriA045 = C0C4.A04(strA0t6);
                                                                        } catch (SecurityException | UnsupportedOperationException unused4) {
                                                                        }
                                                                        c26tA0X = AbstractC165607oQ.A0X(c26uA0110, new C25193Bry(uriA043, uriA045, fbUserSession14, c1gb6, strA0q2, strA0q3, new C22368AkU(16, c41681s6, c273418wA002, aISearchXmaDecoration, fbUserSession14), new C22368AkU(17, c41681s6, c273418wA002, aISearchXmaDecoration, fbUserSession14), c181488gO16.A0a, true, false));
                                                                        if (c26tA0X != null) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c1gb2 = A2N;
                                                        } else {
                                                            String strA0t7 = c118275hOA0y11.A0t(-628465240);
                                                            z = true;
                                                            if (strA0t7 == null) {
                                                            }
                                                            FbUserSession fbUserSession142 = aISearchXmaDecoration.A00;
                                                            if (z) {
                                                            }
                                                            c1gb2 = A2N;
                                                        }
                                                    } else {
                                                        C273418w c273418wA003 = C273518x.A00(66024);
                                                        Message message8 = aISearchXmaDecoration.A02.A03;
                                                        if (message8 != null && (interfaceC22304AjR7 = message8.A09) != null && (c118265hNBG09 = interfaceC22304AjR7.BG0()) != null && (c118275hOA0y12 = c118265hNBG09.A0y()) != null && (c118285hPA0y2 = c118275hOA0y12.A0y()) != null) {
                                                            String strA0q4 = c118285hPA0y2.A0q();
                                                            String strA0t8 = c118285hPA0y2.A0t(-1190436537);
                                                            if (strA0t8 == null) {
                                                                strA0t8 = AbstractC165607oQ.A17(c118285hPA0y2);
                                                            }
                                                            if (strA0q4 != null) {
                                                                c26uA01 = C26D.A01(c41681s6, null, 0);
                                                                FbUserSession fbUserSession15 = aISearchXmaDecoration.A00;
                                                                if (strA0t8 == null) {
                                                                    strA0t8 = "";
                                                                }
                                                                try {
                                                                    uriA044 = C0C4.A04(strA0t8);
                                                                } catch (SecurityException | UnsupportedOperationException unused5) {
                                                                }
                                                                L8D l8d = new L8D(47, c41681s6, c273418wA003, aISearchXmaDecoration);
                                                                C24750yX.A0G(fbUserSession15, 1);
                                                                ?? c9lc = new C9LC();
                                                                c9lc.A01 = fbUserSession15;
                                                                c9lc.A03 = strA0q4;
                                                                c9lc.A00 = uriA044;
                                                                c9lc.A02 = c1gb6;
                                                                c9lc.A04 = l8d;
                                                                c9os = c9lc;
                                                                c26tA0X = AbstractC165617oR.A0G(c26uA01, c9os);
                                                                if (c26tA0X != null) {
                                                                }
                                                            }
                                                        }
                                                        c1gb2 = A2N;
                                                    }
                                                }
                                                strA16 = null;
                                                strA0t = c118275hOA0y != null ? c118275hOA0y.A0t(-628465240) : null;
                                                if (C24750yX.areEqual(strA16, C6FS.A0F.actionName)) {
                                                    message = aISearchXmaDecoration.A02.A03;
                                                    if (message != null) {
                                                        z = false;
                                                        FbUserSession fbUserSession1422 = aISearchXmaDecoration.A00;
                                                        if (z) {
                                                        }
                                                        c1gb2 = A2N;
                                                    }
                                                }
                                            } catch (Exception e11) {
                                                throw e11;
                                            }
                                        } catch (Throwable th12) {
                                            th = th12;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 8) {
                                    if (A0K(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.defaults.tileanddeliverystatus.decoration.TileAndDeliveryStatusDecoration", "wrapComponent");
                                        try {
                                            try {
                                                FbUserSession fbUserSession16 = this.A0l;
                                                C181488gO c181488gO17 = this.A10;
                                                EnumC182458iJ enumC182458iJ2 = this.A11;
                                                InterfaceC187048r6 interfaceC187048r69 = this.A0o;
                                                EnumC49622Gn enumC49622Gn2 = this.A16;
                                                InterfaceC21992Adp interfaceC21992Adp = this.A0x;
                                                C0X0 c0x06 = this.A0k;
                                                C24750yX.A0G(fbUserSession16, 3);
                                                C18O.A1N(c181488gO17, 4, enumC182458iJ2);
                                                C18O.A1P(interfaceC187048r69, 6, enumC49622Gn2);
                                                C18O.A1Q(interfaceC21992Adp, 8, c0x06);
                                                C272118f.A01(67706);
                                                C1C7.A02(null, fbUserSession16, 68317);
                                                AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
                                                anonymousClass273A015.A29("content_row");
                                                anonymousClass273A015.A2A("message_content_row");
                                                anonymousClass273A015.A2R(C28u.FLEX_END);
                                                Context context9 = c41681s6.A0C;
                                                boolean z13 = c181488gO17.A0a;
                                                if (!z13) {
                                                    boolean z14 = C8ZE.A00(c181488gO17.A0F) ? false : true;
                                                    if (c181488gO17.A0e || z14) {
                                                        C177698Wl c177698Wl = new C177698Wl(c41681s6, new C177688Wk());
                                                        C177688Wk c177688Wk = c177698Wl.A01;
                                                        c177688Wk.A01 = fbUserSession16;
                                                        BitSet bitSet2 = c177698Wl.A02;
                                                        bitSet2.set(0);
                                                        c177688Wk.A03 = c181488gO17.A03;
                                                        bitSet2.set(1);
                                                        c177688Wk.A02 = interfaceC187048r69;
                                                        bitSet2.set(2);
                                                        c177688Wk.A00 = c0x06;
                                                        c177688Wk.A07 = c181488gO17.A0L;
                                                        c177688Wk.A04 = c181488gO17.A04;
                                                        if (C8ZE.A00(c181488gO17.A0F)) {
                                                            interfaceC21992Adp = null;
                                                        }
                                                        c177688Wk.A06 = interfaceC21992Adp;
                                                        c177688Wk.A05 = c181488gO17.A05;
                                                        AnonymousClass277 anonymousClass2776 = AnonymousClass277.BOTTOM;
                                                        c177698Wl.A1y(anonymousClass2776, i2);
                                                        c177698Wl.A0Z(0.0f);
                                                        c177698Wl.A17(2132031064);
                                                        c177698Wl.A2C("sender_tile");
                                                        c177698Wl.A0S();
                                                        c177688Wk.A01 = fbUserSession16;
                                                        bitSet2.set(0);
                                                        if (!z14) {
                                                            c177698Wl.A0U(0.0f);
                                                        }
                                                        if (enumC182458iJ2 == EnumC182458iJ.A0Z || enumC182458iJ2 == EnumC182458iJ.A0Y) {
                                                            c177698Wl.A0R();
                                                            c177698Wl.A1v(anonymousClass2776, 0.0f);
                                                            c177698Wl.A1v(AnonymousClass277.START, 0.0f);
                                                        }
                                                        c1gbA2N = c177698Wl.A2N();
                                                    } else {
                                                        C178898b0 c178898b0A052 = C178888az.A05(c41681s6);
                                                        Resources resources2 = context9.getResources();
                                                        if (z13) {
                                                            C24750yX.A0C(resources2);
                                                            i3 = C01882._name_removed__res_0x7f190002;
                                                        } else {
                                                            C24750yX.A0C(resources2);
                                                            i3 = C01882._name_removed__res_0x7f190043;
                                                        }
                                                        c178898b0A052.A01.A00 = resources2.getDimensionPixelSize(i3);
                                                        c178898b0A052.A0Z(0.0f);
                                                        c178898b0A052.A0D();
                                                        c1gbA2N = c178898b0A052.A01;
                                                        C24750yX.A0C(c1gbA2N);
                                                    }
                                                    anonymousClass273A015.A2P(c1gbA2N);
                                                    AnonymousClass273 anonymousClass273A016 = AbstractC474926y.A01(c41681s6, null);
                                                    anonymousClass273A016.A0Y(1.0f);
                                                    anonymousClass273A016.A0Z(1.0f);
                                                    anonymousClass273A016.A2S(enumC49622Gn2);
                                                    anonymousClass273A016.A2P(c1gb6);
                                                    anonymousClass273A015.A2P(anonymousClass273A016.A00);
                                                    anonymousClass273A015.A0t(12.0f);
                                                    AnonymousClass271 anonymousClass2714 = anonymousClass273A015.A00;
                                                    j2 = c1ye.A00;
                                                    c1gb4 = anonymousClass2714;
                                                    if (Systrace.A0F(j2)) {
                                                        c1gb5 = anonymousClass2714;
                                                        C0CT.A00(j2, 820237276);
                                                        c1gb4 = c1gb5;
                                                    }
                                                }
                                            } catch (Throwable th13) {
                                                th = th13;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e12) {
                                            throw e12;
                                        }
                                    }
                                } else if (i == 61) {
                                    if (A0U(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.translation.messagewrapper.TranslationMustacheTextImplementation", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO18 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r610 = this.A0o;
                                                FbUserSession fbUserSession17 = this.A0l;
                                                C0X0 c0x07 = this.A0k;
                                                InterfaceC141096ir interfaceC141096ir = this.A0r;
                                                AbstractC165627oS.A1R(c181488gO18, interfaceC187048r610, 3);
                                                C18O.A1N(fbUserSession17, 4, c0x07);
                                                C26T c26tA0X4 = AbstractC165607oQ.A0X(AbstractC165607oQ.A0W(c1gb6, c41681s6), ((C178648aZ) AbstractC272018e.A05(68276)).ALE(c0x07, fbUserSession17, c41681s6, interfaceC187048r610, interfaceC141096ir, c181488gO18));
                                                j2 = c1ye.A00;
                                                c1gb4 = c26tA0X4;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c26tA0X4;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Exception e13) {
                                                throw e13;
                                            }
                                        } catch (Throwable th14) {
                                            th = th14;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 13) {
                                    if (A0R(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.messagedetails.decoration.ExpandDetailsDecoration", "wrapComponent");
                                        try {
                                            try {
                                                ExpandDetailsDecoration expandDetailsDecoration = this.A0B;
                                                C181488gO c181488gO19 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r611 = this.A0o;
                                                C24750yX.A0G(c181488gO19, 2);
                                                C24750yX.A0G(interfaceC187048r611, 3);
                                                C26u c26uA0111 = C26D.A01(c41681s6, null, 0);
                                                C0M4 c0m4A0I = AbstractC165607oQ.A0I(expandDetailsDecoration.A01);
                                                Context contextA002 = C41681s6.A00(c41681s6);
                                                if (c181488gO19.A0U) {
                                                    Integer num = c181488gO19.A0F;
                                                    if (C8ZE.A02(num) || !c181488gO19.A0Z) {
                                                        AbstractC879047q.A00(contextA002);
                                                    } else {
                                                        FbUserSession fbUserSession18 = expandDetailsDecoration.A00;
                                                        c0m4A0I.get();
                                                        C196739Os c196739Os2 = new C196739Os();
                                                        C195249Ix c195249Ix = new C195249Ix(c196739Os2, c41681s6, 0, 0);
                                                        c195249Ix.A03 = new String[]{"fbUserSession", "item", "theme"};
                                                        BitSet bitSetA1D2 = AbstractC93734aB.A1D(3);
                                                        c195249Ix.A02 = bitSetA1D2;
                                                        c195249Ix.A01 = c196739Os2;
                                                        c195249Ix.A00 = c41681s6;
                                                        bitSetA1D2.clear();
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        c196739Os2.A00 = fbUserSession18;
                                                        bitSetA1D2.set(0);
                                                        c196739Os2.A02 = c181488gO19;
                                                        bitSetA1D2.set(1);
                                                        c196739Os2.A01 = interfaceC187048r611;
                                                        bitSetA1D2.set(2);
                                                        c195249Ix.A2C("top_detail");
                                                        c195249Ix.A0S();
                                                        if (C8ZE.A02(num)) {
                                                            C24750yX.A0C(contextA002);
                                                            AbstractC879047q.A00(contextA002);
                                                            c196739Os = null;
                                                        } else {
                                                            try {
                                                                ComponentsSystrace.A01("createTopDetailComponent");
                                                                AbstractC88894Cm.A05(c195249Ix.A02, c195249Ix.A03, 3);
                                                                c195249Ix.A0D();
                                                                c196739Os = c195249Ix.A01;
                                                                ComponentsSystrace.A00();
                                                            } catch (Throwable th15) {
                                                                ComponentsSystrace.A00();
                                                                throw th15;
                                                            }
                                                        }
                                                        c26uA0111.A2P(c196739Os);
                                                    }
                                                    C2GO c2goA0e5 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                                    c2goA0e5.A2C("detail_content");
                                                    c2goA0e5.A0S();
                                                    c2goA0e5.A2F(false);
                                                    c26uA0111.A2P(c2goA0e5.A2N());
                                                    if (c181488gO19.A0Z && !AbstractC178448aC.A01(c181488gO19)) {
                                                        FbUserSession fbUserSession19 = expandDetailsDecoration.A00;
                                                        ComponentsSystrace.A01("createBottomDetailComponent");
                                                        C29Y c29y5 = C29X.A02;
                                                        C29X c29xA0X2 = AbstractC165627oS.A0X(c41681s6, C61692qy.A01(null, C0RG.A08, "message_bottom_detail", 2), EnumC51922Rv.GLOBAL, "bottom_detail");
                                                        C195759Kw c195759Kw = new C195759Kw();
                                                        c195759Kw.A00 = fbUserSession19;
                                                        c195759Kw.A03 = c181488gO19;
                                                        c195759Kw.A02 = interfaceC187048r611;
                                                        c195759Kw.A01 = c29xA0X2;
                                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                        ComponentsSystrace.A00();
                                                        c26uA0111.A2P(c195759Kw);
                                                    }
                                                    A2N = c26uA0111.A00;
                                                    c1gb2 = A2N;
                                                }
                                            } catch (Exception e14) {
                                                throw e14;
                                            }
                                        } catch (Throwable th16) {
                                            th = th16;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 37) {
                                    if (A05(this)) {
                                        try {
                                            atomicIntegerA15.getAndIncrement();
                                            c1ye.A04("messaging.communitymessaging.multireact.messagewrapperdecoration.MessageMultiReactPillWrapper", "wrapComponent");
                                            try {
                                                MessageMultiReactPillWrapper messageMultiReactPillWrapper = this.A05;
                                                C272118f.A01(100166);
                                                FbUserSession fbUserSession20 = messageMultiReactPillWrapper.A01;
                                                C181488gO c181488gO20 = messageMultiReactPillWrapper.A06;
                                                InterfaceC187048r6 interfaceC187048r612 = messageMultiReactPillWrapper.A03;
                                                InterfaceC21989Adm interfaceC21989Adm2 = messageMultiReactPillWrapper.A05;
                                                InterfaceC165037nE interfaceC165037nE3 = messageMultiReactPillWrapper.A04;
                                                AbstractC90674Kz abstractC90674Kz7 = messageMultiReactPillWrapper.A02;
                                                Capabilities capabilities3 = messageMultiReactPillWrapper.A07;
                                                C0X0 c0x08 = messageMultiReactPillWrapper.A00;
                                                try {
                                                    ComponentsSystrace.A01("createReactionsComponent");
                                                    C2GI c2gi2 = null;
                                                    ArrayList arrayListA002 = ((C178768an) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_pill_MessagePillDecorationInterfaceSpec", "All", new Object[]{c41681s6.A0C, fbUserSession20, c181488gO20, interfaceC187048r612, c0x08, interfaceC165037nE3, interfaceC21989Adm2, abstractC90674Kz7, capabilities3})).A00(c41681s6);
                                                    if (!arrayListA002.isEmpty()) {
                                                        C2GK c2gkA052 = C2GI.A05(c41681s6);
                                                        boolean z15 = c181488gO20.A0a;
                                                        c2gkA052.A22(z15 ? AnonymousClass277.END : AnonymousClass277.START, 0);
                                                        c2gkA052.A22(AnonymousClass277.BOTTOM, 0);
                                                        c2gkA052.A0w(56.0f);
                                                        c2gkA052.A0t(20.0f);
                                                        c2gkA052.A1o(z15 ? C28u.FLEX_END : C28u.FLEX_START);
                                                        c2gkA052.A2O(AbstractC165607oQ.A02(EnumC45451zD.A07));
                                                        Iterator it4 = arrayListA002.iterator();
                                                        while (it4.hasNext()) {
                                                            c2gkA052.A2P((C1GB) it4.next());
                                                        }
                                                        C18Q.A0O(c2gkA052);
                                                        c2gi2 = c2gkA052.A01;
                                                    }
                                                    ComponentsSystrace.A00();
                                                    A2N = AbstractC165627oS.A0T(c1gb6, c2gi2, c41681s6).A00;
                                                    c1gb2 = A2N;
                                                } catch (Throwable th17) {
                                                    ComponentsSystrace.A00();
                                                    throw th17;
                                                }
                                            } catch (Exception e15) {
                                                throw e15;
                                            }
                                        } catch (Throwable th18) {
                                            th = th18;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 39) {
                                    if (A06(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.threadview.multireactionnux.MultiReactionNuxImplementation", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO21 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r613 = this.A0o;
                                                FbUserSession fbUserSession21 = this.A0l;
                                                AbstractC165627oS.A1R(c181488gO21, interfaceC187048r613, 3);
                                                C24750yX.A0G(fbUserSession21, 4);
                                                C272118f.A01(67264);
                                                C26u c26uA0112 = C26D.A01(c41681s6, null, 0);
                                                c26uA0112.A2P(c1gb6);
                                                C27173Cq4 c27173Cq4 = new C27173Cq4(C27791Ba.A00(C41681s6.A00(c41681s6), 67263), c181488gO21);
                                                C9KU c9ku = new C9KU();
                                                c9ku.A00 = fbUserSession21;
                                                c9ku.A01 = interfaceC187048r613;
                                                c9ku.A02 = c27173Cq4;
                                                A2N = AbstractC165617oR.A0G(c26uA0112, c9ku);
                                                c1gb2 = A2N;
                                            } catch (Exception e16) {
                                                throw e16;
                                            }
                                        } catch (Throwable th19) {
                                            th = th19;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 50) {
                                    if (A0I(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.publicchats.threadview.multireactionslongpressnux.MultiReactionsLongPressNuxImplementation", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO22 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r614 = this.A0o;
                                                FbUserSession fbUserSession22 = this.A0l;
                                                AbstractC165627oS.A1R(c181488gO22, interfaceC187048r614, 3);
                                                C24750yX.A0G(fbUserSession22, 4);
                                                C26u c26uA0W2 = AbstractC165607oQ.A0W(c1gb6, c41681s6);
                                                C27247CrL c27247CrL = new C27247CrL(fbUserSession22, (C178698ag) C273418w.A0D(MultiReactionsLongPressNuxImplementation.A00), c181488gO22);
                                                boolean z16 = c181488gO22.A0a;
                                                C195769Kx c195769Kx = new C195769Kx();
                                                c195769Kx.A00 = fbUserSession22;
                                                c195769Kx.A01 = interfaceC187048r614;
                                                c195769Kx.A02 = c27247CrL;
                                                c195769Kx.A03 = z16;
                                                A2N = AbstractC165617oR.A0G(c26uA0W2, c195769Kx);
                                                c1gb2 = A2N;
                                            } catch (Exception e17) {
                                                throw e17;
                                            }
                                        } catch (Throwable th20) {
                                            th = th20;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 48) {
                                    if (A07(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.threadview.sidechatsnux.SidechatsNuxImplementation", "wrapComponent");
                                        try {
                                            try {
                                                FbUserSession fbUserSession23 = this.A0l;
                                                C181488gO c181488gO23 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r615 = this.A0o;
                                                C0X0 c0x09 = this.A0k;
                                                AbstractC165627oS.A1R(fbUserSession23, c181488gO23, 3);
                                                C18O.A1N(interfaceC187048r615, 4, c0x09);
                                                C272118f.A01(67527);
                                                C272118f.A01(67757);
                                                C26u c26uA0W3 = AbstractC165607oQ.A0W(c1gb6, c41681s6);
                                                AbstractC165607oQ.A1O(c41681s6);
                                                boolean zA1X3 = C18N.A1X(C1CO.A08(), 36320794666353487L);
                                                ThreadSummary threadSummary2 = c181488gO23.A05;
                                                ThreadKey threadKey3 = threadSummary2 != null ? threadSummary2.A0i : null;
                                                C9wM c9wM = new C9wM(fbUserSession23, c181488gO23);
                                                if (zA1X3) {
                                                    boolean z17 = c181488gO23.A0a;
                                                    ?? c195859Lg = new C195859Lg();
                                                    c195859Lg.A01 = fbUserSession23;
                                                    c195859Lg.A02 = interfaceC187048r615;
                                                    c195859Lg.A05 = z17;
                                                    c195859Lg.A04 = c9wM;
                                                    c195859Lg.A00 = c0x09;
                                                    c195859Lg.A03 = threadKey3;
                                                    c195779Ky = c195859Lg;
                                                } else {
                                                    boolean z18 = c181488gO23.A0a;
                                                    C195779Ky c195779Ky2 = new C195779Ky();
                                                    c195779Ky2.A00 = fbUserSession23;
                                                    c195779Ky2.A01 = interfaceC187048r615;
                                                    c195779Ky2.A03 = z18;
                                                    c195779Ky2.A02 = c9wM;
                                                    c195779Ky = c195779Ky2;
                                                }
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                C26T c26tA0X5 = AbstractC165607oQ.A0X(c26uA0W3, c195779Ky);
                                                j2 = c1ye.A00;
                                                c1gb4 = c26tA0X5;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c26tA0X5;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Exception e18) {
                                                throw e18;
                                            }
                                        } catch (Throwable th21) {
                                            th = th21;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 49) {
                                    if (A04(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.inthreadtranslation.messagedecoration.CommunityMessagingInThreadTranslationMessageDecoration", "wrapComponent");
                                        try {
                                            try {
                                                CommunityMessagingInThreadTranslationMessageDecoration communityMessagingInThreadTranslationMessageDecoration = this.A04;
                                                C26u c26uA0W4 = AbstractC165607oQ.A0W(c1gb6, c41681s6);
                                                FbUserSession fbUserSession24 = communityMessagingInThreadTranslationMessageDecoration.A01;
                                                InterfaceC187048r6 interfaceC187048r616 = communityMessagingInThreadTranslationMessageDecoration.A02;
                                                boolean z19 = communityMessagingInThreadTranslationMessageDecoration.A03.A0a;
                                                C187988su c187988su = new C187988su(communityMessagingInThreadTranslationMessageDecoration, 0);
                                                C195659Km c195659Km = new C195659Km();
                                                c195659Km.A00 = fbUserSession24;
                                                c195659Km.A01 = interfaceC187048r616;
                                                c195659Km.A03 = z19;
                                                c195659Km.A02 = c187988su;
                                                A2N = AbstractC165617oR.A0G(c26uA0W4, c195659Km);
                                                c1gb2 = A2N;
                                            } catch (Throwable th22) {
                                                th = th22;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e19) {
                                            throw e19;
                                        }
                                    }
                                } else if (i == 10) {
                                    if (A0P(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.interfaceextensions.topbottomdecoration.TopBottomDecorationWrapper", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO24 = this.A10;
                                                InterfaceC187048r6 interfaceC187048r617 = this.A0o;
                                                C28u c28u8 = this.A15;
                                                EnumC182458iJ enumC182458iJ3 = this.A11;
                                                C0X0 c0x010 = this.A0k;
                                                AbstractC90674Kz abstractC90674Kz8 = this.A0n;
                                                C178368a2 c178368a22 = this.A0z;
                                                InterfaceC22117Afz interfaceC22117Afz2 = this.A0v;
                                                boolean z20 = this.A17;
                                                boolean z21 = this.A18;
                                                Capabilities capabilities4 = this.A14;
                                                InterfaceC141096ir interfaceC141096ir2 = this.A0r;
                                                FbUserSession fbUserSession25 = this.A0l;
                                                C134776Tz c134776Tz = this.A0s;
                                                InterfaceC165037nE interfaceC165037nE4 = this.A0t;
                                                C6T8 c6t8 = this.A12;
                                                AbstractC165627oS.A1R(c181488gO24, interfaceC187048r617, 3);
                                                C18O.A1N(c28u8, 4, enumC182458iJ3);
                                                C24750yX.A0G(c0x010, 6);
                                                C24750yX.A0G(abstractC90674Kz8, 7);
                                                C18O.A1Q(c178368a22, 8, interfaceC22117Afz2);
                                                C24750yX.A0G(capabilities4, 12);
                                                AbstractC93764aE.A0l(14, fbUserSession25, interfaceC165037nE4, c6t8);
                                                Context context10 = c41681s6.A0C;
                                                Boolean boolValueOf = Boolean.valueOf(z20);
                                                Boolean boolValueOf2 = Boolean.valueOf(z21);
                                                InterfaceC22091AfZ interfaceC22091AfZ = ((C178978bA) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_topbottom_TopBottomMessageDecorationInterfaceSpec", "Top", new Object[]{context10, c181488gO24, enumC182458iJ3, interfaceC187048r617, c0x010, abstractC90674Kz8, c178368a22, capabilities4, c134776Tz, interfaceC165037nE4, interfaceC141096ir2, boolValueOf, boolValueOf2, interfaceC22117Afz2, fbUserSession25})).A00;
                                                int[] iArrB1e = interfaceC22091AfZ.B1e();
                                                int length = iArrB1e.length;
                                                int i16 = 0;
                                                C1GB c1gb10 = c1gb6;
                                                while (i16 < length) {
                                                    C1GB c1gbDLz = interfaceC22091AfZ.DLz(c1gb10, c41681s6, iArrB1e[i16]);
                                                    if (c1gbDLz != null) {
                                                        c1gb10 = c1gbDLz;
                                                    }
                                                    i16++;
                                                    c1gb10 = c1gb10;
                                                }
                                                C178998bC c178998bC = c6t8 == C6T8.A03 ? new C178998bC("Bottom_Pinned_Messages") : new C178998bC("Bottom");
                                                c178998bC.A00 = context10;
                                                c178998bC.A0A = c181488gO24;
                                                c178998bC.A04 = interfaceC187048r617;
                                                c178998bC.A01 = c0x010;
                                                c178998bC.A03 = abstractC90674Kz8;
                                                c178998bC.A09 = c178368a22;
                                                c178998bC.A0B = capabilities4;
                                                c178998bC.A06 = c134776Tz;
                                                c178998bC.A07 = interfaceC165037nE4;
                                                c178998bC.A05 = interfaceC141096ir2;
                                                c178998bC.A08 = interfaceC22117Afz2;
                                                c178998bC.A02 = fbUserSession25;
                                                InterfaceC22091AfZ interfaceC22091AfZ2 = ((C178978bA) C1Y5.A00("com_facebook_messaging_threadview_plugins_interfaces_message_decorations_topbottom_TopBottomMessageDecorationInterfaceSpec", c178998bC.A0C, new Object[]{context10, c181488gO24, enumC182458iJ3, interfaceC187048r617, c0x010, abstractC90674Kz8, c178368a22, capabilities4, c134776Tz, interfaceC165037nE4, interfaceC141096ir2, boolValueOf, boolValueOf2, interfaceC22117Afz2, fbUserSession25})).A00;
                                                int[] iArrB1e2 = interfaceC22091AfZ2.B1e();
                                                int length2 = iArrB1e2.length;
                                                int i17 = 0;
                                                C1GB c1gb11 = c1gb10;
                                                while (i17 < length2) {
                                                    C1GB c1gbDLz2 = interfaceC22091AfZ2.DLz(c1gb11, c41681s6, iArrB1e2[i17]);
                                                    if (c1gbDLz2 != null) {
                                                        c1gb11 = c1gbDLz2;
                                                    }
                                                    i17++;
                                                    c1gb11 = c1gb11;
                                                }
                                                j2 = c1ye.A00;
                                                c1gb4 = c1gb11;
                                                if (Systrace.A0F(j2)) {
                                                    c1gb5 = c1gb11;
                                                    C0CT.A00(j2, 820237276);
                                                    c1gb4 = c1gb5;
                                                }
                                            } catch (Exception e20) {
                                                throw e20;
                                            }
                                        } catch (Throwable th23) {
                                            th = th23;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 11) {
                                    if (A0A(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.ephemeral.ephemeralmessages.disablecomponent.DisableMessageDecoration", "wrapComponent");
                                        try {
                                            try {
                                                C2GO c2goA0e6 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                                c2goA0e6.A2M(false);
                                                A2N = c2goA0e6.A2N();
                                                c1gb2 = A2N;
                                            } catch (Exception e21) {
                                                throw e21;
                                            }
                                        } catch (Throwable th24) {
                                            th = th24;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 12) {
                                    if (A0S(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.threadview.senderror.disableandretry.ErrorDisableAndRetryDecoration", "wrapComponent");
                                        try {
                                            try {
                                                C181488gO c181488gO25 = this.A10;
                                                InterfaceC21994Adr interfaceC21994Adr = this.A0y;
                                                AbstractC165627oS.A1R(c181488gO25, interfaceC21994Adr, 3);
                                                A2N = new C9KV();
                                                A2N.A00 = c1gb6;
                                                A2N.A02 = c181488gO25;
                                                A2N.A01 = interfaceC21994Adr;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                c1gb2 = A2N;
                                            } catch (Throwable th25) {
                                                th = th25;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e22) {
                                            throw e22;
                                        }
                                    }
                                } else if (i == 46) {
                                    if (A0H(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.publicchats.seencount.messagewrapperdecoration.BroadcastChannelSeenCountMessageWrapper", "wrapComponent");
                                        try {
                                            try {
                                                BroadcastChannelSeenCountMessageWrapper broadcastChannelSeenCountMessageWrapper = this.A08;
                                                A2N = C94Y.A00(broadcastChannelSeenCountMessageWrapper.A00, c1gb6, c41681s6, broadcastChannelSeenCountMessageWrapper.A01, broadcastChannelSeenCountMessageWrapper.A02);
                                                c1gb2 = A2N;
                                            } catch (Exception e23) {
                                                throw e23;
                                            }
                                        } catch (Throwable th26) {
                                            th = th26;
                                            j = c1ye.A00;
                                            if (!Systrace.A0F(j)) {
                                                throw th;
                                            }
                                            C0CT.A00(j, 820237276);
                                            throw th;
                                        }
                                    }
                                } else if (i == 60) {
                                    if (A08(this)) {
                                        atomicIntegerA15.getAndIncrement();
                                        c1ye.A04("messaging.communitymessaging.vpvd.messagedecoration.CommunityMessagingMessageDecorationVpvdLoggingImplementation", "wrapComponent");
                                        try {
                                            try {
                                                CommunityMessagingMessageDecorationVpvdLoggingImplementation communityMessagingMessageDecorationVpvdLoggingImplementation = this.A06;
                                                C181488gO c181488gO26 = communityMessagingMessageDecorationVpvdLoggingImplementation.A01;
                                                final String str4 = c181488gO26.A0M;
                                                c1gb2 = c1gb6;
                                                if (str4 != null) {
                                                    ThreadSummary threadSummary3 = c181488gO26.A05;
                                                    c1gb2 = c1gb6;
                                                    if (threadSummary3 != null) {
                                                        ThreadKey threadKey4 = threadSummary3.A0i;
                                                        c1gb2 = c1gb6;
                                                        if (threadKey4 != null) {
                                                            final long jA0w = threadKey4.A0w();
                                                            FbUserSession fbUserSession26 = communityMessagingMessageDecorationVpvdLoggingImplementation.A00;
                                                            A2N = AbstractC177768Ww.A00(fbUserSession26, c1gb6, c41681s6, (C6Xc) AbstractC29061Hl.A06(fbUserSession26, 81973), new InterfaceC22081AfH(str4, jA0w) { // from class: X.8Wv
                                                                public final long A00;
                                                                public final String A01;

                                                                {
                                                                    this.A01 = str4;
                                                                    this.A00 = jA0w;
                                                                }

                                                                @Override // p000X.InterfaceC22081AfH
                                                                public InterfaceC55946Rsz Cjg() {
                                                                    return new C184568mC(this.A01, this.A00);
                                                                }
                                                            }, AbstractC93724aA.A00(418), str4);
                                                            c1gb2 = A2N;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th27) {
                                                th = th27;
                                                j = c1ye.A00;
                                                if (!Systrace.A0F(j)) {
                                                    throw th;
                                                }
                                                C0CT.A00(j, 820237276);
                                                throw th;
                                            }
                                        } catch (Exception e24) {
                                            throw e24;
                                        }
                                    }
                                } else if (i == 62 && A01(this)) {
                                    atomicIntegerA15.getAndIncrement();
                                    c1ye.A04("messaging.aibot.core.memu.messagedecoration.MemuOnboardingXmaLoggingDecoration", "wrapComponent");
                                    try {
                                        try {
                                            MemuOnboardingXmaLoggingDecoration memuOnboardingXmaLoggingDecoration = this.A02;
                                            C2GO c2goA0e7 = AbstractC165607oQ.A0e(c1gb6, c41681s6);
                                            c2goA0e7.A1d(AbstractC165607oQ.A0b(new C29960E3b(memuOnboardingXmaLoggingDecoration, 7)));
                                            A2N = c2goA0e7.A2N();
                                            c1gb2 = A2N;
                                        } catch (Exception e25) {
                                            throw e25;
                                        }
                                    } catch (Throwable th28) {
                                        th = th28;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                }
                                j2 = c1ye.A00;
                                c1gb4 = c1gb2;
                                if (Systrace.A0F(j2)) {
                                    c1gb5 = c1gb2;
                                    C0CT.A00(j2, 820237276);
                                    c1gb4 = c1gb5;
                                }
                            } else if (A0J(this)) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.replies.replies.messagedecoration.ReplyContextMessageDecoration", "wrapComponent");
                                try {
                                    try {
                                        ReplyContextMessageDecoration replyContextMessageDecoration = this.A09;
                                        C181488gO c181488gO27 = this.A10;
                                        EnumC182458iJ enumC182458iJ4 = this.A11;
                                        InterfaceC187048r6 interfaceC187048r618 = this.A0o;
                                        C28u c28u9 = this.A15;
                                        InterfaceC30123E9j interfaceC30123E9j = this.A0p;
                                        FbUserSession fbUserSession27 = this.A0l;
                                        C24750yX.A0G(c181488gO27, 3);
                                        C24750yX.A0G(enumC182458iJ4, 4);
                                        AbstractC93764aE.A14(interfaceC187048r618, c28u9, interfaceC30123E9j);
                                        C24750yX.A0G(fbUserSession27, 8);
                                        C8Z1 c8z1 = (C8Z1) C1C7.A02(null, fbUserSession27, 68163);
                                        if (((C8Z1) C1C7.A02(null, fbUserSession27, 68163)).A06(((C6TM) C273418w.A0D(((C183718ki) C273418w.A0D(replyContextMessageDecoration.A00)).A00)).A00(c181488gO27))) {
                                            C183768kn c183768kn = new C183768kn(c41681s6, new C183728kj());
                                            ?? r8 = c183768kn.A01;
                                            r8.A00 = fbUserSession27;
                                            BitSet bitSet3 = c183768kn.A02;
                                            bitSet3.set(0);
                                            r8.A01 = interfaceC187048r618;
                                            bitSet3.set(2);
                                            r8.A03 = c181488gO27;
                                            bitSet3.set(1);
                                            r8.A02 = interfaceC30123E9j;
                                            AbstractC88894Cm.A03(bitSet3, c183768kn.A03);
                                            C18Q.A0O(c183768kn);
                                            c9o9 = r8;
                                        } else {
                                            C9O9 c9o92 = new C9O9();
                                            c9o92.A00 = fbUserSession27;
                                            c9o92.A03 = c181488gO27;
                                            c9o92.A01 = interfaceC187048r618;
                                            c9o92.A02 = interfaceC30123E9j;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c9o9 = c9o92;
                                        }
                                        C2GO c2goA00 = C2GL.A00(c41681s6);
                                        AnonymousClass277 anonymousClass2777 = c181488gO27.A0a ? AnonymousClass277.START : AnonymousClass277.END;
                                        Resources resourcesA0F3 = C18N.A0F(c41681s6.A0C);
                                        c2goA00.A1y(anonymousClass2777, AbstractC165637oT.A00(resourcesA0F3));
                                        AnonymousClass277 anonymousClass2778 = AnonymousClass277.BOTTOM;
                                        boolean zA06 = c8z1.A06(enumC182458iJ4);
                                        int i18 = C01882._name_removed__res_0x7f190008;
                                        if (zA06) {
                                            i18 = C01882._name_removed__res_0x7f19011d;
                                        }
                                        c2goA00.A1y(anonymousClass2778, resourcesA0F3.getDimensionPixelOffset(i18));
                                        c2goA00.A1o(c28u9);
                                        c2goA00.A2P(c9o9);
                                        C26u c26uA0T2 = AbstractC165627oS.A0T(c2goA00.A2N(), c1gb6, c41681s6);
                                        c26uA0T2.A2R(c28u9);
                                        C26T c26t5 = c26uA0T2.A00;
                                        j2 = c1ye.A00;
                                        c1gb4 = c26t5;
                                        if (Systrace.A0F(j2)) {
                                            c1gb5 = c26t5;
                                            C0CT.A00(j2, 820237276);
                                            c1gb4 = c1gb5;
                                        }
                                    } catch (Throwable th29) {
                                        th = th29;
                                        j = c1ye.A00;
                                        if (!Systrace.A0F(j)) {
                                            throw th;
                                        }
                                        C0CT.A00(j, 820237276);
                                        throw th;
                                    }
                                } catch (Exception e26) {
                                    throw e26;
                                }
                            }
                            return null;
                        } catch (Throwable th30) {
                            th = th30;
                            j = c1ye.A00;
                            if (!Systrace.A0F(j)) {
                                throw th;
                            }
                        }
                    } catch (Exception e27) {
                        throw e27;
                    }
                    return c1gb4;
                } finally {
                    c1ye.A00();
                }
            } catch (Exception e28) {
                throw e28;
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
