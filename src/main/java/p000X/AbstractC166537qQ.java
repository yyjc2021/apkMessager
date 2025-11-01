package p000X;

import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.xapp.messaging.composer.aibot.event.AddAiBotCommandsWithNux;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchMemuOnboardingOrMimicry;
import com.facebook.xapp.messaging.composer.aibot.event.LaunchMemuRetakePhotosEvent;
import com.facebook.xapp.messaging.composer.text.event.ClearTextEvent;
import com.facebook.xapp.messaging.composer.text.event.InsertTextEvent;
import com.facebook.xapp.messaging.threadview.model.aibotforwarded.AiForwardedMetadata;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.InlineEntityMetadata;
import com.facebook.xapp.messaging.threadview.model.inlineentity.aibot.getinfo.AiBotGetInfoEntity;
import java.util.BitSet;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.7qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC166537qQ {
    public static final void A00(C140626hx c140626hx, boolean z) {
        final ThreadKey threadKeyBIw = c140626hx.BIw();
        final C4H5 c4h5Adn = c140626hx.Adn();
        final FbUserSession fbUserSessionAo4 = c140626hx.Ao4();
        InterfaceC90084Ig interfaceC90084IgAr1 = c140626hx.Ar1();
        final Context contextAZ5 = c140626hx.AZ5();
        InterfaceC875945w interfaceC875945wAmx = c140626hx.Amx();
        C24750yX.A0G(threadKeyBIw, 1);
        C24750yX.A0G(c4h5Adn, 2);
        C24750yX.A0G(fbUserSessionAo4, 3);
        C24750yX.A0G(interfaceC90084IgAr1, 4);
        C24750yX.A0G(contextAZ5, 5);
        C24750yX.A0G(interfaceC875945wAmx, 6);
        C271818c c271818c = new C271818c(67762);
        C271818c c271818c2 = new C271818c(67779);
        C271918d c271918d = new C271918d(69308);
        C271818c c271818c3 = new C271818c(67656);
        C271818c c271818c4 = new C271818c(67766);
        Integer num = C1C7.A00;
        C29931Lm c29931Lm = new C29931Lm(fbUserSessionAo4, 69469);
        C271918d c271918d2 = new C271918d(contextAZ5, 82658);
        final C62082rd c62082rdAo0 = c140626hx.Ao0();
        InterfaceC30162EAw interfaceC30162EAw = new InterfaceC30162EAw(contextAZ5, c62082rdAo0) { // from class: X.7qS
            public final Context A00;
            public final Fragment A01;

            {
                C24750yX.A0G(c62082rdAo0, 2);
                this.A00 = contextAZ5;
                this.A01 = c62082rdAo0;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132032972;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                BotResponseMetadata botResponseMetadata = (BotResponseMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C1299469t.A00);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                C1BN.A06(interfaceC90234Iy);
                return (botResponseMetadata == null || botResponseMetadata.A0F == null || !C18N.A1X(C1CO.A03(), 72340662447642302L)) ? false : true;
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                Context context = this.A00;
                HXU.A00(context);
                BotResponseMetadata botResponseMetadataA0e = AbstractC165617oR.A0e(((C131016Ek) interfaceC21908AcS).A00);
                if (botResponseMetadataA0e != null) {
                    String str = botResponseMetadataA0e.A0F;
                    String str2 = botResponseMetadataA0e.A0H;
                    if (str == null || str2 == null) {
                        return;
                    }
                    MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(C273318u.A01(context, 66203));
                    LD7 ld7A00 = LGQ.A00(this.A01, (C47653Mly) AbstractC272018e.A05(66311), migColorSchemeA0o, null, null, 24);
                    HashMap mapA0w = AnonymousClass001.A0w();
                    HashMap mapA0w2 = AnonymousClass001.A0w();
                    BitSet bitSetA1D = AbstractC93734aB.A1D(2);
                    mapA0w.put(TraceFieldType.Uri, str);
                    bitSetA1D.set(1);
                    mapA0w.put("persona_id", str2);
                    bitSetA1D.set(0);
                    AOZ aoz = new AOZ();
                    if (bitSetA1D.nextClearBit(0) < 2) {
                        throw AnonymousClass001.A0P("Missing Required Props");
                    }
                    AbstractC165637oT.A0s(aoz, "com.bloks.www.bloks.groups.ugc.sharing_comment.nux_async_controller", mapA0w, mapA0w2).A00(context, ld7A00);
                }
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        C166597qW c166597qW = new C166597qW(contextAZ5, fbUserSessionAo4, (C34781ei) c271818c.get(), (C45401z8) c271818c2.get(), threadKeyBIw, (C2J8) c271918d.get());
        final C45401z8 c45401z8 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei = (C34781ei) c271818c.get();
        final C2J8 c2j8 = (C2J8) c271918d.get();
        InterfaceC30162EAw interfaceC30162EAw2 = new InterfaceC30162EAw(fbUserSessionAo4, c34781ei, c45401z8, threadKeyBIw, c2j8, c4h5Adn) { // from class: X.7qX
            public final C4H5 A00;
            public final FbUserSession A01;
            public final C34781ei A02;
            public final C45401z8 A03;
            public final ThreadKey A04;
            public final C2J8 A05;

            {
                C24750yX.A0G(c45401z8, 3);
                C24750yX.A0G(c34781ei, 4);
                C24750yX.A0G(c2j8, 5);
                this.A01 = fbUserSessionAo4;
                this.A04 = threadKeyBIw;
                this.A03 = c45401z8;
                this.A02 = c34781ei;
                this.A05 = c2j8;
                this.A00 = c4h5Adn;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132018232;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if ((!C6EI.A0E(interfaceC164647mX) && !C118395hd.A03(interfaceC164647mX)) || this.A04.A16() || C34781ei.A01().A00() != C0RG.A01 || ((AbstractC187088rA) interfaceC164647mX).A0F) {
                    return false;
                }
                C45401z8 c45401z82 = this.A03;
                return !c45401z82.A0L() && C34781ei.A0L() && C45401z8.A00(c45401z82, "ai_bot_try_memu_mustache_batched_impression_count") < C18N.A08(C1CO.A08(), 36602527351445793L);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                C2J8 c2j82 = this.A05;
                ThreadKey threadKey = this.A04;
                C2J8.A0K(C2J9.A00(threadKey), c2j82, AbstractC165647oU.A0W(threadKey), "memu_mustache");
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C4H5 c4h5 = this.A00;
                C24750yX.A0G(interfaceC164647mX, 0);
                LaunchMemuOnboardingOrMimicry launchMemuOnboardingOrMimicry = new LaunchMemuOnboardingOrMimicry();
                launchMemuOnboardingOrMimicry.A00 = interfaceC164647mX;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(launchMemuOnboardingOrMimicry);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(fbUserSession, 0);
                this.A05.A0q(this.A04);
                C45401z8.A09(this.A03, "ai_bot_try_memu_mustache_batched_impression_count", "ai_bot_try_memu_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z82 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei2 = (C34781ei) c271818c.get();
        final C2J8 c2j82 = (C2J8) c271918d.get();
        InterfaceC30162EAw interfaceC30162EAw3 = new InterfaceC30162EAw(contextAZ5, fbUserSessionAo4, c34781ei2, c45401z82, threadKeyBIw, c2j82, c4h5Adn) { // from class: X.7qY
            public final Context A00;
            public final FbUserSession A01;
            public final C34781ei A02;
            public final C45401z8 A03;
            public final ThreadKey A04;
            public final C2J8 A05;
            public final C4H5 A06;

            {
                C24750yX.A0G(c45401z82, 3);
                C24750yX.A0G(c34781ei2, 4);
                C24750yX.A0G(c2j82, 5);
                this.A01 = fbUserSessionAo4;
                this.A04 = threadKeyBIw;
                this.A03 = c45401z82;
                this.A02 = c34781ei2;
                this.A05 = c2j82;
                this.A06 = c4h5Adn;
                this.A00 = contextAZ5;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132018230;
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x002d  */
            @Override // p000X.InterfaceC30162EAw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                boolean z2;
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (!C6EI.A0A(interfaceC164647mX) || C6EI.A01(interfaceC164647mX) != EnumC142706lu.IMAGINE) {
                    String string = C6HJ.IMAGINE.toString();
                    List listA00 = C118395hd.A00(interfaceC164647mX);
                    z2 = C24750yX.areEqual(string, listA00 != null ? AbstractC12100Xa.A0V(listA00) : null);
                }
                if (AbstractC31971Xk.A00(this.A00) || !z2) {
                    return false;
                }
                ThreadKey threadKey = this.A04;
                if (threadKey.A16() || threadKey.A1J() || C34781ei.A01().A00() != C0RG.A01 || ((AbstractC187088rA) interfaceC164647mX).A0F) {
                    return false;
                }
                C45401z8 c45401z83 = this.A03;
                return !C45401z8.A03(c45401z83).Ac7(C45401z8.A05(c45401z83).A00("ai_bot_has_created_with_imagine"), false) && C34781ei.A0Q() && C45401z8.A00(c45401z83, "ai_bot_try_imagine_create_mustache_batched_impression_count") < C18N.A08(C1CO.A08(), 36602527351707939L);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                C2J8 c2j83 = this.A05;
                ThreadKey threadKey = this.A04;
                C2J8.A0K(C2J9.A00(threadKey), c2j83, AbstractC165647oU.A0W(threadKey), C18M.A00(389));
                this.A06.ARf(AbstractC26581Cg6.A00(CKZ.A0J, null));
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                this.A05.A0p(this.A04);
                C45401z8 c45401z83 = this.A03;
                C1BN.A09();
                C45401z8.A09(c45401z83, "ai_bot_try_imagine_create_mustache_batched_impression_count", "ai_bot_try_imagine_create_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z83 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei3 = (C34781ei) c271818c.get();
        final C2J8 c2j83 = (C2J8) c271918d.get();
        InterfaceC30162EAw interfaceC30162EAw4 = new InterfaceC30162EAw(contextAZ5, fbUserSessionAo4, c34781ei3, c45401z83, threadKeyBIw, c2j83, c4h5Adn) { // from class: X.7qZ
            public final Context A00;
            public final FbUserSession A01;
            public final C34781ei A02;
            public final C45401z8 A03;
            public final ThreadKey A04;
            public final C2J8 A05;
            public final C4H5 A06;

            {
                C24750yX.A0G(c45401z83, 3);
                C24750yX.A0G(c34781ei3, 4);
                C24750yX.A0G(c2j83, 5);
                this.A01 = fbUserSessionAo4;
                this.A04 = threadKeyBIw;
                this.A03 = c45401z83;
                this.A02 = c34781ei3;
                this.A05 = c2j83;
                this.A06 = c4h5Adn;
                this.A00 = contextAZ5;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132021948;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                if (AbstractC31971Xk.A00(this.A00)) {
                    return false;
                }
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                C24750yX.A0G(interfaceC164647mX, 0);
                return ((AbstractC187088rA) interfaceC164647mX).B09(C1296768s.A00) == null && AbstractC170357xS.A00(interfaceC21908AcS) && C34781ei.A01().A00() == C0RG.A01 && C6EI.A0B(interfaceC164647mX) && C45401z8.A00(this.A03, "ai_bot_edit_with_ai_mustache_batched_impression_count") < C18N.A08(C1CO.A08(), 36602527353674020L) && C34781ei.A0i(this.A04);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                C2J8 c2j84 = this.A05;
                ThreadKey threadKey = this.A04;
                C2J8.A0K(C2J9.A00(threadKey), c2j84, AbstractC165647oU.A0W(threadKey), C18M.A00(404));
                AbstractC165637oT.A1M(CKZ.A08, this.A06, ((C131016Ek) interfaceC21908AcS).A00);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                this.A05.A0l(this.A04);
                C45401z8 c45401z84 = this.A03;
                C1BN.A09();
                C45401z8.A09(c45401z84, "ai_bot_edit_with_ai_mustache_batched_impression_count", "ai_bot_edit_with_ai_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z84 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei4 = (C34781ei) c271818c.get();
        final C2J8 c2j84 = (C2J8) c271918d.get();
        InterfaceC30162EAw interfaceC30162EAw5 = new InterfaceC30162EAw(fbUserSessionAo4, c34781ei4, c45401z84, threadKeyBIw, c2j84, c4h5Adn) { // from class: X.7qa
            public final FbUserSession A00;
            public final C34781ei A01;
            public final C45401z8 A02;
            public final ThreadKey A03;
            public final C2J8 A04;
            public final C4H5 A05;

            {
                C24750yX.A0G(c45401z84, 3);
                C24750yX.A0G(c34781ei4, 4);
                C24750yX.A0G(c2j84, 5);
                this.A00 = fbUserSessionAo4;
                this.A03 = threadKeyBIw;
                this.A02 = c45401z84;
                this.A01 = c34781ei4;
                this.A04 = c2j84;
                this.A05 = c4h5Adn;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132025618;
            }

            /* JADX WARN: Removed duplicated region for block: B:6:0x0016  */
            @Override // p000X.InterfaceC30162EAw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                boolean z2;
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (!C6EI.A0E(interfaceC164647mX)) {
                    z2 = C118395hd.A03(interfaceC164647mX);
                }
                int iAxI = (int) ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36605546703625930L);
                if (!z2 || !AbstractC170357xS.A00(interfaceC21908AcS) || C34781ei.A01().A00() != C0RG.A01 || ((AbstractC187088rA) interfaceC164647mX).A0F) {
                    return false;
                }
                C45401z8 c45401z85 = this.A02;
                return c45401z85.A0L() && c45401z85.A0N(iAxI) && C18N.A1X(C1CO.A08(), 2342167080939836584L);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                C2J8 c2j85 = this.A04;
                ThreadKey threadKey = this.A03;
                C2J8.A0K(C2J9.A00(threadKey), c2j85, AbstractC165647oU.A0W(threadKey), "memu_retake_photos_mustache_text");
                this.A05.ARf(new LaunchMemuRetakePhotosEvent());
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(fbUserSession, 0);
                this.A04.A0i(fbUserSession, this.A03);
                this.A02.A0C();
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z85 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei5 = (C34781ei) c271818c.get();
        InterfaceC30162EAw interfaceC30162EAw6 = new InterfaceC30162EAw(contextAZ5, fbUserSessionAo4, c34781ei5, c45401z85, c4h5Adn) { // from class: X.7qb
            public final Context A00;
            public final C4H5 A01;
            public final FbUserSession A02;
            public final C34781ei A03;
            public final C45401z8 A04;

            {
                C24750yX.A0G(c45401z85, 2);
                C24750yX.A0G(c34781ei5, 3);
                this.A02 = fbUserSessionAo4;
                this.A04 = c45401z85;
                this.A03 = c34781ei5;
                this.A00 = contextAZ5;
                this.A01 = c4h5Adn;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132018166;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                return AbstractC170357xS.A00(interfaceC21908AcS) && C34781ei.A01().A00() == C0RG.A01 && (interfaceC164647mX instanceof C5WZ) && !AbstractC204259mk.A00(interfaceC164647mX) && !AbstractC187088rA.A03(interfaceC164647mX, 0).A0K && C18N.A1X(C1CO.A08(), 36321052370289771L) && C45401z8.A00(this.A04, "ai_bot_animate_this_mustache_batched_impression_count") < C18N.A08(C1CO.A08(), 36602527346923804L);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                InterfaceC164647mX interfaceC164647mXA0f = AbstractC165617oR.A0f(interfaceC21908AcS, 0);
                C4H5 c4h5 = this.A01;
                AbstractC165637oT.A1N(c4h5, interfaceC164647mXA0f);
                c4h5.ARf(ClearTextEvent.A00);
                AbstractC165647oU.A1B(c4h5, EnumC134246Ry.A03, null);
                String strA0t = C18N.A0t(this.A00, 2132026018);
                InsertTextEvent insertTextEvent = new InsertTextEvent();
                insertTextEvent.A00 = strA0t;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(insertTextEvent);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C45401z8 c45401z86 = this.A04;
                C1BN.A09();
                C45401z8.A09(c45401z86, "ai_bot_animate_this_mustache_batched_impression_count", "ai_bot_animate_this_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z86 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei6 = (C34781ei) c271818c.get();
        final C2J8 c2j85 = (C2J8) c271918d.get();
        final C1YA c1ya = (C1YA) c271818c3.get();
        InterfaceC30162EAw interfaceC30162EAw7 = new InterfaceC30162EAw(c1ya, fbUserSessionAo4, c34781ei6, c45401z86, threadKeyBIw, c2j85, c4h5Adn) { // from class: X.7qc
            public final C4H5 A00;
            public final C1YA A01;
            public final FbUserSession A02;
            public final C34781ei A03;
            public final C45401z8 A04;
            public final ThreadKey A05;
            public final C2J8 A06;

            {
                C24750yX.A0G(c45401z86, 3);
                C24750yX.A0G(c34781ei6, 4);
                C24750yX.A0G(c2j85, 5);
                C24750yX.A0G(c1ya, 6);
                this.A02 = fbUserSessionAo4;
                this.A05 = threadKeyBIw;
                this.A04 = c45401z86;
                this.A03 = c34781ei6;
                this.A06 = c2j85;
                this.A01 = c1ya;
                this.A00 = c4h5Adn;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132018231;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
            @Override // p000X.InterfaceC30162EAw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                C272118f.A01(68201);
                if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323002280660700L)) {
                    InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                    C24750yX.A0G(interfaceC164647mX, 1);
                    AiForwardedMetadata aiForwardedMetadata = (AiForwardedMetadata) interfaceC164647mX.B09(C5WW.A00);
                    if (aiForwardedMetadata != null && aiForwardedMetadata.A00) {
                        if (!this.A01.A00()) {
                            ThreadKey threadKey = this.A05;
                            if (!threadKey.A16() && C34781ei.A01().A00() == C0RG.A01) {
                                C45401z8 c45401z87 = this.A04;
                                if (!c45401z87.A0P(threadKey) && C45401z8.A00(c45401z87, "ai_bot_try_it_mustache_batched_impression_count") < C18N.A08(C1CO.A08(), 36602527342991639L)) {
                                    return true;
                                }
                            }
                        }
                    }
                } else if (AbstractC170357xS.A00(interfaceC21908AcS)) {
                }
                return false;
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                this.A06.A0v(true);
                this.A00.ARf(new AddAiBotCommandsWithNux(null, C24750yX.A07(new C22571Anq(EnumC134246Ry.A03))));
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(fbUserSession, 0);
                this.A06.A0w(true);
                C45401z8.A09(this.A04, "ai_bot_try_it_mustache_batched_impression_count", "ai_bot_try_it_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C45401z8 c45401z87 = (C45401z8) c271818c2.get();
        final C34781ei c34781ei7 = (C34781ei) c271818c.get();
        final C2J8 c2j86 = (C2J8) c271918d.get();
        InterfaceC30162EAw interfaceC30162EAw8 = new InterfaceC30162EAw(fbUserSessionAo4, c34781ei7, c45401z87, threadKeyBIw, c2j86) { // from class: X.7qd
            public final FbUserSession A00;
            public final C34781ei A01;
            public final C45401z8 A02;
            public final ThreadKey A03;
            public final C2J8 A04;

            {
                C24750yX.A0G(c45401z87, 3);
                C24750yX.A0G(c34781ei7, 4);
                C24750yX.A0G(c2j86, 5);
                this.A00 = fbUserSessionAo4;
                this.A03 = threadKeyBIw;
                this.A02 = c45401z87;
                this.A01 = c34781ei7;
                this.A04 = c2j86;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132026587;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                InterfaceC164647mX interfaceC164647mX;
                C24750yX.A0G(interfaceC21908AcS, 0);
                int iA00 = C45401z8.A00(this.A02, "meta_ai_long_press_to_reply_mustache_impression_count");
                ThreadKey threadKey = this.A03;
                if ((threadKey.A1R() || threadKey.A19()) && (interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00) != null && (interfaceC164647mX instanceof C5W2) && C6EI.A09(interfaceC164647mX) && AbstractC18130li.A0V(((C5W2) interfaceC164647mX).A03, "?", false)) {
                    return ((long) iA00) < C18N.A0A(C1DO.A0A, C1CO.A08(), 36605928954470220L) && C34781ei.A0M();
                }
                return false;
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(fbUserSession, 0);
                this.A04.A0m(this.A03);
                C45401z8.A09(this.A02, "meta_ai_long_press_to_reply_mustache_impression_count", "meta_ai_long_press_to_reply_mustache_last_impression_time");
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean D9B() {
                return false;
            }
        };
        final C45401z8 c45401z88 = (C45401z8) c271818c2.get();
        InterfaceC30162EAw interfaceC30162EAw9 = new InterfaceC30162EAw(c45401z88, threadKeyBIw) { // from class: X.7qe
            public final C273418w A00;
            public final C273418w A01;
            public final C273418w A02;
            public final C45401z8 A03;
            public final ThreadKey A04;

            {
                C24750yX.A0G(c45401z88, 1);
                this.A03 = c45401z88;
                this.A04 = threadKeyBIw;
                Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                C24750yX.A0C(contextA00);
                this.A02 = C273318u.A01(contextA00, 65552);
                this.A01 = C273518x.A00(67919);
                this.A00 = C273518x.A00(68529);
            }

            private final FbUserSession A00() {
                FbUserSession fbUserSession = C19p.A07;
                return C1BN.A06((InterfaceC90234Iy) this.A02.A00.get());
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return AbstractC27703D0n.A00((InlineEntityMetadata) AbstractC165627oS.A11(interfaceC21908AcS).A00.B09(C130016Aa.A00));
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                boolean z2;
                C24750yX.A0G(interfaceC21908AcS, 0);
                C45401z8 c45401z89 = this.A03;
                A00();
                int iA00 = C45401z8.A00(c45401z89, "meta_ai_lookup_mustache_impression_count");
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) interfaceC164647mX.B09(C130016Aa.A00);
                if (inlineEntityMetadata == null) {
                    return false;
                }
                Collection<List> collectionValues = inlineEntityMetadata.A00.values();
                if (collectionValues == null || !collectionValues.isEmpty()) {
                    loop0: for (List list : collectionValues) {
                        if (!(list instanceof Collection) || !list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (it.next() instanceof AiBotGetInfoEntity) {
                                    z2 = true;
                                    break loop0;
                                }
                            }
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (!((C113205Sr) AbstractC29061Hl.A06(A00(), 82407)).A01() || ((AbstractC187088rA) interfaceC164647mX).A0F) {
                    return false;
                }
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A01);
                if (iA00 >= C18N.A08(C1CO.A0B(A00(), 0), 36605241761275441L)) {
                    return false;
                }
                A00();
                long jA01 = C45401z8.A01(c45401z89, "meta_ai_lookup_mustache_last_impression_time");
                return (C273418w.A01(c45401z89.A01) - jA01 > 86400000 || jA01 == 0) && z2 && ((C6CC) c0m4A0I.get()).A01(A00());
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0I(fbUserSession, interfaceC21908AcS);
                C45401z8.A09(this.A03, "meta_ai_lookup_mustache_impression_count", "meta_ai_lookup_mustache_last_impression_time");
                InlineEntityMetadata inlineEntityMetadata = (InlineEntityMetadata) ((C131016Ek) interfaceC21908AcS).A00.B09(C130016Aa.A00);
                if (inlineEntityMetadata != null) {
                    AbstractC27703D0n.A01(this.A04, (C113225St) C273418w.A0D(this.A00), inlineEntityMetadata);
                }
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean D9B() {
                return false;
            }
        };
        final C34781ei c34781ei8 = (C34781ei) c271818c.get();
        InterfaceC30162EAw interfaceC30162EAw10 = new InterfaceC30162EAw(c34781ei8, threadKeyBIw) { // from class: X.7qf
            public final C0K4 A00;
            public final C34781ei A01;
            public final ThreadKey A02;

            {
                C24750yX.A0G(c34781ei8, 1);
                this.A01 = c34781ei8;
                this.A02 = threadKeyBIw;
                this.A00 = AnonymousClass016.A01(C166697qg.A00);
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132025151;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (!this.A02.A1P()) {
                    return false;
                }
                C9IT c9it = (C9IT) interfaceC164647mX.B09(C130066Af.A00);
                return (c9it != null ? c9it.A00 : null) == EnumC198369Yr.AUTO_REPLY && ((AbstractC187088rA) interfaceC164647mX).A0F && C18N.A1X(C1CO.A0B(fbUserSessionA06, 0), 36326549921881237L);
            }

            /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
            /* JADX WARN: Removed duplicated region for block: B:9:0x0043  */
            @Override // p000X.InterfaceC30162EAw
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
                String str;
                StringBuilder sbA0k;
                String str2;
                C24750yX.A0G(interfaceC21908AcS, 0);
                FbUserSession fbUserSessionA02 = C1BN.A02();
                Context contextA0D = C18N.A0D();
                C45611zV c45611zV = (C45611zV) AbstractC272018e.A05(98361);
                C9IT c9it = (C9IT) ((C131016Ek) interfaceC21908AcS).A00.B09(C130066Af.A00);
                if (c9it != null) {
                    str2 = c9it.A02;
                    str = str2;
                    if (str2 != null) {
                        sbA0k = AnonymousClass001.A0k();
                        sbA0k.append(C33651cP.A1C);
                        sbA0k.append("marketplace_structured_composer?entrypoint=auto_replies_mustache&listingID=");
                    }
                    Uri uriA0H = AbstractC93734aB.A0H(AnonymousClass001.A0e(str2, sbA0k));
                    C24750yX.A0F(uriA0H);
                    Uri uri = Uri.parse(str == null ? AbstractC10760Rg.A0Z("https://m.facebook.com/marketplace/selling/item/?for_sale_item_id=", str) : "https://www.facebook.com/marketplace/you/selling");
                    C24750yX.A0F(uri);
                    c45611zV.A0C(contextA0D, uriA0H, uri, fbUserSessionA02, C0RG.A04);
                }
                str = null;
                sbA0k = AnonymousClass001.A0k();
                sbA0k.append(C33651cP.A1C);
                str2 = "marketplace_home/";
                Uri uriA0H2 = AbstractC93734aB.A0H(AnonymousClass001.A0e(str2, sbA0k));
                C24750yX.A0F(uriA0H2);
                Uri uri2 = Uri.parse(str == null ? AbstractC10760Rg.A0Z("https://m.facebook.com/marketplace/selling/item/?for_sale_item_id=", str) : "https://www.facebook.com/marketplace/you/selling");
                C24750yX.A0F(uri2);
                c45611zV.A0C(contextA0D, uriA0H2, uri2, fbUserSessionA02, C0RG.A04);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C9IT c9it = (C9IT) AbstractC165617oR.A0f(interfaceC21908AcS, 1).B09(C130066Af.A00);
                C168827uu.A00((C168827uu) this.A00.getValue(), c9it != null ? c9it.A02 : null, null, this.A02.A0x(), 5L, 0L, false);
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ boolean D9B() {
                return true;
            }
        };
        final C34781ei c34781ei9 = (C34781ei) c271818c.get();
        InterfaceC30162EAw interfaceC30162EAw11 = new InterfaceC30162EAw(c34781ei9, threadKeyBIw) { // from class: X.7qh
            public final C0K4 A00;
            public final C34781ei A01;
            public final ThreadKey A02;

            {
                C24750yX.A0G(c34781ei9, 1);
                this.A01 = c34781ei9;
                this.A02 = threadKeyBIw;
                this.A00 = AnonymousClass016.A01(C166717qi.A00);
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ Float AMW() {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public /* synthetic */ CharSequence BIX(Context context, MigColorScheme migColorScheme, InterfaceC21908AcS interfaceC21908AcS) {
                return null;
            }

            @Override // p000X.InterfaceC30162EAw
            public int BIe(InterfaceC21908AcS interfaceC21908AcS) {
                return 2132025216;
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean BZX(InterfaceC21908AcS interfaceC21908AcS) {
                C24750yX.A0G(interfaceC21908AcS, 0);
                Context contextA00 = FbInjector.A00();
                C24750yX.A0C(contextA00);
                InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552);
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
                InterfaceC164647mX interfaceC164647mX = ((C131016Ek) interfaceC21908AcS).A00;
                if (!this.A02.A1P()) {
                    return false;
                }
                C9IT c9it = (C9IT) interfaceC164647mX.B09(C130066Af.A00);
                return (c9it != null ? c9it.A00 : null) == EnumC198369Yr.BULK_REPLY && ((AbstractC187088rA) interfaceC164647mX).A0F && C18N.A1X(C1CO.A0B(fbUserSessionA06, 0), 36326549921946774L);
            }

            @Override // p000X.InterfaceC30162EAw
            public void CGa(InterfaceC21908AcS interfaceC21908AcS) {
            }

            @Override // p000X.InterfaceC30162EAw
            public void CeP(FbUserSession fbUserSession, InterfaceC21908AcS interfaceC21908AcS) {
                C168827uu.A00((C168827uu) this.A00.getValue(), null, null, this.A02.A0x(), 5L, 1L, false);
            }

            @Override // p000X.InterfaceC30162EAw
            public boolean D9B() {
                return false;
            }
        };
        C166727qj c166727qj = new C166727qj(contextAZ5, fbUserSessionAo4, (C78O) c271818c4.get(), threadKeyBIw, (C130046Ad) c29931Lm.get());
        C166747ql c166747ql = new C166747ql(fbUserSessionAo4, contextAZ5);
        C166757qm c166757qm = new C166757qm(contextAZ5, fbUserSessionAo4, (C34781ei) c271818c.get(), interfaceC875945wAmx);
        C186618qK c186618qK = new C186618qK(c140626hx, 9);
        List listA1H = AbstractC16250gj.A1H(c166597qW, interfaceC30162EAw2, interfaceC30162EAw, interfaceC30162EAw3, interfaceC30162EAw4, interfaceC30162EAw5, interfaceC30162EAw6, interfaceC30162EAw7, interfaceC30162EAw8, interfaceC30162EAw9, interfaceC30162EAw10, interfaceC30162EAw11, c166727qj, c166747ql, c166757qm, new C166777qo(contextAZ5, fbUserSessionAo4, (C78O) c271818c4.get(), (C143036mS) c271918d2.get(), (C45401z8) c271818c2.get(), threadKeyBIw, interfaceC90084IgAr1, c186618qK), new C21205ACj(fbUserSessionAo4, threadKeyBIw, interfaceC875945wAmx));
        EnumC149266xR enumC149266xR = EnumC149266xR.A04;
        C149256xQ c149256xQ = (C149256xQ) c140626hx.A07;
        c140626hx.A09(new C186648qN(C186848qi.A01(enumC149266xR, new C166787qp(c149256xQ.A0W.Ao4(), listA1H, c149256xQ.A0P), new C186718qV(0, c140626hx, listA1H, z)), 32));
    }
}
