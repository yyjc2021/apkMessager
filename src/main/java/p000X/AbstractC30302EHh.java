package p000X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.ViewStub;
import android.widget.ImageView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.logging.storyevent.MessengerStoryViewerLoggerData;
import com.facebook.messaging.montage.model.MontageBucket;
import com.facebook.messaging.montage.model.MontageCard;
import com.facebook.messaging.montage.model.montagemetadata.MontageMetadata;
import com.facebook.messaging.montage.viewer.viewcontroller.model.MontageViewerPageFragmentModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EHh */
/* loaded from: classes7.dex */
public abstract class AbstractC30302EHh implements HN9 {
    public View A00;
    public MontageBucket A01;
    public EH0 A02;
    public final int A03;
    public final ViewGroup A04;
    public final C30300EHf A05;
    public final EHW A06;

    public AbstractC30302EHh(ViewGroup viewGroup, C30300EHf c30300EHf, int i) {
        if (c30300EHf == null) {
            throw AnonymousClass001.A0O();
        }
        this.A05 = c30300EHf;
        EHW ehw = c30300EHf.A01;
        this.A06 = ehw;
        synchronized (ehw) {
            ehw.A01.add(this);
        }
        this.A04 = viewGroup;
        this.A03 = i;
    }

    private final void A00() {
        View viewInflate;
        Drawable drawableA09;
        ImageView imageView;
        if (this.A00 == null) {
            ViewStub viewStub = (ViewStub) this.A04.findViewById(this.A03);
            if (viewStub == null) {
                viewInflate = null;
            } else {
                viewInflate = viewStub.inflate();
                this.A00 = viewInflate;
            }
            this.A00 = viewInflate;
            if (this instanceof C30309EHo) {
                C30309EHo c30309EHo = (C30309EHo) this;
                View view = ((AbstractC30302EHh) c30309EHo).A00;
                if (view == null) {
                    return;
                }
                drawableA09 = AbstractC165617oR.A0D(c30309EHo.A01).A09(EnumC34131dQ.A7I);
                imageView = (ImageView) view.findViewById(R.id._name_removed__res_0x7f0b00b3);
                if (imageView == null) {
                    return;
                }
            } else {
                if (this instanceof C30311EHq) {
                    C30311EHq c30311EHq = (C30311EHq) this;
                    MontageCard montageCardA00 = C30311EHq.A00(c30311EHq);
                    if (montageCardA00 == null || montageCardA00.A02 == 2) {
                        return;
                    }
                    C273418w.A0E(c30311EHq.A07).execute(c30311EHq.A0E);
                    return;
                }
                if (!(this instanceof C30307EHm)) {
                    return;
                }
                C30307EHm c30307EHm = (C30307EHm) this;
                View view2 = ((AbstractC30302EHh) c30307EHm).A00;
                if (view2 == null) {
                    return;
                }
                drawableA09 = AbstractC165617oR.A0D(c30307EHm.A00).A09(EnumC34131dQ.A7J);
                View viewFindViewById = view2.findViewById(R.id._name_removed__res_0x7f0b0149);
                C24750yX.A0C(viewFindViewById);
                imageView = (ImageView) viewFindViewById;
            }
            imageView.setImageDrawable(drawableA09);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:206:0x01f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A08(EH0 eh0) {
        LithoView lithoView;
        C31961EwR c31961EwR;
        Long lA0c;
        Long lA0c2;
        InterfaceC36408HRi interfaceC36408HRi;
        MontageMetadata montageMetadata;
        int i;
        String str;
        LithoView lithoView2;
        C1GB c22619Aoe;
        if (this instanceof F1a) {
            LithoView lithoView3 = (LithoView) this.A00;
            if (lithoView3 == null || A02() == null || eh0 == null) {
                return;
            }
            c22619Aoe = new C22619Aoe(eh0, A02(), this.A06.A02().A0C);
            lithoView2 = lithoView3;
        } else {
            if (this instanceof C30304EHj) {
                C30304EHj c30304EHj = (C30304EHj) this;
                c30304EHj.A01 = eh0;
                C273418w.A0G(c30304EHj.A07);
                FbUserSession fbUserSession = c30304EHj.A05;
                if (C18N.A1V(C1DO.A0A, C1CO.A05(fbUserSession), 72341328167508750L)) {
                    return;
                }
                C30304EHj.A00(fbUserSession, eh0, c30304EHj);
                return;
            }
            if (this instanceof C30303EHi) {
                C30303EHi c30303EHi = (C30303EHi) this;
                InterfaceC36408HRi interfaceC36408HRiA02 = c30303EHi.A02();
                MontageBucket montageBucket = ((AbstractC30302EHh) c30303EHi).A01;
                if (montageBucket != null) {
                    c30303EHi.A03 = ECH.A0x(montageBucket);
                }
                if (interfaceC36408HRiA02 == null || ((interfaceC36408HRi = c30303EHi.A01) != null && ((str = ((EIG) interfaceC36408HRi).A01.A0G) == null || str.equals(((EIG) interfaceC36408HRiA02).A01.A0G)))) {
                    if (c30303EHi.A04) {
                        EHW ehw = ((AbstractC30302EHh) c30303EHi).A06;
                        if (!ehw.A02().A03 || ehw.A02().A09) {
                            return;
                        }
                        EHX ehx = new EHX(ehw.A02());
                        ehx.A09 = true;
                        EHW.A00(ehx, ehw);
                        return;
                    }
                    return;
                }
                c30303EHi.A04 = false;
                c30303EHi.A01 = interfaceC36408HRiA02;
                View view = ((AbstractC30302EHh) c30303EHi).A00;
                if (view != null) {
                    LithoView lithoView4 = (LithoView) view;
                    EIM eimAyG = interfaceC36408HRiA02.AyG();
                    if (eimAyG == null) {
                        C0NH c0nhA0I = C18N.A0I(c30303EHi.A06);
                        String str2 = ((EIG) interfaceC36408HRiA02).A01.A0G;
                        if (str2 == null) {
                            str2 = StrictModeDI.empty;
                        }
                        c0nhA0I.DBI("MontageViewerImageController", AbstractC10760Rg.A0Z("Trying to render image view with no media for thread id: ", str2));
                        return;
                    }
                    String str3 = eimAyG.A04;
                    if (str3 != null) {
                        C66K c66k = new C66K((C105094wT) AbstractC272018e.A05(66038));
                        InterfaceC84623wX interfaceC84623wX = (!c30303EHi.A02.A01 || (i = eimAyG.A01) == 0 || Math.abs((double) ((((float) eimAyG.A02) / ((float) i)) - 1.0f)) / 1.0d > 0.15d) ? InterfaceC84623wX.A05 : InterfaceC84623wX.A01;
                        FbUserSession fbUserSession2 = c30303EHi.A05;
                        MontageCard montageCard = ((EIG) interfaceC36408HRiA02).A01;
                        lithoView4.A11(new C22659ApL(HXL.A00((montageCard == null || (montageMetadata = montageCard.A0A) == null) ? null : montageMetadata.A03), fbUserSession2, interfaceC84623wX, c30303EHi.A07, c66k, str3, eimAyG.A07));
                        return;
                    }
                    return;
                }
                return;
            }
            if (this instanceof C30311EHq) {
                C30311EHq c30311EHq = (C30311EHq) this;
                View view2 = ((AbstractC30302EHh) c30311EHq).A00;
                if (view2 == null) {
                    return;
                }
                Context context = view2.getContext();
                LithoView lithoView5 = (LithoView) view2;
                MontageCard montageCardA00 = C30311EHq.A00(c30311EHq);
                if (montageCardA00 == null) {
                    return;
                }
                C26938Cm1 c26938Cm1 = (C26938Cm1) AbstractC272018e.A05(83271);
                FbUserSession fbUserSession3 = c30311EHq.A04;
                try {
                    lA0c = C18O.A0c(((FbUserSessionImpl) fbUserSession3).A00);
                } catch (NumberFormatException unused) {
                    lA0c = null;
                }
                String str4 = montageCardA00.A0G;
                C24750yX.A0C(str4);
                try {
                    lA0c2 = C18O.A0c(str4);
                } catch (NumberFormatException unused2) {
                    lA0c2 = null;
                }
                Integer num = c30311EHq.A02;
                MigColorScheme migColorScheme = c30311EHq.A0D;
                C45761zk c45761zkA0D = AbstractC165617oR.A0D(c30311EHq.A05);
                C4EY c4eyA00 = C41051qp.A00(C0RG.A00);
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(c30311EHq.A09);
                if (!C18N.A1X(C1CO.A05(fbUserSession3), 72341422657182602L)) {
                    c0m4A0I.get();
                    boolean z = C18N.A1X(C1CO.A05(fbUserSession3), 72341422657510285L);
                    EnumC143056mU enumC143056mU = c30311EHq.A01;
                    long jA0A = AbstractC93754aD.A0A(lA0c);
                    Long lValueOf = Long.valueOf(montageCardA00.A03);
                    G0f g0f = c30311EHq.A0C;
                    Long l = lA0c2;
                    C22552AnX c22552AnX = new C22552AnX(5, montageCardA00, l, c26938Cm1, c30311EHq, context, lA0c);
                    C22552AnX c22552AnX2 = new C22552AnX(6, montageCardA00, l, c26938Cm1, c30311EHq, context, lA0c);
                    AbstractC93764aE.A0k(2, num, migColorScheme, c45761zkA0D);
                    AbstractC22361AkM.A0z(5, c4eyA00, enumC143056mU, c26938Cm1);
                    C24750yX.A0G(g0f, 12);
                    C31949EwF c31949EwF = new C31949EwF();
                    c31949EwF.A01 = fbUserSession3;
                    c31949EwF.A08 = num;
                    c31949EwF.A07 = migColorScheme;
                    c31949EwF.A03 = c45761zkA0D;
                    c31949EwF.A02 = c4eyA00;
                    c31949EwF.A0D = z;
                    c31949EwF.A05 = enumC143056mU;
                    c31949EwF.A04 = c26938Cm1;
                    c31949EwF.A00 = jA0A;
                    c31949EwF.A0A = lA0c2;
                    c31949EwF.A09 = lValueOf;
                    c31949EwF.A06 = g0f;
                    c31949EwF.A0C = c22552AnX;
                    c31949EwF.A0B = c22552AnX2;
                    c31961EwR = c31949EwF;
                    lithoView = lithoView5;
                }
            } else if (this instanceof C30306EHl) {
                C30306EHl c30306EHl = (C30306EHl) this;
                LithoView lithoView6 = (LithoView) ((AbstractC30302EHh) c30306EHl).A00;
                if (lithoView6 == null) {
                    return;
                }
                FbUserSession fbUserSession4 = c30306EHl.A00;
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c30306EHl.A01);
                C18P.A1I(fbUserSession4, migColorSchemeA0o);
                AnonymousClass337 anonymousClass337 = new AnonymousClass337();
                anonymousClass337.A00 = fbUserSession4;
                anonymousClass337.A01 = migColorSchemeA0o;
                c31961EwR = anonymousClass337;
                lithoView = lithoView6;
            } else {
                if (!(this instanceof C30301EHg)) {
                    return;
                }
                C30301EHg c30301EHg = (C30301EHg) this;
                LithoView lithoView7 = (LithoView) ((AbstractC30302EHh) c30301EHg).A00;
                InterfaceC36408HRi interfaceC36408HRiA022 = c30301EHg.A02();
                if (lithoView7 == null || interfaceC36408HRiA022 == null) {
                    return;
                }
                FbUserSession fbUserSession5 = c30301EHg.A01;
                C33833FwZ c33833FwZ = new C33833FwZ(c30301EHg);
                MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(c30301EHg.A02);
                C18P.A1J(fbUserSession5, migColorSchemeA0o2);
                C31961EwR c31961EwR2 = new C31961EwR();
                c31961EwR2.A00 = fbUserSession5;
                c31961EwR2.A01 = interfaceC36408HRiA022;
                c31961EwR2.A03 = migColorSchemeA0o2;
                c31961EwR2.A02 = c33833FwZ;
                c31961EwR = c31961EwR2;
                lithoView = lithoView7;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c22619Aoe = c31961EwR;
            lithoView2 = lithoView;
        }
        lithoView2.A10(c22619Aoe);
    }

    public final InterfaceC36408HRi A02() {
        EH0 eh0;
        ImmutableList immutableList;
        MontageBucket montageBucket = this.A01;
        if (montageBucket == null || (eh0 = this.A02) == null || (immutableList = eh0.A01) == null || montageBucket.A00 >= immutableList.size()) {
            return null;
        }
        EH0 eh02 = this.A02;
        if (eh02 == null) {
            C24750yX.A0F(eh02);
        }
        ImmutableList immutableList2 = eh02.A01;
        MontageBucket montageBucket2 = this.A01;
        if (montageBucket2 == null) {
            C24750yX.A0F(montageBucket2);
        }
        return (InterfaceC36408HRi) immutableList2.get(montageBucket2.A00);
    }

    public void A03() {
        View view = this.A00;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    public void A04() {
        A06(this.A01, this.A02);
    }

    public void A05() {
        A00();
        View view = this.A00;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public void A06(MontageBucket montageBucket, EH0 eh0) {
        C02M.A04(AbstractC34521e6.A00(getClass()), "bind", "%s.%s", -1919345462);
        try {
            MontageBucket montageBucket2 = this.A01;
            this.A01 = montageBucket;
            this.A02 = eh0;
            boolean zA09 = A09();
            if (zA09) {
                A00();
                A08(eh0);
            }
            if (!C24750yX.areEqual(montageBucket2, montageBucket) && (this instanceof C30301EHg)) {
                ((C30301EHg) this).A00 = false;
            }
            if (zA09) {
                A05();
            } else {
                A03();
            }
            C02M.A00(1127783510);
        } catch (Throwable th) {
            C02M.A00(1549982125);
            throw th;
        }
    }

    public void A07(MontageCard montageCard) {
        if (A09()) {
            A00();
        }
    }

    public boolean A09() {
        MontageBucket montageBucket;
        MontageCard montageCardA0r;
        MontageMetadata montageMetadata;
        MontageBucket montageBucket2;
        MontageCard montageCardA0r2;
        MontageMetadata montageMetadata2;
        MontageCard montageCard;
        MontageCard montageCardA0r3;
        MontageBucket montageBucket3;
        MontageCard montageCardA0r4;
        MontageMetadata montageMetadata3;
        MontageCard montageCardA0r5;
        MontageBucket montageBucket4;
        MontageCard montageCardA0r6;
        MontageMetadata montageMetadata4;
        InterfaceC36408HRi interfaceC36408HRiA02;
        if (this instanceof C30304EHj) {
            C30304EHj c30304EHj = (C30304EHj) this;
            if (!AbstractC879047q.A00(c30304EHj.A04) && ((interfaceC36408HRiA02 = c30304EHj.A02()) == null || interfaceC36408HRiA02.Aoa() == null || interfaceC36408HRiA02.Aoa().isEmpty())) {
                return false;
            }
        } else if (!(this instanceof F1a)) {
            if (this instanceof C30301EHg) {
                C30301EHg c30301EHg = (C30301EHg) this;
                return (c30301EHg.A00 || (montageBucket4 = ((AbstractC30302EHh) c30301EHg).A01) == null || (montageCardA0r6 = ECF.A0r(montageBucket4)) == null || (montageMetadata4 = montageCardA0r6.A0A) == null || montageMetadata4.A06 == null) ? false : true;
            }
            if (this instanceof C30311EHq) {
                C30311EHq c30311EHq = (C30311EHq) this;
                MontageCard montageCardA00 = C30311EHq.A00(c30311EHq);
                if (montageCardA00 == null || montageCardA00.A02 == 2) {
                    return false;
                }
                C30344EJb c30344EJb = (C30344EJb) C273418w.A0D(c30311EHq.A06);
                C868442g c868442g = c30311EHq.A0B;
                FbUserSession fbUserSession = c30311EHq.A04;
                c30311EHq.A02 = c30344EJb.A00(fbUserSession, c868442g.A00(fbUserSession), montageCardA00);
                AbstractC165617oR.A19(c30311EHq.A09, fbUserSession, 0);
                return AbstractC93754aD.A1Z(C1CO.A03(), 72341422656920455L);
            }
            if (this instanceof C30310EHp) {
                MontageBucket montageBucket5 = this.A01;
                return (montageBucket5 == null || ECF.A0r(montageBucket5) == null || !ECF.A0r(this.A01).A0Q) ? false : true;
            }
            if (this instanceof C30308EHn) {
                return this.A06.A02().A08;
            }
            if (this instanceof C30306EHl) {
                C30306EHl c30306EHl = (C30306EHl) this;
                MontageBucket montageBucket6 = ((AbstractC30302EHh) c30306EHl).A01;
                if (montageBucket6 == null || ECF.A0r(montageBucket6) == null || (montageBucket3 = ((AbstractC30302EHh) c30306EHl).A01) == null || (montageCardA0r4 = ECF.A0r(montageBucket3)) == null || (montageMetadata3 = montageCardA0r4.A0A) == null || montageMetadata3.A0V || !montageMetadata3.A08.contains(AbstractC30330EIm.A00[0]) || c30306EHl.A02() == null) {
                    return false;
                }
                C273418w.A0G(c30306EHl.A02);
                FbUserSession fbUserSession2 = c30306EHl.A00;
                if (!C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, 0), 72341328168164117L)) {
                    return false;
                }
                MontageBucket montageBucket7 = ((AbstractC30302EHh) c30306EHl).A01;
                if (montageBucket7 != null && (montageCardA0r5 = ECF.A0r(montageBucket7)) != null) {
                    long jA09 = AbstractC93734aB.A09(montageCardA0r5.A0G);
                    long jA01 = AbstractC76803hP.A01(fbUserSession2);
                    EnumC143056mU enumC143056mU = c30306EHl.A04;
                    if (enumC143056mU == null) {
                        enumC143056mU = EnumC143056mU.A0X;
                    }
                    C34351GJl.A00(EnumC81693qi.A0C, C2KN.A05, C2KO.A04, C2KS.A06, null, (C34351GJl) C273418w.A0D(((FwR) C273418w.A0D(c30306EHl.A03)).A00), new MessengerStoryViewerLoggerData(enumC143056mU, Long.valueOf(jA09), null, null, jA01, false));
                }
            } else {
                if (this instanceof C30303EHi) {
                    return A02() != null && EIL.A00(A02()) == C0RG.A00;
                }
                if (this instanceof C30307EHm) {
                    MontageBucket montageBucket8 = this.A01;
                    if (montageBucket8 == null || (montageCardA0r3 = ECF.A0r(montageBucket8)) == null || !montageCardA0r3.A0Q || montageCardA0r3.A02 == 3) {
                        return false;
                    }
                    EHW ehw = this.A06;
                    if (ehw.A02().A0D || ehw.A02().A06) {
                        return false;
                    }
                    return ehw.A02().A04;
                }
                C30309EHo c30309EHo = (C30309EHo) this;
                MontageBucket montageBucket9 = ((AbstractC30302EHh) c30309EHo).A01;
                if (montageBucket9 == null || ECF.A0r(montageBucket9) == null || (montageBucket = ((AbstractC30302EHh) c30309EHo).A01) == null || (montageCardA0r = ECF.A0r(montageBucket)) == null || (montageMetadata = montageCardA0r.A0A) == null || c30309EHo.A02() == null || !montageMetadata.A0V) {
                    return false;
                }
                AbstractC272018e.A05(83179);
                FbUserSession fbUserSession3 = c30309EHo.A00;
                if (C18N.A1X(AbstractC93734aB.A0o(fbUserSession3, 0), 72340842837383125L) || (montageBucket2 = ((AbstractC30302EHh) c30309EHo).A01) == null || (montageCardA0r2 = ECF.A0r(montageBucket2)) == null || (montageMetadata2 = montageCardA0r2.A0A) == null || !montageMetadata2.A0V) {
                    return false;
                }
                Integer numA00 = ((C30344EJb) C273418w.A0D(c30309EHo.A03)).A00(fbUserSession3, ((C868442g) C273418w.A0D(c30309EHo.A02)).A00(fbUserSession3), montageCardA0r2);
                InterfaceC36408HRi interfaceC36408HRiA022 = c30309EHo.A02();
                if (interfaceC36408HRiA022 != null && (montageCard = ((EIG) interfaceC36408HRiA022).A01) != null && montageCard.A02 == 1) {
                    C0M4 c0m4 = c30309EHo.A05.A00;
                    if (C18N.A1X(C1CO.A04(c0m4), 72341422656920455L)) {
                        c0m4.get();
                        if (!C18N.A1X(C1CO.A05(fbUserSession3), 72341422657510285L)) {
                            return false;
                        }
                    }
                }
                if (montageCardA0r2.A02 != 2 && (numA00 == C0RG.A0Y || numA00 == C0RG.A0N)) {
                    C0M4 c0m42 = c30309EHo.A05.A00;
                    if (C18N.A1X(C1CO.A04(c0m42), 72341422656920455L)) {
                        c0m42.get();
                        if (C18N.A1X(C1CO.A05(fbUserSession3), 72341422657510285L)) {
                            return false;
                        }
                    }
                }
                C0M4 c0m43 = c30309EHo.A04.A00;
                if (!((C36251hR) c0m43.get()).A00() && !C18N.A1X(((C36251hR) c0m43.get()).A00, 36322959329218092L)) {
                    C273418w.A0G(c30309EHo.A06);
                    C1BN.A09();
                    if (!C18N.A1X(C1CO.A03(), 72341474196528071L)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:360:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:383:? A[RETURN, SYNTHETIC] */
    @Override // p000X.HN9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CFd(MontageViewerPageFragmentModel montageViewerPageFragmentModel, MontageViewerPageFragmentModel montageViewerPageFragmentModel2) {
        int i;
        View view;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        long j;
        ViewPropertyAnimator startDelay;
        MontageCard montageCardA0r;
        MontageCard montageCardA0r2;
        int i2;
        View view2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha2;
        long j2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha3;
        long j3;
        ViewPropertyAnimator startDelay2;
        ViewPropertyAnimator viewPropertyAnimatorAlpha4;
        long j4;
        ViewPropertyAnimator viewPropertyAnimatorAlpha5;
        long j5;
        if (!(this instanceof C30311EHq)) {
            if (this instanceof F1a) {
                C24750yX.A0I(montageViewerPageFragmentModel, montageViewerPageFragmentModel2);
                if (montageViewerPageFragmentModel.A0C == montageViewerPageFragmentModel2.A0C || this.A01 == null || this.A02 == null) {
                    return;
                }
                A04();
                return;
            }
            if (this instanceof C30310EHp) {
                C30310EHp c30310EHp = (C30310EHp) this;
                MontageCard montageCard = c30310EHp.A00;
                if (montageCard == null || !montageCard.A0Q) {
                    return;
                }
                View view3 = ((AbstractC30302EHh) c30310EHp).A00;
                i = 8;
                i2 = 0;
                if (view3 != null) {
                    boolean z = montageViewerPageFragmentModel2.A08;
                    if (z != montageViewerPageFragmentModel.A08) {
                        if (z) {
                            view3.setVisibility(8);
                        } else {
                            view3.setVisibility(0);
                        }
                    }
                    boolean z2 = montageViewerPageFragmentModel.A0C;
                    boolean z3 = montageViewerPageFragmentModel2.A0C;
                    if (z2 != z3) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
                        if (z3) {
                            viewPropertyAnimatorAlpha4 = viewPropertyAnimatorAnimate.alpha(0.0f);
                            j4 = 300;
                        } else {
                            viewPropertyAnimatorAlpha4 = viewPropertyAnimatorAnimate.alpha(1.0f);
                            j4 = 0;
                        }
                        viewPropertyAnimatorAlpha4.setStartDelay(j4).start();
                    }
                }
                if (!montageViewerPageFragmentModel2.A0D) {
                    if (montageViewerPageFragmentModel.A0D) {
                        c30310EHp.A04();
                        view2 = ((AbstractC30302EHh) c30310EHp).A00;
                        if (view2 == null) {
                            view2.setVisibility(i2);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (montageViewerPageFragmentModel.A0D) {
                    return;
                }
                c30310EHp.A04();
                view = ((AbstractC30302EHh) c30310EHp).A00;
                if (view == null) {
                    return;
                }
            } else {
                if (this instanceof C30308EHn) {
                    C30308EHn c30308EHn = (C30308EHn) this;
                    C18O.A1K(montageViewerPageFragmentModel, 0, montageViewerPageFragmentModel2);
                    if (!montageViewerPageFragmentModel2.A08) {
                        if (montageViewerPageFragmentModel.A08) {
                            c30308EHn.A04();
                            AbstractC93754aD.A17(((AbstractC30302EHh) c30308EHn).A00);
                            return;
                        }
                        return;
                    }
                    if (montageViewerPageFragmentModel.A08) {
                        return;
                    }
                    c30308EHn.A04();
                    View view4 = ((AbstractC30302EHh) c30308EHn).A00;
                    if (view4 != null) {
                        view4.setVisibility(0);
                        c30308EHn.A0A(c30308EHn.A00);
                        return;
                    }
                    return;
                }
                if (this instanceof C30306EHl) {
                    C24750yX.A0I(montageViewerPageFragmentModel, montageViewerPageFragmentModel2);
                    View view5 = this.A00;
                    if (view5 == null) {
                        return;
                    }
                    boolean z4 = montageViewerPageFragmentModel.A0C;
                    boolean z5 = montageViewerPageFragmentModel2.A0C;
                    if (z4 == z5) {
                        return;
                    }
                    ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view5.animate();
                    if (z5) {
                        if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha3 = viewPropertyAnimatorAnimate2.alpha(0.0f)) == null) {
                            return;
                        } else {
                            j3 = 300;
                        }
                    } else if (viewPropertyAnimatorAnimate2 == null || (viewPropertyAnimatorAlpha3 = viewPropertyAnimatorAnimate2.alpha(1.0f)) == null) {
                        return;
                    } else {
                        j3 = 0;
                    }
                    startDelay2 = viewPropertyAnimatorAlpha3.setStartDelay(j3);
                    if (startDelay2 == null) {
                        return;
                    }
                } else if (this instanceof C30307EHm) {
                    i = 0;
                    C18O.A1K(montageViewerPageFragmentModel, 0, montageViewerPageFragmentModel2);
                    MontageBucket montageBucket = this.A01;
                    if (montageBucket == null || (montageCardA0r2 = ECF.A0r(montageBucket)) == null || !montageCardA0r2.A0Q) {
                        return;
                    }
                    View view6 = this.A00;
                    i2 = 8;
                    if (view6 != null) {
                        boolean z6 = montageViewerPageFragmentModel2.A08;
                        if (z6 != montageViewerPageFragmentModel.A08) {
                            if (z6) {
                                view6.setVisibility(8);
                            } else {
                                view6.setVisibility(0);
                            }
                        }
                        boolean z7 = montageViewerPageFragmentModel.A0C;
                        boolean z8 = montageViewerPageFragmentModel2.A0C;
                        if (z7 != z8) {
                            ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view6.animate();
                            if (z8) {
                                viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate3.alpha(0.0f);
                                j2 = 300;
                            } else {
                                viewPropertyAnimatorAlpha2 = viewPropertyAnimatorAnimate3.alpha(1.0f);
                                j2 = 0;
                            }
                            viewPropertyAnimatorAlpha2.setStartDelay(j2).start();
                        }
                    }
                    if (montageViewerPageFragmentModel2.A0D) {
                        if (montageViewerPageFragmentModel.A0D) {
                            return;
                        }
                        A04();
                        view2 = this.A00;
                        if (view2 == null) {
                        }
                    } else {
                        if (!montageViewerPageFragmentModel.A0D) {
                            return;
                        }
                        A04();
                        view = this.A00;
                        if (view == null) {
                        }
                    }
                } else {
                    if (!(this instanceof C30309EHo)) {
                        return;
                    }
                    i = 0;
                    C18O.A1K(montageViewerPageFragmentModel, 0, montageViewerPageFragmentModel2);
                    MontageBucket montageBucket2 = this.A01;
                    if (montageBucket2 == null || ECF.A0r(montageBucket2) == null) {
                        return;
                    }
                    MontageBucket montageBucket3 = this.A01;
                    if ((montageBucket3 != null && (montageCardA0r = ECF.A0r(montageBucket3)) != null && !montageCardA0r.A0Q) || (view = this.A00) == null) {
                        return;
                    }
                    boolean z9 = montageViewerPageFragmentModel.A0C;
                    boolean z10 = montageViewerPageFragmentModel2.A0C;
                    if (z9 != z10) {
                        ViewPropertyAnimator viewPropertyAnimatorAnimate4 = view.animate();
                        if (z10) {
                            if (viewPropertyAnimatorAnimate4 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate4.alpha(0.0f)) != null) {
                                j = 300;
                                startDelay = viewPropertyAnimatorAlpha.setStartDelay(j);
                                if (startDelay != null) {
                                    startDelay.start();
                                }
                            }
                        } else if (viewPropertyAnimatorAnimate4 != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate4.alpha(1.0f)) != null) {
                            j = 0;
                            startDelay = viewPropertyAnimatorAlpha.setStartDelay(j);
                            if (startDelay != null) {
                            }
                        }
                    }
                    if (montageViewerPageFragmentModel2.A0D) {
                        if (montageViewerPageFragmentModel.A0D) {
                            return;
                        }
                        A04();
                        i = 8;
                    } else if (!montageViewerPageFragmentModel.A0D) {
                        return;
                    } else {
                        A04();
                    }
                }
            }
            view.setVisibility(i);
            return;
        }
        C24750yX.A0I(montageViewerPageFragmentModel, montageViewerPageFragmentModel2);
        View view7 = this.A00;
        if (view7 == null) {
            return;
        }
        boolean z11 = montageViewerPageFragmentModel.A0C;
        boolean z12 = montageViewerPageFragmentModel2.A0C;
        if (z11 == z12) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate5 = view7.animate();
        if (z12) {
            viewPropertyAnimatorAlpha5 = viewPropertyAnimatorAnimate5.alpha(0.0f);
            j5 = 300;
        } else {
            viewPropertyAnimatorAlpha5 = viewPropertyAnimatorAnimate5.alpha(1.0f);
            j5 = 0;
        }
        startDelay2 = viewPropertyAnimatorAlpha5.setStartDelay(j5);
        startDelay2.start();
    }
}
