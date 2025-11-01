package p000X;

import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.proxygen.TraceFieldType;
import java.util.Map;

/* renamed from: X.5qq */
/* loaded from: classes4.dex */
public final class C123075qq {
    public static final long A00(Uri uri) {
        return C66I.A00(uri);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca A[PHI: r1
      0x00ca: PHI (r1v11 java.lang.Integer) = (r1v10 java.lang.Integer), (r1v12 java.lang.Integer) binds: [B:73:0x00f8, B:64:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Uri A01(Integer num, String str, String str2, long j) {
        StringBuilder sb;
        String str3;
        C24750yX.A0G(str, 1);
        Context contextA00 = FbInjector.A00();
        C24750yX.A0C(contextA00);
        Context contextA002 = FbInjector.A00();
        C24750yX.A0C(contextA002);
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(contextA002, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        String packageName = contextA00.getPackageName();
        C24750yX.A0C(packageName);
        String strA0Z = AbstractC10760Rg.A0Z(packageName, ".tam-attachment");
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
        if (mobileConfigUnsafeContext.Ac4(36322495472815006L) || mobileConfigUnsafeContext.Ac4(36322495479303114L)) {
            sb = new StringBuilder();
            str3 = "msys://";
        } else {
            sb = AnonymousClass001.A0k();
            str3 = "content://";
        }
        sb.append(str3);
        sb.append(strA0Z);
        String string = sb.toString();
        boolean zAc4 = ((MobileConfigUnsafeContext) C1CO.A03()).Ac4(72343209363580633L);
        LruCache lruCache = C0C4.A00;
        Uri.Builder builderAppendPath = Uri.parse(string).buildUpon().appendPath(String.valueOf(j)).appendPath(str);
        if (str2 != null) {
            builderAppendPath.appendPath(str2);
        }
        if (num != null && zAc4) {
            C51763P0z c51763P0zA00 = C189428w8.A00.A00(new C9HM(((FbUserSessionImpl) fbUserSessionA06).A00, j));
            if (c51763P0zA00 != null) {
                Map map = c51763P0zA00.A0C;
                if (map == null || AbstractC93744aC.A0h(map, AbstractC1291566q.A00(num)) == null) {
                    Integer num2 = c51763P0zA00.A00;
                    int iA00 = AbstractC1291666r.A00(C0RG.A0Y);
                    if (num2 == null || num2.intValue() != iA00) {
                        Integer num3 = C0RG.A01;
                        if (num == num3) {
                            if (map != null) {
                                num3 = C0RG.A0C;
                                if (AbstractC93744aC.A0h(map, AbstractC1291566q.A00(num3)) != null) {
                                    num = num3;
                                }
                            }
                        } else if (num == C0RG.A0C && map != null && AbstractC93744aC.A0h(map, AbstractC1291566q.A00(num3)) != null) {
                        }
                    }
                }
                builderAppendPath.appendQueryParameter(TraceFieldType.ContentType, String.valueOf(AbstractC1291566q.A00(num)));
                builderAppendPath.appendQueryParameter("is_decouple_tam", "true");
            }
        }
        Uri uriBuild = builderAppendPath.build();
        C24750yX.A0C(uriBuild);
        return uriBuild;
    }
}
