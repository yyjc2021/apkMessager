package p000X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.facebook.proxygen.TraceFieldType;
import com.facebook.quicklog.PointEditor;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes5.dex */
public final class A12 {
    public Context A00;
    public C0M4 A01;
    public C0M4 A02;
    public C0M4 A03;
    public InterfaceC76673fl A04;

    public static String A00(C201709hf c201709hf) {
        C201489hH c201489hH;
        String str;
        C4GG it = c201709hf.A05.iterator();
        while (it.hasNext()) {
            C209459xb c209459xb = (C209459xb) it.next();
            if (c209459xb.A01 == EnumC198499Zg.A03 && (c201489hH = c209459xb.A00) != null && (str = c201489hH.A02) != null && str.contains("payments/checkout/")) {
                return "unpaid";
            }
        }
        return "paid";
    }

    public static void A01(View view, C209459xb c209459xb, C201709hf c201709hf, A12 a12, String str) {
        C201489hH c201489hH;
        C201489hH c201489hH2;
        A53 a53;
        String str2;
        EnumC198499Zg enumC198499Zg = c209459xb.A01;
        if (enumC198499Zg != EnumC198499Zg.A03 || (c201489hH2 = c209459xb.A00) == null) {
            if (enumC198499Zg != EnumC198499Zg.A02 || (c201489hH = c209459xb.A00) == null) {
                return;
            }
            String str3 = c201489hH.A01;
            String str4 = c201489hH.A03;
            float f = c201489hH.A00;
            if (str3 != null) {
                N3I n3iA0D = AbstractC165607oQ.A0D(ECE.A00(58));
                n3iA0D.A02(TraceFieldType.ContentType, str3);
                n3iA0D.A04 = true;
                if (str4 != null) {
                    n3iA0D.A02("target_id", str4);
                }
                if (f <= 0.0f) {
                    f = 0.4f;
                } else if (f > 1.0f) {
                    f = 1.0f;
                }
                C44827L7j c44827L7j = (C44827L7j) AbstractC272018e.A09(a12.A04, 131714);
                Context context = view.getContext();
                if (f == 1.0f) {
                    AbstractC165607oQ.A1F(context, c44827L7j, n3iA0D);
                    return;
                }
                FragmentActivity fragmentActivityA0K = AbstractC165627oS.A0K(context);
                if (fragmentActivityA0K != null) {
                    C0X0 c0x0BH4 = fragmentActivityA0K.BH4();
                    C24750yX.A0I(context, c0x0BH4);
                    C44827L7j.A02(context, c0x0BH4, null, c44827L7j, n3iA0D.A00(), (int) (f * 100.0f), 48);
                    return;
                }
                return;
            }
            return;
        }
        String str5 = c201489hH2.A02;
        Integer num = c201709hf.A0A;
        if (str5 != null) {
            if (num != null) {
                if (str5.contains("payments/receipt")) {
                    PointEditor pointEditorA02 = ((A53) a12.A03.get()).A02(num, "xma_see_details_in_app");
                    if (pointEditorA02 != null) {
                        pointEditorA02.addPointData(AbstractC93724aA.A00(1227), str).markerEditingCompleted();
                    }
                } else {
                    if (str5.contains("mcom_uot")) {
                        a53 = (A53) a12.A03.get();
                        str2 = "xma_see_details_order_status_tracker";
                    } else {
                        boolean zContains = str5.contains("payments/checkout/");
                        a53 = (A53) a12.A03.get();
                        if (zContains) {
                            str2 = "xma_pay";
                        } else if (num.intValue() != 0) {
                            Map map = a53.A03;
                            A53.A01(a53, (Long) map.get(num), "in_app_url_not_handled", str5);
                            map.remove(num);
                        }
                    }
                    if (num.intValue() != 0) {
                        A53.A00(a53, (Long) a53.A03.get(num), str2);
                    }
                }
            }
            C200019cy c200019cy = (C200019cy) a12.A02.get();
            if (!str5.contains("mcom_uot")) {
                Intent data = AnonymousClass001.A08("android.intent.action.VIEW").setData(C0C4.A04(str5));
                Integer num2 = c201709hf.A0A;
                if (num2 != null) {
                    C48c c48cA0V = C18P.A0V(c200019cy.A00);
                    c48cA0V.Ck8(AbstractC204599nN.A00, num2.intValue());
                    c48cA0V.commit();
                }
                ((C06I) c200019cy.A01.get()).A02().A0B(view.getContext(), data);
                return;
            }
            Context context2 = view.getContext();
            Uri uriA04 = C0C4.A04(str5);
            if (uriA04 == null || uriA04.getPath() == null) {
                return;
            }
            String queryParameter = uriA04.getQueryParameter("target_id");
            if (TextUtils.isEmpty(queryParameter)) {
                return;
            }
            HXU.A00(context2);
            C49946O5f c49946O5fA0M = AbstractC165627oS.A0M();
            HashMap mapA0w = AnonymousClass001.A0w();
            HashMap mapA0w2 = AnonymousClass001.A0w();
            HashMap mapA0w3 = AnonymousClass001.A0w();
            BitSet bitSetA1D = AbstractC93734aB.A1D(1);
            mapA0w.put("order_id", Long.valueOf(Long.parseLong(queryParameter)));
            bitSetA1D.set(0);
            if (bitSetA1D.nextClearBit(0) < 1) {
                throw AnonymousClass001.A0P("Missing Required Props");
            }
            HashMap mapA01 = C3K5.A01(mapA0w);
            ArrayList arrayListA0t = AnonymousClass001.A0t();
            HashMap mapA0w4 = AnonymousClass001.A0w();
            mapA0w4.putAll(mapA0w3);
            L7Y.A02(context2, c49946O5fA0M, "com.bloks.www.p2m.order.details", arrayListA0t, mapA0w4, mapA0w2, mapA01);
        }
    }
}
