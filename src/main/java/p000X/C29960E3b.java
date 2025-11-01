package p000X;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.nux.UgcCreationImageUploadNuxBottomSheetFragment;
import com.facebook.messaging.aibot.nux.UgcCreationNuxBottomSheetFragment;
import com.facebook.messaging.aibot.plugins.core.memu.messagedecoration.MemuOnboardingXmaLoggingDecoration;
import com.facebook.messaging.aibot.voice.viewcreator.setting.voicesettingfragment.AiVoiceSettingsBottomSheet;
import com.facebook.messaging.analytics.perf.events.events.OpenGroupThread;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivityViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceConnectionStateUpdateEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoicePlaySoundEvent;
import com.facebook.xapp.messaging.composer.aibot.event.AiVoiceSessionStatusUpdateEvent;
import com.facebook.xapp.messaging.composer.camera.event.ActivateCameraEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3b */
/* loaded from: classes6.dex */
public final class C29960E3b extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1552$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29960E3b(Object obj, int i) {
        super(1);
        this.f1552$t = i;
        this.A00 = obj;
    }

    public static C29960E3b A00(Object obj, int i) {
        return new C29960E3b(obj, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:1005:0x0bd6  */
    /* JADX WARN: Removed duplicated region for block: B:636:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:715:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:780:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:828:0x070a  */
    /* JADX WARN: Removed duplicated region for block: B:830:0x0710  */
    /* JADX WARN: Removed duplicated region for block: B:832:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:869:0x084c  */
    /* JADX WARN: Removed duplicated region for block: B:897:0x08d0  */
    /* JADX WARN: Removed duplicated region for block: B:899:0x08d4  */
    /* JADX WARN: Removed duplicated region for block: B:901:0x08e2  */
    /* JADX WARN: Removed duplicated region for block: B:956:0x0a1e  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C27217Cqm c27217Cqm;
        Object obj2;
        Object next;
        User user;
        String str;
        Name name;
        Function0 function0;
        InterfaceC30161EAv interfaceC30161EAv;
        C28357DWa c28357DWa;
        EBH ebh;
        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent;
        Integer num;
        EBH ebh2;
        LinearLayout linearLayout;
        boolean z;
        C2J8 c2j8A0d;
        ThreadKey threadKey;
        int i;
        BRO bro;
        C2ON c2onA00;
        int i2;
        EBH ebh3;
        ComposerEvent composerEventA0p;
        InterfaceC30161EAv interfaceC30161EAv2;
        LinearLayout linearLayout2;
        EBH ebh4;
        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent2;
        Integer num2;
        EBH ebh5;
        C2J8 c2j8A0d2;
        FbUserSession fbUserSession;
        ThreadKey threadKey2;
        C2ON c2onA002;
        int i3;
        String strA00;
        String str2;
        LinearLayout linearLayout3;
        String strA002;
        EBH ebh6;
        ComposerEvent composerEventA0p2;
        EBH ebh7;
        AiVoiceSessionStatusUpdateEvent aiVoiceSessionStatusUpdateEvent;
        C74E c74e;
        boolean zA0A;
        C25859CHf c25859CHf;
        String strA03;
        C28358DWb c28358DWb;
        EBH ebh8;
        AiVoiceConnectionStateUpdateEvent aiVoiceConnectionStateUpdateEvent3;
        Integer num3;
        EBH ebh9;
        LinearLayout linearLayout4;
        EBH ebh10;
        ComposerEvent composerEventA0p3;
        Context context;
        String strA0n;
        String string;
        String string2;
        switch (this.f1552$t) {
            case 0:
                UgcCreationImageUploadNuxBottomSheetFragment ugcCreationImageUploadNuxBottomSheetFragment = (UgcCreationImageUploadNuxBottomSheetFragment) this.A00;
                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                DA3 da3 = ugcCreationImageUploadNuxBottomSheetFragment.A01;
                if (da3 != null) {
                    C2ON c2onA06 = UgcCreationImageUploadNuxBottomSheetFragment.A06(ugcCreationImageUploadNuxBottomSheetFragment);
                    Bundle bundle = ugcCreationImageUploadNuxBottomSheetFragment.mArguments;
                    if (bundle == null || (string = bundle.getString("session_id")) == null) {
                        string = null;
                    }
                    Bundle bundle2 = ugcCreationImageUploadNuxBottomSheetFragment.mArguments;
                    if (bundle2 == null || (string2 = bundle2.getString("flow_type")) == null) {
                        string2 = null;
                    }
                    C62112rg c62112rgA02 = DA3.A02(da3);
                    if (c62112rgA02.isSampled()) {
                        AbstractC22363AkO.A17(c2onA06, c62112rgA02, string2, "image_upload_nux_not_now_clicked", string);
                    }
                    ugcCreationImageUploadNuxBottomSheetFragment.A0z();
                    return C0Es.A00;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            case 1:
                UgcCreationNuxBottomSheetFragment ugcCreationNuxBottomSheetFragment = (UgcCreationNuxBottomSheetFragment) this.A00;
                ugcCreationNuxBottomSheetFragment.A0z();
                DA3 da32 = ugcCreationNuxBottomSheetFragment.A01;
                if (da32 != null) {
                    C2ON c2onA062 = UgcCreationNuxBottomSheetFragment.A06(ugcCreationNuxBottomSheetFragment);
                    String str3 = ugcCreationNuxBottomSheetFragment.A05;
                    C62112rg c62112rgA022 = DA3.A02(da32);
                    if (c62112rgA022.isSampled()) {
                        AbstractC22356AkH.A17(c2onA062, c62112rgA022, "event", "creation_nux_dismissed");
                        AbstractC22363AkO.A1G(c62112rgA022, "thread_experience", str3);
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            case 2:
                UgcCreationNuxBottomSheetFragment ugcCreationNuxBottomSheetFragment2 = (UgcCreationNuxBottomSheetFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                DA3 da33 = ugcCreationNuxBottomSheetFragment2.A01;
                if (da33 != null) {
                    C2ON c2onA063 = UgcCreationNuxBottomSheetFragment.A06(ugcCreationNuxBottomSheetFragment2);
                    String str4 = ugcCreationNuxBottomSheetFragment2.A05;
                    C62112rg c62112rgA023 = DA3.A02(da33);
                    if (c62112rgA023.isSampled()) {
                        AbstractC22356AkH.A17(c2onA063, c62112rgA023, "event", "creation_nux_get_started_clicked");
                        AbstractC22363AkO.A1G(c62112rgA023, "thread_experience", str4);
                    }
                    ugcCreationNuxBottomSheetFragment2.A08 = true;
                    ugcCreationNuxBottomSheetFragment2.A0z();
                    return C0Es.A00;
                }
                C24750yX.A0O("logger");
                throw C0RU.createAndThrow();
            case 3:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 4:
                C24750yX.A0G(obj, 0);
                InterfaceC141096ir interfaceC141096ir = (InterfaceC141096ir) this.A00;
                if (interfaceC141096ir != null) {
                    interfaceC141096ir.Cv6(C5QV.A0b, AbstractC22358AkJ.A0r(ImmutableList.builder(), obj));
                }
                return C0Es.A00;
            case 5:
                C24750yX.A0G(obj, 0);
                EBB ebb = (EBB) this.A00;
                ImmutableList.Builder builder = ImmutableList.builder();
                builder.add(obj);
                ebb.Cv7(C5QV.A0b, builder.build(), null);
                return C0Es.A00;
            case 6:
                C24750yX.A0G(obj, 0);
                ((InterfaceC141096ir) this.A00).Cv6(C5QV.A0b, AbstractC22358AkJ.A0r(ImmutableList.builder(), obj));
                return C0Es.A00;
            case 7:
                C27799D4w c27799D4w = (C27799D4w) AbstractC272018e.A05(69313);
                ThreadKey threadKey3 = ((MemuOnboardingXmaLoggingDecoration) this.A00).A00.A03.A0V;
                if (threadKey3 == null || (strA0n = AbstractC93744aC.A0n(threadKey3)) == null) {
                    strA0n = "";
                }
                c27799D4w.A02(threadKey3, strA0n);
                return C0Es.A00;
            case 8:
                C195649Kl c195649Kl = (C195649Kl) this.A00;
                c195649Kl.A03.invoke(c195649Kl.A01, c195649Kl.A00);
                return C0Es.A00;
            case 9:
                boolean zA1U = AnonymousClass001.A1U(obj);
                C25726C6y c25726C6y = (C25726C6y) this.A00;
                Bundle bundle3 = c25726C6y.mArguments;
                if (zA1U != (bundle3 != null ? bundle3.getBoolean("arg_is_control_enabled") : true)) {
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22438Alc(c25726C6y, null, 6, zA1U), AbstractC22355AkG.A0E(c25726C6y), 2);
                }
                c25726C6y.A02 = zA1U;
                LithoView lithoView = ((AbstractC25831CFz) c25726C6y).A01;
                if (lithoView != null && (context = c25726C6y.getContext()) != null) {
                    c25726C6y.A1c();
                    new C41681s6(context);
                    C25726C6y.A01(lithoView, c25726C6y, c25726C6y.A02);
                }
                return C0Es.A00;
            case 10:
                function0 = ((C24830Bm7) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 11:
                function0 = ((C24830Bm7) this.A00).A0A;
                function0.invoke();
                return C0Es.A00;
            case 12:
                function0 = ((C24830Bm7) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case 13:
                function0 = ((C24830Bm7) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 14:
                ((InterfaceC30159EAt) this.A00).DDL();
                return C0Es.A00;
            case 15:
                function0 = ((C9NP) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 16:
                function0 = ((C24841BmI) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case 17:
                function0 = ((C24841BmI) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 18:
                JV2 jv2 = (JV2) obj;
                C24750yX.A0G(jv2, 0);
                if (jv2 instanceof C25875CHv) {
                    C27762D2x c27762D2x = (C27762D2x) ((C25875CHv) jv2).A00;
                    CQF cqf = c27762D2x.A00;
                    if (cqf instanceof C39695ItN) {
                        C28358DWb c28358DWb2 = (C28358DWb) this.A00;
                        int i4 = C28358DWb.A0c;
                        C2J8 c2j8A0d3 = AbstractC22357AkI.A0d(c28358DWb2.A07);
                        FbUserSession fbUserSession2 = c28358DWb2.A04;
                        ThreadKey threadKey4 = c28358DWb2.A0F;
                        BRO bro2 = c28358DWb2.A0E;
                        C2ON c2onA003 = BRO.A00(bro2);
                        int i5 = !bro2.A09 ? 1 : 0;
                        C25859CHf c25859CHfA00 = C28358DWb.A00(c28358DWb2);
                        String str5 = c25859CHfA00 != null ? AbstractC22355AkG.A0l(c25859CHfA00).A0G : null;
                        String strA032 = bro2.A06;
                        String strA0o = AbstractC22361AkM.A0o();
                        C24750yX.A0G(fbUserSession2, 0);
                        EnumC77263iL enumC77263iL = EnumC77263iL.A01;
                        String strA0g = threadKey4 != null ? C18O.A0g(threadKey4) : null;
                        if (strA032 == null) {
                            strA032 = C24750yX.A03(c2j8A0d3.A00.A01);
                        }
                        C23261Azt c23261Azt = new C23261Azt();
                        c23261Azt.A07("local_call_id", strA0o);
                        C2J8.A04(c2onA003, null, enumC77263iL, c23261Azt, null, c2j8A0d3, false, "keyboard", null, null, strA0g, null, str5, strA032, 0, 36, i5);
                        C28358DWb.A09(c28358DWb2, true);
                        c28358DWb2.A0W = true;
                    } else if (C24750yX.areEqual(cqf, CI3.A00)) {
                        C28358DWb c28358DWb3 = (C28358DWb) this.A00;
                        int i6 = C28358DWb.A0c;
                        if (c28358DWb3.A0I == C74E.A05) {
                            C28358DWb.A07(c28358DWb3);
                        }
                    } else if (!C24750yX.areEqual(cqf, CI0.A00) && !C24750yX.areEqual(cqf, CI1.A00) && !C24750yX.areEqual(cqf, CI2.A00)) {
                        if (!C24750yX.areEqual(cqf, CI4.A00)) {
                            throw C18N.A16();
                        }
                        C28358DWb c28358DWb4 = (C28358DWb) this.A00;
                        int i7 = C28358DWb.A0c;
                        LinearLayout linearLayout5 = c28358DWb4.A02;
                        if (linearLayout5 != null) {
                            linearLayout5.post(new RunnableC28578Dd6(c28358DWb4));
                        }
                    }
                    CQG cqg = c27762D2x.A01;
                    if (cqg instanceof C39697ItP) {
                        C28358DWb c28358DWb5 = (C28358DWb) this.A00;
                        int i8 = C28358DWb.A0c;
                        interfaceC30161EAv2 = c28358DWb5.A0G;
                        if (interfaceC30161EAv2 != null) {
                            interfaceC30161EAv2.ASr();
                        }
                    } else if (!(cqg instanceof CIE) && !(cqg instanceof CIF)) {
                        if (cqg instanceof C39696ItO) {
                            C28358DWb c28358DWb6 = (C28358DWb) this.A00;
                            c28358DWb6.DET(C74E.A02);
                            C39696ItO c39696ItO = (C39696ItO) cqg;
                            if (c39696ItO.A00 == C2OO.SEND_PHOTO_MESSAGE) {
                                C273418w.A0D(c28358DWb6.A09);
                                if (C18N.A1X(C1CO.A0B(c28358DWb6.A04, 0), 36323964355564602L)) {
                                    String str6 = c39696ItO.A02;
                                    EBH ebh11 = c28358DWb6.A0J;
                                    ebh11.ARc(C7VS.A00(str6));
                                    composerEventA0p3 = new ActivateCameraEvent(false);
                                    ebh10 = ebh11;
                                } else {
                                    String str7 = c39696ItO.A02;
                                    String str8 = c39696ItO.A01;
                                    EBH ebh12 = c28358DWb6.A0J;
                                    C113905Vz c113905Vz = new C113905Vz();
                                    c113905Vz.A02 = str7;
                                    composerEventA0p3 = AbstractC22362AkN.A0p(C28484Dba.A00, new C9IS(C0RG.A0u, str8, 0), c113905Vz);
                                    ebh10 = ebh12;
                                }
                            }
                        } else {
                            if (cqg instanceof C39699ItR) {
                                c28358DWb = (C28358DWb) this.A00;
                            } else if (cqg instanceof C39698ItQ) {
                                C28358DWb c28358DWb7 = (C28358DWb) this.A00;
                                int i9 = C28358DWb.A0c;
                                c28358DWb7.A0K.BdT(c28358DWb7.A05, c28358DWb7.A0F, 1030);
                            } else if (!C24750yX.areEqual(cqg, CIG.A00)) {
                                if (cqg instanceof CI6) {
                                    C28358DWb c28358DWb8 = (C28358DWb) this.A00;
                                    int i10 = C28358DWb.A0c;
                                    AbstractC22361AkM.A1B(c28358DWb8.A08);
                                    z = ((CI6) cqg).A00;
                                    c2j8A0d = AbstractC22357AkI.A0d(c28358DWb8.A07);
                                    threadKey = c28358DWb8.A0F;
                                    i = c28358DWb8.A0I.A01() ? 55 : 36;
                                    bro = c28358DWb8.A0E;
                                    c2onA00 = BRO.A00(bro);
                                    i2 = !bro.A09 ? 1 : 0;
                                    C25859CHf c25859CHfA002 = C28358DWb.A00(c28358DWb8);
                                    strA002 = c25859CHfA002 != null ? AbstractC22355AkG.A0l(c25859CHfA002).A0G : null;
                                    strA03 = bro.A06;
                                    String strA0o2 = AbstractC22361AkM.A0o();
                                    EnumC77263iL enumC77263iL2 = EnumC77263iL.A01;
                                    String strA0g2 = threadKey != null ? C18O.A0g(threadKey) : null;
                                    if (strA03 == null) {
                                        strA03 = C24750yX.A03(c2j8A0d.A00.A01);
                                    }
                                    C23261Azt c23261Azt2 = new C23261Azt();
                                    c23261Azt2.A03(C18M.A00(405), Boolean.valueOf(z));
                                    c23261Azt2.A07("local_call_id", strA0o2);
                                    C2J8.A04(c2onA00, null, enumC77263iL2, c23261Azt2, null, c2j8A0d, null, null, null, null, strA0g2, null, strA002, strA03, 4, i, i2);
                                } else if (C24750yX.areEqual(cqg, CI9.A00)) {
                                    C28358DWb c28358DWb9 = (C28358DWb) this.A00;
                                    int i11 = C28358DWb.A0c;
                                    AbstractC22360AkL.A18(c28358DWb9.A08);
                                    C28358DWb.A05(c28358DWb9);
                                } else if (!(cqg instanceof CI7)) {
                                    if (cqg instanceof CI8) {
                                        C28358DWb c28358DWb10 = (C28358DWb) this.A00;
                                        String str9 = ((CI8) cqg).A00;
                                        int i12 = C28358DWb.A0c;
                                        C2J8 c2j8A0d4 = AbstractC22357AkI.A0d(c28358DWb10.A07);
                                        FbUserSession fbUserSession3 = c28358DWb10.A04;
                                        ThreadKey threadKey5 = c28358DWb10.A0F;
                                        BRO bro3 = c28358DWb10.A0E;
                                        C2ON c2onA004 = BRO.A00(bro3);
                                        int i13 = !bro3.A09 ? 1 : 0;
                                        C25859CHf c25859CHfA003 = C28358DWb.A00(c28358DWb10);
                                        c2j8A0d4.A0U(c2onA004, fbUserSession3, threadKey5, c25859CHfA003 != null ? AbstractC22355AkG.A0l(c25859CHfA003).A0G : null, str9, bro3.A06, i13);
                                        if (c28358DWb10.A0I.A01() && (linearLayout4 = c28358DWb10.A02) != null) {
                                            linearLayout4.post(new RunnableC28579Dd7(c28358DWb10));
                                        }
                                        if (C24750yX.areEqual(str9, "deny")) {
                                            c28358DWb10.A0V = false;
                                        }
                                    } else if (C24750yX.areEqual(cqg, CIB.A00)) {
                                        C28358DWb c28358DWb11 = (C28358DWb) this.A00;
                                        int i14 = C28358DWb.A0c;
                                        AbstractC22360AkL.A18(c28358DWb11.A08);
                                        c2j8A0d2 = AbstractC22357AkI.A0d(c28358DWb11.A07);
                                        fbUserSession = c28358DWb11.A04;
                                        threadKey2 = c28358DWb11.A0F;
                                        BRO bro4 = c28358DWb11.A0E;
                                        c2onA002 = BRO.A00(bro4);
                                        i3 = !bro4.A09 ? 1 : 0;
                                        C25859CHf c25859CHfA004 = C28358DWb.A00(c28358DWb11);
                                        strA00 = c25859CHfA004 != null ? AbstractC22355AkG.A0l(c25859CHfA004).A0G : null;
                                        str2 = bro4.A06;
                                        c2j8A0d2.A0R(c2onA002, fbUserSession, threadKey2, strA00, str2, i3);
                                    } else if (!(cqg instanceof CI5) && !C24750yX.areEqual(cqg, CIA.A00)) {
                                        if (cqg instanceof CIH) {
                                            C28358DWb c28358DWb12 = (C28358DWb) this.A00;
                                            int i15 = C28358DWb.A0c;
                                            EBH ebh13 = c28358DWb12.A0J;
                                            num3 = C0RG.A00;
                                            ebh9 = ebh13;
                                        } else if (cqg instanceof CII) {
                                            C28358DWb c28358DWb13 = (C28358DWb) this.A00;
                                            int i16 = C28358DWb.A0c;
                                            EBH ebh14 = c28358DWb13.A0J;
                                            num3 = C0RG.A01;
                                            ebh9 = ebh14;
                                        } else {
                                            if (!(cqg instanceof CID)) {
                                                throw C18N.A16();
                                            }
                                            c28358DWb = (C28358DWb) this.A00;
                                            int i17 = C28358DWb.A0c;
                                            DAV davA0d = AbstractC22356AkH.A0d(c28358DWb);
                                            CQB cqb = ((CID) cqg).A00;
                                            davA0d.A04(cqb);
                                            if (cqb instanceof C25864CHk) {
                                                int iIntValue = ((C25864CHk) cqb).A00.intValue();
                                                if (iIntValue == 2) {
                                                    ebh8 = c28358DWb.A0J;
                                                    aiVoiceConnectionStateUpdateEvent3 = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                } else {
                                                    if (iIntValue != 1 && iIntValue != 0) {
                                                        throw C18N.A16();
                                                    }
                                                    ebh8 = c28358DWb.A0J;
                                                    aiVoiceConnectionStateUpdateEvent3 = new AiVoiceConnectionStateUpdateEvent(false, false, false);
                                                }
                                                ebh8.ARc(aiVoiceConnectionStateUpdateEvent3);
                                                if ((cqb instanceof C25868CHo) && c28358DWb.A0I == C74E.A04) {
                                                }
                                            } else {
                                                if (!(cqb instanceof C25865CHl)) {
                                                    boolean z2 = cqb instanceof C25867CHn;
                                                    ebh8 = c28358DWb.A0J;
                                                    aiVoiceConnectionStateUpdateEvent3 = z2 ? new AiVoiceConnectionStateUpdateEvent(true, false, true) : new AiVoiceConnectionStateUpdateEvent(true, true, true);
                                                }
                                                ebh8.ARc(aiVoiceConnectionStateUpdateEvent3);
                                                if (cqb instanceof C25868CHo) {
                                                }
                                            }
                                        }
                                        C24750yX.A0G(num3, 1);
                                        AiVoicePlaySoundEvent aiVoicePlaySoundEvent = new AiVoicePlaySoundEvent();
                                        aiVoicePlaySoundEvent.A00 = num3;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        composerEventA0p3 = aiVoicePlaySoundEvent;
                                        ebh10 = ebh9;
                                    }
                                }
                            }
                            int i18 = C28358DWb.A0c;
                            LinearLayout linearLayout6 = c28358DWb.A02;
                            if (linearLayout6 != null) {
                                linearLayout6.post(new RunnableC28578Dd6(c28358DWb));
                            }
                        }
                        ebh10.ARc(composerEventA0p3);
                    }
                }
                return C0Es.A00;
            case 19:
            case 21:
            case 26:
            default:
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 20:
                AbstractC22352AkD.A1P(obj);
                C28358DWb c28358DWb14 = (C28358DWb) this.A00;
                int i19 = C28358DWb.A0c;
                interfaceC30161EAv = c28358DWb14.A0G;
                interfaceC30161EAv.D1f(0.03f);
                return C0Es.A00;
            case 22:
                AbstractC22352AkD.A1P(obj);
                DWZ dwz = (DWZ) this.A00;
                int i20 = DWZ.A0Z;
                interfaceC30161EAv = dwz.A0G;
                interfaceC30161EAv.D1f(0.03f);
                return C0Es.A00;
            case 23:
                JV2 jv22 = (JV2) obj;
                C24750yX.A0G(jv22, 0);
                DWZ dwz2 = (DWZ) this.A00;
                int i21 = DWZ.A0Z;
                if (jv22 instanceof C25875CHv) {
                    C27762D2x c27762D2x2 = (C27762D2x) ((C25875CHv) jv22).A00;
                    CQF cqf2 = c27762D2x2.A00;
                    if (!(cqf2 instanceof C39695ItN) && !C24750yX.areEqual(cqf2, CI3.A00) && !C24750yX.areEqual(cqf2, CI0.A00) && !C24750yX.areEqual(cqf2, CI1.A00) && !C24750yX.areEqual(cqf2, CI2.A00)) {
                        if (!C24750yX.areEqual(cqf2, CI4.A00)) {
                            throw C18N.A16();
                        }
                        LinearLayout linearLayout7 = dwz2.A02;
                        if (linearLayout7 != null) {
                            linearLayout7.post(new RunnableC28580Dd8(dwz2));
                        }
                    }
                    CQG cqg2 = c27762D2x2.A01;
                    if (cqg2 instanceof C39697ItP) {
                        interfaceC30161EAv2 = dwz2.A0G;
                        if (interfaceC30161EAv2 != null) {
                        }
                    } else {
                        if (cqg2 instanceof CIF) {
                            dwz2.A03 = ((CIF) cqg2).A00;
                            c74e = C74E.A05;
                        } else if (cqg2 instanceof CIE) {
                            if (((CIE) cqg2).A00) {
                                if (AbstractC22361AkM.A1X(dwz2.A0A)) {
                                    C273418w.A0G(dwz2.A09);
                                    zA0A = !C40501pk.A05(dwz2.A04);
                                } else {
                                    zA0A = ((C43021uj) C273418w.A0D(dwz2.A0D)).A0A(true);
                                }
                                Fragment fragment = dwz2.A03;
                                if ((fragment instanceof C25859CHf) && (c25859CHf = (C25859CHf) fragment) != null && !c25859CHf.A0H(zA0A)) {
                                    ebh7 = dwz2.A0J;
                                    aiVoiceSessionStatusUpdateEvent = new AiVoiceSessionStatusUpdateEvent(true, false);
                                }
                                c74e = C74E.A02;
                            } else {
                                ebh7 = dwz2.A0J;
                                aiVoiceSessionStatusUpdateEvent = new AiVoiceSessionStatusUpdateEvent(false, false);
                            }
                            ebh7.ARc(aiVoiceSessionStatusUpdateEvent);
                            c74e = C74E.A02;
                        } else {
                            if (cqg2 instanceof C39696ItO) {
                                dwz2.DET(C74E.A02);
                                C39696ItO c39696ItO2 = (C39696ItO) cqg2;
                                if (c39696ItO2.A00 == C2OO.SEND_PHOTO_MESSAGE) {
                                    C273418w.A0G(dwz2.A09);
                                    if (C18N.A1X(C1CO.A0B(dwz2.A04, 0), 36323964355564602L)) {
                                        String str10 = c39696ItO2.A02;
                                        EBH ebh15 = dwz2.A0J;
                                        ebh15.ARc(C7VS.A00(str10));
                                        composerEventA0p2 = new ActivateCameraEvent(false);
                                        ebh6 = ebh15;
                                    } else {
                                        String str11 = c39696ItO2.A02;
                                        String str12 = c39696ItO2.A01;
                                        EBH ebh16 = dwz2.A0J;
                                        C113905Vz c113905Vz2 = new C113905Vz();
                                        c113905Vz2.A02 = str11;
                                        composerEventA0p2 = AbstractC22362AkN.A0p(C28484Dba.A00, new C9IS(C0RG.A0u, str12, 0), c113905Vz2);
                                        ebh6 = ebh16;
                                    }
                                }
                            } else if (cqg2 instanceof C39699ItR) {
                                linearLayout2 = dwz2.A02;
                                if (linearLayout2 != null) {
                                    linearLayout2.post(new RunnableC28580Dd8(dwz2));
                                }
                            } else if (cqg2 instanceof C39698ItQ) {
                                C0X0 c0x0BjJ = dwz2.A0M.BjJ();
                                if (c0x0BjJ != null) {
                                    new AiVoiceSettingsBottomSheet().A0x(c0x0BjJ, "AiVoiceSettingsBottomSheet");
                                }
                            } else if (!C24750yX.areEqual(cqg2, CIG.A00)) {
                                if (cqg2 instanceof CI6) {
                                    AbstractC22361AkM.A1B(dwz2.A08);
                                    z = ((CI6) cqg2).A00;
                                    c2j8A0d = AbstractC22357AkI.A0d(dwz2.A07);
                                    threadKey = dwz2.A0F;
                                    i = dwz2.A0I.A01() ? 55 : 36;
                                    bro = dwz2.A0E;
                                    c2onA00 = BRO.A00(bro);
                                    i2 = !bro.A09 ? 1 : 0;
                                    strA002 = DWZ.A00(dwz2);
                                    strA03 = bro.A06;
                                    String strA0o22 = AbstractC22361AkM.A0o();
                                    EnumC77263iL enumC77263iL22 = EnumC77263iL.A01;
                                    if (threadKey != null) {
                                    }
                                    if (strA03 == null) {
                                    }
                                    C23261Azt c23261Azt22 = new C23261Azt();
                                    c23261Azt22.A03(C18M.A00(405), Boolean.valueOf(z));
                                    c23261Azt22.A07("local_call_id", strA0o22);
                                    C2J8.A04(c2onA00, null, enumC77263iL22, c23261Azt22, null, c2j8A0d, null, null, null, null, strA0g2, null, strA002, strA03, 4, i, i2);
                                } else if (C24750yX.areEqual(cqg2, CI9.A00)) {
                                    AbstractC22360AkL.A18(dwz2.A08);
                                    C2J8 c2j8A0d5 = AbstractC22357AkI.A0d(dwz2.A07);
                                    ThreadKey threadKey6 = dwz2.A0F;
                                    BRO bro5 = dwz2.A0E;
                                    c2j8A0d5.A0c(BRO.A00(bro5), threadKey6, DWZ.A00(dwz2), bro5.A06, !bro5.A09 ? 1 : 0, AbstractC22361AkM.A1V(dwz2.A00));
                                } else if (!(cqg2 instanceof CI7)) {
                                    if (cqg2 instanceof CI8) {
                                        String str13 = ((CI8) cqg2).A00;
                                        C2J8 c2j8A0d6 = AbstractC22357AkI.A0d(dwz2.A07);
                                        FbUserSession fbUserSession4 = dwz2.A04;
                                        ThreadKey threadKey7 = dwz2.A0F;
                                        BRO bro6 = dwz2.A0E;
                                        c2j8A0d6.A0U(BRO.A00(bro6), fbUserSession4, threadKey7, DWZ.A00(dwz2), str13, bro6.A06, !bro6.A09 ? 1 : 0);
                                        if (dwz2.A0I.A01() && (linearLayout3 = dwz2.A02) != null) {
                                            linearLayout3.post(new RunnableC28581Dd9(dwz2));
                                        }
                                        C24750yX.areEqual(str13, "deny");
                                    } else if (C24750yX.areEqual(cqg2, CIB.A00)) {
                                        AbstractC22360AkL.A18(dwz2.A08);
                                        c2j8A0d2 = AbstractC22357AkI.A0d(dwz2.A07);
                                        fbUserSession = dwz2.A04;
                                        threadKey2 = dwz2.A0F;
                                        BRO bro7 = dwz2.A0E;
                                        c2onA002 = BRO.A00(bro7);
                                        i3 = !bro7.A09 ? 1 : 0;
                                        strA00 = DWZ.A00(dwz2);
                                        str2 = bro7.A06;
                                        c2j8A0d2.A0R(c2onA002, fbUserSession, threadKey2, strA00, str2, i3);
                                    } else if (!(cqg2 instanceof CI5) && !C24750yX.areEqual(cqg2, CIA.A00)) {
                                        if (cqg2 instanceof CIH) {
                                            EBH ebh17 = dwz2.A0J;
                                            num2 = C0RG.A00;
                                            ebh5 = ebh17;
                                        } else if (cqg2 instanceof CII) {
                                            EBH ebh18 = dwz2.A0J;
                                            num2 = C0RG.A01;
                                            ebh5 = ebh18;
                                        } else {
                                            if (!(cqg2 instanceof CID)) {
                                                throw C18N.A16();
                                            }
                                            DAV davA0e = AbstractC22356AkH.A0e(dwz2);
                                            CQB cqb2 = ((CID) cqg2).A00;
                                            davA0e.A04(cqb2);
                                            if (cqb2 instanceof C25864CHk) {
                                                int iIntValue2 = ((C25864CHk) cqb2).A00.intValue();
                                                if (iIntValue2 == 2) {
                                                    ebh4 = dwz2.A0J;
                                                    aiVoiceConnectionStateUpdateEvent2 = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                } else {
                                                    if (iIntValue2 != 1 && iIntValue2 != 0) {
                                                        throw C18N.A16();
                                                    }
                                                    ebh4 = dwz2.A0J;
                                                    aiVoiceConnectionStateUpdateEvent2 = new AiVoiceConnectionStateUpdateEvent(false, false, false);
                                                }
                                                ebh4.ARc(aiVoiceConnectionStateUpdateEvent2);
                                                if ((cqb2 instanceof C25868CHo) && dwz2.A0I == C74E.A04) {
                                                }
                                            } else {
                                                if (!(cqb2 instanceof C25865CHl)) {
                                                    boolean z3 = cqb2 instanceof C25867CHn;
                                                    ebh4 = dwz2.A0J;
                                                    aiVoiceConnectionStateUpdateEvent2 = z3 ? new AiVoiceConnectionStateUpdateEvent(true, false, true) : new AiVoiceConnectionStateUpdateEvent(true, true, true);
                                                }
                                                ebh4.ARc(aiVoiceConnectionStateUpdateEvent2);
                                                if (cqb2 instanceof C25868CHo) {
                                                    linearLayout2 = dwz2.A02;
                                                    if (linearLayout2 != null) {
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0G(num2, 1);
                                        AiVoicePlaySoundEvent aiVoicePlaySoundEvent2 = new AiVoicePlaySoundEvent();
                                        aiVoicePlaySoundEvent2.A00 = num2;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        composerEventA0p2 = aiVoicePlaySoundEvent2;
                                        ebh6 = ebh5;
                                    }
                                }
                            }
                            ebh6.ARc(composerEventA0p2);
                        }
                        dwz2.A0I = c74e;
                    }
                }
                return C0Es.A00;
            case 24:
                if (!C18O.A1Y(obj, false)) {
                    DWZ dwz3 = (DWZ) this.A00;
                    int i22 = DWZ.A0Z;
                    if (dwz3.A01 == null || dwz3.A03 == null) {
                        dwz3.AMG(C74E.A04, 100.0f);
                    }
                    C74E c74e2 = C74E.A04;
                    dwz3.A0I = c74e2;
                    Fragment fragment2 = dwz3.A03;
                    AbstractC22361AkM.A0x(fragment2 instanceof C25859CHf ? 1 : 0, fragment2);
                    EBH.A00(dwz3.A0J);
                    AbstractC22356AkH.A0e(dwz3).A07(true);
                    ((C43021uj) C273418w.A0D(dwz3.A0D)).A03(true);
                    LinearLayout linearLayout8 = dwz3.A02;
                    if (linearLayout8 != null) {
                        linearLayout8.post(new RunnableC28580Dd8(dwz3));
                    }
                    DWZ.A01(dwz3, c74e2);
                }
                return C0Es.A00;
            case 25:
                JV2 jv23 = (JV2) obj;
                C24750yX.A0G(jv23, 0);
                if (jv23 instanceof C25875CHv) {
                    C27762D2x c27762D2x3 = (C27762D2x) ((C25875CHv) jv23).A00;
                    CQF cqf3 = c27762D2x3.A00;
                    if (cqf3 instanceof C39695ItN) {
                        C28357DWa c28357DWa2 = (C28357DWa) this.A00;
                        C28357DWa.A07(c28357DWa2, true);
                        c28357DWa2.A0U = true;
                    } else if (C24750yX.areEqual(cqf3, CI3.A00)) {
                        C28357DWa c28357DWa3 = (C28357DWa) this.A00;
                        int i23 = C28357DWa.A0a;
                        if (c28357DWa3.A0H == C74E.A05) {
                            C28357DWa.A05(c28357DWa3);
                        }
                    } else if (!C24750yX.areEqual(cqf3, CI0.A00) && !C24750yX.areEqual(cqf3, CI1.A00) && !C24750yX.areEqual(cqf3, CI2.A00)) {
                        if (!C24750yX.areEqual(cqf3, CI4.A00)) {
                            throw C18N.A16();
                        }
                        C28357DWa c28357DWa4 = (C28357DWa) this.A00;
                        int i24 = C28357DWa.A0a;
                        LinearLayout linearLayout9 = c28357DWa4.A02;
                        if (linearLayout9 != null) {
                            linearLayout9.post(new RunnableC28582DdA(c28357DWa4));
                        }
                    }
                    CQG cqg3 = c27762D2x3.A01;
                    if (cqg3 instanceof C39697ItP) {
                        C28357DWa c28357DWa5 = (C28357DWa) this.A00;
                        int i25 = C28357DWa.A0a;
                        interfaceC30161EAv2 = c28357DWa5.A0G;
                        if (interfaceC30161EAv2 != null) {
                        }
                    } else if (!(cqg3 instanceof CIE) && !(cqg3 instanceof CIF)) {
                        if (cqg3 instanceof C39696ItO) {
                            C28357DWa c28357DWa6 = (C28357DWa) this.A00;
                            c28357DWa6.DET(C74E.A02);
                            C39696ItO c39696ItO3 = (C39696ItO) cqg3;
                            String str14 = c39696ItO3.A02;
                            String str15 = c39696ItO3.A01;
                            EBH ebh19 = c28357DWa6.A0I;
                            C113905Vz c113905Vz3 = new C113905Vz();
                            c113905Vz3.A02 = str14;
                            composerEventA0p = AbstractC22362AkN.A0p(C28484Dba.A00, new C9IS(C0RG.A0u, str15, 0), c113905Vz3);
                            ebh3 = ebh19;
                        } else {
                            if (cqg3 instanceof C39699ItR) {
                                c28357DWa = (C28357DWa) this.A00;
                            } else if (!(cqg3 instanceof C39698ItQ) && !C24750yX.areEqual(cqg3, CIG.A00)) {
                                if (cqg3 instanceof CI6) {
                                    C28357DWa c28357DWa7 = (C28357DWa) this.A00;
                                    int i26 = C28357DWa.A0a;
                                    AbstractC22361AkM.A1B(c28357DWa7.A08);
                                    z = ((CI6) cqg3).A00;
                                    c2j8A0d = AbstractC22357AkI.A0d(c28357DWa7.A07);
                                    threadKey = c28357DWa7.A0F;
                                    i = c28357DWa7.A0H.A01() ? 55 : 36;
                                    bro = c28357DWa7.A0E;
                                    c2onA00 = BRO.A00(bro);
                                    i2 = !bro.A09 ? 1 : 0;
                                    strA03 = bro.A06;
                                    String strA0o222 = AbstractC22361AkM.A0o();
                                    EnumC77263iL enumC77263iL222 = EnumC77263iL.A01;
                                    if (threadKey != null) {
                                    }
                                    if (strA03 == null) {
                                    }
                                    C23261Azt c23261Azt222 = new C23261Azt();
                                    c23261Azt222.A03(C18M.A00(405), Boolean.valueOf(z));
                                    c23261Azt222.A07("local_call_id", strA0o222);
                                    C2J8.A04(c2onA00, null, enumC77263iL222, c23261Azt222, null, c2j8A0d, null, null, null, null, strA0g2, null, strA002, strA03, 4, i, i2);
                                } else if (C24750yX.areEqual(cqg3, CI9.A00)) {
                                    C28357DWa c28357DWa8 = (C28357DWa) this.A00;
                                    int i27 = C28357DWa.A0a;
                                    AbstractC22360AkL.A18(c28357DWa8.A08);
                                    C28357DWa.A04(c28357DWa8);
                                } else if (!(cqg3 instanceof CI7)) {
                                    if (cqg3 instanceof CI8) {
                                        C28357DWa c28357DWa9 = (C28357DWa) this.A00;
                                        String str16 = ((CI8) cqg3).A00;
                                        int i28 = C28357DWa.A0a;
                                        C2J8 c2j8A0d7 = AbstractC22357AkI.A0d(c28357DWa9.A07);
                                        FbUserSession fbUserSession5 = c28357DWa9.A04;
                                        ThreadKey threadKey8 = c28357DWa9.A0F;
                                        BRO bro8 = c28357DWa9.A0E;
                                        c2j8A0d7.A0U(BRO.A00(bro8), fbUserSession5, threadKey8, null, str16, bro8.A06, !bro8.A09 ? 1 : 0);
                                        if (c28357DWa9.A0H.A01() && (linearLayout = c28357DWa9.A02) != null) {
                                            linearLayout.post(new RunnableC28583DdB(c28357DWa9));
                                        }
                                        if (C24750yX.areEqual(str16, "deny")) {
                                            c28357DWa9.A0T = false;
                                        }
                                    } else if (C24750yX.areEqual(cqg3, CIB.A00)) {
                                        C28357DWa c28357DWa10 = (C28357DWa) this.A00;
                                        int i29 = C28357DWa.A0a;
                                        AbstractC22360AkL.A18(c28357DWa10.A08);
                                        C2J8 c2j8A0d8 = AbstractC22357AkI.A0d(c28357DWa10.A07);
                                        FbUserSession fbUserSession6 = c28357DWa10.A04;
                                        ThreadKey threadKey9 = c28357DWa10.A0F;
                                        BRO bro9 = c28357DWa10.A0E;
                                        c2j8A0d8.A0R(BRO.A00(bro9), fbUserSession6, threadKey9, null, bro9.A06, !bro9.A09 ? 1 : 0);
                                    } else if (!(cqg3 instanceof CI5) && !C24750yX.areEqual(cqg3, CIA.A00)) {
                                        if (cqg3 instanceof CIH) {
                                            C28357DWa c28357DWa11 = (C28357DWa) this.A00;
                                            int i30 = C28357DWa.A0a;
                                            EBH ebh20 = c28357DWa11.A0I;
                                            num = C0RG.A00;
                                            ebh2 = ebh20;
                                        } else if (cqg3 instanceof CII) {
                                            C28357DWa c28357DWa12 = (C28357DWa) this.A00;
                                            int i31 = C28357DWa.A0a;
                                            EBH ebh21 = c28357DWa12.A0I;
                                            num = C0RG.A01;
                                            ebh2 = ebh21;
                                        } else {
                                            if (!(cqg3 instanceof CID)) {
                                                throw C18N.A16();
                                            }
                                            CQB cqb3 = ((CID) cqg3).A00;
                                            if (cqb3 instanceof C25864CHk) {
                                                int iIntValue3 = ((C25864CHk) cqb3).A00.intValue();
                                                if (iIntValue3 == 2) {
                                                    c28357DWa = (C28357DWa) this.A00;
                                                    int i32 = C28357DWa.A0a;
                                                    ebh = c28357DWa.A0I;
                                                    aiVoiceConnectionStateUpdateEvent = new AiVoiceConnectionStateUpdateEvent(true, false, false);
                                                } else {
                                                    if (iIntValue3 != 1 && iIntValue3 != 0) {
                                                        throw C18N.A16();
                                                    }
                                                    c28357DWa = (C28357DWa) this.A00;
                                                    int i33 = C28357DWa.A0a;
                                                    ebh = c28357DWa.A0I;
                                                    aiVoiceConnectionStateUpdateEvent = new AiVoiceConnectionStateUpdateEvent(false, false, false);
                                                }
                                                ebh.ARc(aiVoiceConnectionStateUpdateEvent);
                                                if ((cqb3 instanceof C25868CHo) && c28357DWa.A0H == C74E.A04) {
                                                }
                                            } else {
                                                if (!(cqb3 instanceof C25865CHl)) {
                                                    boolean z4 = cqb3 instanceof C25867CHn;
                                                    c28357DWa = (C28357DWa) this.A00;
                                                    int i34 = C28357DWa.A0a;
                                                    ebh = c28357DWa.A0I;
                                                    aiVoiceConnectionStateUpdateEvent = z4 ? new AiVoiceConnectionStateUpdateEvent(true, false, true) : new AiVoiceConnectionStateUpdateEvent(true, true, true);
                                                }
                                                ebh.ARc(aiVoiceConnectionStateUpdateEvent);
                                                if (cqb3 instanceof C25868CHo) {
                                                }
                                            }
                                        }
                                        C24750yX.A0G(num, 1);
                                        AiVoicePlaySoundEvent aiVoicePlaySoundEvent3 = new AiVoicePlaySoundEvent();
                                        aiVoicePlaySoundEvent3.A00 = num;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        composerEventA0p = aiVoicePlaySoundEvent3;
                                        ebh3 = ebh2;
                                    }
                                }
                            }
                            int i35 = C28357DWa.A0a;
                            LinearLayout linearLayout10 = c28357DWa.A02;
                            if (linearLayout10 != null) {
                                linearLayout10.post(new RunnableC28582DdA(c28357DWa));
                            }
                        }
                        ebh3.ARc(composerEventA0p);
                    }
                }
                return C0Es.A00;
            case 27:
                AbstractC22352AkD.A1P(obj);
                C28357DWa c28357DWa13 = (C28357DWa) this.A00;
                int i36 = C28357DWa.A0a;
                interfaceC30161EAv = c28357DWa13.A0G;
                interfaceC30161EAv.D1f(0.03f);
                return C0Es.A00;
            case 28:
                if (!C18O.A1Y(obj, false)) {
                    C28357DWa c28357DWa14 = (C28357DWa) this.A00;
                    int i37 = C28357DWa.A0a;
                    if (c28357DWa14.A01 == null || c28357DWa14.A03 == null) {
                        c28357DWa14.AMG(C74E.A04, 100.0f);
                    }
                    C74E c74e3 = C74E.A04;
                    c28357DWa14.A0H = c74e3;
                    Fragment fragment3 = c28357DWa14.A03;
                    AbstractC22361AkM.A0x(fragment3 instanceof C25859CHf ? 1 : 0, fragment3);
                    EBH.A00(c28357DWa14.A0I);
                    DAV.A03(c28357DWa14, true);
                    LinearLayout linearLayout11 = c28357DWa14.A02;
                    if (linearLayout11 != null) {
                        linearLayout11.post(new RunnableC28582DdA(c28357DWa14));
                    }
                    C28357DWa.A06(c28357DWa14, c74e3);
                    c28357DWa14.DAn(false);
                }
                return C0Es.A00;
            case 29:
                function0 = ((C24180Bbd) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 30:
                function0 = ((C25113Bqg) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 31:
                function0 = ((C25113Bqg) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case 32:
                C24750yX.A0G(((IKY) this.A00).A00, 0);
                C45401z8 c45401z8 = (C45401z8) C272118f.A01(67779);
                AbstractC22359AkK.A1Q(C45401z8.A02(c45401z8), C45401z8.A05(c45401z8).A00("ai_voice_background_nux_banner_shown"));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                C24750yX.A0G(spannableStringBuilder, 0);
                spannableStringBuilder.append((CharSequence) AbstractC480029j.A08((C2H4) this.A00, 2132026586));
                return C0Es.A00;
            case 34:
                AbstractC37238Hl8 abstractC37238Hl8 = (AbstractC37238Hl8) ((C479229a) this.A00).A06.A04("VoiceOptionSpeechIndicatorView");
                if (abstractC37238Hl8 != null) {
                    abstractC37238Hl8.A02();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C24804Blh) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case 36:
                G00 g00 = (G00) obj;
                C24750yX.A0G(g00, 0);
                C25W.A02(new OpenGroupThread((ThreadKey) this.A00, g00.A00));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C1OX c1ox = (C1OX) obj;
                C24750yX.A0G(c1ox, 0);
                C28406DZr c28406DZr = new C28406DZr();
                c28406DZr.A00 = new C39621o7(AbstractC22358AkJ.A0H());
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c1ox.A00(c28406DZr, C29790DyX.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((C25042BpX) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C25042BpX) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C25042BpX) this.A00).A05;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                int iA01 = AnonymousClass001.A01(obj);
                F4H f4h = (F4H) this.A00;
                FbSharedPreferences fbSharedPreferencesA0B = C273418w.A0B(F4H.A01(f4h).A03);
                C28051Cd c28051Cd = C1UP.A04;
                if (fbSharedPreferencesA0B.Atr(c28051Cd, 60) != iA01) {
                    GDC gdc = (GDC) C273418w.A0D(f4h.A03);
                    if (f4h.A00 == null) {
                        C18N.A1A();
                        throw C0RU.createAndThrow();
                    }
                    gdc.A00(C273418w.A0B(F4H.A01(f4h).A03).Atr(c28051Cd, 60), iA01);
                    C48c c48cA0A = C273418w.A0A(F4H.A01(f4h).A03);
                    c48cA0A.Ck8(c28051Cd, iA01);
                    c48cA0A.commit();
                    f4h.A1d();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ImmutableList immutableList = ((C26146CUb) obj).A03;
                B51 b51 = (B51) this.A00;
                Iterator<E> it = immutableList.iterator();
                do {
                    next = null;
                    if (it.hasNext()) {
                        next = it.next();
                    }
                    user = (User) next;
                    if (user != null || (str = (name = user.A0a).firstName) == null) {
                        str = "";
                        b51.A08 = str;
                        B51.A02(b51);
                    } else {
                        if (str.length() == 0) {
                            str = name.displayName;
                        }
                        if (str == null) {
                        }
                        b51.A08 = str;
                        B51.A02(b51);
                    }
                    return C0Es.A00;
                } while (!C24750yX.areEqual(((User) next).A0n, b51.A0H.getValue()));
                user = (User) next;
                if (user != null) {
                    str = "";
                    b51.A08 = str;
                    B51.A02(b51);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                int i38 = AnonymousClass001.A1U(obj) ? 2132018962 : 2132018960;
                C133746Pz c133746Pz = ((B51) this.A00).A06;
                if (c133746Pz == null) {
                    C24750yX.A0O("toaster");
                    throw C0RU.createAndThrow();
                }
                AbstractC165617oR.A1T(c133746Pz, i38);
                return C0Es.A00;
            case 44:
                C24750yX.A0G(obj, 0);
                ViewModel viewModelA0J = AbstractC22353AkE.A0J(((C25118Bql) this.A00).A03.A00.A0I);
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29046Dm8(obj, viewModelA0J, null, 7), ViewModelKt.getViewModelScope(viewModelA0J), 2);
                return C0Es.A00;
            case 45:
                C24750yX.A0G(obj, 0);
                ViewModel viewModelA0J2 = AbstractC22353AkE.A0J(((C25118Bql) this.A00).A03.A00.A0I);
                AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C29046Dm8(obj, viewModelA0J2, null, 8), ViewModelKt.getViewModelScope(viewModelA0J2), 2);
                return C0Es.A00;
            case 46:
                B51.A01(new BSk(false, false), ((C25118Bql) this.A00).A03.A00);
                return C0Es.A00;
            case 47:
                c27217Cqm = ((C24104BaP) this.A00).A00;
                AvatarDetailActivityViewModel avatarDetailActivityViewModel = (AvatarDetailActivityViewModel) c27217Cqm.A02.A03.A00.A0I.getValue();
                BT6 bt6 = (BT6) avatarDetailActivityViewModel.A0E.getValue();
                if (bt6 != null && bt6.A02 != null) {
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22429AlT(avatarDetailActivityViewModel, null, 28), ViewModelKt.getViewModelScope(avatarDetailActivityViewModel), 2);
                }
                c27217Cqm.A00.A03(CJI.A03);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c27217Cqm = ((C24104BaP) this.A00).A00;
                AvatarDetailActivityViewModel avatarDetailActivityViewModel2 = (AvatarDetailActivityViewModel) c27217Cqm.A02.A03.A00.A0I.getValue();
                BT6 bt62 = (BT6) avatarDetailActivityViewModel2.A0E.getValue();
                if (bt62 != null && (obj2 = bt62.A02) != null) {
                    C29046Dm8.A00(obj2, avatarDetailActivityViewModel2, AbstractC93754aD.A10(), 6);
                }
                c27217Cqm.A00.A03(CJI.A03);
                return C0Es.A00;
            case 49:
                C24967BoK c24967BoK = (C24967BoK) this.A00;
                long j = C24967BoK.A04;
                c24967BoK.A02.Bvl();
                return C0Es.A00;
        }
    }
}
