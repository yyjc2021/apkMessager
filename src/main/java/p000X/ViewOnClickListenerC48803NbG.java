package p000X;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.InputFilter;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.business.ads.leadgen.plugins.messenger.threadsettingsrow.privacypolicy.MessengerThreadSettingsPagePrivacyPolicyRow;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.AdsConversionsQPData;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.nativepagereply.plugins.orders.threadviewbanner.BusinessInboxOrdersUpsellBanner;
import com.facebook.messaging.neo.plugins.banner.mkbotthreadbanner.MkBotThreadBanner;
import com.facebook.messaging.wellbeing.reportingenforcement.plugins.unsend.unsendwarningbanner.UnsendWarningBanner;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.payments.form.model.FormFieldAttributes;
import com.facebook.payments.logging.PaymentsFlowStep;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbEditText;
import com.facebook.widget.CustomLinearLayout;
import com.google.common.collect.ImmutableList;

/* renamed from: X.NbG */
/* loaded from: classes9.dex */
public final class ViewOnClickListenerC48803NbG implements View.OnClickListener {

    /* renamed from: $t */
    public final int f2829$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;

    public ViewOnClickListenerC48803NbG(int i, Object obj, Object obj2, Object obj3, Object obj4) {
        this.f2829$t = i;
        this.A03 = obj3;
        this.A02 = obj2;
        this.A01 = obj;
        this.A00 = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout, com.facebook.widget.CustomLinearLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13, types: [X.Hzj, X.Jnv] */
    /* JADX WARN: Type inference failed for: r4v5, types: [com.facebook.resources.ui.FbEditText] */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.view.View, android.widget.TextView] */
    /* JADX WARN: Type inference failed for: r4v7, types: [android.widget.AutoCompleteTextView] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws NumberFormatException {
        int iA05;
        int i;
        String str;
        C0X0 childFragmentManager;
        ?? fbEditText;
        switch (this.f2829$t) {
            case 0:
                iA05 = C0DX.A05(1938335523);
                C32697FYd c32697FYd = (C32697FYd) ((C33901cz) this.A02).A01(C32697FYd.class);
                if (c32697FYd != null && (str = c32697FYd.A03) != null) {
                    MessengerThreadSettingsPagePrivacyPolicyRow messengerThreadSettingsPagePrivacyPolicyRow = (MessengerThreadSettingsPagePrivacyPolicyRow) this.A03;
                    Context context = (Context) this.A00;
                    C273418w c273418w = (C273418w) this.A01;
                    try {
                        Uri uriA04 = C0C4.A04(str);
                        if (uriA04 != null) {
                            ((C140926iV) C273418w.A0D(c273418w)).A0M(context, uriA04, messengerThreadSettingsPagePrivacyPolicyRow.A00, "MessengerThreadSettingsPagePrivacyPolicyRow.getRow");
                        }
                    } catch (SecurityException | UnsupportedOperationException unused) {
                    }
                }
                i = -1198824707;
                break;
            case 1:
                iA05 = C0DX.A05(-390930573);
                BusinessInboxOrdersUpsellBanner businessInboxOrdersUpsellBanner = (BusinessInboxOrdersUpsellBanner) this.A03;
                AdsConversionsQPData adsConversionsQPData = (AdsConversionsQPData) this.A00;
                ThreadKey threadKey = (ThreadKey) this.A01;
                LC1 lc1 = (LC1) this.A02;
                C47766Mnq c47766Mnq = (C47766Mnq) C273418w.A0D(businessInboxOrdersUpsellBanner.A02);
                long j = threadKey.A05;
                long j2 = threadKey.A02;
                String str2 = adsConversionsQPData.A09;
                C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c47766Mnq.A00), "smart_suggestion_accept");
                if (c62112rgA0A.isSampled()) {
                    AbstractC44815L6u.A1C(c62112rgA0A, j, j2);
                    if (str2 == null) {
                        str2 = "";
                    }
                    c62112rgA0A.A7f(TraceFieldType.RequestID, str2);
                    c62112rgA0A.A7f("channel", "MESSENGER");
                    c62112rgA0A.Beo();
                }
                lc1.A00();
                BusinessInboxOrdersUpsellBanner.A00(threadKey, adsConversionsQPData, businessInboxOrdersUpsellBanner);
                Fragment fragmentApi = businessInboxOrdersUpsellBanner.A03.Api();
                if (fragmentApi != null && (childFragmentManager = fragmentApi.getChildFragmentManager()) != null) {
                    C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A05(131714);
                    N3I n3i = new N3I("com.bloks.www.bloks.biim.order_creation");
                    n3i.A02("buyer_id", String.valueOf(j2));
                    C44827L7j.A02(businessInboxOrdersUpsellBanner.A00, childFragmentManager, null, c44827L7j, n3i.A00(), 90, 48);
                }
                i = 499064854;
                break;
            case 2:
                iA05 = C0DX.A05(-1285187473);
                MkBotThreadBanner mkBotThreadBanner = (MkBotThreadBanner) this.A03;
                FbUserSession fbUserSession = (FbUserSession) this.A02;
                Context context2 = (Context) this.A01;
                String strA0t = ((HT4) this.A00).A0t(1583504483);
                C47983MrY c47983MrY = (C47983MrY) C273418w.A0D(mkBotThreadBanner.A03);
                String strA00 = C18M.A00(459);
                C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(c47983MrY.A00), "mk_client_event"), 151);
                c56332fOA0I.A00.isSampled();
                c56332fOA0I.A0C("event_type", strA00);
                c56332fOA0I.A0C("event_label", "bot_thread_banner");
                C24750yX.A0G(C273418w.A0D(c47983MrY.A01), 2);
                c56332fOA0I.A08(MKH.TAPPED, "event_interaction_type");
                c56332fOA0I.A0C("event_interaction_area", "banner");
                c56332fOA0I.Beo();
                if (strA0t != null && strA0t.length() != 0) {
                    try {
                        Uri uriA042 = C0C4.A04(strA0t);
                        if (uriA042 != null) {
                            C273418w.A0G(mkBotThreadBanner.A02);
                            C34367GKd.A00(context2, uriA042, fbUserSession, false);
                        }
                    } catch (SecurityException | UnsupportedOperationException unused2) {
                    }
                }
                i = -134692017;
                break;
            case 3:
                iA05 = C0DX.A05(393355961);
                ((LC1) this.A00).A00();
                UnsendWarningBanner unsendWarningBanner = (UnsendWarningBanner) this.A03;
                unsendWarningBanner.A05.A01();
                NCJ.A00(unsendWarningBanner.A03, (ThreadSummary) this.A02, "dismiss");
                i = 1908782885;
                break;
            case 4:
                iA05 = C0DX.A05(-230488449);
                MVC mvc = (MVC) this.A01;
                OS3 os3 = mvc.A01;
                if (os3 != null && (os3 instanceof NxW) && (!((NxW) os3).A01.isEmpty())) {
                    C46370Lyf c46370Lyf = (C46370Lyf) this.A00;
                    Object obj = this.A02;
                    Object obj2 = this.A03;
                    Context context3 = c46370Lyf.getContext();
                    ?? customLinearLayout = new CustomLinearLayout(context3);
                    customLinearLayout.setOrientation(1);
                    C4GG it = ((NxW) mvc.A01).A01.iterator();
                    while (it.hasNext()) {
                        C46846MSq c46846MSq = (C46846MSq) it.next();
                        int iA00 = AbstractC41163JdD.A00();
                        ImmutableList immutableList = c46846MSq.A01;
                        if (immutableList != null) {
                            fbEditText = new AutoCompleteTextView(context3);
                            fbEditText.setAdapter(new ArrayAdapter(context3, R.layout.simple_dropdown_item_1line, immutableList));
                            fbEditText.setThreshold(1);
                        } else {
                            fbEditText = new FbEditText(context3);
                        }
                        fbEditText.setBackgroundColor(C41601rw.A02.A00(context3));
                        int iA0A = AbstractC36436HSr.A0A(c46370Lyf.getResources());
                        fbEditText.setTag(c46846MSq);
                        fbEditText.setPadding(iA0A, iA0A, iA0A, iA0A);
                        fbEditText.setTextSize(0, r2.getDimensionPixelSize(C01882._name_removed__res_0x7f190017));
                        FormFieldAttributes formFieldAttributes = c46846MSq.A00;
                        fbEditText.setHint(formFieldAttributes.A05);
                        fbEditText.setFilters(new InputFilter[]{new InputFilter.LengthFilter(formFieldAttributes.A00)});
                        c46370Lyf.A01.A00(formFieldAttributes.A03, null, iA00);
                        fbEditText.addTextChangedListener(new C46459M2r(c46370Lyf, c46846MSq, iA00));
                        customLinearLayout.addView(fbEditText);
                    }
                    ?? A0T = AbstractC44810L6p.A0T(context3);
                    A0T.A09(customLinearLayout);
                    A0T.A08(new NQk(3, c46370Lyf, mvc, obj2, obj, customLinearLayout), mvc.A05);
                    DialogC37024HhJ dialogC37024HhJA00 = DialogInterfaceOnClickListenerC48749NQv.A00(A0T, c46370Lyf, 57, 2132021593);
                    dialogC37024HhJA00.setCanceledOnTouchOutside(false);
                    dialogC37024HhJA00.show();
                } else {
                    ((InterfaceC50840OfA) this.A03).BQi((FbUserSession) this.A02, mvc);
                }
                i = -2084684852;
                break;
            case 5:
                iA05 = C0DX.A05(-60593646);
                C49755Nxi c49755Nxi = (C49755Nxi) this.A00;
                ((NMB) c49755Nxi.A0A.get()).A02(null, PaymentsFlowStep.A1r, c49755Nxi.A0E, c49755Nxi.A0F);
                Context context4 = view.getContext();
                DialogInterface.OnClickListener onClickListener = (DialogInterface.OnClickListener) this.A03;
                DialogInterface.OnClickListener onClickListener2 = (DialogInterface.OnClickListener) this.A02;
                C37893Hzj c37893HzjA0T = AbstractC44810L6p.A0T(context4);
                c37893HzjA0T.A03(2132034727);
                c37893HzjA0T.A02(2132034723);
                c37893HzjA0T.A05(onClickListener, 2132034719);
                c37893HzjA0T.A04(onClickListener2, 2132034720);
                c37893HzjA0T.A01();
                i = 2110872726;
                break;
            default:
                return;
        }
        C0DX.A0B(i, iA05);
    }
}
