package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.aibot.imagine.model.MsgrGenAiImagineIntentFeature;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.xapp.messaging.composer.cutouts.event.LaunchCutoutStickerFlowEvent;
import com.facebook.xapp.messaging.composer.sticker.event.ActivateStickers;
import com.facebook.xapp.messaging.composer.sticker.event.OpenToStickerPackEvent;
import com.facebook.xapp.messaging.threadview.model.aigenerated.AIGeneratedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.facebook.xapp.messaging.threadview.model.sticker.StickerPackMetadata;
import com.facebook.xapp.messaging.threadview.model.wearablesattribution.WearablesAttributionMessageMetadata;
import com.google.common.collect.ImmutableList;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.7x5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C170127x5 extends C0RQ implements Function0 {
    public final /* synthetic */ C170117x4 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C170127x5(C170117x4 c170117x4) {
        super(0);
        this.this$0 = c170117x4;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x01aa A[PHI: r0 r2
      0x01aa: PHI (r0v18 X.7x4) = (r0v17 X.7x4), (r0v17 X.7x4), (r0v28 X.7x4) binds: [B:17:0x0114, B:19:0x011a, B:21:0x012b] A[DONT_GENERATE, DONT_INLINE]
      0x01aa: PHI (r2v7 com.facebook.messaging.model.threadkey.ThreadKey) = 
      (r2v6 com.facebook.messaging.model.threadkey.ThreadKey)
      (r2v6 com.facebook.messaging.model.threadkey.ThreadKey)
      (r2v12 com.facebook.messaging.model.threadkey.ThreadKey)
     binds: [B:17:0x0114, B:19:0x011a, B:21:0x012b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01ac A[PHI: r8
      0x01ac: PHI (r8v3 X.7x4) = (r8v2 X.7x4), (r8v2 X.7x4), (r8v6 X.7x4) binds: [B:10:0x00a9, B:12:0x00af, B:14:0x00c0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01b0 A[PHI: r6 r8
      0x01b0: PHI (r6v1 com.facebook.messaging.model.threadkey.ThreadKey) = 
      (r6v0 com.facebook.messaging.model.threadkey.ThreadKey)
      (r6v0 com.facebook.messaging.model.threadkey.ThreadKey)
      (r6v9 com.facebook.messaging.model.threadkey.ThreadKey)
     binds: [B:3:0x0073, B:5:0x0079, B:7:0x008a] A[DONT_GENERATE, DONT_INLINE]
      0x01b0: PHI (r8v1 X.7x4) = (r8v0 X.7x4), (r8v0 X.7x4), (r8v7 X.7x4) binds: [B:3:0x0073, B:5:0x0079, B:7:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke() {
        InterfaceC22237AiH interfaceC22237AiH;
        InterfaceC22237AiH interfaceC22237AiH2;
        InterfaceC22237AiH interfaceC22237AiH3;
        C170267xJ c170267xJ;
        InterfaceC22237AiH interfaceC22237AiH4;
        boolean zAc4 = ((MobileConfigUnsafeContext) ((InterfaceC90164Io) new C271818c(131091).get())).Ac4(36323655113855519L);
        AbstractC272018e.A05(68197);
        C170117x4 c170117x4 = this.this$0;
        final C170147x7 c170147x7 = new C170147x7(c170117x4.A02);
        C271918d c271918d = new C271918d(68200);
        C271818c c271818c = new C271818c(68133);
        boolean zA00 = AbstractC31971Xk.A00(c170117x4.A00);
        C143036mS c143036mS = (C143036mS) C273318u.A05(this.this$0.A00, 82658);
        C170117x4 c170117x42 = this.this$0;
        C170157x8 c170157x8 = new C170157x8(c170117x42.A00, c170117x42.A01, c170117x42.A02, c170117x42.A07);
        C170117x4 c170117x43 = this.this$0;
        final Context context = c170117x43.A00;
        final FbUserSession fbUserSession = c170117x43.A02;
        InterfaceC22237AiH interfaceC22237AiH5 = new InterfaceC22237AiH(fbUserSession, context) { // from class: X.7x9
            public final Context A00;
            public final FbUserSession A01;

            {
                this.A00 = context;
                this.A01 = fbUserSession;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ EnumC78663l7 Avx() {
                return null;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ int B2p(Context context2, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                return AbstractC188538ue.A00(context2, this, interfaceC22182AhB, interfaceC164647mX);
            }

            @Override // p000X.InterfaceC22237AiH
            public CharSequence B2u(FbUserSession fbUserSession2, InterfaceC21908AcS interfaceC21908AcS) {
                return C18N.A0t(this.A00, 2132035600);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                C113955Wf c113955Wf;
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if ((interfaceC164647mX instanceof C113955Wf) && (c113955Wf = (C113955Wf) interfaceC164647mX) != null) {
                    c113955Wf.B09(C1295168c.A00);
                    c113955Wf.B09(C1726484l.A00);
                    c113955Wf.B09(C139946gk.A00);
                }
                return false;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ boolean BZD() {
                return false;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ void CF9(FbUserSession fbUserSession2, InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC22237AiH
            public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                C187078r9.A00(c187078r9);
            }
        };
        InterfaceC22237AiH interfaceC22237AiH6 = new InterfaceC22237AiH(fbUserSession, context) { // from class: X.7xA
            public final Context A00;
            public final FbUserSession A01;

            {
                this.A01 = fbUserSession;
                this.A00 = context;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ EnumC78663l7 Avx() {
                return null;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ int B2p(Context context2, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                return AbstractC188538ue.A00(context2, this, interfaceC22182AhB, interfaceC164647mX);
            }

            @Override // p000X.InterfaceC22237AiH
            public CharSequence B2u(FbUserSession fbUserSession2, InterfaceC21908AcS interfaceC21908AcS) {
                return C18N.A0t(this.A00, 2132024918);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
                return (interfaceC164647mX instanceof C5W2) && c186258ph != null && c186258ph.A01 && ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322821890329991L);
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ boolean BZD() {
                return false;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ void CF9(FbUserSession fbUserSession2, InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC22237AiH
            public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                C187078r9.A00(c187078r9);
            }
        };
        final ThreadKey threadKey = c170117x43.A04;
        InterfaceC22237AiH interfaceC22237AiH7 = null;
        if (threadKey.A18() || threadKey.A17()) {
            interfaceC22237AiH = null;
        } else {
            c271818c.get();
            c170117x43 = this.this$0;
            threadKey = c170117x43.A04;
            if (!C51682Qq.A01(C18O.A0g(threadKey))) {
                final Context context2 = c170117x43.A00;
                final C170107x3 c170107x3 = c170117x43.A05;
                final FbUserSession fbUserSession2 = c170117x43.A02;
                final C4H5 c4h5 = c170117x43.A06;
                interfaceC22237AiH = new InterfaceC22237AiH(context2, fbUserSession2, threadKey, c170107x3, c170147x7, c4h5) { // from class: X.7xB
                    public final Context A00;
                    public final FbUserSession A01;
                    public final ThreadKey A02;
                    public final C170107x3 A03;
                    public final C170147x7 A04;
                    public final C4H5 A05;

                    {
                        this.A00 = context2;
                        this.A02 = threadKey;
                        this.A03 = c170107x3;
                        this.A04 = c170147x7;
                        this.A01 = fbUserSession2;
                        this.A05 = c4h5;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ int B2p(Context context3, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                        return AbstractC188538ue.A00(context3, this, interfaceC22182AhB, interfaceC164647mX);
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public CharSequence B2u(FbUserSession fbUserSession3, InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132033458);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                    @Override // p000X.InterfaceC22237AiH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        boolean z;
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (!(interfaceC164647mX instanceof C6EA)) {
                            z = interfaceC164647mX instanceof C113935Wc;
                        }
                        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
                        String str = stickerPackMetadata != null ? stickerPackMetadata.A05 : null;
                        C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
                        if (z && !((AbstractC187088rA) interfaceC164647mX).A0F && str != null && !AbstractC188278uD.A00(str) && !str.equals("2191329907595522") && !str.equals("930215145186465") && !str.equals("1107390527603029") && c186258ph != null && c186258ph.A01) {
                            C170147x7 c170147x72 = this.A04;
                            if (C273418w.A0B(c170147x72.A01).Atr(((C29071Hm) AbstractC29061Hl.A06(c170147x72.A00, 131496)).A00("sticker_first_seen_nux_impression_count"), 0) < 3 && C18N.A1X(C1CO.A03(), 72341598750448928L)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public boolean BZD() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CF9(FbUserSession fbUserSession3, InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(fbUserSession3, 0);
                        C170107x3 c170107x32 = this.A03;
                        Integer num = C0RG.A0C;
                        Integer num2 = C0RG.A01;
                        C2M9 c2m9 = this.A02.A06;
                        C24750yX.A0B(c2m9);
                        c170107x32.A01(c2m9, num, num2);
                        this.A05.ARf(new ActivateStickers(null, true));
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                        C170107x3 c170107x32 = this.A03;
                        Integer num = C0RG.A00;
                        Integer num2 = C0RG.A01;
                        C2M9 c2m9 = this.A02.A06;
                        C24750yX.A0B(c2m9);
                        c170107x32.A02(c2m9, num, num2);
                        C170147x7 c170147x72 = this.A04;
                        C28051Cd c28051CdA00 = ((C29071Hm) AbstractC29061Hl.A06(c170147x72.A00, 131496)).A00("sticker_first_seen_nux_impression_count");
                        C0M4 c0m4 = c170147x72.A01.A00;
                        int iAtr = C18N.A0R(c0m4).Atr(c28051CdA00, 0) + 1;
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.Ck8(c28051CdA00, iAtr);
                        c48cA0U.commit();
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                        C24750yX.A0G(c187078r9, 0);
                        C170147x7 c170147x72 = this.A04;
                        c187078r9.A01(C273418w.A0B(c170147x72.A01).Atr(((C29071Hm) AbstractC29061Hl.A06(c170147x72.A00, 131496)).A00("sticker_first_seen_nux_impression_count"), 0) < 3);
                    }
                };
            }
        }
        if (threadKey.A18() || threadKey.A17()) {
            interfaceC22237AiH2 = null;
        } else {
            c271818c.get();
            c170117x43 = this.this$0;
            final ThreadKey threadKey2 = c170117x43.A04;
            if (!C51682Qq.A01(C18O.A0g(threadKey2))) {
                final Context context3 = c170117x43.A00;
                final C170107x3 c170107x32 = c170117x43.A05;
                final C4H5 c4h52 = c170117x43.A06;
                final FbUserSession fbUserSession3 = c170117x43.A02;
                interfaceC22237AiH2 = new InterfaceC22237AiH(context3, fbUserSession3, threadKey2, c170107x32, c170147x7, c4h52) { // from class: X.7xC
                    public final Context A00;
                    public final FbUserSession A01;
                    public final ThreadKey A02;
                    public final C170107x3 A03;
                    public final C170147x7 A04;
                    public final C4H5 A05;

                    {
                        this.A00 = context3;
                        this.A02 = threadKey2;
                        this.A03 = c170107x32;
                        this.A05 = c4h52;
                        this.A04 = c170147x7;
                        this.A01 = fbUserSession3;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ EnumC78663l7 Avx() {
                        return null;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ int B2p(Context context4, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                        return AbstractC188538ue.A00(context4, this, interfaceC22182AhB, interfaceC164647mX);
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public CharSequence B2u(FbUserSession fbUserSession4, InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132033457);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
                    @Override // p000X.InterfaceC22237AiH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        boolean z;
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                        if (!(interfaceC164647mX instanceof C6EA)) {
                            z = interfaceC164647mX instanceof C113935Wc;
                        }
                        StickerPackMetadata stickerPackMetadata = (StickerPackMetadata) interfaceC164647mX.B09(C5WU.A00);
                        String str = stickerPackMetadata != null ? stickerPackMetadata.A05 : null;
                        C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
                        return (!z || c186258ph == null || !c186258ph.A01 || str == null || AbstractC188278uD.A00(str) || str.equals("2191329907595522") || str.equals("930215145186465") || str.equals("1107390527603029") || ((AbstractC187088rA) interfaceC164647mX).A0F || !C18N.A1X(C1CO.A03(), 72341598750514465L)) ? false : true;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public boolean BZD() {
                        return true;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CF9(FbUserSession fbUserSession4, InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0I(fbUserSession4, interfaceC21908AcS);
                        C170107x3 c170107x33 = this.A03;
                        Integer num = C0RG.A01;
                        C2M9 c2m9 = this.A02.A06;
                        C24750yX.A0B(c2m9);
                        c170107x33.A01(c2m9, num, num);
                        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
                        this.A05.ARf(new OpenToStickerPackEvent(null, null, null, stickerPackMetadataA0r != null ? stickerPackMetadataA0r.A05 : null));
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                        String str;
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        C170107x3 c170107x33 = this.A03;
                        Integer num = C0RG.A00;
                        Integer num2 = C0RG.A01;
                        C2M9 c2m9 = this.A02.A06;
                        C24750yX.A0B(c2m9);
                        c170107x33.A02(c2m9, num, num2);
                        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
                        if (stickerPackMetadataA0r == null || (str = stickerPackMetadataA0r.A05) == null) {
                            return;
                        }
                        C170147x7 c170147x72 = this.A04;
                        C28051Cd c28051CdA0K = C18O.A0K(C1DM.A4m, str);
                        C0M4 c0m4 = c170147x72.A01.A00;
                        int iAtr = C18N.A0R(c0m4).Atr(c28051CdA0K, 0) + 1;
                        C48c c48cA0U = C18P.A0U(c0m4);
                        c48cA0U.Ck8(c28051CdA0K, iAtr);
                        c48cA0U.commit();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
                    /* JADX WARN: Type inference failed for: r3v0, types: [boolean] */
                    @Override // p000X.InterfaceC22237AiH
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                        boolean z;
                        String str;
                        ?? A0Q = C24750yX.A0Q(0, c187078r9, interfaceC21908AcS);
                        StickerPackMetadata stickerPackMetadataA0r = AbstractC165637oT.A0r(interfaceC21908AcS);
                        if (stickerPackMetadataA0r == null || (str = stickerPackMetadataA0r.A05) == null) {
                            z = false;
                        } else {
                            z = true;
                            if (C273418w.A0B(this.A04.A01).Atr(C18O.A0K(C1DM.A4m, str), 0) >= A0Q) {
                            }
                        }
                        c187078r9.A01(z);
                    }
                };
            }
        }
        final FbUserSession fbUserSession4 = c170117x43.A02;
        final Context context4 = c170117x43.A00;
        InterfaceC22237AiH interfaceC22237AiH8 = new InterfaceC22237AiH(fbUserSession4, context4) { // from class: X.7xD
            public final Context A00;
            public final FbUserSession A01;
            public final C170217xE A02;

            {
                this.A01 = fbUserSession4;
                this.A00 = context4;
                this.A02 = (C170217xE) C1C7.A02(null, fbUserSession4, 68562);
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ EnumC78663l7 Avx() {
                return null;
            }

            @Override // p000X.InterfaceC22237AiH
            public int B2p(Context context5, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                AbstractC93754aD.A1K(context5, interfaceC22182AhB);
                return interfaceC22182AhB.B2n(context5);
            }

            @Override // p000X.InterfaceC22237AiH
            public CharSequence B2u(FbUserSession fbUserSession5, InterfaceC21908AcS interfaceC21908AcS) {
                int i;
                String strA0t;
                String strA0t2;
                C24750yX.A0G(interfaceC21908AcS, 1);
                C170217xE c170217xE = this.A02;
                Context context5 = this.A00;
                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WM.A00);
                if (wearablesAttributionMessageMetadata != null) {
                    C193859Dd c193859DdA00 = c170217xE.A00.A00(wearablesAttributionMessageMetadata);
                    if (!wearablesAttributionMessageMetadata.A02) {
                        if (c193859DdA00 != null && (strA0t = c193859DdA00.A0t(1618645916)) != null) {
                            return strA0t;
                        }
                        i = 2132024981;
                    } else {
                        if (c193859DdA00 != null && (strA0t2 = c193859DdA00.A0t(-1387574817)) != null) {
                            return strA0t2;
                        }
                        i = 2132032907;
                    }
                } else {
                    i = 2132024981;
                }
                return C18N.A0t(context5, i);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                return ((AbstractC187088rA) ((C131016Ek) interfaceC21908AcS).A00).B09(C5WM.A00) != null && C18N.A1X(C1CO.A03(), 72343050449397196L);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BZD() {
                return true;
            }

            @Override // p000X.InterfaceC22237AiH
            public void CF9(FbUserSession fbUserSession5, InterfaceC21908AcS interfaceC21908AcS) {
                String str;
                Photo photoA03;
                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata;
                String str2;
                C193859Dd c193859DdA00;
                String strA0t;
                boolean zA0U = C24750yX.A0U(fbUserSession5, interfaceC21908AcS);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (!(interfaceC164647mX instanceof C113945We)) {
                    str = "";
                    if (!(interfaceC164647mX instanceof C5WZ) || (photoA03 = AbstractC187088rA.A03(interfaceC164647mX, zA0U ? 1 : 0)) == null || (str = photoA03.A0D) == null) {
                    }
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mX;
                    QSj.A01(EnumC52201Pfj.A05, str, abstractC187088rA.A08, abstractC187088rA.A05.A06, zA0U);
                    C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                    C170217xE c170217xE = this.A02;
                    Context context5 = this.A00;
                    wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) interfaceC164647mX.B09(C5WM.A00);
                    str2 = "https://www.meta.com/ai-glasses/shop-all/?utm_source=messenger&utm_medium=growth&utm_campaign=thread_message";
                    if (wearablesAttributionMessageMetadata != null && (c193859DdA00 = c170217xE.A00.A00(wearablesAttributionMessageMetadata)) != null && (strA0t = c193859DdA00.A0t(-344955738)) != null && strA0t.length() > 0) {
                        str2 = strA0t;
                    }
                    c187228rQA0c.A04(context5, AbstractC93734aB.A0F(str2), fbUserSession5, EnumC93794aH.A17);
                }
                str = ((C113945We) interfaceC164647mX).A00.A0G;
                String str3 = str;
                AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mX;
                QSj.A01(EnumC52201Pfj.A05, str3, abstractC187088rA2.A08, abstractC187088rA2.A05.A06, zA0U);
                C187228rQ c187228rQA0c2 = AbstractC165627oS.A0c();
                C170217xE c170217xE2 = this.A02;
                Context context52 = this.A00;
                wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) interfaceC164647mX.B09(C5WM.A00);
                str2 = "https://www.meta.com/ai-glasses/shop-all/?utm_source=messenger&utm_medium=growth&utm_campaign=thread_message";
                if (wearablesAttributionMessageMetadata != null) {
                    str2 = strA0t;
                }
                c187228rQA0c2.A04(context52, AbstractC93734aB.A0F(str2), fbUserSession5, EnumC93794aH.A17);
            }

            @Override // p000X.InterfaceC22237AiH
            public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                Photo photoA03;
                String str;
                InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
                String str2 = "";
                if (!(interfaceC164647mXA0f instanceof C113945We)) {
                    if ((interfaceC164647mXA0f instanceof C5WZ) && (photoA03 = AbstractC187088rA.A03(interfaceC164647mXA0f, 0)) != null) {
                        str = photoA03.A0D;
                    }
                    AbstractC187088rA abstractC187088rA = (AbstractC187088rA) interfaceC164647mXA0f;
                    QSj.A00(EnumC52201Pfj.A05, str2, abstractC187088rA.A08, abstractC187088rA.A05.A06);
                }
                str = ((C113945We) interfaceC164647mXA0f).A00.A0G;
                if (str != null) {
                    str2 = str;
                }
                AbstractC187088rA abstractC187088rA2 = (AbstractC187088rA) interfaceC164647mXA0f;
                QSj.A00(EnumC52201Pfj.A05, str2, abstractC187088rA2.A08, abstractC187088rA2.A05.A06);
            }

            @Override // p000X.InterfaceC22237AiH
            public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                boolean zA0Q = C24750yX.A0Q(0, c187078r9, interfaceC21908AcS);
                WearablesAttributionMessageMetadata wearablesAttributionMessageMetadata = (WearablesAttributionMessageMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C5WM.A00);
                if (wearablesAttributionMessageMetadata == null) {
                    c187078r9.A01(false);
                    return;
                }
                C170227xF c170227xF = this.A02.A00;
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(new C187238rR(c187078r9, 46));
                ReentrantReadWriteLock.ReadLock lock = c170227xF.A01.readLock();
                lock.lock();
                try {
                    Integer num = c170227xF.A04;
                    lock.unlock();
                    int iIntValue = num.intValue();
                    if (iIntValue == 0 || iIntValue == 3) {
                        c170227xF.A00.add(weakReferenceA1C);
                        c170227xF.A01();
                    } else {
                        if (iIntValue == zA0Q) {
                            c170227xF.A00.add(weakReferenceA1C);
                            return;
                        }
                        if (iIntValue != 2) {
                            throw C18N.A16();
                        }
                        C193859Dd c193859DdA00 = c170227xF.A00(wearablesAttributionMessageMetadata);
                        Function1 function1 = (Function1) weakReferenceA1C.get();
                        if (function1 != null) {
                            AbstractC165617oR.A1Z(function1, c193859DdA00 != null);
                        }
                    }
                } catch (Throwable th) {
                    lock.unlock();
                    throw th;
                }
            }
        };
        C170117x4 c170117x44 = this.this$0;
        final FbUserSession fbUserSession5 = c170117x44.A02;
        final Context context5 = c170117x44.A00;
        final ThreadKey threadKey3 = c170117x44.A04;
        final C4H5 c4h53 = c170117x44.A06;
        final C146696sz c146696sz = (C146696sz) c271918d.get();
        InterfaceC22237AiH interfaceC22237AiH9 = new InterfaceC22237AiH(context5, fbUserSession5, threadKey3, c146696sz, c4h53) { // from class: X.7xG
            public final Context A00;
            public final FbUserSession A01;
            public final ThreadKey A02;
            public final C146696sz A03;
            public final C4H5 A04;

            {
                C24750yX.A0G(c146696sz, 5);
                this.A01 = fbUserSession5;
                this.A00 = context5;
                this.A02 = threadKey3;
                this.A04 = c4h53;
                this.A03 = c146696sz;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ EnumC78663l7 Avx() {
                return null;
            }

            @Override // p000X.InterfaceC22237AiH
            public /* synthetic */ int B2p(Context context6, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                return AbstractC188538ue.A00(context6, this, interfaceC22182AhB, interfaceC164647mX);
            }

            @Override // p000X.InterfaceC22237AiH
            public CharSequence B2u(FbUserSession fbUserSession6, InterfaceC21908AcS interfaceC21908AcS) {
                return C18N.A0t(this.A00, 2132033459);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                C6EA c6ea;
                Photo photo;
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                Integer num = null;
                if ((interfaceC164647mX instanceof C6EA) && (c6ea = (C6EA) interfaceC164647mX) != null && (photo = c6ea.A00) != null) {
                    num = photo.A0C;
                }
                boolean z = num == C0RG.A01;
                C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
                return z && c186258ph != null && c186258ph.A01 && C18N.A1X(C1CO.A08(), 36324170509866332L);
            }

            @Override // p000X.InterfaceC22237AiH
            public boolean BZD() {
                return true;
            }

            @Override // p000X.InterfaceC22237AiH
            public void CF9(FbUserSession fbUserSession6, InterfaceC21908AcS interfaceC21908AcS) {
                C4H5 c4h54 = this.A04;
                ThreadKey threadKey4 = this.A02;
                LaunchCutoutStickerFlowEvent launchCutoutStickerFlowEvent = new LaunchCutoutStickerFlowEvent();
                launchCutoutStickerFlowEvent.A00 = threadKey4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h54.ARf(launchCutoutStickerFlowEvent);
            }

            @Override // p000X.InterfaceC22237AiH
            public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                C146696sz.A00(this.A03, "cutout_sticker_mustache_nux_impression_count");
            }

            @Override // p000X.InterfaceC22237AiH
            public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                C24750yX.A0G(c187078r9, 0);
                c187078r9.A01(C146696sz.A01(this.A03, "cutout_sticker_mustache_nux_impression_count", 3));
            }
        };
        C170117x4 c170117x45 = this.this$0;
        C21388AKo c21388AKo = new C21388AKo(c170117x45.A02, c170117x45.A00);
        ThreadKey threadKey4 = c170117x45.A04;
        if (threadKey4.A1D() || threadKey4.A18()) {
            interfaceC22237AiH3 = null;
        } else {
            c271818c.get();
            c170117x45 = this.this$0;
            threadKey4 = c170117x45.A04;
            if (!C51682Qq.A01(C18O.A0g(threadKey4))) {
                final FbUserSession fbUserSession6 = c170117x45.A02;
                final EnumC78663l7 enumC78663l7 = EnumC78663l7.A0g;
                final Context context6 = c170117x45.A00;
                interfaceC22237AiH3 = new InterfaceC22237AiH(context6, fbUserSession6, enumC78663l7) { // from class: X.7xH
                    public final Context A00;
                    public final FbUserSession A01;
                    public final EnumC78663l7 A02;

                    {
                        this.A01 = fbUserSession6;
                        this.A02 = enumC78663l7;
                        this.A00 = context6;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public EnumC78663l7 Avx() {
                        return this.A02;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ int B2p(Context context7, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                        return AbstractC188538ue.A00(context7, this, interfaceC22182AhB, interfaceC164647mX);
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public CharSequence B2u(FbUserSession fbUserSession7, InterfaceC21908AcS interfaceC21908AcS) {
                        return C18N.A0t(this.A00, 2132021811);
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                        C24750yX.A0G(interfaceC21908AcS, 0);
                        C131016Ek c131016Ek = (C131016Ek) interfaceC21908AcS;
                        InterfaceC164647mX interfaceC164647mX = c131016Ek.A00;
                        C186258ph c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00);
                        InterfaceC118405he interfaceC118405heB09 = interfaceC164647mX.B09(C69P.A00);
                        C142666lp c142666lp = (C142666lp) interfaceC164647mX.B09(C130086Ah.A00);
                        if (c142666lp == null || !c142666lp.A00) {
                            AnonymousClass731 anonymousClass731 = new AnonymousClass731();
                            if (c186258ph != null && c186258ph.A00 && c186258ph.A01 && interfaceC118405heB09 == null && !c131016Ek.A01.A04 && !anonymousClass731.A01(interfaceC164647mX, 0)) {
                                return true;
                            }
                        }
                        return false;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ boolean BZD() {
                        return false;
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ void CF9(FbUserSession fbUserSession7, InterfaceC21908AcS interfaceC21908AcS) {
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public /* synthetic */ void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                    }

                    @Override // p000X.InterfaceC22237AiH
                    public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                        C24750yX.A0G(c187078r9, 0);
                        C273318u.A05(this.A00, 66481);
                        ((C2S9) C1C7.A02(null, this.A01, 65705)).A05(new C187358rd(c187078r9, 17), "msg_double_tap_to_like", 0);
                    }
                };
            }
        }
        C21387AKn c21387AKn = zAc4 ? new C21387AKn(c170117x45.A00) : null;
        C170257xI c170257xI = new C170257xI(c170117x45.A00, c170117x45.A02, c143036mS, threadKey4, c170117x45.A06, c170117x45.A08);
        if (zA00) {
            c170267xJ = null;
        } else {
            C170117x4 c170117x46 = this.this$0;
            c170267xJ = new C170267xJ(c170117x46.A00, c170117x46.A02, c170117x46.A04, c170117x46.A06);
        }
        if (zA00) {
            interfaceC22237AiH4 = null;
        } else {
            C170117x4 c170117x47 = this.this$0;
            final Context context7 = c170117x47.A00;
            final FbUserSession fbUserSession7 = c170117x47.A02;
            final ThreadKey threadKey5 = c170117x47.A04;
            final AbstractC90674Kz abstractC90674Kz = c170117x47.A03;
            interfaceC22237AiH4 = new InterfaceC22237AiH(context7, fbUserSession7, abstractC90674Kz, threadKey5) { // from class: X.7xK
                public final Context A00;
                public final FbUserSession A01;
                public final AbstractC90674Kz A02;
                public final ThreadKey A03;
                public volatile UUID A04;

                {
                    this.A00 = context7;
                    this.A01 = fbUserSession7;
                    this.A03 = threadKey5;
                    this.A02 = abstractC90674Kz;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ EnumC78663l7 Avx() {
                    return null;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ int B2p(Context context8, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                    return AbstractC188538ue.A00(context8, this, interfaceC22182AhB, interfaceC164647mX);
                }

                @Override // p000X.InterfaceC22237AiH
                public CharSequence B2u(FbUserSession fbUserSession8, InterfaceC21908AcS interfaceC21908AcS) {
                    return C18N.A0t(this.A00, 2132021952);
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:12:0x0068  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x0096  */
                @Override // p000X.InterfaceC22237AiH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                    C186258ph c186258ph;
                    C24750yX.A0G(interfaceC21908AcS, 0);
                    C271818c c271818c2 = new C271818c(67762);
                    C271818c c271818c3 = new C271818c(67779);
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    if (!C9z7.A01(interfaceC164647mX)) {
                        if (this.A04 == null) {
                            C45401z8 c45401z8 = (C45401z8) c271818c3.get();
                            c271818c2.get();
                            boolean z = false;
                            if (C45401z8.A00(c45401z8, "edit_with_ai_sender_nux_mustache_impression_count") < ((int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36606109344210816L))) {
                                long jA01 = C45401z8.A01(c45401z8, "edit_with_ai_sender_nux_mustache_last_impression_time");
                                if (((C0Js) c45401z8.A01.A00.get()).now() - jA01 > 86400000 || jA01 == 0) {
                                    z = true;
                                }
                            }
                            if (this.A04 == null) {
                                this.A04 = ((C6XG) this.A02.A00(68549)).A00;
                            }
                            if (interfaceC164647mX instanceof C5WZ) {
                                ImmutableList immutableList = ((C5WZ) interfaceC164647mX).A01;
                                if (immutableList.size() == 1) {
                                    boolean z2 = ((Photo) immutableList.get(0)).A0K ? false : true;
                                    if (((AbstractC187088rA) interfaceC164647mX).A0F && z2 && (c186258ph = (C186258ph) interfaceC164647mX.B09(C131106Et.A00)) != null && c186258ph.A00 && !C169917wk.A00(interfaceC21908AcS) && !C6EI.A0C(interfaceC164647mX) && z) {
                                        c271818c2.get();
                                        if (this.A03.A1R() && C18N.A1X(C1CO.A08(), 36324634367579931L)) {
                                            return true;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return false;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ boolean BZD() {
                    return false;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ void CF9(FbUserSession fbUserSession8, InterfaceC21908AcS interfaceC21908AcS) {
                }

                @Override // p000X.InterfaceC22237AiH
                public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                    C45401z8.A09((C45401z8) C272118f.A01(67779), "edit_with_ai_sender_nux_mustache_impression_count", "edit_with_ai_sender_nux_mustache_last_impression_time");
                    C2J8 c2j8A10 = AbstractC165627oS.A10();
                    ThreadKey threadKey6 = this.A03;
                    Boolean boolValueOf = Boolean.valueOf(threadKey6.A15());
                    C2J8.A0B(C2ON.A0s, C2J9.A00(threadKey6), c2j8A10, boolValueOf, "meta_ai_tap_and_hold_edit_with_ai_mustache_text", C18O.A0g(threadKey6), 1, 8);
                }

                @Override // p000X.InterfaceC22237AiH
                public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                    C187078r9.A00(c187078r9);
                }
            };
            C170117x4 c170117x48 = this.this$0;
            final Context context8 = c170117x48.A00;
            final FbUserSession fbUserSession8 = c170117x48.A02;
            final ThreadKey threadKey6 = c170117x48.A04;
            interfaceC22237AiH7 = new InterfaceC22237AiH(context8, fbUserSession8, threadKey6) { // from class: X.7xL
                public final FbUserSession A00;
                public final Context A01;
                public final ThreadKey A02;

                {
                    this.A01 = context8;
                    this.A00 = fbUserSession8;
                    this.A02 = threadKey6;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ EnumC78663l7 Avx() {
                    return null;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ int B2p(Context context9, InterfaceC22182AhB interfaceC22182AhB, InterfaceC164647mX interfaceC164647mX) {
                    return AbstractC188538ue.A00(context9, this, interfaceC22182AhB, interfaceC164647mX);
                }

                @Override // p000X.InterfaceC22237AiH
                public CharSequence B2u(FbUserSession fbUserSession9, InterfaceC21908AcS interfaceC21908AcS) {
                    C24750yX.A0G(fbUserSession9, 0);
                    Context context9 = this.A01;
                    return GQ1.A00.A01(context9, AbstractC165627oS.A0o(C273318u.A01(context9, 66203)), C18O.A0l(C1CO.A03(), context9.getString(2132019624), 1225827955981550115L), " ", C0RG.A0N, C18O.A0l(C1CO.A03(), context9.getString(2132019623), 1225827955981877796L), C18O.A0l(C1CO.A03(), context9.getString(2132019622), 1225827955981943333L));
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
                @Override // p000X.InterfaceC22237AiH
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public boolean BVO(InterfaceC21908AcS interfaceC21908AcS) {
                    boolean z;
                    List list;
                    List list2;
                    C24750yX.A0G(interfaceC21908AcS, 0);
                    Object objA01 = C272118f.A01(67762);
                    C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                    boolean zA0g = C34781ei.A0g(this.A00, this.A02);
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    boolean zA09 = C6EI.A09(interfaceC164647mX);
                    C24750yX.A0G(objA01, 0);
                    C24750yX.A0G(c45401z8, 1);
                    boolean z2 = C45401z8.A00(c45401z8, "c50_imagine_contextual_mustache_impression_count") < ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72624976397862638L));
                    boolean zA0M = c45401z8.A0M((float) ((MobileConfigUnsafeContext) C1CO.A03()).AkJ(73187926351216962L));
                    boolean zAc42 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343501421225970L);
                    if ((z2 && zA0M) || zAc42) {
                        BotResponseMetadata botResponseMetadata = (BotResponseMetadata) interfaceC164647mX.B09(C1299469t.A00);
                        EnumC142706lu enumC142706lu = botResponseMetadata != null ? botResponseMetadata.A00 : null;
                        AIGeneratedMetadata aIGeneratedMetadata = (AIGeneratedMetadata) interfaceC164647mX.B09(C5WY.A00);
                        if (((aIGeneratedMetadata != null && (((list = aIGeneratedMetadata.A01) != null && (list.contains(MsgrGenAiImagineIntentFeature.A03.value) || list.contains(MsgrGenAiImagineIntentFeature.A02.value))) || ((list2 = aIGeneratedMetadata.A00) != null && list2.contains("IMAGINE")))) || enumC142706lu == EnumC142706lu.MEMU || enumC142706lu == EnumC142706lu.IMAGINE || enumC142706lu == EnumC142706lu.IMAGINE_RESTYLE) && !zA09) {
                            z = true;
                            if (!C6EI.A0F(interfaceC164647mX)) {
                            }
                        }
                    } else {
                        z = false;
                    }
                    return zA0g && z;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ boolean BZD() {
                    return false;
                }

                @Override // p000X.InterfaceC22237AiH
                public /* synthetic */ void CF9(FbUserSession fbUserSession9, InterfaceC21908AcS interfaceC21908AcS) {
                }

                @Override // p000X.InterfaceC22237AiH
                public void CFA(InterfaceC21908AcS interfaceC21908AcS) {
                    C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                    C2J8 c2j8A10 = AbstractC165627oS.A10();
                    c45401z8.A0B();
                    c2j8A10.A0k(this.A02);
                }

                @Override // p000X.InterfaceC22237AiH
                public void CmT(InterfaceC21908AcS interfaceC21908AcS, C187078r9 c187078r9) {
                    C187078r9.A00(c187078r9);
                }
            };
        }
        return new C170297xM(c170157x8, interfaceC22237AiH5, interfaceC22237AiH6, interfaceC22237AiH, interfaceC22237AiH2, interfaceC22237AiH8, interfaceC22237AiH9, c21388AKo, interfaceC22237AiH3, c21387AKn, c170257xI, c170267xJ, interfaceC22237AiH4, interfaceC22237AiH7);
    }
}
