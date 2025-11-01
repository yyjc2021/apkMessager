package p000X;

import android.util.SparseArray;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.FilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.ValueMapFilterModel;
import com.facebook.cameracore.litecamera.mediapipeline.iglu.filter.model.basic.FilterGroup;

/* loaded from: classes10.dex */
public final class R70 implements InterfaceC55804Rpy {
    public float A00;
    public boolean A01;
    public final SparseArray A02;
    public final ValueMapFilterModel A03;
    public final FilterGroup A04;
    public final C53773Qam A05;
    public final QX4 A06;
    public final String A07;

    public R70(String str, boolean z) {
        this.A07 = str;
        this.A02 = AbstractC36435HSq.A0f();
        this.A06 = new QX4();
        this.A05 = new C53773Qam(true, false);
        this.A04 = z ? null : new FilterGroup();
        this.A03 = AbstractC41810Jo3.A02(false);
        this.A01 = true;
    }

    @Override // p000X.InterfaceC55804Rpy
    public boolean Cog(String str) {
        return this.A05.A04(str);
    }

    @Override // p000X.InterfaceC55804Rpy
    public boolean Cz3(FilterModel filterModel, Integer num, String str) {
        C24750yX.A0G(num, 2);
        return this.A05.A03(filterModel, num, null, str);
    }

    public String toString() {
        return this.A07;
    }

    public R70() {
        this("layer", false);
    }
}
