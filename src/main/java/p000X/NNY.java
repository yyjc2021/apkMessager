package p000X;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NNY {
    public static NNY A08;
    public C48088MtQ A00;
    public InterfaceC50561OYr A01;
    public OZ4 A02;
    public InterfaceC50550OYb A03;
    public C48159Mut A04;
    public Boolean A05;
    public WeakReference A06;
    public List A07;

    public NNY(int i) {
        this.A07 = AnonymousClass001.A0t();
    }

    public static NNY A00() {
        NNY nny = A08;
        if (nny != null) {
            return nny;
        }
        NNY nny2 = new NNY(0);
        A08 = nny2;
        return nny2;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A01(Intent intent, NNY nny) {
        boolean z;
        boolean z2;
        String stringExtra = null;
        String stringExtra2 = null;
        String str = null;
        Boolean boolValueOf = null;
        Boolean boolValueOf2 = null;
        String string = null;
        if (nny.A01 != null) {
            Boolean bool = nny.A05;
            if (bool == null || !bool.booleanValue()) {
                String stringExtra3 = intent.getStringExtra(ECE.A00(264));
                if (!intent.getBooleanExtra(ECE.A00(262), false) || stringExtra3 == null || stringExtra3.isEmpty() || stringExtra3.equals("[]") || stringExtra3.equals("{}")) {
                    z = false;
                } else {
                    stringExtra = ((LLK) nny.A01).getIntent().getStringExtra("iab_click_source");
                    String stringExtra4 = intent.getStringExtra("BrowserLiteIntent.IABLoggingExtras.IAB_SESSION_ID");
                    str = stringExtra4 != null ? stringExtra4 : "";
                    boolValueOf = Boolean.valueOf(intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_FROM_E2EE_THREAD", false));
                    boolValueOf2 = Boolean.valueOf(intent.getBooleanExtra("BrowserLiteIntent.EXTRA_IS_EPD_OPT_OUT", false));
                    stringExtra2 = intent.getStringExtra(AbstractC93724aA.A00(1468));
                    z = true;
                    string = stringExtra3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                }
                if (intent.getData() == null || !z) {
                    return;
                }
                Pair pairA0e = AbstractC36435HSq.A0e(Boolean.valueOf(intent.getBooleanExtra(ECE.A00(266), false)), Long.valueOf(intent.getLongExtra(ECE.A00(267), 0L)));
                List list = nny.A07;
                String string2 = C0CU.A01(intent.getData()).toString();
                boolean booleanExtra = intent.getBooleanExtra(ECE.A00(265), false);
                double doubleExtra = intent.getDoubleExtra(ECE.A00(263), -1.0d);
                LV0 lv0 = new LV0();
                lv0.A09 = AnonymousClass001.A0t();
                lv0.A04 = null;
                lv0.A05 = null;
                lv0.A06 = null;
                lv0.A08 = null;
                lv0.A07 = null;
                lv0.A01 = new C48214Mw3();
                lv0.A0B = AnonymousClass001.A0w();
                lv0.A0D = AnonymousClass001.A0w();
                lv0.A0C = AnonymousClass001.A0w();
                boolean z3 = false;
                if (string != null) {
                    try {
                        if (string.trim().startsWith("[")) {
                            string = new JSONArray(string).getString(0);
                        }
                        if (!TextUtils.isEmpty(stringExtra2)) {
                            JSONObject jSONObjectA18 = C18N.A18(string);
                            jSONObjectA18.put(AbstractC50862Ofx.A00(78), stringExtra2);
                            string = jSONObjectA18.toString();
                        }
                    } catch (JSONException unused) {
                    }
                }
                double dNextDouble = new Random().nextDouble();
                C48214Mw3 c48214Mw3 = lv0.A01;
                c48214Mw3.A0F = string;
                c48214Mw3.A04 = stringExtra;
                c48214Mw3.A07 = str;
                c48214Mw3.A00 = boolValueOf;
                c48214Mw3.A01 = boolValueOf2;
                if (booleanExtra) {
                    z2 = dNextDouble < doubleExtra;
                }
                lv0.A0H = z2;
                if (AnonymousClass001.A1U(pairA0e.first) && dNextDouble < doubleExtra) {
                    z3 = true;
                }
                lv0.A0I = z3;
                c48214Mw3.A05 = string2;
                lv0.A09.add(string2);
                lv0.A00 = 4;
                if (!lv0.A0H) {
                    lv0.A00 = 3;
                }
                lv0.A0A = AnonymousClass001.A0w();
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                list.add(lv0);
            }
        }
    }

    public C47661Mm7 A02() {
        C48088MtQ c48088MtQ = this.A00;
        if (c48088MtQ == null) {
            return null;
        }
        return (C47661Mm7) c48088MtQ.A03.getValue();
    }

    public ArrayList A03(Class cls) {
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        C48088MtQ c48088MtQ = this.A00;
        if (c48088MtQ != null) {
            MTO mto = c48088MtQ.A01;
            Context context = mto.A00;
            Intent intent = mto.A01;
            if (context != null && intent != null) {
                for (Object obj : this.A07) {
                    if (cls.isInstance(obj)) {
                        arrayListA0t.add(obj);
                    }
                }
            }
        }
        return arrayListA0t;
    }

    public void A04() {
        WeakReference weakReference = this.A06;
        if (weakReference != null) {
            C48088MtQ c48088MtQ = this.A00;
            Context context = c48088MtQ == null ? null : c48088MtQ.A01.A00;
            Intent intent = c48088MtQ == null ? null : c48088MtQ.A01.A01;
            View view = (View) weakReference.get();
            if (context != null && intent != null && view != null && this.A01 != null && this.A03 != null) {
                Iterator it = this.A07.iterator();
                while (it.hasNext()) {
                    ((OW1) it.next()).onExtensionCreated(context, intent, view, this.A01, this.A03, this.A02);
                }
                return;
            }
        }
        A05();
    }

    public void A05() {
        List list = this.A07;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((OW1) it.next()).destroy();
        }
        list.clear();
    }

    public NNY() {
        this(0);
    }
}
