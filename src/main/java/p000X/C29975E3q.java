package p000X;

import android.R;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.data.repository.sharedmedia.SharedMediaDataModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.sharedalbum.viewstate.SharedAlbumsViewState;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptolinks.tabcontent.AdvancedCryptoSharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.quickfilterchip.SharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.advancedcryptomedia.tabcontent.AdvancedCryptoSharedMediaTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.files.tabcontent.SharedFilesTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.links.tabcontent.SharedLinksTabContentImplementation;
import com.facebook.messaging.sharedcontent.plugins.media.quickfilterchip.OmSharedByParticipantPickerFragment;
import com.facebook.messaging.sharedcontent.plugins.media.tabcontent.SharedMediaTabContentImplementation;
import com.facebook.messaging.sharing.contentdiscovery.model.LifeEvent;
import com.facebook.messaging.stickers.cutouts.nux.CutoutStickerNuxFragment;
import com.facebook.messaging.storagemanagement.threadmanager.fragment.ThreadManagerSeeAllFragment;
import com.facebook.messaging.storagemanagement.upsells.bottomsheet.StorageManagementUpsellBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.quicklog.reliability.CancelReason;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.state.gen.State;
import com.facebook.rtc.launch.CallStartOutcome;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E3q */
/* loaded from: classes6.dex */
public final class C29975E3q extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1567$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29975E3q(Object obj, int i) {
        super(1);
        this.f1567$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C29975E3q c29975E3q) {
        C24750yX.A0G(obj, 0);
        return c29975E3q.A00;
    }

    public static C29975E3q A01(Object obj, int i) {
        return new C29975E3q(obj, i);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:691:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:703:0x0814  */
    /* JADX WARN: Removed duplicated region for block: B:707:0x081f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) throws Throwable {
        String str;
        FN3 fn3;
        Object objError;
        String strA00;
        String strA002;
        boolean zContains;
        User userA00;
        boolean z;
        C189608wU c189608wUA0T;
        int i;
        C191128zA c191128zA;
        StorageManagementUpsellBottomSheetFragment storageManagementUpsellBottomSheetFragment;
        String str2;
        EnumC25923CJv enumC25923CJv;
        D9E d9e;
        FragmentActivity fragmentActivityRequireActivity;
        Context contextRequireContext;
        MigColorScheme migColorScheme;
        SharedMediaTabContentImplementation sharedMediaTabContentImplementation;
        C27465CvZ c27465CvZ;
        EnumC25958CLe enumC25958CLe;
        CZT czt;
        FbUserSession fbUserSession;
        Function1 function1;
        EnumC25958CLe enumC25958CLe2;
        C27465CvZ c27465CvZ2;
        boolean zA1U;
        AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation;
        OmSharedByParticipantPickerFragment omSharedByParticipantPickerFragment;
        boolean zA1U2;
        AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation;
        switch (this.f1567$t) {
            case 0:
                AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation2 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                czt = advancedCryptoSharedLinksTabContentImplementation2.A0C;
                fbUserSession = advancedCryptoSharedLinksTabContentImplementation2.A01;
                czt.A04(fbUserSession);
                return C0Es.A00;
            case 1:
                Boolean bool = (Boolean) obj;
                if (bool != null && !bool.booleanValue()) {
                    AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation3 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                    advancedCryptoSharedLinksTabContentImplementation3.A0G = true;
                    AdvancedCryptoSharedLinksTabContentImplementation.A00(advancedCryptoSharedLinksTabContentImplementation3);
                    return C0Es.A00;
                }
                AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation4 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                CZT czt2 = advancedCryptoSharedLinksTabContentImplementation4.A0C;
                Integer num = C0RG.A0Y;
                enumC25958CLe2 = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                czt2.A0A(enumC25958CLe2, num);
                advancedCryptoSharedLinksTabContentImplementation4.A0K = true;
                c27465CvZ2 = advancedCryptoSharedLinksTabContentImplementation4.A0B;
                c27465CvZ2.A00(enumC25958CLe2);
                return C0Es.A00;
            case 2:
                Boolean bool2 = (Boolean) obj;
                if (bool2 != null && !bool2.booleanValue()) {
                    ((AdvancedCryptoSharedLinksTabContentImplementation) this.A00).A0F = true;
                    return C0Es.A00;
                }
                advancedCryptoSharedLinksTabContentImplementation = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                zA1U2 = true;
                advancedCryptoSharedLinksTabContentImplementation.A0K = zA1U2;
                c27465CvZ = advancedCryptoSharedLinksTabContentImplementation.A0B;
                enumC25958CLe = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 3:
                zA1U2 = AnonymousClass001.A1U(obj);
                if (!zA1U2) {
                    AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation5 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                    advancedCryptoSharedLinksTabContentImplementation5.A0H = true;
                    CZT czt3 = advancedCryptoSharedLinksTabContentImplementation5.A0C;
                    Integer num2 = C0RG.A01;
                    EnumC25958CLe enumC25958CLe3 = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                    czt3.A0A(enumC25958CLe3, num2);
                    czt3.A08(enumC25958CLe3);
                }
                advancedCryptoSharedLinksTabContentImplementation = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                advancedCryptoSharedLinksTabContentImplementation.A0K = zA1U2;
                c27465CvZ = advancedCryptoSharedLinksTabContentImplementation.A0B;
                enumC25958CLe = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 4:
                AdvancedCryptoSharedLinksTabContentImplementation advancedCryptoSharedLinksTabContentImplementation6 = (AdvancedCryptoSharedLinksTabContentImplementation) this.A00;
                ECS ecs = (ECS) advancedCryptoSharedLinksTabContentImplementation6.A09.A07.getValue();
                if ((ecs == null || C18N.A04(ecs) == 0) && !advancedCryptoSharedLinksTabContentImplementation6.A0I) {
                    advancedCryptoSharedLinksTabContentImplementation6.A02();
                } else {
                    CZT czt4 = advancedCryptoSharedLinksTabContentImplementation6.A0C;
                    EnumC25958CLe enumC25958CLe4 = AdvancedCryptoSharedLinksTabContentImplementation.A0L;
                    czt4.A08(enumC25958CLe4);
                    advancedCryptoSharedLinksTabContentImplementation6.A0K = false;
                    advancedCryptoSharedLinksTabContentImplementation6.A0B.A00(enumC25958CLe4);
                }
                advancedCryptoSharedLinksTabContentImplementation6.A0I = true;
                return C0Es.A00;
            case 5:
                SharedByParticipantPickerFragment sharedByParticipantPickerFragment = (SharedByParticipantPickerFragment) A00(obj, this);
                CHG chg = MigBottomSheetDialogFragment.A00;
                function1 = sharedByParticipantPickerFragment.A02;
                omSharedByParticipantPickerFragment = sharedByParticipantPickerFragment;
                if (function1 != null) {
                    str2 = "onSharedByParticipantsPickedSubmitted";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                function1.invoke(obj);
                omSharedByParticipantPickerFragment.A0z();
                return C0Es.A00;
            case 6:
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation2 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                czt = advancedCryptoSharedMediaTabContentImplementation2.A0I;
                fbUserSession = advancedCryptoSharedMediaTabContentImplementation2.A03;
                czt.A04(fbUserSession);
                return C0Es.A00;
            case 7:
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) A00(obj, this);
                AbstractC22361AkM.A1Q(obj, advancedCryptoSharedMediaTabContentImplementation.A0R);
                c27465CvZ = advancedCryptoSharedMediaTabContentImplementation.A0G;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 8:
                Set set = (Set) obj;
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) A00(set, this);
                advancedCryptoSharedMediaTabContentImplementation.A0S = set;
                c27465CvZ = advancedCryptoSharedMediaTabContentImplementation.A0G;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 9:
                Boolean bool3 = (Boolean) obj;
                if (bool3 != null && !bool3.booleanValue()) {
                    ((AdvancedCryptoSharedMediaTabContentImplementation) this.A00).A0e = true;
                    return C0Es.A00;
                }
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                zA1U = true;
                advancedCryptoSharedMediaTabContentImplementation.A0j = zA1U;
                c27465CvZ = advancedCryptoSharedMediaTabContentImplementation.A0G;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 10:
                Boolean bool4 = (Boolean) obj;
                if (bool4 == null || bool4.booleanValue()) {
                    advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                    c27465CvZ = advancedCryptoSharedMediaTabContentImplementation.A0G;
                    enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                    c27465CvZ.A00(enumC25958CLe);
                    return C0Es.A00;
                }
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation3 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                CZT czt5 = advancedCryptoSharedMediaTabContentImplementation3.A0I;
                FbUserSession fbUserSession2 = advancedCryptoSharedMediaTabContentImplementation3.A03;
                czt5.A0A(AdvancedCryptoSharedMediaTabContentImplementation.A0l, C0RG.A0j);
                advancedCryptoSharedMediaTabContentImplementation3.A0f = true;
                AdvancedCryptoSharedMediaTabContentImplementation.A02(fbUserSession2, advancedCryptoSharedMediaTabContentImplementation3);
                return C0Es.A00;
            case 11:
                zA1U = AnonymousClass001.A1U(obj);
                if (!zA1U) {
                    AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation4 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                    advancedCryptoSharedMediaTabContentImplementation4.A0g = true;
                    CZT czt6 = advancedCryptoSharedMediaTabContentImplementation4.A0I;
                    Integer num3 = C0RG.A01;
                    EnumC25958CLe enumC25958CLe5 = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                    czt6.A0A(enumC25958CLe5, num3);
                    czt6.A08(enumC25958CLe5);
                }
                advancedCryptoSharedMediaTabContentImplementation = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                advancedCryptoSharedMediaTabContentImplementation.A0j = zA1U;
                c27465CvZ = advancedCryptoSharedMediaTabContentImplementation.A0G;
                enumC25958CLe = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 12:
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation5 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                CZT czt7 = advancedCryptoSharedMediaTabContentImplementation5.A0I;
                enumC25958CLe2 = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                czt7.A08(enumC25958CLe2);
                c27465CvZ2 = advancedCryptoSharedMediaTabContentImplementation5.A0G;
                c27465CvZ2.A00(enumC25958CLe2);
                return C0Es.A00;
            case 13:
                AdvancedCryptoSharedMediaTabContentImplementation advancedCryptoSharedMediaTabContentImplementation6 = (AdvancedCryptoSharedMediaTabContentImplementation) this.A00;
                ECS ecs2 = (ECS) advancedCryptoSharedMediaTabContentImplementation6.A0C.A08.getValue();
                int iA04 = ecs2 != null ? C18N.A04(ecs2) : 0;
                CZT czt8 = advancedCryptoSharedMediaTabContentImplementation6.A0I;
                String strValueOf = String.valueOf(iA04);
                EnumC25958CLe enumC25958CLe6 = EnumC25958CLe.A04;
                if (czt8 instanceof C7A) {
                    C7A c7a = (C7A) czt8;
                    if (C273418w.A0C(c7a.A01).isMarkerOn(707723265, C7A.A00(c7a, enumC25958CLe6))) {
                        C273418w.A0C(c7a.A01).markerAnnotate(707723265, C7A.A00(c7a, enumC25958CLe6), "attachment_num", strValueOf);
                    }
                } else if (!(czt8 instanceof C79)) {
                    C7B c7b = (C7B) czt8;
                    C273418w.A0C(c7b.A01).markerAnnotate(707723266, C7B.A00(c7b, enumC25958CLe6), "attachment_num", strValueOf);
                }
                if (iA04 != 0 || advancedCryptoSharedMediaTabContentImplementation6.A0h) {
                    EnumC25958CLe enumC25958CLe7 = AdvancedCryptoSharedMediaTabContentImplementation.A0l;
                    czt8.A08(enumC25958CLe7);
                    advancedCryptoSharedMediaTabContentImplementation6.A0G.A00(enumC25958CLe7);
                } else {
                    advancedCryptoSharedMediaTabContentImplementation6.A05();
                }
                advancedCryptoSharedMediaTabContentImplementation6.A0h = true;
                return C0Es.A00;
            case 14:
                CZT czt9 = (CZT) obj;
                czt9.A03(((AdvancedCryptoSharedMediaTabContentImplementation) A00(czt9, this)).A03);
                return C0Es.A00;
            case 15:
                CZT czt10 = (CZT) obj;
                FbUserSession fbUserSession3 = ((AdvancedCryptoSharedMediaTabContentImplementation) A00(czt10, this)).A03;
                if (czt10 instanceof C79) {
                    C24750yX.A0G(fbUserSession3, 0);
                    new C22371AkX(5, fbUserSession3, czt10).invoke();
                }
                return C0Es.A00;
            case 16:
                SharedFilesTabContentImplementation sharedFilesTabContentImplementation = (SharedFilesTabContentImplementation) this.A00;
                czt = sharedFilesTabContentImplementation.A0D;
                fbUserSession = sharedFilesTabContentImplementation.A02;
                czt.A04(fbUserSession);
                return C0Es.A00;
            case 17:
                ImmutableMap immutableMap = (ImmutableMap) obj;
                if (immutableMap.containsKey("FILE")) {
                    SharedMediaDataModel sharedMediaDataModel = (SharedMediaDataModel) immutableMap.get("FILE");
                    if (!"LOADING".equals(sharedMediaDataModel != null ? sharedMediaDataModel.A03 : null)) {
                        ((SharedFilesTabContentImplementation) this.A00).A0D.A08(SharedFilesTabContentImplementation.A0G);
                    }
                    c27465CvZ = ((SharedFilesTabContentImplementation) this.A00).A0C;
                    enumC25958CLe = SharedFilesTabContentImplementation.A0G;
                    c27465CvZ.A00(enumC25958CLe);
                }
                return C0Es.A00;
            case 18:
                SharedLinksTabContentImplementation sharedLinksTabContentImplementation = (SharedLinksTabContentImplementation) this.A00;
                czt = sharedLinksTabContentImplementation.A0B;
                fbUserSession = sharedLinksTabContentImplementation.A01;
                czt.A04(fbUserSession);
                return C0Es.A00;
            case 19:
                C28099DLt c28099DLt = (C28099DLt) obj;
                if (!"LOADING".equals(c28099DLt != null ? c28099DLt.A01 : null)) {
                    ((SharedLinksTabContentImplementation) this.A00).A0B.A08(SharedLinksTabContentImplementation.A0E);
                }
                c27465CvZ = ((SharedLinksTabContentImplementation) this.A00).A0A;
                enumC25958CLe = SharedLinksTabContentImplementation.A0E;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 20:
                OmSharedByParticipantPickerFragment omSharedByParticipantPickerFragment2 = (OmSharedByParticipantPickerFragment) A00(obj, this);
                CHG chg2 = MigBottomSheetDialogFragment.A00;
                function1 = omSharedByParticipantPickerFragment2.A02;
                omSharedByParticipantPickerFragment = omSharedByParticipantPickerFragment2;
                if (function1 != null) {
                }
                break;
            case 21:
                SharedMediaTabContentImplementation sharedMediaTabContentImplementation2 = (SharedMediaTabContentImplementation) this.A00;
                czt = sharedMediaTabContentImplementation2.A0K;
                fbUserSession = sharedMediaTabContentImplementation2.A03;
                czt.A04(fbUserSession);
                return C0Es.A00;
            case 22:
                sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) A00(obj, this);
                AbstractC22361AkM.A1Q(obj, sharedMediaTabContentImplementation.A0N);
                c27465CvZ = sharedMediaTabContentImplementation.A0H;
                enumC25958CLe = SharedMediaTabContentImplementation.A0T;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 23:
                Set set2 = (Set) obj;
                sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) A00(set2, this);
                sharedMediaTabContentImplementation.A0O = set2;
                c27465CvZ = sharedMediaTabContentImplementation.A0H;
                enumC25958CLe = SharedMediaTabContentImplementation.A0T;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 24:
                ImmutableMap immutableMap2 = (ImmutableMap) obj;
                if (immutableMap2.containsKey("PHOTO_AND_VIDEO")) {
                    SharedMediaDataModel sharedMediaDataModel2 = (SharedMediaDataModel) immutableMap2.get("PHOTO_AND_VIDEO");
                    if (!"LOADING".equals(sharedMediaDataModel2 != null ? sharedMediaDataModel2.A03 : null)) {
                        ((SharedMediaTabContentImplementation) this.A00).A0K.A08(SharedMediaTabContentImplementation.A0T);
                    }
                    sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) this.A00;
                    c27465CvZ = sharedMediaTabContentImplementation.A0H;
                    enumC25958CLe = SharedMediaTabContentImplementation.A0T;
                    c27465CvZ.A00(enumC25958CLe);
                }
                return C0Es.A00;
            case 25:
                sharedMediaTabContentImplementation = (SharedMediaTabContentImplementation) this.A00;
                sharedMediaTabContentImplementation.A0G = (SharedAlbumsViewState) obj;
                c27465CvZ = sharedMediaTabContentImplementation.A0H;
                enumC25958CLe = SharedMediaTabContentImplementation.A0T;
                c27465CvZ.A00(enumC25958CLe);
                return C0Es.A00;
            case 26:
                AbstractC22352AkD.A1T(this.A00);
                return C0Es.A00;
            case 27:
                HPQ hpq = (HPQ) obj;
                C24750yX.A0G(hpq, 0);
                z = false;
                if (hpq instanceof GsO) {
                    GsO gsO = (GsO) hpq;
                    if (gsO.A01 == FOT.A02 && gsO.A00 == 0.0d) {
                        C32984Fgh c32984Fgh = (C32984Fgh) this.A00;
                        if (!((C31351Sk) C273418w.A0D(c32984Fgh.A04)).A08(c32984Fgh.A01) || !gsO.A02.A2L) {
                            z = true;
                        }
                    }
                }
                return Boolean.valueOf(z);
            case 28:
                zContains = ((AbstractCollection) A00(obj, this)).contains(obj);
                z = !zContains;
                return Boolean.valueOf(z);
            case 29:
                C35454GsY c35454GsY = (C35454GsY) obj;
                ((AbstractC62992t9) this.A00).set(c35454GsY != null ? new C34320GIa(c35454GsY) : new C34320GIa(C0RG.A00, null));
                return C0Es.A00;
            case 30:
                ThreadSummary threadSummary = (ThreadSummary) obj;
                GKP gkp = (GKP) this.A00;
                ThreadKey threadKey = threadSummary != null ? threadSummary.A0i : null;
                zContains = false;
                if (threadKey != null && ThreadKey.A0q(threadKey) && (userA00 = ((C48332Ba) C273418w.A0D(gkp.A06)).A00(C18N.A0a(AbstractC93734aB.A15(threadKey)))) != null && userA00.A0C()) {
                    zContains = true;
                }
                z = !zContains;
                return Boolean.valueOf(z);
            case 31:
                ECS ecs3 = (ECS) obj;
                if (ecs3 == null) {
                    return null;
                }
                ImmutableList.Builder builder = ImmutableList.builder();
                int iA042 = C18N.A04(ecs3);
                for (int i2 = 0; i2 < iA042; i2++) {
                    int integer = ecs3.mResultSet.getInteger(i2, 1);
                    String strA0r = AbstractC22357AkI.A0r(ecs3, i2);
                    C2N6.A07(strA0r, "contextLine");
                    String strA0q = AbstractC22357AkI.A0q(ecs3, i2);
                    C2N6.A07(strA0q, "displayName");
                    int iA02 = AbstractC22357AkI.A02(ecs3, i2);
                    String string = ecs3.mResultSet.getString(i2, 0);
                    C2N6.A07(string, "id");
                    String strA0s = AbstractC22357AkI.A0s(ecs3, i2);
                    C2N6.A07(strA0s, "profilePicUrl");
                    String strA0x = AbstractC22357AkI.A0x(ecs3, i2);
                    String strA0o = AbstractC22357AkI.A0o(ecs3, i2);
                    C2N6.A07(strA0o, "userId");
                    Long nullableLong = ecs3.mResultSet.getNullableLong(i2, 11);
                    Long nullableLong2 = ecs3.mResultSet.getNullableLong(i2, 10);
                    String strA0u = AbstractC22357AkI.A0u(ecs3, i2);
                    String strA0v = AbstractC22357AkI.A0v(ecs3, i2);
                    String string2 = ecs3.mResultSet.getString(i2, 13);
                    String strA0y = AbstractC22357AkI.A0y(ecs3, i2);
                    String strA0z = AbstractC22357AkI.A0z(ecs3, i2);
                    ImmutableList immutableListBuild = null;
                    if (strA0z != null && strA0z.length() != 0) {
                        List listA0w = C18O.A0w(strA0z, InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1, 0);
                        if (listA0w.size() % 2 == 0) {
                            ImmutableList.Builder builder2 = ImmutableList.builder();
                            try {
                                Iterator it = listA0w.iterator();
                                int i3 = -1;
                                while (true) {
                                    if (it.hasNext()) {
                                        int i4 = Integer.parseInt(AnonymousClass001.A0h(it));
                                        if (i4 > i3) {
                                            builder2.add((Object) Integer.valueOf(i4));
                                            i3 = i4;
                                        }
                                    } else {
                                        immutableListBuild = builder2.build();
                                    }
                                }
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    builder.add((Object) new LifeEvent(immutableListBuild, nullableLong, nullableLong2, string2, ecs3.mResultSet.getString(i2, 21), strA0v, strA0r, strA0y, strA0q, string, strA0s, strA0x, strA0u, strA0o, integer, iA02));
                }
                objError = builder.build();
                C24750yX.A0C(objError);
                return objError;
            case 32:
                ECS ecs4 = (ECS) obj;
                if (ecs4 == null) {
                    return ImmutableList.m410of();
                }
                ImmutableList.Builder builder3 = ImmutableList.builder();
                int iA043 = C18N.A04(ecs4);
                for (int i5 = 0; i5 < iA043; i5++) {
                    int integer2 = ecs4.mResultSet.getInteger(i5, 1);
                    String strA0r2 = AbstractC22357AkI.A0r(ecs4, i5);
                    C2N6.A07(strA0r2, "contextLine");
                    String strA0q2 = AbstractC22357AkI.A0q(ecs4, i5);
                    C2N6.A07(strA0q2, "displayName");
                    int iA022 = AbstractC22357AkI.A02(ecs4, i5);
                    String string3 = ecs4.mResultSet.getString(i5, 0);
                    C2N6.A07(string3, "id");
                    String strA0s2 = AbstractC22357AkI.A0s(ecs4, i5);
                    C2N6.A07(strA0s2, "profilePicUrl");
                    String strA0w = AbstractC22357AkI.A0w(ecs4, i5);
                    String strA0o2 = AbstractC22357AkI.A0o(ecs4, i5);
                    C2N6.A07(strA0o2, "userId");
                    builder3.add((Object) new LifeEvent(null, ecs4.mResultSet.getNullableLong(i5, 10), ecs4.mResultSet.getNullableLong(i5, 9), null, null, null, strA0r2, null, strA0q2, string3, strA0s2, strA0w, AbstractC22357AkI.A0u(ecs4, i5), strA0o2, integer2, iA022));
                }
                return C1C4.A01(builder3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                CallStartOutcome callStartOutcome = (CallStartOutcome) obj;
                if (callStartOutcome == null) {
                    str = null;
                } else {
                    if (C18O.A1W(callStartOutcome.A00, C8BI.A03)) {
                        return GSH.success(null);
                    }
                    str = callStartOutcome.A01;
                }
                if (str == null || str.length() == 0) {
                    fn3 = FN3.A0X;
                    objError = GSH.error(fn3);
                } else {
                    switch (str.hashCode()) {
                        case -1297710192:
                            if (str.equals(AbstractC165597oP.A00(292))) {
                                fn3 = FN3.A05;
                                break;
                            }
                            break;
                        case -1131156672:
                            strA00 = AbstractC165597oP.A00(293);
                            if (!str.equals(strA00)) {
                                fn3 = FN3.A0Q;
                                break;
                            }
                            break;
                        case 144062733:
                            strA002 = AnonymousClass000.A00(183);
                            if (!str.equals(strA002)) {
                                fn3 = FN3.A0K;
                                break;
                            }
                            break;
                        case 618035555:
                            strA002 = AbstractC165597oP.A00(134);
                            if (!str.equals(strA002)) {
                            }
                            break;
                        case 944720037:
                            strA00 = "NotPermitted";
                            if (!str.equals(strA00)) {
                            }
                            break;
                        case 1223140444:
                            if (str.equals("VoipDisabled")) {
                                fn3 = FN3.A0Z;
                                break;
                            }
                            break;
                        case 1528108865:
                            if (str.equals("Try to call thread in vanish mode")) {
                                fn3 = FN3.A06;
                                break;
                            }
                            break;
                    }
                    objError = GSH.error(fn3);
                }
                C24750yX.A0C(objError);
                return objError;
            case 34:
                CutoutStickerNuxFragment cutoutStickerNuxFragment = (CutoutStickerNuxFragment) this.A00;
                CHG chg3 = MigBottomSheetDialogFragment.A00;
                C27170Cq1 c27170Cq1 = cutoutStickerNuxFragment.A00;
                if (c27170Cq1 != null) {
                    C146696sz.A00(c27170Cq1.A00, AbstractC93724aA.A00(1090));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C25186Brr c25186Brr = (C25186Brr) this.A00;
                c25186Brr.A03.CEF(c25186Brr.A04);
                return C0Es.A00;
            case 36:
                ((C24640Bj3) this.A00).A03.A01();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C24640Bj3) this.A00).A03.A00();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C23324B3t c23324B3t = (C23324B3t) this.A00;
                D9E d9e2 = c23324B3t.A02;
                str2 = "viewData";
                if (d9e2 != null) {
                    if (d9e2.A05.getValue() != CKC.A02) {
                        D9E d9e3 = c23324B3t.A02;
                        if (d9e3 != null) {
                            Object value = d9e3.A02.getValue();
                            if (value != null && (value == (enumC25923CJv = EnumC25923CJv.A05) || value == EnumC25923CJv.A02)) {
                                d9e = c23324B3t.A02;
                                if (d9e != null) {
                                    fragmentActivityRequireActivity = c23324B3t.requireActivity();
                                    contextRequireContext = c23324B3t.requireContext();
                                    migColorScheme = c23324B3t.A03;
                                    if (migColorScheme != null) {
                                        C93834aM c93834aMA0g = AbstractC22359AkK.A0g(contextRequireContext);
                                        MutableLiveData mutableLiveData = d9e.A02;
                                        String strA0v2 = AbstractC22353AkE.A0v(contextRequireContext, mutableLiveData.getValue() == enumC25923CJv ? 2132025370 : 2132025369);
                                        Object value2 = mutableLiveData.getValue();
                                        EnumC25923CJv enumC25923CJv2 = EnumC25923CJv.A02;
                                        String string4 = value2 == enumC25923CJv2 ? contextRequireContext.getString(2132025368) : null;
                                        View viewRequireViewById = fragmentActivityRequireActivity.requireViewById(R.id.content);
                                        C24750yX.A0C(viewRequireViewById);
                                        c93834aMA0g.A01(mutableLiveData.getValue() == enumC25923CJv2 ? DFI.A01(fragmentActivityRequireActivity, d9e, 60) : null, viewRequireViewById, migColorScheme, null, strA0v2, string4, -1);
                                        AbstractC22357AkI.A0G(d9e.A07).A00(mutableLiveData, EnumC25923CJv.A03);
                                    }
                                    str2 = "colorScheme";
                                }
                            }
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C25706C6d c25706C6d = (C25706C6d) this.A00;
                D9E d9e4 = c25706C6d.A02;
                str2 = "mediaManagerGalleryViewData";
                if (d9e4 != null) {
                    Object value3 = d9e4.A02.getValue();
                    if (value3 != null && (value3 == (enumC25923CJv = EnumC25923CJv.A05) || value3 == EnumC25923CJv.A02)) {
                        d9e = c25706C6d.A02;
                        if (d9e != null) {
                            fragmentActivityRequireActivity = c25706C6d.requireActivity();
                            contextRequireContext = c25706C6d.requireContext();
                            migColorScheme = c25706C6d.A04;
                            if (migColorScheme != null) {
                            }
                            str2 = "colorScheme";
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                B41 b41 = (B41) this.A00;
                D9E d9e5 = b41.A00;
                str2 = "mediaManagerGalleryViewData";
                if (d9e5 != null) {
                    Object value4 = d9e5.A02.getValue();
                    if (value4 != null && (value4 == (enumC25923CJv = EnumC25923CJv.A05) || value4 == EnumC25923CJv.A02)) {
                        d9e = b41.A00;
                        if (d9e != null) {
                            fragmentActivityRequireActivity = b41.requireActivity();
                            contextRequireContext = b41.requireContext();
                            migColorScheme = b41.A02;
                            if (migColorScheme != null) {
                            }
                            str2 = "colorScheme";
                        }
                    }
                    return C0Es.A00;
                }
                C24750yX.A0O(str2);
                throw C0RU.createAndThrow();
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (AnonymousClass001.A1U(obj)) {
                    ThreadManagerSeeAllFragment threadManagerSeeAllFragment = (ThreadManagerSeeAllFragment) this.A00;
                    C93834aM c93834aMA0X = AbstractC22361AkM.A0X(threadManagerSeeAllFragment);
                    View viewRequireView = threadManagerSeeAllFragment.requireView();
                    MigColorScheme migColorScheme2 = threadManagerSeeAllFragment.A04;
                    if (migColorScheme2 != null) {
                        c93834aMA0X.A03(viewRequireView, migColorScheme2, AbstractC93744aC.A0k(AbstractC93744aC.A05(threadManagerSeeAllFragment), 2132034202));
                    }
                    str2 = "colorScheme";
                    C24750yX.A0O(str2);
                    throw C0RU.createAndThrow();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                storageManagementUpsellBottomSheetFragment = ((C24289BdO) this.A00).A01.A00;
                CHG chg4 = MigBottomSheetDialogFragment.A00;
                ((C27585Cy6) C273418w.A0D(storageManagementUpsellBottomSheetFragment.A01)).A01("STORAGE_UPSELL_DISMISSED");
                C27585Cy6 c27585Cy6 = (C27585Cy6) C273418w.A0D(storageManagementUpsellBottomSheetFragment.A01);
                Long l = c27585Cy6.A00;
                if (l != null) {
                    AbstractC93744aC.A0O(c27585Cy6.A01).flowEndCancel(l.longValue(), CancelReason.USER_CANCELLED);
                }
                storageManagementUpsellBottomSheetFragment.A0z();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                storageManagementUpsellBottomSheetFragment = ((C24289BdO) this.A00).A01.A00;
                CHG chg5 = MigBottomSheetDialogFragment.A00;
                ((C27585Cy6) C273418w.A0D(storageManagementUpsellBottomSheetFragment.A01)).A01("STORAGE_UPSELL_PRIMARY_CTA_CLICKED");
                C27585Cy6 c27585Cy62 = (C27585Cy6) C273418w.A0D(storageManagementUpsellBottomSheetFragment.A01);
                Long l2 = c27585Cy62.A00;
                if (l2 != null) {
                    AbstractC22360AkL.A1A(c27585Cy62.A01, l2.longValue());
                }
                Context contextRequireContext2 = storageManagementUpsellBottomSheetFragment.requireContext();
                AbstractC22362AkN.A15(contextRequireContext2, AbstractC26517Ceq.A00(contextRequireContext2, C0RG.A0C), storageManagementUpsellBottomSheetFragment.A00);
                storageManagementUpsellBottomSheetFragment.A0z();
                return C0Es.A00;
            case 44:
                C24750yX.A0G(obj, 0);
                return C0Es.A00;
            case 45:
                C175548Hi.A00((C175548Hi) this.A00);
                return C0Es.A00;
            case 46:
                C80023nd c80023nd = (C80023nd) obj;
                C24750yX.A0G(c80023nd, 0);
                C8JG.A00(c80023nd);
                C175548Hi.A00((C175548Hi) this.A00);
                return C0Es.A00;
            case 47:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                C30016E5f c30016E5f = new C072509z() { // from class: X.E5f
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return AbstractC22355AkG.A0p(obj2);
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1565128343);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1539239342);
                } catch (Throwable th) {
                    th = th;
                    i = -1330666663;
                }
                try {
                    C06A c06a = c189608wUA0T.A03;
                    C06A c06aA09 = AbstractC22361AkM.A09(c189608wUA0T, c30016E5f, null, (List) AbstractC165637oT.A0u(State.class, c06a));
                    C02M.A00(-2116667022);
                    C02M.A00(-1059089441);
                    C30017E5g c30017E5g = new C072509z() { // from class: X.E5g
                        @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                        public Object get(Object obj2) {
                            return AbstractC22363AkO.A0j(obj2);
                        }
                    };
                    C02M.A05("SubscriptionInitializerV3.selectProperty", -1097760814);
                    try {
                        C02M.A05("SubscriptionInitializerV3.selectProperty", 1823437888);
                        try {
                            AbstractC165637oT.A1Q(AbstractC165637oT.A0u(CallModel.class, c06a), c30017E5g, null, c06aA09);
                            C02M.A00(-587587174);
                            C02M.A00(1870875991);
                            c191128zA = new C191128zA((Function1) ((C175548Hi) this.A00).A08.getValue(), 6);
                            if (c189608wUA0T.A00 != null) {
                                throw AbstractC165607oQ.A10();
                            }
                            c189608wUA0T.A00 = c191128zA;
                            return C0Es.A00;
                        } catch (Throwable th2) {
                            C02M.A00(1121158251);
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        i = 2069966327;
                        C02M.A00(i);
                        throw th;
                    }
                } catch (Throwable th4) {
                    C02M.A00(203590776);
                    throw th4;
                }
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c189608wUA0T = AbstractC165617oR.A0T(obj);
                C30018E5h c30018E5h = new C072509z() { // from class: X.E5h
                    @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                    public Object get(Object obj2) {
                        return Boolean.valueOf(((C189438w9) obj2).A00());
                    }
                };
                C02M.A05("SubscriptionInitializerV3.selectProperty", -1890082674);
                try {
                    C02M.A05("SubscriptionInitializerV3.selectProperty", 1137395003);
                    try {
                        C06A c06a2 = c189608wUA0T.A03;
                        C06A c06aA08 = AbstractC22361AkM.A08(c189608wUA0T, c30018E5h, null, (List) AbstractC165637oT.A0u(C189438w9.class, c06a2));
                        C02M.A00(299256950);
                        C02M.A00(701898104);
                        C30019E5i c30019E5i = new C072509z() { // from class: X.E5i
                            @Override // p000X.C072509z, p000X.InterfaceC09470Kx
                            public Object get(Object obj2) {
                                return Boolean.valueOf(((C189438w9) obj2).A01);
                            }
                        };
                        C02M.A05("SubscriptionInitializerV3.selectProperty", -2054797582);
                        try {
                            C02M.A05("SubscriptionInitializerV3.selectProperty", -894420748);
                            try {
                                AbstractC165637oT.A1Q(AbstractC165637oT.A0u(C189438w9.class, c06a2), c30019E5i, null, c06aA08);
                                C02M.A00(-1001081252);
                                C02M.A00(496538354);
                                c191128zA = new C191128zA((Function1) ((C175548Hi) this.A00).A07.getValue(), 6);
                                if (c189608wUA0T.A00 != null) {
                                    throw AbstractC165607oQ.A10();
                                }
                                c189608wUA0T.A00 = c191128zA;
                                return C0Es.A00;
                            } catch (Throwable th5) {
                                C02M.A00(-546555939);
                                throw th5;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            i = -115144241;
                            C02M.A00(i);
                            throw th;
                        }
                    } catch (Throwable th7) {
                        C02M.A00(299517565);
                        throw th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    i = 345182014;
                }
            default:
                C80023nd c80023nd2 = (C80023nd) obj;
                C24750yX.A0G(c80023nd2, 0);
                CallModel callModel = (CallModel) c80023nd2.A00(CallModel.class);
                if (callModel != null && callModel.inCallState == 7) {
                    C175548Hi c175548Hi = (C175548Hi) this.A00;
                    C175548Hi.A00(c175548Hi);
                    CallModel callModel2 = (CallModel) c80023nd2.A00(CallModel.class);
                    if (callModel2 != null && !callModel2.selfParticipant.isCaller) {
                        C175548Hi.A00(c175548Hi);
                    }
                }
                State state = (State) c80023nd2.A00(State.class);
                if (state != null && state.callState == 4) {
                }
                return C0Es.A00;
        }
    }
}
