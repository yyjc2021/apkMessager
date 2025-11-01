package p000X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.facebook.base.activity.FbFragmentActivity;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;

/* loaded from: classes9.dex */
public final class LWJ extends LWM {

    /* renamed from: $t */
    public final int f2732$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;

    @NeverInline
    public LWJ(int i, Object obj, Object obj2, Object obj3) {
        this.f2732$t = i;
        this.A00 = obj;
        this.A02 = obj2;
        this.A01 = obj3;
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0082  */
    @Override // p000X.C46G
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void Bo2(Activity activity, Intent intent, int i, int i2) {
        InterfaceC50505OVw interfaceC50505OVw;
        File file;
        Integer num;
        C36624HaZ c36624HaZ;
        InterfaceC44543KyP interfaceC44543KyP;
        String str;
        Object obj;
        switch (this.f2732$t) {
            case 0:
                ((FbFragmentActivity) this.A00).Co8(this);
                if (i == 1) {
                    if (i2 == -1) {
                        ((InterfaceC50505OVw) this.A02).CXe(Uri.fromFile((File) this.A01));
                        break;
                    } else if (i2 == 0) {
                        interfaceC50505OVw = (InterfaceC50505OVw) this.A02;
                        file = (File) this.A01;
                        num = C0RG.A0C;
                    }
                } else {
                    interfaceC50505OVw = (InterfaceC50505OVw) this.A02;
                    file = (File) this.A01;
                    num = C0RG.A0N;
                }
                interfaceC50505OVw.C4h(num);
                file.delete();
                break;
            case 1:
                C24750yX.A0G(activity, 0);
                if (i == 123) {
                    ((FbFragmentActivity) this.A00).Co8(this);
                    if (i2 != -1) {
                        c36624HaZ = (C36624HaZ) this.A02;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        str = "failure";
                        obj = null;
                    } else if (intent != null) {
                        c36624HaZ = (C36624HaZ) this.A02;
                        interfaceC44543KyP = (InterfaceC44543KyP) this.A01;
                        obj = null;
                        str = "success";
                    }
                    C36443HSz c36443HSzA0Y = AbstractC44810L6p.A0Y();
                    c36443HSzA0Y.A04(str, 0);
                    c36443HSzA0Y.A03(obj);
                    c36443HSzA0Y.A04(obj, 2);
                    AbstractC44812L6r.A1S(c36624HaZ, c36443HSzA0Y, interfaceC44543KyP, obj, 3);
                    break;
                }
                break;
            default:
                if (i == 50 && (i2 == -1 || i2 == 0)) {
                    AbstractC44810L6p.A1H(C44871L9k.A01, (InterfaceC44543KyP) this.A00, this.A01);
                }
                FbFragmentActivity fbFragmentActivity = (FbFragmentActivity) this.A02;
                if (fbFragmentActivity != null) {
                    fbFragmentActivity.Co8(this);
                    break;
                }
                break;
        }
    }
}
