package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.messaging.contacts.ranking.logging.RankingLoggingItem;
import com.facebook.messaging.media.send.MediaMessageFactory;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.model.MontageBucketPreview;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkModel;
import com.facebook.messaging.rtc.meetups.speakeasy.model.CallLinkParticipant;
import com.facebook.messaging.rtc.meetups.speakeasy.model.JoinableVideoChatAvailabilitySettings;
import com.facebook.messaging.rtc.meetups.speakeasy.model.SpeakeasyRoomOptionsModel;
import com.facebook.messaging.service.model.FetchThreadListParams;
import com.facebook.messaging.sharing.mediapreview.MediaSharePreviewPlayableView;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.p116ui.media.attachments.source.MediaResourceSendSource;
import com.facebook.user.model.UserKey;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class HGI implements Callable {

    /* renamed from: $t */
    public final int f2062$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public HGI(int i, Object obj, Object obj2, Object obj3) {
        this.f2062$t = i;
        this.A02 = obj3;
        this.A01 = obj2;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:304:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:427:0x054b A[Catch: Exception -> 0x0678, TRY_ENTER, TryCatch #4 {Exception -> 0x0678, blocks: (B:362:0x03c0, B:364:0x03eb, B:365:0x03ed, B:367:0x03fe, B:368:0x0400, B:370:0x0412, B:371:0x0414, B:373:0x0437, B:377:0x0441, B:381:0x044c, B:384:0x045f, B:387:0x0472, B:388:0x047e, B:390:0x0483, B:392:0x048d, B:393:0x0491, B:395:0x04ac, B:397:0x04b8, B:412:0x04e8, B:414:0x04f4, B:416:0x0505, B:419:0x0511, B:427:0x054b, B:433:0x0566, B:434:0x0574, B:436:0x0588, B:441:0x0594, B:443:0x05b9, B:446:0x05c1, B:448:0x05d1, B:458:0x05e9, B:461:0x05f1, B:463:0x0615, B:465:0x0633, B:460:0x05ef, B:459:0x05ec, B:468:0x0673, B:469:0x0677, B:466:0x0669, B:398:0x04bd, B:467:0x066e, B:380:0x044a, B:378:0x0444, B:379:0x0447), top: B:530:0x03c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:448:0x05d1 A[Catch: Exception -> 0x0678, TryCatch #4 {Exception -> 0x0678, blocks: (B:362:0x03c0, B:364:0x03eb, B:365:0x03ed, B:367:0x03fe, B:368:0x0400, B:370:0x0412, B:371:0x0414, B:373:0x0437, B:377:0x0441, B:381:0x044c, B:384:0x045f, B:387:0x0472, B:388:0x047e, B:390:0x0483, B:392:0x048d, B:393:0x0491, B:395:0x04ac, B:397:0x04b8, B:412:0x04e8, B:414:0x04f4, B:416:0x0505, B:419:0x0511, B:427:0x054b, B:433:0x0566, B:434:0x0574, B:436:0x0588, B:441:0x0594, B:443:0x05b9, B:446:0x05c1, B:448:0x05d1, B:458:0x05e9, B:461:0x05f1, B:463:0x0615, B:465:0x0633, B:460:0x05ef, B:459:0x05ec, B:468:0x0673, B:469:0x0677, B:466:0x0669, B:398:0x04bd, B:467:0x066e, B:380:0x044a, B:378:0x0444, B:379:0x0447), top: B:530:0x03c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:466:0x0669 A[Catch: Exception -> 0x0678, TryCatch #4 {Exception -> 0x0678, blocks: (B:362:0x03c0, B:364:0x03eb, B:365:0x03ed, B:367:0x03fe, B:368:0x0400, B:370:0x0412, B:371:0x0414, B:373:0x0437, B:377:0x0441, B:381:0x044c, B:384:0x045f, B:387:0x0472, B:388:0x047e, B:390:0x0483, B:392:0x048d, B:393:0x0491, B:395:0x04ac, B:397:0x04b8, B:412:0x04e8, B:414:0x04f4, B:416:0x0505, B:419:0x0511, B:427:0x054b, B:433:0x0566, B:434:0x0574, B:436:0x0588, B:441:0x0594, B:443:0x05b9, B:446:0x05c1, B:448:0x05d1, B:458:0x05e9, B:461:0x05f1, B:463:0x0615, B:465:0x0633, B:460:0x05ef, B:459:0x05ec, B:468:0x0673, B:469:0x0677, B:466:0x0669, B:398:0x04bd, B:467:0x066e, B:380:0x044a, B:378:0x0444, B:379:0x0447), top: B:530:0x03c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0673 A[Catch: Exception -> 0x0678, TryCatch #4 {Exception -> 0x0678, blocks: (B:362:0x03c0, B:364:0x03eb, B:365:0x03ed, B:367:0x03fe, B:368:0x0400, B:370:0x0412, B:371:0x0414, B:373:0x0437, B:377:0x0441, B:381:0x044c, B:384:0x045f, B:387:0x0472, B:388:0x047e, B:390:0x0483, B:392:0x048d, B:393:0x0491, B:395:0x04ac, B:397:0x04b8, B:412:0x04e8, B:414:0x04f4, B:416:0x0505, B:419:0x0511, B:427:0x054b, B:433:0x0566, B:434:0x0574, B:436:0x0588, B:441:0x0594, B:443:0x05b9, B:446:0x05c1, B:448:0x05d1, B:458:0x05e9, B:461:0x05f1, B:463:0x0615, B:465:0x0633, B:460:0x05ef, B:459:0x05ec, B:468:0x0673, B:469:0x0677, B:466:0x0669, B:398:0x04bd, B:467:0x066e, B:380:0x044a, B:378:0x0444, B:379:0x0447), top: B:530:0x03c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:528:0x053a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object call() throws IOException, CP3 {
        String strA0s;
        String str;
        Long nullableLong;
        ImmutableList immutableListA00;
        ImmutableList immutableListA002;
        ImmutableList immutableListA003;
        long j;
        String strA16;
        boolean zA1O;
        String strA03;
        String strA0q;
        String strA0r;
        String strValueOf;
        Boolean nullableBoolean;
        IllegalStateException th;
        String str2;
        boolean z;
        String str3;
        Integer nullableInteger;
        int iIntValue;
        Object obj;
        String strA01;
        C1OB c1obA02;
        C99824lL c99824lL;
        long j2;
        switch (this.f2062$t) {
            case 0:
                FbUserSession fbUserSession = (FbUserSession) this.A00;
                AbstractC272018e.A09(((C200479eX) this.A02).A00.A00.A00, 66026);
                return C1O9.A02(fbUserSession).A05(new C99824lL((C84803wu) this.A01), C1081055s.A01);
            case 1:
                c1obA02 = C1O9.A02((FbUserSession) this.A00);
                c99824lL = new C99824lL((C84803wu) this.A01);
                j2 = 2654357411487308L;
                break;
            case 2:
                c1obA02 = C1O9.A02((FbUserSession) this.A00);
                c99824lL = new C99824lL((C84803wu) this.A01);
                j2 = 1647682308724767L;
                break;
            case 3:
                c1obA02 = C1O9.A02((FbUserSession) this.A01);
                c99824lL = new C99824lL((C84803wu) this.A02);
                j2 = 2698089123802894L;
                break;
            case 4:
                C5VS c5vs = new C5VS();
                MediaResource mediaResource = (MediaResource) this.A01;
                c5vs.A08(mediaResource);
                C5VO c5vo = mediaResource.A0R;
                if (c5vo == C5VO.A0I) {
                    MediaMessageFactory mediaMessageFactory = (MediaMessageFactory) this.A02;
                    ((InterfaceC55713RnE) C273418w.A0D(mediaMessageFactory.A0J)).AT6(mediaResource.A0G);
                    C32993Fgs c32993Fgs = (C32993Fgs) C273418w.A0D(mediaMessageFactory.A0K);
                    C24750yX.A0G(this.A00, 0);
                    C273418w.A0G(((C54182bI) C273418w.A0D(c32993Fgs.A04)).A00);
                    if (C34338GIu.A00((C34338GIu) C273418w.A0D(c32993Fgs.A05), mediaResource, false) > EFZ.A00()) {
                        throw new CP3("Video is too large to send.");
                    }
                } else if (c5vo == C5VO.A0G) {
                    MediaMessageFactory mediaMessageFactory2 = (MediaMessageFactory) this.A02;
                    C273418w.A0G(mediaMessageFactory2.A0D);
                    c5vs.A03(((C5VN) C273418w.A0D(mediaMessageFactory2.A08)).A0A((FbUserSession) this.A00, mediaResource).A0G);
                }
                return ((C5VN) C273418w.A0D(((MediaMessageFactory) this.A02).A08)).A09((FbUserSession) this.A00, AbstractC93734aB.A0p(c5vs));
            case 5:
                MWC mwc = (MWC) this.A02;
                C5RA c5ra = mwc.A04;
                InterfaceC93664a3 interfaceC93664a3 = mwc.A0F;
                MediaResource mediaResource2 = (MediaResource) this.A00;
                C32667FUs c32667FUs = new C32667FUs();
                c32667FUs.A00 = mediaResource2;
                HashMap map = new HashMap(mediaResource2.A0d);
                c32667FUs.A01 = map;
                if (!mediaResource2.A0Z.equals(MediaResourceSendSource.A03)) {
                    C5VT c5vt = mediaResource2.A0P;
                    if (c5vt.A00()) {
                        map.put("camera_position", c5vt == C5VT.A0N ? "back_facing" : AbstractC93724aA.A00(353));
                        strA01 = "selfie_cam";
                    } else {
                        strA01 = mediaResource2.A01();
                    }
                }
                map.put("image_send_source", strA01);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c5ra.A00(interfaceC93664a3, (C863740i) this.A01, c32667FUs);
            case 6:
                C02M.A05("MontageListSortHelper.sortData_internal", -1584224008);
                try {
                    C36171hI c36171hIA00 = AnonymousClass649.A00((FbUserSession) this.A00, GK6.A03, (AnonymousClass649) C273418w.A0D(((GK6) this.A02).A00), EnumC36231hP.A0S, GHR.A00, (List) this.A01);
                    C02M.A05("MontageListLoaderUtil:groupItems", 1192504444);
                    try {
                        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
                        ImmutableList.Builder builderA0x2 = AbstractC93734aB.A0x();
                        ImmutableList immutableList = c36171hIA00.A00;
                        C24750yX.A0B(immutableList);
                        ImmutableList immutableList2 = c36171hIA00.A01;
                        C24750yX.A0B(immutableList2);
                        for (C03R c03r : AbstractC12100Xa.A0s(AbstractC12100Xa.A0d(immutableList, immutableList2), GHR.A02)) {
                            MontageBucketPreview montageBucketPreview = (MontageBucketPreview) c03r.first;
                            if (montageBucketPreview != null) {
                                builderA0x.add((Object) montageBucketPreview);
                            }
                            RankingLoggingItem rankingLoggingItem = (RankingLoggingItem) c03r.second;
                            if (rankingLoggingItem != null) {
                                builderA0x2.add((Object) rankingLoggingItem);
                            }
                        }
                        C36171hI c36171hI = new C36171hI(builderA0x.build(), builderA0x2.build(), c36171hIA00.A02);
                        C02M.A00(-1008632713);
                        C02M.A00(-1825752449);
                        return c36171hI;
                    } catch (Throwable th2) {
                        C02M.A00(-1171930910);
                        throw th2;
                    }
                } catch (Throwable th3) {
                    C02M.A00(228414859);
                    throw th3;
                }
            case 7:
                GQG gqg = (GQG) this.A01;
                gqg.A05 = "";
                G3K g3k = (G3K) C273418w.A0D(gqg.A03);
                FbUserSession fbUserSession2 = gqg.A00;
                ImmutableList immutableList3 = (ImmutableList) this.A00;
                FO1 fo1 = (FO1) this.A02;
                C24750yX.A0G(fbUserSession2, 0);
                C24750yX.A0G(fo1, 3);
                C81243pv c81243pvCfH = ((HOL) C273418w.A0D(g3k.A02)).CfH();
                C2L6 c2l6A0v = AbstractC93734aB.A0v();
                C77173i9 c77173i9 = new C77173i9(c2l6A0v._nodeFactory);
                c2l6A0v._children.put("selected_users", c77173i9);
                C4GG c4ggA0e = C18N.A0e(immutableList3);
                while (c4ggA0e.hasNext()) {
                    c77173i9._children.add(new C2L9(AbstractC22358AkJ.A0B(C18N.A0Z(c4ggA0e))));
                }
                c2l6A0v.A0r("query", "");
                String strA0i = C18P.A0i();
                c2l6A0v.A0r("id", strA0i);
                C4ZI gz0 = new Gz0(immutableList3, strA0i);
                long jA0B = C18N.A0B(C1CO.A08(), 36595423464983335L);
                C0M4 c0m4 = g3k.A00.A00;
                long jA0F = C18P.A0F(c0m4);
                GKF gkfA04 = c81243pvCfH.A04(gz0, c2l6A0v, "/generative_group_ranking_send_selected_users", "/generative_group_ranking_send_updated_scores", jA0B);
                long jA0F2 = C18P.A0F(c0m4);
                boolean z2 = gkfA04.A04;
                C273418w.A0G(g3k.A01);
                int size = immutableList3.size();
                int size2 = (!z2 || (obj = gkfA04.A03) == null) ? 0 : ((G2v) obj).A02.size();
                int length = "".length();
                long j3 = jA0F2 - jA0F;
                C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "ranking_group_thread_creation_latency");
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A5q(fo1, "surface_name");
                    c62112rgA0A.A6X("suggested_user_count", ECH.A0t(c62112rgA0A, C18N.A0l(size), "selected_users_count", size2));
                    c62112rgA0A.A6X("mqtt_latency", Long.valueOf(j3));
                    c62112rgA0A.A5N("is_mqtt_successful", Boolean.valueOf(z2));
                    c62112rgA0A.A6X("query_length", C18N.A0l(length));
                    c62112rgA0A.Beo();
                }
                if (z2) {
                    c81243pvCfH.A07();
                    Object obj2 = gkfA04.A03;
                    if (obj2 != null) {
                        return obj2;
                    }
                } else {
                    C18960nH.A0P("OmnipickerRealTimeMqttHandler", "MQTT failed to get updated scores with error %s", gkfA04.A01);
                    c81243pvCfH.A07();
                }
                return G2v.A03;
            case 8:
                FVS fvs = (FVS) C273418w.A0D(((FXs) this.A02).A01);
                ECS ecs = (ECS) ECF.A1D((Future) this.A01);
                ECS ecs2 = (ECS) ECF.A1D((Future) this.A00);
                boolean zA0Q = C24750yX.A0Q(0, ecs, ecs2);
                C066307b c066307bA14 = AbstractC22359AkK.A14(ecs2);
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA14);
                Iterator it = c066307bA14.iterator();
                while (it.hasNext()) {
                    int iA00 = ((AbstractC09700Me) it).A00();
                    long jA07 = AbstractC22353AkE.A07(ecs2, iA00, 0);
                    long jA072 = AbstractC22353AkE.A07(ecs2, iA00, zA0Q ? 1 : 0);
                    String strA0p = AbstractC22357AkI.A0p(ecs2, iA00);
                    String strA0q2 = AbstractC22357AkI.A0q(ecs2, iA00);
                    C24750yX.A0C(strA0q2);
                    int iA01 = AbstractC22357AkI.A01(ecs2, iA00);
                    C31731ErW c31731ErW = new C31731ErW();
                    c31731ErW.A02 = jA07;
                    c31731ErW.A01 = jA072;
                    c31731ErW.A03 = strA0p;
                    c31731ErW.A04 = strA0q2;
                    c31731ErW.A00 = iA01;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    arrayListA1R.add(c31731ErW);
                }
                LinkedHashMap linkedHashMapA10 = C18N.A10();
                Iterator it2 = arrayListA1R.iterator();
                while (it2.hasNext()) {
                    C31731ErW c31731ErW2 = (C31731ErW) it2.next();
                    List list = (List) AbstractC22361AkM.A0n(new P1I(c31731ErW2.A00, c31731ErW2.A02, 0), linkedHashMapA10);
                    String strValueOf2 = String.valueOf(c31731ErW2.A01);
                    String str4 = c31731ErW2.A04;
                    ECF.A1X(str4);
                    list.add(new CallLinkParticipant(strValueOf2, str4, c31731ErW2.A03));
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                int iA04 = C18N.A04(ecs);
                for (int i = 0; i < iA04; i++) {
                    try {
                        strA0s = AbstractC22356AkH.A0s(ecs.mResultSet, i, 2);
                        str = (String) AbstractC93744aC.A0f(fvs.A00, 66270);
                        nullableLong = ecs.mResultSet.getNullableLong(i, 19);
                        long jA073 = AbstractC22353AkE.A07(ecs, i, 0);
                        Iterable iterable = (List) linkedHashMapA10.get(new P1I(zA0Q ? 1 : 0, jA073, 0));
                        if (iterable == null) {
                            iterable = C17700kr.A00;
                        }
                        immutableListA00 = AbstractC07670Bu.A00(iterable);
                        Iterable iterable2 = (List) linkedHashMapA10.get(new P1I(2, jA073, 0));
                        if (iterable2 == null) {
                            iterable2 = C17700kr.A00;
                        }
                        immutableListA002 = AbstractC07670Bu.A00(iterable2);
                        Iterable iterable3 = (List) linkedHashMapA10.get(new P1I(3, jA073, 0));
                        if (iterable3 == null) {
                            iterable3 = C17700kr.A00;
                        }
                        immutableListA003 = AbstractC07670Bu.A00(iterable3);
                        j = ecs.mResultSet.getLong(i, 6);
                        strA16 = AbstractC93734aB.A16(ecs, i, 3);
                        ImmutableList.m410of();
                        ImmutableList.m410of();
                        zA1O = AnonymousClass001.A1O(ecs.mResultSet.getInteger(i, 8));
                        int iA002 = ECS.A00(ecs, i, 8);
                        strA03 = C24750yX.A03(iA002 != 0 ? iA002 != zA0Q ? iA002 != 2 ? EnumC32488FMg.UNSET_OR_UNRECOGNIZED_ENUM_VALUE : EnumC32488FMg.LOCKED_BY_OWNER_DISCONNECT : EnumC32488FMg.LOCKED_BY_OWNER : EnumC32488FMg.OPEN);
                        strA0q = AbstractC22357AkI.A0q(ecs, i);
                        ECF.A1X(strA0q);
                        strA0r = AbstractC22357AkI.A0r(ecs, i);
                        if (strA0r == null) {
                            strA0r = "";
                        }
                        strValueOf = String.valueOf(jA073);
                        ECF.A1W(strValueOf);
                        nullableBoolean = ecs.mResultSet.getNullableBoolean(i, 32);
                    } catch (Exception e) {
                        C18960nH.A0J("MsysCallLinkModelConverter", "failed to parse msys row to calllinkmodel", e);
                    }
                    if (nullableBoolean != null) {
                        boolean zBooleanValue = nullableBoolean.booleanValue();
                        switch (ecs.mResultSet.getInteger(i, 14)) {
                            case 1:
                                str2 = "MESSENGER";
                                break;
                            case 2:
                                str2 = "FRIEND_JOINUPS";
                                break;
                            case 3:
                                str2 = "GROUP";
                                break;
                            case 4:
                                str2 = "EVENT";
                                break;
                            case 5:
                                str2 = "DATING";
                                break;
                            case 6:
                                str2 = "WORKPLACE";
                                break;
                            case 7:
                                str2 = "INSTAGRAM";
                                break;
                            case 8:
                            default:
                                str2 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                break;
                            case 9:
                                str2 = "MESSENGER_V2";
                                break;
                            case 10:
                                str2 = "WORKPLACE_GROUP";
                                break;
                            case 11:
                                str2 = "GENERIC";
                                break;
                        }
                        Long nullableLong2 = ecs.mResultSet.getNullableLong(i, 25);
                        long jLongValue = nullableLong2 != null ? nullableLong2.longValue() : TimeUnit.MILLISECONDS.toSeconds(j);
                        int integer = ecs.mResultSet.getInteger(i, 15);
                        C33879FxU c33879FxU = (C33879FxU) C273418w.A0D(fvs.A01);
                        boolean z3 = false;
                        if (j > 0) {
                            long jA00 = j - C273418w.A00(c33879FxU.A00);
                            if (jA00 < 0) {
                                jA00 = Math.abs(jA00);
                            }
                            if (jA00 < 600000) {
                                z3 = true;
                            }
                        }
                        C33879FxU c33879FxU2 = (C33879FxU) C273418w.A0D(fvs.A01);
                        if (j > 0) {
                            C0M4 c0m42 = c33879FxU2.A00.A00;
                            if (j - C18P.A0F(c0m42) < 43200000) {
                                z = true;
                                if (j <= C18P.A0F(c0m42)) {
                                }
                                String string = ecs.mResultSet.getString(i, 33);
                                String string2 = ecs.mResultSet.getString(i, 34);
                                C2N6.A07(string2, "linkCreatorName");
                                C2N6.A07(strA0s, "linkCreatorId");
                                C2N6.A07(strA16, "linkUrl");
                                if (AbstractC32592FQq.A00 == null) {
                                    try {
                                        if (AbstractC32592FQq.A00 == null) {
                                            AbstractC32592FQq.A00 = new C33273Fmn();
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                }
                                if (strA16 == null) {
                                    String strA00 = AbstractC33265Fmf.A00(strA16);
                                    C2N6.A07(strA00, "shareableLinkUrl");
                                    String string3 = ecs.mResultSet.getString(i, 23);
                                    String str5 = string3 != null ? string3 : "";
                                    Long lValueOf = nullableLong != null ? Long.valueOf(TimeUnit.SECONDS.toMillis(nullableLong.longValue())) : null;
                                    int integer2 = ecs.mResultSet.getInteger(i, 11);
                                    Integer nullableInteger2 = ecs.mResultSet.getNullableInteger(i, 12);
                                    boolean z4 = true;
                                    if ((nullableInteger2 == null || ((iIntValue = nullableInteger2.intValue()) != 2 && iIntValue != zA0Q)) && integer2 != zA0Q) {
                                        z4 = false;
                                    }
                                    boolean zAreEqual = C24750yX.areEqual(strA0s, str);
                                    C2N6.A07(immutableListA00, "activeParticipants");
                                    C2N6.A07(immutableListA002, "interestedParticipants");
                                    HashSet hashSetA0x = AnonymousClass001.A0x();
                                    ImmutableList.m410of();
                                    Integer nullableInteger3 = ecs.mResultSet.getNullableInteger(i, 13);
                                    if (nullableInteger3 != null) {
                                        int iIntValue2 = nullableInteger3.intValue();
                                        if (iIntValue2 == 2) {
                                            str3 = "WHITELISTED_PARTICIPANTS";
                                        } else if (iIntValue2 == zA0Q) {
                                            str3 = "ALL_FRIENDS";
                                        } else if (iIntValue2 == 3) {
                                            str3 = "FRIENDS_AND_CUSTOM";
                                        }
                                        HashSet hashSetA0e = AbstractC93764aE.A0e("visibilityMode", hashSetA0x, hashSetA0x);
                                        nullableInteger = ecs.mResultSet.getNullableInteger(i, 12);
                                        if (nullableInteger == null) {
                                            int iIntValue3 = nullableInteger.intValue();
                                            Integer num = (iIntValue3 == 0 || iIntValue3 == zA0Q) ? C0RG.A0j : iIntValue3 != 2 ? C0RG.A00 : C0RG.A0C;
                                            C2N6.A07(num, "joinPermission");
                                            HashSet hashSetA13 = AbstractC22362AkN.A13("joinPermission", hashSetA0e);
                                            C2N6.A07(immutableListA003, "whitelistedParticipants");
                                            JoinableVideoChatAvailabilitySettings joinableVideoChatAvailabilitySettings = new JoinableVideoChatAvailabilitySettings();
                                            joinableVideoChatAvailabilitySettings.A01 = num;
                                            joinableVideoChatAvailabilitySettings.A02 = str3;
                                            C2N6.A07(immutableListA003, "whitelistedParticipants");
                                            joinableVideoChatAvailabilitySettings.A00 = immutableListA003;
                                            joinableVideoChatAvailabilitySettings.A03 = Collections.unmodifiableSet(hashSetA13);
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            boolean z5 = ecs.mResultSet.getBoolean(i, 22);
                                            boolean z6 = !ecs.mResultSet.getBoolean(i, 16);
                                            boolean zA1P = AnonymousClass001.A1P(ecs.mResultSet.getInteger(i, 9), zA0Q ? 1 : 0);
                                            boolean z7 = ecs.mResultSet.getBoolean(i, 21);
                                            SpeakeasyRoomOptionsModel speakeasyRoomOptionsModel = new SpeakeasyRoomOptionsModel();
                                            speakeasyRoomOptionsModel.A00 = z5;
                                            speakeasyRoomOptionsModel.A01 = z7;
                                            speakeasyRoomOptionsModel.A02 = z6;
                                            speakeasyRoomOptionsModel.A03 = zA1P;
                                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                            builder.add((Object) new CallLinkModel(joinableVideoChatAvailabilitySettings, speakeasyRoomOptionsModel, immutableListA00, immutableListA002, lValueOf, strA0r, strValueOf, string, strA0s, string2, str5, str2, strA16, strA03, strA0q, strA00, integer, jLongValue, j, z3, zAreEqual, zA1O, zBooleanValue, z, z4));
                                        } else {
                                            th = AnonymousClass001.A0P("Required value was null.");
                                        }
                                    }
                                    str3 = "UNSET_OR_UNRECOGNIZED_ENUM_VALUE";
                                    HashSet hashSetA0e2 = AbstractC93764aE.A0e("visibilityMode", hashSetA0x, hashSetA0x);
                                    nullableInteger = ecs.mResultSet.getNullableInteger(i, 12);
                                    if (nullableInteger == null) {
                                    }
                                } else {
                                    th = AnonymousClass001.A0P("Required value was null.");
                                }
                            }
                        }
                        z = false;
                        String string4 = ecs.mResultSet.getString(i, 33);
                        String string22 = ecs.mResultSet.getString(i, 34);
                        C2N6.A07(string22, "linkCreatorName");
                        C2N6.A07(strA0s, "linkCreatorId");
                        C2N6.A07(strA16, "linkUrl");
                        if (AbstractC32592FQq.A00 == null) {
                        }
                        if (strA16 == null) {
                        }
                    } else {
                        th = AnonymousClass001.A0P("Required value was null.");
                    }
                    throw th;
                    break;
                }
                return C1C4.A01(builder);
            case 9:
                FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                ((C1738589w) this.A00).A01.get();
                C1OB c1obA022 = C1O9.A02(fbUserSession3);
                C84793wt c84793wt = (C84793wt) this.A02;
                AbstractC93734aB.A1N(c84793wt, 308851093610228L);
                return c1obA022.A03(c84793wt);
            case 10:
                FbUserSession fbUserSession4 = (FbUserSession) this.A00;
                C273418w.A0G(((CUG) this.A02).A02);
                return C1O9.A02(fbUserSession4).A06((AbstractC91064Mx) this.A01);
            case 11:
                return AbstractC29301Ir.A02(AbstractC53412Zr.A01(new C30351EJj(C273418w.A0D(((C32994Fgt) this.A02).A06), this.A00, 11), (Iterable) this.A01));
            case 12:
                MediaSharePreviewPlayableView mediaSharePreviewPlayableView = (MediaSharePreviewPlayableView) this.A02;
                FbUserSession fbUserSession5 = (FbUserSession) this.A00;
                MediaResource mediaResource3 = (MediaResource) this.A01;
                Comparator comparator = MediaResource.A1H;
                C5VS c5vsA01 = C5VS.A01(mediaResource3);
                if (mediaSharePreviewPlayableView.A05 == C5VO.A0I && c5vsA01.A0P == C5VT.A0S) {
                    c5vsA01.A06(C5VT.A05);
                }
                ((C5VN) C273418w.A0D(mediaSharePreviewPlayableView.A0A)).A0C(fbUserSession5, c5vsA01);
                return AbstractC93734aB.A0p(c5vsA01);
            case 13:
                AnonymousClass473 anonymousClass473 = (AnonymousClass473) this.A01;
                boolean z8 = false;
                C29931Lm c29931LmA0L = AbstractC93734aB.A0L(anonymousClass473, 66419);
                C49W c49w = (C49W) C1C7.A02(null, anonymousClass473, 65713);
                if (c49w.BV1()) {
                    C40531pn c40531pn = (C40531pn) c49w;
                    if (((C8BY) c29931LmA0L.get()).A0w(c40531pn.A0V)) {
                        boolean z9 = c40531pn.A0V;
                        C8BY c8by = (C8BY) c29931LmA0L.get();
                        if (z9) {
                            c8by.A0f(null);
                        } else {
                            c8by.A0b();
                        }
                        z8 = true;
                    }
                }
                return Boolean.valueOf(z8);
            case 14:
                Future future = (Future) this.A00;
                Future future2 = (Future) this.A01;
                try {
                    C7JK c7jk = (C7JK) C1E6.A0B(future);
                    ThreadKey threadKey = (ThreadKey) C1E6.A0B(future2);
                    Boolean boolValueOf = Boolean.valueOf(C112695Px.A02(c7jk));
                    if (threadKey == null) {
                        throw AnonymousClass001.A0P("ThreadKey cannot be null");
                    }
                    threadKey.A0z();
                    return ImmutableList.m412of((Object) threadKey, (Object) boolValueOf);
                } catch (ExecutionException e2) {
                    throw new RuntimeException(e2.getCause());
                }
            case 15:
                return ((C34443GSd) ((C32912Fef) this.A00).A01.get()).A08((CallerContext) this.A01, (FetchThreadListParams) this.A02);
            case 16:
                C34699Gdr c34699Gdr = (C34699Gdr) this.A00;
                FbUserSession fbUserSession6 = (FbUserSession) this.A02;
                Collection collection = (Collection) this.A01;
                c34699Gdr.A02.A00();
                ImmutableList.Builder builder2 = ImmutableList.builder();
                C473126d c473126dA00 = c34699Gdr.A03.A00("quick promotion users loader");
                c473126dA00.A06 = UserKey.A03(collection);
                builder2.addAll(c34699Gdr.A04.A01(fbUserSession6, c473126dA00));
                return builder2.build();
            case 17:
                C34214GCw c34214GCw = (C34214GCw) this.A00;
                try {
                    Preconditions.checkNotNull(((C4DS) this.A01).A01((Locale) this.A02), "Prefetch null native pack");
                    return new C28551Ff(true, null);
                } catch (Exception e3) {
                    C273418w.A0C(((G7W) c34214GCw.A01.get()).A00).markerAnnotate(30474249, "native_download_fail", e3.toString());
                    return new C28551Ff(false, e3);
                }
            default:
                return null;
        }
        return ECI.A0p(c1obA02, c99824lL, j2);
    }
}
