package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.ContextThemeWrapper;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.montage.forked.model.viewer.PollVoteResults;
import com.facebook.messaging.montage.forked.model.viewer.ViewerPollVoteInfo;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.orca.R;
import com.facebook.orca.R$style.C01942;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.secure.strictmodedi.StrictModeDI;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;

/* loaded from: classes8.dex */
public final class KJW implements C4LW {

    /* renamed from: $t */
    public final int f2447$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    public KJW(Object obj, Object obj2, Object obj3, Object obj4, String str, int i) {
        this.f2447$t = i;
        this.A00 = obj3;
        this.A03 = obj4;
        this.A01 = obj;
        this.A02 = obj2;
        this.A04 = str;
    }

    private void A00(Throwable th) {
        boolean zA1T = AnonymousClass001.A1T(th);
        TVv tVv = (TVv) this.A00;
        int[] iArr = TVv.A0U;
        if (tVv.A0G != null) {
            String str = ((EIG) ((InterfaceC36408HRi) this.A02)).A01.A0G;
            Preconditions.checkNotNull(str);
            if (!zA1T) {
                Preconditions.checkNotNull(th);
                th.getMessage();
            }
            ((C58540TMl) this.A03).A01(this.A04);
            C24750yX.A0G(str, 1);
        }
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2447$t) {
            case 0:
                C24750yX.A0G(th, 0);
                ((InterfaceC44421KwP) this.A00).CCN(this.A04, th);
                return;
            case 1:
                C58540TMl c58540TMl = (C58540TMl) this.A03;
                String str = this.A04;
                Map map = c58540TMl.A09;
                if (!map.containsKey(str)) {
                    throw C18N.A0k();
                }
                if (map.get(str) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ViewerPollVoteInfo viewerPollVoteInfoA01 = c58540TMl.A01(str);
                C2N6.A06(viewerPollVoteInfoA01);
                long j = viewerPollVoteInfoA01.A02;
                String str2 = viewerPollVoteInfoA01.A03;
                int i = viewerPollVoteInfoA01.A01;
                Object obj = map.get(str);
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                map.put(str, new ViewerPollVoteInfo(((ViewerPollVoteInfo) obj).A00 + 1, i, str2, j));
                C58540TMl.A00(c58540TMl);
                int[] iArr = TVv.A0U;
                C18960nH.A0H("PollStickerOverlayExperimentalController", "Error while voting on a poll", th);
                A00(th);
                return;
            case 2:
                if (th != null) {
                    th.getMessage();
                    return;
                }
                return;
            case 3:
                C24750yX.A0G(th, 0);
                if (!(th instanceof CancellationException)) {
                    C273418w.A06(((C41678Jld) this.A03).A01).softReport("SubtitlesRequestAPI.Error", AbstractC10760Rg.A0Z("Encountered an error during Subtitles GraphQL Fetch for video: ", this.A04), th);
                }
                C273418w.A0E(((C41678Jld) this.A03).A02).execute(new KVO((InterfaceC44537KyJ) this.A00, th));
                return;
            default:
                JXG jxg = (JXG) this.A00;
                jxg.A00.set(false);
                jxg.A08 = String.valueOf(th);
                JY7 jy7 = (JY7) this.A03;
                jy7.A00("fail_throwable", jxg.A08);
                String message = th.getMessage();
                String string = StrictModeDI.empty;
                jy7.A00("fail_error_message", message != null ? th.getMessage() : StrictModeDI.empty);
                jy7.A00("error_class", AnonymousClass001.A0X(th));
                if (th.getCause() != null) {
                    string = th.getCause().toString();
                }
                jy7.A00("fail_error_cause", string);
                jy7.A00("fail_network_type", ((C57422hk) AbstractC272018e.A07(FbInjector.A00(), 16826)).A02());
                jy7.A03.markerEnd(jy7.A01, jy7.A00, (short) 3);
                return;
        }
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        C45868LlX c45868LlX;
        Object obj2;
        HT4 ht42;
        HT4 ht4A0J3;
        Object obj3;
        HT4 ht4A0J4;
        View viewA0B;
        switch (this.f2447$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                A14 a14 = (A14) this.A03;
                C8I3 c8i3 = (C8I3) this.A01;
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, I37.class, -1010122401, -1277819920)) != null && (ht4A0J2 = C18N.A0J(ht4A0J, I36.class, -1306084975, -409886274)) != null && (c45868LlX = (C45868LlX) AbstractC165607oQ.A0H(ht4A0J2, C45868LlX.class, -837826370, 340043451)) != null) {
                    if (c8i3 == null) {
                        c8i3 = C8I3.UNKNOWN;
                    }
                    C44896LAu c44896LAuA00 = AbstractC47136Mcw.A00(c45868LlX, (QXL) C273418w.A0D(a14.A02), c8i3, "", "", "");
                    if (c44896LAuA00 != null) {
                        ((InterfaceC44421KwP) this.A00).CCq(new EffectItem(c44896LAuA00));
                        return;
                    }
                }
                ((InterfaceC44421KwP) this.A00).CCN(this.A04, null);
                return;
            case 1:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (obj2 = abstractC1519679d2.A03) == null) {
                    A00(null);
                    return;
                }
                HT4 ht43 = (HT4) obj2;
                HT4 ht4A0J5 = C18N.A0J(ht43, C58462jc.class, 309451119, 2068656848);
                if (ht4A0J5 == null || ht4A0J5.A0L(-2034744124, C58462jc.class, -167706386) == null) {
                    A00(new Throwable("Null story card poll recieved on mutation"));
                }
                TVv tVv = (TVv) this.A00;
                String str = this.A04;
                InterfaceC36408HRi interfaceC36408HRi = (InterfaceC36408HRi) this.A02;
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                int[] iArr = TVv.A0U;
                C58540TMl c58540TMl = (C58540TMl) C1C7.A04(anonymousClass473, 163908);
                Map map = c58540TMl.A09;
                if (!map.containsKey(str)) {
                    throw C18N.A0k();
                }
                if (map.get(str) == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                ViewerPollVoteInfo viewerPollVoteInfoA01 = c58540TMl.A01(str);
                C2N6.A06(viewerPollVoteInfoA01);
                long j = viewerPollVoteInfoA01.A02;
                String str2 = viewerPollVoteInfoA01.A03;
                int i = viewerPollVoteInfoA01.A01;
                Object obj4 = map.get(str);
                if (obj4 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                map.put(str, new ViewerPollVoteInfo(((ViewerPollVoteInfo) obj4).A00 + 1, i, str2, j));
                C58540TMl.A00(c58540TMl);
                Preconditions.checkNotNull(obj2);
                HT4 ht4A0J6 = C18N.A0J(ht43, C58462jc.class, 309451119, 2068656848);
                Preconditions.checkNotNull(ht4A0J6);
                C58462jc c58462jcA0K = C18N.A0K(ht4A0J6, -2034744124, -167706386);
                Preconditions.checkNotNull(c58462jcA0K);
                PollVoteResults pollVoteResults = (PollVoteResults) c58540TMl.A08.get(str);
                if (pollVoteResults == null) {
                    pollVoteResults = new PollVoteResults(ImmutableList.m410of(), "", 0L);
                }
                c58540TMl.A02(AbstractC34428GQz.A02(c58462jcA0K, c58462jcA0K.getIntValue(1760627594), true), str, pollVoteResults.A00);
                InterfaceC36408HRi interfaceC36408HRi2 = tVv.A0J;
                Preconditions.checkNotNull(interfaceC36408HRi2);
                String str3 = ((EIG) interfaceC36408HRi2).A01.A0G;
                String str4 = ((EIG) interfaceC36408HRi).A01.A0G;
                if (AbstractC57752iI.A00(str3, str4)) {
                    tVv.A0A();
                }
                JUC juc = tVv.A0G;
                if (juc != null) {
                    Preconditions.checkNotNull(str4);
                    ((C58540TMl) this.A03).A01(str);
                    C24750yX.A0G(str4, 1);
                    C58462jc c58462jcA0w = juc.A01.A0w();
                    TVv tVv2 = juc.A03;
                    if (tVv2.A0C(juc.A04) && c58462jcA0w != null && c58462jcA0w.getBooleanValue(-1749366516)) {
                        FbFrameLayout fbFrameLayout = juc.A07;
                        if (tVv2.A05 != null) {
                            fbFrameLayout.findViewById(R.id._name_removed__res_0x7f0b0852);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 2:
                ((C40762JRh) this.A03).A02.put(this.A04, this.A01);
                return;
            case 3:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (((C85303yD) this.A01).isCancelled()) {
                    return;
                }
                if (abstractC1519679d3 != null && (ht42 = (HT4) abstractC1519679d3.A03) != null && (ht4A0J3 = C18N.A0J(ht42, I2Q.class, 112202875, -1678251692)) != null) {
                    C24750yX.A0C(ht4A0J3.A0c(-1646749039, I2P.class, -411127124));
                    HT4 ht4A0J7 = C18N.A0J(ht42, I2Q.class, 112202875, -1678251692);
                    if (ht4A0J7 == null || AbstractC165607oQ.A0x(ht4A0J7, I2P.class, -1646749039, -411127124).size() != 0) {
                        HT4 ht4A0J8 = C18N.A0J(ht42, I2Q.class, 112202875, -1678251692);
                        if (ht4A0J8 != null) {
                            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J8, I2P.class, -1646749039, -411127124);
                            C41678Jld c41678Jld = (C41678Jld) this.A03;
                            String str5 = this.A04;
                            InterfaceC44537KyJ interfaceC44537KyJ = (InterfaceC44537KyJ) this.A00;
                            HT4 ht44 = (HT4) AbstractC93744aC.A0g(immutableListA0x, 0);
                            ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht44, I2O.class, -289189021, 1737571402);
                            int size = immutableListA0x2.size();
                            ArrayList arrayListA0t = AnonymousClass001.A0t();
                            for (int i2 = 0; i2 < size; i2++) {
                                HT4 ht4A0G = AbstractC165607oQ.A0G(immutableListA0x2, i2);
                                try {
                                    arrayListA0t.add(new C59564TsT(ht4A0G.getIntValue(-1573145462), ht4A0G.getIntValue(1725551537), AbstractC36438HSt.A0u(ht4A0G, -1076648986)));
                                } catch (RuntimeException e) {
                                    C273418w.A06(c41678Jld.A01).softReport("SubtitlesRequestAPI.addEntryError", AbstractC10760Rg.A0Z("Encountered an error while adding entry for video: ", str5), e);
                                    C41678Jld.A00(c41678Jld, interfaceC44537KyJ);
                                    return;
                                }
                            }
                            ht44.A0t(3355);
                            C273418w.A0E(c41678Jld.A02).execute(new KVN(new C40798JSx(str5, ht44.A0t(-1067157689), (C59564TsT[]) arrayListA0t.toArray(new C59564TsT[0]), false), interfaceC44537KyJ));
                            return;
                        }
                        return;
                    }
                }
                C41678Jld c41678Jld2 = (C41678Jld) this.A03;
                C273418w.A06(c41678Jld2.A01).DBI("VideoSubtitles", "Invalid results on fetching subtitles GraphQL.");
                C41678Jld.A00(c41678Jld2, (InterfaceC44537KyJ) this.A00);
                return;
            default:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                QuickPerformanceLogger quickPerformanceLoggerA0m = AbstractC22359AkK.A0m();
                Integer num = C0RG.A01;
                JY7 jy7 = (JY7) this.A03;
                AbstractC85643yp.A01(quickPerformanceLoggerA0m, num, AbstractC165597oP.A00(52), TimeUnit.NANOSECONDS, 238950006, jy7.A00);
                AbstractC36437HSs.A1S(jy7, C18M.A00(90));
                JXG jxg = (JXG) this.A00;
                jy7.A00("last_fail_error", jxg.A08);
                if (abstractC1519679d4 != null && (obj3 = abstractC1519679d4.A03) != null) {
                    HT4 ht45 = (HT4) obj3;
                    if (ht45.A0L(-8488387, I7N.class, -1622131370) != null && (ht4A0J4 = C18N.A0J(ht45, I7N.class, -8488387, -1622131370)) != null) {
                        Context context = (Context) this.A01;
                        J7H j7h = (J7H) C28231Dh.A01(context, 115202);
                        C18N.A0G().putBoolean("hide_dialtone_toggle", true);
                        C0M4 c0m4 = jxg.A02;
                        if (!AbstractC36438HSt.A1Z(c0m4)) {
                            String strA04 = AbstractC36435HSq.A12(jxg.A06).A04((FbUserSession) this.A02, "zboff_auto_paid_snackbar", context.getString(2132018930));
                            Activity activityA0C = AbstractC93754aD.A0C(c0m4);
                            if (activityA0C != null && (viewA0B = ECF.A0B(activityA0C)) != null) {
                                C40986JaG c40986JaGA00 = AbstractC40470JFp.A00(new ContextThemeWrapper(activityA0C, C01942._name_removed__res_0x7f1f04b2), viewA0B, strA04, -2);
                                c40986JaGA00.A02.A0D(new K0A(c40986JaGA00, this, 84), context.getString(2132029486));
                                c40986JaGA00.A01();
                            }
                        }
                        j7h.A00(context, (FbUserSession) this.A02, (C30769Ebg) AbstractC165607oQ.A0H(ht4A0J4, C30769Ebg.class, 1325328393, -1018368739));
                        AbstractC93734aB.A0t(jxg.A04).A01(this.A04);
                        AbstractC36437HSs.A1S(jy7, "screen_marked_seen");
                    }
                }
                jxg.A00.set(false);
                return;
        }
    }
}
