package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.deletion.AiBotDeletionBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.profile.UgcBotCreationProfileBottomSheetFragment;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel$updateAvatarImage$1;
import com.facebook.mig.bottomsheet.BaseMigBottomSheetDialogFragment;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E3i */
/* loaded from: classes6.dex */
public final class C29967E3i extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1559$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29967E3i(Object obj, int i) {
        super(1);
        this.f1559$t = i;
        this.A00 = obj;
    }

    public static C29967E3i A00(Object obj, int i) {
        return new C29967E3i(obj, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x04bc  */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v11, types: [X.Bt7] */
    /* JADX WARN: Type inference failed for: r2v35, types: [X.Bt3] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function0 function0;
        C49412Fr c49412FrA0g;
        Object[] objArr;
        int i;
        C2JG c2jg;
        Object objA0q;
        String str;
        C0WC c0wc;
        Object value;
        C22456Alw c22456Alw;
        Uri uri;
        SettableFuture settableFuture;
        String str2;
        C56332fO c56332fOA08;
        C0WC c0wc2;
        C22456Alw c22456AlwA0Y;
        String strA0v;
        Object key;
        C22456Alw c22456AlwA03;
        C22454Alu c22454Alu;
        C22456Alw c22456AlwA0Y2;
        C22454Alu c22454Alu2;
        Map map;
        Set setEntrySet;
        Object next;
        Bt4 bt4;
        C2ON c2on;
        Object value2;
        boolean z;
        LinkedHashSet linkedHashSetA1B;
        List list;
        switch (this.f1559$t) {
            case 0:
                C0WC c0wc3 = ((C24456Bg5) this.A00).A02.A00.A03;
                do {
                    value2 = c0wc3.getValue();
                    BTJ btj = (BTJ) value2;
                    z = !btj.A02;
                    linkedHashSetA1B = AbstractC165607oQ.A1B();
                    list = (List) btj.A00;
                    C24750yX.A0G(list, 2);
                } while (!c0wc3.AH4(value2, new BTJ(list, linkedHashSetA1B, z)));
                return C0Es.A00;
            case 1:
                DA3 da3A0X = AbstractC22358AkJ.A0X(((C25194Brz) this.A00).A03);
                C2ON c2on2 = C2ON.A04;
                c56332fOA08 = DA3.A01(da3A0X);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22359AkK.A1E(c2on2, c56332fOA08, "ai_home_create_entry_shown");
                    c56332fOA08.Beo();
                }
                return C0Es.A00;
            case 2:
                DAQ daq = DAQ.A05;
                DAQ.A01("ui_render", 283782488);
                daq.A04(C0RG.A00, null);
                return C0Es.A00;
            case 3:
                new C49332Fj(A00(this.A00, 1));
                return C0Es.A00;
            case 4:
                C25227Bse c25227Bse = (C25227Bse) this.A00;
                CZN czn = c25227Bse.A08;
                long j = c25227Bse.A00;
                String str3 = c25227Bse.A0H;
                String str4 = c25227Bse.A0D;
                int i2 = c25227Bse.A01;
                CNF cnf = c25227Bse.A06;
                CNE cneA09 = AbstractC22362AkN.A09(c25227Bse.A0B);
                String str5 = c25227Bse.A0E;
                C07 c07 = (C07) czn;
                D9J d9j = (D9J) c07.A0B.getValue();
                AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                if (aiBotPickerEntryPointResolver != null) {
                    c2on = aiBotPickerEntryPointResolver.A00;
                    if (c2on == null) {
                        c2on = aiBotPickerEntryPointResolver.A01;
                    }
                } else {
                    c2on = null;
                }
                d9j.A03(cneA09, c2on, cnf, str3, str4, str5, i2, j);
                return C0Es.A00;
            case 5:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                c49412FrA0g.A01 = true;
                ?? r2 = (Bt3) this.A00;
                objArr = new Object[]{r2.A01, r2.A02};
                i = 7;
                bt4 = r2;
                c49412FrA0g.A02(C22602AoL.A01(bt4, i), objArr);
                return C0Es.A00;
            case 6:
                C23354B5a c23354B5a = (C23354B5a) this.A00;
                DA3 da3A0X2 = AbstractC22358AkJ.A0X(c23354B5a.A02);
                strA0v = AbstractC22356AkH.A0v(c23354B5a.A05.getValue());
                c56332fOA08 = DA3.A01(da3A0X2);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "settings_content_shown");
                    c56332fOA08.A0B("persona_id", lA0g);
                    c56332fOA08.Beo();
                }
                return C0Es.A00;
            case 7:
                C25239Bsr c25239Bsr = (C25239Bsr) this.A00;
                int[] iArr = C25239Bsr.A0O;
                C0C c0c = (C0C) c25239Bsr.A0A;
                AiBotCreationViewModel aiBotCreationViewModel = c0c.A0A;
                String str6 = null;
                if (aiBotCreationViewModel == null) {
                    Context context = c0c.A00;
                    if (context == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    Resources resources = context.getResources();
                    C23061AwO c23061AwOA04 = c0c.A0C.A04(context);
                    AbstractC22354AkF.A13(resources, c23061AwOA04, 2132018407);
                    AbstractC22355AkG.A14(resources, c23061AwOA04, 2132018410);
                    c23061AwOA04.A04();
                    c23061AwOA04.A0F(DialogInterfaceOnClickListenerC27879DBt.A00, resources.getString(2132018409));
                    DDF.A00(c23061AwOA04, resources.getString(2132018408), c0c, 6);
                    AbstractC22355AkG.A17(c23061AwOA04);
                } else {
                    C0WC c0wc4 = aiBotCreationViewModel.A0G;
                    if (c0wc4 == null || (c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc4)) == null || (c22454Alu2 = c22456AlwA0Y2.A04) == null || (map = (Map) c22454Alu2.A00) == null || (setEntrySet = map.entrySet()) == null) {
                        key = null;
                        c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
                        if (c22456AlwA03 != null && (c22454Alu = c22456AlwA03.A04) != null) {
                            str6 = c22454Alu.A06;
                        }
                        if (C24750yX.areEqual(str6, key)) {
                            C272118f.A01(67762);
                            if (C18N.A1X(AbstractC93734aB.A0o(c0c.A03, 0), 72340890083203203L)) {
                                C33331bj c33331bj = BaseMigBottomSheetDialogFragment.A00;
                                C0X0 c0x0 = c0c.A01;
                                C29682Dwb c29682DwbA01 = C29682Dwb.A01(c0c, 31);
                                C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c0c, 23);
                                String str7 = ((BQF) aiBotCreationViewModel.A0b.getValue()).A06;
                                C2ON c2on3 = aiBotCreationViewModel.A01;
                                C24750yX.A0G(c0x0, 0);
                                if (c0x0.A0a("AiBotDeletionBottomSheetFragment") == null) {
                                    AiBotDeletionBottomSheetFragment aiBotDeletionBottomSheetFragment = new AiBotDeletionBottomSheetFragment();
                                    aiBotDeletionBottomSheetFragment.A02 = c29682DwbA01;
                                    aiBotDeletionBottomSheetFragment.A03 = c22615AoZA0w;
                                    aiBotDeletionBottomSheetFragment.A01 = str7;
                                    aiBotDeletionBottomSheetFragment.A00 = c2on3;
                                    aiBotDeletionBottomSheetFragment.A1H(c0x0, "AiBotDeletionBottomSheetFragment", true);
                                }
                            }
                        }
                    } else {
                        Iterator it = setEntrySet.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((Map.Entry) next).getValue() == EnumC25983CMd.ONLY_ME) {
                                }
                            } else {
                                next = null;
                            }
                        }
                        Map.Entry entry = (Map.Entry) next;
                        if (entry != null) {
                            key = entry.getKey();
                        }
                        c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel);
                        if (c22456AlwA03 != null) {
                            str6 = c22454Alu.A06;
                        }
                        if (C24750yX.areEqual(str6, key)) {
                        }
                    }
                }
                return C0Es.A00;
            case 8:
            case 18:
            case 19:
            default:
                ((Function1) this.A00).invoke(((C27484Cvt) obj).A00());
                return C0Es.A00;
            case 9:
                C25239Bsr c25239Bsr2 = (C25239Bsr) this.A00;
                int[] iArr2 = C25239Bsr.A0O;
                AbstractC27651CzM abstractC27651CzM = c25239Bsr2.A0A;
                C22456Alw c22456Alw2 = c25239Bsr2.A06;
                strA0v = c22456Alw2 != null ? c22456Alw2.A0G : null;
                c56332fOA08 = D9Z.A01(((C0C) abstractC27651CzM).A07);
                if (C0JZ.A00(c56332fOA08)) {
                    AbstractC22352AkD.A1B(c56332fOA08, "settings_main_screen_create_profile_upsell_impression");
                    Long lA0g = strA0v == null ? null : AbstractC18180ln.A0g(strA0v);
                    c56332fOA08.A0B("persona_id", lA0g);
                    c56332fOA08.Beo();
                }
                return C0Es.A00;
            case 10:
                function0 = ((C24458Bg7) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 11:
            case 12:
            case 15:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 13:
                C0C c0c2 = (C0C) ((C24937Bnq) this.A00).A02;
                AiBotCreationViewModel aiBotCreationViewModel2 = c0c2.A0A;
                String str8 = null;
                if (aiBotCreationViewModel2 == null || (c0wc2 = aiBotCreationViewModel2.A0G) == null || (c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc2)) == null) {
                    str2 = null;
                    if (aiBotCreationViewModel2 != null) {
                    }
                    c56332fOA08 = AbstractC27651CzM.A08(c0c2);
                    if (C0JZ.A00(c56332fOA08)) {
                        c56332fOA08.A0B("persona_id", AbstractC22361AkM.A0k(c56332fOA08, "settings_ai_comments_screen_shown", str2));
                        c56332fOA08.A0C("session_id", str8);
                        c56332fOA08.Beo();
                    }
                    return C0Es.A00;
                }
                str2 = c22456AlwA0Y.A0G;
                str8 = aiBotCreationViewModel2.A0B;
                c56332fOA08 = AbstractC27651CzM.A08(c0c2);
                if (C0JZ.A00(c56332fOA08)) {
                }
                return C0Es.A00;
            case 14:
                c2jg = (C2JG) this.A00;
                objA0q = ((C27484Cvt) obj).A00();
                c2jg.A03(objA0q);
                return C0Es.A00;
            case 16:
                MediaResource mediaResource = (MediaResource) obj;
                B5Y b5y = (B5Y) this.A00;
                C0M4 c0m4 = b5y.A0B.A00;
                DA3 da3 = (DA3) c0m4.get();
                C0K4 c0k4 = b5y.A0D;
                c0k4.getValue();
                C0K4 c0k42 = b5y.A0E;
                String strA08 = AiBotCreationViewModel.A08(c0k42);
                C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
                String strA07 = AiBotCreationViewModel.A07(c0k42);
                C1NF c1nf = (C1NF) C273418w.A03(da3.A00);
                C1OD c1od = C1OD.A02;
                C62112rg c62112rgA00 = C1NF.A00(c1nf, c1od, "gen_ai_studio_msgr_creation_client_event");
                if (c62112rgA00.isSampled()) {
                    AbstractC22363AkO.A17(c2onA01, c62112rgA00, strA07, "image_upload_media_selected", strA08);
                }
                if (mediaResource == null || (uri = mediaResource.A0G) == null) {
                    B5Y.A03(b5y, 2132023716, 2132023717);
                } else {
                    C34820Gfu c34820GfuA03 = b5y.A01;
                    if (c34820GfuA03 == null) {
                        c34820GfuA03 = ((GDQ) AbstractC165617oR.A0l(b5y, 82473)).A03(b5y.requireContext(), b5y.requireContext().getString(2132023718));
                        b5y.A01 = c34820GfuA03;
                    }
                    c34820GfuA03.ABM();
                    DA3 da32 = (DA3) c0m4.get();
                    String strA082 = AiBotCreationViewModel.A08(c0k42);
                    C2ON c2onA012 = AiBotCreationViewModel.A01(c0k42);
                    String strA072 = AiBotCreationViewModel.A07(c0k42);
                    C62112rg c62112rgA002 = C1NF.A00((C1NF) C273418w.A03(da32.A00), c1od, "gen_ai_studio_msgr_creation_client_event");
                    if (c62112rgA002.isSampled()) {
                        AbstractC22363AkO.A17(c2onA012, c62112rgA002, strA072, "image_upload_media_upload_initiated", strA082);
                    }
                    C27855DAk.A00(400888951);
                    D3J d3j = b5y.A0C;
                    Object value3 = c0k4.getValue();
                    C22403Al3 c22403Al3A02 = C22403Al3.A02(b5y, uri, 27);
                    C29693Dwm c29693DwmA02 = C29693Dwm.A02(b5y, 34);
                    C29693Dwm c29693DwmA022 = C29693Dwm.A02(b5y, 35);
                    C24750yX.A0G(value3, 0);
                    C2DT c2dt = (C2DT) C272118f.A01(32785);
                    SettableFuture settableFutureA0f = C18N.A0f();
                    c2dt.A09(C2F8.A01(uri).A04(), D3J.A04).DDv(new C31710ErB(0, value3, d3j, settableFutureA0f), AbstractC93734aB.A1F(16422));
                    C2D2 c2d2 = (C2D2) settableFutureA0f.get();
                    if (c2d2 == null) {
                        c29693DwmA02.invoke();
                    } else {
                        C273418w c273418wA00 = C273518x.A00(131292);
                        L9S l9s = (L9S) C272118f.A01(131280);
                        File fileA07 = l9s.A07(L9R.ONE_DAY, C0RG.A00, "MSGR_TEMP_GENAI_IMAGE_", ".jpg");
                        if (fileA07 == null) {
                            ?? r15 = C1FJ.A01;
                            C24750yX.A0C(r15);
                            settableFuture = r15;
                        } else {
                            SettableFuture settableFutureA0f2 = C18N.A0f();
                            AbstractC93734aB.A1F(16422).execute(new RunnableC28896DiX(c2d2, l9s, c273418wA00, d3j, settableFutureA0f2, fileA07));
                            settableFuture = settableFutureA0f2;
                        }
                        d3j.A01 = settableFuture;
                        C1E6.A0E(new C28520DcA(0, c29693DwmA022, c22403Al3A02, c29693DwmA02), settableFuture, AbstractC93734aB.A1F(16422));
                    }
                    B5Y.A02(b5y);
                }
                return C0Es.A00;
            case 17:
                BsJ bsJ = (BsJ) this.A00;
                CallerContext callerContext = BsJ.A0N;
                if (!bsJ.A0H) {
                    AbstractC27651CzM abstractC27651CzM2 = bsJ.A06;
                    EnumC25960CLg enumC25960CLg = bsJ.A04;
                    LifecycleOwner lifecycleOwner = bsJ.A02;
                    String str9 = bsJ.A08;
                    C0C c0c3 = (C0C) abstractC27651CzM2;
                    C24750yX.A0G(str9, 2);
                    if (enumC25960CLg != null && lifecycleOwner != null && enumC25960CLg == EnumC25960CLg.A09) {
                        DA3 da3A0X3 = AbstractC22358AkJ.A0X(c0c3.A06);
                        AiBotCreationViewModel aiBotCreationViewModel3 = c0c3.A0A;
                        String str10 = aiBotCreationViewModel3 != null ? aiBotCreationViewModel3.A0B : null;
                        C2ON c2on4 = c0c3.A02;
                        String strA0H = aiBotCreationViewModel3 != null ? aiBotCreationViewModel3.A0H() : null;
                        C62112rg c62112rgA02 = DA3.A02(da3A0X3);
                        if (c62112rgA02.isSampled()) {
                            AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_description_refresh_suggestion_clicked");
                            AbstractC22362AkN.A1I(c62112rgA02, strA0H);
                            AbstractC22363AkO.A18(c2on4, c62112rgA02, str10);
                        }
                        if (aiBotCreationViewModel3 != null) {
                            aiBotCreationViewModel3.A0L(lifecycleOwner, str9);
                        }
                    }
                }
                return C0Es.A00;
            case 20:
                C25236Bsn c25236Bsn = (C25236Bsn) this.A00;
                int i3 = C25236Bsn.A0K;
                if (!c25236Bsn.A0F) {
                    c25236Bsn.A04.A0F(EnumC25960CLg.A02, EnumC25885CIf.A02);
                }
                return C0Es.A00;
            case 21:
                C25236Bsn c25236Bsn2 = (C25236Bsn) this.A00;
                int i4 = C25236Bsn.A0K;
                c25236Bsn2.A04.A0H(EnumC25960CLg.A02, EnumC25885CIf.A02, C29170DoH.A00, C29171DoI.A00);
                return C0Es.A00;
            case 22:
                C25236Bsn c25236Bsn3 = (C25236Bsn) this.A00;
                int i5 = C25236Bsn.A0K;
                if (!c25236Bsn3.A0F) {
                    c25236Bsn3.A04.A0G(EnumC25960CLg.A02, EnumC25885CIf.A02);
                }
                return C0Es.A00;
            case 23:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                ?? r22 = (C25252Bt7) this.A00;
                objArr = new Object[]{r22.A02, r22.A03};
                i = 11;
                bt4 = r22;
                c49412FrA0g.A02(C22602AoL.A01(bt4, i), objArr);
                return C0Es.A00;
            case 24:
                function0 = ((C24460Bg9) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case 25:
                C5TO c5to = (C5TO) obj;
                C23103AxA c23103AxA = (C23103AxA) this.A00;
                c23103AxA.A05 = c5to;
                if (c5to != null || c23103AxA.A08) {
                    C23103AxA.A00(c23103AxA);
                } else {
                    c23103AxA.A08 = true;
                    C29037Dlz.A01(c23103AxA, ViewModelKt.getViewModelScope(c23103AxA), 4);
                }
                return C0Es.A00;
            case 26:
            case 27:
                C24750yX.A0G(obj, 0);
                ViewModel viewModel = (ViewModel) this.A00;
                C29038Dm0.A00(obj, viewModel, ViewModelKt.getViewModelScope(viewModel), 11);
                return C0Es.A00;
            case 28:
                boolean zA1U = AnonymousClass001.A1U(obj);
                UgcBotCreationProfileBottomSheetFragment ugcBotCreationProfileBottomSheetFragment = (UgcBotCreationProfileBottomSheetFragment) this.A00;
                C33331bj c33331bj2 = BaseMigBottomSheetDialogFragment.A00;
                D9Z d9z = (D9Z) C273418w.A0D(ugcBotCreationProfileBottomSheetFragment.A02);
                String str11 = ugcBotCreationProfileBottomSheetFragment.A01;
                C56332fO c56332fOA02 = D9Z.A02(d9z);
                boolean zA00 = C0JZ.A00(c56332fOA02);
                if (zA1U) {
                    if (zA00) {
                        str = "creation_profile_eligible_toggle_on_click";
                        AbstractC22356AkH.A18(c56332fOA02, AbstractC22361AkM.A0k(c56332fOA02, str, str11));
                    }
                    c0wc = AbstractC22353AkE.A0Z(ugcBotCreationProfileBottomSheetFragment.A03).A0G;
                    do {
                        value = c0wc.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(new C194979Hm(c22456Alw.A00.A00, zA1U, 1), null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -8193, 1, false, false, false, false, false, false, false) : null));
                } else {
                    if (zA00) {
                        str = "creation_profile_eligible_toggle_off_click";
                        AbstractC22356AkH.A18(c56332fOA02, AbstractC22361AkM.A0k(c56332fOA02, str, str11));
                    }
                    c0wc = AbstractC22353AkE.A0Z(ugcBotCreationProfileBottomSheetFragment.A03).A0G;
                    do {
                        value = c0wc.getValue();
                        c22456Alw = (C22456Alw) value;
                    } while (!c0wc.AH4(value, c22456Alw != null ? C22456Alw.A00(new C194979Hm(c22456Alw.A00.A00, zA1U, 1), null, null, null, null, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -8193, 1, false, false, false, false, false, false, false) : null));
                }
                return C0Es.A00;
            case 29:
                c2jg = (C2JG) this.A00;
                objA0q = AbstractC22353AkE.A0q(AbstractC165627oS.A1Y(c2jg));
                c2jg.A03(objA0q);
                return C0Es.A00;
            case 30:
                MediaResource mediaResource2 = (MediaResource) obj;
                C24750yX.A0G(mediaResource2, 0);
                AiBotCreationViewModel aiBotCreationViewModel4 = ((C0C) this.A00).A0A;
                if (aiBotCreationViewModel4 != null) {
                    String strA03 = C24750yX.A03(mediaResource2.A0G);
                    String str12 = mediaResource2.A0j;
                    if (str12 == null) {
                        str12 = "";
                    }
                    String str13 = mediaResource2.A0k;
                    if (str13 == null) {
                        str13 = "";
                    }
                    AbstractC42681u7.A02(null, null, new AiBotCreationViewModel$updateAvatarImage$1(aiBotCreationViewModel4, strA03, str13, null, str12, null, null, null, true), ViewModelKt.getViewModelScope(aiBotCreationViewModel4), 3);
                    C22438Alc.A00(aiBotCreationViewModel4, null, ViewModelKt.getViewModelScope(aiBotCreationViewModel4), 2, false);
                }
                return C0Es.A00;
            case 31:
                MediaResource mediaResource3 = (MediaResource) obj;
                C24750yX.A0G(mediaResource3, 0);
                C0C.A04((C0C) this.A00, mediaResource3, null);
                return C0Es.A00;
            case 32:
                c49412FrA0g = AbstractC22355AkG.A0g(obj);
                c49412FrA0g.A01 = true;
                Bt4 bt42 = (Bt4) this.A00;
                objArr = new Object[]{bt42.A01, bt42.A02};
                i = 16;
                bt4 = bt42;
                c49412FrA0g.A02(C22602AoL.A01(bt4, i), objArr);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((C23341B4m) this.A00).A0c.CLr(AnonymousClass001.A1U(obj));
                return C0Es.A00;
            case 34:
                C81093pf c81093pfA0O = AbstractC22357AkI.A0O(((B6C) this.A00).qplLogger$delegate);
                c81093pfA0O.A03 = true;
                c81093pfA0O.A0D("image_load_completed");
                C81093pf.A01(c81093pfA0O);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((C25015Bp6) this.A00).A00;
                function0.invoke();
                return C0Es.A00;
            case 36:
                function0 = ((C24820Blx) this.A00).A09;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return ((C24820Blx) this.A00).A07;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                function0 = ((C24983Boa) this.A00).A03;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                function0 = ((C24801Ble) this.A00).A06;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                function0 = ((C24801Ble) this.A00).A07;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C27215Cqk c27215Cqk = ((C24170BbT) this.A00).A01;
                C23341B4m c23341B4m = c27215Cqk.A00;
                C23341B4m.A04(c23341B4m).A03(c23341B4m.getViewLifecycleOwner(), c27215Cqk.A01, c27215Cqk.A02, false);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((EB1) this.A00).CMl();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                ((EB1) this.A00).CMp();
                return C0Es.A00;
            case 44:
                ((EB1) this.A00).Bop();
                return C0Es.A00;
            case 45:
                ((EB1) this.A00).Bq0();
                return C0Es.A00;
            case 46:
                ((EB1) this.A00).ByF();
                return C0Es.A00;
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((EB1) this.A00).CGs();
                return C0Es.A00;
            case 49:
                function0 = ((C25127Bqu) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
        }
    }
}
