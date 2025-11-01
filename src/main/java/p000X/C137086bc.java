package p000X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.plugins.core.imagine.textwatcher.ImagineTextWatcher;
import com.facebook.messaging.business.ads.plugins.whatsappnumbersharing.composertextwatcher.WhatsAppNumberSharingComposerTextWatcherImplementation;
import com.facebook.messaging.business.plugins.suggestasyoutype.composertextwatcher.SAYTComposerTextWatcher;
import com.facebook.messaging.business.plugins.suggestedreply.composertextwatcher.SuggestedReplyComposerTextWatcher;
import com.facebook.messaging.composer.avatar.plugins.stickersuggestions.composertextwatcher.StickerSuggestionsTextWatcherImplementation;
import com.facebook.messaging.composer.combinedexpression.plugins.buttons.textwatcher.ExpressionButtonTextWatcher;
import com.facebook.messaging.composer.plugins.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation;
import com.facebook.messaging.composer.richtext.plugins.implementations.composertextwatcher.RichTextComposerPreviewTextWatcherImplementation;
import com.facebook.messaging.composer.triggers.mentions.plugins.core.composertextwatcher.MentionsTextWatcherImplementation;
import com.facebook.messaging.composer.writewithai.plugins.textwatcher.WriteWithAiTextWatcher;
import com.facebook.messaging.emoji.plugins.emojiemoticonreplacement.composertextwatcher.EmojiEmoticonReplacementComposerTextWatcherImplementation;
import com.facebook.messaging.magicwords.model.MagicWord;
import com.facebook.messaging.magicwords.model.MagicWordRange;
import com.facebook.messaging.magicwords.plugins.consumption.composertextwatcher3.MagicWordsTextWatcher3;
import com.facebook.messaging.presence.plugins.typingindicator.composertextwatcher.TypingIndicatorComposerTextWatcherImplementation;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.google.common.collect.ImmutableList;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.6bc */
/* loaded from: classes4.dex */
public final class C137086bc {
    public ImagineTextWatcher A00;
    public WhatsAppNumberSharingComposerTextWatcherImplementation A01;
    public SAYTComposerTextWatcher A02;
    public SuggestedReplyComposerTextWatcher A03;
    public StickerSuggestionsTextWatcherImplementation A04;
    public ExpressionButtonTextWatcher A05;
    public AnalyticsTextWatcherImplementation A06;
    public RichTextComposerPreviewTextWatcherImplementation A07;
    public MentionsTextWatcherImplementation A08;
    public WriteWithAiTextWatcher A09;
    public EmojiEmoticonReplacementComposerTextWatcherImplementation A0A;
    public MagicWordsTextWatcher3 A0B;
    public TypingIndicatorComposerTextWatcherImplementation A0C;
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
    public final Context A0Q;
    public final FbUserSession A0R;
    public final AbstractC90674Kz A0T;
    public final InterfaceC161447h8 A0U;
    public final InterfaceC161457h9 A0V;
    public final EBB A0W;
    public final LifecycleOwner A0Y;
    public final ThreadViewParams A0Z;
    public final C4H2 A0S = C1Y9.A02;
    public final C1YE A0X = C1YE.A01;

    public C137086bc(Context context, LifecycleOwner lifecycleOwner, FbUserSession fbUserSession, AbstractC90674Kz abstractC90674Kz, InterfaceC161447h8 interfaceC161447h8, InterfaceC161457h9 interfaceC161457h9, EBB ebb, ThreadViewParams threadViewParams) {
        this.A0Q = context;
        this.A0T = abstractC90674Kz;
        this.A0W = ebb;
        this.A0U = interfaceC161447h8;
        this.A0V = interfaceC161457h9;
        this.A0Y = lifecycleOwner;
        this.A0R = fbUserSession;
        this.A0Z = threadViewParams;
    }

    public static boolean A00(C137086bc c137086bc) {
        boolean zA00;
        Boolean bool;
        if (c137086bc.A0L == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137086bc.A0X;
            c1ye.A02("messaging.composer.avatar.stickersuggestions.composertextwatcher.StickerSuggestionsTextWatcherImplementation");
            try {
                try {
                    Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.composer.avatar.plugins.stickersuggestions.StickerSuggestionsKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180028dF.A00 != i || (bool = AbstractC180028dF.A01) == null) ? AbstractC180028dF.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c137086bc.A0R;
                        InterfaceC161457h9 interfaceC161457h9 = c137086bc.A0V;
                        LifecycleOwner lifecycleOwner = c137086bc.A0Y;
                        Context context = c137086bc.A0Q;
                        C18Q.A0J(1, fbUserSession, interfaceC161457h9, lifecycleOwner, context);
                        StickerSuggestionsTextWatcherImplementation stickerSuggestionsTextWatcherImplementation = new StickerSuggestionsTextWatcherImplementation();
                        stickerSuggestionsTextWatcherImplementation.A02 = fbUserSession;
                        stickerSuggestionsTextWatcherImplementation.A03 = interfaceC161457h9;
                        stickerSuggestionsTextWatcherImplementation.A01 = lifecycleOwner;
                        stickerSuggestionsTextWatcherImplementation.A00 = context;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137086bc.A04 = stickerSuggestionsTextWatcherImplementation;
                        c137086bc.A0L = C1Y5.A02;
                    } else {
                        c137086bc.A0L = C1Y5.A03;
                    }
                } catch (Exception e) {
                    c137086bc.A0L = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137086bc.A0L != C1Y5.A03;
    }

    public static boolean A01(C137086bc c137086bc) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137086bc.A0M == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137086bc.A0X;
            c1ye.A02("messaging.composer.analytics.analyticstextwatcher.AnalyticsTextWatcherImplementation");
            try {
                try {
                    Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.composer.plugins.analytics.ComposerAnalyticsKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC155357Ni.A00;
                        if (i2 != i || (bool = AbstractC155357Ni.A01) == null) {
                            if (AbstractC155357Ni.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.composer.analytics.ComposerAnalyticsKillSwitch");
                                try {
                                    try {
                                        AbstractC155357Ni.A01 = true;
                                        AbstractC155357Ni.A00 = i;
                                    } finally {
                                        c1ye.A01();
                                    }
                                } catch (Exception e) {
                                    throw e;
                                }
                            }
                            zBooleanValue = AbstractC155357Ni.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        ThreadViewParams threadViewParams = c137086bc.A0Z;
                        FbUserSession fbUserSession = c137086bc.A0R;
                        C24750yX.A0G(fbUserSession, 2);
                        AnalyticsTextWatcherImplementation analyticsTextWatcherImplementation = new AnalyticsTextWatcherImplementation();
                        analyticsTextWatcherImplementation.A02 = threadViewParams;
                        analyticsTextWatcherImplementation.A00 = fbUserSession;
                        analyticsTextWatcherImplementation.A01 = C273518x.A00(115600);
                        analyticsTextWatcherImplementation.A03 = true;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137086bc.A06 = analyticsTextWatcherImplementation;
                        c137086bc.A0M = C1Y5.A02;
                    } else {
                        c137086bc.A0M = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c137086bc.A0M = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137086bc.A0M != C1Y5.A03;
    }

    public static boolean A02(C137086bc c137086bc) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137086bc.A0N == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137086bc.A0X;
            c1ye.A02("messaging.composer.triggers.mentions.core.composertextwatcher.MentionsTextWatcherImplementation");
            try {
                try {
                    Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.composer.triggers.mentions.plugins.core.ComposerTriggersMentionsCoreKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC155397Nm.A00;
                        if (i2 != i || (bool = AbstractC155397Nm.A01) == null) {
                            if (AbstractC155397Nm.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.composer.triggers.mentions.core.ComposerTriggersMentionsCoreKillSwitch");
                                try {
                                    try {
                                        AbstractC155397Nm.A01 = true;
                                        AbstractC155397Nm.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC155397Nm.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        AbstractC90674Kz abstractC90674Kz = c137086bc.A0T;
                        Context context = c137086bc.A0Q;
                        C24750yX.A0H(abstractC90674Kz, 1, context);
                        MentionsTextWatcherImplementation mentionsTextWatcherImplementation = new MentionsTextWatcherImplementation();
                        mentionsTextWatcherImplementation.A01 = abstractC90674Kz;
                        mentionsTextWatcherImplementation.A00 = context;
                        mentionsTextWatcherImplementation.A04 = AnonymousClass016.A01(new C22475AmF(mentionsTextWatcherImplementation, 11));
                        mentionsTextWatcherImplementation.A02 = C273518x.A00(68000);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137086bc.A08 = mentionsTextWatcherImplementation;
                        c137086bc.A0N = C1Y5.A02;
                    } else {
                        c137086bc.A0N = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c137086bc.A0N = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137086bc.A0N != C1Y5.A03;
    }

    public static boolean A03(C137086bc c137086bc) {
        boolean zBooleanValue;
        Boolean bool;
        if (c137086bc.A0O == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137086bc.A0X;
            c1ye.A02("messaging.emoji.emojiemoticonreplacement.composertextwatcher.EmojiEmoticonReplacementComposerTextWatcherImplementation");
            try {
                try {
                    Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.emoji.plugins.emojiemoticonreplacement.EmojiEmojiemoticonreplacementKillSwitch");
                    if (boolBZU != null) {
                        zBooleanValue = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        int i2 = AbstractC155427Np.A00;
                        if (i2 != i || (bool = AbstractC155427Np.A01) == null) {
                            if (AbstractC155427Np.A01 == null || i2 != i) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A03("messaging.emoji.emojiemoticonreplacement.EmojiEmojiemoticonreplacementKillSwitch");
                                try {
                                    try {
                                        AbstractC155427Np.A01 = true;
                                        AbstractC155427Np.A00 = i;
                                    } catch (Exception e) {
                                        throw e;
                                    }
                                } finally {
                                    c1ye.A01();
                                }
                            }
                            zBooleanValue = AbstractC155427Np.A01.booleanValue();
                        } else {
                            zBooleanValue = bool.booleanValue();
                        }
                    }
                    if (zBooleanValue) {
                        FbUserSession fbUserSession = c137086bc.A0R;
                        C24750yX.A0G(fbUserSession, 1);
                        EmojiEmoticonReplacementComposerTextWatcherImplementation emojiEmoticonReplacementComposerTextWatcherImplementation = new EmojiEmoticonReplacementComposerTextWatcherImplementation();
                        emojiEmoticonReplacementComposerTextWatcherImplementation.A00 = fbUserSession;
                        emojiEmoticonReplacementComposerTextWatcherImplementation.A01 = C273518x.A00(66291);
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c137086bc.A0A = emojiEmoticonReplacementComposerTextWatcherImplementation;
                        c137086bc.A0O = C1Y5.A02;
                    } else {
                        c137086bc.A0O = C1Y5.A03;
                    }
                } catch (Exception e2) {
                    c137086bc.A0O = C1Y5.A03;
                    throw e2;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137086bc.A0O != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x009d A[Catch: Exception -> 0x00a2, all -> 0x00a8, TRY_LEAVE, TryCatch #1 {Exception -> 0x00a2, blocks: (B:41:0x0014, B:43:0x001c, B:51:0x0036, B:53:0x0051, B:55:0x0060, B:57:0x0096, B:58:0x009d, B:44:0x0021, B:46:0x0027, B:48:0x002b, B:49:0x0030), top: B:70:0x0014, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean A04(C137086bc c137086bc) {
        boolean zA00;
        Boolean bool;
        if (c137086bc.A0P == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = c137086bc.A0X;
            c1ye.A02("messaging.magicwords.consumption.composertextwatcher3.MagicWordsTextWatcher3");
            try {
                try {
                    Boolean boolBZU = c137086bc.A0S.BZU("com.facebook.messaging.magicwords.plugins.consumption.MagicWordsConsumptionKillSwitch");
                    if (boolBZU != null) {
                        zA00 = boolBZU.booleanValue();
                    } else {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180288do.A00 != i || (bool = AbstractC180288do.A01) == null) ? AbstractC180288do.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = c137086bc.A0R;
                        C24750yX.A0G(fbUserSession, 0);
                        C272118f.A01(67916);
                        if (C18N.A1X(C1CO.A08(), 36315099539318198L) && C18N.A1X(C1CO.A08(), 36315099541677507L)) {
                            InterfaceC161457h9 interfaceC161457h9 = c137086bc.A0V;
                            AbstractC90674Kz abstractC90674Kz = c137086bc.A0T;
                            Context context = c137086bc.A0Q;
                            AbstractC93764aE.A0j(1, interfaceC161457h9, abstractC90674Kz, context);
                            MagicWordsTextWatcher3 magicWordsTextWatcher3 = new MagicWordsTextWatcher3();
                            magicWordsTextWatcher3.A04 = interfaceC161457h9;
                            magicWordsTextWatcher3.A02 = abstractC90674Kz;
                            magicWordsTextWatcher3.A00 = context;
                            magicWordsTextWatcher3.A01 = fbUserSession;
                            C273418w c273418wA00 = C273318u.A00(69186);
                            magicWordsTextWatcher3.A03 = c273418wA00;
                            C159457dn c159457dn = new InterfaceC163987lO() { // from class: X.7dn
                                @Override // p000X.InterfaceC163987lO
                                public /* bridge */ /* synthetic */ Object Axg(int i2, int i3, Object obj) {
                                    MagicWord magicWord = (MagicWord) obj;
                                    C24750yX.A0G(magicWord, 2);
                                    return new MagicWordRange(magicWord, i2, i3, false);
                                }

                                @Override // p000X.InterfaceC163987lO
                                public /* bridge */ /* synthetic */ Object Axh(ImmutableList immutableList) {
                                    C8ZN c8zn = new C8ZN();
                                    c8zn.A00 = immutableList;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    return c8zn;
                                }
                            };
                            magicWordsTextWatcher3.A05 = c159457dn;
                            magicWordsTextWatcher3.A06 = new C1512571x(c159457dn, (C21375AKb) C273418w.A0D(c273418wA00));
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c137086bc.A0B = magicWordsTextWatcher3;
                            c137086bc.A0P = C1Y5.A02;
                        } else {
                            c137086bc.A0P = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    c137086bc.A0P = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return c137086bc.A0P != C1Y5.A03;
    }
}
