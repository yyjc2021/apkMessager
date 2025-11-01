package p000X;

import android.content.Context;
import com.facebook.account.login.helper.credentialmanager.SignInWithGoogleFetchHelper;
import java.lang.reflect.Method;

/* renamed from: X.19l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C274619l extends AbstractC23570vN {
    public static final String[] A04 = {"reportSizeConfigurations", "isTopOfTask", "closeSystemDialogs", "getMemoryInfo"};
    public final boolean A00;
    public final boolean A01;
    public final Context A02;
    public final C0N1 A03;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C274619l(C0LY c0ly) {
        boolean z;
        boolean z2;
        super(c0ly);
        this.A03 = new C0N1() { // from class: X.1A0
            @Override // p000X.C0N1, p000X.C0LE
            public C03V AdB(C03F c03f, String str, Method method, Object[] objArr) {
                String name = method.getName();
                C274619l c274619l = this.A00;
                int i = 0;
                if (c274619l.A01 && name.equals("addPackageDependency") && method.getParameterTypes().length >= 1 && method.getParameterTypes()[0] == String.class && ((String) objArr[0]).equals(SignInWithGoogleFetchHelper.PROVIDER_PACKAGE)) {
                    return new C03V(null);
                }
                if (c274619l.A00) {
                    String[] strArr = C274619l.A04;
                    while (!strArr[i].equals(name)) {
                        i++;
                        if (i < 4) {
                        }
                    }
                    return c03f.A00(method, objArr);
                }
                return null;
            }
        };
        this.A02 = ((C0K2) c0ly).A01;
        C0K2 c0k2 = (C0K2) A05(C19Z.class);
        if (c0k2 != null) {
            Context context = c0k2.A01;
            C24750yX.A0G(context, 0);
            z = C16320gt.A01(context).A44;
        }
        this.A00 = z;
        if (c0k2 != null) {
            Context context2 = c0k2.A01;
            C24750yX.A0G(context2, 0);
            z2 = C16320gt.A01(context2).A4l;
        }
        this.A01 = z2;
        if (c0k2 != null) {
            Context context3 = c0k2.A01;
            C24750yX.A0G(context3, 0);
            if (C16320gt.A01(context3).A4R) {
                AbstractC56892gj.A00 = true;
            }
        }
    }

    @Override // p000X.InterfaceC09380Kk
    public String getName() {
        return "ActivityManagerProtector";
    }

    @Override // p000X.InterfaceC09380Kk
    public void init() {
        if (this.A00 || this.A01) {
            AbstractC057302p.A01(this.A03);
            Context context = this.A02;
            AbstractC057302p.A00(context, "activity");
            AbstractC057302p.A00(context, "activity_task");
        }
    }
}
