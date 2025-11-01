package p000X;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.SparseArray;
import android.webkit.URLUtil;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.fbpay.gating.BlueFBPayGatingProvider;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.aibot.botpicker.ugcbot.services.UgcAiBotSearchService;
import com.facebook.messaging.aibot.digest.loader.MetaAIDigestFetchService;
import com.facebook.messaging.composer.avatar.StickerSuggestionsController;
import com.facebook.messaging.cuckoo.thirdpartychats.mvvm.model.ThirdPartyAppsSettingsRepository;
import com.facebook.messaging.cuckoo.threadcreation.mvvm.model.InteropAppRepository;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.magicmod.service.MagicModUploadImageService;
import com.facebook.msys.mca.MailboxFeature;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.msys.mca.MailboxNullable;
import com.facebook.stickers.model.AvatarStickerMetadata;
import com.facebook.stickers.model.Sticker;
import com.facebook.xapp.messaging.composer.stickersuggestions.event.ActivateStickerSuggestionsEvent;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.SettableFuture;
import com.meta.metaai.imagine.creation.impl.data.ImagineEditRepository;
import com.meta.metaai.imagine.creation.impl.data.ImagineGenerationImageRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.imagine.service.model.ImagineGeneratedMedia;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function2;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dlo */
/* loaded from: classes6.dex */
public final class C29026Dlo extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f1446$t;
    public int A00;
    public Object A01;
    public final Object A02;
    public final Object A03;
    public final String A04;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C29026Dlo(Object obj, Object obj2, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1446$t = i;
        this.A02 = obj;
        this.A04 = str;
        this.A03 = obj2;
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        Object obj3;
        String str;
        int i;
        String str2;
        Object obj4;
        Object obj5;
        int i2;
        Object obj6;
        Object obj7;
        String str3;
        Object obj8;
        int i3;
        switch (this.f1446$t) {
            case 0:
                obj6 = this.A03;
                obj7 = this.A01;
                str3 = this.A04;
                obj8 = this.A02;
                i3 = 0;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 1:
                obj2 = this.A03;
                obj3 = this.A02;
                str = this.A04;
                i = 1;
                C29026Dlo c29026Dlo = new C29026Dlo(obj3, obj2, str, interfaceC09350Kg, i);
                c29026Dlo.A01 = obj;
                return c29026Dlo;
            case 2:
                str2 = this.A04;
                obj4 = this.A02;
                obj5 = this.A03;
                i2 = 2;
                return new C29026Dlo(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 3:
                obj6 = this.A03;
                str3 = this.A04;
                obj7 = this.A01;
                obj8 = this.A02;
                i3 = 3;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 4:
                obj6 = this.A03;
                obj8 = this.A02;
                str3 = this.A04;
                obj7 = this.A01;
                i3 = 4;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 5:
                obj6 = this.A03;
                obj8 = this.A02;
                obj7 = this.A01;
                str3 = this.A04;
                i3 = 5;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 6:
                obj2 = this.A03;
                str = this.A04;
                obj3 = this.A02;
                i = 6;
                C29026Dlo c29026Dlo2 = new C29026Dlo(obj3, obj2, str, interfaceC09350Kg, i);
                c29026Dlo2.A01 = obj;
                return c29026Dlo2;
            case 7:
                obj6 = this.A03;
                obj7 = this.A01;
                str3 = this.A04;
                obj8 = this.A02;
                i3 = 7;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 8:
                obj6 = this.A03;
                obj8 = this.A02;
                obj7 = this.A01;
                str3 = this.A04;
                i3 = 8;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 9:
                obj5 = this.A03;
                str2 = this.A04;
                obj4 = this.A02;
                i2 = 9;
                return new C29026Dlo(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 10:
                obj5 = this.A03;
                obj4 = this.A02;
                str2 = this.A04;
                i2 = 10;
                return new C29026Dlo(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 11:
                obj6 = this.A03;
                obj7 = this.A01;
                obj8 = this.A02;
                str3 = this.A04;
                i3 = 11;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 12:
                obj6 = this.A03;
                obj8 = this.A02;
                obj7 = this.A01;
                str3 = this.A04;
                i3 = 12;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 13:
                obj7 = this.A01;
                obj6 = this.A03;
                obj8 = this.A02;
                str3 = this.A04;
                i3 = 13;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 14:
                obj6 = this.A03;
                obj7 = this.A01;
                obj8 = this.A02;
                str3 = this.A04;
                i3 = 14;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 15:
                obj6 = this.A03;
                obj8 = this.A02;
                obj7 = this.A01;
                str3 = this.A04;
                i3 = 15;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 16:
                obj6 = this.A03;
                obj7 = this.A01;
                str3 = this.A04;
                obj8 = this.A02;
                i3 = 16;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 17:
                obj3 = this.A02;
                str = this.A04;
                obj2 = this.A03;
                i = 17;
                C29026Dlo c29026Dlo22 = new C29026Dlo(obj3, obj2, str, interfaceC09350Kg, i);
                c29026Dlo22.A01 = obj;
                return c29026Dlo22;
            case 18:
                obj3 = this.A02;
                str = this.A04;
                obj2 = this.A03;
                i = 18;
                C29026Dlo c29026Dlo222 = new C29026Dlo(obj3, obj2, str, interfaceC09350Kg, i);
                c29026Dlo222.A01 = obj;
                return c29026Dlo222;
            case 19:
                obj6 = this.A03;
                obj7 = this.A01;
                obj8 = this.A02;
                str3 = this.A04;
                i3 = 19;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            case 20:
                obj5 = this.A03;
                str2 = this.A04;
                obj4 = this.A02;
                i2 = 20;
                return new C29026Dlo(obj4, obj5, str2, interfaceC09350Kg, i2);
            case 21:
                obj6 = this.A03;
                str3 = this.A04;
                obj7 = this.A01;
                obj8 = this.A02;
                i3 = 21;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
            default:
                obj6 = this.A03;
                obj8 = this.A02;
                obj7 = this.A01;
                str3 = this.A04;
                i3 = 22;
                return new C29026Dlo(obj6, obj7, obj8, str3, interfaceC09350Kg, i3);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C29026Dlo) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:1264:0x070d, code lost:
    
        if (r0 == r5) goto L1265;
     */
    /* JADX WARN: Code restructure failed: missing block: B:1416:0x0a6e, code lost:
    
        if (r0 == r2) goto L1417;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1088:0x0251 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1115:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:1118:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:1176:0x048b  */
    /* JADX WARN: Removed duplicated region for block: B:1265:0x070f A[PHI: r5
      0x070f: PHI (r5v33 java.lang.Object) = (r5v12 java.lang.Object), (r5v34 java.lang.Object) binds: [B:1264:0x070d, B:1087:0x024f] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1275:0x0753 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1279:0x076e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1283:0x079a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1289:0x07f0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1382:0x09b4  */
    /* JADX WARN: Removed duplicated region for block: B:1409:0x0a39 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1422:0x0ab0 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C4D0 c4d0;
        JT5 jt5;
        String str;
        C122715q4 c122715q4A11;
        Map map;
        Object value;
        Object objA01;
        C0AY c0ay;
        WriteSuggestionsRepository writeSuggestionsRepository;
        String str2;
        File fileALx;
        C4D0 c4d02;
        Object value2;
        ImagineGeneratedMedia imagineGeneratedMedia;
        String str3;
        boolean z;
        boolean z2;
        AbstractC40109J0y abstractC40109J0y;
        InterfaceC44169KsD interfaceC44169KsD;
        InterfaceC44170KsE interfaceC44170KsE;
        boolean z3;
        boolean z4;
        List list;
        Object objA00;
        Number number;
        C0WC c0wc;
        BVE bve;
        C0WC c0wc2;
        C28090DLk c28090DLk;
        C0WC c0wc3;
        C28091DLl c28091DLl;
        Object objEmit;
        Object objCollect;
        ThreadKey threadKeyA0N;
        ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository;
        boolean z5;
        int i;
        C137236bs c137236bs;
        boolean z6;
        C171737zu c171737zu;
        C0AY c0ay2;
        String str4;
        Object obj2;
        InterfaceC17470kT interfaceC17470kT;
        C0WC c0wc4;
        BV3 bv3;
        Object objA02 = obj;
        switch (this.f1446$t) {
            case 0:
                c0ay2 = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return obj;
                }
                C0AX.A01(objA02);
                FBCreditCardFormApi fBCreditCardFormApi = (FBCreditCardFormApi) this.A03;
                EZI eziA01 = FBCreditCardFormApi.A01((SparseArray) this.A01, fBCreditCardFormApi);
                eziA01.A0A(AbstractC44809L6o.A00(147), this.A04);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
                c58472jeA0H.A0A("sensitive_string_value", "$e2ee");
                eziA01.A06(c58472jeA0H, AbstractC44809L6o.A00(48));
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
                c58472jeA0H2.A0A("sensitive_string_value", "$e2ee");
                eziA01.A06(c58472jeA0H2, "csc");
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A01(eziA01, "data");
                C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(BLQ.class, "FBPaymentsAddCreditCardV2Mutation", null, "data", "fbandroid", -1210443522, 288, 1197765645L, 1197765645L, false, true));
                if (!((C1E2) AbstractC272018e.A05(67710)).A02()) {
                    if (C18N.A1V(C1DO.A0A, NOo.A01(BlueFBPayGatingProvider.A00(fBCreditCardFormApi.A00)), 36311728009056064L)) {
                        c99824lLA02.A08 = EnumC84823wx.A08;
                    }
                }
                SettableFuture settableFutureA0T = AbstractC93744aC.A0T((FbUserSession) this.A02, c99824lLA02);
                this.A00 = 1;
                objA00 = C5L7.A00(settableFutureA0T, this);
                return objA00 != c0ay2 ? c0ay2 : objA00;
            case 1:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 == 0) {
                    C0AX.A01(objA02);
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    CWw cWw = (CWw) this.A03;
                    UgcAiBotSearchService ugcAiBotSearchService = cWw.A03;
                    FbUserSession fbUserSession = cWw.A00;
                    String str5 = this.A04;
                    this.A01 = interfaceC17470kT;
                    this.A00 = 1;
                    objA02 = ugcAiBotSearchService.A00(fbUserSession, str5, this);
                    break;
                } else {
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                        return C0Es.A00;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) this.A01;
                    C0AX.A01(objA02);
                }
                this.A01 = null;
                this.A00 = 2;
                objCollect = interfaceC17470kT.emit(objA02, this);
                if (objCollect == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA02);
                    DA3 da3 = (DA3) AbstractC272018e.A05(82350);
                    String str6 = this.A04;
                    C2ON c2on = (C2ON) this.A02;
                    C56332fO c56332fOA01 = DA3.A01(da3);
                    if (C0JZ.A00(c56332fOA01)) {
                        AbstractC22359AkK.A1E(c2on, c56332fOA01, "backend_profile_creation_start");
                        AbstractC22356AkH.A18(c56332fOA01, AbstractC22358AkJ.A0t(str6));
                    }
                    AiBotCreationViewModel aiBotCreationViewModel = (AiBotCreationViewModel) this.A03;
                    aiBotCreationViewModel.A0R.D60(C28053DJy.A00);
                    C26186CWx c26186CWx = aiBotCreationViewModel.A08;
                    AbstractC22353AkE.A17(aiBotCreationViewModel.A00);
                    this.A01 = da3;
                    this.A00 = 1;
                    objA02 = c26186CWx.A01.A09(c26186CWx.A00, str6, this);
                    obj2 = da3;
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i4 != 1) {
                        if (i4 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                        return C0Es.A00;
                    }
                    Object obj3 = this.A01;
                    C0AX.A01(objA02);
                    obj2 = obj3;
                }
                AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                C29041Dm3 c29041Dm3 = new C29041Dm3(this.A03, this.A02, obj2, this.A04, (String) objA02, null, 2);
                this.A01 = null;
                this.A00 = 2;
                objCollect = AbstractC42681u7.A00(this, abstractC63382trA00, c29041Dm3);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 3:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                AiBotCreationViewModel aiBotCreationViewModel2 = (AiBotCreationViewModel) this.A03;
                C26186CWx c26186CWx2 = aiBotCreationViewModel2.A08;
                AbstractC22353AkE.A17(aiBotCreationViewModel2.A00);
                FbUserSession fbUserSession2 = aiBotCreationViewModel2.A02;
                C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModel2);
                if (c22456AlwA03 == null || (str4 = c22456AlwA03.A0G) == null) {
                    str4 = "";
                }
                String str7 = this.A04;
                Function2 function2 = (Function2) this.A01;
                Function2 function22 = (Function2) this.A02;
                this.A00 = 1;
                objCollect = c26186CWx2.A02.A0F(fbUserSession2, str4, str7, this, function2, function22);
                if (objCollect != c0ay) {
                    objCollect = C0Es.A00;
                }
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C23138Axp c23138Axp = (C23138Axp) this.A03;
                long j = C23138Axp.A07;
                C0WC c0wc5 = c23138Axp.A05;
                C46119Lqo c46119Lqo = (C46119Lqo) c0wc5.getValue();
                C27630Cyw c27630Cyw = (C27630Cyw) this.A02;
                D5R d5r = c27630Cyw.A01;
                String str8 = d5r.A00;
                String str9 = d5r.A01;
                D5V d5v = c27630Cyw.A00;
                String str10 = this.A04;
                List list2 = (List) this.A01;
                Set set = (Set) c46119Lqo.A02;
                String str11 = c46119Lqo.A04;
                AbstractC22361AkM.A0y(0, d5v, list2, set);
                AbstractC22356AkH.A1U(c0wc5, new C46119Lqo(d5v, str10, str8, str9, str11, list2, set));
                return C0Es.A00;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i6 = this.A00;
                if (i6 == 0) {
                    C0AX.A01(objA02);
                    C23127Axe c23127Axe = (C23127Axe) this.A03;
                    c23127Axe.A04.D60(DKQ.A00);
                    MetaAIDigestFetchService metaAIDigestFetchService = c23127Axe.A01;
                    Context context = (Context) this.A02;
                    FbUserSession fbUserSession3 = (FbUserSession) this.A01;
                    String str12 = this.A04;
                    this.A00 = 1;
                    objA02 = metaAIDigestFetchService.A01(context, fbUserSession3, str12, this);
                    if (objA02 == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                E6F e6f = (E6F) objA02;
                if (!(e6f instanceof BUx)) {
                    if (e6f instanceof BUw) {
                        c0wc4 = ((C23127Axe) this.A03).A04;
                        String str13 = ((BUw) e6f).A00;
                        C24750yX.A0G(str13, 1);
                        BV3 bv32 = new BV3();
                        bv32.A00 = str13;
                        bv3 = bv32;
                    }
                    return C0Es.A00;
                }
                c0wc4 = ((C23127Axe) this.A03).A04;
                List list3 = ((BUx) e6f).A00;
                C24750yX.A0G(list3, 1);
                BV4 bv4 = new BV4();
                bv4.A00 = list3;
                bv3 = bv4;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC22356AkH.A1U(c0wc4, bv3);
                return C0Es.A00;
            case 6:
                c0ay2 = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return obj;
                }
                C0AX.A01(objA02);
                C4D0 c4d03 = (C4D0) this.A01;
                Object obj4 = this.A03;
                String str14 = this.A04;
                Object obj5 = this.A02;
                C29053DmF c29053DmFA01 = C29053DmF.A01(obj4, obj5, str14, null, 10);
                C0AR c0ar = C0AR.A00;
                Integer num = C0RG.A00;
                List listA1H = AbstractC16250gj.A1H(AbstractC42681u7.A01(num, c0ar, c29053DmFA01, c4d03), AbstractC42681u7.A01(num, c0ar, C29053DmF.A01(obj4, obj5, str14, null, 11), c4d03));
                this.A00 = 1;
                objA00 = AbstractC126935yV.A00(listA1H, this);
                if (objA00 != c0ay2) {
                }
                break;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                C37971kW c37971kW = (C37971kW) this.A03;
                if (C37971kW.A04((FbUserSession) this.A01, c37971kW, this.A04)) {
                    C37971kW.A01((Context) this.A02, (FbUserSession) this.A01, L8C.A07, c37971kW);
                }
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                StickerSuggestionsController stickerSuggestionsController = (StickerSuggestionsController) this.A03;
                if (stickerSuggestionsController.A0P.length() != 0) {
                    List list4 = (List) this.A02;
                    if (list4 == null || list4.isEmpty()) {
                        StickerSuggestionsController.A01(stickerSuggestionsController);
                    } else {
                        C171717zs c171717zs = stickerSuggestionsController.A02;
                        if (c171717zs == null || (c171737zu = c171717zs.A01) == null) {
                            z5 = false;
                            stickerSuggestionsController.A0A = z5;
                            if (z5) {
                                stickerSuggestionsController.A01 = new C186318pn(list4, (List) this.A01);
                                WeakReference weakReference = stickerSuggestionsController.A07;
                                if (weakReference != null && (c137236bs = (C137236bs) weakReference.get()) != null) {
                                    String str15 = this.A04;
                                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                                        z6 = false;
                                        C24750yX.A0G(str15, 1);
                                        ActivateStickerSuggestionsEvent activateStickerSuggestionsEvent = new ActivateStickerSuggestionsEvent();
                                        activateStickerSuggestionsEvent.A00 = str15;
                                        activateStickerSuggestionsEvent.A01 = z6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC167517se.A02(c137236bs, activateStickerSuggestionsEvent);
                                    } else {
                                        Iterator it = list4.iterator();
                                        while (it.hasNext()) {
                                            if (((Sticker) it.next()).A01()) {
                                                z6 = true;
                                                C24750yX.A0G(str15, 1);
                                                ActivateStickerSuggestionsEvent activateStickerSuggestionsEvent2 = new ActivateStickerSuggestionsEvent();
                                                activateStickerSuggestionsEvent2.A00 = str15;
                                                activateStickerSuggestionsEvent2.A01 = z6;
                                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                                AbstractC167517se.A02(c137236bs, activateStickerSuggestionsEvent2);
                                            }
                                        }
                                        z6 = false;
                                        C24750yX.A0G(str15, 1);
                                        ActivateStickerSuggestionsEvent activateStickerSuggestionsEvent22 = new ActivateStickerSuggestionsEvent();
                                        activateStickerSuggestionsEvent22.A00 = str15;
                                        activateStickerSuggestionsEvent22.A01 = z6;
                                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                        AbstractC167517se.A02(c137236bs, activateStickerSuggestionsEvent22);
                                    }
                                }
                                EBB ebb = stickerSuggestionsController.A03;
                                if (ebb != null) {
                                    Sticker sticker = (Sticker) list4.get(0);
                                    C207319sg c207319sg = (C207319sg) C273418w.A0D(stickerSuggestionsController.A0G);
                                    String str16 = stickerSuggestionsController.A05;
                                    String str17 = sticker.A0D;
                                    String strA00 = sticker.A00();
                                    Boolean boolValueOf = null;
                                    Long lA0g = strA00 != null ? AbstractC18180ln.A0g(strA00) : null;
                                    AvatarStickerMetadata avatarStickerMetadata = sticker.A0B;
                                    String str18 = avatarStickerMetadata != null ? avatarStickerMetadata.A03 : null;
                                    if (strA00 != null && strA00.length() != 0) {
                                        boolValueOf = Boolean.valueOf(AnonymousClass001.A1S(sticker.A01));
                                    }
                                    int size = list4.size();
                                    if ((list4 instanceof Collection) && list4.isEmpty()) {
                                        i = 0;
                                    } else {
                                        Iterator it2 = list4.iterator();
                                        i = 0;
                                        while (it2.hasNext()) {
                                            String strA002 = ((Sticker) it2.next()).A00();
                                            if (strA002 != null && strA002.length() != 0 && (i = i + 1) < 0) {
                                                AbstractC16250gj.A1K();
                                                throw C0RU.createAndThrow();
                                            }
                                        }
                                    }
                                    C18O.A1L(str16, 1, str17);
                                    C40595JKl c40595JKl = (C40595JKl) C273418w.A0D(c207319sg.A02);
                                    String str19 = ((C209329xN) C273418w.A0D(c207319sg.A00)).A02;
                                    String strA003 = ((C1719780x) C273418w.A0D(c207319sg.A01)).A00();
                                    long jA0A = AbstractC93754aD.A0A(AbstractC18180ln.A0g(str17));
                                    long j2 = i;
                                    long j3 = size;
                                    C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(c40595JKl.A00), C18M.A00(1016));
                                    if (c62112rgA0A.isSampled()) {
                                        C23233AzR c23233AzR = new C23233AzR();
                                        c23233AzR.A06(AbstractC165597oP.A00(649), Long.valueOf(jA0A));
                                        c23233AzR.A06(AbstractC36434HSp.A00(405), 0L);
                                        c23233AzR.A06(AbstractC36434HSp.A00(422), Long.valueOf(j2));
                                        c23233AzR.A06(AbstractC165597oP.A00(107), Long.valueOf(j3));
                                        c23233AzR.A07("referrer_surface", "message_thread");
                                        c23233AzR.A07(AbstractC36434HSp.A00(3), strA003);
                                        c23233AzR.A07(AbstractC93724aA.A00(7), str19);
                                        c23233AzR.A06("sticker_template_id", lA0g);
                                        c23233AzR.A07(AbstractC36434HSp.A00(406), str18);
                                        AbstractC22356AkH.A19(c23233AzR, c62112rgA0A, "sticker_type", C18O.A1Y(boolValueOf, true) ? AbstractC36434HSp.A00(18) : C18O.A1Y(boolValueOf, false) ? "static" : null);
                                        c62112rgA0A.A7f(AbstractC36434HSp.A00(5), str16);
                                        c62112rgA0A.A7f("product", AbstractC93724aA.A00(210));
                                        c62112rgA0A.Beo();
                                    }
                                    ebb.D9Y(AbstractC93724aA.A00(472));
                                }
                            }
                        } else {
                            boolean z7 = true;
                            if (!c171737zu.A00()) {
                                int i8 = c171737zu.A03 + 1;
                                c171737zu.A03 = i8;
                                if (i8 >= c171737zu.A02) {
                                    long jA07 = AnonymousClass001.A07(c171737zu.A06.invoke());
                                    int i9 = c171737zu.A04 + 1;
                                    c171737zu.A04 = i9;
                                    c171737zu.A05 = jA07 + TimeUnit.SECONDS.toMillis(c171737zu.A01 * ((long) Math.pow(c171737zu.A00, i9)));
                                } else {
                                    z7 = false;
                                }
                            }
                            z5 = true;
                            if (!z7) {
                            }
                            stickerSuggestionsController.A0A = z5;
                            if (z5) {
                            }
                        }
                    }
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    C0AX.A01(objA02);
                    thirdPartyAppsSettingsRepository = ((C23151Ay3) this.A03).A01;
                    String str20 = this.A04;
                    this.A01 = thirdPartyAppsSettingsRepository;
                    this.A00 = 1;
                    objA02 = thirdPartyAppsSettingsRepository.A01(str20, this);
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                        return C0Es.A00;
                    }
                    thirdPartyAppsSettingsRepository = (ThirdPartyAppsSettingsRepository) this.A01;
                    C0AX.A01(objA02);
                }
                BTL btl = (BTL) objA02;
                C24750yX.A0G(btl, 0);
                thirdPartyAppsSettingsRepository.A05 = btl;
                C23151Ay3 c23151Ay3 = (C23151Ay3) this.A03;
                ThirdPartyAppsSettingsRepository thirdPartyAppsSettingsRepository2 = c23151Ay3.A01;
                String str21 = thirdPartyAppsSettingsRepository2.A09;
                String str22 = this.A04;
                if (C24750yX.areEqual(str21, str22)) {
                    C0WC c0wc6 = c23151Ay3.A04;
                    BVC bvc = (BVC) this.A02;
                    BTL btl2 = thirdPartyAppsSettingsRepository2.A05;
                    E6P e6p = bvc.A01;
                    boolean z8 = bvc.A03;
                    C24750yX.A0G(btl2, 1);
                    C24750yX.A0G(e6p, 2);
                    BVC bvc2 = new BVC(btl2, e6p, str22, false, z8);
                    this.A01 = null;
                    this.A00 = 2;
                    objCollect = c0wc6.emit(bvc2, this);
                    if (objCollect == c0ay) {
                    }
                }
                return C0Es.A00;
            case 10:
                objA00 = C0AY.A02;
                switch (this.A00) {
                    case 0:
                        C0AX.A01(objA02);
                        InteropAppRepository interopAppRepository = ((C23142Axt) this.A03).A03;
                        int i11 = ((BVH) this.A02).A00.A00;
                        String str23 = this.A04;
                        this.A00 = 1;
                        objA02 = interopAppRepository.A00(str23, this, i11);
                        break;
                    case 1:
                        C0AX.A01(objA02);
                        number = (Number) objA02;
                        C23142Axt c23142Axt = (C23142Axt) this.A03;
                        if (number == null) {
                            AbstractC93744aC.A0O(c23142Axt.A02).flowMarkPoint(c23142Axt.A00, "3p_new_message_id_not_found_impression");
                            C0WC c0wc7 = c23142Axt.A07;
                            BVH bvh = (BVH) this.A02;
                            BVH bvhA00 = BVH.A00(bvh.A00, C0RG.A01, bvh.A02, false);
                            this.A00 = 6;
                            objEmit = c0wc7.emit(bvhA00, this);
                            if (objEmit == objA00) {
                                return objA00;
                            }
                            return C0Es.A00;
                        }
                        C0WC c0wc8 = c23142Axt.A07;
                        BVH bvh2 = (BVH) this.A02;
                        BVH bvhA002 = BVH.A00(bvh2.A00, bvh2.A01, bvh2.A02, false);
                        this.A01 = number;
                        this.A00 = 2;
                        if (c0wc8.emit(bvhA002, this) == objA00) {
                            return objA00;
                        }
                        c0wc3 = ((C23142Axt) this.A03).A06;
                        c28091DLl = C28091DLl.A00;
                        this.A01 = number;
                        this.A00 = 3;
                        if (c0wc3.emit(c28091DLl, this) == objA00) {
                            return objA00;
                        }
                        c0wc2 = ((C23142Axt) this.A03).A06;
                        c28090DLk = C28090DLk.A00;
                        this.A01 = number;
                        this.A00 = 4;
                        if (c0wc2.emit(c28090DLk, this) == objA00) {
                            return objA00;
                        }
                        c0wc = ((C23142Axt) this.A03).A06;
                        ThreadKey threadKeyA0C = ThreadKey.A0C(number.longValue());
                        bve = new BVE();
                        bve.A00 = threadKeyA0C;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = null;
                        this.A00 = 5;
                        if (c0wc.emit(bve, this) == objA00) {
                            return objA00;
                        }
                        C23142Axt c23142Axt2 = (C23142Axt) this.A03;
                        AbstractC93744aC.A0O(c23142Axt2.A02).flowMarkPoint(c23142Axt2.A00, "3p_message_thread_impression");
                        return C0Es.A00;
                    case 2:
                        number = (Number) this.A01;
                        C0AX.A01(objA02);
                        c0wc3 = ((C23142Axt) this.A03).A06;
                        c28091DLl = C28091DLl.A00;
                        this.A01 = number;
                        this.A00 = 3;
                        if (c0wc3.emit(c28091DLl, this) == objA00) {
                        }
                        c0wc2 = ((C23142Axt) this.A03).A06;
                        c28090DLk = C28090DLk.A00;
                        this.A01 = number;
                        this.A00 = 4;
                        if (c0wc2.emit(c28090DLk, this) == objA00) {
                        }
                        c0wc = ((C23142Axt) this.A03).A06;
                        ThreadKey threadKeyA0C2 = ThreadKey.A0C(number.longValue());
                        bve = new BVE();
                        bve.A00 = threadKeyA0C2;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = null;
                        this.A00 = 5;
                        if (c0wc.emit(bve, this) == objA00) {
                        }
                        C23142Axt c23142Axt22 = (C23142Axt) this.A03;
                        AbstractC93744aC.A0O(c23142Axt22.A02).flowMarkPoint(c23142Axt22.A00, "3p_message_thread_impression");
                        return C0Es.A00;
                    case 3:
                        number = (Number) this.A01;
                        C0AX.A01(objA02);
                        c0wc2 = ((C23142Axt) this.A03).A06;
                        c28090DLk = C28090DLk.A00;
                        this.A01 = number;
                        this.A00 = 4;
                        if (c0wc2.emit(c28090DLk, this) == objA00) {
                        }
                        c0wc = ((C23142Axt) this.A03).A06;
                        ThreadKey threadKeyA0C22 = ThreadKey.A0C(number.longValue());
                        bve = new BVE();
                        bve.A00 = threadKeyA0C22;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = null;
                        this.A00 = 5;
                        if (c0wc.emit(bve, this) == objA00) {
                        }
                        C23142Axt c23142Axt222 = (C23142Axt) this.A03;
                        AbstractC93744aC.A0O(c23142Axt222.A02).flowMarkPoint(c23142Axt222.A00, "3p_message_thread_impression");
                        return C0Es.A00;
                    case 4:
                        number = (Number) this.A01;
                        C0AX.A01(objA02);
                        c0wc = ((C23142Axt) this.A03).A06;
                        ThreadKey threadKeyA0C222 = ThreadKey.A0C(number.longValue());
                        bve = new BVE();
                        bve.A00 = threadKeyA0C222;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        this.A01 = null;
                        this.A00 = 5;
                        if (c0wc.emit(bve, this) == objA00) {
                        }
                        C23142Axt c23142Axt2222 = (C23142Axt) this.A03;
                        AbstractC93744aC.A0O(c23142Axt2222.A02).flowMarkPoint(c23142Axt2222.A00, "3p_message_thread_impression");
                        return C0Es.A00;
                    case 5:
                        C0AX.A01(objA02);
                        C23142Axt c23142Axt22222 = (C23142Axt) this.A03;
                        AbstractC93744aC.A0O(c23142Axt22222.A02).flowMarkPoint(c23142Axt22222.A00, "3p_message_thread_impression");
                        return C0Es.A00;
                    default:
                        C0AX.A01(objA02);
                        return C0Es.A00;
                }
            case 11:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 == 0) {
                    C0AX.A01(objA02);
                    C23104AxB c23104AxB = (C23104AxB) this.A03;
                    MagicModUploadImageService magicModUploadImageService = (MagicModUploadImageService) C273418w.A0D(c23104AxB.A08);
                    FbUserSession fbUserSession4 = c23104AxB.A00;
                    BTR btr = (BTR) this.A01;
                    C2D2 c2d2 = (C2D2) ((C27784D4a) C273418w.A0D(c23104AxB.A06)).A05.getValue();
                    this.A00 = 1;
                    objA02 = magicModUploadImageService.A02(fbUserSession4, c2d2, btr, this);
                    if (objA02 == c0ay) {
                        return c0ay;
                    }
                } else {
                    if (i12 != 1) {
                        if (i12 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA02);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA02);
                }
                InterfaceC30044E6h interfaceC30044E6h = (InterfaceC30044E6h) objA02;
                if (interfaceC30044E6h instanceof C23971BVk) {
                    ViewModel viewModel = (ViewModel) this.A03;
                    AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C43321KdO(viewModel, this.A02, ((C23971BVk) interfaceC30044E6h).A00, this.A04, null, 4), ViewModelKt.getViewModelScope(viewModel), 2);
                    return C0Es.A00;
                }
                if (!(interfaceC30044E6h instanceof C23970BVj)) {
                    throw C18N.A16();
                }
                AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                C22494AmY c22494AmY = new C22494AmY(this.A03, null, 48);
                this.A00 = 2;
                objCollect = AbstractC42681u7.A00(this, abstractC63382trA002, c22494AmY);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                CVS cvs = ((C23097Ax3) this.A03).A07;
                C23954BSr c23954BSr = new C23954BSr((Context) this.A02, (FbUserSession) this.A01, this.A04);
                this.A00 = 1;
                if (cvs.A06) {
                    throw AnonymousClass001.A0P("initial page already requested");
                }
                cvs.A06 = true;
                cvs.A03 = c23954BSr;
                InterfaceC17500kW interfaceC17500kWA00 = cvs.A02.A00(c23954BSr, null);
                C0WC c0wc9 = cvs.A05;
                ArrayList arrayListA0r = AbstractC22352AkD.A0r(c0wc9.getValue());
                arrayListA0r.add(interfaceC17500kWA00);
                AbstractC22352AkD.A1W(c0wc9, null, arrayListA0r);
                objCollect = C0Es.A00;
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 13:
                C0AY c0ay4 = C0AY.A02;
                int i14 = this.A00;
                if (i14 == 0) {
                    C0AX.A01(objA02);
                    MailboxFeature mailboxFeature = (MailboxFeature) AbstractC22353AkE.A0u(this.A01, 66407);
                    long jA0x = ((ThreadKey) this.A03).A0x();
                    InterfaceExecutorC879147r interfaceExecutorC879147rARm = mailboxFeature.mMailboxApiHandleMetaProvider.ARm(0);
                    MailboxFutureImpl mailboxFutureImplA04 = AbstractC62092re.A04(interfaceExecutorC879147rARm);
                    C18P.A1A(mailboxFutureImplA04, interfaceExecutorC879147rARm, new C59118TiV(7, jA0x, mailboxFeature, mailboxFutureImplA04), false);
                    this.A00 = 1;
                    objA02 = C2C2.A00(mailboxFutureImplA04, this);
                    if (objA02 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                Object obj6 = ((MailboxNullable) objA02).value;
                if (obj6 != null) {
                    Number number2 = (Number) obj6;
                    if (((ThreadKey) this.A03).A1L()) {
                        if (number2 != null) {
                            threadKeyA0N = ThreadKey.A0A(number2.longValue());
                            C24750yX.A0F(threadKeyA0N);
                            GC0.A00((Context) this.A02, (FbUserSession) this.A01, null, threadKeyA0N, ImmutableList.m410of(), AbstractC22352AkD.A0l(2L), null, "", this.A04, "open_pinned_message_deep_link").A02();
                        }
                    } else if (number2 != null) {
                        threadKeyA0N = ThreadKey.A0N(number2.longValue(), AbstractC76803hP.A01((FbUserSession) this.A01));
                        C24750yX.A0F(threadKeyA0N);
                        GC0.A00((Context) this.A02, (FbUserSession) this.A01, null, threadKeyA0N, ImmutableList.m410of(), AbstractC22352AkD.A0l(2L), null, "", this.A04, "open_pinned_message_deep_link").A02();
                    }
                }
                return C0Es.A00;
            case 14:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                ((C140926iV) C273418w.A0D(((C34054G2e) this.A03).A01)).A0M((Context) this.A02, AbstractC93734aB.A0F(this.A04), (FbUserSession) this.A01, "ForwardLimitDialogLauncher.showLimitDialog");
                return C0Es.A00;
            case 15:
                C0AY c0ay5 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    C0AX.A01(objA02);
                    ImagineEditRepository imagineEditRepository = (ImagineEditRepository) this.A03;
                    ImagineNetworkService imagineNetworkService = imagineEditRepository.A05;
                    ImagineGeneratedMedia imagineGeneratedMedia2 = (ImagineGeneratedMedia) this.A02;
                    ImagineGeneratedMedia imagineGeneratedMedia3 = (ImagineGeneratedMedia) this.A01;
                    ImageAspectRatio imageAspectRatio = imagineEditRepository.A04;
                    this.A00 = 1;
                    objA02 = imagineNetworkService.A07(imageAspectRatio, imagineGeneratedMedia2, imagineGeneratedMedia3, this);
                    if (objA02 == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                JGU jgu = (JGU) objA02;
                ImagineEditRepository imagineEditRepository2 = (ImagineEditRepository) this.A03;
                imagineEditRepository2.A02.A08("query_end");
                if (jgu instanceof C25860CHg) {
                    imagineEditRepository2.A0D(new C41762Jn7(null, (ImagineGeneratedMedia) ((C25860CHg) jgu).A00, (ImagineGeneratedMedia) this.A01, this.A04, true, true), null);
                } else {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    ImagineEditRepository.A02(imagineEditRepository2, (ImagineError) ((C39433Iox) jgu).A00);
                }
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                ImagineGenerationImageRepository imagineGenerationImageRepository = (ImagineGenerationImageRepository) this.A03;
                ImagineNetworkService imagineNetworkService2 = imagineGenerationImageRepository.A08;
                C40957JZm c40957JZm = (C40957JZm) this.A01;
                C43253Kbf c43253KbfA03 = imagineNetworkService2.A03(c40957JZm.A01, imagineGenerationImageRepository.A07, c40957JZm.A04, this.A04, c40957JZm.A03, 1, true);
                C43260Kbp c43260Kbp = new C43260Kbp(2, this.A02, imagineGenerationImageRepository, this.A01);
                this.A00 = 1;
                objCollect = c43253KbfA03.collect(c43260Kbp, this);
                if (objCollect == c0ay) {
                }
                return C0Es.A00;
            case 17:
                C0AY c0ay6 = C0AY.A02;
                int i17 = this.A00;
                if (i17 == 0) {
                    C0AX.A01(objA02);
                    c4d02 = (C4D0) this.A01;
                    Context context2 = (Context) this.A02;
                    String str24 = this.A04;
                    long jA08 = AbstractC08010Dg.A01.A08();
                    this.A01 = c4d02;
                    this.A00 = 1;
                    objA02 = AbstractC41987JtI.A02(context2, str24, this, C18O.A08(context2).heightPixels, jA08);
                    if (objA02 == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d02 = (C4D0) this.A01;
                    C0AX.A01(objA02);
                }
                Bitmap bitmap = (Bitmap) objA02;
                C37454Hqy c37454Hqy = (C37454Hqy) this.A03;
                if (bitmap != null && bitmap.getHeight() != 0) {
                    C03R c03rA0y = C18O.A0y(Integer.valueOf(bitmap.getWidth()), bitmap.getHeight());
                    c37454Hqy.A03.A0E(c03rA0y);
                    float fA04 = AbstractC22357AkI.A04(c03rA0y) / C18N.A00(c03rA0y.second);
                    C0WC c0wc10 = c37454Hqy.A0E;
                    do {
                        value2 = c0wc10.getValue();
                        C39513IqG c39513IqG = (C39513IqG) value2;
                        imagineGeneratedMedia = c39513IqG.A04;
                        str3 = c39513IqG.A05;
                        z = c39513IqG.A09;
                        z2 = c39513IqG.A08;
                        abstractC40109J0y = c39513IqG.A02;
                        interfaceC44169KsD = c39513IqG.A01;
                        interfaceC44170KsE = c39513IqG.A03;
                        z3 = c39513IqG.A07;
                        z4 = c39513IqG.A0A;
                        list = c39513IqG.A06;
                        C18P.A1K(abstractC40109J0y, interfaceC44169KsD);
                    } while (!c0wc10.AH4(value2, new C39513IqG(interfaceC44169KsD, abstractC40109J0y, interfaceC44170KsE, imagineGeneratedMedia, str3, list, fA04, z, z2, z3, z4)));
                }
                if (bitmap == null || (str = this.A04) == null || !URLUtil.isFileUrl(str) || ((C41740Jml) c37454Hqy.A03.A0B.getValue()).A00 > 0 || C37454Hqy.A07(c37454Hqy)) {
                    jt5 = c37454Hqy.A01;
                    if (jt5 != null) {
                        JT5.A00(jt5, AbstractC36434HSp.A00(324));
                    }
                    return C0Es.A00;
                }
                c122715q4A11 = AbstractC22356AkH.A11(new C43331KdY(c37454Hqy, bitmap, null, 29), c4d02);
                map = c37454Hqy.A08;
                map.put(str, c122715q4A11);
                return C0Es.A00;
            case 18:
                C0AY c0ay7 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA02);
                    c4d0 = (C4D0) this.A01;
                    Context context3 = (Context) this.A02;
                    String str25 = this.A04;
                    long jA082 = AbstractC08010Dg.A01.A08();
                    this.A01 = c4d0;
                    this.A00 = 1;
                    objA02 = AbstractC41987JtI.A02(context3, str25, this, C18O.A08(context3).heightPixels, jA082);
                    if (objA02 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d0 = (C4D0) this.A01;
                    C0AX.A01(objA02);
                }
                Bitmap bitmap2 = (Bitmap) objA02;
                C37451Hqs c37451Hqs = (C37451Hqs) this.A03;
                if (bitmap2 != null && bitmap2.getHeight() != 0) {
                    C03R c03rA0y2 = C18O.A0y(Integer.valueOf(bitmap2.getWidth()), bitmap2.getHeight());
                    c37451Hqs.A04.A0E(c03rA0y2);
                    float fA042 = AbstractC22357AkI.A04(c03rA0y2) / C18N.A00(c03rA0y2.second);
                    C0WC c0wc11 = c37451Hqs.A0C;
                    do {
                        value = c0wc11.getValue();
                    } while (!c0wc11.AH4(value, C41784JnU.A01(null, null, (C41784JnU) value, null, null, null, null, fA042, 2097135, false, false, false, false, false, false)));
                }
                if (bitmap2 == null || (str = this.A04) == null || !URLUtil.isFileUrl(str) || ((C41740Jml) c37451Hqs.A04.A0B.getValue()).A00 > 0 || C37451Hqs.A00(c37451Hqs)) {
                    jt5 = c37451Hqs.A02;
                    JT5.A00(jt5, AbstractC36434HSp.A00(324));
                    return C0Es.A00;
                }
                c122715q4A11 = AbstractC22356AkH.A11(new C43331KdY(c37451Hqs, bitmap2, null, 41), c4d0);
                map = c37451Hqs.A07;
                map.put(str, c122715q4A11);
                return C0Es.A00;
            case 19:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA02);
                Uri uri = (Uri) this.A03;
                String scheme = uri.getScheme();
                c0ay = null;
                if (scheme == null) {
                    String path = uri.getPath();
                    if (path != null) {
                        return AnonymousClass001.A0G(path);
                    }
                } else {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode == 3213448) {
                        str2 = "http";
                    } else if (iHashCode == 99617003) {
                        str2 = "https";
                    } else if (iHashCode == 951530617 && scheme.equals("content")) {
                        try {
                            fileALx = ((InterfaceC55875RrU) this.A01).ALx("imagine_video", ".mp4");
                        } catch (IOException e) {
                            C18960nH.A0H("VideoTrimmerUtil", "Failed to create temp file from content", e);
                            fileALx = null;
                        }
                        if (fileALx != null) {
                            try {
                                InputStream inputStreamOpenInputStream = ((Context) this.A02).getContentResolver().openInputStream(uri);
                                if (inputStreamOpenInputStream != null) {
                                    try {
                                        FileOutputStream fileOutputStream = new FileOutputStream(fileALx);
                                        try {
                                            AbstractC267816n.A00(inputStreamOpenInputStream, fileOutputStream);
                                            fileOutputStream.close();
                                            inputStreamOpenInputStream.close();
                                            return fileALx;
                                        } finally {
                                        }
                                    } finally {
                                    }
                                }
                                return fileALx;
                            } catch (FileNotFoundException e2) {
                                C18960nH.A0H("VideoTrimmerUtil", AnonymousClass001.A0Z(uri, "Failed to open input stream for URI: ", AnonymousClass001.A0k()), e2);
                                return null;
                            }
                        }
                    }
                    if (scheme.equals(str2)) {
                        try {
                            fileALx = ((InterfaceC55875RrU) this.A01).ALx("imagine_video", ".mp4");
                        } catch (IOException e3) {
                            C18960nH.A0H("VideoTrimmerUtil", "Failed to create temp file from http/s", e3);
                            fileALx = null;
                        }
                        if (fileALx != null) {
                            try {
                                URLConnection uRLConnectionOpenConnection = URI.create(this.A04).toURL().openConnection();
                                C0F9.A02(uRLConnectionOpenConnection, -730491319);
                                C0FV c0fvA00 = C0F9.A00(uRLConnectionOpenConnection, -1895863770);
                                try {
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(fileALx);
                                    try {
                                        C24750yX.A0F(c0fvA00);
                                        AbstractC267816n.A00(c0fvA00, fileOutputStream2);
                                        fileOutputStream2.close();
                                        c0fvA00.close();
                                        return fileALx;
                                    } finally {
                                        try {
                                            throw th;
                                        } finally {
                                        }
                                    }
                                } finally {
                                }
                            } catch (Exception e4) {
                                C18960nH.A0H("VideoTrimmerUtil", "Failed to download remote URL", e4);
                                return null;
                            }
                        }
                    }
                }
                return c0ay;
            case 20:
                C0AY c0ay8 = C0AY.A02;
                int i19 = this.A00;
                c0ay = null;
                try {
                    if (i19 == 0) {
                        C0AX.A01(objA02);
                        WriteSuggestionsRepository writeSuggestionsRepository2 = (WriteSuggestionsRepository) this.A03;
                        C42017Jtt.A02(writeSuggestionsRepository2.A03, "upload_begin");
                        Application application = writeSuggestionsRepository2.A00;
                        String str26 = this.A04;
                        this.A00 = 1;
                        objA02 = AbstractC41987JtI.A02(application, str26, this, C18O.A08(application).heightPixels, 100L);
                        if (objA02 == c0ay8) {
                            return c0ay8;
                        }
                    } else {
                        if (i19 != 1) {
                            if (i19 != 2) {
                                if (i19 != 3) {
                                    throw AnonymousClass001.A0N();
                                }
                                writeSuggestionsRepository = (WriteSuggestionsRepository) this.A01;
                                C0AX.A01(objA02);
                                C42017Jtt.A02(writeSuggestionsRepository.A03, AbstractC50862Ofx.A00(48));
                                return ((C53928Qj7) objA02).A05;
                            }
                            writeSuggestionsRepository = (WriteSuggestionsRepository) this.A01;
                            C0AX.A01(objA02);
                            this.A01 = writeSuggestionsRepository;
                            this.A00 = 3;
                            objA02 = ((C4BV) objA02).AAi(this);
                            if (objA02 == c0ay8) {
                                return c0ay8;
                            }
                            C42017Jtt.A02(writeSuggestionsRepository.A03, AbstractC50862Ofx.A00(48));
                            return ((C53928Qj7) objA02).A05;
                        }
                        C0AX.A01(objA02);
                    }
                    if (objA02 != null) {
                        writeSuggestionsRepository = (WriteSuggestionsRepository) this.A03;
                        C29049DmB c29049DmB = new C29049DmB(this.A02, (InterfaceC09350Kg) null, writeSuggestionsRepository, objA02, 43);
                        this.A01 = writeSuggestionsRepository;
                        this.A00 = 2;
                        objA02 = AbstractC42831uN.A00(this, c29049DmB);
                        if (objA02 == c0ay8) {
                            return c0ay8;
                        }
                        this.A01 = writeSuggestionsRepository;
                        this.A00 = 3;
                        objA02 = ((C4BV) objA02).AAi(this);
                        if (objA02 == c0ay8) {
                        }
                        C42017Jtt.A02(writeSuggestionsRepository.A03, AbstractC50862Ofx.A00(48));
                        return ((C53928Qj7) objA02).A05;
                    }
                    return c0ay;
                } catch (Exception unused) {
                    C42017Jtt.A02(writeSuggestionsRepository.A03, "upload_fail");
                    return null;
                }
            case 21:
                C0AY c0ay9 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C0AX.A01(objA02);
                    WriteWithAICreationViewModel writeWithAICreationViewModel = (WriteWithAICreationViewModel) this.A03;
                    boolean z9 = writeWithAICreationViewModel.A06.A0J;
                    String str27 = this.A04;
                    Object obj7 = this.A01;
                    if (z9) {
                        C39701ItT c39701ItT = (C39701ItT) this.A02;
                        this.A00 = 1;
                        objA01 = WriteWithAICreationViewModel.A02(c39701ItT, writeWithAICreationViewModel, (InterfaceC44627Kzl) obj7, str27, this);
                    } else {
                        C39701ItT c39701ItT2 = (C39701ItT) this.A02;
                        this.A00 = 2;
                        objA01 = WriteWithAICreationViewModel.A01(c39701ItT2, writeWithAICreationViewModel, (InterfaceC44627Kzl) obj7, str27, this);
                    }
                    if (objA01 == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i20 != 1 && i20 != 2) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                }
                WriteWithAICreationViewModel writeWithAICreationViewModel2 = (WriteWithAICreationViewModel) this.A03;
                writeWithAICreationViewModel2.A09.D60(writeWithAICreationViewModel2.A08());
                return C0Es.A00;
            default:
                objA00 = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA02);
                    return C0Es.A00;
                }
                C0AX.A01(objA02);
                C42036JuI c42036JuI = (C42036JuI) this.A03;
                EnumC680438g enumC680438g = (EnumC680438g) this.A02;
                C40944JYz c40944JYz = (C40944JYz) this.A01;
                String str28 = this.A04;
                this.A00 = 1;
                objEmit = C42036JuI.A00(c40944JYz, str28, this, enumC680438g, c42036JuI);
                if (objEmit == objA00) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29026Dlo(Object obj, Object obj2, Object obj3, String str, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f1446$t = i;
        this.A03 = obj;
        this.A01 = obj2;
        this.A02 = obj3;
        this.A04 = str;
    }
}
