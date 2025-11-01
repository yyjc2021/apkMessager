package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.communitymessaging.model.CommunityMessagingFbGroupType;
import com.facebook.messaging.communitymessaging.model.Member;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.search.constants.DataSourceIdentifier;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.base.Platform;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.RegularImmutableSet;
import java.util.AbstractCollection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import redex.C$StoreFenceHelper;

/* renamed from: X.EzN, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C32123EzN extends AbstractC874845h {
    public static final MigColorScheme A0g;
    public static final C28061Ce A0h;
    public static final C28061Ce A0i;
    public static final C28061Ce A0j;
    public static final ImmutableList A0k;
    public static final Set A0l;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C2BJ A01;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C44811xz A02;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public C34441GSb A03;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public CommunityMessagingFbGroupType A04;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ThreadSummary A05;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public InterfaceC36398HQy A06;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public C2B8 A07;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public InterfaceC36305HNg A08;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public UBW A09;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public MigColorScheme A0A;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Predicate A0B;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0C;

    @Comparable(type = 5)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public ImmutableList A0D;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0E;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public ImmutableList A0F;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0G;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0H;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0I;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0J;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0K;

    @Comparable(type = 13)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public String A0L;

    @Comparable(type = 6)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public List A0M;

    @Comparable(type = 5)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public Set A0N;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0O;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0P;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Q;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0R;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0S;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0T;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0U;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0V;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0W;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0X;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Y;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0Z;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0a;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0b;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0c;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0d;

    @Comparable(type = 3)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public boolean A0e;

    @Comparable(type = 3)
    @Prop(optional = true, resType = EnumC680238d.NONE)
    public boolean A0f;

    static {
        C28061Ce c28061Ce = AbstractC28041Cc.A08;
        A0h = c28061Ce.A06("messenger_omnipicker_unsupported_footer_nux_closed");
        A0i = c28061Ce.A06("messenger_omnipicker_unsupported_footer_nux_impression");
        A0j = c28061Ce.A06("messenger_omnipicker_session_id");
        A0k = ImmutableList.m410of();
        A0l = AnonymousClass001.A0x();
        A0g = LightColorScheme.A00();
    }

    public C32123EzN() {
        super("OmnipickerSuggestionsSection");
        this.A0N = A0l;
        this.A0A = A0g;
        this.A0U = true;
        this.A0V = false;
        this.A0Y = false;
        this.A0Z = false;
        this.A0F = A0k;
        this.A0K = "";
        this.A0d = false;
        this.A0f = false;
    }

    public static C51502Pv A00(FbUserSession fbUserSession, C44101wk c44101wk, C2BJ c2bj, C34441GSb c34441GSb, InterfaceC36305HNg interfaceC36305HNg, MigColorScheme migColorScheme, String str, boolean z, boolean z2, boolean z3) {
        C32060EyK c32060EyK;
        int i;
        C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
        Ev1 ev1A07 = C32060EyK.A07(c44101wk);
        ev1A07.A2P(fbUserSession);
        ev1A07.A2Q(migColorScheme);
        if (!z) {
            ev1A07.A2R(true);
            c32060EyK = ev1A07.A01;
            c32060EyK.A0A = str;
            c32060EyK.A08 = interfaceC36305HNg;
            i = 2132032681;
        } else if (z2) {
            ev1A07.A2R(true);
            c32060EyK = ev1A07.A01;
            c32060EyK.A0A = str;
            c32060EyK.A08 = interfaceC36305HNg;
            i = 2132032668;
        } else {
            ev1A07.A2R(false);
            c32060EyK = ev1A07.A01;
            c32060EyK.A0A = str;
            i = 2132032709;
        }
        ev1A07.A2O(i);
        c32060EyK.A04 = c2bj;
        c32060EyK.A06 = c34441GSb;
        c32060EyK.A0B = z3;
        c51502PvA00.A05(Ev1.A06(ev1A07));
        return c51502PvA00;
    }

    @Override // p000X.AbstractC90174Ip
    public Object A0Q(C89744Gn c89744Gn, Object obj) {
        C48c c48cPutBoolean;
        C28061Ce c28061Ce;
        int iAtr;
        int i = c89744Gn.A01;
        if (i != -396433205) {
            if (i == 2032563062) {
                String str = (String) c89744Gn.A03[0];
                FbSharedPreferences fbSharedPreferencesA0W = ECH.A0W();
                C28061Ce c28061Ce2 = A0j;
                if (!AbstractC29281Ij.A0B(fbSharedPreferencesA0W.BGI(c28061Ce2, ""), str) && (iAtr = fbSharedPreferencesA0W.Atr((c28061Ce = A0i), 0)) < 2) {
                    C18O.A1H(fbSharedPreferencesA0W.edit(), c28061Ce, iAtr);
                    c48cPutBoolean = fbSharedPreferencesA0W.edit();
                    c48cPutBoolean.CkF(c28061Ce2, str);
                }
            }
            return null;
        }
        C44101wk c44101wk = (C44101wk) c89744Gn.A00.A00;
        FbSharedPreferences fbSharedPreferencesA0W2 = ECH.A0W();
        if (c44101wk.A0V() != null) {
            c44101wk.A0S(new C52122Sr(new Object[0], 0), "updateState:OmnipickerSuggestionsSection.hideFooterNux");
        }
        c48cPutBoolean = fbSharedPreferencesA0W2.edit().putBoolean(A0h, true);
        c48cPutBoolean.commit();
        return null;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0U(AbstractC64162vT abstractC64162vT, AbstractC64162vT abstractC64162vT2) {
        C32091Eyp c32091Eyp = (C32091Eyp) abstractC64162vT;
        C32091Eyp c32091Eyp2 = (C32091Eyp) abstractC64162vT2;
        c32091Eyp2.A01 = c32091Eyp.A01;
        c32091Eyp2.A00 = c32091Eyp.A00;
    }

    @Override // p000X.AbstractC90174Ip
    public void A0a(C44101wk c44101wk) {
        C32091Eyp c32091Eyp = (C32091Eyp) super.A03;
        Object objA05 = AbstractC272018e.A05(99480);
        if (objA05 != null) {
            c32091Eyp.A00 = (C34399GPn) objA05;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03ca  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0413 A[PHI: r53
      0x0413: PHI (r53v14 boolean) = (r53v7 boolean), (r53v15 boolean) binds: [B:129:0x0411, B:127:0x040d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0440 A[PHI: r15
      0x0440: PHI (r15v6 boolean) = (r15v3 boolean), (r15v7 boolean) binds: [B:244:0x06f8, B:149:0x043f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0492  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0700 A[PHI: r53
      0x0700: PHI (r53v13 boolean) = (r53v7 boolean), (r53v14 boolean), (r53v14 boolean) binds: [B:129:0x0411, B:246:0x06fc, B:133:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x07ae  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x07e9  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x07ef  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x0846  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x08a2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08dc  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0907  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0294  */
    @Override // p000X.AbstractC90174Ip
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C45141yZ A0i(C44101wk c44101wk) throws Resources.NotFoundException {
        String str;
        FbUserSession fbUserSession;
        C44101wk c44101wk2;
        C2BJ c2bj;
        C34441GSb c34441GSb;
        C51502Pv c51502PvA00;
        ThreadKey threadKey;
        C51502Pv c51502PvA002;
        AbstractCollection abstractCollectionA02;
        Object anonymousClass575;
        C1083656w c1083656wA0c;
        boolean zA1B;
        InterfaceC162297iV interfaceC162297iVA01;
        boolean zA0n;
        C5E8 c5e8A00;
        boolean z;
        ImmutableList immutableListA01;
        InterfaceC163557ke interfaceC163557keA0W;
        C5E6 c5e6;
        String strA0z;
        C1083956z c1083956zA00;
        boolean z2;
        boolean z3;
        InterfaceC162297iV interfaceC162297iVA00;
        boolean z4;
        AnonymousClass571 anonymousClass571A00;
        AnonymousClass571 anonymousClass571A002;
        AnonymousClass571 anonymousClass571A003;
        EFJ efjA00;
        String str2;
        boolean z5;
        String str3;
        View.OnClickListener onClickListener;
        C32091Eyp c32091Eyp = (C32091Eyp) super.A03;
        FbUserSession fbUserSession2 = this.A00;
        ImmutableList immutableList = this.A0D;
        boolean z6 = this.A0e;
        boolean z7 = this.A0X;
        boolean z8 = this.A0S;
        boolean z9 = this.A0W;
        InterfaceC36398HQy interfaceC36398HQy = this.A06;
        C2B8 c2b8 = this.A07;
        C2BJ c2bj2 = this.A01;
        C34441GSb c34441GSb2 = this.A03;
        String str4 = this.A0H;
        boolean z10 = this.A0V;
        boolean z11 = this.A0d;
        boolean z12 = this.A0c;
        boolean z13 = this.A0b;
        boolean z14 = this.A0P;
        boolean z15 = this.A0Q;
        boolean z16 = this.A0O;
        boolean z17 = this.A0R;
        ImmutableList immutableList2 = this.A0F;
        ImmutableList immutableList3 = this.A0C;
        Predicate predicate = this.A0B;
        boolean z18 = this.A0U;
        boolean z19 = this.A0a;
        ImmutableList immutableList4 = this.A0E;
        String str5 = this.A0K;
        String str6 = this.A0G;
        C44811xz c44811xz = this.A02;
        MigColorScheme migColorScheme = this.A0A;
        String str7 = this.A0J;
        Set set = this.A0N;
        boolean z20 = this.A0Z;
        boolean z21 = this.A0Y;
        UBW ubw = this.A09;
        InterfaceC36305HNg interfaceC36305HNg = this.A08;
        List list = this.A0M;
        C34399GPn c34399GPn = c32091Eyp.A00;
        boolean z22 = this.A0T;
        String str8 = this.A0I;
        String str9 = this.A0L;
        ThreadSummary threadSummary = this.A05;
        CommunityMessagingFbGroupType communityMessagingFbGroupType = this.A04;
        C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
        C51502Pv c51502PvA003 = C2Pu.A00(c44101wk);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c44101wk, null);
        anonymousClass273A01.A0L();
        anonymousClass273A01.A2Q(C28u.CENTER);
        anonymousClass273A01.A19(1);
        c51502PvA003.A04(anonymousClass273A01);
        ((C4DK) c51502PvA003).A00.A07 = "top_padding";
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA003);
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                C51502Pv c51502PvA004 = C2Pu.A00(c44101wk);
                c51502PvA004.A05((C1GB) list.get(i));
                c45131yYA0W.A00(c51502PvA004);
            }
        }
        if (z7) {
            c51502PvA002 = C2Pu.A00(c44101wk);
            c51502PvA002.A05(ECJ.A0R(fbUserSession2, c44101wk, migColorScheme));
            ((C4DK) c51502PvA002).A00.A07 = "loading_spinner";
        } else {
            int i2 = 0;
            int i3 = 0;
            int size = 0;
            while (true) {
                int i4 = i3;
                if (i4 < immutableList.size()) {
                    C31751Eru c31751Eru = (C31751Eru) immutableList.get(i4);
                    if (!c31751Eru.A01.isEmpty() && (c31751Eru.A01.size() != 1 || !(c31751Eru.A01.get(0) instanceof F2r))) {
                        if (c31751Eru.A01.get(0) instanceof F2r) {
                            i2++;
                        }
                        Context context = c44101wk.A0C;
                        ImmutableList immutableList5 = c31751Eru.A01;
                        boolean z23 = c31751Eru.A03;
                        AbstractC22360AkL.A0x(0, 1, context, immutableList5, interfaceC36398HQy);
                        AbstractC165617oR.A1X(immutableList2, 12, str5);
                        C24750yX.A0G(set, 18);
                        C24750yX.A0G(migColorScheme, 21);
                        C24750yX.A0G(c2b8, 22);
                        C24750yX.A0G(fbUserSession2, 29);
                        c34399GPn.A00 = z10;
                        ImmutableList.Builder builder = ImmutableList.builder();
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        Iterator<E> it = immutableList2.iterator();
                        while (it.hasNext()) {
                            builder2.add((Object) ECG.A14(it));
                        }
                        ImmutableSet immutableSetA02 = ImmutableSet.A02(C1C4.A01(builder2));
                        C24750yX.A0C(immutableSetA02);
                        if (immutableList3 != null) {
                            ImmutableList.Builder builder3 = ImmutableList.builder();
                            Iterator<E> it2 = immutableList3.iterator();
                            while (it2.hasNext()) {
                                builder3.add((Object) ECG.A14(it2));
                            }
                            abstractCollectionA02 = ImmutableSet.A02(C1C4.A01(builder3));
                            C24750yX.A0C(abstractCollectionA02);
                        } else {
                            abstractCollectionA02 = RegularImmutableSet.A05;
                            C24750yX.A0C(abstractCollectionA02);
                        }
                        int size2 = immutableList5.size();
                        int i5 = -1;
                        int i6 = 0;
                        while (true) {
                            int i7 = i6;
                            if (i7 < size2) {
                                FSz fSz = (FSz) immutableList5.get(i7);
                                if (!z22 || !(fSz instanceof F2s) || !((C30391Nn) C273418w.A0D(c34399GPn.A03)).A02(((F2s) fSz).A05)) {
                                    if (!(fSz instanceof F2r)) {
                                        i5++;
                                    }
                                    C24750yX.A0F(fSz);
                                    int i8 = i6 + size;
                                    int i9 = i8 - i2;
                                    if (fSz instanceof F2r) {
                                        C24750yX.A0K(fSz, "null cannot be cast to non-null type com.facebook.messaging.omnipicker.suggestion.HeaderSuggestion");
                                        F2r f2r = (F2r) fSz;
                                        String str10 = f2r.A03;
                                        String str11 = f2r.A02;
                                        View.OnClickListener onClickListener2 = f2r.A00;
                                        if (!C24750yX.areEqual(str10, context.getString(2132020728)) || str6 == null) {
                                            z5 = false;
                                            str3 = null;
                                            onClickListener = null;
                                            InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
                                            C24750yX.A0D(interfaceC90634Ku);
                                            long jHashCode = str10.hashCode();
                                            String strA0f = !z5 ? C18O.A0f(context, str6, 2132029495) : str10;
                                            C24750yX.A0F(strA0f);
                                            C24750yX.A0G(strA0f, 0);
                                            if (str11 != null && str11.length() != 0) {
                                                str3 = str11;
                                                onClickListener = onClickListener2;
                                            }
                                            anonymousClass575 = new C1086258j(onClickListener, null, interfaceC90634Ku, null, migColorScheme, strA0f, str3, str10, null, 1, jHashCode, true);
                                        } else {
                                            z5 = true;
                                            if (str6.length() == 0) {
                                            }
                                            str3 = null;
                                            onClickListener = null;
                                            InterfaceC90634Ku interfaceC90634Ku2 = AbstractC43861wL.A04;
                                            C24750yX.A0D(interfaceC90634Ku2);
                                            long jHashCode2 = str10.hashCode();
                                            if (!z5) {
                                            }
                                            C24750yX.A0F(strA0f);
                                            C24750yX.A0G(strA0f, 0);
                                            if (str11 != null) {
                                                str3 = str11;
                                                onClickListener = onClickListener2;
                                            }
                                            anonymousClass575 = new C1086258j(onClickListener, null, interfaceC90634Ku2, null, migColorScheme, strA0f, str3, str10, null, 1, jHashCode2, true);
                                        }
                                    } else {
                                        if (fSz instanceof F2o) {
                                            C24750yX.A0K(fSz, "null cannot be cast to non-null type com.facebook.messaging.omnipicker.suggestion.EntryPointSuggestion");
                                            C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                                            if (((F2o) fSz).A00 != EL0.A0G) {
                                                throw AnonymousClass001.A0P("Right now we only support global search entry point in Omnipicker");
                                            }
                                            String strA0t = C18N.A0t(context, 2132023259);
                                            c1083656wA0c = AbstractC22352AkD.A0c();
                                            c1083656wA0c.A00 = strA0t.hashCode() + 31;
                                            C1083956z c1083956zA002 = AbstractC1083856y.A00(strA0t);
                                            if (c1083956zA002 == null) {
                                                throw AnonymousClass001.A0O();
                                            }
                                            c1083656wA0c.A03(c1083956zA002);
                                            c1083656wA0c.A07(context.getString(2132023258, ECG.A0w(context.getResources()), context.getResources().getString(2132024214)));
                                            c1083656wA0c.A03 = AbstractC27714D0z.A01("", c45761zkA0O.A04(EnumC34131dQ.A4s), -7829368, migColorScheme.BOc());
                                            c1083656wA0c.A02(ubw != null ? new C57A(null, ubw, null, "Entry point to Omnipicker global search", null, "android.widget.Button", 0, false, false) : null);
                                        } else if (fSz instanceof F2s) {
                                            C24750yX.A0K(fSz, "null cannot be cast to non-null type com.facebook.messaging.omnipicker.suggestion.UserSuggestion");
                                            F2s f2s = (F2s) fSz;
                                            User user = f2s.A05;
                                            RankingLoggingItem rankingLoggingItem = f2s.A01;
                                            C51b c51b = f2s.A03;
                                            InterfaceC36423HSd interfaceC36423HSd = f2s.A04;
                                            DataSourceIdentifier dataSourceIdentifier = f2s.A02;
                                            String str12 = user.A17;
                                            boolean zContains = immutableSetA02.contains(str12);
                                            boolean z24 = abstractCollectionA02.contains(str12) || (predicate != null && predicate.apply(user));
                                            boolean zA00 = C0DB.A00(immutableSetA02);
                                            String string = f2s.A06;
                                            Member member = f2s.A00;
                                            C0M4 c0m4 = c34399GPn.A04.A00;
                                            ((C41321rL) c0m4.get()).A08();
                                            if (member == null || (strA0z = member.A0C) == null || strA0z.length() == 0) {
                                                strA0z = AbstractC22353AkE.A0z(user);
                                            }
                                            C273418w.A0G(c34399GPn.A02);
                                            C24750yX.A0F(strA0z);
                                            C24750yX.A0G(strA0z, 2);
                                            if (user.A2G) {
                                                int iBMz = migColorScheme.BMz();
                                                c1083956zA00 = null;
                                                if (!AbstractC29281Ij.A09(strA0z)) {
                                                    C5DI c5di = new C5DI();
                                                    c5di.A01 = strA0z;
                                                    c5di.A00 = iBMz;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c1083956zA00 = c5di;
                                                }
                                            } else {
                                                c1083956zA00 = AbstractC1083856y.A00(strA0z);
                                            }
                                            ImmutableList.Builder builder4 = ImmutableList.builder();
                                            C5CF c5cf = C5CF.A0A;
                                            LinkedList linkedListA11 = C18N.A11();
                                            String str13 = user.A17;
                                            boolean zContains2 = set.contains(str13);
                                            C273418w.A0G(c34399GPn.A01);
                                            boolean z25 = false;
                                            if (!z24) {
                                                boolean z26 = zContains2;
                                                if (user.A0C()) {
                                                    boolean z27 = zA00;
                                                    AbstractC272018e.A05(99848);
                                                    new C2BO(fbUserSession2, AbstractC93734aB.A1C(context));
                                                    boolean zA01 = C2BO.A01(user);
                                                    if (!zA00) {
                                                        boolean z28 = c2b8 == C2B8.A0H;
                                                        boolean z29 = !zA01 && (z15 || (user.A0C() && (z14 || z28)));
                                                        if (z17 && z16) {
                                                            z2 = true;
                                                            if (zContains) {
                                                            }
                                                        } else {
                                                            z2 = false;
                                                            if (!zContains) {
                                                                boolean z30 = !user.A0C() ? !z20 : !(z20 || z21);
                                                                if (!z17 || (!(z11 || zA00) || c51b == C51b.A07)) {
                                                                    z3 = false;
                                                                    if (!z26 || z27 || z30 || z29 || z2) {
                                                                        if (!z3) {
                                                                            linkedListA11.add(new C57A(null, new C35597Guy(rankingLoggingItem, interfaceC36398HQy, dataSourceIdentifier, c51b, interfaceC36423HSd, user, strA0z, i8, i9, i5, z30, z21, z26, z29), null, null, null, AbstractC93724aA.A00(946), 0, z11, zContains));
                                                                        }
                                                                        if (c34399GPn.A00) {
                                                                            boolean z31 = C2wZ.A00((C41321rL) c0m4.get(), str4, user.A1S);
                                                                            StringBuilder sbA0k = AnonymousClass001.A0k();
                                                                            String strA0k = AbstractC93744aC.A0k(context.getResources(), 2132035090);
                                                                            if (z31 && (str2 = user.A1S) != null && !str2.startsWith(strA0k)) {
                                                                                sbA0k.append(strA0k);
                                                                            }
                                                                            String str14 = user.A1S;
                                                                            sbA0k.append(str14);
                                                                            if (zContains2) {
                                                                                interfaceC162297iVA00 = AnonymousClass570.A00(C18O.A0f(context, user.A0a.displayName, 2132017973));
                                                                            } else if (user.A0C()) {
                                                                                String str15 = user.A1b;
                                                                                if (str15 == null || AbstractC18130li.A0Q(str15) || (anonymousClass571A003 = AnonymousClass570.A00(str15)) == null) {
                                                                                    ImmutableList.Builder builder5 = ImmutableList.builder();
                                                                                    if (str14 == null || AbstractC18130li.A0Q(str14) || (anonymousClass571A002 = AnonymousClass570.A00(str14)) == null) {
                                                                                        z4 = true;
                                                                                    } else {
                                                                                        ECH.A1M(anonymousClass571A002, null, builder5, false);
                                                                                        z4 = false;
                                                                                    }
                                                                                    if (z23 && (anonymousClass571A00 = AnonymousClass570.A00(context.getString(2132026053))) != null) {
                                                                                        if (!z4) {
                                                                                            builder5.add((Object) C34399GPn.A08);
                                                                                        }
                                                                                        ECH.A1M(anonymousClass571A00, null, builder5, false);
                                                                                    }
                                                                                    interfaceC162297iVA00 = EML.A00(C1C4.A01(builder5), C0RG.A01, true);
                                                                                } else {
                                                                                    interfaceC162297iVA00 = EML.A00(AbstractC93734aB.A0y(new C152467Be(anonymousClass571A003, null, false)), C0RG.A01, true);
                                                                                }
                                                                            } else if (string != null) {
                                                                                interfaceC162297iVA00 = AnonymousClass570.A00(string);
                                                                            } else {
                                                                                if (z31) {
                                                                                    string = sbA0k.toString();
                                                                                } else if (user.A1h) {
                                                                                    interfaceC162297iVA00 = null;
                                                                                } else {
                                                                                    string = user.A1b;
                                                                                }
                                                                                interfaceC162297iVA00 = AnonymousClass570.A00(string);
                                                                            }
                                                                            C5CF c5cfA02 = C5CI.A02(context, EnumC1083756x.MEDIUM, migColorScheme, z25);
                                                                            C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession2, 16670);
                                                                            AbstractC272018e.A05(66957);
                                                                            EnumC51172Oe enumC51172OeA03 = ((C51282Os) C1C7.A02(null, fbUserSession2, 16785)).A03(user, C18N.A08(C1CO.A08(), 36594878004201994L), true);
                                                                            C24750yX.A0C(enumC51172OeA03);
                                                                            InterfaceC78183kB interfaceC78183kBA0S = c36571hz.A0S(user, enumC51172OeA03);
                                                                            AnonymousClass572 anonymousClass572 = new AnonymousClass572();
                                                                            anonymousClass572.A03(interfaceC78183kBA0S);
                                                                            anonymousClass572.A04 = z25;
                                                                            anonymousClass572.A02(migColorScheme);
                                                                            anonymousClass572.A03 = true;
                                                                            AnonymousClass573 anonymousClass573A00 = anonymousClass572.A00();
                                                                            if (c1083956zA00 != null) {
                                                                                if (!z26 && !z30 && z11 && ((!user.A0C() || (C34399GPn.A07 && zA01)) && !((user.A0B() && c2b8 != C2B8.A0L && c2b8 != C2B8.A0I) || z29 || z2 || z3))) {
                                                                                    builder4.addAll(ImmutableList.m411of((Object) AbstractC26529CfD.A00(new GwL(rankingLoggingItem, user, interfaceC36398HQy, dataSourceIdentifier, c51b, interfaceC36423HSd, i8, i9, i5, 1), migColorScheme, "", 2, zContains)));
                                                                                } else if (zContains && c2b8 == C2B8.A0M) {
                                                                                    builder4.addAll(ImmutableList.m411of((Object) AbstractC22601AoK.A00(EnumC34131dQ.A1o, EnumC45771zl.SIZE_32, EnumC45781zm.A0J, migColorScheme, "")));
                                                                                }
                                                                                if (c51b != null && interfaceC36423HSd != null && dataSourceIdentifier != null) {
                                                                                    C1072752b c1072752b = (C1072752b) C1C7.A02(null, fbUserSession2, 49244);
                                                                                    C112635Pr c112635Pr = C5E8.A01;
                                                                                    String str16 = rankingLoggingItem != null ? rankingLoggingItem.A03 : null;
                                                                                    AbstractC272018e.A05(66955);
                                                                                    if (C18N.A1X(C1CO.A0A(fbUserSession2), 36313403027037332L)) {
                                                                                        EFI efi = (EFI) AbstractC272018e.A05(99236);
                                                                                        UserKey userKey = user.A0n;
                                                                                        C24750yX.A0C(userKey);
                                                                                        efjA00 = efi.A00(userKey);
                                                                                    } else {
                                                                                        efjA00 = null;
                                                                                    }
                                                                                    ImmutableMap immutableMapA00 = C34399GPn.A00(efjA00, dataSourceIdentifier, c51b, interfaceC36423HSd);
                                                                                    boolean zA05 = c1072752b.A05(ImmutableList.m411of((Object) user));
                                                                                    C24750yX.A0C(str13);
                                                                                    String str17 = ECF.A0t(user).loggingName;
                                                                                    ImmutableList immutableListA0y = AbstractC93734aB.A0y(str13);
                                                                                    C24750yX.A0G(str17, 2);
                                                                                    C35000Gis c35000Gis = new C35000Gis();
                                                                                    c35000Gis.A06 = str13;
                                                                                    c35000Gis.A05 = null;
                                                                                    c35000Gis.A08 = str17;
                                                                                    c35000Gis.A00 = i9;
                                                                                    c35000Gis.A01 = i5;
                                                                                    c35000Gis.A07 = str16;
                                                                                    c35000Gis.A04 = immutableMapA00;
                                                                                    c35000Gis.A09 = zA05;
                                                                                    c35000Gis.A03 = immutableListA0y;
                                                                                    c35000Gis.A02 = 3;
                                                                                    c35000Gis.A0A = z26;
                                                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                                                    C5E8 c5e8A002 = c112635Pr.A00(fbUserSession2, c44811xz, c35000Gis);
                                                                                    if (c5e8A002 != null) {
                                                                                        linkedListA11.add(c5e8A002);
                                                                                    }
                                                                                }
                                                                                C1083956z c1083956z = c1083956zA00;
                                                                                if (((EME) C273418w.A0D(c34399GPn.A05)).A00()) {
                                                                                    interfaceC163557keA0W = C5CK.A00(c1083956z, interfaceC162297iVA00, anonymousClass573A00, c5cfA02, builder4, null, linkedListA11, 0L);
                                                                                    C24750yX.A0C(str13);
                                                                                    float f = rankingLoggingItem != null ? rankingLoggingItem.A00 : 0.0f;
                                                                                    Capabilities capabilities = user.A0r;
                                                                                    c5e6 = new C5E6(dataSourceIdentifier, c51b, interfaceC36423HSd, c2b8, Boolean.valueOf(capabilities.A00(83)), Double.valueOf(f), str13, capabilities.A00(76));
                                                                                    anonymousClass575 = new AnonymousClass575(interfaceC163557keA0W, c5e6);
                                                                                } else {
                                                                                    anonymousClass575 = C5CK.A00(c1083956z, interfaceC162297iVA00, anonymousClass573A00, c5cfA02, builder4, null, linkedListA11, 0L);
                                                                                }
                                                                            } else {
                                                                                C18960nH.A0P("OmnipickerViewModelFactory", "Unexpected user displayName is empty, user id: %s", str13);
                                                                            }
                                                                        }
                                                                    } else {
                                                                        if (!z3) {
                                                                            z25 = true;
                                                                            linkedListA11.add(new C57A(null, new C35597Guy(rankingLoggingItem, interfaceC36398HQy, dataSourceIdentifier, c51b, interfaceC36423HSd, user, strA0z, i8, i9, i5, z30, z21, z26, z29), null, null, null, AbstractC93724aA.A00(946), 0, z11, zContains));
                                                                        }
                                                                        if (c34399GPn.A00) {
                                                                        }
                                                                    }
                                                                } else {
                                                                    z3 = true;
                                                                    if (c51b == C51b.A0R) {
                                                                    }
                                                                    if (z26) {
                                                                        if (!z3) {
                                                                        }
                                                                        if (c34399GPn.A00) {
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        } else if (fSz instanceof F2q) {
                                            C24750yX.A0K(fSz, "null cannot be cast to non-null type com.facebook.messaging.omnipicker.suggestion.GroupSuggestion");
                                            F2q f2q = (F2q) fSz;
                                            ThreadSummary threadSummary2 = f2q.A01;
                                            C51b c51b2 = f2q.A03;
                                            InterfaceC36423HSd interfaceC36423HSd2 = f2q.A04;
                                            DataSourceIdentifier dataSourceIdentifier2 = f2q.A02;
                                            RankingLoggingItem rankingLoggingItem2 = f2q.A00;
                                            boolean zContains3 = immutableList4 != null ? immutableList4.contains(threadSummary2) : false;
                                            C36571hz c36571hz2 = (C36571hz) C1C7.A02(null, fbUserSession2, 16670);
                                            C29931Lm c29931LmA0J = ECF.A0J(fbUserSession2, 49244);
                                            c1083656wA0c = AbstractC22352AkD.A0c();
                                            ThreadKey threadKey2 = threadSummary2.A0i;
                                            c1083656wA0c.A00 = C0CV.A00(threadKey2, Integer.valueOf(i8));
                                            C0M4 c0m42 = c34399GPn.A06.A00;
                                            c0m42.get();
                                            c1083656wA0c.A03(new EMC(fbUserSession2, context).A0B(threadSummary2));
                                            AnonymousClass572 anonymousClass5722 = new AnonymousClass572();
                                            anonymousClass5722.A03(c36571hz2.A0H(threadSummary2, null, "omnipicker", 0, false, true, false));
                                            anonymousClass5722.A04 = z18;
                                            anonymousClass5722.A02(migColorScheme);
                                            c1083656wA0c.A03 = anonymousClass5722.A00();
                                            c1083656wA0c.A05(migColorScheme);
                                            C24750yX.A0C(threadKey2);
                                            if (threadSummary2.A2L) {
                                                zA1B = false;
                                                c0m42.get();
                                                if (zA1B) {
                                                    EMC emc = new EMC(fbUserSession2, context);
                                                    boolean zA1F = threadKey2.A1F();
                                                    if (threadKey2.A15() || threadKey2.A1E()) {
                                                        C273418w.A0G(emc.A0F);
                                                        GIG gig = (GIG) C273418w.A0D(emc.A0D);
                                                        C273418w.A0G(gig.A01);
                                                        interfaceC162297iVA01 = EML.A00(GIG.A00(gig), C0RG.A01, true);
                                                    } else {
                                                        GIG gig2 = (GIG) C273418w.A0D(emc.A0D);
                                                        if (zA1F) {
                                                            Integer num = C0RG.A01;
                                                            C273418w.A0G(gig2.A01);
                                                            interfaceC162297iVA01 = EML.A00(GIG.A00(gig2), num, true);
                                                        } else {
                                                            interfaceC162297iVA01 = null;
                                                        }
                                                    }
                                                } else {
                                                    interfaceC162297iVA01 = EMC.A01(threadSummary2, new EMC(fbUserSession2, context));
                                                }
                                                c1083656wA0c.A02 = interfaceC162297iVA01;
                                                c1083656wA0c.A0C = z18;
                                                zA0n = ThreadKey.A0n(threadKey2);
                                                c5e8A00 = null;
                                                if (zA0n || ThreadKey.A0a(threadKey2)) {
                                                    C112635Pr c112635Pr2 = C5E8.A01;
                                                    ImmutableMap immutableMapA002 = C34399GPn.A00(null, dataSourceIdentifier2, c51b2, interfaceC36423HSd2);
                                                    boolean zA04 = ((C1072752b) c29931LmA0J.get()).A04(threadSummary2);
                                                    ImmutableList immutableListA00 = C1072752b.A00((C1072752b) c29931LmA0J.get(), threadSummary2, true);
                                                    C24750yX.A0C(immutableListA00);
                                                    int iA04 = ECI.A04(threadKey2);
                                                    if (ThreadKey.A0n(threadKey2) && !ThreadKey.A0a(threadKey2)) {
                                                        throw AbstractC93744aC.A0V();
                                                    }
                                                    String strA0x = AbstractC22353AkE.A0x(threadKey2);
                                                    Long lA1A = ECF.A1A(threadSummary2);
                                                    String str18 = C1070551c.A01(threadSummary2).loggingName;
                                                    C24750yX.A0H(strA0x, 0, str18);
                                                    C35000Gis c35000Gis2 = new C35000Gis();
                                                    c35000Gis2.A06 = strA0x;
                                                    c35000Gis2.A05 = lA1A;
                                                    c35000Gis2.A08 = str18;
                                                    c35000Gis2.A00 = i9;
                                                    c35000Gis2.A01 = i5;
                                                    c35000Gis2.A07 = null;
                                                    c35000Gis2.A04 = immutableMapA002;
                                                    c35000Gis2.A09 = zA04;
                                                    c35000Gis2.A03 = immutableListA00;
                                                    c35000Gis2.A02 = iA04;
                                                    c35000Gis2.A0A = false;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c5e8A00 = c112635Pr2.A00(fbUserSession2, c44811xz, c35000Gis2);
                                                }
                                                c1083656wA0c.A02(c5e8A00);
                                                ImmutableList.Builder builder6 = ImmutableList.builder();
                                                if (z19) {
                                                    z = true;
                                                } else {
                                                    builder6.add((Object) AbstractC26529CfD.A00(new GwL(rankingLoggingItem2, threadSummary2, interfaceC36398HQy, dataSourceIdentifier2, c51b2, interfaceC36423HSd2, i8, i9, i5, 0), migColorScheme, "", 0, zContains3));
                                                    z = false;
                                                }
                                                immutableListA01 = C1C4.A01(builder6);
                                                if (!immutableListA01.isEmpty()) {
                                                    c1083656wA0c.A06(immutableListA01);
                                                }
                                                if (!immutableListA01.isEmpty() || !z) {
                                                    c1083656wA0c.A04 = new C35596Gux(fbUserSession2, rankingLoggingItem2, threadSummary2, interfaceC36398HQy, dataSourceIdentifier2, c51b2, interfaceC36423HSd2, i8, i9, i5);
                                                }
                                                if (((EME) C273418w.A0D(c34399GPn.A05)).A00()) {
                                                    interfaceC163557keA0W = AbstractC22353AkE.A0W(c1083656wA0c);
                                                    c5e6 = new C5E6(dataSourceIdentifier2, c51b2, interfaceC36423HSd2, c2b8, false, Double.valueOf(rankingLoggingItem2 != null ? rankingLoggingItem2.A00 : 0.0f), AbstractC22353AkE.A0x(threadKey2), false);
                                                    anonymousClass575 = new AnonymousClass575(interfaceC163557keA0W, c5e6);
                                                }
                                            } else if (threadKey2.A1A()) {
                                                C273418w.A0G(c34399GPn.A04);
                                                zA1B = false;
                                                c0m42.get();
                                                if (zA1B) {
                                                }
                                                c1083656wA0c.A02 = interfaceC162297iVA01;
                                                c1083656wA0c.A0C = z18;
                                                zA0n = ThreadKey.A0n(threadKey2);
                                                c5e8A00 = null;
                                                if (zA0n) {
                                                    C112635Pr c112635Pr22 = C5E8.A01;
                                                    ImmutableMap immutableMapA0022 = C34399GPn.A00(null, dataSourceIdentifier2, c51b2, interfaceC36423HSd2);
                                                    boolean zA042 = ((C1072752b) c29931LmA0J.get()).A04(threadSummary2);
                                                    ImmutableList immutableListA002 = C1072752b.A00((C1072752b) c29931LmA0J.get(), threadSummary2, true);
                                                    C24750yX.A0C(immutableListA002);
                                                    int iA042 = ECI.A04(threadKey2);
                                                    if (ThreadKey.A0n(threadKey2)) {
                                                    }
                                                    String strA0x2 = AbstractC22353AkE.A0x(threadKey2);
                                                    Long lA1A2 = ECF.A1A(threadSummary2);
                                                    String str182 = C1070551c.A01(threadSummary2).loggingName;
                                                    C24750yX.A0H(strA0x2, 0, str182);
                                                    C35000Gis c35000Gis22 = new C35000Gis();
                                                    c35000Gis22.A06 = strA0x2;
                                                    c35000Gis22.A05 = lA1A2;
                                                    c35000Gis22.A08 = str182;
                                                    c35000Gis22.A00 = i9;
                                                    c35000Gis22.A01 = i5;
                                                    c35000Gis22.A07 = null;
                                                    c35000Gis22.A04 = immutableMapA0022;
                                                    c35000Gis22.A09 = zA042;
                                                    c35000Gis22.A03 = immutableListA002;
                                                    c35000Gis22.A02 = iA042;
                                                    c35000Gis22.A0A = false;
                                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                    c5e8A00 = c112635Pr22.A00(fbUserSession2, c44811xz, c35000Gis22);
                                                    c1083656wA0c.A02(c5e8A00);
                                                    ImmutableList.Builder builder62 = ImmutableList.builder();
                                                    if (z19) {
                                                    }
                                                    immutableListA01 = C1C4.A01(builder62);
                                                    if (!immutableListA01.isEmpty()) {
                                                    }
                                                    if (!immutableListA01.isEmpty()) {
                                                        c1083656wA0c.A04 = new C35596Gux(fbUserSession2, rankingLoggingItem2, threadSummary2, interfaceC36398HQy, dataSourceIdentifier2, c51b2, interfaceC36423HSd2, i8, i9, i5);
                                                        if (((EME) C273418w.A0D(c34399GPn.A05)).A00()) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                zA1B = threadKey2.A1B();
                                                c0m42.get();
                                                if (zA1B) {
                                                }
                                                c1083656wA0c.A02 = interfaceC162297iVA01;
                                                c1083656wA0c.A0C = z18;
                                                zA0n = ThreadKey.A0n(threadKey2);
                                                c5e8A00 = null;
                                                if (zA0n) {
                                                }
                                            }
                                        } else {
                                            if (!(fSz instanceof F2p)) {
                                                throw new IllegalArgumentException();
                                            }
                                            F2p f2p = (F2p) fSz;
                                            PlatformSearchUserData platformSearchUserData = f2p.A00;
                                            C51b c51b3 = f2p.A03;
                                            InterfaceC36423HSd interfaceC36423HSd3 = f2p.A04;
                                            DataSourceIdentifier dataSourceIdentifier3 = f2p.A02;
                                            RankingLoggingItem rankingLoggingItem3 = f2p.A01;
                                            C272118f.A01(99234);
                                            C1083656w c1083656wA0c2 = AbstractC22352AkD.A0c();
                                            Class<?> cls = platformSearchUserData.getClass();
                                            String str19 = platformSearchUserData.A05;
                                            c1083656wA0c2.A00 = C0CV.A01(cls, str19, Integer.valueOf(i8));
                                            c1083656wA0c2.A03 = new C109815Cy(((PlatformSearchData) platformSearchUserData).A02, "", 0);
                                            String str20 = platformSearchUserData.A06;
                                            c1083656wA0c2.A07(Platform.stringIsNullOrEmpty(str20) ? null : ((Resources) ECG.A0p()).getString(2132035090).concat(str20));
                                            c1083656wA0c2.A08(((PlatformSearchData) platformSearchUserData).A01.A00());
                                            c1083656wA0c2.A05(migColorScheme);
                                            C112635Pr c112635Pr3 = C5E8.A01;
                                            ImmutableMap immutableMapA003 = C34399GPn.A00(null, dataSourceIdentifier3, c51b3, interfaceC36423HSd3);
                                            ImmutableList immutableListA0y2 = AbstractC93734aB.A0y(str19);
                                            C24750yX.A0G(str19, 0);
                                            C35000Gis c35000Gis3 = new C35000Gis();
                                            c35000Gis3.A06 = str19;
                                            c35000Gis3.A05 = null;
                                            c35000Gis3.A08 = "page";
                                            c35000Gis3.A00 = i9;
                                            c35000Gis3.A01 = i5;
                                            c35000Gis3.A07 = null;
                                            c35000Gis3.A04 = immutableMapA003;
                                            c35000Gis3.A09 = false;
                                            c35000Gis3.A03 = immutableListA0y2;
                                            c35000Gis3.A02 = 3;
                                            c35000Gis3.A0A = false;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            c1083656wA0c2.A02(c112635Pr3.A00(fbUserSession2, c44811xz, c35000Gis3));
                                            c1083656wA0c2.A04 = new C35593Guu(platformSearchUserData, rankingLoggingItem3, interfaceC36398HQy, dataSourceIdentifier3, interfaceC36423HSd3, i9, i5);
                                            anonymousClass575 = ((EME) C273418w.A0D(c34399GPn.A05)).A00() ? new AnonymousClass575(AbstractC22353AkE.A0W(c1083656wA0c2), new C5E6(dataSourceIdentifier3, c51b3, interfaceC36423HSd3, c2b8, false, Double.valueOf(rankingLoggingItem3 != null ? rankingLoggingItem3.A00 : 0.0f), str19, false)) : AbstractC22353AkE.A0W(c1083656wA0c2);
                                        }
                                        anonymousClass575 = AbstractC22353AkE.A0W(c1083656wA0c);
                                    }
                                    builder.add(anonymousClass575);
                                }
                                i6++;
                            } else {
                                ImmutableList immutableListA012 = C1C4.A01(builder);
                                size += immutableList5.size();
                                C25590Bz4 c25590Bz4 = new C25590Bz4();
                                c25590Bz4.A00 = fbUserSession2;
                                List listA0t = c25590Bz4.A01;
                                if (listA0t == Collections.EMPTY_LIST) {
                                    listA0t = AnonymousClass001.A0t();
                                    c25590Bz4.A01 = listA0t;
                                }
                                listA0t.add(immutableListA012);
                                c25590Bz4.A07 = AbstractC29281Ij.A09(str7) ? AbstractC10760Rg.A1D(Integer.toString(c31751Eru.A00), immutableList2.isEmpty()) : str7;
                                c45131yYA0W.A01(c25590Bz4);
                            }
                        }
                    }
                    i3++;
                } else {
                    if (z6 && z12) {
                        C51502Pv c51502PvA005 = C2Pu.A00(c44101wk);
                        c51502PvA005.A05(ECJ.A0R(fbUserSession2, c44101wk, migColorScheme));
                        ((C4DK) c51502PvA005).A00.A07 = "loading_spinner";
                        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA005);
                    } else if (z10 && immutableList.isEmpty()) {
                        if (c2b8 == C2B8.A07) {
                            if (str8 == null || str9 == null) {
                                fbUserSession = fbUserSession2;
                                c44101wk2 = c44101wk;
                                c2bj = null;
                                c34441GSb = c34441GSb2;
                            } else {
                                boolean zA002 = (threadSummary == null || (threadKey = threadSummary.A0g) == null) ? true : ((C52712Wn) C1C7.A04(fbUserSession2, 67855)).A00(13, threadKey.A0w());
                                c51502PvA00 = C2Pu.A00(c44101wk);
                                C24750yX.A0H(fbUserSession2, 1, migColorScheme);
                                C31945EwB c31945EwB = new C31945EwB();
                                c31945EwB.A00 = fbUserSession2;
                                c31945EwB.A04 = migColorScheme;
                                c31945EwB.A06 = null;
                                c31945EwB.A07 = "search_null_state";
                                c31945EwB.A05 = str8;
                                c31945EwB.A09 = str9;
                                c31945EwB.A08 = null;
                                c31945EwB.A03 = null;
                                c31945EwB.A02 = threadSummary;
                                c31945EwB.A0A = zA002;
                                c31945EwB.A01 = communityMessagingFbGroupType;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                c51502PvA00.A05(c31945EwB);
                                c45131yYA0W.A00(c51502PvA00);
                            }
                        } else if (c2bj2 != null && (str = c2bj2.A00) != null && (!str.isEmpty() || z12)) {
                            fbUserSession = fbUserSession2;
                            c44101wk2 = c44101wk;
                            c2bj = c2bj2;
                            c34441GSb = null;
                        }
                        c51502PvA00 = A00(fbUserSession, c44101wk2, c2bj, c34441GSb, interfaceC36305HNg, migColorScheme, str4, z8, z9, z22);
                        c45131yYA0W.A00(c51502PvA00);
                    }
                    if (z13 && !z6 && z10 && !immutableList.isEmpty()) {
                        c51502PvA002 = C2Pu.A00(c44101wk);
                        C2HE c2heA05 = C2H9.A05(c44101wk, 0);
                        C0DK c0dk = new C0DK(AbstractC165607oQ.A09(c44101wk));
                        c0dk.A03(c44101wk.A0P(2132032662));
                        c0dk.A06(new C22580Anz(migColorScheme, c44101wk, 16), "[[link_placeholder]]", c44101wk.A0P(2132032673), 33);
                        AbstractC165627oS.A1O(c2heA05, c0dk.A00());
                        c2heA05.A2p(migColorScheme);
                        AbstractC93744aC.A1D(c2heA05, EnumC45451zD.A03);
                        AbstractC165617oR.A1C(c2heA05, EnumC45451zD.A05);
                        c51502PvA002.A05(c2heA05.A2N());
                    }
                }
            }
        }
        AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA002);
        return c45131yYA0W.A00;
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC64162vT A0j() {
        return new C32091Eyp();
    }

    @Override // p000X.AbstractC874845h
    public /* bridge */ /* synthetic */ AbstractC874845h A0k(boolean z) {
        AbstractC874845h abstractC874845hA0k = super.A0k(z);
        if (!z) {
            abstractC874845hA0k.A03 = new C32091Eyp();
        }
        return abstractC874845hA0k;
    }

    @Override // p000X.AbstractC874845h
    public boolean A0m(AbstractC874845h abstractC874845h, boolean z) {
        if (this != abstractC874845h) {
            if (abstractC874845h != null && getClass() == abstractC874845h.getClass()) {
                C32123EzN c32123EzN = (C32123EzN) abstractC874845h;
                String str = this.A0G;
                String str2 = c32123EzN.A0G;
                if (str != null) {
                    if (str.equals(str2)) {
                    }
                } else if (str2 != null) {
                    return false;
                }
                Set set = this.A0N;
                Set set2 = c32123EzN.A0N;
                if (set != null) {
                    if (!set.equals(set2)) {
                        return false;
                    }
                } else if (set2 != null) {
                    return false;
                }
                MigColorScheme migColorScheme = this.A0A;
                MigColorScheme migColorScheme2 = c32123EzN.A0A;
                if (migColorScheme != null) {
                    if (!migColorScheme.equals(migColorScheme2)) {
                        return false;
                    }
                } else if (migColorScheme2 != null) {
                    return false;
                }
                C34441GSb c34441GSb = this.A03;
                C34441GSb c34441GSb2 = c32123EzN.A03;
                if (c34441GSb != null) {
                    if (!c34441GSb.equals(c34441GSb2)) {
                        return false;
                    }
                } else if (c34441GSb2 != null) {
                    return false;
                }
                String str3 = this.A0H;
                String str4 = c32123EzN.A0H;
                if (str3 != null) {
                    if (!str3.equals(str4)) {
                        return false;
                    }
                } else if (str4 != null) {
                    return false;
                }
                ImmutableList immutableList = this.A0C;
                ImmutableList immutableList2 = c32123EzN.A0C;
                if (immutableList != null) {
                    if (!immutableList.equals(immutableList2)) {
                        return false;
                    }
                } else if (immutableList2 != null) {
                    return false;
                }
                Predicate predicate = this.A0B;
                Predicate predicate2 = c32123EzN.A0B;
                if (predicate != null) {
                    if (!predicate.equals(predicate2)) {
                        return false;
                    }
                } else if (predicate2 != null) {
                    return false;
                }
                CommunityMessagingFbGroupType communityMessagingFbGroupType = this.A04;
                CommunityMessagingFbGroupType communityMessagingFbGroupType2 = c32123EzN.A04;
                if (communityMessagingFbGroupType != null) {
                    if (!communityMessagingFbGroupType.equals(communityMessagingFbGroupType2)) {
                        return false;
                    }
                } else if (communityMessagingFbGroupType2 != null) {
                    return false;
                }
                FbUserSession fbUserSession = this.A00;
                FbUserSession fbUserSession2 = c32123EzN.A00;
                if (fbUserSession != null) {
                    if (!fbUserSession.equals(fbUserSession2)) {
                        return false;
                    }
                } else if (fbUserSession2 != null) {
                    return false;
                }
                UBW ubw = this.A09;
                UBW ubw2 = c32123EzN.A09;
                if (ubw != null) {
                    if (!ubw.equals(ubw2)) {
                        return false;
                    }
                } else if (ubw2 != null) {
                    return false;
                }
                String str5 = this.A0I;
                String str6 = c32123EzN.A0I;
                if (str5 != null) {
                    if (!str5.equals(str6)) {
                        return false;
                    }
                } else if (str6 != null) {
                    return false;
                }
                if (this.A0O == c32123EzN.A0O && this.A0P == c32123EzN.A0P && this.A0Q == c32123EzN.A0Q) {
                    C44811xz c44811xz = this.A02;
                    C44811xz c44811xz2 = c32123EzN.A02;
                    if (c44811xz != null) {
                        if (!c44811xz.equals(c44811xz2)) {
                            return false;
                        }
                    } else if (c44811xz2 != null) {
                        return false;
                    }
                    if (this.A0R == c32123EzN.A0R && this.A0S == c32123EzN.A0S && this.A0T == c32123EzN.A0T && this.A0U == c32123EzN.A0U && this.A0V == c32123EzN.A0V && this.A0W == c32123EzN.A0W && this.A0X == c32123EzN.A0X) {
                        InterfaceC36398HQy interfaceC36398HQy = this.A06;
                        InterfaceC36398HQy interfaceC36398HQy2 = c32123EzN.A06;
                        if (interfaceC36398HQy != null) {
                            if (!interfaceC36398HQy.equals(interfaceC36398HQy2)) {
                                return false;
                            }
                        } else if (interfaceC36398HQy2 != null) {
                            return false;
                        }
                        C2BJ c2bj = this.A01;
                        C2BJ c2bj2 = c32123EzN.A01;
                        if (c2bj != null) {
                            if (!c2bj.equals(c2bj2)) {
                                return false;
                            }
                        } else if (c2bj2 != null) {
                            return false;
                        }
                        String str7 = this.A0J;
                        String str8 = c32123EzN.A0J;
                        if (str7 != null) {
                            if (!str7.equals(str8)) {
                                return false;
                            }
                        } else if (str8 != null) {
                            return false;
                        }
                        if (this.A0Y == c32123EzN.A0Y && this.A0Z == c32123EzN.A0Z) {
                            C2B8 c2b8 = this.A07;
                            C2B8 c2b82 = c32123EzN.A07;
                            if (c2b8 != null) {
                                if (!c2b8.equals(c2b82)) {
                                    return false;
                                }
                            } else if (c2b82 != null) {
                                return false;
                            }
                            List list = this.A0M;
                            List list2 = c32123EzN.A0M;
                            if (list != null) {
                                if (list2 != null && list.size() == c32123EzN.A0M.size()) {
                                    Iterator it = this.A0M.iterator();
                                    Iterator it2 = c32123EzN.A0M.iterator();
                                    while (it.hasNext() && it2.hasNext()) {
                                        if (!((C1GB) it.next()).isEquivalentTo((C1GB) it2.next())) {
                                            return false;
                                        }
                                    }
                                }
                            } else if (list2 != null) {
                                return false;
                            }
                            ImmutableList immutableList3 = this.A0D;
                            ImmutableList immutableList4 = c32123EzN.A0D;
                            if (immutableList3 != null) {
                                if (!immutableList3.equals(immutableList4)) {
                                    return false;
                                }
                            } else if (immutableList4 != null) {
                                return false;
                            }
                            ImmutableList immutableList5 = this.A0E;
                            ImmutableList immutableList6 = c32123EzN.A0E;
                            if (immutableList5 != null) {
                                if (!immutableList5.equals(immutableList6)) {
                                    return false;
                                }
                            } else if (immutableList6 != null) {
                                return false;
                            }
                            ImmutableList immutableList7 = this.A0F;
                            ImmutableList immutableList8 = c32123EzN.A0F;
                            if (immutableList7 != null) {
                                if (!immutableList7.equals(immutableList8)) {
                                    return false;
                                }
                            } else if (immutableList8 != null) {
                                return false;
                            }
                            String str9 = this.A0K;
                            String str10 = c32123EzN.A0K;
                            if (str9 != null) {
                                if (!str9.equals(str10)) {
                                    return false;
                                }
                            } else if (str10 != null) {
                                return false;
                            }
                            if (this.A0a == c32123EzN.A0a && this.A0b == c32123EzN.A0b && this.A0c == c32123EzN.A0c && this.A0d == c32123EzN.A0d && this.A0e == c32123EzN.A0e && this.A0f == c32123EzN.A0f) {
                                String str11 = this.A0L;
                                String str12 = c32123EzN.A0L;
                                if (str11 != null) {
                                    if (!str11.equals(str12)) {
                                        return false;
                                    }
                                } else if (str12 != null) {
                                    return false;
                                }
                                ThreadSummary threadSummary = this.A05;
                                ThreadSummary threadSummary2 = c32123EzN.A05;
                                if (threadSummary != null) {
                                    if (!threadSummary.equals(threadSummary2)) {
                                        return false;
                                    }
                                } else if (threadSummary2 != null) {
                                    return false;
                                }
                                InterfaceC36305HNg interfaceC36305HNg = this.A08;
                                InterfaceC36305HNg interfaceC36305HNg2 = c32123EzN.A08;
                                if (interfaceC36305HNg != null) {
                                    if (!interfaceC36305HNg.equals(interfaceC36305HNg2)) {
                                        return false;
                                    }
                                } else if (interfaceC36305HNg2 != null) {
                                    return false;
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }
}
