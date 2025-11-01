package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.facebook.auth.usersession.FbUserSession;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.D8k, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27828D8k {
    public static final C27828D8k A00 = new C27828D8k();

    public static final SpannableString A00(Context context, FbUserSession fbUserSession, String str, Function0 function0, int i) {
        C24750yX.A0G(fbUserSession, 0);
        C23030Avj c23030Avj = new C23030Avj(new L9D(function0, fbUserSession, context, str, 11), i, 2);
        C18260lv c18260lv = new C18260lv();
        c18260lv.A00 = 2132018946;
        c18260lv.A01 = c23030Avj;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Resources resourcesA0F = C18N.A0F(context);
        HashMap mapA0w = AnonymousClass001.A0w();
        Object[] objArr = new Object[1];
        C18260lv c18260lv2 = new C18260lv[]{c18260lv}[0];
        if (c18260lv2.A01 == null) {
            objArr[0] = AbstractC93744aC.A0k(resourcesA0F, c18260lv2.A00);
        } else {
            String strA0i = AbstractC10760Rg.A0i("[[placeholder_", "]]", 0);
            objArr[0] = strA0i;
            mapA0w.put(strA0i, c18260lv2);
        }
        String string = resourcesA0F.getString(2132018945, Arrays.copyOf(objArr, 1));
        C24750yX.A0C(string);
        C0DK c0dk = new C0DK(resourcesA0F);
        c0dk.A03(string);
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            C18260lv c18260lv3 = (C18260lv) entryA13.getValue();
            c0dk.A06(c18260lv3.A01, strA0j, AbstractC93744aC.A0k(resourcesA0F, c18260lv3.A00).toString(), 0);
        }
        return c0dk.A00();
    }

    public final void A01(Context context, TextView textView, String str, Function0 function0, int i) {
        textView.setClickable(true);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(A00(context, AbstractC93764aE.A08(context), str, function0, i));
    }
}
