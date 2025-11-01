package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.util.AttributeSet;
import android.widget.PopupWindow;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.fblibraries.fblogin.FirstPartySsoSessionInfo;
import com.facebook.litho.LithoView;
import com.facebook.messaging.accountlogin.fragment.segue.AccountLoginSegueCredentials;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.payments.p2m.logging.McomThreadIds;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.H8k */
/* loaded from: classes7.dex */
public final class C35946H8k implements C4LW {

    /* renamed from: $t */
    public final int f2046$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final Object A05;
    public final Object A06;

    public C35946H8k(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        this.f2046$t = i;
        this.A00 = obj4;
        this.A05 = obj7;
        this.A06 = obj6;
        this.A02 = obj3;
        this.A01 = obj;
        this.A04 = obj2;
        this.A03 = obj5;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f2046$t) {
            case 0:
                break;
            case 1:
                C24750yX.A0G(th, 0);
                break;
            default:
                ((NLB) this.A02).A02((FbUserSession) this.A04, ML0.FAIL, ML2.MARK_AS_SHIPPED, (McomThreadIds) this.A06, ((ImmutableMap.Builder) this.A03).build(), "mas_update_invoice_with_shipment_details");
                C23061AwO c23061AwOA04 = ((C93784aG) this.A01).A04(((C41681s6) this.A00).A0C);
                c23061AwOA04.A0M(2132025206);
                c23061AwOA04.A05(2132025205);
                c23061AwOA04.A0A(GUS.A00(this, 50));
                c23061AwOA04.A06(new GTI(this, 4));
                AbstractC22355AkG.A17(c23061AwOA04);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x00b6 A[SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws Resources.NotFoundException {
        HT4 ht4A0J;
        int i;
        C0M4 c0m4;
        switch (this.f2046$t) {
            case 0:
                List<FirstPartySsoSessionInfo> list = (List) obj;
                if (AnonymousClass001.A1U(this.A05) && list != null && !list.isEmpty()) {
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    for (FirstPartySsoSessionInfo firstPartySsoSessionInfo : list) {
                        String str = firstPartySsoSessionInfo.A08;
                        if (!AbstractC29281Ij.A0D(str, firstPartySsoSessionInfo.A06) && AbstractC29281Ij.A0A(firstPartySsoSessionInfo.A05)) {
                            linkedHashMapA10.put(str, firstPartySsoSessionInfo);
                        }
                    }
                    if (!linkedHashMapA10.isEmpty()) {
                        ArrayList arrayListA0v = AnonymousClass001.A0v(linkedHashMapA10.values());
                        JLM jlm = (JLM) this.A06;
                        FbUserSession fbUserSession = (FbUserSession) this.A02;
                        Context context = (Context) this.A01;
                        PopupWindow popupWindow = (PopupWindow) this.A04;
                        C47737MnM c47737MnM = (C47737MnM) this.A03;
                        HashSet hashSetA0x = AnonymousClass001.A0x();
                        Iterator it = arrayListA0v.iterator();
                        while (it.hasNext()) {
                            hashSetA0x.add(((FirstPartySsoSessionInfo) it.next()).A08);
                        }
                        ((AccountLoginSegueCredentials) ((AbstractC44967LEr) c47737MnM.A00.A00).A02).A0I = hashSetA0x;
                        C40879JWh c40879JWh = jlm.A00;
                        popupWindow.setWidth(-2);
                        popupWindow.setHeight(arrayListA0v.size() >= 3 ? 600 : -2);
                        popupWindow.setBackgroundDrawable(new ColorDrawable(C41601rw.A02.A03(context, EnumC41571rt.A1F)));
                        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                        LithoView lithoView = new LithoView(context, (AttributeSet) null);
                        popupWindow.setElevation(10.0f);
                        C2Sd c2SdA05 = C2SV.A05(c41681s6A0L);
                        C2SW c2sw = new C2SW();
                        C2SX c2sx = new C2SX();
                        C44261x0 c44261x0A00 = AbstractC1287864x.A00();
                        c44261x0A00.A08 = true;
                        c2sx.A00 = c44261x0A00.A00();
                        AbstractC22358AkJ.A1L(c2sw, c2sx.A00(), c2SdA05);
                        c2SdA05.A2X(c40879JWh.A02);
                        c2SdA05.A0K();
                        c2SdA05.A0L();
                        AbstractC22352AkD.A1I(c41681s6A0L);
                        C25590Bz4 c25590Bz4 = new C25590Bz4();
                        c25590Bz4.A00 = fbUserSession;
                        ArrayList arrayListA0t = AnonymousClass001.A0t();
                        int i2 = D9Y.A00;
                        LightColorScheme lightColorSchemeA00 = LightColorScheme.A00();
                        String string = ((Resources) c40879JWh.A00.get()).getString(2132031238);
                        C24750yX.A0G(string, 0);
                        C29V c29v = C29V.A0B;
                        C29T c29t = C29T.A03;
                        EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                        int iA00 = enumC45451zD.A00();
                        int iA002 = enumC45451zD.A00();
                        AnonymousClass578 anonymousClass578 = new AnonymousClass578();
                        anonymousClass578.A03 = -1L;
                        anonymousClass578.A07 = string;
                        anonymousClass578.A05 = c29t;
                        anonymousClass578.A04 = c29v;
                        anonymousClass578.A01 = i2;
                        anonymousClass578.A02 = iA00;
                        anonymousClass578.A00 = iA002;
                        anonymousClass578.A06 = lightColorSchemeA00;
                        anonymousClass578.A08 = false;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        arrayListA0t.add(anonymousClass578);
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) arrayListA0t);
                        if (immutableListCopyOf != null) {
                            List listA0t = c25590Bz4.A01;
                            if (listA0t == Collections.EMPTY_LIST) {
                                listA0t = AnonymousClass001.A0t();
                                c25590Bz4.A01 = listA0t;
                            }
                            listA0t.add(immutableListCopyOf);
                        }
                        c2SdA05.A2W(c25590Bz4);
                        lithoView.A10(c2SdA05.A2N());
                        popupWindow.setContentView(lithoView);
                        break;
                    }
                }
                break;
            case 1:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C24750yX.A0G(abstractC1519679d, 0);
                HT4 ht4 = (HT4) abstractC1519679d.A03;
                if (ht4 != null && (ht4A0J = C18N.A0J(ht4, C30888Edd.class, -1830091138, 929527161)) != null) {
                    C4GG c4ggA0h = AbstractC93754aD.A0h(ht4A0J, C30887Edc.class, -1411310768, 1586686061);
                    C24750yX.A0C(c4ggA0h);
                    while (c4ggA0h.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(c4ggA0h);
                        C34177GAy c34177GAy = (C34177GAy) this.A06;
                        FM7 fm7 = (FM7) ht4A0V.A0g(FM7.UNSET_OR_UNRECOGNIZED_ENUM_VALUE);
                        if (fm7 != null) {
                            int iOrdinal = fm7.ordinal();
                            if (iOrdinal != 4) {
                                if (iOrdinal == 3) {
                                    i = 1;
                                } else if (iOrdinal == 1) {
                                    i = 2;
                                } else if (iOrdinal == 2) {
                                    i = 3;
                                }
                                c34177GAy.A01++;
                                String strA0m = ht4A0V.A0m();
                                long j = strA0m == null ? Long.parseLong(strA0m) : 0L;
                                List list2 = (List) this.A02;
                                String strValueOf = String.valueOf(j);
                                list2.add(strValueOf);
                                c0m4 = c34177GAy.A04.A00;
                                if (ECG.A0Q(c0m4).A0M) {
                                    F7l f7l = (F7l) this.A04;
                                    String strA0m2 = ht4A0V.A0m();
                                    long j2 = strA0m2 != null ? Long.parseLong(strA0m2) : 0L;
                                    double doubleValue = ht4A0V.getDoubleValue(109264530);
                                    int i3 = ECG.A0Q(c0m4).A0I ? -1000 : 0;
                                    InterfaceExecutorC879147r interfaceExecutorC879147rA0P = C18N.A0P(f7l, 0);
                                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rA0P);
                                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rA0P, new Gx7(mailboxFutureImplA04, f7l, doubleValue, i3, i, j2), false);
                                } else {
                                    ((List) this.A00).add(strValueOf);
                                    ((List) this.A01).add(Integer.valueOf(i));
                                }
                            } else {
                                i = 0;
                            }
                            c34177GAy.A00++;
                            String strA0m3 = ht4A0V.A0m();
                            if (strA0m3 == null) {
                            }
                            List list22 = (List) this.A02;
                            String strValueOf2 = String.valueOf(j);
                            list22.add(strValueOf2);
                            c0m4 = c34177GAy.A04.A00;
                            if (ECG.A0Q(c0m4).A0M) {
                            }
                        }
                        C18960nH.A0E("OdmlTaskFeatureFetchTask", AbstractC10760Rg.A0V("Unknown candidate type: ", -1));
                    }
                    C34177GAy c34177GAy2 = (C34177GAy) this.A06;
                    if (((C104234uA) C273418w.A0D(c34177GAy2.A04)).A0M) {
                        String str2 = ((FbUserSessionImpl) c34177GAy2.A02).A00;
                        C28061Ce c28061CeA01 = AbstractC122935qb.A01(str2);
                        Iterable iterable = (Iterable) this.A00;
                        C0M4 c0m42 = ((C273418w) this.A05).A00;
                        C48c c48cA0U = C18P.A0U(c0m42);
                        c48cA0U.CkF(c28061CeA01, AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", iterable, null, -1));
                        c48cA0U.commit();
                        AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", iterable, null, -1);
                        C28061Ce c28061CeA02 = AbstractC122935qb.A02(str2);
                        Iterable iterable2 = (Iterable) this.A01;
                        C48c c48cA0U2 = C18P.A0U(c0m42);
                        c48cA0U2.CkF(c28061CeA02, AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", iterable2, null, -1));
                        c48cA0U2.commit();
                        AbstractC12100Xa.A0b(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, "", "", iterable2, null, -1);
                    }
                    ((Function1) this.A03).invoke(this.A02);
                    break;
                }
                break;
            default:
                C32051EyB.A05((C41681s6) this.A00, C18N.A0g());
                ((NLB) this.A02).A02((FbUserSession) this.A04, ML0.SUCCESS, ML2.MARK_AS_SHIPPED, (McomThreadIds) this.A06, ((ImmutableMap.Builder) this.A03).build(), "mas_update_invoice_with_shipment_details");
                ((C33801Fvw) this.A05).A00.A0z();
                break;
        }
    }
}
