package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.mccoreevents.msysthreadview.composer.activateevent.ActivateMessengerCoreEventCreationFromComposerEvent;
import com.facebook.messaging.dma.initparams.metadataprovider.model.DmaConsentMetadata;
import com.facebook.messaging.filesharing.composer.FileShareCreation;
import com.facebook.messaging.games.extension.discovery.encryptedplugin.GamesDiscoveryCreation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.composer.plugin.location.events.ActivateLocation;
import com.facebook.messaging.payments.p2p.stax.composer.PeerToPeerPaymentsCreation;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.composer.activity.event.PauseActivityEvent;
import com.facebook.xapp.messaging.composer.activity.event.ResumeActivityEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ActivateAiBotImagineEvent;
import com.facebook.xapp.messaging.composer.aibot.event.ActivateMetaAIPromptSheetEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiBotImagineComposerMenuImpressionEvent;
import com.facebook.xapp.messaging.composer.aibot.event.MetaAIPromptSheetComposerMenuImpressionEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeCancelComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeSendComposerEvent;
import com.facebook.xapp.messaging.composer.hotlike.event.HotLikeStartComposerEvent;
import com.facebook.xapp.messaging.composer.polls.events.ActivatePollCreation;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.publicchats.prompt.composer.events.ActivatePromptCreationEvent;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.6i0 */
/* loaded from: classes4.dex */
public final class C140636i0 extends AbstractC22421AlL {
    public int A00;
    public long A01;
    public Context A02;
    public Bundle A03;
    public FrameLayout A04;
    public Fragment A05;
    public C0X0 A06;
    public FbUserSession A07;
    public AbstractC90674Kz A08;
    public C273418w A09;
    public C273418w A0A;
    public C273418w A0B;
    public C273418w A0C;
    public C273418w A0D;
    public C273418w A0E;
    public C273418w A0F;
    public C273418w A0G;
    public C273418w A0H;
    public C273418w A0I;
    public C273418w A0J;
    public C273418w A0K;
    public C273418w A0L;
    public C273418w A0M;
    public C273418w A0N;
    public C273418w A0O;
    public C273418w A0P;
    public C273418w A0Q;
    public C273418w A0R;
    public C273418w A0S;
    public C41681s6 A0T;
    public LithoView A0U;
    public C146776t8 A0V;
    public InterfaceC164227ln A0W;
    public InterfaceC22212Ahp A0X;
    public C146726t2 A0Y;
    public C146716t1 A0Z;
    public C146796tA A0a;
    public C125525vW A0b;
    public C142436lS A0c;
    public C142436lS A0d;
    public C146576sn A0e;
    public C146686sy A0f;
    public C6BA A0g;
    public C34377GKq A0h;
    public C146676sx A0i;
    public C146696sz A0j;
    public C146646su A0k;
    public InterfaceC30152EAm A0l;
    public EB6 A0m;
    public C137236bs A0n;
    public EBH A0o;
    public C22423AlN A0p;
    public InterfaceC163937lJ A0q;
    public InterfaceC146526si A0r;
    public HeterogeneousMap A0s;
    public C146636st A0t;
    public MailboxThreadSourceKey A0u;
    public InterfaceC22242AiM A0v;
    public InterfaceC12750aj A0w;
    public Function1 A0x;
    public boolean A0y;
    public boolean A0z;
    public boolean A10;
    public boolean A11;
    public boolean A12;
    public boolean A13;
    public boolean A14;
    public boolean A15;
    public boolean A16;
    public boolean A17;
    public boolean A18;
    public boolean A19;
    public boolean A1A;

    private final C70T A00() {
        HashSet hashSet = new HashSet();
        ActivateMetaAIPromptSheetEvent activateMetaAIPromptSheetEvent = ActivateMetaAIPromptSheetEvent.A03;
        return new C70T(new C70R(A0Z().A03.CsH(C0RG.A0U)), null, activateMetaAIPromptSheetEvent, MetaAIPromptSheetComposerMenuImpressionEvent.A00, hashSet, 2132031135, 2132031135, A0C().A05(EnumC34131dQ.A41, EnumC45771zl.SIZE_32), 183);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003a A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x0001, B:23:0x0012, B:25:0x0026, B:28:0x0044, B:27:0x003a), top: B:34:0x0001 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(AbstractC22421AlL abstractC22421AlL, C146856tG c146856tG, InterfaceC164527mK[] interfaceC164527mKArr) {
        DZ9 dz9 = null;
        try {
            if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343595910178878L)) {
                abstractC22421AlL.A0D();
                if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343591615211577L)) {
                    abstractC22421AlL.A0D();
                    if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326549921750164L)) {
                        C146356sR c146356sR = abstractC22421AlL.A0o;
                        Preconditions.checkNotNull(c146356sR);
                        dz9 = new DZ9(c146356sR);
                    }
                }
            }
            interfaceC164527mKArr[58] = dz9;
            c146856tG.A00(interfaceC164527mKArr);
            C02M.A00(639742656);
        } catch (Throwable th) {
            C02M.A00(-389181814);
            throw th;
        }
    }

    public static final boolean A02(C140636i0 c140636i0) {
        InterfaceC90164Io interfaceC90164IoA00;
        long j;
        boolean zA15 = ((AbstractC22421AlL) c140636i0).A0a.A15();
        C131156Fa c131156Fa = (C131156Fa) c140636i0.A0E.A00.get();
        InterfaceC90164Io interfaceC90164IoA002 = C131156Fa.A00(c131156Fa);
        if (zA15) {
            if (((MobileConfigUnsafeContext) interfaceC90164IoA002).Ac4(36323045228826412L)) {
                return true;
            }
            interfaceC90164IoA00 = C131156Fa.A00(c131156Fa);
            j = 36323045230399291L;
        } else {
            if (((MobileConfigUnsafeContext) interfaceC90164IoA002).Ac4(36323045228695338L)) {
                return true;
            }
            interfaceC90164IoA00 = C131156Fa.A00(c131156Fa);
            j = 36323045230333754L;
        }
        return ((MobileConfigUnsafeContext) interfaceC90164IoA00).Ac4(j);
    }

    public static final boolean A03(C140636i0 c140636i0) {
        boolean zA15 = ((AbstractC22421AlL) c140636i0).A0a.A15();
        return ((MobileConfigUnsafeContext) C131156Fa.A00((C131156Fa) c140636i0.A0E.A00.get())).Ac4(!zA15 ? 36323045228760875L : 36323045228891949L);
    }

    @Override // p000X.AbstractC22421AlL
    public C147436uE A0E() {
        return (C147436uE) this.A0I.A00.get();
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC164227ln A0F() {
        return this.A0W;
    }

    @Override // p000X.AbstractC22421AlL
    public C146726t2 A0G() {
        return this.A0Y;
    }

    @Override // p000X.AbstractC22421AlL
    public C146716t1 A0H() {
        return this.A0Z;
    }

    @Override // p000X.AbstractC22421AlL
    public C146796tA A0I() {
        return this.A0a;
    }

    @Override // p000X.AbstractC22421AlL
    public C142436lS A0J() {
        return this.A0c;
    }

    @Override // p000X.AbstractC22421AlL
    public C146686sy A0M() {
        return this.A0f;
    }

    @Override // p000X.AbstractC22421AlL
    public C146676sx A0N() {
        return this.A0i;
    }

    @Override // p000X.AbstractC22421AlL
    public C146696sz A0O() {
        return this.A0j;
    }

    @Override // p000X.AbstractC22421AlL
    public C146646su A0P() {
        return this.A0k;
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC162977jh A0T() {
        boolean z = this.A19;
        this.A0G.A00.get();
        return new AnonymousClass717(true, z, ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375086552L));
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0046  */
    @Override // p000X.AbstractC22421AlL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1508870h A0U() {
        boolean z;
        C70P c70p = new C70P();
        ImmutableList.Builder builder = ImmutableList.builder();
        C34781ei c34781eiA0D = A0D();
        final ThreadKey threadKey = super.A0a;
        boolean zA0z = c34781eiA0D.A0z(this.A05.getContext(), threadKey);
        A0D();
        C24750yX.A0G(this.A07, 0);
        C24750yX.A0G(threadKey, 1);
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (threadKey.A1R() || threadKey.A19()) {
            z = ((MobileConfigUnsafeContext) interfaceC90164IoA08).Ac4(36324368078624269L);
        }
        this.A0G.A00.get();
        if (((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375086552L)) {
            builder.add((Object) new C70T(new C70R(A0Z().A03.CsH(C0RG.A0U)), null, new ActivateCameraEvent(false), null, new HashSet(), 2132025675, 2132025675, A0C().A05(EnumC34131dQ.A1c, EnumC45771zl.SIZE_32), 1));
        }
        if (zA0z && z) {
            builder.add((Object) A00());
        }
        Context context = this.A02;
        if (!AbstractC31971Xk.A00(context) && !((C1YA) super.A0P.A00.get()).A00()) {
            A0D();
            if (C34781ei.A0j(threadKey, true)) {
                A0D();
                builder.add((Object) new C70T(new C70R(A0Z().A03.CsH(C0RG.A0U)), null, ActivateAiBotImagineEvent.A03, AiBotImagineComposerMenuImpressionEvent.A00, new HashSet(), ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36321052385166542L) ? 2132023734 : 2132023733, 2132023733, A0C().A05(EnumC34131dQ.A3y, EnumC45771zl.SIZE_32), 183));
            }
        }
        if (zA0z && !z) {
            builder.add((Object) A00());
        }
        if (!AbstractC31971Xk.A00(context)) {
            HashSet hashSet = new HashSet();
            FileShareCreation fileShareCreation = new FileShareCreation(new C70J(new C157877am()).getClass());
            C70R c70r = new C70R(A0Z().A03.CsH(C0RG.A09));
            int iA05 = A0C().A05(EnumC34131dQ.A5R, EnumC45771zl.SIZE_32);
            C70V c70v = new C70V(threadKey);
            if (!hashSet.contains("isReallyNeededProvider")) {
                HashSet hashSet2 = new HashSet(hashSet);
                hashSet = hashSet2;
                hashSet2.add("isReallyNeededProvider");
            }
            builder.add((Object) new C70T(c70r, c70v, fileShareCreation, null, hashSet, 2132032983, 2132032983, iA05, 56));
        }
        HashSet hashSet3 = new HashSet();
        GamesDiscoveryCreation gamesDiscoveryCreation = GamesDiscoveryCreation.A03;
        InterfaceC22548AnS interfaceC22548AnS = A0Z().A03;
        Integer num = C0RG.A0U;
        C70R c70r2 = new C70R(interfaceC22548AnS.CsH(num));
        C45761zk c45761zkA0C = A0C();
        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A3r;
        EnumC45771zl enumC45771zl = EnumC45771zl.SIZE_32;
        int iA052 = c45761zkA0C.A05(enumC34131dQ, enumC45771zl);
        final HeterogeneousMap heterogeneousMap = this.A0s;
        InterfaceC162997jj interfaceC162997jj = new InterfaceC162997jj(threadKey, heterogeneousMap) { // from class: X.70Y
            public final C273418w A00;
            public final ThreadKey A01;
            public final HeterogeneousMap A02;

            {
                C24750yX.A0G(heterogeneousMap, 2);
                this.A01 = threadKey;
                this.A02 = heterogeneousMap;
                this.A00 = C273318u.A00(132786);
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0034  */
            @Override // p000X.InterfaceC162997jj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public boolean BaR(FbUserSession fbUserSession, Capabilities capabilities) {
                C24750yX.A0G(fbUserSession, 0);
                if (!C18N.A1X(C273418w.A09(this.A00), 36317474656039490L)) {
                    DmaConsentMetadata dmaConsentMetadata = (DmaConsentMetadata) this.A02.A00(DmaConsentMetadata.A04);
                    if (dmaConsentMetadata == null) {
                        InterfaceC90164Io interfaceC90164IoA082 = C1CO.A08();
                        if (!this.A01.A1T() || C18N.A1X(interfaceC90164IoA082, 36319892722433802L)) {
                            return true;
                        }
                    } else {
                        if (!(C18N.A1X(C1CO.A08(), 36313544766397765L) ? dmaConsentMetadata.A02 : dmaConsentMetadata.A01)) {
                        }
                    }
                }
                return false;
            }
        };
        if (!hashSet3.contains("isReallyNeededProvider")) {
            HashSet hashSet4 = new HashSet(hashSet3);
            hashSet3 = hashSet4;
            hashSet4.add("isReallyNeededProvider");
        }
        builder.add((Object) new C70T(c70r2, interfaceC162997jj, gamesDiscoveryCreation, null, hashSet3, 2132021742, 2132021742, iA052, 155));
        HashSet hashSet5 = new HashSet();
        ActivateLocation activateLocation = ActivateLocation.A03;
        InterfaceC22548AnS interfaceC22548AnS2 = A0Z().A03;
        Integer num2 = C0RG.A0B;
        C70R c70r3 = new C70R(interfaceC22548AnS2.CsH(num2));
        int iA053 = A0C().A05(EnumC34131dQ.A4m, enumC45771zl);
        InterfaceC162997jj interfaceC162997jj2 = new InterfaceC162997jj(threadKey) { // from class: X.70a
            public final ThreadKey A00;

            {
                this.A00 = threadKey;
            }

            @Override // p000X.InterfaceC162997jj
            public boolean BaR(FbUserSession fbUserSession, Capabilities capabilities) {
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A0B(fbUserSession, 0);
                if (mobileConfigUnsafeContext.Ac4(36323663703724588L)) {
                    return false;
                }
                return (this.A00.A15() && mobileConfigUnsafeContext.Ac4(36323663703790125L)) ? false : true;
            }
        };
        if (!hashSet5.contains("isReallyNeededProvider")) {
            HashSet hashSet6 = new HashSet(hashSet5);
            hashSet5 = hashSet6;
            hashSet6.add("isReallyNeededProvider");
        }
        builder.add((Object) new C70T(c70r3, interfaceC162997jj2, activateLocation, null, hashSet5, 2132024723, 2132024723, iA053, 31));
        builder.add((Object) new C70T(new C70R(A0Z().A03.CsH(C0RG.A0K)), null, PeerToPeerPaymentsCreation.A03, null, new HashSet(), 2132029952, 2132029952, A0C().A05(EnumC34131dQ.A2T, enumC45771zl), 0));
        HashSet hashSet7 = new HashSet();
        ActivatePollCreation activatePollCreation = new ActivatePollCreation(null, null);
        C70R c70r4 = new C70R(A0Z().A03.CsH(num));
        int iA054 = A0C().A05(EnumC34131dQ.A5p, enumC45771zl);
        InterfaceC162997jj interfaceC162997jj3 = threadKey.A11() ? C159327dS.A00 : C1508470d.A00;
        if (interfaceC162997jj3 == null) {
            C2N6.A07(interfaceC162997jj3, "isReallyNeededProvider");
            throw C0RU.createAndThrow();
        }
        if (!hashSet7.contains("isReallyNeededProvider")) {
            HashSet hashSet8 = new HashSet(hashSet7);
            hashSet7 = hashSet8;
            hashSet8.add("isReallyNeededProvider");
        }
        builder.add((Object) new C70T(c70r4, interfaceC162997jj3, activatePollCreation, null, hashSet7, 2132030603, 2132030603, iA054, 36));
        if (threadKey.A1J()) {
            HashSet hashSetA0x = AnonymousClass001.A0x();
            builder.add((Object) new C70T(new C70R(A0Z().A03.CsH(num)), C159337dT.A00, ActivatePromptCreationEvent.A03, null, AbstractC93764aE.A0e("isReallyNeededProvider", hashSetA0x, hashSetA0x), 2132031139, 2132031140, A0C().A04(EnumC34131dQ.A6S), 152));
        }
        if (((C1508670f) this.A0M.A00.get()).A00(threadKey, heterogeneousMap)) {
            builder.add((Object) new C70T(new C70R(A0Z().A03.CsH(num2)), null, ActivateMessengerCoreEventCreationFromComposerEvent.A03, null, AnonymousClass001.A0x(), 2132021183, 2132021182, A0C().A04(EnumC34131dQ.A1T), 263));
        }
        ImmutableList immutableListBuild = builder.build();
        C24750yX.A0C(immutableListBuild);
        c70p.A00 = immutableListBuild;
        return new C1508870h(c70p);
    }

    @Override // p000X.AbstractC22421AlL
    public C22423AlN A0V() {
        return this.A0p;
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC30106E8s A0W() {
        return (InterfaceC30106E8s) AbstractC272018e.A05(68714);
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC146526si A0Y() {
        return this.A0r;
    }

    @Override // p000X.AbstractC22421AlL
    public C146636st A0b() {
        return this.A0t;
    }

    @Override // p000X.AbstractC22421AlL
    public Integer A0d() {
        Context context = this.A02;
        FbUserSession fbUserSession = this.A07;
        C24750yX.A0G(context, 0);
        C24750yX.A0G(fbUserSession, 1);
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
        if (mobileConfigUnsafeContext.Ac4(72341538621103139L)) {
            return Integer.valueOf((int) (C18O.A08(context).heightPixels * AbstractC066207a.A00(mobileConfigUnsafeContext.AkJ(73185963551293696L) * ((AbstractC40711qG.A00(context) == EnumC40731qI.A03 && C18N.A1X(C1CO.A03(), 72341538621430822L)) ? 0.85d : 1.0d), 0.25d, 0.65d)));
        }
        return null;
    }

    @Override // p000X.AbstractC22421AlL
    public Integer A0e() {
        int i = this.A02.getResources().getDisplayMetrics().heightPixels;
        C24750yX.A0G(this.A07, 0);
        return Integer.valueOf((i * ((int) ((MobileConfigUnsafeContext) C1CO.A03()).AxI(72623627778655670L))) / 100);
    }

    @Override // p000X.AbstractC22421AlL
    public List A0f() {
        C09H c09hA1O = AbstractC16950jO.A1O();
        c09hA1O.addAll(super.A0f());
        c09hA1O.add(new C71D(this.A07, super.A0a));
        return AbstractC16950jO.A1P(c09hA1O);
    }

    @Override // p000X.AbstractC22421AlL
    public InterfaceC12750aj A0g() {
        return this.A0w;
    }

    @Override // p000X.AbstractC22421AlL
    public Function1 A0h() {
        return this.A0x;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0i() {
        C24750yX.A0G(this.A07, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342152801558865L);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0j() {
        C24750yX.A0G(this.A07, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342152801886546L);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0k() {
        return this.A0z;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0l() {
        return this.A16;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0m() {
        ThreadKey threadKey = super.A0a;
        if (!threadKey.A1R() && !threadKey.A19()) {
            return false;
        }
        this.A0G.A00.get();
        return ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36326163375545308L);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0n() {
        return this.A18;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0o() {
        C24750yX.A0G(this.A07, 0);
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342152801165644L);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0p() {
        return this.A1A;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0q() {
        ThreadKey threadKey = super.A0a;
        return (threadKey.A1S() || threadKey.A15()) && !((C144596p5) this.A0P.A00.get()).BZK(this.A02);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0r() {
        return this.A12;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0s() {
        return this.A0y;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0t() {
        return this.A17;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0u() {
        return ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341538621299749L);
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0v() {
        return this.A10;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0w() {
        return this.A11;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0x() {
        return this.A13;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0y() {
        return this.A14;
    }

    @Override // p000X.AbstractC22421AlL
    public boolean A0z() {
        return this.A15;
    }

    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        C24750yX.A0G(interfaceC1518978u, 0);
        super.A6C(interfaceC1518978u);
        if (((C145176q9) this.A0R.A00.get()).A01(this.A02, this.A0s)) {
            interfaceC1518978u.Cw5(new C7Jb(false, false));
        }
        if (this.A19) {
            interfaceC1518978u.Cw5(new DYf(null, ImmutableList.m410of(), ImmutableList.m410of(), null, null, AnonymousClass001.A0x()));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:211:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0840 A[Catch: all -> 0x0999, TryCatch #0 {all -> 0x0999, blocks: (B:203:0x0013, B:205:0x004b, B:212:0x007d, B:214:0x00b6, B:217:0x00c9, B:219:0x00fe, B:220:0x0114, B:222:0x0120, B:223:0x0136, B:225:0x0153, B:230:0x016e, B:235:0x0187, B:236:0x0199, B:238:0x01af, B:239:0x01c1, B:241:0x01c5, B:242:0x01d7, B:244:0x01e8, B:245:0x01fa, B:247:0x0216, B:248:0x0226, B:250:0x023e, B:257:0x025d, B:259:0x0273, B:264:0x028e, B:266:0x02a6, B:267:0x02b3, B:269:0x031d, B:271:0x0323, B:272:0x033c, B:274:0x035a, B:275:0x035f, B:277:0x0372, B:278:0x0383, B:285:0x03cc, B:286:0x03dd, B:290:0x0468, B:291:0x0483, B:293:0x049f, B:294:0x04b1, B:296:0x0642, B:297:0x0663, B:299:0x06b8, B:300:0x06ca, B:307:0x0709, B:309:0x070f, B:313:0x0729, B:315:0x0731, B:316:0x0743, B:319:0x074a, B:321:0x075a, B:327:0x0795, B:329:0x079f, B:331:0x07b0, B:332:0x07c2, B:334:0x07d0, B:335:0x07e0, B:337:0x0805, B:338:0x0817, B:344:0x0827, B:361:0x08e0, B:363:0x08e6, B:366:0x08f9, B:368:0x0902, B:370:0x0912, B:372:0x0918, B:350:0x0881, B:352:0x088b, B:354:0x089c, B:355:0x08a1, B:357:0x08b9, B:358:0x08c1, B:379:0x093b, B:381:0x094e, B:382:0x0960, B:386:0x0969, B:387:0x0979, B:389:0x097f, B:393:0x0989, B:347:0x082f, B:349:0x0840, B:322:0x076d, B:324:0x0773, B:326:0x0783, B:312:0x0717, B:207:0x005c, B:209:0x006c), top: B:399:0x0013 }] */
    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A7H(C146856tG c146856tG) {
        boolean z;
        boolean z2;
        InterfaceC164527mK interfaceC164527mK;
        InterfaceC164527mK interfaceC164527mK2;
        InterfaceC164527mK interfaceC164527mK3;
        InterfaceC164527mK aJt;
        DYm dYm;
        C24750yX.A0G(c146856tG, 0);
        C02M.A05("MessengerDefaultComposerConfigurationFactory.addPlugins", -2012435935);
        try {
            Context context = this.A02;
            C273418w c273418wA01 = C273318u.A01(context, 82160);
            AbstractC272018e.A05(67870);
            final FbUserSession fbUserSession = this.A07;
            C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession, 66725);
            C273418w c273418wA022 = AbstractC29061Hl.A02(fbUserSession, 83240);
            InterfaceC90164Io interfaceC90164IoA0Q = A0Q();
            C1DO c1do = C1DO.A0A;
            if ((((MobileConfigUnsafeContext) interfaceC90164IoA0Q).AcD(c1do, 36320386643935535L) || ((MobileConfigUnsafeContext) A0Q()).AcD(c1do, 36321816868047022L)) && ((C181618gk) this.A0A.A00.get()).A01(fbUserSession)) {
                z = this.A02.getResources().getConfiguration().orientation != 2;
            }
            C273418w c273418wA00 = C273318u.A00(67997);
            C273418w c273418wA023 = AbstractC29061Hl.A02(fbUserSession, 83230);
            boolean zAc4 = ((MobileConfigUnsafeContext) A0Q()).Ac4(36323990121763935L);
            boolean zA00 = AbstractC31971Xk.A00(context);
            C273418w c273418wA012 = C273318u.A01(context, 98777);
            C273418w c273418wA024 = AbstractC29061Hl.A02(fbUserSession, 49244);
            ThreadKey threadKey = super.A0a;
            boolean zA15 = threadKey.A15();
            if (zA15) {
                z2 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72341684649795052L);
            }
            C273418w c273418wA002 = C273518x.A00(68201);
            InterfaceC164527mK interfaceC164527mK4 = (InterfaceC164527mK) new C146866tH(c273418wA022, this, zAc4).invoke(new C146876tI());
            InterfaceC164527mK interfaceC164527mK5 = (InterfaceC164527mK) new C186518qA(this, 12).invoke(new C146916tM());
            InterfaceC164527mK interfaceC164527mK6 = z2 ? (InterfaceC164527mK) new C186518qA(this, 22).invoke(new C1727384v()) : null;
            InterfaceC164527mK interfaceC164527mKA00 = C146946tP.A00(C146936tO.A00);
            InterfaceC164527mK interfaceC164527mK7 = zA15 ? (InterfaceC164527mK) new C186518qA(this, 42).invoke(new C146966tR()) : null;
            InterfaceC164527mK interfaceC164527mKA002 = C146986tT.A00(new C186658qP(1, this, zA00));
            InterfaceC164527mK interfaceC164527mK8 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343690399459470L) ? (InterfaceC164527mK) new C186618qK(this, 6).invoke(new C207369sn()) : null;
            InterfaceC164527mK interfaceC164527mK9 = z ? (InterfaceC164527mK) new C186668qQ(22, c273418wA01, this).invoke(new C27296CsB()) : null;
            InterfaceC164527mK interfaceC164527mK10 = z ? (InterfaceC164527mK) new C186668qQ(23, c273418wA01, this).invoke(new C27226Cqv()) : null;
            C24750yX.A0G(fbUserSession, 0);
            InterfaceC164527mK interfaceC164527mK11 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343522895865854L) ? (InterfaceC164527mK) new C186668qQ(16, c273418wA02, this).invoke(new C147006tV()) : null;
            InterfaceC164527mK interfaceC164527mK12 = this.A18 ? (InterfaceC164527mK) new C186608qJ(this, 48).invoke(new C147026tX()) : null;
            InterfaceC164527mK interfaceC164527mK13 = ((MobileConfigUnsafeContext) A0Q()).Ac4(36313287066196961L) ? (InterfaceC164527mK) new C186608qJ(this, 49).invoke(new C85W()) : null;
            InterfaceC164527mK interfaceC164527mKA003 = C147046tZ.A00(new C186518qA(this, 0));
            InterfaceC164527mK interfaceC164527mK14 = ((MobileConfigUnsafeContext) A0Q()).Ac4(36323766783070832L) ? (InterfaceC164527mK) new C186518qA(this, 1).invoke(new C206849rY()) : null;
            InterfaceC164527mK interfaceC164527mK15 = (InterfaceC164527mK) new C186518qA(this, 2).invoke(new C147066tb());
            InterfaceC164527mK interfaceC164527mK16 = zA15 ? (InterfaceC164527mK) new C186518qA(this, 3).invoke(new C147106tf()) : null;
            if (zA15) {
                c273418wA00.A00.get();
                interfaceC164527mK = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323985826403411L) ? (InterfaceC164527mK) new C186668qQ(17, c273418wA023, this).invoke(new C27198CqT()) : null;
            }
            if (zA00) {
                c273418wA012.A00.get();
                interfaceC164527mK2 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36322469703076754L) ? (InterfaceC164527mK) E0N.A00.invoke(new C26299Cb8()) : null;
            }
            c146856tG.A00(interfaceC164527mK4, interfaceC164527mK5, interfaceC164527mK6, interfaceC164527mKA00, interfaceC164527mK7, interfaceC164527mKA002, interfaceC164527mK8, interfaceC164527mK9, interfaceC164527mK10, interfaceC164527mK11, interfaceC164527mK12, interfaceC164527mK13, interfaceC164527mKA003, interfaceC164527mK14, interfaceC164527mK15, interfaceC164527mK16, interfaceC164527mK, interfaceC164527mK2);
            super.A7H(c146856tG);
            new Bundle().putSerializable("stickerContext", EnumC147146tj.A07);
            C149526xr c149526xr = new C149526xr(this.A05);
            C147226ts c147226tsA0L = A0L();
            HeterogeneousMap heterogeneousMap = this.A0s;
            C113775Vj c113775VjA00 = C147226ts.A00(c147226tsA0L);
            C149536xs c149536xs = new C149536xs(new C186648qN(this, 21));
            C273418w c273418wA003 = C273318u.A00(66641);
            C273418w c273418wA025 = AbstractC29061Hl.A02(fbUserSession, 164042);
            C149686y7 c149686y7 = (((C145006pl) c149536xs.getValue()) == null || !A0o()) ? null : new C149686y7(this.A0n, (C145006pl) c149536xs.getValue(), A0Z().A03.CsH(C0RG.A0u));
            InterfaceC164527mK[] interfaceC164527mKArr = new InterfaceC164527mK[59];
            interfaceC164527mKArr[0] = (InterfaceC164527mK) new C186518qA(this, 4).invoke(new C149556xu());
            interfaceC164527mKArr[1] = A0q() ? new InterfaceC164527mK(fbUserSession) { // from class: X.6xz
                public boolean A01;
                public final FbUserSession A02;
                public final C146906tL A03 = new C146906tL();
                public final C146906tL A04 = new C146906tL();
                public HashSet A00 = null;

                {
                    this.A02 = fbUserSession;
                }

                private void A00() {
                    if (this.A01) {
                        return;
                    }
                    C146906tL c146906tL = this.A03;
                    C24750yX.A0G(c146906tL, 0);
                    c146906tL.A00 = new C34631eO(1000L);
                    this.A01 = true;
                }

                /* JADX WARN: Removed duplicated region for block: B:34:0x0127  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public static final void A01(FbUserSession fbUserSession2, C34631eO c34631eO, HotLikeStartComposerEvent hotLikeStartComposerEvent, AnonymousClass705 anonymousClass705) {
                    C61R c61r;
                    boolean z3;
                    C18Q.A0J(1, fbUserSession2, hotLikeStartComposerEvent, anonymousClass705, c34631eO);
                    if (c34631eO.A00()) {
                        return;
                    }
                    if (!anonymousClass705.A03 || hotLikeStartComposerEvent.A01 == null) {
                        C61P c61p = (C61P) C1C7.A02(null, fbUserSession2, 69185);
                        Emoji emoji = hotLikeStartComposerEvent.A01;
                        String strA00 = emoji != null ? emoji.A00() : null;
                        Drawable drawable = hotLikeStartComposerEvent.A00;
                        synchronized (c61p) {
                            c61r = c61p.A01;
                        }
                        if (c61r != null) {
                            FbUserSession fbUserSession3 = C19p.A07;
                            C61O c61o = c61r.A00;
                            AbstractC93754aD.A1E(c61o.A02);
                            Map map = c61o.A06;
                            String str = strA00;
                            if (strA00 == null) {
                                str = "DEFAULT_HOT_LIKE_EMOJI_STRING";
                            }
                            if (map.containsKey(str)) {
                                C18960nH.A0E("HotLikeEmitter", "HotLike re-requested before ending old hotlike. Skipping hotlike.");
                                return;
                            }
                            ((C36477HUt) C18N.A0q(c61o.A07)).A04();
                            C7ZR c7zr = (C7ZR) AbstractC272018e.A05(69184);
                            c7zr.A01 = c61o.A03;
                            String strA0j = AbstractC93744aC.A0j();
                            long jA00 = C273418w.A00(c61o.A00);
                            C7MA c7ma = new C7MA();
                            c7ma.A03(strA0j);
                            ((AbstractC187598s8) c7ma).A02 = jA00;
                            ((AbstractC187598s8) c7ma).A01 = jA00;
                            c7ma.A0G = true;
                            c7ma.A02(new C5W0(null, null, null, null, null, null, null, "", "", null, "", null, AnonymousClass001.A0x(), 0L, 0L, 0L));
                            c7ma.A04 = C2ZY.A07;
                            c7ma.A0A = strA0j;
                            c7ma.A00 = drawable;
                            c7ma.A02 = strA00;
                            c7ma.A01 = c7zr;
                            c7ma.A01(C131166Fc.A00, new C131176Fd());
                            map.put(strA00 != null ? strA00 : "DEFAULT_HOT_LIKE_EMOJI_STRING", new C6EW(c7ma));
                            C61O.A00(c61o);
                            if (c7zr.A02) {
                                return;
                            }
                            c7zr.A02 = true;
                            C113465Tw c113465Tw = (C113465Tw) C273418w.A0D(c7zr.A04);
                            C0Js c0Js = (C0Js) C273418w.A0D(c7zr.A03);
                            C24750yX.A0H(c113465Tw, 1, c0Js);
                            C209179ww c209179ww = new C209179ww();
                            c209179ww.A00 = c0Js;
                            C113475Ty c113475Ty = new C113475Ty(c113465Tw);
                            c113475Ty.A09(C209179ww.A07);
                            c209179ww.A01 = c113475Ty;
                            C113475Ty c113475Ty2 = new C113475Ty(c113465Tw);
                            c113475Ty2.A09(C209179ww.A08);
                            c209179ww.A02 = c113475Ty2;
                            C113475Ty c113475Ty3 = new C113475Ty(c113465Tw);
                            c113475Ty3.A09(C209179ww.A09);
                            c209179ww.A03 = c113475Ty3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            c209179ww.A00(new C9sL(c7zr, strA00));
                            if (strA00 != null) {
                                z3 = strA00.length() == 0;
                            }
                            c209179ww.A06 = !z3;
                            c209179ww.A05 = true;
                            C113475Ty c113475Ty4 = c209179ww.A02;
                            if (c113475Ty4.A0C()) {
                                c113475Ty4.A06(0.23999999463558197d);
                                c113475Ty4.A07(0.8700000047683716d);
                            }
                            c7zr.A00 = c209179ww;
                        }
                    }
                }

                @Override // p000X.InterfaceC164527mK
                public /* bridge */ /* synthetic */ Set Aqu() {
                    HashSet hashSet = this.A00;
                    if (hashSet != null) {
                        return hashSet;
                    }
                    HashSet hashSet2 = new HashSet(Arrays.asList(HotLikeSendComposerEvent.class, HotLikeStartComposerEvent.class, PauseActivityEvent.class, ResumeActivityEvent.class, HotLikeCancelComposerEvent.class));
                    this.A00 = hashSet2;
                    return hashSet2;
                }

                @Override // p000X.InterfaceC164527mK
                public String BKa() {
                    return "HotLikeAnimationPlugin";
                }

                @Override // p000X.InterfaceC164527mK
                public void BPn(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, ComposerEvent composerEvent) {
                    C61P c61p;
                    if (composerEvent instanceof HotLikeStartComposerEvent) {
                        A00();
                        A01(this.A02, (C34631eO) this.A03.A00, (HotLikeStartComposerEvent) composerEvent, (AnonymousClass705) InterfaceC1518978u.A00(interfaceC1518978u, AnonymousClass705.class));
                        return;
                    }
                    if (composerEvent instanceof HotLikeSendComposerEvent) {
                        A00();
                        FbUserSession fbUserSession2 = this.A02;
                        HotLikeSendComposerEvent hotLikeSendComposerEvent = (HotLikeSendComposerEvent) composerEvent;
                        C34631eO c34631eO = (C34631eO) this.A03.A00;
                        C18Q.A0W(fbUserSession2, hotLikeSendComposerEvent, c34631eO);
                        C61P c61p2 = (C61P) C1C7.A05(fbUserSession2, 69185);
                        Emoji emoji = hotLikeSendComposerEvent.A00;
                        if (c61p2.A00(emoji != null ? emoji.A00() : null, false)) {
                            c34631eO.A00();
                            return;
                        }
                        return;
                    }
                    if (composerEvent instanceof HotLikeCancelComposerEvent) {
                        A00();
                        FbUserSession fbUserSession3 = this.A02;
                        HotLikeCancelComposerEvent hotLikeCancelComposerEvent = (HotLikeCancelComposerEvent) composerEvent;
                        C24750yX.A0H(fbUserSession3, 1, hotLikeCancelComposerEvent);
                        C61P c61p3 = (C61P) C1C7.A05(fbUserSession3, 69185);
                        Emoji emoji2 = hotLikeCancelComposerEvent.A00;
                        c61p3.A00(emoji2 != null ? emoji2.A00() : null, true);
                        return;
                    }
                    if (composerEvent instanceof ResumeActivityEvent) {
                        A00();
                        FbUserSession fbUserSession4 = this.A02;
                        C146906tL c146906tL = this.A04;
                        C24750yX.A0G(c137236bs, 0);
                        C24750yX.A0G(fbUserSession4, 1);
                        C24750yX.A0G(c146906tL, 2);
                        c61p = (C61P) C1C7.A02(null, fbUserSession4, 69185);
                        C77x c77x = new C77x(c137236bs);
                        c146906tL.A00 = c77x;
                        synchronized (c61p) {
                            c61p.A00 = c77x;
                        }
                    } else {
                        if (!(composerEvent instanceof PauseActivityEvent)) {
                            return;
                        }
                        A00();
                        FbUserSession fbUserSession5 = this.A02;
                        Object obj = this.A04.A00;
                        C24750yX.A0G(fbUserSession5, 1);
                        if (obj == null) {
                            return;
                        }
                        c61p = (C61P) C1C7.A02(null, fbUserSession5, 69185);
                        synchronized (c61p) {
                            if (c61p.A00 == obj) {
                                c61p.A00 = null;
                            }
                        }
                    }
                }

                @Override // p000X.InterfaceC164527mK
                public void BU1(Capabilities capabilities, InterfaceC1518978u interfaceC1518978u, C137236bs c137236bs, boolean z3) {
                    if (z3) {
                        return;
                    }
                    A00();
                }
            } : null;
            interfaceC164527mKArr[2] = ((MobileConfigUnsafeContext) A0Q()).Ac4(36320498312954301L) ? (InterfaceC164527mK) new C186518qA(this, 5).invoke(new C149616y0()) : null;
            interfaceC164527mKArr[3] = (InterfaceC164527mK) new C186728qW(5, this, c113775VjA00, c149686y7).invoke(new C149636y2());
            interfaceC164527mKArr[4] = (InterfaceC164527mK) new C186518qA(this, 6).invoke(new C149706y9());
            interfaceC164527mKArr[5] = (InterfaceC164527mK) new C186668qQ(18, c273418wA003, this).invoke(new C149726yB());
            interfaceC164527mKArr[6] = zA15 ? (InterfaceC164527mK) new C186518qA(this, 7).invoke(new C149756yE()) : null;
            interfaceC164527mKArr[7] = (InterfaceC164527mK) new C186518qA(this, 8).invoke(new C149776yG());
            interfaceC164527mKArr[8] = (InterfaceC164527mK) new C186518qA(this, 9).invoke(new C149796yI());
            interfaceC164527mKArr[9] = (InterfaceC164527mK) new C186518qA(this, 10).invoke(new C149826yL());
            interfaceC164527mKArr[10] = (InterfaceC164527mK) new C186518qA(this, 11).invoke(new C149846yN());
            interfaceC164527mKArr[11] = C149866yP.A00(new C186728qW(6, this, c113775VjA00, c149526xr));
            interfaceC164527mKArr[12] = (InterfaceC164527mK) new C186518qA(this, 13).invoke(new C149876yR());
            interfaceC164527mKArr[13] = (InterfaceC164527mK) new C186518qA(this, 14).invoke(new C149896yT());
            interfaceC164527mKArr[14] = zA15 ? (InterfaceC164527mK) new C186668qQ(19, (C130896Dt) AbstractC272018e.A05(68051), this).invoke(new C150146ys()) : null;
            interfaceC164527mKArr[15] = (InterfaceC164527mK) new C186518qA(this, 15).invoke(new C150166yu());
            interfaceC164527mKArr[16] = AbstractC31971Xk.A00(context) ? (InterfaceC164527mK) new C186518qA(this, 16).invoke(new C26950CmE()) : null;
            interfaceC164527mKArr[17] = C150186yw.A00(new C186518qA(this, 17));
            interfaceC164527mKArr[18] = (InterfaceC164527mK) new C186518qA(this, 18).invoke(new C150206yy());
            interfaceC164527mKArr[19] = (InterfaceC164527mK) new C186518qA(this, 19).invoke(new C150226z0());
            interfaceC164527mKArr[20] = (InterfaceC164527mK) new C186518qA(this, 20).invoke(new C150246z2());
            interfaceC164527mKArr[21] = (InterfaceC164527mK) new C186518qA(this, 21).invoke(new C150266z4());
            interfaceC164527mKArr[22] = (InterfaceC164527mK) new C186518qA(this, 23).invoke(new C150286z6());
            interfaceC164527mKArr[23] = (InterfaceC164527mK) new C186518qA(this, 24).invoke(new C150306z8());
            interfaceC164527mKArr[24] = (InterfaceC164527mK) new C186518qA(this, 25).invoke(new C150326zA());
            interfaceC164527mKArr[25] = (InterfaceC164527mK) new C186518qA(this, 26).invoke(new C150346zC());
            interfaceC164527mKArr[26] = (InterfaceC164527mK) new C186518qA(this, 27).invoke(new C150366zE());
            interfaceC164527mKArr[27] = (InterfaceC164527mK) new C186518qA(this, 28).invoke(new C150386zG());
            interfaceC164527mKArr[28] = (InterfaceC164527mK) new C186518qA(this, 29).invoke(new C150416zJ());
            interfaceC164527mKArr[29] = (InterfaceC164527mK) new C186518qA(this, 30).invoke(new C150436zL());
            interfaceC164527mKArr[30] = (InterfaceC164527mK) new C186518qA(this, 31).invoke(new C26951CmF());
            interfaceC164527mKArr[31] = (InterfaceC164527mK) new C186518qA(this, 32).invoke(new C150476zP());
            interfaceC164527mKArr[32] = (InterfaceC164527mK) new C186518qA(this, 33).invoke(new C150496zR());
            interfaceC164527mKArr[33] = (InterfaceC164527mK) new C186518qA(this, 34).invoke(new C150516zT());
            interfaceC164527mKArr[34] = (InterfaceC164527mK) new C186518qA(this, 35).invoke(new C150536zV());
            interfaceC164527mKArr[35] = (InterfaceC164527mK) new C186518qA(this, 36).invoke(new C150556zX());
            interfaceC164527mKArr[36] = (InterfaceC164527mK) new C186518qA(this, 37).invoke(new C150576zZ());
            boolean zA17 = threadKey.A17();
            if (zA17) {
                new C186518qA(this, 38).invoke(new C207379so());
                interfaceC164527mK3 = (InterfaceC164527mK) new C186518qA(this, 39).invoke(new C205809pY());
            } else {
                interfaceC164527mK3 = null;
            }
            interfaceC164527mKArr[37] = interfaceC164527mK3;
            interfaceC164527mKArr[38] = (InterfaceC164527mK) new C186518qA(this, 40).invoke(new C150596zb());
            interfaceC164527mKArr[39] = (InterfaceC164527mK) new C186668qQ(20, c273418wA002, this).invoke(new C150616zd());
            interfaceC164527mKArr[40] = (InterfaceC164527mK) new C186518qA(this, 41).invoke(new C150656zh());
            interfaceC164527mKArr[41] = ((MobileConfigUnsafeContext) A0Q()).AcD(C1DO.A07, 36317002209701845L) ? (InterfaceC164527mK) new C186518qA(this, 43).invoke(new C206859rZ()) : null;
            interfaceC164527mKArr[42] = (InterfaceC164527mK) new C186518qA(this, 44).invoke(new C150676zj());
            interfaceC164527mKArr[43] = (InterfaceC164527mK) new C186518qA(this, 45).invoke(new C150696zl());
            interfaceC164527mKArr[44] = (threadKey.A18() || zA17 || threadKey.A1L() || threadKey.A11()) ? (InterfaceC164527mK) new C186518qA(this, 46).invoke(new C88U()) : null;
            boolean zA1J = threadKey.A1J();
            interfaceC164527mKArr[45] = zA1J ? (InterfaceC164527mK) new C186518qA(this, 47).invoke(new C206979rp()) : null;
            interfaceC164527mKArr[46] = (zA17 && ((C1508670f) this.A0M.A00.get()).A00(threadKey, heterogeneousMap)) ? (InterfaceC164527mK) new C186518qA(this, 48).invoke(new C206799rO()) : (threadKey.A1L() && ((C1508670f) this.A0M.A00.get()).A00(threadKey, heterogeneousMap)) ? (InterfaceC164527mK) new C186518qA(this, 49).invoke(new C206809rP()) : null;
            boolean zA12 = threadKey.A12();
            interfaceC164527mKArr[47] = (zA12 && ((MobileConfigUnsafeContext) A0Q()).Ac4(36320592802103906L)) ? (InterfaceC164527mK) new C186618qK(this, 0).invoke(new C150716zn()) : null;
            interfaceC164527mKArr[48] = A0D().A0s() ? (InterfaceC164527mK) new C186618qK(this, 1).invoke(new C150736zp()) : null;
            interfaceC164527mKArr[49] = (InterfaceC164527mK) new C186668qQ(21, c113775VjA00, this).invoke(new C150756zr());
            interfaceC164527mKArr[50] = new C150776zt(fbUserSession, threadKey);
            interfaceC164527mKArr[51] = this.A0z ? (InterfaceC164527mK) new C186618qK(this, 2).invoke(new C150786zu()) : null;
            if (zA1J || (((ThreadKey.A0q(threadKey) || zA12) && ((MobileConfigUnsafeContext) A0Q()).Ac4(36323586394313041L)) || (threadKey.A1P() && C18N.A1V(c1do, A0Q(), 36319136811334635L)))) {
                String str = C7WK.A00;
                A0D();
                boolean zA0h = C34781ei.A0h(fbUserSession, threadKey);
                Preconditions.checkNotNull(Boolean.valueOf(zA0h));
                String strA01 = AbstractC182408iA.A01(context);
                int iCsH = A0Z().A03.CsH(C0RG.A0a);
                Preconditions.checkNotNull(Integer.valueOf(iCsH));
                boolean zA1J2 = A0D().A1J(fbUserSession, threadKey);
                Preconditions.checkNotNull(Boolean.valueOf(zA1J2));
                aJt = new AJt(fbUserSession, threadKey, strA01, str, iCsH, false, zA1J2, zA0h);
            } else {
                A0D();
                if (!C34781ei.A0h(fbUserSession, threadKey) && !((C1072752b) c273418wA024.A00.get()).A03(threadKey)) {
                    if (threadKey.A1F()) {
                        c273418wA025.A00.get();
                        if (((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343969572333849L)) {
                            String str2 = C7WK.A00;
                            A0D();
                            boolean zA0h2 = C34781ei.A0h(fbUserSession, threadKey);
                            Preconditions.checkNotNull(Boolean.valueOf(zA0h2));
                            String strA012 = AbstractC182408iA.A01(context);
                            int iCsH2 = A0Z().A03.CsH(C0RG.A0a);
                            Preconditions.checkNotNull(Integer.valueOf(iCsH2));
                            boolean zA1J22 = A0D().A1J(fbUserSession, threadKey);
                            Preconditions.checkNotNull(Boolean.valueOf(zA1J22));
                            aJt = new AJt(fbUserSession, threadKey, strA012, str2, iCsH2, false, zA1J22, zA0h2);
                        }
                    }
                    aJt = null;
                }
            }
            interfaceC164527mKArr[52] = aJt;
            boolean zA1P = threadKey.A1P();
            interfaceC164527mKArr[53] = (zA1P && C18N.A1V(c1do, A0Q(), 36319136811334635L)) ? new AJm(threadKey) : null;
            if (((C145176q9) this.A0R.A00.get()).A01(this.A02, this.A0s)) {
                dYm = new DYm();
                dYm.A00 = null;
            } else {
                dYm = null;
            }
            interfaceC164527mKArr[54] = dYm;
            interfaceC164527mKArr[55] = (InterfaceC164527mK) new C186618qK(this, 3).invoke(new C150806zw());
            interfaceC164527mKArr[56] = (zA12 && ((MobileConfigUnsafeContext) A0Q()).AcD(c1do, 36314927743050851L)) ? (InterfaceC164527mK) new C186618qK(this, 4).invoke(new C206869ra()) : null;
            interfaceC164527mKArr[57] = zA1J ? (InterfaceC164527mK) new C186618qK(this, 5).invoke(new C207389sp()) : null;
            if (zA1P) {
                A0D();
                A01(this, c146856tG, interfaceC164527mKArr);
            } else {
                interfaceC164527mKArr[58] = null;
                c146856tG.A00(interfaceC164527mKArr);
                C02M.A00(639742656);
            }
        } catch (Throwable th) {
            C02M.A00(-389181814);
            throw th;
        }
    }

    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public Capabilities Ae2() {
        return AbstractC84663wf.A00;
    }
}
