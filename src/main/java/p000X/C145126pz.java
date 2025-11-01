package p000X;

import android.net.Uri;
import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import redex.C$StoreFenceHelper;

/* renamed from: X.6pz */
/* loaded from: classes4.dex */
public final class C145126pz {
    public WeakReference A00;
    public final AbstractC90674Kz A01;
    public final HashMap A02;

    public C145126pz(AbstractC90674Kz abstractC90674Kz) {
        C24750yX.A0G(abstractC90674Kz, 1);
        this.A01 = abstractC90674Kz;
        this.A02 = new HashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x005b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.AKx, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.7dq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.Ahh] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.7dp, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final InterfaceC22206Ahh A00(Uri uri, FbUserSession fbUserSession, EnumC113145Sj enumC113145Sj, String str) {
        AKy aKy;
        WeakReference weakReference;
        View view;
        AKw aKw;
        AKw aKw2;
        AbstractC93764aE.A13(fbUserSession, enumC113145Sj, str);
        HashMap map = this.A02;
        if (map.containsKey(str)) {
            return (InterfaceC22206Ahh) map.get(str);
        }
        AbstractC156407Va abstractC156407Va = AbstractC156407Va.$redex_init_class;
        switch (enumC113145Sj.ordinal()) {
            case 1:
                AbstractC90674Kz abstractC90674Kz = this.A01;
                ?? c159487dq = new C159487dq();
                c159487dq.A00 = fbUserSession;
                c159487dq.A02 = str;
                c159487dq.A01 = abstractC90674Kz;
                aKw = c159487dq;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aKw2 = aKw;
                aKy = aKw2;
                if (aKw2 == 0) {
                    return null;
                }
                weakReference = this.A00;
                if (weakReference != null && (view = (View) weakReference.get()) != null) {
                    aKy.CwD(view);
                }
                map.put(str, aKy);
                return aKy;
            case 2:
                AbstractC90674Kz abstractC90674Kz2 = this.A01;
                ?? aKx = new AKx();
                aKx.A00 = fbUserSession;
                aKx.A02 = str;
                aKx.A01 = abstractC90674Kz2;
                aKw = aKx;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aKw2 = aKw;
                aKy = aKw2;
                if (aKw2 == 0) {
                }
                weakReference = this.A00;
                if (weakReference != null) {
                    aKy.CwD(view);
                    break;
                }
                map.put(str, aKy);
                return aKy;
            case 3:
                AbstractC90674Kz abstractC90674Kz3 = this.A01;
                AKw aKw3 = new AKw();
                aKw3.A00 = fbUserSession;
                aKw3.A02 = str;
                aKw3.A01 = abstractC90674Kz3;
                aKw = aKw3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aKw2 = aKw;
                aKy = aKw2;
                if (aKw2 == 0) {
                }
                weakReference = this.A00;
                if (weakReference != null) {
                }
                map.put(str, aKy);
                return aKy;
            case 4:
                AbstractC90674Kz abstractC90674Kz4 = this.A01;
                ?? c159477dp = new C159477dp();
                c159477dp.A00 = fbUserSession;
                c159477dp.A02 = str;
                c159477dp.A01 = abstractC90674Kz4;
                aKw = c159477dp;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                aKw2 = aKw;
                aKy = aKw2;
                if (aKw2 == 0) {
                }
                weakReference = this.A00;
                if (weakReference != null) {
                }
                map.put(str, aKy);
                return aKy;
            case 9:
            case 10:
            case 11:
            case 12:
                if (uri != null) {
                    AbstractC90674Kz abstractC90674Kz5 = this.A01;
                    AKy aKy2 = new AKy();
                    aKy2.A01 = abstractC90674Kz5;
                    aKy2.A02 = enumC113145Sj;
                    aKy2.A03 = str;
                    aKy2.A00 = uri;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    aKy = aKy2;
                    weakReference = this.A00;
                    if (weakReference != null) {
                    }
                    map.put(str, aKy);
                    return aKy;
                }
                break;
            case 5:
            case 6:
            case 7:
            case 8:
            default:
                return null;
        }
    }
}
