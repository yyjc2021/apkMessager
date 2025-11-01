package p000X;

import android.app.Dialog;
import android.os.Handler;
import android.widget.ImageView;
import androidx.lifecycle.LiveData;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.msys.mca.MailboxNullable;
import com.google.common.collect.ImmutableList;
import com.instagram.direct.modularsync.orchestrator.MDCoreDeltaHandlingOrchestrator;
import com.instagram.direct.modularsync.subscriptionservice.impl.MDCoreThreadMetadataSubscriptionImpl;
import com.mapbox.mapboxsdk.C0424R;
import com.meta.compose.material3.bottomsheet.AnchoredDraggableState;
import com.meta.foa.cds.bottomsheet.MsgCdsBottomSheetFragment;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Heh */
/* loaded from: classes8.dex */
public final class C36872Heh extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2184$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C36872Heh(Object obj, int i) {
        super(1);
        this.f2184$t = i;
        this.A00 = obj;
    }

    public static Object A00(Object obj, C36872Heh c36872Heh) {
        C24750yX.A0G(obj, 0);
        return c36872Heh.A00;
    }

    private final void A01(MX4 mx4) {
        LiveData liveData;
        Throwable nullPointerException;
        C46812MRc c46812MRc;
        Object obj;
        NPO npoA00 = mx4 != null ? mx4.A00() : null;
        if (!NPO.A07(npoA00) || npoA00 == null || (obj = npoA00.A01) == null) {
            liveData = (LiveData) this.A00;
            if (npoA00 == null || (nullPointerException = npoA00.A02) == null) {
                nullPointerException = new NullPointerException();
            }
            c46812MRc = new C46812MRc();
            c46812MRc.A00 = null;
            c46812MRc.A01 = nullPointerException;
        } else {
            liveData = (LiveData) this.A00;
            c46812MRc = new C46812MRc();
            c46812MRc.A00 = obj;
            c46812MRc.A01 = null;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        liveData.postValue(c46812MRc);
    }

    private final void A02(List list) {
        C41609JkP c41609JkP;
        ArrayList<J98> arrayListA0t;
        List<JSI> listA0m;
        C36616HaR c36616HaR = ((C36738HcQ) A00(list, this)).A08;
        if (c36616HaR != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C03R c03r = ((C40313J9i) it.next()).A02;
                if (c03r != null && (c41609JkP = (C41609JkP) c03r.second) != null) {
                    List list2 = c41609JkP.A02;
                    List list3 = c41609JkP.A01;
                    String str = c41609JkP.A00;
                    if (str != null && list2 != null && list3 != null) {
                        List<C40748JQs> listA0m2 = AbstractC12100Xa.A0m(list2);
                        LinkedHashMap linkedHashMapA0s = AbstractC22352AkD.A0s(AbstractC93764aE.A03(listA0m2));
                        for (C40748JQs c40748JQs : listA0m2) {
                            String str2 = c40748JQs.A01;
                            HYD hydA01 = HYD.A01(null, c40748JQs.A00.A00.A00, null);
                            String str3 = c40748JQs.A01;
                            C24750yX.A0B(str3);
                            J98 j98 = new J98();
                            j98.A00 = hydA01;
                            j98.A01 = str3;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            linkedHashMapA0s.put(str2, j98);
                        }
                        synchronized (c36616HaR.A03) {
                            HashMap map = new HashMap(c36616HaR.A00);
                            HashMap map2 = new HashMap(c36616HaR.A01);
                            map2.putAll(linkedHashMapA0s);
                            map.put(str, list3);
                            c36616HaR.A00 = map;
                            c36616HaR.A01 = map2;
                            arrayListA0t = AnonymousClass001.A0t();
                            Iterator it2 = list3.iterator();
                            while (it2.hasNext()) {
                                J98 j982 = (J98) c36616HaR.A01.get(AnonymousClass001.A0h(it2));
                                if (j982 != null) {
                                    arrayListA0t.add(j982);
                                }
                            }
                        }
                        synchronized (c36616HaR.A02) {
                            listA0m = AbstractC12100Xa.A0m(c36616HaR.A04);
                        }
                        for (JSI jsi : listA0m) {
                            HYP hyp = (HYP) jsi.A00.get();
                            Set<J99> set = (Set) jsi.A01.get(str);
                            if (hyp != null) {
                                if (set != null) {
                                    for (J99 j99 : set) {
                                        ArrayList arrayListA1S = AnonymousClass177.A1S(arrayListA0t);
                                        for (J98 j983 : arrayListA0t) {
                                            arrayListA1S.add(new C39346InT(j983.A00, j983.A01, j99.A01, C05A.A0E()));
                                        }
                                        hyp.A0G(new C36617HaS(c36616HaR.A00, c36616HaR.A01), arrayListA1S, "stream", j99.A00);
                                    }
                                } else {
                                    HYP.A04(new RunnableC36810Hde(hyp, new C36617HaS(c36616HaR.A00, c36616HaR.A01), "stream"));
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        ImmutableList immutableList;
        C48118Mu3 c48118Mu3;
        MX4 mx4A00;
        boolean zA09;
        Object obj2;
        String string;
        AnonymousClass873 anonymousClass873;
        String str;
        int i;
        int i2;
        Function0 function0;
        Object obj3;
        LiveData liveData;
        NPO npoA00;
        Object obj4;
        InterfaceC60175UCf interfaceC60175UCf;
        float f;
        float f2;
        float fIntBitsToFloat;
        float f3;
        switch (this.f2184$t) {
            case 0:
                anonymousClass873 = ((C24751Bkq) this.A00).A01;
                str = null;
                i = 1;
                i2 = 66;
                anonymousClass873.A00(i, i2, str);
                return C0Es.A00;
            case 1:
                INZ inz = (INZ) A00(obj, this);
                inz.A06.invoke(obj, Integer.valueOf(inz.A01), Boolean.valueOf(inz.A07), inz.A05);
                return C0Es.A00;
            case 2:
                anonymousClass873 = ((IP5) this.A00).A00;
                str = null;
                i = 1;
                i2 = 61;
                anonymousClass873.A00(i, i2, str);
                return C0Es.A00;
            case 3:
                C2YD c2yd = (C2YD) obj;
                C24750yX.A0G(c2yd, 0);
                C84Q c84q = C84Q.A00;
                Object obj5 = this.A00;
                c2yd.A01(C139886ge.class, c84q, new C187658sI(obj5, 9), new C187658sI(obj5, 10), new C187658sI(obj5, 11));
                c2yd.A00(C139006fA.class, new C187658sI(obj5, 12));
                c2yd.A00(C139916gh.class, new C187658sI(obj5, 13));
                c2yd.A00(C140746iC.class, new C187658sI(obj5, 14));
                c2yd.A00(C84R.class, new C187658sI(obj5, 15));
                c2yd.A02(C84S.A00);
                return C0Es.A00;
            case 4:
                C2YW c2yw = (C2YW) obj;
                C24750yX.A0G(c2yw, 0);
                Object obj6 = this.A00;
                c2yw.A00(C139886ge.class, new C187658sI(obj6, 16));
                c2yw.A00(C139006fA.class, new C187658sI(obj6, 17));
                return C0Es.A00;
            case 5:
                function0 = ((C8y0) this.A00).A0C;
                function0.invoke();
                return C0Es.A00;
            case 6:
                HandlerC51350OrT handlerC51350OrT = (HandlerC51350OrT) this.A00;
                handlerC51350OrT.A01 = handlerC51350OrT.A00 - TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis());
                handlerC51350OrT.removeMessages(1);
                handlerC51350OrT.sendMessage(handlerC51350OrT.obtainMessage());
                return C0Es.A00;
            case 7:
                ((Handler) this.A00).removeMessages(1);
                return C0Es.A00;
            case 8:
                MailboxNullable mailboxNullable = (MailboxNullable) obj;
                if (mailboxNullable == null || (obj2 = mailboxNullable.value) == null) {
                    return null;
                }
                C273418w c273418wA01 = C273318u.A01(((C200539es) this.A00).A00, 66203);
                ECS ecs = (ECS) ((C5O9) obj2);
                if (ecs.mResultSet.getCount() == 0) {
                    return null;
                }
                MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(c273418wA01);
                C33291be c33291be = new C33291be();
                c33291be.A01 = EnumC84453wE.A03;
                c33291be.A00 = EnumC84453wE.A02;
                EnumC84453wE enumC84453wE = (EnumC84453wE) migColorSchemeA0o.CsK(c33291be.A00());
                int count = ecs.mResultSet.getCount();
                int i3 = 0;
                while (true) {
                    if (i3 >= count) {
                        i3 = 0;
                    } else if (!C24750yX.areEqual(AbstractC114135Xg.A03(ecs.mResultSet.getInteger(i3, 8)), enumC84453wE.text)) {
                        i3++;
                    }
                }
                Integer nullableInteger = ecs.mResultSet.getNullableInteger(i3, 21);
                if (nullableInteger != null) {
                    return new IFG(nullableInteger.intValue(), 4);
                }
                return null;
            case 9:
                InterfaceC44551KyX interfaceC44551KyX = (InterfaceC44551KyX) this.A00;
                if (!interfaceC44551KyX.BV1()) {
                    interfaceC44551KyX.start();
                }
                return C0Es.A00;
            case 10:
                ((InterfaceC44551KyX) this.A00).cancel();
                return C0Es.A00;
            case 11:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                C38597IRo c38597IRo = (C38597IRo) this.A00;
                c49412FrA0g.A02(C36628Had.A00(c38597IRo, 2), new Object[]{c38597IRo.A03.A03()});
                return C0Es.A00;
            case 12:
                ((C39143IhH) this.A00).A04.Bnd(EnumC39805IvC.A04, (Map) obj);
                return C0Es.A00;
            case 13:
                ((C4AO) this.A00).cancel();
                return C0Es.A00;
            case 14:
                ((C24924Bnd) this.A00).A02.A02.onClick(AbstractC165617oR.A0F(obj).A00());
                return C0Es.A00;
            case 15:
            case 17:
                ND8 nd8 = (ND8) obj;
                if (nd8.A00) {
                    obj3 = null;
                } else {
                    nd8.A00 = true;
                    obj3 = nd8.A01;
                }
                NPO npo = (NPO) obj3;
                if (npo != null) {
                    liveData = (LiveData) this.A00;
                    C82663sU c82663sU = (C82663sU) npo.A01;
                    npoA00 = NPO.A00(npo, c82663sU != null ? c82663sU.A00 : null);
                    liveData.setValue(npoA00);
                }
                return C0Es.A00;
            case 16:
            case 18:
                Throwable th = (Throwable) obj;
                if (th != null) {
                    liveData = (LiveData) this.A00;
                    npoA00 = NPO.A03(null, th);
                    liveData.setValue(npoA00);
                }
                return C0Es.A00;
            case 19:
                MX4 mx4 = (MX4) obj;
                Function1 function1 = (Function1) A00(mx4, this);
                C24750yX.A0G(function1, 1);
                Throwable th2 = mx4.A01;
                if (!AnonymousClass001.A1T(th2)) {
                    return N6Z.A01(th2);
                }
                try {
                    Object obj7 = mx4.A00;
                    return N6Z.A00(obj7 != null ? function1.invoke(obj7) : null);
                } catch (Throwable th3) {
                    return N6Z.A01(th3);
                }
            case 20:
                A01((MX4) obj);
                return C0Es.A00;
            case 21:
            case 22:
                C40746JQq c40746JQq = (C40746JQq) obj;
                Object obj8 = c40746JQq.A01;
                if (obj8 != null && (string = obj8.toString()) != null) {
                    return string;
                }
                OKO oko = c40746JQq.A00;
                if (oko == null) {
                    throw AnonymousClass001.A0P("Error information for mutation is not available.");
                }
                throw oko;
            case 23:
                J8L j8l = (J8L) obj;
                ImmutableList immutableList2 = null;
                if (j8l != null) {
                    immutableList2 = j8l.A00;
                    immutableList = j8l.A01;
                } else {
                    immutableList = null;
                }
                return C24750yX.A07(N0Y.A00(immutableList2, immutableList));
            case 24:
                MX4 mx42 = (MX4) obj;
                c48118Mu3 = (C48118Mu3) A00(mx42, this);
                synchronized (c48118Mu3) {
                    c48118Mu3.A00 = mx42;
                    mx4A00 = C48118Mu3.A00(c48118Mu3);
                    return mx4A00;
                }
            case 25:
                MX4 mx43 = (MX4) obj;
                c48118Mu3 = (C48118Mu3) A00(mx43, this);
                synchronized (c48118Mu3) {
                    c48118Mu3.A01 = mx43;
                    mx4A00 = C48118Mu3.A00(c48118Mu3);
                    return mx4A00;
                }
            case 26:
                A02((List) obj);
                return C0Es.A00;
            case 27:
                C36738HcQ c36738HcQ = (C36738HcQ) A00(obj, this);
                obj4 = c36738HcQ.A09;
                synchronized (obj4) {
                    Iterator it = c36738HcQ.A0C.iterator();
                    while (it.hasNext()) {
                        if (C24750yX.areEqual((C37004Hgt) it.next(), obj)) {
                            it.remove();
                        }
                    }
                    return C0Es.A00;
                }
            case 28:
                C36606HaH c36606HaH = (C36606HaH) A00(obj, this);
                obj4 = c36606HaH.A00;
                synchronized (obj4) {
                    Iterator it2 = c36606HaH.A01.iterator();
                    while (it2.hasNext()) {
                        if (C24750yX.areEqual((C36608HaJ) it2.next(), obj)) {
                            it2.remove();
                        }
                    }
                    return C0Es.A00;
                }
            case 29:
                C36616HaR c36616HaR = (C36616HaR) A00(obj, this);
                obj4 = c36616HaR.A02;
                synchronized (obj4) {
                    Iterator it3 = c36616HaR.A04.iterator();
                    while (it3.hasNext()) {
                        if (C24750yX.areEqual((JSI) it3.next(), obj)) {
                            it3.remove();
                        }
                    }
                    return C0Es.A00;
                }
            case 30:
                MDCoreDeltaHandlingOrchestrator mDCoreDeltaHandlingOrchestrator = (MDCoreDeltaHandlingOrchestrator) this.A00;
                MDCoreDeltaHandlingOrchestrator.A04(mDCoreDeltaHandlingOrchestrator, HUP.A00(EnumC39901Iwk.A03, mDCoreDeltaHandlingOrchestrator, 14));
                return C0Es.A00;
            case 31:
                MDCoreDeltaHandlingOrchestrator.A02(EnumC39901Iwk.A04, (MDCoreDeltaHandlingOrchestrator) this.A00, C43504KgX.A00, false);
                return C0Es.A00;
            case 32:
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                ((MDCoreThreadMetadataSubscriptionImpl) this.A00).A02.A00(obj);
                return C0Es.A00;
            case 34:
                return new C1J1((C1J5) A00(obj, this));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                DialogC37351HoZ dialogC37351HoZ = (DialogC37351HoZ) this.A00;
                if (dialogC37351HoZ.A01.A03) {
                    function0 = dialogC37351HoZ.A02;
                    function0.invoke();
                }
                return C0Es.A00;
            case 36:
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                interfaceC60175UCf = (InterfaceC60175UCf) obj;
                float fAp9 = ((JYC) A00(interfaceC60175UCf, this)).A03.A02.Ap9();
                float fIntBitsToFloat2 = Float.intBitsToFloat(AbstractC36437HSs.A07(((C58654TaR) interfaceC60175UCf).A08));
                if (!Float.isNaN(fAp9) && !Float.isNaN(fIntBitsToFloat2) && fIntBitsToFloat2 != 0.0f) {
                    f = (fAp9 + fIntBitsToFloat2) / fIntBitsToFloat2;
                    interfaceC60175UCf.D5m(AbstractC57398Smc.A00(0.5f, f));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                Dialog dialog = (Dialog) this.A00;
                dialog.show();
                return new C58606TZe(dialog, 5);
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                interfaceC60175UCf = (InterfaceC60175UCf) obj;
                AnchoredDraggableState anchoredDraggableState = ((JYC) A00(interfaceC60175UCf, this)).A03;
                float fAp92 = anchoredDraggableState.A02.Ap9();
                float fA00 = AnchoredDraggableState.A01(anchoredDraggableState).A00();
                f = 0.0f;
                if (fAp92 < fA00) {
                    float f4 = fA00 - fAp92;
                    if (f4 > 0.0f) {
                        f2 = 1.0f;
                        float fIntBitsToFloat3 = Float.intBitsToFloat(AbstractC36437HSs.A07(((C58654TaR) interfaceC60175UCf).A08));
                        fIntBitsToFloat = (fIntBitsToFloat3 + f4) / fIntBitsToFloat3;
                        f3 = f2 / fIntBitsToFloat;
                        interfaceC60175UCf.D4I(f3);
                        interfaceC60175UCf.D5m(AbstractC57398Smc.A00(0.5f, f));
                        return C0Es.A00;
                    }
                }
                f3 = 1.0f;
                interfaceC60175UCf.D4I(f3);
                interfaceC60175UCf.D5m(AbstractC57398Smc.A00(0.5f, f));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                interfaceC60175UCf = (InterfaceC60175UCf) obj;
                AnchoredDraggableState anchoredDraggableState2 = ((JYC) A00(interfaceC60175UCf, this)).A03;
                float fAp93 = anchoredDraggableState2.A02.Ap9();
                float fA002 = AnchoredDraggableState.A01(anchoredDraggableState2).A00();
                f = 0.0f;
                if (fAp93 < fA002) {
                    float f5 = fA002 - fAp93;
                    if (f5 > 0.0f) {
                        fIntBitsToFloat = Float.intBitsToFloat(AbstractC36437HSs.A07(((C58654TaR) interfaceC60175UCf).A08));
                        f2 = fIntBitsToFloat + f5;
                        f3 = f2 / fIntBitsToFloat;
                        interfaceC60175UCf.D4I(f3);
                        interfaceC60175UCf.D5m(AbstractC57398Smc.A00(0.5f, f));
                        return C0Es.A00;
                    }
                }
                f3 = 1.0f;
                interfaceC60175UCf.D4I(f3);
                interfaceC60175UCf.D5m(AbstractC57398Smc.A00(0.5f, f));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((Number) obj).floatValue();
                return AbstractC22353AkE.A0t(this.A00);
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                MsgCdsBottomSheetFragment msgCdsBottomSheetFragment = (MsgCdsBottomSheetFragment) this.A00;
                zA09 = MsgCdsBottomSheetFragment.A09(msgCdsBottomSheetFragment.requireArguments(), msgCdsBottomSheetFragment, false);
                return Boolean.valueOf(zA09);
            case 44:
                function0 = ((C38575IQr) this.A00).A01;
                function0.invoke();
                return C0Es.A00;
            case 45:
                Function0 function02 = ((C38575IQr) this.A00).A02;
                if (function02 != null) {
                    function02.invoke();
                    zA09 = true;
                } else {
                    zA09 = false;
                }
                return Boolean.valueOf(zA09);
            case 46:
                function0 = ((IRL) this.A00).A08;
                function0.invoke();
                return C0Es.A00;
            case 47:
                ((C2JG) A00(obj, this)).A03(obj);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C5IB c5ib = (C5IB) obj;
                C24750yX.A0G(c5ib, 0);
                C5I8 c5i8 = ((C39711Itg) this.A00).A0A;
                C24750yX.A0G(c5i8, 0);
                c5ib.A03 = c5i8;
                c5ib.A0C = true;
                return C0Es.A00;
            case 49:
                C49412Fr c49412FrA0g2 = AbstractC22355AkG.A0g(obj);
                C25269BtP c25269BtP = (C25269BtP) this.A00;
                c49412FrA0g2.A01(c25269BtP.A01, ImageView.ScaleType.CENTER_CROP, C43356Ke4.A00);
                c49412FrA0g2.A02(C36628Had.A00(c25269BtP, 7), new Object[]{c25269BtP.A00});
                return C0Es.A00;
        }
    }
}
