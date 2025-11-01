package p000X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.facebook.zero.internal.ZeroInternStatusActivity;
import java.util.List;

/* renamed from: X.Hqj */
/* loaded from: classes8.dex */
public final class C37442Hqj extends C0X6 {
    public final List A00;
    public final /* synthetic */ ZeroInternStatusActivity A01;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C37442Hqj(C0X0 c0x0, ZeroInternStatusActivity zeroInternStatusActivity, List list) {
        super(c0x0);
        this.A01 = zeroInternStatusActivity;
        this.A00 = list;
    }

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        Bundle bundle = ((Fragment) this.A00.get(i)).mArguments;
        return bundle == null ? "NULL TOKEN" : AbstractC10760Rg.A0Z(AbstractC41861sQ.A01(bundle.getString("zero_token_type", "")).name(), " TOKEN");
    }

    @Override // p000X.C0X5
    public int A0D() {
        return this.A00.size();
    }

    @Override // p000X.C0X6
    public Fragment A0K(int i) {
        return (Fragment) this.A00.get(i);
    }
}
