package p000X;

import android.content.Context;
import android.webkit.JavascriptInterface;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.mapbox.mapboxsdk.C0424R;
import java.security.InvalidParameterException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.MXt, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46951MXt {
    public NP2 A00;
    public NH0 A01;
    public OZB A02;
    public ImmutableMap A03;
    public ImmutableMap A04;

    @JavascriptInterface
    public final void postMessage(String str, String str2) throws JSONException {
        ImmutableMap immutableMap;
        OS8 os8;
        C48215Mw4 c48215Mw4;
        ImmutableList immutableList;
        String string;
        NP2 np2;
        StringBuilder sbA0k;
        String str3;
        NP2 np22;
        String str4;
        String str5;
        C24750yX.A0G(str, 0);
        try {
            JSONObject jSONObjectA18 = C18N.A18(str);
            String string2 = jSONObjectA18.getString("type");
            ImmutableMap immutableMap2 = this.A03;
            if (((immutableMap2 == null || (os8 = (OS8) immutableMap2.get(string2)) == null) && ((immutableMap = this.A04) == null || (os8 = (OS8) immutableMap.get(string2)) == null)) || (c48215Mw4 = this.A01.A09) == null || (immutableList = c48215Mw4.A0R) == null || !immutableList.contains(string2)) {
                this.A02.Cmh("Unsupported API", "CLIENT_UNSUPPORTED_OPERATION", jSONObjectA18);
                this.A00.A0J("javascript_interface_error", AbstractC10760Rg.A0Z("No handler/unsupported for message: ", str));
                return;
            }
            try {
                string = jSONObjectA18.getJSONObject("content").getString("request");
            } catch (JSONException unused) {
                string = null;
            }
            MRL mrlA03 = this.A01.A03(string2, string);
            if (!mrlA03.A01) {
                OZB ozb = this.A02;
                String str6 = mrlA03.A00;
                if (str6 == null) {
                    str6 = "Can not perform this operation for unknown reason.";
                }
                ozb.Cmh(str6, "INVALID_OPERATION", jSONObjectA18);
                return;
            }
            Nz7 nz7 = (Nz7) os8;
            switch (nz7.f2957$t) {
                case 0:
                    ((OZB) nz7.A00).CNj();
                    return;
                case 1:
                    ((OZB) nz7.A00).CU5(jSONObjectA18);
                    return;
                case 2:
                    ((OZB) nz7.A00).C7r(jSONObjectA18);
                    return;
                case 3:
                    ((OZB) nz7.A00).CTy(jSONObjectA18);
                    return;
                case 4:
                    ((OZB) nz7.A00).By7(jSONObjectA18);
                    return;
                case 5:
                    ((OZB) nz7.A00).ByD(jSONObjectA18);
                    return;
                case 6:
                    ((OZB) nz7.A00).By9(jSONObjectA18);
                    return;
                case 7:
                    ((OZB) nz7.A00).C6P(jSONObjectA18);
                    return;
                case 8:
                    ((OZB) nz7.A00).C84(jSONObjectA18);
                    return;
                case 9:
                    ((OZB) nz7.A00).C5A(jSONObjectA18);
                    return;
                case 10:
                    ((OZB) nz7.A00).C2v(jSONObjectA18);
                    return;
                case 11:
                    ((OZB) nz7.A00).Bty(jSONObjectA18);
                    return;
                case 12:
                    ((OZB) nz7.A00).CDo(jSONObjectA18);
                    return;
                case 13:
                    ((OZB) nz7.A00).CTU(jSONObjectA18);
                    return;
                case 14:
                    ((OZB) nz7.A00).C7h(jSONObjectA18);
                    return;
                case 15:
                    ((OZB) nz7.A00).C7f(jSONObjectA18);
                    return;
                case 16:
                    ((OZB) nz7.A00).CJd(jSONObjectA18);
                    return;
                case 17:
                    ((OZB) nz7.A00).CTp(jSONObjectA18);
                    return;
                case 18:
                    ((OZB) nz7.A00).C7p(jSONObjectA18);
                    return;
                case 19:
                    Nz9 nz9 = (Nz9) ((NzA) ((OZB) nz7.A00)).A04;
                    LT8 lt8 = nz9.A01;
                    C273418w.A07(lt8.A0j).A06(new C46426Lzx(nz9, lt8));
                    return;
                case 20:
                    ((OZB) nz7.A00).CRc(jSONObjectA18);
                    return;
                case 21:
                    ((OZB) nz7.A00).Brh(jSONObjectA18);
                    return;
                case 22:
                    ((OZB) nz7.A00).Bxi(jSONObjectA18);
                    return;
                case 23:
                    ((OZB) nz7.A00).CMx(jSONObjectA18);
                    return;
                case 24:
                    ((OZB) nz7.A00).C7O();
                    return;
                case 25:
                    ((OZB) nz7.A00).C9M(jSONObjectA18);
                    return;
                case 26:
                    ((OZB) nz7.A00).C7y(jSONObjectA18);
                    return;
                case 27:
                    ((OZB) nz7.A00).CTu(jSONObjectA18);
                    return;
                case 28:
                    ((OZB) nz7.A00).C8O(jSONObjectA18);
                    return;
                case 29:
                    ((OZB) nz7.A00).C7u(jSONObjectA18);
                    return;
                case 30:
                    ((OZB) nz7.A00).C82(jSONObjectA18);
                    return;
                case 31:
                    ((OZB) nz7.A00).C80(jSONObjectA18);
                    return;
                case 32:
                    ((OZB) nz7.A00).CBx(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogo /* 33 */:
                    ((OZB) nz7.A00).CUK(jSONObjectA18);
                    return;
                case 34:
                    ((OZB) nz7.A00).C58(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginBottom /* 35 */:
                    ((OZB) nz7.A00).C5I(jSONObjectA18);
                    return;
                case 36:
                    ((OZB) nz7.A00).CNO(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginRight /* 37 */:
                    ((OZB) nz7.A00).Bxm(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiLogoMarginTop /* 38 */:
                    ((OZB) nz7.A00).CZ2(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiQuickZoomGestures /* 39 */:
                    ((OZB) nz7.A00).BqX(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiRotateGestures /* 40 */:
                    ((OZB) nz7.A00).CXa(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiScrollGestures /* 41 */:
                    ((OZB) nz7.A00).Bsz(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiTiltGestures /* 42 */:
                    ((OZB) nz7.A00).Byk(jSONObjectA18);
                    return;
                case C0424R.styleable.mapbox_MapView_mapbox_uiZoomGestures /* 43 */:
                    NzA nzA = (NzA) ((OZB) nz7.A00);
                    try {
                        String strA01 = NzA.A01(jSONObjectA18);
                        try {
                            String string3 = AbstractC44814L6t.A0y(jSONObjectA18).getString("effectID");
                            OZA oza = nzA.A04;
                            C24750yX.A0F(string3);
                            C24750yX.A0G(string3, 1);
                            LT8 lt82 = ((Nz9) oza).A01;
                            C47835Mp6 c47835Mp6 = new C47835Mp6(lt82);
                            MUW muw = lt82.A0B;
                            if (muw == null) {
                                C24750yX.A0O("quicksilverCameraManager");
                                throw C0RU.createAndThrow();
                            }
                            C273318u.A06(muw.A01.A00.A00, 132812);
                            MRH mrh = new MRH();
                            mrh.A01 = string3;
                            mrh.A00 = c47835Mp6;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            muw.A02 = mrh;
                            ((N1m) muw.A04.get()).A00(strA01, AnonymousClass001.A15());
                            return;
                        } catch (JSONException unused2) {
                            NzA.A03(nzA, strA01);
                            return;
                        }
                    } catch (JSONException e) {
                        e = e;
                        np2 = nzA.A02;
                        sbA0k = AnonymousClass001.A0k();
                        str3 = "Invalid JSON content received by onCameraLoadEffectAsync: ";
                        np2.A0L("javascript_interface_error", AnonymousClass001.A0Z(jSONObjectA18, str3, sbA0k), e);
                        return;
                    }
                case 44:
                    NzA nzA2 = (NzA) ((OZB) nz7.A00);
                    try {
                        String strA012 = NzA.A01(jSONObjectA18);
                        try {
                            String string4 = AbstractC44814L6t.A0y(jSONObjectA18).getString("data");
                            OZA oza2 = nzA2.A04;
                            C24750yX.A0F(string4);
                            Nz9 nz92 = (Nz9) oza2;
                            C24750yX.A0G(string4, 1);
                            try {
                                new JSONObject(string4);
                                LT8 lt83 = nz92.A01;
                                MUW muw2 = lt83.A0B;
                                if (muw2 == null) {
                                    C24750yX.A0O("quicksilverCameraManager");
                                    throw C0RU.createAndThrow();
                                }
                                muw2.A03 = strA012;
                                Context contextRequireContext = lt83.requireContext();
                                MRH mrh2 = muw2.A02;
                                if (mrh2 == null || (str5 = mrh2.A01) == null) {
                                    throw new InvalidParameterException("Effect ID and Camera Session cannot be null");
                                }
                                new C15450fI(new C16070gR("android.intent.action.VIEW")).Bd4(contextRequireContext, C0C4.A04(AbstractC10760Rg.A0x(C33651cP.A1C, "inspirationscamera?effectID=", str5, "&cameraUIMode=exclusive&devicePosition=front")));
                                return;
                            } catch (InvalidParameterException e2) {
                                e = e2;
                                np22 = nz92.A01.A08;
                                if (np22 != null) {
                                    str4 = "Couldn't find a loaded effect for FBInstant.camera.showEffect";
                                    np22.A0L("json_exception", str4, e);
                                    return;
                                }
                                return;
                            } catch (JSONException e3) {
                                e = e3;
                                np22 = nz92.A01.A08;
                                if (np22 != null) {
                                    str4 = "Invalid JSON received from FBInstant.camera.showEffect";
                                    np22.A0L("json_exception", str4, e);
                                    return;
                                }
                                return;
                            }
                        } catch (JSONException unused3) {
                            NzA.A03(nzA2, strA012);
                            return;
                        }
                    } catch (JSONException e4) {
                        e = e4;
                        np2 = nzA2.A02;
                        sbA0k = AnonymousClass001.A0k();
                        str3 = "Invalid JSON content received by onCameraShowEffectAsync: ";
                        np2.A0L("javascript_interface_error", AnonymousClass001.A0Z(jSONObjectA18, str3, sbA0k), e);
                        return;
                    }
                case 45:
                    ((OZB) nz7.A00).CGk(jSONObjectA18);
                    return;
                case 46:
                    ((OZB) nz7.A00).COh();
                    return;
                case 47:
                    ((OZB) nz7.A00).CBz(jSONObjectA18);
                    return;
                default:
                    return;
            }
        } catch (JSONException e5) {
            this.A00.A0L("javascript_interface_error", AbstractC10760Rg.A0Z("Invalid JSON received via postMessage: ", str), e5);
        }
    }
}
