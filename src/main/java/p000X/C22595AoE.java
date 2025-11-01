package p000X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Handler;
import android.text.Layout;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.payments.p2m.qrscanner.QRScannerFragment;
import com.facebook.messaging.quicksnap.creation.audience.p061ui.fragment.MsgrQuicksnapAudiencePickerFragment;
import com.facebook.messaging.quicksnap.creation.composer.MsgrQuicksnapComposerFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudience;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.orca.R;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$style.C01942;
import com.facebook.p116ui.media.attachments.model.MediaUploadResult;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.stickers.model.Sticker;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.connectivity.datax.DataXConnectionTransportProvider;
import com.facebook.widget.text.BetterTextView;
import com.google.android.material.textfield.TextInputLayout;
import com.google.common.collect.RegularImmutableSet;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import com.mapbox.mapboxsdk.constants.MapboxConstants;
import dalvik.annotation.optimization.NeverInline;
import java.util.BitSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoE */
/* loaded from: classes6.dex */
public final class C22595AoE extends C0RQ implements Function2 {

    /* renamed from: $t */
    public final int f981$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22595AoE(Object obj, int i) {
        super(2);
        this.f981$t = i;
        this.A00 = obj;
    }

    public static C22595AoE A00(Object obj, int i) {
        return new C22595AoE(obj, i);
    }

    private final void A01(String str, List list) {
        C24750yX.A0G(list, 1);
        C0WC c0wc = ((C23129Axg) this.A00).A0D;
        C25697C4u c25697C4u = new C25697C4u();
        c25697C4u.A00 = str;
        c25697C4u.A01 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        AbstractC22356AkH.A1U(c0wc, c25697C4u);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:727:0x0894  */
    /* JADX WARN: Type inference failed for: r8v24, types: [boolean] */
    @Override // kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        int i;
        AbstractC36482HUz abstractC36482HUz;
        Function0 c22603AoM;
        Function2 c44003Koy;
        Drawable drawable;
        C6G4 c6g4A06;
        float f;
        C112265Nr c112265Nr;
        C5O7 c5o7;
        String str;
        String str2;
        Function0 function0;
        LithoView lithoViewA0R;
        int i2;
        Object[] objArr;
        View viewFindViewById;
        String strA0c;
        long j;
        Long lValueOf;
        Object value;
        boolean z;
        CJV cjv;
        boolean z2;
        boolean z3;
        List list;
        List list2;
        CharSequence charSequence;
        boolean z4;
        switch (this.f981$t) {
            case 0:
                long jA07 = AnonymousClass001.A07(obj);
                F7d f7d = ((GmX) this.A00).A02;
                Integer numA0s = AbstractC22354AkF.A0s();
                InterfaceExecutorC879147r interfaceExecutorC879147rARm = f7d.mMailboxApiHandleMetaProvider.ARm(0);
                MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new DTD(1, jA07, f7d, numA0s, obj2, mailboxFutureImplA04), false);
                return C0Es.A00;
            case 1:
                C112255Nq c112255Nq = (C112255Nq) obj;
                C112415Ol c112415Ol = (C112415Ol) obj2;
                if (c112255Nq == null || (c112265Nr = c112255Nq.A00) == null || (c5o7 = (C5O7) c112265Nr.A04) == null || c112415Ol == null) {
                    return c112255Nq;
                }
                C9WT c9wt = (C9WT) this.A00;
                C112135Ne c112135Ne = c9wt.A01;
                C112225Nn c112225Nn = c9wt.A02;
                int i3 = c112225Nn.A00;
                int i4 = c112225Nn.A01;
                InterfaceC165077nI interfaceC165077nI = c112415Ol.A04;
                InterfaceC21890AcA interfaceC21890AcA = c5o7.A02;
                c112135Ne.A04(interfaceC165077nI, i3, i4, C18N.A04((ECS) interfaceC21890AcA));
                InterfaceC162797jO interfaceC162797jO = c5o7.A04;
                InterfaceC161537hH interfaceC161537hH = c5o7.A01;
                C112375Oe c112375Oe = c5o7.A00;
                InterfaceC161547hI interfaceC161547hI = c5o7.A03;
                C5O9 c5o9 = c5o7.A05;
                Number number = c5o7.A09;
                Number number2 = c5o7.A08;
                Number number3 = c5o7.A07;
                String str3 = c5o7.A0A;
                boolean z5 = c5o7.A0B;
                AbstractC93764aE.A13(interfaceC162797jO, interfaceC21890AcA, interfaceC161537hH);
                return new C112255Nq(new C112265Nr(new C5O7(c112375Oe, interfaceC161537hH, interfaceC21890AcA, interfaceC161547hI, interfaceC162797jO, c5o9, c112415Ol, number, number2, number3, str3, z5), c112265Nr.A05, c112265Nr.A02));
            case 2:
            case 3:
            case 45:
            default:
                C24750yX.A0G(obj, 0);
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 4:
                C24750yX.A0G(obj, 0);
                ((Function2) this.A00).invoke(obj, obj2);
                return C0Es.A00;
            case 5:
                View view = (View) obj2;
                C24750yX.A0G(view, 1);
                View viewFindViewWithTag = view.findViewWithTag(AbstractC165597oP.A00(512));
                C24750yX.A0K(viewFindViewWithTag, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) viewFindViewWithTag;
                C52794PtU c52794PtU = (C52794PtU) this.A00;
                C24750yX.A0G(viewGroup, 0);
                if (!C24750yX.areEqual(c52794PtU.A01, viewGroup)) {
                    ViewGroup viewGroup2 = c52794PtU.A01;
                    if (viewGroup2 != null) {
                        c52794PtU.A00(viewGroup2);
                    }
                    c52794PtU.A01 = viewGroup;
                    c52794PtU.A04.A00(viewGroup);
                }
                c22603AoM = C22398Aky.A04(c52794PtU, viewGroup, 20);
                return new C2K7(c22603AoM);
            case 6:
                View view2 = (View) obj2;
                C24750yX.A0G(view2, 1);
                View viewFindViewWithTag2 = view2.findViewWithTag(AbstractC165597oP.A00(511));
                C24750yX.A0K(viewFindViewWithTag2, ECE.A00(0));
                BtA btA = (BtA) this.A00;
                boolean z6 = btA.A04;
                viewFindViewWithTag2.setVisibility(AbstractC165627oS.A01(z6 ? 1 : 0));
                viewFindViewWithTag2.setOnClickListener(z6 ? DFH.A01(btA, 45) : null);
                c22603AoM = new C22382Aki(viewFindViewWithTag2, 43);
                return new C2K7(c22603AoM);
            case 7:
                C9HX c9hx = (C9HX) obj2;
                boolean zA0V = C24750yX.A0V(obj, c9hx);
                C9OX c9ox = (C9OX) this.A00;
                return new C9OY(null, c9ox.A00, c9ox.A02, c9ox.A03, c9ox.A04, c9hx, c9ox.A05, c9ox.A09, c9ox.A0B, zA0V, zA0V, c9ox.A0C);
            case 8:
                C479229a c479229a = (C479229a) obj;
                C24750yX.A0G(c479229a, 0);
                C9OY c9oy = (C9OY) this.A00;
                Function1 function1A01 = AbstractC76923hg.A01(c479229a, new C187458rp(c9oy, 9));
                Function1 function1A012 = AbstractC76923hg.A01(c479229a, new C187458rp(c9oy, 10));
                C9HX c9hx2 = c9oy.A03;
                C9YZ c9yz = c9hx2.A04;
                if (c9yz == C9YZ.A07) {
                    FbUserSession fbUserSession = c9oy.A01;
                    Sticker sticker = c9hx2.A02;
                    C24750yX.A0K(sticker, "null cannot be cast to non-null type com.facebook.stickers.model.Sticker");
                    c6g4A06 = C9OY.A06(null, c479229a, c9oy);
                    C29Y c29y = C29X.A02;
                    C29X c29xA01 = C61692qy.A01(null, C0RG.A0C, false, 2);
                    Integer num = C0RG.A01;
                    C29X c29xA0a = AbstractC22362AkN.A0a(c29xA01, AbstractC165607oQ.A0t(num, true, 2), num, 0);
                    C41681s6 c41681s6AgU = c479229a.AgU();
                    C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                    BZS bzsA05 = C25482BxK.A05(c2h4A0V.A00);
                    bzsA05.A2Q(fbUserSession);
                    bzsA05.A2R(sticker);
                    bzsA05.A2P(0);
                    AbstractC22361AkM.A1D(bzsA05, null, C0RG.A1G, C22660ApM.A00(sticker, c9oy, 46), 2);
                    EnumC25882CIc enumC25882CIc = EnumC25882CIc.A03;
                    C25482BxK c25482BxK = bzsA05.A01;
                    c25482BxK.A07 = enumC25882CIc;
                    c25482BxK.A0C = COR.A0G;
                    c25482BxK.A0G = true;
                    c2h4A0V.A00(bzsA05.A2N());
                    c6g4A06.A2d(C2H5.A09(c41681s6AgU, c2h4A0V, c29xA0a));
                    f = c9oy.A02.A01;
                } else {
                    if (c9yz != C9YZ.A03) {
                        if (c9oy.A07) {
                            c44003Koy = new C21843AbI(1, 0, c9oy, c9oy.A01, c9hx2, function1A01);
                        } else {
                            if (c9yz == C9YZ.A04) {
                                c6g4A06 = C9OY.A06(null, c479229a, c9oy);
                                C41681s6 c41681s6AgU2 = c479229a.AgU();
                                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6AgU2);
                                C29Y c29y2 = C29X.A02;
                                C29X c29xA0P = AbstractC22361AkM.A0P(null, C22660ApM.A00(c9hx2, c9oy, 45));
                                C41681s6 c41681s6 = c2h4A0V2.A00;
                                AbstractC165627oS.A1H(new C24864Bmf(), c41681s6, AbstractC165627oS.A0V(c41681s6), c2h4A0V2, c29xA0P);
                                c6g4A06.A2d(AbstractC22355AkG.A0K(C9OY.A05(c2h4A0V2, c9oy, c9hx2, 0, function1A01, 1), c41681s6AgU2, c2h4A0V2));
                                c6g4A06.A0h(c9oy.A02.A06);
                                return c6g4A06.A2N();
                            }
                            if (c9yz == C9YZ.A06 && (drawable = c9oy.A00) != null) {
                                c44003Koy = new C44003Koy(drawable, c9oy, c9oy.A01, c9hx2, function1A01, c9oy.A02.A08, 1);
                            } else {
                                if (!C9OY.A0C.contains(c9yz)) {
                                    return new C81573qV(null, new C44003Koy(null, c9oy, c9oy.A01, c9hx2, function1A01, c9oy.A02.A08, 1));
                                }
                                c44003Koy = new C44003Koy(c9oy.A00, c9oy, c9oy.A01, c9hx2, function1A012, c9oy.A02.A08, 1);
                            }
                        }
                        return new C81573qV(null, c44003Koy);
                    }
                    c6g4A06 = C9OY.A06(null, c479229a, c9oy);
                    C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                    C41681s6 c41681s6AgU3 = c479229a.AgU();
                    MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6AgU3, 66203);
                    C29Y c29y3 = C29X.A02;
                    C29X c29xA012 = C61692qy.A01(null, C0RG.A0C, false, 2);
                    Integer num2 = C0RG.A01;
                    C29X c29xA0a2 = AbstractC22362AkN.A0a(c29xA012, AbstractC165607oQ.A0t(num2, AnonymousClass001.A0K(), 2), num2, 0);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s6AgU3);
                    C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V3, 0);
                    c49312FhA0V.A2Q();
                    AbstractC22361AkM.A1D(c49312FhA0V, null, C0RG.A1G, new C187458rp(c9oy, 8), 2);
                    AbstractC22353AkE.A1D(EnumC34131dQ.A5n, c45761zkA0O, c49312FhA0V, migColorSchemeA0d.B7S());
                    AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0V);
                    c6g4A06.A2d(C2H5.A0B(c41681s6AgU3, c2h4A0V3, c29xA0a2));
                    f = 80.0f;
                }
                c6g4A06.A0a(f);
                c6g4A06.A0p(f);
                return c6g4A06.A2N();
            case 9:
                EAW eaw = (EAW) obj;
                Context context = (Context) obj2;
                boolean zA0V2 = C24750yX.A0V(eaw, context);
                CXs cXs = ((C24768Bl7) this.A00).A04;
                String strBLV = eaw.BLV();
                if (strBLV == null) {
                    strBLV = "";
                }
                String strB7x = eaw.B7x(context);
                String strB7y = eaw.B7y();
                C24750yX.A0J(strB7x, strB7y);
                C23149Ay1 c23149Ay1 = ((C50) cXs).A03;
                BTO btoA02 = c23149Ay1.A02();
                if (btoA02 != null) {
                    C23149Ay1.A01(context, c23149Ay1, strB7y);
                    BRD brd = new BRD(null, strBLV, strB7x, btoA02.A01, strB7y, false);
                    C0WC c0wc = c23149Ay1.A0F;
                    do {
                        value = c0wc.getValue();
                        C23937BRo c23937BRo = (C23937BRo) value;
                        z = c23937BRo.A08;
                        cjv = c23937BRo.A00;
                        z2 = c23937BRo.A06;
                        z3 = c23937BRo.A07;
                        list = c23937BRo.A04;
                        list2 = c23937BRo.A03;
                        charSequence = c23937BRo.A01;
                        z4 = c23937BRo.A05;
                        AbstractC22361AkM.A0y(zA0V2 ? 1 : 0, cjv, list, list2);
                    } while (!c0wc.AH4(value, new C23937BRo(cjv, charSequence, strB7x, list, list2, z, z2, z3, z4)));
                    C23149Ay1.A00(context, brd, c23149Ay1);
                }
                return C0Es.A00;
            case 10:
                View view3 = (View) obj;
                MotionEvent motionEvent = (MotionEvent) obj2;
                C18O.A1K(view3, 0, motionEvent);
                C23044Avx c23044Avx = (C23044Avx) this.A00;
                if (motionEvent.getAction() != 0 && motionEvent.getAction() != 2) {
                    view3.getParent().requestDisallowInterceptTouchEvent(false);
                }
                c23044Avx.A00.A00 = AbstractC93734aB.A1C(view3);
                c23044Avx.onTouchEvent(motionEvent);
                return false;
            case 11:
                A01((String) obj, (List) obj2);
                return C0Es.A00;
            case 12:
                C0A1 c0a1 = (C0A1) obj2;
                C24750yX.A0G(c0a1, 1);
                B4Z b4z = (B4Z) this.A00;
                b4z.A00 = AbstractC41561rs.A00(c0a1, true, true);
                B4Z.A01(b4z);
                return C0A1.A01;
            case 13:
                View view4 = (View) obj2;
                C24750yX.A0G(view4, 1);
                C25251Bt6 c25251Bt6 = (C25251Bt6) this.A00;
                C27854DAh c27854DAh = c25251Bt6.A02;
                c27854DAh.A02 = (EditText) view4.requireViewById(R.id._name_removed__res_0x7f0b138a);
                c27854DAh.A01 = (EditText) view4.requireViewById(R.id._name_removed__res_0x7f0b138b);
                c27854DAh.A0I = (TextInputLayout) view4.requireViewById(R.id._name_removed__res_0x7f0b1622);
                c27854DAh.A0H = (TextInputLayout) view4.requireViewById(R.id._name_removed__res_0x7f0b1624);
                c27854DAh.A0C = (LithoView) view4.requireViewById(R.id._name_removed__res_0x7f0b1620);
                c27854DAh.A00 = new DEV(c27854DAh, 7);
                C46118Lqn c46118Lqn = c25251Bt6.A00;
                EditText editText = c27854DAh.A02;
                if (editText != null) {
                    C29T c29t = C29T.A09;
                    editText.setTextSize(AbstractC165607oQ.A03(c29t));
                    TextInputLayout textInputLayout = c27854DAh.A0I;
                    str = "titleContainer";
                    if (textInputLayout != null) {
                        textInputLayout.A06 = 0;
                        textInputLayout.A0Q();
                        TextInputLayout textInputLayout2 = c27854DAh.A0I;
                        if (textInputLayout2 != null) {
                            textInputLayout2.A0S(C01942._name_removed__res_0x7f1f04a3);
                            EditText editText2 = c27854DAh.A01;
                            str = "messageText";
                            if (editText2 != null) {
                                editText2.setTextSize(AbstractC165607oQ.A03(c29t));
                                EditText editText3 = c27854DAh.A01;
                                if (editText3 != null) {
                                    TextWatcher textWatcher = c27854DAh.A00;
                                    if (textWatcher == null) {
                                        str = "messageTextWatcher";
                                    } else {
                                        editText3.addTextChangedListener(textWatcher);
                                        TextInputLayout textInputLayout3 = c27854DAh.A0H;
                                        str = "messageContainer";
                                        if (textInputLayout3 != null) {
                                            textInputLayout3.A0b(true);
                                            TextInputLayout textInputLayout4 = c27854DAh.A0H;
                                            if (textInputLayout4 != null) {
                                                textInputLayout4.A0e(true);
                                                TextInputLayout textInputLayout5 = c27854DAh.A0H;
                                                if (textInputLayout5 != null) {
                                                    textInputLayout5.A0R(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
                                                    TextInputLayout textInputLayout6 = c27854DAh.A0H;
                                                    if (textInputLayout6 != null) {
                                                        textInputLayout6.A06 = 0;
                                                        textInputLayout6.A0Q();
                                                        TextInputLayout textInputLayout7 = c27854DAh.A0H;
                                                        if (textInputLayout7 != null) {
                                                            textInputLayout7.A0S(C01942._name_removed__res_0x7f1f04a3);
                                                            EditText editText4 = c27854DAh.A02;
                                                            Uri uriA04 = null;
                                                            if (editText4 != null) {
                                                                editText4.getText().clear();
                                                                EditText editText5 = c27854DAh.A01;
                                                                if (editText5 != null) {
                                                                    editText5.getText().clear();
                                                                    TextInputLayout textInputLayout8 = c27854DAh.A0H;
                                                                    if (textInputLayout8 != null) {
                                                                        textInputLayout8.A0Y(null);
                                                                        c27854DAh.A0K = false;
                                                                        c27854DAh.A0J = null;
                                                                        c27854DAh.A0F = null;
                                                                        c27854DAh.A05 = null;
                                                                        MigColorScheme migColorScheme = c27854DAh.A0E;
                                                                        C64X c64x = new C64X(migColorScheme.Aoq());
                                                                        Context contextA00 = C41681s6.A00(c27854DAh.A0B);
                                                                        EnumC45451zD enumC45451zD = EnumC45451zD.A05;
                                                                        AbstractC22361AkM.A10(contextA00, c64x, enumC45451zD);
                                                                        EditText editText6 = c27854DAh.A02;
                                                                        str2 = "titleText";
                                                                        if (editText6 != null) {
                                                                            AbstractC22355AkG.A16(editText6, migColorScheme);
                                                                            EditText editText7 = c27854DAh.A02;
                                                                            if (editText7 != null) {
                                                                                editText7.setHintTextColor(migColorScheme.BCT());
                                                                                TextInputLayout textInputLayout9 = c27854DAh.A0I;
                                                                                str2 = "titleContainer";
                                                                                if (textInputLayout9 != null) {
                                                                                    textInputLayout9.setBackground(c64x);
                                                                                    C64X c64x2 = new C64X(migColorScheme.Aoq());
                                                                                    AbstractC22361AkM.A10(contextA00, c64x2, enumC45451zD);
                                                                                    TextInputLayout textInputLayout10 = c27854DAh.A0I;
                                                                                    if (textInputLayout10 != null) {
                                                                                        ColorStateList colorStateListValueOf = ColorStateList.valueOf(c27854DAh.A0E.BCT());
                                                                                        C24750yX.A0C(colorStateListValueOf);
                                                                                        textInputLayout10.A0U(colorStateListValueOf);
                                                                                        EditText editText8 = c27854DAh.A01;
                                                                                        str2 = "messageText";
                                                                                        if (editText8 != null) {
                                                                                            AbstractC22355AkG.A16(editText8, migColorScheme);
                                                                                            EditText editText9 = c27854DAh.A01;
                                                                                            if (editText9 != null) {
                                                                                                editText9.setHintTextColor(migColorScheme.BCT());
                                                                                                TextInputLayout textInputLayout11 = c27854DAh.A0H;
                                                                                                str2 = "messageContainer";
                                                                                                if (textInputLayout11 != null) {
                                                                                                    ColorStateList colorStateListValueOf2 = ColorStateList.valueOf(migColorScheme.Amk());
                                                                                                    C41918Jrj c41918Jrj = textInputLayout11.A1F;
                                                                                                    c41918Jrj.A07 = colorStateListValueOf2;
                                                                                                    TextView textView = c41918Jrj.A0A;
                                                                                                    if (textView != null && colorStateListValueOf2 != null) {
                                                                                                        textView.setTextColor(colorStateListValueOf2);
                                                                                                    }
                                                                                                    TextInputLayout textInputLayout12 = c27854DAh.A0H;
                                                                                                    if (textInputLayout12 != null) {
                                                                                                        ColorStateList colorStateListValueOf3 = ColorStateList.valueOf(migColorScheme.Amk());
                                                                                                        if (textInputLayout12.A0K != colorStateListValueOf3) {
                                                                                                            textInputLayout12.A0K = colorStateListValueOf3;
                                                                                                            TextInputLayout.A0H(textInputLayout12);
                                                                                                        }
                                                                                                        TextInputLayout textInputLayout13 = c27854DAh.A0H;
                                                                                                        if (textInputLayout13 != null) {
                                                                                                            textInputLayout13.setBackground(c64x2);
                                                                                                            TextInputLayout textInputLayout14 = c27854DAh.A0H;
                                                                                                            if (textInputLayout14 != null) {
                                                                                                                ColorStateList colorStateListValueOf4 = ColorStateList.valueOf(c27854DAh.A0E.BCT());
                                                                                                                C24750yX.A0C(colorStateListValueOf4);
                                                                                                                if (textInputLayout14.A0L != colorStateListValueOf4) {
                                                                                                                    textInputLayout14.A0L = colorStateListValueOf4;
                                                                                                                    TextInputLayout.A0H(textInputLayout14);
                                                                                                                }
                                                                                                                TextInputLayout textInputLayout15 = c27854DAh.A0H;
                                                                                                                if (textInputLayout15 != null) {
                                                                                                                    ColorStateList colorStateListValueOf5 = ColorStateList.valueOf(c27854DAh.A0E.BCT());
                                                                                                                    C24750yX.A0C(colorStateListValueOf5);
                                                                                                                    textInputLayout15.A0U(colorStateListValueOf5);
                                                                                                                    C27854DAh.A02(c27854DAh);
                                                                                                                    if (c46118Lqn != null) {
                                                                                                                        Long l = (Long) c46118Lqn.A00;
                                                                                                                        c27854DAh.A0K = l != null;
                                                                                                                        c27854DAh.A0J = l;
                                                                                                                        EditText editText10 = c27854DAh.A02;
                                                                                                                        if (editText10 != null) {
                                                                                                                            editText10.setText(c46118Lqn.A04);
                                                                                                                            EditText editText11 = c27854DAh.A01;
                                                                                                                            if (editText11 != null) {
                                                                                                                                editText11.setText(c46118Lqn.A03);
                                                                                                                                String str4 = c46118Lqn.A02;
                                                                                                                                if (str4 != null) {
                                                                                                                                    try {
                                                                                                                                        uriA04 = C0C4.A04(str4);
                                                                                                                                    } catch (SecurityException | UnsupportedOperationException unused) {
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                String str5 = c46118Lqn.A01;
                                                                                                                                if (str5 != null && uriA04 != null) {
                                                                                                                                    C5VS c5vsA00 = C5VS.A00();
                                                                                                                                    c5vsA00.A02();
                                                                                                                                    c5vsA00.A0G = uriA04;
                                                                                                                                    c5vsA00.A0U = new MediaUploadResult(str5);
                                                                                                                                    c27854DAh.A0F = AbstractC93734aB.A0p(c5vsA00);
                                                                                                                                }
                                                                                                                            }
                                                                                                                            str = "messageText";
                                                                                                                        }
                                                                                                                        str = "titleText";
                                                                                                                    }
                                                                                                                    C27854DAh.A02(c27854DAh);
                                                                                                                    c22603AoM = C22415AlF.A00(c25251Bt6, 6);
                                                                                                                    return new C2K7(c22603AoM);
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        C24750yX.A0O(str2);
                                                                        throw C0RU.createAndThrow();
                                                                    }
                                                                } else {
                                                                    str = "messageText";
                                                                }
                                                            } else {
                                                                str = "titleText";
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
            case 14:
                C479229a c479229a2 = (C479229a) obj;
                C24750yX.A0G(c479229a2, 0);
                C2JG c2jgA00 = C2JB.A00(c479229a2, C29400Ds1.A00);
                C1075453g c1075453gA00 = C5EN.A00(c479229a2, C29399Ds0.A00);
                De5 de5 = new De5(c2jgA00);
                Context contextA002 = C41681s6.A00(c479229a2.A06);
                C24793BlW c24793BlW = (C24793BlW) this.A00;
                C184748mW c184748mW = new C184748mW(contextA002, new C23043Avw(c2jgA00, c24793BlW, de5));
                Handler handler = c24793BlW.A01;
                handler.postDelayed(de5, c24793BlW.A00);
                C51932Rw c51932RwA0L = AbstractC22357AkI.A0L(AbstractC51872Rq.A04, "notif");
                Integer num3 = C0RG.A0N;
                c51932RwA0L.A04(new C125505vU(num3, -110.0f));
                c51932RwA0L.A05(new C125505vU(num3, -110.0f));
                AbstractC165607oQ.A1R(c51932RwA0L, MapboxConstants.ANIMATION_DURATION);
                c51932RwA0L.A05 = new C28310DUe(c2jgA00, c24793BlW);
                C2S1.A00(c479229a2, c51932RwA0L);
                C2JI.A00(c479229a2, C22472AmC.A09(c1075453gA00, c24793BlW, de5, 9), new Object[]{handler});
                C29Y c29y4 = C29X.A02;
                C29X c29xA0d = AbstractC165607oQ.A0d(null, AbstractC165607oQ.A0q(C0RG.A00, 96.0f, 0));
                C41681s6 c41681s6AgU4 = c479229a2.AgU();
                C29X c29xA013 = C61692qy.A01(AbstractC165627oS.A0X(c41681s6AgU4, c29xA0d, EnumC51922Rv.LOCAL, "notif"), C0RG.A04, C22597AoG.A00(c184748mW, 4), 2);
                long jA05 = AbstractC22356AkH.A05();
                int iAeB = c24793BlW.A04.AeB();
                long jA0B = AbstractC165627oS.A0B();
                C6G4 c6g4A0O = AbstractC22355AkG.A0O(c41681s6AgU4, true);
                c6g4A0O.A2W(iAeB);
                c6g4A0O.A2T(AbstractC22356AkH.A02(c479229a2, jA05));
                c6g4A0O.A2V(AbstractC22356AkH.A02(c479229a2, jA0B));
                c6g4A0O.A2X(0);
                c6g4A0O.A2c(671088640);
                c6g4A0O.A2b(0);
                AbstractC22361AkM.A1N(c6g4A0O, false);
                C29X c29xA0P2 = AbstractC22362AkN.A0P(null, 10.0d, 0);
                C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s6AgU4);
                if (c24793BlW.A03 != null) {
                    FbUserSession fbUserSession2 = c24793BlW.A02;
                    C36571hz c36571hz = (C36571hz) AbstractC29061Hl.A06(fbUserSession2, 16670);
                    C53292Zf c53292Zf = AbstractC53282Ze.A06;
                    C24750yX.A0D(c53292Zf);
                    C51332Ox c51332OxA0I = c36571hz.A0I(c24793BlW.A03, true);
                    MigColorScheme migColorScheme2 = c24793BlW.A04;
                    EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
                    c2h4A0V4.A00(new C53312Zh(fbUserSession2, null, c53292Zf, enumC53302Zg, enumC53302Zg, migColorScheme2, c51332OxA0I, null, null, null));
                }
                long jA03 = AbstractC165617oR.A03();
                C29X c29xA0T = AbstractC22360AkL.A0T(null, 0, jA03);
                C41681s6 c41681s62 = c2h4A0V4.A00;
                C2H4 c2h4A0V5 = AbstractC165627oS.A0V(c41681s62);
                String str6 = c24793BlW.A07;
                C29T c29t2 = C29T.A03;
                C29V c29v = C29V.A09;
                MigColorScheme migColorScheme3 = c24793BlW.A04;
                TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
                Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
                InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A03;
                EnumC49722Gy enumC49722Gy = EnumC49722Gy.A04;
                c2h4A0V5.A00(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, c29t2, migColorScheme3, null, str6, null, null, 1.0f, Float.MAX_VALUE, Integer.MAX_VALUE, true, false, true, false, false, false, false));
                AbstractC165627oS.A1I(new C2H1(alignment, truncateAt, interfaceC90634Ku, null, null, null, enumC49722Gy, c29v, null, C29T.A02, migColorScheme3, null, c24793BlW.A06, null, null, 1.0f, Float.MAX_VALUE, 2, true, false, true, false, false, false, false), c41681s62, c2h4A0V5, c2h4A0V4, c29xA0T);
                C6G3 c6g3A0Q = AbstractC22359AkK.A0Q(C2H5.A0W(c41681s6AgU4, c2h4A0V4, c29xA0P2), c29xA013, c6g4A0O);
                Integer num4 = C0RG.A1O;
                C29X c29xA00 = C61682qx.A00(null, num4, 0, jA03);
                C41681s6 c41681s6AgU5 = c479229a2.AgU();
                C2H4 c2h4A0V6 = AbstractC165627oS.A0V(c41681s6AgU5);
                if (AbstractC165627oS.A1Y(c2jgA00)) {
                    c2h4A0V6.A00(c6g3A0Q);
                } else {
                    try {
                        C44301x5 c44301x5 = new C44301x5();
                        C41681s6 c41681s63 = c2h4A0V6.A00;
                        c6g3A0Q.measure(c41681s63, View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0), c44301x5, false);
                        AbstractC22355AkG.A1K(c41681s63, c2h4A0V6, AbstractC165637oT.A0O(null, num4, c44301x5.A00, 0));
                    } catch (IllegalStateException e) {
                        C18960nH.A0H(AbstractC165597oP.A00(348), "Encountered exception while attempting to render in-app notif", e);
                        c24793BlW.A05.Bet("notif_processing", AbstractC10760Rg.A1C("[In-app] Failed to update notification onDismiss -- encountered IllegalStateException, ", e));
                        c24793BlW.A09.invoke();
                    }
                }
                return C2H5.A0Z(c41681s6AgU5, c2h4A0V6, c29xA00);
            case 15:
                String str7 = (String) obj;
                C23J c23j = (C23J) obj2;
                ?? A0V = C24750yX.A0V(str7, c23j);
                QRScannerFragment qRScannerFragment = (QRScannerFragment) this.A00;
                FbUserSession fbUserSession3 = qRScannerFragment.A00;
                if (fbUserSession3 == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                Context contextRequireContext = qRScannerFragment.requireContext();
                Integer num5 = C0RG.A00;
                Map map = qRScannerFragment.A02;
                C22415AlF c22415AlFA00 = C22415AlF.A00(qRScannerFragment, 38);
                C24750yX.A0G(num5, 3);
                if (!AbstractC22359AkK.A1U(c23j)) {
                    Object objA01 = C272118f.A01(67682);
                    AbstractC22353AkE.A1C((C22G) objA01, c23j, A0V);
                    C03L c03lA0y = AbstractC22352AkD.A0y("^(000201)");
                    C03L c03lA0y2 = AbstractC22352AkD.A0y("(6304[0-9A-Za-z]{4})$");
                    C03L c03lA0y3 = AbstractC22352AkD.A0y("(5802VN)+");
                    C03L c03lA0y4 = AbstractC22352AkD.A0y("(5303704)+");
                    if (!c03lA0y.A07(str7) || !c03lA0y2.A07(str7) || !c03lA0y3.A07(str7) || !c03lA0y4.A07(str7)) {
                        if (objA01 == null) {
                            objA01 = C272118f.A01(67682);
                        }
                        AbstractC22353AkE.A1C((C22G) objA01, c23j, false);
                    } else {
                        if (map == null || (strA0c = AnonymousClass001.A0c("page_id", map)) == null || (lValueOf = Long.valueOf((j = Long.parseLong(strA0c)))) == null) {
                            throw C18N.A0j();
                        }
                        Map mapA0y = AbstractC93754aD.A0y("provider_id", String.valueOf(j), C18N.A17("qr_string", str7));
                        C29408Ds9 c29408Ds9 = C29408Ds9.A00;
                        C29894E0n c29894E0n = C29894E0n.A00;
                        AbstractC22360AkL.A1P(c29408Ds9, c29894E0n);
                        if (!CQM.A00) {
                            CQM.A00 = A0V;
                            LAo lAoA00 = AbstractC44889LAi.A00(contextRequireContext, fbUserSession3);
                            DialogC37896Hzm dialogC37896Hzm = new DialogC37896Hzm(contextRequireContext, AbstractC93754aD.A0Y(contextRequireContext).Ajy());
                            dialogC37896Hzm.A04(contextRequireContext.getString(2132023201));
                            dialogC37896Hzm.show();
                            lAoA00.A01().A00(new C34594Gc5(c22415AlFA00, 2));
                            HashMap mapA0w = AnonymousClass001.A0w();
                            HashMap mapA0w2 = AnonymousClass001.A0w();
                            BitSet bitSetA1D = AbstractC93734aB.A1D(A0V == true ? 1 : 0);
                            mapA0w.put("action_type", "app_switch_from_scan_to_pay");
                            bitSetA1D.set(0);
                            if (!mapA0y.isEmpty()) {
                                mapA0w.put("extra_data", mapA0y);
                            }
                            mapA0w.put("target_id", lValueOf);
                            mapA0w.put("entry_point", "qr_scan_icon");
                            C42740KJn c42740KJn = new C42740KJn(2, c29894E0n, dialogC37896Hzm, c29408Ds9);
                            if (bitSetA1D.nextClearBit(0) < A0V) {
                                throw AnonymousClass001.A0P("Missing Required Props");
                            }
                            AbstractC165637oT.A0s(c42740KJn, AbstractC76793hO.A00(60), mapA0w, mapA0w2).A00(contextRequireContext, lAoA00);
                        }
                    }
                }
                return C0Es.A00;
            case 16:
                C120955my c120955my = (C120955my) obj;
                C0BU c0bu = (C0BU) obj2;
                C24750yX.A0I(c120955my, c0bu);
                int i5 = c0bu.A00;
                InterfaceC30048E6l interfaceC30048E6l = (InterfaceC30048E6l) c0bu.A01;
                C34841eo c34841eoA0e = AbstractC22358AkJ.A0e();
                Bs5 bs5 = (Bs5) this.A00;
                boolean zA03 = c34841eoA0e.A03(bs5.A00);
                if (interfaceC30048E6l instanceof BVv) {
                    C23953BSq c23953BSq = bs5.A02;
                    CLL cll = (CLL) c23953BSq.A00;
                    BVv bVv = (BVv) interfaceC30048E6l;
                    return Bs5.A06(null, c120955my, bs5, interfaceC30048E6l, null, cll, bVv.A02, bVv.A04, bVv.A03, bVv.A05, bVv.A06, Bs5.A05(interfaceC30048E6l, cll.f1142id), i5, ((BSb) c23953BSq.A01).A04.size(), zA03);
                }
                if (!(interfaceC30048E6l instanceof C23976BVw)) {
                    return null;
                }
                C23953BSq c23953BSq2 = bs5.A02;
                CLL cll2 = (CLL) c23953BSq2.A00;
                C23976BVw c23976BVw = (C23976BVw) interfaceC30048E6l;
                return Bs5.A06(c23976BVw.A00, c120955my, bs5, interfaceC30048E6l, c23976BVw.A01, cll2, c23976BVw.A03, c23976BVw.A05, c23976BVw.A04, c23976BVw.A06, c23976BVw.A07, Bs5.A05(interfaceC30048E6l, cll2.f1142id), i5, ((BSb) c23953BSq2.A01).A04.size(), zA03);
            case 17:
                C200949g7 c200949g7 = (C200949g7) obj;
                int iA06 = AbstractC22360AkL.A06(obj2, c200949g7);
                if (c200949g7.A00().isAvatarType) {
                    ((A24) C273418w.A0D(((D3Z) this.A00).A05)).A01(C9WX.A00);
                }
                InterfaceC30119E9f interfaceC30119E9f = ((D3Z) this.A00).A02;
                if (interfaceC30119E9f != null) {
                    interfaceC30119E9f.CLV(c200949g7, iA06);
                }
                return C0Es.A00;
            case 18:
                View view5 = (View) obj;
                String str8 = (String) obj2;
                C24750yX.A0I(view5, str8);
                C25711C6i c25711C6i = (C25711C6i) this.A00;
                String str9 = c25711C6i.A00;
                if (str9 == null) {
                    str2 = "sessionId";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                C62112rg c62112rgA0A = C18O.A0A((InterfaceC12540aG) C272118f.A01(16518), "messenger_privacy_checkup_action");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(TraceFieldType.AdhocEventName, AbstractC26476CeB.A00(C0RG.A01));
                    AbstractC93734aB.A1L(c62112rgA0A, str9);
                    c62112rgA0A.A7f("service_type", str8);
                    c62112rgA0A.A5g("completion_rate", null);
                    c62112rgA0A.A7u("recommended_services", null);
                    c62112rgA0A.A7u("completed_services", null);
                    c62112rgA0A.Beo();
                }
                int iHashCode = str8.hashCode();
                if (iHashCode != -1677456093) {
                    if (iHashCode != -958726582) {
                        if (iHashCode == -496490915 && str8.equals(AbstractC56223RyW.A00(43))) {
                            ((C27419Cuk) AbstractC272018e.A05(81925)).A00(view5);
                        }
                    } else if (str8.equals("change_password")) {
                        C25711C6i.A01(c25711C6i, "password_change");
                    }
                } else if (str8.equals("update_contact_info")) {
                    C25711C6i.A01(c25711C6i, AbstractC36434HSp.A00(295));
                    C27798D4t c27798D4t = (C27798D4t) C273418w.A0D(c25711C6i.A03);
                    String str10 = ((FbUserSessionImpl) c25711C6i.A02).A00;
                    long jA00 = C273418w.A00(c25711C6i.A04);
                    C28061Ce c28061CeA03 = C28061Ce.A01.A03(C27798D4t.A01, str10);
                    C48c c48cA0A = C273418w.A0A(c27798D4t.A00);
                    c48cA0A.CkB(c28061CeA03, jA00);
                    c48cA0A.commit();
                }
                return C0Es.A00;
            case 19:
                InterfaceC10960Sg interfaceC10960Sg = (InterfaceC10960Sg) obj;
                if (AbstractC22355AkG.A02(obj2) == 2 && interfaceC10960Sg.BEM()) {
                    interfaceC10960Sg.DB8();
                } else {
                    B47 b47 = (B47) this.A00;
                    C0WF c0wf = ((C23134Axl) b47.A04.getValue()).A04;
                    boolean zAEi = interfaceC10960Sg.AEi(b47);
                    C11000Sk c11000Sk = (C11000Sk) interfaceC10960Sg;
                    Object objA0G = C11000Sk.A0G(c11000Sk);
                    if (zAEi || objA0G == C10950Sf.A00) {
                        objA0G = new C22590Ao9(b47, 31);
                        C11000Sk.A0n(c11000Sk, objA0G);
                    }
                    Function0 function02 = (Function0) objA0G;
                    String str11 = b47.A01;
                    if (str11 == null) {
                        str2 = "title";
                        C24750yX.A0O(str2);
                        throw C0RU.createAndThrow();
                    }
                    AbstractC57569Sr3.A00(interfaceC10960Sg, str11, function02, c0wf, 0);
                }
                return C0Es.A00;
            case 20:
                C120955my c120955my2 = (C120955my) obj;
                MsgrQuicksnapAudience msgrQuicksnapAudience = (MsgrQuicksnapAudience) obj2;
                C24750yX.A0G(c120955my2, 0);
                C24122Bah c24122Bah = (C24122Bah) this.A00;
                String str12 = msgrQuicksnapAudience.A00;
                String str13 = msgrQuicksnapAudience.A01;
                C1CP c1cpA0Y = AbstractC22363AkO.A0Y(str12, msgrQuicksnapAudience.A02);
                if (str13 == null) {
                    str13 = "";
                }
                c1cpA0Y.A0v = str13;
                User user = new User(c1cpA0Y);
                MigColorScheme migColorScheme4 = c24122Bah.A00;
                C58H c58hA05 = C58G.A05(c120955my2.A00);
                C109815Cy c109815Cy = new C109815Cy(user.A04(), AbstractC480029j.A08(c120955my2, 2132027506), 0);
                C27650CzL c27650CzL = new C27650CzL();
                c27650CzL.A06(String.valueOf(user.A0a.displayName));
                c27650CzL.A01(c109815Cy);
                c27650CzL.A0A = AbstractC480029j.A08(c120955my2, 2132027507);
                c27650CzL.A03(migColorScheme4);
                InterfaceC163557ke interfaceC163557keA00 = c27650CzL.A00();
                C24750yX.A0C(interfaceC163557keA00);
                c58hA05.A2P(interfaceC163557keA00);
                return c58hA05.A2N();
            case 21:
                C24750yX.A0G(obj2, 1);
                ((C25248Bt1) this.A00).A01.invoke(obj2);
                c22603AoM = C29430DsV.A00;
                return new C2K7(c22603AoM);
            case 22:
                ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                function0 = ((C25068Bpx) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 23:
                float fA00 = C18N.A00(obj);
                float fA002 = C18N.A00(obj2);
                C25068Bpx c25068Bpx = (C25068Bpx) this.A00;
                c25068Bpx.A06.invoke(c25068Bpx.A02, c25068Bpx.A03, Float.valueOf(fA00), Float.valueOf(fA002));
                return C0Es.A00;
            case 24:
                C5P c5p = (C5P) obj;
                boolean zA1a = AbstractC22360AkL.A1a(obj2, c5p);
                MsgrQuicksnapAudiencePickerFragment msgrQuicksnapAudiencePickerFragment = (MsgrQuicksnapAudiencePickerFragment) this.A00;
                ((C23110AxH) msgrQuicksnapAudiencePickerFragment.A09.getValue()).A02(c5p, zA1a);
                InputMethodManager inputMethodManagerA07 = AbstractC22361AkM.A07(msgrQuicksnapAudiencePickerFragment.requireContext());
                LithoView lithoView = msgrQuicksnapAudiencePickerFragment.A00;
                if (lithoView == null) {
                    AbstractC22352AkD.A12();
                    throw C0RU.createAndThrow();
                }
                AbstractC22359AkK.A1A(lithoView, inputMethodManagerA07);
                return C0Es.A00;
            case 25:
                int iA01 = AnonymousClass001.A01(obj);
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList = (MsgrQuicksnapAudienceList) obj2;
                C24750yX.A0G(msgrQuicksnapAudienceList, 1);
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment = (MsgrQuicksnapComposerFragment) this.A00;
                if (((C23087Awt) msgrQuicksnapComposerFragment.A0O.getValue()).A07 || !(iA01 == 0 || msgrQuicksnapAudienceList.A04.isEmpty())) {
                    C51641Owo c51641Owo = msgrQuicksnapComposerFragment.A05;
                    if (c51641Owo != null) {
                        c51641Owo.A1X();
                    }
                } else {
                    D8H.A00(EnumC26020CNu.SELECT_FRIENDS, CNa.QUICKSNAP_CREATION_HOMEBASE, EnumC26021CNv.QUICKSNAP_TRAY, EnumC26015CNp.BUTTON, (D8H) C273418w.A0D(msgrQuicksnapComposerFragment.A0H));
                    if (iA01 == 0) {
                        msgrQuicksnapAudienceList = null;
                    }
                    C0VW.A00(null, new C23977BVx(msgrQuicksnapAudienceList), (C0VW) AbstractC22356AkH.A0X(msgrQuicksnapComposerFragment).A00);
                }
                return C0Es.A00;
            case 26:
                int iA012 = AnonymousClass001.A01(obj);
                MsgrQuicksnapAudienceList msgrQuicksnapAudienceList2 = (MsgrQuicksnapAudienceList) obj2;
                C24750yX.A0G(msgrQuicksnapAudienceList2, 1);
                MsgrQuicksnapComposerFragment msgrQuicksnapComposerFragment2 = (MsgrQuicksnapComposerFragment) this.A00;
                msgrQuicksnapComposerFragment2.A06 = msgrQuicksnapAudienceList2;
                String str14 = msgrQuicksnapAudienceList2.A02;
                Integer num6 = C0RG.A00;
                if (C24750yX.areEqual(str14, AbstractC26484CeJ.A00(num6))) {
                    BetterTextView betterTextView = msgrQuicksnapComposerFragment2.A09;
                    if (betterTextView != null) {
                        betterTextView.setVisibility(0);
                        betterTextView.setText(msgrQuicksnapComposerFragment2.getString(2132027505));
                        betterTextView.setTextSize(20.0f);
                        betterTextView.setTypeface(null, 1);
                    }
                    AbstractC93754aD.A17(msgrQuicksnapComposerFragment2.A07);
                    BetterTextView betterTextView2 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView2 != null) {
                        betterTextView2.setVisibility(0);
                    }
                    BetterTextView betterTextView3 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView3 != null) {
                        betterTextView3.setText(msgrQuicksnapComposerFragment2.getString(2132027504));
                    }
                } else if (C24750yX.areEqual(msgrQuicksnapAudienceList2.A02, AbstractC26484CeJ.A00(C0RG.A01))) {
                    BetterTextView betterTextView4 = msgrQuicksnapComposerFragment2.A09;
                    if (betterTextView4 != null) {
                        betterTextView4.setVisibility(0);
                        betterTextView4.setText(msgrQuicksnapComposerFragment2.getString(2132027502));
                        betterTextView4.setTextSize(12.0f);
                        betterTextView4.setTypeface(null, 0);
                    }
                    FbFrameLayout fbFrameLayout = msgrQuicksnapComposerFragment2.A07;
                    if (fbFrameLayout != null) {
                        fbFrameLayout.setVisibility(8);
                    }
                    BetterTextView betterTextView5 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView5 != null) {
                        betterTextView5.setVisibility(8);
                    }
                } else {
                    AbstractC93754aD.A17(msgrQuicksnapComposerFragment2.A09);
                    FbFrameLayout fbFrameLayout2 = msgrQuicksnapComposerFragment2.A07;
                    if (fbFrameLayout2 != null) {
                        fbFrameLayout2.setVisibility(0);
                    }
                    String string = msgrQuicksnapAudienceList2.A03;
                    if (AbstractC18130li.A0Q(string)) {
                        List list3 = msgrQuicksnapAudienceList2.A04;
                        int size = list3.size();
                        if (size != 0) {
                            if (size == 1) {
                                i2 = 2132027495;
                                objArr = new Object[]{((MsgrQuicksnapAudience) list3.get(0)).A01};
                            } else if (size == 2) {
                                i2 = 2132027498;
                                objArr = new Object[]{AbstractC22355AkG.A0u(list3, 0), AbstractC22355AkG.A0u(list3, 1)};
                            } else if (size != 3) {
                                C06D.A04(C18O.A1U(list3.size(), 2));
                                string = msgrQuicksnapComposerFragment2.getString(2132027496, AbstractC22355AkG.A0u(list3, 0), AbstractC22355AkG.A0u(list3, 1));
                                C24750yX.A0F(string);
                            } else {
                                i2 = 2132027497;
                                objArr = new Object[]{AbstractC22355AkG.A0u(list3, 0), AbstractC22355AkG.A0u(list3, 1), AbstractC22355AkG.A0u(list3, 2)};
                            }
                            string = msgrQuicksnapComposerFragment2.getString(i2, objArr);
                        } else {
                            string = msgrQuicksnapComposerFragment2.getString(2132027484);
                        }
                        C24750yX.A0C(string);
                    }
                    FbFrameLayout fbFrameLayout3 = msgrQuicksnapComposerFragment2.A07;
                    if (fbFrameLayout3 != null && (lithoViewA0R = AbstractC22352AkD.A0R(fbFrameLayout3, R.id._name_removed__res_0x7f0b0ef3)) != null) {
                        MigColorScheme migColorSchemeA0d2 = AbstractC22352AkD.A0d(msgrQuicksnapComposerFragment2.A0M);
                        String strA0q = AbstractC22356AkH.A0q(msgrQuicksnapComposerFragment2, string, 2132027495);
                        C24750yX.A0C(strA0q);
                        EnumC34131dQ enumC34131dQ = EnumC34131dQ.A1u;
                        C22603AoM c22603AoM2 = new C22603AoM(msgrQuicksnapComposerFragment2, 16);
                        C29Y c29y5 = C29X.A02;
                        long jDoubleToRawLongBits = Double.doubleToRawLongBits(26.0d);
                        lithoViewA0R.A11(new C25081BqA(null, enumC34131dQ, C61682qx.A00(C61682qx.A00(null, C0RG.A0C, 0, jDoubleToRawLongBits), C0RG.A0G, 0, jDoubleToRawLongBits), migColorSchemeA0d2, num6, num6, strA0q, c22603AoM2, 1));
                    }
                    int size2 = msgrQuicksnapAudienceList2.A04.size();
                    BetterTextView betterTextView6 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView6 != null) {
                        betterTextView6.setVisibility(0);
                    }
                    BetterTextView betterTextView7 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView7 != null) {
                        betterTextView7.setText(size2 == 0 ? msgrQuicksnapComposerFragment2.getString(2132027510) : AbstractC22360AkL.A0r(AbstractC93744aC.A05(msgrQuicksnapComposerFragment2), size2, R.plurals._name_removed__res_0x7f12008c));
                    }
                    BetterTextView betterTextView8 = msgrQuicksnapComposerFragment2.A0A;
                    if (betterTextView8 != null) {
                        DFH.A02(betterTextView8, msgrQuicksnapComposerFragment2, 110);
                    }
                }
                View view6 = msgrQuicksnapComposerFragment2.mView;
                if (view6 != null && (viewFindViewById = view6.findViewById(R.id._name_removed__res_0x7f0b0423)) != null) {
                    int dimensionPixelSize = AbstractC93744aC.A05(msgrQuicksnapComposerFragment2).getDimensionPixelSize(2132344911);
                    int color = (((C23087Awt) msgrQuicksnapComposerFragment2.A0O.getValue()).A07 || iA012 != 0) ? -1 : viewFindViewById.getContext().getColor(C01872._name_removed__res_0x7f1800e2);
                    Drawable background = viewFindViewById.getBackground();
                    C24750yX.A0K(background, AbstractC36434HSp.A00(1));
                    ((GradientDrawable) background).setStroke(dimensionPixelSize, color);
                }
                return C0Es.A00;
            case 27:
                CEN cen = (CEN) obj2;
                C24750yX.A0G(cen, 1);
                Path path = ((C25274Btb) this.A00).A00;
                if (path != null) {
                    cen.A00 = path;
                    cen.invalidate();
                }
                i = 21;
                abstractC36482HUz = cen;
                c22603AoM = new C22603AoM(abstractC36482HUz, i);
                return new C2K7(c22603AoM);
            case 28:
                C120955my c120955my3 = (C120955my) obj;
                C23923BRa c23923BRa = (C23923BRa) obj2;
                C24750yX.A0I(c120955my3, c23923BRa);
                C24537BhO c24537BhO = (C24537BhO) this.A00;
                FbUserSession fbUserSession4 = c24537BhO.A00;
                return AbstractC26487CeM.A00(fbUserSession4, new C24996Bon(fbUserSession4, c23923BRa, c24537BhO.A01, c24537BhO.A02, c24537BhO.A03), c120955my3.A00, c23923BRa);
            case 29:
                AbstractC36482HUz abstractC36482HUz2 = (AbstractC36482HUz) obj2;
                C24750yX.A0G(abstractC36482HUz2, 1);
                C25277Bte c25277Bte = (C25277Bte) this.A00;
                abstractC36482HUz2.A0T(c25277Bte.A00, c25277Bte.A01, c25277Bte.A02, c25277Bte.A03, c25277Bte.A04, c25277Bte.A05, c25277Bte.A06);
                i = 38;
                abstractC36482HUz = abstractC36482HUz2;
                c22603AoM = new C22603AoM(abstractC36482HUz, i);
                return new C2K7(c22603AoM);
            case 30:
                C190448xy c190448xy = ((C98L) this.A00).A00.A00;
                C53F c53f = C190448xy.A0T;
                C176128Kb.A06((C176128Kb) c190448xy.A0P.getValue());
                return C0Es.A00;
            case 31:
                Boolean bool = (Boolean) obj2;
                boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
                C8GI c8gi = (C8GI) this.A00;
                if (!((C8HT) c8gi.A0Q.A00.get()).A02 && !zBooleanValue && C8J7.A05(C8GI.A08(c8gi), true)) {
                    C8GI.A08(c8gi).A0A(C0RG.A00);
                }
                return C0Es.A00;
            case 32:
                Number number4 = (Number) obj2;
                C8GI c8gi2 = (C8GI) this.A00;
                if (c8gi2.A00 != 1) {
                    int iIntValue = number4 != null ? number4.intValue() : 0;
                    c8gi2.A00 = iIntValue;
                } else {
                    if (number4 == null || number4.intValue() != 1) {
                        c8gi2.A05 = false;
                        if (number4 != null) {
                        }
                        c8gi2.A00 = iIntValue;
                    }
                    c8gi2.A00 = iIntValue;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C8GI c8gi3 = (C8GI) this.A00;
                C8KV c8kvA06 = C8GI.A06(c8gi3);
                c8kvA06.A0L = C8GI.A0H(c8gi3);
                c8gi3.A0a(new C8KW(c8kvA06));
                return C0Es.A00;
            case 34:
                ((C174278Bu) ((C176178Kg) this.A00).A0C.A00.get()).A00.markerPoint(887558797, "button_updated");
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                throw AnonymousClass001.A0R("getLastViewState");
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                throw AnonymousClass001.A0R("getLastViewState");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                throw AnonymousClass001.A0R("getLastViewState");
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                throw AnonymousClass001.A0R("getLastViewState");
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                Number number5 = (Number) obj2;
                if (number5 != null && number5.intValue() == 4) {
                    C197359Ri c197359Ri = (C197359Ri) this.A00;
                    ((C8IH) AbstractC29061Hl.A04(c197359Ri.A00, c197359Ri.A01, 66482)).A00 = null;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0I(obj, obj2);
                ((C2JG) this.A00).A03(C18N.A17(obj, obj2));
                return C0Es.A00;
            case 44:
                C209649yE c209649yE = (C209649yE) this.A00;
                boolean zA1a2 = AbstractC22358AkJ.A1a((Boolean) obj2);
                if (c209649yE.A01 != zA1a2) {
                    c209649yE.A01 = zA1a2;
                    function0 = c209649yE.A0B;
                    function0.invoke();
                }
                return C0Es.A00;
            case 46:
                C176308Kz.A03((C176308Kz) this.A00);
                return C0Es.A00;
            case 47:
                ThreadKey threadKey = (ThreadKey) obj2;
                if (threadKey != null) {
                    C176308Kz c176308Kz = (C176308Kz) this.A00;
                    C273418w.A0G(c176308Kz.A02);
                    FbUserSession fbUserSession5 = c176308Kz.A01;
                    C24750yX.A0G(fbUserSession5, 1);
                    ListenableFuture listenableFutureA0f = C18N.A0f();
                    if (ThreadKey.A0Y(threadKey)) {
                        C1XD c1xd = (C1XD) C1C7.A05(fbUserSession5, 81934);
                        long j2 = threadKey.A01;
                        C22388Ako c22388AkoA00 = C22388Ako.A00(listenableFutureA0f, 95);
                        InterfaceExecutorC879147r interfaceExecutorC879147rARm2 = c1xd.mMailboxApiHandleMetaProvider.ARm(0);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rARm2, c22388AkoA00);
                        C18P.A1A(mailboxFutureImplA06, interfaceExecutorC879147rARm2, new C59118TiV(c1xd, mailboxFutureImplA06, 1, j2), false);
                    } else {
                        listenableFutureA0f = C1E6.A09(RegularImmutableSet.A05);
                        C24750yX.A0C(listenableFutureA0f);
                    }
                    C1E6.A0E(new C191138zB(c176308Kz, 6), listenableFutureA0f, C273418w.A0E(c176308Kz.A0D));
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C197349Rh.A00((C197349Rh) this.A00);
                return C0Es.A00;
            case 49:
                C31774Et9 c31774Et9 = (C31774Et9) obj;
                Map map2 = (Map) obj2;
                C24750yX.A0G(map2, 1);
                if (c31774Et9 == null) {
                    c31774Et9 = new C31774Et9(null, null, null, null, null, null, null, null, null, DataXConnectionTransportProvider.MAX_BYTES_PER_DATAX_BUFFER, false, false, false, false, false, false);
                }
                F33 f33 = (F33) this.A00;
                HRK c31773Et8 = (HRK) map2.get(((F3B) f33.A0G.getValue()).A00);
                if (c31773Et8 == null) {
                    c31773Et8 = new C31773Et8(null, null, null, null, null, null, null, null, null, null, null, null, null, C05A.A0E(), 0, 0, 0, false, false, false, false, false, false, false, false, false, false, false, false, false);
                }
                HPI c31776EtB = (HPI) map2.get(((C35271GpE) f33.A0H.getValue()).A00);
                if (c31776EtB == null) {
                    c31776EtB = new C31776EtB(false, null);
                }
                InterfaceC36379HQe c9i2 = (InterfaceC36379HQe) map2.get(((C9RT) f33.A0I.getValue()).A02);
                if (c9i2 == null) {
                    c9i2 = new C9I2(null, null, null, 15, false, false);
                }
                return C31774Et9.A00(c31774Et9, c31773Et8, c31776EtB, c9i2, null, 2047, false, false, false);
        }
    }
}
