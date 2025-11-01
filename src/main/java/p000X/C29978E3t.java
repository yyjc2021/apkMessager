package p000X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbui.widget.facepile.FacepileView;
import com.facebook.litho.LithoView;
import com.facebook.messaging.graph.usercontrols.hidecontact.confirmationview.nux.HideContactNuxFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.pando.PandoGraphQLRequest;
import com.facebook.payments.dcp.xapp.cache.coro.InAppPurchasesPrefetchCacheCoro;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePrompt;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.presence.note.music.player.NotesMusicGrootComponent$Companion;
import com.facebook.presence.note.p096ui.creation.NotesCreationFragment;
import com.facebook.user.model.User;
import com.google.common.util.concurrent.ListenableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.E3t */
/* loaded from: classes6.dex */
public final class C29978E3t extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1570$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29978E3t(NEj nEj, List list, int i) {
        super(1);
        this.f1570$t = i;
        switch (i) {
            case 12:
            case 13:
            case 14:
                this.A01 = nEj;
                this.A00 = list;
                break;
            default:
                this.A00 = nEj;
                this.A01 = list;
                break;
        }
    }

    public static C29978E3t A00(Object obj, Object obj2, int i) {
        return new C29978E3t(i, obj, obj2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:338:0x03ec  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C41681s6 c41681s6A0R;
        C57162hE c57162hE;
        String str;
        CXy cXy;
        EnumC131656Hr enumC131656Hr;
        EnumC56827SXp enumC56827SXp;
        long j;
        long jA00;
        long j2;
        boolean z;
        int i;
        C81433qH c81433qH;
        C2KN c2knA05;
        C2KO c2ko;
        C2KS c2ks;
        Function2 function2;
        Object obj2;
        Object objA00;
        Function1 function1;
        Object objA0g;
        long j3;
        C81433qH c81433qH2;
        EnumC131656Hr enumC131656Hr2;
        EnumC56827SXp enumC56827SXp2;
        long jA0B;
        C2KO c2ko2;
        C2KS c2ks2;
        EnumC81693qi enumC81693qi;
        EnumC53342Zk enumC53342Zk;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        long j4;
        C4b5 c4b5A0F;
        View.OnClickListener onClickListener;
        ECD ecd;
        int i3;
        Object[] objArr;
        String str2;
        CHM chm;
        int iOrdinal;
        MVP mvp;
        C4A5 c4a5;
        long j5;
        boolean zA1X;
        OYN oyn;
        switch (this.f1570$t) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                C41681s6 c41681s6 = (C41681s6) this.A00;
                if (c41681s6.A02 != null) {
                    c41681s6.A0S(AbstractC22360AkL.A0S(bool), "updateState:MessengerBugReporterMenuComponent.updateIsRageShakeEnabled");
                }
                C48c c48cEdit = C18P.A0W().edit();
                C28051Cd c28051Cd = AbstractC33621Fsg.A01;
                C24750yX.A0D(c28051Cd);
                C18N.A1I(c48cEdit, c28051Cd, zBooleanValue);
                return C0Es.A00;
            case 1:
                ((C479529d) this.A01).A00.setFuture((ListenableFuture) ((Function1) this.A00).invoke(obj));
                return C0Es.A00;
            case 2:
                mvp = (MVP) obj;
                C24750yX.A0G(mvp, 0);
                oyn = (NtU) this.A01;
                AbstractC47259Mf8.A00(mvp, oyn);
                mvp.A01 = (C5GU) this.A00;
                return C0Es.A00;
            case 3:
                mvp = (MVP) obj;
                C24750yX.A0G(mvp, 0);
                C28295DTp c28295DTp = ((C26129CTa) this.A01).A01;
                mvp.A00 = c28295DTp;
                mvp.A02 = new NtC(0);
                mvp.A03 = new NtJ();
                mvp.A05 = C18N.A1X(c28295DTp.A01, 72342586594829210L);
                zA1X = C18N.A1X(c28295DTp.A01, 72342586594894747L);
                mvp.A06 = zA1X;
                mvp.A01 = (C5GU) this.A00;
                return C0Es.A00;
            case 4:
                mvp = (MVP) obj;
                C24750yX.A0G(mvp, 0);
                oyn = (NtV) this.A01;
                AbstractC47259Mf8.A00(mvp, oyn);
                mvp.A01 = (C5GU) this.A00;
                return C0Es.A00;
            case 5:
                mvp = (MVP) obj;
                C24750yX.A0G(mvp, 0);
                Nt6 nt6 = ((MV8) this.A01).A04;
                C24750yX.A0G(nt6, 0);
                mvp.A00 = nt6;
                mvp.A02 = new NtC(2);
                c4a5 = nt6.A00;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) c4a5;
                int iAxI = (int) mobileConfigUnsafeContext.AxI(72622953469576411L);
                C28296DTq c28296DTq = new C28296DTq();
                c28296DTq.A00 = iAxI;
                c28296DTq.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mvp.A04 = C24750yX.A07(c28296DTq);
                mvp.A05 = mobileConfigUnsafeContext.Ac4(72341478493723611L);
                j5 = 72341478493789148L;
                zA1X = C18N.A1X(c4a5, j5);
                mvp.A06 = zA1X;
                mvp.A01 = (C5GU) this.A00;
                return C0Es.A00;
            case 6:
                mvp = (MVP) obj;
                C24750yX.A0G(mvp, 0);
                Nt7 nt7 = ((C46864MTo) this.A01).A02;
                C24750yX.A0G(nt7, 0);
                mvp.A00 = nt7;
                mvp.A02 = new NtC(3);
                C28296DTq c28296DTq2 = new C28296DTq();
                c28296DTq2.A00 = Integer.MAX_VALUE;
                c28296DTq2.A01 = true;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                mvp.A04 = C24750yX.A07(c28296DTq2);
                c4a5 = nt7.A01;
                mvp.A05 = C18N.A1X(c4a5, 72342479220646715L);
                j5 = 72342479220712252L;
                zA1X = C18N.A1X(c4a5, j5);
                mvp.A06 = zA1X;
                mvp.A01 = (C5GU) this.A00;
                return C0Es.A00;
            case 7:
                EnumC39771Iue enumC39771Iue = (EnumC39771Iue) obj;
                if (enumC39771Iue != null && (iOrdinal = enumC39771Iue.ordinal()) != -1) {
                    if (iOrdinal == 0) {
                        ((View) this.A00).setVisibility(8);
                    } else {
                        if (iOrdinal != 1 && iOrdinal != 2) {
                            throw C18N.A16();
                        }
                        ((View) this.A00).setVisibility(0);
                        AbstractC22353AkE.A0k(((C23070Awb) this.A01).A01).A01(new CDE(C0RG.A00));
                    }
                }
                return C0Es.A00;
            case 8:
                BTF btf = (BTF) obj;
                try {
                    C23070Awb c23070Awb = (C23070Awb) this.A01;
                    C23887BPo c23887BPo = (C23887BPo) C23133Axk.A00(c23070Awb.A02).A05;
                    Fragment fragment = c23070Awb.mParentFragment;
                    InterfaceC30053E6q interfaceC30053E6q = null;
                    if ((fragment instanceof CHM) && (chm = (CHM) fragment) != null) {
                        if (chm instanceof CDA) {
                            interfaceC30053E6q = ((CDA) chm).A03;
                        } else {
                            CD4 cd4 = (CD4) chm;
                            interfaceC30053E6q = cd4 instanceof CD3 ? ((CD3) cd4).A02 : cd4.A02;
                        }
                    }
                    if (c23887BPo != null && btf != null && interfaceC30053E6q != null) {
                        CVX cvx = new CVX();
                        cvx.A03 = c23070Awb;
                        cvx.A04 = interfaceC30053E6q;
                        C29689Dwi c29689DwiA01 = C29689Dwi.A01(cvx, 14);
                        Integer num = C0RG.A0C;
                        C0K4 c0k4A00 = C29689Dwi.A00(num, c29689DwiA01, 15);
                        cvx.A06 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A00, 16), C29679DwY.A00(c23070Awb, c0k4A00, 9), C29679DwY.A00(c0k4A00, null, 8), AbstractC93734aB.A1G(C23133Axk.class));
                        C0K4 c0k4A002 = C29689Dwi.A00(num, C29689Dwi.A01(cvx, 13), 17);
                        cvx.A05 = AbstractC22352AkD.A0C(C29689Dwi.A01(c0k4A002, 18), C29679DwY.A00(c23070Awb, c0k4A002, 11), C29679DwY.A00(c0k4A002, null, 10), AbstractC93734aB.A1G(C23105AxC.class));
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c23070Awb.A00 = cvx;
                        View view = (View) this.A00;
                        Context contextRequireContext = c23070Awb.requireContext();
                        C24750yX.A0G(view, 0);
                        int i4 = btf.A00;
                        if (i4 != 0) {
                            AbstractC22353AkE.A0k(cvx.A05).A01(CDK.A00);
                            C23887BPo c23887BPo2 = (C23887BPo) C23133Axk.A00(cvx.A06).A05;
                            if (c23887BPo2 != null) {
                                View viewFindViewById = view.findViewById(c23887BPo2.A02);
                                cvx.A01 = viewFindViewById;
                                if (viewFindViewById == null) {
                                    str2 = "layout";
                                } else {
                                    viewFindViewById.setVisibility(0);
                                    cvx.A00 = view.findViewById(c23887BPo2.A01);
                                    cvx.A02 = (TextView) view.findViewById(c23887BPo2.A00);
                                    List list = (List) btf.A01;
                                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        String str3 = ((BRZ) it.next()).A02;
                                        if (str3 != null) {
                                            arrayListA0t.add(AbstractC93734aB.A0F(str3));
                                        }
                                    }
                                    View view2 = cvx.A00;
                                    if (view2 == null) {
                                        str2 = "facepileView";
                                    } else {
                                        if (view2 instanceof FacepileView) {
                                            ((FacepileView) view2).A07(arrayListA0t);
                                        }
                                        if (list.size() == 1) {
                                            i3 = c23887BPo2.A03;
                                            objArr = new Object[]{((BRZ) list.get(0)).A01};
                                        } else {
                                            if (list.size() == 2) {
                                                i3 = c23887BPo2.A04;
                                            } else if (list.size() == 3) {
                                                i3 = c23887BPo2.A05;
                                            } else {
                                                i3 = c23887BPo2.A06;
                                                objArr = new Object[]{((BRZ) list.get(0)).A01, ((BRZ) list.get(1)).A01, Integer.valueOf(i4 - 2)};
                                            }
                                            objArr = new Object[]{((BRZ) list.get(0)).A01, ((BRZ) list.get(1)).A01};
                                        }
                                        String string = contextRequireContext.getString(i3, objArr);
                                        TextView textView = cvx.A02;
                                        if (textView == null) {
                                            str2 = "facepileContextTextView";
                                        } else {
                                            textView.setText(string);
                                            AbstractC22353AkE.A0k(cvx.A05).A01(new C51805P3m(C18O.A0x("totalOnboardedUsers", String.valueOf(i4))));
                                        }
                                    }
                                }
                                C24750yX.A0O(str2);
                                throw C0RU.createAndThrow();
                            }
                        }
                    }
                } catch (Throwable th) {
                    C23105AxC.A00(th, ((C23070Awb) this.A01).A01);
                }
                return C0Es.A00;
            case 9:
                Object objA0j = AbstractC22357AkI.A0j((AbstractC63202tV) obj, 0);
                if (objA0j == null) {
                    throw AnonymousClass001.A0O();
                }
                Application application = (Application) objA0j;
                AbstractC26202CYj abstractC26202CYj = (AbstractC26202CYj) this.A00;
                EAN ean = (EAN) this.A01;
                C18Q.A0W(application, abstractC26202CYj, ean);
                return new CDB(application, abstractC26202CYj, new C28303DTx(), ean);
            case 10:
                C24750yX.A0G(obj, 0);
                return ((PandoGraphQLRequest) this.A01).responseConstructor.invoke(((Function1) this.A00).invoke(obj));
            case 11:
                C4b5 c4b5A0F2 = AbstractC165617oR.A0F(obj);
                IPI ipi = (IPI) this.A01;
                Map map = ipi.A02;
                MG2 mg2 = ipi.A01;
                View viewA00 = c4b5A0F2.A00();
                if (map.containsKey(mg2)) {
                    Object obj3 = map.get(mg2);
                    C24750yX.A0F(obj3);
                    ((NFz) obj3).A04().onClick(viewA00);
                }
                return C0Es.A00;
            case 12:
                InterfaceC50433OSm interfaceC50433OSm = (InterfaceC50433OSm) obj;
                C24750yX.A0G(interfaceC50433OSm, 0);
                interfaceC50433OSm.CMj((NEj) this.A01, (List) this.A00);
                return C0Es.A00;
            case 13:
                InterfaceC50434OSn interfaceC50434OSn = (InterfaceC50434OSn) obj;
                C24750yX.A0G(interfaceC50434OSn, 0);
                interfaceC50434OSn.CNQ((NEj) this.A01, (List) this.A00);
                return C0Es.A00;
            case 14:
                InterfaceC50435OSo interfaceC50435OSo = (InterfaceC50435OSo) obj;
                C24750yX.A0G(interfaceC50435OSo, 0);
                interfaceC50435OSo.CNZ((NEj) this.A01, (List) this.A00);
                return C0Es.A00;
            case 15:
                InterfaceC50437OSq interfaceC50437OSq = (InterfaceC50437OSq) obj;
                C24750yX.A0G(interfaceC50437OSq, 0);
                interfaceC50437OSq.CUr((NEj) this.A00, (List) this.A01);
                return C0Es.A00;
            case 16:
                InAppPurchasesPrefetchCacheCoro inAppPurchasesPrefetchCacheCoro = (InAppPurchasesPrefetchCacheCoro) this.A01;
                if (C24750yX.areEqual(this.A00, inAppPurchasesPrefetchCacheCoro.A02) && (ecd = inAppPurchasesPrefetchCacheCoro.A00) != null) {
                    ((AbstractC879847y) ecd).A0U(obj);
                }
                C104524v2 c104524v2 = inAppPurchasesPrefetchCacheCoro.A01;
                if (c104524v2 != null) {
                    AbstractC26547CfV.A00(c104524v2, C0RG.A1G, C18O.A0x(MJX.A0G.value, inAppPurchasesPrefetchCacheCoro.A03));
                }
                return C0Es.A00;
            case 17:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C38431ILc) this.A01).A00;
                View viewA002 = c4b5A0F.A00();
                if (onClickListener != null) {
                    onClickListener.onClick(viewA002);
                }
                return C0Es.A00;
            case 18:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C38432ILd) this.A01).A00;
                View viewA0022 = c4b5A0F.A00();
                if (onClickListener != null) {
                }
                return C0Es.A00;
            case 19:
                User user = (User) obj;
                C24750yX.A0G(user, 0);
                ((C34156G9t) AbstractC272018e.A05(99174)).A00((Context) this.A00, (FbUserSession) this.A01, user, "notes_mention");
                return C0Es.A00;
            case 20:
                C24742Bkh c24742Bkh = (C24742Bkh) this.A01;
                C1075453g c1075453g = (C1075453g) this.A00;
                AbstractC22361AkM.A1J(c1075453g);
                c1075453g.A01(null);
                NotesMusicGrootComponent$Companion.A00(c24742Bkh.A03, c24742Bkh.A06);
                return C0Es.A00;
            case 21:
                ((C25176Brh) this.A01).A05.invoke(obj, AbstractC22354AkF.A0w(this.A00));
                return C0Es.A00;
            case 22:
                int iA01 = AnonymousClass001.A01(obj);
                C25176Brh c25176Brh = (C25176Brh) this.A01;
                function2 = c25176Brh.A04;
                obj2 = c25176Brh.A03.get(iA01);
                objA00 = AbstractC22354AkF.A0w(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 23:
                if (AbstractC22359AkK.A01((C112665Pu) obj) == 2) {
                    C1075453g c1075453g2 = (C1075453g) this.A01;
                    if (!AbstractC22360AkL.A1X(c1075453g2)) {
                        c1075453g2.A00();
                        ((C27541Cwy) this.A00).A00(C0Es.A00);
                    }
                }
                return false;
            case 24:
                C25224Bsb c25224Bsb = (C25224Bsb) this.A01;
                if (c25224Bsb.A08 == C0RG.A01) {
                    C81443qI.A02(null, null, c25224Bsb.A01, null, c25224Bsb.A02, C2KN.A0M, C2KO.A0g, C2KS.A0V, (C81443qI) this.A00, null, null, Long.valueOf(c25224Bsb.A06.A01), null, null, null, null);
                }
                return C0Es.A00;
            case 25:
                C2JG c2jg = (C2JG) this.A00;
                if (AbstractC165627oS.A1Y(c2jg)) {
                    c2jg.A02();
                    C24976BoT c24976BoT = (C24976BoT) this.A01;
                    long j6 = C24976BoT.A04;
                    C23353B4z c23353B4z = c24976BoT.A02.A00;
                    int i5 = C23353B4z.A0H;
                    C30601EVp c30601EVp = c23353B4z.A04;
                    if (c30601EVp != null) {
                        c30601EVp.A1Y("");
                    }
                    InputMethodManager inputMethodManager = c23353B4z.A01;
                    if (inputMethodManager == null) {
                        str = "inputMethodManager";
                        C24750yX.A0O(str);
                        throw C0RU.createAndThrow();
                    }
                    LithoView lithoView = c23353B4z.A03;
                    inputMethodManager.hideSoftInputFromWindow(lithoView != null ? lithoView.getWindowToken() : null, 0);
                } else {
                    C24976BoT c24976BoT2 = (C24976BoT) this.A01;
                    long j7 = C24976BoT.A04;
                    c24976BoT2.A02.A00.Bqr();
                }
                return C0Es.A00;
            case 26:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C25253Bt8 c25253Bt8 = (C25253Bt8) this.A01;
                c49412FrA0g.A02(new C22449Alp(18, this.A00, c25253Bt8), new Object[]{c25253Bt8.A02, c25253Bt8.A01, Long.valueOf(c25253Bt8.A00)});
                return C0Es.A00;
            case 27:
                C24853BmU c24853BmU = (C24853BmU) this.A01;
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) this.A00;
                AbstractC272018e.A05(147806);
                Context contextA00 = AbstractC480329m.A00(interfaceC881248q);
                User user2 = c24853BmU.A0B;
                FbUserSession fbUserSession = c24853BmU.A04;
                C24750yX.A0J(user2, fbUserSession);
                C271918d c271918dA0J = AbstractC22352AkD.A0J(contextA00, 83291);
                C271918d c271918dA0J2 = AbstractC22352AkD.A0J(contextA00, 147797);
                C27791Ba.A00(contextA00, 83309);
                DNY dny = new DNY(c24853BmU);
                C0X0 c0x0 = c24853BmU.A01;
                i2 = c24853BmU.A00;
                enumC53342Zk = c24853BmU.A06;
                int iOrdinal2 = enumC53342Zk.ordinal();
                C2w4 c2w4 = iOrdinal2 != 0 ? iOrdinal2 != 2 ? C2w4.NONE : C2w4.RECENTLY_ACTIVE : C2w4.ACTIVE_NOW;
                C24750yX.A0G(c0x0, 0);
                c271918dA0J2.get();
                N15 n15 = new N15(contextA00, fbUserSession, user2, 0);
                if (C273418w.A0B(((C27755D2q) AbstractC272018e.A07(contextA00, 83283)).A00).Ac7(C27755D2q.A01, true)) {
                    HideContactNuxFragment hideContactNuxFragmentA00 = AbstractC26413Cd4.A00(c2w4, user2, "note_consumption", i2);
                    hideContactNuxFragmentA00.A04 = n15;
                    hideContactNuxFragmentA00.A03 = dny;
                    hideContactNuxFragmentA00.A0x(c0x0, "hide_contact_confirmation_nux_fragment");
                } else {
                    c271918dA0J.get();
                    D0Y.A00(contextA00, c2w4, fbUserSession, dny, n15, user2, "note_consumption", i2);
                }
                c24853BmU.A0C.invoke();
                c81433qH2 = c24853BmU.A09;
                enumC131656Hr2 = c24853BmU.A02;
                enumC56827SXp2 = c24853BmU.A03;
                boolean z5 = c24853BmU.A0E;
                Note note = c24853BmU.A08;
                j3 = note.A05;
                jA0B = AbstractC22358AkJ.A0B(user2);
                long j8 = note.A07;
                c2ko2 = C2KO.A08;
                c2ks2 = C2KS.A12;
                enumC81693qi = EnumC81693qi.A0z;
                z3 = z5;
                z4 = c24853BmU.A0D;
                z2 = false;
                j4 = j8;
                c81433qH2.A0E(enumC81693qi, enumC131656Hr2, c2ko2, enumC56827SXp2, c2ks2, enumC53342Zk, i2, j3, jA0B, j4, z3, z4, z2);
                return C0Es.A00;
            case 28:
                C24853BmU c24853BmU2 = (C24853BmU) this.A01;
                HRJ hrj = (HRJ) AbstractC22355AkG.A0q((InterfaceC881248q) this.A00, 65696);
                C0X0 c0x02 = c24853BmU2.A01;
                ThreadKey threadKey = c24853BmU2.A05;
                Note note2 = c24853BmU2.A08;
                j3 = note2.A05;
                hrj.D9o(c0x02, threadKey, Long.valueOf(j3));
                c24853BmU2.A0C.invoke();
                c81433qH2 = c24853BmU2.A09;
                enumC131656Hr2 = c24853BmU2.A02;
                enumC56827SXp2 = c24853BmU2.A03;
                boolean z6 = c24853BmU2.A0E;
                jA0B = AbstractC22358AkJ.A0B(c24853BmU2.A0B);
                long j9 = note2.A07;
                c2ko2 = C2KO.A08;
                c2ks2 = C2KS.A0X;
                enumC81693qi = EnumC81693qi.A1V;
                enumC53342Zk = c24853BmU2.A06;
                boolean z7 = c24853BmU2.A0D;
                i2 = c24853BmU2.A00;
                z2 = false;
                z3 = z6;
                z4 = z7;
                j4 = j9;
                c81433qH2.A0E(enumC81693qi, enumC131656Hr2, c2ko2, enumC56827SXp2, c2ks2, enumC53342Zk, i2, j3, jA0B, j4, z3, z4, z2);
                return C0Es.A00;
            case 29:
                C25145BrC c25145BrC = (C25145BrC) this.A01;
                EB2 eb2 = c25145BrC.A0C;
                eb2.BSI();
                if (c25145BrC.A0A.A0A && c25145BrC.A0M) {
                    C1071651o c1071651o = c25145BrC.A05;
                    if ((c1071651o != null ? c1071651o.A00 : null) == C0RG.A00) {
                        ((C2JG) this.A00).A02();
                        eb2.CGW();
                    }
                }
                return C0Es.A00;
            case 30:
                C24797Bla c24797Bla = (C24797Bla) this.A01;
                C2H4 c2h4 = (C2H4) this.A00;
                C81433qH c81433qH3 = c24797Bla.A07;
                long j10 = c24797Bla.A01;
                c81433qH3.A0G(C2KO.A08, C2KS.A0i, j10, c24797Bla.A00);
                AbstractC26556Cfe.A00(AbstractC22353AkE.A09(c2h4), c24797Bla.A02, c24797Bla.A04, c24797Bla.A06, C29685Dwe.A01(c24797Bla, 23), j10);
                return C0Es.A00;
            case 31:
                C24797Bla c24797Bla2 = (C24797Bla) this.A01;
                C2H4 c2h42 = (C2H4) this.A00;
                C81433qH c81433qH4 = c24797Bla2.A07;
                long j11 = c24797Bla2.A01;
                c81433qH4.A0H(C2KS.A0i, j11, c24797Bla2.A00);
                ((HRJ) AbstractC22355AkG.A0q(c2h42, 65696)).D9o(c24797Bla2.A03, c24797Bla2.A05, Long.valueOf(j11));
                function1 = c24797Bla2.A08;
                objA0g = C18N.A0g();
                function1.invoke(objA0g);
                return C0Es.A00;
            case 32:
                C24703Bk4 c24703Bk4 = (C24703Bk4) this.A01;
                HRJ hrj2 = (HRJ) AbstractC22355AkG.A0q((InterfaceC881248q) this.A00, 65696);
                C81433qH c81433qH5 = c24703Bk4.A05;
                NotePromptResponse notePromptResponse = c24703Bk4.A04;
                long j12 = notePromptResponse.A01;
                c81433qH5.A0H(C2KS.A0j, j12, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03)));
                hrj2.D9o(c24703Bk4.A00, c24703Bk4.A02, Long.valueOf(j12));
                c24703Bk4.A06.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C4b5 c4b5 = (C4b5) obj;
                C24750yX.A0G(c4b5, 0);
                C24297BdW c24297BdW = (C24297BdW) this.A01;
                if (C18N.A1X(AbstractC93734aB.A0o(c24297BdW.A00, 0), 72340576556750386L)) {
                    AbstractC41812Jo5.A01(c4b5.A00(), 1);
                }
                function2 = c24297BdW.A02;
                obj2 = c24297BdW.A01;
                objA00 = c4b5.A00();
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 34:
                C24704Bk5 c24704Bk5 = (C24704Bk5) this.A01;
                c24704Bk5.A06.invoke();
                Note note3 = c24704Bk5.A02;
                if (note3 == null || !c24704Bk5.A05.isEmpty()) {
                    if (note3 != null) {
                        cXy = (CXy) this.A00;
                        BS3 bs3 = c24704Bk5.A03;
                        enumC131656Hr = bs3.A02;
                        enumC56827SXp = bs3.A03;
                        boolean z8 = bs3.A0A;
                        j = note3.A05;
                        jA00 = BS3.A00(bs3);
                        j2 = note3.A07;
                        z = bs3.A09;
                        i = bs3.A00;
                        C24750yX.A0G(enumC131656Hr, 0);
                        c81433qH = (C81433qH) C273418w.A0D(cXy.A00);
                        c2knA05 = AbstractC22354AkF.A05(z8 ? 1 : 0);
                        c2ko = C2KO.A05;
                        c2ks = C2KS.A0B;
                    }
                    return C0Es.A00;
                }
                cXy = (CXy) this.A00;
                BS3 bs32 = c24704Bk5.A03;
                enumC131656Hr = bs32.A02;
                enumC56827SXp = bs32.A03;
                boolean z9 = bs32.A0A;
                j = note3.A05;
                jA00 = BS3.A00(bs32);
                j2 = note3.A07;
                z = bs32.A09;
                i = bs32.A00;
                C24750yX.A0G(enumC131656Hr, 0);
                c81433qH = (C81433qH) C273418w.A0D(cXy.A00);
                c2knA05 = AbstractC22354AkF.A05(z9 ? 1 : 0);
                c2ko = C2KO.A05;
                c2ks = C2KS.A06;
                EnumC81693qi enumC81693qi2 = EnumC81693qi.A21;
                C273418w.A0D(cXy.A00);
                C81433qH.A02(enumC81693qi2, enumC131656Hr, c2knA05, c2ko, enumC56827SXp, EnumC81763qp.SELF, c2ks, c81433qH, Integer.valueOf(i), Long.valueOf(j), jA00, j2, z);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24704Bk5 c24704Bk52 = (C24704Bk5) this.A01;
                Note note4 = c24704Bk52.A02;
                if (note4 != null) {
                    CXy cXy2 = (CXy) this.A00;
                    BS3 bs33 = c24704Bk52.A03;
                    EnumC131656Hr enumC131656Hr3 = bs33.A02;
                    EnumC56827SXp enumC56827SXp3 = bs33.A03;
                    boolean z10 = bs33.A0A;
                    long j13 = note4.A05;
                    long jA002 = BS3.A00(bs33);
                    long j14 = note4.A07;
                    boolean z11 = bs33.A09;
                    int i6 = bs33.A00;
                    C24750yX.A0G(enumC131656Hr3, 0);
                    C81433qH c81433qH6 = (C81433qH) C273418w.A0D(cXy2.A00);
                    C2KL c2kl = C2KL.ONE_PX_IMPRESSION;
                    C2KN c2knA052 = AbstractC22354AkF.A05(z10 ? 1 : 0);
                    C2KO c2ko3 = C2KO.A05;
                    C2KS c2ks3 = C2KS.A06;
                    EnumC81693qi enumC81693qi3 = EnumC81693qi.A21;
                    C273418w.A0D(cXy2.A00);
                    c81433qH6.A0D(enumC81693qi3, enumC131656Hr3, c2knA052, c2ko3, enumC56827SXp3, EnumC81763qp.SELF, c2ks3, c2kl, i6, j13, jA002, j14, z11);
                }
                return C0Es.A00;
            case 36:
                C24750yX.A0G(obj, 0);
                C81433qH c81433qH7 = (C81433qH) this.A00;
                C24775BlE c24775BlE = (C24775BlE) this.A01;
                BS3 bs34 = c24775BlE.A03;
                EnumC131656Hr enumC131656Hr4 = bs34.A02;
                EnumC56827SXp enumC56827SXp4 = bs34.A03;
                boolean z12 = bs34.A0A;
                Note note5 = c24775BlE.A02;
                long j15 = note5.A05;
                long jA003 = BS3.A00(bs34);
                long j16 = note5.A07;
                boolean z13 = bs34.A09;
                int i7 = bs34.A00;
                C2KS c2ks4 = C2KS.A0X;
                C24750yX.A0G(enumC131656Hr4, 0);
                c81433qH7.A0D(null, enumC131656Hr4, AbstractC22354AkF.A05(z12 ? 1 : 0), C2KO.A0i, enumC56827SXp4, EnumC81763qp.SELF, c2ks4, C2KL.ONE_PX_IMPRESSION, i7, j15, jA003, j16, z13);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                ((C24648BjB) this.A01).A02.C8G((User) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                Throwable th2 = (Throwable) obj;
                NotesCreationFragment notesCreationFragment = (NotesCreationFragment) this.A01;
                C0K4 c0k4 = notesCreationFragment.A0d;
                if (th2 == null) {
                    AbstractC22358AkJ.A1X(c0k4);
                    NotesCreationFragment.A0K(notesCreationFragment);
                    AbstractC272018e.A05(83299);
                    Context context = notesCreationFragment.A00;
                    str = "context";
                    if (context != null) {
                        D16.A00(context, C18N.A0t(context, 2132029220));
                    }
                    C24750yX.A0O(str);
                    throw C0RU.createAndThrow();
                }
                AbstractC22358AkJ.A1X(c0k4);
                Activity activity = (Activity) this.A00;
                C31727ErS c31727ErSA00 = AbstractC33471FqA.A00(th2);
                if (activity != null && !activity.isFinishing()) {
                    AbstractC33472FqB.A00(activity, c31727ErSA00);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                NotesCreationFragment.A06(BSc.A00(null, (BSc) this.A00, (List) obj, 2015, false, false, false, false), (NotesCreationFragment) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C27484Cvt c27484CvtA0P = AbstractC22355AkG.A0P(obj);
                ((C2JG) this.A00).A03(c27484CvtA0P.A00());
                ((C25228Bsf) this.A01).A0F.CZH(c27484CvtA0P.A00());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                EnumC81693qi enumC81693qi4 = (EnumC81693qi) this.A00;
                if (enumC81693qi4 != null) {
                    C25002Bot c25002Bot = (C25002Bot) this.A01;
                    C81443qI c81443qI = c25002Bot.A02;
                    C2KO c2ko4 = C2KO.A0k;
                    BSc bSc = c25002Bot.A03;
                    c81443qI.A09(enumC81693qi4, bSc.A00, bSc.A01, c2ko4, null);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C25143BrA c25143BrA = (C25143BrA) this.A01;
                if (c25143BrA.A0G) {
                    c41681s6A0R = ((C2H4) this.A00).A00;
                    c57162hE = c25143BrA.A05;
                    C169037vG.A0A(c41681s6A0R, c57162hE);
                }
                return C0Es.A00;
            case 44:
                C24706Bk7 c24706Bk7 = (C24706Bk7) this.A01;
                C81433qH c81433qH8 = c24706Bk7.A04;
                NotePrompt notePrompt = c24706Bk7.A03;
                c81433qH8.A0B(notePrompt.A03, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePrompt.A06)));
                c41681s6A0R = AbstractC22353AkE.A0R(this.A00);
                c57162hE = c24706Bk7.A01;
                C169037vG.A0A(c41681s6A0R, c57162hE);
                return C0Es.A00;
            case 45:
                C27484Cvt c27484CvtA0P2 = AbstractC22355AkG.A0P(obj);
                ((C2JG) this.A00).A03(c27484CvtA0P2.A00());
                ((C24825Bm2) this.A01).A09.CZH(c27484CvtA0P2.A00());
                return C0Es.A00;
            default:
                function1 = (Function1) this.A00;
                objA0g = ((AbstractC27649CzK) this.A01).A03;
                function1.invoke(objA0g);
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29978E3t(int i, Object obj, Object obj2) {
        super(1);
        this.f1570$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }
}
