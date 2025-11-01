package p000X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.holder.FilterManagerImpl;
import com.facebook.common.locale.Country;
import com.facebook.common.stringformat.StringFormatUtil;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.fbpay.hub.form.api.FBCreditCardFormApi;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSComponent;
import com.facebook.games.nativetos.kcomponents.GamingLoginNativeToSProfileCardComponent;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.facebookpay.form.model.AddressFormFieldsConfig;
import com.fbpay.hub.paymentmethods.api.FbPayNewCreditCardOption;
import com.fbpay.hub.paymentmethods.api.FbPayNewPayPalOption;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import dalvik.annotation.optimization.NeverInline;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Koo */
/* loaded from: classes8.dex */
public final class C43993Koo extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2611$t;
    public final Object A00;
    public final Object A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C43993Koo(int i, Object obj, Object obj2) {
        super(1);
        this.f2611$t = i;
        this.A01 = obj;
        this.A00 = obj2;
    }

    public static RuntimeException A00(String str, String str2, Throwable th, C43993Koo c43993Koo) {
        return new RuntimeException(AbstractC10760Rg.A0x(str, ((C54364R2o) c43993Koo.A01).A00.getFilterName(), " Key: ", str2), th);
    }

    public static String A01(Map.Entry entry) {
        C24750yX.A0G(entry, 0);
        return (String) entry.getKey();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r6v13, types: [java.util.AbstractCollection, java.util.ArrayList] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        C4b5 c4b5A0F;
        View.OnClickListener onClickListener;
        C1Ae c1Ae;
        InterfaceC90234Iy interfaceC90234Iy;
        FbUserSession fbUserSessionA06;
        InterfaceC76673fl interfaceC76673fl;
        C273418w c273418w;
        Object objA05;
        C8HU c8hu;
        Function1 function1;
        C2JG c2jg;
        boolean z;
        FbUserSession fbUserSession;
        C41681s6 c41681s6AgU;
        EffectItem effectItem;
        InterfaceC22260Aig interfaceC22260AigA01;
        ?? EmptyList;
        ?? EmptyList2;
        HT4 ht4A0J;
        HT4 ht4A0J2;
        CharSequence charSequenceA03;
        C40802JTd c40802JTd;
        C27483Cvs c27483Cvs;
        Context contextA00;
        Exception exc;
        String str;
        switch (this.f2611$t) {
            case 0:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((INI) this.A01).A02;
                onClickListener.onClick(c4b5A0F.A00());
                return C0Es.A00;
            case 1:
                c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((INI) this.A01).A01;
                onClickListener.onClick(c4b5A0F.A00());
                return C0Es.A00;
            case 2:
                IP1 ip1 = (IP1) this.A01;
                long j = IP1.A03;
                ip1.A02.invoke(ip1.A00);
                ((C2JG) this.A00).A05(C43816Klo.A00);
                return C0Es.A00;
            case 3:
                ((Function1) this.A01).invoke(((NGK) this.A00).A00(AbstractC22356AkH.A0v(obj)));
                return null;
            case 4:
                Map.Entry entry = (Map.Entry) obj;
                String strA01 = A01(entry);
                try {
                    ((FilterManagerImpl) this.A00).setFloatParameter(strA01, C18N.A00(entry.getValue()));
                    return C0Es.A00;
                } catch (Exception e) {
                    throw A00("setFloatParameter() failed! Filter: ", strA01, e, this);
                }
            case 5:
                Map.Entry entry2 = (Map.Entry) obj;
                String strA012 = A01(entry2);
                try {
                    ((FilterManagerImpl) this.A00).setFloatArrayParameter(strA012, (float[]) entry2.getValue());
                    return C0Es.A00;
                } catch (Exception e2) {
                    throw A00("setFloatArrayParameter() failed! Filter: ", strA012, e2, this);
                }
            case 6:
                Map.Entry entry3 = (Map.Entry) obj;
                C24750yX.A0G(entry3, 0);
                String strA0j = AnonymousClass001.A0j(entry3);
                List list = (List) entry3.getValue();
                try {
                    float[] fArr = new float[list.size() * ((float[]) list.get(0)).length];
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        int length = ((float[]) list.get(i)).length;
                        for (int i2 = 0; i2 < length; i2++) {
                            fArr[(((float[]) list.get(i)).length * i) + i2] = ((float[]) list.get(i))[i2];
                        }
                    }
                    ((FilterManagerImpl) this.A00).setListFloatArrayParameter(strA0j, list.size(), ((float[]) list.get(0)).length, fArr);
                    return C0Es.A00;
                } catch (Exception e3) {
                    throw A00("setListFloatArrayParameter() failed! Filter: ", strA0j, e3, this);
                }
            case 7:
                Map.Entry entry4 = (Map.Entry) obj;
                String strA013 = A01(entry4);
                try {
                    ((FilterManagerImpl) this.A00).setIntParameter(strA013, AnonymousClass001.A01(entry4.getValue()));
                    return C0Es.A00;
                } catch (Exception e4) {
                    throw A00("setIntParameter() failed! Filter: ", strA013, e4, this);
                }
            case 8:
                Map.Entry entry5 = (Map.Entry) obj;
                String strA014 = A01(entry5);
                try {
                    ((FilterManagerImpl) this.A00).setBoolParameter(strA014, AnonymousClass001.A1U(entry5.getValue()));
                    return C0Es.A00;
                } catch (Exception e5) {
                    throw A00("setBoolParameter() failed! Filter: ", strA014, e5, this);
                }
            case 9:
                Map.Entry entry6 = (Map.Entry) obj;
                String strA015 = A01(entry6);
                try {
                    ((FilterManagerImpl) this.A00).setStringParameter(strA015, AnonymousClass001.A0i(entry6));
                    return C0Es.A00;
                } catch (Exception e6) {
                    throw A00("setStringParameter() failed! Filter: ", strA015, e6, this);
                }
            case 10:
                Map.Entry entry7 = (Map.Entry) obj;
                String strA016 = A01(entry7);
                try {
                    ((FilterManagerImpl) this.A00).setTextureInputPath(strA016, AnonymousClass001.A0i(entry7));
                    return C0Es.A00;
                } catch (Exception e7) {
                    throw A00("setTextureInputPath() failed! Filter: ", strA016, e7, this);
                }
            case 11:
                Map.Entry entry8 = (Map.Entry) obj;
                String strA017 = A01(entry8);
                try {
                    ((FilterManagerImpl) this.A00).setDataDrivenFilterInputPath(strA017, AnonymousClass001.A0i(entry8));
                    return C0Es.A00;
                } catch (Exception e8) {
                    throw A00("setTextureInputPath() failed! Filter: ", strA017, e8, this);
                }
            case 12:
                if (AbstractC165627oS.A1Z(obj, (Function1) this.A00)) {
                    ((LiveData) this.A01).setValue(obj);
                }
                return C0Es.A00;
            case 13:
                C03G c03g = (C03G) this.A00;
                C03R c03r = (C03R) c03g.element;
                if (c03r != null && C24750yX.areEqual(c03r.first, obj)) {
                    return c03r.second;
                }
                Object objInvoke = ((Function1) this.A01).invoke(obj);
                c03g.element = C18N.A17(obj, objInvoke);
                return objInvoke;
            case 14:
                C38460IMf c38460IMf = (C38460IMf) this.A01;
                new C14560do(new C16070gR("android.intent.action.VIEW")).Bd4(AbstractC480329m.A00((C2H4) this.A00), AbstractC93734aB.A0F(StringFormatUtil.formatStrLocaleSafe("https://www.internalfb.com/intern/gatekeeper/projects/%s/", c38460IMf.A03)));
                C273418w.A0G(c38460IMf.A02);
                C24750yX.A0G(c38460IMf.A01, 0);
                C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), AbstractC22351AkC.A00(23));
                if (c62112rgA0A.isSampled()) {
                    c62112rgA0A.A7f(AbstractC93724aA.A00(26), "open_gatekeeper");
                    c62112rgA0A.Beo();
                }
                return C0Es.A00;
            case 15:
                C24750yX.A0G(obj, 0);
                C193739Ck c193739Ck = (C193739Ck) this.A01;
                c1Ae = (C1Ae) this.A00;
                C78343kV.A03.A06("AvatarPresetEffectLoader", AnonymousClass001.A0Z(obj, "Failed to load avatar preset, throwable: ", AnonymousClass001.A0k()), new Object[0]);
                FbUserSession fbUserSession2 = C19p.A07;
                interfaceC90234Iy = c193739Ck.A00;
                objA05 = AbstractC29061Hl.A05(c1Ae.A00.A00, C1BN.A06(interfaceC90234Iy), 66018);
                c8hu = (C8HU) objA05;
                c8hu.A08();
                return C0Es.A00;
            case 16:
                ImmutableList immutableList = (ImmutableList) obj;
                if (immutableList != null) {
                    C193739Ck c193739Ck2 = (C193739Ck) this.A01;
                    C1Ae c1Ae2 = (C1Ae) this.A00;
                    FbUserSession fbUserSession3 = C19p.A07;
                    fbUserSessionA06 = C1BN.A06(c193739Ck2.A00);
                    interfaceC76673fl = c1Ae2.A00.A00;
                    C175608Hp c175608Hp = (C175608Hp) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 67694);
                    c175608Hp.A04 = immutableList;
                    InterfaceC21939Acy interfaceC21939Acy = c175608Hp.A00;
                    if (interfaceC21939Acy != null) {
                        interfaceC21939Acy.Bqe();
                    }
                    objA05 = AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 66018);
                    c8hu = (C8HU) objA05;
                    c8hu.A08();
                }
                return C0Es.A00;
            case 17:
                C24750yX.A0G(obj, 0);
                C175148Fl c175148Fl = (C175148Fl) this.A01;
                c1Ae = (C1Ae) this.A00;
                C78343kV.A03.A06("BackgroundEffectLoader", AnonymousClass001.A0Z(obj, "Failed to load background effects, throwable: ", AnonymousClass001.A0k()), new Object[0]);
                FbUserSession fbUserSession4 = C19p.A07;
                c273418w = c175148Fl.A02;
                interfaceC90234Iy = (InterfaceC90234Iy) C273418w.A0D(c273418w);
                objA05 = AbstractC29061Hl.A05(c1Ae.A00.A00, C1BN.A06(interfaceC90234Iy), 66018);
                c8hu = (C8HU) objA05;
                c8hu.A08();
                return C0Es.A00;
            case 18:
                ImmutableList immutableList2 = (ImmutableList) obj;
                if (immutableList2 != null) {
                    C175148Fl c175148Fl2 = (C175148Fl) this.A01;
                    C1Ae c1Ae3 = (C1Ae) this.A00;
                    FbUserSession fbUserSession5 = C19p.A07;
                    fbUserSessionA06 = C273418w.A04(c175148Fl2.A02);
                    interfaceC76673fl = c1Ae3.A00.A00;
                    ((C175608Hp) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 67694)).A05 = immutableList2;
                    objA05 = AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 66018);
                    c8hu = (C8HU) objA05;
                    c8hu.A08();
                }
                return C0Es.A00;
            case 19:
                C24750yX.A0G(obj, 0);
                C175168Fo c175168Fo = (C175168Fo) this.A01;
                c1Ae = (C1Ae) this.A00;
                C78343kV.A03.A06("LightingEffectLoader", AnonymousClass001.A0Z(obj, "Failed to load lighting effects, throwable: ", AnonymousClass001.A0k()), new Object[0]);
                FbUserSession fbUserSession6 = C19p.A07;
                c273418w = c175168Fo.A02;
                interfaceC90234Iy = (InterfaceC90234Iy) C273418w.A0D(c273418w);
                objA05 = AbstractC29061Hl.A05(c1Ae.A00.A00, C1BN.A06(interfaceC90234Iy), 66018);
                c8hu = (C8HU) objA05;
                c8hu.A08();
                return C0Es.A00;
            case 20:
                ImmutableList immutableList3 = (ImmutableList) obj;
                if (immutableList3 != null) {
                    C175168Fo c175168Fo2 = (C175168Fo) this.A01;
                    C1Ae c1Ae4 = (C1Ae) this.A00;
                    FbUserSession fbUserSession7 = C19p.A07;
                    fbUserSessionA06 = C273418w.A04(c175168Fo2.A02);
                    interfaceC76673fl = c1Ae4.A00.A00;
                    ((C175608Hp) AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 67694)).A08 = immutableList3;
                    objA05 = AbstractC29061Hl.A05(interfaceC76673fl, fbUserSessionA06, 66018);
                    c8hu = (C8HU) objA05;
                    c8hu.A08();
                }
                return C0Es.A00;
            case 21:
                function1 = ((C8Fn) this.A01).A05;
                function1.invoke(obj);
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 22:
            case 24:
                c2jg = (C2JG) this.A00;
                z = true;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 23:
                c2jg = (C2JG) this.A00;
                z = false;
                AbstractC22355AkG.A1P(c2jg, z);
                return C0Es.A00;
            case 25:
                C25095BqO c25095BqO = (C25095BqO) this.A01;
                fbUserSession = c25095BqO.A00;
                c41681s6AgU = ((InterfaceC881248q) this.A00).AgU();
                effectItem = c25095BqO.A04;
                AbstractC26235CZs.A00(fbUserSession, c41681s6AgU, effectItem);
                return C0Es.A00;
            case 26:
                ((C91K) AbstractC29061Hl.A06(((C25095BqO) this.A01).A00, 66492)).A00();
                return AnonymousClass001.A0K();
            case 27:
                fbUserSession = (FbUserSession) this.A01;
                c41681s6AgU = (C41681s6) this.A00;
                effectItem = new EffectItem(new C44896LAu());
                AbstractC26235CZs.A00(fbUserSession, c41681s6AgU, effectItem);
                return C0Es.A00;
            case 28:
                EffectItem effectItem2 = (EffectItem) obj;
                C24750yX.A0G(effectItem2, 0);
                C32828Fcv c32828Fcv = (C32828Fcv) this.A01;
                C209659yG c209659yG = (C209659yG) C273418w.A0D(c32828Fcv.A05);
                FbUserSession fbUserSession8 = (FbUserSession) this.A00;
                C273418w.A0G(c32828Fcv.A06);
                Integer num = C0RG.A0u;
                C209219x1 c209219x1 = new C209219x1(effectItem2, num, null, null);
                C24750yX.A0G(fbUserSession8, 0);
                C209659yG.A00(fbUserSession8, c209219x1, c209659yG, null, C0RG.A02, c209659yG.A01());
                InterfaceC76673fl interfaceC76673fl2 = c32828Fcv.A03.A00.A00;
                EffectItem effectItemA0C = ((C8JB) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSession8, 66075)).A0C();
                if (C24750yX.areEqual(effectItemA0C != null ? ((BaseItem) effectItemA0C).A09 : null, ((BaseItem) effectItem2).A09) && (interfaceC22260AigA01 = ((C8QT) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSession8, 66451)).A01()) != null) {
                    interfaceC22260AigA01.Co7(effectItem2, num);
                }
                c8hu = (C8HU) AbstractC29061Hl.A05(interfaceC76673fl2, fbUserSession8, 66018);
                String str2 = ((BaseItem) effectItem2).A09;
                if (c8hu.A04(str2) != null) {
                    C175608Hp c175608HpA00 = C8HU.A00(c8hu);
                    C24750yX.A0F(str2);
                    C24750yX.A0G(str2, 0);
                    c175608HpA00.A0A = C175608Hp.A00(c175608HpA00.A0A, str2);
                    c175608HpA00.A08 = C175608Hp.A00(c175608HpA00.A08, str2);
                    c175608HpA00.A05 = C175608Hp.A00(c175608HpA00.A05, str2);
                    c175608HpA00.A07 = C175608Hp.A00(c175608HpA00.A07, str2);
                    c175608HpA00.A09 = C175608Hp.A00(c175608HpA00.A09, str2);
                    c175608HpA00.A0B = C175608Hp.A00(c175608HpA00.A0B, str2);
                    c175608HpA00.A04 = C175608Hp.A00(c175608HpA00.A04, str2);
                    InterfaceC21939Acy interfaceC21939Acy2 = c175608HpA00.A00;
                    if (interfaceC21939Acy2 != null) {
                        interfaceC21939Acy2.Bqe();
                    }
                    c175608HpA00.A0C = C175608Hp.A00(c175608HpA00.A0C, str2);
                    c175608HpA00.A0D = C175608Hp.A00(c175608HpA00.A0D, str2);
                    c175608HpA00.A01(C175608Hp.A00(c175608HpA00.A03, str2));
                    c8hu.A08();
                }
                return C0Es.A00;
            case 29:
                function1 = ((C175158Fm) this.A01).A05;
                function1.invoke(obj);
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 30:
                new View(((C41681s6) this.A00).A0C);
                throw AnonymousClass001.A0R("onClick");
            case 31:
                throw AnonymousClass001.A0R(AbstractC22351AkC.A00(779));
            case 32:
                GraphQlCallInput graphQlCallInput = (GraphQlCallInput) this.A00;
                graphQlCallInput.A0A(AbstractC44809L6o.A00(147), (String) obj);
                C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
                String strA00 = AbstractC22351AkC.A00(29);
                c58472jeA0H.A0A(strA00, "$e2ee");
                graphQlCallInput.A06(c58472jeA0H, AbstractC44809L6o.A00(48));
                C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
                c58472jeA0H2.A0A(strA00, "$e2ee");
                graphQlCallInput.A06(c58472jeA0H2, "csc");
                FBCreditCardFormApi fBCreditCardFormApi = (FBCreditCardFormApi) this.A01;
                return fBCreditCardFormApi.A03.A01(fBCreditCardFormApi.A04, graphQlCallInput);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                HT4 ht4 = (HT4) obj;
                C24750yX.A0G(ht4, 0);
                HT4 ht42 = (HT4) ht4.A0O(I3D.class, -177414765);
                if (ht42 == null || (ht4A0J2 = C18N.A0J(ht42, I3C.class, -974706005, 1715286727)) == null) {
                    EmptyList = Collections.emptyList();
                } else {
                    ImmutableList immutableListA0x = AbstractC165607oQ.A0x(ht4A0J2, I3B.class, 563665475, -1088319333);
                    EmptyList = AnonymousClass177.A1S(immutableListA0x);
                    Iterator it = immutableListA0x.iterator();
                    while (it.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it);
                        C24750yX.A0F(ht4A0V);
                        I38 i38 = (I38) ht4A0V.A0W(I38.class, 1688367260, -1784778764, 670424845);
                        if (i38 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        EmptyList.add(C48629NDd.A00(i38, null));
                    }
                }
                HT4 ht43 = (HT4) ht4.A0O(I3D.class, -177414765);
                if (ht43 == null || (ht4A0J = C18N.A0J(ht43, I3C.class, -974706005, 1715286727)) == null) {
                    EmptyList2 = Collections.emptyList();
                } else {
                    ImmutableList immutableListA0x2 = AbstractC165607oQ.A0x(ht4A0J, I3A.class, 1213254512, 1578475156);
                    EmptyList2 = AnonymousClass177.A1S(immutableListA0x2);
                    Iterator it2 = immutableListA0x2.iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V2 = AbstractC93734aB.A0V(it2);
                        C24750yX.A0F(ht4A0V2);
                        HT4 ht44 = (HT4) ht4A0V2.A0W(I39.class, -364240275, -1784778764, -1578358678);
                        String strA0t = ht44 != null ? ht44.A0t(1196729468) : null;
                        I38 i382 = (I38) ht4A0V2.A0W(I38.class, 1688367260, -1784778764, 670424845);
                        if (i382 == null) {
                            throw AnonymousClass001.A0O();
                        }
                        EmptyList2.add(C48629NDd.A00(i382, strA0t));
                    }
                }
                ImmutableList.m410of();
                ImmutableList immutableListCopyOf = ImmutableList.copyOf((Collection) EmptyList);
                C2N6.A07(immutableListCopyOf, "paymentMethods");
                ImmutableList immutableListCopyOf2 = ImmutableList.copyOf((Collection) EmptyList2);
                FbPayNewCreditCardOption fbPayNewCreditCardOption = new FbPayNewCreditCardOption();
                fbPayNewCreditCardOption.A00 = null;
                fbPayNewCreditCardOption.A03 = null;
                fbPayNewCreditCardOption.A01 = null;
                fbPayNewCreditCardOption.A02 = null;
                fbPayNewCreditCardOption.A04 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                FbPayNewPayPalOption fbPayNewPayPalOption = new FbPayNewPayPalOption();
                fbPayNewPayPalOption.A00 = null;
                fbPayNewPayPalOption.A01 = null;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                Country countryA00 = Country.A00(Country.A01, ((C1D3) C273418w.A0D(((C48629NDd) this.A00).A01)).A04().getCountry());
                C24750yX.A0C(countryA00);
                AddressFormFieldsConfig addressFormFieldsConfig = new AddressFormFieldsConfig(countryA00, ((C49869O1v) this.A01).A01);
                C40285J8f c40285J8f = new C40285J8f();
                c40285J8f.A03 = immutableListCopyOf2;
                c40285J8f.A00 = addressFormFieldsConfig;
                c40285J8f.A01 = fbPayNewCreditCardOption;
                c40285J8f.A02 = fbPayNewPayPalOption;
                C2N6.A07(immutableListCopyOf, "paymentMethods");
                c40285J8f.A04 = immutableListCopyOf;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return c40285J8f;
            case 34:
                NGK ngk = (NGK) obj;
                C24750yX.A0G(ngk, 0);
                BTR btr = (BTR) this.A01;
                btr.A00 = ngk;
                btr.A01 = ((NGK) this.A00).A01(ngk.A02());
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                C24750yX.A0G(obj, 0);
                C89744Gn c89744Gn = (C89744Gn) this.A00;
                if (c89744Gn != null) {
                    C4AQ c4aq = c89744Gn.A00.A01;
                    if (c4aq == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    C44F c44fAmq = c4aq.Amq();
                    if (c44fAmq == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c44fAmq.AOy(c89744Gn, obj);
                    ((C40606JKx) this.A01).A00.A00();
                }
                return C0Es.A00;
            case 36:
                C27632Cyy c27632Cyy = (C27632Cyy) obj;
                AbstractC165637oT.A1C(c27632Cyy);
                c27632Cyy.A02().A0J(true);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA02 = c27632Cyy.A02();
                C38565IQg c38565IQg = (C38565IQg) this.A01;
                accessibilityNodeInfoCompatA02.A0K(c38565IQg.A09.booleanValue());
                c27632Cyy.A02().A02.setEnabled(c38565IQg.A0F);
                AccessibilityNodeInfoCompat accessibilityNodeInfoCompatA022 = c27632Cyy.A02();
                I1L i1l = c38565IQg.A02;
                if (i1l == null || (c40802JTd = i1l.A00) == null || (charSequenceA03 = c40802JTd.A03) == null) {
                    JWT jwt = c38565IQg.A07;
                    CharSequence charSequence = jwt != null ? jwt.A00 : null;
                    JW1 jw1 = c38565IQg.A06;
                    CharSequence charSequence2 = jw1 != null ? jw1.A00 : null;
                    BTQ btq = c38565IQg.A08;
                    charSequenceA03 = C24750yX.A03(AbstractC49542Gf.A02(charSequence, charSequence2, (CharSequence) (btq != null ? btq.A02 : null)));
                }
                accessibilityNodeInfoCompatA022.A0E(charSequenceA03);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                C41681s6 c41681s6 = (C41681s6) obj;
                C24750yX.A0G(c41681s6, 0);
                C41922Jrn c41922JrnA02 = C41966Jsb.A02(c41681s6);
                IP4 ip4 = (IP4) this.A01;
                String str3 = ip4.A03;
                C479229a c479229a = (C479229a) this.A00;
                C41731sB c41731sBA01 = AbstractC480329m.A01(c479229a);
                C45441zC c45441zC = ip4.A01;
                String strA03 = C24750yX.A03(AbstractC49542Gf.A02(str3, c41731sBA01.A0D(2132022714, AnonymousClass001.A1Z((int) (AbstractC066207a.A01(C18N.A00(c45441zC.A00), 0.0f, 1.0f) * 100.0f)))));
                C29Y c29y = C29X.A02;
                EnumC40031Iyv enumC40031Iyv = EnumC40031Iyv.A1W;
                C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, AbstractC36437HSs.A0Q(c41922JrnA02, enumC40031Iyv)), 0, AbstractC36437HSs.A0Q(c41922JrnA02, enumC40031Iyv));
                Context contextA002 = AbstractC480329m.A00(c479229a);
                EnumC39938IxL enumC39938IxL = ip4.A00;
                EnumC41571rt enumC41571rt = enumC39938IxL.containerColor;
                C41611rx c41611rx = C41601rw.A02;
                if (enumC41571rt == null) {
                    throw AnonymousClass001.A0O();
                }
                C29X c29xA0U = AbstractC165637oT.A0U(C61692qy.A01(AbstractC165637oT.A0R(AbstractC165637oT.A0R(AbstractC165637oT.A0Q(c29xA0K, C0RG.A00, c41611rx.A03(contextA002, enumC41571rt), 2), C0RG.A0u, 2, false), C0RG.A08, 0, true), C0RG.A01, "android.widget.ProgressBar", 0), strA03, 0);
                C41681s6 c41681s62 = c479229a.A06;
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s62);
                Integer num2 = ip4.A02;
                C18O.A1L(str3, 1, num2);
                IRX irx = new IRX();
                irx.A03 = str3;
                irx.A01 = c45441zC;
                irx.A02 = num2;
                irx.A00 = enumC39938IxL;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return AbstractC165617oR.A0J(irx, c41681s62, c2h4A0V, c29xA0U);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                C49412Fr c49412FrA0g = AbstractC22355AkG.A0g(obj);
                IRX irx2 = (IRX) this.A01;
                C49352Fl.A01(irx2.A01, c49412FrA0g, new C44048Kpk(3, this.A00, irx2));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                C49412Fr c49412FrA0g2 = AbstractC22355AkG.A0g(obj);
                C25258BtE c25258BtE = (C25258BtE) this.A01;
                c49412FrA0g2.A02(new C22476AmG(8, c25258BtE, this.A00), AnonymousClass001.A1a(c25258BtE.A07, c25258BtE.A03));
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                Canvas canvas = (Canvas) obj;
                C24750yX.A0G(canvas, 0);
                ((CWD) this.A01).A00(canvas, (Paint) this.A00);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
            default:
                Context context = (Context) this.A00;
                new LinearLayout(context).setOrientation(1);
                C24750yX.A0G(context, 1);
                TypedValue.applyDimension(1, 16.0f, C18O.A08(context));
                ((ViewGroup.MarginLayoutParams) new LinearLayout.LayoutParams(-1, -1)).bottomMargin = AbstractC36438HSt.A0A(context, 8.0f, 1);
                TypedValue.applyDimension(1, 4.0f, C18O.A08(context));
                throw AnonymousClass001.A0R("buttons");
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                C24750yX.A0G(obj, 0);
                throw AnonymousClass001.A0R("liveEditor");
            case 44:
                throw AnonymousClass001.A0R(AbstractC22351AkC.A00(568));
            case 45:
                List list2 = (List) obj;
                List list3 = (List) this.A00;
                List list4 = (List) this.A01;
                if (list2 == null) {
                    list2 = C17700kr.A00;
                }
                C18Q.A0W(list3, list4, list2);
                D35 d35 = new D35();
                d35.A00 = list3;
                d35.A01 = list4;
                d35.A02 = list2;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return new C1FJ(d35);
            case 46:
                if (!AnonymousClass001.A1U(obj)) {
                    GamingLoginNativeToSComponent.A0B((Context) this.A00, null, "Fails to open Winback Experience dialog");
                }
                c27483Cvs = ((GamingLoginNativeToSComponent) this.A01).A06;
                B4T.A02(c27483Cvs.A01);
                return C0Es.A00;
            case 47:
                if (!AnonymousClass001.A1U(obj)) {
                    contextA00 = AbstractC480329m.A00((InterfaceC881248q) this.A00);
                    exc = null;
                    str = "Fails to open Gaming Profile Card Information Dialog";
                    GamingLoginNativeToSProfileCardComponent.A06(contextA00, exc, str);
                }
                c27483Cvs = ((GamingLoginNativeToSProfileCardComponent) this.A01).A03;
                B4T.A02(c27483Cvs.A01);
                return C0Es.A00;
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                if (!AnonymousClass001.A1U(obj)) {
                    contextA00 = (Context) this.A00;
                    exc = null;
                    str = "Fails to open profile selector bottom sheet";
                    GamingLoginNativeToSProfileCardComponent.A06(contextA00, exc, str);
                }
                c27483Cvs = ((GamingLoginNativeToSProfileCardComponent) this.A01).A03;
                B4T.A02(c27483Cvs.A01);
                return C0Es.A00;
            case 49:
                Map map = (Map) obj;
                C24750yX.A0G(map, 0);
                map.put("component", C3DQ.A00((InterfaceC877046k) this.A01));
                map.put("stateReadCount", Integer.valueOf(((AbstractC56240Ryp) this.A00).A01));
                return C0Es.A00;
        }
    }
}
