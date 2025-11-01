package p000X;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Vibrator;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.highlightstab.model.HighlightsFeedContent;
import com.facebook.xapp.messaging.reactions.model.Reaction;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.Db8 */
/* loaded from: classes6.dex */
public final class C28458Db8 implements InterfaceC22056Aes {
    public final /* synthetic */ Context A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ BTN A02;
    public final /* synthetic */ C22485AmP A03;
    public final /* synthetic */ C22711AqC A04;
    public final /* synthetic */ HighlightsFeedContent A05;
    public final /* synthetic */ InterfaceC30145EAf A06;

    @NeverInline
    public C28458Db8(Context context, FbUserSession fbUserSession, BTN btn, C22485AmP c22485AmP, C22711AqC c22711AqC, HighlightsFeedContent highlightsFeedContent, InterfaceC30145EAf interfaceC30145EAf) {
        this.A02 = btn;
        this.A01 = fbUserSession;
        this.A00 = context;
        this.A05 = highlightsFeedContent;
        this.A03 = c22485AmP;
        this.A04 = c22711AqC;
        this.A06 = interfaceC30145EAf;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x007f A[PHI: r2
      0x007f: PHI (r2v2 android.os.Vibrator) = (r2v1 android.os.Vibrator), (r2v1 android.os.Vibrator), (r2v1 android.os.Vibrator), (r2v6 android.os.Vibrator) binds: [B:28:0x005a, B:30:0x0066, B:31:0x0068, B:34:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.InterfaceC22056Aes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void CNu(Reaction reaction) {
        C24750yX.A0G(reaction, 0);
        BTN btn = this.A02;
        if (btn.A01) {
            AbstractC22352AkD.A1R(btn.A00);
            FbUserSession fbUserSession = this.A01;
            Context context = this.A00;
            HighlightsFeedContent highlightsFeedContent = this.A05;
            C22485AmP c22485AmP = this.A03;
            C22711AqC c22711AqC = this.A04;
            String str = reaction.A01;
            InterfaceC30145EAf interfaceC30145EAf = this.A06;
            C18O.A1K(fbUserSession, 0, context);
            C24750yX.A0G(highlightsFeedContent, 2);
            AbstractC22363AkO.A0u(3, c22485AmP, c22711AqC, str, interfaceC30145EAf);
            Long l = highlightsFeedContent.A0L;
            if (l != null) {
                C27765D3a.A0A.A02(context, fbUserSession, highlightsFeedContent.A0B, new C22558And(c22485AmP, fbUserSession, c22711AqC, highlightsFeedContent, interfaceC30145EAf, context, str, 2), l.longValue());
                CSY csy = (CSY) C28231Dh.A01(context, 83121);
                Context context2 = csy.A00;
                PackageManager packageManager = context2.getPackageManager();
                String packageName = context2.getPackageName();
                Vibrator vibrator = null;
                if (packageManager != null) {
                    int iCheckPermission = packageManager.checkPermission("android.permission.VIBRATE", packageName);
                    if (Integer.valueOf(iCheckPermission) == null || iCheckPermission != 0) {
                        csy.A01 = vibrator;
                    } else {
                        vibrator = csy.A01;
                        if (vibrator == null) {
                            Object systemService = context2.getSystemService("vibrator");
                            C24750yX.A0K(systemService, C18M.A00(13));
                            vibrator = (Vibrator) systemService;
                            csy.A01 = vibrator;
                        }
                    }
                }
                if (vibrator != null) {
                    vibrator.vibrate(10L);
                }
            }
        }
    }
}
