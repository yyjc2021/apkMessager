package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.icu.text.MeasureFormat;
import android.icu.util.Measure;
import android.icu.util.MeasureUnit;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.graphql.enums.EnumHelper;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.xapp.messaging.threadview.model.audio.WaveformData;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.67H */
/* loaded from: classes4.dex */
public final class C67H {
    public final Context A00;
    public final C1Ae A01;
    public final C273418w A02;
    public final C273418w A03;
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
    public final InterfaceC163117jv A0E;
    public final InterfaceC163117jv A0F;
    public final InterfaceC163117jv A0G;
    public final InterfaceC163117jv A0H;
    public final InterfaceC163117jv A0I;
    public final InterfaceC163117jv A0J;
    public final InterfaceC163117jv A0K;
    public final C273418w A0L = C273518x.A00(131091);

    public C67H(C1Ae c1Ae) {
        this.A01 = c1Ae;
        Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
        C24750yX.A0C(contextA00);
        this.A00 = contextA00;
        this.A03 = C273518x.A00(98397);
        this.A06 = C273518x.A00(67656);
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        this.A05 = C273318u.A03(interfaceC76673fl, 69003);
        this.A0B = C273318u.A03(interfaceC76673fl, 68055);
        this.A07 = C273518x.A00(68537);
        this.A0D = C273518x.A00(69337);
        this.A04 = C273518x.A00(82231);
        this.A02 = C273518x.A00(67365);
        this.A0A = C273518x.A00(69011);
        this.A08 = C273318u.A03(interfaceC76673fl, 66201);
        this.A0C = C273518x.A00(82952);
        this.A09 = C273518x.A00(131141);
        this.A0F = C67I.A00;
        this.A0E = C67J.A00;
        this.A0K = C67K.A00;
        this.A0I = C67L.A00;
        this.A0J = C67M.A00;
        this.A0H = C67N.A00;
        this.A0G = C67O.A00;
    }

    public static final InterfaceC90164Io A00(C67H c67h) {
        return (InterfaceC90164Io) c67h.A0L.A00.get();
    }

    public static final List A01(FbUserSession fbUserSession, ThreadKey threadKey, C67H c67h) {
        C09H c09hA1O = AbstractC16950jO.A1O();
        boolean zA15 = threadKey.A15();
        if (zA15) {
            C273418w c273418w = c67h.A03;
            if (!((AbstractC90794Lp) C273418w.A0D(c273418w)).A0T()) {
                C273418w.A0G(c67h.A08);
                if (!C18N.A1X(A00(c67h), 36321803982882984L)) {
                    C159757eK c159757eK = new C159757eK();
                    c159757eK.A00 = fbUserSession;
                    c159757eK.A01 = C273318u.A00(66201);
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    c09hA1O.add(c159757eK);
                }
            }
            if (!((AbstractC90794Lp) C273418w.A0D(c273418w)).A0T() && C18N.A1X(A00(c67h), 36320695881777894L) && C18N.A1X(A00(c67h), 36321803982882984L)) {
                c09hA1O.add(C159787eN.A00);
            }
        }
        if (zA15) {
            C273418w.A0G(c67h.A04);
            if (C5LG.A00(fbUserSession)) {
                c09hA1O.add(C159767eL.A00);
            }
        }
        if (threadKey.A1P()) {
            C159747eJ c159747eJ = new C159747eJ();
            c159747eJ.A00 = fbUserSession;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c09hA1O.add(c159747eJ);
        }
        if (threadKey.A1A()) {
            c09hA1O.add(C159777eM.A00);
        }
        if (threadKey.A18() || threadKey.A17() || (threadKey.A1F() && ((C34331dm) C273418w.A0D(c67h.A02)).A02() == 1)) {
            c09hA1O.add(AMJ.A00);
        }
        if (threadKey.A12()) {
            c09hA1O.add(C130236Aw.A00);
        }
        return AbstractC16950jO.A1P(c09hA1O);
    }

    public static final List A02(final FbUserSession fbUserSession, ThreadKey threadKey, C67H c67h) {
        C6AI c6ai = C6AI.A01;
        C6AJ c6aj = C6AJ.A00;
        C6AK c6ak = C6AK.A01;
        C6AL c6al = C6AL.A00;
        C6AN c6an = null;
        C59273TlH c59273TlH = (threadKey.A13() && ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72339824936684631L)) ? C59273TlH.A00 : null;
        final Context context = c67h.A00;
        final boolean zAc4 = ((MobileConfigUnsafeContext) A00(c67h)).Ac4(36320502608052673L);
        InterfaceC163187k2 interfaceC163187k2 = new InterfaceC163187k2(context, zAc4) { // from class: X.6AM
            public final Context A00;
            public final C273418w A01 = C273518x.A00(131160);
            public final boolean A02;

            {
                this.A00 = context;
                this.A02 = zAc4;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
            @Override // p000X.InterfaceC163187k2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
                boolean z;
                AbstractC187648sH abstractC187648sH;
                boolean z2;
                InterfaceC21909AcT c139186fT;
                JSONObject jSONObject = null;
                C24750yX.A0G(interfaceC165277nf, 0);
                AbstractC187648sH abstractC187648sH2 = (AbstractC187648sH) interfaceC165277nf;
                if (abstractC187648sH2.A0B("__typename").hashCode() != 1646208892) {
                    z = false;
                } else {
                    jSONObject = abstractC187648sH2.A00;
                    z = true;
                }
                if (z) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("location_metadata");
                    if (jSONObjectOptJSONObject == null) {
                        abstractC187648sH = null;
                    } else {
                        try {
                            abstractC187648sH = (AbstractC187648sH) C7GD.class.getConstructor(JSONObject.class).newInstance(jSONObjectOptJSONObject);
                        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
                            AbstractC187648sH.A02 = e;
                            abstractC187648sH = null;
                        }
                    }
                    if (AbstractC93764aE.A02(abstractC187648sH) == -605729037) {
                        JSONObject jSONObject2 = abstractC187648sH.A00;
                        String strA19 = AbstractC93734aB.A19("session_id", jSONObject2);
                        String strA192 = AbstractC93734aB.A19("encryption_key", jSONObject2);
                        long jOptLong = jSONObject2.optLong("event_timestamp_ms");
                        String strA0c = AbstractC93764aE.A0c("initial_encrypted_coordinate", jSONObject2);
                        if (AbstractC93754aD.A0j(EnumC32492FMk.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, C18M.A00(575), jSONObject2) != EnumC32492FMk.ENDED) {
                            z2 = 3600000 + jOptLong < C273418w.A00(this.A01);
                        }
                        if (this.A02) {
                            c139186fT = new C7pR(new C186418px((EnumC78663l7) null, new C130906Du(null, null, null, null, null, AbstractC165597oP.A00(770)), AbstractC93744aC.A0k(this.A00.getResources(), 2132035270)), strA19, strA192, strA0c, jOptLong, z2);
                        } else {
                            Context context2 = this.A00;
                            c139186fT = new C139186fT(null, null, null, null, C18N.A0t(context2, 2132025971), C18N.A0t(context2, 2132025822), C17700kr.A00, Integer.MAX_VALUE, Integer.MAX_VALUE, false);
                        }
                        return c139186fT;
                    }
                }
                return null;
            }
        };
        if (threadKey.A16() || threadKey.A15() || threadKey.A1R() || c67h.A09.A00.get() == C02P.A0X) {
            c6an = new C6AN();
            c6an.A00 = fbUserSession;
            c6an.A01 = (C6AO) C1C7.A02(null, fbUserSession, 69025);
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        InterfaceC163187k2 interfaceC163187k22 = new InterfaceC163187k2(fbUserSession, context) { // from class: X.6AP
            public final Context A00;
            public final FbUserSession A01;

            {
                this.A01 = fbUserSession;
                this.A00 = context;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:14:0x007c  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x008a  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x011a  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x0142  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x0195  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x01bf  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x01c2  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x022e  */
            @Override // p000X.InterfaceC163187k2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) throws Resources.NotFoundException {
                Resources resources;
                int i;
                String string;
                String strA0k;
                Ph2 ph2;
                String str;
                String string2;
                String str2;
                C24750yX.A0G(interfaceC165277nf, 0);
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
                if (abstractC187648sH.A0B("__typename").hashCode() != 999655909) {
                    return null;
                }
                JSONObject jSONObject = abstractC187648sH.A00;
                Enum enumA00 = EnumHelper.A00(jSONObject.optString("call_type"), Ph2.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                C24750yX.A0C(enumA00);
                Enum enumA002 = EnumHelper.A00(jSONObject.optString("call_state"), EnumC32483FMb.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                C24750yX.A0C(enumA002);
                int iOptInt = jSONObject.optInt("call_duration_sec");
                String strOptString = jSONObject.optString("event_actor_id");
                C24750yX.A0C(strOptString);
                long jOptLong = jSONObject.optLong("event_time_ms");
                boolean zEquals = strOptString.equals(((FbUserSessionImpl) this.A01).A00);
                int iOrdinal = ((EnumC32483FMb) enumA002).ordinal();
                if (iOrdinal == 3 || iOrdinal == 2) {
                    Ph2 ph22 = Ph2.VIDEO;
                    resources = this.A00.getResources();
                    i = 2132032474;
                    if (enumA00 == ph22) {
                        i = 2132032482;
                    }
                } else {
                    if (iOrdinal != 1) {
                        string = "";
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        Long lValueOf = Long.valueOf(jOptLong);
                        if (iOrdinal != 3) {
                            strA0k = AbstractC93744aC.A0k(this.A00.getResources(), 2132032480);
                        } else if (iOrdinal != 2) {
                            if (iOrdinal != 1) {
                                strA0k = "";
                            } else {
                                strA0k = lValueOf == null ? this.A00.getResources().getString(2132032481) : ((C56862gg) C272118f.A01(65554)).A00().format(lValueOf);
                                if (strA0k == null) {
                                    C24750yX.A0F(strA0k);
                                }
                            }
                        } else if (numValueOf != null && iOptInt > 0) {
                            long jA02 = AbstractC065506r.A02(C06q.A08, iOptInt);
                            long jA07 = C065606s.A07(C06q.A03, jA02);
                            int iA00 = C065606s.A00(jA02);
                            int iA02 = C065606s.A02(jA02);
                            MeasureFormat measureFormat = MeasureFormat.getInstance(((C1D3) C272118f.A01(16469)).A04(), MeasureFormat.FormatWidth.SHORT);
                            ArrayList arrayList = new ArrayList();
                            if (jA07 > 0) {
                                arrayList.add(new Measure(Long.valueOf(jA07), MeasureUnit.HOUR));
                            }
                            if (iA00 > 0) {
                                arrayList.add(new Measure(Integer.valueOf(iA00), MeasureUnit.MINUTE));
                            }
                            if (iA02 > 0) {
                                arrayList.add(new Measure(Integer.valueOf(iA02), MeasureUnit.SECOND));
                            }
                            Measure[] measureArr = (Measure[]) arrayList.toArray(new Measure[0]);
                            String measures = measureFormat.formatMeasures((Measure[]) Arrays.copyOf(measureArr, measureArr.length));
                            C24750yX.A0C(measures);
                            strA0k = AbstractC18140lj.A0Y(measures, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "");
                        }
                        ph2 = Ph2.VIDEO;
                        Uri uriA04 = null;
                        if (enumA00 != ph2) {
                            if (iOrdinal == 3) {
                                str = zEquals ? "ls://circleicon?icon=camcorder-outgoing&iconColor=staticWhite&circleColor=green" : "ls://circleicon?icon=camcorder-incoming&iconColor=staticWhite&circleColor=green";
                            } else if (iOrdinal == 2) {
                                str = zEquals ? "ls://circleicon?icon=camcorder-outgoing&iconColor=staticWhite&circleColor=black34" : "ls://circleicon?icon=camcorder-incoming&iconColor=staticWhite&circleColor=black34";
                            } else if (iOrdinal == 1) {
                                str = zEquals ? "ls://circleicon?icon=camcorder-missed&iconColor=staticWhite&circleColor=black34" : "ls://circleicon?icon=camcorder-missed&iconColor=staticWhite&circleColor=red";
                            }
                            try {
                                uriA04 = C0C4.A04(str);
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                        } else {
                            if (iOrdinal == 3) {
                                str = zEquals ? "ls://circleicon?icon=phone-outgoing&iconColor=staticWhite&circleColor=green" : "ls://circleicon?icon=phone-incoming&iconColor=staticWhite&circleColor=green";
                            } else if (iOrdinal == 2) {
                                str = zEquals ? "ls://circleicon?icon=phone-outgoing&iconColor=staticWhite&circleColor=black34" : "ls://circleicon?icon=phone-incoming&iconColor=staticWhite&circleColor=black34";
                            } else if (iOrdinal == 1) {
                                str = zEquals ? "ls://circleicon?icon=phone-missed&iconColor=staticWhite&circleColor=black34" : "ls://circleicon?icon=phone-missed&iconColor=staticWhite&circleColor=red";
                            }
                            uriA04 = C0C4.A04(str);
                        }
                        boolean z = enumA00 == ph2;
                        if (iOrdinal != 3) {
                            string2 = this.A00.getResources().getString(2132032477);
                            str2 = z ? "xma_rtc_ongoing_video" : "xma_rtc_ongoing_audio";
                        } else if (iOrdinal == 2) {
                            string2 = AbstractC93744aC.A0k(this.A00.getResources(), zEquals ? 2132032475 : 2132032476);
                            str2 = z ? "xma_rtc_ended_video" : "xma_rtc_ended_audio";
                        } else if (iOrdinal != 1) {
                            string2 = "";
                            str2 = "";
                        } else {
                            string2 = AbstractC93744aC.A0k(this.A00.getResources(), zEquals ? 2132032475 : 2132032476);
                            str2 = z ? "xma_rtc_missed_video" : "xma_rtc_missed_audio";
                        }
                        List listSingletonList = Collections.singletonList(new C186418px(new C130906Du(null, null, null, null, null, str2), string2));
                        C24750yX.A0C(listSingletonList);
                        return new C139186fT(uriA04, null, null, null, string, strA0k, listSingletonList, 1, 1, false);
                    }
                    Ph2 ph23 = Ph2.VIDEO;
                    resources = this.A00.getResources();
                    i = 2132032478;
                    if (enumA00 == ph23) {
                        i = 2132032479;
                    }
                }
                string = resources.getString(i);
                if (string == null) {
                    C24750yX.A0F(string);
                }
                Integer numValueOf2 = Integer.valueOf(iOptInt);
                Long lValueOf2 = Long.valueOf(jOptLong);
                if (iOrdinal != 3) {
                }
                ph2 = Ph2.VIDEO;
                Uri uriA042 = null;
                if (enumA00 != ph2) {
                }
                if (enumA00 == ph2) {
                }
                if (iOrdinal != 3) {
                }
                List listSingletonList2 = Collections.singletonList(new C186418px(new C130906Du(null, null, null, null, null, str2), string2));
                C24750yX.A0C(listSingletonList2);
                return new C139186fT(uriA042, null, null, null, string, strA0k, listSingletonList2, 1, 1, false);
            }
        };
        InterfaceC163187k2 interfaceC163187k23 = new InterfaceC163187k2(fbUserSession) { // from class: X.6AQ
            public final FbUserSession A00;

            {
                this.A00 = fbUserSession;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC163187k2
            public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
                if (!C18N.A1X(C1CO.A05(interfaceC165277nf), 2378186944426289420L)) {
                    return null;
                }
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
                if (AbstractC93754aD.A01(abstractC187648sH) != 2003829983) {
                    return null;
                }
                JSONObject jSONObject = abstractC187648sH.A00;
                String strA19 = AbstractC93734aB.A19("question", jSONObject);
                String strA192 = AbstractC93734aB.A19("emoji_answer", jSONObject);
                String strA0c = AbstractC93764aE.A0c("recipient_prompt_text", jSONObject);
                C7pW c7pW = new C7pW();
                c7pW.A01 = strA19;
                c7pW.A00 = strA192;
                c7pW.A02 = strA0c;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7pW;
            }
        };
        InterfaceC163187k2 interfaceC163187k24 = new InterfaceC163187k2(fbUserSession) { // from class: X.6AR
            public final FbUserSession A00;

            {
                this.A00 = fbUserSession;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p000X.InterfaceC163187k2
            public /* bridge */ /* synthetic */ InterfaceC21909AcT A4m(InterfaceC165277nf interfaceC165277nf) {
                boolean z;
                String strOptString;
                JSONObject jSONObject = null;
                C24750yX.A0G(interfaceC165277nf, 0);
                AbstractC187648sH abstractC187648sH = (AbstractC187648sH) interfaceC165277nf;
                if (AbstractC93754aD.A01(abstractC187648sH) != -527783536) {
                    z = false;
                } else {
                    jSONObject = abstractC187648sH.A00;
                    z = true;
                }
                if (!z || jSONObject.isNull("story_id") || jSONObject.optString("story_id") == null || !((jSONObject.isNull("story_id") || (strOptString = jSONObject.optString("story_id")) == null || AbstractC18180ln.A0g(strOptString) == null) && C18N.A1X(C1CO.A03(), 72342771276784749L))) {
                    return null;
                }
                String strValueOf = String.valueOf(AbstractC93764aE.A0c("story_id", jSONObject));
                boolean zOptBoolean = jSONObject.optBoolean("reshare_enabled", AbstractC93754aD.A1R(jSONObject.optInt("reshare_enabled")));
                C186418px c186418px = new C186418px(new C130906Du(null, null, EnumC125845w6.A0P, null, null, "xma_mention_reshare_cta"), "Add to your story");
                C24750yX.A0G(strValueOf, 1);
                C7pU c7pU = new C7pU();
                c7pU.A01 = strValueOf;
                c7pU.A02 = zOptBoolean;
                c7pU.A00 = c186418px;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c7pU;
            }
        };
        C69S c69s = new C69S(fbUserSession);
        C6AS c6as = new C6AS();
        c6as.A00 = context;
        c6as.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC061004r.A0C(new InterfaceC163187k2[]{c6ai, c6aj, c6ak, c6al, c59273TlH, interfaceC163187k2, c6an, interfaceC163187k22, interfaceC163187k23, interfaceC163187k24, c69s, c6as});
    }

    public static final InterfaceC163167k0[] A03(final FbUserSession fbUserSession, ThreadKey threadKey, C67H c67h) {
        InterfaceC163167k0[] interfaceC163167k0Arr;
        List listA0C;
        if (threadKey.A15()) {
            C1293467l c1293467l = ((MobileConfigUnsafeContext) A00(c67h)).Ac4(36320077409107962L) ? C1293467l.A00 : null;
            C1293567m c1293567m = C1293567m.A00;
            C1293667n c1293667n = C1293667n.A00;
            C1293767o c1293767o = C1293767o.A02;
            C1293867p c1293867p = C1293867p.A00;
            C1293967q c1293967q = C1293967q.A00;
            C1294067r c1294067r = C1294067r.A00;
            C1294167s c1294167s = C1294167s.A00;
            C1294267t c1294267t = C1294267t.A00;
            InterfaceC163167k0 interfaceC163167k0 = new InterfaceC163167k0(fbUserSession) { // from class: X.67u
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
                @Override // p000X.InterfaceC163167k0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
                    String string;
                    WaveformData waveformDataA00;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (string = ecs.mResultSet.getString(0, 169)) != null) {
                            Uri uriA01 = ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
                            C130836Dn c130836Dn = new C130836Dn();
                            c130836Dn.A01 = uriA01;
                            Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                            c130836Dn.A00 = nullableLong != null ? nullableLong.longValue() : -1L;
                            String string2 = ecs.mResultSet.getString(0, 188);
                            if (string2 != null) {
                                C272118f.A01(68502);
                                waveformDataA00 = C18N.A1X(C1CO.A03(), 72343488536061927L) ? AbstractC156417Vb.A00(string2) : null;
                            }
                            c130836Dn.A02 = waveformDataA00;
                            c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                            return c130836Dn;
                        }
                    }
                    return null;
                }
            };
            C1294467v c1294467v = C1294467v.A00;
            C1294567w c1294567w = C1294567w.A00;
            C1294667x c1294667x = C1294667x.A00;
            C1294767y c1294767y = C1294767y.A00;
            C273318u.A06(c67h.A01.A00.A00, 68743);
            final C1292667d c1292667d = new C1292667d(fbUserSession);
            interfaceC163167k0Arr = new InterfaceC163167k0[]{c1293467l, c1293567m, c1293667n, c1293767o, c1293867p, c1293967q, c1294067r, c1294167s, c1294267t, interfaceC163167k0, c1294467v, c1294567w, c1294667x, c1294767y, new InterfaceC163167k0(fbUserSession, c1292667d) { // from class: X.67z
                public final FbUserSession A00;
                public final C1292667d A01;

                {
                    this.A00 = fbUserSession;
                    this.A01 = c1292667d;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // p000X.InterfaceC163167k0
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
                    C24750yX.A0G(c6d4, 4);
                    if (c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() > 0 && c6dj.AZp(0) == 7 && C24750yX.areEqual(ecs.mResultSet.getString(0, 42), "xma_static_location_sharing_v2") && c6dj.BPU() != null) {
                            return null;
                        }
                    }
                    FbUserSession fbUserSession2 = this.A00;
                    if (!((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72342578002928529L)) {
                        return C6DR.A00.A00(fbUserSession2, this.A01, c6dj);
                    }
                    if (c6dj == 0) {
                        return null;
                    }
                    ECS ecs2 = (ECS) c6dj;
                    if (C18N.A04(ecs2) == 0 || c6dj.AZp(0) != 7) {
                        return null;
                    }
                    C138866et c138866et = C138866et.A01;
                    C24750yX.A0G(c138866et, 1);
                    List listA1H = AbstractC16250gj.A1H(C159567dy.A00, C159557dx.A00);
                    if (C18N.A04(ecs2) == 0 || c6dj.AZp(0) != 7) {
                        return null;
                    }
                    C6FQ c6fq = new C6FQ();
                    String strBK8 = c138866et.BK8(c6dj);
                    if ((strBK8 == null || strBK8.length() == 0) && (strBK8 = ecs2.mResultSet.getString(0, 190)) == null) {
                        strBK8 = "";
                    }
                    Iterator it = listA1H.iterator();
                    while (it.hasNext()) {
                        String strCgZ = ((InterfaceC163197k3) it.next()).CgZ(c6dj, strBK8);
                        if (strCgZ != null) {
                            c6fq.A0E = strCgZ;
                            c6fq.A08 = 1;
                            c6fq.A06 = C6SC.A00.A00(c6dj, c138866et);
                            c6fq.A02 = c138866et.CwL(c6dj);
                            c6fq.A09 = c138866et.BPV(c6dj);
                            return c6fq;
                        }
                    }
                    throw new NoSuchElementException("No element of the collection was transformed to a non-null value.");
                }
            }, AnonymousClass680.A00, AnonymousClass681.A00};
        } else if (threadKey.A1S() || threadKey.A16()) {
            interfaceC163167k0Arr = new InterfaceC163167k0[]{threadKey.A18() ? new C21410ALq(fbUserSession, c67h.A0F) : null, ((MobileConfigUnsafeContext) A00(c67h)).Ac4(36320077409107962L) ? C1293467l.A00 : null, C1293567m.A00, C1293667n.A00, C1293767o.A02, C6RW.A01, C6RX.A00, C1293967q.A00, C6RY.A00, C6RZ.A00, C134016Ra.A00, C134026Rb.A00, C134036Rc.A00, AnonymousClass681.A00};
        } else {
            if (!threadKey.A1D()) {
                listA0C = C17700kr.A00;
                return (InterfaceC163167k0[]) listA0C.toArray(new InterfaceC163167k0[0]);
            }
            interfaceC163167k0Arr = new InterfaceC163167k0[]{C1293767o.A02, C1293967q.A00, C1294167s.A00, C1294267t.A00, C1294467v.A00, new InterfaceC163167k0(fbUserSession) { // from class: X.67u
                public final FbUserSession A00;

                {
                    this.A00 = fbUserSession;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:21:0x0071  */
                @Override // p000X.InterfaceC163167k0
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public /* bridge */ /* synthetic */ AbstractC187598s8 A4n(C186328po c186328po, C6DJ c6dj, InterfaceC165077nI interfaceC165077nI, C6D4 c6d4, int i) {
                    String string;
                    WaveformData waveformDataA00;
                    C24750yX.A0G(interfaceC165077nI, 1);
                    if (C6DK.A02(interfaceC165077nI, i) && c6dj != 0) {
                        ECS ecs = (ECS) c6dj;
                        if (ecs.mResultSet.getCount() != 0 && c6dj.AZp(0) == 5 && (string = ecs.mResultSet.getString(0, 169)) != null) {
                            Uri uriA01 = ((C123075qq) C272118f.A01(68528)).A01(C0RG.A0C, string, null, ecs.mResultSet.getLong(0, 168));
                            C130836Dn c130836Dn = new C130836Dn();
                            c130836Dn.A01 = uriA01;
                            Long nullableLong = ecs.mResultSet.getNullableLong(0, 22);
                            c130836Dn.A00 = nullableLong != null ? nullableLong.longValue() : -1L;
                            String string2 = ecs.mResultSet.getString(0, 188);
                            if (string2 != null) {
                                C272118f.A01(68502);
                                waveformDataA00 = C18N.A1X(C1CO.A03(), 72343488536061927L) ? AbstractC156417Vb.A00(string2) : null;
                            }
                            c130836Dn.A02 = waveformDataA00;
                            c130836Dn.A03 = ecs.mResultSet.getBoolean(0, 223);
                            return c130836Dn;
                        }
                    }
                    return null;
                }
            }};
        }
        listA0C = AbstractC061004r.A0C(interfaceC163167k0Arr);
        return (InterfaceC163167k0[]) listA0C.toArray(new InterfaceC163167k0[0]);
    }
}
