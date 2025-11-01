package p000X;

import androidx.compose.p002ui.platform.AndroidComposeView;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Smp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC57411Smp {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(AbstractC58722TbZ abstractC58722TbZ, Function0 function0) {
        C58728Tbf c58728Tbf = abstractC58722TbZ.A06;
        if (c58728Tbf == null) {
            c58728Tbf = new C58728Tbf();
            c58728Tbf.A00 = (UCT) abstractC58722TbZ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            abstractC58722TbZ.A06 = c58728Tbf;
        }
        ((AndroidComposeView) TVU.A05(abstractC58722TbZ)).A0j.A00(c58728Tbf, function0, C58728Tbf.A01);
    }
}
