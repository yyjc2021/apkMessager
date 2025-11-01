package p000X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Bundle;
import com.facebook.messaging.rtc.marketplace.fragment.MarketplaceCallingRequestBottomSheetFragment;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import dalvik.annotation.optimization.NeverInline;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.AlD */
/* loaded from: classes6.dex */
public final class C22413AlD extends C0RQ implements Function0 {

    /* renamed from: $t */
    public final int f892$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final boolean A05;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @NeverInline
    public C22413AlD(int i, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, boolean z) {
        super(0);
        this.f892$t = i;
        this.A04 = obj;
        this.A00 = obj2;
        this.A02 = obj3;
        this.A03 = obj4;
        this.A05 = z;
        this.A01 = obj5;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        EnumC149266xR enumC149266xR;
        C167357sM c167357sM;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        boolean z;
        int i;
        AnimatorSet animatorSet;
        switch (this.f892$t) {
            case 0:
                C22E.A04((C22E) this.A04, (C22I) this.A02, (Long) this.A00, (List) this.A01, (int[]) this.A03, this.A05);
                return C0Es.A00;
            case 1:
                String str = ((C5W0) AbstractC12100Xa.A0U((ImmutableList) this.A03)).A07;
                C24750yX.A0C(str);
                String str2 = (String) C18O.A0w(str, " ", 0).get(0);
                CHG chg = MigBottomSheetDialogFragment.A00;
                C0X0 c0x0 = (C0X0) this.A01;
                C36642Har c36642Har = new C36642Har(2, this.A02, this.A00, this.A04, this.A05);
                C29464Dt3 c29464Dt3 = C29464Dt3.A00;
                AbstractC22360AkL.A0x(0, 1, c0x0, str2, c29464Dt3);
                MarketplaceCallingRequestBottomSheetFragment marketplaceCallingRequestBottomSheetFragment = new MarketplaceCallingRequestBottomSheetFragment();
                Bundle bundleA0G = C18N.A0G();
                bundleA0G.putString("name", str2);
                marketplaceCallingRequestBottomSheetFragment.setArguments(bundleA0G);
                marketplaceCallingRequestBottomSheetFragment.A03 = c36642Har;
                marketplaceCallingRequestBottomSheetFragment.A02 = c29464Dt3;
                marketplaceCallingRequestBottomSheetFragment.A0x(c0x0, "MarketplaceCallingRequestBottomSheetFragment");
                return C0Es.A00;
            case 2:
                if (this.A05) {
                    return null;
                }
                C9OT c9ot = (C9OT) this.A04;
                C194889Hd c194889HdA05 = C9OT.A05((C194889Hd) this.A02, c9ot, c9ot.A05, c9ot.A01, false);
                C1075453g c1075453g = (C1075453g) this.A01;
                C2JG c2jg = (C2JG) this.A03;
                ArrayList arrayListA0t = AnonymousClass001.A0t();
                ArrayList arrayListA0t2 = AnonymousClass001.A0t();
                ArrayList arrayListA0t3 = AnonymousClass001.A0t();
                Iterator itA12 = AnonymousClass001.A12((Map) c194889HdA05.A03);
                while (itA12.hasNext()) {
                    Map.Entry entryA13 = AnonymousClass001.A13(itA12);
                    UserKey userKey = (UserKey) entryA13.getKey();
                    C9HR c9hr = (C9HR) entryA13.getValue();
                    float f = (c9hr.A02 * 20) + 12;
                    float f2 = c9hr.A00;
                    if (f2 != f) {
                        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
                        valueAnimatorOfFloat.setDuration((long) ((c9ot.A00 * AbstractC165607oQ.A01(f, c9hr.A00)) / 20.0f));
                        valueAnimatorOfFloat.addUpdateListener(new DBJ(c2jg, userKey, 6));
                        if (c9hr.A03) {
                            valueAnimatorOfFloat.addListener(new C37009Hh1(c2jg, userKey, f));
                        }
                        arrayListA0t2.add(valueAnimatorOfFloat);
                    }
                    float f3 = c9hr.A01;
                    if (f3 < 1.0f) {
                        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f3, 1.0f);
                        valueAnimatorOfFloat2.setDuration((long) ((c9ot.A00 * (1.0f - c9hr.A01)) / (1.0f - 0.1f)));
                        valueAnimatorOfFloat2.setInterpolator(c9ot.A02);
                        valueAnimatorOfFloat2.addUpdateListener(new DBJ(c2jg, userKey, 4));
                        arrayListA0t.add(valueAnimatorOfFloat2);
                    }
                }
                if (c9ot.A06) {
                    Iterator itA122 = AnonymousClass001.A12((Map) c194889HdA05.A02);
                    while (itA122.hasNext()) {
                        Map.Entry entryA132 = AnonymousClass001.A13(itA122);
                        Object key = entryA132.getKey();
                        C9HR c9hr2 = (C9HR) entryA132.getValue();
                        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(c9hr2.A01, 0.1f);
                        valueAnimatorOfFloat3.setDuration((long) ((c9ot.A00 * (0.1f - c9hr2.A01)) / (0.1f - 1.0f)));
                        valueAnimatorOfFloat3.setInterpolator(c9ot.A02);
                        valueAnimatorOfFloat3.addUpdateListener(new DBJ(c2jg, key, 5));
                        valueAnimatorOfFloat3.addListener(new Hh5(4, key, c9ot, c2jg));
                        arrayListA0t3.add(valueAnimatorOfFloat3);
                    }
                }
                if (arrayListA0t3.size() + arrayListA0t2.size() + arrayListA0t.size() > 0) {
                    animatorSet = new AnimatorSet();
                    animatorSet.playTogether(arrayListA0t3);
                    animatorSet.playTogether(arrayListA0t2);
                    animatorSet.playTogether(arrayListA0t);
                    animatorSet.playSequentially(AbstractC22359AkK.A13(new Animator[]{(Animator) AbstractC12100Xa.A0V(arrayListA0t3), (Animator) AbstractC12100Xa.A0V(arrayListA0t2), (Animator) AbstractC12100Xa.A0V(arrayListA0t)}));
                    animatorSet.addListener(new C36896Hf6(this.A00, 19));
                    C0ID.A00(animatorSet);
                } else {
                    animatorSet = null;
                }
                c1075453g.A01(animatorSet);
                c2jg.A03(c194889HdA05);
                return null;
            case 3:
                enumC149266xR = EnumC149266xR.A0g;
                c167357sM = C167357sM.A00;
                obj = this.A02;
                obj2 = this.A04;
                obj3 = this.A00;
                obj4 = this.A01;
                z = this.A05;
                i = 4;
                return C186848qi.A01(enumC149266xR, c167357sM, new C22427AlR(i, obj3, obj2, obj, obj4, z));
            case 4:
                enumC149266xR = EnumC149266xR.A0g;
                c167357sM = C167357sM.A00;
                obj = this.A02;
                obj2 = this.A04;
                obj3 = this.A00;
                obj4 = this.A01;
                z = this.A05;
                i = 5;
                return C186848qi.A01(enumC149266xR, c167357sM, new C22427AlR(i, obj3, obj2, obj, obj4, z));
            case 5:
                if (this.A05) {
                    C45441zC c45441zC = (C45441zC) this.A03;
                    C2JG c2jg2 = (C2JG) this.A01;
                    AbstractC22354AkF.A1M(c45441zC, AbstractC165627oS.A1Y(c2jg2) ? 0.0f : 1.0f);
                    AbstractC22354AkF.A1M((C45441zC) this.A00, AbstractC165627oS.A1Y(c2jg2) ? 1.0f : 0.0f);
                }
                ((C2JG) this.A02).A04(C18N.A0g());
                Function0 function0 = ((IRL) this.A04).A0A;
                if (function0 != null) {
                    function0.invoke();
                }
                return C0Es.A00;
            default:
                if (!this.A05 || this.A00 == null) {
                    return null;
                }
                return new C27320Csa((C2JG) this.A02, (C2JG) this.A01, (C2JG) this.A03, (IQR) this.A04, AbstractC22352AkD.A0x());
        }
    }
}
