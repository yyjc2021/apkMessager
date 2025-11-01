package p000X;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.litho.LithoView;
import com.facebook.messaging.professionalservices.booking.activities.AppointmentActivity;
import com.facebook.messaging.professionalservices.booking.calendar.CalendarExportUpsellActivity;
import com.facebook.p116ui.emoji.model.Emoji;
import com.facebook.pages.common.requesttime.shared.cancelappointment.RejectAppointmentActivity;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.xapp.messaging.emoji.service.FetchRecentEmojiResult;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hy1 */
/* loaded from: classes8.dex */
public final class C37819Hy1 extends C45I {

    /* renamed from: $t */
    public final int f2226$t;
    public final Object A00;

    public C37819Hy1(Object obj, int i) {
        this.f2226$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:247:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x015d A[PHI: r4
      0x015d: PHI (r4v11 java.lang.String) = (r4v10 java.lang.String), (r4v13 java.lang.String) binds: [B:274:0x0159, B:242:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:395:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C45I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void A02(Object obj) {
        CalendarExportUpsellActivity calendarExportUpsellActivity;
        int i;
        HT4 ht4;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        I6M i6m;
        HT4 ht42;
        HT4 ht43;
        HT4 ht4A0J3;
        I7B i7b;
        Object obj2;
        Object obj3;
        Object obj4;
        String str;
        C40670JNm c40670JNm;
        C58462jc c58462jc;
        C58462jc c58462jcA11;
        C58462jc c58462jcA112;
        String strA0m;
        String strA0m2;
        C58462jc c58462jcA113;
        C58462jc c58462jcA12;
        C58462jc c58462jcA114;
        RejectAppointmentActivity rejectAppointmentActivity;
        switch (this.f2226$t) {
            case 0:
                JSW jsw = (JSW) obj;
                if (jsw == null) {
                    onFailure(AnonymousClass001.A0T("Received null background color."));
                    return;
                } else {
                    ((InterfaceC44430KwY) this.A00).CXc(jsw.A03, jsw.A00);
                    return;
                }
            case 1:
                FetchRecentEmojiResult fetchRecentEmojiResult = (FetchRecentEmojiResult) ((OperationResult) obj).A09();
                C39198Iiw c39198Iiw = (C39198Iiw) this.A00;
                C39198Iiw.A00(c39198Iiw, fetchRecentEmojiResult.A00);
                c39198Iiw.A0B = true;
                c39198Iiw.A02 = null;
                return;
            case 2:
                OperationResult operationResult = (OperationResult) obj;
                C24750yX.A0G(operationResult, 0);
                C56456S8h c56456S8h = (C56456S8h) this.A00;
                if (c56456S8h.isShown()) {
                    ImmutableList immutableList = ((FetchRecentEmojiResult) operationResult.A09()).A00;
                    float f = RecyclerView.A1F;
                    ArrayList arrayListA0e = AbstractC12100Xa.A0e(C3FA.A00, immutableList);
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    Iterator it = arrayListA0e.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (hashSetA0x.add(((Emoji) next).A00())) {
                            arrayListA0t.add(next);
                        }
                    }
                    List listA0p = AbstractC12100Xa.A0p(arrayListA0t, 20);
                    C37501Hrw c37501Hrw = c56456S8h.A02;
                    C24750yX.A0G(listA0p, 0);
                    c37501Hrw.A03 = listA0p;
                    c37501Hrw.A07();
                    c56456S8h.A0w(0);
                    return;
                }
                return;
            case 3:
                return;
            case 4:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                Object obj5 = ((AbstractC1519679d) obj).A03;
                if (obj5 != null) {
                    HT4 ht44 = (HT4) obj5;
                    if (ht44.A0L(-99188420, I5X.class, -2027982636) != null && C18N.A0J(ht44, I5X.class, -99188420, -2027982636).A0L(-723915041, I5W.class, 955744130) != null && C18N.A0J(ht44, I5X.class, -99188420, -2027982636).A0L(-723915041, I5W.class, 955744130).getBooleanValue(-109284052)) {
                        i = 6;
                        CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i);
                        return;
                    }
                }
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                return;
            case 5:
                calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                Object obj6 = ((AbstractC1519679d) obj).A03;
                if (obj6 != null) {
                    HT4 ht45 = (HT4) obj6;
                    if (ht45.A0L(-693230499, I5U.class, 277851791) != null && C18N.A0J(ht45, I5U.class, -693230499, 277851791).A0L(1095692943, I5T.class, -1439637037) != null && C18N.A0J(ht45, I5U.class, -693230499, 277851791).A0L(1095692943, I5T.class, -1439637037).getBooleanValue(-659407771)) {
                        i = 7;
                        CalendarExportUpsellActivity.A1D(calendarExportUpsellActivity, i);
                        return;
                    }
                }
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                return;
            case 6:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                C37770HxA c37770HxA = (C37770HxA) this.A00;
                Context context = c37770HxA.getContext();
                K07 k07 = null;
                if (abstractC1519679d == null || (obj4 = abstractC1519679d.A03) == null || context == null) {
                    ECH.A1T(ECH.A0e(c37770HxA.A08), 2132023212);
                    return;
                }
                DialogC37024HhJ dialogC37024HhJ = c37770HxA.A01;
                if (dialogC37024HhJ != null) {
                    dialogC37024HhJ.dismiss();
                }
                C58462jc c58462jc2 = (C58462jc) obj4;
                c37770HxA.A02 = c58462jc2;
                str = "fbUserSession";
                if (((c58462jc2 == null || (c58462jcA114 = c58462jc2.A11()) == null) ? null : c58462jcA114.A12()) != null) {
                    C178148Ze c178148Ze = c37770HxA.A09;
                    if (c37770HxA.A00 != null) {
                        if (c58462jc2 == null || (c58462jcA113 = c58462jc2.A11()) == null || (c58462jcA12 = c58462jcA113.A12()) == null) {
                            strA0m = null;
                            if (c58462jc2 == null) {
                                strA0m2 = null;
                                C178148Ze.A00(c178148Ze, "booking_consumer_enter_view_detail", strA0m, c37770HxA.A06, strA0m2);
                                c40670JNm = c37770HxA.A04;
                                if (c40670JNm != null) {
                                    AppointmentActivity appointmentActivity = c40670JNm.A00;
                                    String string = appointmentActivity.getString(2132027591);
                                    C42691KHj c42691KHj = appointmentActivity.A04;
                                    Preconditions.checkNotNull(string);
                                    c42691KHj.D5Z(string);
                                }
                                C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
                                c58462jc = c37770HxA.A02;
                                if (c58462jc == null) {
                                    return;
                                }
                                IS4 is4 = new IS4();
                                IIC iic = new IIC(is4, c41681s6A0L, 0, 0);
                                iic.A03 = new String[]{"appointmentDetail", "fbUserSession", "onCancelButtonClickListener", "onRecurringCancelEntireSeriesButtonClickListener"};
                                BitSet bitSetA1D = AbstractC93734aB.A1D(4);
                                iic.A02 = bitSetA1D;
                                iic.A01 = is4;
                                iic.A00 = c41681s6A0L;
                                bitSetA1D.clear();
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                FbUserSession fbUserSession = c37770HxA.A00;
                                if (fbUserSession != null) {
                                    is4.A02 = fbUserSession;
                                    bitSetA1D.set(1);
                                    is4.A03 = c58462jc;
                                    bitSetA1D.set(0);
                                    C58462jc c58462jc3 = c37770HxA.A02;
                                    Enum enumA0h = (c58462jc3 == null || (c58462jcA112 = c58462jc3.A11()) == null) ? null : c58462jcA112.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136);
                                    EnumC40011Iya enumC40011Iya = EnumC40011Iya.CONFIRMED;
                                    iic.A01.A00 = enumA0h == enumC40011Iya ? new K07(c37770HxA, 11) : null;
                                    iic.A02.set(2);
                                    C58462jc c58462jc4 = c37770HxA.A02;
                                    if (c58462jc4 != null && (c58462jcA11 = c58462jc4.A11()) != null && c58462jcA11.A0h(EnumC40011Iya.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, -1833804136) == enumC40011Iya) {
                                        k07 = new K07(c37770HxA, 10);
                                    }
                                    iic.A01.A01 = k07;
                                    BitSet bitSet = iic.A02;
                                    bitSet.set(3);
                                    AbstractC88894Cm.A02(bitSet, iic.A03);
                                    iic.A0D();
                                    IS4 is42 = iic.A01;
                                    C24750yX.A0C(is42);
                                    LithoView lithoView = c37770HxA.A03;
                                    if (lithoView != null) {
                                        lithoView.A10(is42);
                                        return;
                                    }
                                    str = "lithoView";
                                }
                            }
                        } else {
                            strA0m = c58462jcA12.A0m();
                        }
                        C58462jc c58462jcA115 = c58462jc2.A11();
                        if (c58462jcA115 != null) {
                            strA0m2 = c58462jcA115.A0m();
                        }
                        C178148Ze.A00(c178148Ze, "booking_consumer_enter_view_detail", strA0m, c37770HxA.A06, strA0m2);
                        c40670JNm = c37770HxA.A04;
                        if (c40670JNm != null) {
                        }
                        C41681s6 c41681s6A0L2 = AbstractC22352AkD.A0L(context);
                        c58462jc = c37770HxA.A02;
                        if (c58462jc == null) {
                        }
                    }
                } else {
                    c40670JNm = c37770HxA.A04;
                    if (c40670JNm != null) {
                    }
                    C41681s6 c41681s6A0L22 = AbstractC22352AkD.A0L(context);
                    c58462jc = c37770HxA.A02;
                    if (c58462jc == null) {
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 7:
            case 8:
            case 9:
            case 11:
            default:
                rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                JWF jwf = (JWF) C273418w.A0D(rejectAppointmentActivity.A0A);
                if (rejectAppointmentActivity.A02 != null) {
                    jwf.A00();
                    rejectAppointmentActivity.setResult(1);
                    AbstractC1072652a.A00(rejectAppointmentActivity);
                    rejectAppointmentActivity.finish();
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 10:
                rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                JWF jwf2 = (JWF) C273418w.A0D(rejectAppointmentActivity.A0A);
                if (rejectAppointmentActivity.A02 != null) {
                    jwf2.A00();
                    AbstractC1072652a.A00(rejectAppointmentActivity);
                    rejectAppointmentActivity.setResult(1);
                    rejectAppointmentActivity.finish();
                    return;
                }
                str = "fbUserSession";
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 12:
                C45150LTe c45150LTe = (C45150LTe) this.A00;
                c45150LTe.A00.removeAllViews();
                LithoView lithoViewA0E = ECH.A0E(c45150LTe);
                C41681s6 c41681s6A0j = AbstractC36437HSs.A0j(c45150LTe);
                ISR isr = new ISR();
                IIQ iiq = new IIQ(isr, c41681s6A0j, 0, 0);
                String[] strArr = {"fbUserSession", "paymentInvoiceBannerList", "paymentInvoiceBannerListener", "withBorderSeparator", "withCloseButton"};
                iiq.A03 = strArr;
                BitSet bitSetA1D2 = AbstractC93734aB.A1D(5);
                iiq.A02 = bitSetA1D2;
                iiq.A01 = isr;
                iiq.A00 = c41681s6A0j;
                bitSetA1D2.clear();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                isr.A01 = (ImmutableList) obj;
                bitSetA1D2.set(1);
                isr.A00 = c45150LTe.A0K;
                bitSetA1D2.set(2);
                isr.A02 = true;
                bitSetA1D2.set(3);
                isr.A03 = true;
                bitSetA1D2.set(4);
                AbstractC88894Cm.A04(bitSetA1D2, strArr);
                iiq.A0D();
                lithoViewA0E.A10(iiq.A01);
                c45150LTe.A00.addView(lithoViewA0E);
                return;
            case 13:
                ImmutableList immutableList2 = (ImmutableList) obj;
                if (immutableList2 == null) {
                    C18960nH.A02(C46347Lxd.class, "Failed to fetch P2P post actions");
                    return;
                } else {
                    ((C46347Lxd) this.A00).A01 = immutableList2;
                    return;
                }
            case 14:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht4 = (HT4) abstractC1519679d2.A03) == null || (ht4A0J = C18N.A0J(ht4, I6V.class, 666631660, 61281588)) == null || (ht4A0J2 = C18N.A0J(ht4A0J, I6U.class, 94431075, 859947496)) == null || (i6m = (I6M) AbstractC165607oQ.A0H(ht4A0J2, I6M.class, 69956432, -1060643098)) == null || (ht42 = (HT4) i6m.A0S(I6L.class, 1125496911)) == null) {
                    return;
                }
                C41724JmU c41724JmU = (C41724JmU) this.A00;
                c41724JmU.A0J = ht42.A0t(-77796550);
                c41724JmU.A0K = !AbstractC22353AkE.A1Y(ht42);
                C40906JXj c40906JXj = c41724JmU.A0I;
                if (c40906JXj != null) {
                    c40906JXj.A01(i6m);
                    return;
                }
                return;
            case 15:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                if (abstractC1519679d3 == null || (ht43 = (HT4) abstractC1519679d3.A03) == null || (ht4A0J3 = C18N.A0J(ht43, I7C.class, 112202875, -1364974936)) == null || (i7b = (I7B) ht4A0J3.A0L(-1234255581, I7B.class, -326488921)) == null) {
                    return;
                }
                C42015Jtq c42015Jtq = (C42015Jtq) this.A00;
                c42015Jtq.A0D = i7b;
                if (C42015Jtq.A01(i7b, 0) != -1) {
                    C42015Jtq.A05(c42015Jtq);
                    return;
                }
                return;
            case 16:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (obj3 = abstractC1519679d4.A03) == null) {
                    obj2 = (L6X) ((KIV) this.A00).A01;
                } else {
                    KIV kiv = (KIV) this.A00;
                    String str2 = kiv.A04;
                    if (str2.equals("zero_fup_interstitial") || str2.equals("freemium_fup_interstitial") || str2.equals("freemium_non_dismissible_fup_interstitial")) {
                        C42024Ju1 c42024Ju1 = (C42024Ju1) kiv.A00;
                        if (C18N.A1X(C18N.A0N(c42024Ju1.A0F), 36310632785708032L)) {
                            C40745JQo c40745JQo = (C40745JQo) c42024Ju1.A0B.get();
                            String strA04 = C36881iW.A04(c42024Ju1.A0P);
                            if (c40745JQo.A00 != 0) {
                                AbstractC93744aC.A0O(c40745JQo.A01).flowEndCancel(c40745JQo.A00, CancelReason.SYSTEM_CANCELLED);
                            }
                            C0M4 c0m4 = c40745JQo.A01.A00;
                            c40745JQo.A00 = AbstractC22355AkG.A0b(c0m4).generateNewFlowId(238945902);
                            C18O.A1I(AbstractC22355AkG.A0b(c0m4), "fup_image_loading_flow", c40745JQo.A00, true);
                            AbstractC22355AkG.A0b(c0m4).flowAnnotate(c40745JQo.A00, "carrier_id", strA04);
                            AbstractC22355AkG.A0b(c0m4).flowAnnotate(c40745JQo.A00, "interface", "FB4A");
                        }
                    }
                    L6X l6x = (L6X) kiv.A01;
                    if (l6x != null) {
                        l6x.BiQ("dialog_nt_fetch_success");
                    }
                    C42024Ju1 c42024Ju12 = (C42024Ju1) kiv.A00;
                    I7U i7u = (I7U) obj3;
                    Context context2 = (Context) kiv.A02;
                    boolean z = kiv.A05;
                    obj2 = l6x;
                    if (i7u != null) {
                        obj2 = l6x;
                        if (i7u.A0O(I7T.class, -1812184760) != null) {
                            obj2 = l6x;
                            if (((HT4) i7u.A0O(I7T.class, -1812184760)).A0L(-422593238, I7S.class, -476973279) != null) {
                                ((Executor) c42024Ju12.A0I.get()).execute(new KZY(context2, l6x, c42024Ju12, i7u, str2, z));
                                return;
                            }
                        }
                    }
                }
                if (obj2 != null) {
                    ((KIL) obj2).ATB("dialog_nt_fetch_empty", null);
                    return;
                }
                return;
        }
    }

    @Override // p000X.C45I
    public void A03(Throwable th) {
        switch (this.f2226$t) {
            case 0:
                C24750yX.A0G(th, 0);
                ((InterfaceC44430KwY) this.A00).onFailure(AnonymousClass001.A0U(th));
                break;
            case 1:
                C18960nH.A06(C39198Iiw.class, "Failed to load recent emoji", th);
                ((C39198Iiw) this.A00).A02 = null;
                break;
            case 2:
            case 3:
            case 12:
            case 15:
                break;
            case 4:
            case 5:
                CalendarExportUpsellActivity calendarExportUpsellActivity = (CalendarExportUpsellActivity) this.A00;
                CalendarExportUpsellActivity.A1E(calendarExportUpsellActivity, false);
                CalendarExportUpsellActivity.A1C(calendarExportUpsellActivity);
                break;
            case 6:
                C37770HxA c37770HxA = (C37770HxA) this.A00;
                DialogC37024HhJ dialogC37024HhJ = c37770HxA.A01;
                if (dialogC37024HhJ != null) {
                    dialogC37024HhJ.dismiss();
                }
                ECH.A1T(ECH.A0e(c37770HxA.A08), 2132023212);
                break;
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            default:
                RejectAppointmentActivity rejectAppointmentActivity = (RejectAppointmentActivity) this.A00;
                ECH.A0e(rejectAppointmentActivity.A0C).A01(new C152387Av(rejectAppointmentActivity.getResources().getString(2132023212)));
                break;
            case 13:
                C18960nH.A05(C46347Lxd.class, "Failed to fetch P2P post actions", th);
                break;
            case 14:
                C40906JXj c40906JXj = ((C41724JmU) this.A00).A0I;
                if (c40906JXj != null) {
                    C37780HxL.A01(c40906JXj.A00, true);
                    break;
                }
                break;
            case 16:
                L6X l6x = (L6X) ((KIV) this.A00).A01;
                if (l6x != null) {
                    l6x.ATB(l6x.Ajv(), th.getMessage());
                    break;
                }
                break;
        }
    }

    @Override // p000X.C45I
    public void A04(CancellationException cancellationException) {
        L6X l6x;
        if (16 - this.f2226$t != 0 || (l6x = (L6X) ((KIV) this.A00).A01) == null) {
            return;
        }
        l6x.ATB(l6x.Ajv(), StringFormatUtil.formatStrLocaleSafe("cancelled: %s", cancellationException.getMessage()));
    }
}
