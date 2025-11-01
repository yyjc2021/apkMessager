package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.composer.mediaclips.avataraudiomessages.msys.data.AvatarAudioMessagePose;
import com.facebook.messaging.composer.triggers.mentions.plugins.core.composertextwatcher.MentionsTextWatcherImplementation;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.customthreads.name.dialog.ThreadNameSettingDialogFragment;
import com.facebook.messaging.cutover.plugins.secretconversations.legacyopenthreadbanner.SecretConversationLegacyOpenThreadBannerImplementation;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.omnipicker.datamodel.M4OmnipickerParam;
import com.facebook.msys.mca.MailboxCallback;
import com.facebook.xapp.messaging.capability.vector.Capabilities;
import com.mapbox.mapboxsdk.C0424R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AmF */
/* loaded from: classes6.dex */
public final class C22475AmF extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f940$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22475AmF(Object obj, int i) {
        super(0);
        this.f940$t = i;
        this.A00 = obj;
    }

    public static Object A00(C22475AmF c22475AmF) {
        C27859DAp c27859DAp = (C27859DAp) c22475AmF.A00;
        C1738789y c1738789yA07 = c27859DAp.A07();
        long j = c27859DAp.A0G.A01;
        Object objA0D = C273418w.A0D(c1738789yA07.A05);
        C273418w c273418wA00 = C27791Ba.A00(C18N.A0D(), 65901);
        C29705Dwy c29705Dwy = new C29705Dwy(j, objA0D, 7);
        C22660ApM c22660ApMA00 = C22660ApM.A00(c273418wA00, objA0D, 22);
        C479529d c479529d = new C479529d();
        c29705Dwy.invoke(new C22388Ako((Function1) new C29728DxL(4, c479529d, c479529d, new ECa(c22660ApMA00, 40), false), 146));
        return c479529d.A00;
    }

    public static Object A01(C22475AmF c22475AmF) {
        C0WC c0wc;
        E6P e6p;
        C0WC c0wc2;
        Object obj;
        C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(c22475AmF.A00);
        C0WF c0wf = c23151Ay3A0Y.A06;
        Object value = c0wf.getValue();
        if (value instanceof BVD) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3A0Y.A01;
            thirdPartyAppsSettingsRepository.A09 = null;
            thirdPartyAppsSettingsRepository.A05 = new BTL((Object) null, (String) null, 3, true);
            thirdPartyAppsSettingsRepository.A0B = null;
            thirdPartyAppsSettingsRepository.A06 = CJN.A03;
            c23151Ay3A0Y.A03.DG3(C28083DLd.A00);
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = c23151Ay3A0Y.A01;
            ((C23K) C273418w.A0D(thirdPartyAppsSettingsRepository2.A04)).A01(thirdPartyAppsSettingsRepository2.A08);
        } else {
            if (!(value instanceof C28089DLj)) {
                if (value instanceof BVA) {
                    Object value2 = c0wf.getValue();
                    C24750yX.A0K(value2, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.AppManagementScreen");
                    BVA bva = (BVA) value2;
                    if (c23151Ay3A0Y.A02 == C0RG.A0C) {
                        c0wc2 = c23151Ay3A0Y.A03;
                        obj = C28085DLf.A00;
                    } else if (bva.A02) {
                        c0wc2 = c23151Ay3A0Y.A04;
                        obj = C28089DLj.A00;
                    }
                } else if (value instanceof BV9) {
                    Object value3 = c0wf.getValue();
                    C24750yX.A0K(value3, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.ChatFolderManagementScreen");
                    if (((BV9) value3).A01) {
                        C23151Ay3.A01(c23151Ay3A0Y, true);
                    }
                } else {
                    if (value instanceof BVB) {
                        Object value4 = c0wf.getValue();
                        C24750yX.A0K(value4, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.UsernameConfirmationScreen");
                        c0wc = c23151Ay3A0Y.A04;
                        e6p = ((BVB) value4).A00;
                    } else if (value instanceof BVC) {
                        Object value5 = c0wf.getValue();
                        C24750yX.A0K(value5, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.UsernameSetupScreen");
                        c0wc = c23151Ay3A0Y.A04;
                        e6p = ((BVC) value5).A01;
                    }
                    c0wc.DG3(e6p);
                }
                C23151Ay3.A00(c23151Ay3A0Y);
            } else if (c23151Ay3A0Y.A02 == C0RG.A01) {
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository3 = c23151Ay3A0Y.A01;
                thirdPartyAppsSettingsRepository3.A09 = null;
                thirdPartyAppsSettingsRepository3.A05 = new BTL((Object) null, (String) null, 3, true);
                thirdPartyAppsSettingsRepository3.A0B = null;
                thirdPartyAppsSettingsRepository3.A06 = CJN.A03;
                c0wc2 = c23151Ay3A0Y.A03;
                obj = C28085DLf.A00;
            } else {
                c23151Ay3A0Y.A04.DG3(new BVD(CJN.A03, "", 0, AbstractC22359AkK.A1b(c23151Ay3A0Y.A01.A0F), false, true));
            }
            c0wc2.DG3(obj);
        }
        return C0Es.A00;
    }

    public static Object A02(C22475AmF c22475AmF) {
        D8X d8x = (D8X) c22475AmF.A00;
        Iterator itA12 = AnonymousClass001.A12(d8x.A04.A09);
        while (itA12.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA12);
            AbstractC1286864n.A02(((CSM) entryA13.getValue()).A00);
            C6F9 c6f9 = ((CSM) entryA13.getValue()).A01;
            if (c6f9 != null) {
                c6f9.A0D = C6F9.A0F;
            }
        }
        d8x.A07.CwR(null);
        C209609xw c209609xw = d8x.A01;
        DLU dlu = d8x.A03;
        C24750yX.A0G(dlu, 0);
        c209609xw.A05.remove(dlu);
        Iterator it = d8x.A08.iterator();
        while (it.hasNext()) {
            d8x.A06.removeView((View) it.next());
        }
        return C0Es.A00;
    }

    public static Object A03(C22475AmF c22475AmF) {
        C23344B4p c23344B4p = (C23344B4p) c22475AmF.A00;
        c23344B4p.A0A.getValue();
        Context contextRequireContext = c23344B4p.requireContext();
        AbstractC272018e.A05(99862);
        HRX hrx = (HRX) AbstractC272018e.A05(99865);
        GLM glmA02 = GRU.A02(FLD.A0A);
        glmA02.A02(2132023415);
        glmA02.A01(2132023413);
        glmA02.A0V = true;
        glmA02.A0L = true;
        glmA02.A06 = 1;
        GLM.A00(glmA02, ECE.A00(642));
        AbstractC22359AkK.A16(contextRequireContext, hrx.B3A(contextRequireContext, new M4OmnipickerParam(glmA02), C18N.A0c()));
        return C0Es.A00;
    }

    public static Object A04(C22475AmF c22475AmF) {
        C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(c22475AmF.A00);
        C273418w c273418wA00 = C273518x.A00(68049);
        C0WF c0wf = c23151Ay3A0Y.A06;
        if (c0wf.getValue() instanceof BVB) {
            Object value = c0wf.getValue();
            C24750yX.A0K(value, "null cannot be cast to non-null type com.facebook.messaging.cuckoo.thirdpartychats.mvvm.viewmodel.UsernameConfirmationScreen");
            BVB bvb = (BVB) value;
            C0WC c0wc = c23151Ay3A0Y.A04;
            String str = bvb.A01;
            boolean z = bvb.A02;
            E6P e6p = bvb.A00;
            AbstractC93754aD.A1K(str, e6p);
            c0wc.DG3(new BVB(e6p, str, z, true));
            AbstractC42681u7.A02(null, null, new C22938AuA(c23151Ay3A0Y, bvb, c273418wA00, (InterfaceC09350Kg) null, 40), ViewModelKt.getViewModelScope(c23151Ay3A0Y), 3);
        }
        return C0Es.A00;
    }

    public static Object A05(C22475AmF c22475AmF, int i) {
        switch (i) {
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                SecretConversationLegacyOpenThreadBannerImplementation secretConversationLegacyOpenThreadBannerImplementation = (SecretConversationLegacyOpenThreadBannerImplementation) c22475AmF.A00;
                boolean zA1X = C18N.A1X(C1CO.A08(), 36324758920910724L);
                Resources resources = secretConversationLegacyOpenThreadBannerImplementation.A01.getResources();
                return zA1X ? resources.getString(2132032714) : AbstractC93744aC.A0l(resources, secretConversationLegacyOpenThreadBannerImplementation.A06.A0E, 2132032713);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return ((SecretConversationLegacyOpenThreadBannerImplementation) c22475AmF.A00).A01.getResources().getString(2132032719);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return ((SecretConversationLegacyOpenThreadBannerImplementation) c22475AmF.A00).A01.getResources().getString(2132032715);
            case 44:
                C30431EMu c30431EMu = (C30431EMu) c22475AmF.A00;
                C30436EMz c30436EMz = new C30436EMz(c30431EMu);
                AbstractC272018e.A05(99361);
                return new C30434EMx(c30431EMu.A00, c30431EMu.A03, c30436EMz, c30431EMu.A0I);
            case 45:
                return C18P.A0b(C1CO.A08(), 36326489792273530L);
            case 46:
                return C18P.A0b(C1CO.A08(), 2342169499006098555L);
            case 47:
                MailboxCallback mailboxCallback = (MailboxCallback) c22475AmF.A00;
                if (mailboxCallback != null) {
                    mailboxCallback.onCompletion(C18N.A0g());
                    break;
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                return A00(c22475AmF);
            case 49:
                AbstractC22352AkD.A1R(c22475AmF.A00);
                break;
            default:
                return AbstractC22360AkL.A0I(c22475AmF.A00);
        }
        return C0Es.A00;
    }

    public static C0K4 A06(Integer num, Object obj, int i) {
        return AnonymousClass016.A00(num, new C22475AmF(obj, i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void A07() {
        C0WC c0wc;
        C28085DLf c28085DLf;
        C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(this.A00);
        E6P e6p = (E6P) c23151Ay3A0Y.A06.getValue();
        if (!(e6p instanceof BVA) || ((BVA) e6p).A02) {
            return;
        }
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository = c23151Ay3A0Y.A01;
        LinkedHashMap linkedHashMapA04 = C05A.A04(thirdPartyAppsSettingsRepository.A0A);
        Set setKeySet = linkedHashMapA04.keySet();
        Set set = thirdPartyAppsSettingsRepository.A0B;
        if (set == null) {
            throw AnonymousClass001.A0O();
        }
        setKeySet.removeAll(set);
        Map mapA0A = C05A.A0A(linkedHashMapA04);
        if (mapA0A.isEmpty()) {
            ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = c23151Ay3A0Y.A01;
            if (!C24750yX.areEqual(thirdPartyAppsSettingsRepository2.A0A.keySet(), thirdPartyAppsSettingsRepository2.A0B)) {
                C29054DmG.A04(c23151Ay3A0Y, null, ViewModelKt.getViewModelScope(c23151Ay3A0Y), 22);
                return;
            } else if (c23151Ay3A0Y.A02 != C0RG.A0C) {
                C23151Ay3.A00(c23151Ay3A0Y);
                return;
            } else {
                C0WC c0wc2 = c23151Ay3A0Y.A03;
                c28085DLf = C28085DLf.A00;
                c0wc = c0wc2;
            }
        } else {
            C0WC c0wc3 = c23151Ay3A0Y.A03;
            BV8 bv8 = new BV8();
            bv8.A00 = mapA0A;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c28085DLf = bv8;
            c0wc = c0wc3;
        }
        c0wc.DG3(c28085DLf);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Long lA0j;
        Object objA01;
        String str;
        BVD bvd;
        String str2;
        C0WC c0wc;
        Object obj;
        BVD bvd2;
        String str3;
        BVG bvg;
        BR7 br7;
        ThreadKey threadKey;
        int i = this.f940$t;
        switch (i) {
            case 0:
                return Integer.valueOf(((HTD) AbstractC165617oR.A0o(this.A00)).A05());
            case 1:
                AbstractC22352AkD.A1S(this.A00);
                return C0Es.A00;
            case 2:
                return Long.valueOf(((C171717zs) this.A00).A02.now());
            case 3:
                C52886Pv8 c52886Pv8 = ((C196649Oj) this.A00).A05.A05;
                if (c52886Pv8 == null) {
                    C24750yX.A0O("cameraService");
                    throw C0RU.createAndThrow();
                }
                c52886Pv8.A00.disconnect();
                return C0Es.A00;
            case 4:
                return A02(this);
            case 5:
                return ((C209609xw) AbstractC165617oR.A0o(this.A00)).A00;
            case 6:
                return ((C209609xw) AbstractC165617oR.A0o(this.A00)).A01;
            case 7:
                return AbstractC22353AkE.A0q(C24750yX.areEqual(AbstractC22352AkD.A0n(this.A00), AvatarAudioMessagePose.A0D));
            case 8:
                throw AnonymousClass001.A0R("composerSurface");
            case 9:
                ((C181748gx) this.A00).A0D = null;
                return C0Es.A00;
            case 10:
                AbstractC22359AkK.A1Q(C273418w.A0A(((C30405ELp) this.A00).A06), C1DM.A0S);
                return C0Es.A00;
            case 11:
                return AbstractC22358AkJ.A0u(((MentionsTextWatcherImplementation) this.A00).A01, 49368);
            case 12:
            case 29:
                return this.A00;
            case 13:
            case 30:
                return AbstractC22353AkE.A0t(this.A00);
            case 14:
            case 31:
            default:
                return A05(this, i);
            case 15:
                C23151Ay3 c23151Ay3A0Y = AbstractC22359AkK.A0Y(this.A00);
                Object value = c23151Ay3A0Y.A06.getValue();
                if ((value instanceof BVD) && (bvd = (BVD) value) != null && !AbstractC22359AkK.A1b(c23151Ay3A0Y.A01.A0F) && (str2 = bvd.A02) != null && str2.length() != 0 && !bvd.A05) {
                    c0wc = c23151Ay3A0Y.A03;
                    obj = C28086DLg.A00;
                    c0wc.DG3(obj);
                }
                return C0Es.A00;
            case 16:
                A07();
                return C0Es.A00;
            case 17:
                C23151Ay3 c23151Ay3A0Y2 = AbstractC22359AkK.A0Y(this.A00);
                Object value2 = c23151Ay3A0Y2.A06.getValue();
                if (value2 instanceof BVB) {
                    C29046Dm8.A00(value2, c23151Ay3A0Y2, ViewModelKt.getViewModelScope(c23151Ay3A0Y2), 26);
                }
                return C0Es.A00;
            case 18:
                C23151Ay3 c23151Ay3A0Y3 = AbstractC22359AkK.A0Y(this.A00);
                E6P e6p = (E6P) c23151Ay3A0Y3.A06.getValue();
                if (e6p instanceof BVC) {
                    C0WC c0wc2 = c23151Ay3A0Y3.A04;
                    String str4 = c23151Ay3A0Y3.A01.A09;
                    if (str4 == null) {
                        str4 = "";
                    }
                    c0wc2.DG3(new BVB(e6p, str4, false, false));
                }
                return C0Es.A00;
            case 19:
                return A01(this);
            case 20:
                C23151Ay3 c23151Ay3A0Y4 = AbstractC22359AkK.A0Y(this.A00);
                Object value3 = c23151Ay3A0Y4.A06.getValue();
                if ((value3 instanceof BVD) && (bvd2 = (BVD) value3) != null && !AbstractC22359AkK.A1b(c23151Ay3A0Y4.A01.A0F) && (bvd2.A05 || (str3 = bvd2.A02) == null || str3.length() == 0)) {
                    c0wc = c23151Ay3A0Y4.A04;
                    obj = C28089DLj.A00;
                    c0wc.DG3(obj);
                }
                return C0Es.A00;
            case 21:
                C23151Ay3 c23151Ay3A0Y5 = AbstractC22359AkK.A0Y(this.A00);
                Object value4 = c23151Ay3A0Y5.A06.getValue();
                if (value4 instanceof BV9) {
                    AbstractC42681u7.A02(null, null, new C22938AuA(value4, c23151Ay3A0Y5, null, 41), ViewModelKt.getViewModelScope(c23151Ay3A0Y5), 3);
                }
                return C0Es.A00;
            case 22:
                return A04(this);
            case 23:
                C23151Ay3 c23151Ay3A0Y6 = AbstractC22359AkK.A0Y(this.A00);
                if ((c23151Ay3A0Y6.A06.getValue() instanceof BVD) && AbstractC22359AkK.A1b(c23151Ay3A0Y6.A01.A0F)) {
                    c0wc = c23151Ay3A0Y6.A03;
                    obj = C28087DLh.A00;
                    c0wc.DG3(obj);
                }
                return C0Es.A00;
            case 24:
                C6H c6h = (C6H) this.A00;
                return new C27971DGt((ThirdPartyAppsSettingsRepository) AbstractC29061Hl.A06(c6h.A04, 82339), c6h.A03);
            case 25:
                return A03(this);
            case 26:
                AbstractC22356AkH.A0S((C23344B4p) this.A00).A00();
                return C0Es.A00;
            case 27:
                C23142Axt c23142AxtA0S = AbstractC22356AkH.A0S((C23344B4p) this.A00);
                Object value5 = c23142AxtA0S.A09.getValue();
                if ((value5 instanceof BVG) && value5 != null) {
                    AbstractC42681u7.A02(null, null, new C22938AuA(value5, c23142AxtA0S, null, 43), ViewModelKt.getViewModelScope(c23142AxtA0S), 3);
                }
                return C0Es.A00;
            case 28:
                C23142Axt c23142AxtA0S2 = AbstractC22356AkH.A0S((C23344B4p) this.A00);
                Object value6 = c23142AxtA0S2.A09.getValue();
                if ((value6 instanceof BVG) && (bvg = (BVG) value6) != null && (br7 = bvg.A00) != null) {
                    int i2 = br7.A00;
                    ThreadSummary threadSummary = c23142AxtA0S2.A04;
                    if (threadSummary != null && (threadKey = threadSummary.A0i) != null) {
                        AbstractC42681u7.A02(null, null, new C29015DlB(c23142AxtA0S2, ((C112785Qg) C273418w.A0D(c23142AxtA0S2.A01)).A01(threadKey), null, i2, 0), ViewModelKt.getViewModelScope(c23142AxtA0S2), 3);
                    }
                }
                return C0Es.A00;
            case 32:
                C19p c19pA0L = AbstractC165627oS.A0L();
                C23344B4p c23344B4p = (C23344B4p) this.A00;
                Object objA06 = AbstractC29061Hl.A06(c19pA0L.A05(c23344B4p), 82331);
                long j = c23344B4p.A00;
                ThreadSummary threadSummary2 = c23344B4p.A03;
                C24750yX.A0G(objA06, 0);
                return AbstractC22362AkN.A08(C23142Axt.class, C18N.A10(), new C29714Dx7(1, j, objA06, threadSummary2));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                AnonymousClass001.A09().post(new RunnableC35967H9n((ThreadNameSettingDialogFragment) this.A00));
                return C0Es.A00;
            case 34:
                Bundle bundle = ((Fragment) this.A00).mArguments;
                if (bundle == null || (lA0j = AbstractC22356AkH.A0j(bundle, "current_normal_theme_id")) == null) {
                    throw AnonymousClass001.A0O();
                }
                return lA0j;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                Bundle bundle2 = ((Fragment) this.A00).mArguments;
                if (bundle2 == null || (objA01 = AbstractC08260Ek.A01(Capabilities.CREATOR, bundle2.getParcelable(ECE.A00(90)), Capabilities.class)) == null) {
                    throw AnonymousClass001.A0O();
                }
                return objA01;
            case 36:
                Bundle bundle3 = ((Fragment) this.A00).mArguments;
                if (bundle3 != null) {
                    Parcelable.Creator creator = ThreadKey.CREATOR;
                    C24750yX.A0D(creator);
                    Object objA012 = AbstractC08260Ek.A01(creator, bundle3.getParcelable("thread_key"), ThreadKey.class);
                    if (objA012 != null) {
                        return objA012;
                    }
                }
                throw AnonymousClass001.A0O();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                Bundle bundle4 = ((Fragment) this.A00).mArguments;
                if (bundle4 != null) {
                    Parcelable.Creator creator2 = ThreadSummary.CREATOR;
                    C24750yX.A0D(creator2);
                    Object objA013 = AbstractC08260Ek.A01(creator2, bundle4.getParcelable("thread_summary"), ThreadSummary.class);
                    if (objA013 != null) {
                        return objA013;
                    }
                }
                throw AnonymousClass001.A0O();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Bundle bundle5 = ((Fragment) this.A00).mArguments;
                if (bundle5 != null) {
                    return bundle5.getString("thread_view_session_id");
                }
                return null;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ThreadCustomization threadCustomization = ((C25185Brq) this.A00).A04;
                return Boolean.valueOf((threadCustomization == null || (str = threadCustomization.A01) == null) ? false : AbstractC22353AkE.A1Z(str));
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                return AbstractC22353AkE.A0q(((C25185Brq) this.A00).A01.isSet());
        }
    }
}
