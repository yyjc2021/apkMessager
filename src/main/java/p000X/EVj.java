package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.search.capsection.CapSectionParam;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.collect.SingletonImmutableSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.enums.EnumEntries;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVj extends C62082rd {
    public static final String __redex_internal_original_name = "MessagingSearchCapSectionFragment";
    public int A00;
    public int A01;
    public FbUserSession A02;
    public C0M4 A03;
    public LithoView A04;
    public C44101wk A05;
    public C51982Sb A06;
    public DataSourceIdentifier A07;
    public FN5 A08;
    public GK7 A09;
    public HRI A0A;
    public C30231EEc A0B;
    public C34702Gdu A0C;
    public ELO A0D;
    public InterfaceC36401HRb A0E;
    public String A0I;
    public String A0J;
    public String A0K;
    public List A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public int A0R;
    public C0M4 A0S;
    public LithoView A0T;
    public CapSectionParam A0U;
    public InterfaceC36423HSd A0V;
    public C35347GqU A0W;
    public boolean A0X;
    public boolean A0Y;
    public final C273418w A0a = AbstractC22354AkF.A0A();
    public final C273418w A0c = AbstractC165607oQ.A0J();
    public final C273418w A0b = ECG.A0H();
    public final AtomicBoolean A0f = new AtomicBoolean(false);
    public ImmutableList A0H = C18N.A0c();
    public ImmutableList A0G = C18N.A0c();
    public final C273418w A0Z = C273318u.A00(98638);
    public ImmutableList A0F = C18N.A0c();
    public final C31770EsN A0e = new C31770EsN(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0, 63);
    public final HNU A0d = new C35303Gpl(this);
    public final E87 A0g = new C35307Gpp(this);

    public static final InterfaceC36423HSd A01(EVj eVj, G48 g48) {
        InterfaceC36423HSd interfaceC36423HSd = eVj.A0V;
        String str = g48.A03;
        if (str == null) {
            if (interfaceC36423HSd != null) {
                return interfaceC36423HSd;
            }
            str = "";
        }
        return new ELV(str);
    }

    public static final void A02(EVj eVj) {
        C0M4 c0m4 = eVj.A0S;
        if (c0m4 != null) {
            C30237EEj c30237EEj = (C30237EEj) c0m4.get();
            String str = eVj.A0I;
            if (str == null) {
                str = "";
            }
            String str2 = eVj.A0K;
            boolean zA06 = false;
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            z3 = false;
            ImmutableList immutableListM411of = null;
            boolean z4 = false;
            ArrayList arrayList = null;
            C2B8 c2b8 = C2B8.A0S;
            int iA00 = -1;
            FN5 fn5 = eVj.A08;
            if (fn5 != null) {
                AbstractC33287Fn2 abstractC33287Fn2 = AbstractC33287Fn2.$redex_init_class;
                switch (fn5.ordinal()) {
                    case 12:
                        C31770EsN c31770EsN = eVj.A0e;
                        if (c31770EsN != null) {
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (String str3 : c31770EsN.A04) {
                                if (str3.length() != 0) {
                                    arrayListA0t.add(str3);
                                }
                            }
                            if (!arrayListA0t.isEmpty()) {
                                arrayList = arrayListA0t;
                            }
                        }
                        iA00 = C2B8.A0X.A00();
                        z3 = true;
                        break;
                    case 13:
                        iA00 = C2B8.A0U.A00();
                        z4 = true;
                        break;
                    case 14:
                        iA00 = C2B8.A0V.A00();
                        z = true;
                        break;
                    case 21:
                        iA00 = C2B8.A0T.A00();
                        zA06 = ECH.A0R(eVj.A0b).A06();
                        break;
                    case 26:
                        iA00 = C2B8.A06.A00();
                        z2 = true;
                        break;
                    case 36:
                        iA00 = C2B8.A0b.A00();
                        immutableListM411of = ImmutableList.m411of((Object) 18);
                        break;
                }
            }
            C32831Fcy c32831Fcy = new C32831Fcy();
            c32831Fcy.A02 = str;
            c32831Fcy.A03 = str2;
            c32831Fcy.A01 = c2b8;
            c32831Fcy.A00 = iA00;
            c32831Fcy.A06 = zA06;
            c32831Fcy.A0G = false;
            c32831Fcy.A0B = z3;
            c32831Fcy.A0H = z3;
            c32831Fcy.A0D = false;
            c32831Fcy.A0I = z4;
            c32831Fcy.A09 = z;
            c32831Fcy.A0F = false;
            c32831Fcy.A0A = z2;
            c32831Fcy.A0E = false;
            c32831Fcy.A04 = immutableListM411of;
            c32831Fcy.A0J = false;
            c32831Fcy.A08 = false;
            c32831Fcy.A07 = false;
            c32831Fcy.A0C = false;
            c32831Fcy.A05 = arrayList;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c30237EEj.A0D(null, new C35300Gpi(eVj), c32831Fcy);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0211  */
    @Override // p000X.C62082rd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1S(Bundle bundle) {
        int iOrdinal;
        C51b c51b;
        ImmutableSet immutableSetBuild;
        FbUserSession fbUserSessionA0L;
        EL0 el0;
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null) {
            Parcelable parcelable = bundle2.getParcelable("cap_section_param");
            if (parcelable == null) {
                throw AnonymousClass001.A0P("CapSectionParam is null!");
            }
            CapSectionParam capSectionParam = (CapSectionParam) parcelable;
            this.A0U = capSectionParam;
            if (capSectionParam != null) {
                this.A0K = capSectionParam.A06;
                this.A0I = capSectionParam.A04;
                this.A0Q = capSectionParam.A0A;
                this.A0Y = capSectionParam.A08;
                this.A0P = capSectionParam.A09;
                this.A0O = capSectionParam.A07;
                EnumEntries enumEntries = FN5.A01;
                this.A08 = AbstractC30235EEh.A00(capSectionParam.A03);
                this.A0J = capSectionParam.A05;
                this.A01 = capSectionParam.A01;
                this.A00 = capSectionParam.A00;
                this.A0R = capSectionParam.A02;
            }
        }
        FN5 fn5 = this.A08;
        if (fn5 == null) {
            iOrdinal = -1;
        } else {
            AbstractC33287Fn2 abstractC33287Fn2 = AbstractC33287Fn2.$redex_init_class;
            iOrdinal = fn5.ordinal();
            if (iOrdinal == 13) {
                ImmutableSet immutableSet = GK7.A03;
                c51b = C51b.A0U;
                immutableSetBuild = new SingletonImmutableSet(c51b);
                this.A09 = new GK7(immutableSetBuild, "DOUBLE_SERVER_QUERY_PRIMARY");
                this.A0N = true;
                this.A0M = !this.A0O;
                fbUserSessionA0L = C18P.A0L(this);
                this.A02 = fbUserSessionA0L;
                if (fbUserSessionA0L == null) {
                }
            } else if (iOrdinal == 12) {
                C1F6 c1f6A17 = ECF.A17();
                c1f6A17.A08(C51b.A0R);
                if (!this.A0P || this.A0O) {
                    c1f6A17.A08(C51b.A07);
                }
                ImmutableSet immutableSet2 = GK7.A03;
                immutableSetBuild = c1f6A17.build();
                C24750yX.A0C(immutableSetBuild);
                this.A09 = new GK7(immutableSetBuild, "DOUBLE_SERVER_QUERY_PRIMARY");
                this.A0N = true;
                this.A0M = !this.A0O;
                fbUserSessionA0L = C18P.A0L(this);
                this.A02 = fbUserSessionA0L;
                if (fbUserSessionA0L == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A03 = AbstractC29061Hl.A02(fbUserSessionA0L, 49281);
                ELO elo = (ELO) AbstractC272018e.A05(98590);
                this.A0D = elo;
                if (elo != null) {
                    if (this.A02 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    ELO.A00(elo);
                    C44811xz c44811xz = elo.A00;
                    Preconditions.checkNotNull(c44811xz);
                    c44811xz.A04(false);
                    elo.A00.A05(false);
                }
                Context contextA02 = AbstractC22354AkF.A02(this, 148020);
                FbUserSession fbUserSession = this.A02;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C34702Gdu c34702Gdu = new C34702Gdu();
                c34702Gdu.A00 = contextA02;
                c34702Gdu.A01 = fbUserSession;
                ECG.A19(99280);
                c34702Gdu.A09 = new GB3(fbUserSession, contextA02);
                c34702Gdu.A07 = AbstractC29061Hl.A02(fbUserSession, 99156);
                c34702Gdu.A05 = C273318u.A00(164285);
                c34702Gdu.A06 = C273318u.A00(481);
                c34702Gdu.A04 = C273318u.A00(164216);
                ECG.A19(99161);
                c34702Gdu.A0A = new GJ5(contextA02, fbUserSession, new C35416Grg(c34702Gdu), true);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                this.A0C = c34702Gdu;
                FbUserSession fbUserSession2 = this.A02;
                if (fbUserSession2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C273418w c273418wA02 = AbstractC29061Hl.A02(fbUserSession2, 99238);
                this.A0S = c273418wA02;
                if (C273418w.A0D(c273418wA02) != null) {
                    C0M4 c0m4 = this.A0S;
                    if (c0m4 == null) {
                        C24750yX.A0O("msysServerSearchFetcher");
                        throw C0RU.createAndThrow();
                    }
                    ((C30237EEj) c0m4.get()).A0C(requireContext());
                }
                C31770EsN c31770EsN = this.A0e;
                if (c31770EsN != null) {
                    C34421dv c34421dv = C34323GIe.A03;
                    ArrayList arrayListA0g = AbstractC12100Xa.A0g(AbstractC34392GLp.A00(requireContext()));
                    C24750yX.A0G(arrayListA0g, 0);
                    c31770EsN.A02 = arrayListA0g;
                }
                AbstractC272018e.A05(98582);
                GK7 gk7 = this.A09;
                if (gk7 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                String str = gk7.A01;
                switch (str.hashCode()) {
                    case 849749245:
                        if (!str.equals("DOUBLE_SERVER_QUERY_PRIMARY")) {
                            el0 = EL0.A0o;
                            break;
                        } else {
                            el0 = EL0.A0q;
                            break;
                        }
                    case 914460483:
                        if (str.equals("SINGLE_SERVER_QUERY")) {
                            el0 = EL0.A0w;
                            break;
                        }
                        break;
                    case 1589883311:
                        if (str.equals("DOUBLE_SERVER_QUERY_SECONDARY")) {
                            el0 = EL0.A0r;
                            break;
                        }
                        break;
                }
                this.A0V = el0;
                Context context = getContext();
                FbUserSession fbUserSession3 = this.A02;
                FN5 fn52 = this.A08;
                if (context != null && fbUserSession3 != null && fn52 != null) {
                    this.A0W = new C35347GqU(context, null, fbUserSession3, C30236EEi.A00((C30236EEi) C273418w.A0D(this.A0Z), fn52.loggingName).A00, fn52, null, null, this.A0A, null, Integer.valueOf(this.A0R), null);
                }
                GK7 gk72 = this.A09;
                if (gk72 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                this.A07 = AbstractC33303FnJ.A00(gk72);
                C34702Gdu c34702Gdu2 = this.A0C;
                if (this.A0O && c34702Gdu2 != null) {
                    C273418w.A0E(this.A0a).execute(new RunnableC35996HAq(this));
                    c34702Gdu2.A08 = new C33885Fxa(this);
                }
                if (this.A0P) {
                    FN5 fn53 = this.A08;
                    if (fn53 != null) {
                        AbstractC33287Fn2 abstractC33287Fn22 = AbstractC33287Fn2.$redex_init_class;
                        int iOrdinal2 = fn53.ordinal();
                        if (iOrdinal2 == 21 ? !ECH.A0R(this.A0b).A06() : !(iOrdinal2 == 13 || iOrdinal2 == 12 || iOrdinal2 == 14 || iOrdinal2 == 26)) {
                            C34702Gdu c34702Gdu3 = this.A0C;
                            if (c34702Gdu3 != null) {
                                c34702Gdu3.A03 = new C34692Gdk(this, 12);
                                c34702Gdu3.AEA();
                                String str2 = this.A0I;
                                if (str2 != null && !AbstractC18130li.A0Q(str2)) {
                                    G65 g65 = new G65();
                                    String str3 = this.A0I;
                                    GK7 gk73 = this.A09;
                                    if (gk73 != null) {
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        int i = this.A01;
                                        int i2 = this.A00;
                                        String str4 = this.A0K;
                                        ImmutableList immutableListM410of = ImmutableList.m410of();
                                        FN5 fn54 = this.A08;
                                        if (fn54 != null) {
                                            AbstractC33287Fn2 abstractC33287Fn23 = AbstractC33287Fn2.$redex_init_class;
                                            int iOrdinal3 = fn54.ordinal();
                                            String str5 = iOrdinal3 != 13 ? iOrdinal3 != 12 ? iOrdinal3 == 14 ? "UNIVERSAL_CM_THREADS" : "UNIVERSAL_ALL" : "UNIVERSAL_MORE_PEOPLE" : "UNIVERSAL_BUSINESS";
                                            RegularImmutableSet regularImmutableSet = RegularImmutableSet.A05;
                                            String str6 = g65.A04;
                                            C32814Fca c32814Fca = new C32814Fca();
                                            c32814Fca.A06 = str3;
                                            c32814Fca.A02 = gk73;
                                            c32814Fca.A01 = i;
                                            c32814Fca.A00 = i2;
                                            c32814Fca.A08 = str4;
                                            c32814Fca.A03 = immutableListM410of;
                                            c32814Fca.A07 = str5;
                                            c32814Fca.A04 = regularImmutableSet;
                                            c32814Fca.A05 = str6;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            C34702Gdu c34702Gdu4 = this.A0C;
                                            if (c34702Gdu4 != null && c34702Gdu4.A03 != null) {
                                                C2AH c2ahA00 = c34702Gdu4.A09.A00(c32814Fca);
                                                C24750yX.A0K(c2ahA00, "null cannot be cast to non-null type com.google.common.util.concurrent.ListenableFuture<com.google.common.collect.ImmutableList<com.facebook.messaging.search.data.fetch.BlendedSearchResultUnit>>");
                                                C4G2 c4g2 = c34702Gdu4.A03;
                                                if (c4g2 != null) {
                                                    c4g2.CD3(c2ahA00, c32814Fca);
                                                }
                                                C30616EWi c30616EWi = new C30616EWi(c34702Gdu4, c32814Fca, 16);
                                                c34702Gdu4.A02 = new C475727j(c30616EWi, c2ahA00);
                                                C1E6.A0E(c30616EWi, c2ahA00, AbstractC93734aB.A1F(16398));
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            A02(this);
                        }
                    }
                    List list = this.A0L;
                    if (list == null || c31770EsN == null) {
                        return;
                    }
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) list);
                    C24750yX.A0C(immutableListCopyOf);
                    c31770EsN.A02 = new ArrayList(immutableListCopyOf);
                    return;
                }
                return;
            }
        }
        ImmutableSet immutableSet3 = GK7.A03;
        c51b = iOrdinal != 14 ? C51b.A0T : C51b.A05;
        immutableSetBuild = new SingletonImmutableSet(c51b);
        this.A09 = new GK7(immutableSetBuild, "DOUBLE_SERVER_QUERY_PRIMARY");
        this.A0N = true;
        this.A0M = !this.A0O;
        fbUserSessionA0L = C18P.A0L(this);
        this.A02 = fbUserSessionA0L;
        if (fbUserSessionA0L == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1X() {
        boolean z;
        C31770EsN c31770EsN;
        String str;
        ImmutableList immutableListBuild;
        String str2;
        if (getContext() == null || this.A0T == null) {
            return;
        }
        F3L f3l = F3L.A01;
        ImmutableList immutableListA0n = ECH.A0n(this.A0G, this.A0H);
        C24750yX.A0C(immutableListA0n);
        ImmutableList immutableListBkr = f3l.Bkr(immutableListA0n);
        C35347GqU c35347GqU = this.A0W;
        if (c35347GqU != null) {
            if (immutableListBkr.isEmpty()) {
                immutableListBuild = C18N.A0c();
            } else {
                ImmutableList immutableListDFf = c35347GqU.DFf(null, ImmutableList.copyOf((Collection) immutableListBkr));
                ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                if (immutableListDFf.size() == 0) {
                    immutableListBuild = ImmutableList.m410of();
                } else {
                    int size = immutableListDFf.size();
                    for (int i = 0; i < size; i++) {
                        InterfaceC163557ke interfaceC163557ke = (InterfaceC163557ke) immutableListDFf.get(i);
                        EEv eEv = (EEv) immutableListBkr.get(i);
                        if (!(interfaceC163557ke instanceof C59I)) {
                            C24750yX.A0F(interfaceC163557ke);
                            C24750yX.A0F(eEv);
                            AbstractC272018e.A05(98602);
                            FbUserSession fbUserSessionA0L = this.A02;
                            if (fbUserSessionA0L == null) {
                                fbUserSessionA0L = C18P.A0L(this);
                                this.A02 = fbUserSessionA0L;
                            }
                            C24750yX.A0K(fbUserSessionA0L, "null cannot be cast to non-null type com.facebook.auth.usersession.FbUserSession");
                            C30245EEt c30245EEt = new C30245EEt(fbUserSessionA0L, requireContext());
                            C24750yX.A0G(eEv, 0);
                            C5EG c5eg = new C5EG(interfaceC163557ke, c30245EEt, new ELQ(new EFU(null, eEv, null, null, null, null, null, i, i, true), 0));
                            AnonymousClass575 anonymousClass575 = new AnonymousClass575(interfaceC163557ke, c5eg);
                            C112635Pr c112635Pr = C5E8.A01;
                            FbUserSession fbUserSession = this.A02;
                            if (fbUserSession == null) {
                                throw AnonymousClass001.A0O();
                            }
                            C30236EEi c30236EEi = (C30236EEi) C273418w.A0D(this.A0Z);
                            FN5 fn5 = this.A08;
                            if (fn5 == null || (str2 = fn5.loggingName) == null) {
                                str2 = "";
                            }
                            C5E8 c5e8A00 = c112635Pr.A00(fbUserSession, C30236EEi.A00(c30236EEi, str2).A00, c5eg);
                            if (c5e8A00 != null) {
                                anonymousClass575 = new AnonymousClass575(anonymousClass575, c5e8A00);
                            }
                            interfaceC163557ke = anonymousClass575;
                        }
                        builderA0x.add((Object) interfaceC163557ke);
                    }
                    immutableListBuild = builderA0x.build();
                }
                C24750yX.A0C(immutableListBuild);
            }
            this.A0F = immutableListBuild;
        }
        if (this.A0N || (str = this.A0I) == null) {
            z = false;
        } else {
            boolean zA0Q = AbstractC18130li.A0Q(str);
            z = true;
            if (zA0Q) {
            }
        }
        this.A0X = z;
        C44101wk c44101wk = this.A05;
        if (c44101wk != null) {
            C26u c26uA01 = C26D.A01(c44101wk, null, 0);
            if (this.A08 == FN5.A0T && (c31770EsN = this.A0e) != null) {
                List<C34323GIe> list = c31770EsN.A02;
                for (C34323GIe c34323GIe : list) {
                    C0M4 c0m4 = this.A03;
                    if (c0m4 != null) {
                        ((C5TV) c0m4.get()).A0L(c34323GIe.A00);
                    }
                }
                c26uA01.A2P(new C24914BnT(this.A0g, AbstractC22361AkM.A0V(this), list));
            }
            C2Sd c2SdA05 = C2SV.A05(this.A05);
            C32120EzK c32120EzK = new C32120EzK();
            FbUserSession fbUserSession2 = this.A02;
            if (fbUserSession2 == null) {
                throw AnonymousClass001.A0O();
            }
            c32120EzK.A00 = fbUserSession2;
            c32120EzK.A04 = this.A0F;
            c32120EzK.A03 = AbstractC22361AkM.A0V(this);
            FN5 fn52 = this.A08;
            if (fn52 == null) {
                fn52 = FN5.A0P;
            }
            c32120EzK.A02 = fn52;
            c32120EzK.A07 = this.A0N;
            c32120EzK.A09 = this.A0Q;
            c32120EzK.A08 = this.A0Y;
            c32120EzK.A06 = this.A0X;
            c32120EzK.A01 = new C34954Gi7(this);
            c32120EzK.A05 = this.A0I;
            c2SdA05.A2W(c32120EzK);
            C51982Sb c51982SbACS = this.A06;
            if (c51982SbACS == null) {
                C2SW c2sw = new C2SW();
                c2sw.A07 = new C2SY(new C44241wy(), null, null, false, false);
                c2sw.A06 = C34961GiE.A00;
                c51982SbACS = c2sw.ACS();
                this.A06 = c51982SbACS;
            }
            C24750yX.A0K(c51982SbACS, "null cannot be cast to non-null type com.facebook.litho.sections.widget.ListRecyclerConfiguration");
            c2SdA05.A2Y(c51982SbACS);
            c2SdA05.A2P(new C1520479l());
            c2SdA05.A2a(true);
            c2SdA05.A0K();
            c26uA01.A2P(c2SdA05.A2N());
            LithoView lithoView = this.A0T;
            if (lithoView != null) {
                lithoView.A10(c26uA01.A00);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        int iA02 = C0DX.A02(1716337608);
        CustomLinearLayout customLinearLayout = new CustomLinearLayout(requireContext());
        customLinearLayout.setOrientation(1);
        AbstractC22355AkG.A15(customLinearLayout, -1);
        if (this.A0Q) {
            LithoView lithoView = new LithoView(customLinearLayout.getContext(), (AttributeSet) null);
            this.A04 = lithoView;
            ECI.A1C(lithoView, customLinearLayout);
        }
        LithoView lithoView2 = new LithoView(customLinearLayout.getContext(), (AttributeSet) null);
        this.A0T = lithoView2;
        customLinearLayout.addView(lithoView2, new LinearLayout.LayoutParams(-1, -1));
        this.A05 = new C44101wk(requireContext(), 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 6);
        C34421dv c34421dv = C34323GIe.A03;
        this.A0L = AbstractC34392GLp.A00(requireContext());
        customLinearLayout.setOnTouchListener(ViewOnTouchListenerC34516Gao.A00);
        LithoView lithoView3 = this.A0T;
        if (lithoView3 != null) {
            lithoView3.setImportantForAccessibility(1);
        }
        C0M4 c0m4 = this.A0Z.A00;
        C30236EEi c30236EEi = (C30236EEi) c0m4.get();
        if (this.A02 == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-896070738, iA02);
            throw illegalStateExceptionA0O;
        }
        FN5 fn5 = this.A08;
        String str2 = fn5 != null ? fn5.loggingName : null;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        this.A0B = C30236EEi.A00(c30236EEi, str2).A01;
        C30236EEi c30236EEi2 = (C30236EEi) c0m4.get();
        FN5 fn52 = this.A08;
        if (fn52 != null && (str = fn52.loggingName) != null) {
            str3 = str;
        }
        c30236EEi2.A01(str3, true);
        C0DX.A08(1453237848, iA02);
        return customLinearLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        String str;
        GJ5 gj5;
        InterfaceC76223ei interfaceC76223ei;
        int iA02 = C0DX.A02(1695809124);
        super.onDestroy();
        C0M4 c0m4 = this.A0S;
        if (c0m4 != null) {
            ((C30237EEj) c0m4.get()).A0B();
        }
        C30236EEi c30236EEi = (C30236EEi) C273418w.A0D(this.A0Z);
        FN5 fn5 = this.A08;
        if (fn5 == null || (str = fn5.loggingName) == null) {
            str = "";
        }
        c30236EEi.A01(str, false);
        this.A0B = null;
        C34702Gdu c34702Gdu = this.A0C;
        if (c34702Gdu == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(-313278511, iA02);
            throw illegalStateExceptionA0O;
        }
        c34702Gdu.AEA();
        C34702Gdu c34702Gdu2 = this.A0C;
        if (c34702Gdu2 != null && (interfaceC76223ei = (gj5 = c34702Gdu2.A0A).A00) != null) {
            ((C23K) gj5.A06.getValue()).A01(interfaceC76223ei);
        }
        this.A04 = null;
        this.A0T = null;
        C0DX.A08(-1454902380, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        ImmutableList immutableListA01;
        int iA02 = C0DX.A02(1020273608);
        super.onPause();
        C0M4 c0m4 = this.A03;
        if (c0m4 == null) {
            C24750yX.A0O("searchSessionManager");
            throw C0RU.createAndThrow();
        }
        C5TV c5tv = (C5TV) c0m4.get();
        String str = this.A0I;
        FN5 fn5 = this.A08;
        ELO elo = this.A0D;
        ImmutableList immutableListM410of = (elo == null || elo.A01() == null) ? ImmutableList.m410of() : elo.A01();
        C30231EEc c30231EEc = this.A0B;
        if (c30231EEc == null) {
            immutableListA01 = C18N.A0c();
        } else {
            if (this.A02 == null) {
                throw AnonymousClass001.A0O();
            }
            immutableListA01 = c30231EEc.A01(this.A0F);
        }
        ImmutableList immutableListA0n = ECH.A0n(immutableListM410of, AbstractC30232EEd.A00(immutableListA01));
        C24750yX.A0C(immutableListA0n);
        c5tv.A0E(fn5, immutableListA0n, null, str);
        C0DX.A08(-1124066880, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C44101wk c44101wk;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A04;
        if (this.A0Q && lithoView != null && this.A0E != null && (c44101wk = this.A05) != null) {
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(c44101wk, false);
            c93934aXA0X.A2X(this.A0J);
            c93934aXA0X.A2T(AbstractC22361AkM.A0V(this));
            c93934aXA0X.A2P();
            c93934aXA0X.A2V(this.A0E);
            AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
        }
        A1X();
        View view2 = this.mView;
        C24750yX.A0K(view2, C18M.A00(0));
        C18P.A11(view2, AbstractC22361AkM.A0V(this));
        GwR.A00(this, ECI.A0a(), 9);
    }
}
