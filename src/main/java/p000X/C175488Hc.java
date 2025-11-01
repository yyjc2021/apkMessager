package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContextable;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.rsys.crypto.gen.CryptoE2eeModel;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* renamed from: X.8Hc */
/* loaded from: classes5.dex */
public final class C175488Hc implements CallerContextable {
    public static final List A0a;
    public static final String __redex_internal_original_name = "VideoExpressionLoader";
    public long A00;
    public C198709aA A01;
    public boolean A02;
    public boolean A03;
    public final Context A04;
    public final FbUserSession A05;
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
    public final C273418w A0H;
    public final C273418w A0I;
    public final C273418w A0J;
    public final C273418w A0K;
    public final C273418w A0L;
    public final C273418w A0M;
    public final C273418w A0N;
    public final C273418w A0O;
    public final C273418w A0P;
    public final C273418w A0Q;
    public final C273418w A0R;
    public final C273418w A0S;
    public final C273418w A0T;
    public final C175498Hd A0U;
    public final Set A0V;
    public final Set A0W;
    public final Set A0X;
    public final C9a6 A0Y;
    public final C188478uY A0Z;

    static {
        ImmutableList immutableListM413of = ImmutableList.m413of((Object) "MASK", (Object) "PARTICLE", (Object) "STYLE_TRANSFER");
        C24750yX.A0C(immutableListM413of);
        A0a = immutableListM413of;
    }

    public C175488Hc(FbUserSession fbUserSession) {
        C24750yX.A0G(fbUserSession, 1);
        this.A05 = fbUserSession;
        this.A07 = AbstractC29061Hl.A02(fbUserSession, 114751);
        this.A0K = C273518x.A00(32785);
        this.A0T = C273518x.A00(16398);
        this.A0P = C273518x.A00(114690);
        this.A0O = C273318u.A00(67189);
        this.A0C = C273518x.A00(65750);
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A0E = C273318u.A01(contextA00, 66397);
        this.A0I = C273518x.A00(65727);
        this.A0D = C273518x.A00(16661);
        Context contextA002 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA002);
        this.A04 = contextA002;
        this.A0R = C27791Ba.A00(contextA002, 49494);
        this.A08 = C273318u.A00(67450);
        this.A0H = C273318u.A00(67103);
        Context contextA003 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA003);
        this.A0A = C273318u.A01(contextA003, 66734);
        this.A09 = AbstractC29061Hl.A02(fbUserSession, 66833);
        Context contextA004 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA004);
        this.A0B = C273318u.A01(contextA004, 66748);
        Context contextA005 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA005);
        this.A0L = C273318u.A01(contextA005, 66749);
        this.A0S = C273318u.A00(67695);
        this.A0Q = C273318u.A00(69105);
        this.A0G = C273318u.A00(67693);
        this.A0N = C273318u.A00(67692);
        this.A0J = C273318u.A00(114839);
        this.A0F = AbstractC29061Hl.A02(fbUserSession, 67184);
        this.A06 = C273518x.A00(65725);
        this.A0U = ((C186188pa) AbstractC272018e.A05(66363)).A05(contextA002, fbUserSession);
        this.A0X = Collections.newSetFromMap(new ConcurrentHashMap());
        this.A0W = Collections.newSetFromMap(new ConcurrentHashMap());
        this.A0V = Collections.newSetFromMap(new ConcurrentHashMap());
        this.A0M = C273518x.A00(16431);
        this.A0Y = new C191388zb(this, 0);
        this.A0Z = new C188478uY(this, 1);
    }

    public static final C8HU A00(C175488Hc c175488Hc) {
        return (C8HU) AbstractC29061Hl.A06(c175488Hc.A05, 66018);
    }

    private final void A01() {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        FbUserSession fbUserSession = this.A05;
        ((C175558Hj) AbstractC29061Hl.A06(fbUserSession, 66439)).A02(this.A0Y);
        ((C40561pr) AbstractC29061Hl.A06(fbUserSession, 68177)).A03(this.A0Z, C18170lm.A00);
        InterfaceC22093Afb interfaceC22093Afb = A00(this).A0F;
        C24750yX.A0G(interfaceC22093Afb, 0);
        this.A0W.add(interfaceC22093Afb);
        InterfaceC21963AdM interfaceC21963AdM = A00(this).A0P;
        C24750yX.A0G(interfaceC21963AdM, 0);
        this.A0V.add(interfaceC21963AdM);
        InterfaceC22094Afc interfaceC22094Afc = A00(this).A0G;
        C24750yX.A0G(interfaceC22094Afc, 0);
        Set set = this.A0X;
        set.add(interfaceC22094Afc);
        InterfaceC22094Afc interfaceC22094Afc2 = ((C175558Hj) AbstractC29061Hl.A06(fbUserSession, 66439)).A03;
        C24750yX.A0G(interfaceC22094Afc2, 0);
        set.add(interfaceC22094Afc2);
    }

    public static final void A02(C175488Hc c175488Hc, C208199uW c208199uW) {
        FbUserSession fbUserSession = c175488Hc.A05;
        C175608Hp c175608Hp = (C175608Hp) AbstractC29061Hl.A06(fbUserSession, 67694);
        c208199uW.A00 = c175608Hp.A0A.size() + c175608Hp.A09.size() + c175608Hp.A0B.size() + c175608Hp.A08.size() + c175608Hp.A05.size() + c175608Hp.A04.size() + c175608Hp.A07.size() + c175608Hp.A0C.size() + c175608Hp.A0D.size() + c175608Hp.A06.size() + (c175608Hp.A02 == null ? 0 : 1);
        c208199uW.A02 = C273418w.A01(c208199uW.A08) - c208199uW.A01;
        c208199uW.A0C = true;
        long j = c208199uW.A03;
        if (j != 0) {
            c208199uW.A0A = Long.valueOf(TimeUnit.MILLISECONDS.toSeconds(C273418w.A01(c208199uW.A08)) - j);
        }
        C208199uW.A00(fbUserSession, c208199uW);
        C273418w.A0E(c175488Hc.A0T).execute(new APO(c175488Hc));
    }

    public static final boolean A03(C175488Hc c175488Hc) {
        CryptoE2eeModel cryptoE2eeModel = (CryptoE2eeModel) AbstractC186988qx.A04(CryptoE2eeModel.CONVERTER, AbstractC165627oS.A0t(c175488Hc.A05));
        boolean z = false;
        if (cryptoE2eeModel != null && cryptoE2eeModel.mode == 2) {
            z = true;
        }
        return !z;
    }

    public static final boolean A04(C175488Hc c175488Hc) {
        C0M4 c0m4 = c175488Hc.A0P.A00;
        C05E c05e = (C05E) c0m4.get();
        Integer num = C0RG.A00;
        if (c05e.A07(num) > 0) {
            return ((C05E) c0m4.get()).A09(num, 36700160L);
        }
        return false;
    }

    public final EnumC39817IvO A05(EffectItem effectItem) {
        EnumC39817IvO enumC39817IvOA02;
        return (effectItem == null || (enumC39817IvOA02 = ((AbstractC36549HYc) C273418w.A0D(this.A07)).A00.A02(effectItem)) == null) ? EnumC39817IvO.A02 : enumC39817IvOA02;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A06(C209399xV c209399xV) throws Resources.NotFoundException {
        boolean z;
        ArrayList arrayListA0t;
        C123985sb c123985sb;
        FbUserSession fbUserSession;
        int i;
        C8I5 c8i5 = c209399xV.A00;
        C8I5 c8i52 = C8I5.A05;
        if ((c8i5 == c8i52 || c8i5 == C8I5.A0C || c8i5 == C8I5.A0B || c8i5 == C8I5.A03) && this.A02) {
            return;
        }
        A01();
        C273418w.A0G(this.A0O);
        Context contextA00 = FbInjector.A00();
        C9Y2 c9y2 = c209399xV.A01;
        long j = this.A00;
        C24750yX.A0G(contextA00, 1);
        C18O.A1L(c9y2, 2, c8i5);
        C208199uW c208199uW = new C208199uW();
        c208199uW.A04 = contextA00;
        c208199uW.A06 = c9y2;
        c208199uW.A05 = c8i5;
        c208199uW.A03 = j;
        C273418w c273418wA0P = AbstractC165607oQ.A0P();
        c208199uW.A08 = c273418wA0P;
        c208199uW.A09 = C273518x.A00(65723);
        c208199uW.A01 = C273418w.A01(c273418wA0P);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (!(!A00(this).A06().isEmpty())) {
            if (c8i5 == c8i52) {
                this.A02 = true;
            }
            if (c8i5 == C8I5.A04) {
                z = c8i5 == C8I5.A02;
            }
            if (A03(this)) {
                ((C35261ff) C273418w.A0D(this.A0D)).A01(AbstractC10760Rg.A1D("rtc_msqrd_gyro_sensor.", AbstractC175188Fq.A02(this.A04)));
            }
            C175498Hd c175498Hd = this.A0U;
            ((AbstractC36548HYb) c175498Hd).A00 = new AA8(c209399xV, this, c208199uW, z);
            arrayListA0t = AnonymousClass001.A0t();
            C0M4 c0m4 = this.A0E.A00;
            c0m4.get();
            AbstractC272018e.A05(66454);
            if (C123995sc.A00()) {
                if (c9y2 != C9Y2.A03) {
                    arrayListA0t.add(C8I3.EFFECT);
                }
                arrayListA0t.add(C8I3.REACTION);
                arrayListA0t.add(C8I3.EVENT);
            }
            c123985sb = (C123985sb) AbstractC272018e.A05(69391);
            fbUserSession = this.A05;
            if (c123985sb.A03(fbUserSession) && !((C208539va) C273418w.A0D(this.A0H)).A00()) {
                arrayListA0t.add(!C123985sb.A00(fbUserSession) ? C8I3.AVATAR_IRL_PRESETS : C8I3.AVATAR_SDK_PRESETS);
            }
            c0m4.get();
            if (((C123995sc) AbstractC272018e.A05(66454)).A01(false)) {
                arrayListA0t.add(C8I3.INTERACTIVE);
            }
            if (arrayListA0t.isEmpty()) {
                int dimensionPixelSize = this.A04.getResources().getDimensionPixelSize(2132344901);
                if (((C208539va) C273418w.A0D(this.A0H)).A00() || C1928898c.A00((C1928898c) C273418w.A0D(this.A09), C1928898c.A08) == 2) {
                    c0m4.get();
                    i = 86400;
                } else {
                    i = 0;
                }
                EnumC39767Iua enumC39767Iua = EnumC39767Iua.A03;
                c0m4.get();
                c175498Hd.A0A(AbstractC209839ye.A00(enumC39767Iua, Integer.valueOf(i), "RTC", null, null, null, "NORMAL", ConstantsKt.CAMERA_ID_FRONT, null, ImmutableList.copyOf((Collection) AbstractC16250gj.A1H("RTC", "RTC_BACKGROUND", "RTC_AVATAR_PRESETS", "RTC_FILTERS", "PERMALINK")), null, A0a, arrayListA0t, dimensionPixelSize, dimensionPixelSize, 100, 100, true, false, true, c8i5 == C8I5.A02, true, ((C175178Fp) C273418w.A0D(this.A0G)).A01()));
                if (A03(this)) {
                    ((C35261ff) C273418w.A0D(this.A0D)).A01("rtc_msqrd_graphql_query_montage.request");
                }
            } else {
                C0NH c0nhA06 = C273418w.A06(this.A0I);
                C09E c09eA01 = C09D.A01("rtc_msqrd_art_loader", "No intents specified.");
                c09eA01.A00 = 1;
                c0nhA06.DBH(new C09D(c09eA01));
            }
            C0M4 c0m42 = this.A0J.A00;
            C41753Jmy.A00((C41753Jmy) c0m42.get());
            if (C18N.A1X(C1CO.A08(), 36318187620415023L)) {
                C40295J8q c40295J8qA00 = C41753Jmy.A00((C41753Jmy) c0m42.get());
                c40295J8qA00.A02.A02(c40295J8qA00.A03);
            }
            C8I3 c8i3 = C8I3.AVATAR_SDK_PRESETS;
            ImmutableMap immutableMap = c209399xV.A02;
            C209279xH c209279xH = (C209279xH) immutableMap.get(c8i3);
            int i2 = c209279xH == null ? c209279xH.A00 : 0;
            if (((C208539va) C273418w.A0D(this.A0H)).A00()) {
                C193739Ck c193739Ck = (C193739Ck) C273418w.A0D(this.A0A);
                C22563Ani c22563Ani = new C22563Ani(i2, 0, this, c8i5);
                C1928898c c1928898c = (C1928898c) AbstractC93754aD.A0m(c193739Ck.A01, fbUserSession, 66833);
                c193739Ck.A04(fbUserSession, c8i5, (C175138Fk) C273418w.A0D(c193739Ck.A02), C1928898c.A00(c1928898c, C1928898c.A08) == 2 ? null : C18O.A0Z(), new C29972E3n(17, c22563Ani, c1928898c, c193739Ck), c193739Ck.A04);
            }
            C175148Fl c175148Fl = (C175148Fl) C273418w.A0D(this.A0B);
            c175148Fl.A04(fbUserSession, c8i5, (C175138Fk) C273418w.A0D(c175148Fl.A01), null, c175148Fl.A05, c175148Fl.A04);
            C175168Fo c175168Fo = (C175168Fo) C273418w.A0D(this.A0L);
            c175168Fo.A04(fbUserSession, c8i5, (C175138Fk) C273418w.A0D(c175168Fo.A01), null, c175168Fo.A05, c175168Fo.A04);
            C209279xH c209279xH2 = (C209279xH) immutableMap.get(C8I3.THIRD_PARTY);
            A08(c8i5, c209279xH2 == null ? c209279xH2.A00 : 0);
            C209279xH c209279xH3 = (C209279xH) immutableMap.get(C8I3.MULTIPEER);
            A07(c8i5, c209279xH3 == null ? c209279xH3.A00 : 0);
        }
        if (c8i5 != C8I5.A0A && c8i5 != C8I5.A03) {
            c208199uW.A07 = C9YA.A03;
            C273418w.A0E(this.A0M).execute(new ARV(this, c208199uW));
            return;
        }
        if (c8i5 == C8I5.A0C || c8i5 == C8I5.A0B || c8i5 == C8I5.A03) {
        }
        if (c8i5 == C8I5.A04) {
        }
        if (A03(this)) {
        }
        C175498Hd c175498Hd2 = this.A0U;
        ((AbstractC36548HYb) c175498Hd2).A00 = new AA8(c209399xV, this, c208199uW, z);
        arrayListA0t = AnonymousClass001.A0t();
        C0M4 c0m43 = this.A0E.A00;
        c0m43.get();
        AbstractC272018e.A05(66454);
        if (C123995sc.A00()) {
        }
        c123985sb = (C123985sb) AbstractC272018e.A05(69391);
        fbUserSession = this.A05;
        if (c123985sb.A03(fbUserSession)) {
            arrayListA0t.add(!C123985sb.A00(fbUserSession) ? C8I3.AVATAR_IRL_PRESETS : C8I3.AVATAR_SDK_PRESETS);
        }
        c0m43.get();
        if (((C123995sc) AbstractC272018e.A05(66454)).A01(false)) {
        }
        if (arrayListA0t.isEmpty()) {
        }
        C0M4 c0m422 = this.A0J.A00;
        C41753Jmy.A00((C41753Jmy) c0m422.get());
        if (C18N.A1X(C1CO.A08(), 36318187620415023L)) {
        }
        C8I3 c8i32 = C8I3.AVATAR_SDK_PRESETS;
        ImmutableMap immutableMap2 = c209399xV.A02;
        C209279xH c209279xH4 = (C209279xH) immutableMap2.get(c8i32);
        if (c209279xH4 == null) {
        }
        if (((C208539va) C273418w.A0D(this.A0H)).A00()) {
        }
        C175148Fl c175148Fl2 = (C175148Fl) C273418w.A0D(this.A0B);
        c175148Fl2.A04(fbUserSession, c8i5, (C175138Fk) C273418w.A0D(c175148Fl2.A01), null, c175148Fl2.A05, c175148Fl2.A04);
        C175168Fo c175168Fo2 = (C175168Fo) C273418w.A0D(this.A0L);
        c175168Fo2.A04(fbUserSession, c8i5, (C175138Fk) C273418w.A0D(c175168Fo2.A01), null, c175168Fo2.A05, c175168Fo2.A04);
        C209279xH c209279xH22 = (C209279xH) immutableMap2.get(C8I3.THIRD_PARTY);
        A08(c8i5, c209279xH22 == null ? c209279xH22.A00 : 0);
        C209279xH c209279xH32 = (C209279xH) immutableMap2.get(C8I3.MULTIPEER);
        A07(c8i5, c209279xH32 == null ? c209279xH32.A00 : 0);
    }

    public final void A07(C8I5 c8i5, int i) {
        C8Fn c8Fn = (C8Fn) C273418w.A0D(this.A0N);
        c8Fn.A04(this.A05, c8i5, (C175138Fk) C273418w.A0D(c8Fn.A02), null, new C43993Koo(21, c8Fn, new C22563Ani(i, 1, this, c8i5)), c8Fn.A04);
    }

    public final void A08(C8I5 c8i5, int i) {
        C175158Fm c175158Fm = (C175158Fm) C273418w.A0D(this.A0Q);
        c175158Fm.A04(this.A05, c8i5, (C175138Fk) C273418w.A0D(c175158Fm.A01), null, new C43993Koo(29, c175158Fm, new C22563Ani(i, 2, this, c8i5)), c175158Fm.A04);
    }

    public final void A09(C8I5 c8i5, EffectItem effectItem, Integer num, boolean z, boolean z2, boolean z3, boolean z4) {
        A01();
        if (A04(this)) {
            return;
        }
        C8HU c8huA00 = A00(this);
        if (z3) {
            c8huA00.A02 = effectItem;
            c8huA00.A09 = num;
        }
        C0M4 c0m4 = this.A07.A00;
        EnumC39817IvO enumC39817IvOA02 = ((AbstractC36549HYc) c0m4.get()).A00.A02(effectItem);
        if (enumC39817IvOA02 != EnumC39817IvO.A04) {
            if (enumC39817IvOA02 == EnumC39817IvO.A02 && !z2 && z4) {
                C8HU.A02(A00(this), null, effectItem, "rtc_effect_download_start", (String) AbstractC93754aD.A0l(66270));
                C8HU.A02(A00(this), null, effectItem, "rtc_effect_download_complete", (String) AbstractC93754aD.A0l(66270));
                return;
            }
            return;
        }
        try {
            C8HU.A02(A00(this), null, effectItem, "rtc_effect_download_start", (String) AbstractC93754aD.A0l(66270));
            if (((AbstractC36549HYc) c0m4.get()).A05(z ? new C193639Bv(this, effectItem, 1) : null, new ACM(this), effectItem, !z3) && A03(this)) {
                ((C35261ff) C273418w.A0D(this.A0D)).A01("rtc_msqrd_asset_download.request");
            }
        } catch (NullPointerException e) {
            Locale locale = Locale.US;
            C0M4 c0m42 = this.A06.A00;
            Long lValueOf = Long.valueOf(((C1GO) c0m42.get()).A09());
            Long lValueOf2 = Long.valueOf(((C1GO) c0m42.get()).A08());
            Boolean boolValueOf = Boolean.valueOf(z2);
            Object obj = c8i5;
            if (c8i5 == null) {
                obj = "";
            }
            C19510oB.A06(AbstractC19630oQ.AAe, C18N.A0x(locale, "Logger crash: %d, %d, %b, %s", Arrays.copyOf(new Object[]{lValueOf, lValueOf2, boolValueOf, obj}, 4)));
            throw e;
        }
    }

    public final void A0A(C8I5 c8i5, EffectItem effectItem, boolean z) {
        C24750yX.A0G(effectItem, 0);
        if (A04(this)) {
            return;
        }
        A09(c8i5, effectItem, null, z, false, false, false);
    }

    public final boolean A0B(C92Q c92q) {
        if (c92q.A00 == 1) {
            return true;
        }
        if (!(c92q instanceof C193779Co)) {
            return A0C(c92q.A01());
        }
        InterfaceC22267Ain interfaceC22267Ain = ((C193779Co) c92q).A00;
        C273418w.A0G(this.A08);
        return A0S.A00(interfaceC22267Ain) == C0RG.A0C;
    }

    public final boolean A0C(EffectItem effectItem) {
        if (effectItem == null) {
            return false;
        }
        C92Q c92q = C92Q.A01;
        return AbstractC202069iL.A00(effectItem) || ((AbstractC36549HYc) C273418w.A0D(this.A07)).A00.A02(effectItem) == EnumC39817IvO.A02;
    }
}
