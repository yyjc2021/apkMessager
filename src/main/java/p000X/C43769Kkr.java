package p000X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.async.XplatAsyncMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.scripting.XplatScriptingMetadataCompletionCallback;
import com.facebook.cameracore.ardelivery.xplat.sparkvision.SparkVisionMetadataCallback;
import com.facebook.errorreporting.field.ReportFieldString;
import com.facebook.expression.effect.flm.plugins.privacysettings.PrivacySettingFlmConsent;
import com.facebook.messaging.montage.model.art.BaseItem;
import com.facebook.messaging.montage.model.art.EffectItem;
import com.google.common.collect.ImmutableList;
import com.mapbox.mapboxsdk.C0424R;
import java.io.File;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.Kkr */
/* loaded from: classes8.dex */
public final class C43769Kkr extends C0RQ implements Function1 {

    /* renamed from: $t */
    public final int f2583$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C43769Kkr(Object obj, int i) {
        super(1);
        this.f2583$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:354:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0415  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        String str;
        HT4 ht4;
        HT4 ht4A0J;
        String strA0n;
        HT4 ht42;
        HT4 ht4A0J2;
        int iA03;
        C8HU c8hu;
        C8I3 c8i3;
        C78353kW c78353kW;
        String strA0Z;
        Object[] objArr;
        String str2;
        C175158Fm c175158Fm;
        C9EF c9ef;
        boolean z;
        C09Z c09z;
        Function0 function0;
        Function3 function3;
        String str3;
        String str4;
        FKJ fkj;
        View.OnClickListener onClickListener;
        View viewA00;
        InterfaceC44638Kzx interfaceC44638Kzx;
        int i;
        Handler handler;
        Integer num;
        switch (this.f2583$t) {
            case 0:
                EnumC39815IvM enumC39815IvM = (EnumC39815IvM) obj;
                C24750yX.A0G(enumC39815IvM, 0);
                AbstractC48413N3w abstractC48413N3w = (AbstractC48413N3w) this.A00;
                if (!abstractC48413N3w.A01) {
                    int iOrdinal = enumC39815IvM.ordinal();
                    if (iOrdinal == 0) {
                        num = C0RG.A0C;
                    } else if (iOrdinal == 1) {
                        num = C0RG.A0N;
                    } else if (iOrdinal == 2) {
                        num = C0RG.A0Y;
                    } else if (iOrdinal == 3) {
                        num = C0RG.A0j;
                    } else {
                        if (iOrdinal != 4) {
                            throw C18N.A16();
                        }
                        num = C0RG.A0u;
                    }
                    abstractC48413N3w.A08(num);
                }
                return C0Es.A00;
            case 1:
                Handler handler2 = C38510IOd.A02;
                C38510IOd c38510IOd = (C38510IOd) this.A00;
                handler2.postDelayed(new RunnableC42902KQg(c38510IOd), JCN.A00(C0RG.A0u));
                c09z = c38510IOd.A00;
                c09z.A0z();
                return C0Es.A00;
            case 2:
                interfaceC44638Kzx = (InterfaceC44638Kzx) obj;
                i = 0;
                C24750yX.A0G(interfaceC44638Kzx, 0);
                ILK ilk = (ILK) this.A00;
                c09z = ilk.A01;
                handler = ilk.A00;
                C18O.A1K(c09z, i, handler);
                handler.postDelayed(new RunnableC42903KQh(interfaceC44638Kzx), JCN.A00(C0RG.A0u));
                c09z.A0z();
                return C0Es.A00;
            case 3:
                interfaceC44638Kzx = (InterfaceC44638Kzx) obj;
                i = 0;
                C24750yX.A0G(interfaceC44638Kzx, 0);
                ILL ill = (ILL) this.A00;
                c09z = ill.A01;
                handler = ill.A00;
                C18O.A1K(c09z, i, handler);
                handler.postDelayed(new RunnableC42903KQh(interfaceC44638Kzx), JCN.A00(C0RG.A0u));
                c09z.A0z();
                return C0Es.A00;
            case 4:
                interfaceC44638Kzx = (InterfaceC44638Kzx) obj;
                i = 0;
                C24750yX.A0G(interfaceC44638Kzx, 0);
                ILM ilm = (ILM) this.A00;
                c09z = ilm.A01;
                handler = ilm.A00;
                C18O.A1K(c09z, i, handler);
                handler.postDelayed(new RunnableC42903KQh(interfaceC44638Kzx), JCN.A00(C0RG.A0u));
                c09z.A0z();
                return C0Es.A00;
            case 5:
                interfaceC44638Kzx = (InterfaceC44638Kzx) obj;
                i = 0;
                C24750yX.A0G(interfaceC44638Kzx, 0);
                C38530IOx c38530IOx = (C38530IOx) this.A00;
                c09z = c38530IOx.A01;
                handler = c38530IOx.A00;
                C18O.A1K(c09z, i, handler);
                handler.postDelayed(new RunnableC42903KQh(interfaceC44638Kzx), JCN.A00(C0RG.A0u));
                c09z.A0z();
                return C0Es.A00;
            case 6:
                C4b5 c4b5A0F = AbstractC165617oR.A0F(obj);
                onClickListener = ((C38402IJz) this.A00).A00;
                if (onClickListener != null) {
                    viewA00 = c4b5A0F.A00();
                    onClickListener.onClick(viewA00);
                }
                return C0Es.A00;
            case 7:
                onClickListener = ((ILO) this.A00).A00;
                if (onClickListener != null) {
                    viewA00 = null;
                    onClickListener.onClick(viewA00);
                }
                return C0Es.A00;
            case 8:
                Uri.Builder builderAppendPath = new Uri.Builder().scheme("fb").authority("clicktocall").appendPath("nativecall");
                C37803Hxk c37803Hxk = (C37803Hxk) this.A00;
                Uri.Builder builderAppendQueryParameter = builderAppendPath.appendQueryParameter("is_advertiser_eligible_for_native_call", String.valueOf(c37803Hxk.A0G)).appendQueryParameter("page_name", c37803Hxk.A0A).appendQueryParameter("page_id", c37803Hxk.A09).appendQueryParameter("page_profile_picture_uri", c37803Hxk.A0B).appendQueryParameter("post_id", c37803Hxk.A0D).appendQueryParameter("call_link", c37803Hxk.A06).appendQueryParameter("ad_id", c37803Hxk.A04).appendQueryParameter(ECE.A00(3), c37803Hxk.A0C).appendQueryParameter("ad_client_token", c37803Hxk.A03);
                String str5 = c37803Hxk.A08;
                C24750yX.A0G(str5, 0);
                AbstractC10200Or.A09(c37803Hxk.A00, new Intent("android.intent.action.VIEW", C0C4.A04(C24750yX.A03(builderAppendQueryParameter.appendQueryParameter("entry_point", (str5.equals("call_extension_native_call_lobby_entry") || str5.equals("call_extension_low_intent_surface_entry")) ? C24750yX.A04(str5) : "call_extension_browser_view_n2p").appendQueryParameter(AbstractC44809L6o.A00(71), c37803Hxk.A0E).appendQueryParameter("click_session_id", c37803Hxk.A05).build()))));
                return C0Es.A00;
            case 9:
                Context context = (Context) obj;
                C24750yX.A0G(context, 0);
                C45181LUz c45181LUz = (C45181LUz) this.A00;
                return new CIL(C45181LUz.A00(c45181LUz)).A00(context, (NKm) c45181LUz.A07.getValue(), C0RG.A01);
            case 10:
                IMC imc = (IMC) this.A00;
                function3 = imc.A03;
                str3 = imc.A02;
                str4 = imc.A01;
                fkj = imc.A00;
                function3.invoke(str3, str4, fkj);
                return C0Es.A00;
            case 11:
                return C0Es.A00;
            case 12:
                JUJ juj = (JUJ) this.A00;
                C41892JrD c41892JrD = juj.A03;
                if (c41892JrD != null) {
                    c41892JrD.A02();
                }
                function3 = juj.A07;
                str3 = juj.A06;
                str4 = juj.A05;
                fkj = juj.A02;
                function3.invoke(str3, str4, fkj);
                return C0Es.A00;
            case 13:
                INH inh = (INH) this.A00;
                inh.A05.invoke();
                inh.A03.invoke();
                function0 = inh.A04;
                function0.invoke();
                return C0Es.A00;
            case 14:
                function0 = ((INH) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 15:
                ((C37748Hwo) this.A00).A00 = AnonymousClass001.A1U(obj);
                return C0Es.A00;
            case 16:
                boolean z2 = !AnonymousClass001.A1U(obj);
                Function1 function1 = ((IK0) this.A00).A00;
                Boolean boolValueOf = Boolean.valueOf(z2);
                function1.invoke(boolValueOf);
                return boolValueOf;
            case 17:
                File file = (File) obj;
                C24750yX.A0G(file, 0);
                File parentFile = file.getParentFile();
                return parentFile != null ? new File(parentFile, AnonymousClass001.A0j((Map.Entry) this.A00)) : file;
            case 18:
            case 28:
            case 29:
            default:
                function0 = (Function0) this.A00;
                function0.invoke();
                return C0Es.A00;
            case 19:
                AbstractC22352AkD.A1V(this.A00, obj);
                return C0Es.A00;
            case 20:
                IP0 ip0 = (IP0) this.A00;
                long j = IP0.A03;
                function0 = ip0.A01;
                function0.invoke();
                return C0Es.A00;
            case 21:
                HT4 ht43 = (HT4) ((InterfaceC50532OXf) this.A00).BAr();
                return ht43 != null ? AbstractC12100Xa.A0m(AbstractC165607oQ.A0x(ht43, C37963I2i.class, -2063230833, 1087524183)) : C17700kr.A00;
            case 22:
                C24750yX.A0G(obj, 0);
                C37752Hws c37752Hws = (C37752Hws) this.A00;
                Set set = c37752Hws.A00;
                if (set != null) {
                    boolean zContains = set.contains(obj);
                    Set set2 = c37752Hws.A00;
                    if (set2 != null) {
                        if (zContains) {
                            set2.remove(obj);
                        } else {
                            set2.add(obj);
                        }
                        return C0Es.A00;
                    }
                }
                C24750yX.A0O("taggedProblemsSet");
                throw C0RU.createAndThrow();
            case 23:
                Throwable th = (Throwable) obj;
                C24750yX.A0G(th, 0);
                C48338MzY c48338MzY = new C48338MzY();
                c48338MzY.A00 = EnumC46609MHr.METADATA_FETCH_FAILED;
                c48338MzY.A02 = th;
                MMH mmhA00 = c48338MzY.A00();
                XplatAsyncMetadataCompletionCallback xplatAsyncMetadataCompletionCallback = ((C48244Mxn) this.A00).A00;
                String message = mmhA00.getMessage();
                if (message == null) {
                    message = "Failed to retrieve blockv5 metadata";
                }
                xplatAsyncMetadataCompletionCallback.onFailure(message);
                return C0Es.A00;
            case 24:
                Throwable th2 = (Throwable) obj;
                C24750yX.A0G(th2, 0);
                C48338MzY c48338MzY2 = new C48338MzY();
                c48338MzY2.A00 = EnumC46609MHr.SCRIPTING_METADATA_DOWNLOAD_FAILURE;
                c48338MzY2.A02 = th2;
                MMH mmhA002 = c48338MzY2.A00();
                XplatScriptingMetadataCompletionCallback xplatScriptingMetadataCompletionCallback = ((C47679MmP) this.A00).A00;
                String message2 = mmhA002.getMessage();
                if (message2 == null) {
                    message2 = "Failed to fetch scripting metadata";
                }
                xplatScriptingMetadataCompletionCallback.onFailure(message2);
                return C0Es.A00;
            case 25:
                Throwable th3 = (Throwable) obj;
                C24750yX.A0G(th3, 0);
                SparkVisionMetadataCallback sparkVisionMetadataCallback = (SparkVisionMetadataCallback) this.A00;
                C48338MzY c48338MzY3 = new C48338MzY();
                c48338MzY3.A00 = EnumC46609MHr.METADATA_FETCH_FAILED;
                c48338MzY3.A02 = th3;
                sparkVisionMetadataCallback.onFailure(c48338MzY3.A00().toString());
                return C0Es.A00;
            case 26:
                ((C4d4) this.A00).A04.A04 = ((Boolean) obj).booleanValue();
                return C0Es.A00;
            case 27:
                if (obj != null) {
                    ((LiveData) this.A00).setValue(obj);
                }
                return C0Es.A00;
            case 30:
                C24750yX.A0G(obj, 0);
                return Boolean.valueOf(((C27833D8q) this.A00).A00.isInstance(obj));
            case 31:
                ((C2JG) this.A00).A05(C43817Klp.A00);
                return C0Es.A00;
            case 32:
                C2H4 c2h4 = (C2H4) obj;
                C24750yX.A0G(c2h4, 0);
                Iterator it = ((List) this.A00).iterator();
                while (it.hasNext()) {
                    AbstractC22357AkI.A1J(c2h4, it);
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                C2H4 c2h42 = (C2H4) obj;
                C24750yX.A0G(c2h42, 0);
                List list = (List) this.A00;
                int i2 = 0;
                for (Object obj2 : list) {
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        AbstractC16250gj.A1L();
                        throw C0RU.createAndThrow();
                    }
                    String str6 = (String) obj2;
                    if (i2 % 2 == 0) {
                        C24750yX.A0F(str6);
                        String strA0w = C18N.A0w(list, i2 + 1);
                        C24750yX.A0G(str6, 1);
                        IKV ikv = new IKV();
                        ikv.A00 = str6;
                        ikv.A01 = strA0w;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        c2h42.A00(ikv);
                    }
                    i2 = i3;
                }
                return C0Es.A00;
            case 34:
                function0 = ((IPP) this.A00).A03;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                function0 = ((IPP) this.A00).A04;
                function0.invoke();
                return C0Es.A00;
            case 36:
                long jA07 = AnonymousClass001.A07(obj);
                IPP ipp = (IPP) this.A00;
                if (ipp.A02.A03) {
                    iA03 = -16777216;
                } else {
                    ValueAnimator valueAnimator = ipp.A01;
                    valueAnimator.setDuration(3000L);
                    valueAnimator.setCurrentPlayTime(jA07);
                    iA03 = AbstractC36439HSu.A03(valueAnimator);
                }
                return Integer.valueOf(iA03);
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                return AbstractC22360AkL.A0l(AbstractC22352AkD.A0n(this.A00));
            case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
            case 46:
                return AnonymousClass001.A0K();
            case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                EnumC39760IuT enumC39760IuT = (EnumC39760IuT) obj;
                C24750yX.A0G(enumC39760IuT, 0);
                ((InterfaceC44420KwO) this.A00).Bxh(enumC39760IuT);
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                int iA0D = AbstractC36436HSr.A0D((EnumC32433FKa) obj, 0);
                if (iA0D == 0 || iA0D == 1) {
                    c09z = (C09Z) this.A00;
                    c09z.A0z();
                    return C0Es.A00;
                }
                if (iA0D != 2) {
                    throw C18N.A16();
                }
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                ((PrivacySettingFlmConsent) this.A00).A03.DJE();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                ((AbstractC25831CFz) this.A00).A1d();
                return C0Es.A00;
            case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                AbstractC1519679d abstractC1519679d = (AbstractC1519679d) obj;
                AbstractC191418ze abstractC191418ze = (AbstractC191418ze) this.A00;
                FbUserSession fbUserSession = C19p.A07;
                FbUserSession fbUserSessionA04 = C273418w.A04(abstractC191418ze.A08);
                C9EF c9ef2 = null;
                if ((abstractC1519679d != null ? abstractC1519679d.A01 : null) == EnumC94414bQ.A06) {
                    C0M4 c0m4 = abstractC191418ze.A05.A00;
                    if (((C175178Fp) c0m4.get()).A01()) {
                        ((C175178Fp) c0m4.get()).A00(false);
                    }
                }
                if (abstractC1519679d != null && (ht42 = (HT4) abstractC1519679d.A03) != null && (ht4A0J2 = C18N.A0J(ht42, I33.class, -1400770771, 124682352)) != null) {
                    c9ef2 = (C9EF) ht4A0J2.A0S(C9EF.class, -1491423041);
                }
                abstractC191418ze.A00 = c9ef2;
                C1F6 c1f6 = new C1F6();
                ImmutableList immutableListA03 = abstractC191418ze.A03(fbUserSessionA04);
                c1f6.A07(immutableListA03);
                if (abstractC1519679d != null && (ht4 = (HT4) abstractC1519679d.A03) != null && (ht4A0J = C18N.A0J(ht4, I33.class, -1400770771, 124682352)) != null) {
                    Iterator<E> it2 = AbstractC22353AkE.A0p(ht4A0J, I32.class, 945634367).iterator();
                    while (it2.hasNext()) {
                        HT4 ht4A0V = AbstractC93734aB.A0V(it2);
                        if (ht4A0V != null) {
                            HT4 ht4A0K = AbstractC165647oU.A0K(ht4A0V, I35.class, 787855950, 2044509322);
                            C8I3 c8i3A02 = abstractC191418ze.A02();
                            QXL qxl = (QXL) C273418w.A0D(abstractC191418ze.A03);
                            C24750yX.A0I(fbUserSessionA04, ht4A0K);
                            C24750yX.A0G(c8i3A02, 5);
                            C44896LAu c44896LAuA00 = AbstractC47136Mcw.A00((C45868LlX) AbstractC165607oQ.A0H(ht4A0K, C45868LlX.class, -837826370, 340043451), qxl, c8i3A02, null, null, null);
                            Uri uriA04 = null;
                            if (c44896LAuA00 != null) {
                                HT4 ht4A0J3 = C18N.A0J(ht4A0K, I34.class, -506198829, -1176362986);
                                if (ht4A0J3 != null && (strA0n = ht4A0J3.A0n()) != null) {
                                    uriA04 = C0C4.A04(strA0n);
                                }
                                c44896LAuA00.A0E = uriA04;
                                EffectItem effectItem = new EffectItem(c44896LAuA00);
                                if (!(immutableListA03 instanceof Collection) || !immutableListA03.isEmpty()) {
                                    Iterator<E> it3 = immutableListA03.iterator();
                                    while (it3.hasNext()) {
                                        if (C24750yX.areEqual(((BaseItem) it3.next()).A09, ((BaseItem) effectItem).A09)) {
                                            break;
                                        }
                                    }
                                }
                                c1f6.A08(effectItem);
                            }
                        }
                    }
                }
                ImmutableList immutableListAsList = c1f6.build().asList();
                C24750yX.A0C(immutableListAsList);
                return immutableListAsList;
            case 44:
                C24750yX.A0G(obj, 0);
                c78353kW = C78343kV.A03;
                strA0Z = AnonymousClass001.A0Z(obj, "Failed to load multipeer effects, throwable: ", AnonymousClass001.A0k());
                objArr = new Object[0];
                str2 = "MultipeerEffectLoader";
                c78353kW.A06(str2, strA0Z, objArr);
                FbUserSession fbUserSession2 = C19p.A07;
                c8hu = (C8HU) AbstractC29061Hl.A06(C1BN.A06((InterfaceC90234Iy) C273318u.A05(((AbstractC191418ze) this.A00).A02, 65552)), 66018);
                c8hu.A08();
                return C0Es.A00;
            case 45:
                ImmutableList immutableList = (ImmutableList) obj;
                if (immutableList != null) {
                    C8Fn c8Fn = (C8Fn) this.A00;
                    FbUserSession fbUserSession3 = C19p.A07;
                    FbUserSession fbUserSessionA06 = C1BN.A06((InterfaceC90234Iy) C273318u.A05(((AbstractC191418ze) c8Fn).A02, 65552));
                    ((C175608Hp) AbstractC29061Hl.A06(fbUserSessionA06, 67694)).A01(immutableList);
                    c8hu = (C8HU) AbstractC29061Hl.A06(fbUserSessionA06, 66018);
                    c8i3 = c8Fn.A03;
                    c175158Fm = c8Fn;
                    c9ef = ((AbstractC191418ze) c175158Fm).A00;
                    z = false;
                    if (c9ef != null && !AbstractC22353AkE.A1Y(c9ef)) {
                        z = true;
                    }
                    boolean z3 = !(!z);
                    C24750yX.A0G(c8i3, 0);
                    if (C8I3.THIRD_PARTY != c8i3) {
                        c8hu.A0C = z3;
                    } else if (C8I3.MULTIPEER == c8i3) {
                        c8hu.A0B = z3;
                    }
                    c8hu.A08();
                }
                return C0Es.A00;
            case 47:
                BaseItem baseItem = (BaseItem) obj;
                HashSet hashSet = ((C175608Hp) this.A00).A0E;
                if (baseItem == null || (str = baseItem.A09) == null) {
                    str = "";
                }
                return AbstractC22353AkE.A0q(hashSet.contains(str));
            case ReportFieldString.DEFAULT_STRING_FIELD_LENGTH /* 48 */:
                C24750yX.A0G(obj, 0);
                c78353kW = C78343kV.A03;
                strA0Z = AnonymousClass001.A0Z(obj, "Failed to load third party effects, throwable: ", AnonymousClass001.A0k());
                objArr = new Object[0];
                str2 = "ThirdPartyEffectLoader";
                c78353kW.A06(str2, strA0Z, objArr);
                FbUserSession fbUserSession22 = C19p.A07;
                c8hu = (C8HU) AbstractC29061Hl.A06(C1BN.A06((InterfaceC90234Iy) C273318u.A05(((AbstractC191418ze) this.A00).A02, 65552)), 66018);
                c8hu.A08();
                return C0Es.A00;
            case 49:
                ImmutableList immutableList2 = (ImmutableList) obj;
                if (immutableList2 != null) {
                    C175158Fm c175158Fm2 = (C175158Fm) this.A00;
                    FbUserSession fbUserSession4 = C19p.A07;
                    FbUserSession fbUserSessionA062 = C1BN.A06((InterfaceC90234Iy) C273318u.A05(((AbstractC191418ze) c175158Fm2).A02, 65552));
                    ((C175608Hp) AbstractC29061Hl.A06(fbUserSessionA062, 67694)).A0D = immutableList2;
                    c8hu = (C8HU) AbstractC29061Hl.A06(fbUserSessionA062, 66018);
                    c8i3 = c175158Fm2.A03;
                    c175158Fm = c175158Fm2;
                    c9ef = ((AbstractC191418ze) c175158Fm).A00;
                    z = false;
                    if (c9ef != null) {
                        z = true;
                        break;
                    }
                    boolean z32 = !(!z);
                    C24750yX.A0G(c8i3, 0);
                    if (C8I3.THIRD_PARTY != c8i3) {
                    }
                    c8hu.A08();
                }
                return C0Es.A00;
        }
    }
}
