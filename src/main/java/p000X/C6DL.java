package p000X;

import android.content.res.Resources;
import com.facebook.xapp.messaging.threadview.model.photo.Photo;

/* renamed from: X.6DL, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C6DL {
    /* JADX WARN: Multi-variable type inference failed */
    public static final C130826Dm A00(C6DJ c6dj, C123075qq c123075qq) {
        Integer num;
        C24750yX.A0G(c123075qq, 1);
        if (c6dj != 0) {
            ECS ecs = (ECS) c6dj;
            if (C18N.A04(ecs) != 0) {
                int iAZp = c6dj.AZp(0);
                if (iAZp == 1) {
                    num = C0RG.A0C;
                } else if (iAZp == 15) {
                    num = C0RG.A01;
                }
                String string = ecs.mResultSet.getString(0, 21);
                if (string == null) {
                    string = "not available";
                }
                String string2 = ecs.mResultSet.getString(0, 169);
                String string3 = ecs.mResultSet.getString(0, 170);
                long j = ecs.mResultSet.getLong(0, 168);
                String str = string2;
                if (string2 == null) {
                    str = string3;
                }
                C24750yX.A0F(str);
                String strA03 = C24750yX.A03(c123075qq.A01(string2 != null ? C0RG.A0C : C0RG.A01, str, null, j));
                String string4 = ecs.mResultSet.getString(0, 171);
                C24750yX.A0C(string4);
                return A01(num, string4, string, strA03, strA03, AbstractC93744aC.A0o(ecs, 0));
            }
        }
        return null;
    }

    public static final C130826Dm A01(Integer num, String str, String str2, String str3, String str4, String str5) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(num, 1);
        Resources system = Resources.getSystem();
        C24750yX.A0C(system);
        int iA03 = C0CS.A03(system, 120.0f);
        C130826Dm c130826Dm = new C130826Dm();
        C130776Dg c130776Dg = new C130776Dg();
        c130776Dg.A0D = str;
        c130776Dg.A0K = false;
        c130776Dg.A0C = num;
        c130776Dg.A0F = str2;
        c130776Dg.A02 = iA03;
        c130776Dg.A01 = iA03;
        c130776Dg.A0G = str3;
        c130776Dg.A04 = iA03;
        c130776Dg.A03 = iA03;
        c130776Dg.A0H = str4;
        c130776Dg.A0I = true;
        c130826Dm.A00 = new Photo(c130776Dg);
        c130826Dm.A01 = str5;
        return c130826Dm;
    }
}
