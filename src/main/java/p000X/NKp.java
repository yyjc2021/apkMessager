package p000X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.facebook.auth.viewercontext.ViewerContext;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import com.facebookpay.offsite.models.message.OffsiteInitAvailabilityRequestKt;
import com.google.common.base.Functions$IdentityFunction;
import com.google.common.collect.ImmutableList;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class NKp {
    public C0TY A00;
    public boolean A01;
    public final NCU A02;
    public final C45036LLe A03 = new C45036LLe(this);

    public NKp(NCU ncu) {
        this.A02 = ncu;
    }

    public static void A02(LiveData liveData, NKp nKp) {
        String str;
        OXD oxdA00;
        NPO npoA01;
        boolean z;
        if (nKp.A01) {
            C45036LLe c45036LLe = nKp.A03;
            OXD oxd = c45036LLe.A01;
            if (oxd != null) {
                oxd.ANd(c45036LLe);
            }
            C0TY c0ty = nKp.A00;
            if (c0ty != null) {
                synchronized (c0ty) {
                    z = c0ty.A02;
                }
                if (!z) {
                    nKp.A00.A00();
                }
            }
            if (liveData == null && c45036LLe.getValue() != (npoA01 = NPO.A01(null))) {
                c45036LLe.setValue(npoA01);
            }
            nKp.A00 = new C0TY();
            Integer num = C0RG.A0C;
            NPO npo = new NPO();
            npo.A00 = num;
            npo.A01 = null;
            npo.A02 = null;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            LiveData liveData2 = c45036LLe.A00;
            if (liveData2 != null) {
                c45036LLe.removeSource(liveData2);
            }
            c45036LLe.A00 = liveData;
            if (liveData != null) {
                c45036LLe.addSource(liveData, new C48897Nct(npo, c45036LLe, 14));
            }
            C0TY c0ty2 = nKp.A00;
            if (nKp instanceof M7E) {
                M7E m7e = (M7E) nKp;
                C24750yX.A0G(c0ty2, 0);
                NCU ncu = m7e.A03;
                C0L8 c0l8 = m7e.A00;
                C46905MVr c46905MVr = m7e.A04;
                N0O n0o = m7e.A02;
                NOo nOo = m7e.A01;
                C24750yX.A0G(ncu, 0);
                C18Q.A0W(c0l8, c46905MVr, n0o);
                C24750yX.A0G(nOo, 5);
                NLX nlxA01 = n0o.A01(new C49863O1p(c0l8, c0ty2), new NGW(c46905MVr.A03, c46905MVr.A04, c46905MVr.A05, c46905MVr.A06, null, c46905MVr.A07, false), c46905MVr.A00);
                M7Q m7q = new M7Q();
                m7q.A02 = ncu;
                m7q.A03 = c46905MVr;
                m7q.A01 = nlxA01;
                m7q.A00 = nOo;
                m7q.A04 = new AtomicReference();
                NLX nlx = m7q.A01;
                C46905MVr c46905MVr2 = m7q.A03;
                nlx.A03(new C49861O1n(m7q), c46905MVr2.A01, c46905MVr2.A02, NHT.A01(c46905MVr2.A08), m7q.A02.A00.A02);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                oxdA00 = m7q;
            } else if (nKp instanceof M7H) {
                oxdA00 = (OXD) ((M7H) nKp).A00.apply(c0ty2);
            } else if (nKp instanceof M7J) {
                M7J m7j = (M7J) nKp;
                C158677cM c158677cM = m7j.A00;
                N3G n3g = m7j.A02;
                C0M4 c0m4 = c158677cM.A01;
                String str2 = (c0m4 == null || c0m4.get() == null) ? ConstantsKt.CAMERA_ID_FRONT : ((ViewerContext) c0m4.get()).mUserId;
                String strA00 = C95914eP.A02().A00();
                C95224d5 c95224d5 = ((NCU) c158677cM.A02.get()).A00.A00;
                Context context = AbstractC47524Mjm.A00;
                C18O.A1M(n3g, 0, c95224d5);
                if (C24750yX.areEqual(str2, ConstantsKt.CAMERA_ID_FRONT)) {
                    C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, strA00, "device_id");
                    String str3 = n3g.A04;
                    if (str3 != null && str3.length() != 0) {
                        C06T.A00(c06tA0Q, str3, "payment_account_id");
                        String str4 = n3g.A03;
                        if (str4 == null) {
                            str4 = OffsiteInitAvailabilityRequestKt.DEFAULT_PARTNER_ID;
                        }
                        C06T.A00(c06tA0Q, str4, "payment_type");
                    }
                    try {
                        Object objA0s = AbstractC36438HSt.A0s(N5P.class);
                        C24750yX.A0K(objA0s, "null cannot be cast to non-null type com.facebookpay.ptt.graphql.FBPayGetLoggedOutServerEncryptionKeyMutation.BuilderForData");
                        C49417Nnk c49417Nnk = (C49417Nnk) objA0s;
                        GraphQlQueryParamSet.A00(c06tA0Q, c49417Nnk.A01, "data");
                        oxdA00 = M7R.A00(null, c95224d5, C49417Nnk.A00(c49417Nnk), O4H.A00, Functions$IdentityFunction.INSTANCE);
                    } catch (Exception e) {
                        if (!(e instanceof ClassNotFoundException) && !(e instanceof IllegalAccessException) && !(e instanceof InstantiationException) && !(e instanceof InvocationTargetException) && !(e instanceof NoSuchMethodException)) {
                            throw e;
                        }
                        throw AnonymousClass001.A0U(e);
                    }
                } else {
                    EZI ezi = new EZI(100);
                    ezi.A0A("device_id", strA00);
                    String str5 = n3g.A03;
                    if (str5 == null) {
                        str5 = "FBPAY_HUB";
                    }
                    AbstractC44813L6s.A11(ezi, str5);
                    ezi.A0A("actor_id", str2);
                    String str6 = n3g.A01;
                    if (str6 != null && (str = n3g.A02) != null) {
                        C06T c06tA0Q2 = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str6, "otc_session_id");
                        C06T.A00(c06tA0Q2, str, "otc_type");
                        AbstractC22354AkF.A1B(c06tA0Q2, ezi, "one_time_checkout_input");
                    }
                    String str7 = n3g.A04;
                    if (str7 != null && str7.length() != 0) {
                        ezi.A0A("target_account_id", str7);
                    }
                    try {
                        Object objA0s2 = AbstractC36438HSt.A0s(N5Q.class);
                        C24750yX.A0K(objA0s2, "null cannot be cast to non-null type com.facebookpay.ptt.graphql.FBPayGetServerEncryptionKeyMutation.BuilderForInput");
                        C49418Nnl c49418Nnl = (C49418Nnl) objA0s2;
                        InterfaceC76663fk interfaceC76663fkA00 = InterfaceC50832Of0.A00(ezi, c49418Nnl.A01, c49418Nnl);
                        C24750yX.A0C(interfaceC76663fkA00);
                        if (NOo.A03(AbstractC47524Mjm.A00)) {
                            BlueFBPayGatingProvider.A00(FbInjector.A00());
                            C24750yX.A0G(C0RG.A00, 1);
                            interfaceC76663fkA00.setOverrideRequestURL(EnumC84823wx.A08);
                        }
                        oxdA00 = M7R.A00(null, c95224d5, interfaceC76663fkA00, O4I.A00, Functions$IdentityFunction.INSTANCE);
                    } catch (Exception e2) {
                        if (!(e2 instanceof ClassNotFoundException) && !(e2 instanceof IllegalAccessException) && !(e2 instanceof InstantiationException) && !(e2 instanceof InvocationTargetException) && !(e2 instanceof NoSuchMethodException)) {
                            throw e2;
                        }
                        throw AnonymousClass001.A0U(e2);
                    }
                }
            } else if (nKp instanceof M7G) {
                M7G m7g = (M7G) nKp;
                C46757MOl c46757MOl = m7g.A00;
                ArrayList arrayListA0v = AnonymousClass001.A0v(NM4.A02(m7g.A01).values());
                C4JT c4jt = ((NCU) c46757MOl.A00.get()).A00.A01;
                Context context2 = AbstractC47524Mjm.A00;
                boolean zA1Y = AbstractC22357AkI.A1Y(c4jt);
                try {
                    Object objA0n = AbstractC93754aD.A0n(N5J.class);
                    C24750yX.A0K(objA0n, "null cannot be cast to non-null type com.facebookpay.ptt.graphql.FBPayAuthTicketQuery.BuilderForFbids");
                    C49392NnJ c49392NnJ = (C49392NnJ) objA0n;
                    ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                    Iterator it = arrayListA0v.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next != null) {
                            builderA0x.add(next);
                        }
                    }
                    c49392NnJ.A01.A07("fbids", C1C4.A01(builderA0x));
                    InterfaceC89604Fx interfaceC89604FxACR = c49392NnJ.ACR();
                    C24750yX.A0C(interfaceC89604FxACR);
                    if (NOo.A03(AbstractC47524Mjm.A00)) {
                        BlueFBPayGatingProvider.A00(FbInjector.A00());
                        C24750yX.A0G(C0RG.A00, 1);
                        interfaceC89604FxACR.setOverrideRequestURL(EnumC84823wx.A08);
                    }
                    interfaceC89604FxACR.setMaxToleratedCacheAgeMs(0L);
                    interfaceC89604FxACR.setEnsureCacheWrite(zA1Y);
                    OXD oxdA002 = M7R.A00(c0ty2, c4jt, interfaceC89604FxACR, O4G.A00, Functions$IdentityFunction.INSTANCE);
                    oxdA002.A6q(new C49873O1z());
                    oxdA00 = oxdA002;
                } catch (Exception e3) {
                    if (!(e3 instanceof ClassNotFoundException) && !(e3 instanceof IllegalAccessException) && !(e3 instanceof InstantiationException) && !(e3 instanceof InvocationTargetException) && !(e3 instanceof NoSuchMethodException)) {
                        throw e3;
                    }
                    throw AnonymousClass001.A0U(e3);
                }
            } else if (nKp instanceof M7I) {
                M7I m7i = (M7I) nKp;
                C7S5 c7s5 = m7i.A00.A00;
                oxdA00 = C49872O1y.A00(c0ty2, L7T.A00(((NM9) c7s5.A04.get()).A06(m7i.A01, m7i.A02, AbstractC104534v3.A03(m7i.A03)), c7s5, 12));
            } else {
                M7F m7f = (M7F) nKp;
                C45043LLl c45043LLl = m7f.A00;
                oxdA00 = c45043LLl.A01.A00(c0ty2, c45043LLl.A02, m7f.A01);
            }
            OXD oxd2 = c45036LLe.A01;
            if (oxd2 != null) {
                oxd2.ANd(c45036LLe);
            }
            c45036LLe.A01 = oxdA00;
            if (!c45036LLe.hasActiveObservers() || oxdA00 == null) {
                return;
            }
            oxdA00.A6q(c45036LLe);
        }
    }

    public static void A03(NKp nKp) {
        if (nKp.A01) {
            return;
        }
        nKp.A01 = true;
        NPO npo = (NPO) nKp.A03.getValue();
        if (npo == null || npo.A01 == null) {
            A02(null, nKp);
        }
    }
}
