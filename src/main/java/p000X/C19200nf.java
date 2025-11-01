package p000X;

import android.content.Context;
import android.text.TextUtils;
import com.facebook.acra.criticaldata.CriticalAppData;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.util.Collections;

/* renamed from: X.0nf */
/* loaded from: classes.dex */
public final class C19200nf implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f13$t;
    public final Object A00;

    @NeverInline
    public C19200nf(Object obj, int i) {
        this.f13$t = i;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f13$t) {
            case 0:
                return A01();
            case 1:
                Context context = ((C056102c) this.A00).A04;
                String packageName = context.getPackageName();
                C24750yX.A0C(packageName);
                return AnonymousClass001.A0F(context.getDir("light_prefs", 0), packageName);
            case 2:
                String[] strArrSplit = TextUtils.split(AbstractC17900lG.A00(((C0r3) this.A00).A0V), ":");
                C24750yX.A0C(strArrSplit);
                return strArrSplit.length > 1 ? strArrSplit[1] : "";
            case 3:
                return AbstractC17900lG.A00(((C0r3) this.A00).A0V);
            case 4:
                C23260un c23260un = (C23260un) this.A00;
                File file = ((C23050uS) c23260un.A0H.get()).A00.A06;
                long jA01 = 0;
                if (file != null) {
                    jA01 = 0 + C23260un.A01(c23260un, file);
                    String parent = file.getParent();
                    if (parent != null) {
                        File fileA0G = AnonymousClass001.A0G(AbstractC10760Rg.A0x(parent, "/app_", "file_pool", "collector"));
                        File fileA0G2 = AnonymousClass001.A0G(AbstractC10760Rg.A0x(parent, "/app_", "file_pool", "reports"));
                        if (fileA0G.exists() && fileA0G.isDirectory()) {
                            jA01 += C23260un.A01(c23260un, fileA0G);
                        }
                        if (fileA0G2.exists() && fileA0G2.isDirectory()) {
                            jA01 += C23260un.A01(c23260un, fileA0G2);
                        }
                    }
                }
                return Collections.singletonMap("fileSizeBytes", Long.toString(jA01));
            case 5:
                return A00();
            case 6:
                return CriticalAppData.getUserId(((C24310xY) this.A00).A02);
            case 7:
                return Boolean.valueOf(CriticalAppData.isEmployee(((C24310xY) this.A00).A02));
            default:
                return CriticalAppData.getDeviceId(((C24310xY) this.A00).A02);
        }
    }

    @NeverInline
    public static Boolean A00() {
        return (Boolean) AbstractC272018e.A05(81920);
    }

    @NeverInline
    private String A01() {
        return C19p.A00((InterfaceC90234Iy) AbstractC272018e.A07(((C0LV) this.A00).A00.getContext(), 65552)).Ax0();
    }
}
