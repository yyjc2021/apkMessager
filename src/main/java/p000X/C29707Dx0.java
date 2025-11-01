package p000X;

import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveGridFragment;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapArchive;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapCreationInfo;
import com.facebook.messaging.quicksnap.repository.MsgrQuicksnapCreationRepositoryImpl;
import com.facebook.messaging.reels.unreadviewer.model.SenderInfo;
import com.facebook.messaging.reels.unreadviewer.model.UnreadReelModel;
import com.facebook.messaging.rtc.incall.impl.active.lobby.views.LobbyRootView;
import com.facebook.messaging.rtc.links.blocked.JoiningCallWithBlockedUserDialogFragment;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.dtmf.gen.DtmfApi;
import com.facebook.rsys.state.gen.State;
import com.facebook.user.model.User;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.profile.logging.ContextualProfileLoggingData;
import com.google.common.collect.RegularImmutableMap;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dx0 */
/* loaded from: classes6.dex */
public final class C29707Dx0 extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1530$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29707Dx0(int i, Object obj, Object obj2) {
        super(1);
        this.f1530$t = i;
        this.A00 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:296:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x086e A[PHI: r2 r3
      0x086e: PHI (r2v20 android.view.ViewParent) = (r2v5 android.view.ViewParent), (r2v21 android.view.ViewParent), (r2v21 android.view.ViewParent) binds: [B:450:0x086a, B:431:0x081c, B:435:0x0829] A[DONT_GENERATE, DONT_INLINE]
      0x086e: PHI (r3v16 boolean) = (r3v5 boolean), (r3v17 boolean), (r3v17 boolean) binds: [B:450:0x086a, B:431:0x081c, B:435:0x0829] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        boolean z;
        ViewParent parent;
        View viewA01;
        MotionEvent motionEventA00;
        int i;
        C06A c06a;
        C06A c06aA08;
        E5Q e5q;
        C22595AoE c22595AoEA00;
        C2JG c2jg;
        Function1 c22373AkZ;
        DtmfApi dtmfApi;
        FbUserSession fbUserSession;
        String strA0m;
        C22539AnJ c22539AnJA0c;
        CO6 co6;
        C27792D4l c27792D4lA02;
        FbUserSession fbUserSession2;
        C22539AnJ c22539AnJA0c2;
        CO6 co62;
        C26995Cmx c26995Cmx;
        Context contextA09;
        C23923BRa c23923BRa;
        String str;
        C6IC c6icA14;
        String str2;
        MsgrQuicksnapArchive msgrQuicksnapArchiveA00;
        HT4 ht4A0J;
        int i2;
        Context context;
        String string;
        switch (this.f1530$t) {
            case 0:
                C25133Br0 c25133Br0 = (C25133Br0) this.A01;
                long j = C25133Br0.A0D;
                C26986Cmo c26986Cmo = c25133Br0.A06;
                MsgrQuicksnapArchive msgrQuicksnapArchive = (MsgrQuicksnapArchive) this.A00;
                String str3 = msgrQuicksnapArchive.A02.A02;
                Long lA0c = str3 != null ? C18O.A0c(str3) : null;
                CNa cNa = CNa.QUICKSNAP_ARCHIVE;
                EnumC26021CNv enumC26021CNv = EnumC26021CNv.QUICKSNAP_ARCHIVE_BODY;
                EnumC26015CNp enumC26015CNp = EnumC26015CNp.QUICKSNAP;
                EnumC26020CNu enumC26020CNu = EnumC26020CNu.QUICKSNAP;
                C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(c26986Cmo.A00), "messenger_quicksnap_archive_click_event"), 115);
                if (C0JZ.A00(c56332fO)) {
                    B1V b1v = new B1V();
                    b1v.A01(enumC26015CNp, "type");
                    if (lA0c != null) {
                        B1W b1w = new B1W();
                        b1w.A06("story_id", lA0c);
                        b1v.A02(b1w, "story");
                    }
                    AbstractC22355AkG.A19(enumC26020CNu, new B1U(), b1v);
                    B1T b1t = new B1T();
                    AbstractC22358AkJ.A15(cNa, enumC26021CNv, b1t);
                    AbstractC22362AkN.A1D(CNM.SINGLE_CLICK, c56332fO, b1t, b1v);
                }
                CRS crs = c25133Br0.A04;
                String str4 = msgrQuicksnapArchive.A05;
                C24750yX.A0G(str4, 0);
                MsgrQuicksnapArchiveCardViewerFragment msgrQuicksnapArchiveCardViewerFragment = new MsgrQuicksnapArchiveCardViewerFragment();
                msgrQuicksnapArchiveCardViewerFragment.A02 = str4;
                C0X0 c0x0 = crs.A00;
                Fragment fragmentA0a = c0x0.A0a("MsgrQuicksnapArchiveCardViewerFragment");
                if (fragmentA0a == null) {
                    msgrQuicksnapArchiveCardViewerFragment.A0x(c0x0, "MsgrQuicksnapArchiveCardViewerFragment");
                } else {
                    msgrQuicksnapArchiveCardViewerFragment.A0x(c0x0, "MsgrQuicksnapArchiveCardViewerFragment");
                    AbstractC22352AkD.A1Q(fragmentA0a);
                }
                return C0Es.A00;
            case 1:
                List list = (List) obj;
                i2 = 0;
                C24750yX.A0G(list, 0);
                MsgrQuicksnapArchiveGridFragment msgrQuicksnapArchiveGridFragment = (MsgrQuicksnapArchiveGridFragment) this.A01;
                C137366cA c137366cA = (C137366cA) C273418w.A0D(msgrQuicksnapArchiveGridFragment.A06);
                CallerContext callerContextA0C = CallerContext.A0C(AnonymousClass001.A0Y(msgrQuicksnapArchiveGridFragment), "photo_save_photo_view");
                FbUserSession fbUserSession3 = msgrQuicksnapArchiveGridFragment.A04;
                InterfaceC165107nL interfaceC165107nL = msgrQuicksnapArchiveGridFragment.A01;
                if (interfaceC165107nL == null) {
                    C24750yX.A0O("runtimePermissionsManager");
                    throw C0RU.createAndThrow();
                }
                context = (Context) this.A00;
                c137366cA.A0A(context, fbUserSession3, callerContextA0C, interfaceC165107nL, list, true);
                int size = list.size();
                C24750yX.A0G(context, 0);
                string = size == 1 ? context.getString(2132027479) : context.getString(2132027478, AnonymousClass001.A1Z(size));
                C24750yX.A0F(string);
                AbstractC165607oQ.A1G(context, string, i2);
                return C0Es.A00;
            case 2:
                List list2 = (List) obj;
                i2 = 0;
                C24750yX.A0G(list2, 0);
                C23082Awn c23082Awn = (C23082Awn) ((MsgrQuicksnapArchiveGridFragment) this.A01).A0A.getValue();
                C4D0 viewModelScope = ViewModelKt.getViewModelScope(c23082Awn);
                Integer num = C0RG.A00;
                AbstractC42681u7.A02(null, AbstractC43031uk.A02(num), new C22380Akg(list2, c23082Awn, (InterfaceC09350Kg) null, 48), viewModelScope, 2);
                HTL htl = c23082Awn.A01;
                FbUserSession fbUserSession4 = c23082Awn.A00;
                AbstractC272018e.A0F(htl);
                try {
                    C24750yX.A0G(fbUserSession4, 1);
                    C29931Lm c29931LmA0L = AbstractC93734aB.A0L(fbUserSession4, 82736);
                    AbstractC272018e.A0D();
                    C22411AlB.A0G(c29931LmA0L.get(), null, AbstractC43031uk.A06(num), 13);
                    c23082Awn.A08.D60(C18170lm.A00);
                    context = (Context) this.A00;
                    int size2 = list2.size();
                    C24750yX.A0G(context, 0);
                    string = size2 == 1 ? context.getString(2132027468) : context.getString(2132027467, AnonymousClass001.A1Z(size2));
                    C24750yX.A0F(string);
                    AbstractC165607oQ.A1G(context, string, i2);
                    return C0Es.A00;
                } catch (Throwable th) {
                    AbstractC272018e.A0D();
                    throw th;
                }
            case 3:
                C24750yX.A0G(obj, 0);
                C24845BmM c24845BmM = (C24845BmM) this.A01;
                c24845BmM.A0C.invoke(c24845BmM.A06.A04, obj);
                c2jg = (C2JG) this.A00;
                c22373AkZ = E18.A00;
                c2jg.A05(c22373AkZ);
                return C0Es.A00;
            case 4:
                C112665Pu c112665Pu = (C112665Pu) obj;
                z = false;
                C24750yX.A0G(c112665Pu, 0);
                ((C23950we) this.A00).element = c112665Pu.A00().getRawX();
                ((C23950we) this.A01).element = c112665Pu.A00().getRawY();
                return Boolean.valueOf(z);
            case 5:
                ((C24534BhL) this.A01).A03.invoke(this.A00, obj);
                return C0Es.A00;
            case 6:
                HT4 ht4 = (HT4) obj;
                C24750yX.A0G(ht4, 0);
                MsgrQuicksnapCreationRepositoryImpl msgrQuicksnapCreationRepositoryImpl = (MsgrQuicksnapCreationRepositoryImpl) this.A01;
                C26988Cmq c26988Cmq = (C26988Cmq) C273418w.A0D(msgrQuicksnapCreationRepositoryImpl.A03);
                HT4 ht4A0J2 = C18N.A0J(ht4, BJK.class, -821450084, 1807703071);
                if (ht4A0J2 == null || (ht4A0J = C18N.A0J(ht4A0J2, BJJ.class, 109770997, -224075878)) == null) {
                    msgrQuicksnapArchiveA00 = MsgrQuicksnapArchive.A09;
                } else {
                    C23858BOl c23858BOl = (C23858BOl) AbstractC165607oQ.A0H(ht4A0J, C23858BOl.class, 847017135, 228244767);
                    C273418w.A0G(c26988Cmq.A00);
                    msgrQuicksnapArchiveA00 = C27709D0u.A00(c23858BOl);
                    if (msgrQuicksnapArchiveA00 == null) {
                    }
                }
                C27287Cs1 c27287Cs1 = (C27287Cs1) C273418w.A0D(msgrQuicksnapCreationRepositoryImpl.A04);
                String str5 = msgrQuicksnapArchiveA00.A05;
                C24750yX.A0G(str5, 0);
                c27287Cs1.A00 = C05A.A0B(c27287Cs1.A00, C18N.A17(str5, msgrQuicksnapArchiveA00));
                MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo = (MsgrQuicksnapCreationInfo) this.A00;
                String str6 = msgrQuicksnapCreationInfo.A04;
                String str7 = msgrQuicksnapCreationInfo.A03;
                String str8 = msgrQuicksnapCreationInfo.A05;
                String str9 = msgrQuicksnapCreationInfo.A02;
                Uri uri = msgrQuicksnapCreationInfo.A00;
                C24750yX.A0G(str6, 0);
                C18Q.A0W(str7, str8, str9);
                MsgrQuicksnapCreationInfo msgrQuicksnapCreationInfo2 = new MsgrQuicksnapCreationInfo();
                msgrQuicksnapCreationInfo2.A04 = str6;
                msgrQuicksnapCreationInfo2.A03 = str7;
                msgrQuicksnapCreationInfo2.A05 = str8;
                msgrQuicksnapCreationInfo2.A02 = str9;
                msgrQuicksnapCreationInfo2.A00 = uri;
                msgrQuicksnapCreationInfo2.A01 = msgrQuicksnapArchiveA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return msgrQuicksnapCreationInfo2;
            case 7:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                c49412FrA0g.A01 = true;
                C25274Btb c25274Btb = (C25274Btb) this.A01;
                c49412FrA0g.A02(C22595AoE.A00(c25274Btb, 27), new Object[]{c25274Btb.A00});
                C1GB c1gb = c25274Btb.A01;
                Object obj2 = this.A00;
                c49412FrA0g.A02(new C22449Alp(5, obj2, c25274Btb), new Object[]{c1gb, obj2});
                return C0Es.A00;
            case 8:
                ((C31975Ewf) this.A01).A05.Bvq();
                return C0Es.A00;
            case 9:
                C25745CBj c25745CBj = (C25745CBj) obj;
                C24750yX.A0G(c25745CBj, 0);
                C25725C6x c25725C6x = (C25725C6x) this.A01;
                c25725C6x.A03 = c25745CBj;
                c25745CBj.addResultCallback(C22463Am3.A00(this.A00, c25725C6x, 64));
                return C0Es.A00;
            case 10:
                C273418w.A0G((C273418w) this.A00);
                boolean z2 = ((C33G) this.A01).A02.A00.A01;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(485));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A0B();
                    C81813qu c81813qu = new C81813qu();
                    c81813qu.A01(C2KN.A0C, "major_surface");
                    c81813qu.A01(C2KO.A0Z, "minor_surface");
                    c62112rgA0A.A7h(c81813qu, "surface");
                    C81783qr c81783qr = new C81783qr();
                    AbstractC22352AkD.A1A(C2KS.A0r, c81783qr);
                    C18O.A10(new C81793qs(), c81783qr, C18O.A0Z());
                    C81773qq c81773qq = new C81773qq();
                    AbstractC22358AkJ.A17(c81773qq, r6.AxD().A02);
                    c81783qr.A02(c81773qq, "ranking");
                    c62112rgA0A.A7h(c81783qr, "target");
                    AnonymousClass304 anonymousClass304 = new AnonymousClass304();
                    anonymousClass304.A03("is_viewed_pog", Boolean.valueOf(z2));
                    c62112rgA0A.A7h(anonymousClass304, "action_context");
                    c62112rgA0A.Beo();
                }
                C6FC.A00(C0RG.A0N, null);
                return C0Es.A00;
            case 11:
                C273418w.A0G((C273418w) this.A00);
                C33G c33g = (C33G) this.A01;
                C78073jx c78073jx = c33g.A02;
                boolean z3 = c78073jx.A00.A01;
                C62112rg c62112rgA0A2 = C18O.A0A(AbstractC93754aD.A0K(), C18M.A00(485));
                if (c62112rgA0A2.isSampled()) {
                    c62112rgA0A2.A0C();
                    C81813qu c81813qu2 = new C81813qu();
                    c81813qu2.A01(C2KN.A0C, "major_surface");
                    c81813qu2.A01(C2KO.A0Z, "minor_surface");
                    c62112rgA0A2.A7h(c81813qu2, "surface");
                    C81783qr c81783qr2 = new C81783qr();
                    C2KS c2ks = C2KS.A0r;
                    AbstractC22352AkD.A1A(c2ks, c81783qr2);
                    C18O.A10(new C81793qs(), c81783qr2, C18O.A0Z());
                    C81773qq c81773qq2 = new C81773qq();
                    AbstractC22358AkJ.A17(c81773qq2, c78073jx.AxD().A02);
                    c81783qr2.A02(c81773qq2, "ranking");
                    c62112rgA0A2.A7h(c81783qr2, "target");
                    AnonymousClass304 anonymousClass3042 = new AnonymousClass304();
                    anonymousClass3042.A01(c2ks, C18M.A00(76));
                    anonymousClass3042.A03("is_viewed_pog", Boolean.valueOf(z3));
                    c62112rgA0A2.A7h(anonymousClass3042, "action_context");
                    c62112rgA0A2.Beo();
                }
                c33g.A01.Cc7(c78073jx);
                return C0Es.A00;
            case 12:
                C25094BqN c25094BqN = (C25094BqN) this.A01;
                long j2 = C25094BqN.A0B;
                C27168Cpz c27168Cpz = c25094BqN.A06;
                UnreadReelModel unreadReelModel = (UnreadReelModel) this.A00;
                int i3 = c25094BqN.A01;
                C24750yX.A0G(unreadReelModel, 0);
                B4X b4x = c27168Cpz.A01;
                if (b4x.A03 == null) {
                    str2 = "unreadReelsGating";
                } else if (C18N.A1X(C1CO.A03(), 72341792024960722L)) {
                    Context contextA0B = AbstractC93734aB.A0B(c27168Cpz.A00);
                    C124925uN c124925uN = b4x.A04;
                    if (c124925uN != null) {
                        SenderInfo senderInfoBD2 = unreadReelModel.BD2();
                        String str10 = senderInfoBD2.A02;
                        c124925uN.A00(str10, i3);
                        FbUserSession fbUserSession5 = b4x.A00;
                        if (fbUserSession5 != null) {
                            GRb gRb = (GRb) C1C7.A02(null, fbUserSession5, 100088);
                            C22687Apn c22687Apn = new C22687Apn(3, C272118f.A01(100027), b4x, contextA0B, unreadReelModel);
                            String str11 = senderInfoBD2.A01;
                            if (str11 == null) {
                                str11 = senderInfoBD2.A00;
                            }
                            String strAzR = unreadReelModel.AzR();
                            Long lBDF = unreadReelModel.BDF();
                            if (str10 == null || strAzR == null || lBDF == null) {
                                c22687Apn.invoke();
                            } else {
                                C187228rQ c187228rQA0c = AbstractC165627oS.A0c();
                                ThreadKey threadKeyA02 = ThreadKey.A02(lBDF.longValue());
                                Uri uriA0F = AbstractC93734aB.A0F(unreadReelModel.BPW());
                                HashSet hashSetA0x = AnonymousClass001.A0x();
                                if (str11 == null) {
                                    C2N6.A07(str11, "authorName");
                                    throw C0RU.createAndThrow();
                                }
                                C5W0 c5w0 = new C5W0(null, null, null, null, null, null, null, str10, str11, null, "", null, hashSetA0x, 0L, 0L, 0L);
                                C6FQ c6fq = new C6FQ();
                                c6fq.A02(c5w0);
                                ((AbstractC187598s8) c6fq).A08 = strAzR;
                                C113955Wf c113955Wf = new C113955Wf(c6fq);
                                EnumC93794aH enumC93794aH = EnumC93794aH.A0w;
                                if (!gRb.A05(gRb.A04(uriA0F, threadKeyA02, enumC93794aH, c113955Wf), threadKeyA02, new DP0(contextA0B, threadKeyA02, c187228rQA0c, b4x, enumC93794aH, c113955Wf), enumC93794aH, c113955Wf)) {
                                }
                            }
                            return C0Es.A00;
                        }
                        str2 = "fbUserSession";
                    }
                    str2 = "unreadReelsLogger";
                } else {
                    C124925uN c124925uN2 = b4x.A04;
                    if (c124925uN2 != null) {
                        c124925uN2.A00(unreadReelModel.BD2().A02, i3);
                        C140926iV c140926iVA0d = AbstractC22359AkK.A0d();
                        FbUserSession fbUserSession6 = b4x.A00;
                        if (fbUserSession6 != null) {
                            c140926iVA0d.A0M(AbstractC93734aB.A0B(c27168Cpz.A00), AbstractC93734aB.A0G(unreadReelModel.BPW()), fbUserSession6, "UnreadReelsViewerFragment.onClickReel");
                            return C0Es.A00;
                        }
                        str2 = "fbUserSession";
                    }
                    str2 = "unreadReelsLogger";
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case 13:
                C0M4 c0m4 = ((C27577Cxv) AbstractC165617oR.A0o(this.A00)).A00.A00;
                ((C131276Fw) c0m4.get()).A0E();
                C4GG c4ggA0e = C18N.A0e(((C131276Fw) c0m4.get()).A0B());
                while (c4ggA0e.hasNext()) {
                    String strBNI = ((C167227rv) c4ggA0e.next()).BNI();
                    if (strBNI != null) {
                        ((C131276Fw) c0m4.get()).A0K(strBNI, 0);
                    }
                }
                return C0Es.A00;
            case 14:
                C0M4 c0m42 = ((C27577Cxv) AbstractC165617oR.A0o(this.A00)).A00.A00;
                C167227rv c167227rv = ((C131276Fw) c0m42.get()).A0L;
                if (c167227rv != null && c167227rv.A06() != C6IX.A08) {
                    String strBNI2 = c167227rv.BNI();
                    if (strBNI2 != null) {
                        ((C131276Fw) c0m42.get()).A0K(strBNI2, 0);
                    }
                    C167327sI c167327sI = (C167327sI) ((C131276Fw) c0m42.get()).A0M.get();
                    if (c167327sI != null && (c6icA14 = c167327sI.A14()) != null) {
                        c6icA14.A0A(new C6JU(EnumC105054wK.A09, -1));
                    }
                }
                return C0Es.A00;
            case 15:
                C2KK c2kk = (C2KK) obj;
                C24750yX.A0G(c2kk, 0);
                float f = c2kk.A00;
                C24270Bd5 c24270Bd5 = (C24270Bd5) this.A01;
                float f2 = 0.5f * 100.0f;
                C27577Cxv c27577Cxv = (C27577Cxv) this.A00;
                FbUserSession fbUserSession7 = c24270Bd5.A00;
                C23923BRa c23923BRa2 = c24270Bd5.A01;
                String str12 = c23923BRa2.A03;
                PlayerOrigin playerOrigin = c23923BRa2.A02.A02;
                if (f > f2) {
                    c27577Cxv.A01(fbUserSession7, playerOrigin, str12);
                } else {
                    c27577Cxv.A00(fbUserSession7, playerOrigin, str12);
                }
                return C0Es.A00;
            case 16:
                C27577Cxv c27577Cxv2 = (C27577Cxv) this.A00;
                C24270Bd5 c24270Bd52 = (C24270Bd5) this.A01;
                FbUserSession fbUserSession8 = c24270Bd52.A00;
                C23923BRa c23923BRa3 = c24270Bd52.A01;
                String str13 = c23923BRa3.A03;
                PlayerOrigin playerOrigin2 = c23923BRa3.A02.A02;
                C24750yX.A0G(fbUserSession8, 0);
                C18P.A1I(str13, playerOrigin2);
                c27577Cxv2.A00(fbUserSession8, playerOrigin2, str13);
                ((C131276Fw) C273418w.A0D(c27577Cxv2.A00)).A0K(str13, 0);
                return C0Es.A00;
            case 17:
                C24636Biz c24636Biz = (C24636Biz) this.A01;
                c26995Cmx = c24636Biz.A02;
                contextA09 = AbstractC22359AkK.A09(this.A00);
                c23923BRa = c24636Biz.A01;
                str = "profile_name";
                C24750yX.A0G(c23923BRa, 1);
                FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c26995Cmx.A00.A04);
                C24750yX.A0G(fbUserSessionA0C, 0);
                C8VI c8vi = (C8VI) AbstractC272018e.A07(contextA09, 65790);
                C1CP c1cpA0g = AbstractC22352AkD.A0g();
                C23904BQh c23904BQh = c23923BRa.A01;
                c1cpA0g.A04(c23904BQh.A03);
                c1cpA0g.A0v = c23904BQh.A04;
                c1cpA0g.A1U = c23904BQh.A06;
                c8vi.A03(contextA09, null, fbUserSessionA0C, null, new User(c1cpA0g), new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "reels", str, true));
                return C0Es.A00;
            case 18:
                C24636Biz c24636Biz2 = (C24636Biz) this.A01;
                c26995Cmx = c24636Biz2.A02;
                contextA09 = AbstractC22359AkK.A09(this.A00);
                c23923BRa = c24636Biz2.A01;
                str = "profile_picture";
                C24750yX.A0G(c23923BRa, 1);
                FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(c26995Cmx.A00.A04);
                C24750yX.A0G(fbUserSessionA0C2, 0);
                C8VI c8vi2 = (C8VI) AbstractC272018e.A07(contextA09, 65790);
                C1CP c1cpA0g2 = AbstractC22352AkD.A0g();
                C23904BQh c23904BQh2 = c23923BRa.A01;
                c1cpA0g2.A04(c23904BQh2.A03);
                c1cpA0g2.A0v = c23904BQh2.A04;
                c1cpA0g2.A1U = c23904BQh2.A06;
                c8vi2.A03(contextA09, null, fbUserSessionA0C2, null, new User(c1cpA0g2), new ContextualProfileLoggingData(null, RegularImmutableMap.A03, "reels", str, true));
                return C0Es.A00;
            case 19:
                C2JG c2jg2 = (C2JG) this.A00;
                Boolean boolA0q = AbstractC22353AkE.A0q(AbstractC165627oS.A1Y(c2jg2));
                c2jg2.A03(boolA0q);
                ((C25171Brc) this.A01).A05.invoke(boolA0q);
                return C0Es.A00;
            case 20:
                C9LN c9ln = (C9LN) this.A01;
                C181488gO c181488gO = c9ln.A04;
                InterfaceC30123E9j interfaceC30123E9j = c9ln.A03;
                if (interfaceC30123E9j != null) {
                    interfaceC30123E9j.CPM(c181488gO);
                }
                return C0Es.A00;
            case 21:
            case 22:
            case 23:
            case 32:
            default:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 24:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 25:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 26:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 27:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 28:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 29:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 30:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case 31:
                throw AnonymousClass001.A0R("drawerSecondaryControlsPresenter");
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C112665Pu c112665Pu2 = (C112665Pu) obj;
                z = false;
                C24750yX.A0G(c112665Pu2, 0);
                viewA01 = c112665Pu2.A01();
                motionEventA00 = c112665Pu2.A00();
                parent = viewA01.getParent();
                if (parent == null) {
                    throw AnonymousClass001.A0O();
                }
                if (AbstractC22354AkF.A1Z(viewA01) || !(motionEventA00.getAction() == 0 || motionEventA00.getAction() == 2)) {
                    parent.requestDisallowInterceptTouchEvent(z);
                } else {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                return Boolean.valueOf(z);
            case 34:
                fbUserSession2 = ((C24127Bam) this.A01).A00;
                c22539AnJA0c2 = AbstractC22358AkJ.A0c();
                co62 = CO6.A0O;
                c27792D4lA02 = c22539AnJA0c2.A02(co62, fbUserSession2);
                c27792D4lA02.A01 = EnumC26023CNx.A05;
                c27792D4lA02.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                fbUserSession2 = ((C24127Bam) this.A01).A00;
                c22539AnJA0c2 = AbstractC22358AkJ.A0c();
                co62 = CO6.A0P;
                c27792D4lA02 = c22539AnJA0c2.A02(co62, fbUserSession2);
                c27792D4lA02.A01 = EnumC26023CNx.A05;
                c27792D4lA02.A01();
                return C0Es.A00;
            case 36:
                C44101wk c44101wk = (C44101wk) obj;
                C45131yY c45131yYA0W = AbstractC22352AkD.A0W();
                C51502Pv c51502PvA00 = C2Pu.A00(c44101wk);
                C24127Bam c24127Bam = (C24127Bam) this.A01;
                C1GB c1gb2 = c24127Bam.A01;
                c51502PvA00.A05(c1gb2);
                c51502PvA00.A03();
                AbstractC22354AkF.A1P(c45131yYA0W, c51502PvA00);
                C24750yX.A0F(c44101wk);
                AbstractC22352AkD.A1I(c44101wk);
                C25602BzG c25602BzG = new C25602BzG();
                c25602BzG.A00 = c24127Bam.A00;
                c25602BzG.A03 = c1gb2 != null;
                c25602BzG.A02 = (C52082Sn) AbstractC22352AkD.A0n(this.A00);
                c25602BzG.A01 = AbstractC22352AkD.A0Q();
                c45131yYA0W.A01(c25602BzG);
                return c45131yYA0W;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C24852BmT c24852BmT = (C24852BmT) this.A01;
                fbUserSession = c24852BmT.A02;
                BOE boe = c24852BmT.A04;
                strA0m = boe != null ? boe.A0m() : null;
                c22539AnJA0c = AbstractC22358AkJ.A0c();
                co6 = CO6.A0O;
                c27792D4lA02 = c22539AnJA0c.A02(co6, fbUserSession);
                c27792D4lA02.A01 = EnumC26023CNx.A07;
                c27792D4lA02.A03 = strA0m;
                c27792D4lA02.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C24852BmT c24852BmT2 = (C24852BmT) this.A01;
                fbUserSession = c24852BmT2.A02;
                BOE boe2 = c24852BmT2.A04;
                strA0m = boe2 != null ? boe2.A0m() : null;
                c22539AnJA0c = AbstractC22358AkJ.A0c();
                co6 = CO6.A0P;
                c27792D4lA02 = c22539AnJA0c.A02(co6, fbUserSession);
                c27792D4lA02.A01 = EnumC26023CNx.A07;
                c27792D4lA02.A03 = strA0m;
                c27792D4lA02.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                ((C8II) AbstractC29061Hl.A06(((C24852BmT) this.A01).A02, 65974)).A02();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                AbstractC22352AkD.A1P(obj);
                return Integer.valueOf(AbstractC22353AkE.A03(((C479229a) this.A00).A06.A0C, EnumC41571rt.A2S));
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                String strA0v = AbstractC22356AkH.A0v(obj);
                C9KQ c9kq = (C9KQ) this.A01;
                c2jg = (C2JG) this.A00;
                if (c9kq.A02) {
                    try {
                        InterfaceC186928qq interfaceC186928qq = (InterfaceC186928qq) C8S7.A01.invoke(c9kq.A00.A02);
                        if (interfaceC186928qq != null && (dtmfApi = (DtmfApi) InterfaceC186928qq.A00(DtmfApi.CONVERTER, interfaceC186928qq)) != null) {
                            dtmfApi.sendDtmfThroughWebrtc(strA0v);
                        }
                    } catch (Exception e) {
                        QuickPerformanceLogger quickPerformanceLogger = AbstractC204719nZ.A00;
                        quickPerformanceLogger.markerStart(696389398);
                        String message = e.getMessage();
                        if (message == null) {
                            message = ECE.A00(46);
                        }
                        quickPerformanceLogger.markerAnnotate(696389398, AbstractC93724aA.A00(148), AbstractC10760Rg.A13("Tag: ", "DialpadDisplayer", ", Message: ", "registerDTMFEntry(): Failed while trying to register and send out DTMF frequency", ", Cause: ", message));
                        quickPerformanceLogger.markerEnd(696389398, (short) 2);
                    }
                    c22373AkZ = new C22373AkZ(strA0v, 21);
                    c2jg.A05(c22373AkZ);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((Function1) this.A01).invoke(this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C112665Pu c112665Pu3 = (C112665Pu) obj;
                z = false;
                C24750yX.A0G(c112665Pu3, 0);
                View viewA012 = c112665Pu3.A01();
                MotionEvent motionEventA002 = c112665Pu3.A00();
                if (AbstractC22354AkF.A1Z(viewA012) && (motionEventA002.getAction() == 0 || motionEventA002.getAction() == 2)) {
                    if (viewA012.getParent() != null) {
                        viewA012.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                } else if (viewA012.getParent() != null) {
                    parent = viewA012.getParent();
                    parent.requestDisallowInterceptTouchEvent(z);
                }
                return Boolean.valueOf(z);
            case 44:
                C189608wU c189608wUA0T = AbstractC165617oR.A0T(obj);
                C29066Dmb c29066Dmb = C29066Dmb.A00;
                Object obj3 = this.A00;
                Object obj4 = this.A01;
                C22449Alp c22449Alp = new C22449Alp(7, obj3, obj4);
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1601925313);
                try {
                    C28343DVm c28343DVm = new C28343DVm(c22449Alp, 13);
                    c06a = c189608wUA0T.A03;
                    c06aA08 = AbstractC22361AkM.A08(c189608wUA0T, c29066Dmb, c28343DVm, (List) AbstractC165637oT.A0u(CallModel.class, c06a));
                    C02M.A00(-796788253);
                    e5q = new C072509z() { // from class: X.E5Q
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj5) {
                            return AbstractC22355AkG.A0p(obj5);
                        }
                    };
                    c22595AoEA00 = C22595AoE.A00(obj4, 48);
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1778649168);
                } catch (Throwable th2) {
                    th = th2;
                    i = -2048873725;
                }
                try {
                    AbstractC165637oT.A1Q(AbstractC165637oT.A0u(State.class, c06a), e5q, new C28343DVm(c22595AoEA00, 14), c06aA08);
                    C02M.A00(-1835148860);
                    return C0Es.A00;
                } catch (Throwable th3) {
                    th = th3;
                    i = -379287572;
                    C02M.A00(i);
                    throw th;
                }
            case 45:
                C112665Pu c112665Pu4 = (C112665Pu) obj;
                z = false;
                C24750yX.A0G(c112665Pu4, 0);
                viewA01 = c112665Pu4.A01();
                motionEventA00 = c112665Pu4.A00();
                parent = viewA01.getParent();
                if (parent == null) {
                    throw AnonymousClass001.A0O();
                }
                if (AbstractC22354AkF.A1Z(viewA01)) {
                    parent.requestDisallowInterceptTouchEvent(z);
                    break;
                }
                return Boolean.valueOf(z);
            case 46:
                if (!AbstractC22359AkK.A1Y(obj)) {
                    ((HR4) this.A00).BQR();
                    return new C1FJ(C18N.A0g());
                }
                LobbyRootView lobbyRootView = (LobbyRootView) this.A01;
                SettableFuture settableFutureA0f = C18N.A0f();
                ((C41719JmP) C273418w.A0D(lobbyRootView.A0T)).A01(AbstractC93734aB.A0B(lobbyRootView.A00), new DJ7(settableFutureA0f), "free_messenger_rooms_interstitial");
                return settableFutureA0f;
            case 47:
                if (AbstractC22359AkK.A1Y(obj)) {
                    C8JM.A06(LobbyRootView.A01((LobbyRootView) this.A01), "milestone_join_session_answer");
                    ((F3C) this.A00).Bct();
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C23962BSz c23962BSz = (C23962BSz) obj;
                C24750yX.A0G(c23962BSz, 0);
                LobbyRootView lobbyRootView2 = (LobbyRootView) this.A01;
                HR4 hr4 = (HR4) this.A00;
                String str14 = c23962BSz.A00;
                C273418w.A0G(lobbyRootView2.A0G);
                FbUserSession fbUserSession9 = lobbyRootView2.A06;
                Context context2 = lobbyRootView2.A03;
                C28200DPy c28200DPy = new C28200DPy(hr4, str14);
                C18O.A1K(fbUserSession9, 0, context2);
                if (context2 instanceof FragmentActivity) {
                    C0X0 c0x0BH4 = ((FragmentActivity) context2).BH4();
                    C24750yX.A0C(c0x0BH4);
                    if (C0A8.A01(c0x0BH4)) {
                        C8JM.A06((C8JM) C1C7.A02(null, fbUserSession9, 68187), "blocked_users_dialog_shown");
                        JoiningCallWithBlockedUserDialogFragment joiningCallWithBlockedUserDialogFragment = new JoiningCallWithBlockedUserDialogFragment();
                        joiningCallWithBlockedUserDialogFragment.A02 = c28200DPy;
                        joiningCallWithBlockedUserDialogFragment.A0x(c0x0BH4, null);
                    }
                }
                return C0Es.A00;
            case 49:
                ((C31893EvK) this.A01).A01.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
        }
    }
}
