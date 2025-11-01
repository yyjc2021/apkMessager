package p000X;

import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.messaging.encryptedbackups.onetimecode.restoreflow.viewmodel.EbOneTimeCodeRestoreViewModel;
import com.facebook.messaging.model.threads.ThreadCustomization;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.messaging.montage.common.model.ResourceCoroutineExtKt;
import com.facebook.messaging.quicksnap.data.model.MsgrQuicksnapAudienceList;
import com.facebook.messaging.threadview.summary.repository.MetaAiThreadSummaryRepository;
import com.facebook.messaging.wearable.callengine.WarpMessengerCallEngine;
import com.facebook.p104rp.platform.metaai.rsys.MetaAiRsysSdkRealTimeSession;
import com.facebook.user.model.User;
import com.facebook.wearable.common.comms.hera.shared.context.HeraContext;
import com.facebook.wearable.common.comms.hera.shared.engine.WarpEngineConsensusPrimaryWithConnectionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudio;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioProxy;
import com.meta.wearable.comms.calling.hera.engine.audio.FeatureAudioTelemetryProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCamera;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraInfraProxy;
import com.meta.wearable.comms.calling.hera.engine.camera.FeatureCameraProviderProxy;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatar;
import com.meta.wearable.comms.calling.hera.engine.codecavatar.FeatureCodecAvatarProxy;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCore;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreProxy;
import com.meta.wearable.comms.calling.hera.engine.core.FeatureCoreTelemetryProxy;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDevice;
import com.meta.wearable.comms.calling.hera.engine.device.FeatureDeviceProxy;
import com.meta.wearable.comms.calling.hera.engine.video.FeatureVideo;
import com.meta.wearable.comms.calling.hera.engine.video.FeatureVideoProxy;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.AkY */
/* loaded from: classes6.dex */
public final class C22372AkY extends C0NU implements Function3 {

    /* renamed from: $t */
    public final int f856$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22372AkY(int i, InterfaceC09350Kg interfaceC09350Kg) {
        super(3, interfaceC09350Kg);
        this.f856$t = i;
    }

    public static C18B A00(InterfaceC17500kW interfaceC17500kW, int i) {
        return new C18B(new C22372AkY(i, null), interfaceC17500kW);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0084 A[RETURN] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0082 -> B:49:0x0048). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static java.lang.Object A01(java.lang.Object r12, p000X.C22372AkY r13) {
        /*
            X.0AY r4 = p000X.C0AY.A02
            int r0 = r13.A00
            r1 = 4
            r11 = 3
            r6 = 2
            r5 = 1
            if (r0 == 0) goto L17
            if (r0 == r5) goto L63
            if (r0 == r6) goto L3d
            if (r0 == r11) goto L90
            if (r0 == r1) goto L90
            java.lang.IllegalStateException r0 = p000X.AnonymousClass001.A0N()
            throw r0
        L17:
            p000X.C0AX.A01(r12)
            java.lang.Object r2 = r13.A01
            X.0kT r2 = (p000X.InterfaceC17470kT) r2
            java.lang.Object r3 = r13.A02
            X.4CT r3 = (p000X.C4CT) r3
            boolean r0 = r3 instanceof p000X.C43301vK
            r10 = 0
            if (r0 == 0) goto L85
            r0 = r3
            X.1vK r0 = (p000X.C43301vK) r0
            long r0 = r0.A00
            r8 = 0
            int r7 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r7 > 0) goto L48
            r13.A01 = r10
            r13.A00 = r11
            java.lang.Object r0 = r2.emit(r10, r13)
            if (r0 != r4) goto L93
            return r4
        L3d:
            java.lang.Object r3 = r13.A02
            X.4CT r3 = (p000X.C4CT) r3
            java.lang.Object r2 = r13.A01
            X.0kT r2 = (p000X.InterfaceC17470kT) r2
            p000X.C0AX.A01(r12)
        L48:
            long r7 = android.os.SystemClock.uptimeMillis()
            r0 = r3
            X.1vK r0 = (p000X.C43301vK) r0
            long r0 = r0.A00
            long r7 = r7 - r0
            java.lang.Long r0 = p000X.AbstractC22352AkD.A0l(r7)
            r13.A01 = r2
            r13.A02 = r3
            r13.A00 = r5
            java.lang.Object r0 = r2.emit(r0, r13)
            if (r0 != r4) goto L6e
            return r4
        L63:
            java.lang.Object r3 = r13.A02
            X.4CT r3 = (p000X.C4CT) r3
            java.lang.Object r2 = r13.A01
            X.0kT r2 = (p000X.InterfaceC17470kT) r2
            p000X.C0AX.A01(r12)
        L6e:
            X.06q r0 = p000X.C06q.A08
            long r0 = p000X.AbstractC065506r.A02(r0, r5)
            long r0 = p000X.C065606s.A04(r0)
            r13.A01 = r2
            r13.A02 = r3
            r13.A00 = r6
            java.lang.Object r0 = p000X.AbstractC43451vZ.A01(r13, r0)
            if (r0 != r4) goto L48
            return r4
        L85:
            r13.A01 = r10
            r13.A00 = r1
            java.lang.Object r0 = r2.emit(r10, r13)
            if (r0 != r4) goto L93
            return r4
        L90:
            p000X.C0AX.A01(r12)
        L93:
            X.0Es r4 = p000X.C0Es.A00
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p000X.C22372AkY.A01(java.lang.Object, X.AkY):java.lang.Object");
    }

    public static Object A02(Object obj, C22372AkY c22372AkY) {
        if (c22372AkY.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        HT4 ht4 = (HT4) c22372AkY.A01;
        E6V e6v = (E6V) c22372AkY.A02;
        if (e6v instanceof BVL) {
            if (ht4 != null) {
                ThreadSummary threadSummary = (ThreadSummary) ((BVL) e6v).A00;
                C24750yX.A0G(threadSummary, 0);
                C2MQ c2mq = new C2MQ(threadSummary);
                c2mq.A1s = ht4.A0t(1930845088);
                ThreadCustomization threadCustomizationBIp = threadSummary.BIp();
                C24750yX.A0C(threadCustomizationBIp);
                c2mq.A07(new ThreadCustomization(threadCustomizationBIp.A00, threadCustomizationBIp.A01, threadCustomizationBIp.A02));
                c2mq.A02 = AnonymousClass001.A1P(ht4.getBooleanValue(789942935) ? 1 : 0, 1) ? 1 : 0;
                c2mq.A1Q = Integer.valueOf(ht4.A0h(PhB.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 1248008426) == PhB.DISABLED ? 1 : 0);
                ThreadSummary threadSummary2 = new ThreadSummary(c2mq);
                BVL bvl = new BVL();
                bvl.A00 = threadSummary2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return bvl;
            }
        } else if (e6v instanceof C28103DLz) {
            return C28103DLz.A00;
        }
        return DM0.A00;
    }

    public static Object A03(Object obj, C22372AkY c22372AkY) {
        String str;
        if (c22372AkY.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        BQM bqm = (BQM) c22372AkY.A01;
        List list = (List) c22372AkY.A02;
        CZI cziA00 = D2Q.A00(bqm);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        for (Object obj2 : list) {
            BQM bqm2 = (BQM) obj2;
            String str2 = bqm2.A02;
            if (str2 != null && str2.length() != 0 && (str = bqm2.A03) != null && str.length() != 0) {
                arrayListA0t.add(obj2);
            }
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(arrayListA0t);
        Iterator it = arrayListA0t.iterator();
        while (it.hasNext()) {
            CZI cziA002 = D2Q.A00((BQM) it.next());
            if (cziA002 == null) {
                throw AnonymousClass001.A0O();
            }
            arrayListA1R.add(cziA002);
        }
        C27631Cyx c27631Cyx = new C27631Cyx();
        c27631Cyx.A00 = cziA00;
        c27631Cyx.A01 = arrayListA1R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27631Cyx;
    }

    public static Object A04(Object obj, C22372AkY c22372AkY) {
        if (c22372AkY.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) c22372AkY.A01;
        BTQ btq = (BTQ) c22372AkY.A02;
        List list = (List) btq.A02;
        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(list));
        for (Object obj2 : list) {
            linkedHashMapA0s.put(((MsgrQuicksnapAudienceList) obj2).A02, obj2);
        }
        return ResourceCoroutineExtKt.A01(abstractC26039CPi) == null ? new C4W(btq.A00) : ResourceCoroutineExtKt.A00(abstractC26039CPi, new C22667ApT(15, linkedHashMapA0s, btq, btq.A01));
    }

    public static Object A05(Object obj, C22372AkY c22372AkY) {
        if (c22372AkY.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        AbstractC26039CPi abstractC26039CPi = (AbstractC26039CPi) c22372AkY.A01;
        Set set = (Set) c22372AkY.A02;
        List list = (List) ResourceCoroutineExtKt.A01(abstractC26039CPi);
        if (list == null) {
            return C17700kr.A00;
        }
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            User userA0Z = C18N.A0Z(it);
            String str = userA0Z.A17;
            C24750yX.A0C(str);
            String strA0y = AbstractC22358AkJ.A0y(userA0Z);
            String strA06 = userA0Z.A06();
            boolean zContains = set.contains(str);
            C5P c5p = new C5P();
            c5p.A00 = str;
            c5p.A01 = strA0y;
            c5p.A02 = strA06;
            c5p.A03 = zContains;
            c5p.A04 = false;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c5p);
        }
        return arrayListA1R;
    }

    public static Object A06(Object obj, C22372AkY c22372AkY) {
        Object value;
        BR9 br9;
        if (c22372AkY.A00 != 0) {
            throw AnonymousClass001.A0N();
        }
        C0AX.A01(obj);
        Object obj2 = c22372AkY.A01;
        C0WC c0wc = ((C23139Axq) c22372AkY.A02).A0D;
        do {
            value = c0wc.getValue();
            br9 = (BR9) value;
        } while (!c0wc.AH4(value, BR9.A00(br9.A03, br9.A02, br9.A01, br9.A00, false)));
        if (obj2 == null) {
            C23139Axq c23139Axq = (C23139Axq) c22372AkY.A02;
            C140706i8 c140706i8A0g = AbstractC22356AkH.A0g(c23139Axq);
            c140706i8A0g.A00.A01(C0RG.A0N, null, null, c23139Axq.A07, null, 5L, 22L);
        }
        return C0Es.A00;
    }

    /* JADX WARN: Code restructure failed: missing block: B:184:0x015f, code lost:
    
        if (r0 == r2) goto L185;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object A07(Object obj, C22372AkY c22372AkY, int i) throws Throwable {
        Object objA0t;
        Object value;
        BR9 br9;
        Object obj2;
        Object objInvoke;
        InterfaceC17470kT interfaceC17470kT;
        Object ko3;
        C0AY c0ay;
        switch (i) {
            case 25:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C23139Axq c23139Axq = (C23139Axq) c22372AkY.A02;
                AbstractC22356AkH.A0g(c23139Axq).A00.A01(C0RG.A0N, null, null, c23139Axq.A07, null, 4L, 22L);
                String string = ((C23139Axq) c22372AkY.A02).A01.getString(2132034530);
                C0WC c0wc = ((C23139Axq) c22372AkY.A02).A0D;
                do {
                    value = c0wc.getValue();
                    br9 = (BR9) value;
                } while (!c0wc.AH4(value, BR9.A00(null, br9.A02, string, br9.A00, br9.A04)));
                return C0Es.A00;
            case 26:
            case 28:
            case 31:
            case 32:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
            case 34:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
            default:
                C0AY c0ay2 = C0AY.A02;
                int i2 = c22372AkY.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC17470kT = (InterfaceC17470kT) c22372AkY.A01;
                ko3 = new C4V(null, (Throwable) c22372AkY.A02);
                c22372AkY.A01 = null;
                c22372AkY.A00 = 1;
                c0ay = c0ay2;
                objInvoke = interfaceC17470kT.emit(ko3, c22372AkY);
                obj2 = c0ay;
                break;
            case 27:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Throwable th = (Throwable) c22372AkY.A01;
                MetaAiThreadSummaryRepository metaAiThreadSummaryRepository = (MetaAiThreadSummaryRepository) c22372AkY.A02;
                if (th == null) {
                    D8O.A00(metaAiThreadSummaryRepository.A08, "last_token_received");
                } else {
                    D8O d8o = metaAiThreadSummaryRepository.A08;
                    if (!(th instanceof CancellationException)) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = "Missing error message";
                        }
                        D8O.A01(d8o, "query_failure_reason", message);
                    }
                }
                D8O.A00(((MetaAiThreadSummaryRepository) c22372AkY.A02).A08, "summary_request_end");
                return C0Es.A00;
            case 29:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                obj2 = c22372AkY.A01;
                Object obj3 = c22372AkY.A02;
                if ((obj3 instanceof C25812CDy) || (obj3 instanceof C25811CDx)) {
                    return obj2;
                }
                return null;
            case 30:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj4 = c22372AkY.A01;
                objA0t = c22372AkY.A02;
                return objA0t == 0 ? obj4 : objA0t;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                return A01(obj, c22372AkY);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                obj2 = (List) c22372AkY.A01;
                String str = (String) c22372AkY.A02;
                if (str.length() != 0) {
                    objA0t = AnonymousClass001.A0t();
                    for (Object obj5 : obj2) {
                        if (AbstractC18130li.A0V(((BTE) obj5).A03, str, true)) {
                            objA0t.add(obj5);
                        }
                    }
                }
                return obj2;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay3 = C0AY.A02;
                int i3 = c22372AkY.A00;
                if (i3 != 0) {
                    if (i3 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                K2C k2c = ((K2D) c22372AkY.A02).A00;
                Function2 function2 = (Function2) c22372AkY.A01;
                c22372AkY.A00 = 1;
                objInvoke = function2.invoke(k2c, c22372AkY);
                obj2 = c0ay3;
                break;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                C37464HrD.A04((C37464HrD) c22372AkY.A02);
                ((C0BN) c22372AkY.A01).element = true;
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return C18N.A17(c22372AkY.A01, c22372AkY.A02);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            case 44:
            case 45:
            case 46:
                C0AY c0ay4 = C0AY.A02;
                int i4 = c22372AkY.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                interfaceC17470kT = (InterfaceC17470kT) c22372AkY.A01;
                ko3 = new KO3(c22372AkY.A02.toString());
                c22372AkY.A01 = null;
                c22372AkY.A00 = 1;
                c0ay = c0ay4;
                objInvoke = interfaceC17470kT.emit(ko3, c22372AkY);
                obj2 = c0ay;
                break;
            case 47:
                return A03(obj, c22372AkY);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            case 49:
                if (c22372AkY.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Throwable th2 = (Throwable) c22372AkY.A01;
                C42017Jtt c42017Jtt = ((WriteSuggestionsRepository) c22372AkY.A02).A03;
                C42017Jtt.A00(c42017Jtt);
                C42017Jtt.A01(c42017Jtt);
                throw th2;
        }
    }

    @NeverInline
    public static C0BC A08(InterfaceC17500kW interfaceC17500kW, InterfaceC17500kW interfaceC17500kW2, int i) {
        return C0BB.A01(new C22372AkY(i, null), interfaceC17500kW, interfaceC17500kW2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        InterfaceC09350Kg interfaceC09350Kg;
        int i;
        C22372AkY c22372AkY;
        InterfaceC09350Kg interfaceC09350Kg2;
        Object obj4;
        Object obj5;
        int i2;
        InterfaceC09350Kg interfaceC09350Kg3;
        Object obj6;
        int i3;
        InterfaceC09350Kg interfaceC09350Kg4;
        Object obj7;
        int i4;
        switch (this.f856$t) {
            case 0:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 0;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 1:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 1;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 2:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 2;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 3:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 3;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 4:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 4;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 5:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 5;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 6:
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 6;
                c22372AkY = new C22372AkY(obj4, obj5, interfaceC09350Kg2, i2);
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 7:
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 7;
                c22372AkY = new C22372AkY(obj4, obj5, interfaceC09350Kg2, i2);
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 8:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 8;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 9:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 9;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 10:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 10;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 11:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 11;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 12:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 12;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 13:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 13;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 14:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 14;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 15:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 15;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 16:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 16;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 17:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 17;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 18:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 18;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 19:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 19;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 20:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 20;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 21:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 21;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 22:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 22;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 23:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 23;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 24:
                obj = obj2;
                interfaceC09350Kg3 = (InterfaceC09350Kg) obj3;
                obj6 = this.A02;
                i3 = 24;
                c22372AkY = new C22372AkY(obj6, interfaceC09350Kg3, i3);
                c22372AkY.A01 = obj;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 25:
                obj = obj2;
                interfaceC09350Kg3 = (InterfaceC09350Kg) obj3;
                obj6 = this.A02;
                i3 = 25;
                c22372AkY = new C22372AkY(obj6, interfaceC09350Kg3, i3);
                c22372AkY.A01 = obj;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 26:
                obj = obj2;
                interfaceC09350Kg3 = (InterfaceC09350Kg) obj3;
                obj6 = this.A02;
                i3 = 26;
                c22372AkY = new C22372AkY(obj6, interfaceC09350Kg3, i3);
                c22372AkY.A01 = obj;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 27:
                obj = obj2;
                interfaceC09350Kg3 = (InterfaceC09350Kg) obj3;
                obj6 = this.A02;
                i3 = 27;
                c22372AkY = new C22372AkY(obj6, interfaceC09350Kg3, i3);
                c22372AkY.A01 = obj;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 28:
                interfaceC09350Kg3 = (InterfaceC09350Kg) obj3;
                obj6 = this.A02;
                i3 = 28;
                c22372AkY = new C22372AkY(obj6, interfaceC09350Kg3, i3);
                c22372AkY.A01 = obj;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 29:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 29;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 30:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 30;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 31:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 31;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 32:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 32;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 33;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 34:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 34;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 35;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 36:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 36;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 37;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 38;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 39;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 40;
                c22372AkY = new C22372AkY(obj4, obj5, interfaceC09350Kg2, i2);
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                interfaceC09350Kg2 = (InterfaceC09350Kg) obj3;
                obj4 = this.A02;
                obj5 = this.A01;
                i2 = 41;
                c22372AkY = new C22372AkY(obj4, obj5, interfaceC09350Kg2, i2);
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 42;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 43;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 44:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 44;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 45:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 45;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 46:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 46;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case 47:
                interfaceC09350Kg = (InterfaceC09350Kg) obj3;
                i = 47;
                c22372AkY = new C22372AkY(i, interfaceC09350Kg);
                c22372AkY.A01 = obj;
                c22372AkY.A02 = obj2;
                return c22372AkY.invokeSuspend(C0Es.A00);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                interfaceC09350Kg4 = (InterfaceC09350Kg) obj3;
                obj7 = this.A02;
                i4 = 48;
                C22372AkY c22372AkY2 = new C22372AkY(obj7, interfaceC09350Kg4, i4);
                c22372AkY2.A01 = obj2;
                c22372AkY2.invokeSuspend(C0Es.A00);
                throw null;
            default:
                interfaceC09350Kg4 = (InterfaceC09350Kg) obj3;
                obj7 = this.A02;
                i4 = 49;
                C22372AkY c22372AkY22 = new C22372AkY(obj7, interfaceC09350Kg4, i4);
                c22372AkY22.A01 = obj2;
                c22372AkY22.invokeSuspend(C0Es.A00);
                throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:390:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0215 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:406:0x022e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:549:0x04e4 A[RETURN] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        C0AY c0ay;
        MMO mmo;
        Object objEmit;
        Object obj2;
        C22645Ap7 c22645Ap7;
        C36565HYs c36565HYs;
        FeatureVideo featureVideo;
        FeatureDevice featureDevice;
        FeatureCamera featureCamera;
        String strA00;
        FeatureCore featureCore;
        HZB hzb;
        String strA002;
        InterfaceC17500kW anonymousClass187;
        InterfaceC17500kW anonymousClass1872;
        InterfaceC17500kW interfaceC17500kW;
        InterfaceC17500kW interfaceC17500kW2;
        InterfaceC17500kW interfaceC17500kW3;
        int i = this.f856$t;
        switch (i) {
            case 0:
                c0ay = C0AY.A02;
                int i2 = this.A00;
                if (i2 != 0) {
                    if (i2 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT = (InterfaceC17470kT) this.A01;
                MMO[] mmoArr = (MMO[]) ((Object[]) this.A02);
                int length = mmoArr.length;
                int i3 = 0;
                while (true) {
                    if (i3 < length) {
                        mmo = mmoArr[i3];
                        if (C24750yX.areEqual(mmo, C111395Kh.A00)) {
                            i3++;
                        } else if (mmo == null) {
                        }
                    }
                }
                mmo = C111395Kh.A00;
                this.A00 = 1;
                objEmit = interfaceC17470kT.emit(mmo, this);
                if (objEmit == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj3 = this.A01;
                Object obj4 = this.A02;
                return (obj3 == null || obj4 == null) ? C17700kr.A00 : obj4;
            case 2:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                Object obj5 = this.A01;
                C22456Alw c22456Alw = (C22456Alw) this.A02;
                return new BTR(c22456Alw != null ? c22456Alw.A0J : null, obj5, 4);
            case 3:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                obj2 = this.A01;
                if (this.A02 == null) {
                    return null;
                }
                return obj2;
            case 4:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                List list = (List) this.A01;
                obj2 = null;
                if (this.A02 != null && list != null && (c22645Ap7 = (C22645Ap7) AbstractC12100Xa.A0V(list)) != null) {
                    return c22645Ap7.A02;
                }
                return obj2;
            case 5:
                return A02(obj, this);
            case 6:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((C27362CtR) this.A02).A07.remove(this.A01);
                if (((C27362CtR) this.A02).A07.isEmpty()) {
                    ((C27362CtR) this.A02).A02.DGl();
                }
                return C0Es.A00;
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                ((EbOneTimeCodeRestoreViewModel) this.A02).A0K.D60(null);
                ((EbOneTimeCodeRestoreViewModel) this.A02).A0T.D60(null);
                C1GT.A00(((EbOneTimeCodeRestoreViewModel) this.A02).A0F, ((C4D0) this.A01).getCoroutineContext().get(InterfaceC880948m.A00), null);
                return C0Es.A00;
            case 8:
            case 9:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 25:
            case 27:
            case 29:
            case 30:
            default:
                return A07(obj, this, i);
            case 10:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(obj);
                return AbstractC061104s.A01(this.A02, (Set) this.A01);
            case 12:
                return A05(obj, this);
            case 23:
                return A04(obj, this);
            case 24:
            case 26:
                return A06(obj, this);
            case 28:
                C0AY c0ay2 = C0AY.A02;
                switch (this.A00) {
                    case 0:
                        C0AX.A01(obj);
                        c36565HYs = (C36565HYs) this.A01;
                        WarpEngineConsensusPrimaryWithConnectionImpl warpEngineConsensusPrimaryWithConnectionImpl = ((WarpMessengerCallEngine) this.A02).A0J;
                        this.A01 = c36565HYs;
                        this.A00 = 1;
                        if (C36565HYs.A00(this, warpEngineConsensusPrimaryWithConnectionImpl, c36565HYs) == c0ay2) {
                            return c0ay2;
                        }
                        hzb = ((WarpMessengerCallEngine) this.A02).A0S;
                        this.A01 = c36565HYs;
                        this.A00 = 2;
                        if (C36565HYs.A00(this, hzb, c36565HYs) == c0ay2) {
                            return c0ay2;
                        }
                        C51220OnS c51220OnS = ((WarpMessengerCallEngine) this.A02).A0V;
                        this.A01 = c36565HYs;
                        this.A00 = 3;
                        obj = C36565HYs.A00(this, c51220OnS, c36565HYs);
                        if (obj == c0ay2) {
                            return c0ay2;
                        }
                        C51220OnS c51220OnS2 = (C51220OnS) obj;
                        FeatureCoreProxy featureCoreProxy = ((WarpMessengerCallEngine) this.A02).A0G.A0I;
                        C24750yX.A0G(featureCoreProxy, 0);
                        featureCore = c51220OnS2.A00;
                        if (featureCore != null) {
                            featureCore.setProxy(featureCoreProxy);
                            FeatureCoreTelemetryProxy coreTelemetryProxy = ((WarpMessengerCallEngine) this.A02).A0H.getCoreTelemetryProxy();
                            C24750yX.A0G(coreTelemetryProxy, 0);
                            FeatureCore featureCore2 = c51220OnS2.A00;
                            if (featureCore2 != null) {
                                featureCore2.setTelemetryProxy(coreTelemetryProxy);
                                C51221OnT c51221OnT = ((WarpMessengerCallEngine) this.A02).A0P;
                                this.A01 = c36565HYs;
                                this.A00 = 4;
                                obj = C36565HYs.A00(this, c51221OnT, c36565HYs);
                                if (obj == c0ay2) {
                                    return c0ay2;
                                }
                                C51221OnT c51221OnT2 = (C51221OnT) obj;
                                HeraContext heraContext = ((WarpMessengerCallEngine) this.A02).A0I;
                                Map map = C08O.A03;
                                strA00 = AbstractC069208n.A00(FeatureAudioProxy.class);
                                if (strA00 != null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                FeatureAudioProxy featureAudioProxy = (FeatureAudioProxy) heraContext.getObject(strA00);
                                if (featureAudioProxy == null) {
                                    featureAudioProxy = ((WarpMessengerCallEngine) this.A02).A0G.A0E;
                                }
                                C24750yX.A0G(featureAudioProxy, 0);
                                FeatureAudio featureAudio = c51221OnT2.A00;
                                if (featureAudio != null) {
                                    featureAudio.setProxy(featureAudioProxy);
                                    FeatureAudioTelemetryProxy audioTelemetryProxy = ((WarpMessengerCallEngine) this.A02).A0H.getAudioTelemetryProxy();
                                    C24750yX.A0G(audioTelemetryProxy, 0);
                                    FeatureAudio featureAudio2 = c51221OnT2.A00;
                                    if (featureAudio2 != null) {
                                        featureAudio2.setTelemetryProxy(audioTelemetryProxy);
                                        C51227Onf c51227Onf = ((WarpMessengerCallEngine) this.A02).A0T;
                                        this.A01 = c36565HYs;
                                        this.A00 = 5;
                                        obj = C36565HYs.A00(this, c51227Onf, c36565HYs);
                                        if (obj == c0ay2) {
                                            return c0ay2;
                                        }
                                        C51227Onf c51227Onf2 = (C51227Onf) obj;
                                        featureCamera = c51227Onf2.A00;
                                        if (featureCamera != null) {
                                            featureCamera.setIsPrimary(true);
                                            FeatureCameraInfraProxy featureCameraInfraProxy = ((WarpMessengerCallEngine) this.A02).A0G.A0F;
                                            C24750yX.A0G(featureCameraInfraProxy, 0);
                                            FeatureCamera featureCamera2 = c51227Onf2.A00;
                                            if (featureCamera2 != null) {
                                                featureCamera2.setInfraProxy(featureCameraInfraProxy);
                                                HeraContext heraContext2 = ((WarpMessengerCallEngine) this.A02).A0I;
                                                Map map2 = C08O.A03;
                                                String strA003 = AbstractC069208n.A00(FeatureCameraProviderProxy.class);
                                                if (strA003 == null) {
                                                    throw AnonymousClass001.A0P("Required value was null.");
                                                }
                                                FeatureCameraProviderProxy featureCameraProviderProxy = (FeatureCameraProviderProxy) heraContext2.getObject(strA003);
                                                if (featureCameraProviderProxy == null) {
                                                    featureCameraProviderProxy = ((WarpMessengerCallEngine) this.A02).A0G.A0G;
                                                }
                                                C24750yX.A0G(featureCameraProviderProxy, 0);
                                                FeatureCamera featureCamera3 = c51227Onf2.A00;
                                                if (featureCamera3 != null) {
                                                    featureCamera3.setProviderProxy(featureCameraProviderProxy);
                                                    C51219OnR c51219OnR = ((WarpMessengerCallEngine) this.A02).A0W;
                                                    this.A01 = c36565HYs;
                                                    this.A00 = 6;
                                                    obj = C36565HYs.A00(this, c51219OnR, c36565HYs);
                                                    if (obj == c0ay2) {
                                                        return c0ay2;
                                                    }
                                                    FeatureDeviceProxy featureDeviceProxy = ((WarpMessengerCallEngine) this.A02).A0M;
                                                    C24750yX.A0G(featureDeviceProxy, 0);
                                                    featureDevice = ((C51219OnR) obj).A00;
                                                    if (featureDevice != null) {
                                                        C24750yX.A0O("featureDevice");
                                                        throw C0RU.createAndThrow();
                                                    }
                                                    featureDevice.setProxy(featureDeviceProxy);
                                                    C51228Ong c51228Ong = ((WarpMessengerCallEngine) this.A02).A0X;
                                                    this.A01 = c36565HYs;
                                                    this.A00 = 7;
                                                    obj = C36565HYs.A00(this, c51228Ong, c36565HYs);
                                                    if (obj == c0ay2) {
                                                        return c0ay2;
                                                    }
                                                    C51228Ong c51228Ong2 = (C51228Ong) obj;
                                                    featureVideo = c51228Ong2.A00;
                                                    if (featureVideo != null) {
                                                        featureVideo.setIsPrimary(true);
                                                        HeraContext heraContext3 = ((WarpMessengerCallEngine) this.A02).A0I;
                                                        Map map3 = C08O.A03;
                                                        String strA004 = AbstractC069208n.A00(FeatureVideoProxy.class);
                                                        if (strA004 == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        FeatureVideoProxy featureVideoProxy = (FeatureVideoProxy) heraContext3.getObject(strA004);
                                                        if (featureVideoProxy == null) {
                                                            throw AnonymousClass001.A0P("Required value was null.");
                                                        }
                                                        FeatureVideo featureVideo2 = c51228Ong2.A00;
                                                        if (featureVideo2 != null) {
                                                            featureVideo2.setProxy(featureVideoProxy);
                                                            C51226One c51226One = ((WarpMessengerCallEngine) this.A02).A0U;
                                                            this.A01 = null;
                                                            this.A00 = 8;
                                                            obj = C36565HYs.A00(this, c51226One, c36565HYs);
                                                            if (obj == c0ay2) {
                                                                return c0ay2;
                                                            }
                                                            C51226One c51226One2 = (C51226One) obj;
                                                            HeraContext heraContext4 = ((WarpMessengerCallEngine) this.A02).A0I;
                                                            Map map4 = C08O.A03;
                                                            strA002 = AbstractC069208n.A00(FeatureCodecAvatarProxy.class);
                                                            if (strA002 != null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            FeatureCodecAvatarProxy featureCodecAvatarProxy = (FeatureCodecAvatarProxy) heraContext4.getObject(strA002);
                                                            if (featureCodecAvatarProxy == null) {
                                                                throw AnonymousClass001.A0P("Required value was null.");
                                                            }
                                                            FeatureCodecAvatar featureCodecAvatar = c51226One2.A00;
                                                            if (featureCodecAvatar == null) {
                                                                C24750yX.A0O("featureCodecAvatar");
                                                                throw C0RU.createAndThrow();
                                                            }
                                                            featureCodecAvatar.setProxy(featureCodecAvatarProxy);
                                                            return C0Es.A00;
                                                        }
                                                    }
                                                    C24750yX.A0O("featureVideo");
                                                    throw C0RU.createAndThrow();
                                                }
                                            }
                                        }
                                        C24750yX.A0O("featureCamera");
                                        throw C0RU.createAndThrow();
                                    }
                                }
                                C24750yX.A0O("featureAudio");
                                throw C0RU.createAndThrow();
                            }
                        }
                        C24750yX.A0O("featureCore");
                        throw C0RU.createAndThrow();
                    case 1:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        hzb = ((WarpMessengerCallEngine) this.A02).A0S;
                        this.A01 = c36565HYs;
                        this.A00 = 2;
                        if (C36565HYs.A00(this, hzb, c36565HYs) == c0ay2) {
                        }
                        C51220OnS c51220OnS3 = ((WarpMessengerCallEngine) this.A02).A0V;
                        this.A01 = c36565HYs;
                        this.A00 = 3;
                        obj = C36565HYs.A00(this, c51220OnS3, c36565HYs);
                        if (obj == c0ay2) {
                        }
                        C51220OnS c51220OnS22 = (C51220OnS) obj;
                        FeatureCoreProxy featureCoreProxy2 = ((WarpMessengerCallEngine) this.A02).A0G.A0I;
                        C24750yX.A0G(featureCoreProxy2, 0);
                        featureCore = c51220OnS22.A00;
                        if (featureCore != null) {
                        }
                        C24750yX.A0O("featureCore");
                        throw C0RU.createAndThrow();
                    case 2:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        C51220OnS c51220OnS32 = ((WarpMessengerCallEngine) this.A02).A0V;
                        this.A01 = c36565HYs;
                        this.A00 = 3;
                        obj = C36565HYs.A00(this, c51220OnS32, c36565HYs);
                        if (obj == c0ay2) {
                        }
                        C51220OnS c51220OnS222 = (C51220OnS) obj;
                        FeatureCoreProxy featureCoreProxy22 = ((WarpMessengerCallEngine) this.A02).A0G.A0I;
                        C24750yX.A0G(featureCoreProxy22, 0);
                        featureCore = c51220OnS222.A00;
                        if (featureCore != null) {
                        }
                        C24750yX.A0O("featureCore");
                        throw C0RU.createAndThrow();
                    case 3:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        C51220OnS c51220OnS2222 = (C51220OnS) obj;
                        FeatureCoreProxy featureCoreProxy222 = ((WarpMessengerCallEngine) this.A02).A0G.A0I;
                        C24750yX.A0G(featureCoreProxy222, 0);
                        featureCore = c51220OnS2222.A00;
                        if (featureCore != null) {
                        }
                        C24750yX.A0O("featureCore");
                        throw C0RU.createAndThrow();
                    case 4:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        C51221OnT c51221OnT22 = (C51221OnT) obj;
                        HeraContext heraContext5 = ((WarpMessengerCallEngine) this.A02).A0I;
                        Map map5 = C08O.A03;
                        strA00 = AbstractC069208n.A00(FeatureAudioProxy.class);
                        if (strA00 != null) {
                        }
                        break;
                    case 5:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        C51227Onf c51227Onf22 = (C51227Onf) obj;
                        featureCamera = c51227Onf22.A00;
                        if (featureCamera != null) {
                        }
                        C24750yX.A0O("featureCamera");
                        throw C0RU.createAndThrow();
                    case 6:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        FeatureDeviceProxy featureDeviceProxy2 = ((WarpMessengerCallEngine) this.A02).A0M;
                        C24750yX.A0G(featureDeviceProxy2, 0);
                        featureDevice = ((C51219OnR) obj).A00;
                        if (featureDevice != null) {
                        }
                        break;
                    case 7:
                        c36565HYs = (C36565HYs) this.A01;
                        C0AX.A01(obj);
                        C51228Ong c51228Ong22 = (C51228Ong) obj;
                        featureVideo = c51228Ong22.A00;
                        if (featureVideo != null) {
                        }
                        C24750yX.A0O("featureVideo");
                        throw C0RU.createAndThrow();
                    default:
                        C0AX.A01(obj);
                        C51226One c51226One22 = (C51226One) obj;
                        HeraContext heraContext42 = ((WarpMessengerCallEngine) this.A02).A0I;
                        Map map42 = C08O.A03;
                        strA002 = AbstractC069208n.A00(FeatureCodecAvatarProxy.class);
                        if (strA002 != null) {
                        }
                        break;
                }
            case 31:
                C0AY c0ay3 = C0AY.A02;
                int i4 = this.A00;
                if (i4 != 0) {
                    if (i4 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT2 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession = (MetaAiRsysSdkRealTimeSession) this.A02;
                if (metaAiRsysSdkRealTimeSession == null || (anonymousClass187 = (InterfaceC17500kW) metaAiRsysSdkRealTimeSession.A0D.getValue()) == null) {
                    anonymousClass187 = new AnonymousClass187(null, 0);
                }
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass187, interfaceC17470kT2) == c0ay3) {
                    return c0ay3;
                }
                return C0Es.A00;
            case 32:
                C0AY c0ay4 = C0AY.A02;
                int i5 = this.A00;
                if (i5 != 0) {
                    if (i5 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT3 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession2 = (MetaAiRsysSdkRealTimeSession) this.A02;
                InterfaceC17500kW anonymousClass1873 = metaAiRsysSdkRealTimeSession2 != null ? ((C27333Csr) metaAiRsysSdkRealTimeSession2.A0H.getValue()).A02 : new AnonymousClass187(null, 0);
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass1873, interfaceC17470kT3) == c0ay4) {
                    return c0ay4;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C0AY c0ay5 = C0AY.A02;
                int i6 = this.A00;
                if (i6 != 0) {
                    if (i6 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT4 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession3 = (MetaAiRsysSdkRealTimeSession) this.A02;
                InterfaceC17500kW anonymousClass1874 = metaAiRsysSdkRealTimeSession3 != null ? AbstractC22355AkG.A0h(metaAiRsysSdkRealTimeSession3).A08 : new AnonymousClass187(null, 0);
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass1874, interfaceC17470kT4) == c0ay5) {
                    return c0ay5;
                }
                return C0Es.A00;
            case 34:
                C0AY c0ay6 = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT5 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession4 = (MetaAiRsysSdkRealTimeSession) this.A02;
                if (metaAiRsysSdkRealTimeSession4 == null || (anonymousClass1872 = (InterfaceC17500kW) metaAiRsysSdkRealTimeSession4.A0F.getValue()) == null) {
                    anonymousClass1872 = new AnonymousClass187(null, 0);
                }
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass1872, interfaceC17470kT5) == c0ay6) {
                    return c0ay6;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C0AY c0ay7 = C0AY.A02;
                int i8 = this.A00;
                if (i8 != 0) {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT6 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession5 = (MetaAiRsysSdkRealTimeSession) this.A02;
                InterfaceC17500kW anonymousClass1875 = (metaAiRsysSdkRealTimeSession5 == null || (interfaceC17500kW = (InterfaceC17500kW) metaAiRsysSdkRealTimeSession5.A0F.getValue()) == null) ? new AnonymousClass187(null, 0) : new C22479AmJ(interfaceC17500kW, 24);
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass1875, interfaceC17470kT6) == c0ay7) {
                    return c0ay7;
                }
                return C0Es.A00;
            case 36:
                C0AY c0ay8 = C0AY.A02;
                int i9 = this.A00;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT7 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession6 = (MetaAiRsysSdkRealTimeSession) this.A02;
                InterfaceC17500kW anonymousClass1876 = (metaAiRsysSdkRealTimeSession6 == null || (interfaceC17500kW2 = (InterfaceC17500kW) metaAiRsysSdkRealTimeSession6.A0D.getValue()) == null) ? new AnonymousClass187(null, 0) : AbstractC07300Ae.A02(new C22372AkY(38, null), interfaceC17500kW2);
                this.A00 = 1;
                if (C0B1.A02(this, anonymousClass1876, interfaceC17470kT7) == c0ay8) {
                    return c0ay8;
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                c0ay = C0AY.A02;
                int i10 = this.A00;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(obj);
                    return C0Es.A00;
                }
                C0AX.A01(obj);
                InterfaceC17470kT interfaceC17470kT8 = (InterfaceC17470kT) this.A01;
                MetaAiRsysSdkRealTimeSession metaAiRsysSdkRealTimeSession7 = (MetaAiRsysSdkRealTimeSession) this.A02;
                InterfaceC17500kW anonymousClass1877 = (metaAiRsysSdkRealTimeSession7 == null || (interfaceC17500kW3 = (InterfaceC17500kW) metaAiRsysSdkRealTimeSession7.A0D.getValue()) == null) ? new AnonymousClass187(null, 0) : AbstractC07300Ae.A02(new C29057DmO(metaAiRsysSdkRealTimeSession7, (InterfaceC09350Kg) null, 16), interfaceC17500kW3);
                this.A00 = 1;
                objEmit = C0B1.A02(this, anonymousClass1877, interfaceC17470kT8);
                if (objEmit == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22372AkY(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f856$t = i;
        this.A02 = obj;
        this.A01 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22372AkY(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(3, interfaceC09350Kg);
        this.f856$t = i;
        this.A02 = obj;
    }
}
