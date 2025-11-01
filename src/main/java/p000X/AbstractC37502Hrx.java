package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.facebook.locationsharing.core.models.PointOfInterestViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$drawable.C01892;
import com.facebook.orca.R$layout.C01932;
import com.google.common.collect.ImmutableList;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Hrx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC37502Hrx extends C4K7 {
    public Context A00;
    public C45761zk A01;
    public InterfaceC44274Ktv A02;
    public MigColorScheme A03;
    public ImmutableList A04;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ void Bro(C44C c44c, int i) {
        long j;
        String strA01;
        Context context;
        int i2;
        Object[] objArr;
        String string;
        int i3;
        TextView textView;
        int i4;
        Context context2;
        int i5;
        long j2;
        C37592HtQ c37592HtQ = (C37592HtQ) c44c;
        E e = this.A04.get(i);
        List list = C44C.A0J;
        boolean z = this instanceof C38768IYf;
        c37592HtQ.A02.setImageResource(z ? Q10.A00(((PointOfInterestViewModel) e).A05, false, false) : C01892.lls_pin);
        c37592HtQ.A06.setText(z ? ((PointOfInterestViewModel) e).A06 : ((JYN) e).A08);
        TextView textView2 = c37592HtQ.A05;
        String str = z ? ((PointOfInterestViewModel) e).A03 : ((JYN) e).A06;
        if (AbstractC18400mB.A00.A00().intValue() != 1) {
            if (z) {
                PointOfInterestViewModel pointOfInterestViewModel = (PointOfInterestViewModel) e;
                C24750yX.A0G(pointOfInterestViewModel, 0);
                j2 = pointOfInterestViewModel.A02;
            } else {
                JYN jyn = (JYN) e;
                C24750yX.A0G(jyn, 0);
                j2 = jyn.A04;
            }
            strA01 = AbstractC41088Jbx.A00(j2);
            boolean zIsEmpty = TextUtils.isEmpty(str);
            context = this.A00;
            i2 = 2132022977;
            if (zIsEmpty) {
                i2 = 2132021775;
                objArr = new Object[]{strA01};
            }
            objArr = new Object[]{str, strA01};
        } else {
            if (z) {
                PointOfInterestViewModel pointOfInterestViewModel2 = (PointOfInterestViewModel) e;
                C24750yX.A0G(pointOfInterestViewModel2, 0);
                j = pointOfInterestViewModel2.A02;
            } else {
                JYN jyn2 = (JYN) e;
                C24750yX.A0G(jyn2, 0);
                j = jyn2.A04;
            }
            strA01 = AbstractC41088Jbx.A01(j);
            boolean zIsEmpty2 = TextUtils.isEmpty(str);
            context = this.A00;
            i2 = 2132022978;
            if (zIsEmpty2) {
                i2 = 2132021776;
                objArr = new Object[]{strA01};
            }
            objArr = new Object[]{str, strA01};
        }
        textView2.setText(context.getString(i2, objArr));
        if (this instanceof C38767IYe) {
            int i6 = ((JYN) e).A02;
            if (i6 < 60) {
                context2 = this.A00;
                i5 = 2132024834;
            } else if (i6 >= 3600) {
                context2 = this.A00;
                i5 = 2132024836;
            } else {
                string = this.A00.getString(2132024835, AnonymousClass001.A1Z((int) Math.floor(i6 / 60.0d)));
            }
            string = context2.getString(i5);
        } else {
            string = null;
        }
        boolean zIsEmpty3 = TextUtils.isEmpty(string);
        TextView textView3 = c37592HtQ.A04;
        if (zIsEmpty3) {
            textView3.setText("");
            i3 = 8;
        } else {
            textView3.setText(string);
            i3 = 0;
        }
        textView3.setVisibility(i3);
        int iIntValue = (z ? C0RG.A01 : C0RG.A00).intValue();
        ImageView imageView = c37592HtQ.A01;
        C45761zk c45761zk = this.A01;
        if (iIntValue != 0) {
            AbstractC36436HSr.A1H(imageView, EnumC34131dQ.A5l, c45761zk, this.A03.Abf());
            textView = c37592HtQ.A03;
            i4 = 2132024749;
        } else {
            AbstractC36436HSr.A1H(imageView, EnumC34131dQ.A4u, c45761zk, this.A03.Abf());
            textView = c37592HtQ.A03;
            i4 = 2132024740;
        }
        textView.setText(i4);
        K0A.A02(c37592HtQ.A00, e, this, 31);
    }

    @Override // p000X.C4K7
    public /* bridge */ /* synthetic */ C44C Byn(ViewGroup viewGroup, int i) {
        List list = C44C.A0J;
        View viewA0C = ECF.A0C(LayoutInflater.from(this.A00), viewGroup, C01932._name_removed__res_0x7f1e03a2);
        C37592HtQ c37592HtQ = new C37592HtQ(viewA0C);
        c37592HtQ.A02 = AbstractC36435HSq.A0k(viewA0C, R.id._name_removed__res_0x7f0b0a00);
        c37592HtQ.A06 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b1707);
        c37592HtQ.A05 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b15d0);
        c37592HtQ.A04 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b0e54);
        c37592HtQ.A01 = AbstractC36435HSq.A0k(viewA0C, R.id._name_removed__res_0x7f0b060a);
        c37592HtQ.A03 = ECF.A0D(viewA0C, R.id._name_removed__res_0x7f0b060b);
        View viewFindViewById = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0604);
        c37592HtQ.A00 = viewFindViewById;
        AbstractC36435HSq.A1S(viewFindViewById);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37592HtQ;
    }

    @Override // p000X.C4K7
    public final int getItemCount() {
        return this.A04.size();
    }
}
