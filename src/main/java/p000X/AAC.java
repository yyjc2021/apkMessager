package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.systrace.Systrace;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes5.dex */
public final class AAC implements C4ZT {
    public int A00;
    public Context A01;
    public FbUserSession A02;
    public C4H2 A03;
    public AbstractC90674Kz A04;
    public InterfaceC161447h8 A05;
    public InterfaceC161457h9 A06;
    public EBB A07;
    public C1YE A08;
    public Capabilities A09;
    public Object A0A;
    public Object A0B;
    public Object A0C;
    public Object A0D;
    public Object A0E;
    public Object A0F;
    public Object A0G;
    public Object A0H;
    public String[] A0I;

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    private int A00() {
        int i = this.A00;
        int i2 = i;
        if (i == -1) {
            ?? A1N = AnonymousClass001.A1N(A08() ? 1 : 0);
            int i3 = A1N;
            if (A05()) {
                i3 = A1N + 1;
            }
            int i4 = i3;
            if (A02()) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (A04()) {
                i5 = i4 + 1;
            }
            int i6 = i5;
            if (A07()) {
                i6 = i5 + 1;
            }
            int i7 = i6;
            if (A01()) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (A06()) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (A03()) {
                i9 = i8 + 1;
            }
            this.A00 = i9;
            i2 = i9;
        }
        return i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x005c A[Catch: Exception -> 0x0061, all -> 0x0067, TRY_LEAVE, TryCatch #1 {Exception -> 0x0061, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x0044, B:57:0x0057, B:58:0x005c, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:70:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A01() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0A == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.avatar.avatartab.composerspec.AvatarStickersComposerTabImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.avatar.avatartab.plugins.AvatarAvatartabKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204869no.A00 != i || (bool = AbstractC204869no.A01) == null) ? AbstractC204869no.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A09;
                        C24750yX.A0H(capabilities, 1, this.A02);
                        if (capabilities.A00(3) && C18N.A0B(C1CO.A08(), 36598958224249576L) == 1) {
                            this.A0A = C1Y5.A02;
                        } else {
                            this.A0A = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0A = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0A != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0066 A[Catch: Exception -> 0x006b, all -> 0x0071, TRY_LEAVE, TryCatch #1 {Exception -> 0x006b, blocks: (B:41:0x0012, B:43:0x0016, B:45:0x001c, B:53:0x0036, B:55:0x004b, B:57:0x005e, B:58:0x0066, B:46:0x0021, B:48:0x0027, B:50:0x002b, B:51:0x0030), top: B:70:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A02() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0B == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.avatar.avatartab.composertab.AvatarStickersComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.avatar.avatartab.plugins.AvatarAvatartabKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204869no.A00 != i || (bool = AbstractC204869no.A01) == null) ? AbstractC204869no.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A09;
                        AbstractC93754aD.A1N(capabilities, this.A02, 1);
                        C271918d c271918dA00 = C271918d.A00(67760);
                        if (capabilities.A00(3) && C18N.A0B(C1CO.A08(), 36598958224249576L) == 0) {
                            c271918dA00.get();
                            this.A0B = C1Y5.A02;
                        } else {
                            this.A0B = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0B = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0B != C1Y5.A03;
    }

    private boolean A03() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0C == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.emoji.expression.combinedexpression.EmojiComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.emoji.plugins.expression.EmojiExpressionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204949nw.A00 != i || (bool = AbstractC204949nw.A01) == null) ? AbstractC204949nw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && AbstractC180388e0.A00() == C0RG.A00) {
                        this.A0C = C1Y5.A02;
                    } else {
                        this.A0C = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0C = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0C != C1Y5.A03;
    }

    private boolean A04() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0D == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.emoji.expression.expressiontab2.EmojiComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.emoji.plugins.expression.EmojiExpressionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204949nw.A00 != i || (bool = AbstractC204949nw.A01) == null) ? AbstractC204949nw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && AbstractC180388e0.A00() == C0RG.A0C) {
                        this.A0D = C1Y5.A02;
                    } else {
                        this.A0D = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0D = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0D != C1Y5.A03;
    }

    private boolean A05() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0E == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.emoji.expression.expressiontab.EmojiComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.emoji.plugins.expression.EmojiExpressionKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204949nw.A00 != i || (bool = AbstractC204949nw.A01) == null) ? AbstractC204949nw.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00 && AbstractC180388e0.A00() == C0RG.A01) {
                        this.A0E = C1Y5.A02;
                    } else {
                        this.A0E = C1Y5.A03;
                    }
                } catch (Exception e) {
                    this.A0E = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0E != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0071 A[Catch: Exception -> 0x0076, all -> 0x007c, TRY_LEAVE, TryCatch #0 {Exception -> 0x0076, blocks: (B:42:0x0012, B:44:0x0016, B:46:0x001c, B:54:0x0036, B:58:0x006c, B:59:0x0071, B:47:0x0021, B:49:0x0027, B:51:0x002b, B:52:0x0030), top: B:71:0x0012, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A06() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0F == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.gif.composer.combinedexpression.GifComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.gif.plugins.composer.GifComposerKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC204969ny.A00 != i || (bool = AbstractC204969ny.A01) == null) ? AbstractC204969ny.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        FbUserSession fbUserSession = this.A02;
                        Capabilities capabilities = this.A09;
                        AbstractC93754aD.A1N(fbUserSession, capabilities, 1);
                        C272118f.A01(83235);
                        boolean zA1X = C18N.A1X(AbstractC93744aC.A0L(AbstractC93734aB.A0b()), 2342169121048779704L);
                        boolean zA1X2 = C18N.A1X(C1CO.A08(), 36326279338810388L);
                        if (capabilities.A00(4) && zA1X && !zA1X2) {
                            this.A0F = C1Y5.A02;
                        } else {
                            this.A0F = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0F = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0F != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0048 A[Catch: Exception -> 0x004d, all -> 0x0053, TRY_LEAVE, TryCatch #1 {Exception -> 0x004d, blocks: (B:39:0x0012, B:41:0x0016, B:43:0x001c, B:51:0x0036, B:53:0x0043, B:54:0x0048, B:44:0x0021, B:46:0x0027, B:48:0x002b, B:49:0x0030), top: B:66:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A07() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0G == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.stickers.core.combinedexpression.StickersComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.stickers.plugins.core.StickersCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC178208Zk.A00 != i || (bool = AbstractC178208Zk.A01) == null) ? AbstractC178208Zk.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A09;
                        C24750yX.A0G(capabilities, 0);
                        if (capabilities.A00(3)) {
                            this.A0G = C1Y5.A02;
                        } else {
                            this.A0G = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0G = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0G != C1Y5.A03;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0070 A[Catch: Exception -> 0x0075, all -> 0x007b, TRY_LEAVE, TryCatch #1 {Exception -> 0x0075, blocks: (B:43:0x0012, B:45:0x0016, B:47:0x001c, B:55:0x0036, B:57:0x004d, B:59:0x005c, B:61:0x006b, B:62:0x0070, B:48:0x0021, B:50:0x0027, B:52:0x002b, B:53:0x0030), top: B:74:0x0012, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A08() {
        boolean zA00;
        Boolean bool;
        Boolean boolBZU;
        if (this.A0H == null) {
            AtomicInteger atomicIntegerA15 = C18N.A15();
            C1YE c1ye = this.A08;
            c1ye.A02("messaging.suggestedkeyboard.core.combinedexpression.SuggestedComposerExpressionImplementation");
            try {
                try {
                    C4H2 c4h2 = this.A03;
                    if (c4h2 == null || (boolBZU = c4h2.BZU("com.facebook.messaging.suggestedkeyboard.plugins.core.SuggestedkeyboardCoreKillSwitch")) == null) {
                        int i = C1Y5.A00;
                        zA00 = (AbstractC180038dG.A00 != i || (bool = AbstractC180038dG.A01) == null) ? AbstractC180038dG.A00(c1ye, atomicIntegerA15, i) : bool.booleanValue();
                    } else {
                        zA00 = boolBZU.booleanValue();
                    }
                    if (zA00) {
                        Capabilities capabilities = this.A09;
                        AbstractC90674Kz abstractC90674Kz = this.A04;
                        Context context = this.A01;
                        FbUserSession fbUserSession = this.A02;
                        C24750yX.A0G(capabilities, 0);
                        AbstractC93764aE.A0j(1, abstractC90674Kz, context, fbUserSession);
                        if (capabilities.A00(59) || ((C137006bS) abstractC90674Kz.A00(67875)).A03() || C18N.A1X(C1CO.A08(), 36321168327853409L)) {
                            this.A0H = C1Y5.A02;
                        } else {
                            this.A0H = C1Y5.A03;
                        }
                    }
                } catch (Exception e) {
                    this.A0H = C1Y5.A03;
                    throw e;
                }
            } finally {
                C18P.A17(c1ye);
            }
        }
        return this.A0H != C1Y5.A03;
    }

    @Override // p000X.C4ZT
    public ArrayList As3() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "getIcon");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A08()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.combinedexpression.SuggestedComposerExpressionImplementation", "getIcon");
                try {
                    try {
                        arrayListA0u.add(EnumC34131dQ.A73);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.expressiontab.EmojiComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A34);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.avatar.avatartab.composertab.AvatarStickersComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(AnonymousClass701.A00().migIconName);
                C18P.A18(c1ye);
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.expressiontab2.EmojiComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A34);
                C18P.A18(c1ye);
            }
            if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.stickers.core.combinedexpression.StickersComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A7E);
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.avatar.avatartab.composerspec.AvatarStickersComposerTabImplementation", "getIcon");
                arrayListA0u.add(AnonymousClass701.A00().migIconName);
                C18P.A18(c1ye);
            }
            if (A06()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.gif.composer.combinedexpression.GifComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A43);
                C18P.A18(c1ye);
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.combinedexpression.EmojiComposerExpressionImplementation", "getIcon");
                arrayListA0u.add(EnumC34131dQ.A34);
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZT
    public String[] B1f() {
        String[] strArr = this.A0I;
        if (strArr != null) {
            return strArr;
        }
        String[] strArr2 = new String[A00()];
        int i = 0;
        if (A08()) {
            strArr2[0] = "SUGGESTED";
            i = 1;
        }
        if (A05()) {
            strArr2[i] = "EMOJI_POS2";
            i++;
        }
        if (A02()) {
            strArr2[i] = "AVATAR_STICKERS_POS1";
            i++;
        }
        if (A04()) {
            strArr2[i] = "EMOJI_POS3";
            i++;
        }
        if (A07()) {
            strArr2[i] = "STICKERS";
            i++;
        }
        if (A01()) {
            strArr2[i] = "AVATAR_STICKERS_POS2";
            i++;
        }
        if (A06()) {
            strArr2[i] = "GIFS";
            i++;
        }
        if (A03()) {
            strArr2[i] = "EMOJI";
        }
        this.A0I = strArr2;
        return strArr2;
    }

    @Override // p000X.C4ZT
    public ArrayList BHf() {
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "getTabName");
        try {
            ArrayList arrayListA0u = AnonymousClass001.A0u(A00());
            if (A08()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.suggestedkeyboard.core.combinedexpression.SuggestedComposerExpressionImplementation", "getTabName");
                try {
                    try {
                        Context context = this.A01;
                        C24750yX.A0G(context, 0);
                        AbstractC165627oS.A1A(context, arrayListA0u, 2132033659);
                        C18P.A18(c1ye);
                    } finally {
                        C18P.A18(c1ye);
                    }
                } catch (Exception e) {
                    throw e;
                }
            }
            if (A05()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.expressiontab.EmojiComposerExpressionImplementation", "getTabName");
                Context context2 = this.A01;
                C24750yX.A0G(context2, 0);
                AbstractC165627oS.A1A(context2, arrayListA0u, 2132022040);
                C18P.A18(c1ye);
            }
            if (A02()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.avatar.avatartab.composertab.AvatarStickersComposerExpressionImplementation", "getTabName");
                Context context3 = this.A01;
                C24750yX.A0G(context3, 0);
                AbstractC165627oS.A1A(context3, arrayListA0u, 2132019014);
                C18P.A18(c1ye);
            }
            if (A04()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.expressiontab2.EmojiComposerExpressionImplementation", "getTabName");
                Context context4 = this.A01;
                C24750yX.A0G(context4, 0);
                AbstractC165627oS.A1A(context4, arrayListA0u, 2132022040);
                C18P.A18(c1ye);
            }
            if (A07()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.stickers.core.combinedexpression.StickersComposerExpressionImplementation", "getTabName");
                Context context5 = this.A01;
                C24750yX.A0G(context5, 0);
                AbstractC165627oS.A1A(context5, arrayListA0u, 2132033524);
                C18P.A18(c1ye);
            }
            if (A01()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.avatar.avatartab.composerspec.AvatarStickersComposerTabImplementation", "getTabName");
                Context context6 = this.A01;
                C24750yX.A0G(context6, 0);
                AbstractC165627oS.A1A(context6, arrayListA0u, 2132019014);
                C18P.A18(c1ye);
            }
            if (A06()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.gif.composer.combinedexpression.GifComposerExpressionImplementation", "getTabName");
                Context context7 = this.A01;
                C24750yX.A0G(context7, 0);
                AbstractC165627oS.A1A(context7, arrayListA0u, 2132023253);
                C18P.A18(c1ye);
            }
            if (A03()) {
                atomicIntegerA15.getAndIncrement();
                c1ye.A04("messaging.emoji.expression.combinedexpression.EmojiComposerExpressionImplementation", "getTabName");
                Context context8 = this.A01;
                C24750yX.A0G(context8, 0);
                AbstractC165627oS.A1A(context8, arrayListA0u, 2132022040);
            }
            while (arrayListA0u.size() < A00()) {
                arrayListA0u.add(null);
            }
            return arrayListA0u;
        } finally {
            c1ye.A00();
        }
    }

    @Override // p000X.C4ZT
    public void CZA(String str) {
        long j;
        boolean zA0F;
        long j2;
        AtomicInteger atomicIntegerA15 = C18N.A15();
        C1YE c1ye = this.A08;
        c1ye.A05("messaging.composer.expression.ComposerExpressionInterfaceSpec", "onTabSelected");
        try {
            try {
                try {
                    if (str.equals("SUGGESTED") && A08()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.suggestedkeyboard.core.combinedexpression.SuggestedComposerExpressionImplementation", "onTabSelected");
                        EBB ebb = this.A07;
                        C24750yX.A0G(ebb, 0);
                        ebb.BjR("suggested_expression");
                    } else if (str.equals("EMOJI_POS2") && A05()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.emoji.expression.expressiontab.EmojiComposerExpressionImplementation", "onTabSelected");
                        EBB ebb2 = this.A07;
                        C24750yX.A0G(ebb2, 0);
                        ebb2.BjR("emoji");
                    } else if (str.equals("AVATAR_STICKERS_POS1") && A02()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.avatar.avatartab.composertab.AvatarStickersComposerExpressionImplementation", "onTabSelected");
                        EBB ebb3 = this.A07;
                        C24750yX.A0G(ebb3, 0);
                        ebb3.BjR("avatar_stickers_ls");
                    } else if (str.equals("EMOJI_POS3") && A04()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.emoji.expression.expressiontab2.EmojiComposerExpressionImplementation", "onTabSelected");
                        EBB ebb4 = this.A07;
                        C24750yX.A0G(ebb4, 0);
                        ebb4.BjR("emoji");
                    } else if (str.equals("STICKERS") && A07()) {
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.stickers.core.combinedexpression.StickersComposerExpressionImplementation", "onTabSelected");
                        EBB ebb5 = this.A07;
                        Capabilities capabilities = this.A09;
                        C24750yX.A0I(ebb5, capabilities);
                        ebb5.BjR(AbstractC76793hO.A00(43));
                        if (capabilities.A00(149)) {
                            C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
                            ebb5.Bjc(EnumC147206tq.A03);
                            ebb5.Bjc(c146606sq.A03() ? EnumC147206tq.A04 : EnumC147206tq.A05);
                        }
                    } else {
                        if (!str.equals("AVATAR_STICKERS_POS2") || !A01()) {
                            if (str.equals("GIFS") && A06()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.gif.composer.combinedexpression.GifComposerExpressionImplementation", "onTabSelected");
                                try {
                                    try {
                                        EBB ebb6 = this.A07;
                                        C24750yX.A0G(ebb6, 0);
                                        ((C136726b0) ebb6).A00.A0A.A08("gif", C18M.A00(94));
                                        if (zA0F) {
                                            C0CT.A00(j2, 820237276);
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
                                } catch (Exception e) {
                                    throw e;
                                }
                            } else if (str.equals("EMOJI") && A03()) {
                                atomicIntegerA15.getAndIncrement();
                                c1ye.A04("messaging.emoji.expression.combinedexpression.EmojiComposerExpressionImplementation", "onTabSelected");
                                EBB ebb7 = this.A07;
                                C24750yX.A0G(ebb7, 0);
                                ebb7.BjR("emoji");
                            }
                        }
                        atomicIntegerA15.getAndIncrement();
                        c1ye.A04("messaging.avatar.avatartab.composerspec.AvatarStickersComposerTabImplementation", "onTabSelected");
                        EBB ebb8 = this.A07;
                        C24750yX.A0G(ebb8, 0);
                        ebb8.BjR("avatar_stickers_ls");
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
                j = c1ye.A00;
                if (!Systrace.A0F(j)) {
                }
                C0CT.A00(j, 820237276);
                throw th;
            }
        } finally {
            c1ye.A00();
        }
    }
}
