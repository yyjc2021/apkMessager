package p000X;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import android.text.Editable;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import com.facebook.p116ui.edittext.AnimatedHintsTextLayout;
import java.util.List;

/* renamed from: X.Jvm */
/* loaded from: classes8.dex */
public final class C42119Jvm implements Handler.Callback {

    /* renamed from: $t */
    public final int f2299$t;
    public final Object A00;

    public C42119Jvm(Object obj, int i) {
        this.f2299$t = i;
        this.A00 = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x016d  */
    @Override // android.os.Handler.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean handleMessage(Message message) {
        String str;
        String str2;
        int size;
        ValueAnimator valueAnimator;
        boolean z;
        ValueAnimator valueAnimator2;
        switch (this.f2299$t) {
            case 0:
                if (message.what != 999) {
                    return true;
                }
                AbstractC93754aD.A17(((SKM) this.A00).A0I);
                return true;
            case 1:
                C24750yX.A0G(message, 0);
                Object obj = message.obj;
                if (obj == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                C40793JSn c40793JSn = (C40793JSn) obj;
                View view = c40793JSn.A01;
                if (view != null) {
                    if (c40793JSn.A03 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    int i = c40793JSn.A00;
                    C0K4 c0k4 = AbstractC41558Jja.A02.A00;
                    Object obj2 = ((SparseArray) c0k4.getValue()).get(i);
                    SparseArray sparseArray = (SparseArray) c0k4.getValue();
                    if (obj2 == null) {
                        sparseArray.put(i, AbstractC16250gj.A1E(view));
                    } else {
                        List list = (List) sparseArray.get(i);
                        if (list != null) {
                            list.add(view);
                        }
                    }
                }
                C43277Kc7 c43277Kc7 = ((C40892JWv) this.A00).A02;
                c40793JSn.A03 = null;
                c40793JSn.A02 = null;
                c40793JSn.A00 = 0;
                c40793JSn.A01 = null;
                c43277Kc7.A00.Cmm(c40793JSn);
                return true;
            case 2:
                C24750yX.A0G(message, 0);
                int i2 = message.what;
                if (i2 == 0) {
                    AnimatedHintsTextLayout animatedHintsTextLayout = (AnimatedHintsTextLayout) this.A00;
                    Editable text = AnimatedHintsTextLayout.A00(animatedHintsTextLayout).getText();
                    if (text != null) {
                        boolean z2 = text.length() == 0;
                        str = "nextHintTextView";
                        str2 = "currentHintTextView";
                        TextView textView = animatedHintsTextLayout.A07;
                        if (z2) {
                            if (textView != null) {
                                textView.setVisibility(0);
                                if (!animatedHintsTextLayout.A0A) {
                                    TextView textView2 = animatedHintsTextLayout.A08;
                                    if (textView2 != null) {
                                        textView2.setVisibility(0);
                                    }
                                    C24750yX.A0O(str);
                                }
                                animatedHintsTextLayout.A0D.isEmpty();
                                return true;
                            }
                            C24750yX.A0O(str2);
                        } else {
                            if (textView != null) {
                                textView.setVisibility(8);
                                TextView textView3 = animatedHintsTextLayout.A08;
                                if (textView3 != null) {
                                    textView3.setVisibility(8);
                                    AnimatedHintsTextLayout.A03(animatedHintsTextLayout);
                                    return true;
                                }
                                C24750yX.A0O(str);
                            }
                            C24750yX.A0O(str2);
                        }
                    }
                } else {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            AnimatedHintsTextLayout animatedHintsTextLayout2 = (AnimatedHintsTextLayout) this.A00;
                            if (animatedHintsTextLayout2.A0A) {
                                animatedHintsTextLayout2.A0A = false;
                                TextView textView4 = animatedHintsTextLayout2.A08;
                                if (textView4 == null) {
                                    str = "nextHintTextView";
                                    C24750yX.A0O(str);
                                } else {
                                    textView4.setVisibility(0);
                                    valueAnimator = animatedHintsTextLayout2.A06;
                                    str2 = "translationAnimator";
                                    if (valueAnimator != null) {
                                        if (valueAnimator.isRunning()) {
                                            z = false;
                                        } else {
                                            ValueAnimator valueAnimator3 = animatedHintsTextLayout2.A06;
                                            if (valueAnimator3 != null) {
                                                C0ID.A00(valueAnimator3);
                                                z = true;
                                            }
                                        }
                                        ValueAnimator valueAnimator4 = animatedHintsTextLayout2.A04;
                                        str = "fadeInAnimator";
                                        if (valueAnimator4 != null) {
                                            if (valueAnimator4.isRunning()) {
                                                valueAnimator2 = animatedHintsTextLayout2.A05;
                                                str = "fadeOutAnimator";
                                                if (valueAnimator2 != null) {
                                                    if (!valueAnimator2.isRunning()) {
                                                        ValueAnimator valueAnimator5 = animatedHintsTextLayout2.A05;
                                                        if (valueAnimator5 != null) {
                                                            C0ID.A00(valueAnimator5);
                                                            return true;
                                                        }
                                                    } else if (z) {
                                                        return true;
                                                    }
                                                }
                                            } else {
                                                ValueAnimator valueAnimator6 = animatedHintsTextLayout2.A04;
                                                if (valueAnimator6 != null) {
                                                    C0ID.A00(valueAnimator6);
                                                    z = true;
                                                    valueAnimator2 = animatedHintsTextLayout2.A05;
                                                    str = "fadeOutAnimator";
                                                    if (valueAnimator2 != null) {
                                                    }
                                                }
                                            }
                                        }
                                        C24750yX.A0O(str);
                                    }
                                    C24750yX.A0O(str2);
                                }
                            } else {
                                valueAnimator = animatedHintsTextLayout2.A06;
                                str2 = "translationAnimator";
                                if (valueAnimator != null) {
                                }
                                C24750yX.A0O(str2);
                            }
                        }
                        return false;
                    }
                    AnimatedHintsTextLayout animatedHintsTextLayout3 = (AnimatedHintsTextLayout) this.A00;
                    animatedHintsTextLayout3.A05();
                    int i3 = animatedHintsTextLayout3.A02;
                    List list2 = animatedHintsTextLayout3.A0D;
                    animatedHintsTextLayout3.A02 = i3 >= list2.size() ? 0 : animatedHintsTextLayout3.A02;
                    boolean zIsEmpty = list2.isEmpty();
                    String str3 = "currentHintTextView";
                    TextView textView5 = animatedHintsTextLayout3.A07;
                    if (zIsEmpty) {
                        if (textView5 != null) {
                            textView5.setHint((CharSequence) null);
                            size = list2.size();
                            str3 = "nextHintTextView";
                            TextView textView6 = animatedHintsTextLayout3.A08;
                            if (size <= 1) {
                            }
                        }
                        C24750yX.A0O(str3);
                    } else {
                        if (textView5 != null) {
                            textView5.setHint((CharSequence) list2.get(animatedHintsTextLayout3.A02));
                            size = list2.size();
                            str3 = "nextHintTextView";
                            TextView textView62 = animatedHintsTextLayout3.A08;
                            if (size <= 1) {
                                if (textView62 != null) {
                                    textView62.setHint((CharSequence) list2.get(AbstractC36435HSq.A0P(list2, animatedHintsTextLayout3.A02 + 1)));
                                    animatedHintsTextLayout3.A0C.sendEmptyMessageDelayed(2, animatedHintsTextLayout3.A03);
                                    return true;
                                }
                            } else if (textView62 != null) {
                                textView62.setHint((CharSequence) null);
                                return true;
                            }
                        }
                        C24750yX.A0O(str3);
                    }
                }
                throw C0RU.createAndThrow();
            default:
                if (message.what != 0) {
                    return false;
                }
                C42012Jtl c42012Jtl = (C42012Jtl) this.A00;
                C40195J4j c40195J4j = (C40195J4j) message.obj;
                synchronized (c42012Jtl.A03) {
                    if (c42012Jtl.A00 == c40195J4j || c42012Jtl.A01 == c40195J4j) {
                        C42012Jtl.A04(c40195J4j, c42012Jtl, 2);
                    }
                }
                return true;
        }
    }
}
