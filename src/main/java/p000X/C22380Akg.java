package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import androidx.lifecycle.ViewModelKt;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.memories.e2ee.OnDeviceMemoriesController;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.inspiration.appswitch.MontageInspirationAppSwitchLauncherImpl;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.messaging.montage.data.addyours.participation.repository.AddYoursPromptEditSettingsRepositoryImpl;
import com.facebook.messaging.montage.data.music.repository.MessengerMusicListDataRepositoryImpl;
import com.facebook.messaging.montage.model.cards.MontageMusicSticker;
import com.facebook.messaging.msplit.plugins.conversationstarters.viewbinders.itemviewbinder.MSplitConversationStartersThreadItemViewBinderImplementation;
import com.facebook.messaging.msys.thread.aibot.repository.MetaAiRepository;
import com.facebook.messaging.muteng.queue.DefaultMutationEngineQueue;
import com.facebook.messaging.muteng.scheduler.DefaultMutationEngineScheduler;
import com.facebook.messaging.notify.backgroundaccount.graphql.BackgroundAccountNotifNuxQueryHelper;
import com.facebook.messaging.notify.backgroundaccount.manager.BackgroundAccountNotificationManager;
import com.facebook.messaging.quicksnap.consumption.archive.MsgrQuicksnapArchiveCardViewerFragment;
import com.facebook.messaging.quicksnap.consumption.viewer.MsgrQuicksnapViewerFragment;
import com.facebook.messaging.quicksnap.usecase.MsgrQuicksnapMarkDeletedUsecase;
import com.facebook.messaging.send.trigger.NavigationTrigger;
import com.facebook.messaging.threadview.params.ThreadViewParams;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.aibot.initparams.OnThreadOpenSendMessageParamsMetadata;
import com.facebook.xapp.messaging.aibot.initparams.PhotoPromptMetadata;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.Akg */
/* loaded from: classes6.dex */
public final class C22380Akg extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f861$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22380Akg(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f861$t = i;
        this.A02 = obj;
    }

    public static Object A00(Object obj, C22380Akg c22380Akg) throws NumberFormatException {
        HT4 ht4;
        String strA0k;
        HT4 ht4A0J;
        String strA0k2;
        HT4 ht4A0J2;
        String strA0n;
        HT4 ht4A0J3;
        String strA0o;
        if (c22380Akg.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        HT4 ht4A0J4 = C18N.A0J((HT4) c22380Akg.A01, C23648BGj.class, 669404575, 1083228753);
        if (ht4A0J4 == null) {
            return null;
        }
        ImmutableList immutableListA0c = ht4A0J4.A0c(109620734, C23647BGi.class, -1423598427);
        ArrayList arrayListA0y = AbstractC22356AkH.A0y(immutableListA0c);
        Iterator<E> it = immutableListA0c.iterator();
        while (it.hasNext()) {
            HT4 ht4A0V = AbstractC93734aB.A0V(it);
            String strA0i = C18P.A0i();
            String strA0t = ht4A0V.A0t(1025801609);
            if (strA0t != null && (ht4 = (HT4) ht4A0V.A0Q(C23646BGh.class, 1440561487)) != null && (strA0k = ht4.A0k()) != null && (ht4A0J = C18N.A0J(ht4A0V, C23645BGg.class, -2060497896, 2051789503)) != null && (strA0k2 = ht4A0J.A0k()) != null && (ht4A0J2 = C18N.A0J(ht4A0V, C23642BGd.class, -58807444, 962173490)) != null && (strA0n = ht4A0J2.A0n()) != null && (ht4A0J3 = C18N.A0J(ht4A0V, C23644BGf.class, -1559577924, -1374850153)) != null && (strA0o = ht4A0J3.A0o()) != null) {
                ImmutableList immutableListA0Y = ht4A0V.A0Y(357304895);
                C24750yX.A0C(immutableListA0Y);
                Number number = (Number) AbstractC12100Xa.A0a(immutableListA0Y, 0);
                Long lA0b = number != null ? C18O.A0b(number) : null;
                ImmutableList immutableListA0Y2 = ht4A0V.A0Y(357304895);
                C24750yX.A0C(immutableListA0Y2);
                Number number2 = (Number) AbstractC12100Xa.A0a(immutableListA0Y2, 1);
                Long lA0b2 = number2 != null ? C18O.A0b(number2) : null;
                ImmutableList immutableListA0Y3 = ht4A0V.A0Y(357304895);
                C24750yX.A0C(immutableListA0Y3);
                Number number3 = (Number) AbstractC12100Xa.A0a(immutableListA0Y3, 2);
                Long lA0b3 = number3 != null ? C18O.A0b(number3) : null;
                long j = Long.parseLong(strA0t);
                HT4 ht4A0J5 = C18N.A0J(ht4A0V, C23643BGe.class, -386955096, -2003413551);
                arrayListA0y.add(new MusicData(lA0b, lA0b2, lA0b3, strA0k, strA0k2, strA0n, ht4A0J5 != null ? ht4A0J5.A0n() : null, strA0o, strA0i, null, null, j, ht4A0V.getIntValue(-478065615), ht4A0V.getBooleanValue(1630845353), ht4A0V.getBooleanValue(1988432185), false));
            }
        }
        return arrayListA0y;
    }

    public static Object A01(Object obj, C22380Akg c22380Akg) {
        if (c22380Akg.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        InterfaceC30043E6g interfaceC30043E6g = (InterfaceC30043E6g) c22380Akg.A01;
        if (interfaceC30043E6g instanceof C23968BVh) {
            MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22380Akg.A02;
            C23968BVh c23968BVh = (C23968BVh) interfaceC30043E6g;
            BTS bts = c23968BVh.A01;
            Bitmap bitmap = c23968BVh.A00;
            Object value = ((C27784D4a) C273418w.A0D(magicModBackdropFragmentViewModel.A0B)).A05.getValue();
            if (value != null) {
                List list = (List) bts.A01;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj2 : list) {
                    if (((BQ0) obj2).A02) {
                        arrayListA0t.add(obj2);
                    }
                }
                Set setA0w = AbstractC12100Xa.A0w(arrayListA0t);
                if (setA0w.isEmpty()) {
                    ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                    for (Object obj3 : list) {
                        if (((BQ0) obj3).A00 >= 1.0d) {
                            arrayListA0t2.add(obj3);
                        }
                    }
                    setA0w = AbstractC12100Xa.A0w(arrayListA0t2);
                }
                ArrayList arrayListA1S = AnonymousClass177.A1S(setA0w);
                Iterator it = setA0w.iterator();
                while (it.hasNext()) {
                    AnonymousClass001.A1J(arrayListA1S, ((BQ0) it.next()).A01);
                }
                AbstractC42681u7.A02(null, null, new C22715AqH(bitmap, arrayListA1S, value, magicModBackdropFragmentViewModel, bts, (InterfaceC09350Kg) null, 10, 42), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel), 3);
            }
        } else {
            if (!(interfaceC30043E6g instanceof C23969BVi)) {
                throw C18N.A16();
            }
            MagicModBackdropFragmentViewModel.A04((MagicModBackdropFragmentViewModel) c22380Akg.A02, ((C23969BVi) interfaceC30043E6g).A00, true);
        }
        return C0Es.A00;
    }

    public static Object A02(Object obj, C22380Akg c22380Akg) {
        String str;
        C0AY c0ay = C0AY.A02;
        int i = c22380Akg.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        int iA01 = ((C34841eo) C273418w.A0D(((C27791D4j) c22380Akg.A02).A03)).A01(((C27791D4j) c22380Akg.A02).A01);
        C209059wf c209059wf = (C209059wf) C273418w.A0D(((C27791D4j) c22380Akg.A02).A04);
        C27791D4j c27791D4j = (C27791D4j) c22380Akg.A02;
        Context context = c27791D4j.A00;
        FbUserSession fbUserSession = c27791D4j.A01;
        int iOrdinal = ((CLL) c22380Akg.A01).ordinal();
        switch (iOrdinal) {
            case 0:
                str = "PYMK_MESSENGER_PEOPLE_TAB_ACTIVE";
                break;
            case 1:
                str = "PYMK_MESSENGER_PEOPLE_TAB_ALL";
                break;
            case 2:
                str = "PYMK_MESSENGER_PEOPLE_TAB_FRIEND_REQUESTS";
                break;
            case 3:
                str = "PYMK_MESSENGER_PEOPLE_TAB_CURRENT_CITY";
                break;
            case 4:
                str = "PYMK_MESSENGER_PEOPLE_TAB_SCHOOL";
                break;
            case 5:
                str = "PYMK_MESSENGER_PEOPLE_TAB_HOMETOWN";
                break;
            case 6:
                str = "PYMK_MESSENGER_PEOPLE_TAB_WORK";
                break;
            default:
                throw C18N.A16();
        }
        C2AH c2ahA00 = c209059wf.A00(context, fbUserSession, AbstractC22352AkD.A0k(iA01), null, str, iOrdinal != 6 ? iOrdinal != 4 ? iOrdinal != 5 ? iOrdinal != 3 ? null : "CURRENT_CITY" : "HOMETOWN" : "EDUCATION" : "WORK", iA01, false);
        c22380Akg.A00 = 1;
        Object objA00 = AbstractC46997MZt.A00(c2ahA00, c22380Akg);
        return objA00 == c0ay ? c0ay : objA00;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A03(Object obj, C22380Akg c22380Akg) {
        C4BV c4bvA01;
        JGU jgu;
        Object objA0P;
        C0AY c0ay = C0AY.A02;
        int i = c22380Akg.A00;
        if (i == 0) {
            C0AX.A01(obj);
            C4D0 c4d0 = (C4D0) c22380Akg.A01;
            C22589Ao8 c22589Ao8 = new C22589Ao8(c22380Akg.A02, null, 23);
            C0AR c0ar = C0AR.A00;
            Integer num = C0RG.A00;
            C122715q4 c122715q4A01 = AbstractC42681u7.A01(num, c0ar, c22589Ao8, c4d0);
            c4bvA01 = AbstractC42681u7.A01(num, c0ar, new C22589Ao8(c22380Akg.A02, null, 24), c4d0);
            c22380Akg.A01 = c4bvA01;
            c22380Akg.A00 = 1;
            obj = c122715q4A01.AAi(c22380Akg);
            if (obj == c0ay) {
                return c0ay;
            }
        } else {
            if (i != 1) {
                jgu = (JGU) c22380Akg.A01;
                C0AX.A01(obj);
                JGU jgu2 = (JGU) obj;
                if (!(jgu instanceof C39433Iox)) {
                    objA0P = ((C39433Iox) jgu).A00;
                } else {
                    if (jgu2 instanceof C39433Iox) {
                        return new C39433Iox(((C39433Iox) jgu2).A00);
                    }
                    if ((jgu instanceof C25860CHg) && (jgu2 instanceof C25860CHg)) {
                        return new C25860CHg(C18N.A17(((C25860CHg) jgu).A00, ((C25860CHg) jgu2).A00));
                    }
                    objA0P = AnonymousClass001.A0P(AnonymousClass000.A00(37));
                }
                return new C39433Iox(objA0P);
            }
            c4bvA01 = (C4BV) c22380Akg.A01;
            C0AX.A01(obj);
        }
        JGU jgu3 = (JGU) obj;
        c22380Akg.A01 = jgu3;
        c22380Akg.A00 = 2;
        Object objAAi = c4bvA01.AAi(c22380Akg);
        if (objAAi == c0ay) {
            return c0ay;
        }
        jgu = jgu3;
        obj = objAAi;
        JGU jgu22 = (JGU) obj;
        if (!(jgu instanceof C39433Iox)) {
        }
        return new C39433Iox(objA0P);
    }

    public static Object A04(Object obj, C22380Akg c22380Akg) {
        C0AY c0ay = C0AY.A02;
        int i = c22380Akg.A00;
        if (i != 0) {
            if (i != 1) {
                throw AnonymousClass001.A0N();
            }
            C0AX.A01(obj);
            return obj;
        }
        C0AX.A01(obj);
        C2BT c2btA01 = ((C2BR) C273418w.A0D(((DAH) c22380Akg.A02).A06)).A01((UserKey) c22380Akg.A01);
        DAH dah = (DAH) c22380Akg.A02;
        C2BK c2bk = (C2BK) C273418w.A0D(dah.A09);
        C2BK c2bk2 = (C2BK) AbstractC165607oQ.A0I(dah.A09).get();
        C0M4 c0m4 = dah.A05.A00;
        c2btA01.A01 = new C187188rL(new C2BZ(c2bk2.A00(((C2BW) c0m4.get()).A00(((C2BW) c0m4.get()).A01(new DM1()))), new DM1()), c2bk, 0);
        c22380Akg.A00 = 1;
        Object objA00 = C5L7.A00(c2btA01.A00(), c22380Akg);
        return objA00 == c0ay ? c0ay : objA00;
    }

    public static Object A05(Object obj, C22380Akg c22380Akg) throws Throwable {
        C0AY c0ay = C0AY.A02;
        int i = c22380Akg.A00;
        if (i == 0) {
            C0AX.A01(obj);
            if (!((C27791D4j) c22380Akg.A02).A09.containsKey(c22380Akg.A01)) {
                ((C27791D4j) c22380Akg.A02).A09.put(c22380Akg.A01, C17700kr.A00);
                AbstractC63382tr abstractC63382trA02 = AbstractC43031uk.A02(C0RG.A0C);
                C22380Akg c22380Akg2 = new C22380Akg(c22380Akg.A01, c22380Akg.A02, (InterfaceC09350Kg) null, 42);
                c22380Akg.A00 = 1;
                obj = AbstractC42681u7.A00(c22380Akg, abstractC63382trA02, c22380Akg2);
                if (obj == c0ay) {
                    return c0ay;
                }
            }
            return C0Es.A00;
        }
        if (i != 1) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        ((C27791D4j) c22380Akg.A02).A09.put(c22380Akg.A01, C27791D4j.A00((ImmutableList) ((C0MK) obj).first));
        C27791D4j.A01((C27791D4j) c22380Akg.A02);
        return C0Es.A00;
    }

    public static Object A06(Object obj, C22380Akg c22380Akg) {
        if (c22380Akg.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = c22380Akg.A01;
        if (obj2 instanceof C23971BVk) {
            MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22380Akg.A02;
            Context contextA08 = AbstractC22353AkE.A08(magicModBackdropFragmentViewModel.A00);
            String str = ((C23971BVk) ((InterfaceC30044E6h) c22380Akg.A01)).A00;
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), C29053DmF.A01(magicModBackdropFragmentViewModel, contextA08, str, null, 32), ViewModelKt.getViewModelScope(magicModBackdropFragmentViewModel), 2);
        } else {
            if (!(obj2 instanceof C23970BVj)) {
                throw C18N.A16();
            }
            MagicModBackdropFragmentViewModel.A04((MagicModBackdropFragmentViewModel) c22380Akg.A02, null, true);
        }
        return C0Es.A00;
    }

    public static Object A07(Object obj, C22380Akg c22380Akg) {
        if (c22380Akg.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        FragmentActivity fragmentActivity = (FragmentActivity) c22380Akg.A01;
        AnonymousClass289 anonymousClass289 = OnThreadOpenSendMessageParamsMetadata.A0M;
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A01(c22380Akg.A02.toString());
        OnThreadOpenSendMessageParamsMetadata onThreadOpenSendMessageParamsMetadata = new OnThreadOpenSendMessageParamsMetadata(null, new PhotoPromptMetadata(new Photo(c130776Dg)), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        C22367AkT c22367AkTA0G = C18O.A0G();
        if (c22367AkTA0G != null) {
            C0X0 c0x0BH4 = fragmentActivity.BH4();
            C24750yX.A0C(c0x0BH4);
            c22367AkTA0G.A0E(fragmentActivity, c0x0BH4, onThreadOpenSendMessageParamsMetadata, EnumC28021Bz.A1Z.toString(), false);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:275:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0430 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:277:0x0058 -> B:273:0x0039). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A08(Object obj, C22380Akg c22380Akg, int i) throws Throwable {
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        Collection<C23849BOc> collectionValues;
        C23847BOa c23847BOaA0w;
        String strA0m;
        C0AY c0ay;
        Object objA01;
        InterfaceC17470kT interfaceC17470kT;
        Object value;
        C22381Akh c22381Akh;
        Integer num;
        BTP btp;
        List list;
        boolean z;
        Object value2;
        C22379Akf c22379Akf;
        Integer num2;
        BTP btp2;
        List list2;
        Integer num3;
        boolean z2;
        C43161ux c43161uxBcq;
        switch (i) {
            case 4:
                C0AY c0ay2 = C0AY.A02;
                int i2 = c22380Akg.A00;
                if (i2 == 0) {
                    C0AX.A01(obj);
                    c43161uxBcq = ((C57260Sjs) c22380Akg.A02).A03.Bcq();
                    c22380Akg.A01 = c43161uxBcq;
                    c22380Akg.A00 = 1;
                    obj = c43161uxBcq.A01(c22380Akg);
                    if (obj == c0ay2) {
                    }
                    if (AnonymousClass001.A1U(obj)) {
                    }
                    return C0Es.A00;
                }
                if (i2 != 1) {
                    throw AnonymousClass001.A0N();
                }
                c43161uxBcq = (C43161ux) c22380Akg.A01;
                C0AX.A01(obj);
                if (AnonymousClass001.A1U(obj)) {
                    ((C57260Sjs) c22380Akg.A02).A00.invoke(((CRL) c43161uxBcq.A00()).A00);
                    c22380Akg.A01 = c43161uxBcq;
                    c22380Akg.A00 = 1;
                    obj = c43161uxBcq.A01(c22380Akg);
                    if (obj == c0ay2) {
                        return c0ay2;
                    }
                    if (AnonymousClass001.A1U(obj)) {
                    }
                }
                return C0Es.A00;
            case 5:
                c0ay = C0AY.A02;
                int i3 = c22380Akg.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) c22380Akg.A02;
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) c22380Akg.A01;
                c22380Akg.A00 = 1;
                if (AbstractC42831uN.A00(c22380Akg, new C22715AqH(null, interfaceC17500kW, interfaceC17470kT2)) == c0ay) {
                    return c0ay;
                }
                objA01 = C0Es.A00;
                if (objA01 == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 6:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((CVS) c22380Akg.A02).A00 = (AbstractC26039CPi) c22380Akg.A01;
                return C0Es.A00;
            case 7:
            case 8:
            case 9:
            case 11:
            case 12:
            case 13:
            case 15:
            case 16:
            case 18:
            case 21:
            case 30:
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 47:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                c0ay = C0AY.A02;
                int i4 = c22380Akg.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                List list3 = ((JTQ) c22380Akg.A02).A00;
                Object obj2 = c22380Akg.A01;
                c22380Akg.A00 = 1;
                objA01 = AbstractC42681u7.A00(c22380Akg, AbstractC43031uk.A00(), new C22380Akg(obj2, list3, (InterfaceC09350Kg) null, 17));
                if (objA01 != c0ay) {
                    objA01 = C0Es.A00;
                }
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 10:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC30042E6f interfaceC30042E6f = (InterfaceC30042E6f) c22380Akg.A01;
                if (interfaceC30042E6f instanceof C23966BVf) {
                    MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) c22380Akg.A02;
                    List list4 = ((C23966BVf) interfaceC30042E6f).A00;
                    if (!list4.isEmpty()) {
                        C0WC c0wc = magicModBackdropFragmentViewModel.A0L;
                        do {
                            value2 = c0wc.getValue();
                            c22379Akf = (C22379Akf) value2;
                            num2 = C0RG.A0N;
                            btp2 = (BTP) C18N.A0p(list4);
                            list2 = magicModBackdropFragmentViewModel.A0J;
                            num3 = C0RG.A0C;
                            if (!list2.isEmpty()) {
                                z2 = magicModBackdropFragmentViewModel.A0N ? false : true;
                            }
                        } while (!c0wc.AH4(value2, C22379Akf.A01(null, new C22685Apl(btp2, num3, list4, list2, z2), null, null, c22379Akf, null, num2, null, null, 1918, false, false)));
                    }
                } else {
                    if (!(interfaceC30042E6f instanceof C23967BVg)) {
                        throw C18N.A16();
                    }
                    MagicModBackdropFragmentViewModel.A04((MagicModBackdropFragmentViewModel) c22380Akg.A02, ((C23967BVg) interfaceC30042E6f).A01, false);
                }
                return C0Es.A00;
            case 14:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                InterfaceC30042E6f interfaceC30042E6f2 = (InterfaceC30042E6f) c22380Akg.A01;
                if (interfaceC30042E6f2 instanceof C23966BVf) {
                    C23104AxB c23104AxB = (C23104AxB) c22380Akg.A02;
                    List list5 = ((C23966BVf) interfaceC30042E6f2).A00;
                    if (!list5.isEmpty()) {
                        C0WC c0wc2 = c23104AxB.A0A;
                        do {
                            value = c0wc2.getValue();
                            c22381Akh = (C22381Akh) value;
                            num = C0RG.A0C;
                            btp = (BTP) C18N.A0p(list5);
                            list = c23104AxB.A09;
                            if (!list.isEmpty()) {
                                z = c23104AxB.A0C ? false : true;
                            }
                        } while (!c0wc2.AH4(value, C22381Akh.A01(new C22685Apl(btp, num, list5, list, z), null, null, c22381Akh, num, null, null, 446, false)));
                    }
                } else {
                    if (!(interfaceC30042E6f2 instanceof C23967BVg)) {
                        throw C18N.A16();
                    }
                    C23104AxB.A01((C23104AxB) c22380Akg.A02, ((C23967BVg) interfaceC30042E6f2).A01);
                }
                return C0Es.A00;
            case 17:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((C40855JVh) c22380Akg.A01).A00((List) c22380Akg.A02);
                return C0Es.A00;
            case 19:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                File fileA01 = ((N22) AbstractC22353AkE.A0u(c22380Akg.A01, 114893)).A01("temp-bitmap-", ".png");
                JIH.A00.A01(AbstractC22357AkI.A0C((C2D2) c22380Akg.A02), fileA01, C0RG.A0N, 0);
                return Uri.fromFile(fileA01);
            case 20:
                c0ay = C0AY.A02;
                int i5 = c22380Akg.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C23101Ax8 c23101Ax8 = (C23101Ax8) c22380Akg.A02;
                ViewModelProvider.Factory factory = C23101Ax8.A02;
                MontageInspirationAppSwitchLauncherImpl montageInspirationAppSwitchLauncherImpl = (MontageInspirationAppSwitchLauncherImpl) C273418w.A0D(c23101Ax8.A00);
                C38287IEw c38287IEw = (C38287IEw) c22380Akg.A01;
                c22380Akg.A00 = 1;
                objA01 = montageInspirationAppSwitchLauncherImpl.A04(c38287IEw, c22380Akg);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i6 = c22380Akg.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17500kW interfaceC17500kW2 = ((AddYoursPromptEditSettingsRepositoryImpl) C273418w.A0D(((C23097Ax3) c22380Akg.A02).A06)).A01;
                C22376Akc c22376Akc = new C22376Akc(c22380Akg.A01, c22380Akg.A02, 32);
                c22380Akg.A00 = 1;
                objA01 = interfaceC17500kW2.collect(c22376Akc, c22380Akg);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i7 = c22380Akg.A00;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                MessengerMusicListDataRepositoryImpl messengerMusicListDataRepositoryImpl = (MessengerMusicListDataRepositoryImpl) C273418w.A0D(((C23095Ax1) c22380Akg.A02).A01);
                C23095Ax1 c23095Ax1 = (C23095Ax1) c22380Akg.A02;
                FbUserSession fbUserSession = c23095Ax1.A00;
                if (fbUserSession == null) {
                    C18N.A1A();
                    throw C0RU.createAndThrow();
                }
                Application application = c23095Ax1.application;
                C24750yX.A0K(application, "null cannot be cast to non-null type T of androidx.lifecycle.AndroidViewModel.getApplication");
                Context contextA08 = AbstractC22353AkE.A08(application);
                String[] strArr = {((MontageMusicSticker) c22380Akg.A01).A09};
                c22380Akg.A00 = 1;
                obj = messengerMusicListDataRepositoryImpl.A00(contextA08, fbUserSession, "MSGR_STORIES", c22380Akg, strArr);
                C22412AlC c22412AlCA00 = C22412AlC.A00(c22380Akg.A02, 117);
                c22380Akg.A00 = 2;
                objA01 = ((InterfaceC17500kW) obj).collect(c22412AlCA00, c22380Akg);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 24:
                C0AY c0ay3 = C0AY.A02;
                int i8 = c22380Akg.A00;
                if (i8 == 0) {
                    C0AX.A01(obj);
                    MSplitConversationStartersThreadItemViewBinderImplementation mSplitConversationStartersThreadItemViewBinderImplementation = (MSplitConversationStartersThreadItemViewBinderImplementation) c22380Akg.A02;
                    User user = (User) c22380Akg.A01;
                    c22380Akg.A00 = 1;
                    obj = MSplitConversationStartersThreadItemViewBinderImplementation.A00(mSplitConversationStartersThreadItemViewBinderImplementation, user, c22380Akg);
                    if (obj == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C141006ie c141006ie = new C141006ie();
                c141006ie.A00((ThreadKey) obj);
                c141006ie.A02(EnumC28021Bz.A1l);
                c141006ie.A09 = new NavigationTrigger(C51R.A9L, null, "msplit_conversation_starters", "msplit_conversation_starters", null, null, null, null, null, false);
                ((MSplitConversationStartersThreadItemViewBinderImplementation) c22380Akg.A02).A05.Cg9(null, new ThreadViewParams(c141006ie));
                return C0Es.A00;
            case 25:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C22589Ao8.A09(c22380Akg.A02, (C4D0) c22380Akg.A01, 12);
                return C0Es.A00;
            case 26:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23064AwU c23064AwU = ((C25694C4p) c22380Akg.A02).A0A;
                if (c23064AwU != null) {
                    D5S d5s = (D5S) c22380Akg.A01;
                    C24750yX.A0G(d5s, 0);
                    c23064AwU.A0C = d5s;
                    if (c23064AwU.A0D) {
                        C23064AwU.A00(c23064AwU);
                    }
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i9 = c22380Akg.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                MetaAiRepository metaAiRepository = (MetaAiRepository) c22380Akg.A02;
                c22380Akg.A00 = 1;
                objA01 = metaAiRepository.A04(c22380Akg, true);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i10 = c22380Akg.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                C1726284j c1726284j = (C1726284j) c22380Akg.A02;
                InterfaceC17500kW interfaceC17500kWB3X = c1726284j.A05.B3X(c1726284j.A07.longValue());
                if (interfaceC17500kWB3X != null) {
                    C22412AlC c22412AlCA002 = C22412AlC.A00(c22380Akg.A01, 123);
                    c22380Akg.A00 = 1;
                    objA01 = interfaceC17500kWB3X.collect(c22412AlCA002, c22380Akg);
                    if (objA01 == c0ay) {
                    }
                }
                return C0Es.A00;
            case 29:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((Function1) c22380Akg.A01).invoke(c22380Akg.A02);
                return C0Es.A00;
            case 32:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d0 = (C4D0) c22380Akg.A01;
                C22589Ao8.A09(c22380Akg.A02, c4d0, 27);
                C22589Ao8.A09(c22380Akg.A02, c4d0, 28);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i11 = c22380Akg.A00;
                if (i11 != 0) {
                    if (i11 == 1) {
                        interfaceC17470kT = (InterfaceC17470kT) c22380Akg.A01;
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC17470kT = (InterfaceC17470kT) c22380Akg.A01;
                DefaultMutationEngineQueue defaultMutationEngineQueue = (DefaultMutationEngineQueue) c22380Akg.A02;
                c22380Akg.A01 = interfaceC17470kT;
                c22380Akg.A00 = 1;
                obj = ((C105324x4) C273418w.A0D(defaultMutationEngineQueue.A00)).A00(defaultMutationEngineQueue.A02, C17700kr.A00);
                if (obj == c0ay) {
                    return c0ay;
                }
                c22380Akg.A01 = null;
                c22380Akg.A00 = 2;
                objA01 = interfaceC17470kT.emit(obj, c22380Akg);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i12 = c22380Akg.A00;
                if (i12 != 0) {
                    if (i12 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                long j = (1 << ((C1519078v) c22380Akg.A01).A00) * 1000 * 60;
                c22380Akg.A00 = 1;
                if (AbstractC43451vZ.A01(c22380Akg, j) == c0ay) {
                    return c0ay;
                }
                DefaultMutationEngineQueue defaultMutationEngineQueue2 = ((DefaultMutationEngineScheduler) c22380Akg.A02).A01;
                C1519078v c1519078v = (C1519078v) c22380Akg.A01;
                c22380Akg.A00 = 2;
                objA01 = defaultMutationEngineQueue2.A01(c1519078v, c22380Akg);
                if (objA01 == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                BT9 bt9 = (BT9) c22380Akg.A01;
                if (bt9 != null) {
                    ((C5L) c22380Akg.A02).A0D.clear();
                    Map map = (Map) bt9.A00;
                    if (map != null && (collectionValues = map.values()) != null) {
                        C5L c5l = (C5L) c22380Akg.A02;
                        for (C23849BOc c23849BOc : collectionValues) {
                            C23848BOb c23848BObA0w = c23849BOc.A0w();
                            if (c23848BObA0w != null && (c23847BOaA0w = c23848BObA0w.A0w()) != null && (strA0m = c23847BOaA0w.A0m()) != null) {
                                c5l.A0D.put(strA0m, c23849BOc);
                            }
                        }
                    }
                    ((C5L) c22380Akg.A02).A05();
                }
                return C0Es.A00;
            case 44:
                if (c22380Akg.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d02 = (C4D0) c22380Akg.A01;
                C22589Ao8.A09(c22380Akg.A02, c4d02, 36);
                C22589Ao8.A09(c22380Akg.A02, c4d02, 37);
                C22589Ao8.A09(c22380Akg.A02, c4d02, 38);
                return C0Es.A00;
            case 45:
                C0AY c0ay4 = C0AY.A02;
                int i13 = c22380Akg.A00;
                if (i13 == 0) {
                    C0AX.A01(obj);
                    thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) AbstractC29061Hl.A06(C18P.A0K(), 82339);
                    c22380Akg.A02 = thirdPartyAppsSettingsRepository;
                    c22380Akg.A00 = 1;
                    if (thirdPartyAppsSettingsRepository.A04(c22380Akg) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i13 != 1) {
                        C0AX.A01(obj);
                        ((AbstractC879847y) ((C27048Cnz) c22380Akg.A01).A00).A0U(C0Es.A00);
                        return C0Es.A00;
                    }
                    thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) c22380Akg.A02;
                    C0AX.A01(obj);
                }
                c22380Akg.A02 = null;
                c22380Akg.A00 = 2;
                if (thirdPartyAppsSettingsRepository.A06(c22380Akg) == c0ay4) {
                    return c0ay4;
                }
                ((AbstractC879847y) ((C27048Cnz) c22380Akg.A01).A00).A0U(C0Es.A00);
                return C0Es.A00;
            case 46:
                C0AY c0ay5 = C0AY.A02;
                int i14 = c22380Akg.A00;
                if (i14 == 0) {
                    C0AX.A01(obj);
                    C0WF c0wf = ((C23079Awk) ((MsgrQuicksnapArchiveCardViewerFragment) c22380Akg.A02).A0C.getValue()).A06;
                    C22376Akc c22376Akc2 = new C22376Akc(c22380Akg.A01, c22380Akg.A02, 34);
                    c22380Akg.A00 = 1;
                    if (c0wf.collect(c22376Akc2, c22380Akg) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 49:
                C0AY c0ay6 = C0AY.A02;
                int i15 = c22380Akg.A00;
                if (i15 == 0) {
                    C0AX.A01(obj);
                    C0WF c0wf2 = ((C23083Awo) ((MsgrQuicksnapViewerFragment) c22380Akg.A02).A0P.getValue()).A0C;
                    C22376Akc c22376Akc3 = new C22376Akc(c22380Akg.A01, c22380Akg.A02, 36);
                    c22380Akg.A00 = 1;
                    if (c0wf2.collect(c22376Akc3, c22380Akg) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
        }
    }

    @NeverInline
    public static void A09(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22380Akg(obj, obj2, (InterfaceC09350Kg) null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        int i;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        switch (this.f861$t) {
            case 0:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 0;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 1:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 1;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 2:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 2;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 3:
                obj4 = this.A02;
                i2 = 3;
                C22380Akg c22380Akg = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg.A01 = obj;
                return c22380Akg;
            case 4:
                return new C22380Akg(this.A02, interfaceC09350Kg, 4);
            case 5:
                C22380Akg c22380Akg2 = new C22380Akg(this.A01, interfaceC09350Kg, 5, 42);
                c22380Akg2.A02 = obj;
                return c22380Akg2;
            case 6:
                obj4 = this.A02;
                i2 = 6;
                C22380Akg c22380Akg3 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg3.A01 = obj;
                return c22380Akg3;
            case 7:
                obj4 = this.A02;
                i2 = 7;
                C22380Akg c22380Akg32 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg32.A01 = obj;
                return c22380Akg32;
            case 8:
                obj4 = this.A02;
                i2 = 8;
                C22380Akg c22380Akg322 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg322.A01 = obj;
                return c22380Akg322;
            case 9:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 9;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 10:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 10;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 11:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 11;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 12:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 12;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 13:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 13;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 14:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 14;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 15:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 15;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 16:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 16;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 17:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 17;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 18:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 18;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 19:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 19;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 20:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 20;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 21:
                obj4 = this.A02;
                i2 = 21;
                C22380Akg c22380Akg3222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg3222.A01 = obj;
                return c22380Akg3222;
            case 22:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 22;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 23:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 23;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 24:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 24;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 25:
                obj4 = this.A02;
                i2 = 25;
                C22380Akg c22380Akg32222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg32222.A01 = obj;
                return c22380Akg32222;
            case 26:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 26;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 27:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 27;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 28:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 28;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 29:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 29;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 30:
                obj4 = this.A02;
                i2 = 30;
                C22380Akg c22380Akg322222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg322222.A01 = obj;
                return c22380Akg322222;
            case 31:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 31;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 32:
                obj4 = this.A02;
                i2 = 32;
                C22380Akg c22380Akg3222222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg3222222.A01 = obj;
                return c22380Akg3222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj4 = this.A02;
                i2 = 33;
                C22380Akg c22380Akg32222222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg32222222.A01 = obj;
                return c22380Akg32222222;
            case 34:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 34;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 35;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case 36:
                obj2 = this.A01;
                obj3 = this.A02;
                i = 36;
                return new C22380Akg(obj2, obj3, interfaceC09350Kg, i);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 37;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 38;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 39;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 40;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj4 = this.A02;
                i2 = 41;
                C22380Akg c22380Akg322222222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg322222222.A01 = obj;
                return c22380Akg322222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 42;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 43;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 44:
                obj4 = this.A02;
                i2 = 44;
                C22380Akg c22380Akg3222222222 = new C22380Akg(obj4, interfaceC09350Kg, i2);
                c22380Akg3222222222.A01 = obj;
                return c22380Akg3222222222;
            case 45:
                return new C22380Akg(this.A01, interfaceC09350Kg, 45, 42);
            case 46:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 46;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case 47:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 47;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 48;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
            default:
                obj5 = this.A02;
                obj6 = this.A01;
                i3 = 49;
                return new C22380Akg(obj6, obj5, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22380Akg) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:252:0x0295, code lost:
    
        if (r0 == r3) goto L253;
     */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0206 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0297 A[PHI: r3
      0x0297: PHI (r3v12 X.0AY) = (r3v10 X.0AY), (r3v13 X.0AY) binds: [B:231:0x0204, B:252:0x0295] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4D0 c4d0;
        Object obj2;
        int i;
        C0AY c0ay;
        Object objA00;
        int i2;
        C112695Px c112695Px;
        User user;
        Object objA002;
        int i3 = this.f861$t;
        switch (i3) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                boolean zA1U = AnonymousClass001.A1U(this.A01);
                InterfaceC36416HRw interfaceC36416HRw = (InterfaceC36416HRw) this.A02;
                if (zA1U) {
                    interfaceC36416HRw.onSuccess();
                } else {
                    interfaceC36416HRw.onError(AnonymousClass001.A0T("Failed to share place"));
                }
                return C0Es.A00;
            case 1:
                return A07(obj, this);
            case 2:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                OnDeviceMemoriesController onDeviceMemoriesController = (OnDeviceMemoriesController) this.A02;
                FbUserSession fbUserSession = onDeviceMemoriesController.A00;
                this.A00 = 1;
                obj = OnDeviceMemoriesController.A00(fbUserSession, onDeviceMemoriesController, this);
                if (obj == c0ay) {
                    return c0ay;
                }
                boolean zA1U2 = AnonymousClass001.A1U(obj);
                OnDeviceMemoriesController onDeviceMemoriesController2 = (OnDeviceMemoriesController) this.A02;
                C6FA c6fa = onDeviceMemoriesController2.A07;
                if (c6fa != null) {
                    c6fa.DGk();
                }
                onDeviceMemoriesController2.A07 = null;
                if (zA1U2) {
                    OnDeviceMemoriesController onDeviceMemoriesController3 = (OnDeviceMemoriesController) this.A02;
                    this.A00 = 2;
                    objA00 = OnDeviceMemoriesController.A02(onDeviceMemoriesController3, this);
                    break;
                }
                return C0Es.A00;
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C4D0 c4d02 = (C4D0) this.A01;
                C22494AmY.A02(this.A02, c4d02, 34);
                C22494AmY.A02(this.A02, c4d02, 35);
                return C0Es.A00;
            case 4:
            case 5:
            case 6:
            case 10:
            case 14:
            case 15:
            case 16:
            case 17:
            case 19:
            case 20:
            case 22:
            case 23:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case 44:
            case 45:
            case 46:
            default:
                return A08(obj, this, i3);
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                c4d0 = (C4D0) this.A01;
                obj2 = this.A02;
                i = 41;
                C22494AmY.A02(obj2, c4d0, i);
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                c4d0 = (C4D0) this.A01;
                obj2 = this.A02;
                i = 43;
                C22494AmY.A02(obj2, c4d0, i);
                return C0Es.A00;
            case 9:
                return A06(obj, this);
            case 11:
                return A01(obj, this);
            case 12:
            case 13:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                MagicModUploadImageService magicModUploadImageService = (MagicModUploadImageService) C273418w.A0D(((MagicModBackdropFragmentViewModel) this.A02).A0D);
                FbUserSession fbUserSession2 = ((MagicModBackdropFragmentViewModel) this.A02).A01;
                BTR btr = (BTR) this.A01;
                this.A00 = 1;
                objA002 = magicModUploadImageService.A02(fbUserSession2, null, btr, this);
                return objA002 == c0ay ? objA002 : c0ay;
            case 18:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                Object obj3 = this.A02;
                Object obj4 = this.A01;
                this.A00 = 1;
                objA002 = null;
                if (obj3 != null) {
                    objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22380Akg(obj4, obj3, (InterfaceC09350Kg) null, 19));
                }
                if (objA002 == c0ay) {
                }
                break;
            case 21:
                return A00(obj, this);
            case 30:
                return A03(obj, this);
            case 31:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 == 0) {
                    C0AX.A01(obj);
                    CH0 ch0 = (CH0) this.A02;
                    C28455Db3 c28455Db3 = ch0.A03;
                    E90 e90 = (E90) this.A01;
                    FbUserSession fbUserSession3 = ch0.A01;
                    this.A00 = 1;
                    objA00 = c28455Db3.APB(fbUserSession3, e90, this);
                    break;
                } else {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(obj);
                    InterfaceC17500kW interfaceC17500kW = ((C43021uj) AbstractC165617oR.A0o(this.A01)).A0D;
                    C22376Akc c22376Akc = new C22376Akc(this.A01, this.A02, 33);
                    this.A00 = 1;
                    objA00 = interfaceC17500kW.collect(c22376Akc, this);
                    break;
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case 36:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(obj);
                    BackgroundAccountNotifNuxQueryHelper backgroundAccountNotifNuxQueryHelper = (BackgroundAccountNotifNuxQueryHelper) AbstractC272018e.A05(82480);
                    Context context = (Context) this.A01;
                    FbUserSession fbUserSession4 = ((BackgroundAccountNotificationManager) this.A02).A00;
                    this.A00 = 1;
                    objA00 = backgroundAccountNotifNuxQueryHelper.A01(context, fbUserSession4, this);
                    break;
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                i2 = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                c112695Px = (C112695Px) C273418w.A0D(((DAH) this.A02).A0A);
                user = (User) this.A01;
                C24750yX.A0F(user);
                SettableFuture settableFutureA04 = c112695Px.A04(((DAH) this.A02).A03, user, false);
                this.A00 = i2;
                objA002 = C5L7.A00(settableFutureA04, this);
                if (objA002 == c0ay) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                i2 = 1;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C0AX.A01(obj);
                c112695Px = (C112695Px) C273418w.A0D(((DAH) this.A02).A0A);
                user = (User) this.A01;
                SettableFuture settableFutureA042 = c112695Px.A04(((DAH) this.A02).A03, user, false);
                this.A00 = i2;
                objA002 = C5L7.A00(settableFutureA042, this);
                if (objA002 == c0ay) {
                }
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                return A04(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(obj);
                    C0WF c0wf = ((C27559CxY) C273418w.A0D(((C5K) this.A02).A04)).A07;
                    C22378Ake c22378AkeA0I = C22378Ake.A0I(this.A01, this.A02, null, 45);
                    this.A00 = 1;
                    objA00 = C0B1.A00(this, c22378AkeA0I, c0wf);
                    break;
                } else {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                return A02(obj, this);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                return A05(obj, this);
            case 47:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(obj);
                    Fragment fragment = (Fragment) this.A02;
                    Lifecycle.State state = Lifecycle.State.STARTED;
                    C22380Akg c22380Akg = new C22380Akg(this.A01, fragment, (InterfaceC09350Kg) null, 46);
                    this.A00 = 1;
                    objA00 = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22380Akg, this);
                    break;
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(obj);
                    MsgrQuicksnapMarkDeletedUsecase msgrQuicksnapMarkDeletedUsecaseA0t = ((HTL) C273418w.A0D(((C23082Awn) this.A02).A02)).A0t(((C23082Awn) this.A02).A00);
                    List list = (List) this.A01;
                    this.A00 = 1;
                    objA00 = msgrQuicksnapMarkDeletedUsecaseA0t.A00(list, this);
                    break;
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22380Akg(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f861$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22380Akg(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f861$t = i;
        this.A01 = obj;
    }
}
