package p000X;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.base.fragment.AbstractNavigableFragment;
import com.facebook.orca.R;

/* loaded from: classes9.dex */
public final class NEZ {
    public final Intent A00;

    public NEZ(Class cls) {
        this.A00 = AnonymousClass001.A08("com.facebook.fragment.FRAGMENT_ACTION").setClassName(cls.getPackage().getName(), cls.getName());
    }

    public static void A00(Bundle bundle, AbstractNavigableFragment abstractNavigableFragment, Class cls) {
        NEZ nez = new NEZ(cls);
        nez.A01(R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039, R.anim._name_removed__res_0x7f010037, R.anim._name_removed__res_0x7f010039);
        nez.A00.putExtra("com.facebook.fragment.PUSH_BACK_STACK", true);
        Intent intent = nez.A00;
        intent.putExtras(bundle);
        abstractNavigableFragment.A1Y(intent);
    }

    public void A01(int i, int i2, int i3, int i4) {
        Intent intent = this.A00;
        intent.putExtra("com.facebook.fragment.ENTER_ANIM", i);
        intent.putExtra("com.facebook.fragment.EXIT_ANIM", i2);
        intent.putExtra("com.facebook.fragment.POP_ENTER_ANIM", i3);
        intent.putExtra("com.facebook.fragment.POP_EXIT_ANIM", i4);
    }
}
