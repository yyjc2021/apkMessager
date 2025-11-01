package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.acra.util.minidump.MinidumpReader;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.concurrent.kotlin.CompletableFutureExtensionsKt;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.data.viewdata.threadsettings.magicwords.MagicWordsViewData;
import com.facebook.messaging.encryptedbackups.infiniteretroactivebackups.setup.data.EbIrbBackupProgressApi;
import com.facebook.messaging.encryptedbackups.setting.viewdata.EncryptedBackupsSettingFragmentViewData;
import com.facebook.messaging.inbox.jewel.data.JewelDataProvider;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelClientNotificationGenerator;
import com.facebook.messaging.inbox.jewel.plugins.aggregatemessagerequest.clientnotificationgenerator.AggregateMessageRequestJewelGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelClientNotificationGenerator;
import com.facebook.messaging.inbox.jewel.plugins.mention.clientnotificationgenerator.MentionJewelGenerator;
import com.facebook.messaging.media.viewer.gridview.MediaGridViewFragment;
import com.facebook.messaging.modularsync.networkfetcher.MessengerMsysDbNetworkFetcher;
import com.facebook.messaging.modularsync.networkfetcher.MsysSnapshotWaiter;
import com.facebook.messaging.montage.composer.cutouts.stylepicker.stylegenerator.CutoutStyleGenerationManager;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModBackdropFragment;
import com.facebook.messaging.montage.composer.magicmod.fragment.MontageMagicModRestyleFragment;
import com.facebook.messaging.montage.composer.magicmod.viewmodel.MagicModBackdropFragmentViewModel;
import com.facebook.msys.mca.MailboxFutureImpl;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreSubscriptionServiceImpl;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.AmY */
/* loaded from: classes6.dex */
public final class C22494AmY extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f950$t;
    public int A00;
    public Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22494AmY(InterfaceC09350Kg interfaceC09350Kg) {
        super(2, interfaceC09350Kg);
        this.f950$t = 49;
    }

    public static Object A00(Object obj, C22494AmY c22494AmY) {
        C0AX.A01(obj);
        return c22494AmY.A01;
    }

    public static Object A01(Object obj, C22494AmY c22494AmY, InterfaceC12090Wz interfaceC12090Wz, int i) {
        C22412AlC c22412AlC = new C22412AlC(obj, i);
        c22494AmY.A00 = 1;
        return interfaceC12090Wz.collect(c22412AlC, c22494AmY);
    }

    @NeverInline
    public static void A02(Object obj, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C22494AmY(obj, null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        switch (this.f950$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                break;
            case 1:
                obj2 = this.A01;
                i = 1;
                break;
            case 2:
                obj2 = this.A01;
                i = 2;
                break;
            case 3:
                obj2 = this.A01;
                i = 3;
                break;
            case 4:
                obj2 = this.A01;
                i = 4;
                break;
            case 5:
                obj2 = this.A01;
                i = 5;
                break;
            case 6:
                obj2 = this.A01;
                i = 6;
                break;
            case 7:
                obj2 = this.A01;
                i = 7;
                break;
            case 8:
                obj2 = this.A01;
                i = 8;
                break;
            case 9:
                obj2 = this.A01;
                i = 9;
                break;
            case 10:
                obj2 = this.A01;
                i = 10;
                break;
            case 11:
                obj2 = this.A01;
                i = 11;
                break;
            case 12:
                obj2 = this.A01;
                i = 12;
                break;
            case 13:
                obj2 = this.A01;
                i = 13;
                break;
            case 14:
                obj2 = this.A01;
                i = 14;
                break;
            case 15:
                obj2 = this.A01;
                i = 15;
                break;
            case 16:
                obj2 = this.A01;
                i = 16;
                break;
            case 17:
                obj2 = this.A01;
                i = 17;
                break;
            case 18:
                obj2 = this.A01;
                i = 18;
                break;
            case 19:
                obj2 = this.A01;
                i = 19;
                break;
            case 20:
                obj2 = this.A01;
                i = 20;
                break;
            case 21:
                obj2 = this.A01;
                i = 21;
                break;
            case 22:
                obj2 = this.A01;
                i = 22;
                break;
            case 23:
                obj2 = this.A01;
                i = 23;
                break;
            case 24:
                obj2 = this.A01;
                i = 24;
                break;
            case 25:
                obj2 = this.A01;
                i = 25;
                break;
            case 26:
                obj2 = this.A01;
                i = 26;
                break;
            case 27:
                obj2 = this.A01;
                i = 27;
                break;
            case 28:
                obj2 = this.A01;
                i = 28;
                break;
            case 29:
                obj2 = this.A01;
                i = 29;
                break;
            case 30:
                obj2 = this.A01;
                i = 30;
                break;
            case 31:
                obj2 = this.A01;
                i = 31;
                break;
            case 32:
                obj2 = this.A01;
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj2 = this.A01;
                i = 33;
                break;
            case 34:
                obj2 = this.A01;
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj2 = this.A01;
                i = 35;
                break;
            case 36:
                obj2 = this.A01;
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj2 = this.A01;
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj2 = this.A01;
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj2 = this.A01;
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj2 = this.A01;
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj2 = this.A01;
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                obj2 = this.A01;
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj2 = this.A01;
                i = 43;
                break;
            case 44:
                obj2 = this.A01;
                i = 44;
                break;
            case 45:
                obj2 = this.A01;
                i = 45;
                break;
            case 46:
                obj2 = this.A01;
                i = 46;
                break;
            case 47:
                obj2 = this.A01;
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj2 = this.A01;
                i = 48;
                break;
            default:
                C22494AmY c22494AmY = new C22494AmY(interfaceC09350Kg);
                c22494AmY.A01 = obj;
                return c22494AmY;
        }
        return new C22494AmY(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C22494AmY) (1 - this.f950$t != 0 ? AbstractC22353AkE.A13(obj2, obj, this) : AbstractC22353AkE.A13(obj2, null, this))).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:736:0x0719, code lost:
    
        if (r0 == r3) goto L737;
     */
    /* JADX WARN: Removed duplicated region for block: B:609:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x03cc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:616:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:622:0x041b A[LOOP:2: B:620:0x0415->B:622:0x041b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:729:0x06fe A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:735:0x0717  */
    /* JADX WARN: Removed duplicated region for block: B:737:0x071b A[PHI: r3
      0x071b: PHI (r3v43 java.lang.Object) = (r3v13 java.lang.Object), (r3v44 java.lang.Object) binds: [B:728:0x06fc, B:736:0x0719] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:749:0x0753 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        C0AY c0ay;
        Object objEmit;
        C0AY c0ay2;
        Object objA00;
        MagicModBackdropFragmentViewModel magicModBackdropFragmentViewModel;
        String str;
        boolean z;
        MDCoreThreadMetadataSubscriptionImpl mDCoreThreadMetadataSubscriptionImplA00;
        Function0 function0;
        Object obj2;
        int i;
        Object objA0D;
        Integer num;
        Object objA002;
        Iterator itA10;
        C0WC c0wc;
        C23942BRt c23942BRtA00;
        Function2 c22684Apk;
        EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData;
        InterfaceC09350Kg interfaceC09350Kg;
        int i2;
        Object objA003;
        InterfaceC43091uq interfaceC43091uq;
        Object obj3;
        InterfaceC43091uq interfaceC43091uq2;
        Object obj4;
        switch (this.f950$t) {
            case 0:
                objA00 = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C26168CVq c26168CVq = ((C6L) A00(obj, this)).A02;
                if (c26168CVq != null) {
                    this.A00 = 1;
                    c26168CVq.A04 = String.valueOf(Math.random() * ((int) Math.pow(10.0d, 7.0d)));
                    C22I c22iA04 = TUy.A04((TUy) C273418w.A0D(c26168CVq.A03), CL3.A05, c26168CVq.A04, AbstractC22361AkM.A0s(c26168CVq.A02));
                    try {
                        c22iA04.A01.await();
                    } catch (InterruptedException unused) {
                    }
                    SkN skN = (SkN) c22iA04.A00;
                    if (skN == null || !C18O.A1Y(skN.A01, true)) {
                        interfaceC43091uq2 = c26168CVq.A05;
                        obj4 = C27735D1w.A00;
                    } else {
                        interfaceC43091uq2 = c26168CVq.A05;
                        obj4 = C27736D1x.A00;
                    }
                    objA003 = interfaceC43091uq2.Cuo(obj4, this);
                    if (objA003 != objA00) {
                        objA003 = C0Es.A00;
                        break;
                    }
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((AbstractC25831CFz) A00(obj, this)).A1d();
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                if (this.A00 == 0) {
                    TUy tUy = (TUy) C273418w.A0D(((C26168CVq) A00(obj, this)).A03);
                    C26168CVq c26168CVq2 = (C26168CVq) this.A01;
                    C22I c22iA042 = TUy.A04(tUy, CL3.A05, c26168CVq2.A04, AbstractC22361AkM.A0s(c26168CVq2.A02));
                    try {
                        c22iA042.A01.await();
                    } catch (InterruptedException unused2) {
                    }
                    SkN skN2 = (SkN) c22iA042.A00;
                    if (skN2 == null || !C18O.A1Y(skN2.A01, true)) {
                        interfaceC43091uq = ((C26168CVq) this.A01).A05;
                        obj3 = C27735D1w.A00;
                        this.A00 = 2;
                    } else {
                        interfaceC43091uq = ((C26168CVq) this.A01).A05;
                        obj3 = C27736D1x.A00;
                        this.A00 = 1;
                    }
                    objEmit = interfaceC43091uq.Cuo(obj3, this);
                    if (objEmit == c0ay) {
                        return c0ay;
                    }
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case 3:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A01(this.A01, this, AbstractC22361AkM.A0v(((CXh) A00(obj, this)).A09), 101) == c0ay3) {
                    return c0ay3;
                }
                throw AbstractC22352AkD.A0t();
            case 4:
                objA00 = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                encryptedBackupsSettingFragmentViewData = ((C25714C6l) A00(obj, this)).A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    this.A00 = 1;
                    interfaceC09350Kg = null;
                    i2 = 41;
                    c22684Apk = new C22561Ang(encryptedBackupsSettingFragmentViewData, interfaceC09350Kg, i2);
                    objA003 = AbstractC42831uN.A00(this, c22684Apk);
                    if (objA003 != objA00) {
                    }
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 5:
            case 6:
                objA00 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                encryptedBackupsSettingFragmentViewData = ((C25714C6l) A00(obj, this)).A03;
                if (encryptedBackupsSettingFragmentViewData != null) {
                    this.A00 = 1;
                    interfaceC09350Kg = null;
                    i2 = 40;
                    c22684Apk = new C22561Ang(encryptedBackupsSettingFragmentViewData, interfaceC09350Kg, i2);
                    objA003 = AbstractC42831uN.A00(this, c22684Apk);
                    if (objA003 != objA00) {
                    }
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 7:
            case 8:
                objA00 = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C25714C6l c25714C6l = (C25714C6l) A00(obj, this);
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData2 = c25714C6l.A03;
                if (encryptedBackupsSettingFragmentViewData2 != null) {
                    C27643CzE c27643CzE = c25714C6l.A01;
                    if (c27643CzE == null) {
                        C24750yX.A0O("settingFlowLogger");
                        throw C0RU.createAndThrow();
                    }
                    this.A00 = 1;
                    c22684Apk = new C22561Ang(c27643CzE, encryptedBackupsSettingFragmentViewData2, null, 39);
                    objA003 = AbstractC42831uN.A00(this, c22684Apk);
                    if (objA003 != objA00) {
                    }
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 9:
                objA00 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                EncryptedBackupsSettingFragmentViewData encryptedBackupsSettingFragmentViewData3 = ((C25714C6l) A00(obj, this)).A03;
                if (encryptedBackupsSettingFragmentViewData3 != null) {
                    this.A00 = 1;
                    c22684Apk = new C22684Apk(encryptedBackupsSettingFragmentViewData3, null);
                    objA003 = AbstractC42831uN.A00(this, c22684Apk);
                    if (objA003 != objA00) {
                    }
                }
                AbstractC22352AkD.A11();
                throw C0RU.createAndThrow();
            case 10:
                C0AY c0ay4 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C6G c6g = (C6G) A00(obj, this);
                    C23078Awj c23078Awj = c6g.A01;
                    if (c23078Awj != null) {
                        DGL.A00(c6g, c23078Awj.A00, E3Y.A00(c6g, 46), 80);
                        C23078Awj c23078Awj2 = ((C6G) this.A01).A01;
                        if (c23078Awj2 != null) {
                            if (A01(this.A01, this, ((EbIrbBackupProgressApi) C273418w.A0D(c23078Awj2.A02)).A01, 102) == c0ay4) {
                                return c0ay4;
                            }
                        }
                    }
                    C24750yX.A0O("viewModel");
                    throw C0RU.createAndThrow();
                }
                if (i9 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                throw AbstractC22352AkD.A0t();
            case 11:
                C0AY c0ay5 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    Object objA0x = AbstractC22358AkJ.A0x(AbstractC22361AkM.A0v(((EncryptedBackupsSettingFragmentViewData) A00(obj, this)).A0G));
                    C21n c21n = C21n.A06;
                    c0wc = ((EncryptedBackupsSettingFragmentViewData) this.A01).A0Q;
                    if (objA0x == c21n) {
                        c23942BRtA00 = null;
                        c0wc.D60(c23942BRtA00);
                        return C0Es.A00;
                    }
                    c0wc.D60(C23942BRt.A04);
                    C22B c22b = AbstractC22358AkJ.A0M(((EncryptedBackupsSettingFragmentViewData) this.A01).A06).A00;
                    C22I c22iA00 = C22I.A00();
                    if (c22b.A03.A00()) {
                        C22C c22c = c22b.A04;
                        C22463Am3 c22463Am3 = new C22463Am3(c22b, c22iA00, 0);
                        InterfaceExecutorC879147r interfaceExecutorC879147rA0I = C18O.A0I(c22c);
                        MailboxFutureImpl mailboxFutureImplA06 = AbstractC62092re.A06(interfaceExecutorC879147rA0I, c22463Am3);
                        C18P.A19(mailboxFutureImplA06, interfaceExecutorC879147rA0I, C22463Am3.A00(c22c, mailboxFutureImplA06, 18));
                    } else {
                        C22B.A04(c22iA00);
                    }
                    this.A00 = 1;
                    obj = CompletableFutureExtensionsKt.A01(c22iA00, this);
                    if (obj == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                CP8 cp8 = (CP8) obj;
                c23942BRtA00 = cp8 instanceof C93844aN ? EncryptedBackupsSettingFragmentViewData.A00((C26210CYr) ((C93844aN) cp8).A00, (EncryptedBackupsSettingFragmentViewData) this.A01) : C23942BRt.A03;
                c0wc = ((EncryptedBackupsSettingFragmentViewData) this.A01).A0Q;
                c0wc.D60(c23942BRtA00);
                return C0Es.A00;
            case 12:
                C0AY c0ay6 = C0AY.A02;
                int i11 = this.A00;
                if (i11 == 0) {
                    C0AX.A01(obj);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 1500L) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                AbstractC42681u7.A02(null, null, new C22438Alc(this.A01, null, 17, true), AbstractC93754aD.A10(), 3);
                return C0Es.A00;
            case 13:
                C0AY c0ay7 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A01(this.A01, this, AbstractC22361AkM.A0v(((EncryptedBackupsSettingFragmentViewData) A00(obj, this)).A0G), EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) == c0ay7) {
                    return c0ay7;
                }
                throw AbstractC22352AkD.A0t();
            case 14:
            case 18:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                function0 = (Function0) A00(obj, this);
                function0.invoke();
                return C0Es.A00;
            case 15:
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((InterfaceC30154EAo) A00(obj, this)).CSY();
                return C0Es.A00;
            case 17:
            case 19:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((InterfaceC30164EAy) A00(obj, this)).CSY();
                return C0Es.A00;
            case 20:
                Object obj5 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    Object objA004 = A00(obj, this);
                    C122675pz c122675pz = new C122675pz(C0RG.A01);
                    this.A00 = 1;
                    Object objA005 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22561Ang(c122675pz, objA004, null, 42));
                    if (objA005 != obj5) {
                        objA005 = C0Es.A00;
                    }
                    if (objA005 == obj5) {
                        return obj5;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                List<C5qI> list = (List) JewelDataProvider.A01((JewelDataProvider) this.A01).A03.getValue();
                JewelDataProvider jewelDataProvider = (JewelDataProvider) this.A01;
                C5qI c5qI = (C5qI) AbstractC12100Xa.A0X(list);
                jewelDataProvider.A01 = new Long(c5qI != null ? c5qI.A06 : 0L);
                JewelDataProvider jewelDataProvider2 = (JewelDataProvider) this.A01;
                Set set = jewelDataProvider2.A0J;
                set.clear();
                jewelDataProvider2.A00 = 0;
                for (C5qI c5qI2 : list) {
                    if (c5qI2.A01 == 0) {
                        if (C24750yX.areEqual(c5qI2.A04, "messenger_jewel_security_alert")) {
                            jewelDataProvider2.A00++;
                        } else {
                            set.add(c5qI2.A0A);
                        }
                    }
                }
                JewelDataProvider.A06(jewelDataProvider2);
                return C0Es.A00;
            case 21:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C81143pl c81143pl = (C81143pl) A00(obj, this);
                InterfaceC17500kW interfaceC17500kW = c81143pl.A08;
                C22412AlC c22412AlCA00 = C22412AlC.A00(c81143pl, 105);
                this.A00 = 1;
                objEmit = interfaceC17500kW.collect(c22412AlCA00, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0BC c0bcA01 = C29057DmO.A01(this.A01, ((C23148Ay0) ((B4V) A00(obj, this)).A0K.getValue()).A0A, ((C23148Ay0) ((B4V) this.A01).A0K.getValue()).A0B, 9);
                this.A00 = 1;
                objEmit = C0B1.A01(this, c0bcA01);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 23:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(obj, this);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C22494AmY c22494AmY = new C22494AmY(fragment, null, 22);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22494AmY, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                AggregateMessageRequestJewelGenerator aggregateMessageRequestJewelGenerator = (AggregateMessageRequestJewelGenerator) C273418w.A0D(((AggregateMessageRequestJewelClientNotificationGenerator) A00(obj, this)).A01);
                FbUserSession fbUserSession = ((AggregateMessageRequestJewelClientNotificationGenerator) this.A01).A00;
                this.A00 = 1;
                objEmit = aggregateMessageRequestJewelGenerator.A00(fbUserSession, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MentionJewelGenerator mentionJewelGenerator = (MentionJewelGenerator) ((MentionJewelClientNotificationGenerator) A00(obj, this)).A02.getValue();
                this.A00 = 1;
                objEmit = mentionJewelGenerator.A01(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 26:
                obj2 = C0AY.A02;
                int i19 = this.A00;
                i = 1;
                if (i19 == 0) {
                    objA0D = C273418w.A0D(((C23148Ay0) A00(obj, this)).A01);
                    num = C0RG.A01;
                    C122675pz c122675pz2 = new C122675pz(num);
                    this.A00 = i;
                    objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22561Ang(c122675pz2, objA0D, null, 42));
                    if (objA002 != obj2) {
                        objA002 = C0Es.A00;
                    }
                    if (objA002 == obj2) {
                        return obj2;
                    }
                    JewelDataProvider jewelDataProvider3 = (JewelDataProvider) C273418w.A0D(((C23148Ay0) this.A01).A01);
                    AnonymousClass533 anonymousClass533A01 = JewelDataProvider.A01(jewelDataProvider3);
                    FbUserSession fbUserSession2 = jewelDataProvider3.A09;
                    List list2 = (List) anonymousClass533A01.A04.getValue();
                    ArrayList arrayListA0t = AnonymousClass001.A0t();
                    while (r3.hasNext()) {
                    }
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    while (r2.hasNext()) {
                    }
                    itA10 = AnonymousClass001.A10(linkedHashMapA10);
                    while (itA10.hasNext()) {
                    }
                    return C0Es.A00;
                }
                if (i19 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                JewelDataProvider jewelDataProvider32 = (JewelDataProvider) C273418w.A0D(((C23148Ay0) this.A01).A01);
                AnonymousClass533 anonymousClass533A012 = JewelDataProvider.A01(jewelDataProvider32);
                FbUserSession fbUserSession22 = jewelDataProvider32.A09;
                List list22 = (List) anonymousClass533A012.A04.getValue();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                for (Object obj6 : list22) {
                    if (D41.A00.A00((C5qI) obj6) == EnumC25962CLi.A03) {
                        arrayListA0t2.add(obj6);
                    }
                }
                LinkedHashMap linkedHashMapA102 = C18N.A10();
                for (Object obj7 : arrayListA0t2) {
                    ((List) AbstractC22361AkM.A0n(((C5qI) obj7).A07, linkedHashMapA102)).add(obj7);
                }
                itA10 = AnonymousClass001.A10(linkedHashMapA102);
                while (itA10.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA10);
                    EnumC122785qF enumC122785qF = (EnumC122785qF) entryA13.getKey();
                    List list3 = (List) entryA13.getValue();
                    if (!list3.isEmpty()) {
                        JewelDataProvider.A00(jewelDataProvider32, enumC122785qF).BiK(jewelDataProvider32.A08, fbUserSession22, list3);
                    }
                }
                return C0Es.A00;
            case 27:
                obj2 = C0AY.A02;
                int i20 = this.A00;
                i = 1;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    JewelDataProvider jewelDataProvider322 = (JewelDataProvider) C273418w.A0D(((C23148Ay0) this.A01).A01);
                    AnonymousClass533 anonymousClass533A0122 = JewelDataProvider.A01(jewelDataProvider322);
                    FbUserSession fbUserSession222 = jewelDataProvider322.A09;
                    List list222 = (List) anonymousClass533A0122.A04.getValue();
                    ArrayList arrayListA0t22 = AnonymousClass001.A0t();
                    while (r3.hasNext()) {
                    }
                    LinkedHashMap linkedHashMapA1022 = C18N.A10();
                    while (r2.hasNext()) {
                    }
                    itA10 = AnonymousClass001.A10(linkedHashMapA1022);
                    while (itA10.hasNext()) {
                    }
                    return C0Es.A00;
                }
                objA0D = C273418w.A0D(((C23148Ay0) A00(obj, this)).A01);
                num = C0RG.A0C;
                C122675pz c122675pz22 = new C122675pz(num);
                this.A00 = i;
                objA002 = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22561Ang(c122675pz22, objA0D, null, 42));
                if (objA002 != obj2) {
                }
                if (objA002 == obj2) {
                }
                JewelDataProvider jewelDataProvider3222 = (JewelDataProvider) C273418w.A0D(((C23148Ay0) this.A01).A01);
                AnonymousClass533 anonymousClass533A01222 = JewelDataProvider.A01(jewelDataProvider3222);
                FbUserSession fbUserSession2222 = jewelDataProvider3222.A09;
                List list2222 = (List) anonymousClass533A01222.A04.getValue();
                ArrayList arrayListA0t222 = AnonymousClass001.A0t();
                while (r3.hasNext()) {
                }
                LinkedHashMap linkedHashMapA10222 = C18N.A10();
                while (r2.hasNext()) {
                }
                itA10 = AnonymousClass001.A10(linkedHashMapA10222);
                while (itA10.hasNext()) {
                }
                return C0Es.A00;
            case 28:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                if (((CV4) A00(obj, this)).A05 == null) {
                    N26 n26 = new N26(new NtV(C18P.A0K()));
                    n26.A01();
                    ((CV4) this.A01).A05 = n26;
                }
                return C0Es.A00;
            case 29:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA006 = A00(obj, this);
                this.A00 = 1;
                objEmit = AbstractC42681u7.A00(this, AbstractC22353AkE.A14(), new C22494AmY(objA006, null, 28));
                if (objEmit != c0ay) {
                    objEmit = C0Es.A00;
                }
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C30034E5x c30034E5x = (C30034E5x) A00(obj, this);
                Context contextRequireContext = c30034E5x.requireContext();
                EnumC1081956b enumC1081956b = EnumC1081956b.A09;
                c30034E5x.A03 = (List) AbstractC47460MiU.A00(contextRequireContext, "fx_msgr_android_linking_native_auth_token_verification", "lite_content_provider", C18N.A13(enumC1081956b), C18N.A13(EnumC1082056c.A02)).get();
                C30034E5x c30034E5x2 = (C30034E5x) this.A01;
                c30034E5x2.A05 = (List) AbstractC47460MiU.A00(c30034E5x2.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "lite_content_provider", C18N.A13(enumC1081956b), C18N.A13(EnumC1082056c.A05)).get();
                C30034E5x c30034E5x3 = (C30034E5x) this.A01;
                c30034E5x3.A04 = (List) AbstractC47460MiU.A00(c30034E5x3.requireContext(), "fx_msgr_android_linking_native_auth_token_verification", "lite_content_provider", C18N.A13(enumC1081956b), C18N.A13(EnumC1082056c.A04)).get();
                return C0Es.A00;
            case 31:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MagicWordsViewData magicWordsViewData = (MagicWordsViewData) A00(obj, this);
                this.A00 = 1;
                objEmit = magicWordsViewData.A02(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay8 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A01(this.A01, this, ((C26144CTz) ((MediaGridViewFragment) A00(obj, this)).A0L.getValue()).A03, 106) == c0ay8) {
                    return c0ay8;
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(obj, this);
                Lifecycle.State state2 = Lifecycle.State.STARTED;
                C22494AmY c22494AmY2 = new C22494AmY(fragment2, null, 32);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment2, state2, c22494AmY2, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay9 = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A01(this.A01, this, ((C23125Axc) ((C23376B5x) A00(obj, this)).A06.getValue()).A06, 107) == c0ay9) {
                    return c0ay9;
                }
                throw AbstractC22352AkD.A0t();
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay10 = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                } else if (A01(this.A01, this, ((C23125Axc) ((C23376B5x) A00(obj, this)).A06.getValue()).A05, MinidumpReader.MODULE_FULL_SIZE) == c0ay10) {
                    return c0ay10;
                }
                throw AbstractC22352AkD.A0t();
            case 36:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A00(obj, this);
                Lifecycle.State state3 = Lifecycle.State.CREATED;
                C22380Akg c22380Akg = new C22380Akg(fragment3, null, 3);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment3, state3, c22380Akg, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                MsysSnapshotWaiter msysSnapshotWaiter = ((MessengerMsysDbNetworkFetcher) A00(obj, this)).A02;
                this.A00 = 1;
                objEmit = msysSnapshotWaiter.A00(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay2 = C0AY.A02;
                int i29 = this.A00;
                if (i29 != 0) {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                C4BV c4bv = (C4BV) A00(obj, this);
                this.A00 = 1;
                objA00 = c4bv.AAi(this);
                return objA00 != c0ay2 ? c0ay2 : objA00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Function1 function1 = (Function1) A00(obj, this);
                this.A00 = 1;
                objEmit = function1.invoke(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C27338Csx c27338Csx = (C27338Csx) A00(obj, this);
                MDCoreSubscriptionServiceImpl mDCoreSubscriptionServiceImpl = c27338Csx.A03;
                if (mDCoreSubscriptionServiceImpl != null) {
                    String str2 = c27338Csx.A01.dbName;
                    C24750yX.A0B(str2);
                    String strA0n = AbstractC93744aC.A0n(((C27338Csx) this.A01).A02);
                    C27338Csx c27338Csx2 = (C27338Csx) this.A01;
                    mDCoreThreadMetadataSubscriptionImplA00 = mDCoreSubscriptionServiceImpl.A00(new C27454CvN(c27338Csx2), str2, strA0n, c27338Csx2.A05);
                } else {
                    mDCoreThreadMetadataSubscriptionImplA00 = null;
                }
                c27338Csx.A00 = mDCoreThreadMetadataSubscriptionImplA00;
                C27338Csx c27338Csx3 = (C27338Csx) this.A01;
                if (c27338Csx3.A00 == null) {
                    function0 = c27338Csx3.A04;
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C18A c18a = new C18A((InterfaceC17500kW) ((MagicModBackdropFragmentViewModel) ((MontageMagicModBackdropFragment) A00(obj, this)).A0A.getValue()).A0M, 4);
                C22412AlC c22412AlCA002 = C22412AlC.A00(this.A01, 111);
                this.A00 = 1;
                objEmit = c18a.collect(c22412AlCA002, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c0ay = C0AY.A02;
                int i32 = this.A00;
                if (i32 != 0) {
                    if (i32 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment4 = (Fragment) A00(obj, this);
                Lifecycle.State state4 = Lifecycle.State.CREATED;
                C22380Akg c22380Akg2 = new C22380Akg(fragment4, null, 7);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment4, state4, c22380Akg2, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i33 = this.A00;
                if (i33 != 0) {
                    if (i33 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C18A c18a2 = new C18A((InterfaceC17500kW) ((C23104AxB) ((MontageMagicModRestyleFragment) A00(obj, this)).A06.getValue()).A0B, 4);
                C22412AlC c22412AlCA003 = C22412AlC.A00(this.A01, 112);
                this.A00 = 1;
                objEmit = c18a2.collect(c22412AlCA003, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                int i34 = this.A00;
                if (i34 != 0) {
                    if (i34 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment5 = (Fragment) A00(obj, this);
                Lifecycle.State state5 = Lifecycle.State.CREATED;
                C22380Akg c22380Akg3 = new C22380Akg(fragment5, null, 8);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment5, state5, c22380Akg3, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 45:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) A00(obj, this);
                str = null;
                z = true;
                MagicModBackdropFragmentViewModel.A04(magicModBackdropFragmentViewModel, str, z);
                return C0Es.A00;
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                magicModBackdropFragmentViewModel = (MagicModBackdropFragmentViewModel) A00(obj, this);
                str = null;
                z = false;
                MagicModBackdropFragmentViewModel.A04(magicModBackdropFragmentViewModel, str, z);
                return C0Es.A00;
            case 47:
                c0ay2 = C0AY.A02;
                int i35 = this.A00;
                if (i35 != 0) {
                    if (i35 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return obj;
                }
                CutoutStyleGenerationManager cutoutStyleGenerationManager = ((MagicModBackdropFragmentViewModel) A00(obj, this)).A0F;
                this.A00 = 1;
                objA00 = cutoutStyleGenerationManager.A00(this);
                if (objA00 != c0ay2) {
                }
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C23104AxB.A01((C23104AxB) A00(obj, this), null);
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i36 = this.A00;
                if (i36 != 0) {
                    if (i36 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) A00(obj, this);
                C4W c4w = new C4W(null);
                this.A00 = 1;
                objEmit = interfaceC17470kT.emit(c4w, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22494AmY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f950$t = i;
        this.A01 = obj;
    }
}
