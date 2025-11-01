package p000X;

import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.proxygen.TraceFieldType;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.common.monad.railway.Result;
import com.meta.metaai.imagine.memu.impl.data.MEmuDataRepository;
import com.meta.metaai.imagine.model.ImagineSource;
import com.meta.metaai.imagine.service.ImagineCanvasNetworkService;
import com.meta.metaai.imagine.service.ImagineNetworkService;
import com.meta.metaai.imagine.video.data.ImagineVideoRepository;
import com.meta.metaai.imagine.video.model.ImagineVideoParams;
import com.meta.metaai.imagine.video.viewmodel.ImagineVideoViewModel;
import com.meta.metaai.messaging.peoplesummary.model.PeopleSummaryParams;
import com.meta.metaai.messaging.peoplesummary.repository.PeopleSummaryRepository;
import com.meta.metaai.task.core.data.TaskRepository;
import com.meta.metaai.task.core.viewmodel.TaskViewModel;
import com.meta.metaai.voicecard.core.impl.p130ui.litho.VoiceCardBotTranscriptionComponentV3;
import com.meta.metaai.writewithai.creation.impl.data.WriteSuggestionsRepository;
import com.meta.metaai.writewithai.creation.impl.viewmodel.WriteWithAICreationViewModel;
import com.meta.wearable.acdc.common.binderclient.BinderClient;
import com.meta.wearable.acdc.sdk.socket.bluetooth.BluetoothSocketWrapper;
import com.meta.wearable.warp.core.api.transport.acdc.Device;
import com.meta.wearable.warp.core.api.transport.acdc.Transport;
import java.io.File;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;

/* renamed from: X.HYr */
/* loaded from: classes8.dex */
public final class C36564HYr extends C0NU implements Function2 {

    /* renamed from: $t */
    public final int f2153$t;
    public int A00;
    public Object A01;
    public Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36564HYr(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2153$t = i;
        this.A02 = obj;
    }

    public static void A00(Object obj, Object obj2, C4D0 c4d0, int i) {
        AbstractC42681u7.A02(null, null, new C36564HYr(obj, obj2, (InterfaceC09350Kg) null, i), c4d0, 3);
    }

    @Override // p000X.AbstractC09620Lt
    public final InterfaceC09350Kg create(Object obj, InterfaceC09350Kg interfaceC09350Kg) {
        Object obj2;
        int i;
        Object obj3;
        int i2;
        Object obj4;
        Object obj5;
        int i3;
        Object obj6;
        int i4;
        C36564HYr c36564HYr;
        Object obj7;
        Object obj8;
        int i5;
        switch (this.f2153$t) {
            case 0:
                obj2 = this.A02;
                i = 0;
                return new C36564HYr(obj2, interfaceC09350Kg, i);
            case 1:
                obj3 = this.A02;
                i2 = 1;
                C36564HYr c36564HYr2 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr2.A01 = obj;
                return c36564HYr2;
            case 2:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 2;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 3:
                obj3 = this.A02;
                i2 = 3;
                C36564HYr c36564HYr22 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr22.A01 = obj;
                return c36564HYr22;
            case 4:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 4;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 5:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 5;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 6:
                obj3 = this.A02;
                i2 = 6;
                C36564HYr c36564HYr222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr222.A01 = obj;
                return c36564HYr222;
            case 7:
                obj3 = this.A02;
                i2 = 7;
                C36564HYr c36564HYr2222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr2222.A01 = obj;
                return c36564HYr2222;
            case 8:
                obj3 = this.A02;
                i2 = 8;
                C36564HYr c36564HYr22222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr22222.A01 = obj;
                return c36564HYr22222;
            case 9:
                obj3 = this.A02;
                i2 = 9;
                C36564HYr c36564HYr222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr222222.A01 = obj;
                return c36564HYr222222;
            case 10:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 10;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 11:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 11;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 12:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 12;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 13:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 13;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 14:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 14;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 15:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 15;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 16:
                obj3 = this.A02;
                i2 = 16;
                C36564HYr c36564HYr2222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr2222222.A01 = obj;
                return c36564HYr2222222;
            case 17:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 17;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 18:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 18;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 19:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 19;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 20:
                obj2 = this.A02;
                i = 20;
                return new C36564HYr(obj2, interfaceC09350Kg, i);
            case 21:
                obj3 = null;
                i2 = 21;
                C36564HYr c36564HYr22222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr22222222.A01 = obj;
                return c36564HYr22222222;
            case 22:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 22;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 23:
                obj6 = this.A01;
                i4 = 23;
                c36564HYr = new C36564HYr(obj6, interfaceC09350Kg, i4, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            case 24:
                obj6 = this.A01;
                i4 = 24;
                c36564HYr = new C36564HYr(obj6, interfaceC09350Kg, i4, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            case 25:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 25;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 26:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 26;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 27:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 27;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 28:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 28;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 29:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 29;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 30:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 30;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 31:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 31;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case 32:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 32;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                obj3 = this.A02;
                i2 = 33;
                C36564HYr c36564HYr222222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr222222222.A01 = obj;
                return c36564HYr222222222;
            case 34:
                obj4 = this.A01;
                obj5 = this.A02;
                i3 = 34;
                return new C36564HYr(obj4, obj5, interfaceC09350Kg, i3);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                obj3 = this.A02;
                i2 = 35;
                C36564HYr c36564HYr2222222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr2222222222.A01 = obj;
                return c36564HYr2222222222;
            case 36:
                obj3 = this.A02;
                i2 = 36;
                C36564HYr c36564HYr22222222222 = new C36564HYr(obj3, interfaceC09350Kg, i2);
                c36564HYr22222222222.A01 = obj;
                return c36564HYr22222222222;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 37;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 38;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 39;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 40;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 41;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                c36564HYr = new C36564HYr(this.A01, interfaceC09350Kg, 42, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                obj6 = this.A01;
                i4 = 43;
                c36564HYr = new C36564HYr(obj6, interfaceC09350Kg, i4, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            case 44:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 44;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 45:
                obj6 = this.A01;
                i4 = 45;
                c36564HYr = new C36564HYr(obj6, interfaceC09350Kg, i4, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            case 46:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 46;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case 47:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 47;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                obj6 = this.A01;
                i4 = 48;
                c36564HYr = new C36564HYr(obj6, interfaceC09350Kg, i4, 42);
                c36564HYr.A02 = obj;
                return c36564HYr;
            default:
                obj7 = this.A02;
                obj8 = this.A01;
                i5 = 49;
                return new C36564HYr(obj8, obj7, interfaceC09350Kg, i5);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C36564HYr) AbstractC22353AkE.A13(obj2, obj, this)).invokeSuspend(C0Es.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:1073:0x0bae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:1146:? A[LOOP:6: B:806:0x047b->B:1146:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:663:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:670:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:681:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x0439 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:848:0x056d  */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.0kr] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // p000X.AbstractC09620Lt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object obj2;
        C39705ItX c39705ItX;
        StringBuilder sbA0x;
        String str;
        C39705ItX c39705ItX2;
        StringBuilder sbA0x2;
        String str2;
        C0AY c0ay;
        Object objA0H;
        Result result;
        Object obj3;
        Object obj4;
        int i;
        Object objA0u;
        String string;
        Object value;
        Object c0cn;
        Object value2;
        C42034JuE c42034JuE;
        int i2;
        float f;
        InterfaceC60216UDy interfaceC60216UDy;
        float f2;
        long j;
        boolean z;
        Object obj5;
        C0WC c0wc;
        C0AY c0ay2;
        int i3;
        Context context;
        AnonymousClass473 anonymousClass473;
        Bitmap bitmap;
        KLH klh;
        C4D0 c4d0;
        Object next;
        List listA1P;
        String str3;
        C51251OoY c51251OoY;
        Object obj6;
        int i4;
        C2JG c2jg;
        Object objA05;
        CharSequence charSequence;
        Object objA00 = obj;
        switch (this.f2153$t) {
            case 0:
                C0AY c0ay3 = C0AY.A02;
                int i5 = this.A00;
                boolean z2 = false;
                if (i5 == 0) {
                    C0AX.A01(objA00);
                    AbstractC36435HSq.A0y(((C39563Ir4) this.A02).A0D).markerStart(164823041);
                    if (C24750yX.areEqual(((C39563Ir4) this.A02).A0B, "AI_BOT")) {
                        C24750yX.A0G(((C39563Ir4) this.A02).A03, 0);
                        C1BN.A0A();
                        boolean z3 = C18N.A1X(C1CO.A08(), 36324071725880485L);
                        C39563Ir4 c39563Ir4 = (C39563Ir4) this.A02;
                        C09H c09hA1O = AbstractC16950jO.A1O();
                        C41749Jmu c41749Jmu = c39563Ir4.A06.A00.A00;
                        if (c41749Jmu != null) {
                            c09hA1O.add(c41749Jmu);
                        }
                        c09hA1O.addAll(c39563Ir4.A06.A00.A01);
                        listA1P = AbstractC16950jO.A1P(c09hA1O);
                        C39563Ir4 c39563Ir42 = (C39563Ir4) this.A02;
                        MEmuDataRepository mEmuDataRepository = c39563Ir42.A05;
                        boolean z4 = c39563Ir42.A0N;
                        String str4 = null;
                        if (z3) {
                            str4 = c39563Ir42.A0B;
                            str3 = c39563Ir42.A0C;
                        } else {
                            str3 = null;
                        }
                        if (!c39563Ir42.A06.A04) {
                            boolean z5 = c39563Ir42.A0O;
                            ImagineSource imagineSource = c39563Ir42.A0A.A02;
                            this.A01 = listA1P;
                            this.A00 = 1;
                            objA00 = mEmuDataRepository.A04(imagineSource, str4, str3, listA1P, this, z4, z5);
                            if (objA00 == c0ay3) {
                                return c0ay3;
                            }
                        }
                    }
                    return C0Es.A00;
                }
                if (i5 != 1) {
                    throw AnonymousClass001.A0N();
                }
                listA1P = (List) this.A01;
                C0AX.A01(objA00);
                Object objA18 = (JGU) objA00;
                C39563Ir4 c39563Ir43 = (C39563Ir4) this.A02;
                if (objA18 instanceof C25860CHg) {
                    C41750Jmv c41750Jmv = (C41750Jmv) ((C25860CHg) objA18).A00;
                    InterfaceC60216UDy interfaceC60216UDy2 = c41750Jmv.A01;
                    if (!interfaceC60216UDy2.isEmpty()) {
                        JSONArray jSONArray = new JSONArray();
                        int size = interfaceC60216UDy2.size();
                        Iterator<E> it = interfaceC60216UDy2.iterator();
                        boolean z6 = true;
                        int i6 = 0;
                        while (it.hasNext()) {
                            boolean zA1W = C18O.A1W(JZG.A00(it, jSONArray), EnumC40016Iyf.VERIFIED);
                            if (z6) {
                                z6 = true;
                                if (!zA1W) {
                                    z6 = false;
                                    if (zA1W) {
                                    }
                                }
                                i6++;
                            }
                        }
                        C41916Jrg c41916Jrg = c39563Ir43.A04;
                        if (z6) {
                            c41916Jrg.A07(jSONArray, i6, size);
                        } else {
                            c41916Jrg.A06(jSONArray, i6, size);
                        }
                    }
                    if (c41750Jmv.A02) {
                        c39563Ir43.A0E = c41750Jmv.A00;
                        if (interfaceC60216UDy2.isEmpty() || ((interfaceC60216UDy2 instanceof Collection) && interfaceC60216UDy2.isEmpty())) {
                            z2 = true;
                            C41907JrW c41907JrW = c39563Ir43.A06;
                            c39563Ir43.A06 = new C41907JrW(c41907JrW.A00, c41750Jmv, c41907JrW.A02);
                            c39563Ir43.A04.A04(CNK.SUCCESS, c39563Ir43.A0P);
                            AbstractC36435HSq.A0y(c39563Ir43.A0D).markerEnd(164823041, (short) 2);
                            C39563Ir4.A04(c39563Ir43, z2);
                        } else {
                            Iterator<E> it2 = interfaceC60216UDy2.iterator();
                            while (it2.hasNext()) {
                                if (((JZG) it2.next()).A01 != EnumC40016Iyf.VERIFIED) {
                                    C41907JrW c41907JrW2 = c39563Ir43.A06;
                                    c39563Ir43.A06 = new C41907JrW(c41907JrW2.A00, c41750Jmv, c41907JrW2.A02);
                                    c39563Ir43.A04.A04(CNK.SUCCESS, c39563Ir43.A0P);
                                    AbstractC36435HSq.A0y(c39563Ir43.A0D).markerEnd(164823041, (short) 2);
                                    C39563Ir4.A04(c39563Ir43, z2);
                                }
                            }
                            z2 = true;
                            C41907JrW c41907JrW22 = c39563Ir43.A06;
                            c39563Ir43.A06 = new C41907JrW(c41907JrW22.A00, c41750Jmv, c41907JrW22.A02);
                            c39563Ir43.A04.A04(CNK.SUCCESS, c39563Ir43.A0P);
                            AbstractC36435HSq.A0y(c39563Ir43.A0D).markerEnd(164823041, (short) 2);
                            C39563Ir4.A04(c39563Ir43, z2);
                        }
                        return C0Es.A00;
                    }
                    C39563Ir4.A03(c39563Ir43, (short) 3);
                    objA18 = AbstractC36435HSq.A18(C0Es.A00);
                } else if (!(objA18 instanceof C39433Iox)) {
                    throw C18N.A16();
                }
                C39563Ir4 c39563Ir44 = (C39563Ir4) this.A02;
                if (!(objA18 instanceof C25860CHg)) {
                    if (!(objA18 instanceof C39433Iox)) {
                        throw C18N.A16();
                    }
                    C39563Ir4.A03(c39563Ir44, (short) 87);
                }
                Iterator it3 = listA1P.iterator();
                while (it3.hasNext()) {
                    Bitmap bitmap2 = ((C41749Jmu) it3.next()).A00;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                }
                return C0Es.A00;
            case 1:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                if (AbstractC42831uN.A05((C4D0) this.A01)) {
                    C40961JZq c40961JZq = ((C39563Ir4) this.A02).A09;
                    if (c40961JZq == null) {
                        C24750yX.A0O("navigationManager");
                        throw C0RU.createAndThrow();
                    }
                    c40961JZq.A00();
                }
                return C0Es.A00;
            case 2:
                c0ay = C0AY.A02;
                int i7 = this.A00;
                if (i7 != 0) {
                    if (i7 == 1) {
                        C0AX.A01(objA00);
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                long jA07 = AnonymousClass001.A07(this.A01);
                this.A00 = 1;
                if (AbstractC43451vZ.A01(this, jA07) == c0ay) {
                    return c0ay;
                }
                AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg = AbstractC42631u1.A00;
                C36564HYr c36564HYr = new C36564HYr(this.A02, null, 1);
                this.A00 = 2;
                objA0H = AbstractC42681u7.A00(this, abstractC75223cg, c36564HYr);
                if (objA0H == c0ay) {
                    return c0ay;
                }
                return C0Es.A00;
            case 3:
                C0AY c0ay4 = C0AY.A02;
                int i8 = this.A00;
                if (i8 == 0) {
                    C0AX.A01(objA00);
                    c4d0 = (C4D0) this.A01;
                    C39563Ir4 c39563Ir45 = (C39563Ir4) this.A02;
                    C09H c09hA1O2 = AbstractC16950jO.A1O();
                    C41749Jmu c41749Jmu2 = c39563Ir45.A06.A00.A00;
                    if (c41749Jmu2 != null) {
                        c09hA1O2.add(c41749Jmu2);
                    }
                    List<JZV> list = c39563Ir45.A06.A02;
                    ArrayList arrayListA1R = AnonymousClass177.A1R(list);
                    for (JZV jzv : list) {
                        Integer num = C0RG.A0N;
                        Bitmap bitmapA00 = AbstractC41987JtI.A00(c39563Ir45.A01, jzv.A00);
                        if (bitmapA00 == null) {
                            bitmapA00 = null;
                        } else if (bitmapA00.getWidth() > 1080 && bitmapA00.getHeight() > 1080) {
                            Bitmap bitmapA01 = AbstractC41987JtI.A01(bitmapA00, 1080);
                            bitmapA00.recycle();
                            bitmapA00 = bitmapA01;
                        }
                        arrayListA1R.add(new C41749Jmu(bitmapA00, num, null));
                    }
                    c09hA1O2.addAll(arrayListA1R);
                    C09H c09hA1P = AbstractC16950jO.A1P(c09hA1O2);
                    AbstractC63382tr abstractC63382tr2 = AbstractC42501to.A00;
                    C43337Kde c43337Kde = new C43337Kde((C39563Ir4) this.A02, c09hA1P, null);
                    this.A01 = c4d0;
                    this.A00 = 1;
                    objA00 = AbstractC42681u7.A00(this, abstractC63382tr2, c43337Kde);
                    if (objA00 == c0ay4) {
                        return c0ay4;
                    }
                } else {
                    if (i8 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    c4d0 = (C4D0) this.A01;
                    C0AX.A01(objA00);
                }
                List list2 = (List) objA00;
                Iterator it4 = list2.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next = it4.next();
                        if (((C41749Jmu) next).A01 == C0RG.A0C) {
                        }
                    } else {
                        next = null;
                    }
                }
                C41749Jmu c41749Jmu3 = (C41749Jmu) next;
                if (c41749Jmu3 != null) {
                    C39563Ir4 c39563Ir46 = (C39563Ir4) this.A02;
                    C41907JrW c41907JrW3 = c39563Ir46.A06;
                    c39563Ir46.A06 = C41902JrN.A01(c41907JrW3, c41749Jmu3, c41907JrW3.A00.A01);
                }
                C39563Ir4 c39563Ir47 = (C39563Ir4) this.A02;
                C41907JrW c41907JrW4 = c39563Ir47.A06;
                C41902JrN c41902JrN = c41907JrW4.A00;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                for (Object obj7 : list2) {
                    if (((C41749Jmu) obj7).A01 == C0RG.A0N) {
                        arrayListA0t.add(obj7);
                    }
                }
                c39563Ir47.A06 = C41902JrN.A01(c41907JrW4, c41902JrN.A00, arrayListA0t);
                C43335Kdc.A04(this.A02, c4d0, 40);
                return C0Es.A00;
            case 4:
                c0ay2 = C0AY.A02;
                int i9 = this.A00;
                i3 = 1;
                if (i9 != 0) {
                    if (i9 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return ((C53928Qj7) objA00).A05;
                }
                C0AX.A01(objA00);
                ImagineCanvasNetworkService imagineCanvasNetworkService = (ImagineCanvasNetworkService) this.A02;
                context = imagineCanvasNetworkService.A01;
                anonymousClass473 = imagineCanvasNetworkService.A02;
                bitmap = (Bitmap) this.A01;
                klh = ImagineCanvasNetworkService.A08;
                this.A00 = i3;
                objA00 = JGT.A00(context, bitmap, anonymousClass473, klh, this);
                if (objA00 == c0ay2) {
                    return c0ay2;
                }
                return ((C53928Qj7) objA00).A05;
            case 5:
                c0ay2 = C0AY.A02;
                int i10 = this.A00;
                i3 = 1;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return ((C53928Qj7) objA00).A05;
                }
                C0AX.A01(objA00);
                ImagineNetworkService imagineNetworkService = (ImagineNetworkService) this.A02;
                context = imagineNetworkService.A01;
                anonymousClass473 = imagineNetworkService.A02;
                bitmap = (Bitmap) this.A01;
                klh = ImagineNetworkService.A07;
                this.A00 = i3;
                objA00 = JGT.A00(context, bitmap, anonymousClass473, klh, this);
                if (objA00 == c0ay2) {
                }
                return ((C53928Qj7) objA00).A05;
            case 6:
            case 7:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj5 = this.A01;
                c0wc = ((ImagineVideoRepository) this.A02).A09;
                while (!AbstractC22355AkG.A1a(obj5, c0wc)) {
                }
                return C0Es.A00;
            case 8:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj5 = this.A01;
                c0wc = ((ImagineVideoRepository) this.A02).A0A;
                while (!AbstractC22355AkG.A1a(obj5, c0wc)) {
                }
                return C0Es.A00;
            case 9:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj5 = this.A01;
                c0wc = ((ImagineVideoRepository) this.A02).A0C;
                while (!AbstractC22355AkG.A1a(obj5, c0wc)) {
                }
                return C0Es.A00;
            case 10:
                c0ay = C0AY.A02;
                int i11 = this.A00;
                if (i11 != 0) {
                    if (i11 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                InterfaceC12090Wz interfaceC12090Wz = ((IOY) this.A02).A01.A0P;
                C43261Kbq c43261Kbq = new C43261Kbq(this.A01, 7);
                this.A00 = 1;
                objA0H = interfaceC12090Wz.collect(new C43261Kbq(c43261Kbq, 8), this);
                if (objA0H != c0ay) {
                    objA0H = C0Es.A00;
                }
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 11:
                c0ay = C0AY.A02;
                int i12 = this.A00;
                if (i12 != 0) {
                    if (i12 == 1) {
                        C0AX.A01(objA00);
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                Context context2 = (Context) this.A01;
                String strValueOf = String.valueOf(((C39572IrM) this.A02).A01);
                long jA08 = AbstractC08010Dg.A01.A08();
                this.A00 = 1;
                objA00 = AbstractC41987JtI.A03(context2, strValueOf, this, jA08);
                if (objA00 == c0ay) {
                    return c0ay;
                }
                Bitmap bitmap3 = (Bitmap) objA00;
                if (bitmap3 != null) {
                    ImagineVideoRepository imagineVideoRepository = ((ImagineVideoViewModel) this.A02).A0E;
                    this.A00 = 2;
                    objA0H = imagineVideoRepository.A01(bitmap3, this);
                    if (objA0H == c0ay) {
                    }
                }
                return C0Es.A00;
            case 12:
                c0ay = C0AY.A02;
                int i13 = this.A00;
                if (i13 != 0) {
                    if (i13 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                ImagineVideoViewModel imagineVideoViewModel = (ImagineVideoViewModel) this.A02;
                Uri uri = ((ImagineVideoParams.StartingAsset.UserVideo) ((ImagineVideoParams.StartingAsset) this.A01)).A00;
                this.A00 = 1;
                objA0H = ImagineVideoViewModel.A01(uri, imagineVideoViewModel, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 13:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                ImagineVideoViewModel.A0I(AbstractC41141Jcq.A00((File) this.A01), (ImagineVideoViewModel) this.A02, C24750yX.A03(Uri.fromFile((File) this.A01)));
                return C0Es.A00;
            case 14:
            case 15:
                c0ay = C0AY.A02;
                int i14 = this.A00;
                if (i14 != 0) {
                    if (i14 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                ImagineVideoViewModel imagineVideoViewModel2 = (ImagineVideoViewModel) this.A02;
                Uri uri2 = (Uri) this.A01;
                this.A00 = 1;
                objA0H = ImagineVideoViewModel.A01(uri2, imagineVideoViewModel2, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 16:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                JZY jzy = (JZY) this.A01;
                C0WC c0wc2 = ((ImagineVideoViewModel) this.A02).A0O;
                do {
                    value2 = c0wc2.getValue();
                    c42034JuE = (C42034JuE) value2;
                    i2 = jzy.A02;
                    f = jzy.A00;
                    interfaceC60216UDy = jzy.A04;
                    f2 = jzy.A01;
                    j = jzy.A03;
                    if (!c42034JuE.A0O) {
                        z = jzy.A05;
                    }
                    return C0Es.A00;
                } while (!c0wc2.AH4(value2, C42034JuE.A00(null, null, null, c42034JuE, null, null, null, null, null, null, null, null, null, null, null, interfaceC60216UDy, null, null, f2, f, i2, -66009, 2047, j, false, false, false, z, false, false, false, false, false, false, false, false, false, false, false, false)));
                return C0Es.A00;
            case 17:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                ((ImagineVideoViewModel) this.A02).A0K.invoke(this.A01);
                return C0Es.A00;
            case 18:
                c0ay = C0AY.A02;
                int i15 = this.A00;
                if (i15 != 0) {
                    if (i15 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                ImagineVideoRepository imagineVideoRepository2 = ((ImagineVideoViewModel) this.A02).A0E;
                String strA03 = C24750yX.A03(Uri.fromFile((File) this.A01));
                this.A00 = 1;
                objA0H = imagineVideoRepository2.A04(strA03, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 19:
                c0ay = C0AY.A02;
                int i16 = this.A00;
                if (i16 != 0) {
                    if (i16 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                InterfaceC17500kW interfaceC17500kW = (InterfaceC17500kW) this.A01;
                C43261Kbq c43261Kbq2 = new C43261Kbq(this.A02, 10);
                this.A00 = 1;
                objA0H = interfaceC17500kW.collect(c43261Kbq2, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 20:
                c0ay = C0AY.A02;
                int i17 = this.A00;
                try {
                } catch (Throwable th) {
                    C39573IrP c39573IrP = (C39573IrP) this.A02;
                    C0WC c0wc3 = c39573IrP.A06;
                    do {
                        value = c0wc3.getValue();
                    } while (!C41900JrL.A00((C41764Jn9) value, value, C18N.A0t(c39573IrP.A00, 2132026668), c0wc3));
                    C41848JqT c41848JqT = (C41848JqT) C273418w.A0D(((C39573IrP) this.A02).A02);
                    if (!(th instanceof CancellationException)) {
                        String message = th.getMessage();
                        if (message == null) {
                            message = AbstractC22351AkC.A00(111);
                        }
                        C41848JqT.A01(c41848JqT, ECE.A00(11), message);
                    }
                }
                if (i17 == 0) {
                    C0AX.A01(objA00);
                    C41848JqT.A00((C41848JqT) C273418w.A0D(((C39573IrP) this.A02).A02), AbstractC22351AkC.A00(753));
                    c0cn = new C0CN();
                    C39573IrP c39573IrP2 = (C39573IrP) this.A02;
                    PeopleSummaryRepository peopleSummaryRepository = c39573IrP2.A04;
                    PeopleSummaryParams peopleSummaryParams = c39573IrP2.A03;
                    String str5 = peopleSummaryParams.A02;
                    String str6 = c39573IrP2.A05;
                    long j2 = peopleSummaryParams.A00;
                    this.A01 = c0cn;
                    this.A00 = 1;
                    GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                    C24750yX.A0G(str5, 0);
                    graphQlQueryParamSetA0U.A06("contact_id", str5);
                    graphQlQueryParamSetA0U.A06("referrer_session_id", str6);
                    graphQlQueryParamSetA0U.A05("summary_last_seen_timestamp_in_sec", AbstractC22352AkD.A0k((int) j2));
                    C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(C38100I7p.class, null, "ThreadPeopleSummaryQuery", null, "fbandroid", null, -394304689, 0, 3246423930L, 3246423930L, false, true));
                    c84793wtA0F.A08 = EnumC84823wx.A03;
                    objA00 = new C36447HTf(new C36447HTf(AbstractC41827JoK.A02(peopleSummaryRepository.A00, c84793wtA0F), 10), 11);
                } else {
                    if (i17 != 1) {
                        C0AX.A01(objA00);
                        return C0Es.A00;
                    }
                    c0cn = this.A01;
                    C0AX.A01(objA00);
                }
                C43258Kbm c43258Kbm = new C43258Kbm((C39573IrP) this.A02, c0cn, 18);
                this.A01 = null;
                this.A00 = 2;
                objA0H = ((InterfaceC17500kW) objA00).collect(c43258Kbm, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 21:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                AbstractC42681u7.A02(null, null, new C43329KdW(null, null, 8), (C4D0) this.A01, 3);
                return C0Es.A00;
            case 22:
                c0ay = C0AY.A02;
                int i18 = this.A00;
                if (i18 != 0) {
                    if (i18 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                C0WC c0wc4 = ((C37462Hr8) this.A02).A01;
                Object obj8 = this.A01;
                this.A00 = 1;
                objA0H = c0wc4.emit(obj8, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 23:
            case 24:
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
            default:
                c0ay = C0AY.A02;
                int i19 = this.A00;
                if (i19 != 0) {
                    if (i19 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                Object obj9 = this.A02;
                Function2 function2 = (Function2) this.A01;
                this.A00 = 1;
                objA0H = function2.invoke(obj9, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 25:
                c0ay = C0AY.A02;
                int i20 = this.A00;
                if (i20 != 0) {
                    if (i20 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                Fragment fragmentA00 = C41969Jsg.A00((AbstractC41978Jt9) this.A02);
                Lifecycle.State state = Lifecycle.State.STARTED;
                C36564HYr c36564HYr2 = new C36564HYr(this.A01, (InterfaceC09350Kg) null, 24, 42);
                this.A00 = 1;
                objA0H = RepeatOnLifecycleKt.repeatOnLifecycle(fragmentA00, state, c36564HYr2, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 26:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                IRJ irj = (IRJ) this.A02;
                long j3 = IRJ.A0B;
                if (!irj.A06 || (charSequence = irj.A02) == null || charSequence.length() == 0) {
                    c2jg = (C2JG) this.A01;
                    objA05 = ((IRJ) this.A02).A02;
                } else {
                    c2jg = (C2JG) this.A01;
                    IRJ irj2 = (IRJ) this.A02;
                    objA05 = IRJ.A05(irj2, irj2.A02);
                }
                c2jg.A03(objA05);
                return C0Es.A00;
            case 27:
                c0ay = C0AY.A02;
                int i21 = this.A00;
                if (i21 != 0) {
                    if (i21 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                TaskViewModel taskViewModel = (TaskViewModel) this.A02;
                KPK kpk = (KPK) this.A01;
                C40945JZa c40945JZa = kpk.A01;
                C43713Kjv c43713Kjv = C43713Kjv.A00;
                C43714Kjw c43714Kjw = C43714Kjw.A00;
                Integer numA0k = AbstractC22352AkD.A0k(kpk.A00);
                this.A00 = 1;
                objA0H = TaskViewModel.A02(c40945JZa, taskViewModel, numA0k, this, c43713Kjv, c43714Kjw);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 28:
                C0AY c0ay5 = C0AY.A02;
                int i22 = this.A00;
                if (i22 == 0) {
                    C0AX.A01(objA00);
                    String str7 = TaskViewModel.A00((TaskViewModel) this.A02).A03;
                    if (str7.length() > 0) {
                        ((TaskViewModel) this.A02).A02.A03();
                        C0WC c0wc5 = ((TaskViewModel) this.A02).A05;
                        while (!c0wc5.AH4(c0wc5.getValue(), new KPN(2132026735))) {
                        }
                        TaskRepository taskRepository = ((TaskViewModel) this.A02).A03;
                        List listA07 = C24750yX.A07(str7);
                        this.A00 = 1;
                        objA00 = taskRepository.A08(listA07, this);
                        if (objA00 == c0ay5) {
                            return c0ay5;
                        }
                    }
                    return C0Es.A00;
                }
                if (i22 != 1) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                boolean zA1U = AnonymousClass001.A1U(objA00);
                C0WC c0wc6 = ((TaskViewModel) this.A02).A05;
                if (zA1U) {
                    while (!c0wc6.AH4(c0wc6.getValue(), KPO.A00)) {
                    }
                    AbstractC22352AkD.A1R(this.A01);
                    C0WC c0wc7 = ((TaskViewModel) this.A02).A05;
                    while (!c0wc7.AH4(c0wc7.getValue(), KPQ.A00)) {
                    }
                    TaskViewModel taskViewModel2 = (TaskViewModel) this.A02;
                    C0WC c0wc8 = taskViewModel2.A06;
                    do {
                    } while (!c0wc8.AH4(c0wc8.getValue(), HT5.A01(null, C39679It7.A00, null, null, null, AbstractC36436HSr.A0l(taskViewModel2.A06), null, null, 505)));
                } else {
                    while (!c0wc6.AH4(c0wc6.getValue(), KPO.A00)) {
                    }
                    C0WC c0wc9 = ((TaskViewModel) this.A02).A05;
                    do {
                    } while (!C41972Jsm.A01(C0RG.A15, c0wc9.getValue(), C43745KkT.A00(this.A01, 24), C43715Kjx.A00, c0wc9));
                }
                return C0Es.A00;
            case 29:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                if (((KLQ) ((InterfaceC44165Ks9) this.A01)).A00.intValue() == 0) {
                    C25859CHf.A03((C25859CHf) this.A02);
                }
                return C0Es.A00;
            case 30:
                c0ay = C0AY.A02;
                int i23 = this.A00;
                if (i23 != 0) {
                    if (i23 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                AbstractC63382tr abstractC63382tr3 = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg2 = AbstractC42631u1.A00;
                C36564HYr c36564HYr3 = new C36564HYr(this.A01, this.A02, (InterfaceC09350Kg) null, 29);
                this.A00 = 1;
                objA0H = AbstractC42681u7.A00(this, abstractC75223cg2, c36564HYr3);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case 31:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                List list3 = (List) this.A01;
                if (list3 != null && !list3.isEmpty()) {
                    AbstractC37438Hqe abstractC37438Hqe = (AbstractC37438Hqe) this.A02;
                    JHZ.A00(abstractC37438Hqe.requireContext(), abstractC37438Hqe.A09(), null, (List) this.A01, AbstractC36435HSq.A1L(abstractC37438Hqe, 55));
                }
                return C0Es.A00;
            case 32:
                c0ay = C0AY.A02;
                int i24 = this.A00;
                if (i24 != 0) {
                    if (i24 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                List<JZI> list4 = ((C28549Dcd) ((InterfaceC44165Ks9) this.A01)).A01;
                if (list4 == null || list4.isEmpty()) {
                    String str8 = ((C28549Dcd) ((InterfaceC44165Ks9) this.A01)).A00;
                    C24750yX.A0G(str8, 0);
                    C03L c03lA0y = AbstractC22352AkD.A0y("\\[[^\\]]*\\]");
                    String strDecode = URLDecoder.decode(str8, "UTF-8");
                    C24750yX.A0F(strDecode);
                    Uri uri3 = Uri.parse(c03lA0y.A03(strDecode, C43963KoG.A00));
                    C24750yX.A0C(uri3);
                    String queryParameter = uri3.getQueryParameter(AbstractC22351AkC.A00(742));
                    String queryParameter2 = uri3.getQueryParameter(AbstractC22351AkC.A00(743));
                    List<String> queryParameters = uri3.getQueryParameters(AbstractC93724aA.A00(468));
                    List<String> queryParameters2 = uri3.getQueryParameters(AbstractC93724aA.A00(467));
                    List<String> queryParameters3 = uri3.getQueryParameters(AbstractC93724aA.A00(469));
                    if (queryParameter == null || queryParameter2 == null || queryParameters.size() != queryParameters2.size() || queryParameters2.size() != queryParameters3.size()) {
                        objA0u = C17700kr.A00;
                    } else {
                        ArrayList arrayListA0d = AbstractC12100Xa.A0d(queryParameters, queryParameters2);
                        Iterator it5 = arrayListA0d.iterator();
                        Iterator<String> it6 = queryParameters3.iterator();
                        objA0u = AnonymousClass001.A0u(Math.min(AnonymousClass177.A1Q(arrayListA0d, 10), AnonymousClass177.A1Q(queryParameters3, 10)));
                        while (it5.hasNext() && it6.hasNext()) {
                            Object next2 = it5.next();
                            String next3 = it6.next();
                            C03R c03r = (C03R) next2;
                            String str9 = (String) c03r.first;
                            String str10 = (String) c03r.second;
                            C24750yX.A0F(str9);
                            C24750yX.A0F(next3);
                            objA0u.add(new JZK(str9, next3, str10, null));
                        }
                    }
                } else {
                    objA0u = AnonymousClass177.A1R(list4);
                    for (JZI jzi : list4) {
                        String str11 = jzi.A02;
                        String str12 = "";
                        if (str11 == null) {
                            str11 = "";
                        }
                        String str13 = jzi.A03;
                        Uri uri4 = jzi.A00;
                        if (uri4 != null && (string = uri4.toString()) != null) {
                            str12 = string;
                        }
                        C41767JnC c41767JnC = jzi.A01;
                        objA0u.add(new JZK(str11, str12, str13, c41767JnC != null ? c41767JnC.A03 : null));
                    }
                }
                AbstractC63382tr abstractC63382tr4 = AbstractC42501to.A00;
                AbstractC75223cg abstractC75223cg3 = AbstractC42631u1.A00;
                C36564HYr c36564HYr4 = new C36564HYr(objA0u, this.A02, (InterfaceC09350Kg) null, 31);
                this.A00 = 1;
                objA0H = AbstractC42681u7.A00(this, abstractC75223cg3, c36564HYr4);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C4D0 c4d02 = (C4D0) this.A01;
                C43329KdW.A02(this.A02, c4d02, 35);
                C43329KdW.A02(this.A02, c4d02, 36);
                C43329KdW.A02(this.A02, c4d02, 37);
                return C0Es.A00;
            case 34:
                c0ay = C0AY.A02;
                int i25 = this.A00;
                if (i25 != 0) {
                    if (i25 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                ((C2JG) this.A01).A05(new C43767Kkp((VoiceCardBotTranscriptionComponentV3) this.A02));
                VoiceCardBotTranscriptionComponentV3 voiceCardBotTranscriptionComponentV3 = (VoiceCardBotTranscriptionComponentV3) this.A02;
                C2JG c2jg2 = (C2JG) this.A01;
                this.A00 = 1;
                objA0H = VoiceCardBotTranscriptionComponentV3.A05(c2jg2, voiceCardBotTranscriptionComponentV3, this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
            case 36:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                C40948JZd c40948JZd = (C40948JZd) this.A01;
                String str14 = c40948JZd.A00.A00;
                if (str14 != null) {
                    C42017Jtt c42017Jtt = ((WriteSuggestionsRepository) this.A02).A03;
                    C42017Jtt.A04(c42017Jtt, "error_message", str14);
                    C42017Jtt.A05(c42017Jtt, "error_message", str14);
                    C42017Jtt.A00(c42017Jtt);
                    C42017Jtt.A01(c42017Jtt);
                }
                C40305J9a c40305J9a = (C40305J9a) AbstractC12100Xa.A0V(c40948JZd.A05);
                if (c40305J9a != null && c40305J9a.A00 == 0) {
                    C42017Jtt c42017Jtt2 = ((WriteSuggestionsRepository) this.A02).A03;
                    String str15 = c40948JZd.A02;
                    String str16 = c40948JZd.A03;
                    if (!c42017Jtt2.A01.getAndSet(true)) {
                        String str17 = str15;
                        if (str15 == null) {
                            str17 = XplatRemoteAsset.UNKNOWN;
                        }
                        C42017Jtt.A04(c42017Jtt2, TraceFieldType.RequestID, str17);
                        String str18 = str16;
                        if (str16 == null) {
                            str18 = XplatRemoteAsset.UNKNOWN;
                        }
                        C42017Jtt.A04(c42017Jtt2, "response_id", str18);
                        if (str15 == null) {
                            str15 = XplatRemoteAsset.UNKNOWN;
                        }
                        C42017Jtt.A05(c42017Jtt2, TraceFieldType.RequestID, str15);
                        if (str16 == null) {
                            str16 = XplatRemoteAsset.UNKNOWN;
                        }
                        C42017Jtt.A05(c42017Jtt2, "response_id", str16);
                        C42017Jtt.A03(c42017Jtt2, "query_first_chunk_received");
                        C42017Jtt.A02(c42017Jtt2, "query_first_chunk_received");
                    }
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C0AY c0ay6 = C0AY.A02;
                int i26 = this.A00;
                if (i26 == 0) {
                    C0AX.A01(objA00);
                    ((WriteWithAICreationViewModel) this.A02).A05 = (JZ7) this.A01;
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 350L) == c0ay6) {
                        return c0ay6;
                    }
                } else {
                    if (i26 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                ((WriteWithAICreationViewModel) this.A02).A08.D60(KPX.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C0AY c0ay7 = C0AY.A02;
                int i27 = this.A00;
                if (i27 == 0) {
                    C0AX.A01(objA00);
                    BinderClient binderClient = ((C42887KPm) this.A02).A00;
                    this.A00 = 1;
                    objA00 = binderClient.A00(this);
                    if (objA00 == c0ay7) {
                        return c0ay7;
                    }
                } else {
                    if (i27 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                result = (Result) objA00;
                C43994Kop.A02(result, this.A01, this.A02, 44);
                obj3 = this.A01;
                obj4 = this.A02;
                i = 45;
                C43994Kop.A01(result, obj3, obj4, i);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C0AY c0ay8 = C0AY.A02;
                int i28 = this.A00;
                if (i28 == 0) {
                    C0AX.A01(objA00);
                    BinderClient binderClient2 = ((C42887KPm) this.A02).A00;
                    this.A00 = 1;
                    objA00 = binderClient2.A00(this);
                    if (objA00 == c0ay8) {
                        return c0ay8;
                    }
                } else {
                    if (i28 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                result = (Result) objA00;
                C43994Kop.A02(result, this.A01, this.A02, 46);
                obj3 = this.A01;
                obj4 = this.A02;
                i = 47;
                C43994Kop.A01(result, obj3, obj4, i);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C0AY c0ay9 = C0AY.A02;
                int i29 = this.A00;
                if (i29 == 0) {
                    C0AX.A01(objA00);
                    this.A00 = 1;
                    if (AbstractC43451vZ.A01(this, 10000L) == c0ay9) {
                        return c0ay9;
                    }
                } else {
                    if (i29 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                }
                C39705ItX c39705ItX3 = C39705ItX.A00;
                StringBuilder sbA0w = AbstractC36438HSt.A0w();
                sbA0w.append(((BluetoothSocketWrapper) this.A02).A03);
                c39705ItX3.mo0d("BluetoothSocketWrapper", AnonymousClass001.A0e("] Closing socket after 10000 to time out the connect() call", sbA0w));
                ((BluetoothSocket) this.A01).close();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                c39705ItX2 = C39705ItX.A00;
                sbA0x2 = AbstractC36438HSt.A0x();
                sbA0x2.append(this.A02);
                str2 = "] Discovering service: Success";
                c39705ItX2.mo0d("GattHandler", AnonymousClass001.A0e(str2, sbA0x2));
                return AbstractC42006Jte.A02(this.A01);
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj2 = this.A02;
                C39705ItX c39705ItX4 = C39705ItX.A00;
                StringBuilder sbA0x3 = AbstractC36438HSt.A0x();
                sbA0x3.append(this.A01);
                sbA0x3.append("] Discovering services: Failed, error(");
                c39705ItX4.mo1e("GattHandler", AnonymousClass001.A0a(obj2, sbA0x3));
                return AbstractC42006Jte.A01(obj2);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj2 = this.A02;
                c39705ItX = C39705ItX.A00;
                sbA0x = AbstractC36438HSt.A0x();
                sbA0x.append(this.A01);
                str = "] Requesting to read PSM characteristic: Failed, error(";
                sbA0x.append(str);
                c39705ItX.mo0d("GattHandler", AnonymousClass001.A0a(obj2, sbA0x));
                return AbstractC42006Jte.A01(obj2);
            case 44:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                c39705ItX2 = C39705ItX.A00;
                sbA0x2 = AbstractC36438HSt.A0x();
                sbA0x2.append(this.A02);
                str2 = "] Negotiating MTU 512: Success";
                c39705ItX2.mo0d("GattHandler", AnonymousClass001.A0e(str2, sbA0x2));
                return AbstractC42006Jte.A02(this.A01);
            case 45:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                obj2 = this.A02;
                c39705ItX = C39705ItX.A00;
                sbA0x = AbstractC36438HSt.A0x();
                sbA0x.append(this.A01);
                str = "] Negotiating MTU 512: Failed, error(";
                sbA0x.append(str);
                c39705ItX.mo0d("GattHandler", AnonymousClass001.A0a(obj2, sbA0x));
                return AbstractC42006Jte.A01(obj2);
            case 46:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                c51251OoY = (C51251OoY) this.A02;
                obj6 = this.A01;
                i4 = 3;
                C51251OoY.A06(c51251OoY, new C51175Ola(obj6, c51251OoY, i4));
                return C0Es.A00;
            case 47:
                if (this.A00 != 0) {
                    throw AnonymousClass001.A0N();
                }
                C0AX.A01(objA00);
                c51251OoY = (C51251OoY) this.A02;
                obj6 = this.A01;
                i4 = 5;
                C51251OoY.A06(c51251OoY, new C51175Ola(obj6, c51251OoY, i4));
                return C0Es.A00;
            case 49:
                c0ay = C0AY.A02;
                int i30 = this.A00;
                if (i30 != 0) {
                    if (i30 != 1) {
                        throw AnonymousClass001.A0N();
                    }
                    C0AX.A01(objA00);
                    return C0Es.A00;
                }
                C0AX.A01(objA00);
                if (((Transport) this.A02).A0A.get()) {
                    Device device = (Device) this.A01;
                    if (((EnumC39954Ixb) device.A00.A00).peerVideoSupported) {
                        device.A0J();
                    }
                }
                Device device2 = (Device) this.A01;
                this.A00 = 1;
                objA0H = device2.A0H(this);
                if (objA0H == c0ay) {
                }
                return C0Es.A00;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36564HYr(Object obj, Object obj2, InterfaceC09350Kg interfaceC09350Kg, int i) {
        super(2, interfaceC09350Kg);
        this.f2153$t = i;
        this.A01 = obj;
        this.A02 = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C36564HYr(Object obj, InterfaceC09350Kg interfaceC09350Kg, int i, int i2) {
        super(2, interfaceC09350Kg);
        this.f2153$t = i;
        this.A01 = obj;
    }
}
