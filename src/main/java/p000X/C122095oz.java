package p000X;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import com.facebook.proxygen.TraceFieldType;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.5oz */
/* loaded from: classes4.dex */
public final class C122095oz {
    public final C122045os A00;

    public C122095oz(C122045os c122045os) {
        C122045os c122045os2 = new C122045os();
        this.A00 = c122045os2;
        c122045os2.A05 = c122045os.A05;
        c122045os2.A0D = c122045os.A0D;
        c122045os2.A0E = c122045os.A0E;
        Intent[] intentArr = c122045os.A0P;
        c122045os2.A0P = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
        c122045os2.A04 = c122045os.A04;
        c122045os2.A0B = c122045os.A0B;
        c122045os2.A0C = c122045os.A0C;
        c122045os2.A0A = c122045os.A0A;
        c122045os2.A00 = c122045os.A00;
        c122045os2.A09 = c122045os.A09;
        c122045os2.A0H = c122045os.A0H;
        c122045os2.A07 = c122045os.A07;
        c122045os2.A03 = c122045os.A03;
        c122045os2.A0I = c122045os.A0I;
        c122045os2.A0K = c122045os.A0K;
        c122045os2.A0O = c122045os.A0O;
        c122045os2.A0J = c122045os.A0J;
        c122045os2.A0M = c122045os.A0M;
        c122045os2.A0L = c122045os.A0L;
        c122045os2.A08 = c122045os.A08;
        c122045os2.A0N = c122045os.A0N;
        c122045os2.A0G = c122045os.A0G;
        c122045os2.A02 = c122045os.A02;
        C125715vs[] c125715vsArr = c122045os.A0Q;
        if (c125715vsArr != null) {
            c122045os2.A0Q = (C125715vs[]) Arrays.copyOf(c125715vsArr, c125715vsArr.length);
        }
        Set set = c122045os.A0F;
        if (set != null) {
            c122045os2.A0F = new HashSet(set);
        }
        PersistableBundle persistableBundle = c122045os.A06;
        if (persistableBundle != null) {
            c122045os2.A06 = persistableBundle;
        }
        c122045os2.A01 = c122045os.A01;
    }

    public C122045os A00() {
        C122045os c122045os = this.A00;
        if (TextUtils.isEmpty(c122045os.A0B)) {
            throw AnonymousClass001.A0L("Shortcut must have a non-empty label");
        }
        Intent[] intentArr = c122045os.A0P;
        if (intentArr == null || intentArr.length == 0) {
            throw AnonymousClass001.A0L("Shortcut must have an intent");
        }
        return c122045os;
    }

    public C122095oz(Context context, ShortcutInfo shortcutInfo) {
        C125715vs[] c125715vsArr;
        C122045os c122045os = new C122045os();
        this.A00 = c122045os;
        c122045os.A05 = context;
        c122045os.A0D = shortcutInfo.getId();
        c122045os.A0E = shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        c122045os.A0P = (Intent[]) Arrays.copyOf(intents, intents.length);
        c122045os.A04 = shortcutInfo.getActivity();
        c122045os.A0B = shortcutInfo.getShortLabel();
        c122045os.A0C = shortcutInfo.getLongLabel();
        c122045os.A0A = shortcutInfo.getDisabledMessage();
        c122045os.A00 = shortcutInfo.getDisabledReason();
        c122045os.A0F = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            c125715vsArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            c125715vsArr = new C125715vs[i];
            int i2 = 0;
            while (i2 < i) {
                int i3 = i2 + 1;
                PersistableBundle persistableBundle = extras.getPersistableBundle(AbstractC10760Rg.A0V("extraPerson_", i3));
                c125715vsArr[i2] = new C125715vs(null, persistableBundle.getString("name"), persistableBundle.getString("key"), persistableBundle.getString(TraceFieldType.Uri), persistableBundle.getBoolean("isBot"), persistableBundle.getBoolean("isImportant"));
                i2 = i3;
            }
        }
        c122045os.A0Q = c125715vsArr;
        c122045os.A07 = shortcutInfo.getUserHandle();
        c122045os.A03 = shortcutInfo.getLastChangedTimestamp();
        if (Build.VERSION.SDK_INT >= 30) {
            c122045os.A0I = shortcutInfo.isCached();
        }
        c122045os.A0K = shortcutInfo.isDynamic();
        c122045os.A0O = shortcutInfo.isPinned();
        c122045os.A0J = shortcutInfo.isDeclaredInManifest();
        c122045os.A0M = shortcutInfo.isImmutable();
        c122045os.A0L = shortcutInfo.isEnabled();
        c122045os.A0G = shortcutInfo.hasKeyFieldsOnly();
        c122045os.A08 = C122045os.A00(shortcutInfo);
        c122045os.A02 = shortcutInfo.getRank();
        c122045os.A06 = shortcutInfo.getExtras();
    }

    public C122095oz(Context context, String str) {
        C122045os c122045os = new C122045os();
        this.A00 = c122045os;
        c122045os.A05 = context;
        c122045os.A0D = str;
    }
}
