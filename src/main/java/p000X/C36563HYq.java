package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.presence.note.music.musicpicker.model.MusicData;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.facebook.wearable.common.comms.rtc.hera.video.util.SurfaceI420Renderer;
import com.facebook.xapp.messaging.generatedsticker.fragment.GeneratedStickersSearchFragment;
import com.facebook.xapp.messaging.reactions.customreactions.data.ReactionsRepository;
import com.facebook.xapp.messaging.reactions.model.ReactionSet;
import com.facebook.xapp.messaging.threadview.renderer.xma.customtemplate.music.repository.MusicSongDetailsRepositoryImpl;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableKt$animateTo$2;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.compose.material3.bottomsheet.SheetState$animateTo$2;
import dalvik.annotation.optimization.NeverInline;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.ArrayList;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RejectedExecutionException;
import javax.crypto.NoSuchPaddingException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.HYq */
/* loaded from: classes8.dex */
public final class C36563HYq extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2152$t;
    public int A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36563HYq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2152$t = i;
        this.A01 = obj;
    }

    public static Object A00(Object obj, C36563HYq c36563HYq) {
        C0AX.A01(obj);
        return c36563HYq.A01;
    }

    public static void A01(Object obj, int i) {
        AbstractC102924rJ.A00(C0AR.A00, new C36563HYq(obj, null, i));
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        int i;
        int i2 = this.f2152$t;
        Object obj2 = this.A01;
        switch (i2) {
            case 0:
                i = 0;
                break;
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 3;
                break;
            case 4:
                i = 4;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 6;
                break;
            case 7:
                i = 7;
                break;
            case 8:
                i = 8;
                break;
            case 9:
                i = 9;
                break;
            case 10:
                i = 10;
                break;
            case 11:
                i = 11;
                break;
            case 12:
                i = 12;
                break;
            case 13:
                i = 13;
                break;
            case 14:
                i = 14;
                break;
            case 15:
                i = 15;
                break;
            case 16:
                i = 16;
                break;
            case 17:
                i = 17;
                break;
            case 18:
                i = 18;
                break;
            case 19:
                i = 19;
                break;
            case 20:
                i = 20;
                break;
            case 21:
                i = 21;
                break;
            case 22:
                i = 22;
                break;
            case 23:
                i = 23;
                break;
            case 24:
                i = 24;
                break;
            case 25:
                i = 25;
                break;
            case 26:
                i = 26;
                break;
            case 27:
                i = 27;
                break;
            case 28:
                i = 28;
                break;
            case 29:
                i = 29;
                break;
            case 30:
                i = 30;
                break;
            case 31:
                i = 31;
                break;
            case 32:
                i = 32;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                i = 33;
                break;
            case 34:
                i = 34;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                i = 35;
                break;
            case 36:
                i = 36;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                i = 37;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                i = 38;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                i = 39;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                i = 40;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                i = 41;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                i = 42;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                i = 43;
                break;
            case 44:
                i = 44;
                break;
            case 45:
                i = 45;
                break;
            case 46:
                i = 46;
                break;
            case 47:
                i = 47;
                break;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                i = 48;
                break;
            default:
                i = 49;
                break;
        }
        return new C36563HYq(obj2, interfaceC09350Kg, i);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36563HYq) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:371:0x009c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:589:0x0592 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException {
        Object objA00;
        C0AY c0ay;
        Object objEmit;
        JYC jyc;
        C2JG c2jg;
        Object objA0g;
        C0AY c0ay2;
        int i;
        long j;
        switch (this.f2152$t) {
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C41998JtT c41998JtT = (C41998JtT) A00(obj, this);
                C41998JtT.A00(c41998JtT).A04(c41998JtT.A00, c41998JtT.A0I);
                return C0Es.A00;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                if (i2 == 0) {
                    long j2 = ((C52794PtU) A00(obj, this)).A00;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, j2) == c0ay3) {
                        return c0ay3;
                    }
                } else {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                C52794PtU c52794PtU = (C52794PtU) this.A01;
                EnumC52199Pfh enumC52199Pfh = EnumC52199Pfh.A07;
                if (c52794PtU.A02 != EnumC52199Pfh.A05) {
                    c52794PtU.A03.A03(enumC52199Pfh);
                    c52794PtU.A02 = enumC52199Pfh;
                }
                return C0Es.A00;
            case 6:
                c0ay = C0AY.A02;
                int i3 = this.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                IRawVideoSource iRawVideoSource = (IRawVideoSource) A00(obj, this);
                this.A00 = 1;
                objEmit = iRawVideoSource.release(this);
                if (objEmit == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 7:
                c0ay = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                IRawVideoSource iRawVideoSource2 = (IRawVideoSource) A00(obj, this);
                this.A00 = 1;
                objEmit = iRawVideoSource2.start(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 8:
                c0ay = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                IRawVideoSource iRawVideoSource3 = (IRawVideoSource) A00(obj, this);
                this.A00 = 1;
                objEmit = iRawVideoSource3.stop(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 9:
                c0ay = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                RawVideoFrameDistributor rawVideoFrameDistributor = ((SurfaceI420Renderer) A00(obj, this)).frameDistributor;
                this.A00 = 1;
                objEmit = rawVideoFrameDistributor.release(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                RawVideoFrameDistributor rawVideoFrameDistributor2 = ((SurfaceI420Renderer) A00(obj, this)).frameDistributor;
                this.A00 = 1;
                objEmit = rawVideoFrameDistributor2.start(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                RawVideoFrameDistributor rawVideoFrameDistributor3 = ((SurfaceI420Renderer) A00(obj, this)).frameDistributor;
                this.A00 = 1;
                objEmit = rawVideoFrameDistributor3.stop(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 12:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                try {
                    ((Runnable) this.A01).run();
                } catch (RejectedExecutionException e) {
                    C18960nH.A0J("DispatcherThreadPool", "Rejected execution", e);
                }
                return C0Es.A00;
            case 13:
            case 14:
            case 15:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((FutureTask) A00(obj, this)).run();
                return C0Es.A00;
            case 16:
                c0ay = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C144526oy c144526oy = (C144526oy) A00(obj, this);
                InterfaceC17500kW interfaceC17500kW = ((C200539es) C18N.A0q(c144526oy.A0E)).A04;
                C22418AlI c22418AlI = new C22418AlI(c144526oy, 39);
                this.A00 = 1;
                objEmit = interfaceC17500kW.collect(c22418AlI, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C5O0 c5o0 = (C5O0) A00(obj, this);
                C5O0.A00(c5o0, "AdaptableFlow_onStart", new C187248rS(c5o0, 19));
                return C0Es.A00;
            case 18:
                C0AY c0ay4 = C0AY.A02;
                int i10 = this.A00;
                if (i10 == 0) {
                    GeneratedStickersSearchFragment generatedStickersSearchFragment = (GeneratedStickersSearchFragment) A00(obj, this);
                    C27615Cyf c27615Cyf = generatedStickersSearchFragment.A05;
                    if (c27615Cyf == null) {
                        C24750yX.A0O("viewData");
                        throw C0RU.createAndThrow();
                    }
                    C0WF c0wf = c27615Cyf.A09;
                    C22418AlI c22418AlI2 = new C22418AlI(generatedStickersSearchFragment, 42);
                    this.A00 = 1;
                    if (c0wf.collect(c22418AlI2, this) == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 19:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment = (Fragment) A00(obj, this);
                Lifecycle.State state = Lifecycle.State.CREATED;
                C22416AlG c22416AlG = new C22416AlG(fragment, null, 49);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(fragment, state, c22416AlG, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 20:
                c0ay2 = C0AY.A02;
                int i12 = this.A00;
                i = 1;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    c2jg = (C2JG) this.A01;
                    objA0g = C18N.A0g();
                    c2jg.A03(objA0g);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                this.A00 = i;
                j = 2000;
                if (AbstractC43451vZ.A01(this, j) == c0ay2) {
                    return c0ay2;
                }
                c2jg = (C2JG) this.A01;
                objA0g = C18N.A0g();
                c2jg.A03(objA0g);
                return C0Es.A00;
            case 21:
                c0ay2 = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    c2jg = (C2JG) this.A01;
                    objA0g = C18N.A0g();
                    c2jg.A03(objA0g);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, 400L) == c0ay2) {
                    return c0ay2;
                }
                AbstractC22352AkD.A1T(this.A01);
                this.A00 = 2;
                j = 500;
                if (AbstractC43451vZ.A01(this, j) == c0ay2) {
                }
                c2jg = (C2JG) this.A01;
                objA0g = C18N.A0g();
                c2jg.A03(objA0g);
                return C0Es.A00;
            case 22:
                c0ay2 = C0AY.A02;
                int i14 = this.A00;
                i = 1;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    c2jg = (C2JG) this.A01;
                    objA0g = C18N.A0g();
                    c2jg.A03(objA0g);
                    return C0Es.A00;
                }
                AbstractC22352AkD.A1T(A00(obj, this));
                this.A00 = i;
                j = 2000;
                if (AbstractC43451vZ.A01(this, j) == c0ay2) {
                }
                c2jg = (C2JG) this.A01;
                objA0g = C18N.A0g();
                c2jg.A03(objA0g);
                return C0Es.A00;
            case 23:
                C0AY c0ay5 = C0AY.A02;
                int i15 = this.A00;
                if (i15 == 0) {
                    ((C2JG) A00(obj, this)).A03(EnumC39777Iuk.A02);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 2000L) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i15 != 1) {
                        C0AX.A01(obj);
                        c2jg = (C2JG) this.A01;
                        objA0g = EnumC39777Iuk.A04;
                        c2jg.A03(objA0g);
                        return C0Es.A00;
                    }
                    C0AX.A01(obj);
                }
                ((C2JG) this.A01).A03(EnumC39777Iuk.A03);
                this.A00 = 2;
                if (AbstractC43451vZ.A01(this, 2000L) == c0ay5) {
                    return c0ay5;
                }
                c2jg = (C2JG) this.A01;
                objA0g = EnumC39777Iuk.A04;
                c2jg.A03(objA0g);
                return C0Es.A00;
            case 24:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                CXW cxw = (CXW) A00(obj, this);
                this.A00 = 1;
                objEmit = cxw.A00(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 25:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ReactionsRepository reactionsRepository = ((C23132Axj) A00(obj, this)).A00;
                C0WC c0wc = reactionsRepository.A08;
                ArrayList arrayListA0z = AbstractC36438HSt.A0z(c0wc);
                if (arrayListA0z.size() <= reactionsRepository.A06.size() && (arrayListA0z.size() != reactionsRepository.A06.size() || ((ReactionSet) AbstractC12100Xa.A0W(arrayListA0z)).A03.A01.size() != ((ReactionSet) AbstractC12100Xa.A0W(reactionsRepository.A06)).A03.A01.size())) {
                    int iMax = Math.max(0, ECF.A06(arrayListA0z));
                    arrayListA0z.addAll(ReactionsRepository.A00(reactionsRepository, iMax, (arrayListA0z.isEmpty() || ((ReactionSet) arrayListA0z.get(iMax)).A03.A01.size() == ((ReactionSet) reactionsRepository.A06.get(iMax)).A03.A01.size()) ? 50 : ((ReactionSet) arrayListA0z.remove(iMax)).A03.A01.size() + 50));
                    ImmutableList immutableListCopyOf = ImmutableList.copyOf((Iterable) arrayListA0z);
                    C24750yX.A0C(immutableListCopyOf);
                    c0wc.D60(immutableListCopyOf);
                }
                return C0Es.A00;
            case 26:
                C0AY c0ay6 = C0AY.A02;
                int i17 = this.A00;
                try {
                    if (i17 == 0) {
                        C0AX.A01(obj);
                        C200749fl c200749fl = (C200749fl) this.A01;
                        if (!C18N.A1X(C1CO.A03(), 72343286672795440L)) {
                            return C0Es.A00;
                        }
                        MusicSongDetailsRepositoryImpl musicSongDetailsRepositoryImpl = (MusicSongDetailsRepositoryImpl) C273418w.A0D(c200749fl.A02);
                        FbUserSession fbUserSession = c200749fl.A01;
                        Context context = c200749fl.A00;
                        String strA00 = AbstractC22351AkC.A00(347);
                        String str = c200749fl.A06.A02;
                        this.A00 = 1;
                        obj = musicSongDetailsRepositoryImpl.A00(context, fbUserSession, strA00, str, this);
                        if (obj == c0ay6) {
                            return c0ay6;
                        }
                    } else {
                        if (i17 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(obj);
                    }
                    MusicData musicData = (MusicData) obj;
                    if (musicData == null) {
                        ((C200749fl) this.A01).A09.D60(C9YG.A04);
                    } else {
                        C200749fl c200749fl2 = (C200749fl) this.A01;
                        if (c200749fl2.A0A.getValue() == null) {
                            c200749fl2.A08.D60(musicData);
                        }
                    }
                } catch (Exception unused) {
                    ((C200749fl) this.A01).A09.D60(C9YG.A04);
                }
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Object objA002 = A00(obj, this);
                C0G7 c0g7A00 = AbstractC81153pm.A00(new C187658sI(objA002, 25), C5U8.A00);
                HT9 ht9 = new HT9(objA002, 3);
                this.A00 = 1;
                objEmit = c0g7A00.collect(ht9, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 28:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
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
            case 29:
                C0AY c0ay7 = C0AY.A02;
                int i20 = this.A00;
                if (i20 == 0) {
                    C29011Dl1 c29011Dl1 = new C29011Dl1(A00(obj, this), null, 5);
                    this.A00 = 1;
                    return c29011Dl1.invoke(this) == c0ay7 ? c0ay7 : "complete";
                }
                if (i20 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return "complete";
            case 30:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 == 1) {
                        C0AX.A01(obj);
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                OYv oYv = ((MDCoreThreadMetadataSubscriptionImpl) A00(obj, this)).A04;
                this.A00 = 1;
                obj = oYv.BJD(this);
                if (obj == c0ay) {
                    return c0ay;
                }
                C22418AlI c22418AlI3 = new C22418AlI(this.A01, 45);
                this.A00 = 2;
                objEmit = ((InterfaceC17500kW) obj).collect(c22418AlI3, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 31:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                c0ay = C0AY.A02;
                int i22 = this.A00;
                if (i22 != 0) {
                    if (i22 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                jyc = (JYC) A00(obj, this);
                this.A00 = 1;
                if (jyc.A04) {
                    throw AnonymousClass001.A0P("Attempted to animate to partial expanded when skipPartiallyExpanded was enabled. Set skipPartiallyExpanded to false to use this function.");
                }
                L0C l0c = jyc.A02;
                AnchoredDraggableState anchoredDraggableState = jyc.A03;
                objEmit = anchoredDraggableState.A06(EnumC39729Ity.A02, enumC39778Iul, this, new SheetState$animateTo$2(l0c, jyc, null, anchoredDraggableState.A01.Ap9()));
                if (objEmit != c0ay) {
                    objEmit = C0Es.A00;
                }
                if (objEmit != c0ay) {
                    objEmit = C0Es.A00;
                }
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 32:
            case 34:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                JYC jyc2 = (JYC) A00(obj, this);
                this.A00 = 1;
                objEmit = jyc2.A00(this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 36:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                jyc = (JYC) A00(obj, this);
                this.A00 = 1;
                EnumC39778Iul enumC39778Iul = !jyc.A01() ? EnumC39778Iul.A02 : EnumC39778Iul.A04;
                L0C l0c2 = jyc.A02;
                AnchoredDraggableState anchoredDraggableState2 = jyc.A03;
                objEmit = anchoredDraggableState2.A06(EnumC39729Ity.A02, enumC39778Iul, this, new SheetState$animateTo$2(l0c2, jyc, null, anchoredDraggableState2.A01.Ap9()));
                if (objEmit != c0ay) {
                }
                if (objEmit != c0ay) {
                }
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                JYC jyc3 = (JYC) A00(obj, this);
                this.A00 = 1;
                AnchoredDraggableState anchoredDraggableState3 = jyc3.A03;
                objEmit = anchoredDraggableState3.A06(EnumC39729Ity.A02, EnumC39778Iul.A02, this, new AnchoredDraggableKt$animateTo$2(anchoredDraggableState3, null, anchoredDraggableState3.A01.Ap9()));
                if (objEmit != c0ay) {
                }
                if (objEmit != c0ay) {
                }
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                AbstractC22352AkD.A1R(A00(obj, this));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                objA00 = ((C39648Isc) A00(obj, this)).A02.getValue();
                ((C37464HrD) objA00).A05();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                c0ay = C0AY.A02;
                int i26 = this.A00;
                if (i26 != 0) {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment2 = (Fragment) A00(obj, this);
                Lifecycle lifecycleA0R = AbstractC36436HSr.A0R(fragment2);
                Lifecycle.State state2 = Lifecycle.State.CREATED;
                C36563HYq c36563HYq = new C36563HYq(fragment2, null, 42);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R, state2, c36563HYq, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 44:
                c0ay = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C39648Isc c39648Isc = (C39648Isc) A00(obj, this);
                InterfaceC17500kW interfaceC17500kW2 = ((C37464HrD) c39648Isc.A02.getValue()).A06;
                HT9 ht92 = new HT9(c39648Isc, 6);
                this.A00 = 1;
                objEmit = interfaceC17500kW2.collect(ht92, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 45:
                c0ay = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment3 = (Fragment) A00(obj, this);
                Lifecycle lifecycleA0R2 = AbstractC36436HSr.A0R(fragment3);
                Lifecycle.State state3 = Lifecycle.State.STARTED;
                C36563HYq c36563HYq2 = new C36563HYq(fragment3, null, 44);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R2, state3, c36563HYq2, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 46:
                C0AY c0ay8 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C39648Isc c39648Isc2 = (C39648Isc) A00(obj, this);
                    C0WF c0wf2 = ((C37464HrD) c39648Isc2.A02.getValue()).A0B;
                    HT9 ht93 = new HT9(c39648Isc2, 7);
                    this.A00 = 1;
                    if (c0wf2.collect(ht93, this) == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                }
                throw AbstractC22352AkD.A0t();
            case 47:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                Fragment fragment4 = (Fragment) A00(obj, this);
                Lifecycle lifecycleA0R3 = AbstractC36436HSr.A0R(fragment4);
                Lifecycle.State state4 = Lifecycle.State.STARTED;
                C36563HYq c36563HYq3 = new C36563HYq(fragment4, null, 46);
                this.A00 = 1;
                objEmit = RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleA0R3, state4, c36563HYq3, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                c0ay = C0AY.A02;
                int i31 = this.A00;
                if (i31 != 0) {
                    if (i31 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                InterfaceC12030Wt interfaceC12030Wt = ((C37464HrD) A00(obj, this)).A07;
                C39447IpB c39447IpB = C39447IpB.A00;
                this.A00 = 1;
                objEmit = interfaceC12030Wt.emit(c39447IpB, this);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
            case 49:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                objA00 = A00(obj, this);
                ((C37464HrD) objA00).A05();
                return C0Es.A00;
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                ((R8C) A00(obj, this)).A05();
                return C0Es.A00;
        }
    }
}
