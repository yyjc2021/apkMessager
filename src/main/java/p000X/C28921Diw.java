package p000X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.montage.composer.MontageComposerActivity;
import com.google.common.collect.ImmutableSet;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Diw */
/* loaded from: classes6.dex */
public final class C28921Diw implements InterfaceC12750aj {

    /* renamed from: $t */
    public final int f1401$t;
    public final Object A00;

    public C28921Diw(Function0 function0) {
        this.f1401$t = 6;
        C24750yX.A0G(function0, 1);
        this.A00 = function0;
    }

    @Override // p000X.InterfaceC12750aj
    public /* bridge */ /* synthetic */ Object get() {
        switch (this.f1401$t) {
            case 0:
                C25695C4q c25695C4q = (C25695C4q) this.A00;
                ImmutableSet immutableSet = AbstractC22421AlL.A1Z;
                C147966v7 c147966v7 = (C147966v7) AbstractC272018e.A05(81946);
                C125525vW c125525vW = (C125525vW) AbstractC272018e.A05(82808);
                Context context = c25695C4q.A01;
                Fragment fragment = c25695C4q.A04;
                ThreadKey threadKey = c25695C4q.A0a;
                return AbstractC147976v8.A00(context, c125525vW.A03(context, threadKey, c25695C4q.A11() ? null : AbstractC22421AlL.A1Z), fragment, threadKey, c147966v7);
            case 1:
                DXI dxi = (DXI) this.A00;
                return AbstractC65092x8.A01(dxi.A00, DXI.A04(dxi));
            case 2:
                return DXI.A0K((DXI) this.A00);
            case 3:
                C147526uN c147526uN = new C147526uN();
                c147526uN.A02(((DXG) this.A00).A03);
                c147526uN.A03 = MontageComposerActivity.class;
                return c147526uN.A00();
            case 4:
                return AbstractC65092x8.A01(((C24850BmR) this.A00).A01.A0C, (C45661za) C272118f.A01(16709));
            case 5:
                AbstractC22421AlL abstractC22421AlL = (AbstractC22421AlL) this.A00;
                ImmutableSet immutableSet2 = AbstractC22421AlL.A1Z;
                String strA01 = AbstractC65092x8.A01(abstractC22421AlL.A00, (C45661za) C272118f.A01(16709));
                C24750yX.A0C(strA01);
                return strA01;
            case 6:
                return AbstractC22353AkE.A0t(this.A00);
            default:
                return C50c.A00((Context) this.A00);
        }
    }

    @NeverInline
    public C28921Diw(Object obj, int i) {
        this.f1401$t = i;
        this.A00 = obj;
    }
}
