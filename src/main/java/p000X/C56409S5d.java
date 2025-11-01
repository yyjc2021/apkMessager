package p000X;

import android.view.KeyEvent;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.S5d, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56409S5d extends AbstractC58722TbZ implements UCR {
    public Function1 A00;

    @Override // p000X.UCR
    public boolean CAo(KeyEvent keyEvent) {
        Function1 function1 = this.A00;
        if (function1 == null) {
            return false;
        }
        C57299Skm c57299Skm = new C57299Skm();
        c57299Skm.A00 = keyEvent;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165627oS.A1Z(c57299Skm, function1);
    }
}
