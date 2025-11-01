package p000X;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.os.Parcelable;
import android.view.Window;
import androidx.room.util.DBUtil__DBUtil_androidKt;
import com.facebook.common.dextricks.StringTreeSet;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.p116ui.media.attachments.model.MediaResource;
import com.facebook.rsys.rtc.RSVideoFrame;
import com.facebook.rsys.videoinput.api.gen.VideoInputStream;
import com.facebook.xapp.messaging.powerups.avatars.repository.datasource.AvatarPowerUpDownloader;
import com.facebook.xapp.messaging.reactions.customreactions.fragment.CustomReactionFragment;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.persistence.impl.MDCoreAuthoritativeStoreV1Impl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.aistudio.immersivethread.videoplayer.ImmersiveVideoPlayerView;
import com.meta.metaai.imagine.canvas.repository.ImagineCanvasDataRepository;
import com.meta.metaai.imagine.model.ImageAspectRatio;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.model.ImagineError;
import com.meta.metaai.voicecard.conversationstarters.impl.data.MetaAiConversationStartersRepository;
import dalvik.annotation.optimization.NeverInline;
import fxcache.model.FxCalAccountLinkageInfo;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import libraries.fxcache.model.switcher.FxCalAccountLinkageInfoForSwitcher;
import org.webrtc.VideoFrame;

/* renamed from: X.HVq */
/* loaded from: classes8.dex */
public final class C36497HVq extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2136$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36497HVq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2136$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C36497HVq(obj, obj2, (InterfaceC09350Kg) null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        Object obj4;
        int i2;
        Object obj5;
        Object obj6;
        int i3;
        C36497HVq c36497HVq;
        Object obj7;
        int i4;
        switch (this.f2136$t) {
            case 0:
                obj2 = this.A01;
                i = 0;
                c36497HVq = new C36497HVq(obj2, interfaceC09350Kg, i, 42);
                c36497HVq.A02 = obj;
                return c36497HVq;
            case 1:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 1;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 2:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 2;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 3:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 3;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 4:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 4;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 5:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 5;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 6:
                obj7 = this.A02;
                i4 = 6;
                C36497HVq c36497HVq2 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq2.A01 = obj;
                return c36497HVq2;
            case 7:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 7;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 8:
                obj2 = this.A01;
                i = 8;
                c36497HVq = new C36497HVq(obj2, interfaceC09350Kg, i, 42);
                c36497HVq.A02 = obj;
                return c36497HVq;
            case 9:
                obj2 = this.A01;
                i = 9;
                c36497HVq = new C36497HVq(obj2, interfaceC09350Kg, i, 42);
                c36497HVq.A02 = obj;
                return c36497HVq;
            case 10:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 10;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 11:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 11;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 12:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 12;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 13:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 13;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 14:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 14;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 15:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 15;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 16:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 16;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 17:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 17;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 18:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 18;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 19:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 19;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 20:
                return new C36497HVq(this.A01, interfaceC09350Kg, 20, 42);
            case 21:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 21;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 22:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 22;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 23:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 23;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 24:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 24;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 25:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 25;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 26:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 26;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 27:
                obj2 = this.A01;
                i = 27;
                c36497HVq = new C36497HVq(obj2, interfaceC09350Kg, i, 42);
                c36497HVq.A02 = obj;
                return c36497HVq;
            case 28:
                obj7 = this.A02;
                i4 = 28;
                C36497HVq c36497HVq22 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq22.A01 = obj;
                return c36497HVq22;
            case 29:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 29;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 30:
                obj7 = this.A02;
                i4 = 30;
                C36497HVq c36497HVq222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq222.A01 = obj;
                return c36497HVq222;
            case 31:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 31;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 32:
                obj7 = this.A02;
                i4 = 32;
                C36497HVq c36497HVq2222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq2222.A01 = obj;
                return c36497HVq2222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 33;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 34:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 34;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 35;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 36:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 36;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 37;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 38;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 39;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 40;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 41;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c36497HVq = new C36497HVq(this.A01, interfaceC09350Kg, 42, 42);
                c36497HVq.A02 = obj;
                return c36497HVq;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj5 = this.A01;
                obj6 = this.A02;
                i3 = 43;
                return new C36497HVq(obj5, obj6, interfaceC09350Kg, i3);
            case 44:
                obj3 = this.A02;
                obj4 = this.A01;
                i2 = 44;
                return new C36497HVq(obj4, obj3, interfaceC09350Kg, i2);
            case 45:
                obj7 = this.A02;
                i4 = 45;
                C36497HVq c36497HVq22222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq22222.A01 = obj;
                return c36497HVq22222;
            case 46:
                obj7 = this.A02;
                i4 = 46;
                C36497HVq c36497HVq222222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq222222.A01 = obj;
                return c36497HVq222222;
            case 47:
                obj7 = this.A02;
                i4 = 47;
                C36497HVq c36497HVq2222222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq2222222.A01 = obj;
                return c36497HVq2222222;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj7 = this.A02;
                i4 = 48;
                C36497HVq c36497HVq22222222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq22222222.A01 = obj;
                return c36497HVq22222222;
            default:
                obj7 = this.A02;
                i4 = 49;
                C36497HVq c36497HVq222222222 = new C36497HVq(obj7, interfaceC09350Kg, i4);
                c36497HVq222222222.A01 = obj;
                return c36497HVq222222222;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36497HVq) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Code restructure failed: missing block: B:917:0x08dd, code lost:
    
        if (r0 != r4) goto L572;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:691:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:697:0x02fd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:746:0x0408 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:822:0x0679 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:827:0x0685  */
    /* JADX WARN: Type inference failed for: r4v41 */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Long, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v50 */
    /* JADX WARN: Type inference failed for: r4v51 */
    /* JADX WARN: Type inference failed for: r4v52 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v54 */
    /* JADX WARN: Type inference failed for: r4v55 */
    /* JADX WARN: Type inference failed for: r4v56 */
    /* JADX WARN: Type inference failed for: r4v57 */
    /* JADX WARN: Type inference failed for: r4v58 */
    /* JADX WARN: Type inference failed for: r4v6, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:696:0x02fb -> B:685:0x02cb). Please report as a decompilation issue!!! */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Exception {
        JSQ jsq;
        Object value;
        JZ2 jz2;
        Object l;
        AbstractC40106J0v c39476Ipf;
        Object value2;
        JZ2 jz22;
        Object value3;
        JZ2 jz23;
        Object value4;
        Object objCollect;
        Object value5;
        C0AY c0ay;
        FileDescriptor fd;
        AbstractC75223cg abstractC75223cg;
        Function2 c36497HVq;
        C40139J2d c40139J2d;
        FileDescriptor fd2;
        String str;
        C0AY c0ay2;
        InterfaceC17470kT interfaceC17470kT;
        Object objEmit;
        Parcelable parcelableA00;
        C43161ux c43161uxBcq;
        boolean z;
        Object obj2;
        Object objA01 = obj;
        switch (this.f2136$t) {
            case 0:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ((C2JG) this.A01).A05(new C187238rR(this.A02, 45));
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                AbstractC22352AkD.A1T(this.A02);
                ((C6F9) this.A01).A01();
                ((C6F9) this.A01).start();
                return C0Es.A00;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ((C6F9) this.A01).stop();
                z = false;
                ((C6F9) this.A01).A01();
                obj2 = this.A02;
                AbstractC22355AkG.A1P((C2JG) obj2, z);
                return C0Es.A00;
            case 3:
                c0ay2 = C0AY.A02;
                int i = this.A00;
                if (i == 0) {
                    C0AX.A01(objA01);
                    AbstractC63382tr abstractC63382trA00 = AbstractC43031uk.A00();
                    C36497HVq c36497HVq2 = new C36497HVq(this.A01, this.A02, (InterfaceC09350Kg) null, 1);
                    this.A00 = 1;
                    if (AbstractC42681u7.A00(this, abstractC63382trA00, c36497HVq2) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i != 1) {
                        if (i == 2) {
                            C0AX.A01(objA01);
                            AbstractC63382tr abstractC63382trA002 = AbstractC43031uk.A00();
                            C36497HVq c36497HVq3 = new C36497HVq(this.A01, this.A02, (InterfaceC09350Kg) null, 2);
                            this.A00 = 3;
                            objEmit = AbstractC42681u7.A00(this, abstractC63382trA002, c36497HVq3);
                            if (objEmit == c0ay2) {
                                return c0ay2;
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA01);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA01);
                }
                long jA00 = ((C6F9) this.A01).A00();
                this.A00 = 2;
                if (AbstractC43451vZ.A01(this, jA00) == c0ay2) {
                    return c0ay2;
                }
                AbstractC63382tr abstractC63382trA0022 = AbstractC43031uk.A00();
                C36497HVq c36497HVq32 = new C36497HVq(this.A01, this.A02, (InterfaceC09350Kg) null, 2);
                this.A00 = 3;
                objEmit = AbstractC42681u7.A00(this, abstractC63382trA0022, c36497HVq32);
                if (objEmit == c0ay2) {
                }
                return C0Es.A00;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                Context contextA0D = C18N.A0D();
                C5VS c5vsA00 = C5VS.A00();
                c5vsA00.A03(((JSD) this.A01).A00);
                c5vsA00.A07(C5VO.A03);
                MediaResource mediaResourceA0p = AbstractC93734aB.A0p(c5vsA00);
                C273418w.A0G(((AvatarPowerUpDownloader) this.A02).A02);
                l = new C148406vx(contextA0D).A01(mediaResourceA0p).A0G;
                C40697JOp c40697JOp = (C40697JOp) ((AvatarPowerUpDownloader) this.A02).A03.getValue();
                String str2 = ((JSD) this.A01).A01;
                boolean zA0V = C24750yX.A0V(l, str2);
                String path = l.getPath();
                boolean z2 = false;
                if (path != null) {
                    try {
                        AbstractC265215m.A04(AnonymousClass001.A0G(path), new File((File) c40697JOp.A00.getValue(), str2), zA0V);
                        z2 = true;
                    } catch (IOException e) {
                        C18960nH.A0I("AvatarPowerUpFileManager", "fail saving power up image into user cache", e);
                    }
                }
                if (z2) {
                    return l;
                }
                return null;
            case 5:
                C0AY c0ay3 = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                CustomReactionFragment customReactionFragment = (CustomReactionFragment) this.A02;
                C23132Axj c23132Axj = customReactionFragment.A05;
                if (c23132Axj == null) {
                    C24750yX.A0O("reactionsViewModel");
                    throw C0RU.createAndThrow();
                }
                C18A c18a = new C18A(c23132Axj.A01, 2);
                C187218rP c187218rP = new C187218rP(this.A01, customReactionFragment, 7);
                this.A00 = 1;
                objCollect = c18a.collect(c187218rP, this);
                l = c0ay3;
                break;
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                C86A c86a = (C86A) this.A01;
                C189418w7 c189418w7 = (C189418w7) this.A02;
                AbstractC22354AkF.A1Y(c189418w7.A0D, c189418w7.A0J, C18O.A1W(c86a.A02, EnumC1728985n.A04));
                return C0Es.A00;
            case 7:
                C0AY c0ay4 = C0AY.A02;
                int i3 = this.A00;
                z = true;
                if (i3 == 0) {
                    C0AX.A01(objA01);
                    IQE iqe = (IQE) this.A02;
                    long j = IQE.A08;
                    long j2 = iqe.A03;
                    if (j2 > 0) {
                        this.A00 = 1;
                        if (AbstractC43451vZ.A01(this, j2) == c0ay4) {
                            return c0ay4;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                obj2 = this.A01;
                AbstractC22355AkG.A1P((C2JG) obj2, z);
                return C0Es.A00;
            case 8:
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ((C03G) this.A01).element = this.A02;
                return C0Es.A00;
            case 10:
                C0AY c0ay5 = C0AY.A02;
                int i4 = this.A00;
                if (i4 == 0) {
                    C0AX.A01(objA01);
                    C0WF c0wf = ((C41596JkC) this.A01).A01;
                    HT9 ht9 = new HT9(this.A02, 4);
                    this.A00 = 1;
                    if (c0wf.collect(ht9, this) == c0ay5) {
                        return c0ay5;
                    }
                } else {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 11:
                C0AY c0ay6 = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                InterfaceC12030Wt interfaceC12030Wt = ((J8X) this.A02).A01;
                Object obj3 = this.A01;
                this.A00 = 1;
                objCollect = interfaceC12030Wt.emit(obj3, this);
                l = c0ay6;
                break;
            case 12:
                C0AY c0ay7 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A02;
                byte[] bArr = (byte[]) this.A01;
                this.A00 = 1;
                objCollect = MDCoreDeltaHandlingOrchestrator.A01(mDCoreDeltaHandlingOrchestrator, mDCoreDeltaHandlingOrchestrator.A00.A00(bArr), this, bArr);
                l = c0ay7;
                break;
            case 13:
                C0AY c0ay8 = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                Iterator it = ((MDCoreAuthoritativeStoreV1Impl) this.A02).A0A.iterator();
                while (it.hasNext()) {
                    ((Function1) it.next()).invoke(C0Es.A00);
                }
                Function1 function1 = (Function1) this.A01;
                this.A00 = 1;
                objCollect = function1.invoke(this);
                l = c0ay8;
                break;
            case 14:
                C0AY c0ay9 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA01);
                    NOC noc = ((MDCoreAuthoritativeStoreV1Impl) this.A02).A02;
                    this.A00 = 1;
                    if (DBUtil__DBUtil_androidKt.A00(noc.A0B, this, new C43229KbG(noc, 13)) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl = (MDCoreAuthoritativeStoreV1Impl) this.A02;
                A00(this.A01, mDCoreAuthoritativeStoreV1Impl, mDCoreAuthoritativeStoreV1Impl.A0F, 13);
                return C0Es.A00;
            case 15:
                C0AY c0ay10 = C0AY.A02;
                int i9 = this.A00;
                if (i9 == 0) {
                    C0AX.A01(objA01);
                    MDCoreAuthoritativeStoreV1Impl mDCoreAuthoritativeStoreV1Impl2 = (MDCoreAuthoritativeStoreV1Impl) this.A02;
                    this.A00 = 1;
                    objA01 = mDCoreAuthoritativeStoreV1Impl2.A0B(this);
                    if (objA01 == c0ay10) {
                        return c0ay10;
                    }
                } else {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                AbstractC22352AkD.A1V(this.A01, objA01);
                return C0Es.A00;
            case 16:
                C0AY c0ay11 = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                NOC noc2 = ((MDCoreAuthoritativeStoreV1Impl) this.A02).A02;
                BTO[] btoArr = {(BTO) this.A01};
                this.A00 = 1;
                objCollect = DBUtil__DBUtil_androidKt.A01(noc2.A0B, this, new C50239OHz(btoArr, noc2, 21), false, true);
                l = c0ay11;
                break;
            case 17:
                C0AY c0ay12 = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                NOC noc3 = ((MDCoreAuthoritativeStoreV1Impl) this.A02).A02;
                C22775ArS c22775ArS = (C22775ArS) this.A01;
                final String str3 = c22775ArS.A02;
                final long j3 = c22775ArS.A00;
                this.A00 = 1;
                objCollect = DBUtil__DBUtil_androidKt.A01(noc3.A0B, this, new Function1() { // from class: X.OI6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        long j4 = j3;
                        String str4 = str3;
                        InterfaceC44831L7o interfaceC44831L7oCiQ = ((InterfaceC50857OfT) obj4).CiQ("UPDATE mdcore_authoritative_store_info SET sequence_id = ? where user_id = ?");
                        try {
                            interfaceC44831L7oCiQ.ABr(1, j4);
                            interfaceC44831L7oCiQ.ABy(2, str4);
                            interfaceC44831L7oCiQ.DD4();
                            return C0Es.A00;
                        } finally {
                            interfaceC44831L7oCiQ.close();
                        }
                    }
                }, false, true);
                l = c0ay12;
                break;
            case 18:
                C0AY c0ay13 = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                InterfaceC12030Wt interfaceC12030Wt2 = ((C41859Jqf) this.A02).A02;
                Object obj4 = this.A01;
                this.A00 = 1;
                objCollect = interfaceC12030Wt2.emit(obj4, this);
                l = c0ay13;
                break;
            case 19:
                C0AY c0ay14 = C0AY.A02;
                int i13 = this.A00;
                if (i13 == 0) {
                    C0AX.A01(objA01);
                    InterfaceC12090Wz interfaceC12090Wz = ((C41859Jqf) this.A02).A03;
                    HT9 ht92 = new HT9(this.A01, 5);
                    this.A00 = 1;
                    if (interfaceC12090Wz.collect(ht92, this) == c0ay14) {
                        return c0ay14;
                    }
                } else {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                throw AbstractC22352AkD.A0t();
            case 20:
                C0AY c0ay15 = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    c43161uxBcq = (C43161ux) this.A02;
                    if (i14 == 1) {
                        C0AX.A01(objA01);
                        if (AnonymousClass001.A1U(objA01)) {
                            InterfaceC880948m interfaceC880948m = (InterfaceC880948m) c43161uxBcq.A00();
                            this.A02 = c43161uxBcq;
                            this.A00 = 2;
                            if (interfaceC880948m.Bcs(this) == c0ay15) {
                                return c0ay15;
                            }
                            this.A02 = c43161uxBcq;
                            this.A00 = 3;
                            if (AbstractC43261vF.A00(this) == c0ay15) {
                            }
                        }
                        return C0Es.A00;
                    }
                    if (i14 != 2) {
                        C0AX.A01(objA01);
                    } else {
                        C0AX.A01(objA01);
                        this.A02 = c43161uxBcq;
                        this.A00 = 3;
                        if (AbstractC43261vF.A00(this) == c0ay15) {
                            return c0ay15;
                        }
                    }
                } else {
                    C0AX.A01(objA01);
                    c43161uxBcq = ((C4CZ) this.A01).Bcq();
                }
                this.A02 = c43161uxBcq;
                this.A00 = 1;
                objA01 = c43161uxBcq.A01(this);
                if (objA01 == c0ay15) {
                    return c0ay15;
                }
                if (AnonymousClass001.A1U(objA01)) {
                }
                return C0Es.A00;
            case 21:
                C0AY c0ay16 = C0AY.A02;
                int i15 = this.A00;
                try {
                    if (i15 == 0) {
                        C0AX.A01(objA01);
                        Function1 function12 = (Function1) this.A01;
                        this.A00 = 1;
                        objA01 = function12.invoke(this);
                        if (objA01 == c0ay16) {
                            return c0ay16;
                        }
                    } else {
                        if (i15 != 1) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA01);
                    }
                    ((C2C4) ((ECD) this.A02)).A0U(objA01);
                } catch (Exception e2) {
                    ((ECD) this.A02).AH8(e2);
                }
                return C0Es.A00;
            case 22:
            case 23:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                return C0Es.A00;
            case 24:
                C0AY c0ay17 = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                C39711Itg c39711Itg = (C39711Itg) this.A02;
                C40950JZf c40950JZf = (C40950JZf) this.A01;
                this.A00 = 1;
                ConcurrentHashMap concurrentHashMap = c39711Itg.A07;
                EnumC39759IuS enumC39759IuS = c40950JZf.A00;
                JGN jgn = JGN.$redex_init_class;
                if (enumC39759IuS.ordinal() != 0) {
                    C47R[] c47rArr = FxCalAccountLinkageInfoForSwitcher.A03;
                    parcelableA00 = FxCalAccountLinkageInfoForSwitcher.Companion.A00();
                } else {
                    C47R[] c47rArr2 = FxCalAccountLinkageInfo.A03;
                    parcelableA00 = FxCalAccountLinkageInfo.Companion.A00();
                }
                concurrentHashMap.put(enumC39759IuS, parcelableA00);
                AbstractC99654l4.A04(c40950JZf.A03, c39711Itg.A00);
                objCollect = C0Es.A00;
                l = c0ay17;
                break;
            case 25:
                C0AY c0ay18 = C0AY.A02;
                int i17 = this.A00;
                if (i17 != 0) {
                    if (i17 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                InterfaceC12030Wt interfaceC12030Wt3 = ((C37464HrD) this.A02).A07;
                C39446IpA c39446IpA = new C39446IpA((List) this.A01);
                this.A00 = 1;
                objCollect = interfaceC12030Wt3.emit(c39446IpA, this);
                l = c0ay18;
                break;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                C37464HrD c37464HrD = (C37464HrD) this.A02;
                C0WC c0wc = c37464HrD.A09;
                KLJ klj = (KLJ) this.A01;
                do {
                } while (!c0wc.AH4(c0wc.getValue(), new JZD(klj.A05, klj.A06, c37464HrD.A03.A03.A03)));
                return C0Es.A00;
            case 27:
                c0ay2 = C0AY.A02;
                int i18 = this.A00;
                if (i18 == 0) {
                    C0AX.A01(objA01);
                    interfaceC17470kT = (InterfaceC17470kT) this.A02;
                    Boolean boolA0g = C18N.A0g();
                    this.A02 = interfaceC17470kT;
                    this.A00 = 1;
                    if (interfaceC17470kT.emit(boolA0g, this) == c0ay2) {
                        return c0ay2;
                    }
                } else {
                    if (i18 != 1) {
                        if (i18 == 2) {
                            interfaceC17470kT = (InterfaceC17470kT) this.A02;
                            C0AX.A01(objA01);
                            if (!((C0BN) this.A01).element) {
                                this.A02 = null;
                                this.A00 = 3;
                                objEmit = interfaceC17470kT.emit(true, this);
                                if (objEmit == c0ay2) {
                                }
                            }
                            return C0Es.A00;
                        }
                        C0AX.A01(objA01);
                        return C0Es.A00;
                    }
                    interfaceC17470kT = (InterfaceC17470kT) this.A02;
                    C0AX.A01(objA01);
                }
                this.A02 = interfaceC17470kT;
                this.A00 = 2;
                if (AbstractC43451vZ.A01(this, 20000L) == c0ay2) {
                    return c0ay2;
                }
                if (!((C0BN) this.A01).element) {
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay19 = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                Object obj5 = this.A01;
                C37464HrD c37464HrD2 = (C37464HrD) this.A02;
                C40199J4n c40199J4n = c37464HrD2.A04;
                C40953JZi c40953JZi = c37464HrD2.A03;
                C24750yX.A0G(c40953JZi, 0);
                C40200J4o c40200J4o = c40199J4n.A02;
                AnonymousClass067 anonymousClass067 = GraphQlCallInput.A02;
                C06T c06tA0Q = AbstractC93734aB.A0Q(anonymousClass067, c40953JZi.A06, "entity");
                C06T.A00(c06tA0Q, c40953JZi.A07, "type");
                C06T c06tA02 = anonymousClass067.A02();
                c06tA02.A0I(c06tA0Q, "msgr_ai_lookup_context");
                C06T c06tA022 = anonymousClass067.A02();
                c06tA022.A0I(c06tA02, "context");
                int iIntValue = c40953JZi.A05.intValue();
                if (iIntValue == 0) {
                    str = "MSGR_AI_LOOKUP";
                } else {
                    if (iIntValue != 1) {
                        throw C18N.A16();
                    }
                    str = "IGD_AI_LOOKUP";
                }
                C06T.A00(c06tA022, str, "surface");
                try {
                    Object objInvoke = C41018Jap.class.getMethod("create", null).invoke(null, null);
                    C24750yX.A0K(objInvoke, "null cannot be cast to non-null type com.meta.metaai.ailookup.graphql.model.AILookupConsumptionCardStreamingResultsMutation.BuilderForInput");
                    K8N k8n = (K8N) objInvoke;
                    GraphQlQueryParamSet.A00(c06tA022, k8n.A01, "input");
                    C99824lL c99824lLA00 = K8N.A00(k8n);
                    EnumC84823wx enumC84823wx = c40953JZi.A00;
                    if (enumC84823wx != null) {
                        c99824lLA00.setOverrideRequestURL(enumC84823wx);
                    }
                    C4JT c4jt = c40200J4o.A01;
                    C24750yX.A0F(c99824lLA00);
                    C22479AmJ c22479AmJ = new C22479AmJ(AbstractC41827JoK.A02(c4jt, c99824lLA00), 28);
                    AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                    C36483HVa c36483HVa = new C36483HVa(1, c40199J4n, c40953JZi, C0B4.A01(C8RU.A01, c22479AmJ));
                    C0BN c0bn = new C0BN();
                    AnonymousClass189 anonymousClass189 = new AnonymousClass189(new C22372AkY(this.A02, c0bn, null, 41), C0BB.A01(new C43338Kdf(obj5, this.A02, null, 1), new AnonymousClass189(new C43339Kdg(this.A02, c0bn, obj5, null, 1), c36483HVa, 0), new C07400Ar(new C36497HVq(c0bn, (InterfaceC09350Kg) null, 27, 42))), 0);
                    HT9 ht93 = new HT9(this.A02, 8);
                    this.A00 = 1;
                    objCollect = anonymousClass189.collect(ht93, this);
                    l = c0ay19;
                    break;
                } catch (Exception e3) {
                    if ((e3 instanceof ClassNotFoundException) || (e3 instanceof IllegalAccessException) || (e3 instanceof InstantiationException) || (e3 instanceof InvocationTargetException) || (e3 instanceof NoSuchMethodException)) {
                        throw AnonymousClass001.A0U(e3);
                    }
                    throw e3;
                }
            case 29:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                InterfaceC60216UDy interfaceC60216UDy = ((C41777JnN) this.A01).A07;
                InterfaceC44807L6m interfaceC44807L6mA03 = TSj.A03((Map) this.A02);
                C43875Kml c43875Kml = C43875Kml.A00;
                C18P.A1I(interfaceC44807L6mA03, c43875Kml);
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0v = AnonymousClass001.A0v(interfaceC60216UDy);
                Set<K> setKeySet = interfaceC44807L6mA03.keySet();
                Collection<V> collectionValues = interfaceC44807L6mA03.values();
                int size = arrayListA0v.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        int i20 = 0;
                        for (Object obj6 : collectionValues) {
                            int i21 = i20 + 1;
                            if (i20 < 0) {
                                AbstractC16250gj.A1L();
                                throw C0RU.createAndThrow();
                            }
                            Object objInvoke2 = c43875Kml.invoke(obj6);
                            Iterator it2 = arrayListA0v.iterator();
                            int i22 = 0;
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!C24750yX.areEqual(c43875Kml.invoke(it2.next()), objInvoke2)) {
                                        i22++;
                                    } else if (i22 >= 0) {
                                        if (i22 != i20) {
                                            arrayListA0t.add(new JSQ(C0RG.A01, arrayListA0v.get(i22), i22));
                                            arrayListA0v.remove(i22);
                                        } else if (!C24750yX.areEqual(arrayListA0v.get(i22), obj6)) {
                                            arrayListA0v.set(i22, obj6);
                                            jsq = new JSQ(C0RG.A0C, obj6, i22);
                                        }
                                    }
                                }
                            }
                            arrayListA0v.add(i20, obj6);
                            jsq = new JSQ(C0RG.A00, obj6, i20);
                            arrayListA0t.add(jsq);
                            i20 = i21;
                        }
                        return TSj.A00(arrayListA0t);
                    }
                    if (!setKeySet.contains(c43875Kml.invoke(arrayListA0v.get(size)))) {
                        arrayListA0t.add(new JSQ(C0RG.A01, arrayListA0v.get(size), size));
                        arrayListA0v.remove(size);
                    }
                }
            case 30:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                C4D0 c4d0 = (C4D0) this.A01;
                C43334Kdb.A04(this.A02, c4d0, 11);
                C43334Kdb.A04(this.A02, c4d0, 12);
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                InputStream inputStream = (InputStream) this.A02;
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream((File) this.A01);
                    try {
                        long jA002 = AbstractC267816n.A00(inputStream, fileOutputStream);
                        fileOutputStream.close();
                        l = new Long(jA002);
                        if (inputStream != null) {
                            inputStream.close();
                            return l;
                        }
                        return l;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        C0GM.A00(inputStream, th);
                        throw th2;
                    }
                }
            case 32:
                C0AY c0ay20 = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                C4KY c4ky = (C4KY) this.A01;
                KLM klm = new KLM(c4ky);
                ((C41768JnD) this.A02).A02(klm);
                c4ky.DGA(Boolean.valueOf(C41768JnD.A01((C41768JnD) this.A02)));
                C43751KkZ c43751KkZA00 = C43751KkZ.A00(klm, this.A02, 21);
                this.A00 = 1;
                objCollect = AbstractC85313yE.A00(this, c43751KkZA00, c4ky);
                l = c0ay20;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    c40139J2d = (C40139J2d) this.A01;
                    if (c40139J2d != null) {
                        c40139J2d.A00.close();
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                C40139J2d c40139J2d2 = (C40139J2d) this.A01;
                if (c40139J2d2 != null) {
                    fd2 = c40139J2d2.A00.getFD();
                    C24750yX.A0C(fd2);
                } else {
                    fd2 = null;
                }
                C41897JrI.A00((C41897JrI) this.A02).setDataSource(fd2);
                AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                abstractC75223cg = AbstractC42631u1.A00;
                c36497HVq = new C43334Kdb(this.A02, null, 16);
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, abstractC75223cg, c36497HVq) == c0ay) {
                    return c0ay;
                }
                c40139J2d = (C40139J2d) this.A01;
                if (c40139J2d != null) {
                }
                return C0Es.A00;
            case 34:
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ImmersiveVideoPlayerView immersiveVideoPlayerView = (ImmersiveVideoPlayerView) this.A02;
                MediaMetadataRetriever mediaMetadataRetriever = (MediaMetadataRetriever) this.A01;
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
                Integer numValueOf = strExtractMetadata != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata)) : null;
                String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
                Integer numValueOf2 = strExtractMetadata2 != null ? Integer.valueOf(Integer.parseInt(strExtractMetadata2)) : null;
                if (numValueOf != null && numValueOf2 != null) {
                    if (immersiveVideoPlayerView.A0D) {
                        numValueOf = Integer.valueOf((int) AbstractC36435HSq.A01(numValueOf.intValue()));
                    }
                    C54129Qps c54129Qps = (C54129Qps) immersiveVideoPlayerView.A0I.getValue();
                    int iIntValue2 = numValueOf.intValue();
                    int iIntValue3 = numValueOf2.intValue();
                    c54129Qps.A02 = iIntValue2;
                    c54129Qps.A01 = iIntValue3;
                    C54129Qps.A01(c54129Qps);
                    if (iIntValue2 > 0 && iIntValue3 > 0) {
                        immersiveVideoPlayerView.A01 = iIntValue2 / iIntValue3;
                    }
                    immersiveVideoPlayerView.requestLayout();
                    immersiveVideoPlayerView.invalidate();
                }
                immersiveVideoPlayerView.A0B = true;
                if (immersiveVideoPlayerView.A0E) {
                    ImmersiveVideoPlayerView.A03(new C42114Jvh(immersiveVideoPlayerView, 1), immersiveVideoPlayerView);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    c40139J2d = (C40139J2d) this.A01;
                    if (c40139J2d != null) {
                    }
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                C40139J2d c40139J2d3 = (C40139J2d) this.A01;
                if (c40139J2d3 != null) {
                    fd = c40139J2d3.A00.getFD();
                    C24750yX.A0C(fd);
                } else {
                    fd = null;
                }
                AbstractC36437HSs.A0V((ImmersiveVideoPlayerView) this.A02).setDataSource(fd);
                MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
                mediaMetadataRetriever2.setDataSource(fd);
                AbstractC63382tr abstractC63382tr3 = AbstractC42501to.A00;
                abstractC75223cg = AbstractC42631u1.A00;
                c36497HVq = new C36497HVq(mediaMetadataRetriever2, this.A02, (InterfaceC09350Kg) null, 34);
                this.A00 = 1;
                if (AbstractC42681u7.A00(this, abstractC75223cg, c36497HVq) == c0ay) {
                }
                c40139J2d = (C40139J2d) this.A01;
                if (c40139J2d != null) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                C23154Ay6 c23154Ay6 = (C23154Ay6) this.A02;
                long j4 = C23154Ay6.A0k;
                C0WC c0wc2 = c23154Ay6.A0V;
                D5S d5s = (D5S) this.A01;
                do {
                    value5 = c0wc2.getValue();
                } while (!c0wc2.AH4(value5, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value5, null, null, d5s, null, null, null, null, null, null, null, 0, -134217729, StringTreeSet.OFFSET_BASE_ENCODING, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay21 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C0AX.A01(objA01);
                    C23154Ay6 c23154Ay62 = (C23154Ay6) this.A02;
                    long j5 = C23154Ay6.A0k;
                    MetaAiConversationStartersRepository metaAiConversationStartersRepository = c23154Ay62.A0E;
                    CJF cjf = (CJF) this.A01;
                    this.A00 = 1;
                    objA01 = metaAiConversationStartersRepository.A00(cjf, this);
                    if (objA01 == c0ay21) {
                        return c0ay21;
                    }
                } else {
                    if (i26 != 1) {
                        if (i26 != 2) {
                            throw AnonymousClass001.A0N();
                        }
                        C0AX.A01(objA01);
                        return C0Es.A00;
                    }
                    C0AX.A01(objA01);
                }
                AbstractC63382tr abstractC63382tr4 = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg2 = AbstractC42631u1.A00;
                C36497HVq c36497HVq4 = new C36497HVq(objA01, this.A02, (InterfaceC09350Kg) null, 37);
                this.A00 = 2;
                objCollect = AbstractC42681u7.A00(this, abstractC75223cg2, c36497HVq4);
                l = c0ay21;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0AY c0ay22 = C0AY.A02;
                int i27 = this.A00;
                if (i27 != 0) {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                InterfaceC17500kW interfaceC17500kW = ((MetaAiRsysSdkRealTimeSession) this.A01).A03.A07;
                HT9 ht94 = new HT9(this.A02, 21);
                this.A00 = 1;
                objCollect = interfaceC17500kW.collect(ht94, this);
                l = c0ay22;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay23 = C0AY.A02;
                int i28 = this.A00;
                if (i28 != 0) {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                    return C0Es.A00;
                }
                C0AX.A01(objA01);
                C0BC c0bcA01 = C0BB.A01(new C22372AkY(42, null), (InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A01).A0D.getValue(), (InterfaceC17500kW) ((MetaAiRsysSdkRealTimeSession) this.A01).A0F.getValue());
                C22418AlI c22418AlI = new C22418AlI(this.A02, 48);
                this.A00 = 1;
                objCollect = c0bcA01.collect(c22418AlI, this);
                l = c0ay23;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                C23154Ay6 c23154Ay63 = (C23154Ay6) this.A02;
                long j6 = C23154Ay6.A0k;
                C0WC c0wc3 = c23154Ay63.A0V;
                C40941JYv c40941JYv = (C40941JYv) this.A01;
                do {
                    value4 = c0wc3.getValue();
                } while (!c0wc3.AH4(value4, C22606AoP.A00(null, null, null, null, null, null, null, null, null, (C22606AoP) value4, null, c40941JYv, null, null, null, null, null, null, null, null, 0, -1, 126, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                ((Window) this.A01).getDecorView().draw(AbstractC36435HSq.A0S(((C40918JXv) this.A02).A00()));
                return AnonymousClass001.A0K();
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                VideoFrame videoFrameA00 = QAY.A00(((C40918JXv) this.A01).A00());
                RSVideoFrame rSVideoFrame = new RSVideoFrame(videoFrameA00, true, 1);
                C41889JrA c41889JrA = (C41889JrA) this.A02;
                C41889JrA c41889JrA2 = C41889JrA.A0C;
                VideoInputStream videoInputStream = c41889JrA.A01;
                if (videoInputStream != null) {
                    videoInputStream.handleFrame(rSVideoFrame);
                }
                videoFrameA00.release();
                AbstractC63382tr abstractC63382tr5 = AbstractC42501to.A00;
                C43334Kdb.A04(this.A01, AbstractC42831uN.A02(AbstractC42631u1.A00), 21);
                return C0Es.A00;
            case 44:
                C0AY c0ay24 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(objA01);
                    ImagineCanvasNetworkService imagineCanvasNetworkService = ((ImagineCanvasDataRepository) this.A02).A03;
                    C40966JZv c40966JZv = (C40966JZv) this.A01;
                    this.A00 = 1;
                    objA01 = imagineCanvasNetworkService.A01(c40966JZv, ImageAspectRatio.A03, this);
                    if (objA01 == c0ay24) {
                        return c0ay24;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA01);
                }
                JGU jgu = (JGU) objA01;
                if (jgu instanceof C25860CHg) {
                    C0WC c0wc4 = ((ImagineCanvasDataRepository) this.A02).A06;
                    C40966JZv c40966JZv2 = (C40966JZv) this.A01;
                    do {
                        value = c0wc4.getValue();
                        JZ2 jz24 = (JZ2) value;
                        jz2 = null;
                        if (jz24 != null) {
                            List<C41906JrU> list = jz24.A01;
                            ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                            for (C41906JrU c41906JrU : list) {
                                C40966JZv c40966JZv3 = c41906JrU.A00;
                                if (C24750yX.areEqual(c40966JZv3 != null ? c40966JZv3.A03 : null, c40966JZv2.A03)) {
                                    C40966JZv c40966JZv4 = (C40966JZv) ((C25860CHg) jgu).A00;
                                    c41906JrU = new C41906JrU(new C40966JZv(c40966JZv3, c40966JZv4.A01, c40966JZv4.A02, c40966JZv4.A03, c40966JZv4.A0B, c40966JZv4.A05, c40966JZv4.A09, c40966JZv4.A08, c40966JZv4.A07, c40966JZv4.A06, c40966JZv4.A04, c40966JZv4.A0A, c40966JZv4.A0C, c40966JZv4.A0D, c40966JZv4.A0E), null, C0RG.A01, true);
                                }
                                arrayListA1R.add(c41906JrU);
                            }
                            jz2 = new JZ2(jz24.A00, arrayListA1R, jz24.A02);
                        }
                    } while (!c0wc4.AH4(value, jz2));
                } else {
                    if (!(jgu instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    ImagineCanvasDataRepository.A01((ImagineCanvasDataRepository) this.A02, C0RG.A01, ((C40966JZv) this.A01).A03);
                }
                return C0Es.A00;
            case 45:
            case 46:
            case 47:
            default:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                while (!AbstractC22355AkG.A1a(this.A01, ((ImagineCanvasDataRepository) this.A02).A05)) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                AbstractC40106J0v abstractC40106J0v = (AbstractC40106J0v) this.A01;
                C0WC c0wc5 = ((ImagineCanvasDataRepository) this.A02).A06;
                do {
                    value3 = c0wc5.getValue();
                    jz23 = (JZ2) value3;
                } while (!c0wc5.AH4(value3, jz23 == null ? null : ImagineCanvasDataRepository.A00(abstractC40106J0v, jz23)));
                return C0Es.A00;
            case 49:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA01);
                JGU jgu2 = (JGU) this.A01;
                if (jgu2 instanceof C39433Iox) {
                    c39476Ipf = new C39475Ipe((ImagineError) ((C39433Iox) jgu2).A00);
                } else {
                    if (!(jgu2 instanceof C25860CHg)) {
                        throw C18N.A16();
                    }
                    c39476Ipf = new C39476Ipf((List) ((C25860CHg) jgu2).A00);
                }
                C0WC c0wc6 = ((ImagineCanvasDataRepository) this.A02).A06;
                do {
                    value2 = c0wc6.getValue();
                    jz22 = (JZ2) value2;
                } while (!c0wc6.AH4(value2, jz22 == null ? null : ImagineCanvasDataRepository.A00(c39476Ipf, jz22)));
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36497HVq(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2136$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36497HVq(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2136$t = i;
        this.A01 = obj;
    }
}
