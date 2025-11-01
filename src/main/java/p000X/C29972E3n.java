package p000X;

import android.R;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.text.SpannableStringBuilder;
import android.view.DragEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.compose.p002ui.platform.AndroidComposeView;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.messaging.aibot.botpicker.common.AiBotPickerEntryPointResolver;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.photos.service.MediaMessageItem;
import com.facebook.privacy.e2ee.KeyPairVersion;
import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import com.facebook.video.common.playerorigin.PlayerOrigin;
import com.facebook.xapp.messaging.threadview.model.botresponse.BotResponseMetadata;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* renamed from: X.E3n */
/* loaded from: classes6.dex */
public final class C29972E3n extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f1564$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C29972E3n(int i, Object obj, Object obj2, Object obj3) {
        super(1);
        this.f1564$t = i;
        this.A01 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
    }

    public static void A00(Context context, ViewGroup viewGroup, C40942JYw c40942JYw) {
        viewGroup.addView(Ca0.A00(context, c40942JYw));
    }

    /* JADX WARN: Removed duplicated region for block: B:279:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x06a0 A[PHI: r9
      0x06a0: PHI (r9v7 java.lang.String) = (r9v8 java.lang.String), (r9v9 java.lang.String) binds: [B:389:0x0697, B:386:0x068f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x0a66  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C1GB c1gbA05;
        boolean zA1Z;
        String strAyR;
        BotResponseMetadata botResponseMetadata;
        C2JG c2jg;
        Object objA00;
        C41681s6 c41681s6A0R;
        C57162hE c57162hE;
        C62112rg c62112rgA0A;
        C31729ErU c31729ErU;
        C31730ErV c31730ErV;
        Object obj2;
        String str;
        HTZ htz;
        InterfaceC44543KyP interfaceC44543KyPAnO;
        C118825ig c118825ig;
        MotionEvent motionEvent;
        int i;
        C36443HSz c36443HSz;
        C7c1 c6if;
        Object obj3 = obj;
        switch (this.f1564$t) {
            case 0:
                if (!((AbstractC58722TbZ) obj3).A09) {
                    return SUC.A04;
                }
                C0BN c0bn = (C0BN) this.A00;
                c0bn.element = c0bn.element;
                return SUC.A03;
            case 1:
                InterfaceC60171UCb interfaceC60171UCb = (InterfaceC60171UCb) obj3;
                S6M s6m = (S6M) interfaceC60171UCb;
                if (((AndroidComposeView) TVU.A05((AbstractC58722TbZ) this.A02)).A0Z.A00.contains(s6m)) {
                    DragEvent dragEvent = ((C57096Sdn) this.A00).A00;
                    if (AbstractC57383SmN.A00(s6m, (Float.floatToRawIntBits(dragEvent.getX()) << 32) | (Float.floatToRawIntBits(dragEvent.getY()) & KeyPairVersion.UINT32MAX))) {
                        ((C03G) this.A01).element = interfaceC60171UCb;
                        return SUC.A02;
                    }
                }
                return SUC.A03;
            case 2:
                if (C24750yX.areEqual(obj3, this.A01)) {
                    zA1Z = false;
                } else {
                    if (C24750yX.areEqual(obj3, ((C58647TaK) this.A02).A05)) {
                        throw AnonymousClass001.A0P("Focus search landed at the root.");
                    }
                    zA1Z = AbstractC165627oS.A1Z(obj3, (Function1) this.A00);
                }
                return Boolean.valueOf(zA1Z);
            case 3:
                C2KK c2kk = (C2KK) obj3;
                C24750yX.A0G(c2kk, 0);
                C0M4 c0m4 = ((C273418w) this.A01).A00;
                C131276Fw c131276Fw = (C131276Fw) c0m4.get();
                IQP iqp = (IQP) this.A02;
                String str2 = iqp.A06;
                PlayerOrigin playerOrigin = (PlayerOrigin) this.A00;
                C6IX c6ixA06 = c131276Fw.A07(playerOrigin, str2).A06();
                if (c6ixA06 != null) {
                    if (c6ixA06.A00()) {
                        if (c2kk.A00 < 90.0f) {
                            c6if = new C6IF(EnumC105054wK.A09);
                            IQP.A05(iqp, playerOrigin, (C131276Fw) c0m4.get(), c6if);
                        }
                    } else if (c2kk.A00 >= 90.0f) {
                        c6if = new C6JU(EnumC105054wK.A09, -1);
                        IQP.A05(iqp, playerOrigin, (C131276Fw) c0m4.get(), c6if);
                    }
                }
                return C0Es.A00;
            case 4:
                AbstractC22352AkD.A1P(obj3);
                IQP.A05((IQP) this.A02, (PlayerOrigin) this.A00, (C131276Fw) AbstractC165617oR.A0o(this.A01), new C6JU(EnumC105054wK.A2g, -1));
                return C0Es.A00;
            case 5:
                motionEvent = (MotionEvent) obj3;
                C24750yX.A0G(motionEvent, 0);
                htz = (HTZ) this.A01;
                C24750yX.A0G(htz, 0);
                InterfaceC44543KyP interfaceC44543KyPAnO2 = htz.AnO(41);
                if (interfaceC44543KyPAnO2 != null) {
                    AbstractC36766Hcw.A01(htz, (C118825ig) this.A00, C44871L9k.A01, interfaceC44543KyPAnO2);
                }
                i = 45;
                interfaceC44543KyPAnO = htz.AnO(i);
                if (interfaceC44543KyPAnO != null) {
                    c118825ig = (C118825ig) this.A00;
                    View view = (View) this.A02;
                    C36443HSz c36443HSzA0k = AbstractC22355AkG.A0k(htz);
                    c36443HSzA0k.A03(c118825ig);
                    Context context = c118825ig.A00;
                    C24750yX.A0C(context);
                    LinkedHashMap linkedHashMapA10 = C18N.A10();
                    linkedHashMapA10.put("x", Integer.valueOf(CZZ.A00(context, motionEvent.getX())));
                    linkedHashMapA10.put("y", Integer.valueOf(CZZ.A00(context, motionEvent.getY())));
                    linkedHashMapA10.put("content_width", Integer.valueOf(CZZ.A00(context, view.getWidth())));
                    linkedHashMapA10.put("content_height", Integer.valueOf(CZZ.A00(context, view.getHeight())));
                    linkedHashMapA10.put(C18M.A00(22), Integer.valueOf(CZZ.A00(context, C18O.A08(context).widthPixels)));
                    linkedHashMapA10.put(C18M.A00(34), Integer.valueOf(CZZ.A00(context, C18O.A08(context).heightPixels)));
                    c36443HSzA0k.A04(linkedHashMapA10, 2);
                    c36443HSz = c36443HSzA0k;
                    AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPAnO);
                }
                return C0Es.A00;
            case 6:
                motionEvent = (MotionEvent) obj3;
                C24750yX.A0G(motionEvent, 0);
                htz = (HTZ) this.A01;
                C24750yX.A0G(htz, 0);
                InterfaceC44543KyP interfaceC44543KyPAnO3 = htz.AnO(43);
                if (interfaceC44543KyPAnO3 != null) {
                    AbstractC36766Hcw.A01(htz, (C118825ig) this.A00, C44871L9k.A01, interfaceC44543KyPAnO3);
                }
                i = 44;
                interfaceC44543KyPAnO = htz.AnO(i);
                if (interfaceC44543KyPAnO != null) {
                }
                return C0Es.A00;
            case 7:
                C118825ig c118825ig2 = (C118825ig) this.A00;
                HTZ htz2 = (HTZ) this.A01;
                C18P.A1I(c118825ig2, htz2);
                InterfaceC44543KyP interfaceC44543KyPA0C = htz2.A0C();
                if (interfaceC44543KyPA0C != null) {
                    AbstractC36766Hcw.A01(htz2, c118825ig2, C44871L9k.A01, interfaceC44543KyPA0C);
                }
                return C0Es.A00;
            case 8:
                long j = ((C41735Jmg) obj3).A00;
                HTZ htz3 = (HTZ) this.A02;
                C41722JmS c41722JmS = ((C26096CRp) this.A00).A00;
                C118825ig c118825ig3 = (C118825ig) this.A01;
                C24750yX.A0I(htz3, c41722JmS);
                C24750yX.A0G(c118825ig3, 3);
                List listA0J = htz3.A0J();
                C24750yX.A0C(listA0J);
                ArrayList arrayListA1R = AnonymousClass177.A1R(listA0J);
                Iterator it = listA0J.iterator();
                while (it.hasNext()) {
                    arrayListA1R.add(AbstractC41005Jac.A01(c118825ig3, AbstractC22358AkJ.A0s(it), j));
                }
                return new BTS(c41722JmS, arrayListA1R);
            case 9:
                C24750yX.A0G(obj3, 0);
                HTZ htz4 = (HTZ) this.A02;
                InterfaceC44543KyP interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                C36443HSz c36443HSz2 = new C36443HSz();
                c36443HSz2.A04(obj3, 0);
                AbstractC36766Hcw.A01(htz4, (C118825ig) this.A00, c36443HSz2.A01(), interfaceC44543KyP);
                return C0Es.A00;
            case 10:
                int iA01 = AnonymousClass001.A01(obj3);
                htz = (HTZ) this.A02;
                interfaceC44543KyPAnO = (InterfaceC44543KyP) this.A01;
                C36443HSz c36443HSz3 = new C36443HSz();
                c36443HSz3.A02(Integer.valueOf(iA01));
                c118825ig = (C118825ig) this.A00;
                c36443HSz3.A03(c118825ig);
                c36443HSz = c36443HSz3;
                AbstractC22353AkE.A1S(htz, c118825ig, c36443HSz, interfaceC44543KyPAnO);
                return C0Es.A00;
            case 11:
                C273418w.A0G((C273418w) this.A00);
                throw AnonymousClass001.A0R("fbUserSession");
            case 12:
                Map.Entry entry = (Map.Entry) obj3;
                C24750yX.A0G(entry, 0);
                String strA0j = AnonymousClass001.A0j(entry);
                FilterModel filterModel = (FilterModel) entry.getValue();
                AbstractMap abstractMap = (AbstractMap) this.A01;
                InterfaceC55982Rti interfaceC55982Rti = (InterfaceC55982Rti) abstractMap.get(strA0j);
                if (interfaceC55982Rti == null || !C24750yX.areEqual(interfaceC55982Rti.Aor(), filterModel)) {
                    C54364R2o c54364R2o = (C54364R2o) this.A02;
                    InterfaceC55631Rlt interfaceC55631Rlt = c54364R2o.A01;
                    if (interfaceC55631Rlt == null) {
                        throw AnonymousClass001.A0O();
                    }
                    InterfaceC55982Rti interfaceC55982RtiAos = interfaceC55631Rlt.Aos(filterModel);
                    abstractMap.put(strA0j, interfaceC55982RtiAos);
                    FilterManagerImpl filterManagerImpl = (FilterManagerImpl) this.A00;
                    interfaceC55982RtiAos.A96(c54364R2o.A00(filterManagerImpl, strA0j));
                    c54364R2o.A01(filterManagerImpl, strA0j);
                }
                return C0Es.A00;
            case 13:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj3);
                IQ2 iq2 = (IQ2) this.A02;
                InterfaceC89594Fw interfaceC89594Fw = IQ2.A09;
                C89744Gn c89744Gn = iq2.A03;
                c4b5A0F.A00();
                C2JG c2jg2 = (C2JG) this.A00;
                c89744Gn.A00(new C4b5());
                c2jg2.A05(C29752Dxl.A00);
                return C0Es.A00;
            case 14:
                IMD imd = (IMD) this.A02;
                Object obj4 = this.A00;
                AbstractC10200Or.A0B(AbstractC22353AkE.A0B(this.A01), AbstractC93734aB.A0D(AbstractC93734aB.A0F(AbstractC10760Rg.A0Z("https://www.internalfb.com/intern/mobile_builds/", 1 - imd.A03.intValue() != 0 ? "facebook_for_android" : "messenger_for_android"))));
                AbstractC22360AkL.A1B(imd.A02, obj4);
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "dogfooding_assistant");
                if (c62112rgA0A.isSampled()) {
                    str = "update_app";
                    c62112rgA0A.A7f(AbstractC93724aA.A00(26), str);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 15:
                IME ime = (IME) this.A02;
                Object obj5 = this.A00;
                new C14560do(new C16070gR("android.intent.action.VIEW")).Bd4(AbstractC22353AkE.A0B(this.A01), AbstractC93734aB.A0F(ime.A03));
                AbstractC22360AkL.A1B(ime.A01, obj5);
                c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "dogfooding_assistant");
                if (c62112rgA0A.isSampled()) {
                    str = "open_deeplink";
                    c62112rgA0A.A7f(AbstractC93724aA.A00(26), str);
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 16:
                C9ND.A05((FbUserSession) this.A00, (C2H4) this.A01, null, C0RG.A00);
                return C0Es.A00;
            case 17:
                C1928898c.A02((C1928898c) this.A00, C1928898c.A08, 2);
                ((C193739Ck) this.A02).A05.invoke(obj3);
                obj2 = this.A01;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 18:
                ((C91K) AbstractC29061Hl.A06((AnonymousClass473) this.A00, 66492)).A00();
                return C0Es.A00;
            case 19:
                AbstractC26235CZs.A00((FbUserSession) this.A01, (C41681s6) this.A00, ((C24452Bg1) this.A02).A03);
                return C0Es.A00;
            case 20:
                throw AnonymousClass001.A0R("quest");
            case 21:
                throw AnonymousClass001.A0R("worldRecommendation");
            case 22:
                C24750yX.A0F(this.A00);
                throw AnonymousClass001.A0R("clickListener");
            case 23:
                C24750yX.A0G(obj3, 0);
                if (C18N.A1X(((C41868Jqo) C272118f.A01(114907)).A02(), 72339167812059388L)) {
                    long jA01 = C273418w.A01((C273418w) this.A01);
                    C26736Cij c26736Cij = (C26736Cij) this.A02;
                    if (jA01 - c26736Cij.A00 >= AbstractC066207a.A04(C18N.A0B(((C41868Jqo) C272118f.A01(114907)).A02(), 72620642788704297L), 0L, 1000L)) {
                        c26736Cij.A00 = jA01;
                        ((C89744Gn) this.A00).A00(new Object[]{obj3}[0]);
                    }
                } else {
                    ((C89744Gn) this.A00).A00(new Object[]{obj3}[0]);
                }
                return C0Es.A00;
            case 24:
                C24750yX.A0G(obj3, 0);
                if (C18N.A1X(((C41868Jqo) C272118f.A01(114907)).A02(), 72339167812059388L)) {
                    long jA012 = C273418w.A01((C273418w) this.A01);
                    C26736Cij c26736Cij2 = (C26736Cij) this.A02;
                    if (jA012 - c26736Cij2.A00 >= AbstractC066207a.A04(C18N.A0B(((C41868Jqo) C272118f.A01(114907)).A02(), 72620642788704297L), 0L, 1000L)) {
                        c26736Cij2.A00 = jA012;
                    }
                    return C0Es.A00;
                }
                obj2 = this.A00;
                AbstractC22352AkD.A1V(obj2, obj3);
                return C0Es.A00;
            case 25:
                ((AbstractC36451HTl) this.A02).DHT((C111725Lp) this.A01, (AbstractC36450HTk) this.A00);
                return C0Es.A00;
            case 26:
                Canvas canvas = (Canvas) obj3;
                C24750yX.A0G(canvas, 0);
                canvas.concat((Matrix) this.A01);
                canvas.drawBitmap((Bitmap) this.A00, 0.0f, 0.0f, (Paint) this.A02);
                return C0Es.A00;
            case 27:
                ViewGroup viewGroup = (ViewGroup) obj3;
                C24750yX.A0G(viewGroup, 0);
                Context context2 = (Context) this.A00;
                C40309J9e c40309J9e = AbstractC40535JIc.A00;
                Spinner spinner = new Spinner(context2);
                String str3 = c40309J9e.A00;
                List listA07 = C24750yX.A07(AbstractC10760Rg.A0Z(str3, ": original"));
                List list = c40309J9e.A01;
                ArrayList arrayListA1R2 = AnonymousClass177.A1R(list);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayListA1R2.add(AbstractC10760Rg.A0k(str3, ": ", (String) AbstractC22353AkE.A12(it2).first));
                }
                spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context2, R.layout.simple_spinner_dropdown_item, AbstractC12100Xa.A0e(arrayListA1R2, listA07)));
                spinner.setOnItemSelectedListener(new C27935DFi(context2, c40309J9e, 1));
                viewGroup.addView(spinner);
                A00(context2, viewGroup, JK6.A09);
                A00(context2, viewGroup, JK6.A02);
                A00(context2, viewGroup, JK6.A0A);
                A00(context2, viewGroup, JK6.A03);
                A00(context2, viewGroup, JK6.A04);
                A00(context2, viewGroup, JK6.A00);
                A00(context2, viewGroup, JK6.A01);
                A00(context2, viewGroup, JK6.A08);
                A00(context2, viewGroup, JK6.A05);
                A00(context2, viewGroup, JK6.A07);
                A00(context2, viewGroup, JK6.A06);
                Iterator itA10 = AbstractC22353AkE.A10(this.A01);
                while (itA10.hasNext()) {
                    A00(context2, viewGroup, (C40942JYw) itA10.next());
                }
                return C0Es.A00;
            case 28:
                throw AnonymousClass001.A0R("internalBottomSheetListener");
            case 29:
                GRZ grz = (GRZ) this.A02;
                Object obj6 = this.A01;
                if (obj == null) {
                    obj3 = C17700kr.A00;
                }
                Context context3 = (Context) this.A00;
                return C2AA.A00(new EL1(C29979E3u.A00(context3, obj3, grz, obj6, 4), 1), AbstractC47460MiU.A00(context3, grz.A0A, "content_provider", C18N.A13(EnumC1081956b.A09), C18N.A13(EnumC1082056c.A04)), C273418w.A0E(grz.A04));
            case 30:
                D35 d35 = (D35) obj3;
                FbUserSession fbUserSession = (FbUserSession) this.A01;
                if (d35 == null) {
                    return C1FJ.A01;
                }
                ImmutableList immutableListA0d = C18N.A0d(D35.A00(d35));
                GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                graphQlQueryParamSetA0U.A07("target_accounts", immutableListA0d);
                return AbstractC22361AkM.A0h(fbUserSession, graphQlQueryParamSetA0U, new C84803wu(I3H.class, "FxFbLogNativeAuthAppStartDataMutation", null, null, "fbandroid", -1890615920, 0, 3209698921L, 3209698921L, false, true));
            case 31:
                GamingLoginNativeToSComponent gamingLoginNativeToSComponent = (GamingLoginNativeToSComponent) this.A02;
                Context contextA0B = AbstractC22353AkE.A0B(this.A01);
                C23416B7l c23416B7lA0w = ((C45907LmD) this.A00).A0w();
                GamingLoginNativeToSComponent.A0A(contextA0B, gamingLoginNativeToSComponent, c23416B7lA0w != null ? c23416B7lA0w.A0t(-1891164985) : null);
                return C0Es.A00;
            case 32:
                AKS aks = (AKS) this.A02;
                C193329Ai c193329Ai = (C193329Ai) this.A00;
                C24750yX.A0F(c193329Ai);
                AKS.A00(c193329Ai, aks, (C113955Wf) this.A01);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                J8E j8e = (J8E) obj3;
                View view2 = (View) this.A01;
                view2.setTranslationY(0.0f);
                if (j8e != null) {
                    C37560Hst.A00(AbstractC93734aB.A0B((View) this.A00), view2, j8e, (C37560Hst) this.A02);
                }
                return C0Es.A00;
            case 34:
                C31910Evc c31910Evc = (C31910Evc) this.A02;
                GRX grx = (GRX) this.A00;
                long j2 = ((C31737Erc) this.A01).A05;
                C56332fO c56332fO = new C56332fO(C18O.A0A(C18P.A0J(c31910Evc.A01), "ls_inbox2_vpv"), 74);
                if (C0JZ.A00(c56332fO) && (c31730ErV = (C31730ErV) grx.A03.A06(j2)) != null) {
                    GRX.A02(c56332fO, FOR.A09, c31730ErV);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                GRX grx2 = (GRX) this.A00;
                long j3 = ((C31734ErZ) this.A01).A00;
                C56332fO c56332fO2 = new C56332fO(C18O.A0A(AbstractC93754aD.A0K(), "ls_inbox2_vpv"), 74);
                if (C0JZ.A00(c56332fO2) && (c31729ErU = (C31729ErU) grx2.A01.A06(j3)) != null) {
                    GRX.A01(c56332fO2, FOR.A08, c31729ErU);
                }
                return C0Es.A00;
            case 36:
                C24456Bg5 c24456Bg5 = (C24456Bg5) this.A02;
                Set set = (Set) c24456Bg5.A01.A01;
                if (!set.isEmpty()) {
                    AbstractC26244CaF.A00(AbstractC22359AkK.A09(this.A01), c24456Bg5.A03, Integer.valueOf(set.size()), c24456Bg5.A04, AbstractC22352AkD.A0w(c24456Bg5.A02, 1));
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                InterfaceC881248q interfaceC881248q = (InterfaceC881248q) obj3;
                boolean zA1b = AbstractC93734aB.A1b(interfaceC881248q);
                AnonymousClass271 anonymousClass271A0Y = null;
                C29X c29xA00 = C61682qx.A00(null, C0RG.A0D, zA1b ? 1 : 0, AbstractC22359AkK.A07());
                long jDoubleToRawLongBits = Double.doubleToRawLongBits(260.0d);
                Integer num = C0RG.A00;
                C29X c29xA002 = C61682qx.A00(c29xA00, num, zA1b ? 1 : 0, jDoubleToRawLongBits);
                long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(240.0d);
                Integer num2 = C0RG.A0C;
                C29X c29xA003 = C61682qx.A00(c29xA002, num2, zA1b ? 1 : 0, jDoubleToRawLongBits2);
                C25225Bsc c25225Bsc = (C25225Bsc) this.A02;
                Object obj7 = this.A01;
                C29X c29xA0Y = AbstractC165627oS.A0Y(C61692qy.A01(c29xA003, C0RG.A1G, C22403Al3.A02(c25225Bsc, obj7, 17), 2), num, C22403Al3.A02(c25225Bsc, obj7, 18));
                C2JG c2jg3 = (C2JG) this.A00;
                C41681s6 c41681s6AgU = interfaceC881248q.AgU();
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6AgU);
                InterfaceC84623wX interfaceC84623wX = InterfaceC84623wX.A01;
                C53G c53gA0E = AbstractC165607oQ.A0E();
                c53gA0E.A01(interfaceC84623wX);
                C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0E);
                C41681s6 c41681s6 = c2h4A0V.A00;
                C53E c53eA06 = C53C.A06(c41681s6);
                c53eA06.A2P(c25225Bsc.A03);
                C2GD c2gd = C2GD.ABSOLUTE;
                c53eA06.A25(c2gd);
                c53eA06.A0q(100.0f);
                c53eA06.A0b(100.0f);
                c53eA06.A2R(c53fA0G);
                c53eA06.A2T(C25225Bsc.A0J);
                c53eA06.A2Q(new C189468wC(c2jg3, c25225Bsc, zA1b ? 1 : 0));
                AbstractC165627oS.A1E(c53eA06, c2h4A0V);
                FbUserSession fbUserSession2 = c25225Bsc.A07;
                C29X c29xA0Q = AbstractC165637oT.A0Q(C61692qy.A01(C61682qx.A00(AbstractC120875mq.A00(AbstractC165637oT.A0O(C61672qw.A00(null, num, 100.0f, zA1b ? 1 : 0), num2, 72.0d, zA1b ? 1 : 0), 0.9f), C0RG.A0j, 1, AbstractC165617oR.A04()), C0RG.A0Y, c2gd, 1), num, AbstractC165627oS.A08(c2jg3), 2);
                C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
                C41681s6 c41681s62 = c2h4A0V2.A00;
                C2HE c2heA05 = C2H9.A05(c41681s62, zA1b ? 1 : 0);
                c2heA05.A2p(c25225Bsc.A0A);
                AnonymousClass277 anonymousClass277 = AnonymousClass277.START;
                EnumC45451zD enumC45451zD = EnumC45451zD.A04;
                AbstractC22355AkG.A1G(c2heA05, enumC45451zD, anonymousClass277);
                EnumC45451zD enumC45451zD2 = EnumC45451zD.A07;
                c2heA05.A13(AbstractC165607oQ.A02(enumC45451zD2));
                c2heA05.A2q(c25225Bsc.A0H);
                c2heA05.A2W();
                c2heA05.A2g(1);
                c2heA05.A2R();
                c2heA05.A2T();
                AbstractC93744aC.A1H(c2h4A0V2, c2heA05);
                if (c25225Bsc.A0I) {
                    C29X c29xA004 = C61672qw.A00(AbstractC22360AkL.A0U(null, num2, 1), num, 85.0f, zA1b ? 1 : 0);
                    C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
                    c2h4A0V3.A00(C25225Bsc.A05(c2h4A0V3, c25225Bsc));
                    C49312Fh c49312FhA0V = AbstractC22353AkE.A0V(c2h4A0V3, zA1b ? 1 : 0);
                    c49312FhA0V.A0H();
                    AbstractC22353AkE.A1D(EnumC34131dQ.A0x, AbstractC165617oR.A0D(c25225Bsc.A08), c49312FhA0V, c25225Bsc.A0A.BMz());
                    c49312FhA0V.A0a(24.0f);
                    c49312FhA0V.A0p(24.0f);
                    AbstractC22355AkG.A1G(c49312FhA0V, enumC45451zD, anonymousClass277);
                    c49312FhA0V.A13(AbstractC165607oQ.A02(enumC45451zD2));
                    AbstractC165607oQ.A1Q(c2h4A0V3, c49312FhA0V);
                    c1gbA05 = C2H5.A0Y(c41681s62, c2h4A0V3, c29xA004);
                } else {
                    c1gbA05 = C25225Bsc.A05(c2h4A0V2, c25225Bsc);
                }
                c2h4A0V2.A00(c1gbA05);
                String str4 = c25225Bsc.A0C;
                if (str4 != null) {
                    String strA09 = AbstractC480029j.A09(c2h4A0V2, str4, 2132018193);
                    if (c25225Bsc.A04 == EnumC25989CMj.IS_PARODY_AND_ACKNOWLEDGED) {
                        C272118f.A01(67762);
                        String strA08 = C18N.A1X(AbstractC93734aB.A0o(fbUserSession2, zA1b ? 1 : 0), 72340890081368175L) ? AbstractC480029j.A08(c2h4A0V2, 2132018192) : null;
                        C29X c29xA0U = AbstractC22360AkL.A0U(null, num2, 1);
                        C2H4 c2h4A0V4 = AbstractC165627oS.A0V(c41681s62);
                        if (strA08 != null) {
                            c2h4A0V4.A00(C25225Bsc.A06(c2h4A0V4, c25225Bsc, strA08));
                        }
                        c2h4A0V4.A00(C25225Bsc.A06(c2h4A0V4, c25225Bsc, strA09));
                        Integer num3 = c25225Bsc.A0B;
                        if (num3 != null) {
                            c2h4A0V4.A00(C25225Bsc.A06(c2h4A0V4, c25225Bsc, AbstractC480029j.A09(c2h4A0V4, C0RB.A00(C18N.A0F(AbstractC480329m.A00(c2h4A0V4)), num3, Integer.valueOf(SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE), zA1b, true, zA1b), 2132034746)));
                        }
                        anonymousClass271A0Y = C2H5.A0Y(c41681s62, c2h4A0V4, c29xA0U);
                    }
                }
                AbstractC165627oS.A1I(anonymousClass271A0Y, c41681s6, c2h4A0V2, c2h4A0V, c29xA0Q);
                return C2H5.A0F(c41681s6AgU, c2h4A0V, c29xA0Y);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                C24572Bhx c24572Bhx = (C24572Bhx) this.A02;
                C273418w c273418w = (C273418w) this.A01;
                CZN czn = c24572Bhx.A03;
                BSV bsv = c24572Bhx.A02;
                C07 c07 = (C07) czn;
                C24750yX.A0G(bsv, 0);
                C22367AkT c22367AkT = c07.A08;
                if (c22367AkT != null) {
                    Context context4 = c07.A00;
                    InterfaceC875145m interfaceC875145m = c07.A03;
                    String str5 = bsv.A03;
                    String str6 = bsv.A04;
                    EnumC56809SWr enumC56809SWr = (EnumC56809SWr) bsv.A01;
                    AiBotPickerEntryPointResolver aiBotPickerEntryPointResolver = c07.A05;
                    c22367AkT.A0G(context4, enumC56809SWr, aiBotPickerEntryPointResolver != null ? aiBotPickerEntryPointResolver.A01 : null, interfaceC875145m, str5, str6, bsv.A05);
                }
                D9J d9j = (D9J) C273418w.A0D(c273418w);
                C2ON c2on = c24572Bhx.A00;
                C62112rg c62112rgA0A2 = C18O.A0A(C273418w.A03(d9j.A00), C18M.A00(1617));
                if (c62112rgA0A2.isSampled()) {
                    AbstractC22356AkH.A16(c2on, c62112rgA0A2);
                }
                DAQ.A01("ai_home_see_all_clicked", 283782991);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                D9J d9j2 = (D9J) AbstractC165617oR.A0o(this.A01);
                C2ON c2on2 = ((C24572Bhx) this.A02).A00;
                c62112rgA0A = C18O.A0A(C273418w.A03(d9j2.A00), C18M.A00(1618));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A5q(c2on2, "entry_point");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
            default:
                c41681s6A0R = AbstractC22353AkE.A0R(this.A01);
                c57162hE = (C57162hE) this.A00;
                C25502Bxe.A06(c41681s6A0R, c57162hE);
                return C0Es.A00;
            case 44:
                c41681s6A0R = AbstractC22353AkE.A0R(this.A01);
                c57162hE = (C57162hE) this.A00;
                CallerContext callerContext = BsJ.A0N;
                C25502Bxe.A06(c41681s6A0R, c57162hE);
                return C0Es.A00;
            case 45:
                String strA00 = ((C27484Cvt) obj3).A00();
                C2JG c2jg4 = (C2JG) this.A01;
                c2jg = (C2JG) this.A00;
                c2jg4.A03(strA00);
                int length = strA00.length();
                if (length > 0) {
                    boolean z = length <= 30;
                    objA00 = Boolean.valueOf(z);
                    c2jg.A03(objA00);
                }
                return C0Es.A00;
            case 46:
                C27484Cvt c27484Cvt = (C27484Cvt) obj3;
                C2JG c2jg5 = (C2JG) this.A00;
                if (!AbstractC18130li.A0Q(c27484Cvt.A00())) {
                    boolean z2 = c27484Cvt.A00().equals(((C24802Blf) this.A02).A06) ? false : true;
                    AbstractC22355AkG.A1P(c2jg5, z2);
                    c2jg = (C2JG) this.A01;
                    objA00 = c27484Cvt.A00();
                    c2jg.A03(objA00);
                }
                return C0Es.A00;
            case 47:
                C2J8 c2j8 = (C2J8) this.A00;
                C25112Bqf c25112Bqf = (C25112Bqf) this.A02;
                FbUserSession fbUserSession3 = c25112Bqf.A02;
                ThreadKey threadKey = c25112Bqf.A04;
                C24750yX.A0G(fbUserSession3, 0);
                C2J8.A08(null, C2J9.A00(threadKey), c2j8, AbstractC165647oU.A0W(threadKey), "edit_with_ai", 26);
                Context contextA0B2 = AbstractC22353AkE.A0B(this.A01);
                MediaMessageItem mediaMessageItem = c25112Bqf.A05;
                Message messageAzZ = mediaMessageItem.AzZ();
                Long lA00 = AbstractC182408iA.A00(messageAzZ);
                if (c25112Bqf.A09) {
                    strAyR = mediaMessageItem.Ayd().A0k;
                    if (strAyR != null) {
                        BSV bsv2 = new BSV(Integer.valueOf(mediaMessageItem.B3h()), Integer.valueOf(mediaMessageItem.B3e()), strAyR, C24750yX.A03(mediaMessageItem.AsZ()), (messageAzZ == null || (botResponseMetadata = messageAzZ.A0o) == null) ? null : botResponseMetadata.A0G, 64, AbstractC182408iA.A04(messageAzZ));
                        String strAzM = mediaMessageItem.AzM();
                        ThreadKey threadKey2 = c25112Bqf.A04;
                        if (threadKey2 != null && threadKey2.A15() && lA00 == null) {
                            C272118f.A01(67762);
                            if (C34781ei.A0b(fbUserSession3) && strAzM != null) {
                                D43.A00.A00(fbUserSession3, strAyR, C29979E3u.A00(contextA0B2, fbUserSession3, c25112Bqf, bsv2, 14), Long.parseLong(strAzM));
                            }
                        } else {
                            C25112Bqf.A05(contextA0B2, fbUserSession3, bsv2, c25112Bqf);
                        }
                    } else if (lA00 != null) {
                        strAyR = lA00.toString();
                    }
                    return C0Es.A00;
                }
                strAyR = mediaMessageItem.AyR();
                if (strAyR != null) {
                }
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj3;
                C24750yX.A0G(spannableStringBuilder, 0);
                C22408Al8 c22408Al8A08 = C22408Al8.A08(this.A01, this.A02, 1);
                Function1 function1 = (Function1) this.A00;
                C38987Idl c38987Idl = new C38987Idl(c22408Al8A08);
                int length2 = spannableStringBuilder.length();
                function1.invoke(spannableStringBuilder);
                spannableStringBuilder.setSpan(c38987Idl, length2, spannableStringBuilder.length(), 17);
                return C0Es.A00;
            case 49:
                C37158Hjc c37158Hjc = (C37158Hjc) obj3;
                C24750yX.A0G(c37158Hjc, 0);
                AbstractC40518JHl.A00(c37158Hjc, EnumC40033Iyx.A1k, new C29972E3n(48, this.A01, this.A00, this.A02));
                return C0Es.A00;
        }
    }
}
