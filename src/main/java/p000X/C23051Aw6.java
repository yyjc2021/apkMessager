package p000X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import com.facebook.litho.LithoView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.Aw6, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23051Aw6 extends ArrayAdapter {
    public int A00;
    public NG9 A01;
    public Integer A02;
    public String A03;
    public List A04;
    public Map A05;
    public Function1 A06;

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public int getCount() {
        return this.A04.size() + this.A05.size() + this.A00;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public Object getItem(int i) {
        String str = this.A03;
        if (str != null && i == 0) {
            return str;
        }
        int i2 = i - this.A00;
        List list = this.A04;
        return i2 < list.size() ? list.get(i2) : AbstractC12100Xa.A0m(this.A05.keySet()).get(i2 - list.size());
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        boolean z;
        C24095BaG c24095BaG;
        Context context = getContext();
        String str = this.A03;
        if (str == null || i != 0) {
            int i2 = i - this.A00;
            List list = this.A04;
            if (i2 < list.size()) {
                NG9 ng9 = this.A01;
                Object obj = list.get(i2);
                Function1 function1 = this.A06;
                Integer num = this.A02;
                z = num != null && i2 == num.intValue();
                C18P.A1J(ng9, function1);
                C24315Bdo c24315Bdo = new C24315Bdo();
                c24315Bdo.A00 = ng9;
                c24315Bdo.A01 = obj;
                c24315Bdo.A02 = function1;
                c24315Bdo.A03 = z;
                c24095BaG = c24315Bdo;
            } else {
                String str2 = (String) AbstractC12100Xa.A0R(this.A05.keySet(), i2 - list.size());
                NG9 ng92 = this.A01;
                C24750yX.A0H(ng92, 1, str2);
                C24095BaG c24095BaG2 = new C24095BaG();
                c24095BaG2.A00 = ng92;
                c24095BaG2.A01 = str2;
                c24095BaG = c24095BaG2;
            }
        } else {
            NG9 ng93 = this.A01;
            z = this.A02 == null;
            C24750yX.A0G(ng93, 1);
            C24164BbN c24164BbN = new C24164BbN();
            c24164BbN.A00 = ng93;
            c24164BbN.A01 = str;
            c24164BbN.A02 = z;
            c24095BaG = c24164BbN;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return LithoView.A01(context, c24095BaG);
    }
}
