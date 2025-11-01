package p000X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbservice.service.OperationResult;
import com.facebook.messaging.model.attachment.AudioData;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.MessagesCollection;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.messaging.profile.bottomsheet.ProfileBottomSheetFragment;
import com.facebook.messaging.profile.common.ProfileBottomSheetFragmentParams;
import com.facebook.messaging.profile.launcher.ProfileFragmentParams;
import com.facebook.messaging.search.constants.ClientDataSourceIdentifier;
import com.facebook.messaging.service.model.FetchThreadResult;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EJ7 implements C4LW {

    /* renamed from: $t */
    public final int f1666$t;
    public final Object A00;
    public final Object A01;
    public final String A02;

    public EJ7(Object obj, Object obj2, String str, int i) {
        this.f1666$t = i;
        this.A01 = obj2;
        this.A00 = obj;
        this.A02 = str;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        HashMap mapA0w;
        Object objA0o;
        switch (this.f1666$t) {
            case 0:
                C24750yX.A0G(th, 0);
                mapA0w = AnonymousClass001.A0w();
                mapA0w.put("result", String.valueOf(false));
                mapA0w.put("message", th.toString());
                objA0o = AbstractC165617oR.A0o(this.A00);
                ((A2P) objA0o).A04(this.A02, mapA0w);
                return;
            case 1:
                C24750yX.A0G(th, 0);
                mapA0w = AnonymousClass001.A0w();
                mapA0w.put("result", String.valueOf(false));
                mapA0w.put("message", th.toString());
                objA0o = this.A00;
                ((A2P) objA0o).A04(this.A02, mapA0w);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                ((C40829JUg) this.A01).A0D = false;
                C18960nH.A0Q("QRCodeDetectionHelper", th, "Failed to parse QR code");
                return;
            case 3:
                String str = this.A02;
                if (th != null) {
                    th.getMessage();
                }
                C24750yX.A0G(str, 1);
                return;
            case 4:
                return;
            case 5:
                C24750yX.A0G(th, 0);
                AbstractC22352AkD.A1Q(this.A01);
                C18960nH.A0R("ProfileBottomSheetFragment", th, "failed to fetch shouldOpenAdvancedCryptOneToOneThreadAsync");
                return;
            case 6:
                C24750yX.A0G(th, 0);
                th.getMessage();
                C32875Fdn c32875Fdn = (C32875Fdn) ((C35320Gq2) this.A01).A07.getValue();
                String str2 = this.A02;
                String message = th.getMessage();
                if (c32875Fdn.A02 == str2.hashCode()) {
                    if (message != null) {
                        C273418w.A0C(c32875Fdn.A01).markerAnnotate(628360761, c32875Fdn.A02, "error_message", message);
                    }
                    C273418w.A0C(c32875Fdn.A01).markerPoint(628360761, c32875Fdn.A02, "reels_fetch_fail");
                    C273418w.A0C(c32875Fdn.A01).markerEnd(628360761, c32875Fdn.A02, (short) 3);
                    c32875Fdn.A02 = -1;
                }
                th.printStackTrace();
                return;
            case 7:
                C24750yX.A0G(th, 0);
                C34655Gd8 c34655Gd8 = (C34655Gd8) this.A01;
                c34655Gd8.A0F.setException(th);
                if (c34655Gd8.A0G) {
                    GLP glpA0W = ECI.A0W(c34655Gd8);
                    FbUserSession fbUserSession = c34655Gd8.A02;
                    glpA0W.A01((EnumC32514FNq) this.A00, C34655Gd8.A0J, fbUserSession, th.getMessage(), 1, 0, ECJ.A03(c34655Gd8));
                    return;
                }
                return;
            case 8:
                C18960nH.A08(C32189F4o.class, "Failed to fetch message", th, C18N.A1Z());
                ((AbstractC62992t9) this.A01).setException(th);
                return;
            case 9:
                C18960nH.A0K(C34667GdL.__redex_internal_original_name, "Failed to resolve thread key and type for recipient: %s", th, this.A02);
                ((AbstractC62992t9) this.A01).setException(th);
                return;
            case 10:
                C34410GQa.A01((C34410GQa) this.A00).A00("LaunchTimelineHelper", AnonymousClass001.A0Z(th, "launchProfile failed: ", AnonymousClass001.A0k()));
                return;
            default:
                C30334EIq c30334EIq = (C30334EIq) this.A01;
                String str3 = this.A02;
                synchronized (c30334EIq) {
                    c30334EIq.A00.remove(str3);
                    c30334EIq.A01.remove(str3);
                }
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0423 A[Catch: Exception -> 0x044e, TryCatch #0 {Exception -> 0x044e, blocks: (B:398:0x039e, B:400:0x03a4, B:402:0x03b4, B:404:0x03c6, B:405:0x03d2, B:407:0x03d8, B:409:0x03e0, B:410:0x03e7, B:411:0x03e8, B:413:0x03ec, B:414:0x03fa, B:417:0x0409, B:419:0x0435, B:420:0x044a, B:418:0x0423), top: B:478:0x039e }] */
    /* JADX WARN: Removed duplicated region for block: B:510:? A[RETURN, SYNTHETIC] */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws NumberFormatException {
        EVt eVt;
        String str;
        ThreadKey threadKeyA0T;
        FragmentActivity activity;
        boolean zEquals;
        ProfileBottomSheetFragment profileBottomSheetFragment;
        String str2;
        ThreadKey threadKeyA0Q;
        User userA00;
        C31340Ekz c31340Ekz;
        ImmutableList immutableListA01;
        String strA0t;
        String strA0t2;
        HashMap mapA0w;
        Object objA0o;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0t3;
        C40829JUg c40829JUg;
        HT4 ht42;
        String strA0t4;
        AbstractC62992t9 abstractC62992t9;
        Throwable thA0T;
        FetchThreadResult fetchThreadResult;
        MessagesCollection messagesCollection;
        Class<C32189F4o> cls;
        String str3;
        AbstractC62992t9 abstractC62992t92;
        String string;
        HT4 ht43;
        HT4 ht4A0N;
        HT4 ht44;
        HT4 ht4A0J2;
        HT4 ht45;
        ImmutableList immutableListA0c;
        switch (this.f1666$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                mapA0w = AnonymousClass001.A0w();
                mapA0w.put("result", String.valueOf(true));
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, C31239EjL.class, 1285339933, 1783213423)) != null && (strA0t3 = ht4A0J.A0t(538917767)) != null) {
                    mapA0w.put("global_mute_until", strA0t3);
                }
                objA0o = AbstractC165617oR.A0o(this.A00);
                ((A2P) objA0o).A04(this.A02, mapA0w);
                return;
            case 1:
                mapA0w = AnonymousClass001.A0w();
                mapA0w.put("result", String.valueOf(true));
                objA0o = this.A00;
                ((A2P) objA0o).A04(this.A02, mapA0w);
                return;
            case 2:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                if (abstractC1519679d2 == null || (ht42 = (HT4) abstractC1519679d2.A03) == null || (strA0t4 = ht42.A0t(-1145874625)) == null) {
                    c40829JUg = (C40829JUg) this.A01;
                    FbUserSession fbUserSession = (FbUserSession) this.A00;
                    if (C18N.A1X(C1CO.A03(), 72341487081561056L)) {
                        new G2W(c40829JUg.A01, new GUU(c40829JUg, 2), fbUserSession).A00.A03();
                        return;
                    }
                } else {
                    c40829JUg = (C40829JUg) this.A01;
                    if (!c40829JUg.A0E) {
                        c40829JUg.A0E = true;
                        GLO glo = (GLO) C273418w.A0D(c40829JUg.A05);
                        String str4 = this.A02;
                        glo.A01(str4, strA0t4);
                        FbUserSession fbUserSession2 = (FbUserSession) this.A00;
                        UserKey userKeyA0a = C18N.A0a(strA0t4);
                        C24750yX.A0F(userKeyA0a);
                        HKA hka = new HKA(c40829JUg, fbUserSession2, str4, strA0t4, 0);
                        ThreadKey threadKeyA0S = ECG.A0S(ECH.A0N(c40829JUg.A06), userKeyA0a);
                        if (threadKeyA0S == null) {
                            throw AnonymousClass001.A0O();
                        }
                        Context context = c40829JUg.A01;
                        ((C2BR) C273318u.A05(context, 66826)).A00(context, fbUserSession2, userKeyA0a).A02(new C35087GkN(fbUserSession2, C273318u.A01(context, 82912), threadKeyA0S, c40829JUg, userKeyA0a, str4, hka));
                        return;
                    }
                }
                c40829JUg.A0D = false;
                return;
            case 3:
                C24750yX.A0G(this.A02, 1);
                return;
            case 4:
                Boolean bool = (Boolean) obj;
                if (bool == null || !bool.booleanValue()) {
                    eVt = (EVt) this.A00;
                    ThreadKey threadKey = (ThreadKey) this.A01;
                    ProfileFragmentParams profileFragmentParamsA01 = EVt.A01(eVt);
                    if (profileFragmentParamsA01 != null && (str = profileFragmentParamsA01.A05) != null && (threadKeyA0T = ECG.A0T(str)) != null && (threadKeyA0T.A12() || threadKey.equals(threadKeyA0T))) {
                        EVt.A03(eVt);
                        activity = eVt.getActivity();
                        if (activity != null) {
                            String strA0X = AnonymousClass001.A0X(activity);
                            if (!strA0X.equals("MessengerThreadSettingsActivity")) {
                                zEquals = strA0X.equals("ThreadSettingsActivity");
                                if (!zEquals) {
                                    return;
                                }
                            }
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    ((C1289265n) eVt.A0L.get()).A06(threadKey, this.A02);
                } else {
                    eVt = (EVt) this.A00;
                    FbUserSession fbUserSession3 = eVt.A04;
                    Preconditions.checkNotNull(fbUserSession3);
                    ((AdvancedCryptoThreadOpener) C1C7.A04(fbUserSession3, 82943)).A04(eVt.A01, EnumC28021Bz.A2U, EVt.A02(eVt));
                }
                EVt.A03(eVt);
                return;
            case 5:
                if (C18O.A1Y(obj, true)) {
                    profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A01;
                    CHG chg = MigBottomSheetDialogFragment.A00;
                    AdvancedCryptoThreadOpener advancedCryptoThreadOpener = (AdvancedCryptoThreadOpener) AbstractC29061Hl.A06(profileBottomSheetFragment.fbUserSession, 82943);
                    Context contextRequireContext = profileBottomSheetFragment.requireContext();
                    ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams = profileBottomSheetFragment.A02;
                    if (profileBottomSheetFragmentParams == null || (userA00 = profileBottomSheetFragmentParams.A00()) == null) {
                        return;
                    } else {
                        advancedCryptoThreadOpener.A04(contextRequireContext, EnumC28021Bz.A1r, userA00);
                    }
                } else {
                    profileBottomSheetFragment = (ProfileBottomSheetFragment) this.A01;
                    ThreadKey threadKey2 = (ThreadKey) this.A00;
                    CHG chg2 = MigBottomSheetDialogFragment.A00;
                    ProfileBottomSheetFragmentParams profileBottomSheetFragmentParams2 = profileBottomSheetFragment.A02;
                    if (profileBottomSheetFragmentParams2 != null && (str2 = profileBottomSheetFragmentParams2.A06) != null && ((threadKeyA0Q = ThreadKey.A0Q(str2, true)) == null || threadKeyA0Q.A12() || C24750yX.areEqual(threadKey2, threadKeyA0Q))) {
                        activity = profileBottomSheetFragment.getActivity();
                        if (activity != null) {
                            zEquals = C24750yX.areEqual(AnonymousClass001.A0X(activity), "ThreadSettingsActivity");
                            if (!zEquals) {
                            }
                            activity.finish();
                            return;
                        }
                        return;
                    }
                    ((C1289265n) C273418w.A0D(profileBottomSheetFragment.A09)).A06(threadKey2, this.A02);
                }
                profileBottomSheetFragment.A0z();
                return;
            case 6:
                AbstractC1519679d abstractC1519679d3 = (AbstractC1519679d) obj;
                C35320Gq2 c35320Gq2 = (C35320Gq2) this.A01;
                c35320Gq2.A08 = false;
                if (abstractC1519679d3 != null) {
                    try {
                        C31341El0 c31341El0 = (C31341El0) abstractC1519679d3.A03;
                        if (c31341El0 == null || (c31340Ekz = (C31340Ekz) c31341El0.A0L(-557036488, C31340Ekz.class, -827476703)) == null) {
                            ((C32875Fdn) c35320Gq2.A07.getValue()).A00(this.A02, 0);
                            immutableListA01 = C18N.A0c();
                        } else {
                            ImmutableList immutableListA0x = AbstractC165607oQ.A0x(c31340Ekz, C31339Eky.class, 108390809, -875155504);
                            if (!immutableListA0x.isEmpty()) {
                                immutableListA0x.size();
                                ImmutableList.Builder builder = (ImmutableList.Builder) this.A00;
                                Iterator<E> it = immutableListA0x.iterator();
                                int i = 0;
                                while (it.hasNext()) {
                                    Object next = it.next();
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        AbstractC16250gj.A1L();
                                        throw C0RU.createAndThrow();
                                    }
                                    C31339Eky c31339Eky = (C31339Eky) next;
                                    if (c31339Eky != null) {
                                        strA0t = c31339Eky.A0t(-2127075785);
                                        strA0t2 = c31339Eky.A0t(-745295414);
                                    } else {
                                        strA0t = null;
                                        strA0t2 = null;
                                    }
                                    C32998Fgy c32998Fgy = new C32998Fgy();
                                    c32998Fgy.A00 = strA0t;
                                    c32998Fgy.A01 = strA0t2;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    builder.add((Object) new C30246EEu(null, null, null, null, null, ClientDataSourceIdentifier.A0W, C51b.A0X, null, null, c32998Fgy, null));
                                    i = i2;
                                }
                                immutableListA01 = C1C4.A01(builder);
                                ((C32875Fdn) c35320Gq2.A07.getValue()).A00(this.A02, immutableListA01.size());
                            }
                        }
                    } catch (Exception e) {
                        C18960nH.A0H("RecentlyViewedReelsDataSource", "Error processing reels suggestions", e);
                        ((C32875Fdn) c35320Gq2.A07.getValue()).A00(this.A02, 0);
                        C35320Gq2.A00(c35320Gq2, C18N.A0c());
                        return;
                    }
                }
                C35320Gq2.A00(c35320Gq2, immutableListA01);
                return;
            case 7:
                AbstractCollection abstractCollection = (AbstractCollection) obj;
                C24750yX.A0G(abstractCollection, 0);
                C34655Gd8 c34655Gd8 = (C34655Gd8) this.A01;
                FOT fot = C34655Gd8.A0I;
                boolean z = c34655Gd8.A0G;
                if (z) {
                    ECI.A0W(c34655Gd8).A02(C34655Gd8.A0J);
                }
                c34655Gd8.A0F.set(abstractCollection);
                if (z) {
                    ECI.A0W(c34655Gd8).A01((EnumC32514FNq) this.A00, C34655Gd8.A0J, c34655Gd8.A02, this.A02, 0, abstractCollection.size(), ECJ.A03(c34655Gd8));
                    return;
                }
                return;
            case 8:
                OperationResult operationResult = (OperationResult) obj;
                if (operationResult == null) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    thA0T = AnonymousClass001.A0R(C18M.A00(809));
                } else {
                    if (operationResult.success && (fetchThreadResult = (FetchThreadResult) operationResult.A0A()) != null && (messagesCollection = fetchThreadResult.A03) != null) {
                        C4GG it2 = messagesCollection.A01.iterator();
                        while (it2.hasNext()) {
                            Message messageA0h = AbstractC93734aB.A0h(it2);
                            if (TextUtils.equals(this.A02, messageA0h.A1f)) {
                                ImmutableList immutableList = messageA0h.A10;
                                immutableList.size();
                                if (immutableList.isEmpty()) {
                                    continue;
                                } else {
                                    if (ECF.A0j(immutableList, 0).A04 != EnumC55002cn.AUDIO) {
                                        cls = C32189F4o.class;
                                        str3 = "First attachment is not audio";
                                    } else {
                                        AudioData audioData = ECF.A0j(immutableList, 0).A05;
                                        if (audioData == null) {
                                            cls = C32189F4o.class;
                                            str3 = "No audio data found for attachment";
                                        } else {
                                            Uri uri = audioData.A02;
                                            if (uri != null) {
                                                AbstractC62992t9 abstractC62992t93 = (AbstractC62992t9) this.A01;
                                                string = uri.toString();
                                                abstractC62992t92 = abstractC62992t93;
                                                abstractC62992t92.set(string);
                                                return;
                                            }
                                            cls = C32189F4o.class;
                                            str3 = "No URI found for audio data";
                                        }
                                    }
                                    C18960nH.A03(cls, str3);
                                }
                            }
                        }
                    }
                    C18960nH.A03(C32189F4o.class, "Failed to find audio for message");
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    thA0T = AnonymousClass001.A0T("Failed to find audio for message");
                }
                abstractC62992t9.setException(thA0T);
                return;
            case 9:
                List list = (List) obj;
                if (list == null || list.size() != 2) {
                    abstractC62992t9 = (AbstractC62992t9) this.A01;
                    thA0T = AnonymousClass001.A0P("Invalid result from combined future");
                    abstractC62992t9.setException(thA0T);
                    return;
                }
                ThreadKey threadKey3 = (ThreadKey) C18N.A0p(list);
                boolean zA1U = AnonymousClass001.A1U(list.get(1));
                AbstractC62992t9 abstractC62992t94 = (AbstractC62992t9) this.A01;
                J3T j3t = new J3T();
                j3t.A00 = threadKey3;
                j3t.A01 = zA1U;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                string = j3t;
                abstractC62992t92 = abstractC62992t94;
                abstractC62992t92.set(string);
                return;
            case 10:
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    GQA gqa = (GQA) ((C34410GQa) this.A00).A05.get();
                    long j = Long.parseLong(this.A02);
                    String strA01 = A22.A01.A01(C0RG.A00);
                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                    GQA.A01(gqa, null, jSONObjectA15, new String[]{"com.facebook.katana", "com.facebook.lite"});
                    C62112rg c62112rgA0A = C18O.A0A(AbstractC93734aB.A0J(gqa.A01), C18M.A00(1955));
                    if (c62112rgA0A.isSampled()) {
                        ECJ.A11(c62112rgA0A, Long.valueOf(j), jSONObjectA15, strA01, "messenger_launch_timeline");
                        GLz.A00(gqa.A00, c62112rgA0A);
                        c62112rgA0A.A0E("is_app_enabled_in_oxygen");
                        c62112rgA0A.Beo();
                    }
                }
                C34410GQa.A01((C34410GQa) this.A00).A00("LaunchTimelineHelper", AnonymousClass001.A0Z(bool2, "launchProfile result: ", AnonymousClass001.A0k()));
                return;
            default:
                AbstractC1519679d abstractC1519679d4 = (AbstractC1519679d) obj;
                if (abstractC1519679d4 == null || (ht43 = (HT4) abstractC1519679d4.A03) == null || (ht4A0N = AbstractC22353AkE.A0N(ht43, EJ8.class, 1202975852)) == null || (ht44 = (HT4) ht4A0N.A0X(EJ9.class, "StoryBucket", -92684602, 175753595)) == null || (ht4A0J2 = C18N.A0J(ht44, EJA.class, 2094798502, -1402635364)) == null) {
                    return;
                }
                C30329EIl c30329EIl = (C30329EIl) this.A00;
                C30334EIq c30334EIq = (C30334EIq) this.A01;
                String str5 = this.A02;
                C4GG c4ggA0m = ECI.A0m(ht4A0J2.A0b(978112789, EJB.class));
                boolean z2 = true;
                while (c4ggA0m.hasNext()) {
                    HT4 ht46 = (HT4) ((HT4) ((HT4) c4ggA0m.next()).A0M(-2104268897, EJC.class, 345503008)).A0L(3386882, EJD.class, 492791664);
                    if (ht46 != null && (ht45 = (HT4) ht46.A0M(17745340, EJE.class, 1137989239)) != null) {
                        HT4 ht47 = (HT4) ht45.A0L(-2034953805, EJF.class, -1023406768);
                        if (ht47 != null) {
                            immutableListA0c = ht47.A0c(995587628, EJQ.class, -1751797726);
                            C24750yX.A0C(immutableListA0c);
                        } else {
                            immutableListA0c = null;
                        }
                        ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) AbstractC29301Ir.A04(new ECW((Function1) EJH.A00, 71), immutableListA0c));
                        C24750yX.A0C(immutableListCopyOf);
                        if (z2 && !immutableListCopyOf.isEmpty()) {
                            z2 = false;
                        }
                        String strA0t5 = ht45.A0t(3355);
                        if (strA0t5 == null) {
                            continue;
                        } else {
                            HT4 ht48 = (HT4) ht45.A0L(-2034953805, EJF.class, -1023406768);
                            String strA0t6 = ht48 != null ? ht48.A0t(165887887) : null;
                            synchronized (c30334EIq) {
                                Map map = c30334EIq.A00;
                                Map mapA0w2 = (Map) map.get(str5);
                                if (mapA0w2 == null) {
                                    mapA0w2 = AnonymousClass001.A0w();
                                    map.put(str5, mapA0w2);
                                }
                                Map map2 = c30334EIq.A01;
                                Object map3 = map2.get(str5);
                                if (map3 == null) {
                                    map3 = new HashMap();
                                    map2.put(str5, map3);
                                }
                                if (strA0t6 != null) {
                                    ((Map) map3).put(strA0t5, strA0t6);
                                }
                                if (immutableListCopyOf.isEmpty()) {
                                    immutableListCopyOf = ImmutableList.m410of();
                                }
                                mapA0w2.put(strA0t5, immutableListCopyOf);
                            }
                        }
                    }
                }
                C30313EHt c30313EHt = c30329EIl.A01;
                String str6 = c30329EIl.A03;
                String str7 = c30329EIl.A02;
                BTS btsA00 = C30313EHt.A00(c30329EIl.A00, str6, str7);
                C30316EHw c30316EHw = c30313EHt.A01;
                if (c30316EHw != null) {
                    c30316EHw.A01(btsA00, str7);
                    return;
                }
                return;
        }
    }
}
