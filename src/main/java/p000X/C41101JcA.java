package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewStub;
import android.widget.EditText;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R$dimen.C01882;
import java.lang.ref.WeakReference;
import java.util.concurrent.ScheduledExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.JcA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C41101JcA {
    /* JADX WARN: Finally extract failed */
    public static final C42018Jtu A00(ViewStub viewStub, EditText editText, InterfaceC44601KzL interfaceC44601KzL, InterfaceC44342Kv3 interfaceC44342Kv3, EnumC39902Iwl enumC39902Iwl, C6XG c6xg) {
        C24750yX.A0G(viewStub, 1);
        C4MP c4mp = (C4MP) AbstractC272018e.A05(776);
        C41683Jli c41683Jli = (C41683Jli) AbstractC272018e.A05(115405);
        String strA00 = AbstractC22351AkC.A00(341);
        AbstractC272018e.A0F(c4mp);
        try {
            C42018Jtu c42018Jtu = new C42018Jtu();
            c42018Jtu.A0N = AbstractC93734aB.A1C(null);
            c42018Jtu.A01 = 0;
            Context contextA00 = FbInjector.A00();
            ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16426);
            C6Hx c6Hx = (C6Hx) AbstractC272018e.A05(115588);
            C41864Jqk c41864Jqk = (C41864Jqk) AbstractC272018e.A05(115586);
            C41576Jjs c41576Jjs = (C41576Jjs) AbstractC272018e.A05(115587);
            C146606sq c146606sq = (C146606sq) C272118f.A01(68452);
            c42018Jtu.A02 = contextA00;
            c42018Jtu.A03 = editText;
            c42018Jtu.A0G = c6Hx;
            c42018Jtu.A0P = scheduledExecutorService;
            c42018Jtu.A06 = c41683Jli;
            c42018Jtu.A0C = c41864Jqk;
            c42018Jtu.A0M = strA00;
            int dimensionPixelSize = contextA00.getResources().getDimensionPixelSize(C41576Jjs.A00() ? C01882._name_removed__res_0x7f19002a : 2132344937) + AbstractC165627oS.A02(contextA00);
            Resources resources = contextA00.getResources();
            boolean zA00 = C41576Jjs.A00();
            int i = C01882._name_removed__res_0x7f19009f;
            if (zA00) {
                i = C01882._name_removed__res_0x7f190018;
            }
            c42018Jtu.A00 = resources.getDimensionPixelSize(i);
            c42018Jtu.A0D = EnumC39902Iwl.ANIMATION;
            C43961wV c43961wV = new C43961wV();
            c43961wV.A01 = viewStub;
            c42018Jtu.A0H = c43961wV;
            c42018Jtu.A0E = c41576Jjs;
            C40189J4d c40189J4d = new C40189J4d();
            c40189J4d.A01 = c43961wV;
            c40189J4d.A00 = dimensionPixelSize;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c42018Jtu.A0F = c40189J4d;
            c42018Jtu.A09 = C5VY.A05;
            c42018Jtu.A08 = c146606sq;
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC76803hP.A0G(contextA00);
            c42018Jtu.A05 = interfaceC90234Iy;
            FbUserSession fbUserSession = C19p.A07;
            FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
            c42018Jtu.A04 = fbUserSessionA06;
            c42018Jtu.A0I = c6xg;
            C40226J5p c40226J5p = (C40226J5p) C1C7.A04(fbUserSessionA06, 115596);
            synchronized (c40226J5p) {
                if (c40226J5p.A04 == null || C273418w.A01(c40226J5p.A03) - c40226J5p.A00 >= 86400000) {
                    C1E6.A0E(KJX.A01(c40226J5p, 25), ((C71T) C273418w.A0D(c40226J5p.A02)).A03(c40226J5p.A01, 0L), c40226J5p.A05);
                    c40226J5p.A00 = C273418w.A01(c40226J5p.A03);
                }
            }
            c43961wV.A02 = new KHW(c42018Jtu, 8);
            if (editText != null) {
                WeakReference weakReferenceA1C = AbstractC93734aB.A1C(c42018Jtu);
                C42135JyG c42135JyG = new C42135JyG();
                c42135JyG.A00 = weakReferenceA1C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                editText.addTextChangedListener(c42135JyG);
                C42273K1e c42273K1e = new C42273K1e();
                c42273K1e.A00 = weakReferenceA1C;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                editText.setOnEditorActionListener(c42273K1e);
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            AbstractC272018e.A0D();
            c42018Jtu.A0A = interfaceC44601KzL;
            c42018Jtu.A0B = interfaceC44342Kv3;
            c42018Jtu.A0D = enumC39902Iwl;
            c42018Jtu.A0K = null;
            c42018Jtu.A07 = new C40679JNw(editText);
            return c42018Jtu;
        } catch (Throwable th) {
            AbstractC272018e.A0D();
            throw th;
        }
    }
}
