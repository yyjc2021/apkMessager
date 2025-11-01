package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.search.model.PlatformSearchData;
import com.facebook.messaging.business.search.model.PlatformSearchUserData;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.user.model.User;
import com.facebook.user.model.WorkUserForeignEntityInfo;
import com.facebook.user.model.WorkUserInfo;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EMC {
    public static final C152467Be A0K;
    public static final EnumC34131dQ A0L;
    public boolean A00;
    public Drawable.ConstantState A01;
    public final Context A02;
    public final FbUserSession A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C273418w A08;
    public final C273418w A09;
    public final C273418w A0A;
    public final C273418w A0B;
    public final C273418w A0C;
    public final C273418w A0D;
    public final C273418w A0E;
    public final C273418w A0F;
    public final C273418w A0G;
    public final MigColorScheme A0H;
    public final C273418w A0I;
    public final C273418w A0J;

    static {
        AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(" \u2022 ");
        if (anonymousClass571A00 == null) {
            throw AnonymousClass001.A0O();
        }
        A0K = new C152467Be(anonymousClass571A00, null, true);
        A0L = EnumC34131dQ.A0x;
    }

    public EMC(FbUserSession fbUserSession, Context context) {
        C18P.A1I(fbUserSession, context);
        this.A03 = fbUserSession;
        this.A02 = context;
        this.A0D = C273318u.A01(context, 99561);
        this.A0I = AbstractC165607oQ.A0N();
        this.A0E = C273518x.A00(99552);
        this.A0B = C273518x.A00(65608);
        this.A0F = AbstractC29061Hl.A00(context, fbUserSession, 16670);
        this.A0G = AbstractC29061Hl.A00(context, fbUserSession, 16785);
        this.A0A = C273518x.A00(99234);
        this.A0C = ECG.A0H();
        this.A04 = C273318u.A01(context, 99449);
        this.A08 = AbstractC165607oQ.A0M();
        this.A0J = C273318u.A01(context, 66957);
        this.A06 = C273318u.A01(context, 67698);
        this.A07 = C273318u.A01(context, 67750);
        this.A0H = AbstractC93754aD.A0Y(context);
        this.A09 = AbstractC29061Hl.A00(context, fbUserSession, 68047);
        this.A05 = C273518x.A00(115091);
    }

    public static final Drawable A00(EMC emc) {
        Drawable.ConstantState constantState = emc.A01;
        if (constantState != null) {
            Drawable drawableNewDrawable = constantState.newDrawable();
            C24750yX.A0C(drawableNewDrawable);
            return drawableNewDrawable;
        }
        float f = A06(emc).getDisplayMetrics().density;
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{AbstractC165617oR.A0D(emc.A08).A0A(A0L, emc.A0H.BMz())});
        layerDrawable.setLayerInset(0, 0, C09670Ly.A01(1.0f * f), 0, C09670Ly.A01((-1.0f) * f));
        emc.A01 = layerDrawable.getConstantState();
        return layerDrawable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:85:0x0075, code lost:
    
        if (r5.A2K == false) goto L76;
     */
    /* JADX WARN: Removed duplicated region for block: B:111:0x00d4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final InterfaceC162297iV A01(ThreadSummary threadSummary, EMC emc) throws Resources.NotFoundException {
        String string;
        ImmutableList immutableList;
        InterfaceC162297iV interfaceC162297iVA00;
        String strA0K;
        AnonymousClass571 anonymousClass571A00;
        FbUserSession fbUserSession = emc.A03;
        Context context = emc.A02;
        C273418w c273418wA00 = AbstractC29061Hl.A00(context, fbUserSession, 16774);
        if (threadSummary.A2X) {
            String strA03 = ((C2VJ) AbstractC93744aC.A0c(context, 1, 68519)).A03(threadSummary.A0I);
            interfaceC162297iVA00 = C7UQ.A00(C29V.A0B, C29T.A04, threadSummary.A1x, strA03, 1, false);
        } else {
            ThreadKey threadKey = threadSummary.A0i;
            if (ThreadKey.A0a(threadKey)) {
                String str = threadSummary.A1k;
                if ((str != null && str.length() != 0) || threadSummary.A2K) {
                    if (!threadSummary.A2W) {
                    }
                    ImmutableList.Builder builder = ImmutableList.builder();
                    anonymousClass571A00 = AnonymousClass570.A00(str);
                    if (anonymousClass571A00 != null) {
                    }
                    return EML.A00(C1C4.A01(builder), C0RG.A01, true);
                }
                if (threadSummary.A2W) {
                    long j = threadSummary.A04;
                    if (j <= 0) {
                        str = threadSummary.A1j;
                        ImmutableList.Builder builder2 = ImmutableList.builder();
                        anonymousClass571A00 = AnonymousClass570.A00(str);
                        if (anonymousClass571A00 != null) {
                            ECH.A1M(anonymousClass571A00, null, builder2, true);
                        }
                        return EML.A00(C1C4.A01(builder2), C0RG.A01, true);
                    }
                    strA0K = AbstractC10760Rg.A0K(j, " active");
                    str = threadSummary.A1j;
                } else {
                    str = threadSummary.A1j;
                    strA0K = A06(emc).getString(2132026052);
                }
                return C7UQ.A00(C29V.A0B, C29T.A04, str, strA0K, 1, false);
            }
            if (ThreadKey.A0o(threadKey)) {
                string = A06(emc).getString(2132032693);
            } else {
                string = threadSummary.A1k;
                if (string == null || string.length() == 0) {
                    String str2 = threadSummary.A1s;
                    if (str2 != null && str2.length() != 0 && (immutableList = threadSummary.A1B) != null && !immutableList.isEmpty()) {
                        ImmutableList immutableListA0A = ((C2NJ) C273418w.A0D(c273418wA00)).A0A(threadSummary);
                        C24750yX.A0C(immutableListA0A);
                        if (!immutableListA0A.isEmpty() || immutableList.size() <= 1) {
                            C109895Dg c109895Dg = new C109895Dg();
                            c109895Dg.A00 = immutableListA0A;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            return c109895Dg;
                        }
                    }
                    return null;
                }
            }
            interfaceC162297iVA00 = AnonymousClass570.A00(string);
        }
        return interfaceC162297iVA00;
    }

    private final InterfaceC162297iV A02(User user, Integer num, boolean z, boolean z2) throws Resources.NotFoundException {
        AnonymousClass571 anonymousClass571A00;
        String str;
        String strA00;
        InterfaceC162297iV interfaceC162297iVA00;
        String str2;
        String str3;
        Context context = this.A02;
        AnonymousClass571 anonymousClass571A002 = AnonymousClass570.A00(((C8Ut) C273318u.A05(context, 68227)).A01(this.A03, user, true, false));
        HT1 ht1A06 = A06(this);
        C24750yX.A0G(ht1A06, 0);
        WorkUserInfo workUserInfo = user.A0q;
        if (workUserInfo != null && workUserInfo.A03 && (str2 = workUserInfo.A02) != null && str2.length() != 0 && (str3 = workUserInfo.A01) != null && str3.length() != 0) {
            ht1A06.getString(2132035567, str3, str2);
        }
        this.A0D.A00.get();
        String str4 = user.A1b;
        if (z) {
            this.A0C.A00.get();
        }
        C273318u.A05(context, 98615);
        String str5 = user.A1D;
        if (anonymousClass571A002 != null) {
            return anonymousClass571A002;
        }
        if (str4 != null && str4.length() != 0) {
            int iIntValue = num.intValue();
            strA00 = AbstractC30432EMv.A00(A06(this), null, str4, false);
            if (iIntValue != 0) {
                interfaceC162297iVA00 = AbstractC22743Aqr.A01(strA00, 2);
            }
            return interfaceC162297iVA00;
        }
        Integer num2 = C0RG.A01;
        if (!z2 || (str = user.A1S) == null) {
            if (!z || (anonymousClass571A00 = AnonymousClass570.A00(str5)) == null) {
                return null;
            }
            ImmutableList immutableListM411of = ImmutableList.m411of((Object) new C152467Be(anonymousClass571A00, null, false));
            C24750yX.A0C(immutableListM411of);
            return EML.A00(immutableListM411of, num2, true);
        }
        strA00 = AbstractC30432EMv.A00(A06(this), null, str, false);
        interfaceC162297iVA00 = AnonymousClass570.A00(strA00);
        return interfaceC162297iVA00;
    }

    public static final C51332Ox A03(ThreadSummary threadSummary, EMC emc) {
        int iA08;
        EnumC51172Oe enumC51172Oe;
        boolean z;
        boolean z2;
        boolean z3;
        A08(emc);
        boolean zA1X = C18N.A1X(C1CO.A08(), 36313403027365016L);
        C36571hz c36571hz = (C36571hz) C273418w.A0D(emc.A0F);
        if (zA1X) {
            z2 = !emc.A00;
            A08(emc);
            iA08 = C18N.A08(C1CO.A08(), 36594878004267531L);
            z3 = false;
            enumC51172Oe = null;
            z = true;
        } else {
            iA08 = 0;
            enumC51172Oe = null;
            z = true;
            z2 = false;
            z3 = false;
        }
        C51332Ox c51332OxA0H = c36571hz.A0H(threadSummary, enumC51172Oe, "universal_search", iA08, z2, z, z3);
        C24750yX.A0F(c51332OxA0H);
        return c51332OxA0H;
    }

    public static final C109915Di A04(PlatformSearchData platformSearchData, EMC emc) {
        C273418w.A0G(emc.A0A);
        boolean z = platformSearchData instanceof PlatformSearchUserData;
        C273418w.A0G(emc.A0D);
        if (!z) {
            return null;
        }
        ImmutableList.Builder builder = ImmutableList.builder();
        AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(platformSearchData.A03);
        if (anonymousClass571A00 != null || (anonymousClass571A00 = AnonymousClass570.A00(A06(emc).getString(2132026054))) != null) {
            ECH.A1M(anonymousClass571A00, null, builder, true);
        }
        return EML.A00(C1C4.A01(builder), C0RG.A01, true);
    }

    public static final AnonymousClass573 A05(EMC emc, C53292Zf c53292Zf, InterfaceC78183kB interfaceC78183kB) {
        EnumC53302Zg enumC53302Zg = interfaceC78183kB.D9G() ? EnumC53302Zg.ROUND_RECT : EnumC53302Zg.CIRCULAR;
        AnonymousClass572 anonymousClass572 = new AnonymousClass572();
        anonymousClass572.A03(interfaceC78183kB);
        anonymousClass572.A01(c53292Zf);
        anonymousClass572.A02(emc.A0H);
        anonymousClass572.A01 = enumC53302Zg;
        anonymousClass572.A03 = true;
        return anonymousClass572.A00();
    }

    public static final HT1 A06(EMC emc) {
        return (HT1) emc.A0I.A00.get();
    }

    public static final InterfaceC78183kB A07(EMC emc, User user, Integer num) {
        if (user.A1l) {
            return ((C36571hz) emc.A0F.A00.get()).A0S(user, EnumC51172Oe.A0T);
        }
        A08(emc);
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36313403027365016L);
        C36571hz c36571hz = (C36571hz) emc.A0F.A00.get();
        if (!zAc4) {
            return c36571hz.A0U(user, num, !emc.A00);
        }
        C51282Os c51282Os = (C51282Os) emc.A0G.A00.get();
        boolean z = !emc.A00;
        A08(emc);
        return c36571hz.A0T(user, c51282Os.A03(user, C18N.A08(C1CO.A08(), 36594878004267531L), z), num);
    }

    public static final void A08(EMC emc) {
        emc.A0J.A00.get();
    }

    public final InterfaceC162287iU A09(Context context, User user) {
        EnumC40081Izv enumC40081Izv;
        Drawable drawableA03;
        float f;
        String string;
        int iA00;
        C0M4 c0m4 = this.A07.A00;
        c0m4.get();
        C24750yX.A0G(user, 0);
        C1083956z c1083956zA00 = AbstractC1083856y.A00(user.A0a.A00());
        if (c1083956zA00 != null) {
            if (user.A2G) {
                drawableA03 = A00(this);
                iA00 = EnumC45451zD.A09.A00();
                string = A06(this).getString(2132034506);
                f = 20.0f;
            } else {
                WorkUserForeignEntityInfo workUserForeignEntityInfo = user.A0p;
                if (workUserForeignEntityInfo != null) {
                    c0m4.get();
                    EnumC28091Ch enumC28091Ch = workUserForeignEntityInfo.A00;
                    if (enumC28091Ch == EnumC28091Ch.FOREIGN) {
                        enumC40081Izv = EnumC40081Izv.FILLED;
                    } else if (enumC28091Ch == EnumC28091Ch.LIMITED) {
                        enumC40081Izv = EnumC40081Izv.OUTLINE;
                    }
                    C45811zp c45811zp = C45801zo.A03;
                    HT1 ht1A06 = A06(this);
                    K4Z k4z = (K4Z) C273418w.A0D(this.A05);
                    SY2 sy2 = SY2.A29;
                    EnumC40079Izt enumC40079Izt = EnumC40079Izt.SIZE_16;
                    drawableA03 = c45811zp.A03(ht1A06, k4z.A05(context, sy2, enumC40079Izt, enumC40081Izv), C41601rw.A02.A03(context, EnumC41571rt.A1x));
                    if (drawableA03 != null) {
                        c0m4.get();
                        f = enumC40079Izt.mSizeDp;
                        string = null;
                        iA00 = 4;
                    }
                }
            }
            return new C5DU(drawableA03, c1083956zA00, string, f, f, iA00);
        }
        return c1083956zA00;
    }

    public final InterfaceC162287iU A0A(PlatformSearchData platformSearchData) throws Resources.NotFoundException {
        C1083956z c1083956zA00 = AbstractC1083856y.A00(platformSearchData.A01.A00());
        if ((platformSearchData instanceof PlatformSearchUserData) && ((PlatformSearchUserData) platformSearchData).A08) {
            Drawable drawableA00 = A00(this);
            int iA00 = EnumC45451zD.A09.A00();
            String string = A06(this).getString(2132034506);
            if (c1083956zA00 != null) {
                return new C5DU(drawableA00, c1083956zA00, string, 20.0f, 20.0f, iA00);
            }
        }
        return c1083956zA00;
    }

    public final InterfaceC162287iU A0B(ThreadSummary threadSummary) {
        boolean zA13;
        C273418w.A0G(this.A0E);
        C5DM c5dmA00 = EJL.A00(this.A03, threadSummary);
        ThreadKey threadKey = threadSummary.A0i;
        if (threadKey.A12()) {
            Capabilities capabilities = threadSummary.A13;
            if (capabilities != null) {
                zA13 = capabilities.A00(23);
            }
            return c5dmA00;
        }
        zA13 = threadKey.A13();
        if (zA13) {
            return new C5DU(A00(this), c5dmA00, A06(this).getString(2132034506), 20.0f, 20.0f, EnumC45451zD.A09.A00());
        }
        return c5dmA00;
    }

    public final InterfaceC162297iV A0C(FN5 fn5, User user, Integer num, boolean z, boolean z2) throws Resources.NotFoundException {
        InterfaceC162297iV interfaceC162297iVA00;
        String str;
        C24750yX.A0G(num, 5);
        boolean z3 = fn5 == FN5.A0Q;
        if (fn5 == FN5.A09) {
            interfaceC162297iVA00 = AnonymousClass570.A00(((C34117G7p) C273418w.A0D(this.A04)).A00(user));
        } else {
            this.A0D.A00.get();
            boolean zA0A = user.A0A();
            if (z3 || !zA0A) {
                return A02(user, num, z, z2);
            }
            Integer num2 = C0RG.A01;
            ImmutableList.Builder builder = ImmutableList.builder();
            if (z2 && (str = user.A1S) != null) {
                AnonymousClass571 anonymousClass571A00 = AnonymousClass570.A00(AbstractC30432EMv.A00(A06(this), null, str, ECH.A0R(this.A0C).A08()));
                if (anonymousClass571A00 != null) {
                    ECH.A1M(anonymousClass571A00, null, builder, false);
                }
                builder.add((Object) A0K);
            }
            AnonymousClass571 anonymousClass571A002 = AnonymousClass570.A00(A06(this).getString(2132026055));
            if (anonymousClass571A002 != null) {
                ECH.A1M(anonymousClass571A002, null, builder, true);
            }
            InterfaceC162297iV interfaceC162297iVA02 = A02(user, C0RG.A00, z, false);
            if (interfaceC162297iVA02 != null) {
                builder.add((Object) A0K);
                ECH.A1M(interfaceC162297iVA02, null, builder, false);
            }
            interfaceC162297iVA00 = EML.A00(C1C4.A01(builder), num2, true);
        }
        return interfaceC162297iVA00;
    }

    public final C22777ArU A0D(C22776ArT c22776ArT, C32998Fgy c32998Fgy, EFT eft) {
        C34969GiN c34969GiN;
        if (c32998Fgy.A00 != null) {
            c34969GiN = new C34969GiN();
            c34969GiN.A00 = c32998Fgy;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            c34969GiN = null;
        }
        if (c34969GiN != null) {
            return new C22777ArU(null, c34969GiN, c22776ArT, eft, this.A0H);
        }
        return null;
    }
}
