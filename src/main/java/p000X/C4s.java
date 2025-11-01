package p000X;

import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.litho.LithoView;
import com.facebook.messaging.composer.stax.theme.model.MigComposerColorTheme;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.thread.componentcreator.threadview.initparams.ThreadViewAiBotParamsMetadata;
import com.facebook.messaginginblue.mtv.threadview.initparams.MibThreadInitParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.AiComposerPreviewMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenLoadPreviewParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.facebook.xapp.messaging.map.HeterogeneousMap;
import com.facebook.xapp.messaging.threadview.loader.mailbox.datasource.key.MailboxThreadSourceKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.Serializable;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public abstract class C4s extends AbstractC22421AlL {
    public Context A00;
    public Bundle A01;
    public FrameLayout A02;
    public Fragment A03;
    public FbUserSession A04;
    public AbstractC90674Kz A05;
    public C273418w A06;
    public C273418w A07;
    public C41681s6 A08;
    public LithoView A09;
    public InterfaceC22212Ahp A0A;
    public C27748D2j A0B;
    public C6BA A0C;
    public InterfaceC30163EAx A0D;
    public Capabilities A0E;
    public InterfaceC144396ol A0F;
    public InterfaceC30097E8j A0G;
    public InterfaceC30152EAm A0H;
    public EB6 A0I;
    public EBH A0J;
    public InterfaceC164527mK A0K;
    public EB8 A0L;
    public EB8 A0M;
    public HeterogeneousMap A0N;
    public MailboxThreadSourceKey A0O;
    public String A0P;
    public C0K4 A0Q;
    public C0K4 A0R;

    public static final C72O A00(C4s c4s) {
        c4s.A0D();
        if (!C24750yX.areEqual(C18O.A0g(c4s.A0a), C34781ei.A0E(C1BN.A02()))) {
            return null;
        }
        if (C18N.A1X(C1CO.A08(), 36321052368716901L) || C18N.A1X(C1CO.A03(), 72340924440647834L)) {
            return ((C72E) c4s.A0Q.getValue()).A00.A00.AfT();
        }
        return null;
    }

    public static final C72O A01(C4s c4s, Capabilities capabilities, InterfaceC1518978u interfaceC1518978u) {
        if (!capabilities.A00(14)) {
            return null;
        }
        C273418w.A0G(((AbstractC22421AlL) c4s).A07);
        if (!C18N.A1X(C1CO.A0B(c4s.A04, 0), 36321052367537243L)) {
            return null;
        }
        return C72P.A00(C72T.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70K.class), new C2ZU(EnumC34131dQ.A55), ((C70K) interfaceC1518978u.AW9(C70K.class)).A05, false), C18M.A00(252), 2132035709);
    }

    public static final C72O A02(C4s c4s, InterfaceC1518978u interfaceC1518978u) {
        c4s.A0D();
        String strA0g = C18O.A0g(c4s.A0a);
        Capabilities capabilities = c4s.A0E;
        C24750yX.A0G(capabilities, 1);
        if ((!C24750yX.areEqual(strA0g, C34781ei.A0E(C1BN.A02())) || (!C18N.A1X(C1CO.A08(), 36321052368651364L) && !C18N.A1X(C1CO.A03(), 72340924440713371L))) && (!capabilities.A00(243) || !C18N.A1X(C1CO.A08(), 36321052375073932L))) {
            return null;
        }
        return C72R.A00((InterfaceC165457nz) interfaceC1518978u.AW9(C70F.class), new C2ZU(EnumC34131dQ.A5e), ((C70F) interfaceC1518978u.AW9(C70F.class)).A06);
    }

    public static final boolean A03(C4s c4s) {
        c4s.A0D();
        FbUserSession fbUserSession = c4s.A04;
        String strA0g = C18O.A0g(c4s.A0a);
        C24750yX.A0G(fbUserSession, 0);
        return C24750yX.areEqual(strA0g, C34781ei.A0E(fbUserSession)) && C18N.A1X(C1CO.A08(), 36321052368127072L) && !AbstractC31971Xk.A00(c4s.A00);
    }

    public static final boolean A0A(C4s c4s) {
        return c4s.A0D().A1T(C18O.A0g(c4s.A0a)) && !AbstractC31971Xk.A00(c4s.A00) && C18N.A1X(C1CO.A03(), 72341001750190372L);
    }

    public static final boolean A0B(C4s c4s) {
        C34781ei c34781eiA0D = c4s.A0D();
        FbUserSession fbUserSession = c4s.A04;
        String strA0g = C18O.A0g(c4s.A0a);
        C24750yX.A0G(fbUserSession, 0);
        return C24750yX.areEqual(strA0g, C34781ei.A0E(fbUserSession)) && c34781eiA0D.A0q() && C18N.A1X(C1CO.A08(), 36321052373763199L);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00bc  */
    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A6C(InterfaceC1518978u interfaceC1518978u) {
        AiComposerPreviewMetadata aiComposerPreviewMetadata;
        C74E c74e;
        C24750yX.A0G(interfaceC1518978u, 0);
        super.A6C(interfaceC1518978u);
        ImmutableList.m410of();
        interfaceC1518978u.Cvj(new AnonymousClass704(ImmutableList.m410of(), 0, false));
        C23947BRy c23947BRyA0H = ((C143036mS) C273418w.A0D(this.A06)).A0H(this.A00, this.A04, CKV.A0B);
        C7Jb c7Jb = new C7Jb();
        c7Jb.A01 = false;
        c7Jb.A00 = false;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        BWG bwg = new BWG();
        bwg.A00 = c23947BRyA0H;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC1518978u.Cw5(c7Jb, bwg);
        HeterogeneousMap heterogeneousMap = this.A0N;
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(ThreadViewAiBotParamsMetadata.A10);
        if (threadViewAiBotParamsMetadata != null) {
            boolean z = false;
            if (threadViewAiBotParamsMetadata.A0P) {
                z = true;
                BWH bwh = new BWH();
                bwh.A00 = "";
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC1518978u.Cvj(bwh);
                boolean z2 = threadViewAiBotParamsMetadata.A0R;
                boolean zA1W = C18O.A1W(threadViewAiBotParamsMetadata.A00, C74E.A02);
                String str = threadViewAiBotParamsMetadata.A0A;
                Integer num = threadViewAiBotParamsMetadata.A02;
                Integer num2 = threadViewAiBotParamsMetadata.A03;
                boolean z3 = threadViewAiBotParamsMetadata.A0V;
                AnonymousClass722 anonymousClass722 = new AnonymousClass722();
                anonymousClass722.A07 = z2;
                anonymousClass722.A04 = zA1W;
                anonymousClass722.A03 = false;
                anonymousClass722.A02 = str;
                anonymousClass722.A05 = false;
                anonymousClass722.A00 = num;
                anonymousClass722.A01 = num2;
                anonymousClass722.A06 = z3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                interfaceC1518978u.Cvj(anonymousClass722);
            }
            Bundle bundle = this.A01;
            Serializable serializable = bundle != null ? bundle.getSerializable("ai_bot_thread_view_state") : null;
            if (!(serializable instanceof C74E) || (c74e = (C74E) serializable) == null) {
                c74e = threadViewAiBotParamsMetadata.A00;
            }
            if (c74e == null || (!c74e.A01() && c74e != C74E.A04)) {
                if (z) {
                    if (c74e != null) {
                        boolean z4 = c74e.A02();
                        interfaceC1518978u.Cvj(new C72C(null, z4, true, z, true, AnonymousClass001.A1P(threadViewAiBotParamsMetadata.A0d ? 1 : 0, 1), AnonymousClass001.A1P(threadViewAiBotParamsMetadata.A0Y ? 1 : 0, 1), threadViewAiBotParamsMetadata.A0V));
                    }
                }
            }
        }
        OnThreadOpenLoadPreviewParamsMetadata onThreadOpenLoadPreviewParamsMetadata = (OnThreadOpenLoadPreviewParamsMetadata) heterogeneousMap.A00(OnThreadOpenLoadPreviewParamsMetadata.A01);
        if (onThreadOpenLoadPreviewParamsMetadata == null || (aiComposerPreviewMetadata = onThreadOpenLoadPreviewParamsMetadata.A00) == null) {
            return;
        }
        interfaceC1518978u.Cvj(new C70q(new BTH(aiComposerPreviewMetadata.A00, aiComposerPreviewMetadata.A02, aiComposerPreviewMetadata.A08, aiComposerPreviewMetadata.A06, aiComposerPreviewMetadata.A07)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0X0] */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.6mS] */
    /* JADX WARN: Type inference failed for: r1v11, types: [X.DYy, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r45v0, types: [X.7mK] */
    /* JADX WARN: Type inference failed for: r8v10, types: [X.DZN, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.DZ2, java.lang.Object] */
    @Override // p000X.AbstractC22421AlL, p000X.InterfaceC164487mG
    public void A7H(C146856tG c146856tG) {
        boolean zA1V;
        DZ1 dz1;
        C28383DYu c28383DYu;
        DZ8 dz8;
        C146896tK c146896tK;
        AJk aJk;
        DYk dYk;
        C147036tY c147036tY;
        C24750yX.A0G(c146856tG, 0);
        super.A7H(c146856tG);
        C27056Co7 c27056Co7 = (C27056Co7) C272118f.A01(83229);
        Integer num = AbstractC30428EMr.A00().A01() != null ? 2132021753 : null;
        HeterogeneousMap heterogeneousMap = this.A0N;
        AnonymousClass289 anonymousClass289 = ThreadViewAiBotParamsMetadata.A10;
        boolean zA1Z = AbstractC22361AkM.A1Z(anonymousClass289, heterogeneousMap);
        ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
        String str = threadViewAiBotParamsMetadata != null ? threadViewAiBotParamsMetadata.A0F : null;
        C34781ei c34781eiA0D = A0D();
        ThreadKey threadKey = this.A0a;
        String strA0g = C18O.A0g(threadKey);
        boolean zA1T = c34781eiA0D.A1T(strA0g);
        MibThreadInitParamsMetadata mibThreadInitParamsMetadata = (MibThreadInitParamsMetadata) heterogeneousMap.A00(MibThreadInitParamsMetadata.A0Q);
        boolean z = mibThreadInitParamsMetadata != null ? mibThreadInitParamsMetadata.A0J : false;
        heterogeneousMap.A00(anonymousClass289);
        if (zA1T) {
            C0M4 c0m4 = super.A06.A00;
            C4A5 c4a5 = (C4A5) c0m4.get();
            C1DO c1do = C1DO.A0A;
            boolean zA1V2 = C18N.A1V(c1do, c4a5, 72341358232607582L);
            C4A5 c4a52 = (C4A5) c0m4.get();
            zA1V = zA1V2 ? C18N.A1V(c1do, c4a52, 72341358232476508L) : C18N.A1X(c4a52, 72341358232476508L);
        } else {
            zA1V = false;
        }
        Context context = this.A00;
        if (context != null) {
            FbUserSession fbUserSession = this.A04;
            if (fbUserSession != null) {
                List list = C149906yU.A01;
                C150136yr c150136yr = new C150136yr(context, fbUserSession, threadKey, new C149906yU(A0c()));
                C52794PtU c52794PtU = (C52794PtU) this.A0R.getValue();
                Preconditions.checkNotNull(c52794PtU);
                RD9 rd9 = new RD9();
                Preconditions.checkNotNull(c52794PtU);
                rd9.A00 = c52794PtU;
                rd9.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C28380DYr c28380DYr = new C28380DYr();
                c28380DYr.A01 = new C146906tL();
                c28380DYr.A00 = fbUserSession;
                c28380DYr.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Preconditions.checkNotNull(c27056Co7);
                C27057Co8 c27057Co8 = new C27057Co8();
                c27057Co8.A00 = false;
                C28382DYt c28382DYt = new C28382DYt();
                c28382DYt.A01 = c27057Co8;
                Preconditions.checkNotNull(c27056Co7);
                c28382DYt.A00 = c27056Co7;
                c28382DYt.A02 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                C147426uD c147426uD = new C147426uD();
                c147426uD.A00 = null;
                C150736zp c150736zp = new C150736zp();
                c150736zp.A01 = fbUserSession;
                Fragment fragment = this.A03;
                ?? childFragmentManager = fragment.getChildFragmentManager();
                InterfaceC36410HRk interfaceC36410HRk = childFragmentManager;
                if (childFragmentManager != 0) {
                    c150736zp.A00 = childFragmentManager;
                    ?? r0 = (C143036mS) C273418w.A0D(this.A06);
                    interfaceC36410HRk = r0;
                    if (r0 != 0) {
                        c150736zp.A02 = r0;
                        c150736zp.A03 = threadKey;
                        C150746zq c150746zq = new C150746zq(c150736zp);
                        if (A03(this)) {
                            C2ON c2onA0G = AbstractC22356AkH.A0G(EnumC28021Bz.A1r, this.A0P);
                            Boolean boolValueOf = Boolean.valueOf(zA1Z);
                            Preconditions.checkNotNull(boolValueOf);
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            InterfaceC30152EAm interfaceC30152EAm = this.A0H;
                            dz1 = new DZ1();
                            dz1.A03 = threadKey;
                            dz1.A07 = zBooleanValue;
                            dz1.A01 = c2onA0G;
                            dz1.A00 = context;
                            dz1.A04 = interfaceC30152EAm;
                            dz1.A02 = fbUserSession;
                            dz1.A05 = num;
                            dz1.A06 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            dz1 = null;
                        }
                        InterfaceC164527mK interfaceC164527mK = ((C6i1) this).A0M;
                        InterfaceC164527mK interfaceC164527mK2 = this.A0K;
                        if (A0B(this)) {
                            int iAwF = ((MigComposerColorTheme) this.A15.getValue()).A03.AwF();
                            Integer numValueOf = Integer.valueOf(iAwF);
                            Preconditions.checkNotNull(numValueOf);
                            c28383DYu = new C28383DYu();
                            Preconditions.checkNotNull(numValueOf);
                            c28383DYu.A00 = iAwF;
                            c28383DYu.A01 = context;
                            c28383DYu.A02 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            c28383DYu = null;
                        }
                        DYm dYm = new DYm();
                        dYm.A00 = null;
                        C0M4 c0m42 = super.A07.A00;
                        if (((C40501pk) c0m42.get()).A0A(fbUserSession, strA0g)) {
                            C2ON c2onA0G2 = AbstractC22356AkH.A0G(EnumC28021Bz.A1r, this.A0P);
                            boolean zA1Z2 = AbstractC22361AkM.A1Z(anonymousClass289, heterogeneousMap);
                            Preconditions.checkNotNull(Boolean.valueOf(zA1Z2));
                            InterfaceC144396ol interfaceC144396ol = this.A0F;
                            ?? dzn = new DZN();
                            dzn.A02 = threadKey;
                            dzn.A03 = interfaceC144396ol;
                            dzn.A06 = zA1Z2;
                            dzn.A00 = c2onA0G2;
                            dzn.A04 = str;
                            dzn.A01 = fbUserSession;
                            dzn.A05 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            dz8 = dzn;
                        } else {
                            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata2 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
                            if (threadViewAiBotParamsMetadata2 == null || !threadViewAiBotParamsMetadata2.A0P) {
                                C24750yX.A0G(threadKey, 0);
                                if (threadKey.A1G() && z) {
                                    InterfaceC144396ol interfaceC144396ol2 = this.A0F;
                                    DZ8 dz82 = new DZ8();
                                    dz82.A00 = interfaceC144396ol2;
                                    dz82.A01 = null;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    dz8 = dz82;
                                } else {
                                    dz8 = null;
                                }
                            } else {
                                C2ON c2onA0G3 = AbstractC22356AkH.A0G(EnumC28021Bz.A1r, this.A0P);
                                A0D();
                                long jA0B = C18N.A0B(C1CO.A03(), 72621686461104955L);
                                Long lValueOf = Long.valueOf(jA0B);
                                Preconditions.checkNotNull(lValueOf);
                                InterfaceC30163EAx interfaceC30163EAx = this.A0D;
                                C146356sR c146356sR = this.A0o;
                                Preconditions.checkNotNull(c146356sR);
                                InterfaceC144396ol interfaceC144396ol3 = this.A0F;
                                InterfaceC30152EAm interfaceC30152EAm2 = this.A0H;
                                ?? dz2 = new DZ2();
                                C146906tL c146906tL = new C146906tL();
                                c146906tL.A00 = false;
                                dz2.A07 = c146906tL;
                                dz2.A08 = new C146906tL();
                                C146906tL c146906tL2 = new C146906tL();
                                c146906tL2.A00 = false;
                                dz2.A06 = c146906tL2;
                                dz2.A04 = interfaceC144396ol3;
                                Preconditions.checkNotNull(c146356sR);
                                dz2.A09 = c146356sR;
                                dz2.A02 = threadKey;
                                Preconditions.checkNotNull(lValueOf);
                                dz2.A00 = jA0B;
                                dz2.A03 = interfaceC30163EAx;
                                dz2.A05 = interfaceC30152EAm2;
                                dz2.A01 = c2onA0G3;
                                dz2.A0A = null;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                dz8 = dz2;
                            }
                        }
                        DZ8 dz83 = dz8;
                        InterfaceC30152EAm interfaceC30152EAm3 = this.A0H;
                        String str2 = this.A0P;
                        EnumC28021Bz enumC28021Bz = EnumC28021Bz.A1r;
                        C2ON c2onA0G4 = AbstractC22356AkH.A0G(enumC28021Bz, str2);
                        C143036mS c143036mS = (C143036mS) C273418w.A0D(this.A06);
                        Preconditions.checkNotNull(c143036mS);
                        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = (OnThreadOpenSendMessageParamsMetadata) heterogeneousMap.A00(OnThreadOpenSendMessageParamsMetadata.A0M);
                        String str3 = onThreadOpenSendMessageParamsMetadata != null ? onThreadOpenSendMessageParamsMetadata.A0G : null;
                        DZ0 dz0 = new DZ0();
                        dz0.A03 = str3;
                        dz0.A00 = c2onA0G4;
                        dz0.A02 = interfaceC30152EAm3;
                        Preconditions.checkNotNull(c143036mS);
                        dz0.A01 = c143036mS;
                        dz0.A04 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        A0D();
                        AbstractC165637oT.A12(FbInjector.A00());
                        if (C18N.A1X(C1CO.A08(), 36321052378350757L)) {
                            C146876tI c146876tI = new C146876tI();
                            InterfaceC36410HRk interfaceC36410HRkA0X = A0X();
                            interfaceC36410HRk = interfaceC36410HRkA0X;
                            if (interfaceC36410HRkA0X != null) {
                                c146876tI.A02 = interfaceC36410HRkA0X;
                                c146876tI.A04 = threadKey.A06.toString();
                                c146876tI.A03 = AbstractC165607oQ.A12(threadKey);
                                c146896tK = new C146896tK(c146876tI);
                            }
                        } else {
                            c146896tK = null;
                        }
                        C150776zt c150776zt = new C150776zt(fbUserSession, threadKey);
                        C28388DYz c28388DYz = new C28388DYz();
                        c28388DYz.A02 = threadKey;
                        c28388DYz.A00 = context;
                        c28388DYz.A01 = fbUserSession;
                        c28388DYz.A03 = null;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        C34781ei c34781eiA0D2 = A0D();
                        AbstractC93764aE.A0h();
                        if (c34781eiA0D2.A1T(strA0g) && C18N.A1X(C1CO.A08(), 36324673021105973L)) {
                            C28448Dat c28448Dat = new C28448Dat(this);
                            aJk = new AJk();
                            aJk.A01 = threadKey;
                            aJk.A02 = c28448Dat;
                            aJk.A00 = fbUserSession;
                            aJk.A03 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        } else {
                            aJk = null;
                        }
                        if (zA1V) {
                            dYk = new DYk();
                            dYk.A00 = null;
                        } else {
                            dYk = null;
                        }
                        c0m42.get();
                        if (C40501pk.A04(fbUserSession)) {
                            C147026tX c147026tX = new C147026tX();
                            c147026tX.A02 = this.A0B;
                            c147026tX.A05 = false;
                            c147026tX.A01 = threadKey;
                            c147026tX.A00 = AbstractC22356AkH.A0G(enumC28021Bz, this.A0P);
                            c147026tX.A06 = AbstractC165627oS.A1b(zA1Z);
                            c147026tX.A03 = this.A0F;
                            c147026tX.A04 = str;
                            c147036tY = new C147036tY(c147026tX);
                        } else {
                            c147036tY = null;
                        }
                        if (C18N.A1X(C34781ei.A03(A0D(), fbUserSession), 72341650292415907L)) {
                            C0X0 childFragmentManager2 = fragment.getChildFragmentManager();
                            Preconditions.checkNotNull(childFragmentManager2);
                            InterfaceC30097E8j interfaceC30097E8j = this.A0G;
                            ThreadViewAiBotParamsMetadata threadViewAiBotParamsMetadata3 = (ThreadViewAiBotParamsMetadata) heterogeneousMap.A00(anonymousClass289);
                            str = threadViewAiBotParamsMetadata3 != null ? threadViewAiBotParamsMetadata3.A0C : null;
                            ?? c28387DYy = new C28387DYy();
                            c28387DYy.A01 = interfaceC30097E8j;
                            Preconditions.checkNotNull(childFragmentManager2);
                            c28387DYy.A00 = childFragmentManager2;
                            c28387DYy.A02 = str;
                            c28387DYy.A03 = null;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            str = c28387DYy;
                        }
                        c146856tG.A00(c150136yr, rd9, c28380DYr, c28382DYt, c147426uD, c150746zq, dz1, interfaceC164527mK, interfaceC164527mK2, c28383DYu, dYm, dz83, dz0, c146896tK, c150776zt, c28388DYz, aJk, dYk, c147036tY, str);
                        return;
                    }
                }
                Preconditions.checkNotNull(interfaceC36410HRk);
            } else {
                Preconditions.checkNotNull(fbUserSession);
            }
        } else {
            Preconditions.checkNotNull(context);
        }
        throw C0RU.createAndThrow();
    }
}
