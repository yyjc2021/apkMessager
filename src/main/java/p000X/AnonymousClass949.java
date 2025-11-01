package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.cameracore.mediapipeline.services.gallerypicker.GalleryPickerServiceContent;
import com.facebook.graphservice.tree.TreeJNI;
import com.facebook.messaging.composer.quickreply.plugins.quickreplydataloader.fandom.FandomQuickReplyDataLoaderPluginImplementation;
import com.facebook.messaging.contextbanner.plugins.core.threadviewdata.ContextBannerThreadData;
import com.facebook.messaging.model.platformmetadata.types.quickreply.QuickReplyItem;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebook.messaging.rtc.incall.plugins.notification.feature.coplay.CoplayImplementation;
import com.facebook.stickers.model.Sticker;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import dalvik.annotation.optimization.NeverInline;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.949 */
/* loaded from: classes5.dex */
public final class AnonymousClass949 implements C4LW {

    /* renamed from: $t */
    public final int f641$t;
    public final Object A00;
    public final Object A01;

    @NeverInline
    public AnonymousClass949(Object obj, Object obj2, int i) {
        this.f641$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        switch (this.f641$t) {
            case 0:
                FandomQuickReplyDataLoaderPluginImplementation fandomQuickReplyDataLoaderPluginImplementation = (FandomQuickReplyDataLoaderPluginImplementation) this.A01;
                fandomQuickReplyDataLoaderPluginImplementation.A03.A01(new C137466cK((ThreadKey) this.A00, ImmutableList.copyOf((Collection) FandomQuickReplyDataLoaderPluginImplementation.A00())));
                return;
            case 1:
                C24750yX.A0G(th, 0);
                ((ContextBannerThreadData) this.A01).A04.A01(InterfaceC182638if.class, C141266jF.A00);
                ((C182528iT) this.A00).A00(th, 0, false);
                return;
            case 2:
                C24750yX.A0G(th, 0);
                ((AbstractC62992t9) this.A00).setException(th);
                return;
            case 3:
                InterfaceC21949Ad8 interfaceC21949Ad8 = (InterfaceC21949Ad8) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (AbstractC165637oT.A1W(mainLooper)) {
                    interfaceC21949Ad8.CQH(null);
                    return;
                } else {
                    new Handler(mainLooper).post(new RunnableC21498APa(interfaceC21949Ad8));
                    return;
                }
            case 4:
                ((C122325pO) this.A00).A04.remove(this.A01);
                return;
            case 5:
                C24750yX.A0G(th, 0);
                C8IB c8ib = (C8IB) this.A01;
                ((C201669ha) AbstractC29061Hl.A06(c8ib.A04, 67108)).A02("camera_start_failure", th.toString());
                C206019pw c206019pw = c8ib.A01;
                if (c206019pw == null) {
                    C24750yX.A0O("stateUpdateDelegate");
                    throw C0RU.createAndThrow();
                }
                c206019pw.A00.A0D(th);
                return;
            case 6:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A02("CoplayPlayerSharedState", "Fetch match failed with an exception.", th, new Object[0]);
                return;
            case 7:
                C24750yX.A0G(th, 0);
                C78353kW c78353kW = C78343kV.A03;
                StringBuilder sbA0k = AnonymousClass001.A0k();
                sbA0k.append("Could not load thread tile for user ");
                c78353kW.A03("AudioParticipantRsysPresenter", AnonymousClass001.A0b(((BTN) this.A00).A00, sbA0k), th, new Object[0]);
                return;
            case 8:
                C24750yX.A0G(th, 0);
                C78343kV.A03.A06("CryptoFetchThreadImpl", "Failed to fetch threads for participants from MsysCryptoLookup.getThreadsForParticipants", new Object[0]);
                throw new RuntimeException("Error while getting thread for participants", th);
            case 9:
                C24750yX.A0G(th, 0);
                ((C4LW) this.A01).onFailure(th);
                return;
            case 10:
                return;
            default:
                ((AbstractC62992t9) this.A00).set(new C27201CqW(C18N.A0c(), null));
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:479:0x04f6  */
    @Override // p000X.C4LW
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) throws JSONException {
        FandomQuickReplyDataLoaderPluginImplementation fandomQuickReplyDataLoaderPluginImplementation;
        List listA00;
        HT4 ht4;
        ImmutableList immutableListAnY;
        Uri uri;
        C194669Gg c194669GgA0w;
        BOE boeA0w;
        C194339Ez c194339EzA0x;
        C78353kW c78353kW;
        String str;
        HT4 ht42;
        AbstractC62992t9 abstractC62992t9;
        ImmutableList immutableListA0c;
        ThreadKey threadKey;
        switch (this.f641$t) {
            case 0:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                if (abstractC1519679d == null || (ht4 = (HT4) abstractC1519679d.A03) == null) {
                    fandomQuickReplyDataLoaderPluginImplementation = (FandomQuickReplyDataLoaderPluginImplementation) this.A01;
                    listA00 = FandomQuickReplyDataLoaderPluginImplementation.A00();
                } else {
                    fandomQuickReplyDataLoaderPluginImplementation = (FandomQuickReplyDataLoaderPluginImplementation) this.A01;
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    TreeJNI treeJNIA0O = ht4.A0O(C9GF.class, -184277173);
                    if (treeJNIA0O != null) {
                        boolean z = treeJNIA0O.getBooleanValue(-926252626);
                        HT4 ht4A0F = AbstractC165607oQ.A0F(ht4, C9GF.class, -184277173);
                        ImmutableList immutableListA0x = ht4A0F != null ? AbstractC165607oQ.A0x(ht4A0F, C9GE.class, -588122831, -1336450736) : null;
                        if (z && immutableListA0x != null) {
                            C066307b c066307bA09 = AbstractC066207a.A09(0, immutableListA0x.size());
                            ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                            Iterator it = c066307bA09.iterator();
                            while (it.hasNext()) {
                                int iA00 = ((AbstractC09700Me) it).A00();
                                C8Y3 c8y3 = new C8Y3();
                                c8y3.A0B = String.valueOf(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0l());
                                c8y3.A02 = C8Y2.FANDOM;
                                c8y3.A0A = String.valueOf(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0t(629233382));
                                c8y3.A08 = String.valueOf(AbstractC165607oQ.A0G(immutableListA0x, iA00).A0t(3226745));
                                arrayListA1R.add(Boolean.valueOf(arrayListA0t.add(new QuickReplyItem(c8y3))));
                            }
                        }
                        arrayListA0t.addAll(FandomQuickReplyDataLoaderPluginImplementation.A00());
                        listA00 = arrayListA0t;
                    }
                }
                fandomQuickReplyDataLoaderPluginImplementation.A03.A01(new C137466cK((ThreadKey) this.A00, ImmutableList.copyOf((Collection) listA00)));
                return;
            case 1:
                InterfaceC182638if interfaceC182638if = (InterfaceC182638if) obj;
                InterfaceC182638if interfaceC182638if2 = interfaceC182638if;
                C180548eO c180548eO = ((ContextBannerThreadData) this.A01).A04;
                if (interfaceC182638if == null) {
                    interfaceC182638if2 = C141266jF.A00;
                }
                c180548eO.A01(InterfaceC182638if.class, interfaceC182638if2);
                C182528iT c182528iT = (C182528iT) this.A00;
                CharSequence charSequenceAxk = interfaceC182638if != null ? interfaceC182638if.Axk() : null;
                int size = 0;
                if (charSequenceAxk != null && charSequenceAxk.length() != 0) {
                    if (interfaceC182638if != null && (immutableListAnY = interfaceC182638if.AnY()) != null) {
                        size = immutableListAnY.size();
                    }
                    size++;
                }
                c182528iT.A00(null, size, true);
                return;
            case 2:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                if (threadSummary != null) {
                    try {
                        ThreadKey threadKey2 = threadSummary.A0i;
                        if (threadKey2.A1C()) {
                            C37771kB c37771kB = (C37771kB) AbstractC29061Hl.A06(((C199449bc) this.A01).A00, 98354);
                            Executor executorA1F = AbstractC93734aB.A1F(16445);
                            Long lA0j = AbstractC165617oR.A0j(threadKey2);
                            Long lValueOf = Long.valueOf(threadKey2.A01);
                            InterfaceExecutorC879147r interfaceExecutorC879147rARm = c37771kB.mMailboxApiHandleMetaProvider.ARm(0);
                            C1070751e c1070751e = new C1070751e(interfaceExecutorC879147rARm);
                            int iA02 = AbstractC62092re.A02(c1070751e, "loadOrcaGroupThreadNameLookup");
                            C18N.A1U(C18P.A1V(c1070751e, interfaceExecutorC879147rARm, new C59032Th5(iA02, 1, c37771kB, lA0j, lValueOf, c1070751e), false), iA02);
                            c1070751e.addResultCallback(executorA1F, new C187678sK((SettableFuture) this.A00, threadSummary, 10));
                            return;
                        }
                    } catch (Throwable th) {
                        ((AbstractC62992t9) this.A00).setException(th);
                        return;
                    }
                }
                ((SettableFuture) this.A00).set(threadSummary);
                return;
            case 3:
                C177968Xu c177968Xu = (C177968Xu) obj;
                InterfaceC21949Ad8 interfaceC21949Ad8 = (InterfaceC21949Ad8) this.A00;
                Looper mainLooper = Looper.getMainLooper();
                if (AbstractC165637oT.A1W(mainLooper)) {
                    interfaceC21949Ad8.CQH(c177968Xu);
                    return;
                } else {
                    new Handler(mainLooper).post(new RunnableC21566ARq(interfaceC21949Ad8, c177968Xu));
                    return;
                }
            case 4:
                ((C122325pO) this.A00).A04.remove(this.A01);
                return;
            case 5:
                C24750yX.A0G(obj, 0);
                C8FE c8fe = C8FE.A04;
                C8IB c8ib = (C8IB) this.A01;
                if (obj != c8fe) {
                    C206019pw c206019pw = c8ib.A01;
                    if (c206019pw == null) {
                        C24750yX.A0O("stateUpdateDelegate");
                        throw C0RU.createAndThrow();
                    }
                    c206019pw.A00.A0D(new SecurityException("Permission is not granted"));
                    return;
                }
                EffectItem effectItem = C8IB.A00(c8ib).A02;
                if (effectItem != null) {
                    long jA01 = effectItem.A01();
                    EffectItem effectItem2 = (EffectItem) this.A00;
                    if (jA01 == effectItem2.A01()) {
                        C273418w.A07(c8ib.A05).A01();
                        C8I7 c8i7A00 = C8IB.A00(c8ib);
                        InterfaceC22260Aig interfaceC22260AigA00 = C8QT.A00(c8ib.A0B);
                        if (interfaceC22260AigA00 == null) {
                            C273418w.A06(c8ib.A0C).DBH(C09D.A00("AvatarInRtcController", "effectManager was null when setting effect"));
                            return;
                        }
                        if (c8i7A00.A03 == C8I9.A04) {
                            interfaceC22260AigA00.CoE(C0RG.A08);
                            interfaceC22260AigA00.Cyc(new A26(C186998qy.A00(effectItem2)));
                            if (C273418w.A0K(c8ib.A0D)) {
                                FbUserSession fbUserSession = c8ib.A04;
                                Context context = c8ib.A03;
                                if (((C6XW) C273418w.A0D(((C1928898c) AbstractC29061Hl.A04(context, fbUserSession, 66833)).A02)).A03()) {
                                    C8HY c8hy = (C8HY) AbstractC29061Hl.A04(context, fbUserSession, 67687);
                                    JSONObject jSONObjectA15 = AnonymousClass001.A15();
                                    jSONObjectA15.put("debugMode", true);
                                    c8hy.A03(jSONObjectA15);
                                }
                            }
                            A2B a2b = (A2B) C273418w.A0D(c8i7A00.A0G);
                            C273418w.A0G(a2b.A03);
                            FbUserSession fbUserSession2 = a2b.A00;
                            if (!C123985sb.A00(fbUserSession2) && a2b.A08 != null) {
                                AbstractC165617oR.A19(a2b.A03, fbUserSession2, 0);
                                if (C18N.A1V(C1DO.A0A, C1CO.A08(), 36313901246193583L)) {
                                    a2b.A02();
                                    return;
                                }
                            }
                            InterfaceC22267Ain interfaceC22267Ain = a2b.A08;
                            if (interfaceC22267Ain == null || (uri = ((AD4) interfaceC22267Ain).A00) == null) {
                                return;
                            }
                            C8HY c8hy2 = a2b.A01;
                            if (c8hy2 != null) {
                                String path = uri.getPath();
                                GalleryPickerServiceContent galleryPickerServiceContent = new GalleryPickerServiceContent();
                                galleryPickerServiceContent.mOrientation = 0;
                                galleryPickerServiceContent.mFilePath = path;
                                galleryPickerServiceContent.mIsPhoto = true;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                List listA07 = C24750yX.A07(galleryPickerServiceContent);
                                InterfaceC22260Aig interfaceC22260AigA002 = C8QT.A00(c8hy2.A02);
                                if (interfaceC22260AigA002 != null) {
                                    interfaceC22260AigA002.CzV(listA07);
                                }
                            }
                            C208739vv c208739vv = a2b.A0A;
                            if (c208739vv != null) {
                                c208739vv.A00(null, interfaceC22267Ain);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 6:
                AbstractC1519679d abstractC1519679d2 = (AbstractC1519679d) obj;
                HT4 ht4A0J = null;
                if (abstractC1519679d2 != null && (ht42 = (HT4) abstractC1519679d2.A03) != null) {
                    ht4A0J = C18N.A0J(ht42, C9F0.class, 613697555, -888116041);
                }
                if (ht4A0J == null) {
                    c78353kW = C78343kV.A03;
                    str = "Could not fetch match. Query result or match is null.";
                } else {
                    C194669Gg c194669GgA0w2 = ((C194739Gn) AbstractC165607oQ.A0H(ht4A0J, C194739Gn.class, -977951403, 163174643)).A0w();
                    if (c194669GgA0w2 != null) {
                        C8QA c8qa = (C8QA) this.A00;
                        c8qa.A04((C194739Gn) AbstractC165607oQ.A0H(ht4A0J, C194739Gn.class, -977951403, 163174643), false);
                        c8qa.A00 = c194669GgA0w2.A0w();
                        for (AbstractC201719hh abstractC201719hh : ((C8QB) this.A01).A00.A0E) {
                            if (abstractC201719hh instanceof C9RI) {
                                C9RI c9ri = (C9RI) abstractC201719hh;
                                switch (c9ri.f692$t) {
                                    case 0:
                                        C197359Ri c197359Ri = (C197359Ri) c9ri.A00;
                                        FbUserSession fbUserSession3 = c197359Ri.A01;
                                        if (C8JG.A03(((AbstractC191338zW) c197359Ri).A00)) {
                                            ((C8GT) AbstractC29061Hl.A04(c197359Ri.A00, fbUserSession3, 66079)).A04(((AbstractC191338zW) c197359Ri).A01, C0RG.A0Y);
                                        }
                                        if (c197359Ri.A07.A0M) {
                                            Context context2 = c197359Ri.A00;
                                            C8II c8ii = (C8II) AbstractC29061Hl.A04(context2, fbUserSession3, 65974);
                                            InterfaceC22289Aj9 interfaceC22289Aj9 = (InterfaceC22289Aj9) AbstractC29061Hl.A04(context2, fbUserSession3, 68165);
                                            if (c8ii.A01() == CLC.A04) {
                                                interfaceC22289Aj9.CrE();
                                                c8ii.A0J.clear();
                                                break;
                                            } else {
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    case 1:
                                        C176248Ks.A03((C176248Ks) c9ri.A00);
                                        break;
                                    case 3:
                                        CoplayImplementation coplayImplementation = (CoplayImplementation) c9ri.A00;
                                        if (!C18N.A1X(C273418w.A09(coplayImplementation.A03), 36313544760892719L)) {
                                            C8KB c8kb = ((AbstractC199529br) coplayImplementation).A00;
                                            if (c8kb != null) {
                                                c8kb.A03(C194939Hi.A00(EnumC34131dQ.A3r, C9Z8.A0J, C18N.A0t(coplayImplementation.A00, 2132021045)));
                                            }
                                            C27792D4l c27792D4lA03 = ((C22539AnJ) C273418w.A0D(coplayImplementation.A02)).A03(coplayImplementation.A01);
                                            c27792D4lA03.A00 = CO3.A09;
                                            c27792D4lA03.A01();
                                        }
                                        C194739Gn c194739Gn = AbstractC165627oS.A0g(coplayImplementation.A05).A01;
                                        if (c194739Gn != null && (c194669GgA0w = c194739Gn.A0w()) != null && (boeA0w = c194669GgA0w.A0w()) != null && (c194339EzA0x = c194739Gn.A0x()) != null) {
                                            FbUserSession fbUserSession4 = coplayImplementation.A01;
                                            AbstractC93754aD.A0I(coplayImplementation.A07).post(new RunnableC21617ATp(coplayImplementation, C24750yX.areEqual(((FbUserSessionImpl) fbUserSession4).A00, c194339EzA0x.A0m()) ? "You" : c194339EzA0x.A0l(), boeA0w.A0l()));
                                            C27792D4l c27792D4lA032 = ((C22539AnJ) C273418w.A0D(coplayImplementation.A02)).A03(fbUserSession4);
                                            c27792D4lA032.A00 = CO3.A06;
                                            c27792D4lA032.A01();
                                            break;
                                        } else {
                                            break;
                                        }
                                        break;
                                }
                            }
                        }
                        return;
                    }
                    c78353kW = C78343kV.A03;
                    str = "Could not fetch game. Game is null.";
                }
                c78353kW.A09("CoplayPlayerSharedState", str, new Object[0]);
                return;
            case 7:
                InterfaceC78183kB interfaceC78183kB = (InterfaceC78183kB) obj;
                C176118Ka c176118Ka = (C176118Ka) this.A01;
                if (c176118Ka.A04 != interfaceC78183kB) {
                    c176118Ka.A04 = interfaceC78183kB;
                    if (!((C8G1) C273418w.A0D(c176118Ka.A0E)).A00() || c176118Ka.A01 == 3) {
                        C176118Ka.A01(c176118Ka);
                        return;
                    }
                    if (interfaceC78183kB == null || interfaceC78183kB.BMX().isEmpty()) {
                        return;
                    }
                    UserKey userKey = (UserKey) interfaceC78183kB.BMX().get(0);
                    int iA05 = AbstractC165627oS.A05(c176118Ka.A0A);
                    C36552HYf c36552HYf = (C36552HYf) C273418w.A0D(c176118Ka.A0H);
                    Uri uri2 = (Uri) AbstractC93744aC.A0g(interfaceC78183kB.BMH(iA05, iA05), 0);
                    if (userKey == null) {
                        C24750yX.A0F(userKey);
                    }
                    c36552HYf.A00(uri2, c176118Ka.A0B, userKey, new C186548qD(c176118Ka, 45), new C186618qK(c176118Ka, 29));
                    return;
                }
                return;
            case 8:
                ThreadSummary threadSummary2 = (ThreadSummary) obj;
                C184908mo c184908mo = (C184908mo) this.A00;
                if (threadSummary2 == null) {
                    C78343kV.A03.A06("CryptoFetchThreadImpl", "Failed to fetch threads for participants from MsysCryptoLookup.getThreadsForParticipants", C18N.A1Z());
                    return;
                }
                ThreadKey threadKey3 = threadSummary2.A0i;
                C24750yX.A0C(threadKey3);
                c184908mo.A00.A1W.A04(threadKey3);
                C78343kV.A03.A05("MessengerWebrtcUiHandler", "Updating ThreadKey from cryptoThreadFetch. ThreadKey %s.", threadKey3.toString());
                return;
            case 9:
                ((C4LW) this.A00).onSuccess(obj);
                return;
            case 10:
                C137236bs c137236bs = (C137236bs) ((Reference) this.A00).get();
                if (c137236bs != null) {
                    AbstractC167517se.A02(c137236bs, (ComposerEvent) this.A01);
                    return;
                }
                return;
            default:
                List list = (List) obj;
                if (list == null || list.isEmpty()) {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    immutableListA0c = C18N.A0c();
                } else {
                    abstractC62992t9 = (AbstractC62992t9) this.A00;
                    C71V c71v = (C71V) this.A01;
                    List list2 = (List) C18N.A0p(list);
                    if (list2 == null) {
                        list2 = C17700kr.A00;
                    }
                    List<Sticker> list3 = (List) AbstractC12100Xa.A0a(list, 1);
                    if (list3 == null) {
                        list3 = C17700kr.A00;
                    }
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    HashSet hashSetA0x = AnonymousClass001.A0x();
                    C146646su c146646su = c71v.A01;
                    boolean zA01 = (c146646su == null || (threadKey = c71v.A00) == null) ? false : c146646su.A01(threadKey);
                    Iterator it2 = list2.iterator();
                    int i = 40;
                    while (true) {
                        if (it2.hasNext()) {
                            Sticker sticker = (Sticker) it2.next();
                            if (zA01 || !AbstractC184588mE.A00(sticker)) {
                                arrayListA0t2.add(sticker);
                                hashSetA0x.add(sticker.A0D);
                                i--;
                                if (i <= 0) {
                                }
                            }
                        } else {
                            for (Sticker sticker2 : list3) {
                                if (!hashSetA0x.contains(sticker2.A0D)) {
                                    arrayListA0t2.add(sticker2);
                                    i--;
                                    if (i == 0) {
                                    }
                                }
                            }
                        }
                    }
                    immutableListA0c = C18N.A0d(arrayListA0t2);
                }
                abstractC62992t9.set(new C27201CqW(immutableListA0c, null));
                return;
        }
    }
}
