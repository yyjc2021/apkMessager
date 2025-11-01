package p000X;

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerResetButton;
import com.facebook.messaging.montage.composer.art.circularpicker.CircularArtPickerView;
import com.facebook.messaging.montage.composer.art.circularpicker.IconEmptyView;
import com.facebook.orca.R;
import com.facebook.stickers.keyboardls.stickergrid.StickerGridView;
import com.facebook.widget.hscrollrecyclerview.HScrollRecyclerView;
import com.facebook.widget.recyclerview.BetterRecyclerView;
import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Hce */
/* loaded from: classes8.dex */
public final class C36749Hce extends AbstractC89334Eq {

    /* renamed from: $t */
    public final int f2173$t;
    public final Object A00;

    @NeverInline
    public C36749Hce(Object obj, int i) {
        this.f2173$t = i;
        this.A00 = obj;
    }

    @Override // p000X.AbstractC89334Eq
    public void A06(RecyclerView recyclerView, int i) {
        RecyclerView recyclerView2;
        View childAt;
        C44C c44cA0l;
        Function0 function0;
        switch (this.f2173$t) {
            case 0:
                C40335JAe c40335JAe = (C40335JAe) this.A00;
                c40335JAe.A00 = i;
                c40335JAe.A01();
                return;
            case 1:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            default:
                return;
            case 2:
                if (i != 0) {
                    if (i == 1) {
                        ((C42022Jty) this.A00).A0E = true;
                        return;
                    }
                    return;
                }
                C42022Jty c42022Jty = (C42022Jty) this.A00;
                c42022Jty.A03 = 0;
                c42022Jty.A0E = false;
                Integer num = c42022Jty.A0D;
                if (num == null || (c44cA0l = (recyclerView2 = c42022Jty.A06).A0l(num.intValue())) == null || (childAt = c44cA0l.A0I) == null) {
                    recyclerView2 = c42022Jty.A06;
                    childAt = recyclerView2.getChildAt(C42022Jty.A04(c42022Jty));
                }
                C42022Jty.A05(childAt, c42022Jty);
                Integer num2 = c42022Jty.A0D;
                if (num2 != null) {
                    if (num2.intValue() == RecyclerView.A04(childAt)) {
                        c42022Jty.A0D = null;
                        if (recyclerView2.getVisibility() != 0) {
                            c42022Jty.A06.postDelayed(new RunnableC42942KRu(c42022Jty), 100L);
                            return;
                        }
                        return;
                    }
                    C44C c44cA0l2 = recyclerView2.A0l(c42022Jty.A0D.intValue());
                    if (c44cA0l2 != null) {
                        C42022Jty.A05(c44cA0l2.A0I, c42022Jty);
                        return;
                    }
                    return;
                }
                return;
            case 5:
                ((C41717JmN) C273418w.A0D(((C37780HxL) this.A00).A08)).A01("scroll", "arcade_main_view");
                return;
            case 9:
                HScrollRecyclerView hScrollRecyclerView = (HScrollRecyclerView) this.A00;
                if (i == 0) {
                    ((C27951Br) C273418w.A0D(hScrollRecyclerView.A0M)).A01(hScrollRecyclerView);
                    return;
                } else {
                    AbstractC36439HSu.A19(hScrollRecyclerView);
                    ((C27951Br) C273418w.A0D(hScrollRecyclerView.A0M)).A02(hScrollRecyclerView, C0RG.A0j);
                    return;
                }
            case 10:
                function0 = ((IRA) this.A00).A06;
                break;
            case 11:
                function0 = ((IRN) this.A00).A07;
                break;
            case 12:
                if (i == 0) {
                    ((C38524IOr) this.A00).A02.A05(C42802KLz.A00);
                    return;
                }
                return;
            case 13:
                if (i == 0) {
                    function0 = ((INA) this.A00).A03;
                    break;
                } else {
                    return;
                }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0127  */
    @Override // p000X.AbstractC89334Eq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A07(RecyclerView recyclerView, int i, int i2) throws Throwable {
        C42022Jty c42022Jty;
        int width;
        View childAt;
        CircularArtPickerView circularArtPickerView;
        IconEmptyView iconEmptyView;
        JYU jyu;
        JYU jyu2;
        Integer num;
        switch (this.f2173$t) {
            case 0:
                ((C40335JAe) this.A00).A01();
                return;
            case 1:
                if (i2 != 0) {
                    AbstractC1072652a.A01(((C41707JmA) this.A00).A0O);
                    return;
                }
                return;
            case 2:
                if (i == 0 && i2 == 0 && (num = (c42022Jty = (C42022Jty) this.A00).A0D) != null) {
                    RecyclerView recyclerView2 = c42022Jty.A06;
                    C44C c44cA0l = recyclerView2.A0l(num.intValue());
                    if (c44cA0l != null && recyclerView2.A0g() == 0) {
                        childAt = c44cA0l.A0I;
                        C42022Jty.A05(childAt, c42022Jty);
                    }
                } else {
                    c42022Jty = (C42022Jty) this.A00;
                    if (c42022Jty.A0E) {
                        JYI jyi = c42022Jty.A0C.A0H;
                        int i3 = (jyi != null ? jyi.A00 : null) == EnumC39797Iv4.A04 ? 4 : 5;
                        RecyclerView recyclerView3 = c42022Jty.A06;
                        int i4 = ((LinearLayoutManager) recyclerView3.A0K).A01;
                        int i5 = c42022Jty.A03;
                        if (i4 == 1) {
                            c42022Jty.A03 = i5 + i2;
                            width = recyclerView3.getHeight();
                        } else {
                            c42022Jty.A03 = i5 + i;
                            width = recyclerView3.getWidth();
                        }
                        int i6 = width / i3;
                        if (recyclerView3.A0g() == 2 && Math.abs(c42022Jty.A03) >= i6) {
                            int childCount = recyclerView3.getChildCount() / 2;
                            if (c42022Jty.A03 < 0) {
                                childCount--;
                            }
                            c42022Jty.A03 = 0;
                            childAt = recyclerView3.getChildAt(childCount);
                            C42022Jty.A05(childAt, c42022Jty);
                        }
                    }
                }
                CircularArtPickerView circularArtPickerView2 = c42022Jty.A0C;
                if (circularArtPickerView2.getTranslationX() != 0.0f) {
                    return;
                }
                int i7 = 0;
                while (true) {
                    RecyclerView recyclerView4 = c42022Jty.A06;
                    if (i7 < recyclerView4.getChildCount()) {
                        View childAt2 = recyclerView4.getChildAt(i7);
                        float fA01 = C42022Jty.A01(childAt2, c42022Jty);
                        if (childAt2 instanceof C39185IiA) {
                            circularArtPickerView = c42022Jty.A0C;
                            JYI jyi2 = circularArtPickerView.A0H;
                            if ((jyi2 != null ? jyi2.A00 : null) != EnumC39797Iv4.A03) {
                                C39185IiA c39185IiA = (C39185IiA) childAt2;
                                c39185IiA.A00.setAlpha(fA01);
                                ImageView imageView = c39185IiA.A00;
                                imageView.setScaleX(fA01);
                                imageView.setScaleY(fA01);
                                if (c42022Jty.A0D == null && recyclerView4.getVisibility() == 0) {
                                    if (Math.abs(C42022Jty.A03(childAt2, c42022Jty)) > 30) {
                                        JQD jqd = c42022Jty.A0B;
                                        if (jqd != null && (jyu2 = jqd.A01.A0D) != null) {
                                            jyu2.A02(true);
                                        }
                                        CircularArtPickerResetButton circularArtPickerResetButton = c42022Jty.A09;
                                        int iA0L = AbstractC36437HSs.A0L(c42022Jty);
                                        C40980JaA c40980JaA = circularArtPickerResetButton.A02;
                                        c40980JaA.A00(1.0f);
                                        c40980JaA.A03(2.0f);
                                        C40980JaA c40980JaA2 = circularArtPickerResetButton.A01;
                                        c40980JaA2.A03(0.5f);
                                        float f = circularArtPickerResetButton.A00;
                                        if (iA0L == 0) {
                                            c40980JaA2.A02(f);
                                        } else {
                                            c40980JaA2.A01(f);
                                        }
                                        circularArtPickerResetButton.A04 = true;
                                    } else if (recyclerView4.A0g() != 1) {
                                        CircularArtPickerResetButton circularArtPickerResetButton2 = c42022Jty.A09;
                                        int iA0L2 = AbstractC36437HSs.A0L(c42022Jty);
                                        circularArtPickerResetButton2.A02.A00(0.0f);
                                        C40980JaA c40980JaA3 = circularArtPickerResetButton2.A01;
                                        c40980JaA3.A03(1.0f);
                                        if (iA0L2 == 0) {
                                            c40980JaA3.A02(0.0f);
                                        } else {
                                            c40980JaA3.A01(0.0f);
                                        }
                                        circularArtPickerResetButton2.A04 = false;
                                        JQD jqd2 = c42022Jty.A0B;
                                        if (jqd2 != null && (jyu = jqd2.A01.A0D) != null) {
                                            jyu.A02(false);
                                        }
                                    }
                                }
                            }
                        } else {
                            circularArtPickerView = c42022Jty.A0C;
                            JYI jyi3 = circularArtPickerView.A0H;
                            if ((jyi3 != null ? jyi3.A00 : null) == EnumC39797Iv4.A04 && (childAt2 instanceof C39199Iix) && ((C39199Iix) childAt2).A01 && (iconEmptyView = ((C39199Iix) childAt2).A00) != null) {
                                Drawable background = AbstractC07540Bh.A02(iconEmptyView, R.id._name_removed__res_0x7f0b01e4).getBackground();
                                background.setColorFilter(-16777216, PorterDuff.Mode.SRC_IN);
                                background.setAlpha(15);
                            }
                        }
                        JYI jyi4 = circularArtPickerView.A0H;
                        float fA02 = (jyi4 != null ? jyi4.A00 : null) == EnumC39797Iv4.A04 ? C42022Jty.A02(childAt2, c42022Jty) : (c42022Jty.A00 * (1.0f - fA01)) + 1.0f;
                        childAt2.setScaleX(fA02);
                        childAt2.setScaleY(fA02);
                        int i8 = (int) (c42022Jty.A01 * (1.0f - fA01));
                        if (AbstractC36437HSs.A0L(c42022Jty) == 1) {
                            childAt2.setPadding(0, i8, 0, i8);
                        } else {
                            childAt2.setPadding(i8, 0, i8, 0);
                        }
                        i7++;
                    } else {
                        C4K7 c4k7 = c42022Jty.A06.A0H;
                        Preconditions.checkNotNull(c4k7);
                        C37523HsI c37523HsI = (C37523HsI) c4k7;
                        if (c37523HsI.A07 == null) {
                            return;
                        }
                        Preconditions.checkNotNull(c4k7);
                        int iA0K = AbstractC36437HSs.A0K(c37523HsI.A07);
                        EnumC39923Ix6 enumC39923Ix6 = circularArtPickerView2.A0d;
                        float fA0K = iA0K - (enumC39923Ix6 != null ? AbstractC36437HSs.A0K(enumC39923Ix6) : 0);
                        int i9 = 0;
                        while (true) {
                            BetterRecyclerView betterRecyclerView = circularArtPickerView2.A0i;
                            if (i9 >= betterRecyclerView.getChildCount()) {
                                circularArtPickerView2.A0g.setRotation(fA0K);
                                return;
                            } else {
                                betterRecyclerView.getChildAt(i9).setRotation(fA0K);
                                i9++;
                            }
                        }
                    }
                }
                break;
            case 3:
                ((C34406GPw) this.A00).A0G = AbstractC22354AkF.A1Z(recyclerView);
                return;
            case 4:
                ((C39224Ijo) this.A00).A0T.invalidate();
                return;
            case 5:
            case 8:
            default:
                return;
            case 6:
                C24750yX.A0G(recyclerView, 0);
                C189628wW.A06((C189628wW) this.A00, true);
                return;
            case 7:
                C24750yX.A0G(recyclerView, 0);
                StickerGridView stickerGridView = (StickerGridView) this.A00;
                RecyclerView recyclerView5 = stickerGridView.A02;
                GridLayoutManager gridLayoutManager = stickerGridView.A01;
                C37489Hrk c37489Hrk = stickerGridView.A05;
                if (c37489Hrk == null) {
                    throw AnonymousClass001.A0O();
                }
                JFM.A00(gridLayoutManager, recyclerView5, stickerGridView.A06, c37489Hrk.A0K);
                return;
            case 9:
                HScrollRecyclerView hScrollRecyclerView = (HScrollRecyclerView) this.A00;
                float f2 = RecyclerView.A1F;
                if (hScrollRecyclerView.A0G) {
                    return;
                }
                int offset = hScrollRecyclerView.getOffset();
                int iA1r = hScrollRecyclerView.A0D.A1r();
                if (iA1r == hScrollRecyclerView.A04 && offset == hScrollRecyclerView.A03) {
                    return;
                }
                hScrollRecyclerView.A04 = iA1r;
                hScrollRecyclerView.A03 = offset;
                return;
        }
    }
}
