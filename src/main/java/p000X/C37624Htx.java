package p000X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.DatePicker;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.TimePicker;
import com.facebook.fbui.widget.pagerindicator.TabbedViewPagerIndicator;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbTextView;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.text.DateFormat;
import java.util.Calendar;

/* renamed from: X.Htx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37624Htx extends C0X5 {
    public static final ImmutableList A0D = ImmutableList.m412of((Object) AbstractC93734aB.A10(), (Object) AbstractC36436HSr.A0m());
    public int A00;
    public long A01;
    public long A02;
    public Context A03;
    public Context A04;
    public DatePicker A05;
    public TimePicker A06;
    public TabbedViewPagerIndicator.TabsContainer A07;
    public DateFormat A08;
    public DateFormat A09;
    public Calendar A0A;
    public boolean A0B;
    public FrameLayout[] A0C;

    @Override // p000X.C0X5
    public CharSequence A0C(int i) {
        return (AbstractC93754aD.A06(A0D, i) == 1 ? this.A09 : this.A08).format(this.A0A.getTime());
    }

    @Override // p000X.C0X5
    public int A0D() {
        return A0D.size();
    }

    @Override // p000X.C0X5
    public Object A0F(ViewGroup viewGroup, int i) {
        View[] viewArr = this.A0C;
        View viewInflate = viewArr[i];
        if (viewInflate == null) {
            if (AbstractC93754aD.A06(A0D, i) == 1) {
                viewInflate = ECH.A06(viewGroup).inflate(C01932._name_removed__res_0x7f1e07b0, viewGroup, false);
                TimePicker timePicker = (TimePicker) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b16fc);
                this.A06 = timePicker;
                timePicker.setIs24HourView(Boolean.valueOf(this.A0B));
                TimePicker timePicker2 = this.A06;
                Calendar calendar = this.A0A;
                timePicker2.setCurrentMinute(Integer.valueOf(calendar.get(12)));
                this.A06.setCurrentHour(Integer.valueOf(calendar.get(11)));
                this.A06.setOnTimeChangedListener(new C42278K1j(this, i));
            } else {
                int i2 = this.A00;
                LayoutInflater layoutInflaterA06 = ECH.A06(viewGroup);
                int i3 = C01932._name_removed__res_0x7f1e0175;
                if (i2 == 0) {
                    i3 = C01932._name_removed__res_0x7f1e0176;
                }
                viewInflate = layoutInflaterA06.inflate(i3, viewGroup, false);
                DatePicker datePicker = (DatePicker) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b0646);
                this.A05 = datePicker;
                long j = this.A02;
                if (j != Long.MIN_VALUE) {
                    datePicker.setMinDate(j);
                }
                long j2 = this.A01;
                if (j2 != Long.MAX_VALUE) {
                    this.A05.setMaxDate(j2);
                }
                DatePicker datePicker2 = this.A05;
                Calendar calendar2 = this.A0A;
                datePicker2.init(calendar2.get(1), calendar2.get(2), calendar2.get(5), new K1R(this, i));
            }
            viewArr[i] = viewInflate;
        }
        viewGroup.addView(viewInflate);
        return viewInflate;
    }

    @Override // p000X.C0X5
    public void A0H(ViewGroup viewGroup, Object obj, int i) {
        viewGroup.removeView((View) obj);
    }

    @Override // p000X.C0X5
    public boolean A0I(View view, Object obj) {
        return obj == view;
    }

    public void A0J(int i, String str) {
        TabbedViewPagerIndicator.TabsContainer tabsContainer = this.A07;
        if (tabsContainer == null || i >= tabsContainer.getChildCount()) {
            return;
        }
        View childAt = this.A07.getChildAt(i);
        Preconditions.checkArgument(childAt instanceof FbTextView);
        TextView textView = (TextView) childAt;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        textView.setText(str);
    }
}
