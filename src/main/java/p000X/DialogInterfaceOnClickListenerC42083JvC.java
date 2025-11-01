package p000X;

import android.content.Context;
import android.content.DialogInterface;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.video.subtitles.request.SubtitleDialog;
import com.google.common.collect.ImmutableList;

/* renamed from: X.JvC, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class DialogInterfaceOnClickListenerC42083JvC implements DialogInterface.OnClickListener {

    /* renamed from: $t */
    public final int f2289$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    public DialogInterfaceOnClickListenerC42083JvC(int i, Object obj, Object obj2, Object obj3) {
        this.f2289$t = i;
        this.A00 = obj2;
        this.A01 = obj3;
        this.A02 = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i) {
        String str;
        C48c c48cA0A;
        C28051Cd c28051Cd;
        if (this.f2289$t != 0) {
            if (((C37322HnZ) this.A01).A00.isChecked()) {
                C41704Jm7 c41704Jm7 = (C41704Jm7) this.A00;
                C48c c48cA0V = C18P.A0V(c41704Jm7.A05);
                c48cA0V.CkB(C18N.A0T(C18O.A0N().A0b), C18P.A0D(c41704Jm7.A03));
                c48cA0V.commit();
            }
            dialogInterface.dismiss();
            C41704Jm7 c41704Jm72 = (C41704Jm7) this.A00;
            c41704Jm72.A00 = null;
            AbstractC93734aB.A0S(c41704Jm72.A04).A09(C0RG.A0S);
            return;
        }
        C24750yX.A0G(dialogInterface, 0);
        J7A j7a = (J7A) this.A00;
        String strA00 = j7a.A00(j7a.A00);
        j7a.A00 = i;
        String strA002 = j7a.A00(i);
        SubtitleDialog subtitleDialog = (SubtitleDialog) this.A02;
        JQI jqi = subtitleDialog.A05;
        if (jqi != null) {
            boolean zAreEqual = C24750yX.areEqual(strA002, "off");
            K4W k4w = jqi.A01;
            CallerContext callerContext = K4W.A0B;
            C118295hQ c118295hQ = (C118295hQ) C273418w.A0D(k4w.A04);
            FbUserSession fbUserSession = jqi.A00;
            if (zAreEqual) {
                C118295hQ.A01(fbUserSession, c118295hQ, "closed_caption_selected", "off", strA00, null);
            } else {
                C118295hQ.A01(fbUserSession, c118295hQ, "closed_caption_selected", "on", strA002, null);
            }
        }
        C40866JVs c40866JVs = (C40866JVs) this.A01;
        String strA003 = j7a.A00(j7a.A00);
        JRC jrc = subtitleDialog.A06;
        if (jrc == null) {
            str = "globalSubtitleLocalPreference";
        } else {
            C56522SCd c56522SCd = subtitleDialog.A04;
            String strA0S = c56522SCd != null ? c56522SCd.A0S() : null;
            C24750yX.A0G(strA003, 1);
            if (strA0S != null) {
                C0M4 c0m4 = jrc.A01.A00;
                if (((C0Js) c0m4.get()).now() - JRC.A02 > 10800000) {
                    jrc.A00.clear();
                }
                jrc.A00.put(strA0S, strA003);
                JRC.A02 = ((C0Js) c0m4.get()).now();
            }
            C56522SCd c56522SCd2 = subtitleDialog.A04;
            FbUserSession fbUserSession2 = subtitleDialog.A02;
            str = "fbUserSession";
            if (fbUserSession2 != null) {
                if (c56522SCd2 != null) {
                    C273418w.A0G(c40866JVs.A00);
                    JSB jsb = (JSB) C1C7.A02(null, fbUserSession2, 115033);
                    int iOrdinal = (strA003.equals("asr") ? EnumC39775Iui.A02 : strA003.equals("off") ? EnumC39775Iui.A04 : EnumC39775Iui.A03).ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 1) {
                            c48cA0A = C273418w.A0A(jsb.A01);
                            c28051Cd = HVU.A0C;
                        }
                        c48cA0A.CkF(c28051Cd, strA003);
                        c48cA0A.commit();
                    } else {
                        C48c c48cA0A2 = C273418w.A0A(jsb.A01);
                        c48cA0A2.CkF(HVU.A0C, strA003);
                        c48cA0A2.commit();
                    }
                    c48cA0A = C273418w.A0A(jsb.A01);
                    c28051Cd = HVU.A04;
                    c48cA0A.CkF(c28051Cd, strA003);
                    c48cA0A.commit();
                }
                C85303yD c85303yD = subtitleDialog.A03;
                if (c85303yD != null) {
                    c85303yD.cancel(true);
                }
                subtitleDialog.A03 = null;
                C41678Jld c41678Jld = (C41678Jld) C273418w.A0D(subtitleDialog.A0A);
                C56522SCd c56522SCd3 = subtitleDialog.A04;
                String strA0S2 = c56522SCd3 != null ? c56522SCd3.A0S() : null;
                InterfaceC44537KyJ interfaceC44537KyJ = subtitleDialog.A07;
                Context context = subtitleDialog.getContext();
                if (context == null) {
                    context = FbInjector.A00();
                }
                C24750yX.A0F(context);
                FbUserSession fbUserSession3 = subtitleDialog.A02;
                if (fbUserSession3 != null) {
                    C24750yX.A0G(context, 4);
                    if (strA0S2 == null) {
                        subtitleDialog.A03 = null;
                    } else {
                        if (strA003.equals("off")) {
                            C41678Jld.A00(c41678Jld, interfaceC44537KyJ);
                        } else if (strA003.equals("asr")) {
                            C273418w.A0E(c41678Jld.A02).execute(new KVN(new C40798JSx(strA0S2, null, null, true), interfaceC44537KyJ));
                        } else {
                            GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
                            graphQlQueryParamSetA0U.A06(TraceFieldType.VideoId, strA0S2);
                            graphQlQueryParamSetA0U.A07("locales", ImmutableList.m411of((Object) strA003));
                            long jA0B = C18N.A0B(C1CO.A03(), 72623739447084508L);
                            C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(I2R.class, null, "FetchVideoCaptionsGraphQL", null, "fbandroid", null, -1237255291, 0, 3079731125L, 3079731125L, false, true));
                            c84793wtA0F.A0C(jA0B);
                            c84793wtA0F.A0B(jA0B);
                            c84793wtA0F.A0C.add(AbstractC10760Rg.A0Z("video_id=", strA0S2));
                            C1OB c1obA02 = C1O9.A02(fbUserSession3);
                            AbstractC93734aB.A1N(c84793wtA0F, 2444622522461689L);
                            C85303yD c85303yDA03 = c1obA02.A03(c84793wtA0F);
                            C273418w.A0J(c41678Jld.A00, new KJW(c85303yDA03, c56522SCd3, interfaceC44537KyJ, c41678Jld, strA0S2, 3), c85303yDA03);
                            subtitleDialog.A03 = c85303yDA03;
                        }
                        subtitleDialog.A03 = null;
                    }
                    dialogInterface.dismiss();
                    return;
                }
            }
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
