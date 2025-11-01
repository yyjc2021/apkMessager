package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.audio.plugins.voiceclip.composerlifecycle.VoiceClipComposerLifecycleImplementation;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher;
import com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation;
import com.facebook.messaging.business.bmop.plugins.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher;
import com.facebook.messaging.business.plugins.suggestedreply.composerlifecyclewatcher.SuggestedReplyComposerLifecycleWatcher;
import com.facebook.messaging.communitymessaging.plugins.events.composerlifecycle.CommunityMessagingEventComposerLifecycleImplementation;
import com.facebook.messaging.composer.avatar.plugins.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation;
import com.facebook.messaging.composer.plugins.core.composerlifecycle.ComposerCoreLifecycleImplementation;
import com.facebook.messaging.composer.stax.plugins.core.lifecycle.StaxComposerLifecycleImplementation;
import com.facebook.messaging.composer.writewithai.plugins.composerlifecycle.WriteWithAiComposerLifecycleImplementation;
import com.facebook.messaging.creatormessaging.plugins.threadview.composerlifecycle.OptimisticMessageRequestAcceptComposerLifecycleImplementation;
import com.facebook.messaging.games.plugins.composerentrypoint.composerlifecycle.GamesDiscoveryComposerLifecycleImplementation;
import com.facebook.messaging.magicwords.plugins.consumption.composerlifecycle.MagicWordsComposerLifecycle;
import com.facebook.messaging.media.plugins.swipeablemediatray.composerlifecycle.SwipeableMediaTrayComposerLifecycleImplementation;
import com.facebook.messaging.mentions.plugins.composer.composerlifecycle.MentionsComposerLifecycleImplementation;
import com.facebook.messaging.nativepagereply.plugins.core.composerlifecyclewatcher.BusinessInboxComposerLifecycleImplementation;
import com.facebook.messaging.nativepagereply.plugins.richmedia.composerlifecycle.BusinessInboxSendFileComposerLifecycleImplementation;
import com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher;
import com.facebook.messaging.presence.plugins.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation;
import com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.composerlifecycle.TextOnlyComposerLifeCycleImplementation;
import com.facebook.systrace.Systrace;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6bf */
/* loaded from: classes4.dex */
public final class C137116bf {
    public VoiceClipComposerLifecycleImplementation A00;
    public WhatsAppSharingComposerLifecycleWatcher A01;
    public PersistentNavigationComposerLifecycleImplementation A02;
    public BmopComposerLifeCycleImplementation A03;
    public SAYTComposerLifecycleWatcher A04;
    public CommunityMessagingEventComposerLifecycleImplementation A05;
    public StickerSuggestionsComposerLifecycleImplementation A06;
    public ComposerCoreLifecycleImplementation A07;
    public StaxComposerLifecycleImplementation A08;
    public WriteWithAiComposerLifecycleImplementation A09;
    public OptimisticMessageRequestAcceptComposerLifecycleImplementation A0A;
    public GamesDiscoveryComposerLifecycleImplementation A0B;
    public MagicWordsComposerLifecycle A0C;
    public SwipeableMediaTrayComposerLifecycleImplementation A0D;
    public MentionsComposerLifecycleImplementation A0E;
    public BusinessInboxComposerLifecycleImplementation A0F;
    public BusinessInboxSendFileComposerLifecycleImplementation A0G;
    public BusinessInboxSpamComposerLifecycleWatcher A0H;
    public TypingIndicatorComposerLifecycleImplementation A0I;
    public TextOnlyComposerLifeCycleImplementation A0J;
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
    public SuggestedReplyComposerLifecycleWatcher A0U;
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
    public Object A0i;
    public final Context A0j;
    public final C0X0 A0k;
    public final FbUserSession A0l;
    public final AbstractC90674Kz A0n;
    public final InterfaceC161447h8 A0o;
    public final InterfaceC161457h9 A0p;
    public final EBB A0q;
    public final LifecycleOwner A0s;
    public final C136706ay A0t;
    public final InterfaceC165107nL A0u;
    public final C4H2 A0m = C1Y9.A02;
    public final C1YE A0r = C1YE.A01;

    public C137116bf(Context context, C0X0 c0x0, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, C136706ay c136706ay, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, InterfaceC165107nL interfaceC165107nL) {
        this.A0j = context;
        this.A0n = abstractC90674Kz;
        this.A0q = ebb;
        this.A0o = interfaceC161447h8;
        this.A0p = interfaceC161457h9;
        this.A0t = c136706ay;
        this.A0k = c0x0;
        this.A0u = interfaceC165107nL;
        this.A0s = lifecycleOwner;
        this.A0l = fbUserSession;
    }

    public static BusinessInboxSendFileComposerLifecycleImplementation A00(Context context, FbUserSession fbUserSession, EBB ebb) {
        C18Q.A0W(ebb, fbUserSession, context);
        BusinessInboxSendFileComposerLifecycleImplementation businessInboxSendFileComposerLifecycleImplementation = new BusinessInboxSendFileComposerLifecycleImplementation();
        businessInboxSendFileComposerLifecycleImplementation.A03 = ebb;
        businessInboxSendFileComposerLifecycleImplementation.A01 = fbUserSession;
        businessInboxSendFileComposerLifecycleImplementation.A00 = context;
        C7YD c7yd = new C7YD();
        c7yd.A00 = context;
        c7yd.A01 = C273318u.A01(context, 100992);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        businessInboxSendFileComposerLifecycleImplementation.A04 = c7yd;
        businessInboxSendFileComposerLifecycleImplementation.A02 = C273518x.A00(83015);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return businessInboxSendFileComposerLifecycleImplementation;
    }

    public static boolean A01(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0V == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.audio.voiceclip.composerlifecycle.VoiceClipComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.audio.plugins.voiceclip.VoiceClipComposerEntryPointCoreKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140806iJ.A00 != i || (bool = AbstractC140806iJ.A01) == null) ? AbstractC140806iJ.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A00 = new VoiceClipComposerLifecycleImplementation(c137116bf.A0p, c137116bf.A0q);
                        c137116bf.A0V = C1Y5.A02;
                    } else {
                        c137116bf.A0V = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0V = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0V != C1Y5.A03;
    }

    public static boolean A02(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0W == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.business.ads.whatsappnumbersharing.composerlifecyclewatcher.WhatsAppSharingComposerLifecycleWatcher");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.BusinessAdsWhatsappnumbersharingKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180338dt.A00 != i || (bool = AbstractC180338dt.A01) == null) ? AbstractC180338dt.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A01 = new WhatsAppSharingComposerLifecycleWatcher(c137116bf.A0j, c137116bf.A0l, c137116bf.A0n);
                        c137116bf.A0W = C1Y5.A02;
                    } else {
                        c137116bf.A0W = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0W = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0W != C1Y5.A03;
    }

    public static boolean A03(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0X == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.composerpersistentnavigation.persistentnavigationcomposerlifecycle.PersistentNavigationComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.business.bmcconsiderationgrowth.buyerpersistentnavigation.plugins.composerpersistentnavigation.BusinessBmcconsiderationgrowthBuyerpersistentnavigationComposerpersistentnavigationKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC137816cu.A00 != i || (bool = AbstractC137816cu.A01) == null) ? AbstractC137816cu.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A02 = new PersistentNavigationComposerLifecycleImplementation(c137116bf.A0j, c137116bf.A0l, c137116bf.A0p);
                        c137116bf.A0X = C1Y5.A02;
                    } else {
                        c137116bf.A0X = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0X = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0X != C1Y5.A03;
    }

    public static boolean A04(C137116bf c137116bf) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137116bf.A0Y == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.business.bmop.bmopcomposerlifecycle.BmopComposerLifeCycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.business.bmop.plugins.BusinessBmopKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC137806cs.A00;
                        if (i2 != i || (bool = AbstractC137806cs.A01) == null) {
                            if (AbstractC137806cs.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.business.bmop.BusinessBmopKillSwitch");
                                try {
                                    try {
                                        AbstractC137806cs.A01 = true;
                                        AbstractC137806cs.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC137806cs.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c137116bf.A03 = new BmopComposerLifeCycleImplementation(c137116bf.A0l, c137116bf.A0j);
                        c137116bf.A0Y = C1Y5.A02;
                    } else {
                        c137116bf.A0Y = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c137116bf.A0Y = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0Y != C1Y5.A03;
    }

    public static boolean A05(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0Z == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.business.suggestasyoutype.composerlifecyclewatcher.SAYTComposerLifecycleWatcher");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.business.plugins.suggestasyoutype.SAYTKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180318dr.A00 != i || (bool = AbstractC180318dr.A01) == null) ? AbstractC180318dr.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A04 = new SAYTComposerLifecycleWatcher(c137116bf.A0j, c137116bf.A0l, c137116bf.A0n, c137116bf.A0q);
                        c137116bf.A0Z = C1Y5.A02;
                    } else {
                        c137116bf.A0Z = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0Z = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0Z != C1Y5.A03;
    }

    public static boolean A06(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0a == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.business.suggestedreply.composerlifecyclewatcher.SuggestedReplyComposerLifecycleWatcher");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.business.plugins.suggestedreply.SuggestedReplyKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180308dq.A00 != i || (bool = AbstractC180308dq.A01) == null) ? AbstractC180308dq.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00 && C18P.A1O()) {
                        c137116bf.A0U = new SuggestedReplyComposerLifecycleWatcher(c137116bf.A0l);
                        c137116bf.A0a = C1Y5.A02;
                    } else {
                        c137116bf.A0a = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0a = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0a != C1Y5.A03;
    }

    public static boolean A07(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0b == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.communitymessaging.events.composerlifecycle.CommunityMessagingEventComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.communitymessaging.plugins.events.CommunitymessagingEventsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (C5TA.A00 != i || (bool = C5TA.A01) == null) ? C5TA.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A05 = new CommunityMessagingEventComposerLifecycleImplementation(c137116bf.A0t, c137116bf.A0q);
                        c137116bf.A0b = C1Y5.A02;
                    } else {
                        c137116bf.A0b = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0b = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0b != C1Y5.A03;
    }

    public static boolean A08(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0c == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.composer.avatar.stickersuggestions.composerlifecycle.StickerSuggestionsComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.composer.avatar.plugins.stickersuggestions.StickerSuggestionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180028dF.A00 != i || (bool = AbstractC180028dF.A01) == null) ? AbstractC180028dF.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A06 = new StickerSuggestionsComposerLifecycleImplementation(c137116bf.A0j, c137116bf.A0l, c137116bf.A0q);
                        c137116bf.A0c = C1Y5.A02;
                    } else {
                        c137116bf.A0c = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0c = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0c != C1Y5.A03;
    }

    public static boolean A09(C137116bf c137116bf) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137116bf.A0d == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.composer.stax.core.lifecycle.StaxComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.composer.stax.plugins.core.ComposerStaxCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC137216bp.A00;
                        if (i2 != i || (bool = AbstractC137216bp.A01) == null) {
                            if (AbstractC137216bp.A01 == null || i2 != i) {
                                atomicInteger.getAndIncrement();
                                c1ye.A03("messaging.composer.stax.core.ComposerStaxCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC137216bp.A01 = true;
                                        AbstractC137216bp.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC137216bp.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        c137116bf.A08 = new StaxComposerLifecycleImplementation(c137116bf.A0j, c137116bf.A0l, c137116bf.A0n, c137116bf.A0o, c137116bf.A0p, c137116bf.A0q);
                        c137116bf.A0d = C1Y5.A02;
                    } else {
                        c137116bf.A0d = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e2) {
                    c137116bf.A0d = C1Y5.A03;
                    throw e2;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0d != C1Y5.A03;
    }

    public static boolean A0A(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0e == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.magicwords.consumption.composerlifecycle.MagicWordsComposerLifecycle");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.magicwords.plugins.consumption.MagicWordsConsumptionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180288do.A00 != i || (bool = AbstractC180288do.A01) == null) ? AbstractC180288do.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A0C = new MagicWordsComposerLifecycle(c137116bf.A0l, c137116bf.A0n);
                        c137116bf.A0e = C1Y5.A02;
                    } else {
                        c137116bf.A0e = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0e = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0e != C1Y5.A03;
    }

    public static boolean A0B(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0f == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.nativepagereply.richmedia.composerlifecycle.BusinessInboxSendFileComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.nativepagereply.plugins.richmedia.BiiMSendFileKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180708ej.A00 != i || (bool = AbstractC180708ej.A01) == null) ? AbstractC180708ej.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A0G = A00(c137116bf.A0j, c137116bf.A0l, c137116bf.A0q);
                        c137116bf.A0f = C1Y5.A02;
                    } else {
                        c137116bf.A0f = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0f = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0f != C1Y5.A03;
    }

    public static boolean A0C(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0g == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.nativepagereply.spam.spamfolder.composerlifecyclewatcher.BusinessInboxSpamComposerLifecycleWatcher");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.nativepagereply.spam.plugins.spamfolder.SpamFolderKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC140116h4.A00 != i || (bool = AbstractC140116h4.A01) == null) ? AbstractC140116h4.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A0H = new BusinessInboxSpamComposerLifecycleWatcher(c137116bf.A0q);
                        c137116bf.A0g = C1Y5.A02;
                    } else {
                        c137116bf.A0g = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0g = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0g != C1Y5.A03;
    }

    public static boolean A0D(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0h == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.presence.typingindicator.composerlifecycle.TypingIndicatorComposerLifecycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.presence.plugins.typingindicator.PresenceTypingindicatorKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180218dg.A00 != i || (bool = AbstractC180218dg.A01) == null) ? AbstractC180218dg.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A0I = new TypingIndicatorComposerLifecycleImplementation(c137116bf.A0j, c137116bf.A0l, c137116bf.A0n, c137116bf.A0o);
                        c137116bf.A0h = C1Y5.A02;
                    } else {
                        c137116bf.A0h = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0h = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0h != C1Y5.A03;
    }

    public static boolean A0E(C137116bf c137116bf) {
        boolean zA00;
        Boolean bool;
        if (c137116bf.A0i == null) {
            AtomicInteger atomicInteger = C1Y5.A04;
            atomicInteger.getAndIncrement();
            C1YE c1ye = c137116bf.A0r;
            c1ye.A02("messaging.wellbeing.unknowncontact.messagerequests.invitemodel.composerlifecycle.TextOnlyComposerLifeCycleImplementation");
            try {
                try {
                    Boolean boolBZU = c137116bf.A0m.BZU("com.facebook.messaging.wellbeing.unknowncontact.messagerequests.plugins.invitemodel.WellbeingUnknowncontactMessagerequestsInvitemodelKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180358dw.A00 != i || (bool = AbstractC180358dw.A01) == null) ? AbstractC180358dw.A00(c1ye, atomicInteger, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        c137116bf.A0J = new TextOnlyComposerLifeCycleImplementation(c137116bf.A0l, c137116bf.A0o, c137116bf.A0p, c137116bf.A0q);
                        c137116bf.A0i = C1Y5.A02;
                    } else {
                        c137116bf.A0i = C1Y5.A03;
                    }
                    long j = c1ye.A00;
                    if (Systrace.A0F(j)) {
                        C0CT.A00(j, -1763805368);
                    }
                } catch (Exception e) {
                    c137116bf.A0i = C1Y5.A03;
                    throw e;
                }
            } catch (Throwable th) {
                C18P.A17(c1ye);
                throw th;
            }
        }
        return c137116bf.A0i != C1Y5.A03;
    }
}
