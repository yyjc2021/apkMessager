package p000X;

import android.net.Uri;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.6SG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C6SG {
    public static final Uri A00(C153127Ed c153127Ed) {
        String strA00 = AbstractC26616Cgg.A00(AbstractC93744aC.A0Z("expiration_timestamp_ms", c153127Ed.A00), c153127Ed.A0A("url"), c153127Ed.A0A("url_fallback"));
        Uri uriA04 = null;
        if (strA00 == null) {
            return null;
        }
        try {
            uriA04 = C0C4.A04(strA00);
            return uriA04;
        } catch (SecurityException | UnsupportedOperationException unused) {
            return uriA04;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0056 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0015 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A01(C9DC c9dc) throws NoSuchMethodException, SecurityException {
        C153777Gq c153777GqA0D;
        String strA01;
        ImmutableList immutableListA07;
        String str;
        Function1 function1;
        if (c9dc == null) {
            return null;
        }
        ImmutableList immutableListA072 = c9dc.A07("sections", C9DB.class);
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Iterator<E> it = immutableListA072.iterator();
        while (it.hasNext()) {
            C9DW c9dwA0D = new C9DY(AbstractC93744aC.A11(it)).A0D().A0D();
            if (c9dwA0D != null && (c153777GqA0D = c9dwA0D.A0D()) != null) {
                if (c153777GqA0D.A0E() != null) {
                    C153117Ec c153117EcA0E = c153777GqA0D.A0E();
                    if (c153117EcA0E != null) {
                        strA01 = new C03L("(\\{\\{/?)\\w+(\\}\\})").A01(c153117EcA0E.A0B("text"), "");
                        if (strA01 == null) {
                            arrayListA0t.add(strA01);
                        }
                    }
                } else {
                    if (c153777GqA0D.A0D() != null) {
                        C7EI c7eiA0D = c153777GqA0D.A0D();
                        if (c7eiA0D != null) {
                            immutableListA07 = c7eiA0D.A07("code_blocks", C7EH.class);
                            str = "";
                            function1 = C160987gO.A00;
                            strA01 = C18O.A0j(str, immutableListA07, function1);
                        }
                    } else if (c153777GqA0D.A0F() != null) {
                        C7FN c7fnA0F = c153777GqA0D.A0F();
                        if (c7fnA0F != null) {
                            immutableListA07 = c7fnA0F.A07("rows", C7FM.class);
                            str = "\n";
                            function1 = C160997gP.A00;
                            strA01 = C18O.A0j(str, immutableListA07, function1);
                        }
                    } else if (AbstractC93744aC.A01(c153777GqA0D) == -1373544662) {
                        JSONObject jSONObject = c153777GqA0D.A00;
                        new C7EV(jSONObject);
                        if (AbstractC93744aC.A01(c153777GqA0D) == -1373544662) {
                            strA01 = new C7EV(jSONObject).A0B("latex_expression");
                        }
                    }
                    if (strA01 == null) {
                    }
                }
            }
        }
        return C18O.A0j("\n", arrayListA0t, null);
    }
}
