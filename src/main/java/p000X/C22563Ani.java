package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.inboxunit.activenow.InboxTrayActiveNowListBottomsheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.presence.api.model.Note;
import com.facebook.presence.api.model.NotePromptResponse;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.google.common.collect.ImmutableList;
import com.meta.metaai.imagine.canvas.viewmodel.CanvasCreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ani, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C22563Ani extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f970$t;
    public final int A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22563Ani(int i, int i2, Object obj, Object obj2) {
        super(1);
        this.f970$t = i2;
        this.A00 = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    public static Object A00(Object obj, C22563Ani c22563Ani) {
        EnumC39904Iwn enumC39904Iwn = (EnumC39904Iwn) obj;
        C24750yX.A0G(enumC39904Iwn, 0);
        CanvasCreationViewModel canvasCreationViewModel = ((C38523IOq) c22563Ani.A02).A01;
        String str = enumC39904Iwn.serverName;
        int i = c22563Ani.A00;
        C24750yX.A0G(str, 1);
        C41789Jna c41789Jna = canvasCreationViewModel.A02;
        C41789Jna.A00(c41789Jna);
        Map map = c41789Jna.A03;
        map.put("suggestion_type", "pill");
        map.put("content_id", str);
        AbstractC22363AkO.A1Y(null, map, i);
        C41789Jna.A01(c41789Jna, "suggestion_tile_tap", false);
        ((C2JG) c22563Ani.A01).A05(new C43992Kon(enumC39904Iwn, 12));
        return C0Es.A00;
    }

    public static Object A01(Object obj, C22563Ani c22563Ani, int i) {
        switch (i) {
            case 29:
                C24750yX.A0G(obj, 0);
                IQZ iqz = (IQZ) c22563Ani.A02;
                long j = IQZ.A0E;
                C08Q c08q = iqz.A09;
                Integer numValueOf = Integer.valueOf(c22563Ani.A00);
                C40331JAa c40331JAa = (C40331JAa) c22563Ani.A01;
                c08q.invoke(obj, numValueOf, c40331JAa.A03, c40331JAa.A04);
                break;
            case 30:
                c22563Ani.A03();
                break;
            default:
                ImmutableList immutableList = (ImmutableList) obj;
                if (immutableList != null) {
                    C175488Hc c175488Hc = (C175488Hc) c22563Ani.A02;
                    C8I5 c8i5 = (C8I5) c22563Ani.A01;
                    int i2 = c22563Ani.A00;
                    List list = C175488Hc.A0a;
                    C273418w.A0E(c175488Hc.A0M).execute(new RunnableC28842Dhf(c175488Hc, c8i5, immutableList, i2));
                    break;
                }
                break;
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A02(C22563Ani c22563Ani) {
        C41681s6 c41681s6A0R = AbstractC22353AkE.A0R(c22563Ani.A02);
        C57162hE c57162hE = (C57162hE) c22563Ani.A01;
        C25508Bxk.A08(c41681s6A0R, c57162hE);
        CharSequence charSequenceA06 = C25508Bxk.A06(c41681s6A0R, c57162hE);
        C24750yX.A0C(charSequenceA06);
        int i = c22563Ani.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        int length = charSequenceA06.length();
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = charSequenceA06.charAt(i2);
            if (D0Q.A01(cCharAt)) {
                sbA0k.append(cCharAt);
            }
        }
        String string = sbA0k.toString();
        if (AbstractC22358AkJ.A06(string) < i) {
            if (string == null) {
                C25508Bxk.A09(c41681s6A0R, c57162hE, 0, 0);
            }
            return C0Es.A00;
        }
        string = C24750yX.A05(string, 0, i);
        if (string.length() == 0) {
        }
        return C0Es.A00;
    }

    private final void A03() {
        IQZ iqz = (IQZ) this.A02;
        long j = IQZ.A0E;
        Function1 function1 = iqz.A07;
        C40331JAa c40331JAa = (C40331JAa) this.A01;
        String str = c40331JAa.A03;
        String str2 = c40331JAa.A04;
        String strValueOf = String.valueOf(this.A00);
        C18P.A1I(str, str2);
        C28553Dch c28553Dch = new C28553Dch();
        c28553Dch.A00 = str;
        c28553Dch.A02 = str2;
        c28553Dch.A01 = strValueOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        function1.invoke(c28553Dch);
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x03d9  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        Function2 function2;
        boolean z;
        Object obj2;
        Object objA00;
        C22454Alu c22454Alu;
        C22454Alu c22454Alu2;
        C22454Alu c22454Alu3;
        Object value;
        int i = this.f970$t;
        switch (i) {
            case 3:
                AbstractC22354AkF.A15(((C40952JZh) this.A02).A00, AbstractC165617oR.A0F(obj));
                C38697IVm.A07((C41681s6) this.A01, this.A00);
                return C0Es.A00;
            case 4:
                C27484Cvt c27484Cvt = (C27484Cvt) obj;
                String strA00 = AbstractC18130li.A0Q(c27484Cvt.A00()) ? "" : c27484Cvt.A00();
                List list = (List) AbstractC22352AkD.A0n(this.A01);
                list.set(this.A00, strA00);
                AiBotCreationViewModel aiBotCreationViewModel = ((C0C) ((C25199BsA) this.A02).A03).A0A;
                if (aiBotCreationViewModel != null) {
                    C0WC c0wc = aiBotCreationViewModel.A0F;
                    do {
                        value = c0wc.getValue();
                    } while (!c0wc.AH4(value, C22455Alv.A00((C22455Alv) value, null, null, list, null, null, null, 59)));
                }
                return C0Es.A00;
            case 5:
                C22795Arn c22795Arn = (C22795Arn) obj;
                C24750yX.A0G(c22795Arn, 0);
                AbstractC27651CzM abstractC27651CzM = ((C25238Bsp) this.A02).A05;
                Object obj3 = this.A01;
                String str = c22795Arn.A09;
                int i2 = this.A00;
                C18O.A1K(obj3, 0, str);
                AiBotCreationViewModel aiBotCreationViewModel2 = ((C0C) abstractC27651CzM).A0A;
                if (aiBotCreationViewModel2 != null && (c22454Alu = (C22454Alu) aiBotCreationViewModel2.A0K.getValue()) != null) {
                    EnumC25886CIg enumC25886CIg = EnumC25886CIg.A02;
                    if (obj3 == enumC25886CIg) {
                        List list2 = (List) c22454Alu.A02;
                        if (list2.contains(str)) {
                            if (str.length() != 0 && !AbstractC18130li.A0Q(str) && (c22454Alu3 = (C22454Alu) aiBotCreationViewModel2.A0K.getValue()) != null) {
                                List list3 = (List) c22454Alu3.A02;
                                if (list3.contains(str)) {
                                    ArrayList arrayListA0v = AnonymousClass001.A0v(list3);
                                    ArrayList arrayListA0r = AbstractC22352AkD.A0r(c22454Alu3.A04);
                                    ArrayList arrayListA0r2 = AbstractC22352AkD.A0r(c22454Alu3.A00);
                                    arrayListA0v.remove(str);
                                    arrayListA0r.add(0, str);
                                    AiBotCreationViewModel.A0F(aiBotCreationViewModel2, arrayListA0v, arrayListA0r, arrayListA0r2);
                                }
                            }
                        } else if (list2.size() < i2) {
                            aiBotCreationViewModel2.A0M(enumC25886CIg, str);
                        }
                    } else {
                        List list4 = (List) c22454Alu.A03;
                        if (list4.contains(str)) {
                            if (str.length() != 0 && !AbstractC18130li.A0Q(str) && (c22454Alu2 = (C22454Alu) aiBotCreationViewModel2.A0K.getValue()) != null) {
                                List list5 = (List) c22454Alu2.A03;
                                if (list5.contains(str)) {
                                    ArrayList arrayListA0v2 = AnonymousClass001.A0v(list5);
                                    ArrayList arrayListA0r3 = AbstractC22352AkD.A0r(c22454Alu2.A05);
                                    ArrayList arrayListA0r4 = AbstractC22352AkD.A0r(c22454Alu2.A01);
                                    arrayListA0v2.remove(str);
                                    arrayListA0r3.add(0, str);
                                    AiBotCreationViewModel.A0G(aiBotCreationViewModel2, arrayListA0v2, arrayListA0r3, arrayListA0r4);
                                }
                            }
                        } else if (list4.size() < i2) {
                            enumC25886CIg = EnumC25886CIg.A03;
                            aiBotCreationViewModel2.A0M(enumC25886CIg, str);
                        }
                    }
                }
                return C0Es.A00;
            case 6:
                C95K c95k = ((C24991Boi) this.A02).A01;
                if (c95k != null) {
                    int i3 = this.A00;
                    QuickReplyItem quickReplyItem = (QuickReplyItem) this.A01;
                    ThreadKey threadKey = quickReplyItem.A04;
                    if (threadKey == null) {
                        throw AnonymousClass001.A0O();
                    }
                    c95k.A00(quickReplyItem, threadKey, i3);
                }
                return C0Es.A00;
            case 7:
                return A02(this);
            case 8:
                Collection collection = (Collection) obj;
                C24750yX.A0G(collection, 0);
                ArrayList arrayListA0v3 = AnonymousClass001.A0v(collection);
                int i4 = this.A00;
                C22614AoY c22614AoY = (C22614AoY) this.A02;
                arrayListA0v3.set(i4, new C65012wz(c22614AoY, (C18N.A1X(AbstractC93744aC.A0L(((C33823FwK) AbstractC165617oR.A0o(this.A01)).A00), 36324840525158337L) && c22614AoY.A01 == C1CQ.OUTGOING_REQUEST) ? C0RG.A00 : C0RG.A01));
                return AbstractC12100Xa.A0m(arrayListA0v3);
            case 9:
                InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment = (InboxTrayActiveNowListBottomsheetFragment) this.A02;
                int i5 = this.A00;
                CHG chg = MigBottomSheetDialogFragment.A00;
                C2QP c2qp = inboxTrayActiveNowListBottomsheetFragment.A02;
                if (c2qp != null) {
                    C2QP.A08(inboxTrayActiveNowListBottomsheetFragment.fbUserSession, new AnonymousClass348(C0RG.A01, C0RG.A00, Integer.valueOf(AbstractC22359AkK.A05(inboxTrayActiveNowListBottomsheetFragment.A03)), null), c2qp, C0RG.A02, Integer.valueOf(i5));
                }
                return C0Es.A00;
            case 10:
                InboxTrayActiveNowListBottomsheetFragment inboxTrayActiveNowListBottomsheetFragment2 = (InboxTrayActiveNowListBottomsheetFragment) this.A02;
                C48U c48u = (C48U) this.A01;
                int i6 = this.A00;
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                if (c48u != null) {
                    InboxTrayActiveNowListBottomsheetFragment.A06(c48u, inboxTrayActiveNowListBottomsheetFragment2);
                    C2QP c2qp2 = inboxTrayActiveNowListBottomsheetFragment2.A02;
                    if (c2qp2 != null) {
                        C2QP.A08(inboxTrayActiveNowListBottomsheetFragment2.fbUserSession, new AnonymousClass348(C0RG.A01, C0RG.A00, Integer.valueOf(AbstractC22359AkK.A05(inboxTrayActiveNowListBottomsheetFragment2.A03)), null), c2qp2, C0RG.A0Y, Integer.valueOf(i6));
                    }
                }
                inboxTrayActiveNowListBottomsheetFragment2.A10();
                return C0Es.A00;
            case 11:
                function2 = ((C24521Bh8) this.A02).A04;
                obj2 = ((C36550HYd) this.A01).A00;
                objA00 = Integer.valueOf(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 12:
            case 19:
            case 20:
                function2 = (Function2) this.A02;
                obj2 = this.A01;
                objA00 = Integer.valueOf(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 13:
                if (this.A00 == ((TreeJNI) this.A02).getIntValue(-121883664)) {
                    AbstractC22352AkD.A1V(this.A01, obj);
                }
                return C0Es.A00;
            case 14:
            case 16:
                function2 = (Function2) this.A01;
                obj2 = this.A02;
                objA00 = Integer.valueOf(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 15:
                C81433qH c81433qH = ((C24743Bki) this.A02).A03;
                NotePromptResponse notePromptResponse = (NotePromptResponse) this.A01;
                c81433qH.A0D(null, EnumC131656Hr.A0h, C2KN.A0N, C2KO.A04, null, EnumC81763qp.OFFLINE, C2KS.A0j, C2KL.ONE_PX_IMPRESSION, this.A00, notePromptResponse.A01, AbstractC93754aD.A0A(AbstractC22357AkI.A0i(notePromptResponse.A03)), 0L, false);
                return C0Es.A00;
            case 17:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                AbstractC41812Jo5.A01(c4b5A0F.A00(), 1);
                function2 = ((C24561Bhm) this.A02).A01;
                obj2 = ((List) this.A01).get(this.A00);
                objA00 = c4b5A0F.A00();
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 18:
                C81433qH c81433qH2 = (C81433qH) this.A01;
                C24649BjC c24649BjC = (C24649BjC) this.A02;
                BS3 bs3 = c24649BjC.A03;
                EnumC131656Hr enumC131656Hr = bs3.A02;
                EnumC56827SXp enumC56827SXp = bs3.A03;
                boolean z2 = bs3.A0A;
                Note note = c24649BjC.A02;
                long j = note.A05;
                long jA00 = BS3.A00(bs3);
                long j2 = note.A07;
                EnumC53342Zk enumC53342ZkA01 = bs3.A01();
                boolean z3 = bs3.A09;
                int i7 = this.A00;
                C24750yX.A0G(enumC131656Hr, 0);
                c81433qH2.A0D(EnumC81693qi.A1o, enumC131656Hr, AbstractC22354AkF.A05(z2 ? 1 : 0), C2KO.A05, enumC56827SXp, c81433qH2.A07(enumC53342ZkA01, false), C2KS.A06, C2KL.ONE_PX_IMPRESSION, i7, j, jA00, j2, z3);
                return C0Es.A00;
            case 21:
                C24750yX.A0G(obj, 0);
                C80003nb c80003nb = (C80003nb) this.A02;
                if (c80003nb != null) {
                    c80003nb.A00.markerPoint(16267571, this.A00, "reducer_chain_start");
                }
                Object objInvoke = ((Function1) this.A01).invoke(obj);
                if (c80003nb == null) {
                    return objInvoke;
                }
                c80003nb.A00.markerPoint(16267571, this.A00, "reducer_chain_end");
                return objInvoke;
            case 22:
                C24839BmG c24839BmG = (C24839BmG) this.A02;
                int i8 = this.A00;
                C89744Gn c89744Gn = c24839BmG.A06;
                if (c89744Gn != null) {
                    C27076CoT c27076CoT = new C27076CoT();
                    c27076CoT.A00 = i8;
                    c89744Gn.A00(c27076CoT);
                }
                return C0Es.A00;
            case 23:
                C25223Bsa c25223Bsa = (C25223Bsa) this.A02;
                long j3 = C25223Bsa.A0E;
                C27070CoN c27070CoN = c25223Bsa.A06;
                int i9 = this.A00;
                Sticker sticker = (Sticker) this.A01;
                C24750yX.A0G(sticker, 1);
                GeneratedStickersSearchFragment generatedStickersSearchFragment = c27070CoN.A00;
                C273418w.A0D(generatedStickersSearchFragment.A0H);
                String str2 = "fbUserSession";
                if (generatedStickersSearchFragment.A00 != null) {
                    ThreadKey threadKey2 = generatedStickersSearchFragment.A03;
                    if (threadKey2 != null && threadKey2.A15() && C18N.A1X(C1CO.A03(), 72339988137906000L)) {
                        D3A d3a = (D3A) C273418w.A0D(generatedStickersSearchFragment.A0I);
                        ThreadKey threadKey3 = generatedStickersSearchFragment.A03;
                        long j4 = i9;
                        String str3 = generatedStickersSearchFragment.A08;
                        if (str3 == null) {
                            str3 = "";
                        }
                        C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                        if (c27615Cyf == null) {
                            str2 = "viewData";
                        } else {
                            String str4 = c27615Cyf.A07;
                            String strA002 = ((C208809w7) C273418w.A0D(generatedStickersSearchFragment.A0G)).A00(sticker);
                            Boolean boolValueOf = Boolean.valueOf(generatedStickersSearchFragment.A0A);
                            Boolean boolValueOf2 = Boolean.valueOf(C174048Ar.A00.A05(sticker));
                            C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d3a.A00), "msg_ai_sticker_long_press");
                            if (c62112rgA0A.isSampled()) {
                                C1BN.A0A();
                                AbstractC22363AkO.A1H(c62112rgA0A, str3, j4);
                                if (threadKey3 != null) {
                                    C273418w.A0G(d3a.A01);
                                    long jA0w = threadKey3.A15() ^ true ? threadKey3.A0w() : 0L;
                                    AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str4, jA0w);
                                    D3A.A00(c62112rgA0A, threadKey3, sticker, sticker.A0D, strA002);
                                    c62112rgA0A.A5N("is_animated", boolValueOf2);
                                    c62112rgA0A.Beo();
                                }
                                AbstractC22362AkN.A1H(c62112rgA0A, boolValueOf, str4, jA0w);
                                D3A.A00(c62112rgA0A, threadKey3, sticker, sticker.A0D, strA002);
                                c62112rgA0A.A5N("is_animated", boolValueOf2);
                                c62112rgA0A.Beo();
                            }
                            HTL htl = (HTL) C273418w.A0D(generatedStickersSearchFragment.A0E);
                            Context contextRequireContext = generatedStickersSearchFragment.requireContext();
                            FbUserSession fbUserSession = generatedStickersSearchFragment.A00;
                            if (fbUserSession != null) {
                                ThreadKey threadKey4 = generatedStickersSearchFragment.A03;
                                if (threadKey4 != null) {
                                    boolean z4 = threadKey4.A15();
                                    C146426sY c146426sYA1M = htl.A1M(contextRequireContext, fbUserSession, null, null, z4);
                                    EnumMap enumMap = new EnumMap(EnumC146436sZ.class);
                                    enumMap.put((EnumMap) EnumC146436sZ.A02, (EnumC146436sZ) new C28468DbJ(i9, 1, generatedStickersSearchFragment));
                                    enumMap.put((EnumMap) EnumC146436sZ.A04, (EnumC146436sZ) new C28468DbJ(i9, 2, generatedStickersSearchFragment));
                                    Context contextRequireContext2 = generatedStickersSearchFragment.requireContext();
                                    LithoView lithoView = generatedStickersSearchFragment.A01;
                                    if (lithoView == null) {
                                        throw AnonymousClass001.A0O();
                                    }
                                    C33331bj c33331bj = C5NW.A01;
                                    c146426sYA1M.A03(contextRequireContext2, lithoView, null, generatedStickersSearchFragment.getParentFragmentManager(), sticker, AbstractC22355AkG.A0j(AbstractC165627oS.A0o(generatedStickersSearchFragment.A0D)), CKJ.A04, enumMap, new C22500Ame(i9, 20, sticker, generatedStickersSearchFragment));
                                    z = true;
                                }
                            }
                        }
                    } else {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 24:
                C25223Bsa c25223Bsa2 = (C25223Bsa) this.A02;
                long j5 = C25223Bsa.A0E;
                function2 = c25223Bsa2.A0B;
                obj2 = this.A01;
                objA00 = Integer.valueOf(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            case 25:
            case 26:
                C2JG c2jg = (C2JG) this.A01;
                int i10 = this.A00;
                AbstractC22353AkE.A1N(c2jg, i10);
                ((C24567Bhs) this.A02).A02.A00.A00 = i10;
                return C0Es.A00;
            case 27:
                return A00(obj, this);
            case 28:
                function2 = ((IN9) this.A02).A04;
                obj2 = this.A01;
                objA00 = Integer.valueOf(this.A00);
                function2.invoke(obj2, objA00);
                return C0Es.A00;
            default:
                return A01(obj, this, i);
        }
    }
}
