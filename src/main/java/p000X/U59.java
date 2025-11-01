package p000X;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.facebook.orca.R$style.C01942;
import com.facebookpay.widget.navibar.NavigationBar;

/* loaded from: classes11.dex */
public final class U59 extends AbstractC23450v7 {

    /* renamed from: $t */
    public final int f3484$t;
    public final Object A00;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U59(NavigationBar navigationBar, Object obj, int i) {
        super(obj);
        this.f3484$t = i;
        this.A00 = navigationBar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0029, code lost:
    
        if (r2 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0227, code lost:
    
        r0.setEnabled(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0256, code lost:
    
        p000X.JG4.A00(r1, p000X.C0RG.A01, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x025b, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x025c, code lost:
    
        r0.setContentDescription(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x025f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006d, code lost:
    
        if (r2 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00d7, code lost:
    
        if (r0 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00eb, code lost:
    
        if (r0 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01b4, code lost:
    
        if (r1 == null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c9, code lost:
    
        if (r0 == null) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01cb, code lost:
    
        r2 = "rightIconButton";
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01e4, code lost:
    
        if (r1 == null) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x01f9, code lost:
    
        if (r0 == null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01fb, code lost:
    
        r2 = "leftIconButton";
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
    @Override // p000X.AbstractC23450v7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A01(Object obj, Object obj2) throws Resources.NotFoundException {
        String str;
        ImageView imageView;
        String str2;
        TextView textView;
        TextView textView2;
        String str3;
        Integer num;
        InterfaceC23460v8 interfaceC23460v8;
        C0K8[] c0k8Arr;
        char c;
        View.OnClickListener onClickListener;
        ImageView imageView2;
        boolean zA1U;
        ImageView imageView3;
        String str4;
        TextView textView3;
        switch (this.f3484$t) {
            case 0:
                str4 = (String) obj2;
                NavigationBar navigationBar = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar);
                NavigationBar.A04(navigationBar);
                textView3 = navigationBar.A0C;
                break;
            case 1:
                zA1U = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar2 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar2);
                NavigationBar.A03(navigationBar2);
                imageView3 = navigationBar2.A04;
                break;
            case 2:
                zA1U = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar3 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar3);
                NavigationBar.A04(navigationBar3);
                imageView3 = navigationBar3.A05;
                break;
            case 3:
                NavigationBar navigationBar4 = (NavigationBar) this.A00;
                InterfaceC23460v8 interfaceC23460v82 = navigationBar4.A0O;
                C0K8[] c0k8Arr2 = NavigationBar.A0g;
                interfaceC23460v82.D61(obj2, c0k8Arr2[12]);
                navigationBar4.A0K.D61(obj2, c0k8Arr2[10]);
                navigationBar4.A0Y.D61(obj2, c0k8Arr2[13]);
                navigationBar4.A0U.D61(obj2, c0k8Arr2[11]);
                return;
            case 4:
                boolean zA1U2 = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar5 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar5);
                NavigationBar.A03(navigationBar5);
                NavigationBar.A04(navigationBar5);
                ProgressBar progressBar = navigationBar5.A0A;
                if (progressBar == null) {
                    str3 = "progressIcon";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                progressBar.setVisibility(zA1U2 ? 0 : 8);
                TextView textView4 = navigationBar5.A0B;
                if (textView4 != null) {
                    if (!zA1U2) {
                        int i = navigationBar5.A0R.BMe(NavigationBar.A0g[5]) == null ? 8 : 0;
                        textView4.setVisibility(i);
                        TextView textView5 = navigationBar5.A0C;
                        if (textView5 != null) {
                            textView5.setVisibility((zA1U2 || navigationBar5.A0b.BMe(NavigationBar.A0g[9]) == null) ? 8 : 0);
                            return;
                        }
                        str3 = "rightTextButton";
                        C24750yX.A0O(str3);
                    }
                    throw C0RU.createAndThrow();
                }
                str3 = "leftTextButton";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 5:
                str = (String) obj2;
                NavigationBar navigationBar6 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar6);
                NavigationBar.A03(navigationBar6);
                if (str != null) {
                    imageView = navigationBar6.A04;
                    break;
                } else {
                    return;
                }
            case 6:
                str2 = (String) obj2;
                NavigationBar navigationBar7 = (NavigationBar) this.A00;
                if (navigationBar7.A0Q.BMe(NavigationBar.A0g[20]) != null) {
                    textView = navigationBar7.A0B;
                    break;
                } else {
                    return;
                }
            case 7:
                str = (String) obj2;
                NavigationBar navigationBar8 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar8);
                NavigationBar.A04(navigationBar8);
                if (str != null) {
                    imageView = navigationBar8.A05;
                    break;
                } else {
                    return;
                }
            case 8:
                str4 = (String) obj2;
                NavigationBar navigationBar9 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar9);
                LinearLayout linearLayout = navigationBar9.A07;
                if (linearLayout != null) {
                    linearLayout.getViewTreeObserver().addOnGlobalLayoutListener(navigationBar9.A0G);
                    textView3 = navigationBar9.A0D;
                    if (textView3 == null) {
                        str3 = "titleTextView";
                    }
                    if (str4 == null || AbstractC18130li.A0Q(str4)) {
                        textView3.setVisibility(8);
                        return;
                    } else {
                        textView3.setText(str4);
                        textView3.setVisibility(0);
                        return;
                    }
                }
                str3 = "navbarCenterContainer";
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 9:
                str2 = (String) obj2;
                NavigationBar navigationBar10 = (NavigationBar) this.A00;
                if (navigationBar10.A0a.BMe(NavigationBar.A0g[21]) != null) {
                    textView = navigationBar10.A0C;
                    break;
                } else {
                    return;
                }
            case 10:
                View.OnClickListener onClickListener2 = (View.OnClickListener) obj2;
                if (onClickListener2 != null) {
                    NavigationBar navigationBar11 = (NavigationBar) this.A00;
                    textView2 = navigationBar11.A0B;
                    str3 = "leftTextButton";
                    if (textView2 != null) {
                        textView2.setOnClickListener(onClickListener2);
                        num = C0RG.A01;
                        interfaceC23460v8 = navigationBar11.A0P;
                        c0k8Arr = NavigationBar.A0g;
                        c = 17;
                        JG4.A00(textView2, num, (String) interfaceC23460v8.BMe(c0k8Arr[c]));
                        return;
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            case 11:
                View.OnClickListener onClickListener3 = (View.OnClickListener) obj2;
                if (onClickListener3 != null) {
                    NavigationBar navigationBar12 = (NavigationBar) this.A00;
                    textView2 = navigationBar12.A0C;
                    str3 = "rightTextButton";
                    if (textView2 != null) {
                        textView2.setOnClickListener(onClickListener3);
                        num = C0RG.A01;
                        interfaceC23460v8 = navigationBar12.A0Z;
                        c0k8Arr = NavigationBar.A0g;
                        c = 19;
                        JG4.A00(textView2, num, (String) interfaceC23460v8.BMe(c0k8Arr[c]));
                        return;
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            case 12:
                boolean zA1U3 = AnonymousClass001.A1U(obj2);
                NavigationBar navigationBar13 = (NavigationBar) this.A00;
                View view = navigationBar13.A03;
                if (view == null) {
                    str3 = "bottomDivider";
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                view.setVisibility(zA1U3 ? 0 : 8);
                NavigationBar.A05(navigationBar13, zA1U3);
                return;
            case 13:
                if (AnonymousClass001.A1U(obj2)) {
                    NavigationBar navigationBar14 = (NavigationBar) this.A00;
                    NavigationBar.A02(navigationBar14);
                    NavigationBar.A03(navigationBar14);
                    ImageView imageView4 = navigationBar14.A04;
                    str3 = "leftIconButton";
                    if (imageView4 != null) {
                        JG6.A00(imageView4, C01942._name_removed__res_0x7f1f0134);
                        imageView4.setImageDrawable(C95914eP.A04().A03(AbstractC93734aB.A0B(imageView4), 11, 18));
                        C95914eP.A0E();
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            case 14:
                onClickListener = (View.OnClickListener) obj2;
                imageView2 = ((NavigationBar) this.A00).A04;
                str3 = "leftIconButton";
                if (imageView2 != null) {
                    imageView2.setOnClickListener(onClickListener);
                    JG4.A00(imageView2, C0RG.A01, null);
                    return;
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
            case 15:
                str4 = (String) obj2;
                NavigationBar navigationBar15 = (NavigationBar) this.A00;
                NavigationBar.A02(navigationBar15);
                NavigationBar.A03(navigationBar15);
                textView3 = navigationBar15.A0B;
                break;
            case 16:
                if (AnonymousClass001.A1U(obj2)) {
                    NavigationBar navigationBar16 = (NavigationBar) this.A00;
                    NavigationBar.A02(navigationBar16);
                    NavigationBar.A04(navigationBar16);
                    ImageView imageView5 = navigationBar16.A05;
                    str3 = "rightIconButton";
                    if (imageView5 != null) {
                        JG6.A00(imageView5, C01942._name_removed__res_0x7f1f0134);
                        imageView5.setImageDrawable(C95914eP.A04().A03(AbstractC93734aB.A0B(imageView5), 11, 18));
                        C95914eP.A0E();
                        throw C0RU.createAndThrow();
                    }
                    C24750yX.A0O(str3);
                    throw C0RU.createAndThrow();
                }
                return;
            default:
                onClickListener = (View.OnClickListener) obj2;
                imageView2 = ((NavigationBar) this.A00).A05;
                str3 = "rightIconButton";
                if (imageView2 != null) {
                }
                C24750yX.A0O(str3);
                throw C0RU.createAndThrow();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U59(NavigationBar navigationBar, int i) {
        super(null);
        this.f3484$t = i;
        this.A00 = navigationBar;
    }
}
