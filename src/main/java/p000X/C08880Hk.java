package p000X;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0Hk */
/* loaded from: classes.dex */
public final class C08880Hk {
    public C4UO A00;

    public static final EnumC83853uz A00(Intent intent) {
        String stringExtra;
        if (!intent.hasExtra("access_scope") || (stringExtra = intent.getStringExtra("access_scope")) == null) {
            return null;
        }
        return EnumC83853uz.valueOf(stringExtra);
    }

    private C4UO A01() {
        return this.A00;
    }

    public static final C08910Hn A03(C08910Hn c08910Hn, Map map) {
        EnumC83853uz enumC83853uz;
        Intent intent = c08910Hn.A00;
        ComponentName component = intent.getComponent();
        if (component == null) {
            return c08910Hn;
        }
        String stringExtra = intent.getStringExtra("route_name");
        if (stringExtra == null || AbstractC18130li.A0Q(stringExtra)) {
            stringExtra = component.getClassName();
            C24750yX.A0C(stringExtra);
        }
        return (!map.containsKey(stringExtra) || (enumC83853uz = (EnumC83853uz) map.get(stringExtra)) == null) ? c08910Hn : new C08910Hn(intent, C08890Hl.A04.A03(enumC83853uz));
    }

    @NeverInline
    private final ArrayList A04(Intent intent) throws JSONException {
        List listA05 = A05(intent, "app_set");
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        int size = listA05.size();
        if (size >= 0) {
            int i = 0;
            while (true) {
                arrayListA0t.add(MFL.valueOf((String) listA05.get(i)));
                if (i == size) {
                    break;
                }
                i++;
            }
        }
        return arrayListA0t;
    }

    public void A07(C4UO c4uo) {
        if (this.A00 != null) {
            throw AnonymousClass001.A0L("DFAUriResolverPlugin has already componentHelperFactory");
        }
        this.A00 = c4uo;
    }

    private final C08890Hl A02(Intent intent) throws JSONException {
        EnumC83853uz enumC83853uzA00 = A00(intent);
        List listA05 = A05(intent, "access_domains");
        if (enumC83853uzA00 == null) {
            return C08890Hl.A04.A05(listA05);
        }
        if (enumC83853uzA00 == EnumC83853uz.A03) {
            return C08900Hm.A02(enumC83853uzA00, listA05, A05(intent, "access_fbpermissions"), intent.hasExtra("access_fbpermissions_allow_single") ? intent.getBooleanExtra("access_fbpermissions_allow_single", false) : false);
        }
        return enumC83853uzA00 == EnumC83853uz.A02 ? C08900Hm.A00(enumC83853uzA00, A04(intent)) : C08890Hl.A04.A04(enumC83853uzA00, listA05);
    }

    public static final List A05(Intent intent, String str) throws JSONException {
        String stringExtra;
        if (!intent.hasExtra(str) || (stringExtra = intent.getStringExtra(str)) == null) {
            return C17700kr.A00;
        }
        try {
            JSONArray jSONArray = new JSONArray(stringExtra);
            ArrayList arrayList = new ArrayList();
            int length = stringExtra.length();
            if (length < 0) {
                return arrayList;
            }
            int i = 0;
            while (true) {
                String string = jSONArray.getString(i);
                C24750yX.A0C(string);
                arrayList.add(string);
                if (i == length) {
                    return arrayList;
                }
                i++;
            }
        } catch (JSONException unused) {
            return C17700kr.A00;
        }
    }

    public C08910Hn A06(Context context, String str) {
        C4UO c4uoA01 = A01();
        Intent intentA0D = c4uoA01 == null ? AbstractC83583uP.A0D(context, str) : AbstractC83583uP.A02(context, c4uoA01, str);
        if (intentA0D == null) {
            return null;
        }
        return new C08910Hn(intentA0D, A02(intentA0D));
    }

    public C08880Hk(int i) {
    }

    public C08880Hk() {
    }
}
