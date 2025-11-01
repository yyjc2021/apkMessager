package p000X;

import android.content.Context;
import android.util.AttributeSet;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.facebook.litho.LithoView;
import com.google.common.collect.ImmutableList;

/* loaded from: classes7.dex */
public final class EEC extends LithoView {
    public int A00;
    public LifecycleOwner A01;
    public AbstractC89334Eq A02;
    public C44101wk A03;
    public C22486AmQ A04;
    public ImmutableList A05;
    public final MutableLiveData A06;
    public final C0M4 A07;
    public final C0M4 A08;
    public final C0M4 A09;
    public final C52082Sn A0A;

    public EEC(Context context, LifecycleOwner lifecycleOwner) {
        super(context, (AttributeSet) null);
        this.A09 = C271818c.A00(83031);
        this.A07 = AbstractC93744aC.A0G();
        this.A05 = ImmutableList.m410of();
        this.A0A = new C52082Sn();
        this.A00 = -1;
        this.A06 = new MutableLiveData(AnonymousClass001.A0K());
        this.A08 = C271818c.A00(67682);
        this.A03 = new C44101wk(getContext());
        this.A01 = lifecycleOwner;
    }
}
