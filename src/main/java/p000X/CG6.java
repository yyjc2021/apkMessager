package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.messaging.memories.model.MemoryViewModel;
import java.util.List;

/* loaded from: classes6.dex */
public final class CG6 extends EH8 {
    public static boolean A02;
    public MemoryViewModel A00;
    public List A01;

    @Override // p000X.C0X5
    public int A0D() {
        return this.A01.size();
    }

    @Override // p000X.EH8
    public Fragment A0J(int i) {
        MemoryViewModel memoryViewModel = this.A00;
        int i2 = ((EnumC198219Yb) this.A01.get(i)).modeId;
        C24750yX.A0G(memoryViewModel, 0);
        B4B b4b = new B4B();
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putParcelable("arg_memory_view_model", new OpaqueParcelable(memoryViewModel));
        bundleA0G.putInt("arg_template_mode", i2);
        b4b.setArguments(bundleA0G);
        return b4b;
    }
}
