package p000X;

import android.bluetooth.BluetoothGatt;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.Surface;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.wearable.common.comms.rtc.hera.intf.IRawVideoSource;
import com.facebook.wearable.common.comms.rtc.hera.video.util.RawVideoFrameDistributor;
import com.facebook.wearable.datax.Service;
import com.facebook.xapp.messaging.composer.audio.event.RequestPauseRecording;
import com.facebook.xapp.messaging.composer.autocomplete.event.SuggestionErrorEvent;
import com.facebook.xapp.messaging.composer.event.ComposerEvent;
import com.facebook.xapp.messaging.composer.text.event.ComposerSendKeyEvent;
import com.facebook.xapp.messaging.polls.model.PollDetails;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.RegularImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.AoV */
/* loaded from: classes6.dex */
public final class C22611AoV extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f989$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22611AoV(Object obj, int i) {
        super(1);
        this.f989$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C22611AoV c22611AoV) {
        C24750yX.A0G(obj, 0);
        return c22611AoV.A00;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x057b  */
    /* JADX WARN: Type inference failed for: r0v103, types: [X.RzI, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v65, types: [X.RzI, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v82, types: [X.RzI, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v99, types: [X.RzI, android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r1v15, types: [X.CGB, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v17, types: [X.CG7, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v19, types: [X.CGA, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.CGC, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v26, types: [X.CG9, android.graphics.drawable.Drawable$Callback] */
    /* JADX WARN: Type inference failed for: r1v47, types: [com.facebook.xapp.messaging.composer.event.ComposerEvent] */
    /* JADX WARN: Type inference failed for: r2v14, types: [X.RzI, android.graphics.drawable.Drawable] */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        int i;
        boolean z;
        ImmutableList immutableListM410of;
        ImmutableList immutableListM410of2;
        ImmutableList immutableListM410of3;
        List listA0M;
        List listA0M2;
        List listA0M3;
        boolean z2;
        Object obj2;
        Object obj3;
        C89744Gn c89744Gn;
        C89744Gn c89744Gn2;
        CG8 cg8;
        Function0 function0;
        C24928Bnh c24928Bnh;
        Function1 function1;
        InterfaceC36410HRk interfaceC36410HRk;
        InterfaceC36410HRk interfaceC36410HRk2;
        C137236bs c137236bs;
        D90 d90;
        D90 d902;
        short s;
        SuggestionErrorEvent suggestionErrorEventA01;
        C4H5 c4h5;
        COO coo;
        switch (this.f989$t) {
            case 0:
                c89744Gn2 = ((C38433ILe) A00(obj, this)).A00;
                c89744Gn2.A00(obj);
                return C0Es.A00;
            case 1:
                c89744Gn2 = ((C38410IKh) A00(obj, this)).A00;
                c89744Gn2.A00(obj);
                return C0Es.A00;
            case 2:
                ((QRb) A00(obj, this)).A04.add(obj);
                return C0Es.A00;
            case 3:
                C51764P1g c51764P1g = (C51764P1g) obj;
                return C53977QkE.A01(c51764P1g, TimeUnit.NANOSECONDS, ((C10700Qz) A00(c51764P1g, this)).element);
            case 4:
                ((AbstractC54591RCk) this.A00).release();
                return C0Es.A00;
            case 5:
                Surface surface = (Surface) obj;
                RawVideoFrameDistributor rawVideoFrameDistributor = (RawVideoFrameDistributor) this.A00;
                IRawVideoSource.SurfaceOutput surfaceOutput = rawVideoFrameDistributor.A00;
                if (surfaceOutput != null) {
                    rawVideoFrameDistributor.removeOutput(surfaceOutput);
                    rawVideoFrameDistributor.A00 = null;
                }
                if (surface != null) {
                    IRawVideoSource.SurfaceOutput surfaceOutput2 = new IRawVideoSource.SurfaceOutput(surface);
                    rawVideoFrameDistributor.A00 = surfaceOutput2;
                    rawVideoFrameDistributor.addOutput(surfaceOutput2);
                }
                return C0Es.A00;
            case 6:
                i = 0;
                C24750yX.A0G(obj, 0);
                z = obj instanceof C25827CFr;
                if (z) {
                    Result result = (Result) this.A00;
                    C24750yX.A0G(result, i);
                    boolean zA1U = AnonymousClass001.A1U(result.A04(E2P.A00, E2Q.A00));
                    z2 = false;
                    if (zA1U) {
                        z2 = true;
                    }
                }
                return Boolean.valueOf(z2);
            case 7:
                i = 0;
                C24750yX.A0G(obj, 0);
                z = obj instanceof C25828CFs;
                if (z) {
                }
                return Boolean.valueOf(z2);
            case 8:
                CQ0 cq0 = (CQ0) obj;
                C24750yX.A0G(cq0, 0);
                if (cq0 instanceof CFo) {
                    obj2 = CFe.A00;
                } else {
                    C25827CFr c25827CFr = (C25827CFr) cq0;
                    if (C24750yX.areEqual(c25827CFr.A00, this.A00)) {
                        obj3 = c25827CFr.A01;
                        return AbstractC42006Jte.A02(obj3);
                    }
                    obj2 = CFc.A00;
                }
                return AbstractC42006Jte.A01(obj2);
            case 9:
                CQ0 cq02 = (CQ0) obj;
                C24750yX.A0G(cq02, 0);
                int i2 = ((CFo) cq02).A00;
                obj3 = this.A00;
                if (i2 != 2) {
                    ((BluetoothGatt) obj3).close();
                    return AbstractC42006Jte.A01(CFe.A00);
                }
                return AbstractC42006Jte.A02(obj3);
            case 10:
                ((BluetoothGatt) A00(obj, this)).close();
                return AbstractC42006Jte.A01(obj);
            case 11:
                Service.deallocateNative(AnonymousClass001.A07(obj));
                return C0Es.A00;
            case 12:
                UUID uuid = (UUID) obj;
                InterfaceC12540aG interfaceC12540aG = (InterfaceC12540aG) A00(uuid, this);
                C24750yX.A0G(interfaceC12540aG, 1);
                C41877Jqx c41877Jqx = new C41877Jqx();
                c41877Jqx.A00 = interfaceC12540aG;
                c41877Jqx.A01 = uuid;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c41877Jqx;
            case 13:
                C186278pj c186278pj = (C186278pj) obj;
                C24750yX.A0G(c186278pj, 0);
                C56266RzI c56266RzIA01 = c186278pj.A01(C6XB.A02);
                if (c56266RzIA01 != null) {
                    c56266RzIA01.CqC();
                    CG8 cg82 = (CG8) this.A00;
                    c56266RzIA01.setCallback(cg82);
                    cg82.A01 = c56266RzIA01;
                    cg82.A02 = true;
                    cg8 = cg82;
                    cg8.invalidateSelf();
                }
                return C0Es.A00;
            case 14:
                C186278pj c186278pj2 = (C186278pj) obj;
                C24750yX.A0G(c186278pj2, 0);
                ?? A01 = c186278pj2.A01(C6XB.A03);
                if (A01 != 0) {
                    A01.CqB(1);
                    ?? r1 = (CGB) this.A00;
                    A01.setCallback(r1);
                    r1.A01 = A01;
                    r1.A02 = true;
                    cg8 = r1;
                    cg8.invalidateSelf();
                }
                return C0Es.A00;
            case 15:
                C186278pj c186278pj3 = (C186278pj) obj;
                C24750yX.A0G(c186278pj3, 0);
                ?? r12 = (CG7) this.A00;
                C56266RzI c56266RzIA012 = c186278pj3.A01(C6XB.A06);
                if (c56266RzIA012 != null) {
                    r12.A06 = c56266RzIA012;
                    C56266RzI c56266RzIA013 = c186278pj3.A01(C6XB.A05);
                    if (c56266RzIA013 != null) {
                        r12.A05 = c56266RzIA013;
                        for (?? r0 : AbstractC93734aB.A1E(new C56266RzI[]{r12.A06, c56266RzIA013})) {
                            r0.CqC();
                            r0.setCallback(r12);
                        }
                        r12.A07 = true;
                        cg8 = r12;
                        cg8.invalidateSelf();
                    }
                }
                return C0Es.A00;
            case 16:
                C186278pj c186278pj4 = (C186278pj) obj;
                ?? r13 = (CGA) A00(c186278pj4, this);
                r13.A0A = c186278pj4.A01(C6XB.A0C);
                r13.A09 = c186278pj4.A01(C6XB.A0A);
                r13.A08 = c186278pj4.A01(C6XB.A0B);
                r13.A07 = c186278pj4.A01(C6XB.A09);
                r13.A05 = c186278pj4.A01(C6XB.A07);
                C56266RzI c56266RzIA014 = c186278pj4.A01(C6XB.A08);
                r13.A06 = c56266RzIA014;
                for (?? r02 : AbstractC22359AkK.A13(new C56266RzI[]{r13.A0A, r13.A09, r13.A08, r13.A07, r13.A05, c56266RzIA014})) {
                    r02.CqB(1);
                    r02.setCallback(r13);
                }
                C56266RzI c56266RzI = r13.A06;
                if (c56266RzI != null) {
                    c56266RzI.Cue(0.05f);
                }
                r13.A0D = true;
                cg8 = r13;
                cg8.invalidateSelf();
                return C0Es.A00;
            case 17:
                C186278pj c186278pj5 = (C186278pj) obj;
                ?? r14 = (CGC) A00(c186278pj5, this);
                r14.A08 = c186278pj5.A01(C6XB.A0I);
                r14.A07 = c186278pj5.A01(C6XB.A0G);
                r14.A06 = c186278pj5.A01(C6XB.A0H);
                r14.A05 = c186278pj5.A01(C6XB.A0F);
                r14.A03 = c186278pj5.A01(C6XB.A0D);
                C56266RzI c56266RzIA015 = c186278pj5.A01(C6XB.A0E);
                r14.A04 = c56266RzIA015;
                for (?? r03 : AbstractC22359AkK.A13(new C56266RzI[]{r14.A08, r14.A07, r14.A06, r14.A05, r14.A03, c56266RzIA015})) {
                    r03.CqC();
                    r03.setCallback(r14);
                }
                C56266RzI c56266RzI2 = r14.A04;
                if (c56266RzI2 != null) {
                    c56266RzI2.Cue(0.05f);
                }
                r14.A0B = true;
                cg8 = r14;
                cg8.invalidateSelf();
                return C0Es.A00;
            case 18:
                C186278pj c186278pj6 = (C186278pj) obj;
                C24750yX.A0G(c186278pj6, 0);
                ?? r04 = (C56266RzI) ((Map) c186278pj6.A00).get(C6XB.A04);
                if (r04 != 0) {
                    r04.CqC();
                    ?? r15 = (CG9) this.A00;
                    r04.setCallback(r15);
                    r15.A02 = r04;
                    r15.A03 = true;
                    cg8 = r15;
                    cg8.invalidateSelf();
                }
                return C0Es.A00;
            case 19:
                S3W s3w = (S3W) obj;
                C136316aD c136316aD = (C136316aD) A00(s3w, this);
                if (s3w.equals(c136316aD.A00)) {
                    c136316aD.A00 = null;
                    c136316aD.A01.A00(s3w);
                }
                return C0Es.A00;
            case 20:
                Map mapA0y = AbstractC22355AkG.A0y(obj);
                InterfaceC44356KvJ interfaceC44356KvJ = ((C209489xe) this.A00).A07;
                if (interfaceC44356KvJ != null) {
                    interfaceC44356KvJ.Bnd(EnumC39805IvC.A04, mapA0y);
                }
                return C0Es.A00;
            case 21:
                function0 = ((C9LS) this.A00).A02;
                function0.invoke();
                return C0Es.A00;
            case 22:
                AbstractC22352AkD.A1Q(this.A00);
                return C0Es.A00;
            case 23:
                ECS ecsA0e = AbstractC22352AkD.A0e(obj);
                if (ecsA0e == null) {
                    return C17700kr.A00;
                }
                C066307b c066307bA09 = AbstractC066207a.A09(0, C18N.A04(ecsA0e));
                ArrayList arrayListA1R = AnonymousClass177.A1R(c066307bA09);
                Iterator it = c066307bA09.iterator();
                while (it.hasNext()) {
                    int iA03 = AbstractC22352AkD.A03(it);
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    ImmutableList.m410of();
                    long jA07 = AbstractC22353AkE.A07(ecsA0e, iA03, 0);
                    long j = ecsA0e.mResultSet.getLong(iA03, 1);
                    String strA0o = AbstractC22357AkI.A0o(ecsA0e, iA03);
                    C2N6.A07(strA0o, "optionText");
                    int iA02 = AbstractC22357AkI.A02(ecsA0e, iA03);
                    Long nullableLong = ecsA0e.mResultSet.getNullableLong(iA03, 6);
                    boolean zA1Y = AbstractC22361AkM.A1Y(ecsA0e.mResultSet, iA03, 7);
                    String strA0u = AbstractC22357AkI.A0u(ecsA0e, iA03);
                    boolean z3 = ecsA0e.mResultSet.getBoolean(iA03, 13);
                    String strA0y = AbstractC22357AkI.A0y(ecsA0e, iA03);
                    if (strA0y == null || (listA0M3 = AbstractC18130li.A0M(strA0y, new char[]{','}, 0)) == null) {
                        immutableListM410of = ImmutableList.m410of();
                    } else {
                        immutableListM410of = ImmutableList.copyOf((Iterable) listA0M3);
                        C24750yX.A0C(immutableListM410of);
                    }
                    C2N6.A07(immutableListM410of, "voterIds");
                    String strA0z = AbstractC22357AkI.A0z(ecsA0e, iA03);
                    if (strA0z == null || (listA0M2 = AbstractC18130li.A0M(strA0z, new char[]{','}, 0)) == null) {
                        immutableListM410of2 = ImmutableList.m410of();
                    } else {
                        immutableListM410of2 = ImmutableList.copyOf((Iterable) listA0M2);
                        C24750yX.A0C(immutableListM410of2);
                    }
                    C2N6.A07(immutableListM410of2, "voterNames");
                    String strA10 = AbstractC22357AkI.A10(ecsA0e, iA03);
                    if (strA10 == null || (listA0M = AbstractC18130li.A0M(strA10, new char[]{','}, 0)) == null) {
                        immutableListM410of3 = ImmutableList.m410of();
                    } else {
                        ImmutableList.Builder builder = ImmutableList.builder();
                        Iterator it2 = listA0M.iterator();
                        while (it2.hasNext()) {
                            Uri uriA04 = null;
                            try {
                                uriA04 = C0C4.A04(AnonymousClass001.A0h(it2));
                            } catch (SecurityException | UnsupportedOperationException unused) {
                            }
                            if (uriA04 != null) {
                                builder.add((Object) uriA04);
                            }
                        }
                        immutableListM410of3 = C1C4.A01(builder);
                    }
                    C2N6.A07(immutableListM410of3, "voterUris");
                    arrayListA1R.add(new PollDetails(immutableListM410of, immutableListM410of2, immutableListM410of3, nullableLong, strA0o, strA0u, C18P.A03(ecsA0e.mResultSet.getNullableInteger(iA03, 11)), iA02, j, jA07, z3, zA1Y));
                }
                return arrayListA1R;
            case 24:
                return C0Es.A00;
            case 25:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 26:
                c24928Bnh = (C24928Bnh) this.A00;
                function1 = c24928Bnh.A01;
                function1.invoke(c24928Bnh.A00.A00);
                return C0Es.A00;
            case 27:
                c24928Bnh = (C24928Bnh) this.A00;
                function1 = c24928Bnh.A02;
                function1.invoke(c24928Bnh.A00.A00);
                return C0Es.A00;
            case 28:
                function0 = ((C24157BbG) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 29:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                if ((th instanceof CP3) && (interfaceC36410HRk2 = (InterfaceC36410HRk) this.A00) != null) {
                    int iA06 = C18P.A06(((CP3) th).offlineThreadingId);
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    interfaceC36410HRk2.A8U(iA06, "failure_reason", message);
                }
                if ((th instanceof CP4) && (interfaceC36410HRk = (InterfaceC36410HRk) this.A00) != null) {
                    CP4 cp4 = (CP4) th;
                    int iA062 = C18P.A06(cp4.offlineThreadingId);
                    String message2 = th.getMessage();
                    interfaceC36410HRk.A8U(iA062, "failure_reason", message2 != null ? message2 : "");
                    String str = cp4.offlineThreadingId;
                    interfaceC36410HRk.A8U(str != null ? str.hashCode() : 0, "failure_code", String.valueOf(cp4.errorCode));
                }
                return C0Es.A00;
            case 30:
                C139046fF c139046fF = (C139046fF) C272118f.A01(66259);
                if (c139046fF != null) {
                    ((C209609xw) C273418w.A0D(c139046fF.A0B)).A02(true);
                }
                C170877yM.A00(((C9O3) this.A00).A01, RequestPauseRecording.A03);
                return C0Es.A00;
            case 31:
                c89744Gn2 = ((C9MR) A00(obj, this)).A06;
                c89744Gn2.A00(obj);
                return C0Es.A00;
            case 32:
                c89744Gn2 = ((C195899Lk) A00(obj, this)).A02;
                c89744Gn2.A00(obj);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                Throwable th2 = (Throwable) obj;
                if (th2 == null) {
                    throw AnonymousClass001.A0O();
                }
                c137236bs = ((CXV) this.A00).A03;
                SuggestionErrorEvent suggestionErrorEvent = new SuggestionErrorEvent();
                suggestionErrorEvent.A00 = "ExecutionException attempting to fetch next predicted phrase";
                suggestionErrorEvent.A01 = th2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                suggestionErrorEventA01 = suggestionErrorEvent;
                AbstractC167517se.A02(c137236bs, suggestionErrorEventA01);
                return C0Es.A00;
            case 34:
                d90 = ((C24847BmO) this.A00).A02;
                if (C273418w.A0C(d90.A02).isMarkerOn(755121316) && !d90.A01) {
                    d90.A01 = true;
                    C273418w.A0C(d90.A02).markerPoint(755121316, "normal_avatar_stickers_loaded");
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                AbstractC22352AkD.A1U(this.A00, obj);
                return C0Es.A00;
            case 36:
                d90 = (D90) this.A00;
                if (C273418w.A0C(d90.A02).isMarkerOn(755121316)) {
                    d90.A01 = true;
                    C273418w.A0C(d90.A02).markerPoint(755121316, "normal_avatar_stickers_loaded");
                    break;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                ((C41998JtT) this.A00).A06();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                d902 = (D90) this.A00;
                if (C273418w.A0C(d902.A02).isMarkerOn(755121316)) {
                    s = 2;
                    D90.A01(d902, s);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                d902 = (D90) this.A00;
                if (C273418w.A0C(d902.A02).isMarkerOn(755121316)) {
                    s = 3;
                    D90.A01(d902, s);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                C170877yM c170877yM = (C170877yM) obj;
                c137236bs = (C137236bs) A00(c170877yM, this);
                suggestionErrorEventA01 = c170877yM.A01();
                AbstractC167517se.A02(c137236bs, suggestionErrorEventA01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((C24160BbJ) this.A00).A01.A03.C95();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24160BbJ c24160BbJ = (C24160BbJ) this.A00;
                c24160BbJ.A00.dismiss();
                c24160BbJ.A01.A03.Buc();
                return C0Es.A00;
            case 44:
                C41681s6 c41681s6 = (C41681s6) this.A00;
                z2 = false;
                C24750yX.A0G(c41681s6, 0);
                C1GB c1gb = c41681s6.A02;
                if (c1gb != null && (c89744Gn = ((C25433BwX) c1gb).A0B) != null) {
                    c89744Gn.A00(new C26584Cg9());
                    z2 = true;
                }
                return Boolean.valueOf(z2);
            case 45:
                c4h5 = ((Bs8) this.A00).A07;
                KeyEvent keyEvent = new KeyEvent(0, 67);
                ComposerSendKeyEvent composerSendKeyEvent = new ComposerSendKeyEvent();
                composerSendKeyEvent.A00 = keyEvent;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c4h5.ARf(composerSendKeyEvent);
                coo = COO.A05;
                c4h5.ARf(C7VI.A00(coo, RegularImmutableMap.A03));
                return C0Es.A00;
            case 46:
            case 47:
                ComposerEvent composerEventA0j = AbstractC22360AkL.A0j(obj);
                c4h5 = ((C25053Bpi) this.A00).A00;
                c4h5.ARf(composerEventA0j);
                coo = COO.A02;
                c4h5.ARf(C7VI.A00(coo, RegularImmutableMap.A03));
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                ((C27857DAn) this.A00).A07();
                return C0Es.A00;
        }
    }
}
